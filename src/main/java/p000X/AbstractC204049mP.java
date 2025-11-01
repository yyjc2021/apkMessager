package p000X;

import android.content.res.Resources;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;

/* renamed from: X.9mP */
/* loaded from: classes5.dex */
public abstract class AbstractC204049mP {
    public static final SpannableString A00(Resources resources, EnumC25927CJz enumC25927CJz, int i) {
        int i2;
        C24750yX.A0G(enumC25927CJz, 1);
        C0DK c0dk = new C0DK(resources, new SpannableStringBuilder());
        c0dk.A05(new ForegroundColorSpan(i), 18);
        int iOrdinal = enumC25927CJz.ordinal();
        if (iOrdinal == 0) {
            i2 = 2132023422;
        } else if (iOrdinal == 1) {
            i2 = 2132023421;
        } else if (iOrdinal == 2) {
            i2 = 2132024599;
        } else {
            if (iOrdinal != 3) {
                throw C18N.A16();
            }
            i2 = 2132024598;
        }
        c0dk.A03(AbstractC93744aC.A0k(resources, i2));
        c0dk.A01();
        return c0dk.A00();
    }
}
