package apiClients;

import apiClients.auth.AuthLogoutPostApiClient;
import apiClients.auth.AuthTokenPostApiClient;
import apiClients.clubs.ClubsGetApiClient;
import apiClients.users.UsersMePatchApiClient;
import apiClients.users.UsersRegisterPostApiClient;

public class ApiClientBase {
    public final AuthLogoutPostApiClient authLogoutPostApiclient = new AuthLogoutPostApiClient();
    public final AuthTokenPostApiClient authTokenPostApiClient = new AuthTokenPostApiClient();
    public final ClubsGetApiClient clubsGetApiClient = new ClubsGetApiClient();
    public final UsersMePatchApiClient usersMePatchApiClient = new UsersMePatchApiClient();
    public final UsersRegisterPostApiClient usersRegisterPostApiClient = new UsersRegisterPostApiClient();
}
