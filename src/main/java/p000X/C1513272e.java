package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.widget.CustomFrameLayout;
import kotlin.jvm.functions.Function1;

/* renamed from: X.72e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1513272e extends CustomFrameLayout {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public VelocityTracker A04;
    public C1514772y A05;
    public C1513572i A06;
    public InterfaceC60152UAw A07;
    public boolean A08;
    public final C1514772y A09;

    public C1513272e(Context context) throws Resources.NotFoundException {
        String str;
        super(context, null, 0);
        C1513572i c1513572i = new C1513572i(context, null, 0);
        c1513572i.A08 = true;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 80;
        linearLayout.setLayoutParams(layoutParams);
        c1513572i.A03 = new FbFrameLayout(context);
        c1513572i.A05 = new CustomFrameLayout(context);
        CustomFrameLayout customFrameLayout = new CustomFrameLayout(context);
        c1513572i.A04 = customFrameLayout;
        customFrameLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
        FbFrameLayout fbFrameLayout = c1513572i.A03;
        if (fbFrameLayout == null) {
            str = "handleContainer";
        } else {
            linearLayout.addView(fbFrameLayout);
            CustomFrameLayout customFrameLayout2 = c1513572i.A05;
            if (customFrameLayout2 != null) {
                linearLayout.addView(customFrameLayout2);
                linearLayout.addView(c1513572i.A04);
                float dimension = c1513572i.getResources().getDimension(C01882._name_removed__res_0x7f19000e);
                CardView cardView = new CardView(context, null);
                cardView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadii(new float[]{dimension, dimension, dimension, dimension, 0.0f, 0.0f, 0.0f, 0.0f});
                cardView.setBackgroundColor(0);
                cardView.setBackground(gradientDrawable);
                cardView.setClipToOutline(true);
                cardView.addView(linearLayout);
                c1513572i.addView(cardView);
                c1513572i.A00 = ViewConfiguration.get(context).getScaledTouchSlop();
                c1513572i.A01 = new Rect();
                c1513572i.A09 = false;
                c1513572i.A0A = false;
                c1513572i.A0B = false;
                c1513572i.A0C = false;
                c1513572i.A0D = false;
                this.A06 = c1513572i;
                c1513572i.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
                C1513572i c1513572i2 = this.A06;
                addView(c1513572i2 == null ? A0U() : c1513572i2);
                C1513572i c1513572i3 = this.A06;
                this.A09 = new C1514772y(c1513572i3 == null ? A0U() : c1513572i3, 250L);
                this.A08 = true;
                return;
            }
            str = "headerContainer";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final int A00(C1513272e c1513272e) {
        View view;
        Object parent = c1513272e.getParent();
        if (!(parent instanceof View) || (view = (View) parent) == null) {
            return 0;
        }
        return view.getHeight();
    }

    public static final void A01(MotionEvent motionEvent, C1513272e c1513272e) {
        if (c1513272e.A04 != null) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setLocation(motionEvent.getRawX(), motionEvent.getRawY());
            VelocityTracker velocityTracker = c1513272e.A04;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEventObtain);
            }
        }
    }

    public static final void A02(C1513272e c1513272e, float f) {
        C1514772y c1514772y = c1513272e.A05;
        if (c1514772y != null) {
            int i = (int) (c1513272e.A02 + ((c1513272e.A01 - r2) * f));
            View view = c1514772y.A00;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = i;
                view.setLayoutParams(layoutParams);
                view.requestLayout();
            }
        }
    }

    public final C1513572i A0U() {
        C1513572i c1513572i = this.A06;
        if (c1513572i != null) {
            return c1513572i;
        }
        C24750yX.A0O("containerView");
        throw C0RU.createAndThrow();
    }

    public final void A0V(boolean z) {
        int iA00;
        Function1 c22405Al5;
        C56617SLs c56617SLs = new C56617SLs(this, false, z);
        C1514772y c1514772y = this.A09;
        if (z) {
            iA00 = this.A00;
            c22405Al5 = new C22405Al5(this, 15);
        } else {
            iA00 = A00(this);
            c22405Al5 = C160707fw.A00;
        }
        c1514772y.A00(c56617SLs, c22405Al5, iA00);
        int i = z ^ true ? this.A01 : this.A02;
        C1514772y c1514772y2 = this.A05;
        if (c1514772y2 != null) {
            c1514772y2.A00(null, C160707fw.A00, i);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(167339417);
        super.onSizeChanged(i, i2, i3, i4);
        if (A0U().getLayoutParams() == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A0C(669245212, iA06);
            throw illegalStateExceptionA0O;
        }
        if (i != i3) {
            A0U().getLayoutParams().width = i;
        }
        A0U().getLayoutParams().height = this.A00;
        A0U().requestLayout();
        C0DX.A0C(601731187, iA06);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        InterfaceC60152UAw interfaceC60152UAw;
        int iA06 = C0DX.A06(1832448627);
        super.onWindowFocusChanged(z);
        if (z && (interfaceC60152UAw = this.A07) != null) {
            interfaceC60152UAw.CQb(this.A08);
        }
        C0DX.A0C(2073740482, iA06);
    }
}
