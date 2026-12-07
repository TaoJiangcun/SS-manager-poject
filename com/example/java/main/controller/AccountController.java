@Restcontroller
@RequestMapping("/account")
public class AccountController {

    private AccountDto req;
    private AccountService accountservice;
    @PostMapping("/create")
    public Result createAccount(@RequestBody AccountDto req){
        return accountservice(req);
    }
}