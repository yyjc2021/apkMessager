package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRegSoftMatchLogin;

/* renamed from: X.Lt0, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46190Lt0 extends AbstractC46195Lt5 implements CallerContextable {
    public static final String __redex_internal_original_name = "AccountLoginRegSoftmatchLoginFragment";
    public FbUserSession A00;
    public C47920MqV A01;
    public C34201GCe A02;
    public boolean A04;
    public NOy A05;
    public NOy A06;
    public InterfaceC50460OTs A07;
    public final C0M4 A08 = AbstractC44814L6t.A0K(this);
    public final C47733MnI A09 = new C47733MnI(this);
    public final MMk A0C = new C46211LtP(this, 9);
    public final OY4 A0B = new C49551NqS(this, 3);
    public final C48026MsJ A0A = new C48026MsJ();
    public String A03 = "";

    public static void A03(C46190Lt0 c46190Lt0, String str, String str2) {
        if (c46190Lt0.A06 != null) {
            c46190Lt0.A1a();
            AccountLoginSegueRegSoftMatchLogin accountLoginSegueRegSoftMatchLogin = (AccountLoginSegueRegSoftMatchLogin) ((AbstractC44967LEr) c46190Lt0).A02;
            int i = accountLoginSegueRegSoftMatchLogin.A01.A00;
            c46190Lt0.A06.A06(new PasswordCredentials(str, accountLoginSegueRegSoftMatchLogin.A02, str2), i == 0 ? "action_auth_with_recovered_fb_account" : i == 1 ? "action_auth_with_recovered_mo_account" : "action_auth_with_recovered_account", 2132017811);
        }
    }

    @Override // p000X.AbstractC44967LEr, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = ECJ.A09(this);
        this.A01 = (C47920MqV) AbstractC272018e.A05(131445);
        this.A02 = (C34201GCe) AbstractC272018e.A05(101298);
        Context context = getContext();
        if (context != null) {
            String strA00 = C18M.A00(580);
            OY4 oy4 = this.A0B;
            C46210LtO c46210LtO = new C46210LtO(context, oy4);
            MMk mMk = this.A0C;
            NOy nOy = new NOy(this, ((AbstractC44967LEr) this).A01, c46210LtO, mMk, strA00, "softmatch_auth_operation", "passwordCredentials", false);
            NOy.A03(nOy);
            this.A06 = nOy;
            NOy nOy2 = new NOy(this, ((AbstractC44967LEr) this).A01, new C46210LtO(context, oy4), mMk, "auth_switch_accounts", "account_switch_operation", "passwordCredentials", true);
            NOy.A03(nOy2);
            this.A05 = nOy2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC44967LEr, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof InterfaceC50460OTs) {
            this.A07 = (InterfaceC50460OTs) context;
        }
    }
}
