package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;

/* renamed from: X.Lsp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46179Lsp extends AbstractC46181Lsr implements CallerContextable {
    public static final String __redex_internal_original_name = "AccountLoginSilentFragment";
    public FbUserSession A00;
    public C0M4 A01;
    public NOy A02;
    public InterfaceC12750aj A03;
    public final MMk A0B = new C46211LtP(this, 13);
    public final C0M4 A04 = ECF.A0V(this, 16682);
    public final C0M4 A0A = ECF.A0V(this, 131827);
    public final C0M4 A06 = ECF.A0V(this, 99528);
    public final C0M4 A05 = AbstractC44811L6q.A0G();
    public final C0M4 A09 = C271918d.A00(131282);
    public final C0M4 A08 = C271818c.A00(131478);
    public final C0M4 A07 = new C27801Bb(this, 65621);

    @Override // p000X.AbstractC44967LEr, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = ECJ.A09(this);
        this.A01 = C271918d.A00(49422);
        this.A03 = new C44818L6z(this, 16);
        NOy nOy = new NOy(this, super.A01, AbstractC44967LEr.A01(this), this.A0B, "login", "login_operation", "", false);
        NOy.A03(nOy);
        this.A02 = nOy;
    }
}
