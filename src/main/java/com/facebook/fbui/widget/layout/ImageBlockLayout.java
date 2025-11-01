package com.facebook.fbui.widget.layout;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.fbui.widget.contentview.CheckedContentView;
import com.facebook.fbui.widget.contentview.ContentView;
import com.facebook.fig.deprecated.sectionheader.FigSectionHeader;
import com.facebook.fig.listitem.FigListItem;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.orca.R;
import p000X.AbstractC1286864n;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC40575JJr;
import p000X.AbstractC43441vY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C1075053c;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C34911ev;
import p000X.C37245Hlf;
import p000X.C40993JaN;
import p000X.C41923Jro;
import p000X.C53F;
import p000X.C53G;
import p000X.C5LL;
import p000X.C64U;
import p000X.C64W;
import p000X.C78303kQ;
import p000X.C7n7;
import p000X.ECE;
import p000X.ECH;
import p000X.HTF;
import p000X.HTS;
import p000X.I08;
import p000X.InterfaceC162197iL;
import p000X.JCA;

/* loaded from: classes8.dex */
public class ImageBlockLayout extends HTS implements CallerContextable {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public Paint A0H;
    public Drawable A0I;
    public Drawable A0J;
    public View A0K;
    public View A0L;
    public C53G A0M;
    public InterfaceC162197iL A0N;
    public boolean A0O;
    public boolean A0P;
    public int A0Q;
    public int A0R;
    public C64U A0S;
    public final CallerContext A0T;
    public final C273418w A0U;
    public final Rect A0V;
    public final Rect A0W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageBlockLayout(Context context, AttributeSet attributeSet, int i) {
        int iA0D;
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0U = C273518x.A00(67673);
        this.A0T = CallerContext.A0A(getClass(), XplatRemoteAsset.UNKNOWN, "thumbnail");
        this.A0M = AbstractC165607oQ.A0E();
        this.A0N = C5LL.A02;
        this.A0P = true;
        this.A0W = AbstractC36435HSq.A0Y();
        this.A0V = AbstractC36435HSq.A0Y();
        Paint paintA0V = AbstractC36435HSq.A0V(1);
        this.A0H = paintA0V;
        AbstractC36435HSq.A1R(paintA0V);
        TypedArray typedArrayA0I = AbstractC36436HSr.A0I(context, attributeSet, AbstractC43441vY.A1Y, i, 0);
        int resourceId = typedArrayA0I.getResourceId(6, 0);
        if (resourceId > 0) {
            ECH.A06(this).inflate(resourceId, (ViewGroup) this, true);
        }
        Drawable drawable = typedArrayA0I.getDrawable(20);
        if (drawable != null) {
            A0H(drawable);
        }
        Drawable drawable2 = typedArrayA0I.getDrawable(15);
        Drawable drawable3 = this.A0I;
        if (drawable3 != drawable2) {
            AbstractC36437HSs.A1G(drawable3);
            this.A0I = drawable2;
            if (drawable2 != null) {
                drawable2.setCallback(this);
                AbstractC36438HSt.A16(drawable2, this);
            }
            A08();
            invalidate();
        }
        int i2 = typedArrayA0I.getInt(0, 48);
        if (this.A06 != i2) {
            this.A06 = i2;
            requestLayout();
        }
        int i3 = typedArrayA0I.getInt(21, 48);
        this.A0D = i3;
        if (A07() == C0RG.A00) {
            ViewGroup.LayoutParams layoutParamsA0U = AbstractC36438HSt.A0U(this.A0L);
            C24750yX.A0K(layoutParamsA0U, "null cannot be cast to non-null type com.facebook.fbui.widget.layout.ImageBlockLayout.LayoutParams");
            ((C37245Hlf) layoutParamsA0U).A00 = i3;
        }
        requestLayout();
        invalidate();
        int i4 = typedArrayA0I.getInt(16, 17);
        if (this.A09 != i4) {
            this.A09 = i4;
            A08();
        }
        this.A0C = typedArrayA0I.getLayoutDimension(19, -2);
        this.A0A = typedArrayA0I.getLayoutDimension(17, -2);
        this.A0B = typedArrayA0I.getDimensionPixelSize(18, 0);
        if (typedArrayA0I.hasValue(1)) {
            int dimensionPixelSize = typedArrayA0I.getDimensionPixelSize(1, 0);
            setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        } else {
            setPadding(HTS.A0D(typedArrayA0I, 2), HTS.A0D(typedArrayA0I, 3), HTS.A0D(typedArrayA0I, 4), HTS.A0D(typedArrayA0I, 5));
        }
        if (typedArrayA0I.hasValue(8)) {
            iA0D = typedArrayA0I.getDimensionPixelSize(8, 0);
            this.A03 = iA0D;
            this.A04 = iA0D;
            this.A05 = iA0D;
        } else {
            int iA0D2 = HTS.A0D(typedArrayA0I, 11);
            int iA0D3 = HTS.A0D(typedArrayA0I, 12);
            int iA0D4 = HTS.A0D(typedArrayA0I, 13);
            iA0D = HTS.A0D(typedArrayA0I, 9);
            this.A03 = iA0D2;
            this.A04 = iA0D3;
            this.A05 = iA0D4;
        }
        this.A01 = iA0D;
        requestLayout();
        invalidate();
        int color = typedArrayA0I.getColor(10, 0);
        if (this.A02 != color) {
            this.A02 = color;
            Paint paint = this.A0H;
            if (paint != null) {
                paint.setColor(color);
            }
            invalidate();
        }
        boolean z = typedArrayA0I.getBoolean(14, false);
        if (this.A0O != z) {
            this.A0O = z;
            requestLayout();
            invalidate();
        }
        A0G(typedArrayA0I.getLayoutDimension(24, -2), typedArrayA0I.getLayoutDimension(22, -2));
        A0F(typedArrayA0I.getDimensionPixelSize(23, 0));
        int dimensionPixelSize2 = typedArrayA0I.getDimensionPixelSize(7, 0);
        if (this.A00 != dimensionPixelSize2) {
            this.A00 = dimensionPixelSize2;
            requestLayout();
        }
        typedArrayA0I.recycle();
    }

    private final C64U A06() {
        C64U c64u = this.A0S;
        if (c64u != null) {
            return c64u;
        }
        C7n7 c7n7 = (C7n7) C1075053c.A01().AK9(null);
        C53G c53g = this.A0M;
        InterfaceC162197iL interfaceC162197iL = this.A0N;
        Resources resourcesA0S = AbstractC36437HSs.A0S(this);
        C24750yX.A0C(resourcesA0S);
        C64U c64u2 = new C64U(resourcesA0S, c7n7, null, c53g, interfaceC162197iL, this.A0T);
        this.A0S = c64u2;
        return c64u2;
    }

    private final Integer A07() {
        View view = this.A0L;
        return (view == null || view.getVisibility() == 8) ? (this.A0J == null || !this.A0P) ? C0RG.A0C : C0RG.A01 : C0RG.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A08() {
        int measuredWidth;
        int measuredHeight;
        int i;
        int intrinsicHeight;
        Drawable drawable;
        Drawable drawable2 = this.A0I;
        if (drawable2 != null) {
            int iIntValue = A07().intValue();
            if (iIntValue == 0) {
                View view = this.A0L;
                measuredWidth = view != null ? view.getMeasuredWidth() : 0;
                View view2 = this.A0L;
                measuredHeight = view2 != null ? view2.getMeasuredHeight() : 0;
            } else if (iIntValue != 1 || (drawable = this.A0J) == null) {
                measuredWidth = 0;
            } else {
                measuredWidth = this.A0G;
                if (measuredWidth < 0) {
                    measuredWidth = drawable.getIntrinsicWidth();
                }
                measuredHeight = this.A0E;
                if (measuredHeight < 0) {
                    measuredHeight = drawable.getIntrinsicHeight();
                }
            }
            int intrinsicWidth = this.A0C;
            if (intrinsicWidth != -2) {
                i = measuredWidth;
                if (intrinsicWidth != -1) {
                }
                intrinsicHeight = this.A0A;
                if (intrinsicHeight != -1) {
                    intrinsicHeight = measuredHeight;
                } else if (intrinsicWidth == -2) {
                    intrinsicHeight = drawable2.getIntrinsicHeight();
                }
                Rect rect = this.A0W;
                int i2 = this.A0Q;
                int i3 = this.A0R;
                int i4 = this.A0B;
                rect.set(i2, i3, measuredWidth + i2 + i4, measuredHeight + i3 + i4);
                int i5 = this.A09;
                Rect rect2 = this.A0V;
                Gravity.apply(i5, i, intrinsicHeight, rect, rect2, getLayoutDirection());
                drawable2.setBounds(rect2);
            }
            intrinsicWidth = drawable2.getIntrinsicWidth();
            i = intrinsicWidth;
            intrinsicHeight = this.A0A;
            if (intrinsicHeight != -1) {
            }
            Rect rect3 = this.A0W;
            int i22 = this.A0Q;
            int i32 = this.A0R;
            int i42 = this.A0B;
            rect3.set(i22, i32, measuredWidth + i22 + i42, measuredHeight + i32 + i42);
            int i52 = this.A09;
            Rect rect22 = this.A0V;
            Gravity.apply(i52, i, intrinsicHeight, rect3, rect22, getLayoutDirection());
            drawable2.setBounds(rect22);
        }
    }

    private final void A09() {
        if (!(this.A0L instanceof ImageView)) {
            throw AnonymousClass001.A0P("Thumbnail view is not an ImageView");
        }
        InterfaceC162197iL interfaceC162197iL = this.A0N;
        C53F c53fA0G = AbstractC22352AkD.A0G(this.A0M);
        C273418w.A0G(this.A0U);
        CallerContext callerContextA00 = C34911ev.A00(this);
        if (callerContextA00 == null) {
            callerContextA00 = this.A0T;
        }
        View view = this.A0L;
        C24750yX.A0K(view, ECE.A00(0));
        AbstractC1286864n.A05(view, c53fA0G, interfaceC162197iL, callerContextA00);
    }

    public static final void A0A(Uri uri, ImageBlockLayout imageBlockLayout, C78303kQ c78303kQ) {
        imageBlockLayout.A0N = AbstractC36436HSr.A0T(uri);
        ((HTF) imageBlockLayout.A0M).A07 = c78303kQ;
        if (imageBlockLayout.A0L != null) {
            imageBlockLayout.A09();
            return;
        }
        imageBlockLayout.A0H((Drawable) imageBlockLayout.A06().A05);
        A0B(imageBlockLayout);
        imageBlockLayout.requestLayout();
        imageBlockLayout.invalidate();
    }

    public static final void A0B(ImageBlockLayout imageBlockLayout) {
        C64U c64uA06 = imageBlockLayout.A06();
        C53G c53g = imageBlockLayout.A0M;
        C24750yX.A0G(c53g, 0);
        c64uA06.A01 = c53g;
        c64uA06.A00(imageBlockLayout.A0N);
        C273418w.A0G(imageBlockLayout.A0U);
        CallerContext callerContextA00 = C34911ev.A00(imageBlockLayout);
        if (callerContextA00 == null) {
            callerContextA00 = imageBlockLayout.A0T;
        }
        c64uA06.A03 = callerContextA00;
        C64W.A00(c64uA06);
    }

    private int A0D() {
        int paddingRight;
        int iA01;
        if (this instanceof CheckedContentView) {
            CheckedContentView checkedContentView = (CheckedContentView) this;
            paddingRight = checkedContentView.getPaddingRight() + ((ImageBlockLayout) checkedContentView).A04;
            if (checkedContentView.A01 != null) {
                int layoutDirection = checkedContentView.getLayoutDirection();
                Integer num = checkedContentView.A02;
                if (layoutDirection != 0 ? num == C0RG.A00 : num == C0RG.A01) {
                    iA01 = AbstractC22355AkG.A01(checkedContentView.A01) + checkedContentView.A00;
                }
            }
            return paddingRight;
        }
        paddingRight = getPaddingRight();
        iA01 = this.A04;
        return paddingRight + iA01;
    }

    public int A0C() {
        int paddingLeft;
        int iA01;
        if (this instanceof CheckedContentView) {
            CheckedContentView checkedContentView = (CheckedContentView) this;
            paddingLeft = checkedContentView.getPaddingLeft() + ((ImageBlockLayout) checkedContentView).A03;
            if (checkedContentView.A01 != null) {
                int layoutDirection = checkedContentView.getLayoutDirection();
                Integer num = checkedContentView.A02;
                if (layoutDirection != 0 ? num == C0RG.A01 : num == C0RG.A00) {
                    iA01 = AbstractC22355AkG.A01(checkedContentView.A01) + checkedContentView.A00;
                }
            }
            return paddingLeft;
        }
        paddingLeft = getPaddingLeft();
        iA01 = this.A03;
        return paddingLeft + iA01;
    }

    @Override // p000X.HTS, android.view.ViewGroup
    /* renamed from: A0E */
    public C37245Hlf generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((this instanceof FigListItem) || !(this instanceof ContentView)) {
            C24750yX.A0G(layoutParams, 0);
            if (!(layoutParams instanceof C37245Hlf)) {
                if (this instanceof ContentView) {
                    return HTS.A0E();
                }
                C37245Hlf c37245Hlf = new C37245Hlf(-2, -2);
                c37245Hlf.A00 = -1;
                return c37245Hlf;
            }
        } else if (!(layoutParams instanceof I08)) {
            return HTS.A0E();
        }
        return (C37245Hlf) layoutParams;
    }

    public void A0F(int i) {
        if (this.A0F != i) {
            this.A0F = i;
            requestLayout();
            invalidate();
        }
    }

    public void A0G(int i, int i2) {
        this.A0G = i;
        this.A0E = i2;
        int iIntValue = A07().intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                requestLayout();
                invalidate();
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParamsA0U = AbstractC36438HSt.A0U(this.A0L);
        C24750yX.A0K(layoutParamsA0U, "null cannot be cast to non-null type com.facebook.fbui.widget.layout.ImageBlockLayout.LayoutParams");
        C37245Hlf c37245Hlf = (C37245Hlf) layoutParamsA0U;
        ((ViewGroup.LayoutParams) c37245Hlf).width = i;
        ((ViewGroup.LayoutParams) c37245Hlf).height = i2;
        c37245Hlf.A03 = true;
        View view = this.A0L;
        if (view != null) {
            view.requestLayout();
        }
    }

    public void A0H(Drawable drawable) {
        Drawable drawable2 = this.A0J;
        if (drawable2 != null || drawable2 == drawable) {
            return;
        }
        this.A0J = drawable;
        drawable.setCallback(this);
        requestLayout();
        invalidate();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        AbstractC93754aD.A1K(view, layoutParams);
        if (layoutParams instanceof C37245Hlf) {
            C37245Hlf c37245Hlf = (C37245Hlf) layoutParams;
            if (c37245Hlf.A03) {
                View view2 = this.A0L;
                if (view2 != null) {
                    removeView(view2);
                }
                if (c37245Hlf.A00 < 0) {
                    c37245Hlf.A00 = 48;
                }
                this.A0L = view;
                if (view instanceof FbDraweeView) {
                    C53G c53g = ((FbDraweeView) view).A00.A00;
                    if (c53g == null) {
                        c53g = this.A0M;
                    }
                    this.A0M = c53g;
                    A09();
                }
            } else if (c37245Hlf.A02) {
                View view3 = this.A0K;
                if (view3 != null) {
                    removeView(view3);
                }
                if (c37245Hlf.A00 < 0) {
                    c37245Hlf.A00 = 16;
                }
                this.A0K = view;
            }
        }
        super.addView(view, i, layoutParams);
    }

    @Override // p000X.HTS, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams != null && (layoutParams instanceof C37245Hlf);
    }

    @Override // p000X.HTS, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Drawable drawable;
        C24750yX.A0G(canvas, 0);
        super.dispatchDraw(canvas);
        int paddingTop = getPaddingTop();
        int i = this.A05;
        int i2 = paddingTop + i;
        int paddingBottom = getPaddingBottom();
        int i3 = this.A01;
        int i4 = paddingBottom + i3;
        int iA0C = A0C();
        int iA0D = A0D();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (A07() == C0RG.A01 && (drawable = this.A0J) != null) {
            drawable.draw(canvas);
        }
        View view = this.A0L;
        if (view == null ? !(this.A0J == null || !this.A0P) : view.getVisibility() == 0) {
            Drawable drawable2 = this.A0I;
            if (drawable2 != null) {
                drawable2.draw(canvas);
            }
        }
        boolean z = false;
        int i5 = measuredWidth - iA0D;
        int i6 = measuredHeight - i4;
        if (!this.A0O) {
            iA0C = 0;
            i5 = measuredWidth;
            i2 = 0;
            i6 = measuredHeight;
        }
        if (i != 0 || i3 != 0 || this.A03 != 0 || this.A04 != 0) {
            z = true;
            canvas.save();
        }
        Paint paint = this.A0H;
        if (paint != null) {
            if (i != 0) {
                canvas.drawRect(iA0C, 0.0f, i5, i, paint);
            }
            if (i3 != 0) {
                canvas.drawRect(iA0C, measuredHeight - i3, i5, measuredHeight, paint);
            }
            int i7 = this.A03;
            if (i7 != 0) {
                canvas.drawRect(0.0f, i2, i7, i6, paint);
            }
            if (this.A04 != 0) {
                canvas.drawRect(measuredWidth - r4, i2, measuredWidth, i6, paint);
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.A0I;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        AbstractC36436HSr.A16(drawable, this);
    }

    @Override // p000X.HTS, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        if (this instanceof ContentView) {
            return HTS.A0E();
        }
        C37245Hlf c37245Hlf = new C37245Hlf(-2, -2);
        c37245Hlf.A00 = -1;
        return c37245Hlf;
    }

    @Override // p000X.HTS, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        if (this instanceof ContentView) {
            return new I08(getContext(), attributeSet);
        }
        C24750yX.A0G(attributeSet, 0);
        return new C37245Hlf(AbstractC93734aB.A0B(this), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.A0I;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(1725035473);
        C24750yX.A0G(view, 0);
        ViewGroup.MarginLayoutParams marginLayoutParamsA0V = AbstractC36438HSt.A0V(view);
        view.measure(ViewGroup.getChildMeasureSpec(i, AbstractC36437HSs.A0H(marginLayoutParamsA0V, i2), ((ViewGroup.LayoutParams) marginLayoutParamsA0V).width), ViewGroup.getChildMeasureSpec(i3, AbstractC36437HSs.A0G(marginLayoutParamsA0V, i4), ((ViewGroup.LayoutParams) marginLayoutParamsA0V).height));
        C0DX.A0C(-383778001, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-977972545);
        super.onAttachedToWindow();
        C64W.A00(A06());
        C0DX.A0C(-110991959, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-809868606);
        super.onDetachedFromWindow();
        C64W.A01(A06());
        C0DX.A0C(-880833976, iA06);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        C64W.A00(A06());
    }

    /* JADX WARN: Removed duplicated region for block: B:234:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0343  */
    @Override // p000X.HTS, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth;
        int measuredHeight;
        int i5;
        int marginStart;
        int marginEnd;
        int i6;
        int i7;
        int i8;
        int i9;
        int measuredWidth2;
        int i10;
        int i11;
        int i12;
        int iIntValue;
        View view;
        int i13;
        int i14;
        int iA06;
        String str;
        C40993JaN c40993JaN;
        View view2;
        Drawable drawable;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = i3 - i;
        int i20 = i4 - i2;
        boolean zA1O = AnonymousClass001.A1O(getLayoutDirection());
        int paddingTop = getPaddingTop() + this.A05;
        int paddingBottom = getPaddingBottom() + this.A01;
        int iA0C = A0C();
        int iA0D = A0D();
        int iIntValue2 = A07().intValue();
        if (iIntValue2 != 0) {
            if (iIntValue2 != 1) {
                measuredWidth = 0;
                measuredHeight = 0;
                i5 = 0;
            } else {
                if (A07().intValue() == 0) {
                    ViewGroup.LayoutParams layoutParamsA0U = AbstractC36438HSt.A0U(this.A0L);
                    C24750yX.A0K(layoutParamsA0U, "null cannot be cast to non-null type com.facebook.fbui.widget.layout.ImageBlockLayout.LayoutParams");
                    i16 = ((C37245Hlf) layoutParamsA0U).A00;
                } else {
                    i16 = this.A0D;
                }
                if (i16 < 0) {
                    i17 = 48;
                } else if (A07().intValue() == 0) {
                    ViewGroup.LayoutParams layoutParamsA0U2 = AbstractC36438HSt.A0U(this.A0L);
                    C24750yX.A0K(layoutParamsA0U2, "null cannot be cast to non-null type com.facebook.fbui.widget.layout.ImageBlockLayout.LayoutParams");
                    i17 = ((C37245Hlf) layoutParamsA0U2).A00;
                } else {
                    i17 = this.A0D;
                }
                int i21 = i17 & 112;
                Drawable drawable2 = this.A0J;
                if (drawable2 != null) {
                    measuredWidth = this.A0G;
                    if (measuredWidth < 0) {
                        measuredWidth = drawable2.getIntrinsicWidth();
                    }
                    measuredHeight = this.A0E;
                    if (measuredHeight < 0) {
                        measuredHeight = drawable2.getIntrinsicHeight();
                    }
                    i5 = measuredWidth != 0 ? measuredWidth + this.A0F : 0;
                    if (i21 != 16) {
                        i18 = (((i20 - measuredHeight) - (paddingTop + paddingBottom)) / 2) + paddingTop;
                    } else if (i21 != 80) {
                        this.A0R = paddingTop;
                    } else {
                        i18 = (i20 - paddingBottom) - measuredHeight;
                    }
                    this.A0R = i18;
                } else {
                    measuredWidth = 0;
                    measuredHeight = 0;
                }
                if (i21 != 16) {
                }
                this.A0R = i18;
            }
            marginStart = 0;
            marginEnd = 0;
        } else {
            ViewGroup.LayoutParams layoutParamsA0U3 = AbstractC36438HSt.A0U(this.A0L);
            C24750yX.A0K(layoutParamsA0U3, "null cannot be cast to non-null type com.facebook.fbui.widget.layout.ImageBlockLayout.LayoutParams");
            C37245Hlf c37245Hlf = (C37245Hlf) layoutParamsA0U3;
            int i22 = c37245Hlf.A00;
            if (i22 < 0) {
                i22 = 48;
            }
            int i23 = i22 & 112;
            View view3 = this.A0L;
            measuredWidth = view3 != null ? view3.getMeasuredWidth() : 0;
            View view4 = this.A0L;
            measuredHeight = view4 != null ? view4.getMeasuredHeight() : 0;
            i5 = measuredWidth == 0 ? 0 : measuredWidth + this.A0F;
            marginStart = c37245Hlf.getMarginStart();
            marginEnd = c37245Hlf.getMarginEnd();
            if (i23 == 16) {
                int i24 = ((ViewGroup.MarginLayoutParams) c37245Hlf).topMargin;
                i6 = (((i20 - measuredHeight) - (((((ViewGroup.MarginLayoutParams) c37245Hlf).bottomMargin + i24) + paddingTop) + paddingBottom)) / 2) + i24;
            } else if (i23 != 80) {
                i6 = ((ViewGroup.MarginLayoutParams) c37245Hlf).topMargin;
            } else {
                i7 = ((i20 - paddingBottom) - ((ViewGroup.MarginLayoutParams) c37245Hlf).bottomMargin) - measuredHeight;
                this.A0R = i7;
            }
            i7 = i6 + paddingTop;
            this.A0R = i7;
        }
        this.A0R = this.A0R;
        View view5 = this.A0K;
        if (view5 == null || view5.getVisibility() == 8) {
            i8 = 0;
            i9 = 0;
            measuredWidth2 = 0;
        } else {
            ViewGroup.LayoutParams layoutParamsA0U4 = AbstractC36438HSt.A0U(this.A0K);
            C24750yX.A0K(layoutParamsA0U4, "null cannot be cast to non-null type com.facebook.fbui.widget.layout.ImageBlockLayout.LayoutParams");
            C37245Hlf c37245Hlf2 = (C37245Hlf) layoutParamsA0U4;
            int i25 = c37245Hlf2.A00;
            if (i25 < 0) {
                i25 = 17;
            }
            int i26 = i25 & 112;
            View view6 = this.A0K;
            measuredWidth2 = view6 != null ? view6.getMeasuredWidth() : 0;
            View view7 = this.A0K;
            measuredHeight = view7 != null ? view7.getMeasuredHeight() : 0;
            int marginEnd2 = c37245Hlf2.getMarginEnd();
            if (i26 == 48) {
                i15 = ((ViewGroup.MarginLayoutParams) c37245Hlf2).topMargin;
            } else if (i26 != 80) {
                int i27 = ((ViewGroup.MarginLayoutParams) c37245Hlf2).topMargin;
                i15 = (((i20 - measuredHeight) - (((i27 + ((ViewGroup.MarginLayoutParams) c37245Hlf2).bottomMargin) + paddingTop) + paddingBottom)) / 2) + i27;
            } else {
                i8 = ((i20 - paddingBottom) - ((ViewGroup.MarginLayoutParams) c37245Hlf2).bottomMargin) - measuredHeight;
                i9 = measuredHeight;
                measuredHeight = marginEnd2;
            }
            i8 = i15 + paddingTop;
            i9 = measuredHeight;
            measuredHeight = marginEnd2;
        }
        int i28 = this.A06 & 112;
        if (i28 != 16) {
            if (i28 != 48) {
                i10 = (i20 - paddingBottom) - this.A07;
            }
            if (zA1O) {
                int i29 = i19 - iA0D;
                this.A0Q = (i29 - marginStart) - measuredWidth;
                int i30 = iA0C + measuredHeight;
                i11 = ((i29 - i5) - marginStart) - marginEnd;
                i12 = i30;
            } else {
                int i31 = iA0C + marginStart;
                this.A0Q = i31;
                i11 = i31 + i5 + marginEnd;
                i12 = ((i19 - iA0D) - measuredWidth2) - measuredHeight;
            }
            iIntValue = A07().intValue();
            if (iIntValue != 0) {
                View view8 = this.A0L;
                if (view8 != null) {
                    AbstractC36436HSr.A0t(measuredWidth, this.A0Q, measuredHeight, this.A0R, view8);
                }
            } else if (iIntValue == 1 && (drawable = this.A0J) != null) {
                int i32 = this.A0Q;
                int i33 = this.A0R;
                drawable.setBounds(i32, i33, measuredWidth + i32, measuredHeight + i33);
            }
            A08();
            view = this.A0K;
            if (view != null && view.getVisibility() != 8 && (view2 = this.A0K) != null) {
                AbstractC36436HSr.A0t(measuredWidth2, i12, i9, i8, view2);
            }
            if (zA1O) {
                i13 = i11 - this.A08;
            } else {
                i13 = i11;
                i11 += this.A08;
            }
            if (!(this instanceof FigListItem)) {
                FigListItem figListItem = (FigListItem) this;
                C40993JaN c40993JaN2 = figListItem.A07;
                if (c40993JaN2 != null) {
                    int iA00 = c40993JaN2.A00();
                    C40993JaN c40993JaN3 = figListItem.A05;
                    if (c40993JaN3 != null) {
                        int iA002 = iA00 + c40993JaN3.A00();
                        C40993JaN c40993JaN4 = figListItem.A06;
                        if (c40993JaN4 != null) {
                            int i34 = paddingTop * 2;
                            int iA003 = iA002 + c40993JaN4.A00() + i34;
                            Resources resources = figListItem.getResources();
                            int i35 = figListItem.A03;
                            int[] iArr = AbstractC40575JJr.A01;
                            if (iA003 >= resources.getDimensionPixelSize(iArr[i35])) {
                                c40993JaN = figListItem.A07;
                                str = "titleHelper";
                                if (c40993JaN != null) {
                                    c40993JaN.A03(i13, paddingTop, i11, AnonymousClass001.A1O(figListItem.getLayoutDirection()));
                                    C40993JaN c40993JaN5 = figListItem.A07;
                                    if (c40993JaN5 != null) {
                                        int iA004 = paddingTop + c40993JaN5.A00();
                                        C40993JaN c40993JaN6 = figListItem.A05;
                                        str = "bodyHelper";
                                        if (c40993JaN6 != null) {
                                            c40993JaN6.A03(i13, iA004, i11, AnonymousClass001.A1O(figListItem.getLayoutDirection()));
                                            C40993JaN c40993JaN7 = figListItem.A05;
                                            if (c40993JaN7 != null) {
                                                int iA005 = iA004 + c40993JaN7.A00();
                                                C40993JaN c40993JaN8 = figListItem.A06;
                                                if (c40993JaN8 != null) {
                                                    c40993JaN8.A03(i13, iA005, i11, AnonymousClass001.A1O(figListItem.getLayoutDirection()));
                                                    return;
                                                }
                                                str = "metaHelper";
                                            }
                                        }
                                    }
                                }
                            } else {
                                C40993JaN c40993JaN9 = figListItem.A07;
                                if (c40993JaN9 != null) {
                                    int iA006 = c40993JaN9.A00();
                                    C40993JaN c40993JaN10 = figListItem.A05;
                                    if (c40993JaN10 != null) {
                                        int iA007 = iA006 + c40993JaN10.A00();
                                        C40993JaN c40993JaN11 = figListItem.A06;
                                        if (c40993JaN11 != null) {
                                            paddingTop = AbstractC36435HSq.A0G(Math.min(figListItem.getMeasuredHeight(), resources.getDimensionPixelSize(iArr[figListItem.A03])), iA007 + c40993JaN11.A00() + i34, paddingTop);
                                            c40993JaN = figListItem.A07;
                                            str = "titleHelper";
                                            if (c40993JaN != null) {
                                            }
                                        }
                                        str = "metaHelper";
                                    }
                                    str = "bodyHelper";
                                }
                            }
                        } else {
                            str = "metaHelper";
                        }
                    } else {
                        str = "bodyHelper";
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            if (!(this instanceof FigSectionHeader)) {
                if (this instanceof ContentView) {
                    ContentView contentView = (ContentView) this;
                    C41923Jro c41923Jro = contentView.A05;
                    Integer numA01 = C41923Jro.A01(c41923Jro);
                    Integer num = C0RG.A00;
                    c41923Jro.A09(i13, (numA01 == num ? AbstractC36435HSq.A0i(c41923Jro.A04).topMargin : 0) + paddingTop, i11);
                    int iA03 = paddingTop + c41923Jro.A03() + c41923Jro.A02();
                    C41923Jro c41923Jro2 = contentView.A04;
                    c41923Jro2.A09(i13, (C41923Jro.A01(c41923Jro2) == num ? AbstractC36435HSq.A0i(c41923Jro2.A04).topMargin : 0) + iA03, i11);
                    int iA032 = iA03 + c41923Jro2.A03() + c41923Jro2.A02();
                    C41923Jro c41923Jro3 = contentView.A03;
                    c41923Jro3.A09(i13, iA032 + (C41923Jro.A01(c41923Jro3) == num ? AbstractC36435HSq.A0i(c41923Jro3.A04).topMargin : 0), i11);
                    return;
                }
                boolean zA1O2 = AnonymousClass001.A1O(getLayoutDirection());
                int childCount = getChildCount();
                for (int i36 = 0; i36 < childCount; i36++) {
                    View viewA0L = AbstractC36436HSr.A0L(i36, this);
                    if (viewA0L.getVisibility() != 8) {
                        ViewGroup.LayoutParams layoutParams = viewA0L.getLayoutParams();
                        C24750yX.A0K(layoutParams, "null cannot be cast to non-null type com.facebook.fbui.widget.layout.ImageBlockLayout.LayoutParams");
                        C37245Hlf c37245Hlf3 = (C37245Hlf) layoutParams;
                        if (!c37245Hlf3.A03 && !c37245Hlf3.A02 && !c37245Hlf3.A01) {
                            ViewGroup.LayoutParams layoutParams2 = viewA0L.getLayoutParams();
                            C24750yX.A0K(layoutParams2, "null cannot be cast to non-null type com.facebook.fbui.widget.layout.ImageBlockLayout.LayoutParams");
                            C37245Hlf c37245Hlf4 = (C37245Hlf) layoutParams2;
                            int i37 = (c37245Hlf4.A00 < 0 ? 8388611 : c37245Hlf4.A00) & 7;
                            int marginStart2 = c37245Hlf4.getMarginStart();
                            int marginEnd3 = c37245Hlf4.getMarginEnd();
                            int measuredWidth3 = viewA0L.getMeasuredWidth();
                            int measuredHeight2 = viewA0L.getMeasuredHeight();
                            if (zA1O2) {
                                if (i37 == 3) {
                                    iA06 = i13 + marginStart2;
                                } else if (i37 != 5) {
                                    iA06 = AbstractC36437HSs.A06(i11 - i13, marginStart2, measuredWidth3, marginEnd3) + i13 + marginStart2;
                                } else {
                                    i14 = i11 - marginEnd3;
                                    iA06 = i14 - measuredWidth3;
                                }
                                int i38 = paddingTop + ((ViewGroup.MarginLayoutParams) c37245Hlf4).topMargin;
                                viewA0L.layout(iA06, i38, measuredWidth3 + iA06, i38 + measuredHeight2);
                                paddingTop = i38 + measuredHeight2 + ((ViewGroup.MarginLayoutParams) c37245Hlf4).bottomMargin;
                            } else if (i37 != 3) {
                                iA06 = i37 != 5 ? AbstractC36437HSs.A06(i11 - i13, marginStart2, measuredWidth3, marginEnd3) + i13 + marginEnd3 : i13 + marginEnd3;
                                int i382 = paddingTop + ((ViewGroup.MarginLayoutParams) c37245Hlf4).topMargin;
                                viewA0L.layout(iA06, i382, measuredWidth3 + iA06, i382 + measuredHeight2);
                                paddingTop = i382 + measuredHeight2 + ((ViewGroup.MarginLayoutParams) c37245Hlf4).bottomMargin;
                            } else {
                                i14 = i11 - marginStart2;
                                iA06 = i14 - measuredWidth3;
                                int i3822 = paddingTop + ((ViewGroup.MarginLayoutParams) c37245Hlf4).topMargin;
                                viewA0L.layout(iA06, i3822, measuredWidth3 + iA06, i3822 + measuredHeight2);
                                paddingTop = i3822 + measuredHeight2 + ((ViewGroup.MarginLayoutParams) c37245Hlf4).bottomMargin;
                            }
                        }
                    }
                }
                return;
            }
            FigSectionHeader figSectionHeader = (FigSectionHeader) this;
            C40993JaN c40993JaN12 = figSectionHeader.A02;
            if (c40993JaN12 != null) {
                c40993JaN12.A03(i13, paddingTop, i11, AnonymousClass001.A1O(figSectionHeader.getLayoutDirection()));
                return;
            }
            str = "titleHelper";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        i10 = ((((i20 - this.A07) - paddingTop) - paddingBottom) / 2) + paddingTop;
        paddingTop = i10;
        if (zA1O) {
        }
        iIntValue = A07().intValue();
        if (iIntValue != 0) {
        }
        A08();
        view = this.A0K;
        if (view != null) {
            AbstractC36436HSr.A0t(measuredWidth2, i12, i9, i8, view2);
        }
        if (zA1O) {
        }
        if (!(this instanceof FigListItem)) {
        }
        str = "titleHelper";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x017e  */
    @Override // p000X.HTS, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        boolean zA1P;
        int measuredWidth;
        int measuredHeight;
        int iA0E;
        int measuredWidth2;
        int measuredHeight2;
        boolean z;
        int iA03;
        int iMax;
        int iA032;
        String str;
        int iA00;
        int iMax2;
        View view;
        ContentView contentView;
        ContentView contentView2;
        Drawable drawable;
        this.A08 = 0;
        this.A07 = 0;
        int iA0C = A0C() + A0D();
        int paddingTop = getPaddingTop() + this.A05 + getPaddingBottom() + this.A01;
        Integer numA07 = A07();
        int iIntValue = numA07.intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1 || (drawable = this.A0J) == null) {
                i3 = 0;
                measuredWidth = 0;
                measuredHeight = 0;
            } else {
                measuredWidth = this.A0G;
                if (measuredWidth < 0) {
                    measuredWidth = drawable.getIntrinsicWidth();
                }
                measuredHeight = this.A0E;
                if (measuredHeight < 0) {
                    measuredHeight = drawable.getIntrinsicHeight();
                }
                i3 = 0;
            }
            i4 = 0;
            zA1P = false;
        } else {
            View view2 = this.A0L;
            if (view2 == null) {
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParamsA0Z = AbstractC36437HSs.A0Z(view2, "null cannot be cast to non-null type com.facebook.fbui.widget.layout.ImageBlockLayout.LayoutParams");
            i3 = marginLayoutParamsA0Z.leftMargin + marginLayoutParamsA0Z.rightMargin;
            i4 = marginLayoutParamsA0Z.topMargin + marginLayoutParamsA0Z.bottomMargin;
            zA1P = AnonymousClass001.A1P(((ViewGroup.LayoutParams) marginLayoutParamsA0Z).height, -1);
            measureChildWithMargins(view2, i, iA0C, i2, paddingTop);
            measuredWidth = view2.getMeasuredWidth();
            measuredHeight = view2.getMeasuredHeight();
        }
        if (numA07 != C0RG.A0C) {
            iA0C = iA0C + i3 + (measuredWidth == 0 ? 0 : this.A0F + measuredWidth);
            iA0E = AbstractC36435HSq.A0E(measuredHeight, i4, 0);
        } else {
            iA0E = 0;
        }
        View view3 = this.A0K;
        if (view3 == null || view3.getVisibility() == 8) {
            measuredWidth2 = 0;
            measuredHeight2 = 0;
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParamsA0Z2 = AbstractC36437HSs.A0Z(view3, "null cannot be cast to non-null type com.facebook.fbui.widget.layout.ImageBlockLayout.LayoutParams");
            int i5 = marginLayoutParamsA0Z2.leftMargin + marginLayoutParamsA0Z2.rightMargin;
            int i6 = marginLayoutParamsA0Z2.topMargin + marginLayoutParamsA0Z2.bottomMargin;
            z = ((ViewGroup.LayoutParams) marginLayoutParamsA0Z2).height == -1;
            measureChildWithMargins(view3, i, iA0C, i2, paddingTop);
            measuredWidth2 = view3.getMeasuredWidth();
            measuredHeight2 = view3.getMeasuredHeight();
            iA0C += measuredWidth2 == 0 ? 0 : i5 + measuredWidth2 + this.A00;
            iA0E = AbstractC36435HSq.A0E(measuredHeight2, i6, iA0E);
        }
        int iA07 = AbstractC36438HSt.A07(i, iA0C);
        int iA072 = AbstractC36438HSt.A07(i2, paddingTop);
        if (this instanceof FigListItem) {
            FigListItem figListItem = (FigListItem) this;
            C40993JaN c40993JaN = figListItem.A07;
            str = "titleHelper";
            if (c40993JaN != null) {
                c40993JaN.A01(iA07);
                C40993JaN c40993JaN2 = figListItem.A07;
                if (c40993JaN2 != null) {
                    int iMax3 = Math.max(0, JCA.A00(c40993JaN2.A03));
                    C40993JaN c40993JaN3 = figListItem.A07;
                    if (c40993JaN3 != null) {
                        int iA002 = c40993JaN3.A00();
                        C40993JaN c40993JaN4 = figListItem.A05;
                        str = "bodyHelper";
                        if (c40993JaN4 != null) {
                            c40993JaN4.A01(iA07);
                            C40993JaN c40993JaN5 = figListItem.A05;
                            if (c40993JaN5 != null) {
                                int iMax4 = Math.max(iMax3, JCA.A00(c40993JaN5.A03));
                                C40993JaN c40993JaN6 = figListItem.A05;
                                if (c40993JaN6 != null) {
                                    iA03 = iA002 + c40993JaN6.A00();
                                    C40993JaN c40993JaN7 = figListItem.A06;
                                    str = "metaHelper";
                                    if (c40993JaN7 != null) {
                                        c40993JaN7.A01(iA07);
                                        C40993JaN c40993JaN8 = figListItem.A06;
                                        if (c40993JaN8 != null) {
                                            iMax = Math.max(iMax4, JCA.A00(c40993JaN8.A03));
                                            C40993JaN c40993JaN9 = figListItem.A06;
                                            if (c40993JaN9 != null) {
                                                iA032 = c40993JaN9.A00();
                                                contentView2 = figListItem;
                                                iA00 = iA03 + iA032;
                                                contentView = contentView2;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        if (this instanceof FigSectionHeader) {
            FigSectionHeader figSectionHeader = (FigSectionHeader) this;
            C40993JaN c40993JaN10 = figSectionHeader.A02;
            str = "titleHelper";
            if (c40993JaN10 != null) {
                c40993JaN10.A01(iA07);
                if (figSectionHeader.A02 != null) {
                    iMax = (int) Math.max(0.0d, JCA.A00(r0.A03));
                    C40993JaN c40993JaN11 = figSectionHeader.A02;
                    if (c40993JaN11 != null) {
                        iA00 = c40993JaN11.A00();
                        contentView = figSectionHeader;
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        if (!(this instanceof ContentView)) {
            int childCount = getChildCount();
            int iA0E2 = 0;
            int iA0O = 0;
            for (int i7 = 0; i7 < childCount; i7++) {
                View viewA0L = AbstractC36436HSr.A0L(i7, this);
                if (viewA0L.getVisibility() != 8) {
                    ViewGroup.LayoutParams layoutParams = viewA0L.getLayoutParams();
                    C24750yX.A0K(layoutParams, "null cannot be cast to non-null type com.facebook.fbui.widget.layout.ImageBlockLayout.LayoutParams");
                    C37245Hlf c37245Hlf = (C37245Hlf) layoutParams;
                    if (!c37245Hlf.A03 && !c37245Hlf.A02 && !c37245Hlf.A01) {
                        ViewGroup.MarginLayoutParams marginLayoutParamsA0Z3 = AbstractC36437HSs.A0Z(viewA0L, "null cannot be cast to non-null type com.facebook.fbui.widget.layout.ImageBlockLayout.LayoutParams");
                        int i8 = marginLayoutParamsA0Z3.leftMargin + marginLayoutParamsA0Z3.rightMargin;
                        int i9 = marginLayoutParamsA0Z3.topMargin + marginLayoutParamsA0Z3.bottomMargin;
                        measureChildWithMargins(viewA0L, iA07, 0, iA072, 0);
                        iA0E2 = AbstractC36435HSq.A0E(viewA0L.getMeasuredWidth(), i8, iA0E2);
                        iA0O += AbstractC36435HSq.A0O(viewA0L, i9);
                    }
                }
            }
            this.A08 = iA0E2;
            this.A07 = iA0O;
            int iMax5 = Math.max(0, this.A08);
            iMax2 = Math.max(iA0E, this.A07);
            if (zA1P && measuredHeight != iMax2) {
                View view4 = this.A0L;
                ViewGroup.LayoutParams layoutParams2 = view4 == null ? view4.getLayoutParams() : null;
                C24750yX.A0K(layoutParams2, "null cannot be cast to non-null type com.facebook.fbui.widget.layout.ImageBlockLayout.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                view = this.A0L;
                if (view != null) {
                    AbstractC36436HSr.A1A(view, (iMax2 - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING, View.MeasureSpec.makeMeasureSpec(measuredWidth, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
                }
            }
            if (z && measuredHeight2 != iMax2) {
                ViewGroup.LayoutParams layoutParams3 = view3 != null ? view3.getLayoutParams() : null;
                C24750yX.A0K(layoutParams3, "null cannot be cast to non-null type com.facebook.fbui.widget.layout.ImageBlockLayout.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
                AbstractC36436HSr.A1A(view3, (iMax2 - marginLayoutParams2.topMargin) - marginLayoutParams2.bottomMargin, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING, View.MeasureSpec.makeMeasureSpec(measuredWidth2, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
            }
            setMeasuredDimension(View.resolveSize(Math.max(iMax5 + iA0C, getSuggestedMinimumWidth()), i), View.resolveSize(Math.max(iMax2 + paddingTop, getSuggestedMinimumHeight()), i2));
        }
        ContentView contentView3 = (ContentView) this;
        C41923Jro c41923Jro = contentView3.A05;
        c41923Jro.A08(iA07, iA072);
        int iMax6 = Math.max(0, c41923Jro.A04());
        int iA033 = c41923Jro.A03() + c41923Jro.A02();
        C41923Jro c41923Jro2 = contentView3.A04;
        c41923Jro2.A08(iA07, iA072);
        int iMax7 = Math.max(iMax6, c41923Jro2.A04());
        iA03 = iA033 + c41923Jro2.A03() + c41923Jro2.A02();
        C41923Jro c41923Jro3 = contentView3.A03;
        c41923Jro3.A08(iA07, iA072);
        iMax = Math.max(iMax7, c41923Jro3.A04());
        iA032 = c41923Jro3.A03() + c41923Jro3.A02();
        contentView2 = contentView3;
        iA00 = iA03 + iA032;
        contentView = contentView2;
        ((ImageBlockLayout) contentView).A08 = iMax;
        ((ImageBlockLayout) contentView).A07 = iA00;
        int iMax52 = Math.max(0, this.A08);
        iMax2 = Math.max(iA0E, this.A07);
        if (zA1P) {
            View view42 = this.A0L;
            if (view42 == null) {
            }
            C24750yX.A0K(layoutParams2, "null cannot be cast to non-null type com.facebook.fbui.widget.layout.ImageBlockLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2;
            view = this.A0L;
            if (view != null) {
            }
        }
        if (z) {
            if (view3 != null) {
            }
            C24750yX.A0K(layoutParams3, "null cannot be cast to non-null type com.facebook.fbui.widget.layout.ImageBlockLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams22 = (ViewGroup.MarginLayoutParams) layoutParams3;
            AbstractC36436HSr.A1A(view3, (iMax2 - marginLayoutParams22.topMargin) - marginLayoutParams22.bottomMargin, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING, View.MeasureSpec.makeMeasureSpec(measuredWidth2, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
        }
        setMeasuredDimension(View.resolveSize(Math.max(iMax52 + iA0C, getSuggestedMinimumWidth()), i), View.resolveSize(Math.max(iMax2 + paddingTop, getSuggestedMinimumHeight()), i2));
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        C64W.A01(A06());
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        C24750yX.A0G(view, 0);
        if (view == this.A0L) {
            this.A0L = null;
        } else if (view == this.A0K) {
            this.A0K = null;
        }
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        C24750yX.A0G(view, 0);
        if (view == this.A0L) {
            this.A0L = null;
        } else if (view == this.A0K) {
            this.A0K = null;
        }
        super.removeViewInLayout(view);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        return (this.A0J == drawable && this.A0P) || drawable == this.A0I || super.verifyDrawable(drawable);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImageBlockLayout(Context context) {
        this(context, null, R.attr._name_removed__res_0x7f0407dc);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImageBlockLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr._name_removed__res_0x7f0407dc);
        C24750yX.A0G(context, 1);
    }
}
