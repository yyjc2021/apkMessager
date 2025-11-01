package p000X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.facebook.fbui.widget.slidingviewgroup.SlidingViewGroup;
import com.facebook.orca.R;
import com.facebook.orca.R$style.C01942;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ift */
/* loaded from: classes8.dex */
public class DialogC39082Ift extends AbstractDialogC37018HhD {
    public static final C41010Jah A0R = new C41010Jah();
    public static final InterfaceC44231KtD A0S = JIR.A00;
    public static final InterfaceC44231KtD A0T = new I0E(1);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public View A04;
    public FrameLayout A05;
    public InterfaceC44223Kt5 A06;
    public InterfaceC121625o4 A07;
    public AbstractC40246J6j A08;
    public InterfaceC44423KwR A09;
    public InterfaceC44231KtD A0A;
    public InterfaceC44231KtD A0B;
    public SlidingViewGroup A0C;
    public Runnable A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public float A0N;
    public float A0O;
    public final AbstractC40271J7q A0P;
    public final Handler A0Q;

    /* JADX WARN: Illegal instructions before constructor call */
    public DialogC39082Ift(Context context, int i) {
        C24750yX.A0G(context, 1);
        if (i == 0) {
            TypedValue typedValueA0g = AbstractC36435HSq.A0g();
            context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f04010f, typedValueA0g, true);
            i = typedValueA0g.resourceId;
            if (i == 0) {
                i = C01942._name_removed__res_0x7f1f04b3;
            }
        }
        super(context, i);
        super.A00 = true;
        super.A02 = false;
        super.A01 = false;
        this.A0P = new I0I(context, this);
        this.A0B = A0T;
        this.A0A = K61.A00;
        this.A0L = true;
        this.A0Q = AnonymousClass001.A09();
        this.A0G = true;
        this.A0F = true;
        this.A0E = true;
        this.A0M = true;
        this.A0O = 1.0f;
        this.A00 = -16777216;
        Context context2 = getContext();
        C24750yX.A0C(context2);
        C42374K5c c42374K5c = new C42374K5c();
        c42374K5c.A00 = new Scroller(context2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A09 = c42374K5c;
        Context context3 = getContext();
        C24750yX.A0C(context3);
        SlidingViewGroup slidingViewGroup = new SlidingViewGroup(context3, null, 0);
        this.A0C = slidingViewGroup;
        slidingViewGroup.A07 = this.A0P;
        if (!slidingViewGroup.A0H) {
            slidingViewGroup.A0H = true;
            slidingViewGroup.requestLayout();
        }
        SlidingViewGroup slidingViewGroup2 = this.A0C;
        if (slidingViewGroup2 != null) {
            InterfaceC44423KwR interfaceC44423KwR = this.A09;
            String str = "transitionConfiguration";
            if (interfaceC44423KwR != null) {
                Integer num = C0RG.A0C;
                slidingViewGroup2.A02 = interfaceC44423KwR.Akk(num);
                InterfaceC44423KwR interfaceC44423KwR2 = this.A09;
                if (interfaceC44423KwR2 != null) {
                    A01(interfaceC44423KwR2.BCF(num), this);
                    SlidingViewGroup slidingViewGroup3 = this.A0C;
                    if (slidingViewGroup3 != null) {
                        slidingViewGroup3.A04(new InterfaceC44231KtD[]{A0S, this.A0B, this.A0A}, true);
                        SlidingViewGroup slidingViewGroup4 = this.A0C;
                        if (slidingViewGroup4 != null) {
                            slidingViewGroup4.A08 = new K63(this);
                            slidingViewGroup4.setFitsSystemWindows(true);
                            FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(getContext());
                            SlidingViewGroup slidingViewGroup5 = this.A0C;
                            if (slidingViewGroup5 != null) {
                                frameLayoutA08.addView(slidingViewGroup5);
                                super.setContentView(frameLayoutA08);
                                this.A05 = frameLayoutA08;
                                if (Build.VERSION.SDK_INT >= 35 && getContext().getApplicationInfo().targetSdkVersion >= 35) {
                                    FrameLayout frameLayout = this.A05;
                                    if (frameLayout == null) {
                                        str = "contentLayout";
                                    } else {
                                        frameLayout.setOnApplyWindowInsetsListener(ViewOnApplyWindowInsetsListenerC42188Jz7.A00);
                                    }
                                }
                                SlidingViewGroup slidingViewGroup6 = this.A0C;
                                if (slidingViewGroup6 != null) {
                                    AbstractC36437HSs.A1K(slidingViewGroup6, this, 2);
                                    return;
                                }
                            }
                        }
                    }
                    C24750yX.A0O("slidingViewGroup");
                }
            }
            C24750yX.A0O(str);
        } else {
            C24750yX.A0O("slidingViewGroup");
        }
        throw C0RU.createAndThrow();
    }

    public static final void A01(Scroller scroller, DialogC39082Ift dialogC39082Ift) {
        SlidingViewGroup slidingViewGroup = dialogC39082Ift.A0C;
        if (slidingViewGroup == null) {
            C24750yX.A0O("slidingViewGroup");
            throw C0RU.createAndThrow();
        }
        C42035JuG c42035JuG = slidingViewGroup.A0A;
        if (c42035JuG != null) {
            Scroller scroller2 = c42035JuG.A0B;
            if (scroller != null) {
                if (scroller2 == scroller) {
                    return;
                }
            } else if (scroller2 == c42035JuG.A0A) {
                return;
            }
            c42035JuG.A0B();
            if (scroller == null) {
                scroller = c42035JuG.A0A;
            }
            c42035JuG.A0B = scroller;
        }
    }

    public static final void A02(DialogC39082Ift dialogC39082Ift) {
        dialogC39082Ift.A0J = true;
        if (!dialogC39082Ift.A0E) {
            dialogC39082Ift.A05(0.0f);
        }
        InterfaceC44423KwR interfaceC44423KwR = dialogC39082Ift.A09;
        if (interfaceC44423KwR != null) {
            Integer num = C0RG.A01;
            A01(interfaceC44423KwR.BCF(num), dialogC39082Ift);
            SlidingViewGroup slidingViewGroup = dialogC39082Ift.A0C;
            if (slidingViewGroup == null) {
                C24750yX.A0O("slidingViewGroup");
            } else {
                InterfaceC44231KtD interfaceC44231KtD = A0S;
                InterfaceC44423KwR interfaceC44423KwR2 = dialogC39082Ift.A09;
                if (interfaceC44423KwR2 != null) {
                    slidingViewGroup.A03(interfaceC44231KtD, interfaceC44423KwR2.Akk(num), false);
                    slidingViewGroup.A0F = false;
                    C42035JuG c42035JuG = slidingViewGroup.A0A;
                    if (c42035JuG != null) {
                        c42035JuG.A0C();
                    }
                    if (dialogC39082Ift.getCurrentFocus() != null) {
                        AbstractC1072652a.A01(dialogC39082Ift.getCurrentFocus());
                    }
                    InterfaceC121625o4 interfaceC121625o4 = dialogC39082Ift.A07;
                    if (interfaceC121625o4 != null) {
                        interfaceC121625o4.C11(dialogC39082Ift);
                        return;
                    }
                    return;
                }
                C24750yX.A0O("transitionConfiguration");
            }
        } else {
            C24750yX.A0O("transitionConfiguration");
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x002e A[PHI: r2
      0x002e: PHI (r2v1 float) = (r2v0 float), (r2v2 float) binds: [B:35:0x0025, B:37:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(DialogC39082Ift dialogC39082Ift, int i, int i2) {
        float f;
        View decorView;
        float f2;
        if (dialogC39082Ift.A0E) {
            int i3 = i2 - i;
            int i4 = dialogC39082Ift.A01;
            if (i3 > i4) {
                i3 = i4;
            }
            f = (i3 * dialogC39082Ift.A0O) / i4;
        } else {
            f = dialogC39082Ift.A0O;
        }
        dialogC39082Ift.A0N = f;
        Window window = dialogC39082Ift.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        int i5 = dialogC39082Ift.A00;
        float f3 = dialogC39082Ift.A0N;
        float f4 = 0.0f;
        if (0.0f < f3) {
            f4 = f3;
            f2 = 1.0f > f3 ? f4 : 1.0f;
        }
        decorView.setBackgroundColor(AbstractC43351vP.A06(i5, (int) (255.0f * f2)));
    }

    public final void A04() {
        if (getCurrentFocus() != null) {
            AbstractC1072652a.A01(getCurrentFocus());
        }
        super.dismiss();
    }

    @NeverInline
    public final void A05(float f) {
        if (this.A0O != f) {
            this.A0O = f;
            A03(this, this.A03, this.A02);
        }
    }

    public final void A06(int i) {
        SlidingViewGroup slidingViewGroup = this.A0C;
        if (slidingViewGroup == null) {
            C24750yX.A0O("slidingViewGroup");
            throw C0RU.createAndThrow();
        }
        slidingViewGroup.A04 = i;
    }

    public final void A07(InterfaceC44423KwR interfaceC44423KwR) {
        this.A09 = interfaceC44423KwR;
        SlidingViewGroup slidingViewGroup = this.A0C;
        if (slidingViewGroup == null) {
            C24750yX.A0O("slidingViewGroup");
            throw C0RU.createAndThrow();
        }
        Integer num = C0RG.A0C;
        slidingViewGroup.A02 = interfaceC44423KwR.Akk(num);
        A01(interfaceC44423KwR.BCF(num), this);
    }

    public final void A08(InterfaceC44231KtD interfaceC44231KtD) {
        this.A0A = interfaceC44231KtD;
        SlidingViewGroup slidingViewGroup = this.A0C;
        if (slidingViewGroup == null) {
            C24750yX.A0O("slidingViewGroup");
            throw C0RU.createAndThrow();
        }
        InterfaceC44231KtD interfaceC44231KtD2 = this.A0B;
        InterfaceC44231KtD interfaceC44231KtD3 = A0S;
        slidingViewGroup.A04(interfaceC44231KtD2 == null ? interfaceC44231KtD == null ? new InterfaceC44231KtD[]{interfaceC44231KtD3} : new InterfaceC44231KtD[]{interfaceC44231KtD3, interfaceC44231KtD} : interfaceC44231KtD == null ? new InterfaceC44231KtD[]{interfaceC44231KtD3, interfaceC44231KtD2} : new InterfaceC44231KtD[]{interfaceC44231KtD3, interfaceC44231KtD2, interfaceC44231KtD}, isShowing());
    }

    public final void A09(InterfaceC44231KtD interfaceC44231KtD) {
        C24750yX.A0G(interfaceC44231KtD, 0);
        this.A0B = interfaceC44231KtD;
        SlidingViewGroup slidingViewGroup = this.A0C;
        if (slidingViewGroup == null) {
            C24750yX.A0O("slidingViewGroup");
            throw C0RU.createAndThrow();
        }
        InterfaceC44231KtD interfaceC44231KtD2 = this.A0A;
        InterfaceC44231KtD interfaceC44231KtD3 = A0S;
        slidingViewGroup.A04(interfaceC44231KtD2 == null ? new InterfaceC44231KtD[]{interfaceC44231KtD3, interfaceC44231KtD} : new InterfaceC44231KtD[]{interfaceC44231KtD3, interfaceC44231KtD, interfaceC44231KtD2}, isShowing());
    }

    public final void A0A(Integer num) {
        C24750yX.A0G(num, 0);
        InterfaceC44223Kt5 interfaceC44223Kt5 = this.A06;
        if (interfaceC44223Kt5 != null) {
            interfaceC44223Kt5.Bt3(num);
        }
        if (this.A0H && num == C0RG.A01) {
            return;
        }
        if (this.A0I && num == C0RG.A0C) {
            return;
        }
        super.cancel();
    }

    public final void A0B(boolean z) {
        SlidingViewGroup slidingViewGroup = this.A0C;
        if (slidingViewGroup == null) {
            C24750yX.A0O("slidingViewGroup");
            throw C0RU.createAndThrow();
        }
        slidingViewGroup.A0B = z;
    }

    public final void A0C(boolean z) {
        if (this.A0E != z) {
            this.A0E = z;
            A03(this, this.A03, this.A02);
        }
    }

    public final void A0D(boolean z) {
        SlidingViewGroup slidingViewGroup = this.A0C;
        if (slidingViewGroup == null) {
            C24750yX.A0O("slidingViewGroup");
            throw C0RU.createAndThrow();
        }
        slidingViewGroup.A0C = z;
    }

    public final void A0E(boolean z, int i) {
        Paint paintA0U;
        SlidingViewGroup slidingViewGroup = this.A0C;
        if (slidingViewGroup == null) {
            C24750yX.A0O("slidingViewGroup");
            throw C0RU.createAndThrow();
        }
        slidingViewGroup.A0G = z;
        if (i == 0) {
            paintA0U = null;
        } else {
            paintA0U = AbstractC36435HSq.A0U();
            AbstractC36435HSq.A1R(paintA0U);
            paintA0U.setColor(i);
        }
        slidingViewGroup.A05 = paintA0U;
    }

    public final void A0F(boolean z, boolean z2) {
        InterfaceC44231KtD interfaceC44231KtD;
        Activity activityA00 = AbstractC460220k.A00(getContext());
        if (activityA00 == null || !(activityA00.isFinishing() || activityA00.isDestroyed())) {
            this.A0J = false;
            InterfaceC44423KwR interfaceC44423KwR = this.A09;
            String str = "transitionConfiguration";
            if (interfaceC44423KwR != null) {
                Integer num = C0RG.A00;
                A01(interfaceC44423KwR.BCF(num), this);
                InterfaceC44423KwR interfaceC44423KwR2 = this.A09;
                if (interfaceC44423KwR2 != null) {
                    int iAkk = interfaceC44423KwR2.Akk(num);
                    SlidingViewGroup slidingViewGroup = this.A0C;
                    str = "slidingViewGroup";
                    if (slidingViewGroup != null) {
                        slidingViewGroup.A0F = true;
                        super.show();
                        if ((!z && !AbstractC879047q.A00(getContext())) || (interfaceC44231KtD = this.A0A) == null) {
                            interfaceC44231KtD = this.A0B;
                        }
                        slidingViewGroup.A03(interfaceC44231KtD, iAkk, z2);
                        if (slidingViewGroup.getChildCount() == 0) {
                            C18960nH.A0G("BottomSheetDialog", "You cannot show a dialog with no content.");
                            return;
                        }
                        return;
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        A0A(C0RG.A0Y);
    }

    @Override // p000X.AbstractDialogC37018HhD, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = this.A0Q;
        if (C24750yX.areEqual(looperMyLooper, handler.getLooper())) {
            A02(this);
        } else {
            handler.post(new RunnableC42921KQz(this));
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C24750yX.A0G(accessibilityEvent, 0);
        if (accessibilityEvent.getEventType() == 32) {
            return true;
        }
        return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        if (this.A0F) {
            A0A(C0RG.A01);
        }
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        this.A0F = z;
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        this.A0G = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0026  */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        C24750yX.A0G(view, 0);
        View view2 = this.A04;
        if (view2 == null) {
            view2 = null;
        }
        if (view2 == null) {
            this.A04 = view;
            SlidingViewGroup slidingViewGroup = this.A0C;
            if (layoutParams != null) {
                if (slidingViewGroup != null) {
                    slidingViewGroup.addView(view);
                    return;
                }
            } else if (slidingViewGroup != null) {
                slidingViewGroup.addView(view, layoutParams);
                return;
            }
        } else {
            SlidingViewGroup slidingViewGroup2 = this.A0C;
            if (slidingViewGroup2 != null) {
                slidingViewGroup2.removeView(view2);
                C41010Jah.A00(view2, A0R);
                this.A04 = view;
                SlidingViewGroup slidingViewGroup3 = this.A0C;
                if (layoutParams != null) {
                }
            }
        }
        C24750yX.A0O("slidingViewGroup");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractDialogC37018HhD, android.app.Dialog
    public void show() {
        A0F(false, false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DialogC39082Ift(Context context) {
        this(context, 0);
        C24750yX.A0G(context, 1);
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        SlidingViewGroup slidingViewGroup = this.A0C;
        if (slidingViewGroup == null) {
            C24750yX.A0O("slidingViewGroup");
            throw C0RU.createAndThrow();
        }
        View viewA0C = ECF.A0C(layoutInflaterFrom, slidingViewGroup, i);
        C24750yX.A0C(viewA0C);
        setContentView(viewA0C, null);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        C24750yX.A0G(view, 0);
        setContentView(view, null);
    }
}
