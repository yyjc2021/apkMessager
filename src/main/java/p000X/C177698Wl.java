package p000X;

import java.util.BitSet;

/* renamed from: X.8Wl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C177698Wl extends AbstractC88894Cm {
    public C41681s6 A00;
    public C177688Wk A01;
    public final BitSet A02;
    public final String[] A03;

    public C177698Wl(C41681s6 c41681s6, C177688Wk c177688Wk) {
        super(c177688Wk, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "message", "theme"};
        BitSet bitSet = new BitSet(3);
        this.A02 = bitSet;
        this.A01 = c177688Wk;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 3);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }
}
