# Banking UI prototype

## Run
Open `index.html` in a browser. For a local server, from this folder run:
`python -m http.server 8000`
Then visit `http://localhost:8000`.

## Demo accounts
- Client: `client` / `1234`
- Admin: `admin` / `admin123`

## Pages
- `index.html`: login
- `client-dashboard.html`: client actions and transaction history
- `admin-dashboard.html`: account status management

## Important limitations
This is a front-end-only prototype. It uses hard-coded demo accounts and browser session state. It does not call the Java banking classes, a database, or a real authentication service. Refreshing resets the demo data. Do not use real credentials or financial information.
