package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.2Yp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C53142Yp extends AbstractC88894Cm {
    public C41681s6 A00;
    public C53132Yo A01;
    public final BitSet A02;
    public final String[] A03;

    public C53142Yp(C41681s6 c41681s6, C53132Yo c53132Yo) {
        super(c53132Yo, c41681s6, 0, 0);
        this.A03 = new String[]{"data", "fbUserSession", "textColor", "textStyle"};
        BitSet bitSet = new BitSet(4);
        this.A02 = bitSet;
        this.A01 = c53132Yo;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C53132Yo A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 4);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(int i) {
        this.A01.A01 = i;
        this.A02.set(2);
    }

    public void A2Q(FbUserSession fbUserSession) {
        this.A01.A03 = fbUserSession;
        this.A02.set(1);
    }

    public void A2R(C29T c29t) {
        this.A01.A05 = c29t;
        this.A02.set(3);
    }

    public void A2S(C53062Yh c53062Yh) {
        this.A01.A06 = c53062Yh;
        this.A02.set(0);
    }
}
