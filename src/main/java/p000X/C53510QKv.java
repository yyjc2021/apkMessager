package p000X;

import androidx.media3.common.util.CodecSpecificDataUtil;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.QKv */
/* loaded from: classes10.dex */
public final class C53510QKv {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public String A0A;
    public List A0B;

    public static C53510QKv A00(C6OJ c6oj) throws C152217Ae {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        float f;
        try {
            int iA0B = (AbstractC50863Ofy.A0B(c6oj, 4) & 3) + 1;
            if (iA0B == 3) {
                throw AbstractC50863Ofy.A0g();
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int iA0B2 = c6oj.A0B() & 31;
            for (int i9 = 0; i9 < iA0B2; i9++) {
                int iA0G = c6oj.A0G();
                int i10 = c6oj.A01;
                c6oj.A0Y(iA0G);
                byte[] bArr = c6oj.A02;
                byte[] bArr2 = new byte[iA0G + 4];
                System.arraycopy(CodecSpecificDataUtil.A01, 0, bArr2, 0, 4);
                System.arraycopy(bArr, i10, bArr2, 4, iA0G);
                arrayListA0t.add(bArr2);
            }
            int iA0B3 = c6oj.A0B();
            for (int i11 = 0; i11 < iA0B3; i11++) {
                int iA0G2 = c6oj.A0G();
                int i12 = c6oj.A01;
                c6oj.A0Y(iA0G2);
                byte[] bArr3 = c6oj.A02;
                byte[] bArr4 = new byte[iA0G2 + 4];
                System.arraycopy(CodecSpecificDataUtil.A01, 0, bArr4, 0, 4);
                System.arraycopy(bArr3, i12, bArr4, 4, iA0G2);
                arrayListA0t.add(bArr4);
            }
            if (iA0B2 > 0) {
                C52723PsG c52723PsGA06 = AbstractC54069Qnd.A06((byte[]) arrayListA0t.get(0), 5, ((byte[]) arrayListA0t.get(0)).length);
                i = c52723PsGA06.A0C;
                i2 = c52723PsGA06.A07;
                i3 = c52723PsGA06.A02 + 8;
                i4 = c52723PsGA06.A01 + 8;
                i5 = c52723PsGA06.A04;
                i6 = c52723PsGA06.A03;
                i7 = c52723PsGA06.A05;
                i8 = c52723PsGA06.A09;
                f = c52723PsGA06.A00;
                str = String.format("avc1.%02X%02X%02X", Integer.valueOf(c52723PsGA06.A0A), Integer.valueOf(c52723PsGA06.A06), Integer.valueOf(c52723PsGA06.A08));
            } else {
                str = null;
                i = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                i6 = -1;
                i7 = -1;
                i8 = 16;
                f = 1.0f;
            }
            C53510QKv c53510QKv = new C53510QKv();
            c53510QKv.A0B = arrayListA0t;
            c53510QKv.A08 = iA0B;
            c53510QKv.A09 = i;
            c53510QKv.A06 = i2;
            c53510QKv.A02 = i3;
            c53510QKv.A01 = i4;
            c53510QKv.A04 = i5;
            c53510QKv.A03 = i6;
            c53510QKv.A05 = i7;
            c53510QKv.A07 = i8;
            c53510QKv.A00 = f;
            c53510QKv.A0A = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c53510QKv;
        } catch (ArrayIndexOutOfBoundsException e) {
            throw AbstractC50864Ofz.A0Y("Error parsing AVC config", e);
        }
    }
}
