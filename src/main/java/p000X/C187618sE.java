package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8sE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187618sE implements S2B {

    /* renamed from: $t */
    public final int f515$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C187618sE(int i, Object obj, Object obj2, Object obj3) {
        this.f515$t = i;
        this.A00 = obj3;
        this.A02 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        if (this.f515$t != 0) {
            C24750yX.A0G(view, 0);
            ((EA0) this.A00).BsJ(view, null, 5);
            C142916mG c142916mG = (C142916mG) this.A02;
            C2BJ c2bj = c142916mG.A02;
            if (c2bj.A0G() && c142916mG.A03.A0G((FbUserSession) this.A01)) {
                c2bj.A02();
                return;
            }
            return;
        }
        C8V0 c8v0 = (C8V0) this.A02;
        C41681s6 c41681s6 = (C41681s6) this.A00;
        InterfaceC141096ir interfaceC141096ir = (InterfaceC141096ir) this.A01;
        C8V0.A00(c8v0).A0v(false);
        String strA01 = AbstractC182408iA.A01(C41681s6.A00(c41681s6));
        if (strA01 == null || interfaceC141096ir == null) {
            return;
        }
        interfaceC141096ir.Ciu(C2ON.A0h, C24750yX.A07(new BTO(C0RG.A0j, strA01)));
    }
}
