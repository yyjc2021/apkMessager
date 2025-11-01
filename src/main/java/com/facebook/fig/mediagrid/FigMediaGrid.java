package com.facebook.fig.mediagrid;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.orca.R$style.C01942;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import kotlin.Deprecated;
import p000X.AbstractC165627oS;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC43441vY;
import p000X.AnonymousClass001;
import p000X.C0AH;
import p000X.C0CO;
import p000X.C0DX;
import p000X.C0RD;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C37211HkT;
import p000X.C37417HqI;
import p000X.C40210J4y;
import p000X.C40819JTu;
import p000X.HWN;
import p000X.HWR;
import p000X.HWS;
import p000X.HWU;
import p000X.JW0;
import redex.C$StoreFenceHelper;

@Deprecated(message = "")
/* loaded from: classes8.dex */
public class FigMediaGrid extends View {
    public int A00;
    public int A01;
    public Drawable A02;
    public HWR A03;
    public JW0 A04;
    public C40210J4y A05;
    public C37417HqI A06;
    public C40819JTu A07;
    public ImmutableList A08;
    public boolean A09;
    public C0RD A0A;
    public final Paint A0B;
    public final Paint A0C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FigMediaGrid(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        C18P.A1I(context, attributeSet);
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A0C = paintA0U;
        AbstractC36435HSq.A1Q(paintA0U);
        this.A04 = new JW0();
        this.A03 = new HWR(getResources());
        this.A0B = AbstractC36435HSq.A0U();
        A00(context, attributeSet);
    }

    private final void A00(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        Paint paint = this.A0B;
        AbstractC36435HSq.A1Q(paint);
        this.A0A = new C0RD(context, new C37211HkT(this));
        C40819JTu c40819JTu = new C40819JTu();
        c40819JTu.A01 = C18N.A0F(context);
        c40819JTu.A06.A0E(Layout.Alignment.ALIGN_CENTER);
        c40819JTu.A04 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A07 = c40819JTu;
        int[] iArr = AbstractC43441vY.A1M;
        C24750yX.A0D(iArr);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(C01942._name_removed__res_0x7f1f01a1, iArr);
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        TypedArray typedArrayA0H = AbstractC36436HSr.A0H(context2, attributeSet, iArr);
        paint.setColor(typedArrayA0H.getColor(0, typedArrayObtainStyledAttributes.getColor(0, 0)));
        paint.setStrokeWidth(typedArrayA0H.getDimension(1, typedArrayObtainStyledAttributes.getDimension(1, 0.0f)));
        int color = typedArrayA0H.getColor(4, typedArrayObtainStyledAttributes.getColor(4, 0));
        C40819JTu c40819JTu2 = this.A07;
        if (c40819JTu2 != null) {
            if (c40819JTu2.A02 == null) {
                Paint paintA0U = AbstractC36435HSq.A0U();
                c40819JTu2.A02 = paintA0U;
                AbstractC36435HSq.A1R(paintA0U);
            }
            Paint paint2 = c40819JTu2.A02;
            C24750yX.A0F(paint2);
            paint2.setColor(color);
            int color2 = typedArrayA0H.getColor(5, typedArrayObtainStyledAttributes.getColor(5, 0));
            C40819JTu c40819JTu3 = this.A07;
            if (c40819JTu3 != null) {
                c40819JTu3.A06.A09(color2);
                c40819JTu3.A04 = true;
                int dimensionPixelSize = typedArrayA0H.getDimensionPixelSize(6, typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0));
                C40819JTu c40819JTu4 = this.A07;
                if (c40819JTu4 != null) {
                    c40819JTu4.A06.A0A(dimensionPixelSize);
                    c40819JTu4.A04 = true;
                    Drawable drawable = typedArrayA0H.getDrawable(7);
                    if (drawable == null) {
                        drawable = typedArrayObtainStyledAttributes.getDrawable(7);
                    }
                    C24750yX.A0F(drawable);
                    C24750yX.A0G(drawable, 0);
                    this.A02 = drawable;
                    this.A00 = typedArrayA0H.getDimensionPixelSize(2, typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0));
                    this.A01 = typedArrayA0H.getDimensionPixelSize(3, typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0));
                    typedArrayObtainStyledAttributes.recycle();
                    typedArrayA0H.recycle();
                    C37417HqI c37417HqI = new C37417HqI(this);
                    c37417HqI.A01 = this;
                    c37417HqI.A00 = AbstractC36435HSq.A0Y();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A06 = c37417HqI;
                    C0AH.A0B(this, c37417HqI);
                    return;
                }
            }
        }
        C24750yX.A0O("overflowText");
        throw C0RU.createAndThrow();
    }

    public final HWU A01(int i) {
        if (i >= 0) {
            JW0 jw0 = this.A04;
            if (jw0 == null) {
                C24750yX.A0O("draweeHolder");
                throw C0RU.createAndThrow();
            }
            ArrayList arrayList = jw0.A00;
            if (i < arrayList.size()) {
                HWS hws = ((HWN) arrayList.get(i)).A00;
                C0CO.A02(hws);
                HWU hwu = hws.A05;
                C24750yX.A0C(hwu);
                return hwu;
            }
        }
        throw C18N.A0k();
    }

    public String A02(int i) {
        ImmutableList immutableList = this.A08;
        int size = immutableList != null ? immutableList.size() : 0;
        int i2 = i + 1;
        C40819JTu c40819JTu = this.A07;
        if (c40819JTu == null) {
            C24750yX.A0O("overflowText");
            throw C0RU.createAndThrow();
        }
        int i3 = c40819JTu.A00;
        boolean z = false;
        if (i3 > 0) {
            z = true;
            if (i2 == size) {
                return getResources().getString(2132028987, AnonymousClass001.A1Z(i3));
            }
        }
        ImmutableList immutableList2 = this.A08;
        C24750yX.A0F(immutableList2);
        C24750yX.A0C(immutableList2.get(i));
        if (z) {
            size--;
        }
        String string = getResources().getString(2132024499, AnonymousClass001.A1a(Integer.valueOf(i2), size));
        C24750yX.A0F(string);
        return string;
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        C37417HqI c37417HqI = this.A06;
        if (c37417HqI == null || !c37417HqI.A0o(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1448712706);
        super.onAttachedToWindow();
        JW0 jw0 = this.A04;
        if (jw0 == null) {
            C24750yX.A0O("draweeHolder");
            throw C0RU.createAndThrow();
        }
        jw0.A00();
        C0DX.A0C(-1458245917, iA06);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-286129854);
        super.onDetachedFromWindow();
        JW0 jw0 = this.A04;
        if (jw0 == null) {
            C24750yX.A0O("draweeHolder");
            throw C0RU.createAndThrow();
        }
        if (jw0.A01) {
            int i = 0;
            jw0.A01 = false;
            while (true) {
                ArrayList arrayList = jw0.A00;
                if (i >= arrayList.size()) {
                    break;
                }
                ((HWN) arrayList.get(i)).A03();
                i++;
            }
        }
        C0DX.A0C(1552775283, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        String str;
        HWU hwu;
        C24750yX.A0G(canvas, 0);
        JW0 jw0 = this.A04;
        if (jw0 == null) {
            str = "draweeHolder";
        } else {
            int i = 0;
            while (true) {
                ArrayList arrayList = jw0.A00;
                if (i >= arrayList.size()) {
                    break;
                }
                HWS hws = ((HWN) arrayList.get(i)).A00;
                if (hws != null && (hwu = hws.A05) != null) {
                    hwu.draw(canvas);
                }
                i++;
            }
            C40819JTu c40819JTu = this.A07;
            if (c40819JTu != null) {
                if (c40819JTu.A00 > 0) {
                    Paint paint = c40819JTu.A02;
                    if (paint != null) {
                        canvas.drawRect(c40819JTu.A05, paint);
                    }
                    if (c40819JTu.A04) {
                        c40819JTu.A04 = false;
                        c40819JTu.A03 = c40819JTu.A06.A00();
                    }
                    int iA0B = AbstractC36438HSt.A0B(c40819JTu.A03) >> 1;
                    Rect rect = c40819JTu.A05;
                    float f = rect.left;
                    float fCenterY = rect.centerY() - iA0B;
                    canvas.translate(f, fCenterY);
                    Layout layout = c40819JTu.A03;
                    C24750yX.A0F(layout);
                    layout.draw(canvas);
                    canvas.translate(-f, -fCenterY);
                }
                ImmutableList immutableList = this.A08;
                if (immutableList != null) {
                    int size = immutableList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        Rect rectA0J = AbstractC36436HSr.A0J(A01(i2));
                        Paint paint2 = this.A0B;
                        int strokeWidth = (int) (paint2.getStrokeWidth() / 2.0f);
                        canvas.drawRect(rectA0J.left + strokeWidth, rectA0J.top + strokeWidth, rectA0J.right - strokeWidth, rectA0J.bottom - strokeWidth, paint2);
                    }
                    return;
                }
                return;
            }
            str = "overflowText";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        JW0 jw0 = this.A04;
        if (jw0 == null) {
            C24750yX.A0O("draweeHolder");
            throw C0RU.createAndThrow();
        }
        jw0.A00();
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C40210J4y c40210J4y;
        if ((z || this.A09) && (c40210J4y = this.A05) != null) {
            this.A09 = false;
            int length = c40210J4y.A03.length >> 2;
            float f = ((i3 - i) + this.A00) / c40210J4y.A01;
            float f2 = ((i4 - i2) + this.A01) / c40210J4y.A02;
            for (int i5 = 0; i5 < length; i5++) {
                C24750yX.A0F(this.A05);
                int i6 = i5 << 2;
                float f3 = r0.A03[i6] * f;
                C24750yX.A0F(this.A05);
                float f4 = r0.A03[i6 + 1] * f2;
                C24750yX.A0F(this.A05);
                float f5 = (r0.A03[i6 + 2] * f) - this.A00;
                C24750yX.A0F(this.A05);
                A01(i5).setBounds((int) (f3 + 0.5f), (int) (f4 + 0.5f), (int) (f3 + f5 + 0.5f), (int) (f4 + ((r0.A03[i6 + 3] * f2) - this.A01) + 0.5f));
            }
            C40819JTu c40819JTu = this.A07;
            if (c40819JTu == null) {
                C24750yX.A0O("overflowText");
                throw C0RU.createAndThrow();
            }
            Rect bounds = A01((this.A08 != null ? r0.size() : 0) - 1).getBounds();
            C24750yX.A0G(bounds, 0);
            int i7 = bounds.left;
            int i8 = bounds.top;
            int i9 = bounds.right;
            int i10 = bounds.bottom;
            Rect rect = c40819JTu.A05;
            if (rect.top == i8 && rect.bottom == i10 && rect.left == i7 && rect.right == i9) {
                return;
            }
            int iWidth = rect.width();
            rect.set(i7, i8, i9, i10);
            int i11 = i9 - i7;
            if (i11 != iWidth) {
                c40819JTu.A06.A0B(i11, i11 <= 0 ? 0 : 1);
                c40819JTu.A04 = true;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == 0) {
            size = AbstractC36437HSs.A0X(this).widthPixels;
        }
        if (mode2 != 1073741824) {
            C40210J4y c40210J4y = this.A05;
            if (c40210J4y == null) {
                size2 = size;
            } else {
                int i3 = c40210J4y.A02;
                float f = i3;
                int i4 = c40210J4y.A00;
                if (i4 <= 0) {
                    i4 = i3;
                }
                size2 = (int) ((f / i4) * size);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        JW0 jw0 = this.A04;
        if (jw0 == null) {
            C24750yX.A0O("draweeHolder");
            throw C0RU.createAndThrow();
        }
        if (!jw0.A01) {
            return;
        }
        int i = 0;
        jw0.A01 = false;
        while (true) {
            ArrayList arrayList = jw0.A00;
            if (i >= arrayList.size()) {
                return;
            }
            ((HWN) arrayList.get(i)).A03();
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        String str;
        int iA09 = AbstractC165627oS.A09(motionEvent, 988669970);
        C0RD c0rd = this.A0A;
        if (c0rd == null) {
            str = "gestureDetector";
        } else {
            boolean zOnTouchEvent = c0rd.A00.onTouchEvent(motionEvent);
            int iA05 = C0DX.A05(-1550396784);
            JW0 jw0 = this.A04;
            if (jw0 != null) {
                int i = 0;
                while (true) {
                    ArrayList arrayList = jw0.A00;
                    if (i >= arrayList.size()) {
                        z = false;
                        if (super.onTouchEvent(motionEvent)) {
                            break;
                        }
                    } else {
                        if (((HWN) arrayList.get(i)).A07(motionEvent)) {
                            break;
                        }
                        i++;
                    }
                }
                z = true;
                C0DX.A0B(-984400913, iA05);
                if (!z) {
                    z2 = zOnTouchEvent;
                }
                C0DX.A0B(-1447762561, iA09);
                return z2;
            }
            str = "draweeHolder";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        if (!super.verifyDrawable(drawable)) {
            JW0 jw0 = this.A04;
            if (jw0 == null) {
                C24750yX.A0O("draweeHolder");
                throw C0RU.createAndThrow();
            }
            int i = 0;
            while (true) {
                ArrayList arrayList = jw0.A00;
                if (i >= arrayList.size()) {
                    return false;
                }
                HWS hws = ((HWN) arrayList.get(i)).A00;
                if (hws != null && drawable == hws.A05) {
                    break;
                }
                i++;
            }
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FigMediaGrid(Context context) throws Resources.NotFoundException {
        super(context);
        C24750yX.A0G(context, 1);
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A0C = paintA0U;
        AbstractC36435HSq.A1Q(paintA0U);
        this.A04 = new JW0();
        this.A03 = new HWR(getResources());
        this.A0B = AbstractC36435HSq.A0U();
        A00(context, null);
    }
}
