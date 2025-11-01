package p000X;

import java.util.ArrayList;
import java.util.BitSet;

/* renamed from: X.7vt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169407vt extends C1H4 {
    public final int A00;
    public final long A01;
    public final C1GB A02;
    public final float[] A03;

    public C169407vt(C1GB c1gb, float[] fArr, int i, long j) {
        this.A02 = c1gb;
        this.A03 = fArr;
        this.A00 = i;
        this.A01 = j;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        int iA00 = C2H6.A00(AbstractC480329m.A01(c479229a), this.A01);
        int i = this.A00;
        if (i == 0 || iA00 <= 0) {
            return this.A02;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        c2h4.A00(this.A02);
        AnonymousClass864 anonymousClass864 = new AnonymousClass864(c2h4.A00, new AnonymousClass863());
        float[] fArr = this.A03;
        AnonymousClass863 anonymousClass863 = anonymousClass864.A01;
        anonymousClass863.A02 = fArr;
        BitSet bitSet = anonymousClass864.A02;
        bitSet.set(2);
        anonymousClass863.A01 = i;
        bitSet.set(0);
        anonymousClass863.A00 = iA00;
        bitSet.set(1);
        anonymousClass864.A25(C2GD.ABSOLUTE);
        anonymousClass864.A22(AnonymousClass277.ALL, 0);
        AbstractC88894Cm.A05(bitSet, anonymousClass864.A03, 3);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            anonymousClass864.A0D();
        }
        c2h4.A00(anonymousClass863);
        return C2H5.A0g(c41681s6, c2h4, null, null, null, null, null, null, false);
    }
}
