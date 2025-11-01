package p000X;

import java.util.Locale;

/* renamed from: X.0mA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18390mA {
    public final Integer A00() {
        Locale locale = Locale.getDefault();
        C24750yX.A0C(locale);
        String country = locale.getCountry();
        C24750yX.A0C(country);
        return ("US".equals(country) || "LR".equals(country) || "GB".equals(country) || "MM".equals(country)) ? C0RG.A01 : C0RG.A00;
    }
}
