package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class PME extends AbstractC52556PpP {
    public final long A00;
    public final long A01;

    public PME() {
        this(null, 1L, 0L, 0L, 0L);
    }

    public PME(C53607QRo c53607QRo, long j, long j2, long j3, long j4) {
        this.A02 = c53607QRo;
        super.A01 = j;
        super.A00 = j2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = j3;
        this.A00 = j4;
    }
}
