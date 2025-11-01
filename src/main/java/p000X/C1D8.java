package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Locale;

/* renamed from: X.1D8 */
/* loaded from: classes2.dex */
public final class C1D8 {
    public final FbSharedPreferences A00;
    public final C1D3 A01;

    public C1D8(C1D3 c1d3, FbSharedPreferences fbSharedPreferences) {
        C24750yX.A0G(fbSharedPreferences, 1);
        C24750yX.A0G(c1d3, 2);
        this.A00 = fbSharedPreferences;
        this.A01 = c1d3;
    }

    public Locale A00() {
        String strBGH = this.A00.BGH(C1D9.A00);
        if (strBGH == null) {
            strBGH = "device";
        }
        if (!strBGH.equals("device")) {
            Locale localeA00 = C05D.A00(strBGH);
            return AbstractC29281Ij.A0A(localeA00.getCountry()) ? new Locale(localeA00.getLanguage(), Locale.getDefault().getCountry()) : localeA00;
        }
        Locale locale = Locale.getDefault();
        C24750yX.A0C(locale);
        return "my_ZG".equals(locale.toString()) ? new Locale("qz", "ZG") : locale;
    }
}
