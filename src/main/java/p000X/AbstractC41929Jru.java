package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.ContextThemeWrapper;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Jru */
/* loaded from: classes8.dex */
public abstract class AbstractC41929Jru {
    @NeverInline
    public static final int A00(Context context, EnumC41571rt enumC41571rt) {
        int resourceId;
        boolean zA0U = C24750yX.A0U(context, enumC41571rt);
        TypedArray typedArrayObtainStyledAttributes = null;
        typedArrayObtainStyledAttributes = null;
        try {
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{enumC41571rt.attr});
                resourceId = typedArrayObtainStyledAttributes.getResourceId(zA0U ? 1 : 0, enumC41571rt.lightModeFallBackColorRes);
            } catch (Resources.NotFoundException unused) {
                resourceId = enumC41571rt.lightModeFallBackColorRes;
                if (typedArrayObtainStyledAttributes != null) {
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            return resourceId;
        } catch (Throwable th) {
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
            throw th;
        }
    }

    @NeverInline
    public static final ContextThemeWrapper A01(Context context) {
        C24750yX.A0G(context, 0);
        return new ContextThemeWrapper(context, AbstractC33391bv.A00(true));
    }

    public static final ContextThemeWrapper A02(Context context) {
        return new ContextThemeWrapper(context, AbstractC33391bv.A00(false));
    }

    @NeverInline
    public static final boolean A03(Context context) {
        C24750yX.A0G(context, 0);
        return JCU.A00(context, C41611rx.A00);
    }
}
