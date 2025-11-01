package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.8uR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188408uR {
    public static final C188408uR A00 = new C188408uR();

    public final String A00() {
        boolean zA1X = C18N.A1X(C1CO.A03(), 72341933758422963L);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        if (zA1X) {
            return C18N.A1W(fbSharedPreferences, AbstractC189088vZ.A04) ? AbstractC203899mA.A00() : "Off";
        }
        String strBGH = fbSharedPreferences.BGH(AbstractC189088vZ.A05);
        return strBGH == null ? "Off" : strBGH;
    }
}
