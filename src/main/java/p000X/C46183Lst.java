package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Lst, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46183Lst extends AbstractC46195Lt5 {
    public static final String __redex_internal_original_name = "AccountLoginSmartlockFragment";
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C47734MnJ A06;
    public OZR A07;
    public OY4 A08;
    public MMk A09;
    public NOy A0A;
    public boolean A0B;

    @Override // p000X.AbstractC44967LEr, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        AbstractC44810L6p.A0J(this.A01).A0C(EnumC46611MHt.A2z);
        NOy nOy = new NOy(this, ((AbstractC44967LEr) this).A01, new C46210LtO(requireContext(), this.A08), this.A09, "auth_password", "auth_operation", "passwordCredentials", true);
        NOy.A03(nOy);
        this.A0A = nOy;
    }
}
