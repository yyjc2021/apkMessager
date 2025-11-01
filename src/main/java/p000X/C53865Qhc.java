package p000X;

import java.nio.ByteBuffer;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qhc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53865Qhc {
    public int A00;
    public long A01;
    public QKO A02;
    public ByteBuffer A03;
    public ByteBuffer A04;

    static {
        C115885cg.A00("media3.decoder");
    }

    public C53865Qhc() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A00(C53865Qhc c53865Qhc, int i) {
        ByteBuffer byteBuffer = c53865Qhc.A03;
        int iCapacity = byteBuffer == null ? 0 : byteBuffer.capacity();
        C52324Pkf c52324Pkf = new C52324Pkf(AbstractC10760Rg.A0q("Buffer too small (", " < ", ")", iCapacity, i));
        c52324Pkf.currentCapacity = iCapacity;
        c52324Pkf.requiredCapacity = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        throw c52324Pkf;
    }
}
