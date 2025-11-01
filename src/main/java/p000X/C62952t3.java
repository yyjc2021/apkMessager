package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* renamed from: X.2t3 */
/* loaded from: classes2.dex */
public final class C62952t3 implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f215$t;
    public final Object A00;

    public C62952t3(Object obj, int i) {
        this.f215$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC12750aj
    public final Object get() {
        switch (this.f215$t) {
            case 0:
            case 2:
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) this.A00;
                FbUserSession fbUserSession = C19p.A07;
                return C1BN.A06(interfaceC90234Iy);
            case 1:
                ((C0M4) this.A00).get();
                return Boolean.valueOf(((C31331Si) ((C1SJ) C272118f.A01(16618)).A0K.get()).A03);
            case 3:
                return ((FbUserSessionImpl) C1BN.A08(AbstractC272018e.A08(null, ((A1n) this.A00).A06, 65552))).A00;
            case 4:
            case 9:
                return AbstractC272018e.A05(66265);
            case 5:
                return new C22399Akz(this.A00, 31);
            case 6:
                return new C22399Akz(this.A00, 32);
            case 7:
                return new C29973E3o(this.A00, 5);
            case 8:
                return new C29973E3o(this.A00, 6);
            case 10:
                return C272118f.A01(114698);
            case 11:
                return ((FbUserSessionImpl) ((FbUserSession) this.A00)).A00;
            case 12:
            case 13:
            default:
                return C272118f.A01(66303);
            case 14:
                return this.A00;
        }
    }
}
