package com.facebook.fig.deprecated.sectionheader;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.TextView;
import com.facebook.fbui.widget.layout.ImageBlockLayout;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$style.C01942;
import com.facebook.resources.p103ui.FbTextView;
import kotlin.Deprecated;
import p000X.AbstractC165627oS;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC41011Jai;
import p000X.AbstractC43441vY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C37245Hlf;
import p000X.C40993JaN;
import p000X.C41601rw;
import p000X.C41611rx;
import p000X.C43911wQ;
import p000X.C5EU;
import p000X.EnumC41571rt;

@Deprecated(message = "Use [FDSUnitHeader] instead.")
/* loaded from: classes8.dex */
public final class FigSectionHeader extends ImageBlockLayout {
    public int A00;
    public C5EU A01;
    public C40993JaN A02;
    public boolean A03;
    public int A04;
    public Paint A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FigSectionHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A00(attributeSet, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00(AttributeSet attributeSet, int i) {
        C40993JaN c40993JaN;
        int resourceId;
        C40993JaN c40993JaN2;
        C40993JaN c40993JaN3;
        this.A01 = (C5EU) AbstractC272018e.A05(67704);
        Context contextA0B = AbstractC93734aB.A0B(this);
        this.A02 = new C40993JaN();
        FbTextView fbTextView = new FbTextView(contextA0B);
        C37245Hlf c37245Hlf = new C37245Hlf(-2, -2);
        c37245Hlf.A00 = -1;
        c37245Hlf.A02 = true;
        c37245Hlf.A00 = 17;
        fbTextView.setTextAppearance(contextA0B, C01942._name_removed__res_0x7f1f047b);
        super.addView(fbTextView, 0, c37245Hlf);
        this.A00 = AbstractC36436HSr.A0A(contextA0B.getResources());
        int iA03 = AbstractC165627oS.A03(contextA0B);
        super.A0F(this.A00);
        A0G(iA03, iA03);
        int i2 = this.A00;
        if (super.A00 != i2) {
            super.A00 = i2;
            requestLayout();
        }
        C40993JaN c40993JaN4 = this.A02;
        String str = "titleHelper";
        if (c40993JaN4 != null) {
            c40993JaN4.A02(1);
            AbstractC41011Jai.A00(contextA0B, c40993JaN4.A04, C01942._name_removed__res_0x7f1f047c);
            try {
                c40993JaN3 = this.A02;
            } catch (RuntimeException unused) {
            }
            if (c40993JaN3 == null) {
                C24750yX.A0O("titleHelper");
                throw C0RU.createAndThrow();
            }
            c40993JaN3.A04.A0D(C43911wQ.A00(contextA0B, null, C0RG.A00, C0RG.A0C));
            if (attributeSet == null) {
                c40993JaN = this.A02;
                if (c40993JaN != null) {
                    setContentDescription(c40993JaN.A04.A06.A0I);
                    C5EU c5eu = this.A01;
                    if (c5eu != null) {
                        fbTextView.setTransformationMethod(c5eu);
                        C41611rx c41611rx = C41601rw.A02;
                        setBackgroundColor(c41611rx.A00(contextA0B));
                        this.A04 = contextA0B.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190095);
                        Paint paintA0U = AbstractC36435HSq.A0U();
                        this.A05 = paintA0U;
                        AbstractC36435HSq.A1R(paintA0U);
                        Paint paint = this.A05;
                        if (paint != null) {
                            paint.setColor(c41611rx.A03(contextA0B, EnumC41571rt.A0f));
                            int iA02 = AbstractC165627oS.A02(contextA0B);
                            int i3 = this.A00;
                            super.setPadding(i3, iA02, i3, iA02);
                            return;
                        }
                        str = "sutroLinePaint";
                    } else {
                        str = "allCapsTransformationMethod";
                    }
                }
            } else {
                TypedArray typedArrayA0I = AbstractC36436HSr.A0I(contextA0B, attributeSet, AbstractC43441vY.A1N, i, 0);
                int resourceId2 = typedArrayA0I.getResourceId(2, 0);
                CharSequence text = resourceId2 > 0 ? contextA0B.getText(resourceId2) : typedArrayA0I.getText(2);
                if (text == null) {
                    resourceId = typedArrayA0I.getResourceId(0, 0);
                    if (resourceId <= 0) {
                        View view = this.A0K;
                        if (view != null) {
                            ((TextView) view).setText(resourceId);
                        }
                    } else {
                        CharSequence text2 = typedArrayA0I.getText(0);
                        View view2 = this.A0K;
                        if (view2 != null) {
                            ((TextView) view2).setText(text2);
                        }
                    }
                    c40993JaN2 = this.A02;
                    if (c40993JaN2 != null) {
                        if (!c40993JaN2.A06()) {
                            AbstractC93754aD.A17(this.A0K);
                        }
                        boolean z = typedArrayA0I.getBoolean(1, false);
                        if (this.A03 != z) {
                            this.A03 = z;
                            invalidate();
                        }
                        typedArrayA0I.recycle();
                        c40993JaN = this.A02;
                        if (c40993JaN != null) {
                        }
                    }
                } else {
                    C40993JaN c40993JaN5 = this.A02;
                    if (c40993JaN5 != null) {
                        C5EU c5eu2 = this.A01;
                        if (c5eu2 != null) {
                            c40993JaN5.A04.A0G(c5eu2.getTransformation(text, null));
                            C40993JaN c40993JaN6 = this.A02;
                            if (c40993JaN6 != null) {
                                setContentDescription(c40993JaN6.A04.A06.A0I);
                                requestLayout();
                                invalidate();
                                resourceId = typedArrayA0I.getResourceId(0, 0);
                                if (resourceId <= 0) {
                                }
                                c40993JaN2 = this.A02;
                                if (c40993JaN2 != null) {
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

    @Override // com.facebook.fbui.widget.layout.ImageBlockLayout, p000X.HTS, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.dispatchDraw(canvas);
        C40993JaN c40993JaN = this.A02;
        if (c40993JaN == null) {
            C24750yX.A0O("titleHelper");
            throw C0RU.createAndThrow();
        }
        c40993JaN.A04(canvas);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C24750yX.A0G(accessibilityEvent, 0);
        C40993JaN c40993JaN = this.A02;
        if (c40993JaN == null) {
            C24750yX.A0O("titleHelper");
            throw C0RU.createAndThrow();
        }
        c40993JaN.A05(accessibilityEvent);
        return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        if (this.A03) {
            int height = canvas.getHeight() - this.A04;
            float f = height;
            float width = canvas.getWidth();
            float f2 = height + this.A04;
            Paint paint = this.A05;
            if (paint == null) {
                C24750yX.A0O("sutroLinePaint");
                throw C0RU.createAndThrow();
            }
            canvas.drawRect(0.0f, f, width, f2, paint);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FigSectionHeader(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        A00(null, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FigSectionHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        A00(attributeSet, 0);
    }
}
