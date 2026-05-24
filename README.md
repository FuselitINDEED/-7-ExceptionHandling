1. This is a Springboot backend application that can manage tasks by accessing the API via Postman. This shows that data doesn't have to be stored in the backend and can be reached with a database by fetching, creating, updating and deleting data there.
--------------------------------------------
2. The application can be ran by running the "CampusTaskboardApplication.java" within the [campus-taskboard\src\main\java\edu\brooklyn\cisc3130\campus_taskboard] directory, that will then open up a compatiable IDE to which you can run the applcation.
--------------------------------------------
3. Exception Handling Progress.

Error 404 Test.
<img width="1920" height="1080" alt="Error404" src="https://github.com/user-attachments/assets/34fcc735-f46a-44cd-b9bd-5c8cc027326f" />
Error 400 Test.
<img width="1920" height="1080" alt="Error400" src="https://github.com/user-attachments/assets/1a6e102f-7361-473f-b5df-fb6941f1edef" />
Error 500 Test.
<img width="1920" height="1080" alt="Error500" src="https://github.com/user-attachments/assets/5627c4cf-7e90-4509-97b9-f22cbe2e4d39" />

Soft Delete Testing
--------------------------------------------
1. I deleted ID slot 1 task of my API data with keyword DELETE.
<img width="1920" height="1080" alt="SoftDelete#1" src="https://github.com/user-attachments/assets/095f8663-f5ad-43dd-87bf-e3c79ff1ee01" />
2. Then, I tested to see if ID slot 1 task has been removed by searching for that specific ID with keyword GET.
<img width="1920" height="1080" alt="SoftDelete#2" src="https://github.com/user-attachments/assets/d1f41ab7-2cdd-4c8c-81b9-7859c69aad14" />
3. Next, I checked the entire task list within my API and it's shown that ID 1 has been removed.
<img width="1920" height="1080" alt="SoftDelete#3" src="https://github.com/user-attachments/assets/06d34a48-0325-441f-a432-b370b8cd3a19" />
4. After that, I restored the task in ID slot 1 and that is the original information before being deleted, this means it wasn't hard deleted and would've been gone forever.
<img width="1920" height="1080" alt="SoftDelete#4" src="https://github.com/user-attachments/assets/ca7a9629-9200-4e6c-bc6f-f718ce46f202" />
5. Lastly, I checked the entire task list once again to see ID 1 has been inserted into the API.
<img width="1920" height="1080" alt="SoftDelete#5" src="https://github.com/user-attachments/assets/38105347-24b8-4e5c-8ac9-13f2016b15da" />

Actuator health endpoint. 
<img width="1920" height="1080" alt="HealthEndPoint" src="https://github.com/user-attachments/assets/bb2dd8c7-d8f4-44dc-932a-be078af023b7" />

Request logging console (my most recent past actions during this project).
<img width="1920" height="1080" alt="RequestLoggingConsole" src="https://github.com/user-attachments/assets/dbc8dcfe-314c-46d8-beb0-454a4b95978d" />
