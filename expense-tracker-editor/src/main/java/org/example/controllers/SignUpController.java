package org.example.controllers;

import com.google.gson.JsonObject;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.input.MouseEvent;
import org.example.utils.SqlUtil;
import org.example.utils.Utilitie;
import org.example.views.LoginView;
import org.example.views.SignUpView;

public class SignUpController {
    private SignUpView signUpView;

    public SignUpController(SignUpView signUpView) {
        this.signUpView = signUpView;
        initialize();
    }


    private void initialize() {
        signUpView.getLoginLabel().setOnMouseClicked(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent mouseEvent) {
                new LoginView().show();
            }
        });

        signUpView.getRegisterButton().setOnMouseClicked(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent mouseEvent) {
                if(!validateInput()) {
                    Utilitie.showAlertDialog(Alert.AlertType.ERROR, "Invalid Input");
                    return;
                }
                //extract the json data to send to our POST request
                String name = signUpView.getNameField().getText();
                String username = signUpView.getUsernameField().getText();
                String password = signUpView.getPasswordField().getText();

                //create the json data to send to out POST request
                JsonObject jsonData = new JsonObject();
                jsonData.addProperty("name", name);
                jsonData.addProperty("email", username);
                jsonData.addProperty("password", password);

                //send in our POST request to create user
                boolean postCreateAccountStatus = SqlUtil.postCreateUser(jsonData);

                //alert messages
                if(postCreateAccountStatus) {
                    Utilitie.showAlertDialog(Alert.AlertType.INFORMATION, "New Account Created Successfully");
                    new LoginView().show();
                }else{
                    Utilitie.showAlertDialog(Alert.AlertType.ERROR, "Failed To Create New Account");
                }
            }
        });
    }

    private boolean validateInput(){
        if(signUpView.getNameField().getText().isEmpty()) return false;
        if(signUpView.getUsernameField().getText().isEmpty()) return false;
        if(signUpView.getPasswordField().getText().isEmpty()) return false;
        if(signUpView.getRePasswordField().getText().isEmpty()) return false;
        if(!signUpView.getPasswordField().getText().equals(signUpView.getRePasswordField().getText())) return false;

    //check for duplicate emails
        if(SqlUtil.getUserByEmail(signUpView.getUsernameField().getText()) != null) return false;

        return true;
    }
}
