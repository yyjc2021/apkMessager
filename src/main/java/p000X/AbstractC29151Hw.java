package p000X;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.math.RoundingMode;

/* renamed from: X.1Hw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC29151Hw {
    public static final AbstractC29151Hw A00;
    public static final AbstractC29151Hw A01;
    public static final AbstractC29151Hw A02;
    public static final AbstractC29151Hw A03;
    public static final AbstractC29151Hw A04;

    static {
        C29161Hx c29161Hx = new C29161Hx("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray());
        C1IX c1ix = new C1IX(c29161Hx, '=');
        if (c29161Hx.A07.length == 64) {
            A02 = c1ix;
            C29161Hx c29161Hx2 = new C29161Hx("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".toCharArray());
            C1IX c1ix2 = new C1IX(c29161Hx2, '=');
            if (c29161Hx2.A07.length == 64) {
                A03 = c1ix2;
                A01 = new C48A(new C29161Hx("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567".toCharArray()), '=');
                A04 = new C48A(new C29161Hx("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV".toCharArray()), '=');
                A00 = new C29221Id(new C29161Hx("base16()", "0123456789ABCDEF".toCharArray()));
                return;
            }
        }
        Preconditions.checkArgument(false);
        throw C0RU.createAndThrow();
    }

    public abstract int A00(CharSequence target, byte[] chars);

    public abstract AbstractC29151Hw A01();

    public abstract CharSequence A02(CharSequence chars);

    public String A03(byte[] bytes) {
        int length = bytes.length;
        Preconditions.checkPositionIndexes(0, length, length);
        C29161Hx c29161Hx = ((C48A) this).A00;
        StringBuilder sb = new StringBuilder(c29161Hx.A02 * AbstractC29171Hy.A02(RoundingMode.CEILING, length, c29161Hx.A01));
        try {
            A04(sb, bytes, length);
            return sb.toString();
        } catch (IOException e) {
            throw AnonymousClass001.A0J(e);
        }
    }

    public abstract void A04(Appendable appendable, byte[] bArr, int i);

    public final byte[] A05(CharSequence chars) {
        try {
            int length = (int) (((((C48A) this).A00.A00 * r4.length()) + 7) / 8);
            byte[] bArr = new byte[length];
            int iA00 = A00(A02(chars), bArr);
            if (iA00 == length) {
                return bArr;
            }
            byte[] bArr2 = new byte[iA00];
            System.arraycopy(bArr, 0, bArr2, 0, iA00);
            return bArr2;
        } catch (C3m5 e) {
            throw new IllegalArgumentException(e);
        }
    }
}
