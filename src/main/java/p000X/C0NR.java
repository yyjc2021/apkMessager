package p000X;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.0NR, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0NR extends C08290Eo {
    public static Class A05;
    public static Field A06;
    public static Field A07;
    public static Method A08;
    public static boolean A09;
    public C0PO A00;
    public C0A1 A01;
    public C0PO A02;
    public C0PO[] A03;
    public final WindowInsets A04;

    private C0PO A00(int i, boolean z) {
        C0PO c0po;
        C0PO c0po2;
        if (i == 1) {
            if (!z) {
                return C0PO.A00(0, A0B().A03, 0, 0);
            }
            C0A1 c0a1 = this.A01;
            return C0PO.A00(0, Math.max((c0a1 != null ? c0a1.A00.A02() : C0PO.A04).A03, A0B().A03), 0, 0);
        }
        if (i == 2) {
            if (z) {
                C0A1 c0a12 = this.A01;
                C0PO c0poA02 = c0a12 != null ? c0a12.A00.A02() : C0PO.A04;
                C0PO c0poA022 = A02();
                return C0PO.A00(Math.max(c0poA02.A01, c0poA022.A01), 0, Math.max(c0poA02.A02, c0poA022.A02), Math.max(c0poA02.A00, c0poA022.A00));
            }
            C0PO c0poA0B = A0B();
            C0A1 c0a13 = this.A01;
            C0PO c0poA023 = c0a13 != null ? c0a13.A00.A02() : null;
            int iMin = c0poA0B.A00;
            if (c0poA023 != null) {
                iMin = Math.min(iMin, c0poA023.A00);
            }
            return C0PO.A00(c0poA0B.A01, 0, c0poA0B.A02, iMin);
        }
        if (i == 8) {
            C0PO[] c0poArr = this.A03;
            if (c0poArr != null && (c0po2 = c0poArr[3]) != null) {
                return c0po2;
            }
            C0PO c0poA0B2 = A0B();
            C0A1 c0a14 = this.A01;
            C0PO c0poA024 = c0a14 != null ? c0a14.A00.A02() : C0PO.A04;
            int i2 = c0poA0B2.A00;
            int i3 = c0poA024.A00;
            if (i2 > i3 || ((c0po = this.A00) != null && !c0po.equals(C0PO.A04) && (i2 = c0po.A00) > i3)) {
                return C0PO.A00(0, 0, 0, i2);
            }
        } else {
            if (i == 16) {
                return A03();
            }
            if (i == 32) {
                return A01();
            }
            if (i == 64) {
                return A04();
            }
            if (i == 128) {
                C0A1 c0a15 = this.A01;
                C0UL c0ulA05 = c0a15 != null ? c0a15.A00.A05() : A05();
                if (c0ulA05 != null) {
                    DisplayCutout displayCutout = c0ulA05.A00;
                    return C0PO.A00(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom());
                }
            }
        }
        return C0PO.A04;
    }

    @Override // p000X.C08290Eo
    public C0PO A0C(int i) {
        C0PO c0poA02 = C0PO.A04;
        int i2 = 1;
        do {
            if ((i & i2) != 0) {
                c0poA02 = C0PO.A02(c0poA02, A00(i2, false));
            }
            i2 <<= 1;
        } while (i2 <= 256);
        return c0poA02;
    }

    @Override // p000X.C08290Eo
    public C0PO A0D(int i) {
        C0PO c0poA02 = C0PO.A04;
        int i2 = 1;
        do {
            if ((i & i2) != 0) {
                c0poA02 = C0PO.A02(c0poA02, A00(i2, true));
            }
            i2 <<= 1;
        } while (i2 <= 256);
        return c0poA02;
    }

    @Override // p000X.C08290Eo
    public boolean A0J(int i) {
        int i2 = 1;
        do {
            if ((i & i2) != 0) {
                if (i2 != 1 && i2 != 2) {
                    if (i2 == 4) {
                        return false;
                    }
                    if (i2 == 8 || i2 == 128) {
                    }
                }
                if (!(!A00(i2, false).equals(C0PO.A04))) {
                    return false;
                }
            }
            i2 <<= 1;
        } while (i2 <= 256);
        return true;
    }

    @Override // p000X.C08290Eo
    public final C0PO A0B() {
        C0PO c0po = this.A02;
        if (c0po != null) {
            return c0po;
        }
        WindowInsets windowInsets = this.A04;
        C0PO c0poA00 = C0PO.A00(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.A02 = c0poA00;
        return c0poA00;
    }

    @Override // p000X.C08290Eo
    public C0A1 A0E(int i, int i2, int i3, int i4) {
        C0A3 c0a3 = new C0A3(C0A1.A01(null, this.A04));
        C0PO c0poA00 = C0A1.A00(A0B(), i, i2, i3, i4);
        AbstractC09330Kc abstractC09330Kc = c0a3.A00;
        abstractC09330Kc.A06(c0poA00);
        abstractC09330Kc.A05(C0A1.A00(A02(), i, i2, i3, i4));
        return abstractC09330Kc.A00();
    }

    @Override // p000X.C08290Eo
    public void A0F(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C0PO c0poA00;
        if (Build.VERSION.SDK_INT >= 30) {
            throw AnonymousClass001.A0q("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!A09) {
            try {
                A08 = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                A05 = cls;
                A07 = cls.getDeclaredField("mVisibleInsets");
                A06 = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                A07.setAccessible(true);
                A06.setAccessible(true);
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", AbstractC10760Rg.A1C("Failed to get visible insets. (Reflection error). ", e), e);
            }
            A09 = true;
        }
        Method method = A08;
        if (method == null || A05 == null || A07 == null) {
            c0poA00 = C0PO.A04;
        } else {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                } else {
                    Rect rect = (Rect) A07.get(A06.get(objInvoke));
                    if (rect != null) {
                        c0poA00 = C0PO.A00(rect.left, rect.top, rect.right, rect.bottom);
                    }
                }
            } catch (ReflectiveOperationException e2) {
                Log.e("WindowInsetsCompat", AbstractC10760Rg.A1C("Failed to get visible insets. (Reflection error). ", e2), e2);
            }
            c0poA00 = C0PO.A04;
        }
        this.A00 = c0poA00;
    }

    @Override // p000X.C08290Eo
    public boolean A0I() {
        return this.A04.isRound();
    }

    public C0NR(C0A1 c0a1, WindowInsets windowInsets) {
        super(c0a1);
        this.A02 = null;
        this.A04 = windowInsets;
    }

    @Override // p000X.C08290Eo
    public void A0G(C0A1 c0a1) {
        this.A01 = c0a1;
    }

    @Override // p000X.C08290Eo
    public void A0H(C0PO[] c0poArr) {
        this.A03 = c0poArr;
    }
}
