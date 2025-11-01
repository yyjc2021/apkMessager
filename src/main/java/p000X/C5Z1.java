package p000X;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* renamed from: X.5Z1, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5Z1 {
    public static final int[] A00 = {R.attr.theme, com.facebook.orca.R.attr._name_removed__res_0x7f040d73};
    public static final int[] A01 = {com.facebook.orca.R.attr._name_removed__res_0x7f0409b8};

    /* JADX WARN: Removed duplicated region for block: B:13:0x003b A[PHI: r1
      0x003b: PHI (r1v1 int) = (r1v0 int), (r1v2 int) binds: [B:10:0x0036, B:12:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Context A00(Context context, AttributeSet attributeSet, int i, int i2) {
        boolean z;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, A01, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (context instanceof C5Z2) {
            z = ((C5Z2) context).A00 == resourceId;
        }
        if (resourceId == 0 || z) {
            return context;
        }
        C5Z2 c5z2 = new C5Z2(context, resourceId);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, A00);
        int resourceId2 = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
        int resourceId3 = typedArrayObtainStyledAttributes2.getResourceId(1, 0);
        typedArrayObtainStyledAttributes2.recycle();
        if (resourceId2 == 0) {
            resourceId2 = resourceId3;
            if (resourceId3 != 0) {
                c5z2.getTheme().applyStyle(resourceId2, true);
            }
        }
        return c5z2;
    }
}
