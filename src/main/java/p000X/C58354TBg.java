package p000X;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: X.TBg, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58354TBg {
    public int A00;
    public byte[] A01;

    public static void A00(C56478S9q c56478S9q, String str, int i) throws C56839SYc {
        ByteBuffer byteBufferAllocate;
        C58354TBg c58354TBg = new C58354TBg();
        try {
            byteBufferAllocate = ByteBuffer.wrap(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException unused) {
            byteBufferAllocate = ByteBuffer.allocate(0);
        }
        ByteBuffer byteBufferOrder = byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        c58354TBg.A01 = byteBufferOrder.array();
        int iLimit = byteBufferOrder.limit();
        c58354TBg.A00 = iLimit;
        if (i < 0) {
            throw new C56839SYc("Index cannot be negative!");
        }
        c56478S9q.A06(i, 0);
        AbstractC58788Tcg.A03(c56478S9q, i);
        c56478S9q.A00 = i - 1;
        c56478S9q.A06(i, iLimit);
        AbstractC58549TNi.A02(i, c56478S9q.A04);
        int i2 = i * 4;
        int i3 = (i + 1) * 4;
        c56478S9q.A03.putInt(i3, c56478S9q.A03.getInt(i2) + iLimit);
        byte[] bArr = c58354TBg.A01;
        AbstractC58788Tcg.A03(c56478S9q, i);
        AbstractC58549TNi.A02(i, c56478S9q.A04);
        int i4 = c56478S9q.A03.getInt(i2);
        c56478S9q.A03.position(i3);
        int i5 = i4 + iLimit;
        c56478S9q.A03.putInt(i5);
        ByteBuffer byteBuffer = c56478S9q.A05;
        int i6 = 0;
        for (int i7 = 0; i7 < iLimit; i7++) {
            byteBuffer.put(i4 + i6, bArr[i7]);
            i6++;
        }
        byteBuffer.position(i5);
        c56478S9q.A00 = i;
        c56478S9q.A00 = i;
    }
}
