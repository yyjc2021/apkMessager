package p000X;

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.9jH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC202609jH {
    public static final SpannableStringBuilder A00(Integer num, String str, String str2, int i) {
        List listA0t;
        C24750yX.A0G(str, 0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        List listA0x = AbstractC93744aC.A0x(str, " ", 0);
        if (listA0x.isEmpty()) {
            listA0t = C17700kr.A00;
        } else {
            ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
            while (listIteratorA0z.hasPrevious()) {
                if (C18P.A09(listIteratorA0z) != 0) {
                    listA0t = C18P.A0t(listA0x, listIteratorA0z);
                    break;
                }
            }
            listA0t = C17700kr.A00;
        }
        String[] strArrA1b = C18N.A1b(listA0t, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int length = strArrA1b.length;
        for (int i2 = 0; i2 < length; i2++) {
            SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(strArrA1b[i2]);
            if (i2 != length - 1) {
                spannableStringBuilderA0A.append(' ');
            }
            C7C2 c7c2 = new C7C2(i);
            AbstractC165607oQ.A1H(spannableStringBuilderA0A, c7c2, 0, 33);
            arrayListA0t.add(c7c2);
            spannableStringBuilder.append((CharSequence) spannableStringBuilderA0A);
        }
        C200209db c200209db = new C200209db();
        c200209db.A01 = str2;
        c200209db.A00 = num;
        c200209db.A02 = arrayListA0t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165607oQ.A1H(spannableStringBuilder, c200209db, 0, 33);
        return spannableStringBuilder;
    }
}
