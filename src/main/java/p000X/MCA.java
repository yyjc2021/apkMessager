package p000X;

import java.util.Arrays;

/* loaded from: classes9.dex */
public final class MCA extends O6K {
    public RKU A00;

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        RKU rku;
        RKU rku2;
        O6K o6k = (O6K) obj;
        int iA01 = o6k.A01();
        int iA03 = 2;
        return (2 == iA01 && (iA03 = (rku = this.A00).A03()) == (iA01 = (rku2 = ((MCA) o6k).A00).A03())) ? NB8.A00.compare(rku.A05(), rku2.A05()) : iA03 - iA01;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.A00.equals(((MCA) obj).A00);
    }

    public final int hashCode() {
        return AbstractC93744aC.A03(AbstractC22354AkF.A0s(), this.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        NGY ngy;
        int i;
        boolean z;
        MC8 mc8 = (MC8) AbstractC48239Mxg.A00;
        AbstractC48239Mxg mc7 = mc8.A02;
        if (mc7 == null) {
            NGY ngy2 = mc8.A00;
            int i2 = 0;
            while (true) {
                char[] cArr = ngy2.A07;
                int length = cArr.length;
                if (i2 >= length) {
                    ngy = ngy2;
                    break;
                }
                char c = cArr[i2];
                if (c < 'a' || c > 'z') {
                    i2++;
                } else {
                    int i3 = 0;
                    while (true) {
                        i = 65;
                        if (i3 >= length) {
                            z = false;
                            break;
                        }
                        char c2 = cArr[i3];
                        if (c2 >= 'A' && c2 <= 'Z') {
                            z = true;
                            break;
                        }
                        i3++;
                    }
                    if (!(!z)) {
                        throw AnonymousClass001.A0P("Cannot call upperCase() on a mixed-case alphabet");
                    }
                    char[] cArr2 = new char[length];
                    for (int i4 = 0; i4 < length; i4++) {
                        char c3 = cArr[i4];
                        if (c3 >= 97 && c3 <= 122) {
                            c3 ^= 32;
                        }
                        cArr2[i4] = (char) c3;
                    }
                    ngy = new NGY(ngy2.A04.concat(".upperCase()"), cArr2);
                    if (ngy2.A05 && !ngy.A05) {
                        byte[] bArr = ngy.A06;
                        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                        do {
                            int i5 = i | 32;
                            byte b = bArr[i];
                            byte b2 = bArr[i5];
                            if (b == -1) {
                                bArrCopyOf[i] = b2;
                            } else {
                                char c4 = (char) i;
                                char c5 = (char) i5;
                                if (b2 != -1) {
                                    throw AnonymousClass001.A0P(AbstractC47423Mht.A00(AbstractC76793hO.A00(271), Character.valueOf(c4), Character.valueOf(c5)));
                                }
                                bArrCopyOf[i5] = b;
                            }
                            i++;
                        } while (i <= 90);
                        ngy = new NGY(ngy.A04.concat(AbstractC76793hO.A00(248)), bArrCopyOf, ngy.A07, true);
                    }
                }
            }
            if (ngy == ngy2) {
                mc7 = mc8;
            } else {
                Character ch = mc8.A01;
                if (mc8 instanceof MC6) {
                    mc7 = new MC6(ngy, ch);
                    if (ngy.A07.length != 64) {
                        throw new IllegalArgumentException();
                    }
                } else {
                    mc7 = mc8 instanceof MC7 ? new MC7(ngy) : new MC8(ngy, ch);
                }
            }
            mc8.A02 = mc7;
        }
        return AbstractC10760Rg.A0k("h'", AbstractC44814L6t.A0o(mc7, this.A00), "'");
    }
}
