package p000X;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class RKS implements Iterable, Serializable {
    public static final RKS A00 = new C51997PRm(AbstractC53354QDk.A05);
    public static final InterfaceC55758Ro2 A01;
    public static final long serialVersionUID = 1;
    public int hash = 0;

    static {
        A01 = (AbstractC53333QCp.A00 == null || AbstractC53333QCp.A01) ? new RF4() : new RF5();
    }

    public static int A00(int startIndex, int endIndex, int size) {
        int i = endIndex - startIndex;
        if ((startIndex | endIndex | i | (size - endIndex)) >= 0) {
            return i;
        }
        if (startIndex < 0) {
            throw AbstractC50865Og0.A0k(startIndex);
        }
        if (endIndex < startIndex) {
            throw AbstractC50864Ofz.A0r("Beginning index larger than ending index: ", ", ", startIndex, endIndex);
        }
        throw AbstractC50864Ofz.A0r("End index: ", " >= ", endIndex, size);
    }

    public static C51997PRm A01(byte[] bytes, int offset, int size) {
        A00(offset, offset + size, bytes.length);
        return new C51997PRm(A01.AIf(bytes, offset, size));
    }

    public int A02() {
        C51997PRm c51997PRm = (C51997PRm) this;
        return c51997PRm instanceof C51996PRl ? ((C51996PRl) c51997PRm).bytesLength : c51997PRm.bytes.length;
    }

    public RKS A03(int i) {
        C51997PRm c51997PRm = (C51997PRm) this;
        int iA00 = A00(0, i, c51997PRm.A02());
        if (iA00 == 0) {
            return A00;
        }
        byte[] bArr = c51997PRm.bytes;
        int iA05 = c51997PRm.A05();
        C51996PRl c51996PRl = new C51996PRl(bArr);
        A00(iA05, iA05 + iA00, bArr.length);
        c51996PRl.bytesOffset = iA05;
        c51996PRl.bytesLength = iA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51996PRl;
    }

    public final byte[] A04() {
        int iA02 = A02();
        if (iA02 == 0) {
            return AbstractC53354QDk.A05;
        }
        byte[] bArr = new byte[iA02];
        C51997PRm c51997PRm = (C51997PRm) this;
        if (!(c51997PRm instanceof C51996PRl)) {
            System.arraycopy(c51997PRm.bytes, 0, bArr, 0, iA02);
            return bArr;
        }
        C51996PRl c51996PRl = (C51996PRl) c51997PRm;
        System.arraycopy(c51996PRl.bytes, c51996PRl.bytesOffset, bArr, 0, iA02);
        return bArr;
    }

    public abstract boolean equals(Object o);

    public final int hashCode() {
        int i = this.hash;
        if (i != 0) {
            return i;
        }
        int iA02 = A02();
        C51997PRm c51997PRm = (C51997PRm) this;
        byte[] bArr = c51997PRm.bytes;
        int iA05 = c51997PRm.A05();
        int i2 = iA02;
        Charset charset = AbstractC53354QDk.A04;
        for (int i3 = iA05; i3 < iA05 + iA02; i3++) {
            i2 = (i2 * 31) + bArr[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.hash = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return new RXS(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iA02 = A02();
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", hexString, Integer.valueOf(iA02), iA02 <= 50 ? QAM.A00(this) : AbstractC10760Rg.A0Z(QAM.A00(A03(47)), "..."));
    }
}
