package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.AMm, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21432AMm implements InterfaceC22152Agc {
    public final InterfaceC21903AcN A00;
    public final InterfaceC22348Ak9 A01;

    @NeverInline
    public C21432AMm(InterfaceC21903AcN interfaceC21903AcN, InterfaceC22348Ak9 interfaceC22348Ak9) {
        this.A01 = interfaceC22348Ak9;
        this.A00 = interfaceC21903AcN;
    }

    @Override // p000X.InterfaceC22152Agc
    public InterfaceC21903AcN B9o() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        AbstractC93754aD.A1K(c44101wk, interfaceC21908AcS);
        C9Wz c9Wz = (C9Wz) ((C131016Ek) interfaceC21908AcS).A00;
        Context context = c44101wk.A0C;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        InterfaceC22348Ak9 interfaceC22348Ak9 = this.A01;
        int iAzb = interfaceC22348Ak9.Azb(context, c9Wz);
        int iAzc = interfaceC22348Ak9.Azc(context, c9Wz);
        int iAze = interfaceC22348Ak9.Aze(context, fbUserSessionA0G, c9Wz);
        C24750yX.A0G(c9Wz, 1);
        C9LB c9lb = new C9LB();
        c9lb.A03 = c9Wz;
        c9lb.A00 = iAzb;
        c9lb.A01 = iAzc;
        c9lb.A02 = iAze;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9lb;
    }
}
