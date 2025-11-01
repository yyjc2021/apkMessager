package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.WindowManager;
import com.facebook.resources.compat.RedexResourcesCompat;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* renamed from: X.1qO */
/* loaded from: classes2.dex */
public final class C40791qO implements AnonymousClass481 {
    public static final C40791qO A00 = new C40791qO();
    public static final ArrayList A01 = AbstractC16250gj.A1D(1, 2, 4, 8, 16, 32, 64, 128);

    private final Rect A00(Activity activity) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (activity.isInMultiWindowMode()) {
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                C24750yX.A0K(objInvoke, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) objInvoke);
            } else {
                Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                if (objInvoke2 == null) {
                    C24750yX.A0K(objInvoke2, "null cannot be cast to non-null type android.graphics.Rect");
                    throw C0RU.createAndThrow();
                }
                rect.set((Rect) objInvoke2);
            }
        } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e) {
            Log.w("WindowMetricsCalculatorCompat", e);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        if (!activity.isInMultiWindowMode()) {
            Resources resources = activity.getResources();
            int identifier = RedexResourcesCompat.getIdentifier(resources, "navigation_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
            int i = rect.bottom + dimensionPixelSize;
            if (i == point.y) {
                rect.bottom = i;
            } else {
                int i2 = rect.right + dimensionPixelSize;
                if (i2 == point.x) {
                    rect.right = i2;
                } else if (rect.left == dimensionPixelSize) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !activity.isInMultiWindowMode()) {
            DisplayCutout displayCutout = null;
            try {
                Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
                constructor.setAccessible(true);
                Object objNewInstance = constructor.newInstance(null);
                Class<?> cls = defaultDisplay.getClass();
                Class<?> cls2 = objNewInstance.getClass();
                Method declaredMethod = cls.getDeclaredMethod("getDisplayInfo", cls2);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(defaultDisplay, objNewInstance);
                Field declaredField2 = cls2.getDeclaredField("displayCutout");
                declaredField2.setAccessible(true);
                Object obj2 = declaredField2.get(objNewInstance);
                if (obj2 instanceof DisplayCutout) {
                    displayCutout = (DisplayCutout) obj2;
                }
            } catch (ClassNotFoundException e2) {
                Log.w("WindowMetricsCalculatorCompat", e2);
            } catch (IllegalAccessException e3) {
                Log.w("WindowMetricsCalculatorCompat", e3);
            } catch (InstantiationException e4) {
                Log.w("WindowMetricsCalculatorCompat", e4);
            } catch (NoSuchFieldException e5) {
                Log.w("WindowMetricsCalculatorCompat", e5);
            } catch (NoSuchMethodException e6) {
                Log.w("WindowMetricsCalculatorCompat", e6);
            } catch (InvocationTargetException e7) {
                Log.w("WindowMetricsCalculatorCompat", e7);
            }
            if (displayCutout != null) {
                if (rect.left == displayCutout.getSafeInsetLeft()) {
                    rect.left = 0;
                }
                if (point.x - rect.right == displayCutout.getSafeInsetRight()) {
                    rect.right += displayCutout.getSafeInsetRight();
                }
                if (rect.top == displayCutout.getSafeInsetTop()) {
                    rect.top = 0;
                }
                if (point.y - rect.bottom == displayCutout.getSafeInsetBottom()) {
                    rect.bottom += displayCutout.getSafeInsetBottom();
                }
            }
        }
        return rect;
    }

    private final Rect A01(Activity activity) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
            if (objInvoke != null) {
                return new Rect((Rect) objInvoke);
            }
            C24750yX.A0K(objInvoke, "null cannot be cast to non-null type android.graphics.Rect");
            throw C0RU.createAndThrow();
        } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e) {
            Log.w("WindowMetricsCalculatorCompat", e);
            return A00(activity);
        }
    }

    public static final C0A1 A02(Context context) throws Exception {
        if (Build.VERSION.SDK_INT >= 30) {
            return AbstractC40801qP.A01(context);
        }
        throw new Exception("Incompatible SDK version");
    }

    public C40821qR A03(Context context) {
        if (Build.VERSION.SDK_INT >= 30) {
            return AbstractC40801qP.A02(context);
        }
        Context baseContext = context;
        while (baseContext instanceof ContextWrapper) {
            if ((baseContext instanceof Activity) || (baseContext instanceof InputMethodService) || ((ContextWrapper) baseContext).getBaseContext() == null) {
                if (baseContext instanceof Activity) {
                    return AHK((Activity) baseContext);
                }
                if (!(baseContext instanceof InputMethodService)) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(context);
                    throw AnonymousClass001.A0M(" is not a UiContext", sbA0k);
                }
                Object systemService = context.getSystemService("window");
                C24750yX.A0K(systemService, AbstractC165597oP.A00(25));
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                C24750yX.A0C(defaultDisplay);
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                Rect rect = new Rect(0, 0, point.x, point.y);
                C0A1 c0a1A00 = new C0A3().A00.A00();
                C24750yX.A0C(c0a1A00);
                return new C40821qR(c0a1A00, new C40811qQ(rect));
            }
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
            C24750yX.A0C(baseContext);
        }
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("Context ");
        sbA0k2.append(context);
        throw AnonymousClass001.A0M(" is not a UiContext", sbA0k2);
    }

    @Override // p000X.AnonymousClass481
    public C40821qR AHK(Activity activity) throws Exception {
        Rect rectA01;
        C0A1 c0a1A00;
        C24750yX.A0G(activity, 0);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            rectA01 = AbstractC40801qP.A00(activity);
            c0a1A00 = A02(activity);
        } else {
            rectA01 = i >= 29 ? A01(activity) : A00(activity);
            c0a1A00 = new C0A3().A00.A00();
            C24750yX.A0C(c0a1A00);
        }
        return new C40821qR(c0a1A00, new C40811qQ(rectA01));
    }
}
