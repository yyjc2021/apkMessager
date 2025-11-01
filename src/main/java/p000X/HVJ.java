package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.messaging.common.p034ui.widgets.text.RowReceiptTextView;
import com.facebook.widget.text.SimpleVariableTextLayoutView;
import com.google.common.base.Preconditions;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class HVJ extends View {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public Typeface A07;
    public Layout.Alignment A08;
    public Layout A09;
    public Integer A0A;
    public Object A0B;
    public List A0C;
    public ColorStateList A0D;
    public final ViewTreeObserver.OnPreDrawListener A0E;
    public final C17340kF A0F;

    public HVJ(Context context, AttributeSet attributeSet, int i) {
        Layout.Alignment alignment;
        Integer num;
        super(context, attributeSet, i);
        this.A0F = new C17340kF(3);
        this.A07 = Typeface.SANS_SERIF;
        this.A06 = 1;
        this.A04 = 0;
        this.A0E = new ViewTreeObserver.OnPreDrawListener() { // from class: X.8Iv
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                int iFloor;
                int iCeil;
                boolean z;
                HVJ hvj = this.A00;
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(hvj.getContext(), 65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                if (hvj.A04 != 1) {
                    return true;
                }
                HVJ.A03(hvj);
                HVJ.A02(hvj);
                Layout.Alignment paragraphAlignment = hvj.A09.getParagraphAlignment(0);
                int paragraphDirection = hvj.A09.getParagraphDirection(0);
                int width = hvj.getWidth() - (hvj.getPaddingLeft() + hvj.getPaddingRight());
                if (paragraphAlignment == Layout.Alignment.ALIGN_CENTER) {
                    iFloor = (int) Math.floor(hvj.A09.getLineLeft(0));
                    iCeil = (int) Math.ceil(hvj.A09.getLineRight(0));
                    if (iCeil - iFloor < width) {
                        iCeil = (iCeil + iFloor) / 2;
                        width /= 2;
                    } else if (hvj.A0A != C0RG.A00 ? paragraphDirection >= 0 : paragraphDirection < 0) {
                    }
                    iFloor = iCeil - width;
                } else if (paragraphAlignment != Layout.Alignment.ALIGN_NORMAL ? paragraphDirection >= 0 : paragraphDirection < 0) {
                    iCeil = (int) Math.ceil(hvj.A09.getLineRight(0));
                    iFloor = iCeil - width;
                } else {
                    iFloor = (int) Math.floor(hvj.A09.getLineLeft(0));
                }
                if (iFloor != hvj.getScrollX()) {
                    hvj.scrollTo(iFloor, hvj.getScrollY());
                    z = true;
                } else {
                    z = false;
                }
                hvj.A04 = 2;
                return !z;
            }
        };
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC43441vY.A2b);
        ColorStateList colorStateListA00 = AbstractC125445vO.A00(context, typedArrayObtainStyledAttributes, 6);
        this.A0D = colorStateListA00;
        if (colorStateListA00 == null) {
            colorStateListA00 = ColorStateList.valueOf(Color.rgb(0, 0, 0));
            this.A0D = colorStateListA00;
        }
        setTextColor(colorStateListA00);
        this.A03 = typedArrayObtainStyledAttributes.getInteger(5, 14);
        this.A02 = typedArrayObtainStyledAttributes.getInteger(4, 18);
        int integer = typedArrayObtainStyledAttributes.getInteger(0, 2);
        if (integer == 0) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (integer == 1) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else {
            if (integer != 2) {
                throw AbstractC10760Rg.A03("Invalid alignment: ", integer);
            }
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        this.A08 = alignment;
        int integer2 = typedArrayObtainStyledAttributes.getInteger(1, 0);
        if (integer2 == 0) {
            num = C0RG.A00;
        } else {
            if (integer2 != 1) {
                throw AbstractC10760Rg.A03("Invalid alignment: ", integer2);
            }
            num = C0RG.A01;
        }
        this.A0A = num;
        this.A01 = typedArrayObtainStyledAttributes.getInteger(3, 2);
        int integer3 = typedArrayObtainStyledAttributes.getInteger(7, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(8, -1);
        AbstractC93744aC.A17(context);
        A08(i2 != 1 ? i2 != 2 ? i2 != 3 ? null : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF, integer3);
        Typeface typeface = this.A07;
        int i3 = typedArrayObtainStyledAttributes.getInt(2, -1);
        Typeface typefaceA00 = C43911wQ.A00(context, typeface, i3 == -1 ? C0RG.A01 : AbstractC84683wh.A00[i3], C0RG.A0Y);
        if (typeface != typefaceA00) {
            A08(typefaceA00, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (this.A02 < this.A03) {
            throw AnonymousClass001.A0L("Invalid text sizes");
        }
    }

    private void A01() {
        if (this.A0C != null) {
            int textColor = getTextColor();
            for (Paint paint : this.A0C) {
                if (textColor != paint.getColor()) {
                    paint.setColor(textColor);
                    invalidate();
                }
            }
        }
    }

    public static void A02(HVJ hvj) {
        if (hvj.A09 == null) {
            int iA0J = AbstractC36438HSt.A0J(hvj, hvj.getWidth());
            hvj.A09 = hvj.A05().AHL(hvj.A08, hvj.A0B, hvj.A0C, iA0J, hvj.A01, hvj.getHeight());
        }
    }

    public static void A03(HVJ hvj) {
        if (hvj.A0C == null) {
            hvj.A0C = AnonymousClass001.A0t();
            int i = hvj.A02;
            while (i >= hvj.A03) {
                List list = hvj.A0C;
                TextPaint textPaint = new TextPaint(1);
                Resources resources = hvj.getResources();
                textPaint.density = resources.getDisplayMetrics().density;
                textPaint.setTextSize(i == -1 ? -1.0f : TypedValue.applyDimension(2, i, resources.getDisplayMetrics()));
                textPaint.setColor(hvj.getTextColor());
                float f = hvj.A00;
                if (f != 0.0f) {
                    textPaint.setShadowLayer(f, 0.0f, 0.0f, hvj.A05);
                }
                AbstractC36493HVm.A00(hvj.A07, textPaint, hvj.A06);
                list.add(textPaint);
                i--;
            }
        }
    }

    public static void A04(HVJ hvj) {
        hvj.A0C = null;
        hvj.A09 = null;
        C17340kF.A00(hvj.A0F, -1);
        hvj.requestLayout();
        hvj.invalidate();
        ViewTreeObserver viewTreeObserver = hvj.getViewTreeObserver();
        if (viewTreeObserver != null) {
            int i = hvj.A04;
            if (i == 0) {
                viewTreeObserver.addOnPreDrawListener(hvj.A0E);
            } else if (i != 2) {
                return;
            }
            hvj.A04 = 1;
        }
    }

    public InterfaceC44353KvG A05() {
        if (!(this instanceof RowReceiptTextView)) {
            return ((SimpleVariableTextLayoutView) this).A00;
        }
        C42689KHh c42689KHh = ((RowReceiptTextView) this).A00;
        Preconditions.checkNotNull(c42689KHh);
        return c42689KHh;
    }

    public CharSequence A06(Object obj) {
        return (CharSequence) obj;
    }

    public void A07(int i, int i2) {
        if (i2 < i) {
            throw AnonymousClass001.A0L("Invalid text sizes");
        }
        this.A03 = i;
        this.A02 = i2;
        AbstractC36439HSu.A1A(this);
        A04(this);
        invalidate();
    }

    public void A08(Typeface typeface, int i) {
        Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i) : Typeface.create(typeface, i);
        C24750yX.A0C(typefaceDefaultFromStyle);
        this.A07 = typefaceDefaultFromStyle;
        this.A06 = i;
        A04(this);
        invalidate();
    }

    public void A09(Object obj) {
        this.A0B = obj;
        setContentDescription(obj != null ? A06(obj) : null);
        AbstractC36439HSu.A1A(this);
        A04(this);
        invalidate();
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.A0D != null) {
            A01();
        }
    }

    @Override // android.view.View
    public int getBaseline() {
        return this.A09 == null ? super.getBaseline() : getPaddingTop() + this.A09.getLineBaseline(0);
    }

    @Override // android.view.View
    public int getBottomPaddingOffset() {
        return (int) Math.max(0.0f, this.A00 + 0.0f);
    }

    @Override // android.view.View
    public CharSequence getContentDescription() {
        Layout layout = this.A09;
        return (layout == null || layout.getText() == null || this.A09.getText().length() <= 0) ? super.getContentDescription() : this.A09.getText();
    }

    @Override // android.view.View
    public int getLeftPaddingOffset() {
        return (int) Math.min(0.0f, 0.0f - this.A00);
    }

    public int getMaxLines() {
        return this.A01;
    }

    @Override // android.view.View
    public int getRightPaddingOffset() {
        return (int) Math.max(0.0f, this.A00 + 0.0f);
    }

    public int getTextColor() {
        return this.A0D.getColorForState(getDrawableState(), this.A0D.getDefaultColor());
    }

    @Override // android.view.View
    public int getTopPaddingOffset() {
        return (int) Math.min(0.0f, 0.0f - this.A00);
    }

    @Override // android.view.View
    public boolean isPaddingOffsetRequired() {
        return this.A00 != 0.0f;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(17822568);
        super.onDetachedFromWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver != null && this.A04 != 0) {
            viewTreeObserver.removeOnPreDrawListener(this.A0E);
            this.A04 = 0;
        }
        C0DX.A0C(1061128508, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        A03(this);
        AbstractC36439HSu.A1A(this);
        A02(this);
        canvas.save();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int height = this.A09.getHeight() - ((getHeight() - paddingBottom) - paddingTop);
        float paddingLeft = getPaddingLeft() + scrollX;
        float f = scrollY != 0 ? paddingTop + scrollY : 0.0f;
        float width = (getWidth() - paddingRight) + scrollX;
        int height2 = getHeight() + scrollY;
        if (scrollY == height) {
            paddingBottom = 0;
        }
        float f2 = height2 - paddingBottom;
        float f3 = this.A00;
        if (f3 != 0.0f) {
            float fMin = Math.min(0.0f, 0.0f - f3);
            paddingLeft += fMin;
            float fMax = Math.max(0.0f, 0.0f + f3);
            width += fMax;
            f += fMin;
            f2 += fMax;
        }
        canvas.clipRect(paddingLeft, f, width, f2);
        canvas.translate(getPaddingLeft(), paddingTop + (AbstractC36435HSq.A0F(r7, this.A09.getHeight(), 0) / 2));
        this.A09.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        C02M.A05("VariableTextLayoutView.onMeasure", 415908016);
        try {
            A03(this);
            int defaultSize = View.getDefaultSize(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET, i);
            C17340kF c17340kF = this.A0F;
            Integer numValueOf = Integer.valueOf(defaultSize);
            Layout layoutAHL = (Layout) c17340kF.A03(numValueOf);
            if (layoutAHL == null) {
                int iA0D = defaultSize - AbstractC36438HSt.A0D(this);
                AbstractC36439HSu.A1A(this);
                layoutAHL = A05().AHL(this.A08, this.A0B, this.A0C, iA0D, this.A01, -1);
                c17340kF.A05(numValueOf, layoutAHL);
            }
            int iMax = 0;
            for (int i3 = 0; i3 < layoutAHL.getLineCount(); i3++) {
                iMax = Math.max(iMax, AbstractC36435HSq.A07(layoutAHL.getLineWidth(i3)));
            }
            int iMax2 = Math.max(iMax + AbstractC36438HSt.A0D(this), getSuggestedMinimumWidth());
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode == Integer.MIN_VALUE) {
                iMax2 = Math.min(iMax2, size);
            } else if (mode != 0) {
                iMax2 = size;
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            int iA0E = AbstractC36435HSq.A0E(layoutAHL.getHeight() + getPaddingBottom(), getPaddingTop(), getSuggestedMinimumHeight());
            if (mode2 == Integer.MIN_VALUE) {
                size2 = Math.min(iA0E, size2);
            } else if (mode2 == 0) {
                size2 = iA0E;
            }
            this.A09 = layoutAHL;
            setMeasuredDimension(iMax2, size2);
            C02M.A00(-215740758);
        } catch (Throwable th) {
            C02M.A00(-234341326);
            throw th;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(493725013);
        super.onSizeChanged(i, i2, i3, i4);
        AbstractC36439HSu.A1A(this);
        A04(this);
        C0DX.A0C(1185364960, iA06);
    }

    public void setMaxLines(int i) {
        this.A01 = i;
        AbstractC36439HSu.A1A(this);
        A04(this);
        invalidate();
    }

    public void setTextColor(int i) {
        setTextColor(ColorStateList.valueOf(i));
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.A0D = colorStateList;
        A01();
    }
}
