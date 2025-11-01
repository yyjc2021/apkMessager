package p000X;

import android.content.Context;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.text.style.MetricAffectingSpan;
import android.util.Pair;
import android.util.SparseIntArray;
import android.view.View;
import com.facebook.media.attachment.Kaleidoscope;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.HbA */
/* loaded from: classes8.dex */
public abstract class AbstractC36661HbA {
    public static final SparseIntArray A01 = new SparseIntArray();
    public static final SparseIntArray A00 = new SparseIntArray();

    /* JADX WARN: Removed duplicated region for block: B:254:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Layout A00(Context context, C36662HbB c36662HbB, CharSequence charSequence, int i, int i2) {
        int i3;
        boolean z;
        Layout.Alignment alignment;
        C50122Iq c50122Iq = new C50122Iq();
        c50122Iq.A05 = false;
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE) {
            i3 = 2;
        } else if (mode == 0) {
            i3 = 0;
        } else {
            if (mode != 1073741824) {
                throw new IllegalStateException(AbstractC10760Rg.A0V("Unexpected size mode: ", View.MeasureSpec.getMode(i)));
            }
            i3 = 1;
        }
        TextUtils.TruncateAt truncateAt = c36662HbB.A0a;
        if (truncateAt == null && c36662HbB.A0O != Integer.MAX_VALUE) {
            truncateAt = TextUtils.TruncateAt.END;
        }
        boolean z2 = c36662HbB.A0j && (c36662HbB.A0M == Integer.MIN_VALUE || c36662HbB.A0L == Integer.MIN_VALUE);
        c50122Iq.A01(context.getResources().getDisplayMetrics().density);
        c50122Iq.A0F(truncateAt);
        c50122Iq.A08(i2);
        c50122Iq.A05(c36662HbB.A0A, c36662HbB.A08, c36662HbB.A09, c36662HbB.A0V);
        c50122Iq.A0I(c36662HbB.A0k);
        c50122Iq.A0G(charSequence);
        c50122Iq.A0A(c36662HbB.A0W);
        c50122Iq.A0B(View.MeasureSpec.getSize(i), i3);
        c50122Iq.A0H(z2);
        c50122Iq.A03(c36662HbB.A06);
        c50122Iq.A04(c36662HbB.A05);
        c50122Iq.A07(c36662HbB.A0K);
        int i4 = c36662HbB.A0I;
        C50132Ir c50132Ir = c50122Iq.A06;
        if (c50132Ir.A08 != i4) {
            c50132Ir.A08 = i4;
            c50122Iq.A04 = null;
        }
        c50122Iq.A06(c36662HbB.A0C);
        int i5 = c36662HbB.A0H;
        if (c50132Ir.A07 != i5) {
            c50132Ir.A07 = i5;
            c50122Iq.A04 = null;
        }
        boolean z3 = c36662HbB.A0n;
        if (c50132Ir.A0L != z3) {
            c50132Ir.A0L = z3;
            if (c50132Ir.A0I.length() == 0) {
                c50122Iq.A04 = null;
            }
        }
        float f = c36662HbB.A04;
        if (f != Float.MAX_VALUE) {
            c50122Iq.A02(f);
        }
        float f2 = c36662HbB.A03;
        if (c50132Ir.A0F.getLetterSpacing() != f2) {
            c50132Ir.A00();
            c50132Ir.A0F.setLetterSpacing(f2);
            c50122Iq.A04 = null;
        }
        int i6 = c36662HbB.A0Q;
        if (i6 != -1) {
            c50122Iq.A02 = i6;
            c50122Iq.A03 = 1;
        } else {
            c50122Iq.A02 = c36662HbB.A0S;
            c50122Iq.A03 = 2;
        }
        int i7 = c36662HbB.A0N;
        if (i7 != -1) {
            c50122Iq.A00 = i7;
            c50122Iq.A01 = 1;
        } else {
            c50122Iq.A00 = c36662HbB.A0P;
            c50122Iq.A01 = 2;
        }
        int i8 = c36662HbB.A0B;
        if (i8 != 0) {
            c50122Iq.A09(i8);
        } else {
            c50122Iq.A0C(c36662HbB.A0Y);
        }
        Typeface typefaceDefaultFromStyle = c36662HbB.A0Z;
        if (typefaceDefaultFromStyle == null) {
            typefaceDefaultFromStyle = Typeface.defaultFromStyle(c36662HbB.A0X);
        }
        c50122Iq.A0D(typefaceDefaultFromStyle);
        boolean zA00 = AbstractC36591Ha2.A00(context);
        InterfaceC90634Ku interfaceC90634Ku = c36662HbB.A0b;
        if (interfaceC90634Ku == null) {
            interfaceC90634Ku = zA00 ? AbstractC43861wL.A02 : AbstractC43861wL.A01;
            c36662HbB.A0b = interfaceC90634Ku;
            z = false;
        } else {
            z = true;
        }
        if (c50132Ir.A0H != interfaceC90634Ku) {
            c50132Ir.A0H = interfaceC90634Ku;
            c50122Iq.A04 = null;
        }
        boolean zBae = interfaceC90634Ku.Bae(charSequence, charSequence.length());
        int iOrdinal = c36662HbB.A0c.ordinal();
        if (iOrdinal == 2) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else if (iOrdinal == 1) {
            if (!z) {
            }
        } else if (iOrdinal == 3) {
            alignment = zA00 == zBae ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
        } else if (iOrdinal != 4) {
            if (iOrdinal != 5) {
                if (iOrdinal != 6) {
                    if (!z) {
                    }
                } else if (zBae) {
                }
            } else if (zBae) {
            }
        } else if (zA00 == zBae) {
        }
        c50122Iq.A0E(alignment);
        return c50122Iq.A00();
    }

    public static Pair A01(Context context, Spannable spannable, Pair pair, C36662HbB c36662HbB, int i, int i2) {
        JYx jYx = c36662HbB.A0d;
        JUF juf = (JUF) pair.second;
        RectF rectF = jYx.A02;
        float fAbs = rectF.top;
        float fAbs2 = rectF.bottom;
        float fA03 = rectF.left;
        float fMin = rectF.right;
        float f = jYx.A00;
        int i3 = jYx.A01;
        if (View.MeasureSpec.getMode(i2) != 0) {
            float fA0B = AbstractC36438HSt.A0B(juf.A02) + fAbs + fAbs2;
            float size = View.MeasureSpec.getSize(i2);
            float f2 = (size - fA0B) / 2.0f;
            if (size < fA0B) {
                float fMax = Math.max(0.0f, f2);
                fAbs = Math.abs(Math.min(fAbs, fMax));
                fAbs2 = Math.abs(Math.min(fAbs2, fMax));
            }
        }
        if (View.MeasureSpec.getMode(i) != 0) {
            int size2 = View.MeasureSpec.getSize(i);
            Layout layout = juf.A02;
            int iMax = 0;
            for (int i4 = 0; i4 < layout.getLineCount(); i4++) {
                iMax = (int) Math.max(iMax, layout.getLineWidth(i4));
            }
            float f3 = iMax + fA03 + fMin;
            int i5 = (size2 - iMax) / 2;
            if (size2 < f3) {
                float fMax2 = Math.max(0, i5);
                fA03 = Math.min(fA03, fMax2);
                fMin = Math.min(fMin, fMax2);
            }
        }
        Layout layout2 = juf.A02;
        C42163Jyi c42163Jyi = new C42163Jyi();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (int i6 = 0; i6 < layout2.getLineCount(); i6++) {
            RectF rectFA0b = AbstractC36435HSq.A0b(layout2.getLineLeft(i6), layout2.getLineTop(i6), layout2.getLineRight(i6), layout2.getLineBottom(i6));
            String string = layout2.getText().subSequence(layout2.getLineStart(i6), layout2.getLineEnd(i6)).toString();
            if (rectFA0b.width() > 0.0f && !TextUtils.isEmpty(string.replace("\n", ""))) {
                arrayListA0t2.add(rectFA0b);
            } else if (!arrayListA0t2.isEmpty()) {
                arrayListA0t.add(arrayListA0t2);
                arrayListA0t2 = AnonymousClass001.A0t();
            }
        }
        if (!arrayListA0t2.isEmpty()) {
            arrayListA0t.add(arrayListA0t2);
        }
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        for (int i7 = 0; i7 < arrayListA0t.size(); i7++) {
            List list = (List) arrayListA0t.get(i7);
            Path pathA0W = AbstractC36435HSq.A0W();
            arrayListA0t3.add(pathA0W);
            int size3 = list.size();
            int i8 = size3 * 2;
            PointF[] pointFArr = new PointF[i8];
            PointF[] pointFArr2 = new PointF[i8];
            for (int i9 = 0; i9 <= size3 - 1; i9++) {
                RectF rectF2 = (RectF) list.get(i9);
                int i10 = i9 * 2;
                int i11 = i10 + 1;
                AbstractC36439HSu.A1Z(pointFArr2, rectF2.right + fMin, rectF2.top - fAbs, i10);
                AbstractC36439HSu.A1Z(pointFArr2, rectF2.right + fMin, rectF2.bottom + fAbs2, i11);
                AbstractC36439HSu.A1Z(pointFArr, rectF2.left - fA03, rectF2.top - fAbs, i10);
                AbstractC36439HSu.A1Z(pointFArr, rectF2.left - fA03, rectF2.bottom + fAbs2, i11);
            }
            for (int i12 = 1; i12 < pointFArr2.length; i12++) {
                PointF pointF = pointFArr2[i12];
                PointF pointF2 = pointFArr2[i12 - 1];
                if (pointF.x > pointF2.x) {
                    pointF2.y = pointF.y;
                } else if (pointF.x < pointF2.x) {
                    pointF.y = pointF2.y;
                }
            }
            for (int i13 = 1; i13 < pointFArr.length; i13++) {
                PointF pointF3 = pointFArr[i13];
                PointF pointF4 = pointFArr[i13 - 1];
                if (pointF3.x > pointF4.x) {
                    pointF3.y = pointF4.y;
                } else if (pointF3.x < pointF4.x) {
                    pointF4.y = pointF3.y;
                }
            }
            ArrayList arrayListA00 = C42163Jyi.A00(pointFArr2, f, true);
            ArrayList arrayListA002 = C42163Jyi.A00(pointFArr, f, false);
            pathA0W.moveTo(((PointF) arrayListA00.get(0)).x, ((PointF) arrayListA00.get(0)).y);
            for (int i14 = 1; i14 < arrayListA00.size(); i14++) {
                AbstractC36441HSw.A0N(pathA0W, arrayListA00, i14);
            }
            for (int size4 = arrayListA002.size() - 1; size4 >= 0; size4--) {
                AbstractC36441HSw.A0N(pathA0W, arrayListA002, size4);
            }
            pathA0W.close();
        }
        c42163Jyi.A01 = arrayListA0t3;
        Paint paintA0V = AbstractC36435HSq.A0V(1);
        c42163Jyi.A00 = paintA0V;
        paintA0V.setColor(i3);
        paintA0V.setStyle(Paint.Style.FILL_AND_STROKE);
        paintA0V.setPathEffect(new CornerPathEffect(f));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        spannable.setSpan(c42163Jyi, 0, spannable.length(), 18);
        c36662HbB.A01 = fA03;
        c36662HbB.A02 = fMin;
        Pair pairA02 = A02(context, c36662HbB, spannable, i, i2, false);
        JUF juf2 = (JUF) pairA02.second;
        juf2.A01 = fAbs;
        int iOrdinal = c36662HbB.A0c.ordinal();
        if (iOrdinal != 2) {
            if (iOrdinal == 0) {
                juf2.A00 = fA03;
            } else if (iOrdinal == 1) {
                fA03 = AbstractC36435HSq.A03((Rect) pairA02.first) - (JCA.A00(juf2.A02) + fMin);
                juf2.A00 = fA03;
            }
        } else if (juf2.A02.getLineCount() == 1) {
            fA03 = (fA03 + fMin) / 2.0f;
            juf2.A00 = fA03;
        }
        return AbstractC36435HSq.A0e(new Rect(0, 0, ((Rect) pairA02.first).width(), AbstractC36438HSt.A0B(juf2.A02) + ((int) (fAbs + fAbs2))), juf2);
    }

    /* JADX WARN: Removed duplicated region for block: B:353:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x02f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair A02(Context context, C36662HbB c36662HbB, CharSequence charSequence, int i, int i2, boolean z) {
        Integer numValueOf;
        boolean z2;
        boolean zBooleanValue;
        CharSequence charSequence2;
        int i3;
        int fontMetricsInt;
        int lineCount;
        int i4;
        float fA00;
        float f;
        EnumC65342xb enumC65342xb;
        float f2;
        Rect rect;
        int iHeight;
        int i5;
        int offsetForHorizontal;
        int lineStart;
        CharSequence charSequenceConcat = charSequence;
        JUF juf = new JUF();
        juf.A03 = c36662HbB;
        boolean z3 = false;
        if (!TextUtils.isEmpty(charSequenceConcat) || c36662HbB.A0n) {
            Layout layoutA00 = A00(context, c36662HbB, charSequenceConcat, i, c36662HbB.A0O);
            if (View.MeasureSpec.getMode(i2) != 0) {
                View.MeasureSpec.getSize(i2);
            }
            int iResolveSize = View.resolveSize(layoutA00.getWidth() + Math.round(c36662HbB.A01 + c36662HbB.A02), i);
            if (!c36662HbB.A0l || layoutA00.getLineCount() <= 1) {
                numValueOf = Integer.valueOf(iResolveSize);
                z2 = false;
                Pair pair = new Pair(numValueOf, z2);
                int iIntValue = ((Number) pair.first).intValue();
                zBooleanValue = ((Boolean) pair.second).booleanValue();
                charSequence2 = c36662HbB.A0f;
                if (charSequence2 == null && !charSequence2.equals("")) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= layoutA00.getLineCount()) {
                            i6 = -1;
                            break;
                        }
                        if (layoutA00.getEllipsisCount(i6) > 0) {
                            break;
                        }
                        i6++;
                    }
                    if (i6 != -1) {
                        CharSequence charSequence3 = c36662HbB.A0f;
                        i3 = 0;
                        float f3 = (iIntValue - c36662HbB.A01) - c36662HbB.A02;
                        float desiredWidth = Layout.getDesiredWidth(charSequence3, 0, charSequence3.length(), layoutA00.getPaint());
                        boolean z4 = layoutA00.getParagraphDirection(i6) == -1;
                        if (z) {
                            if (!z4) {
                                desiredWidth = ((f3 - desiredWidth) - layoutA00.getLineLeft(i6)) - layoutA00.getParagraphLeft(i6);
                            }
                            int lineStart2 = layoutA00.getLineStart(i6);
                            int lineEnd = layoutA00.getLineEnd(i6);
                            offsetForHorizontal = layoutA00.getPaint().getOffsetForAdvance(charSequenceConcat, lineStart2, lineEnd, lineStart2, lineEnd, z4, desiredWidth);
                        } else {
                            if (!z4) {
                                desiredWidth = layoutA00.getLineLeft(i6) + (f3 - desiredWidth);
                            }
                            offsetForHorizontal = layoutA00.getOffsetForHorizontal(i6, desiredWidth);
                        }
                        if (offsetForHorizontal > 0) {
                            int i7 = offsetForHorizontal - 1;
                            if (layoutA00.getEllipsisCount(i6) > 0 && i7 > (lineStart = layoutA00.getLineStart(i6) + layoutA00.getEllipsisStart(i6))) {
                                i7 = lineStart;
                            }
                            if (i7 >= 0 && i7 < charSequenceConcat.length()) {
                                charSequenceConcat = TextUtils.concat(charSequenceConcat.subSequence(0, i7), charSequence3);
                            }
                        }
                        z3 = true;
                    }
                    layoutA00 = A00(context, c36662HbB, charSequenceConcat, View.MeasureSpec.makeMeasureSpec(iIntValue, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), c36662HbB.A0O);
                    if (z3) {
                        juf.A05 = true;
                    }
                    if (layoutA00 != null) {
                    }
                    Paint.FontMetricsInt fontMetricsInt2 = null;
                    if (c36662HbB.A05 > 1.0f) {
                        fontMetricsInt = 0;
                        lineCount = layoutA00.getLineCount();
                        if (lineCount < c36662HbB.A0R) {
                        }
                        float height = layoutA00.getHeight();
                        if (c36662HbB.A0M == Integer.MIN_VALUE) {
                        }
                    }
                } else if (!zBooleanValue) {
                    i3 = 0;
                    int height2 = layoutA00 != null ? 0 : layoutA00.getHeight();
                    Paint.FontMetricsInt fontMetricsInt22 = null;
                    if (c36662HbB.A05 > 1.0f || !c36662HbB.A0m) {
                        fontMetricsInt = 0;
                    } else {
                        fontMetricsInt = (int) (layoutA00.getPaint().getFontMetricsInt(null) * (c36662HbB.A05 - 1.0f));
                        height2 += fontMetricsInt;
                    }
                    lineCount = layoutA00.getLineCount();
                    if (lineCount < c36662HbB.A0R) {
                        height2 += Math.round((layoutA00.getPaint().getFontMetricsInt(null) * c36662HbB.A05) + c36662HbB.A06) * (c36662HbB.A0R - lineCount);
                    }
                    float height3 = layoutA00.getHeight();
                    if (c36662HbB.A0M == Integer.MIN_VALUE) {
                        boolean z5 = c36662HbB.A0L != Integer.MIN_VALUE;
                        if (z5) {
                            TextPaint paint = layoutA00.getPaint();
                            TextPaint textPaint = new TextPaint(paint);
                            boolean z6 = charSequenceConcat instanceof Spanned;
                            if (z6 && charSequenceConcat.length() > 0) {
                                for (MetricAffectingSpan metricAffectingSpan : (MetricAffectingSpan[]) ((Spanned) charSequenceConcat).getSpans(i3, i3, MetricAffectingSpan.class)) {
                                    metricAffectingSpan.updateMeasureState(textPaint);
                                }
                            }
                            int textSize = (((int) textPaint.getTextSize()) * 31) + textPaint.getTypeface().hashCode();
                            SparseIntArray sparseIntArray = A01;
                            synchronized (sparseIntArray) {
                                iHeight = sparseIntArray.get(textSize, Integer.MIN_VALUE);
                            }
                            if (iHeight == Integer.MIN_VALUE) {
                                Rect rect2 = new Rect();
                                fontMetricsInt22 = new Paint.FontMetricsInt();
                                textPaint.getFontMetricsInt(fontMetricsInt22);
                                textPaint.getTextBounds("T", i3, 1, rect2);
                                iHeight = (-fontMetricsInt22.ascent) - rect2.height();
                                synchronized (sparseIntArray) {
                                    sparseIntArray.put(textSize, iHeight);
                                }
                            }
                            TextPaint textPaint2 = new TextPaint(paint);
                            if (z6 && charSequenceConcat.length() > 0) {
                                for (MetricAffectingSpan metricAffectingSpan2 : (MetricAffectingSpan[]) ((Spanned) charSequenceConcat).getSpans(charSequenceConcat.length() - 1, charSequenceConcat.length() - 1, MetricAffectingSpan.class)) {
                                    metricAffectingSpan2.updateMeasureState(textPaint2);
                                }
                            }
                            int textSize2 = (((int) textPaint2.getTextSize()) * 31) + textPaint2.getTypeface().hashCode();
                            SparseIntArray sparseIntArray2 = A00;
                            synchronized (sparseIntArray2) {
                                i5 = sparseIntArray2.get(textSize2, Integer.MIN_VALUE);
                            }
                            if (i5 == Integer.MIN_VALUE) {
                                if (fontMetricsInt22 == null || textPaint.getTextSize() != textPaint2.getTextSize() || textPaint.getTypeface() != textPaint2.getTypeface()) {
                                    fontMetricsInt22 = new Paint.FontMetricsInt();
                                    textPaint2.getFontMetricsInt(fontMetricsInt22);
                                }
                                i5 = fontMetricsInt22.descent;
                                synchronized (sparseIntArray2) {
                                    sparseIntArray2.put(textSize2, i5);
                                }
                            }
                            i4 = new int[]{iHeight, i5}[i3] - c36662HbB.A0M;
                            height2 = (height2 - (i5 + i4)) + c36662HbB.A0L;
                        } else {
                            i4 = 0;
                        }
                        int iResolveSize2 = View.resolveSize(height2, i2);
                        int iOrdinal = c36662HbB.A0e.ordinal();
                        if (iOrdinal == 1) {
                            fA00 = AbstractC36436HSr.A00(iResolveSize2, height3);
                        } else if (iOrdinal != 2) {
                            f = fontMetricsInt - i4;
                            juf.A04 = charSequenceConcat;
                            juf.A02 = layoutA00;
                            enumC65342xb = c36662HbB.A0c;
                            if (enumC65342xb != EnumC65342xb.TEXT_START) {
                                f2 = c36662HbB.A01;
                            } else {
                                if (enumC65342xb == EnumC65342xb.TEXT_END) {
                                    f2 = -c36662HbB.A02;
                                }
                                juf.A01 = f;
                                if (charSequenceConcat instanceof Spanned) {
                                    Spanned spanned = (Spanned) charSequenceConcat;
                                    juf.A06 = (ClickableSpan[]) spanned.getSpans(i3, charSequenceConcat.length(), ClickableSpan.class);
                                    juf.A07 = (ImageSpan[]) spanned.getSpans(i3, charSequenceConcat.length(), ImageSpan.class);
                                }
                                rect = new Rect(i3, i3, iIntValue, iResolveSize2);
                            }
                            juf.A00 = f2;
                            juf.A01 = f;
                            if (charSequenceConcat instanceof Spanned) {
                            }
                            rect = new Rect(i3, i3, iIntValue, iResolveSize2);
                        } else {
                            fA00 = iResolveSize2 - height3;
                        }
                        f = (fA00 + fontMetricsInt) - i4;
                        juf.A04 = charSequenceConcat;
                        juf.A02 = layoutA00;
                        enumC65342xb = c36662HbB.A0c;
                        if (enumC65342xb != EnumC65342xb.TEXT_START) {
                        }
                        juf.A00 = f2;
                        juf.A01 = f;
                        if (charSequenceConcat instanceof Spanned) {
                        }
                        rect = new Rect(i3, i3, iIntValue, iResolveSize2);
                    }
                }
                i3 = 0;
                layoutA00 = A00(context, c36662HbB, charSequenceConcat, View.MeasureSpec.makeMeasureSpec(iIntValue, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), c36662HbB.A0O);
                if (z3) {
                }
                if (layoutA00 != null) {
                }
                Paint.FontMetricsInt fontMetricsInt222 = null;
                if (c36662HbB.A05 > 1.0f) {
                }
            } else {
                float fMin = iResolveSize;
                int lineCount2 = layoutA00.getLineCount();
                float fMax = 0.0f;
                for (int i8 = 0; i8 < lineCount2; i8++) {
                    fMin = Math.min(fMin, layoutA00.getLineLeft(i8));
                    fMax = Math.max(fMax, layoutA00.getLineRight(i8));
                }
                int iResolveSize3 = View.resolveSize((int) (fMax - fMin), i);
                if (iResolveSize - iResolveSize3 > c36662HbB.A0T) {
                    numValueOf = Integer.valueOf(iResolveSize3);
                    z2 = true;
                }
                Pair pair2 = new Pair(numValueOf, z2);
                int iIntValue2 = ((Number) pair2.first).intValue();
                zBooleanValue = ((Boolean) pair2.second).booleanValue();
                charSequence2 = c36662HbB.A0f;
                if (charSequence2 == null) {
                    if (!zBooleanValue) {
                    }
                    i3 = 0;
                    layoutA00 = A00(context, c36662HbB, charSequenceConcat, View.MeasureSpec.makeMeasureSpec(iIntValue2, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), c36662HbB.A0O);
                    if (z3) {
                    }
                    if (layoutA00 != null) {
                    }
                    Paint.FontMetricsInt fontMetricsInt2222 = null;
                    if (c36662HbB.A05 > 1.0f) {
                    }
                }
            }
        } else {
            juf.A04 = charSequenceConcat;
            rect = new Rect(0, 0, 0, 0);
        }
        return new Pair(rect, juf);
    }

    public static C22749Aqz A03(C49632Go c49632Go, C36588HZz c36588HZz, C36662HbB c36662HbB, CharSequence charSequence, int i, int i2) {
        Context context = c49632Go.A04;
        Pair pairA02 = A02(context, c36662HbB, charSequence, i, i2, false);
        if (c36662HbB.A0d != null && (charSequence instanceof Spannable)) {
            pairA02 = A01(context, (Spannable) charSequence, pairA02, c36662HbB, i, i2);
        }
        return new C22749Aqz(c36588HZz, pairA02.second, ((Rect) pairA02.first).width(), ((Rect) pairA02.first).height());
    }
}
