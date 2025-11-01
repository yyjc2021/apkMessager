package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.80W */
/* loaded from: classes5.dex */
public final class C80W extends AbstractC88894Cm {
    public C41681s6 A00;
    public C80V A01;
    public final BitSet A02;
    public final String[] A03;

    public C80W(C41681s6 c41681s6, C80V c80v) {
        super(c80v, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "isActive"};
        BitSet bitSet = new BitSet(2);
        this.A02 = bitSet;
        this.A01 = c80v;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    public static C80V A06(C45761zk c45761zk, InterfaceC22548AnS interfaceC22548AnS, C80W c80w) {
        int iCsH = interfaceC22548AnS.CsH(C0RG.A0L);
        C80V c80v = c80w.A01;
        c80v.A00 = iCsH;
        c80w.A2P(EnumC45451zD.A05.A00());
        c80w.A2Q(c45761zk.A04(EnumC34131dQ.A6g));
        return c80v;
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C80V A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 2);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(float f) {
        this.A01.A02 = super.A02.A01(f);
    }

    public void A2Q(int i) {
        this.A01.A03 = super.A02.A0A(i);
    }

    public void A2R(FbUserSession fbUserSession) {
        this.A01.A05 = fbUserSession;
        this.A02.set(0);
    }

    public void A2S(boolean z) {
        this.A01.A0D = z;
        this.A02.set(1);
    }
}
