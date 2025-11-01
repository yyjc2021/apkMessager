package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;

/* renamed from: X.51y */
/* loaded from: classes4.dex */
public final class C1072451y {
    public TypedValue A00;
    public final Context A01;
    public final TypedArray A02;

    public C1072451y(Context context, TypedArray typedArray) {
        this.A01 = context;
        this.A02 = typedArray;
    }

    public ColorStateList A00(int i) {
        int resourceId;
        ColorStateList colorStateListA02;
        TypedArray typedArray = this.A02;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListA02 = AbstractC08530Ft.A02(this.A01, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListA02;
    }

    public Drawable A01(int i) {
        int resourceId;
        TypedArray typedArray = this.A02;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : C1072551z.A01().A05(this.A01, resourceId);
    }

    public Drawable A02(int i) {
        int resourceId;
        Drawable drawableA06;
        TypedArray typedArray = this.A02;
        if (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) {
            return null;
        }
        AnonymousClass525 anonymousClass525A01 = AnonymousClass525.A01();
        Context context = this.A01;
        synchronized (anonymousClass525A01) {
            drawableA06 = anonymousClass525A01.A00.A06(context, resourceId, true);
        }
        return drawableA06;
    }
}
