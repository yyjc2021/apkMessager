package p000X;

import java.util.Locale;
import java.util.Random;

/* renamed from: X.5dp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C116535dp {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public static String A00(String str) {
        String str2;
        Object objA06;
        String string;
        Locale locale = Locale.ROOT;
        if (str != null) {
            str2 = "%s";
            objA06 = str;
        } else {
            str2 = "%X:%s";
            objA06 = AnonymousClass002.A06();
        }
        if (str != null) {
            string = null;
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            Random random = new Random();
            while (sbA0k.length() < 3) {
                float fNextFloat = random.nextFloat();
                sbA0k.append(C116525do.A09.charAt((int) (fNextFloat * r1.length())));
            }
            string = sbA0k.toString();
        }
        return String.format(locale, str2, objA06, string);
    }
}
