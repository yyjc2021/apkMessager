package p000X;

import com.facebook.auth.component.AccountSwitchingAuthenticationResult;
import com.facebook.messaging.accountswitch.pagereply.PageAccountSwitchActivity;

/* renamed from: X.GiY, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34980GiY implements InterfaceC36335HOk {
    public final /* synthetic */ PageAccountSwitchActivity A00;

    public C34980GiY(PageAccountSwitchActivity pageAccountSwitchActivity) {
        this.A00 = pageAccountSwitchActivity;
    }

    @Override // p000X.InterfaceC36335HOk
    public void onFailure(Throwable th) {
        PageAccountSwitchActivity.A1F(this.A00, th);
    }

    @Override // p000X.InterfaceC36335HOk
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        AccountSwitchingAuthenticationResult accountSwitchingAuthenticationResult = (AccountSwitchingAuthenticationResult) obj;
        if (accountSwitchingAuthenticationResult == null) {
            throw AnonymousClass001.A0O();
        }
        PageAccountSwitchActivity.A1C(accountSwitchingAuthenticationResult, this.A00);
    }
}
