TODO LIST:
- [x] Add service layer (EntryService, UserService, JournalService)
- [x] Add PUT and DELETE endpoints for User, Entry, and Journal
- [x] Build JournalController
- [x] Auto set date on entry creation
- [x] React frontend scaffolded and running on localhost:3000 (Is working on port 8080)
- [ ] Hide the Id field from the user, have it be database use only (surrogate key)
- [ ] Use the journalName field for user use and requests (natural key)
- [ ] Tie the journalName to the user that created the journal, and prevent users from having duplicate journal names
- [ ] Build login/register screen in React
- [ ] Build journal list screen
- [ ] Build journal view screen
- [ ] Build entry view screen
- [ ] Connect frontend to Spring Boot API
- [ ] Handle password security
- [ ] Set up AWS
- [ ] Add cookies or tokens for continous use
- [ ] Make sure that we have endpoint token or cookie validation with an error
- [ ] Make sure a user can only have one login email. To avoid duplicates
- [ ] Create different views of a user. One for that user, one for the public





TODO LIST NOTES:
(Item 7): When creating a new Journal found that the database determines the value of the Id field, so user input isn't used.
            Therefore the idea is to have the Id field be for database use only as a surrogate key, the user should never see or interact with it.

(Item 8): With the Id field now hidden from the user, it may be much more intuitive for the user to interact and use the journalName field when 
            referencing journals as a natural key. So all HTTP requests will use the journalName field instead of Id.

(Item 9): With unique Id's hidden, and journal names being what users use for all operations, we run into the issue of duplicate journal names.
            The app needs a way to tell different journals apart when selecting which to perform user requests on. We solve this probably by
            tying the journal name to the user that created the journal. This way the app can have multiple journals with the same name 
            **HOWEVER*** users cannot. There needs to be input validation on the creation of new journals that prevents duplicate names.

(Item 15): Since we are going to tie journals to the users that create them, we also need to take a closer look at users in general. This means that
            we have to consider user login/ a closer look at user creation, and most importantly user password storage and security. I am going to look into and try hashing to see if that will work.

(Item 17): Once we have the ability for users to be created, and we can protect their password. Then we need to account for continous usage, or 
            multiple requests. The plan is to use session cookies or tokens to serve as temp auth so the user does not need to login again.

(Item 18): Now that we have session cookies or tokens, the endpoints needs to be protected in the event that someone tries to send a request and 
            does not have a valid auth token. This should send an error of some sort that communicates the problem. (Think Blackboard)

(Item 20): The idea here is based on the experience of wanting to look at your view your own account info when logged in as a user. It should be
            easy to see your own email, and your own pen name, however if other want to look at you as a writer for any reason they should have 
            a different view, they should only see your pen name.