package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
import java.util.List;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0AH;
import p000X.C0DX;
import p000X.C0X5;
import p000X.C37046Hhf;
import p000X.C37162Hjg;
import p000X.K09;

@ViewPager.DecorView
/* loaded from: classes8.dex */
public class PagerTabStrip extends ViewGroup {
    public static final int[] A0S = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.gravity};
    public static final int[] A0T = {R.attr.textAllCaps};
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public TextView A08;
    public TextView A09;
    public TextView A0A;
    public ViewPager A0B;
    public boolean A0C;
    public float A0D;
    public float A0E;
    public int A0F;
    public int A0G;
    public int A0H;
    public int A0I;
    public int A0J;
    public int A0K;
    public int A0L;
    public WeakReference A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public final C37046Hhf A0Q;
    public final Paint A0R;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PagerTabStrip(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.A03 = -1;
        this.A00 = -1.0f;
        this.A0Q = new C37046Hhf(this);
        TextView textView = new TextView(context);
        this.A0A = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.A08 = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.A09 = textView3;
        addView(textView3);
        int[] iArr = A0S;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        C0AH.A07(context, typedArrayObtainStyledAttributes, attributeSet, this, iArr, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            this.A0A.setTextAppearance(resourceId);
            this.A08.setTextAppearance(resourceId);
            this.A09.setTextAppearance(resourceId);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            float f = dimensionPixelSize;
            this.A0A.setTextSize(0, f);
            this.A08.setTextSize(0, f);
            this.A09.setTextSize(0, f);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            int color = typedArrayObtainStyledAttributes.getColor(2, 0);
            this.A0A.setTextColor(color);
            this.A08.setTextColor(color);
            this.A09.setTextColor(color);
        }
        this.A02 = typedArrayObtainStyledAttributes.getInteger(3, 80);
        typedArrayObtainStyledAttributes.recycle();
        int defaultColor = this.A08.getTextColors().getDefaultColor();
        this.A01 = defaultColor;
        int i = ((int) (0.6f * 255.0f)) & 255;
        this.A06 = i;
        int i2 = (i << 24) | (defaultColor & 16777215);
        this.A0A.setTextColor(i2);
        this.A09.setTextColor(i2);
        TextView textView4 = this.A0A;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView4.setEllipsize(truncateAt);
        this.A08.setEllipsize(truncateAt);
        this.A09.setEllipsize(truncateAt);
        if (resourceId != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, A0T);
            boolean z = typedArrayObtainStyledAttributes2.getBoolean(0, false);
            typedArrayObtainStyledAttributes2.recycle();
            if (z) {
                A00(this.A0A);
                A00(this.A08);
                A00(this.A09);
            } else {
                this.A0A.setSingleLine();
                this.A08.setSingleLine();
                this.A09.setSingleLine();
            }
        }
        this.A07 = (int) (AbstractC36438HSt.A05(context) * 16.0f);
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A0R = paintA0U;
        this.A0J = 255;
        this.A0N = false;
        int i3 = this.A01;
        this.A0G = i3;
        paintA0U.setColor(i3);
        float fA05 = AbstractC36438HSt.A05(context);
        this.A0H = (int) ((3.0f * fA05) + 0.5f);
        this.A0I = (int) ((6.0f * fA05) + 0.5f);
        this.A05 = (int) (64.0f * fA05);
        this.A0K = (int) ((16.0f * fA05) + 0.5f);
        this.A0F = (int) ((1.0f * fA05) + 0.5f);
        this.A04 = (int) ((fA05 * 32.0f) + 0.5f);
        this.A0L = AbstractC36437HSs.A08(context);
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        int i4 = this.A07;
        int i5 = this.A05;
        this.A07 = i4 < i5 ? i5 : i4;
        requestLayout();
        setWillNotDraw(false);
        TextView textView5 = this.A0A;
        textView5.setFocusable(true);
        K09.A01(textView5, this, 3);
        TextView textView6 = this.A09;
        textView6.setFocusable(true);
        K09.A01(textView6, this, 4);
        if (getBackground() == null) {
            this.A0N = true;
        }
    }

    public static void A00(TextView textView) {
        Context context = textView.getContext();
        C37162Hjg c37162Hjg = new C37162Hjg();
        c37162Hjg.A00 = AbstractC165617oR.A0A(context).locale;
        textView.setTransformationMethod(c37162Hjg);
    }

    public void A01(int i, float f, boolean z) {
        int iA06;
        int i2;
        int i3;
        int i4;
        if (i == this.A03) {
            if (z || f != this.A00) {
            }
            this.A0J = (int) (AbstractC165607oQ.A01(f, 0.5f) * 2.0f * 255.0f);
            invalidate();
        }
        A02(this.A0B.A0J(), i);
        this.A0C = true;
        TextView textView = this.A0A;
        int measuredWidth = textView.getMeasuredWidth();
        TextView textView2 = this.A08;
        int measuredWidth2 = textView2.getMeasuredWidth();
        TextView textView3 = this.A09;
        int measuredWidth3 = textView3.getMeasuredWidth();
        int i5 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i6 = i5 + paddingRight;
        int i7 = (width - (paddingLeft + i5)) - i6;
        float f2 = 0.5f + f;
        if (f2 > 1.0f) {
            f2 -= 1.0f;
        }
        int i8 = ((width - i6) - ((int) (i7 * f2))) - i5;
        int i9 = measuredWidth2 + i8;
        int baseline = textView.getBaseline();
        int baseline2 = textView2.getBaseline();
        int baseline3 = textView3.getBaseline();
        int iMax = Math.max(Math.max(baseline, baseline2), baseline3);
        int i10 = iMax - baseline;
        int i11 = iMax - baseline2;
        int i12 = iMax - baseline3;
        int iMax2 = Math.max(Math.max(AbstractC36435HSq.A0O(textView, i10), AbstractC36435HSq.A0O(textView2, i11)), AbstractC36435HSq.A0O(textView3, i12));
        int i13 = this.A02 & 112;
        if (i13 == 16) {
            iA06 = AbstractC36437HSs.A06(height, paddingTop, paddingBottom, iMax2);
        } else {
            if (i13 != 80) {
                i2 = i10 + paddingTop;
                i3 = i11 + paddingTop;
                i4 = paddingTop + i12;
                textView2.layout(i8, i3, i9, AbstractC36435HSq.A0O(textView2, i3));
                int i14 = this.A07;
                int iMin = Math.min(paddingLeft, (i8 - i14) - measuredWidth);
                textView.layout(iMin, i2, measuredWidth + iMin, AbstractC36435HSq.A0O(textView, i2));
                int iA0E = AbstractC36435HSq.A0E(i9, i14, (width - paddingRight) - measuredWidth3);
                textView3.layout(iA0E, i4, iA0E + measuredWidth3, AbstractC36435HSq.A0O(textView3, i4));
                this.A00 = f;
                this.A0C = false;
                this.A0J = (int) (AbstractC165607oQ.A01(f, 0.5f) * 2.0f * 255.0f);
                invalidate();
            }
            iA06 = (height - paddingBottom) - iMax2;
        }
        i2 = i10 + iA06;
        i3 = i11 + iA06;
        i4 = iA06 + i12;
        textView2.layout(i8, i3, i9, AbstractC36435HSq.A0O(textView2, i3));
        int i142 = this.A07;
        int iMin2 = Math.min(paddingLeft, (i8 - i142) - measuredWidth);
        textView.layout(iMin2, i2, measuredWidth + iMin2, AbstractC36435HSq.A0O(textView, i2));
        int iA0E2 = AbstractC36435HSq.A0E(i9, i142, (width - paddingRight) - measuredWidth3);
        textView3.layout(iA0E2, i4, iA0E2 + measuredWidth3, AbstractC36435HSq.A0O(textView3, i4));
        this.A00 = f;
        this.A0C = false;
        this.A0J = (int) (AbstractC165607oQ.A01(f, 0.5f) * 2.0f * 255.0f);
        invalidate();
    }

    public void A02(C0X5 c0x5, int i) {
        int iA0D = c0x5 != null ? c0x5.A0D() : 0;
        this.A0P = true;
        CharSequence charSequenceA0C = null;
        CharSequence charSequenceA0C2 = (i < 1 || c0x5 == null) ? null : c0x5.A0C(i - 1);
        TextView textView = this.A0A;
        textView.setText(charSequenceA0C2);
        TextView textView2 = this.A08;
        textView2.setText((c0x5 == null || i >= iA0D) ? null : c0x5.A0C(i));
        int i2 = i + 1;
        if (i2 < iA0D && c0x5 != null) {
            charSequenceA0C = c0x5.A0C(i2);
        }
        TextView textView3 = this.A09;
        textView3.setText(charSequenceA0C);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (AbstractC36438HSt.A0J(this, getWidth()) * 0.8f)), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, AbstractC36439HSu.A05(this)), Integer.MIN_VALUE);
        textView.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        textView2.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        textView3.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.A03 = i;
        if (!this.A0C) {
            A01(i, this.A00, false);
        }
        this.A0P = false;
    }

    public void A03(C0X5 c0x5, C0X5 c0x52) {
        if (c0x5 != null) {
            c0x5.A08(this.A0Q);
            this.A0M = null;
        }
        if (c0x52 != null) {
            c0x52.A07(this.A0Q);
            this.A0M = AbstractC93734aB.A1C(c0x52);
        }
        ViewPager viewPager = this.A0B;
        if (viewPager != null) {
            this.A03 = -1;
            this.A00 = -1.0f;
            A02(c0x52, viewPager.A0I());
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-2103555046);
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (!(parent instanceof ViewPager)) {
            IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("PagerTitleStrip must be a direct child of a ViewPager.");
            C0DX.A0C(1514050709, iA06);
            throw illegalStateExceptionA0P;
        }
        ViewPager viewPager = (ViewPager) parent;
        C0X5 c0x5A0J = viewPager.A0J();
        C37046Hhf c37046Hhf = this.A0Q;
        viewPager.A0B = c37046Hhf;
        List listA0t = viewPager.A0D;
        if (listA0t == null) {
            listA0t = AnonymousClass001.A0t();
            viewPager.A0D = listA0t;
        }
        listA0t.add(c37046Hhf);
        this.A0B = viewPager;
        WeakReference weakReference = this.A0M;
        A03(weakReference != null ? (C0X5) weakReference.get() : null, c0x5A0J);
        C0DX.A0C(-1268460731, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-265727333);
        super.onDetachedFromWindow();
        ViewPager viewPager = this.A0B;
        if (viewPager != null) {
            A03(viewPager.A0J(), null);
            ViewPager viewPager2 = this.A0B;
            viewPager2.A0B = null;
            C37046Hhf c37046Hhf = this.A0Q;
            List list = viewPager2.A0D;
            if (list != null) {
                list.remove(c37046Hhf);
            }
            this.A0B = null;
        }
        C0DX.A0C(-1986891238, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        TextView textView = this.A08;
        int left = textView.getLeft();
        int right = textView.getRight() + this.A0K;
        int i = height - this.A0H;
        Paint paint = this.A0R;
        int i2 = this.A0J << 24;
        int i3 = this.A0G & 16777215;
        paint.setColor(i2 | i3);
        float f = height;
        canvas.drawRect(left - r0, i, right, f, paint);
        if (this.A0N) {
            paint.setColor(i3 | (-16777216));
            canvas.drawRect(getPaddingLeft(), height - this.A0F, AbstractC36438HSt.A0G(this), f, paint);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.A0B != null) {
            float f = this.A00;
            if (f < 0.0f) {
                f = 0.0f;
            }
            A01(this.A03, f, true);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int iA0E;
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw AnonymousClass001.A0P("Must measure with an exact width");
        }
        int iA0H = AbstractC36438HSt.A0H(this);
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, iA0H, -2);
        int size = View.MeasureSpec.getSize(i);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i, (int) (size * 0.2f), -2);
        this.A0A.measure(childMeasureSpec2, childMeasureSpec);
        TextView textView = this.A08;
        textView.measure(childMeasureSpec2, childMeasureSpec);
        this.A09.measure(childMeasureSpec2, childMeasureSpec);
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            iA0E = View.MeasureSpec.getSize(i2);
        } else {
            int measuredHeight = textView.getMeasuredHeight();
            Drawable background = getBackground();
            iA0E = AbstractC36435HSq.A0E(measuredHeight, iA0H, Math.max(background != null ? background.getIntrinsicHeight() : 0, this.A04));
        }
        setMeasuredDimension(size, View.resolveSizeAndState(iA0E, i2, textView.getMeasuredState() << 16));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewPager viewPager;
        int iA0I;
        int iA05 = C0DX.A05(1919551410);
        int action = motionEvent.getAction();
        if (action != 0 && this.A0O) {
            C0DX.A0B(-1800733076, iA05);
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (action == 0) {
            this.A0D = x;
            this.A0E = y;
            this.A0O = false;
        } else if (action == 1) {
            int left = this.A08.getLeft();
            int i = this.A0K;
            if (x < left - i) {
                viewPager = this.A0B;
                iA0I = viewPager.A0I() - 1;
            } else if (x > r2.getRight() + i) {
                viewPager = this.A0B;
                iA0I = viewPager.A0I() + 1;
            }
            viewPager.A0M(iA0I);
        } else if (action == 2) {
            float fA01 = AbstractC165607oQ.A01(x, this.A0D);
            float f = this.A0L;
            if (fA01 > f || AbstractC165607oQ.A01(y, this.A0E) > f) {
                this.A0O = true;
            }
        }
        C0DX.A0B(-112203024, iA05);
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.A0P) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        this.A0N = AnonymousClass001.A1O(i & (-16777216));
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        this.A0N = AnonymousClass001.A1T(drawable);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        this.A0N = AnonymousClass001.A1O(i);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        int i5 = this.A0I;
        if (i4 < i5) {
            i4 = i5;
        }
        super.setPadding(i, i2, i3, i4);
    }

    public void setTextColor(int i) {
        this.A01 = i;
        this.A08.setTextColor(i);
        int i2 = (this.A06 << 24) | (this.A01 & 16777215);
        this.A0A.setTextColor(i2);
        this.A09.setTextColor(i2);
    }

    public PagerTabStrip(Context context) {
        this(context, null);
    }
}
