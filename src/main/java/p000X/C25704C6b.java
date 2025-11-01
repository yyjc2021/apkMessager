package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.messengerprefs.advancedcrypto.securityalerts.SecurityAlertsActivity;

/* renamed from: X.C6b */
/* loaded from: classes6.dex */
public final class C25704C6b extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "SecurityAlertsManagementFragment";
    public FbUserSession A00;
    public C1CI A01;
    public C124325tI A02;
    public C1XP A03;
    public boolean A04;
    public boolean A05;
    public boolean A07;
    public String A06 = "";
    public final DON A08 = new DON(this);

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
    }

    @Override // p000X.AbstractC25831CFz
    public void A1b() {
        String str;
        C66D.A00(SecurityAlertsActivity.A02, null, this.A06, 4L);
        if (this.A03 == null) {
            str = "privacyGating";
        } else {
            if (this.A00 != null) {
                if (C1XP.A01() || this.A07) {
                    this.mFragmentManager.A0v();
                    return;
                } else {
                    super.A1b();
                    return;
                }
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String strA0i;
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -1164687108);
        if (bundle == null || (strA0i = bundle.getString("SecurityAlertsLoggerFlowId")) == null) {
            strA0i = C18P.A0i();
        }
        this.A06 = strA0i;
        Bundle bundle2 = this.mArguments;
        this.A07 = bundle2 != null ? bundle2.getBoolean("popBackStackOnClose") : false;
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(121446289, iA05);
        return lithoViewA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-1825866328);
        super.onStart();
        this.A02 = (C124325tI) AbstractC272018e.A05(82964);
        this.A01 = AbstractC165627oS.A0N();
        this.A03 = (C1XP) AbstractC272018e.A05(68005);
        C124325tI c124325tI = this.A02;
        if (c124325tI == null) {
            C24750yX.A0O("controller");
        } else {
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                DON don = this.A08;
                c124325tI.A01(fbUserSession, don);
                C124325tI c124325tI2 = this.A02;
                if (c124325tI2 != null) {
                    FbUserSession fbUserSession2 = this.A00;
                    if (fbUserSession2 != null) {
                        ((C2S9) C1C7.A05(fbUserSession2, 65705)).A03(new C22570Anp(40, don, c124325tI2, fbUserSession2), "should_present_security_alert", AbstractC93744aC.A1W(don));
                        A1d();
                        C0DX.A08(197670357, iA02);
                        return;
                    }
                }
                C24750yX.A0O("controller");
            }
            C24750yX.A0O("fbUserSession");
        }
        throw C0RU.createAndThrow();
    }
}
