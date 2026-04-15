package org.example.session08.dto;
import jakarta.validation.constraints.NotBlank;

public class AddressDTO {

    @NotBlank(message = "Tên người nhận không được thiếu")
    private String receiverName;

    @NotBlank(message = "Địa chỉ không được thiếu")
    private String detailedAddress;

    // getters, setters...
}