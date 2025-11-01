package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;

/* loaded from: classes6.dex */
public final class C6Q extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "SecurityAlertsFragment";
    public FbUserSession A00;
    public C1CI A01;
    public C26444Cdb A02;
    public boolean A03;
    public final C27453CvM A04;
    public final C27357CtL A05;

    public C6Q() {
        C27605CyS c27605CyS = new C27605CyS();
        c27605CyS.A01 = 2132030666;
        this.A05 = c27605CyS.A00();
        this.A04 = new C27453CvM(this);
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 32798126);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(1771832664, iA05);
        return lithoViewA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        String str;
        int iA02 = C0DX.A02(1397527003);
        super.onStart();
        requireContext();
        this.A02 = (C26444Cdb) AbstractC272018e.A05(82963);
        this.A01 = AbstractC165627oS.A0N();
        if (this.A02 == null) {
            str = "controller";
        } else {
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                C27453CvM c27453CvM = this.A04;
                ((C2S9) C1C7.A05(fbUserSession, 65705)).A03(C22388Ako.A00(c27453CvM, 93), "should_present_security_alert", AbstractC93744aC.A1W(c27453CvM));
                A1d();
                C0DX.A08(1979048978, iA02);
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
