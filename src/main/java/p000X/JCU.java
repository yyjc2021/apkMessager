package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;

/* loaded from: classes8.dex */
public abstract class JCU {
    public static final boolean A00(Context context, int[] iArr) {
        boolean z = false;
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
            z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        } catch (Resources.NotFoundException unused) {
            if (typedArrayObtainStyledAttributes != null) {
            }
        } catch (Throwable th) {
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
            throw th;
        }
        typedArrayObtainStyledAttributes.recycle();
        return z;
    }
}
