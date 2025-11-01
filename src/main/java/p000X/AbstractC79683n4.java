package p000X;

import android.content.Context;
import android.content.res.TypedArray;

/* renamed from: X.3n4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC79683n4 {
    public static final CharSequence A00(Context context, CharSequence charSequence) {
        C24750yX.A0G(context, 0);
        if (charSequence == null || charSequence.length() == 0 || charSequence.charAt(0) != '@') {
            return charSequence;
        }
        try {
            String strSubstring = charSequence.toString().substring(1);
            C24750yX.A0C(strSubstring);
            charSequence = context.getText(Integer.parseInt(strSubstring));
            return charSequence;
        } catch (Exception e) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Error getting text for resourceId '");
            sbA0k.append((Object) charSequence);
            C18960nH.A0J("ResourceUtils", AnonymousClass001.A0e("'.", sbA0k), e);
            return charSequence;
        }
    }

    public static final String A01(Context context, TypedArray typedArray, int i) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(typedArray, 1);
        int resourceId = typedArray.getResourceId(i, 0);
        return resourceId != 0 ? context.getString(resourceId) : typedArray.getNonResourceString(i);
    }
}
