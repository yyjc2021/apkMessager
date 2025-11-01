package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;

/* renamed from: X.C6g, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25709C6g extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "NudityProtectionSettingsFragment";
    public FbUserSession A00;
    public C165727oc A01;
    public C93834aM A02;
    public C27024Cna A03;
    public final UBW A05 = new DRA(this, 13);
    public final View.OnClickListener A04 = DFH.A01(this, 152);

    public static final void A01(CNS cns, C25709C6g c25709C6g, boolean z) {
        EnumC26009CNj enumC26009CNj;
        CNb cNb;
        C27024Cna c27024Cna = c25709C6g.A03;
        if (z) {
            if (c27024Cna != null) {
                enumC26009CNj = EnumC26009CNj.SETTINGS;
                cNb = CNb.MWB_ODN_CONTROL_OPT_IN;
                C27024Cna.A00(cNb, cns, enumC26009CNj);
                return;
            }
            C24750yX.A0O("logger");
            throw C0RU.createAndThrow();
        }
        if (c27024Cna != null) {
            enumC26009CNj = EnumC26009CNj.SETTINGS;
            cNb = CNb.MWB_ODN_CONTROL_OPT_OUT;
            C27024Cna.A00(cNb, cns, enumC26009CNj);
            return;
        }
        C24750yX.A0O("logger");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        if (fbUserSessionA0L != null) {
            this.A01 = new C165727oc(fbUserSessionA0L);
            this.A02 = AbstractC22361AkM.A0X(this);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                this.A03 = (C27024Cna) C1C7.A05(fbUserSession, 82357);
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -1956583336);
        LithoView lithoViewA1Y = A1Y(layoutInflater, viewGroup);
        C0DX.A08(275746433, iA05);
        return lithoViewA1Y;
    }
}
