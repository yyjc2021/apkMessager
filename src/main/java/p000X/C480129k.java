package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.29k */
/* loaded from: classes2.dex */
public final class C480129k extends AbstractC88894Cm {
    public C41681s6 A00;
    public C29h A01;
    public final BitSet A02;
    public final String[] A03;

    public C480129k(C41681s6 c41681s6, C29h c29h) {
        super(c29h, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession"};
        BitSet bitSet = new BitSet(2);
        this.A02 = bitSet;
        this.A01 = c29h;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C29h A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 2);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A01 = fbUserSession;
        this.A02.set(1);
    }

    public void A2Q(C45J c45j) {
        this.A01.A04 = c45j;
    }

    public void A2R(C479829g c479829g) {
        this.A01.A08 = c479829g;
        this.A02.set(0);
    }
}
