package models.users.me.patch;

import models.users.base.UsersBaseTokenMessageModel;

import java.util.List;

public record UsersMePatchResponseTokenErrorModel(String detail, String code,
                                                  List<UsersBaseTokenMessageModel> messages) {
}
