package p000X;

import com.facebook.auth.component.AccountSwitchingAuthenticationResult;
import com.facebook.messaging.accountswitch.pagereply.PageAccountSwitchActivity;

/* renamed from: X.GiZ */
/* loaded from: classes7.dex */
public final class C34981GiZ implements InterfaceC36335HOk {
    public final /* synthetic */ PageAccountSwitchActivity A00;

    public C34981GiZ(PageAccountSwitchActivity pageAccountSwitchActivity) {
        this.A00 = pageAccountSwitchActivity;
    }

    @Override // p000X.InterfaceC36335HOk
    public void onFailure(Throwable th) {
        PageAccountSwitchActivity pageAccountSwitchActivity = this.A00;
        PageAccountSwitchActivity.A1E(pageAccountSwitchActivity, AbstractC10760Rg.A1C("Logout failed. ", th));
        PageAccountSwitchActivity.A1F(pageAccountSwitchActivity, th);
    }

    @Override // p000X.InterfaceC36335HOk
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        AccountSwitchingAuthenticationResult accountSwitchingAuthenticationResult = (AccountSwitchingAuthenticationResult) obj;
        if (accountSwitchingAuthenticationResult == null) {
            throw AnonymousClass001.A0O();
        }
        PageAccountSwitchActivity pageAccountSwitchActivity = this.A00;
        C29131Ht.A00(pageAccountSwitchActivity.A0O, C18M.A00(210));
        PageAccountSwitchActivity.A1C(accountSwitchingAuthenticationResult, pageAccountSwitchActivity);
    }
}
