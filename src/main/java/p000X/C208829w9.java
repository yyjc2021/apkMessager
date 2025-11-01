package p000X;

import android.content.Context;

/* renamed from: X.9w9 */
/* loaded from: classes5.dex */
public final class C208829w9 {
    public final C273418w A00 = C273518x.A00(16469);

    public final String A00(Context context, String str) {
        Character chValueOf;
        String string = null;
        if (str == null || AbstractC18130li.A0Q(str)) {
            return null;
        }
        String strA14 = AbstractC165627oS.A14(context, "", 2132023149);
        if (strA14.length() != 0 && (chValueOf = Character.valueOf(strA14.charAt(0))) != null) {
            string = chValueOf.toString();
        }
        String strA0Z = "AI generated sticker";
        if (!str.equals("AI generated sticker")) {
            if (string != null) {
                str = AbstractC18140lj.A0Y(str, string, "");
            }
            String strA0r = AbstractC93744aC.A0r(str);
            C0M4 c0m4 = this.A00.A00;
            String strA1B = AbstractC93734aB.A1B(AbstractC165637oT.A0y(c0m4), strA0r);
            String upperCase = C24750yX.A05(strA1B, 0, 1).toUpperCase(AbstractC165637oT.A0y(c0m4));
            C24750yX.A0C(upperCase);
            strA0Z = AbstractC10760Rg.A0Z(upperCase, AbstractC93734aB.A18(strA1B, 1));
        }
        return C18O.A0f(context, strA0Z, 2132023149);
    }
}
