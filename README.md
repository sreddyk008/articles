# Articles Application
This Java 21 and Spring Boot application returns an author's history followed by article titles in API order.


## Local Setup
Use JDK 21+, from the repo root, build and start the application.

Maven Clean Build: ./mvnw clean install

Launch Application: ./mvnw spring-boot:run

Note: Build requires access to the configured maven repository


## API Testing
Endpoint requires the 'author' query parameter. Spring returns 400 when author is absent. 

In Browser, URL: http://localhost:8080/api/articles/history?author=[author]

In Terminal, RUN: "curl -i --get "http://localhost:8080/api/articles/history" --data-urlencode "author=[author]""

sample authors = patricktomas, coloneltcb


## Limitations

- Application uses the first matching profile. If no profile is available, it still retrieves articles.
- The page count comes from the first article response. If that count is absent, only the first page records are processed
- A page with missing or null data contributes no titles. Further known pages are still fetched.
- Incomplete upstream responses can lead to incomplete histories
- Live lookups depend on HackerRank's mock API
- The application requests pages sequentially without retries and holds the result in memory
- Unit tests have not been implemented due to time constraints. However, they can be rapidly generated using AI-assisted tools.- Using AI tools would have generated the code faster

  
## AI Tools used
- Google Search was used to research standard Spring framework classes and documentation.
