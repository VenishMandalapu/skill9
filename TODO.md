# Skill 9 TODO - Global Exception Handling

## Planned Steps:
- [x] Step 1: Create pom.xml with Spring Boot dependencies
- [x] Step 2: Create main Application class
- [x] Step 3: Create Student model
- [x] Step 4: Create custom exceptions (StudentNotFoundException, InvalidInputException)
- [x] Step 5: Create StudentController with /student/{id} endpoint
- [x] Step 6: Create GlobalExceptionHandler @ControllerAdvice
- [x] Step 7: Setup git repository and initial commit
- [ ] Step 8: Build project with `mvn clean install`
- [ ] Step 9: Run application with `mvn spring-boot:run` and test endpoints
- [ ] Step 10: Push to GitHub repository 'skill9'

**Notes:**
- Fix Maven PATH if needed: Add Maven bin to Windows PATH.
- Tests: Use Postman or curl on localhost:8080/student/1 (OK), /student/10 (404 custom), /student/invalid (400 custom).

