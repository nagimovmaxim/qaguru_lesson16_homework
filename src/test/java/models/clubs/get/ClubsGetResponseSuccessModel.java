package models.clubs.get;

import models.clubs.base.ClubsBaseModel;

import java.util.List;

public record ClubsGetResponseSuccessModel(
        Integer count,
        String next,
        String previous,
        List<ClubsBaseModel> results
) {
}
