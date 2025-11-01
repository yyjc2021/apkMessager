package p000X;

import android.content.res.Resources;

/* renamed from: X.EMv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC30432EMv {
    public static final String A00(Resources resources, CharSequence charSequence, String str, boolean z) {
        C24750yX.A0G(resources, 0);
        if (z && (str == null || AbstractC18130li.A0Q(str))) {
            return null;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (z) {
            sbA0k.append(resources.getString(2132035090));
        }
        sbA0k.append(str);
        if (charSequence != null) {
            sbA0k.append(resources.getString(2132022100));
            sbA0k.append(resources.getString(2132035091));
            sbA0k.append(resources.getString(2132022100));
            sbA0k.append(charSequence);
        }
        return sbA0k.toString();
    }
}
