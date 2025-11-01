package p000X;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.facebook.orca.R$style.C01942;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LEK extends Dialog {
    public static final InterfaceC50439OSs A0N = new LEI(0);
    public static final InterfaceC50439OSs A0O = new LEI(2);
    public float A00;
    public float A01;
    public int A02;
    public Context A03;
    public FrameLayout A04;
    public C47642Mll A05;
    public C48299Myr A06;
    public InterfaceC50438OSr A07;
    public InterfaceC50439OSs A08;
    public InterfaceC50439OSs A09;
    public LEH A0A;
    public C36809Hdd A0B;
    public Float A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public View A0K;
    public final Handler A0L;
    public final OXU A0M;

    public LEK(Context context, Integer num, final boolean z) {
        Integer num2;
        super(context, C01942._name_removed__res_0x7f1f00d2);
        this.A0M = new LEJ(this);
        this.A09 = A0O;
        this.A08 = new LEI(1);
        this.A0H = false;
        this.A0L = AnonymousClass001.A09();
        this.A0F = true;
        this.A0E = true;
        this.A0D = true;
        this.A0J = true;
        this.A01 = 1.0f;
        this.A00 = 1.0f;
        this.A0C = null;
        this.A02 = -16777216;
        this.A0I = false;
        this.A0G = false;
        Context context2 = getContext();
        this.A03 = context2;
        LEH leh = new LEH(context2);
        leh.A02 = new C0B7();
        leh.A0F = true;
        leh.A0G = true;
        leh.A0B = AnonymousClass001.A0x();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        leh.A0A = copyOnWriteArrayList;
        leh.A0C = true;
        leh.A0D = true;
        leh.A00 = -1;
        leh.A0H = false;
        leh.A0I = true;
        LN4 ln4 = new LN4(leh);
        if (leh.A07 == null) {
            Context context3 = leh.getContext();
            LF0 lf0 = new LF0();
            lf0.A02 = -1;
            lf0.A0D = new LFm(lf0);
            lf0.A09 = leh;
            lf0.A0C = ln4;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context3);
            context3.getResources().getDisplayMetrics();
            lf0.A06 = viewConfiguration.getScaledTouchSlop();
            lf0.A00 = viewConfiguration.getScaledMaximumFlingVelocity();
            lf0.A01 = viewConfiguration.getScaledMinimumFlingVelocity();
            Scroller scroller = new Scroller(context3);
            lf0.A0B = scroller;
            lf0.A0A = scroller;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            leh.A07 = lf0;
        }
        copyOnWriteArrayList.add(new LEL(leh));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0A = leh;
        leh.A0A.add(this.A0M);
        LEH leh2 = this.A0A;
        C48299Myr c48299Myr = this.A06;
        leh2.A00 = (c48299Myr == null || (num2 = c48299Myr.A01.A02) == null) ? -1 : num2.intValue();
        leh2.A03(new InterfaceC50439OSs[]{A0N, this.A09, this.A08}, true);
        A01(this);
        LEH leh3 = this.A0A;
        leh3.A03 = new C47643Mlm(this);
        LF0 lf02 = leh3.A07;
        C48299Myr c48299Myr2 = this.A06;
        lf02.A0A(c48299Myr2 == null ? null : c48299Myr2.A00());
        FrameLayout frameLayout = new FrameLayout(this.A03);
        this.A04 = frameLayout;
        frameLayout.addView(this.A0A);
        if (num != null) {
            C36809Hdd c36809Hdd = new C36809Hdd(this.A03);
            this.A0B = c36809Hdd;
            c36809Hdd.A05(true);
            this.A0B.A04(!z);
            this.A0B.A06.A00.add(new C36944Hfu(this, 0));
            this.A0B.A03(num);
            this.A0B.addView(this.A04);
            super.setContentView(this.A0B);
        } else {
            FrameLayout frameLayout2 = this.A04;
            if (AbstractC41561rs.A01(getContext())) {
                C0B9.A00(frameLayout2, new InterfaceC11400Ue() { // from class: X.NcT
                    @Override // p000X.InterfaceC11400Ue
                    public final C0A1 BpV(View view, C0A1 c0a1) {
                        boolean z2 = z;
                        C0PO c0poA0C = c0a1.A00.A0C(135);
                        if ((view instanceof FrameLayout) && !z2) {
                            ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(view);
                            marginLayoutParamsA0i.bottomMargin = c0poA0C.A00;
                            marginLayoutParamsA0i.topMargin = c0poA0C.A03;
                        }
                        return C0A1.A01;
                    }
                });
            }
            super.setContentView(this.A04);
        }
        AbstractC36437HSs.A1K(this.A0A, this, 0);
    }

    public static void A00(LEK lek) {
        InputMethodManager inputMethodManager;
        Integer num;
        Window window = lek.getWindow();
        LEH leh = lek.A0A;
        if (!leh.hasWindowFocus() || lek.A0G) {
            lek.A04();
        }
        if (window != null) {
            window.setFlags(8, 8);
        }
        lek.A0H = true;
        Set set = leh.A0B;
        InterfaceC50439OSs interfaceC50439OSs = A0N;
        if (set.contains(interfaceC50439OSs)) {
            leh.A0B.remove(interfaceC50439OSs);
        }
        if (!lek.A0D) {
            lek.A05(0.0f);
        }
        LF0 lf0 = leh.A07;
        C48299Myr c48299Myr = lek.A06;
        lf0.A0A(c48299Myr == null ? null : c48299Myr.A00());
        C48299Myr c48299Myr2 = lek.A06;
        leh.A02(interfaceC50439OSs, (c48299Myr2 == null || (num = c48299Myr2.A01.A02) == null) ? -1 : num.intValue(), false);
        leh.A0F = false;
        leh.A07.A08();
        View currentFocus = lek.getCurrentFocus();
        if (currentFocus == null || (inputMethodManager = (InputMethodManager) currentFocus.getContext().getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }

    public static void A01(LEK lek) {
        LEH leh = lek.A0A;
        Set set = leh.A0B;
        InterfaceC50439OSs interfaceC50439OSs = A0N;
        if (set.contains(interfaceC50439OSs)) {
            return;
        }
        leh.A0B.add(interfaceC50439OSs);
    }

    public static void A02(LEK lek, float f) {
        ColorDrawable colorDrawable;
        Float f2 = lek.A0C;
        float fFloatValue = f2 != null ? f2.floatValue() : f * lek.A01;
        Window window = lek.getWindow();
        if (window != null) {
            ViewGroup viewGroup = (ViewGroup) window.getDecorView();
            View childAt = viewGroup.getChildAt(0);
            View view = viewGroup;
            if (childAt != null) {
                view = childAt;
            }
            int iA06 = AbstractC43351vP.A06(lek.A02, (int) (Math.min(1.0f, Math.max(0.0f, fFloatValue)) * 255.0f));
            Drawable background = view.getBackground();
            if (background instanceof ColorDrawable) {
                colorDrawable = (ColorDrawable) background;
            } else {
                colorDrawable = new ColorDrawable();
                view.setBackground(colorDrawable);
            }
            colorDrawable.setColor(iA06);
        }
    }

    public static InterfaceC50439OSs[] A03(InterfaceC50439OSs interfaceC50439OSs, InterfaceC50439OSs interfaceC50439OSs2) {
        InterfaceC50439OSs interfaceC50439OSs3 = A0N;
        return interfaceC50439OSs == null ? interfaceC50439OSs2 == null ? new InterfaceC50439OSs[]{interfaceC50439OSs3} : new InterfaceC50439OSs[]{interfaceC50439OSs3, interfaceC50439OSs2} : interfaceC50439OSs2 == null ? new InterfaceC50439OSs[]{interfaceC50439OSs3, interfaceC50439OSs} : new InterfaceC50439OSs[]{interfaceC50439OSs3, interfaceC50439OSs, interfaceC50439OSs2};
    }

    public void A04() {
        InputMethodManager inputMethodManager;
        View currentFocus = getCurrentFocus();
        if (currentFocus != null && (inputMethodManager = (InputMethodManager) currentFocus.getContext().getSystemService("input_method")) != null) {
            AbstractC22359AkK.A1A(currentFocus, inputMethodManager);
        }
        super.dismiss();
    }

    public void A05(float f) {
        if (this.A01 != f) {
            this.A01 = f;
            A02(this, this.A00);
        }
    }

    public void A06(InterfaceC50439OSs interfaceC50439OSs) {
        this.A09 = interfaceC50439OSs;
        this.A0A.A03(A03(interfaceC50439OSs, this.A08), isShowing());
    }

    public void A07(Integer num) {
        InterfaceC50438OSr interfaceC50438OSr = this.A07;
        if (interfaceC50438OSr == null || interfaceC50438OSr.Bt2(num)) {
            super.cancel();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        A07(C0RG.A0Y);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = this.A0L;
        if (looperMyLooper == handler.getLooper()) {
            A00(this);
        } else {
            handler.post(new Runnable() { // from class: X.O6z
                public static final String __redex_internal_original_name = "FoaBottomSheetDialog$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    LEK.A00(this.A00);
                }
            });
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 32) {
            return true;
        }
        return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        if (this.A0E) {
            A07(C0RG.A01);
        }
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        this.A0E = z;
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        this.A0F = z;
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        setContentView(ECF.A0C(LayoutInflater.from(getContext()), this.A0A, i), null);
    }

    @Override // android.app.Dialog
    public void show() {
        InterfaceC50439OSs interfaceC50439OSs;
        AccessibilityManager accessibilityManager;
        Integer num;
        this.A0H = false;
        A01(this);
        LEH leh = this.A0A;
        LF0 lf0 = leh.A07;
        C48299Myr c48299Myr = this.A06;
        lf0.A0A(c48299Myr == null ? null : c48299Myr.A00());
        C48299Myr c48299Myr2 = this.A06;
        int iIntValue = (c48299Myr2 == null || (num = c48299Myr2.A01.A02) == null) ? -1 : num.intValue();
        leh.A0F = true;
        super.show();
        Context context = this.A03;
        if ((!Boolean.getBoolean(C18M.A00(461)) && (context == null || (accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility")) == null || !accessibilityManager.isTouchExplorationEnabled())) || (interfaceC50439OSs = this.A08) == null) {
            interfaceC50439OSs = this.A09;
        }
        leh.A02(interfaceC50439OSs, iIntValue, this.A0I);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        View view2 = this.A0K;
        if (view2 != null) {
            this.A0A.removeView(view2);
        }
        this.A0K = view;
        LEH leh = this.A0A;
        if (layoutParams == null) {
            leh.addView(view);
        } else {
            leh.addView(view, layoutParams);
        }
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        setContentView(view, null);
    }
}
