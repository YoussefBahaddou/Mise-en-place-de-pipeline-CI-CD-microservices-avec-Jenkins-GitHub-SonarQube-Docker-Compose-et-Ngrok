# Jenkins CI/CD Pipeline Demo

### Author: Youssef Bahaddou

This project demonstrates a Continuous Integration and Continuous Deployment (CI/CD) pipeline using:
- **Jenkins**: For automation server.
- **GitHub**: For source code management and webhooks.
- **Docker**: For containerization and deployment.
- **Ngrok**: For exposing local Jenkins to GitHub webhooks.

## Architecture

The workflow consists of:
1.  Push to GitHub triggers a Webhook.
2.  Jenkins receives the payload via Ngrok.
3.  Jenkins Pipeline executes:
    -   Clones the repository.
    -   Builds the Java application (Maven).
    -   Builds the Docker image.
    -   Deploys the container using Docker Compose.

![](\https://github.com/user-attachments/assets/6d428e05-84aa-489a-88b0-fe9f9280d4cf)
![](\https://github.com/user-attachments/assets/266d1961-6f37-4ec3-a4fb-04bd1cfcd988)
![](\https://github.com/user-attachments/assets/6465703b-5f1e-4da7-acc8-19cd0a6f7c56)
![](\https://github.com/user-attachments/assets/5f7b957b-2821-4d76-ba2c-59cc3283b0a5)
![](\https://github.com/user-attachments/assets/44cb5169-60de-4861-aad4-745964510a54)
![](\https://github.com/user-attachments/assets/14fe3ed8-5160-478d-b422-a77e9379162d)
![](\https://github.com/user-attachments/assets/c4e5c005-dea6-45a1-a975-dd705d13a604)
![](\https://github.com/user-attachments/assets/2b99259f-eb1d-439a-925b-d01d388234a6)
