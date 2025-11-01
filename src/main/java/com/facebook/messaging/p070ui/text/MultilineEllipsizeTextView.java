package com.facebook.messaging.p070ui.text;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.common.dextricks.Constants;
import com.facebook.orca.R$dimen.C01882;
import java.util.Collections;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC29281Ij;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36493HVm;
import p000X.AbstractC43441vY;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C0CS;
import p000X.C0DX;
import p000X.C18N;
import p000X.C24750yX;
import p000X.ECK;
import p000X.J3U;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class MultilineEllipsizeTextView extends View {
    public int A00;
    public Typeface A01;
    public TextPaint A02;
    public J3U A03;
    public CharSequence A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public J3U A0F;
    public final int A0G;
    public final boolean A0H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:11:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MultilineEllipsizeTextView(Context context, AttributeSet attributeSet, int i) {
        Typeface typeface;
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A04 = "";
        this.A0D = -1;
        TypedArray typedArrayA0I = AbstractC36436HSr.A0I(context, attributeSet, AbstractC43441vY.A1l, i, 0);
        this.A0C = typedArrayA0I.getColor(9, Color.rgb(0, 0, 0));
        this.A05 = typedArrayA0I.getDimensionPixelSize(10, -1);
        this.A0B = typedArrayA0I.getInteger(3, 1);
        this.A09 = typedArrayA0I.getInteger(1, 2);
        this.A0A = typedArrayA0I.getDimensionPixelSize(2, Integer.MAX_VALUE);
        this.A0G = typedArrayA0I.getDimensionPixelSize(4, 0);
        this.A0H = typedArrayA0I.getBoolean(0, false);
        this.A06 = typedArrayA0I.getFloat(6, 0.0f);
        this.A07 = typedArrayA0I.getFloat(7, 0.0f);
        this.A08 = typedArrayA0I.getFloat(8, 0.0f);
        this.A0E = typedArrayA0I.getInt(5, 0);
        this.A01 = null;
        int integer = typedArrayA0I.getInteger(11, 0);
        int i2 = typedArrayA0I.getInt(12, -1);
        if (i2 == 1) {
            typeface = Typeface.SANS_SERIF;
        } else if (i2 == 2) {
            typeface = Typeface.SERIF;
        } else {
            if (i2 != 3) {
                typeface = null;
                C24750yX.A0C(typefaceCreate);
                this.A01 = typeface;
                this.A00 = integer;
                this.A02 = null;
                A02(this);
                typedArrayA0I.recycle();
                if (this.A05 != -1.0f) {
                    this.A05 = C0CS.A05(C18N.A0F(context), C01882._name_removed__res_0x7f190017);
                    return;
                }
                return;
            }
            typeface = Typeface.MONOSPACE;
        }
        Typeface typefaceCreate = typeface != null ? Typeface.create(typeface, integer) : Typeface.defaultFromStyle(integer);
        C24750yX.A0C(typefaceCreate);
        this.A01 = typeface;
        this.A00 = integer;
        this.A02 = null;
        A02(this);
        typedArrayA0I.recycle();
        if (this.A05 != -1.0f) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    private final J3U A00(int i) {
        ?? EmptyList;
        int i2;
        int lineEnd;
        A01();
        int iMax = (int) Math.max(0.0d, i - AbstractC36438HSt.A0D(this));
        CharSequence charSequence = this.A04;
        TextPaint textPaint = this.A02;
        int i3 = this.A09;
        int i4 = this.A0B;
        if (charSequence == null || charSequence.length() == 0 || iMax < 0) {
            EmptyList = Collections.emptyList();
            C24750yX.A0C(EmptyList);
            i2 = 1;
        } else {
            if (textPaint == null) {
                textPaint = new TextPaint();
            }
            StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, iMax, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, this.A0H);
            int lineCount = staticLayout.getLineCount();
            int i5 = 1;
            i2 = 0;
            int i6 = 0;
            while (true) {
                if (i6 >= lineCount) {
                    i2 = i5;
                    break;
                }
                int paragraphDirection = staticLayout.getParagraphDirection(i6);
                if (i6 != 0) {
                    if (i5 != paragraphDirection) {
                        break;
                    }
                } else {
                    i5 = paragraphDirection;
                }
                i6++;
            }
            EmptyList = AnonymousClass001.A0t();
            int i7 = 0;
            for (int i8 = i3; i8 > 0 && i7 < staticLayout.getLineCount(); i8--) {
                int lineStart = staticLayout.getLineStart(i7);
                if (lineStart >= charSequence.length()) {
                    break;
                }
                if (i7 < i3 - 1 || i2 == 0) {
                    lineEnd = staticLayout.getLineEnd(i7);
                    if (charSequence.charAt(lineEnd - 1) == '\n') {
                        lineEnd--;
                    }
                } else {
                    lineEnd = lineStart;
                    while (lineEnd < charSequence.length() && charSequence.charAt(lineEnd) != '\n') {
                        lineEnd++;
                    }
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(lineStart, lineEnd);
                if ((charSequence instanceof Spannable) && (charSequenceSubSequence instanceof Spannable)) {
                    Spanned spanned = (Spanned) charSequence;
                    Spannable spannable = (Spannable) charSequenceSubSequence;
                    Object[] spans = spanned.getSpans(lineStart, lineEnd, StyleSpan.class);
                    C24750yX.A0C(spans);
                    for (StyleSpan styleSpan : (StyleSpan[]) spans) {
                        int spanStart = spanned.getSpanStart(styleSpan);
                        spannable.setSpan(new StyleSpan(styleSpan.getStyle()), (int) Math.max(0.0d, spanStart - lineStart), AbstractC36435HSq.A08(charSequenceSubSequence.length(), spanned.getSpanEnd(styleSpan) - lineStart), 17);
                    }
                }
                EmptyList.add(charSequenceSubSequence);
                i7++;
            }
            while (EmptyList.size() < i4) {
                EmptyList.add("");
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        TextPaint textPaint2 = this.A02;
        if (textPaint2 == null) {
            textPaint2 = new TextPaint();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z = true;
        for (CharSequence charSequence2 : EmptyList) {
            if (!z) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            spannableStringBuilder.append(AbstractC29281Ij.A03(charSequence2, false));
            z = false;
        }
        int i9 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
        if (i2 == 0) {
            i9 = iMax;
        }
        StaticLayout staticLayout2 = new StaticLayout(spannableStringBuilder, 0, spannableStringBuilder.length(), textPaint2, i9, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, this.A0H, TextUtils.TruncateAt.END, iMax);
        J3U j3u = new J3U();
        j3u.A01 = staticLayout2;
        j3u.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j3u;
    }

    private final void A01() {
        if (this.A02 == null) {
            TextPaint textPaint = new TextPaint(1);
            this.A02 = textPaint;
            textPaint.density = AbstractC36437HSs.A0X(this).density;
            TextPaint textPaint2 = this.A02;
            if (textPaint2 != null) {
                textPaint2.setTextSize(this.A05);
            }
            TextPaint textPaint3 = this.A02;
            if (textPaint3 != null) {
                textPaint3.setColor(this.A0C);
            }
            TextPaint textPaint4 = this.A02;
            if (textPaint4 == null) {
                throw AnonymousClass001.A0O();
            }
            Typeface typeface = this.A01;
            AbstractC36493HVm.A00(typeface, textPaint4, this.A00);
            TextPaint textPaint5 = this.A02;
            if (textPaint5 != null) {
                textPaint5.setTypeface(typeface);
            }
            TextPaint textPaint6 = this.A02;
            if (textPaint6 != null) {
                textPaint6.setShadowLayer(this.A08, this.A06, this.A07, this.A0E);
            }
        }
    }

    public static final void A02(MultilineEllipsizeTextView multilineEllipsizeTextView) {
        multilineEllipsizeTextView.A03 = null;
        multilineEllipsizeTextView.A0F = null;
        multilineEllipsizeTextView.A0D = -1;
        multilineEllipsizeTextView.requestLayout();
        multilineEllipsizeTextView.invalidate();
    }

    public final int getMaxLines() {
        return this.A09;
    }

    public final int getTextColor() {
        return this.A0C;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        A01();
        if (this.A03 == null) {
            this.A03 = A00(getWidth());
        }
        canvas.save();
        int height = getHeight();
        J3U j3u = this.A03;
        if (j3u != null) {
            Layout layout = j3u.A01;
            canvas.translate(getPaddingLeft(), ((int) Math.max(0.0d, height - AbstractC36438HSt.A0B(layout))) / 2);
            if (j3u.A00 == -1) {
                canvas.translate(-(layout.getWidth() - (getWidth() - AbstractC36438HSt.A0D(this))), 0.0f);
            }
            layout.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        J3U j3uA00;
        C02M.A05("MultilineEllipsizeTextView.onMeasure", -166599221);
        try {
            A01();
            int iA08 = AbstractC36435HSq.A08(View.getDefaultSize(getSuggestedMinimumWidth(), i), this.A0A);
            if (iA08 != this.A0D || (j3uA00 = this.A0F) == null) {
                j3uA00 = A00(iA08);
                this.A0F = j3uA00;
                this.A0D = iA08;
            }
            Layout layout = j3uA00.A01;
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            int lineCount = layout.getLineCount();
            float fMax = 0.0f;
            for (int i3 = 0; i3 < lineCount; i3++) {
                fMax = (float) Math.max(fMax, layout.getLineWidth(i3));
            }
            int iCeil = (int) (Math.ceil(fMax) + getPaddingLeft() + getPaddingRight());
            if (mode == Integer.MIN_VALUE) {
                size = AbstractC36435HSq.A08(iCeil, size);
            } else if (mode == 0) {
                size = iCeil;
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            int iMax = (int) Math.max(this.A0G, layout.getHeight() + getPaddingTop() + getPaddingBottom());
            if (mode2 == Integer.MIN_VALUE) {
                size2 = AbstractC36435HSq.A08(iMax, size2);
            } else if (mode2 == 0) {
                size2 = iMax;
            }
            setMeasuredDimension(size, size2);
            C02M.A00(195895159);
        } catch (Throwable th) {
            C02M.A00(-1717575616);
            throw th;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(964646671);
        super.onSizeChanged(i, i2, i3, i4);
        A02(this);
        C0DX.A0C(1274342143, iA06);
    }

    public final void setMaxLines(int i) {
        this.A09 = i;
        A02(this);
    }

    public final void setTextColor(int i) {
        this.A0C = i;
        TextPaint textPaint = this.A02;
        if (textPaint != null) {
            textPaint.setColor(i);
        }
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultilineEllipsizeTextView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ MultilineEllipsizeTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultilineEllipsizeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
