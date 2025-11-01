package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import com.facebook.orca.R;

/* renamed from: X.1rx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C41611rx {
    public static final int[] A00 = {R.attr._name_removed__res_0x7f040423};

    public final int A00(Context context) {
        return A03(context, EnumC41571rt.A29);
    }

    public final int A01(Context context) {
        return A03(context, EnumC41571rt.A07);
    }

    public final int A02(Context context) {
        return A03(context, EnumC41571rt.A1X);
    }

    public int A03(Context context, EnumC41571rt enumC41571rt) {
        int color;
        if (context == null) {
            return enumC41571rt.lightModeFallBackColorInt;
        }
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{enumC41571rt.attr});
                color = typedArrayObtainStyledAttributes.getColor(0, enumC41571rt.lightModeFallBackColorInt);
            } catch (Resources.NotFoundException unused) {
                color = enumC41571rt.lightModeFallBackColorInt;
                if (typedArrayObtainStyledAttributes == null) {
                    return color;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            return color;
        } catch (Throwable th) {
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
            throw th;
        }
    }
}
