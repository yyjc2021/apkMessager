package p000X;

import android.net.Uri;

/* renamed from: X.9mc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC204179mc {
    public static final String A00(String str, String str2) {
        C24750yX.A0G(str, 0);
        String strEncode = Uri.encode(str);
        String strEncode2 = Uri.encode(str2);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("safety_interventions_prefs_");
        sbA0k.append(strEncode);
        sbA0k.append('_');
        sbA0k.append(strEncode2);
        return AnonymousClass001.A0e("_dismiss_counter", sbA0k);
    }
}
