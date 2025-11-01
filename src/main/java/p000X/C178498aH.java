package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.8aH */
/* loaded from: classes5.dex */
public final class C178498aH extends AbstractC88894Cm {
    public C41681s6 A00;
    public C178488aG A01;
    public final BitSet A02;
    public final String[] A03;

    public C178498aH(C41681s6 c41681s6, C178488aG c178488aG) {
        super(c178488aG, c41681s6, 0, 0);
        this.A03 = new String[]{"content", "fbUserSession", "item", "listListener"};
        BitSet bitSet = new BitSet(4);
        this.A02 = bitSet;
        this.A01 = c178488aG;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    public static C178498aH A06(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6, C181488gO c181488gO) {
        C178498aH c178498aHA05 = C178488aG.A05(c41681s6);
        c178498aHA05.A2P(fbUserSession);
        c178498aHA05.A2Q(c1gb);
        c178498aHA05.A2S(c181488gO);
        return c178498aHA05;
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C178488aG A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 4);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A01 = fbUserSession;
        this.A02.set(1);
    }

    public void A2Q(C1GB c1gb) {
        this.A01.A02 = c1gb == null ? null : c1gb.makeShallowCopy();
        this.A02.set(0);
    }

    public void A2R(InterfaceC22326Ajn interfaceC22326Ajn) {
        this.A01.A03 = interfaceC22326Ajn;
        this.A02.set(3);
    }

    public void A2S(C181488gO c181488gO) {
        this.A01.A05 = c181488gO;
        this.A02.set(2);
    }
}
