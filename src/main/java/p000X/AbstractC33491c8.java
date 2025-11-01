package p000X;

import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;

/* renamed from: X.1c8 */
/* loaded from: classes2.dex */
public abstract class AbstractC33491c8 {
    public static InterfaceC90384Js A00;
    public static InterfaceC90384Js A01;
    public static InterfaceC90384Js A02;
    public static InterfaceC90384Js A03;
    public static InterfaceC90384Js A04;
    public static final View.OnAttachStateChangeListener A05;

    static {
        InterfaceC90384Js interfaceC90384Js = AbstractC33501c9.A01;
        A04 = interfaceC90384Js;
        InterfaceC90384Js interfaceC90384Js2 = AbstractC33501c9.A00;
        A03 = interfaceC90384Js2;
        A02 = interfaceC90384Js2;
        A01 = interfaceC90384Js;
        A00 = interfaceC90384Js2;
        A05 = new View.OnAttachStateChangeListener() { // from class: X.1cB
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                C24750yX.A0G(view, 0);
                C7n7 c7n7A00 = AbstractC33491c8.A00(view);
                if (c7n7A00 != null) {
                    c7n7A00.AsU().C8u(c7n7A00);
                    Runnable runnableB99 = c7n7A00.B99();
                    if (runnableB99 != null) {
                        runnableB99.run();
                    }
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                C24750yX.A0G(view, 0);
                C7n7 c7n7A00 = AbstractC33491c8.A00(view);
                if (c7n7A00 != null) {
                    c7n7A00.AsU().C8z(c7n7A00);
                    if (((Boolean) AbstractC33491c8.A01.get()).booleanValue()) {
                        C1075053c.A01().Cmt(c7n7A00);
                    }
                    if (((Boolean) AbstractC33491c8.A00.get()).booleanValue()) {
                        C1075053c.A01().Cmo(c7n7A00);
                    }
                }
            }
        };
    }

    public static final C7n7 A00(View view) {
        Object drawable = view instanceof ImageView ? ((ImageView) view).getDrawable() : view.getBackground();
        if (drawable instanceof C7n7) {
            return (C7n7) drawable;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x006f A[PHI: r5
      0x006f: PHI (r5v4 java.lang.Object) = (r5v1 java.lang.Object), (r5v7 java.lang.Object) binds: [B:49:0x0049, B:40:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(final View view, final C1075753k c1075753k, final InterfaceC60151UAv interfaceC60151UAv, final Object obj) {
        Object background;
        final C7n7 c7n7;
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            background = imageView.getDrawable();
            if (background instanceof C7n7) {
                c7n7 = (C7n7) background;
            } else {
                final C7n7 c7n72 = (C7n7) C1075053c.A01().AK9("view");
                if (((Boolean) A04.get()).booleanValue()) {
                    c7n72.D6g(new InterfaceC44419KwN() { // from class: X.64o
                        @Override // p000X.InterfaceC44419KwN
                        public void CeN(boolean z) {
                            if (!z) {
                                C1075053c.A01().Cmt(c7n72);
                                return;
                            }
                            Runnable runnableB99 = c7n72.B99();
                            if (runnableB99 != null) {
                                runnableB99.run();
                            }
                        }

                        @Override // p000X.InterfaceC44419KwN
                        public void onDraw() {
                        }
                    });
                }
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                if (c7n72 == 0) {
                    C24750yX.A0K(c7n72, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
                    throw C0RU.createAndThrow();
                }
                imageView.setImageDrawable((Drawable) c7n72);
                c7n7 = c7n72;
            }
        } else {
            background = view.getBackground();
            if (!(background instanceof C7n7)) {
                final C7n7 c7n73 = (C7n7) C1075053c.A01().AK9("view");
                if (C18P.A1U(A04)) {
                    c7n73.D6g(new InterfaceC44419KwN() { // from class: X.64o
                        @Override // p000X.InterfaceC44419KwN
                        public void CeN(boolean z) {
                            if (!z) {
                                C1075053c.A01().Cmt(c7n73);
                                return;
                            }
                            Runnable runnableB99 = c7n73.B99();
                            if (runnableB99 != null) {
                                runnableB99.run();
                            }
                        }

                        @Override // p000X.InterfaceC44419KwN
                        public void onDraw() {
                        }
                    });
                }
                C24750yX.A0K(c7n73, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
                view.setBackground((Drawable) c7n73);
                c7n7 = c7n73;
            }
        }
        C1075753k c1075753kAsX = c7n7.AsX();
        if (c1075753kAsX != null && !c1075753kAsX.equals(c1075753k)) {
            C1075053c.A01().Cmq(c7n7);
        }
        c7n7.D3u(new Runnable() { // from class: X.64p
            public static final String __redex_internal_original_name = "VitoViewImpl2$show$1";

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC164557mN interfaceC164557mNA01 = C1075053c.A01();
                C7n7 c7n74 = c7n7;
                C1075753k c1075753k2 = c1075753k;
                Object obj2 = obj;
                InterfaceC60151UAv interfaceC60151UAv2 = interfaceC60151UAv;
                View view2 = view;
                interfaceC164557mNA01.ATM(new Rect(0, 0, view2.getWidth(), view2.getHeight()), null, null, c7n74, c1075753k2, null, interfaceC60151UAv2, obj2);
            }
        });
        if (((Boolean) A02.get()).booleanValue() || view.isAttachedToWindow()) {
            c7n7.AsU().C8u(c7n7);
            Runnable runnableB99 = c7n7.B99();
            if (runnableB99 != null) {
                runnableB99.run();
            }
        }
        View.OnAttachStateChangeListener onAttachStateChangeListener = A05;
        view.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        view.addOnAttachStateChangeListener(onAttachStateChangeListener);
    }

    public static final void A02(View view, InterfaceC60151UAv interfaceC60151UAv, C53F c53f, InterfaceC162197iL interfaceC162197iL, Object obj) {
        C1076553s c1076553sA03 = C1075053c.A03();
        Resources resources = view.getResources();
        C24750yX.A0C(resources);
        A01(view, c1076553sA03.A03(resources, new Rect(0, 0, view.getWidth(), view.getHeight()), null, null, c53f, interfaceC162197iL, obj, false), interfaceC60151UAv, obj);
    }
}
