package homework17;

import homework17.models.Usuario;
import homework17.steps.Hooks;
import lombok.Data;
import lombok.Lombok;
import org.junit.jupiter.api.*;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.core.IsNot.not;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ServeRestTest extends Hooks {
    private static String userId;
    private static String token;


//Задание 2
    @Test
    @Order(1)
    public void shouldGetAllUsers() {

        given()
                .when()
                .get("/usuarios")
                .then()
                .statusCode(200)
                .header("Content-Type", containsString("application/json"))
                .body("usuarios", not(empty()))
                .body("quantidade", greaterThan(0));
    }

//Задание 3
    @Test
    @Order(2)
    public void shouldFindUserByEmail() {
        String email =
                given()
                        .when()
                        .get("/usuarios")
                        .then()
                        .statusCode(200)
                        .extract()
                        .path("usuarios[0].email");

        given()
                .queryParam("email", email)
                .when()
                .get("/usuarios")
                .then()
                .statusCode(200)
                .body("quantidade", is(1))
                .body("usuarios[0].email", equalTo(email));
    }

////Задание 4
//    @Test
//    @Order(3)
//    public void shouldCreateNewUser(){
//
//        String reqestBody = """
//                {
//                                "nome": "Тайный Покупатель999",
//                                "email": "spy_99@qa.com",
//                                "password": "secret123",
//                                "administrador": "true"
//                    }""";
//
//        userId =
//        given()
//                .contentType("application/json")
//                .body(reqestBody)
//        .when()
//                .post("/usuarios")
//        .then()
//                .statusCode(201)
//                .body("message", equalTo("Cadastro realizado com sucesso"))
//                .body("_id", not(empty()))
//        .extract()
//                .response()
//                .path("_id");
//    }

//Задание 5
    @Test
    @Order(4)
    public void shouldUpdateUser(){
        String reqestBody = """
                {
                                "nome": "Обновленный Покупатель999",
                                "email": "spy_9999@qa.com",
                                "password": "secret123",
                                "administrador": "false"
                    }""";

        given()
                .contentType("application/json")
                .body(reqestBody)
                .pathParam("id", userId)
        .when()
                .put("/usuarios/{id}")
        .then()
                .statusCode(200)
                .body("message", equalTo("Registro alterado com sucesso"));
    }

//Задание 6
    @Test
    @Order(5)
    public void shouldLogin(){

        String reqestBody = """
        {
            "email": "spy_9999@qa.com",
                "password": "secret123"
        }""";

        token =
        given()
                .body(reqestBody)
                .contentType("application/json")
        .when()
                .post("/login")
        .then()
                .statusCode(200)
                .body("message", equalTo("Login realizado com sucesso"))
                .body("authorization", not(empty()))
        .extract()
                .path("authorization");
    }

    @Test
    @Order(6)
    public void shouldDeleteUser(){
        given()
                .pathParam("id", userId)
                .header("Authorization",token)
        .when()
                .delete("/usuarios/{id}")
        .then()
                .statusCode(200)
                .body("message", equalTo("Registro excluído com sucesso"));

        given()
                .pathParam("id", userId)
        .when()
                .get("/usuarios/{id}")
        .then()
                .statusCode(400)
                .body("message", equalTo("Usuário não encontrado"));
    }
    //Задание 7
    @Test
    @Order(7)
    public void shouldGetAllProducts(){
        given()
        .when()
                .get("/produtos")
        .then()
                .statusCode(200)
                .body("quantidade", greaterThan(0))
                .body("produtos.preco", everyItem(greaterThan(0)))
                .body("produtos.nome", everyItem(not(emptyOrNullString())))
                .body("produtos.nome", hasItem("Logitech MX Vertical"));
    }

    //Бонусное задание

    @Test
    @Order(3)
    void shouldCreateUserFromDto() {


        Usuario requestBody = new Usuario("Тайный Покупатель999", "spy_9900@qa.com", "secret123","true");

        userId =
                given()
                        .contentType("application/json")
                        .body(requestBody)
                        .when()
                        .post("/usuarios")
                        .then()
                        .statusCode(201)
                        .body("message", equalTo("Cadastro realizado com sucesso"))
                        .body("_id", not(empty()))
                        .extract()
                        .response()
                        .path("_id");
    }





}
