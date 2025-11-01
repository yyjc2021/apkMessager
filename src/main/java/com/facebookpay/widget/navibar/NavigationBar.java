package com.facebookpay.widget.navibar;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import p000X.AbstractC165597oP;
import p000X.AbstractC43441vY;
import p000X.AnonymousClass001;
import p000X.C0K8;
import p000X.C0R7;
import p000X.C0RU;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C40984JaE;
import p000X.C4Np;
import p000X.C95914eP;
import p000X.InterfaceC23460v8;
import p000X.JA4;
import p000X.JG5;
import p000X.JG6;
import p000X.LHL;
import p000X.SX9;
import p000X.TY1;
import p000X.U59;
import p000X.U5A;

/* loaded from: classes11.dex */
public final class NavigationBar extends FrameLayout {
    public static final /* synthetic */ C0K8[] A0g = {new C0R7(NavigationBar.class, "title", "getTitle()Ljava/lang/String;", 0), new C0R7(NavigationBar.class, "titleIcon", "getTitleIcon()Lcom/facebookpay/widget/style/Icon;", 0), new C0R7(NavigationBar.class, "leftIconButtonIcon", "getLeftIconButtonIcon()Lcom/facebookpay/widget/style/Icon;", 0), new C0R7(NavigationBar.class, "isLeftProfileIcon", "isLeftProfileIcon()Z", 0), new C0R7(NavigationBar.class, "leftIconButtonOnClickListener", "getLeftIconButtonOnClickListener()Landroid/view/View$OnClickListener;", 0), new C0R7(NavigationBar.class, "leftTextButtonText", "getLeftTextButtonText()Ljava/lang/String;", 0), new C0R7(NavigationBar.class, "isRightProfileIcon", "isRightProfileIcon()Z", 0), new C0R7(NavigationBar.class, "rightIconButtonIcon", "getRightIconButtonIcon()Lcom/facebookpay/widget/style/Icon;", 0), new C0R7(NavigationBar.class, "rightIconButtonOnClickListener", "getRightIconButtonOnClickListener()Landroid/view/View$OnClickListener;", 0), new C0R7(NavigationBar.class, "rightTextButtonText", "getRightTextButtonText()Ljava/lang/String;", 0), new C0R7(NavigationBar.class, "leftIconButtonEnable", "getLeftIconButtonEnable()Z", 0), new C0R7(NavigationBar.class, "rightIconButtonEnable", "getRightIconButtonEnable()Z", 0), new C0R7(NavigationBar.class, "leftTextButtonEnable", "getLeftTextButtonEnable()Z", 0), new C0R7(NavigationBar.class, "rightTextButtonEnable", "getRightTextButtonEnable()Z", 0), new C0R7(NavigationBar.class, "navBarClickableActionsEnable", "getNavBarClickableActionsEnable()Z", 0), new C0R7(NavigationBar.class, "progressIconShow", "getProgressIconShow()Z", 0), new C0R7(NavigationBar.class, "leftIconButtonLabel", "getLeftIconButtonLabel()Ljava/lang/String;", 0), new C0R7(NavigationBar.class, "leftTextButtonHint", "getLeftTextButtonHint()Ljava/lang/String;", 0), new C0R7(NavigationBar.class, "rightIconButtonLabel", "getRightIconButtonLabel()Ljava/lang/String;", 0), new C0R7(NavigationBar.class, "rightTextButtonHint", "getRightTextButtonHint()Ljava/lang/String;", 0), new C0R7(NavigationBar.class, "leftTextButtonOnClickListener", "getLeftTextButtonOnClickListener()Landroid/view/View$OnClickListener;", 0), new C0R7(NavigationBar.class, "rightTextButtonOnClickListener", "getRightTextButtonOnClickListener()Landroid/view/View$OnClickListener;", 0), new C0R7(NavigationBar.class, "bottomDividerVisible", "getBottomDividerVisible()Z", 0)};
    public int A00;
    public int A01;
    public int A02;
    public View A03;
    public ImageView A04;
    public ImageView A05;
    public ImageView A06;
    public LinearLayout A07;
    public LinearLayout A08;
    public LinearLayout A09;
    public ProgressBar A0A;
    public TextView A0B;
    public TextView A0C;
    public TextView A0D;
    public LHL A0E;
    public boolean A0F;
    public final TY1 A0G;
    public final InterfaceC23460v8 A0H;
    public final InterfaceC23460v8 A0I;
    public final InterfaceC23460v8 A0J;
    public final InterfaceC23460v8 A0K;
    public final InterfaceC23460v8 A0L;
    public final InterfaceC23460v8 A0M;
    public final InterfaceC23460v8 A0N;
    public final InterfaceC23460v8 A0O;
    public final InterfaceC23460v8 A0P;
    public final InterfaceC23460v8 A0Q;
    public final InterfaceC23460v8 A0R;
    public final InterfaceC23460v8 A0S;
    public final InterfaceC23460v8 A0T;
    public final InterfaceC23460v8 A0U;
    public final InterfaceC23460v8 A0V;
    public final InterfaceC23460v8 A0W;
    public final InterfaceC23460v8 A0X;
    public final InterfaceC23460v8 A0Y;
    public final InterfaceC23460v8 A0Z;
    public final InterfaceC23460v8 A0a;
    public final InterfaceC23460v8 A0b;
    public final InterfaceC23460v8 A0c;
    public final InterfaceC23460v8 A0d;
    public final TY1 A0e;
    public final TY1 A0f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationBar(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0e = new TY1(this, 5);
        this.A0G = new TY1(this, 4);
        this.A0f = new TY1(this, 6);
        this.A0c = new U59(this, 8);
        this.A0d = new U5A(context, this, 2);
        this.A0L = new U5A(context, this, 3);
        this.A0I = new U59(this, false, 13);
        this.A0N = new U59(this, 14);
        this.A0R = new U59(this, 15);
        this.A0J = new U59(this, false, 16);
        this.A0V = new U5A(context, this, 4);
        this.A0X = new U59(this, 17);
        this.A0b = new U59(this, 0);
        this.A0K = new U59(this, false, 1);
        this.A0U = new U59(this, false, 2);
        this.A0O = new U5A(context, this, false, 0);
        this.A0Y = new U5A(context, this, false, 1);
        this.A0S = new U59(this, false, 3);
        this.A0T = new U59(this, false, 4);
        this.A0M = new U59(this, 5);
        this.A0P = new U59(this, 6);
        this.A0W = new U59(this, 7);
        this.A0Z = new U59(this, 9);
        this.A0Q = new U59(this, 10);
        this.A0a = new U59(this, 11);
        this.A0H = new U59(this, false, 12);
        JA4 ja4A01 = C95914eP.A01();
        C24750yX.A0F(ja4A01);
        this.A0E = new LHL(context, ja4A01);
        ja4A01.A01(context);
        View.inflate(this.A0E, C01932._name_removed__res_0x7f1e020b, this);
        this.A08 = (LinearLayout) findViewById(R.id._name_removed__res_0x7f0b0f4e);
        this.A07 = (LinearLayout) findViewById(R.id._name_removed__res_0x7f0b0f4c);
        this.A09 = (LinearLayout) findViewById(R.id._name_removed__res_0x7f0b0f4f);
        this.A06 = (ImageView) findViewById(R.id._name_removed__res_0x7f0b1713);
        this.A0D = (TextView) findViewById(R.id._name_removed__res_0x7f0b1717);
        this.A04 = (ImageView) findViewById(R.id._name_removed__res_0x7f0b0c76);
        this.A0B = (TextView) findViewById(R.id._name_removed__res_0x7f0b0c7c);
        this.A0C = (TextView) findViewById(R.id._name_removed__res_0x7f0b1336);
        this.A05 = (ImageView) findViewById(R.id._name_removed__res_0x7f0b132e);
        Context context2 = this.A0E;
        Context context3 = context2;
        this.A03 = new View(context2 == null ? getContext() : context2);
        this.A0A = (ProgressBar) findViewById(R.id._name_removed__res_0x7f0b122d);
        View view = this.A03;
        String str = "bottomDivider";
        if (view != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            addView(view, layoutParams);
            TextView textView = this.A0D;
            if (textView != null) {
                JG5.A00(textView, SX9.A0s);
                TextView textView2 = this.A0B;
                if (textView2 != null) {
                    SX9 sx9 = SX9.A0x;
                    JG5.A00(textView2, sx9);
                    TextView textView3 = this.A0C;
                    if (textView3 != null) {
                        JG5.A00(textView3, sx9);
                        TextView textView4 = this.A0B;
                        if (textView4 != null) {
                            A00(textView4);
                            TextView textView5 = this.A0C;
                            if (textView5 != null) {
                                A00(textView5);
                                ProgressBar progressBar = this.A0A;
                                if (progressBar == null) {
                                    str = "progressIcon";
                                } else {
                                    Drawable indeterminateDrawable = progressBar.getIndeterminateDrawable();
                                    if (indeterminateDrawable != null) {
                                        C40984JaE c40984JaEA04 = C95914eP.A04();
                                        C24750yX.A0F(context3 == null ? getContext() : context3);
                                        indeterminateDrawable.setColorFilter(c40984JaEA04.A01(25), PorterDuff.Mode.MULTIPLY);
                                    }
                                    Context context4 = context3 == null ? getContext() : context3;
                                    C95914eP.A04();
                                    TypedArray typedArrayObtainStyledAttributes = context4.obtainStyledAttributes(C01942._name_removed__res_0x7f1f012f, AbstractC43441vY.A0k);
                                    View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b0f51);
                                    C24750yX.A0C(viewFindViewById);
                                    JG6.A00(viewFindViewById, typedArrayObtainStyledAttributes.getResourceId(1, C01942._name_removed__res_0x7f1f0131));
                                    ImageView imageView = this.A06;
                                    if (imageView == null) {
                                        str = "titleIconView";
                                    } else {
                                        JG6.A00(imageView, typedArrayObtainStyledAttributes.getResourceId(3, C01942._name_removed__res_0x7f1f0137));
                                        TextView textView6 = this.A0D;
                                        if (textView6 != null) {
                                            JG6.A00(textView6, typedArrayObtainStyledAttributes.getResourceId(4, C01942._name_removed__res_0x7f1f0136));
                                            View view2 = this.A03;
                                            if (view2 != null) {
                                                JG6.A00(view2, typedArrayObtainStyledAttributes.getResourceId(0, C01942._name_removed__res_0x7f1f0130));
                                                TextView textView7 = this.A0B;
                                                if (textView7 != null) {
                                                    JG6.A00(textView7, typedArrayObtainStyledAttributes.getResourceId(2, C01942._name_removed__res_0x7f1f0133));
                                                    TextView textView8 = this.A0C;
                                                    if (textView8 != null) {
                                                        JG6.A00(textView8, typedArrayObtainStyledAttributes.getResourceId(2, C01942._name_removed__res_0x7f1f0133));
                                                        ImageView imageView2 = this.A04;
                                                        if (imageView2 == null) {
                                                            str = "leftIconButton";
                                                        } else {
                                                            JG6.A00(imageView2, C01942._name_removed__res_0x7f1f0135);
                                                            ImageView imageView3 = this.A05;
                                                            if (imageView3 == null) {
                                                                str = "rightIconButton";
                                                            } else {
                                                                JG6.A00(imageView3, C01942._name_removed__res_0x7f1f0135);
                                                                typedArrayObtainStyledAttributes.recycle();
                                                                context3 = context3 == null ? getContext() : context3;
                                                                C24750yX.A0F(context3);
                                                                View view3 = this.A03;
                                                                if (view3 != null) {
                                                                    C24750yX.A0G(context3, 0);
                                                                    ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                                                                    int iApplyDimension = (int) TypedValue.applyDimension(1, 0.5f, C18O.A08(context3));
                                                                    layoutParams2.height = iApplyDimension == 0 ? 1 : iApplyDimension;
                                                                    C40984JaE c40984JaEA042 = C95914eP.A04();
                                                                    C24750yX.A0C(getContext());
                                                                    setBackgroundColor(c40984JaEA042.A01(2));
                                                                    View view4 = this.A03;
                                                                    if (view4 != null) {
                                                                        C40984JaE c40984JaEA043 = C95914eP.A04();
                                                                        C24750yX.A0C(view4.getContext());
                                                                        view4.setBackgroundColor(c40984JaEA043.A01(19));
                                                                        return;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        C24750yX.A0O("titleTextView");
                                    }
                                }
                                C24750yX.A0O(str);
                            }
                        }
                        C24750yX.A0O("leftTextButton");
                    }
                    C24750yX.A0O("rightTextButton");
                } else {
                    C24750yX.A0O("leftTextButton");
                }
            } else {
                C24750yX.A0O("titleTextView");
            }
        } else {
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }

    public static final void A00(TextView textView) throws Resources.NotFoundException {
        Context context = textView.getContext();
        C95914eP.A04();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C01942._name_removed__res_0x7f1f0145, AbstractC43441vY.A0j);
        StateListDrawable stateListDrawable = new StateListDrawable();
        int[] iArr = {android.R.attr.state_pressed};
        C40984JaE c40984JaEA04 = C95914eP.A04();
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        if (drawable == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        stateListDrawable.addState(iArr, c40984JaEA04.A05(context, drawable, C95914eP.A04().A01(23)));
        stateListDrawable.addState(new int[]{-16842919}, null);
        int[] iArr2 = {android.R.attr.state_focused};
        C40984JaE c40984JaEA042 = C95914eP.A04();
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(1);
        if (drawable2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        stateListDrawable.addState(iArr2, c40984JaEA042.A05(context, drawable2, C95914eP.A04().A01(23)));
        stateListDrawable.addState(new int[]{-16842908}, null);
        textView.setBackground(stateListDrawable);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static final void A01(NavigationBar navigationBar) {
        String str;
        LinearLayout linearLayout = navigationBar.A08;
        if (linearLayout == null) {
            str = "navbarLeftContainer";
        } else {
            float measuredWidth = linearLayout.getMeasuredWidth();
            if (navigationBar.A07 == null) {
                str = "navbarCenterContainer";
            } else {
                float measuredWidth2 = r0.getMeasuredWidth() * 0.6f;
                LinearLayout linearLayout2 = navigationBar.A09;
                if (linearLayout2 != null) {
                    float measuredWidth3 = linearLayout2.getMeasuredWidth();
                    float f = measuredWidth + measuredWidth2 + measuredWidth3;
                    float f2 = measuredWidth / f;
                    if (f2 < 0.0f) {
                        f2 = 0.0f;
                    }
                    float f3 = measuredWidth2 / f;
                    if (f3 < 0.0f) {
                        f3 = 0.0f;
                    }
                    float f4 = measuredWidth3 / f;
                    if (f4 < 0.0f) {
                        f4 = 0.0f;
                    }
                    ConstraintLayout constraintLayout = (ConstraintLayout) navigationBar.findViewById(R.id._name_removed__res_0x7f0b0f51);
                    C4Np c4Np = new C4Np();
                    c4Np.A0A(constraintLayout);
                    C4Np.A04(c4Np, R.id._name_removed__res_0x7f0b0f4e).A03.A07 = f2;
                    C4Np.A04(c4Np, R.id._name_removed__res_0x7f0b0f4c).A03.A07 = f3;
                    C4Np.A04(c4Np, R.id._name_removed__res_0x7f0b0f4f).A03.A07 = f4;
                    c4Np.A08(constraintLayout);
                    constraintLayout.requestLayout();
                    return;
                }
                str = "navbarRightContainer";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A02(NavigationBar navigationBar) {
        ConstraintLayout constraintLayout = (ConstraintLayout) navigationBar.findViewById(R.id._name_removed__res_0x7f0b0f51);
        C4Np c4Np = new C4Np();
        c4Np.A0A(constraintLayout);
        C4Np.A04(c4Np, R.id._name_removed__res_0x7f0b0f4e).A03.A07 = 0.0f;
        C4Np.A04(c4Np, R.id._name_removed__res_0x7f0b0f4c).A03.A07 = 0.0f;
        C4Np.A04(c4Np, R.id._name_removed__res_0x7f0b0f4f).A03.A07 = 0.0f;
        c4Np.A08(constraintLayout);
    }

    public static final void A03(NavigationBar navigationBar) {
        LinearLayout linearLayout = navigationBar.A08;
        if (linearLayout == null) {
            C24750yX.A0O("navbarLeftContainer");
            throw C0RU.createAndThrow();
        }
        linearLayout.getViewTreeObserver().addOnGlobalLayoutListener(navigationBar.A0e);
    }

    public static final void A04(NavigationBar navigationBar) {
        LinearLayout linearLayout = navigationBar.A09;
        if (linearLayout == null) {
            C24750yX.A0O("navbarRightContainer");
            throw C0RU.createAndThrow();
        }
        linearLayout.getViewTreeObserver().addOnGlobalLayoutListener(navigationBar.A0f);
    }

    public static final void A05(NavigationBar navigationBar, boolean z) throws Resources.NotFoundException {
        Context context = navigationBar.A0E;
        if (context == null) {
            context = navigationBar.getContext();
        }
        C95914eP.A04();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C01942._name_removed__res_0x7f1f0132, AbstractC43441vY.A0l);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(AnonymousClass001.A1N(z ? 1 : 0) ? 1 : 0, 0);
        View viewFindViewById = navigationBar.findViewById(R.id._name_removed__res_0x7f0b0f51);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        C24750yX.A0K(layoutParams, AbstractC165597oP.A00(0));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i = marginLayoutParams.leftMargin;
        boolean z2 = navigationBar.A0F;
        marginLayoutParams.setMargins(i, z2 ? 0 : marginLayoutParams.topMargin, marginLayoutParams.rightMargin, z2 ? 0 : dimensionPixelOffset);
        viewFindViewById.requestLayout();
        viewFindViewById.invalidate();
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavigationBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavigationBar(Context context) {
        this(context, null);
        C24750yX.A0G(context, 1);
    }
}
