package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;

/* loaded from: classes6.dex */
public final class C6S extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "ColorFilterSettingFragment";
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C27357CtL A05;
    public final C26744Cir A06 = new C26744Cir(this);

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        if (fbUserSessionA0L != null) {
            this.A03 = AbstractC29061Hl.A02(fbUserSessionA0L, 68394);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                this.A04 = AbstractC29061Hl.A02(fbUserSession, 83204);
                FbUserSession fbUserSession2 = this.A00;
                if (fbUserSession2 != null) {
                    this.A01 = AbstractC29061Hl.A02(fbUserSession2, 82387);
                    FbUserSession fbUserSession3 = this.A00;
                    if (fbUserSession3 != null) {
                        this.A02 = AbstractC29061Hl.A02(fbUserSession3, 68395);
                        C27605CyS c27605CyS = new C27605CyS();
                        c27605CyS.A01 = 2132020193;
                        this.A05 = c27605CyS.A00();
                        return;
                    }
                }
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC25831CFz
    public void A1b() {
        AbstractC22359AkK.A1C(this);
        C0M4 c0m4 = this.A02;
        if (c0m4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Integer numA00 = ((C33271bb) c0m4.get()).A00();
        C0M4 c0m42 = this.A01;
        if (c0m42 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        D8L d8l = (D8L) c0m42.get();
        C24750yX.A0G(numA00, 0);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d8l.A00), C18M.A00(1876));
        if (c62112rgA0A.isSampled()) {
            D8L.A01(c62112rgA0A, d8l);
            int iIntValue = numA00.intValue();
            int i = 1;
            if (iIntValue == 0) {
                i = 0;
            } else if (iIntValue == 2) {
                i = 2;
            } else if (iIntValue != 1) {
                i = 3;
            }
            C62112rg.A07(c62112rgA0A, "setting_value", i);
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 2143038478);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(658063729, iA05);
        return lithoViewA08;
    }
}
