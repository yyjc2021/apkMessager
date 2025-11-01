package p000X;

import android.text.InputFilter;
import android.text.Spanned;
import java.util.regex.Pattern;

/* loaded from: classes5.dex */
public final class A7Z implements InputFilter {
    public final Pattern A00;

    public A7Z() {
        Pattern patternCompile = Pattern.compile(".*(\\ud83d\\udd95|\\ud83d\\udd95\\ud83c\\udffb|\\ud83d\\udd95\\ud83c\\udffc|\\ud83d\\udd95\\ud83c\\udffd|\\ud83d\\udd95\\ud83c\\udffe|\\ud83d\\udd95\\ud83c\\udfff|\\ud83e\\udd2c|\\ud83d\\udca9|\\ud83c\\udf7a|\\ud83c\\udf7b|\\ud83e\\udd42|\\ud83c\\udf77|\\ud83e\\udd43|\\ud83c\\udf78|\\ud83c\\udf79|\\ud83c\\udf7e|\\ud83d\\udd2b|\\ud83d\\udca3|\\ud83d\\udd2a|\\ud83d\\udde1|\\ud83d\\udeac|\\ud83d\\udc8a|\\ud83d\\udc89)+.*");
        C24750yX.A0C(patternCompile);
        this.A00 = patternCompile;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        C24750yX.A0G(charSequence, 0);
        if (this.A00.matcher(charSequence.subSequence(i, i2)).matches()) {
            return "";
        }
        return null;
    }
}
