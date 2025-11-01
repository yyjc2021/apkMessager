package p000X;

/* renamed from: X.Mba, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47056Mba {
    public static final String A00(String str) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            AbstractC22364AkP.A19(str, sbA0k, i);
        }
        String string = sbA0k.toString();
        if (string.length() == 15 && !AbstractC47412Mhh.A00(string)) {
            int i2 = 48;
            do {
                String strA0M = AbstractC10760Rg.A0M(string, (char) i2);
                if (AbstractC47412Mhh.A00(strA0M)) {
                    return strA0M;
                }
                i2++;
            } while (i2 <= 57);
        }
        return str;
    }
}
