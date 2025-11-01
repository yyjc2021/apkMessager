package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.5CT */
/* loaded from: classes4.dex */
public final class C5CT extends AbstractC88894Cm {
    public C41681s6 A00;
    public C5CS A01;
    public final BitSet A02;
    public final String[] A03;

    public C5CT(C41681s6 c41681s6, C5CS c5cs) {
        super(c5cs, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "model", "style"};
        BitSet bitSet = new BitSet(3);
        this.A02 = bitSet;
        this.A01 = c5cs;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C5CS A2N() {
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

    public void A2Q(InterfaceC162297iV interfaceC162297iV) {
        this.A01.A01 = interfaceC162297iV;
        this.A02.set(1);
    }

    public void A2R(C5CH c5ch) {
        this.A01.A02 = c5ch;
        this.A02.set(2);
    }
}
