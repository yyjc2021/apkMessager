package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.5CR */
/* loaded from: classes4.dex */
public final class C5CR extends AbstractC88894Cm {
    public C41681s6 A00;
    public C5CQ A01;
    public final BitSet A02;
    public final String[] A03;

    public C5CR(C41681s6 c41681s6, C5CQ c5cq) {
        super(c5cq, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "model", "style"};
        BitSet bitSet = new BitSet(3);
        this.A02 = bitSet;
        this.A01 = c5cq;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C5CQ A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 3);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A00 = fbUserSession;
        this.A02.set(0);
    }

    public void A2Q(InterfaceC162287iU interfaceC162287iU) {
        this.A01.A01 = interfaceC162287iU;
        this.A02.set(1);
    }

    public void A2R(C5CG c5cg) {
        this.A01.A02 = c5cg;
        this.A02.set(2);
    }
}
