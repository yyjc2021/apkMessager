package p000X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.reflect.Field;

/* renamed from: X.3vh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C84183vh {
    public final void A00(Activity activity) {
        View view;
        Context context;
        if (AbstractC84173vg.A00 || Build.VERSION.SDK_INT >= 29) {
            return;
        }
        try {
            Object systemService = activity.getSystemService(AnonymousClass000.A00(133));
            C24750yX.A0K(systemService, AbstractC22351AkC.A00(3));
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            Field[] declaredFields = inputMethodManager.getClass().getDeclaredFields();
            C24750yX.A0C(declaredFields);
            for (Field field : declaredFields) {
                if (!field.isAccessible()) {
                    field.setAccessible(true);
                }
                Object obj = field.get(inputMethodManager);
                if ((obj instanceof View) && (view = (View) obj) != null && (context = view.getContext()) != null) {
                    Context baseContext = context;
                    while (true) {
                        if (baseContext instanceof Application) {
                            break;
                        }
                        if (baseContext instanceof Activity) {
                            if (((Activity) baseContext) == activity) {
                                field.set(inputMethodManager, null);
                            }
                        } else if ((baseContext instanceof ContextWrapper) && (baseContext = ((ContextWrapper) baseContext).getBaseContext()) != context) {
                        }
                    }
                }
            }
        } catch (Throwable unused) {
            AbstractC84173vg.A00 = true;
        }
    }
}
