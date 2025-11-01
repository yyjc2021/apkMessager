package p000X;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* renamed from: X.09V, reason: invalid class name */
/* loaded from: classes.dex */
public final class C09V {
    public static final C09V A01 = new C09V();
    public static C09W A00 = C09W.A02;

    public static final C09W A00(Fragment fragment) {
        while (fragment != null) {
            if (fragment.isAdded()) {
                fragment.getParentFragmentManager();
            }
            fragment = fragment.getParentFragment();
        }
        return A00;
    }

    @NeverInline
    public static final void A01(final ViewGroup viewGroup, final Fragment fragment) {
        AbstractC12140Xe abstractC12140Xe = new AbstractC12140Xe(viewGroup, fragment) { // from class: X.0Xk
            public final ViewGroup parentContainer;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Attempting to use <fragment> tag to add fragment ");
                sbA0k.append(fragment);
                super(fragment, AnonymousClass001.A0Z(viewGroup, " to container ", sbA0k));
                this.parentContainer = viewGroup;
            }
        };
        C09V c09v = A01;
        C09W c09wA00 = A00(fragment);
        if (c09wA00.A01.contains(C09Y.DETECT_FRAGMENT_TAG_USAGE) && A0C(c09wA00, fragment, abstractC12140Xe)) {
            c09v.A0B(c09wA00, abstractC12140Xe);
        }
    }

    public static final void A02(final ViewGroup viewGroup, final Fragment fragment) {
        AbstractC12140Xe abstractC12140Xe = new AbstractC12140Xe(viewGroup, fragment) { // from class: X.0AA
            public final ViewGroup container;

            {
                StringBuilder sb = new StringBuilder();
                sb.append("Attempting to add fragment ");
                sb.append(fragment);
                sb.append(" to container ");
                sb.append(viewGroup);
                sb.append(" which is not a FragmentContainerView");
                super(fragment, sb.toString());
                this.container = viewGroup;
            }
        };
        C09V c09v = A01;
        C09W c09wA00 = A00(fragment);
        if (c09wA00.A01.contains(C09Y.DETECT_WRONG_FRAGMENT_CONTAINER) && A0C(c09wA00, fragment, abstractC12140Xe)) {
            c09v.A0B(c09wA00, abstractC12140Xe);
        }
    }

    public static final void A03(final Fragment fragment) {
        AbstractC12210Xl abstractC12210Xl = new AbstractC12210Xl(fragment) { // from class: X.0Xm
            {
                super(fragment, AnonymousClass001.A0Z(fragment, "Attempting to get retain instance for fragment ", AnonymousClass001.A0k()));
            }
        };
        C09V c09v = A01;
        C09W c09wA00 = A00(fragment);
        if (c09wA00.A01.contains(C09Y.DETECT_RETAIN_INSTANCE_USAGE) && A0C(c09wA00, fragment, abstractC12210Xl)) {
            c09v.A0B(c09wA00, abstractC12210Xl);
        }
    }

    public static final void A04(final Fragment fragment) {
        AbstractC12230Xn abstractC12230Xn = new AbstractC12230Xn(fragment) { // from class: X.0Xo
            {
                super(fragment, AnonymousClass001.A0Z(fragment, "Attempting to get target request code from fragment ", AnonymousClass001.A0k()));
            }
        };
        C09V c09v = A01;
        C09W c09wA00 = A00(fragment);
        if (c09wA00.A01.contains(C09Y.DETECT_TARGET_FRAGMENT_USAGE) && A0C(c09wA00, fragment, abstractC12230Xn)) {
            c09v.A0B(c09wA00, abstractC12230Xn);
        }
    }

    public static final void A05(final Fragment fragment) {
        AbstractC12230Xn abstractC12230Xn = new AbstractC12230Xn(fragment) { // from class: X.0Xp
            {
                super(fragment, AnonymousClass001.A0Z(fragment, "Attempting to get target fragment from fragment ", AnonymousClass001.A0k()));
            }
        };
        C09V c09v = A01;
        C09W c09wA00 = A00(fragment);
        if (c09wA00.A01.contains(C09Y.DETECT_TARGET_FRAGMENT_USAGE) && A0C(c09wA00, fragment, abstractC12230Xn)) {
            c09v.A0B(c09wA00, abstractC12230Xn);
        }
    }

    public static final void A06(final Fragment fragment) {
        AbstractC12210Xl abstractC12210Xl = new AbstractC12210Xl(fragment) { // from class: X.0Xq
            {
                super(fragment, AnonymousClass001.A0Z(fragment, "Attempting to set retain instance for fragment ", AnonymousClass001.A0k()));
            }
        };
        C09V c09v = A01;
        C09W c09wA00 = A00(fragment);
        if (c09wA00.A01.contains(C09Y.DETECT_RETAIN_INSTANCE_USAGE) && A0C(c09wA00, fragment, abstractC12210Xl)) {
            c09v.A0B(c09wA00, abstractC12210Xl);
        }
    }

    public static final void A07(final Fragment fragment, final Fragment fragment2, final int i) {
        AbstractC12230Xn abstractC12230Xn = new AbstractC12230Xn(fragment, fragment2, i) { // from class: X.0Xr
            public final int requestCode;
            public final Fragment targetFragment;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Attempting to set target fragment ");
                sbA0k.append(fragment2);
                sbA0k.append(" with request code ");
                sbA0k.append(i);
                super(fragment, AnonymousClass001.A0Z(fragment, " for fragment ", sbA0k));
                this.targetFragment = fragment2;
                this.requestCode = i;
            }
        };
        C09V c09v = A01;
        C09W c09wA00 = A00(fragment);
        if (c09wA00.A01.contains(C09Y.DETECT_TARGET_FRAGMENT_USAGE) && A0C(c09wA00, fragment, abstractC12230Xn)) {
            c09v.A0B(c09wA00, abstractC12230Xn);
        }
    }

    @NeverInline
    public static final void A08(final Fragment fragment, final Fragment fragment2, final int i) {
        AbstractC12140Xe abstractC12140Xe = new AbstractC12140Xe(fragment, fragment2, i) { // from class: X.0Xs
            public final int containerId;
            public final Fragment expectedParentFragment;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Attempting to nest fragment ");
                sbA0k.append(fragment);
                sbA0k.append(" within the view of parent fragment ");
                sbA0k.append(fragment2);
                sbA0k.append(" via container with ID ");
                sbA0k.append(i);
                super(fragment, AnonymousClass001.A0e(" without using parent's childFragmentManager", sbA0k));
                this.expectedParentFragment = fragment2;
                this.containerId = i;
            }
        };
        C09V c09v = A01;
        C09W c09wA00 = A00(fragment);
        if (c09wA00.A01.contains(C09Y.DETECT_WRONG_NESTED_HIERARCHY) && A0C(c09wA00, fragment, abstractC12140Xe)) {
            c09v.A0B(c09wA00, abstractC12140Xe);
        }
    }

    @NeverInline
    public static final void A09(final Fragment fragment, final String str) {
        AbstractC12140Xe abstractC12140Xe = new AbstractC12140Xe(fragment, str) { // from class: X.0Xf
            public final String previousFragmentId;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Attempting to reuse fragment ");
                sbA0k.append(fragment);
                sbA0k.append(" with previous ID ");
                super(fragment, AnonymousClass001.A0e(str, sbA0k));
                this.previousFragmentId = str;
            }
        };
        C09V c09v = A01;
        C09W c09wA00 = A00(fragment);
        if (c09wA00.A01.contains(C09Y.DETECT_FRAGMENT_REUSE) && A0C(c09wA00, fragment, abstractC12140Xe)) {
            c09v.A0B(c09wA00, abstractC12140Xe);
        }
    }

    public static final void A0A(final Fragment fragment, final boolean z) {
        AbstractC12140Xe abstractC12140Xe = new AbstractC12140Xe(fragment, z) { // from class: X.09X
            public final boolean isVisibleToUser;

            {
                StringBuilder sb = new StringBuilder();
                sb.append("Attempting to set user visible hint to ");
                sb.append(z);
                sb.append(" for fragment ");
                sb.append(fragment);
                super(fragment, sb.toString());
                this.isVisibleToUser = z;
            }
        };
        C09V c09v = A01;
        C09W c09wA00 = A00(fragment);
        if (c09wA00.A01.contains(C09Y.DETECT_SET_USER_VISIBLE_HINT) && A0C(c09wA00, fragment, abstractC12140Xe)) {
            c09v.A0B(c09wA00, abstractC12140Xe);
        }
    }

    private final void A0B(C09W c09w, final AbstractC12140Xe abstractC12140Xe) {
        Fragment fragmentA00 = abstractC12140Xe.A00();
        final String strA0Y = AnonymousClass001.A0Y(fragmentA00);
        Set set = c09w.A01;
        set.contains(C09Y.PENALTY_LOG);
        if (set.contains(C09Y.PENALTY_DEATH)) {
            Runnable runnable = new Runnable() { // from class: X.0Xh
                public static final String __redex_internal_original_name = "FragmentStrictMode$$ExternalSyntheticLambda1";

                @Override // java.lang.Runnable
                public final void run() {
                    String str = strA0Y;
                    AbstractC12140Xe abstractC12140Xe2 = abstractC12140Xe;
                    C09V c09v = C09V.A01;
                    Log.e("FragmentStrictMode", AbstractC10760Rg.A0Z("Policy violation with PENALTY_DEATH in ", str), abstractC12140Xe2);
                    throw abstractC12140Xe2;
                }
            };
            if (fragmentA00.isAdded()) {
                Handler handler = fragmentA00.getParentFragmentManager().A05.A02;
                if (!C24750yX.areEqual(handler.getLooper(), Looper.myLooper())) {
                    handler.post(runnable);
                    return;
                }
            }
            runnable.run();
            throw null;
        }
    }

    public static boolean A0C(C09W c09w, Object obj, Object obj2) {
        Class<?> cls = obj.getClass();
        Class<?> cls2 = obj2.getClass();
        Set set = (Set) c09w.A00.get(cls.getName());
        if (set == null) {
            return true;
        }
        if (C24750yX.areEqual(cls2.getSuperclass(), AbstractC12140Xe.class) || !AbstractC12100Xa.A15(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }
}
