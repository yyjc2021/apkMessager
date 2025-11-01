package p000X;

import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSSO;
import com.facebook.messaging.accountlogin.helper.SSOAccountModel;

/* loaded from: classes9.dex */
public final class N1T {
    public final /* synthetic */ C46188Lsy A00;

    public N1T(C46188Lsy c46188Lsy) {
        this.A00 = c46188Lsy;
    }

    public void A00() {
        C46188Lsy c46188Lsy = this.A00;
        NPK npkA0J = AbstractC44810L6p.A0J(c46188Lsy.A03);
        String strA0k = AbstractC10760Rg.A0k(C46188Lsy.A03(c46188Lsy), "sso_", EnumC46611MHt.A3D.name);
        C62112rg c62112rgA00 = NPK.A00(npkA0J);
        if (c62112rgA00.isSampled()) {
            AbstractC44811L6q.A0x(c62112rgA00, strA0k);
        }
        c46188Lsy.A1b(EnumC46585MGs.A07);
    }

    public void A01(SSOAccountModel sSOAccountModel) {
        String strA0Z;
        C46188Lsy c46188Lsy = this.A00;
        NPK npkA0J = AbstractC44810L6p.A0J(c46188Lsy.A03);
        String str = EnumC46611MHt.A37.name;
        String strA03 = C46188Lsy.A03(c46188Lsy);
        if (sSOAccountModel.A00()) {
            strA0Z = "ig_sso_";
        } else if (sSOAccountModel.A05 != null) {
            strA0Z = AbstractC10760Rg.A0Z("one_click_oauth_", sSOAccountModel.A01() ? "fully_displayed_" : "not_fully_displayed_");
        } else {
            strA0Z = "sso_";
        }
        String strA0k = AbstractC10760Rg.A0k(strA03, strA0Z, str);
        C62112rg c62112rgA00 = NPK.A00(npkA0J);
        if (c62112rgA00.isSampled()) {
            AbstractC44811L6q.A0x(c62112rgA00, strA0k);
        }
        ((AccountLoginSegueSSO) ((AbstractC44967LEr) c46188Lsy).A02).A01 = sSOAccountModel;
        if (sSOAccountModel.A00()) {
            Integer num = C0RG.A03;
            AnonymousClass066.A00(sSOAccountModel.A06);
            AnonymousClass066.A00(sSOAccountModel.A04);
            c46188Lsy.A01.A06(new PasswordCredentials(sSOAccountModel.A06, num, sSOAccountModel.A04), "instagram_sso_login", 2132017811);
            return;
        }
        if (sSOAccountModel.A05 == null) {
            throw AnonymousClass001.A0P("not eiligible for SSO");
        }
        FragmentActivity activity = c46188Lsy.getActivity();
        if (activity != null) {
            HTL htl = (HTL) c46188Lsy.A06.get();
            FbUserSession fbUserSession = c46188Lsy.A00;
            AnonymousClass066.A00(fbUserSession);
            NNZ nnzA0F = htl.A0F(activity, fbUserSession, c46188Lsy.A09, C0RG.A0j, C0RG.A00, sSOAccountModel.A05, "", AbstractC10760Rg.A0Z(C46188Lsy.A03(c46188Lsy), "sso_"));
            FbUserSession fbUserSession2 = c46188Lsy.A00;
            AnonymousClass066.A00(fbUserSession2);
            nnzA0F.A06(fbUserSession2, false, false);
        }
    }
}
