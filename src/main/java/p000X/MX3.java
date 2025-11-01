package p000X;

import android.text.SpannableString;
import java.util.List;

/* loaded from: classes9.dex */
public class MX3 {
    public CharSequence A00;
    public List A01;

    public SpannableString A00(OVA ova) {
        SpannableString spannableString = new SpannableString(this.A00);
        for (MT8 mt8 : this.A01) {
            int i = mt8.A01;
            if (i >= 0) {
                spannableString.setSpan(new C44999LIu(mt8, ova, mt8.A02), i, i + mt8.A00, 33);
            }
        }
        return spannableString;
    }
}
