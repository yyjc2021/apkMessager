package p000X;

import android.graphics.Matrix;
import android.view.View;
import java.lang.reflect.Field;

/* renamed from: X.Slc */
/* loaded from: classes11.dex */
public abstract class AbstractC57338Slc {
    public static boolean A00 = true;
    public static Field A01;
    public static boolean A02;

    public float A00(View view) {
        if (A00) {
            try {
                return AbstractC58472THv.A00(view);
            } catch (NoSuchMethodError unused) {
                A00 = false;
            }
        }
        return view.getAlpha();
    }

    public void A01(Matrix matrix, View view) {
        if (S91.A00) {
            try {
                AbstractC58548TNh.A00(matrix, view);
            } catch (NoSuchMethodError unused) {
                S91.A00 = false;
            }
        }
    }

    public void A02(Matrix matrix, View view) {
        if (S91.A01) {
            try {
                AbstractC58548TNh.A01(matrix, view);
            } catch (NoSuchMethodError unused) {
                S91.A01 = false;
            }
        }
    }

    public void A03(Matrix matrix, View view) {
        if (S91.A02) {
            try {
                AbstractC58548TNh.A02(matrix, view);
            } catch (NoSuchMethodError unused) {
                S91.A02 = false;
            }
        }
    }

    public void A04(View view, float f) {
        if (A00) {
            try {
                AbstractC58472THv.A01(view, f);
                return;
            } catch (NoSuchMethodError unused) {
                A00 = false;
            }
        }
        view.setAlpha(f);
    }

    public void A05(View view, int i) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (!A02) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                A01 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            A02 = true;
        }
        Field field = A01;
        if (field != null) {
            try {
                A01.setInt(view, i | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public void A06(View view, int i, int i2, int i3, int i4) {
        if (S90.A00) {
            try {
                AbstractC57437SnH.A00(view, i, i2, i3, i4);
            } catch (NoSuchMethodError unused) {
                S90.A00 = false;
            }
        }
    }
}
