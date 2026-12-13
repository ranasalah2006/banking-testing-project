
// Front-end demonstration only. No connection to the Java banking application.

const demoAccounts = [
    { name: "John Doe", number: "123456789", balance: 1000, status: "Verified" },
    { name: "Maya Hassan", number: "223456789", balance: 2450, status: "Unverified" },
    { name: "Omar Ali", number: "323456789", balance: 780, status: "Suspended" },
    { name: "Sara Ahmed", number: "423456789", balance: 5100, status: "Closed" }
];

function money(value) {
    return new Intl.NumberFormat("en-US", {
        style: "currency",
        currency: "USD"
    }).format(value);
}

// LOGIN PAGE
function loginPage() {
    const form = document.getElementById("loginForm");
    if (!form) return;

    form.addEventListener("submit", (event) => {
        event.preventDefault();

        const username = document.getElementById("username").value.trim();
        const password = document.getElementById("password").value;
        const role = document.getElementById("role").value;

        const usernameError = document.getElementById("usernameError");
        const passwordError = document.getElementById("passwordError");
        const message = document.getElementById("loginMessage");

        usernameError.textContent = username ? "" : "Username is required.";
        passwordError.textContent = password ? "" : "Password is required.";

        if (!username || !password) {
            message.textContent = "Please complete all required fields.";
            return;
        }

        const valid =
            (role === "client" && username === "client" && password === "1234") ||
            (role === "admin" && username === "admin" && password === "admin123");

        if (!valid) {
            message.textContent = "Invalid username, password, or selected role.";
            return;
        }

        sessionStorage.setItem("demoRole", role);

        window.location.href =
            role === "admin" ? "admin-dashboard.html" : "client-dashboard.html";
    });
}

// PAGE ACCESS
function protectPage(requiredRole) {
    if (sessionStorage.getItem("demoRole") !== requiredRole) {
        window.location.replace("index.html");
    }
}

// LOGOUT
document.querySelectorAll("[data-logout]").forEach(button => {
    button.addEventListener("click", () => {
        sessionStorage.removeItem("demoRole");
        window.location.href = "index.html";
    });
});

// CLIENT DASHBOARD
function clientPage() {
    if (!document.getElementById("balance")) return;

    protectPage("client");

    let balance = 1000;
    const status = "Verified";
    const transactions = [];

    const balanceEl = document.getElementById("balance");
    const actionArea = document.getElementById("actionArea");
    const transactionList = document.getElementById("transactionList");

    function render() {
        balanceEl.textContent = money(balance);

        document.getElementById("clientStatus").textContent = status;
        document.getElementById("statusText").textContent = status;

        transactionList.innerHTML = transactions.length
            ? transactions.map(transaction => `
                <div class="transaction-item">
                    <span>
                        ${transaction.label}<br>
                        <small class="muted">${transaction.date}</small>
                    </span>
                    <strong class="${transaction.amount >= 0 ? "positive" : "negative"}">
                        ${transaction.amount >= 0 ? "+" : ""}${money(transaction.amount)}
                    </strong>
                </div>
            `).join("")
            : '<p class="muted">No transactions yet.</p>';
    }

    function showForm(type) {
        // ACCOUNT STATEMENT
        if (type === "statement") {
            actionArea.innerHTML = `
                <h3>Account statement</h3>
                <p class="muted">
                    Account: 123456789 · Current balance:
                    <strong>${money(balance)}</strong>
                </p>
                <p>${transactions.length} transaction(s) recorded in this demo session.</p>
            `;
            return;
        }

        const isTransfer = type === "transfer";
        const title = type.charAt(0).toUpperCase() + type.slice(1);

        // novalidate ensures that our JavaScript handles validation.
        actionArea.innerHTML = `
            <h3>${title}</h3>

            <form id="operationForm" class="inline-form" novalidate>
                <div>
                    <label for="amount">Amount (USD)</label>
                    <input
                        id="amount"
                        type="number"
                        step="0.01"
                        placeholder="e.g. 100"
                        required
                    >
                </div>

                ${
                    isTransfer
                        ? `
                            <div>
                                <label for="target">Recipient account</label>
                                <input
                                    id="target"
                                    type="text"
                                    placeholder="Account number"
                                    required
                                >
                            </div>
                        `
                        : `
                            <div>
                                <label>Account</label>
                                <input value="123456789" disabled>
                            </div>
                        `
                }

                <button class="primary-btn" type="submit">
                    Confirm ${title.toLowerCase()}
                </button>
            </form>

            <p id="operationMessage" class="form-message" role="alert"></p>
        `;

        const form = document.getElementById("operationForm");


form.addEventListener("submit", function (event) {
    event.preventDefault();

    const amountInput = document.getElementById("amount");
    const message = document.getElementById("operationMessage");

    const amount = Number(amountInput.value);

    // Validate amount
    if (amountInput.value.trim() === "" ||
        !Number.isFinite(amount) ||
        amount <= 0) {

        message.textContent = "Enter an amount greater than zero.";
        return;
    }

    // Validate recipient BEFORE processing the transfer
    let target = "";

    if (isTransfer) {
        target = document.getElementById("target").value.trim();

        if (!/^[0-9]{9}$/.test(target)) {
            message.textContent =
                "Enter a valid 9-digit recipient account.";
            return;
        }

        if (target === "123456789") {
            message.textContent =
                "You cannot transfer to your own account.";
            return;
        }
    }

    // Check account status
    if (status !== "Verified") {
        message.textContent =
            `Operation blocked: account is ${status.toLowerCase()}.`;
        return;
    }

    // Check available balance
    if (type !== "deposit" && amount > balance) {
        message.textContent = "Insufficient funds.";
        return;
    }

    // Process operation
    if (type === "deposit") {
        balance += amount;
    } else {
        balance -= amount;
    }

    transactions.unshift({
        label: title + (isTransfer ? " to " + target : ""),
        amount: type === "deposit" ? amount : -amount,
        date: new Date().toLocaleString()
    });

    message.textContent = `${title} successful.`;
    message.style.color = "var(--green)";

    render();
});




    }

    document.querySelectorAll("[data-open]").forEach(button => {
        button.addEventListener("click", () => {
            showForm(button.dataset.open);
        });
    });

    render();
}

// ADMIN DASHBOARD
function adminPage() {
    const tbody = document.getElementById("accountRows");
    if (!tbody) return;

    protectPage("admin");

    const accounts = demoAccounts.map(account => ({ ...account }));
    const message = document.getElementById("adminMessage");

    function render() {
        const query = document.getElementById("accountSearch").value.toLowerCase();

        const visible = accounts.filter(account =>
            account.name.toLowerCase().includes(query) ||
            account.number.includes(query)
        );

        tbody.innerHTML = visible.map(account => `
            <tr>
                <td>${account.name}</td>
                <td>${account.number}</td>
                <td>${money(account.balance)}</td>

                <td>
                    <span class="status-text ${account.status.toLowerCase()}">
                        ${account.status}
                    </span>
                </td>

                <td>
                    <div class="row-actions">
                        ${
                            account.status === "Unverified"
                                ? `<button class="mini-btn" data-action="Verify"
                                    data-number="${account.number}">Verify</button>`
                                : ""
                        }

                        ${
                            account.status === "Verified"
                                ? `<button class="mini-btn" data-action="Violation"
                                    data-number="${account.number}">Suspend</button>`
                                : ""
                        }

                        ${
                            account.status === "Suspended"
                                ? `<button class="mini-btn" data-action="Appeal"
                                    data-number="${account.number}">Approve appeal</button>`
                                : ""
                        }

                        ${
                            account.status !== "Closed"
                                ? `<button class="mini-btn danger" data-action="AdminAction"
                                    data-number="${account.number}">Close</button>`
                                : ""
                        }
                    </div>
                </td>
            </tr>
        `).join("") || '<tr><td colspan="5">No matching accounts found.</td></tr>';

        document.getElementById("totalAccounts").textContent = accounts.length;

        document.getElementById("verifiedCount").textContent =
            accounts.filter(account => account.status === "Verified").length;

        document.getElementById("restrictedCount").textContent =
            accounts.filter(account =>
                ["Suspended", "Closed"].includes(account.status)
            ).length;
    }

    document.getElementById("accountSearch").addEventListener("input", render);

    tbody.addEventListener("click", event => {
        const button = event.target.closest("button[data-action]");
        if (!button) return;

        const account = accounts.find(
            item => item.number === button.dataset.number
        );

        if (!account) return;

        const action = button.dataset.action;

        if (action === "Verify" && account.status === "Unverified") {
            account.status = "Verified";
        } else if (action === "Violation" && account.status === "Verified") {
            account.status = "Suspended";
        } else if (action === "Appeal" && account.status === "Suspended") {
            account.status = "Verified";
        } else if (action === "AdminAction" && account.status !== "Closed") {
            account.status = "Closed";
        } else {
            message.textContent =
                "This action is not valid for the current account status.";
            return;
        }

        message.textContent =
            `${account.name}'s account is now ${account.status}.`;

        message.style.color = "var(--green)";

        render();
    });

    render();
}

// INITIALIZE PAGES
loginPage();
clientPage();
adminPage();
