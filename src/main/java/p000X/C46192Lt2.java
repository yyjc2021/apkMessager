package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.credentials.DeviceBasedLoginCredentials;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSSOFacebook;
import java.util.List;

/* renamed from: X.Lt2 */
/* loaded from: classes9.dex */
public final class C46192Lt2 extends AbstractC46194Lt4 {
    public static final String __redex_internal_original_name = "AccountLoginSSOFacebookFragment";
    public FbUserSession A00;
    public NOy A01;
    public List A02;
    public NOy A03;
    public NOy A04;
    public final C0M4 A07 = new C27801Bb(this, 49309);
    public final C0M4 A06 = AbstractC44811L6q.A0G();
    public final C0M4 A0B = C271918d.A00(32885);
    public final C0M4 A08 = AbstractC93744aC.A0G();
    public final C0M4 A05 = AbstractC44814L6t.A0K(this);
    public final C0M4 A09 = C271818c.A00(131478);
    public final InterfaceC50834Of4 A0D = new C49552NqT(this, 0);
    public final OYd A0A = new C49556NqX(this);
    public final MMk A0C = new C46211LtP(this, 10);

    public static String A03(FirstPartySsoSessionInfo firstPartySsoSessionInfo) {
        return firstPartySsoSessionInfo.A02 > 0 ? "sso_account_description_type_unseen_message" : firstPartySsoSessionInfo.A01 > 0 ? "sso_account_description_type_unread_message" : firstPartySsoSessionInfo.A03 > 0 ? "sso_account_description_type_unseen_stories" : firstPartySsoSessionInfo.A00 > 0 ? "sso_account_description_type_online_friends" : "sso_account_description_type_empty_description";
    }

    public static void A04(C46192Lt2 c46192Lt2) {
        FirstPartySsoSessionInfo firstPartySsoSessionInfo = ((AccountLoginSegueSSOFacebook) ((AbstractC44967LEr) c46192Lt2).A02).A02;
        if (firstPartySsoSessionInfo != null && AbstractC47177Mdh.A00(firstPartySsoSessionInfo)) {
            if (c46192Lt2.A04 != null) {
                String str = firstPartySsoSessionInfo.A05;
                if (!AbstractC29281Ij.A0A(str)) {
                    NOy nOy = c46192Lt2.A04;
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putString(nOy.A09, str);
                    nOy.A05(bundleA0G, "action_auth_with_fb_sso", 2132017811);
                    NPK npkA0I = AbstractC44813L6s.A0I(c46192Lt2);
                    EnumC46611MHt enumC46611MHt = EnumC46611MHt.A36;
                    String str2 = firstPartySsoSessionInfo.A08;
                    C62112rg c62112rgA00 = NPK.A00(npkA0I);
                    if (c62112rgA00.isSampled()) {
                        AbstractC44813L6s.A0z(c62112rgA00, enumC46611MHt.name, NPK.A02(str2));
                        return;
                    }
                    return;
                }
            }
            String strA00 = firstPartySsoSessionInfo.A00("secret");
            String strA002 = firstPartySsoSessionInfo.A00("machine_id");
            if (c46192Lt2.A03 != null && !AbstractC29281Ij.A0A(strA00) && !AbstractC29281Ij.A0A(strA002)) {
                String str3 = firstPartySsoSessionInfo.A08;
                EnumC46588MGv enumC46588MGv = EnumC46588MGv.A01;
                DeviceBasedLoginCredentials deviceBasedLoginCredentials = new DeviceBasedLoginCredentials();
                deviceBasedLoginCredentials.A01 = str3;
                deviceBasedLoginCredentials.A02 = strA00;
                deviceBasedLoginCredentials.A03 = "";
                deviceBasedLoginCredentials.A00 = enumC46588MGv;
                Bundle bundleA07 = ECG.A07();
                bundleA07.putParcelable("dblCredentials", deviceBasedLoginCredentials);
                bundleA07.putString("login_source", "sso_login");
                bundleA07.putString("machine_id", strA002);
                c46192Lt2.A03.A05(bundleA07, "action_auth_with_fb_sso", 2132017811);
                NPK npkA0I2 = AbstractC44813L6s.A0I(c46192Lt2);
                EnumC46611MHt enumC46611MHt2 = EnumC46611MHt.A3A;
                C62112rg c62112rgA002 = NPK.A00(npkA0I2);
                if (c62112rgA002.isSampled()) {
                    AbstractC44813L6s.A0z(c62112rgA002, enumC46611MHt2.name, NPK.A02(str3));
                    return;
                }
                return;
            }
        }
        c46192Lt2.A0D.BnI();
    }

    @Override // p000X.AbstractC46194Lt4, p000X.AbstractC44967LEr, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = ECJ.A09(this);
        MMk mMk = this.A0C;
        Context context = getContext();
        InterfaceC50834Of4 interfaceC50834Of4 = this.A0D;
        LtL ltL = new LtL(context, interfaceC50834Of4);
        ltL.A00 = interfaceC50834Of4;
        NOy nOy = new NOy(this, ((AbstractC44967LEr) this).A01, ltL, mMk, "auth_sso", "sso_login", "accessToken", false);
        NOy.A03(nOy);
        this.A04 = nOy;
        LtL ltL2 = new LtL(getContext(), interfaceC50834Of4);
        ltL2.A00 = interfaceC50834Of4;
        NOy nOy2 = new NOy(this, ((AbstractC44967LEr) this).A01, ltL2, mMk, "auth_switch_accounts_dbl", "sso_login", "dblCredentials", false);
        NOy.A03(nOy2);
        this.A03 = nOy2;
        List list = ((AccountLoginSegueSSOFacebook) ((AbstractC44967LEr) this).A02).A06;
        this.A02 = list;
        if (list != null) {
            NOy nOy3 = new NOy(this, null, null, mMk, C18M.A00(434), "fetch_badge", "", false);
            NOy.A03(nOy3);
            this.A01 = nOy3;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int i;
        NPK npkA0K;
        EnumC46611MHt enumC46611MHt;
        int iA02 = C0DX.A02(-1822444323);
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intent intent = activity.getIntent();
            String stringExtra = intent.getStringExtra(AbstractC76793hO.A00(172));
            if (intent.hasExtra("is_msite_sso_eligible") && AbstractC44811L6q.A1Z("is_msite_sso_eligible", intent)) {
                intent.removeExtra("is_msite_sso_eligible");
                List list = this.A02;
                ((AbstractC46194Lt4) this).A03 = A1e("vcuid");
                int size = list.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        i2 = -1;
                        npkA0K = AbstractC44810L6p.A0K(((AbstractC46194Lt4) this).A08);
                        enumC46611MHt = EnumC46611MHt.A17;
                        break;
                    } else {
                        if (((FirstPartySsoSessionInfo) list.get(i2)).A08.equals(((AbstractC46194Lt4) this).A03)) {
                            npkA0K = AbstractC44810L6p.A0K(((AbstractC46194Lt4) this).A08);
                            enumC46611MHt = EnumC46611MHt.A18;
                            break;
                        }
                        i2++;
                    }
                }
                npkA0K.A0N(enumC46611MHt, "", "", ((AbstractC46194Lt4) this).A03, "");
                String strA1e = A1e("vcuid");
                String strA1e2 = A1e("entry_point");
                if (i2 == -1) {
                    A1i(EnumC46611MHt.A1A);
                } else if ("page_message_button".equals(strA1e2) && AbstractC29281Ij.A0A(strA1e)) {
                    i = 903937757;
                } else {
                    AbstractC44815L6u.A1I(this, i2);
                    AbstractC44810L6p.A0K(this.A06).A0N(EnumC46611MHt.A16, "", "", strA1e, "");
                }
            } else if ("auth_type_nonce".equals(stringExtra)) {
                A1g();
            } else if ("auth_type_native_sso".equals(stringExtra)) {
                A1h();
            } else if (intent.hasExtra("is_msite_sso_uri")) {
                C83943vC c83943vC = (C83943vC) this.A0B.get();
                AnonymousClass066.A00(this.A00);
                if (c83943vC.A00(intent.getStringExtra("is_msite_sso_uri"), intent)) {
                    intent.removeExtra("is_msite_sso_uri");
                }
            }
            i = -663334861;
        } else {
            i = -663334861;
        }
        C0DX.A08(i, iA02);
    }
}
