package p000X;

import java.util.List;
import java.util.Locale;

/* renamed from: X.05D, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C05D {
    public static final Locale A01(Locale locale) {
        C24750yX.A0G(locale, 0);
        return locale.getLanguage().equals("cb") ? new Locale("ckb", locale.getCountry()) : locale;
    }

    public static final Locale A00(String str) {
        List listA07 = AbstractC29281Ij.A07(str, '_');
        if (listA07.size() == 1 && (listA07 = AbstractC29281Ij.A07(str, '-')) == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        String str2 = (String) AbstractC12100Xa.A0V(listA07);
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) AbstractC12100Xa.A0a(listA07, 1);
        if (str3 == null) {
            str3 = "";
        }
        String str4 = (String) AbstractC12100Xa.A0a(listA07, 2);
        return new Locale(str2, str3, str4 != null ? str4 : "");
    }
}
