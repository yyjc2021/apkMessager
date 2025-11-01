package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;

/* renamed from: X.22o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C464422o {
    public final InterstitialTrigger A00(String str) {
        String strSubstring;
        if (str == null) {
            return null;
        }
        int length = str.length();
        int iA07 = AbstractC18130li.A07(str, ":", length - 1);
        if (iA07 < 0) {
            return new InterstitialTrigger(C23Z.A00(str), (String) null);
        }
        String strA05 = C24750yX.A05(str, 0, iA07);
        int i = iA07 + 1;
        if (length > i) {
            strSubstring = str.substring(i);
            C24750yX.A0C(strSubstring);
        } else {
            strSubstring = "";
        }
        return new InterstitialTrigger(C23Z.A00(strA05), strSubstring);
    }
}
