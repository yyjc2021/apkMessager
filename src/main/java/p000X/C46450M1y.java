package p000X;

import android.content.Context;
import android.os.Build;
import android.view.SurfaceView;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.M1y, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public class C46450M1y extends LJ0 {
    public C46450M1y(Context context) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super(context);
        if (Build.VERSION.SDK_INT < 30) {
            if (!MO4.A01) {
                try {
                    Method method = Class.class.getMethod("getDeclaredField", String.class);
                    MO4.A01 = true;
                    Object objInvoke = method.invoke(SurfaceView.class, "mRtHandlingPositionUpdates");
                    C24750yX.A0K(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Field");
                    Field field = (Field) objInvoke;
                    MO4.A00 = field;
                    if (field != null) {
                        field.setAccessible(true);
                    }
                } catch (Exception e) {
                    C18960nH.A0H("SafeSurfaceView", "Failed to get inner field", e);
                }
            }
            try {
                Field field2 = MO4.A00;
                if (field2 != null) {
                    field2.setBoolean(this, true);
                }
            } catch (IllegalAccessException e2) {
                C18960nH.A0H("SafeSurfaceView", "Failed to set inner field", e2);
            }
        }
    }
}
