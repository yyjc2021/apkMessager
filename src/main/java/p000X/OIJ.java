package p000X;

import java.util.Collection;
import java.util.Iterator;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* loaded from: classes9.dex */
public final class OIJ implements C47R {
    public static final OIJ A00 = new OIJ();
    public static final SerialDescriptor A01 = new C5IX("X.06s", C5IW.A00);

    /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long A00(String str) {
        int i;
        int length = str.length();
        if (length > 0) {
            i = AbstractC18130li.A04("+-", str.charAt(0), 0) < 0 ? 0 : 1;
        }
        if (length - i > 16) {
            Iterable c066307b = new C066307b(i, length - 1);
            if (!(c066307b instanceof Collection) || !((Collection) c066307b).isEmpty()) {
                Iterator it = c066307b.iterator();
                while (it.hasNext()) {
                    char cCharAt = str.charAt(AbstractC22352AkD.A03(it));
                    if ('0' > cCharAt || cCharAt >= ':') {
                    }
                }
            }
            return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
        if (C24750yX.A0W("+", 1, str)) {
            str = AbstractC93734aB.A18(str, 1 > length ? length : 1);
        }
        return Long.parseLong(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // p000X.C4DL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        int i;
        boolean z;
        C06q c06q;
        long jA03;
        C24750yX.A0G(decoder, 0);
        String strANC = decoder.ANC();
        C24750yX.A0G(strANC, 0);
        try {
            int length = strANC.length();
            if (length == 0) {
                throw AnonymousClass001.A0L("The string is empty");
            }
            long jA06 = 0;
            char cCharAt = strANC.charAt(0);
            if (cCharAt != '+') {
                i = cCharAt == '-' ? 1 : 0;
            }
            C06q c06q2 = null;
            if (i == 0 || length <= 0) {
                z = false;
            } else {
                z = true;
                if (strANC.charAt(0) != '-') {
                }
            }
            if (length <= i) {
                throw AnonymousClass001.A0L("No components");
            }
            if (strANC.charAt(i) != 'P') {
                throw new IllegalArgumentException();
            }
            int i2 = i + 1;
            if (i2 == length) {
                throw new IllegalArgumentException();
            }
            boolean z2 = false;
            while (i2 < length) {
                if (strANC.charAt(i2) != 'T') {
                    int i3 = i2;
                    while (i3 < length) {
                        char cCharAt2 = strANC.charAt(i3);
                        if ('0' > cCharAt2 || cCharAt2 >= ':') {
                            if (!(AbstractC18130li.A04("+-.", cCharAt2, 0) >= 0)) {
                                break;
                            }
                        }
                        i3++;
                    }
                    String strA05 = C24750yX.A05(strANC, i2, i3);
                    if (strA05.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int length2 = i2 + strA05.length();
                    if (length2 < 0 || length2 >= length) {
                        throw AbstractC10760Rg.A04("Missing unit for value ", strA05);
                    }
                    char cCharAt3 = strANC.charAt(length2);
                    i2 = length2 + 1;
                    if (z2) {
                        if (cCharAt3 == 'H') {
                            c06q = C06q.A03;
                        } else if (cCharAt3 == 'M') {
                            c06q = C06q.A06;
                        } else {
                            if (cCharAt3 != 'S') {
                                throw AnonymousClass001.A0L(AbstractC10760Rg.A0M("Invalid duration ISO time unit: ", cCharAt3));
                            }
                            c06q = C06q.A08;
                        }
                    } else {
                        if (cCharAt3 != 'D') {
                            throw AnonymousClass001.A0L(AbstractC10760Rg.A0M("Invalid or unsupported duration ISO non-time unit: ", cCharAt3));
                        }
                        c06q = C06q.A02;
                    }
                    if (c06q2 != null && c06q2.compareTo(c06q) <= 0) {
                        throw AnonymousClass001.A0L("Unexpected order of duration components");
                    }
                    int iA04 = AbstractC18130li.A04(strA05, '.', 0);
                    if (c06q != C06q.A08 || iA04 <= 0) {
                        jA03 = AbstractC065506r.A03(c06q, A00(strA05));
                    } else {
                        jA06 = C065606s.A06(jA06, AbstractC065506r.A03(c06q, A00(C24750yX.A05(strA05, 0, iA04))));
                        jA03 = AbstractC065506r.A01(c06q, Double.parseDouble(AbstractC93734aB.A18(strA05, iA04)));
                    }
                    jA06 = C065606s.A06(jA06, jA03);
                    c06q2 = c06q;
                } else {
                    if (z2 || (i2 = i2 + 1) == length) {
                        throw new IllegalArgumentException();
                    }
                    z2 = true;
                }
            }
            if (z) {
                jA06 = ((-(jA06 >> 1)) << 1) + (((int) jA06) & 1);
            }
            return new C065606s(jA06);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(AbstractC10760Rg.A0k("Invalid ISO duration string format: '", strANC, "'."), e);
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A01;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
    
        if (r2 != false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059 A[PHI: r3
      0x0059: PHI (r3v3 boolean) = (r3v1 boolean), (r3v0 boolean) binds: [B:29:0x0082, B:18:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    @Override // p000X.InterfaceC874545e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        boolean z;
        long j = ((C065606s) obj).A00;
        StringBuilder sbA13 = ECI.A13(encoder);
        if (j < 0) {
            sbA13.append('-');
        }
        sbA13.append("PT");
        long j2 = j;
        if (j < 0) {
            j2 = ((-(j >> 1)) << 1) + (((int) j) & 1);
        }
        long jA07 = C065606s.A07(C06q.A03, j2);
        int iA00 = C065606s.A00(j2);
        int iA02 = C065606s.A02(j2);
        int iA01 = C065606s.A01(j2);
        if (C065606s.A0B(j)) {
            jA07 = 9999999999999L;
        }
        boolean z2 = true;
        boolean zA1N = AnonymousClass001.A1N((jA07 > 0L ? 1 : (jA07 == 0L ? 0 : -1)));
        if (iA02 == 0) {
            z = iA01 != 0;
        }
        if (iA00 != 0) {
            if (zA1N) {
                sbA13.append(jA07);
                sbA13.append('H');
            }
            if (z2) {
                sbA13.append(iA00);
                sbA13.append('M');
            }
            if (!z || (!zA1N && !z2)) {
                C065606s.A0A("S", sbA13, iA02, iA01, 9, true);
            }
        } else if (!z) {
            z2 = false;
            if (zA1N) {
            }
            if (z2) {
            }
            if (!z) {
                C065606s.A0A("S", sbA13, iA02, iA01, 9, true);
            }
        }
        encoder.AR9(sbA13.toString());
    }
}
