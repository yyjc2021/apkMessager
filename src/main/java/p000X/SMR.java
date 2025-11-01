package p000X;

import android.graphics.Typeface;
import android.os.Build;
import android.text.style.TextAppearanceSpan;
import android.view.View;
import java.util.Map;

/* loaded from: classes11.dex */
public final class SMR extends AbstractC58562TSq {
    public float A00;
    public TextAppearanceSpan A01;
    public View A02;
    public TEF A03;

    /* JADX WARN: Removed duplicated region for block: B:28:0x005f A[PHI: r0
      0x005f: PHI (r0v5 java.lang.Integer) = (r0v2 java.lang.Integer), (r0v10 java.lang.Integer) binds: [B:21:0x0049, B:25:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC58562TSq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TC4 A03() {
        Integer numA00;
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 29) {
            int textFontWeight = this.A01.getTextFontWeight();
            numA00 = Integer.valueOf(textFontWeight);
            if (textFontWeight == -1) {
            }
            return new TC4(numA00, z);
        }
        numA00 = null;
        TextAppearanceSpan textAppearanceSpan = this.A01;
        int textStyle = textAppearanceSpan.getTextStyle();
        if (textStyle != 0) {
            numA00 = Integer.valueOf((textStyle & 1) != 0 ? 700 : 400);
        } else {
            TEF tef = this.A03;
            if (tef == null) {
                throw AnonymousClass001.A0P("Expected non null Font Helper");
            }
            Typeface typefaceA00 = tef.A00(textAppearanceSpan);
            if (typefaceA00 != null) {
                numA00 = TRc.A00(this.A02.getContext(), typefaceA00);
            } else {
                String family = textAppearanceSpan.getFamily();
                if (family != null) {
                    Map map = TRc.A00;
                    AbstractC58562TSq.A02(map, family);
                    C40738JQh c40738JQh = (C40738JQh) map.get(family);
                    numA00 = c40738JQh == null ? null : c40738JQh.A00;
                    if (numA00 == null) {
                        z = true;
                    }
                }
            }
        }
        return new TC4(numA00, z);
    }
}
