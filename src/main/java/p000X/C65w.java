package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.65w */
/* loaded from: classes4.dex */
public final class C65w extends AbstractC88894Cm {
    public C41681s6 A00;
    public C1289865v A01;
    public final BitSet A02;
    public final String[] A03;

    public C65w(C41681s6 c41681s6, C1289865v c1289865v) {
        super(c1289865v, c41681s6, 0, 0);
        this.A03 = new String[]{"content", "fbUserSession", "themeViewBackgroundColor"};
        BitSet bitSet = new BitSet(3);
        this.A02 = bitSet;
        this.A01 = c1289865v;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C1289865v A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 3);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(int i) {
        this.A01.A02 = i;
        this.A02.set(2);
    }

    public void A2Q(FbUserSession fbUserSession) {
        this.A01.A03 = fbUserSession;
        this.A02.set(1);
    }

    public void A2R(C1GB c1gb) {
        this.A01.A04 = c1gb == null ? null : c1gb.makeShallowCopy();
        this.A02.set(0);
    }
}
