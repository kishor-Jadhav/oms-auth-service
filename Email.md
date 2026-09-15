1. Enable 2-Step Verification

Open Google Account settings:

https://myaccount.google.com/security

Enable 2-Step Verification for the Gmail account you use as the sender.

2. Create an App Password

Open:

https://myaccount.google.com/apppasswords

Create an App Password:

App: Mail
Device: Other
Name: oms-auth-service
Click Generate
Copy the generated 16-character password
Do not use your normal Gmail password.

3. Set variables in PowerShell

Run these commands in the same terminal where you start the application:
$env:MAIL_USERNAME = "kishor01jadhav@gmail.com"
$env:MAIL_PASSWORD = "kyrq ziaj txsp maf"
$env:MAIL_FROM = "kishor01jadhav@gmail.com"

Remove spaces from the App Password if Google displays them separated.

4. Start the application

.\mvnw.cmd spring-boot:run