NUOrderingSystem - Activity 3.4 update

What was added:
- REGISTER button on the existing login screen.
- RegistrationActivity with Full name, Address, Email, Contact No., Password, and Confirm password fields.
- Required-field checks and password-match validation.
- ProfileActivity that displays the entered registration information.
- ConfirmationActivity that shows a registration-complete message, the user's name, and a registration summary.
- Share Summary button that opens the Android share chooser.
- Home button that returns to the existing login screen.

How to open:
1. Extract this ZIP file.
2. Open Android Studio.
3. Choose Open and select the extracted NuOrderingSystem-main folder.
4. Wait for Gradle Sync to finish. Internet may be needed the first time to download Gradle/dependencies.
5. Run the app on an emulator or connected Android phone.
6. On the login screen, tap REGISTER to test the new flow.

Note:
This is a class-activity registration flow. The entered information is passed between screens using Intents; it is not saved to an online database or permanent account store.
The project files and XML syntax were checked, but a full Gradle build was not verified in this environment because the Gradle distribution could not be downloaded without internet access. Please run Gradle Sync and test it in your Android Studio before taking screenshots or submitting.
