package p000X;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.OmL */
/* loaded from: classes10.dex */
public abstract class AbstractC51192OmL implements Iterable, Serializable {
    public static final AbstractC51192OmL A00 = new C51193OmM(AbstractC53355QDl.A05);
    public static final InterfaceC55760Ro4 A01;
    public static final long serialVersionUID = 1;
    public int hash = 0;

    static {
        A01 = (AbstractC53337QCt.A00 == null || AbstractC53337QCt.A01) ? new RFK() : new C51194OmN();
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

    public static C51193OmM A01(byte[] bytes, int offset, int size) {
        A00(offset, offset + size, bytes.length);
        return new C51193OmM(A01.AIf(bytes, offset, size));
    }

    public int A02() {
        C51193OmM c51193OmM = (C51193OmM) this;
        return c51193OmM instanceof PTN ? ((PTN) c51193OmM).bytesLength : c51193OmM.bytes.length;
    }

    public AbstractC51192OmL A03(int i) {
        C51193OmM c51193OmM = (C51193OmM) this;
        int iA00 = A00(0, i, c51193OmM.A02());
        if (iA00 == 0) {
            return A00;
        }
        byte[] bArr = c51193OmM.bytes;
        int iA06 = c51193OmM.A06();
        PTN ptn = new PTN(bArr);
        A00(iA06, iA06 + iA00, bArr.length);
        ptn.bytesOffset = iA06;
        ptn.bytesLength = iA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ptn;
    }

    public final String A04() {
        Charset charset = AbstractC53355QDl.A04;
        if (A02() == 0) {
            return "";
        }
        C51193OmM c51193OmM = (C51193OmM) this;
        return AbstractC50863Ofy.A0v(charset, c51193OmM.bytes, c51193OmM.A06(), c51193OmM.A02());
    }

    public final byte[] A05() {
        int iA02 = A02();
        if (iA02 == 0) {
            return AbstractC53355QDl.A05;
        }
        byte[] bArr = new byte[iA02];
        C51193OmM c51193OmM = (C51193OmM) this;
        if (!(c51193OmM instanceof PTN)) {
            System.arraycopy(c51193OmM.bytes, 0, bArr, 0, iA02);
            return bArr;
        }
        PTN ptn = (PTN) c51193OmM;
        System.arraycopy(ptn.bytes, ptn.bytesOffset, bArr, 0, iA02);
        return bArr;
    }

    public abstract boolean equals(Object o);

    public final int hashCode() {
        int i = this.hash;
        if (i != 0) {
            return i;
        }
        int iA02 = A02();
        C51193OmM c51193OmM = (C51193OmM) this;
        byte[] bArr = c51193OmM.bytes;
        int iA06 = c51193OmM.A06();
        int i2 = iA02;
        Charset charset = AbstractC53355QDl.A04;
        for (int i3 = iA06; i3 < iA06 + iA02; i3++) {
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
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", hexString, Integer.valueOf(iA02), iA02 <= 50 ? QAP.A00(this) : AbstractC10760Rg.A0Z(QAP.A00(A03(47)), "..."));
    }
}
