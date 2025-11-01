package p000X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import com.google.common.base.Optional;
import org.webrtc.ContextUtils;

/* renamed from: X.0DE, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0DE {
    public static final int A01(Context context, int i, int i2) {
        C24750yX.A0G(context, 0);
        Optional optionalA08 = A08(context, i);
        if (!optionalA08.isPresent()) {
            return i2;
        }
        Object obj = optionalA08.get();
        C24750yX.A0C(obj);
        return ((Number) obj).intValue();
    }

    public static final int A02(Context context, int i, int i2) {
        C24750yX.A0G(context, 0);
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(i, typedValue, true) ? TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()) : i2;
    }

    public static final int A03(Context context, int i, int i2) {
        C24750yX.A0G(context, 0);
        Optional optionalA0B = A0B(context, i);
        if (!optionalA0B.isPresent()) {
            return i2;
        }
        Object obj = optionalA0B.get();
        C24750yX.A0C(obj);
        return ((Number) obj).intValue();
    }

    public static final Drawable A05(Context context, int i, int i2) throws Resources.NotFoundException {
        C24750yX.A0G(context, 0);
        Optional optionalA09 = A09(context, i);
        if (optionalA09.isPresent()) {
            Object obj = optionalA09.get();
            C24750yX.A0F(obj);
            return (Drawable) obj;
        }
        Drawable drawable = context.getResources().getDrawable(i2);
        C24750yX.A0F(drawable);
        return drawable;
    }

    public static final ContextThemeWrapper A06(Context context, int i, int i2) {
        C24750yX.A0G(context, 0);
        return new ContextThemeWrapper(context, A03(context, i, i2));
    }

    public static final Optional A09(Context context, int i) {
        C24750yX.A0G(context, 0);
        Resources resources = context.getResources();
        Optional optionalA0B = A0B(context, i);
        if (!optionalA0B.isPresent()) {
            return Optional.absent();
        }
        Object obj = optionalA0B.get();
        C24750yX.A0C(obj);
        return Optional.m407of(resources.getDrawable(((Number) obj).intValue()));
    }

    public static final float A00(Context context) {
        Object objMo10or = A07(context).mo10or(Float.valueOf(0.5f));
        C24750yX.A0C(objMo10or);
        return ((Number) objMo10or).floatValue();
    }

    public static final Activity A04(Context context) {
        return (Activity) AnonymousClass039.A00(context, Activity.class);
    }

    public static final Optional A0A(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(i, typedValue, true) ? Optional.m407of(Integer.valueOf(typedValue.data)) : Optional.absent();
    }

    public static final Optional A0B(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            int i2 = typedValue.resourceId;
            if (i2 != 0) {
                return Optional.m407of(Integer.valueOf(i2));
            }
            C18960nH.A0N(ContextUtils.TAG, "Theme.resolveAttribute resolves the attrId:%s to resId 0, type:%02X", AnonymousClass001.A1a(context.getResources().getResourceName(i), typedValue.type));
        }
        return Optional.absent();
    }

    public static final Optional A07(Context context) {
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true) ? Optional.m407of(Float.valueOf(typedValue.getFloat())) : Optional.absent();
    }

    public static final Optional A08(Context context, int i) {
        return A0A(context, i);
    }
}
