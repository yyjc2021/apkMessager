package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;

/* renamed from: X.5vO */
/* loaded from: classes4.dex */
public abstract class AbstractC125445vO {
    public static final ColorStateList A00(Context context, TypedArray typedArray, int i) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(typedArray, 1);
        int resourceId = typedArray.getResourceId(i, 0);
        return resourceId == 0 ? typedArray.getColorStateList(i) : AbstractC08530Ft.A02(context, resourceId);
    }
}
