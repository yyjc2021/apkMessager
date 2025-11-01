package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.Toolbar;
import androidx.customview.view.AbsSavedState;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.widget.toolbar.ThemeCompatToolbar;
import com.facebook.orca.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC1072351x;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC41924Jrp;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass074;
import p000X.C0AH;
import p000X.C0DX;
import p000X.C0KC;
import p000X.C1072451y;
import p000X.C37222Hke;
import p000X.C37244Hle;
import p000X.C37314HnK;
import p000X.C37353Hob;
import p000X.C37365Hoo;
import p000X.C42122Jvp;
import p000X.C42289K1u;
import p000X.HZO;
import p000X.InterfaceC09340Ke;
import p000X.InterfaceC44071Kqc;
import p000X.InterfaceC44204Ksm;
import p000X.InterfaceC44405Kw9;
import p000X.InterfaceC44406KwA;
import p000X.JX8;
import p000X.K09;
import p000X.K20;
import p000X.K23;
import p000X.K25;
import p000X.K27;
import p000X.K2O;
import p000X.K2Q;
import p000X.KQW;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class Toolbar extends ViewGroup implements InterfaceC09340Ke {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Context A05;
    public ColorStateList A06;
    public ColorStateList A07;
    public View A08;
    public ImageButton A09;
    public ImageButton A0A;
    public ImageView A0B;
    public TextView A0C;
    public TextView A0D;
    public InterfaceC44405Kw9 A0E;
    public InterfaceC44406KwA A0F;
    public K23 A0G;
    public ActionMenuView A0H;
    public JX8 A0I;
    public K20 A0J;
    public InterfaceC44204Ksm A0K;
    public K27 A0L;
    public CharSequence A0M;
    public CharSequence A0N;
    public ArrayList A0O;
    public boolean A0P;
    public int A0Q;
    public int A0R;
    public int A0S;
    public int A0T;
    public int A0U;
    public int A0V;
    public int A0W;
    public Drawable A0X;
    public OnBackInvokedCallback A0Y;
    public OnBackInvokedDispatcher A0Z;
    public CharSequence A0a;
    public boolean A0b;
    public boolean A0c;
    public final AnonymousClass074 A0d;
    public final Runnable A0e;
    public final ArrayList A0f;
    public final InterfaceC44071Kqc A0g;
    public final ArrayList A0h;
    public final int[] A0i;

    public final class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR = new C42122Jvp(1);
        public int A00;
        public boolean A01;

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.A00);
            parcel.writeInt(this.A01 ? 1 : 0);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A01 = 8388627;
        this.A0h = AnonymousClass001.A0t();
        this.A0f = AnonymousClass001.A0t();
        this.A0i = new int[2];
        this.A0d = new AnonymousClass074(new Runnable() { // from class: X.KQV
            public static final String __redex_internal_original_name = "Toolbar$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                Toolbar toolbar = this.A00;
                Iterator it = toolbar.A0O.iterator();
                while (it.hasNext()) {
                    toolbar.A0F().removeItem(((MenuItem) it.next()).getItemId());
                }
                K2O k2oA0F = toolbar.A0F();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                K2O k2oA0F2 = toolbar.A0F();
                for (int i2 = 0; i2 < k2oA0F2.size(); i2++) {
                    arrayListA0t.add(k2oA0F2.getItem(i2));
                }
                toolbar.A0d.A01(k2oA0F, new C37222Hke(toolbar.getContext()));
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                K2O k2oA0F3 = toolbar.A0F();
                for (int i3 = 0; i3 < k2oA0F3.size(); i3++) {
                    arrayListA0t2.add(k2oA0F3.getItem(i3));
                }
                arrayListA0t2.removeAll(arrayListA0t);
                toolbar.A0O = arrayListA0t2;
            }
        });
        this.A0O = AnonymousClass001.A0t();
        this.A0g = new K25(this);
        this.A0e = new KQW(this);
        Context context2 = getContext();
        int[] iArr = AbstractC1072351x.A0O;
        C1072451y c1072451yA0b = AbstractC36437HSs.A0b(context2, attributeSet, iArr, i, 0);
        TypedArray typedArray = c1072451yA0b.A02;
        C0AH.A07(context, typedArray, attributeSet, this, iArr, i, 0);
        this.A04 = typedArray.getResourceId(28, 0);
        this.A03 = typedArray.getResourceId(19, 0);
        this.A01 = typedArray.getInteger(0, this.A01);
        this.A00 = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.A0T = dimensionPixelOffset;
        this.A0W = dimensionPixelOffset;
        this.A0U = dimensionPixelOffset;
        this.A0V = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.A0V = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.A0U = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.A0W = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.A0T = dimensionPixelOffset5;
        }
        this.A0S = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        JX8 jx8 = this.A0I;
        if (jx8 == null) {
            jx8 = new JX8();
            this.A0I = jx8;
        }
        jx8.A06 = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            jx8.A01 = dimensionPixelSize;
            jx8.A03 = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            jx8.A02 = dimensionPixelSize2;
            jx8.A04 = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            jx8.A00(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.A0R = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.A0Q = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.A0X = c1072451yA0b.A01(4);
        this.A0a = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            A0S(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            A0R(text2);
        }
        this.A05 = context2;
        int resourceId = typedArray.getResourceId(17, 0);
        if (this.A02 != resourceId) {
            this.A02 = resourceId;
            this.A05 = resourceId == 0 ? context2 : new ContextThemeWrapper(context2, resourceId);
        }
        Drawable drawableA01 = c1072451yA0b.A01(16);
        if (drawableA01 != null) {
            A0O(drawableA01);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            A0Q(text3);
        }
        Drawable drawableA012 = c1072451yA0b.A01(11);
        if (drawableA012 != null) {
            A0N(drawableA012);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            if (!TextUtils.isEmpty(text4) && this.A0B == null) {
                this.A0B = new AppCompatImageView(context2, null);
            }
            ImageView imageView = this.A0B;
            if (imageView != null) {
                imageView.setContentDescription(text4);
            }
        }
        if (typedArray.hasValue(29)) {
            ColorStateList colorStateListA00 = c1072451yA0b.A00(29);
            this.A07 = colorStateListA00;
            TextView textView = this.A0D;
            if (textView != null) {
                textView.setTextColor(colorStateListA00);
            }
        }
        if (typedArray.hasValue(20)) {
            ColorStateList colorStateListA002 = c1072451yA0b.A00(20);
            this.A06 = colorStateListA002;
            TextView textView2 = this.A0C;
            if (textView2 != null) {
                textView2.setTextColor(colorStateListA002);
            }
        }
        if (typedArray.hasValue(14)) {
            A0J(typedArray.getResourceId(14, 0));
        }
        typedArray.recycle();
    }

    private int A00() {
        K2O k2o;
        ActionMenuView actionMenuView = this.A0H;
        if (actionMenuView != null && (k2o = actionMenuView.A05) != null && k2o.hasVisibleItems()) {
            JX8 jx8 = this.A0I;
            return Math.max(jx8 != null ? jx8.A07 ? jx8.A03 : jx8.A04 : 0, Math.max(this.A0Q, 0));
        }
        JX8 jx82 = this.A0I;
        if (jx82 != null) {
            return jx82.A07 ? jx82.A03 : jx82.A04;
        }
        return 0;
    }

    private int A01() {
        Drawable drawableA0E = A0E();
        JX8 jx8 = this.A0I;
        int i = jx8 != null ? jx8.A07 ? jx8.A04 : jx8.A03 : 0;
        return drawableA0E != null ? Math.max(i, Math.max(this.A0R, 0)) : i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0029, code lost:
    
        if (r1 != 80) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int A02(View view, int i) {
        int paddingTop;
        C37244Hle c37244Hle = (C37244Hle) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = c37244Hle.A00 & 112;
        if (i3 != 16) {
            if (i3 == 48) {
                paddingTop = getPaddingTop();
            } else {
                if (i3 != 80) {
                    int i4 = this.A01 & 112;
                    if (i4 != 48) {
                    }
                    paddingTop = getPaddingTop();
                }
                paddingTop = (AbstractC36438HSt.A0F(this) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c37244Hle).bottomMargin;
            }
            return paddingTop - i2;
        }
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iA06 = AbstractC36437HSs.A06(height, paddingTop2, paddingBottom, measuredHeight);
        int i5 = ((ViewGroup.MarginLayoutParams) c37244Hle).topMargin;
        if (iA06 < i5) {
            iA06 = i5;
        } else {
            int i6 = (((height - paddingBottom) - measuredHeight) - iA06) - paddingTop2;
            int i7 = ((ViewGroup.MarginLayoutParams) c37244Hle).bottomMargin;
            if (i6 < i7) {
                iA06 = AbstractC36435HSq.A0F(iA06, i7 - i6, 0);
            }
        }
        return paddingTop2 + iA06;
    }

    private int A03(View view, int[] iArr, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(view);
        int i3 = marginLayoutParamsA0i.leftMargin - iArr[0];
        int iMax = i + Math.max(0, i3);
        iArr[0] = Math.max(0, -i3);
        int iA02 = A02(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iA02, iMax + measuredWidth, AbstractC36435HSq.A0O(view, iA02));
        return iMax + measuredWidth + marginLayoutParamsA0i.rightMargin;
    }

    private int A04(View view, int[] iArr, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(view);
        int i3 = marginLayoutParamsA0i.rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iA02 = A02(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iA02, iMax, AbstractC36435HSq.A0O(view, iA02));
        return iMax - (measuredWidth + marginLayoutParamsA0i.leftMargin);
    }

    private int A05(View view, int[] iArr, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(view);
        int i5 = marginLayoutParamsA0i.leftMargin - iArr[0];
        int i6 = marginLayoutParamsA0i.rightMargin - iArr[1];
        int iMax = Math.max(0, i5) + Math.max(0, i6);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, AbstractC36438HSt.A0D(this) + iMax + i2, ((ViewGroup.LayoutParams) marginLayoutParamsA0i).width), ViewGroup.getChildMeasureSpec(i3, AbstractC36437HSs.A0G(marginLayoutParamsA0i, AbstractC36438HSt.A0H(this)) + i4, ((ViewGroup.LayoutParams) marginLayoutParamsA0i).height));
        return view.getMeasuredWidth() + iMax;
    }

    public static C37353Hob A06(ViewGroup.LayoutParams layoutParams) {
        C37353Hob c37353Hob;
        int i;
        if (layoutParams instanceof C37353Hob) {
            C37353Hob c37353Hob2 = (C37353Hob) layoutParams;
            c37353Hob = new C37353Hob(c37353Hob2);
            ((C37244Hle) c37353Hob).A00 = 0;
            ((C37244Hle) c37353Hob).A00 = ((C37244Hle) c37353Hob2).A00;
            c37353Hob.A00 = 0;
            i = c37353Hob2.A00;
        } else if (layoutParams instanceof C37244Hle) {
            C37244Hle c37244Hle = (C37244Hle) layoutParams;
            c37353Hob = new C37353Hob(c37244Hle);
            ((C37244Hle) c37353Hob).A00 = 0;
            ((C37244Hle) c37353Hob).A00 = c37244Hle.A00;
            i = 0;
        } else {
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                C37353Hob c37353Hob3 = new C37353Hob(marginLayoutParams);
                ((C37244Hle) c37353Hob3).A00 = 0;
                c37353Hob3.A00 = 0;
                ((ViewGroup.MarginLayoutParams) c37353Hob3).leftMargin = marginLayoutParams.leftMargin;
                ((ViewGroup.MarginLayoutParams) c37353Hob3).topMargin = marginLayoutParams.topMargin;
                ((ViewGroup.MarginLayoutParams) c37353Hob3).rightMargin = marginLayoutParams.rightMargin;
                ((ViewGroup.MarginLayoutParams) c37353Hob3).bottomMargin = marginLayoutParams.bottomMargin;
                return c37353Hob3;
            }
            c37353Hob = new C37353Hob(layoutParams);
            i = 0;
            ((C37244Hle) c37353Hob).A00 = 0;
        }
        c37353Hob.A00 = i;
        return c37353Hob;
    }

    private void A07() {
        if (this.A0A == null) {
            this.A0A = new C37314HnK(getContext(), null, R.attr._name_removed__res_0x7f040dc9);
            C37353Hob c37353Hob = new C37353Hob();
            ((C37244Hle) c37353Hob).A00 = (this.A00 & 112) | 8388611;
            this.A0A.setLayoutParams(c37353Hob);
        }
    }

    private void A08(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(view);
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, AbstractC36437HSs.A0H(marginLayoutParamsA0i, AbstractC36438HSt.A0D(this)) + i2, ((ViewGroup.LayoutParams) marginLayoutParamsA0i).width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, AbstractC36437HSs.A0G(marginLayoutParamsA0i, AbstractC36438HSt.A0H(this)), ((ViewGroup.LayoutParams) marginLayoutParamsA0i).height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void A09(View view, boolean z) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C37353Hob c37353Hob = layoutParams == null ? new C37353Hob() : !checkLayoutParams(layoutParams) ? A06(layoutParams) : (C37353Hob) layoutParams;
        c37353Hob.A00 = 1;
        if (!z || this.A08 == null) {
            addView(view, c37353Hob);
        } else {
            view.setLayoutParams(c37353Hob);
            this.A0f.add(view);
        }
    }

    public static void A0A(Toolbar toolbar) {
        if (toolbar.A0H == null) {
            ActionMenuView actionMenuView = new ActionMenuView(toolbar.getContext(), null);
            toolbar.A0H = actionMenuView;
            int i = toolbar.A02;
            if (actionMenuView.A02 != i) {
                actionMenuView.A02 = i;
                actionMenuView.A03 = i == 0 ? actionMenuView.getContext() : new ContextThemeWrapper(actionMenuView.getContext(), i);
            }
            ActionMenuView actionMenuView2 = toolbar.A0H;
            actionMenuView2.A08 = toolbar.A0g;
            InterfaceC44406KwA interfaceC44406KwA = toolbar.A0F;
            C42289K1u c42289K1u = new C42289K1u(toolbar);
            actionMenuView2.A06 = interfaceC44406KwA;
            actionMenuView2.A04 = c42289K1u;
            C37353Hob c37353Hob = new C37353Hob();
            ((C37244Hle) c37353Hob).A00 = (toolbar.A00 & 112) | 8388613;
            toolbar.A0H.setLayoutParams(c37353Hob);
            toolbar.A09(toolbar.A0H, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0B(List list, int i) {
        boolean zA1P = AnonymousClass001.A1P(getLayoutDirection(), 1);
        int childCount = getChildCount();
        int iA0F = AbstractC36437HSs.A0F(this, i);
        list.clear();
        if (!zA1P) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                C37353Hob c37353Hob = (C37353Hob) childAt.getLayoutParams();
                if (c37353Hob.A00 == 0 && A0D(childAt)) {
                    int i3 = ((C37244Hle) c37353Hob).A00;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
                    if (absoluteGravity != 1) {
                        int i4 = 3;
                        if (absoluteGravity == 3 || absoluteGravity == 5) {
                            i4 = absoluteGravity;
                        } else if (layoutDirection == 1) {
                            i4 = 5;
                        }
                        if (i4 == iA0F) {
                            list.add(childAt);
                        }
                    }
                }
            }
            return;
        }
        for (int i5 = childCount - 1; i5 >= 0; i5--) {
            View childAt2 = getChildAt(i5);
            C37353Hob c37353Hob2 = (C37353Hob) childAt2.getLayoutParams();
            if (c37353Hob2.A00 == 0 && A0D(childAt2)) {
                int i6 = ((C37244Hle) c37353Hob2).A00;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity2 = Gravity.getAbsoluteGravity(i6, layoutDirection2) & 7;
                if (absoluteGravity2 != 1) {
                    int i7 = 3;
                    if (absoluteGravity2 == 3 || absoluteGravity2 == 5) {
                        i7 = absoluteGravity2;
                    } else if (layoutDirection2 == 1) {
                        i7 = 5;
                    }
                    if (i7 == iA0F) {
                        list.add(childAt2);
                    }
                }
            }
        }
    }

    private boolean A0C(View view) {
        return view.getParent() == this || this.A0f.contains(view);
    }

    private boolean A0D(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public Drawable A0E() {
        ImageButton imageButton = this.A0A;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public K2O A0F() {
        A0A(this);
        ActionMenuView actionMenuView = this.A0H;
        if (actionMenuView.A05 == null) {
            K2O k2oA01 = actionMenuView.A01();
            K20 k20 = this.A0J;
            if (k20 == null) {
                k20 = new K20(this);
                this.A0J = k20;
            }
            this.A0H.A07.A0D = true;
            k2oA01.A08(this.A05, k20);
            A0I();
        }
        return this.A0H.A01();
    }

    public void A0G() {
        K2Q k2q;
        K20 k20 = this.A0J;
        if (k20 == null || (k2q = k20.A01) == null) {
            return;
        }
        k2q.collapseActionView();
    }

    public void A0H() {
        if (this.A09 == null) {
            C37314HnK c37314HnK = new C37314HnK(getContext(), null, R.attr._name_removed__res_0x7f040dc9);
            this.A09 = c37314HnK;
            c37314HnK.setImageDrawable(this.A0X);
            this.A09.setContentDescription(this.A0a);
            C37353Hob c37353Hob = new C37353Hob();
            ((C37244Hle) c37353Hob).A00 = (this.A00 & 112) | 8388611;
            c37353Hob.A00 = 2;
            this.A09.setLayoutParams(c37353Hob);
            K09.A01(this.A09, this, 2);
        }
    }

    public void A0I() {
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA00 = AbstractC41924Jrp.A00(this);
            K20 k20 = this.A0J;
            if (k20 == null || k20.A01 == null || onBackInvokedDispatcherA00 == null || !isAttachedToWindow() || !this.A0P) {
                OnBackInvokedDispatcher onBackInvokedDispatcher = this.A0Z;
                if (onBackInvokedDispatcher == null) {
                    return;
                }
                AbstractC41924Jrp.A03(onBackInvokedDispatcher, this.A0Y);
                onBackInvokedDispatcherA00 = null;
            } else {
                if (this.A0Z != null) {
                    return;
                }
                OnBackInvokedCallback onBackInvokedCallbackA01 = this.A0Y;
                if (onBackInvokedCallbackA01 == null) {
                    onBackInvokedCallbackA01 = AbstractC41924Jrp.A01(new Runnable() { // from class: X.KQU
                        public static final String __redex_internal_original_name = "Toolbar$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.A00.A0G();
                        }
                    });
                    this.A0Y = onBackInvokedCallbackA01;
                }
                AbstractC41924Jrp.A02(onBackInvokedDispatcherA00, onBackInvokedCallbackA01);
            }
            this.A0Z = onBackInvokedDispatcherA00;
        }
    }

    public void A0J(int i) {
        if (!(this instanceof ThemeCompatToolbar)) {
            new C37222Hke(getContext()).inflate(i, A0F());
            return;
        }
        Context context = getContext();
        C37365Hoo c37365Hoo = new C37365Hoo(context);
        c37365Hoo.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37365Hoo.inflate(i, A0F());
    }

    public void A0K(int i) {
        A0Q(i != 0 ? AbstractC36437HSs.A0w(this, i) : null);
    }

    public void A0L(int i) {
        A0S(AbstractC36437HSs.A0w(this, i));
    }

    public void A0M(int i) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        this.A07 = colorStateListValueOf;
        TextView textView = this.A0D;
        if (textView != null) {
            textView.setTextColor(colorStateListValueOf);
        }
    }

    public void A0N(Drawable drawable) {
        if (drawable != null) {
            ImageView appCompatImageView = this.A0B;
            if (appCompatImageView == null) {
                appCompatImageView = new AppCompatImageView(getContext(), null);
                this.A0B = appCompatImageView;
            }
            if (!A0C(appCompatImageView)) {
                A09(this.A0B, true);
            }
        } else {
            View view = this.A0B;
            if (view != null && A0C(view)) {
                removeView(this.A0B);
                this.A0f.remove(this.A0B);
            }
        }
        ImageView imageView = this.A0B;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    public void A0O(Drawable drawable) {
        if (drawable != null) {
            A07();
            if (!A0C(this.A0A)) {
                A09(this.A0A, true);
            }
        } else {
            ImageButton imageButton = this.A0A;
            if (imageButton != null && A0C(imageButton)) {
                removeView(this.A0A);
                this.A0f.remove(this.A0A);
            }
        }
        ImageButton imageButton2 = this.A0A;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void A0P(View.OnClickListener onClickListener) {
        A07();
        this.A0A.setOnClickListener(onClickListener);
    }

    public void A0Q(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            A07();
        }
        ImageButton imageButton = this.A0A;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            this.A0A.setTooltipText(charSequence);
        }
    }

    public void A0R(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.A0C;
        if (!zIsEmpty) {
            if (textView == null) {
                Context context = getContext();
                HZO hzo = new HZO(context);
                this.A0C = hzo;
                hzo.setSingleLine();
                this.A0C.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.A03;
                if (i != 0) {
                    this.A0C.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.A06;
                if (colorStateList != null) {
                    this.A0C.setTextColor(colorStateList);
                }
            }
            if (!A0C(this.A0C)) {
                A09(this.A0C, true);
            }
        } else if (textView != null && A0C(textView)) {
            removeView(this.A0C);
            this.A0f.remove(this.A0C);
        }
        TextView textView2 = this.A0C;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.A0M = charSequence;
    }

    public void A0S(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.A0D;
        if (!zIsEmpty) {
            if (textView == null) {
                Context context = getContext();
                HZO hzo = new HZO(context);
                this.A0D = hzo;
                hzo.setSingleLine();
                this.A0D.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.A04;
                if (i != 0) {
                    this.A0D.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.A07;
                if (colorStateList != null) {
                    this.A0D.setTextColor(colorStateList);
                }
            }
            if (!A0C(this.A0D)) {
                A09(this.A0D, true);
            }
        } else if (textView != null && A0C(textView)) {
            removeView(this.A0D);
            this.A0f.remove(this.A0D);
        }
        TextView textView2 = this.A0D;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.A0N = charSequence;
    }

    @Override // p000X.InterfaceC09340Ke
    public void A6i(C0KC c0kc) {
        AnonymousClass074 anonymousClass074 = this.A0d;
        anonymousClass074.A02.add(c0kc);
        anonymousClass074.A00.run();
    }

    @Override // p000X.InterfaceC09340Ke
    public void Cp5(C0KC c0kc) {
        AnonymousClass074 anonymousClass074 = this.A0d;
        anonymousClass074.A02.remove(c0kc);
        anonymousClass074.A01.remove(c0kc);
        anonymousClass074.A00.run();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C37353Hob);
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C37353Hob();
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C37353Hob c37353Hob = new C37353Hob(context, attributeSet);
        ((C37244Hle) c37353Hob).A00 = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1072351x.A01);
        ((C37244Hle) c37353Hob).A00 = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        c37353Hob.A00 = 0;
        return c37353Hob;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(2028022362);
        super.onAttachedToWindow();
        A0I();
        C0DX.A0C(651836385, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1211236323);
        super.onDetachedFromWindow();
        removeCallbacks(this.A0e);
        A0I();
        C0DX.A0C(-1912923680, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x001b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.A0b = false;
        }
        if (!this.A0b) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9) {
                if (!zOnHoverEvent) {
                    this.A0b = true;
                }
            } else if (actionMasked == 10 || actionMasked == 3) {
                this.A0b = false;
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:184:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0197 A[LOOP:0: B:202:0x0195->B:203:0x0197, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0282 A[LOOP:1: B:237:0x0280->B:238:0x0282, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x029e A[LOOP:2: B:240:0x029c->B:241:0x029e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x02e7 A[LOOP:3: B:248:0x02e5->B:249:0x02e7, LOOP_END] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iA03;
        TextView textView;
        TextView textView2;
        int i5;
        int size;
        int i6;
        int size2;
        int i7;
        int size3;
        int i8;
        int iA0G;
        int size4;
        int i9;
        int paddingTop;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int measuredHeight = 0;
        boolean zA1P = AnonymousClass001.A1P(getLayoutDirection(), 1);
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int iA04 = width - paddingRight;
        int[] iArr = this.A0i;
        iArr[1] = 0;
        iArr[0] = 0;
        int minimumHeight = getMinimumHeight();
        int iMin = minimumHeight >= 0 ? Math.min(minimumHeight, i4 - i2) : 0;
        if (A0D(this.A0A)) {
            View view = this.A0A;
            if (zA1P) {
                iA04 = A04(view, iArr, iA04, iMin);
                iA03 = paddingLeft;
            } else {
                iA03 = A03(view, iArr, paddingLeft, iMin);
            }
        } else {
            iA03 = paddingLeft;
        }
        if (A0D(this.A09)) {
            View view2 = this.A09;
            if (zA1P) {
                iA04 = A04(view2, iArr, iA04, iMin);
            } else {
                iA03 = A03(view2, iArr, iA03, iMin);
            }
        }
        if (A0D(this.A0H)) {
            View view3 = this.A0H;
            if (zA1P) {
                iA03 = A03(view3, iArr, iA03, iMin);
            } else {
                iA04 = A04(view3, iArr, iA04, iMin);
            }
        }
        int iA00 = getLayoutDirection() == 1 ? A00() : A01();
        int iA01 = getLayoutDirection() == 1 ? A01() : A00();
        iArr[0] = AbstractC36435HSq.A0F(iA00, iA03, 0);
        iArr[1] = AbstractC36435HSq.A0F(iA01, iA04 - iA04, 0);
        int iMax = Math.max(iA03, iA00);
        int iMin2 = Math.min(iA04, iA04 - iA01);
        if (A0D(this.A08)) {
            View view4 = this.A08;
            if (zA1P) {
                iMin2 = A04(view4, iArr, iMin2, iMin);
            } else {
                iMax = A03(view4, iArr, iMax, iMin);
            }
        }
        if (A0D(this.A0B)) {
            View view5 = this.A0B;
            if (zA1P) {
                iMin2 = A04(view5, iArr, iMin2, iMin);
            } else {
                iMax = A03(view5, iArr, iMax, iMin);
            }
        }
        boolean zA0D = A0D(this.A0D);
        boolean zA0D2 = A0D(this.A0C);
        if (zA0D) {
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(this.A0D);
            measuredHeight = marginLayoutParamsA0i.topMargin + this.A0D.getMeasuredHeight() + marginLayoutParamsA0i.bottomMargin;
        }
        if (zA0D2) {
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i2 = AbstractC36435HSq.A0i(this.A0C);
            measuredHeight += marginLayoutParamsA0i2.topMargin + this.A0C.getMeasuredHeight() + marginLayoutParamsA0i2.bottomMargin;
        }
        if (!zA0D) {
            if (zA0D2) {
                textView = this.A0C;
            }
            i5 = 0;
            ArrayList arrayList = this.A0h;
            A0B(arrayList, 3);
            size = arrayList.size();
            for (i6 = 0; i6 < size; i6++) {
                iMax = A03((View) arrayList.get(i6), iArr, iMax, iMin);
            }
            A0B(arrayList, 5);
            size2 = arrayList.size();
            for (i7 = 0; i7 < size2; i7++) {
                iMin2 = A04((View) arrayList.get(i7), iArr, iMin2, iMin);
            }
            A0B(arrayList, 1);
            int iMax2 = iArr[i5];
            int iMax3 = iArr[1];
            size3 = arrayList.size();
            int measuredWidth = 0;
            for (i8 = 0; i8 < size3; i8++) {
                View view6 = (View) arrayList.get(i8);
                ViewGroup.MarginLayoutParams marginLayoutParamsA0i3 = AbstractC36435HSq.A0i(view6);
                int i15 = marginLayoutParamsA0i3.leftMargin - iMax2;
                int i16 = marginLayoutParamsA0i3.rightMargin - iMax3;
                int iMax4 = Math.max(i5, i15);
                int iMax5 = Math.max(i5, i16);
                iMax2 = Math.max(i5, -i15);
                iMax3 = Math.max(i5, -i16);
                measuredWidth += iMax4 + view6.getMeasuredWidth() + iMax5;
            }
            iA0G = AbstractC36435HSq.A0G(width - paddingLeft, paddingRight, paddingLeft) - (measuredWidth / 2);
            int i17 = measuredWidth + iA0G;
            if (iA0G >= iMax) {
                iMax = iA0G;
                if (i17 > iMin2) {
                    iMax = iA0G - (i17 - iMin2);
                }
            }
            size4 = arrayList.size();
            while (i5 < size4) {
                iMax = A03((View) arrayList.get(i5), iArr, iMax, iMin);
                i5++;
            }
            arrayList.clear();
        }
        textView = this.A0D;
        if (!zA0D2) {
            textView2 = textView;
        }
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i4 = AbstractC36435HSq.A0i(textView);
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i5 = AbstractC36435HSq.A0i(textView2);
        boolean z2 = (zA0D && this.A0D.getMeasuredWidth() > 0) || (zA0D2 && this.A0C.getMeasuredWidth() > 0);
        i9 = this.A01 & 112;
        if (i9 == 48) {
            paddingTop = getPaddingTop() + marginLayoutParamsA0i4.topMargin + this.A0W;
        } else if (i9 != 80) {
            int iA06 = AbstractC36437HSs.A06(height, paddingTop2, paddingBottom, measuredHeight);
            int i18 = marginLayoutParamsA0i4.topMargin + this.A0W;
            if (iA06 < i18) {
                iA06 = i18;
            } else {
                int i19 = (((height - paddingBottom) - measuredHeight) - iA06) - paddingTop2;
                int i20 = marginLayoutParamsA0i4.bottomMargin;
                int i21 = this.A0T;
                if (i19 < i20 + i21) {
                    iA06 = Math.max(0, iA06 - ((marginLayoutParamsA0i5.bottomMargin + i21) - i19));
                }
            }
            paddingTop = paddingTop2 + iA06;
        } else {
            paddingTop = (((height - paddingBottom) - marginLayoutParamsA0i5.bottomMargin) - this.A0T) - measuredHeight;
        }
        if (zA1P) {
            int i22 = (z2 ? this.A0V : 0) - iArr[1];
            iMin2 -= Math.max(0, i22);
            iArr[1] = Math.max(0, -i22);
            if (zA0D) {
                ViewGroup.MarginLayoutParams marginLayoutParamsA0i6 = AbstractC36435HSq.A0i(this.A0D);
                int measuredWidth2 = iMin2 - this.A0D.getMeasuredWidth();
                int iA0O = AbstractC36435HSq.A0O(this.A0D, paddingTop);
                this.A0D.layout(measuredWidth2, paddingTop, iMin2, iA0O);
                i13 = measuredWidth2 - this.A0U;
                paddingTop = iA0O + marginLayoutParamsA0i6.bottomMargin;
            } else {
                i13 = iMin2;
            }
            if (zA0D2) {
                int i23 = paddingTop + AbstractC36435HSq.A0i(this.A0C).topMargin;
                this.A0C.layout(iMin2 - this.A0C.getMeasuredWidth(), i23, iMin2, AbstractC36435HSq.A0O(this.A0C, i23));
                i14 = iMin2 - this.A0U;
            } else {
                i14 = iMin2;
            }
            if (z2) {
                iMin2 = Math.min(i13, i14);
            }
            i5 = 0;
            ArrayList arrayList2 = this.A0h;
            A0B(arrayList2, 3);
            size = arrayList2.size();
            while (i6 < size) {
            }
            A0B(arrayList2, 5);
            size2 = arrayList2.size();
            while (i7 < size2) {
            }
            A0B(arrayList2, 1);
            int iMax22 = iArr[i5];
            int iMax32 = iArr[1];
            size3 = arrayList2.size();
            int measuredWidth3 = 0;
            while (i8 < size3) {
            }
            iA0G = AbstractC36435HSq.A0G(width - paddingLeft, paddingRight, paddingLeft) - (measuredWidth3 / 2);
            int i172 = measuredWidth3 + iA0G;
            if (iA0G >= iMax) {
            }
            size4 = arrayList2.size();
            while (i5 < size4) {
            }
            arrayList2.clear();
        }
        if (z2) {
            i10 = this.A0V;
            i5 = 0;
        } else {
            i5 = 0;
            i10 = 0;
        }
        int i24 = i10 - iArr[i5];
        iMax += Math.max(i5, i24);
        iArr[i5] = Math.max(i5, -i24);
        if (zA0D) {
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i7 = AbstractC36435HSq.A0i(this.A0D);
            int measuredWidth4 = this.A0D.getMeasuredWidth() + iMax;
            int iA0O2 = AbstractC36435HSq.A0O(this.A0D, paddingTop);
            this.A0D.layout(iMax, paddingTop, measuredWidth4, iA0O2);
            i11 = measuredWidth4 + this.A0U;
            paddingTop = iA0O2 + marginLayoutParamsA0i7.bottomMargin;
        } else {
            i11 = iMax;
        }
        if (zA0D2) {
            int i25 = paddingTop + AbstractC36435HSq.A0i(this.A0C).topMargin;
            int measuredWidth5 = this.A0C.getMeasuredWidth() + iMax;
            this.A0C.layout(iMax, i25, measuredWidth5, AbstractC36435HSq.A0O(this.A0C, i25));
            i12 = measuredWidth5 + this.A0U;
        } else {
            i12 = iMax;
        }
        if (z2) {
            iMax = Math.max(i11, i12);
        }
        ArrayList arrayList22 = this.A0h;
        A0B(arrayList22, 3);
        size = arrayList22.size();
        while (i6 < size) {
        }
        A0B(arrayList22, 5);
        size2 = arrayList22.size();
        while (i7 < size2) {
        }
        A0B(arrayList22, 1);
        int iMax222 = iArr[i5];
        int iMax322 = iArr[1];
        size3 = arrayList22.size();
        int measuredWidth32 = 0;
        while (i8 < size3) {
        }
        iA0G = AbstractC36435HSq.A0G(width - paddingLeft, paddingRight, paddingLeft) - (measuredWidth32 / 2);
        int i1722 = measuredWidth32 + iA0G;
        if (iA0G >= iMax) {
        }
        size4 = arrayList22.size();
        while (i5 < size4) {
        }
        arrayList22.clear();
        textView2 = this.A0C;
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i42 = AbstractC36435HSq.A0i(textView);
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i52 = AbstractC36435HSq.A0i(textView2);
        if (zA0D) {
            i9 = this.A01 & 112;
            if (i9 == 48) {
            }
            if (zA1P) {
            }
        } else {
            i9 = this.A01 & 112;
            if (i9 == 48) {
            }
            if (zA1P) {
            }
        }
        ArrayList arrayList222 = this.A0h;
        A0B(arrayList222, 3);
        size = arrayList222.size();
        while (i6 < size) {
        }
        A0B(arrayList222, 5);
        size2 = arrayList222.size();
        while (i7 < size2) {
        }
        A0B(arrayList222, 1);
        int iMax2222 = iArr[i5];
        int iMax3222 = iArr[1];
        size3 = arrayList222.size();
        int measuredWidth322 = 0;
        while (i8 < size3) {
        }
        iA0G = AbstractC36435HSq.A0G(width - paddingLeft, paddingRight, paddingLeft) - (measuredWidth322 / 2);
        int i17222 = measuredWidth322 + iA0G;
        if (iA0G >= iMax) {
        }
        size4 = arrayList222.size();
        while (i5 < size4) {
        }
        arrayList222.clear();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int iA06;
        int iA0E;
        int iA0E2;
        int iA062;
        int iMax;
        int i3;
        int[] iArr = this.A0i;
        boolean zA1R = AbstractC93754aD.A1R(getLayoutDirection());
        int i4 = !zA1R ? 1 : 0;
        if (A0D(this.A0A)) {
            A08(this.A0A, i, 0, i2, this.A0S);
            iA06 = AbstractC36439HSu.A06(this.A0A, this.A0A.getMeasuredWidth());
            int measuredHeight = this.A0A.getMeasuredHeight();
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(this.A0A);
            iA0E = AbstractC36435HSq.A0E(measuredHeight, marginLayoutParamsA0i.topMargin + marginLayoutParamsA0i.bottomMargin, 0);
            iA0E2 = AbstractC36437HSs.A0E(this.A0A, 0);
        } else {
            iA06 = 0;
            iA0E = 0;
            iA0E2 = 0;
        }
        if (A0D(this.A09)) {
            A08(this.A09, i, 0, i2, this.A0S);
            iA06 = AbstractC36439HSu.A06(this.A09, this.A09.getMeasuredWidth());
            int measuredHeight2 = this.A09.getMeasuredHeight();
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i2 = AbstractC36435HSq.A0i(this.A09);
            iA0E = AbstractC36435HSq.A0E(measuredHeight2, marginLayoutParamsA0i2.topMargin + marginLayoutParamsA0i2.bottomMargin, iA0E);
            iA0E2 = AbstractC36437HSs.A0E(this.A09, iA0E2);
        }
        int iA01 = A01();
        int iMax2 = Math.max(iA01, iA06);
        iArr[zA1R ? 1 : 0] = AbstractC36435HSq.A0F(iA01, iA06, 0);
        if (A0D(this.A0H)) {
            A08(this.A0H, i, iMax2, i2, this.A0S);
            iA062 = AbstractC36439HSu.A06(this.A0H, this.A0H.getMeasuredWidth());
            int measuredHeight3 = this.A0H.getMeasuredHeight();
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i3 = AbstractC36435HSq.A0i(this.A0H);
            iA0E = AbstractC36435HSq.A0E(measuredHeight3, marginLayoutParamsA0i3.topMargin + marginLayoutParamsA0i3.bottomMargin, iA0E);
            iA0E2 = AbstractC36437HSs.A0E(this.A0H, iA0E2);
        } else {
            iA062 = 0;
        }
        int iA00 = A00();
        int iMax3 = iMax2 + Math.max(iA00, iA062);
        iArr[i4] = AbstractC36435HSq.A0F(iA00, iA062, 0);
        if (A0D(this.A08)) {
            iMax3 += A05(this.A08, iArr, i, iMax3, i2, 0);
            int measuredHeight4 = this.A08.getMeasuredHeight();
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i4 = AbstractC36435HSq.A0i(this.A08);
            iA0E = AbstractC36435HSq.A0E(measuredHeight4, marginLayoutParamsA0i4.topMargin + marginLayoutParamsA0i4.bottomMargin, iA0E);
            iA0E2 = AbstractC36437HSs.A0E(this.A08, iA0E2);
        }
        if (A0D(this.A0B)) {
            iMax3 += A05(this.A0B, iArr, i, iMax3, i2, 0);
            int measuredHeight5 = this.A0B.getMeasuredHeight();
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i5 = AbstractC36435HSq.A0i(this.A0B);
            iA0E = AbstractC36435HSq.A0E(measuredHeight5, marginLayoutParamsA0i5.topMargin + marginLayoutParamsA0i5.bottomMargin, iA0E);
            iA0E2 = AbstractC36437HSs.A0E(this.A0B, iA0E2);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (((C37353Hob) childAt.getLayoutParams()).A00 == 0 && A0D(childAt)) {
                iMax3 += A05(childAt, iArr, i, iMax3, i2, 0);
                int measuredHeight6 = childAt.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParamsA0i6 = AbstractC36435HSq.A0i(childAt);
                iA0E = AbstractC36435HSq.A0E(measuredHeight6, marginLayoutParamsA0i6.topMargin + marginLayoutParamsA0i6.bottomMargin, iA0E);
                iA0E2 = AbstractC36437HSs.A0E(childAt, iA0E2);
            }
        }
        int i6 = this.A0W + this.A0T;
        int i7 = this.A0V + this.A0U;
        if (A0D(this.A0D)) {
            A05(this.A0D, iArr, i, iMax3 + i7, i2, i6);
            iMax = AbstractC36439HSu.A06(this.A0D, this.A0D.getMeasuredWidth());
            int measuredHeight7 = this.A0D.getMeasuredHeight();
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i7 = AbstractC36435HSq.A0i(this.A0D);
            i3 = measuredHeight7 + marginLayoutParamsA0i7.topMargin + marginLayoutParamsA0i7.bottomMargin;
            iA0E2 = AbstractC36437HSs.A0E(this.A0D, iA0E2);
        } else {
            iMax = 0;
            i3 = 0;
        }
        if (A0D(this.A0C)) {
            iMax = Math.max(iMax, A05(this.A0C, iArr, i, iMax3 + i7, i2, i3 + i6));
            int measuredHeight8 = this.A0C.getMeasuredHeight();
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i8 = AbstractC36435HSq.A0i(this.A0C);
            i3 += measuredHeight8 + marginLayoutParamsA0i8.topMargin + marginLayoutParamsA0i8.bottomMargin;
            iA0E2 = AbstractC36437HSs.A0E(this.A0C, iA0E2);
        }
        int iMax4 = Math.max(iA0E, i3);
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + iMax + AbstractC36438HSt.A0D(this), getSuggestedMinimumWidth()), i, (-16777216) & iA0E2), View.resolveSizeAndState(Math.max(iMax4 + AbstractC36438HSt.A0H(this), getSuggestedMinimumHeight()), i2, iA0E2 << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(((AbsSavedState) savedState).A00);
        ActionMenuView actionMenuView = this.A0H;
        K2O k2o = actionMenuView != null ? actionMenuView.A05 : null;
        int i = savedState.A00;
        if (i != 0 && this.A0J != null && k2o != null && (menuItemFindItem = k2o.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (savedState.A01) {
            Runnable runnable = this.A0e;
            removeCallbacks(runnable);
            post(runnable);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        int i2;
        super.onRtlPropertiesChanged(i);
        JX8 jx8 = this.A0I;
        if (jx8 == null) {
            jx8 = new JX8();
            this.A0I = jx8;
        }
        boolean zA1R = AbstractC93754aD.A1R(i);
        if (zA1R != jx8.A07) {
            jx8.A07 = zA1R;
            if (jx8.A06) {
                if (zA1R) {
                    int i3 = jx8.A00;
                    if (i3 == Integer.MIN_VALUE) {
                        i3 = jx8.A01;
                    }
                    jx8.A03 = i3;
                    i2 = jx8.A05;
                } else {
                    int i4 = jx8.A05;
                    if (i4 == Integer.MIN_VALUE) {
                        i4 = jx8.A01;
                    }
                    jx8.A03 = i4;
                    i2 = jx8.A00;
                }
                if (i2 == Integer.MIN_VALUE) {
                }
                jx8.A04 = i2;
            }
            jx8.A03 = jx8.A01;
            i2 = jx8.A02;
            jx8.A04 = i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0028  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Parcelable onSaveInstanceState() {
        boolean z;
        K23 k23;
        K2Q k2q;
        Parcelable.Creator creator = SavedState.CREATOR;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        K20 k20 = this.A0J;
        if (k20 != null && (k2q = k20.A01) != null) {
            savedState.A00 = k2q.getItemId();
        }
        ActionMenuView actionMenuView = this.A0H;
        if (actionMenuView == null || (k23 = actionMenuView.A07) == null) {
            z = false;
        } else {
            boolean zA02 = k23.A02();
            z = true;
            if (!zA02) {
            }
        }
        savedState.A01 = z;
        return savedState;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0026  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(-1722082724);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.A0c = false;
        }
        if (!this.A0c) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0) {
                if (!zOnTouchEvent) {
                    this.A0c = true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                this.A0c = false;
            }
        }
        C0DX.A0B(-2074026522, iA05);
        return true;
    }

    public Toolbar(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return A06(layoutParams);
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr._name_removed__res_0x7f040dca);
    }
}
