package p000X;

import java.util.BitSet;

/* renamed from: X.HZo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36579HZo extends AbstractC88894Cm {
    public C41681s6 A00;
    public HZn A01;
    public final BitSet A02;
    public final String[] A03;

    public C36579HZo(C41681s6 c41681s6, HZn hZn) {
        super(hZn, c41681s6, 0, 0);
        this.A03 = new String[]{"shadowDrawable"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        this.A02 = bitSetA1D;
        this.A01 = hZn;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A01(this.A02, this.A03);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }
}
