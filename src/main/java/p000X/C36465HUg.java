package p000X;

import java.util.BitSet;

/* renamed from: X.HUg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36465HUg extends AbstractC88894Cm {
    public C41681s6 A00;
    public C36464HUf A01;
    public final BitSet A02;
    public final String[] A03;

    public C36465HUg(C41681s6 c41681s6, C36464HUf c36464HUf) {
        super(c36464HUf, c41681s6, 0, 0);
        this.A03 = new String[]{"richVideoPlayerParams", "videoPlayerEventBus", "videoPlayerStateListener"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        this.A02 = bitSetA1D;
        this.A01 = c36464HUf;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }
}
