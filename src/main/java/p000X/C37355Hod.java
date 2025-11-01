package p000X;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.ArrayList;

/* renamed from: X.Hod */
/* loaded from: classes8.dex */
public final class C37355Hod extends JB6 implements InterfaceC44070Kqb {
    public static final Interpolator A0R = new AccelerateInterpolator();
    public static final Interpolator A0S = new DecelerateInterpolator();
    public Context A01;
    public Context A02;
    public View A03;
    public C37364Hon A04;
    public InterfaceC44545KyR A05;
    public J85 A06;
    public JY8 A07;
    public ActionBarContainer A08;
    public ActionBarContextView A09;
    public ActionBarOverlayLayout A0A;
    public InterfaceC44595KzF A0B;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public Activity A0L;
    public ArrayList A0M = AnonymousClass001.A0t();
    public ArrayList A0C = AnonymousClass001.A0t();
    public int A00 = 0;
    public boolean A0D = true;
    public boolean A0N = true;
    public final C0VH A0O = new C37410Hq3(this, 3);
    public final C0VH A0P = new C37410Hq3(this, 4);
    public final C0VJ A0Q = new K2Y(this);

    public C37355Hod(Activity activity, boolean z) throws Resources.NotFoundException {
        this.A0L = activity;
        View viewA0B = AbstractC22355AkG.A0B(activity);
        A00(viewA0B);
        if (z) {
            return;
        }
        this.A03 = viewA0B.findViewById(R.id.content);
    }

    private void A00(View view) throws Resources.NotFoundException {
        InterfaceC44595KzF interfaceC44595KzF;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b067d);
        this.A0A = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.A05 = this;
            if (actionBarOverlayLayout.getWindowToken() != null) {
                ((C37355Hod) actionBarOverlayLayout.A05).A00 = actionBarOverlayLayout.A01;
                int i = actionBarOverlayLayout.A00;
                if (i != 0) {
                    actionBarOverlayLayout.onWindowSystemUiVisibilityChanged(i);
                    actionBarOverlayLayout.requestApplyInsets();
                }
            }
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b004f);
        if (callbackFindViewById instanceof InterfaceC44595KzF) {
            interfaceC44595KzF = (InterfaceC44595KzF) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw C18O.A0W("Can't make a decor toolbar out of ", callbackFindViewById != null ? AnonymousClass001.A0X(callbackFindViewById) : StrictModeDI.empty);
            }
            Toolbar toolbar = (Toolbar) callbackFindViewById;
            K27 k27 = toolbar.A0L;
            if (k27 == null) {
                k27 = new K27(toolbar, true);
                toolbar.A0L = k27;
            }
            interfaceC44595KzF = k27;
        }
        this.A0B = interfaceC44595KzF;
        this.A09 = (ActionBarContextView) view.findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b005e);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0051);
        this.A08 = actionBarContainer;
        InterfaceC44595KzF interfaceC44595KzF2 = this.A0B;
        if (interfaceC44595KzF2 == null || this.A09 == null || actionBarContainer == null) {
            throw C18O.A0W(AnonymousClass001.A0X(this), " can only be used with a compatible window decor layout");
        }
        K27 k272 = (K27) interfaceC44595KzF2;
        Context context = k272.A09.getContext();
        this.A01 = context;
        if ((k272.A01 & 4) != 0) {
            this.A0E = true;
        }
        context.getApplicationInfo();
        context.getResources().getBoolean(com.facebook.orca.R.bool._name_removed__res_0x7f050000);
        ((K27) this.A0B).A09.requestLayout();
        TypedArray typedArrayObtainStyledAttributes = this.A01.obtainStyledAttributes(null, AbstractC1072351x.A00, com.facebook.orca.R.attr._name_removed__res_0x7f040016, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.A0A;
            if (!actionBarOverlayLayout2.A08) {
                throw AnonymousClass001.A0P("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.A0H = true;
            actionBarOverlayLayout2.A03(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            this.A08.setElevation(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void A01(C37355Hod c37355Hod, boolean z) {
        View view;
        View view2;
        View view3;
        boolean z2 = c37355Hod.A0F;
        boolean z3 = c37355Hod.A0G;
        boolean z4 = true;
        if (!c37355Hod.A0K && (z2 || z3)) {
            z4 = false;
        }
        boolean z5 = c37355Hod.A0N;
        if (!z4) {
            if (z5) {
                c37355Hod.A0N = false;
                JY8 jy8 = c37355Hod.A07;
                if (jy8 != null) {
                    jy8.A00();
                }
                if (c37355Hod.A00 != 0 || (!c37355Hod.A0J && !z)) {
                    c37355Hod.A0O.onAnimationEnd(null);
                    return;
                }
                c37355Hod.A08.setAlpha(1.0f);
                ActionBarContainer actionBarContainer = c37355Hod.A08;
                actionBarContainer.A04 = true;
                actionBarContainer.setDescendantFocusability(393216);
                JY8 jy82 = new JY8();
                float f = -c37355Hod.A08.getHeight();
                if (z) {
                    int[] iArrA1Z = AbstractC36435HSq.A1Z();
                    // fill-array-data instruction
                    iArrA1Z[0] = 0;
                    iArrA1Z[1] = 0;
                    c37355Hod.A08.getLocationInWindow(iArrA1Z);
                    f -= iArrA1Z[1];
                }
                C0VG c0vgA03 = C0AH.A03(c37355Hod.A08);
                c0vgA03.A04(f);
                c0vgA03.A09(c37355Hod.A0Q);
                if (!jy82.A03) {
                    jy82.A04.add(c0vgA03);
                }
                if (c37355Hod.A0D && (view = c37355Hod.A03) != null) {
                    C0VG c0vgA032 = C0AH.A03(view);
                    c0vgA032.A04(f);
                    if (!jy82.A03) {
                        jy82.A04.add(c0vgA032);
                    }
                }
                Interpolator interpolator = A0R;
                boolean z6 = jy82.A03;
                if (!z6) {
                    jy82.A01 = interpolator;
                    jy82.A00 = 250L;
                }
                C0VH c0vh = c37355Hod.A0O;
                if (!z6) {
                    jy82.A02 = c0vh;
                }
                c37355Hod.A07 = jy82;
                jy82.A01();
                return;
            }
            return;
        }
        if (z5) {
            return;
        }
        c37355Hod.A0N = true;
        JY8 jy83 = c37355Hod.A07;
        if (jy83 != null) {
            jy83.A00();
        }
        c37355Hod.A08.setVisibility(0);
        if (c37355Hod.A00 == 0 && (c37355Hod.A0J || z)) {
            c37355Hod.A08.setTranslationY(0.0f);
            float f2 = -c37355Hod.A08.getHeight();
            if (z) {
                int[] iArrA1Z2 = AbstractC36435HSq.A1Z();
                // fill-array-data instruction
                iArrA1Z2[0] = 0;
                iArrA1Z2[1] = 0;
                c37355Hod.A08.getLocationInWindow(iArrA1Z2);
                f2 -= iArrA1Z2[1];
            }
            c37355Hod.A08.setTranslationY(f2);
            JY8 jy84 = new JY8();
            C0VG c0vgA033 = C0AH.A03(c37355Hod.A08);
            c0vgA033.A04(0.0f);
            c0vgA033.A09(c37355Hod.A0Q);
            if (!jy84.A03) {
                jy84.A04.add(c0vgA033);
            }
            if (c37355Hod.A0D && (view3 = c37355Hod.A03) != null) {
                view3.setTranslationY(f2);
                C0VG c0vgA034 = C0AH.A03(view3);
                c0vgA034.A04(0.0f);
                if (!jy84.A03) {
                    jy84.A04.add(c0vgA034);
                }
            }
            Interpolator interpolator2 = A0S;
            boolean z7 = jy84.A03;
            if (!z7) {
                jy84.A01 = interpolator2;
                jy84.A00 = 250L;
            }
            C0VH c0vh2 = c37355Hod.A0P;
            if (!z7) {
                jy84.A02 = c0vh2;
            }
            c37355Hod.A07 = jy84;
            jy84.A01();
        } else {
            c37355Hod.A08.setAlpha(1.0f);
            c37355Hod.A08.setTranslationY(0.0f);
            if (c37355Hod.A0D && (view2 = c37355Hod.A03) != null) {
                view2.setTranslationY(0.0f);
            }
            c37355Hod.A0P.onAnimationEnd(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = c37355Hod.A0A;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.requestApplyInsets();
        }
    }

    public void A07(boolean z) {
        boolean z2;
        C0VG c0vgA03;
        C0VG c0vgA032;
        boolean z3 = this.A0K;
        if (z) {
            if (!z3) {
                this.A0K = true;
                z2 = false;
                A01(this, z2);
            }
        } else if (z3) {
            z2 = false;
            this.A0K = false;
            A01(this, z2);
        }
        boolean zIsLaidOut = this.A08.isLaidOut();
        InterfaceC44595KzF interfaceC44595KzF = this.A0B;
        if (!zIsLaidOut) {
            if (z) {
                ((K27) interfaceC44595KzF).A09.setVisibility(4);
                this.A09.setVisibility(0);
                return;
            } else {
                ((K27) interfaceC44595KzF).A09.setVisibility(0);
                this.A09.setVisibility(8);
                return;
            }
        }
        if (z) {
            K27 k27 = (K27) interfaceC44595KzF;
            c0vgA032 = C0AH.A03(k27.A09);
            c0vgA032.A03(0.0f);
            c0vgA032.A05(100L);
            c0vgA032.A08(new C37411Hq4(k27, 4));
            ActionBarContextView actionBarContextView = this.A09;
            C0VG c0vg = actionBarContextView.A05;
            if (c0vg != null) {
                c0vg.A01();
            }
            if (actionBarContextView.getVisibility() != 0) {
                actionBarContextView.setAlpha(0.0f);
            }
            c0vgA03 = C0AH.A03(actionBarContextView);
            c0vgA03.A03(1.0f);
            c0vgA03.A05(200L);
            K2X k2x = actionBarContextView.A0J;
            k2x.A02.A05 = c0vgA03;
            k2x.A00 = 0;
            c0vgA03.A08(k2x);
        } else {
            K27 k272 = (K27) interfaceC44595KzF;
            c0vgA03 = C0AH.A03(k272.A09);
            c0vgA03.A03(1.0f);
            c0vgA03.A05(200L);
            c0vgA03.A08(new C37411Hq4(k272, 0));
            ActionBarContextView actionBarContextView2 = this.A09;
            C0VG c0vg2 = actionBarContextView2.A05;
            if (c0vg2 != null) {
                c0vg2.A01();
            }
            c0vgA032 = C0AH.A03(actionBarContextView2);
            c0vgA032.A03(0.0f);
            c0vgA032.A05(100L);
            K2X k2x2 = actionBarContextView2.A0J;
            k2x2.A02.A05 = c0vgA032;
            k2x2.A00 = 8;
            c0vgA032.A08(k2x2);
        }
        JY8 jy8 = new JY8();
        ArrayList arrayList = jy8.A04;
        arrayList.add(c0vgA032);
        View viewA0h = AbstractC36435HSq.A0h(c0vgA032.A00);
        c0vgA03.A06(viewA0h != null ? viewA0h.animate().getDuration() : 0L);
        arrayList.add(c0vgA03);
        jy8.A01();
    }

    public C37355Hod(Dialog dialog) throws Resources.NotFoundException {
        A00(dialog.getWindow().getDecorView());
    }
}
