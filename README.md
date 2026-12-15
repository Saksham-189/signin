# SignupDemo

An Android lab project with sign-up, sign-in, and a confirmation screen. Sign-up validates the password and passes the credentials to the login activity using a Bundle. The sign-in button is disabled after two failed attempts.

## Run in Android Studio

1. Clone the repository.

   ```sh
   git clone https://github.com/Saksham-189/signin.git
   ```

2. In Android Studio, choose **File → Open** and select the cloned `signin` folder.
3. Wait for Gradle sync. The project uses **Android SDK 37** and **Java 25** for Gradle. Install the SDK if Android Studio prompts you.
4. Select **app** and an Android emulator or device running **API 24 or higher**, then click **Run**.

Try signing up with `student1` and `Student@8`, then enter the same credentials on the login screen. To test the lockout, start a fresh sign-up and enter an incorrect password twice.
