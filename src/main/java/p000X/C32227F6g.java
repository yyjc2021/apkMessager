package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.F6g, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32227F6g extends C7TL {
    public Context A00;
    public Bundle A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public InterfaceC36428HSi A06;

    @Override // p000X.C7TL
    public boolean A00() {
        C273418w.A0G(this.A03);
        C45611zV.A06(this.A00);
        return true;
    }

    @Override // p000X.C7TL
    public boolean A01() {
        if (!((C111455Kn) C273418w.A0D(this.A04)).A08() || !((C111455Kn) C273418w.A0D(this.A04)).A09()) {
            return false;
        }
        ((C111455Kn) C273418w.A0D(this.A04)).A06(this.A00, "com.facebook.lite");
        return true;
    }

    @Override // p000X.C7TL
    public boolean A02(Bundle bundle, FbUserSession fbUserSession, C34415GQg c34415GQg) {
        C24750yX.A0G(bundle, 2);
        G1F g1f = (G1F) C273418w.A0D(this.A05);
        InterfaceC36428HSi interfaceC36428HSi = this.A06;
        C24750yX.A0G(interfaceC36428HSi, 2);
        Context context = g1f.A00;
        C34403GPs c34403GPs = new C34403GPs();
        c34403GPs.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c34403GPs.A05 = "com.facebook.lite";
        return G1F.A00(fbUserSession, interfaceC36428HSi, g1f, c34415GQg, c34403GPs, "com.facebook.lite");
    }
}
