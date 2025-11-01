package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.155, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class AnonymousClass155 {
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AnonymousClass156 A00(String str) {
        String strA05;
        int i;
        String strSubstring;
        int length;
        String strSubstring2;
        int length2;
        C24750yX.A0G(str, 0);
        String str2 = "";
        String str3 = "";
        String str4 = "";
        int iA08 = AbstractC18130li.A0V(str, "|", false) ? AbstractC18130li.A08(str, "|", 0, false) : AbstractC18130li.A08(str, "#", 0, false);
        if (iA08 < 0) {
            strA05 = str;
        } else {
            strA05 = iA08 != 0 ? C24750yX.A05(str, 0, iA08) : "";
            String strSubstring3 = str.substring(iA08);
            C24750yX.A0C(strSubstring3);
            if (C24750yX.A0W("|", 1, strSubstring3)) {
                int length3 = strSubstring3.length();
                if (length3 == 12) {
                    String strSubstring4 = strSubstring3.substring(1);
                    C24750yX.A0C(strSubstring4);
                    int length4 = strSubstring4.length();
                    if (length4 != 0 && length4 == 11) {
                        str2 = strSubstring4;
                    }
                } else {
                    if (length3 == 23) {
                        i = 12;
                        strSubstring = strSubstring3.substring(1, 12);
                    }
                    C24750yX.A0C(strSubstring);
                    length = strSubstring.length();
                    if (length != 0) {
                        str2 = strSubstring;
                    }
                    strSubstring2 = strSubstring3.substring(i);
                    C24750yX.A0C(strSubstring2);
                    length2 = strSubstring2.length();
                    if (length2 != 0) {
                        str4 = strSubstring2;
                    }
                }
            } else if (C24750yX.A0W("#", 1, strSubstring3)) {
                int length5 = strSubstring3.length();
                if (length5 == 23) {
                    String strSubstring5 = strSubstring3.substring(1);
                    C24750yX.A0C(strSubstring5);
                    int length6 = strSubstring5.length();
                    if (length6 != 0 && !C24750yX.A0W("#", 1, strSubstring5) && length6 == 22) {
                        str3 = strSubstring5;
                    }
                } else if (length5 == 45) {
                    i = 34;
                    String strA052 = C24750yX.A05(strSubstring3, 1, 23);
                    int length7 = strA052.length();
                    if (length7 != 0 && !C24750yX.A0W("#", 1, strA052) && length7 == 22) {
                        str3 = strA052;
                    }
                    strSubstring = strSubstring3.substring(23, 34);
                    C24750yX.A0C(strSubstring);
                    length = strSubstring.length();
                    if (length != 0 && length == 11) {
                        str2 = strSubstring;
                    }
                    strSubstring2 = strSubstring3.substring(i);
                    C24750yX.A0C(strSubstring2);
                    length2 = strSubstring2.length();
                    if (length2 != 0 && length2 == 11) {
                        str4 = strSubstring2;
                    }
                }
            }
        }
        AnonymousClass156 anonymousClass156 = new AnonymousClass156();
        anonymousClass156.A02 = strA05;
        anonymousClass156.A03 = str2;
        anonymousClass156.A01 = str3;
        anonymousClass156.A00 = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return anonymousClass156;
    }
}
