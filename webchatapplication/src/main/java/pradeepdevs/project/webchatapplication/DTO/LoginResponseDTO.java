package pradeepdevs.project.webchatapplication.DTO;

import pradeepdevs.project.webchatapplication.modal.User;

public class LoginResponseDTO {

    private String token;
    private UserDTO userDTO;

    public LoginResponseDTO() {
    }

    public LoginResponseDTO(String token, UserDTO userDTO) {
        this.token = token;
        this.userDTO = userDTO;
    }

    public String getToken() {
        return token;
    }
    public void setToken(String token) {
        this.token = token;
    }

    public UserDTO getUserDTO() {
        return userDTO;
    }
    public void setUserDTO(UserDTO userDTO) {
        this.userDTO = userDTO;
    }

    public static class Builder {
        private String token;
        private UserDTO userDTO;

        public Builder token(String token) {
            this.token = token;
            return this;
        }

        public Builder userDTO(UserDTO userDTO) {
            this.userDTO = userDTO;
            return this;
        }

        public Builder userDTO(User user) {
            if (user != null) {
                UserDTO dto = new UserDTO();
                dto.setUsername(user.getUsername());
                dto.setEmail(user.getEmail());
                this.userDTO = dto;
            }
            return this;
        }

        public LoginResponseDTO build() {
            return new LoginResponseDTO(token, userDTO);
        }
    }

    public static Builder builder() {
        return new Builder();
    }
}
