package com.facebook.fig.listitem;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.fbui.widget.contentview.ContentView;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.fbui.widget.layout.ImageBlockLayout;
import com.facebook.fig.deprecated.button.FigButton;
import com.facebook.fig.deprecated.button.FigToggleButton;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$style.C01942;
import com.facebook.resources.p103ui.FbCheckBox;
import com.facebook.resources.p103ui.FbRadioButton;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.SwitchCompat;
import kotlin.Deprecated;
import p000X.AbstractC165597oP;
import p000X.AbstractC165627oS;
import p000X.AbstractC22353AkE;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC40575JJr;
import p000X.AbstractC43441vY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C37245Hlf;
import p000X.C40993JaN;
import p000X.C41601rw;
import p000X.EnumC41571rt;
import p000X.HTS;

@Deprecated(message = "Please use FDSListCell instead.")
/* loaded from: classes8.dex */
public class FigListItem extends ImageBlockLayout {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public C40993JaN A05;
    public C40993JaN A06;
    public C40993JaN A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public boolean A0C;
    public boolean A0D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FigListItem(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A05(attributeSet, i);
    }

    private final String A00() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        C40993JaN c40993JaN = this.A07;
        if (c40993JaN == null) {
            str = "titleHelper";
        } else {
            sbA0k.append((Object) c40993JaN.A04.A06.A0I);
            sbA0k.append(' ');
            C40993JaN c40993JaN2 = this.A05;
            if (c40993JaN2 == null) {
                str = "bodyHelper";
            } else {
                sbA0k.append((Object) c40993JaN2.A04.A06.A0I);
                sbA0k.append(' ');
                C40993JaN c40993JaN3 = this.A06;
                if (c40993JaN3 != null) {
                    return AnonymousClass001.A0b(c40993JaN3.A04.A06.A0I, sbA0k);
                }
                str = "metaHelper";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    private final void A01() {
        if (this.A0A < 0 || this.A08 < 0) {
            throw AnonymousClass001.A0P("titleMaxLines and bodyMaxLines must be non-negative");
        }
        if (this.A0C && this.A0D) {
            throw AnonymousClass001.A0P("maxLinesFromThumbnailSize must be false if titleMaxLines and bodyMaxLines are specified");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A02(int i) throws Resources.NotFoundException {
        int i2;
        int i3;
        if (i != this.A01) {
            this.A01 = i;
            C37245Hlf c37245Hlf = new C37245Hlf(-2, -2);
            c37245Hlf.A00 = -1;
            c37245Hlf.A02 = true;
            c37245Hlf.A00 = 17;
            ((ViewGroup.MarginLayoutParams) c37245Hlf).leftMargin = 0;
            View view = this.A0K;
            if (view != null) {
                super.removeView(view);
            }
            switch (i) {
                case 1:
                    i3 = C01942._name_removed__res_0x7f1f0465;
                    Context context = getContext();
                    FbTextView fbTextView = new FbTextView(context);
                    fbTextView.setTextAppearance(context, i3);
                    if (i != 1) {
                        AbstractC36436HSr.A10(context, fbTextView, EnumC41571rt.A20, C41601rw.A02);
                    }
                    super.addView(fbTextView, 0, c37245Hlf);
                    break;
                case 2:
                    i3 = C01942._name_removed__res_0x7f1f0468;
                    Context context2 = getContext();
                    FbTextView fbTextView2 = new FbTextView(context2);
                    fbTextView2.setTextAppearance(context2, i3);
                    if (i != 1) {
                    }
                    super.addView(fbTextView2, 0, c37245Hlf);
                    break;
                case 3:
                    super.addView(new FbCheckBox(getContext()), 0, c37245Hlf);
                    break;
                case 4:
                    super.addView(new FbRadioButton(getContext()), 0, c37245Hlf);
                    break;
                case 5:
                    super.addView(new SwitchCompat(getContext(), null), 0, c37245Hlf);
                    break;
                case 6:
                    FigToggleButton figToggleButton = new FigToggleButton(AbstractC93734aB.A0B(this));
                    figToggleButton.A00(1028);
                    super.addView(figToggleButton, 0, c37245Hlf);
                    break;
                case 7:
                case 8:
                case 9:
                case 10:
                    FigButton figButton = new FigButton(AbstractC93734aB.A0B(this));
                    switch (i) {
                        case 7:
                            i2 = 1032;
                            break;
                        case 8:
                            i2 = 258;
                            break;
                        case 9:
                            i2 = 4098;
                            break;
                        default:
                            i2 = 8194;
                            break;
                    }
                    figButton.A01(i2);
                    super.addView(figButton, 0, c37245Hlf);
                    break;
                case 11:
                    Context contextA0B = AbstractC93734aB.A0B(this);
                    GlyphView glyphView = new GlyphView(contextA0B, null);
                    ColorStateList colorStateList = glyphView.A00;
                    if (colorStateList == null || !colorStateList.isStateful()) {
                        glyphView.A00(AbstractC22353AkE.A03(contextA0B, EnumC41571rt.A1x));
                    }
                    super.addView(glyphView, 0, c37245Hlf);
                    break;
                case 12:
                    Context contextA0B2 = AbstractC93734aB.A0B(this);
                    GlyphView glyphView2 = new GlyphView(contextA0B2, null);
                    glyphView2.A00(AbstractC22353AkE.A03(contextA0B2, EnumC41571rt.A1x));
                    AbstractC36436HSr.A0y(contextA0B2, glyphView2, C01903.fb_ic_dots_3_horizontal_24);
                    super.addView(glyphView2, 0, c37245Hlf);
                    break;
            }
            requestLayout();
            invalidate();
        }
    }

    private final void A03(int i) {
        this.A08 = i;
        C40993JaN c40993JaN = this.A05;
        if (c40993JaN == null) {
            C24750yX.A0O("bodyHelper");
            throw C0RU.createAndThrow();
        }
        c40993JaN.A02(i);
    }

    private final void A04(int i) {
        this.A0A = i;
        C40993JaN c40993JaN = this.A07;
        if (c40993JaN == null) {
            C24750yX.A0O("titleHelper");
            throw C0RU.createAndThrow();
        }
        c40993JaN.A02(i);
    }

    private final void A05(AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        String str;
        this.A07 = new C40993JaN();
        this.A05 = new C40993JaN();
        this.A06 = new C40993JaN();
        Context context = getContext();
        int iA0A = AbstractC36436HSr.A0A(context.getResources());
        super.setPadding(iA0A, iA0A, iA0A, iA0A);
        super.A0F(iA0A);
        C40993JaN c40993JaN = this.A07;
        if (c40993JaN != null) {
            HTS.A0F(context, this, c40993JaN, C01942._name_removed__res_0x7f1f0482);
            C40993JaN c40993JaN2 = this.A05;
            if (c40993JaN2 != null) {
                HTS.A0F(context, this, c40993JaN2, C01942._name_removed__res_0x7f1f0480);
                C40993JaN c40993JaN3 = this.A06;
                if (c40993JaN3 != null) {
                    HTS.A0F(context, this, c40993JaN3, C01942._name_removed__res_0x7f1f0481);
                    if (super.A00 != iA0A) {
                        super.A00 = iA0A;
                        requestLayout();
                    }
                    if (super.A00 != iA0A) {
                        super.A00 = iA0A;
                        requestLayout();
                    }
                    setBackgroundResource(C01903.fig_white_background_with_pressed_state);
                    if (attributeSet != null) {
                        TypedArray typedArrayA0I = AbstractC36436HSr.A0I(context, attributeSet, AbstractC43441vY.A1L, i, 0);
                        int resourceId = typedArrayA0I.getResourceId(13, 0);
                        if (resourceId > 0) {
                            A0K(resourceId);
                        } else {
                            A0O(typedArrayA0I.getText(13));
                        }
                        int resourceId2 = typedArrayA0I.getResourceId(5, 0);
                        if (resourceId2 > 0) {
                            C40993JaN c40993JaN4 = this.A05;
                            if (c40993JaN4 != null) {
                                c40993JaN4.A04.A0G(context.getText(resourceId2));
                                setContentDescription(A00());
                                requestLayout();
                                invalidate();
                            }
                            str = "bodyHelper";
                        } else {
                            A0M(typedArrayA0I.getText(5));
                        }
                        int resourceId3 = typedArrayA0I.getResourceId(10, 0);
                        if (resourceId3 > 0) {
                            A0J(resourceId3);
                        } else {
                            A0N(typedArrayA0I.getText(10));
                        }
                        int integer = typedArrayA0I.getInteger(7, 0);
                        this.A03 = integer;
                        int dimensionPixelSize = getResources().getDimensionPixelSize(AbstractC40575JJr.A01[integer]);
                        this.A00 = dimensionPixelSize;
                        A0G(dimensionPixelSize, dimensionPixelSize);
                        requestLayout();
                        invalidate();
                        int integer2 = typedArrayA0I.getInteger(14, 0);
                        if (integer2 != this.A04) {
                            this.A04 = integer2;
                            C40993JaN c40993JaN5 = this.A07;
                            if (c40993JaN5 != null) {
                                HTS.A0F(context, this, c40993JaN5, AbstractC40575JJr.A03[integer2]);
                            }
                            str = "titleHelper";
                        }
                        A0I(typedArrayA0I.getInteger(6, 0));
                        int integer3 = typedArrayA0I.getInteger(11, 0);
                        if (integer3 != this.A02) {
                            this.A02 = integer3;
                            C40993JaN c40993JaN6 = this.A06;
                            if (c40993JaN6 != null) {
                                HTS.A0F(context, this, c40993JaN6, AbstractC40575JJr.A02[integer3]);
                            }
                        }
                        this.A0C = typedArrayA0I.getBoolean(8, false);
                        this.A0A = typedArrayA0I.getInteger(12, 3);
                        this.A08 = typedArrayA0I.getInteger(4, 3);
                        this.A09 = typedArrayA0I.getInteger(4, 3);
                        int integer4 = typedArrayA0I.getInteger(3, 0);
                        AbstractC93754aD.A13(context);
                        A02(integer4);
                        A0L(typedArrayA0I.getText(2));
                        Drawable drawable = typedArrayA0I.getDrawable(0);
                        if (drawable != null) {
                            int i2 = this.A01;
                            if (i2 == 6) {
                                View view = this.A0K;
                                C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.fig.deprecated.button.FigToggleButton");
                                ((FigToggleButton) view).A01(drawable);
                            } else if (i2 == 11) {
                                View view2 = this.A0K;
                                C24750yX.A0K(view2, "null cannot be cast to non-null type com.facebook.fbui.widget.glyph.GlyphView");
                                ((ImageView) view2).setImageDrawable(drawable);
                            }
                            requestLayout();
                            invalidate();
                        }
                        A0P(typedArrayA0I.getBoolean(1, false));
                        A01();
                        typedArrayA0I.recycle();
                    }
                    setContentDescription(A00());
                    return;
                }
                str = "metaHelper";
            } else {
                str = "bodyHelper";
            }
        } else {
            str = "titleHelper";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.fbui.widget.layout.ImageBlockLayout
    public void A0F(int i) {
    }

    @Override // com.facebook.fbui.widget.layout.ImageBlockLayout
    public void A0H(Drawable drawable) {
        int i = this.A00;
        A0G(i, i);
        super.A0H(drawable);
    }

    public final void A0I(int i) {
        if (i != this.A0B) {
            this.A0B = i;
            C40993JaN c40993JaN = this.A05;
            if (c40993JaN == null) {
                C24750yX.A0O("bodyHelper");
                throw C0RU.createAndThrow();
            }
            HTS.A0F(AbstractC93734aB.A0B(this), this, c40993JaN, AbstractC40575JJr.A00[i]);
        }
    }

    public final void A0J(int i) {
        C40993JaN c40993JaN = this.A06;
        if (c40993JaN == null) {
            C24750yX.A0O("metaHelper");
            throw C0RU.createAndThrow();
        }
        c40993JaN.A04.A0G(AbstractC36437HSs.A0w(this, i));
        setContentDescription(A00());
        requestLayout();
        invalidate();
    }

    public final void A0K(int i) {
        C40993JaN c40993JaN = this.A07;
        if (c40993JaN == null) {
            C24750yX.A0O("titleHelper");
            throw C0RU.createAndThrow();
        }
        c40993JaN.A04.A0G(AbstractC36437HSs.A0w(this, i));
        setContentDescription(A00());
        requestLayout();
        invalidate();
    }

    public final void A0L(CharSequence charSequence) {
        View view;
        String strA00;
        int i = this.A01;
        if (i != 1 && i != 2) {
            switch (i) {
                case 7:
                case 8:
                case 9:
                case 10:
                    view = this.A0K;
                    strA00 = "null cannot be cast to non-null type com.facebook.fig.deprecated.button.FigButton";
                    break;
            }
        } else {
            view = this.A0K;
            strA00 = AbstractC165597oP.A00(26);
        }
        C24750yX.A0K(view, strA00);
        ((TextView) view).setText(charSequence);
        requestLayout();
        invalidate();
    }

    public final void A0M(CharSequence charSequence) {
        C40993JaN c40993JaN = this.A05;
        if (c40993JaN == null) {
            C24750yX.A0O("bodyHelper");
            throw C0RU.createAndThrow();
        }
        c40993JaN.A04.A0G(charSequence);
        setContentDescription(A00());
        requestLayout();
        invalidate();
    }

    public final void A0N(CharSequence charSequence) {
        C40993JaN c40993JaN = this.A06;
        if (c40993JaN == null) {
            C24750yX.A0O("metaHelper");
            throw C0RU.createAndThrow();
        }
        c40993JaN.A04.A0G(charSequence);
        setContentDescription(A00());
        requestLayout();
        invalidate();
    }

    public final void A0O(CharSequence charSequence) {
        C40993JaN c40993JaN = this.A07;
        if (c40993JaN == null) {
            C24750yX.A0O("titleHelper");
            throw C0RU.createAndThrow();
        }
        c40993JaN.A04.A0G(charSequence);
        setContentDescription(A00());
        requestLayout();
        invalidate();
    }

    public final void A0P(boolean z) {
        View view;
        String str;
        int i = this.A01;
        if (i == 3) {
            view = this.A0K;
            str = "null cannot be cast to non-null type com.facebook.resources.ui.FbCheckBox";
        } else if (i == 4) {
            view = this.A0K;
            str = "null cannot be cast to non-null type com.facebook.resources.ui.FbRadioButton";
        } else {
            if (i != 5) {
                if (i == 6) {
                    view = this.A0K;
                    str = "null cannot be cast to non-null type com.facebook.fig.deprecated.button.FigToggleButton";
                }
                requestLayout();
                invalidate();
            }
            view = this.A0K;
            str = "null cannot be cast to non-null type com.facebook.widget.SwitchCompat";
        }
        C24750yX.A0K(view, str);
        ((CompoundButton) view).setChecked(z);
        requestLayout();
        invalidate();
    }

    @Override // com.facebook.fbui.widget.layout.ImageBlockLayout, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
    }

    @Override // com.facebook.fbui.widget.layout.ImageBlockLayout, p000X.HTS, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        String str;
        C24750yX.A0G(canvas, 0);
        super.dispatchDraw(canvas);
        C40993JaN c40993JaN = this.A07;
        if (c40993JaN == null) {
            str = "titleHelper";
        } else {
            c40993JaN.A04(canvas);
            C40993JaN c40993JaN2 = this.A05;
            if (c40993JaN2 == null) {
                str = "bodyHelper";
            } else {
                c40993JaN2.A04(canvas);
                C40993JaN c40993JaN3 = this.A06;
                if (c40993JaN3 != null) {
                    c40993JaN3.A04(canvas);
                    return;
                }
                str = "metaHelper";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        String str;
        C24750yX.A0G(accessibilityEvent, 0);
        C40993JaN c40993JaN = this.A07;
        if (c40993JaN == null) {
            str = "titleHelper";
        } else {
            c40993JaN.A05(accessibilityEvent);
            C40993JaN c40993JaN2 = this.A05;
            if (c40993JaN2 == null) {
                str = "bodyHelper";
            } else {
                c40993JaN2.A05(accessibilityEvent);
                C40993JaN c40993JaN3 = this.A06;
                if (c40993JaN3 != null) {
                    c40993JaN3.A05(accessibilityEvent);
                    return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
                }
                str = "metaHelper";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.fbui.widget.layout.ImageBlockLayout, p000X.HTS, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        if (this instanceof ContentView) {
            return HTS.A0E();
        }
        C37245Hlf c37245Hlf = new C37245Hlf(-2, -2);
        c37245Hlf.A00 = -1;
        return c37245Hlf;
    }

    @Override // com.facebook.fbui.widget.layout.ImageBlockLayout, p000X.HTS, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateLayoutParams(layoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.fbui.widget.layout.ImageBlockLayout, p000X.HTS, android.view.View
    public void onMeasure(int i, int i2) {
        int iA1P;
        if (this.A0C || this.A0D) {
            C40993JaN c40993JaN = this.A07;
            if (c40993JaN != null) {
                boolean zA06 = c40993JaN.A06();
                C40993JaN c40993JaN2 = this.A05;
                if (c40993JaN2 != null) {
                    boolean zA062 = c40993JaN2.A06();
                    C40993JaN c40993JaN3 = this.A06;
                    if (c40993JaN3 != null) {
                        boolean zA063 = c40993JaN3.A06();
                        if (this.A0C) {
                            if (this.A03 == 3) {
                                A04(2);
                                A03(zA063 ? 1 : 2);
                                iA1P = zA062;
                            } else {
                                A04(1);
                                A03(1);
                                zA063 = false;
                                iA1P = AnonymousClass001.A1P(this.A03, 2);
                            }
                        } else {
                            A04(this.A0A);
                            A03(this.A08);
                            iA1P = zA062;
                        }
                        C40993JaN c40993JaN4 = this.A06;
                        if (c40993JaN4 != null) {
                            c40993JaN4.A02(1);
                            C40993JaN c40993JaN5 = this.A07;
                            if (c40993JaN5 != null) {
                                c40993JaN5.A02 = AbstractC165627oS.A01(zA06 ? 1 : 0);
                                C40993JaN c40993JaN6 = this.A05;
                                if (c40993JaN6 != null) {
                                    c40993JaN6.A02 = AbstractC165627oS.A01(iA1P);
                                    c40993JaN4.A02 = zA063 ? 0 : 8;
                                }
                                C24750yX.A0O("bodyHelper");
                            }
                            C24750yX.A0O("titleHelper");
                        }
                    }
                    C24750yX.A0O("metaHelper");
                } else {
                    C24750yX.A0O("bodyHelper");
                }
            } else {
                C24750yX.A0O("titleHelper");
            }
            throw C0RU.createAndThrow();
        }
        super.onMeasure(i, i2);
    }

    @Override // com.facebook.fbui.widget.layout.ImageBlockLayout, android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
    }

    @Override // com.facebook.fbui.widget.layout.ImageBlockLayout, android.view.ViewGroup
    public void removeViewInLayout(View view) {
    }

    public final void setMaxLines(int i, int i2, int i3) {
        if (this.A0D && this.A0A == i && this.A08 == i2 && this.A09 == i3) {
            return;
        }
        this.A0A = i;
        this.A08 = i2;
        this.A09 = i3;
        this.A0D = true;
        A01();
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FigListItem(Context context) throws Resources.NotFoundException {
        super(context);
        C24750yX.A0G(context, 1);
        A05(null, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FigListItem(Context context, int i) throws Resources.NotFoundException {
        super(context);
        C24750yX.A0G(context, 1);
        A05(null, 0);
        AbstractC93754aD.A13(context);
        A02(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FigListItem(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        A05(attributeSet, R.attr._name_removed__res_0x7f0402a5);
    }
}
