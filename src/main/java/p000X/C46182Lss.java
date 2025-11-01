package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Lss, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46182Lss extends AbstractC44967LEr {
    public static final String __redex_internal_original_name = "AccountLoginTOSAcceptanceFragment";
    public FbUserSession A00;
    public JZC A01;
    public C37431HqW A02;

    @Override // p000X.AbstractC44967LEr, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = ECJ.A09(this);
        JZC jzc = (JZC) AbstractC272018e.A05(115401);
        this.A01 = jzc;
        if (this.A02 == null) {
            AnonymousClass066.A00(jzc);
            this.A02 = jzc.A00(getChildFragmentManager(), new C49667Ntb(this));
        }
    }

    @Override // p000X.AbstractC44967LEr, androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-1509920195);
        super.onStart();
        if (this.A02 == null) {
            A1Z();
        }
        C0DX.A08(-1114728378, iA02);
    }
}
