package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC1072351x;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0VG;
import p000X.C1072451y;
import p000X.C18O;
import p000X.C37363Hom;
import p000X.C37364Hon;
import p000X.C37371Hou;
import p000X.ECF;
import p000X.ECH;
import p000X.InterfaceC44200Ksi;
import p000X.J85;
import p000X.JBD;
import p000X.K0A;
import p000X.K23;
import p000X.K2O;
import p000X.K2X;

/* loaded from: classes8.dex */
public class ActionBarContextView extends ViewGroup {
    public int A00;
    public View A01;
    public View A02;
    public LinearLayout A03;
    public K23 A04;
    public C0VG A05;
    public CharSequence A06;
    public CharSequence A07;
    public boolean A08;
    public boolean A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public View A0D;
    public TextView A0E;
    public TextView A0F;
    public boolean A0G;
    public ActionMenuView A0H;
    public final Context A0I;
    public final K2X A0J;

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i) {
        int i2;
        super(context, attributeSet, i);
        this.A0J = new K2X(this);
        TypedValue typedValueA0g = AbstractC36435HSq.A0g();
        if (!context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040013, typedValueA0g, true) || (i2 = typedValueA0g.resourceId) == 0) {
            this.A0I = context;
        } else {
            this.A0I = new ContextThemeWrapper(context, i2);
        }
        C1072451y c1072451yA0b = AbstractC36437HSs.A0b(context, attributeSet, AbstractC1072351x.A03, i, 0);
        setBackground(c1072451yA0b.A01(0));
        TypedArray typedArray = c1072451yA0b.A02;
        this.A0C = typedArray.getResourceId(5, 0);
        this.A0B = typedArray.getResourceId(4, 0);
        this.A00 = typedArray.getLayoutDimension(3, 0);
        this.A0A = typedArray.getResourceId(2, C01932._name_removed__res_0x7f1e0021);
        typedArray.recycle();
    }

    public static int A00(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int iA0G = AbstractC36435HSq.A0G(i3, measuredHeight, i2);
        if (z) {
            view.layout(i - measuredWidth, iA0G, i, measuredHeight + iA0G);
            return -measuredWidth;
        }
        view.layout(i, iA0G, i + measuredWidth, measuredHeight + iA0G);
        return measuredWidth;
    }

    public static void A01(ActionBarContextView actionBarContextView) {
        if (actionBarContextView.A03 == null) {
            Context context = actionBarContextView.getContext();
            LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e001d, actionBarContextView);
            LinearLayout linearLayout = (LinearLayout) actionBarContextView.getChildAt(actionBarContextView.getChildCount() - 1);
            actionBarContextView.A03 = linearLayout;
            actionBarContextView.A0F = ECF.A0D(linearLayout, R.id._name_removed__res_0x7f0b0056);
            actionBarContextView.A0E = ECF.A0D(actionBarContextView.A03, R.id._name_removed__res_0x7f0b0054);
            int i = actionBarContextView.A0C;
            if (i != 0) {
                actionBarContextView.A0F.setTextAppearance(context, i);
            }
            int i2 = actionBarContextView.A0B;
            if (i2 != 0) {
                actionBarContextView.A0E.setTextAppearance(context, i2);
            }
        }
        actionBarContextView.A0F.setText(actionBarContextView.A07);
        actionBarContextView.A0E.setText(actionBarContextView.A06);
        boolean zIsEmpty = TextUtils.isEmpty(actionBarContextView.A07);
        boolean zIsEmpty2 = TextUtils.isEmpty(actionBarContextView.A06);
        int i3 = 0;
        actionBarContextView.A0E.setVisibility(zIsEmpty2 ? 8 : 0);
        LinearLayout linearLayout2 = actionBarContextView.A03;
        if (zIsEmpty && zIsEmpty2) {
            i3 = 8;
        }
        linearLayout2.setVisibility(i3);
        if (actionBarContextView.A03.getParent() == null) {
            actionBarContextView.addView(actionBarContextView.A03);
        }
    }

    public void A04() {
        removeAllViews();
        this.A02 = null;
        this.A0H = null;
        this.A04 = null;
        View view = this.A0D;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(J85 j85) {
        View viewA0C;
        K23 k23;
        InterfaceC44200Ksi interfaceC44200Ksi;
        InterfaceC44200Ksi interfaceC44200Ksi2;
        View view = this.A01;
        if (view != null) {
            if (view.getParent() == null) {
                viewA0C = this.A01;
            }
            View viewFindViewById = this.A01.findViewById(R.id._name_removed__res_0x7f0b0066);
            this.A0D = viewFindViewById;
            K0A.A02(viewFindViewById, j85, this, 0);
            K2O k2o = !(j85 instanceof C37363Hom) ? ((C37363Hom) j85).A02 : ((C37364Hon) j85).A03;
            k23 = this.A04;
            if (k23 != null) {
                k23.A01();
                C37371Hou c37371Hou = k23.A08;
                if (c37371Hou != null) {
                    c37371Hou.A01();
                }
            }
            K23 k232 = new K23(getContext());
            this.A04 = k232;
            k232.A0E = true;
            k232.A0F = true;
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
            k2o.A08(this.A0I, this.A04);
            K23 k233 = this.A04;
            interfaceC44200Ksi = k233.A07;
            if (interfaceC44200Ksi == null) {
                InterfaceC44200Ksi interfaceC44200Ksi3 = (InterfaceC44200Ksi) k233.A04.inflate(C01932._name_removed__res_0x7f1e001f, (ViewGroup) this, false);
                k233.A07 = interfaceC44200Ksi3;
                interfaceC44200Ksi3.BTu(k233.A05);
                k233.DIW();
            }
            interfaceC44200Ksi2 = k233.A07;
            if (interfaceC44200Ksi != interfaceC44200Ksi2) {
                ActionMenuView actionMenuView = (ActionMenuView) interfaceC44200Ksi2;
                actionMenuView.A07 = k233;
                k233.A07 = actionMenuView;
                actionMenuView.A05 = k233.A05;
            }
            ActionMenuView actionMenuView2 = (ActionMenuView) interfaceC44200Ksi2;
            this.A0H = actionMenuView2;
            actionMenuView2.setBackground(null);
            addView(this.A0H, layoutParams);
        }
        viewA0C = ECF.A0C(ECH.A06(this), this, this.A0A);
        this.A01 = viewA0C;
        addView(viewA0C);
        View viewFindViewById2 = this.A01.findViewById(R.id._name_removed__res_0x7f0b0066);
        this.A0D = viewFindViewById2;
        K0A.A02(viewFindViewById2, j85, this, 0);
        if (!(j85 instanceof C37363Hom)) {
        }
        k23 = this.A04;
        if (k23 != null) {
        }
        K23 k2322 = new K23(getContext());
        this.A04 = k2322;
        k2322.A0E = true;
        k2322.A0F = true;
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-2, -1);
        k2o.A08(this.A0I, this.A04);
        K23 k2332 = this.A04;
        interfaceC44200Ksi = k2332.A07;
        if (interfaceC44200Ksi == null) {
        }
        interfaceC44200Ksi2 = k2332.A07;
        if (interfaceC44200Ksi != interfaceC44200Ksi2) {
        }
        ActionMenuView actionMenuView22 = (ActionMenuView) interfaceC44200Ksi2;
        this.A0H = actionMenuView22;
        actionMenuView22.setBackground(null);
        addView(this.A0H, layoutParams2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC1072351x.A00, R.attr._name_removed__res_0x7f040016, 0);
        this.A00 = typedArrayObtainStyledAttributes.getLayoutDimension(13, 0);
        typedArrayObtainStyledAttributes.recycle();
        K23 k23 = this.A04;
        if (k23 != null) {
            k23.A00 = JBD.A00(k23.A01);
            K2O k2o = k23.A05;
            if (k2o != null) {
                k2o.A0C(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-474531504);
        super.onDetachedFromWindow();
        K23 k23 = this.A04;
        if (k23 != null) {
            k23.A01();
            C37371Hou c37371Hou = this.A04.A08;
            if (c37371Hou != null) {
                c37371Hou.A01();
            }
        }
        C0DX.A0C(1387246402, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x001b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.A0G = false;
        }
        if (!this.A0G) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9) {
                if (!zOnHoverEvent) {
                    this.A0G = true;
                }
            } else if (actionMasked == 10 || actionMasked == 3) {
                this.A0G = false;
                return true;
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft;
        int i5;
        int i6;
        boolean z2 = true;
        if (getLayoutDirection() == 1) {
            paddingLeft = (i3 - i) - getPaddingRight();
        } else {
            z2 = false;
            paddingLeft = getPaddingLeft();
        }
        int paddingTop = getPaddingTop();
        int iA0I = AbstractC36438HSt.A0I(this, i4 - i2);
        View view = this.A01;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(this.A01);
            if (z2) {
                int i7 = marginLayoutParamsA0i.rightMargin;
                i5 = marginLayoutParamsA0i.leftMargin;
                i6 = paddingLeft - i7;
            } else {
                int i8 = marginLayoutParamsA0i.leftMargin;
                i5 = marginLayoutParamsA0i.rightMargin;
                i6 = paddingLeft + i8;
            }
            int iA00 = i6 + A00(this.A01, i6, paddingTop, iA0I, z2);
            int i9 = iA00 + i5;
            if (z2) {
                i9 = iA00 - i5;
            }
            paddingLeft = i9;
        }
        LinearLayout linearLayout = this.A03;
        if (linearLayout != null && this.A02 == null && linearLayout.getVisibility() != 8) {
            paddingLeft += A00(this.A03, paddingLeft, paddingTop, iA0I, z2);
        }
        View view2 = this.A02;
        if (view2 != null) {
            A00(view2, paddingLeft, paddingTop, iA0I, z2);
        }
        int paddingLeft2 = z2 ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        ActionMenuView actionMenuView = this.A0H;
        if (actionMenuView != null) {
            A00(actionMenuView, paddingLeft2, paddingTop, iA0I, !z2);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int i3 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
        if (mode != 1073741824) {
            throw C18O.A0W(AnonymousClass001.A0X(this), " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i2) == 0) {
            throw C18O.A0W(AnonymousClass001.A0X(this), " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = this.A00;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i2);
        }
        int iA0H = AbstractC36438HSt.A0H(this);
        int iA0J = AbstractC36438HSt.A0J(this, size);
        int iMin = size2 - iA0H;
        int i4 = Integer.MIN_VALUE;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.A01;
        if (view != null) {
            AbstractC36436HSr.A19(view, iA0J, Integer.MIN_VALUE, iMakeMeasureSpec);
            int iA0F = AbstractC36435HSq.A0F(iA0J, view.getMeasuredWidth(), 0);
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(this.A01);
            iA0J = iA0F - (marginLayoutParamsA0i.leftMargin + marginLayoutParamsA0i.rightMargin);
        }
        ActionMenuView actionMenuView = this.A0H;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            ActionMenuView actionMenuView2 = this.A0H;
            AbstractC36436HSr.A19(actionMenuView2, iA0J, Integer.MIN_VALUE, iMakeMeasureSpec);
            iA0J = AbstractC36435HSq.A0F(iA0J, actionMenuView2.getMeasuredWidth(), 0);
        }
        LinearLayout linearLayout = this.A03;
        if (linearLayout != null && this.A02 == null) {
            if (this.A09) {
                this.A03.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.A03.getMeasuredWidth();
                boolean z = false;
                if (measuredWidth <= iA0J) {
                    z = true;
                    iA0J -= measuredWidth;
                }
                this.A03.setVisibility(z ? 0 : 8);
            } else {
                AbstractC36436HSr.A19(linearLayout, iA0J, Integer.MIN_VALUE, iMakeMeasureSpec);
                iA0J = AbstractC36435HSq.A0F(iA0J, linearLayout.getMeasuredWidth(), 0);
            }
        }
        View view2 = this.A02;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i5 = layoutParams.width;
            if (i5 != -2) {
                i4 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
                if (i5 >= 0) {
                    iA0J = Math.min(i5, iA0J);
                }
            }
            int i6 = layoutParams.height;
            if (i6 == -2) {
                i3 = Integer.MIN_VALUE;
            } else if (i6 >= 0) {
                iMin = Math.min(i6, iMin);
            }
            AbstractC36436HSr.A1A(this.A02, iMin, i3, View.MeasureSpec.makeMeasureSpec(iA0J, i4));
        }
        if (this.A00 <= 0) {
            int childCount = getChildCount();
            size2 = 0;
            for (int i7 = 0; i7 < childCount; i7++) {
                int iA0O = AbstractC36435HSq.A0O(getChildAt(i7), iA0H);
                if (iA0O > size2) {
                    size2 = iA0O;
                }
            }
        }
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0033  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(1720691346);
        int iA052 = C0DX.A05(-756703698);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.A08 = false;
        }
        if (!this.A08) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0) {
                if (!zOnTouchEvent) {
                    this.A08 = true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                this.A08 = false;
            }
        }
        C0DX.A0B(-656565677, iA052);
        C0DX.A0B(1051507495, iA05);
        return true;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            C0VG c0vg = this.A05;
            if (c0vg != null) {
                c0vg.A01();
            }
            super.setVisibility(i);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr._name_removed__res_0x7f040037);
    }
}
