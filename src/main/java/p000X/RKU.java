package p000X;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class RKU implements Iterable, Serializable {
    public static final RKU A00;
    public int zzc = 0;

    static {
        byte[] bArr = AbstractC53351QDh.A05;
        PMQ pmq = new PMQ();
        pmq.zza = bArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = pmq;
    }

    public static int A00(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            throw AbstractC50865Og0.A0k(i);
        }
        if (i2 < i) {
            throw AbstractC50864Ofz.A0r("Beginning index larger than ending index: ", ", ", i, i2);
        }
        throw AbstractC50864Ofz.A0r("End index: ", " >= ", i2, i3);
    }

    public static PMQ A01(byte[] bArr, int i) {
        A00(0, i, bArr.length);
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        PMQ pmq = new PMQ();
        pmq.zza = bArr2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pmq;
    }

    public static String A02(RKU rku) {
        int i;
        String str;
        StringBuilder sbA0l = AnonymousClass001.A0l(rku.A03());
        for (int i2 = 0; i2 < rku.A03(); i2++) {
            PMQ pmq = (PMQ) rku;
            if (pmq instanceof PMP) {
                PMP pmp = (PMP) pmq;
                int i3 = pmp.zzd;
                if (((i3 - (i2 + 1)) | i2) < 0) {
                    if (i2 < 0) {
                        throw AbstractC50866Og1.A0e(i2);
                    }
                    throw AbstractC50866Og1.A0f(i2, i3);
                }
                i = pmp.zza[pmp.zzc + i2];
            } else {
                i = pmq.zza[i2];
            }
            if (i == 34) {
                str = "\\\"";
            } else if (i == 39) {
                str = "\\'";
            } else if (i != 92) {
                switch (i) {
                    case 7:
                        str = "\\a";
                        break;
                    case 8:
                        str = "\\b";
                        break;
                    case 9:
                        str = "\\t";
                        break;
                    case 10:
                        str = "\\n";
                        break;
                    case 11:
                        str = "\\v";
                        break;
                    case 12:
                        str = "\\f";
                        break;
                    case 13:
                        str = "\\r";
                        break;
                    default:
                        if (i < 32 || i > 126) {
                            AbstractC50867Og2.A13(sbA0l, i);
                            i = (i & 7) + 48;
                        }
                        sbA0l.append((char) i);
                        continue;
                        break;
                }
            } else {
                str = "\\\\";
            }
            sbA0l.append(str);
        }
        return sbA0l.toString();
    }

    public int A03() {
        PMQ pmq = (PMQ) this;
        return pmq instanceof PMP ? ((PMP) pmq).zzd : pmq.zza.length;
    }

    public RKU A04(int i, int i2) {
        PMQ pmq = (PMQ) this;
        int iA00 = A00(i, i2, pmq.A03());
        if (iA00 == 0) {
            return A00;
        }
        byte[] bArr = pmq.zza;
        int iA06 = pmq.A06() + i;
        PMP pmp = new PMP();
        if (bArr == null) {
            throw null;
        }
        pmp.zza = bArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00(iA06, iA06 + iA00, bArr.length);
        pmp.zzc = iA06;
        pmp.zzd = iA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pmp;
    }

    public final byte[] A05() {
        int iA03 = A03();
        if (iA03 == 0) {
            return AbstractC53351QDh.A05;
        }
        byte[] bArr = new byte[iA03];
        PMQ pmq = (PMQ) this;
        if (!(pmq instanceof PMP)) {
            System.arraycopy(pmq.zza, 0, bArr, 0, iA03);
            return bArr;
        }
        PMP pmp = (PMP) pmq;
        System.arraycopy(pmp.zza, pmp.zzc, bArr, 0, iA03);
        return bArr;
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int i = this.zzc;
        if (i != 0) {
            return i;
        }
        int iA03 = A03();
        int i2 = iA03;
        PMQ pmq = (PMQ) this;
        int iA06 = pmq.A06();
        Charset charset = AbstractC53351QDh.A02;
        for (int i3 = iA06; i3 < iA06 + iA03; i3++) {
            i2 = (i2 * 31) + pmq.zza[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.zzc = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new RXO(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iA03 = A03();
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", hexString, Integer.valueOf(iA03), iA03 <= 50 ? A02(this) : A02(A04(0, 47)).concat("..."));
    }
}
