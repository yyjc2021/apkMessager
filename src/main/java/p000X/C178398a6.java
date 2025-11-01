package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.BitSet;

/* renamed from: X.8a6 */
/* loaded from: classes5.dex */
public final class C178398a6 extends AbstractC88894Cm {
    public C41681s6 A00;
    public C8a5 A01;
    public final BitSet A02;
    public final String[] A03;

    public C178398a6(C41681s6 c41681s6, C8a5 c8a5) {
        super(c8a5, c41681s6, 0, 0);
        this.A03 = new String[]{"capabilities", "coreBindings", "fbUserSession", "fragmentManager", "item", "listener", "rowViewType", "textSpannable", "theme", "threadViewSurface"};
        BitSet bitSet = new BitSet(10);
        this.A02 = bitSet;
        this.A01 = c8a5;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C8a5 A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 10);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(C0X0 c0x0) {
        this.A01.A03 = c0x0;
        this.A02.set(3);
    }

    public void A2Q(FbUserSession fbUserSession) {
        this.A01.A04 = fbUserSession;
        this.A02.set(2);
    }

    public void A2R(AbstractC90674Kz abstractC90674Kz) {
        this.A01.A05 = abstractC90674Kz;
        this.A02.set(9);
    }

    public void A2S(C1GB c1gb) {
        this.A01.A07 = c1gb == null ? null : c1gb.makeShallowCopy();
    }

    public void A2T(InterfaceC187048r6 interfaceC187048r6) {
        this.A01.A09 = interfaceC187048r6;
        this.A02.set(8);
    }

    public void A2U(InterfaceC165037nE interfaceC165037nE) {
        this.A01.A0D = interfaceC165037nE;
        this.A02.set(1);
    }

    public void A2V(InterfaceC22325Ajm interfaceC22325Ajm) {
        this.A01.A0E = interfaceC22325Ajm;
        this.A02.set(5);
    }

    public void A2W(C178368a2 c178368a2) {
        this.A01.A0F = c178368a2;
        this.A02.set(7);
    }

    public void A2X(C181488gO c181488gO) {
        this.A01.A0H = c181488gO;
        this.A02.set(4);
    }

    public void A2Y(EnumC182458iJ enumC182458iJ) {
        this.A01.A0I = enumC182458iJ;
        this.A02.set(6);
    }

    public void A2Z(Capabilities capabilities) {
        this.A01.A0L = capabilities;
        this.A02.set(0);
    }
}
