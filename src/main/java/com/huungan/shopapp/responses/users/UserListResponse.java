package com.huungan.shopapp.responses.users;

import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class UserListResponse {
    private List<UserResponse> userResponses;
    private int totalPage;
}
