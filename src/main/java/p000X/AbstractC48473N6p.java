package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.N6p */
/* loaded from: classes9.dex */
public abstract class AbstractC48473N6p {
    public static final String[] A00 = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};

    /* JADX WARN: Removed duplicated region for block: B:138:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Set A00(String str) {
        Character ch;
        int iA02 = AbstractC44810L6p.A02(str, 0);
        if (iA02 == 0) {
            return C18170lm.A00;
        }
        String strSubstring = str.substring(AbstractC18130li.A04(str, '(', 0) + 1, AbstractC18130li.A05(str, ')', iA02 - 1));
        ArrayList arrayListA0y = AbstractC22356AkH.A0y(strSubstring);
        C06E c06e = new C06E();
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (i2 < strSubstring.length()) {
            char cCharAt = strSubstring.charAt(i2);
            int i4 = i3 + 1;
            if (cCharAt == '\"' || cCharAt == '\'') {
                if (c06e.isEmpty()) {
                    c06e.addFirst(Character.valueOf(cCharAt));
                } else {
                    Character ch2 = (Character) c06e.A0Q();
                    if (ch2 != null && ch2.charValue() == cCharAt) {
                        AbstractC11850Vz.A03(c06e);
                    }
                }
            } else if (cCharAt != ',') {
                if (cCharAt != '[') {
                    if (cCharAt != ']') {
                        if (cCharAt != '`') {
                        }
                    } else if (c06e.isEmpty() || (ch = (Character) c06e.A0Q()) == null || ch.charValue() != '[') {
                    }
                } else if (c06e.isEmpty()) {
                }
            } else if (c06e.isEmpty()) {
                String strA05 = C24750yX.A05(strSubstring, i + 1, i3);
                int iA03 = AbstractC44810L6p.A03(strA05, 1);
                int i5 = 0;
                boolean z = false;
                while (i5 <= iA03) {
                    int i6 = iA03;
                    if (!z) {
                        i6 = i5;
                    }
                    boolean zA1K = AbstractC93764aE.A1K(strA05, i6);
                    if (z) {
                        if (!zA1K) {
                            break;
                        }
                        iA03--;
                    } else if (zA1K) {
                        i5++;
                    } else {
                        z = true;
                    }
                }
                arrayListA0y.add(AbstractC93754aD.A0o(iA03, i5, strA05));
                i = i3;
            }
            i2++;
            i3 = i4;
        }
        C18N.A1L(AbstractC18130li.A0A(AbstractC93734aB.A18(strSubstring, i + 1)), arrayListA0y);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = arrayListA0y.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String str2 = (String) next;
            String[] strArr = A00;
            int i7 = 0;
            while (true) {
                if (AbstractC18140lj.A0d(str2, strArr[i7], false)) {
                    arrayListA0t.add(next);
                    break;
                }
                i7++;
                if (i7 < 9) {
                }
            }
        }
        return AbstractC12100Xa.A0x(arrayListA0t);
    }
}
