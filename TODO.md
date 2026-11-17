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





TODO LIST NOTES:
(Item 7): When creating a new Journal found that the database determines the value of the Id field, so user input isn't used.
            Therefore the idea is to have the Id field be for database use only as a surrogate key, the user should never see or interact with it.

(Item 8): With the Id field now hidden from the user, it may be much more intuitive for the user to interact and use the journalName field when 
            referencing journals as a natural key. So all HTTP requests will use the journalName field instead of Id.

(Item 9): With unique Id's hidden, and journal names being what users use for all operations, we run into the issue of duplicate journal names.
            The app needs a way to tell different journals apart when selecting which to perform user requests on. We solve this probably by
            tying the journal name to the user that created the journal. This way the app can have multiple journals with the same name 
            **HOWEVER*** users cannot. There needs to be input validation on the creation of new journals that prevents duplicate names.