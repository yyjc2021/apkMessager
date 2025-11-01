package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.facebook.orca.R;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.0VS */
/* loaded from: classes.dex */
public final class C0VS extends C0VR {
    public static final Interpolator A02 = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final Interpolator A01 = new C36986Hga();
    public static final Interpolator A00 = new DecelerateInterpolator();

    public static C0VM A00(C0A1 c0a1, C0A1 c0a12, int i) {
        C0PO c0poA0C = c0a1.A00.A0C(i);
        C0PO c0poA0C2 = c0a12.A00.A0C(i);
        int i2 = c0poA0C.A01;
        int i3 = c0poA0C2.A01;
        int iMin = Math.min(i2, i3);
        int i4 = c0poA0C.A03;
        int i5 = c0poA0C2.A03;
        int iMin2 = Math.min(i4, i5);
        int i6 = c0poA0C.A02;
        int i7 = c0poA0C2.A02;
        int iMin3 = Math.min(i6, i7);
        int i8 = c0poA0C.A00;
        int i9 = c0poA0C2.A00;
        C0PO c0poA00 = C0PO.A00(iMin, iMin2, iMin3, Math.min(i8, i9));
        C0PO c0poA002 = C0PO.A00(Math.max(i2, i3), Math.max(i4, i5), Math.max(i6, i7), Math.max(i8, i9));
        C0VM c0vm = new C0VM();
        c0vm.A00 = c0poA00;
        c0vm.A01 = c0poA002;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c0vm;
    }

    public static C0VN A01(View view) {
        Object tag = view.getTag(R.id._name_removed__res_0x7f0b164b);
        if (tag instanceof C0VQ) {
            return ((C0VQ) tag).A01;
        }
        return null;
    }

    public static void A02(View view, WindowInsets windowInsets, C0VV c0vv, boolean z) {
        C0VN c0vnA01 = A01(view);
        if (c0vnA01 != null) {
            c0vnA01.A00 = windowInsets;
            if (!z) {
                c0vnA01.A04(c0vv);
                z = AnonymousClass001.A1O(c0vnA01.A01);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                A02(viewGroup.getChildAt(i), windowInsets, c0vv, z);
            }
        }
    }

    public static void A03(View view, C0VM c0vm, C0VV c0vv) {
        C0VN c0vnA01 = A01(view);
        if (c0vnA01 != null) {
            c0vnA01.A02(c0vm, c0vv);
            if (c0vnA01.A01 == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                A03(viewGroup.getChildAt(i), c0vm, c0vv);
            }
        }
    }

    public static void A04(View view, C0VV c0vv) {
        C0VN c0vnA01 = A01(view);
        if (c0vnA01 != null) {
            c0vnA01.A03(c0vv);
            if (c0vnA01.A01 == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                A04(viewGroup.getChildAt(i), c0vv);
            }
        }
    }

    public static void A05(View view, C0A1 c0a1, List list) {
        C0VN c0vnA01 = A01(view);
        if (c0vnA01 != null) {
            c0a1 = c0vnA01.A01(c0a1, list);
            if (c0vnA01.A01 == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                A05(viewGroup.getChildAt(i), c0a1, list);
            }
        }
    }
}
