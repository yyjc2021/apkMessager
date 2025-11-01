package p000X;

import java.nio.ByteBuffer;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.Otq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51469Otq extends AbstractC158377bj {
    @Override // p000X.AbstractC158377bj
    public C6OY A07(C6L2 c6l2, ByteBuffer byteBuffer) {
        char[] cArr = C6OJ.A03;
        C6OJ c6oj = new C6OJ(byteBuffer.array(), byteBuffer.limit());
        String strA04 = C6OJ.A04(c6oj);
        AbstractC116205dI.A01(strA04);
        String strA042 = C6OJ.A04(c6oj);
        AbstractC116205dI.A01(strA042);
        long jA0K = c6oj.A0K();
        long jA0K2 = c6oj.A0K();
        byte[] bArrCopyOfRange = Arrays.copyOfRange(c6oj.A02, c6oj.A01, c6oj.A00);
        C54209QyN c54209QyN = new C54209QyN();
        c54209QyN.A02 = strA04;
        c54209QyN.A03 = strA042;
        c54209QyN.A00 = jA0K;
        c54209QyN.A01 = jA0K2;
        c54209QyN.A04 = bArrCopyOfRange;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C6OY(c54209QyN);
    }
}
