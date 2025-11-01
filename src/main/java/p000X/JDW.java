package p000X;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes8.dex */
public abstract class JDW {
    public static final SpannableString A00(C1D3 c1d3, EnumC39794Iv1 enumC39794Iv1, MigColorScheme migColorScheme, String str, String str2) {
        int length;
        int iA08;
        int iBCT;
        SpannableString spannableStringA0d = AbstractC36435HSq.A0d(str2);
        if (str != null && (length = str.length()) != 0 && (iA08 = AbstractC18130li.A08(C38699IVo.A07(c1d3, str2), C38699IVo.A07(c1d3, str), 0, false)) >= 0) {
            C272118f.A01(101350);
            if (enumC39794Iv1 == EnumC39794Iv1.A04 && C18N.A1X(C1CO.A08(), 36315919877941699L)) {
                spannableStringA0d.setSpan(new ForegroundColorSpan(migColorScheme.BCT()), 0, str2.length(), 18);
                iBCT = migColorScheme.B7S();
            } else {
                iBCT = migColorScheme.BCT();
            }
            spannableStringA0d.setSpan(new ForegroundColorSpan(iBCT), iA08, length + iA08, 18);
        }
        return spannableStringA0d;
    }
}
