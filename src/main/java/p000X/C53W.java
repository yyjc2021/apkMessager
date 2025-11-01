package p000X;

import java.util.Locale;
import java.util.Map;

/* renamed from: X.53W */
/* loaded from: classes4.dex */
public abstract class C53W {
    public static final Map A00 = AbstractC93754aD.A0y("glb", "model/gltf-binary", C18N.A17("mkv", "video/x-matroska"));

    public static final String A00(String str) {
        C24750yX.A0G(str, 0);
        int length = str.length() - 1;
        int iA05 = AbstractC18130li.A05(str, '.', length);
        if (iA05 < 0 || iA05 == length) {
            return null;
        }
        String strSubstring = str.substring(iA05 + 1);
        C24750yX.A0C(strSubstring);
        Locale locale = Locale.US;
        C24750yX.A0D(locale);
        String lowerCase = strSubstring.toLowerCase(locale);
        C24750yX.A0C(lowerCase);
        String str2 = (String) C53X.A01.get(lowerCase);
        if (str2 != null) {
            return str2;
        }
        String mimeTypeFromExtension = C53X.A00.getMimeTypeFromExtension(lowerCase);
        return mimeTypeFromExtension == null ? AbstractC93744aC.A0t(lowerCase, A00) : mimeTypeFromExtension;
    }
}
