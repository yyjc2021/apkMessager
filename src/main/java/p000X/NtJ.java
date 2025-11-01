package p000X;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NtJ implements OU4 {
    public final C46837MSc A00;
    public final List A01 = AbstractC16250gj.A1H(1, AbstractC22354AkF.A0s(), AbstractC165607oQ.A11(), 4);
    public final List A02 = AbstractC16250gj.A1H(5500, 5500, 13000, 13000);

    public NtJ() {
        C46837MSc c46837MSc = new C46837MSc();
        c46837MSc.A00 = 128;
        c46837MSc.A02 = true;
        c46837MSc.A01 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c46837MSc;
    }

    @Override // p000X.OU4
    public List DFO(String str) {
        int i;
        int length;
        String strA04 = str;
        if (AbstractC44810L6p.A02(strA04, 0) == 0) {
            return C17700kr.A00;
        }
        C46837MSc c46837MSc = this.A00;
        if (c46837MSc.A02) {
            strA04 = C24750yX.A04(strA04);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Charset charset = AnonymousClass062.A05;
        int length2 = AbstractC93744aC.A1Z("^", charset).length;
        int iCharCount = 0;
        AbstractC22356AkH.A1V(0, Integer.valueOf(length2), arrayListA0t);
        sbA0k.append("^");
        while (iCharCount < strA04.length() && arrayListA0t.size() + 1 < c46837MSc.A00) {
            int iCodePointAt = strA04.codePointAt(iCharCount);
            boolean zIsLetter = Character.isLetter(iCodePointAt);
            boolean zIsWhitespace = Character.isWhitespace(iCodePointAt);
            if (!c46837MSc.A01 || zIsLetter || zIsWhitespace) {
                char[] chars = Character.toChars(iCodePointAt);
                C24750yX.A0F(chars);
                String str2 = new String(chars);
                length = AbstractC93744aC.A1Z(str2, charset).length;
                AbstractC22356AkH.A1V(Integer.valueOf(length2), Integer.valueOf(length), arrayListA0t);
                sbA0k.append(str2);
            } else {
                length = AbstractC93744aC.A1Z(" ", charset).length;
                AbstractC22356AkH.A1V(Integer.valueOf(length2), Integer.valueOf(length), arrayListA0t);
                sbA0k.append(' ');
            }
            length2 += length;
            iCharCount += Character.charCount(iCodePointAt);
        }
        AbstractC22356AkH.A1V(Integer.valueOf(length2), Integer.valueOf(AbstractC93744aC.A1Z("$", charset).length), arrayListA0t);
        sbA0k.append("$");
        String strA03 = C24750yX.A03(sbA0k);
        int size = arrayListA0t.size();
        List list = this.A01;
        int size2 = list.size() * size;
        ArrayList arrayListA0u = AnonymousClass001.A0u(size2);
        for (int i2 = 0; i2 < size2; i2++) {
            arrayListA0u.add(MjO.A00);
        }
        Iterator it = list.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            int i4 = i3 + 1;
            int iA08 = C18P.A08(it);
            long jA06 = AbstractC93754aD.A06(this.A02, i3);
            for (int i5 = 0; i5 < size; i5++) {
                int iMin = Math.min(i5 + iA08, size);
                int iA01 = 0;
                for (int i6 = i5; i6 < iMin; i6++) {
                    iA01 += AnonymousClass001.A01(((C03R) arrayListA0t.get(i6)).second);
                }
                byte[] bArrA1Z = AbstractC93744aC.A1Z(AbstractC93734aB.A18(strA03, i5), charset);
                int i7 = iA01 & (-8);
                long j = 10911 ^ (iA01 * (-4132994306676758123L));
                C09710Mg c09710MgA08 = AbstractC066207a.A08(AbstractC066207a.A09(0, i7), 8);
                int i8 = c09710MgA08.A00;
                int i9 = c09710MgA08.A01;
                int i10 = c09710MgA08.A02;
                if (i10 <= 0 ? !(i10 >= 0 || i9 > i8) : i8 <= i9) {
                    do {
                        long j2 = 0;
                        int i11 = 0;
                        do {
                            j2 |= (bArrA1Z[i8 + i11] & 255) << (i11 * 8);
                            i11++;
                        } while (i11 < 8);
                        long j3 = j2 * (-4132994306676758123L);
                        j = (j ^ ((j3 ^ (j3 >>> 47)) * (-4132994306676758123L))) * (-4132994306676758123L);
                        i = i8;
                        i8 += i10;
                    } while (i != i9);
                }
                int i12 = iA01 & 7;
                if (i12 != 0) {
                    byte[] bArrA0Q = C14O.A0Q(bArrA1Z, i7, iA01);
                    long j4 = 0;
                    for (int i13 = 0; i13 < i12; i13++) {
                        j4 |= (bArrA0Q[i13] & 255) << (i13 * 8);
                    }
                    j = (j4 ^ j) * (-4132994306676758123L);
                }
                long j5 = (j ^ (j >>> 47)) * (-4132994306676758123L);
                long j6 = j5 ^ (j5 >>> 47);
                int i14 = (i3 * size) + i5;
                long j7 = jA06;
                if (jA06 < 0) {
                    if ((j6 ^ Long.MIN_VALUE) >= (Long.MIN_VALUE ^ jA06)) {
                        j6 -= j7;
                    }
                } else if (j6 >= 0) {
                    j6 %= jA06;
                } else {
                    j6 -= (((j6 >>> 1) / jA06) << 1) * jA06;
                    if ((j6 ^ Long.MIN_VALUE) < (Long.MIN_VALUE ^ jA06)) {
                        j7 = 0;
                    }
                    j6 -= j7;
                }
                arrayListA0u.set(i14, new C46105LqR(0, 0, "", j6 + 1));
            }
            i3 = i4;
        }
        return arrayListA0u;
    }
}
