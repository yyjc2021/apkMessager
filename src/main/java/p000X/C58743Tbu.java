package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import androidx.compose.p002ui.unit.Constraints;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tbu */
/* loaded from: classes11.dex */
public final class C58743Tbu implements InterfaceC60095U7p {
    public final long A00;
    public final TSM A01;
    public final C58745Tbw A02;
    public final CharSequence A03;
    public final List A04;
    public final int A05;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x029b  */
    /* JADX WARN: Type inference failed for: r10v16, types: [android.text.Spannable] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v3, types: [X.0kr] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C58743Tbu(C58745Tbw c58745Tbw, int i, int i2, long j) {
        String str;
        int i3;
        ?? A0u;
        boolean z;
        TNO tno;
        float fA03;
        float fA00;
        float fA032;
        float fA04;
        int iA00;
        CharSequence charSequence;
        int i4;
        this.A02 = c58745Tbw;
        this.A05 = i;
        this.A00 = j;
        if (Constraints.A02(j) == 0 && Constraints.A03(j) == 0) {
            if (i >= 1) {
                TNE tne = c58745Tbw.A02;
                int i5 = 2;
                boolean zA1P = AnonymousClass001.A1P(i2, 2);
                boolean z2 = false;
                if (zA1P) {
                    long j2 = tne.A02.A02;
                    long jA01 = AbstractC58470THr.A01(0);
                    C57306Skt[] c57306SktArr = C58567TSv.A02;
                    if (j2 != jA01 && j2 != C58567TSv.A01 && (i4 = tne.A00.A02) != Integer.MIN_VALUE && i4 != 5 && i4 != 4) {
                        z2 = true;
                    }
                }
                CharSequence charSequence2 = c58745Tbw.A06;
                if (z2) {
                    if (charSequence2.length() == 0) {
                        charSequence = charSequence2;
                    } else if (charSequence2 instanceof Spannable) {
                        SpannableString spannableString = (Spannable) charSequence2;
                        SpannableString spannableString2 = spannableString == 0 ? new SpannableString(charSequence2) : spannableString;
                        boolean zA00 = Sn2.A00(spannableString2, C42159Jye.class);
                        charSequence = spannableString2;
                        if (!zA00) {
                            spannableString2.setSpan(new C42159Jye(), spannableString2.length() - 1, spannableString2.length() - 1, 33);
                            charSequence = spannableString2;
                        }
                    }
                    charSequence2 = charSequence;
                }
                this.A03 = charSequence2;
                C58740Tbr c58740Tbr = tne.A00;
                int i6 = c58740Tbr.A02;
                if (i6 == 1) {
                    i3 = 3;
                } else if (i6 == 2) {
                    i3 = 4;
                } else if (i6 == 3) {
                    i3 = 2;
                } else if (i6 != 5) {
                    i3 = 1;
                    if (i6 != 6) {
                        i3 = 0;
                    }
                }
                boolean zA1P2 = AnonymousClass001.A1P(i6, 4);
                if (c58740Tbr.A00 != 2) {
                    i5 = 0;
                } else if (Build.VERSION.SDK_INT > 32) {
                    i5 = 4;
                }
                int i7 = c58740Tbr.A01;
                int i8 = i7 & 255;
                int i9 = 0;
                if (!AnonymousClass001.A1P(i8, 1)) {
                    if (i8 == 2) {
                        i9 = 1;
                    } else if (i8 == 3) {
                        i9 = 2;
                    }
                }
                int i10 = (i7 >> 8) & 255;
                int i11 = 0;
                if (!AnonymousClass001.A1P(i10, 1)) {
                    if (i10 == 2) {
                        i11 = 1;
                    } else if (i10 == 3) {
                        i11 = 2;
                    } else if (i10 == 4) {
                        i11 = 3;
                    }
                }
                int i12 = (i7 >> 16) & 255;
                int i13 = 0;
                if (!AnonymousClass001.A1P(i12, 1) && i12 == 2) {
                    i13 = 1;
                }
                TextUtils.TruncateAt truncateAt = zA1P ? TextUtils.TruncateAt.END : i2 == 5 ? TextUtils.TruncateAt.MIDDLE : i2 == 4 ? TextUtils.TruncateAt.START : null;
                TSM tsmA01 = A01(truncateAt, charSequence2, i3, zA1P2 ? 1 : 0, i, i5, i9, i11, i13);
                if (Build.VERSION.SDK_INT < 35 && this.A02.A05.getLetterSpacing() != 0.0f && ((i2 == 4 || i2 == 5) && tsmA01.A08.getEllipsisCount(0) > 0)) {
                    int ellipsisStart = tsmA01.A08.getEllipsisStart(0);
                    tsmA01 = A01(truncateAt, TextUtils.concat(charSequence2.subSequence(0, ellipsisStart), "\u2026", charSequence2.subSequence(tsmA01.A08.getEllipsisCount(0) + ellipsisStart, charSequence2.length())), i3, zA1P2 ? 1 : 0, i, i5, i9, i11, i13);
                }
                if (zA1P) {
                    boolean z3 = tsmA01.A0C;
                    Layout layout = tsmA01.A08;
                    int lineBottom = (z3 ? layout.getLineBottom(tsmA01.A04 - 1) : layout.getHeight()) + tsmA01.A05 + tsmA01.A02 + tsmA01.A03;
                    int iA002 = Constraints.A00(j);
                    if (lineBottom <= iA002 || i <= 1) {
                        this.A01 = tsmA01;
                    } else {
                        int i14 = tsmA01.A04;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= i14) {
                                i15 = i14;
                                break;
                            } else if (tsmA01.A04(i15) > iA002) {
                                break;
                            } else {
                                i15++;
                            }
                        }
                        if (i15 >= 0 && i15 != i) {
                            tsmA01 = A01(truncateAt, this.A03, i3, zA1P2 ? 1 : 0, i15 < 1 ? 1 : i15, i5, i9, i11, i13);
                        }
                        this.A01 = tsmA01;
                    }
                }
                S37 s37 = this.A02.A05;
                ArN();
                s37.setShader(null);
                TSM tsm = this.A01;
                if (tsm.A08.getText() instanceof Spanned) {
                    CharSequence text = tsm.A08.getText();
                    String strA00 = AbstractC36434HSp.A00(51);
                    C24750yX.A0K(text, strA00);
                    Spanned spanned = (Spanned) text;
                    if (spanned.nextSpanTransition(-1, spanned.length(), S3B.class) != spanned.length()) {
                        CharSequence text2 = tsm.A08.getText();
                        C24750yX.A0K(text2, strA00);
                        Object[] spans = ((Spanned) text2).getSpans(0, AbstractC56225RyY.A0H(tsm.A08), S3B.class);
                        if (spans != null) {
                            C09U c09u = new C09U(spans);
                            if (c09u.hasNext()) {
                                c09u.next();
                                ArN();
                                throw AnonymousClass001.A0R("setSize-uvyYCjk");
                            }
                        }
                    }
                }
                CharSequence charSequence3 = this.A03;
                if (charSequence3 instanceof Spanned) {
                    Object[] spans2 = ((Spanned) charSequence3).getSpans(0, charSequence3.length(), S3L.class);
                    A0u = AnonymousClass001.A0u(spans2.length);
                    for (Object obj : spans2) {
                        S3L s3l = (S3L) obj;
                        Spanned spanned2 = (Spanned) charSequence3;
                        int spanStart = spanned2.getSpanStart(s3l);
                        int spanEnd = spanned2.getSpanEnd(s3l);
                        int lineForOffset = this.A01.A08.getLineForOffset(spanStart);
                        boolean zA1U = C18O.A1U(lineForOffset, this.A05);
                        if (this.A01.A08.getEllipsisCount(lineForOffset) > 0) {
                            z = spanEnd > this.A01.A08.getEllipsisStart(lineForOffset);
                        }
                        TSM tsm2 = this.A01;
                        Layout layout2 = tsm2.A08;
                        C37047Hhg c37047Hhg = AbstractC41547JjP.A01;
                        boolean zA1W = AbstractC165627oS.A1W(spanEnd, (layout2.getEllipsisCount(lineForOffset) <= 0 || tsm2.A0A != TextUtils.TruncateAt.END) ? layout2.getLineEnd(lineForOffset) : AbstractC56225RyY.A0H(layout2));
                        if (z || zA1W || zA1U) {
                            tno = null;
                        } else {
                            int iIntValue = (this.A01.A08.isRtlCharAt(spanStart) ? C0RG.A01 : C0RG.A00).intValue();
                            float fA002 = TSM.A00(this.A01, spanStart, false);
                            if (iIntValue != 0) {
                                if (!s3l.A07) {
                                    throw AnonymousClass001.A0P("PlaceholderSpan is not laid out yet.");
                                }
                                fA002 -= s3l.A05;
                            }
                            if (!s3l.A07) {
                                throw AnonymousClass001.A0P("PlaceholderSpan is not laid out yet.");
                            }
                            float f = s3l.A05 + fA002;
                            TSM tsm3 = this.A01;
                            switch (s3l.A04) {
                                case 0:
                                    fA04 = tsm3.A03(lineForOffset);
                                    iA00 = s3l.A00();
                                    fA03 = fA04 - iA00;
                                    break;
                                case 1:
                                    fA03 = tsm3.A05(lineForOffset);
                                    break;
                                case 2:
                                    fA04 = tsm3.A04(lineForOffset);
                                    iA00 = s3l.A00();
                                    fA03 = fA04 - iA00;
                                    break;
                                case 3:
                                    fA03 = ((tsm3.A05(lineForOffset) + tsm3.A04(lineForOffset)) - s3l.A00()) / 2.0f;
                                    break;
                                case 4:
                                    fA00 = s3l.A01().ascent;
                                    fA032 = tsm3.A03(lineForOffset);
                                    fA03 = fA00 + fA032;
                                    break;
                                case 5:
                                    fA03 = (s3l.A01().descent + tsm3.A03(lineForOffset)) - s3l.A00();
                                    break;
                                default:
                                    Paint.FontMetricsInt fontMetricsIntA01 = s3l.A01();
                                    fA00 = ((fontMetricsIntA01.ascent + fontMetricsIntA01.descent) - s3l.A00()) / 2;
                                    fA032 = tsm3.A03(lineForOffset);
                                    fA03 = fA00 + fA032;
                                    break;
                            }
                            tno = new TNO(fA002, fA03, f, s3l.A00() + fA03);
                        }
                        A0u.add(tno);
                    }
                } else {
                    A0u = C17700kr.A00;
                }
                this.A04 = A0u;
                return;
            }
            str = "maxLines should be greater than 0";
        } else {
            str = "Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.";
        }
        throw AnonymousClass001.A0L(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Rect A00(TextPaint textPaint, CharSequence charSequence, int i, int i2) {
        Rect rectA0Y;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (spanned.nextSpanTransition(i - 1, i2, MetricAffectingSpan.class) != i2) {
                rectA0Y = AbstractC36435HSq.A0Y();
                Rect rectA0Y2 = AbstractC36435HSq.A0Y();
                TextPaint textPaint2 = new TextPaint();
                while (i < i2) {
                    int iNextSpanTransition = spanned.nextSpanTransition(i, i2, MetricAffectingSpan.class);
                    Object[] spans = spanned.getSpans(i, iNextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    C09U c09uA00 = C09T.A00(spans);
                    while (c09uA00.hasNext()) {
                        MetricAffectingSpan metricAffectingSpan = (MetricAffectingSpan) c09uA00.next();
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        AbstractC57423Sn1.A00(textPaint2, rectA0Y2, charSequence, i, iNextSpanTransition);
                    } else {
                        textPaint2.getTextBounds(charSequence.toString(), i, iNextSpanTransition, rectA0Y2);
                    }
                    rectA0Y.right += rectA0Y2.width();
                    rectA0Y.top = Math.min(rectA0Y.top, rectA0Y2.top);
                    rectA0Y.bottom = Math.max(rectA0Y.bottom, rectA0Y2.bottom);
                    i = iNextSpanTransition;
                }
            } else {
                rectA0Y = AbstractC36435HSq.A0Y();
                if (Build.VERSION.SDK_INT >= 29) {
                    AbstractC57423Sn1.A00(textPaint, rectA0Y, charSequence, i, i2);
                    return rectA0Y;
                }
                textPaint.getTextBounds(charSequence.toString(), i, i2, rectA0Y);
            }
        }
        return rectA0Y;
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x034f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final TSM A01(TextUtils.TruncateAt truncateAt, CharSequence charSequence, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        boolean z;
        String str;
        Layout layoutAIo;
        long jA0K;
        TXl[] tXlArr;
        long jA0K2;
        int i8;
        Layout layout;
        Paint.FontMetricsInt fontMetricsInt;
        int iA04;
        boolean z2;
        boolean z3;
        String str2;
        boolean zBXR;
        int i9;
        C53587QQa c53587QQa;
        float fA01 = Constraints.A01(this.A00);
        C58745Tbw c58745Tbw = this.A02;
        S37 s37 = c58745Tbw.A05;
        int i10 = c58745Tbw.A01;
        TFH tfh = c58745Tbw.A03;
        TNE tne = c58745Tbw.A02;
        S3A s3a = AbstractC57776Suy.A00;
        C57300Skn c57300Skn = tne.A01;
        boolean z4 = (c57300Skn == null || (c53587QQa = c57300Skn.A00) == null) ? false : c53587QQa.A01;
        TSM tsm = new TSM();
        tsm.A09 = s37;
        tsm.A0A = truncateAt;
        tsm.A0E = z4;
        tsm.A0D = true;
        tsm.A0B = tfh;
        tsm.A07 = AbstractC36435HSq.A0Y();
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicA00 = AbstractC41547JjP.A00(i10);
        Layout.Alignment alignment = JJX.A01;
        Layout.Alignment alignment2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? JJX.A01 : JJX.A00 : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        if (charSequence instanceof Spanned) {
            z = ((Spanned) charSequence).nextSpanTransition(-1, length, S3F.class) < length;
        }
        C0T6.A01("TextLayout:initLayout", -1047876740);
        try {
            if (!tfh.A06) {
                tfh.A03 = AbstractC57422Sn0.A00(AbstractC41547JjP.A00(tfh.A02), tfh.A04, tfh.A05);
                tfh.A06 = true;
            }
            BoringLayout.Metrics metrics = tfh.A03;
            int iA042 = AbstractC56225RyY.A04(fA01);
            if (metrics != null && tfh.A01() <= fA01 && !z) {
                tsm.A0F = true;
                if (iA042 < 0) {
                    str = "negative width";
                    throw AnonymousClass001.A0L(str);
                }
                layoutAIo = Build.VERSION.SDK_INT >= 33 ? AbstractC58546TNf.A01(metrics, alignment2, s37, truncateAt, charSequence, iA042, iA042, z4) : new BoringLayout(charSequence, s37, iA042, alignment2, 1.0f, 0.0f, metrics, z4, truncateAt, iA042);
                tsm.A08 = layoutAIo;
                C0T6.A00(1051194490);
                int iMin = Math.min(layoutAIo.getLineCount(), i3);
                tsm.A04 = iMin;
                int i11 = iMin - 1;
                tsm.A0C = iMin < i3 && (layoutAIo.getEllipsisCount(i11) > 0 || layoutAIo.getLineEnd(i11) != charSequence.length());
                if (tsm.A0E) {
                }
                tXlArr = null;
                if (tsm.A08.getText() instanceof Spanned) {
                }
                tsm.A0G = tXlArr;
                if (tXlArr == null) {
                }
                tsm.A05 = Math.max((int) (jA0K >> 32), (int) (jA0K2 >> 32));
                tsm.A02 = Math.max((int) (jA0K & KeyPairVersion.UINT32MAX), (int) (jA0K2 & KeyPairVersion.UINT32MAX));
                i8 = tsm.A04 - 1;
                layout = tsm.A08;
                if (layout.getLineStart(i8) != layout.getLineEnd(i8)) {
                    fontMetricsInt = null;
                    iA04 = 0;
                }
                tsm.A03 = iA04;
                tsm.A06 = fontMetricsInt;
                tsm.A00 = AbstractC41002JaZ.A00(layoutAIo.getPaint(), layoutAIo, i11);
                tsm.A01 = AbstractC41002JaZ.A01(layoutAIo.getPaint(), layoutAIo, i11);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return tsm;
            }
            tsm.A0F = false;
            int length2 = charSequence.length();
            U9H u9h = AbstractC57774Suw.A00;
            C57221Sj7 c57221Sj7 = new C57221Sj7();
            c57221Sj7.A0E = charSequence;
            c57221Sj7.A03 = length2;
            c57221Sj7.A0C = s37;
            c57221Sj7.A09 = iA042;
            c57221Sj7.A0B = textDirectionHeuristicA00;
            c57221Sj7.A0A = alignment2;
            c57221Sj7.A08 = i3;
            c57221Sj7.A0D = truncateAt;
            c57221Sj7.A02 = iA042;
            c57221Sj7.A00 = 1.0f;
            c57221Sj7.A05 = i2;
            c57221Sj7.A0F = z4;
            c57221Sj7.A0G = true;
            c57221Sj7.A01 = i5;
            c57221Sj7.A06 = i6;
            c57221Sj7.A07 = i7;
            c57221Sj7.A04 = i4;
            if (0 > length2) {
                str = "invalid start value";
            } else if (length2 > charSequence.length()) {
                str = "invalid end value";
            } else {
                if (iA042 >= 0) {
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    layoutAIo = u9h.AIo(c57221Sj7);
                    tsm.A08 = layoutAIo;
                    C0T6.A00(1051194490);
                    int iMin2 = Math.min(layoutAIo.getLineCount(), i3);
                    tsm.A04 = iMin2;
                    int i112 = iMin2 - 1;
                    tsm.A0C = iMin2 < i3 && (layoutAIo.getEllipsisCount(i112) > 0 || layoutAIo.getLineEnd(i112) != charSequence.length());
                    if (tsm.A0E) {
                        boolean z5 = tsm.A0F;
                        Layout layout2 = tsm.A08;
                        if (z5) {
                            C24750yX.A0K(layout2, "null cannot be cast to non-null type android.text.BoringLayout");
                            BoringLayout boringLayout = (BoringLayout) layout2;
                            if (Build.VERSION.SDK_INT >= 33) {
                                zBXR = AbstractC58546TNf.A02(boringLayout);
                            }
                            Layout layout3 = tsm.A08;
                            TextPaint paint = layout3.getPaint();
                            CharSequence text = layout3.getText();
                            Rect rectA00 = A00(paint, text, layout3.getLineStart(0), layout3.getLineEnd(0));
                            int lineAscent = layout3.getLineAscent(0);
                            int i12 = rectA00.top;
                            int topPadding = i12 >= lineAscent ? lineAscent - i12 : layout3.getTopPadding();
                            i9 = tsm.A04;
                            if (i9 != 1) {
                                int i13 = i9 - 1;
                                rectA00 = A00(paint, text, layout3.getLineStart(i13), layout3.getLineEnd(i13));
                            }
                            int lineDescent = layout3.getLineDescent(i9 - 1);
                            int i14 = rectA00.bottom;
                            int bottomPadding = i14 <= lineDescent ? i14 - lineDescent : layout3.getBottomPadding();
                            jA0K = (topPadding == 0 || bottomPadding != 0) ? AbstractC56224RyX.A0K(topPadding, bottomPadding) : AbstractC41547JjP.A00;
                        } else {
                            C24750yX.A0K(layout2, "null cannot be cast to non-null type android.text.StaticLayout");
                            zBXR = AbstractC57774Suw.A00.BXR((StaticLayout) layout2, tsm.A0D);
                        }
                        if (!zBXR) {
                            Layout layout32 = tsm.A08;
                            TextPaint paint2 = layout32.getPaint();
                            CharSequence text2 = layout32.getText();
                            Rect rectA002 = A00(paint2, text2, layout32.getLineStart(0), layout32.getLineEnd(0));
                            int lineAscent2 = layout32.getLineAscent(0);
                            int i122 = rectA002.top;
                            if (i122 >= lineAscent2) {
                            }
                            i9 = tsm.A04;
                            if (i9 != 1) {
                            }
                            int lineDescent2 = layout32.getLineDescent(i9 - 1);
                            int i142 = rectA002.bottom;
                            if (i142 <= lineDescent2) {
                            }
                            if (topPadding == 0) {
                            }
                        }
                    }
                    tXlArr = null;
                    if (tsm.A08.getText() instanceof Spanned) {
                        CharSequence text3 = tsm.A08.getText();
                        String strA00 = AbstractC36434HSp.A00(51);
                        C24750yX.A0K(text3, strA00);
                        if (Sn2.A00((Spanned) text3, TXl.class) || AbstractC56225RyY.A0H(tsm.A08) <= 0) {
                            CharSequence text4 = tsm.A08.getText();
                            C24750yX.A0K(text4, strA00);
                            tXlArr = (TXl[]) ((Spanned) text4).getSpans(0, AbstractC56225RyY.A0H(tsm.A08), TXl.class);
                        }
                    }
                    tsm.A0G = tXlArr;
                    if (tXlArr == null) {
                        int iMax = 0;
                        int iMax2 = 0;
                        for (TXl tXl : tXlArr) {
                            if (tXl.A03 < 0) {
                                iMax = Math.max(iMax, Math.abs(tXl.A03));
                            }
                            int i15 = tXl.A05;
                            if (i15 < 0) {
                                iMax2 = Math.max(iMax, Math.abs(i15));
                            }
                        }
                        jA0K2 = (iMax == 0 && iMax2 == 0) ? AbstractC41547JjP.A00 : AbstractC56224RyX.A0K(iMax, iMax2);
                    } else {
                        jA0K2 = AbstractC41547JjP.A00;
                    }
                    tsm.A05 = Math.max((int) (jA0K >> 32), (int) (jA0K2 >> 32));
                    tsm.A02 = Math.max((int) (jA0K & KeyPairVersion.UINT32MAX), (int) (jA0K2 & KeyPairVersion.UINT32MAX));
                    i8 = tsm.A04 - 1;
                    layout = tsm.A08;
                    if (layout.getLineStart(i8) != layout.getLineEnd(i8) && tXlArr != null && tXlArr.length != 0) {
                        SpannableString spannableString = new SpannableString("\u200b");
                        TXl tXl2 = (TXl) AbstractC061004r.A02(tXlArr);
                        int length3 = spannableString.length();
                        if (i8 == 0 || !(z2 = tXl2.A0A)) {
                            z2 = tXl2.A0A;
                            z3 = z2;
                        } else {
                            z3 = false;
                        }
                        spannableString.setSpan(new TXl(tXl2.A06, tXl2.A07, length3, z3, z2, tXl2.A08), 0, spannableString.length(), 33);
                        int length4 = spannableString.length();
                        boolean z6 = tsm.A0E;
                        boolean z7 = tsm.A0D;
                        Layout.Alignment alignment3 = JJW.A00;
                        U9H u9h2 = AbstractC57774Suw.A00;
                        C57221Sj7 c57221Sj72 = new C57221Sj7();
                        c57221Sj72.A0E = spannableString;
                        c57221Sj72.A03 = length4;
                        c57221Sj72.A0C = s37;
                        c57221Sj72.A09 = Integer.MAX_VALUE;
                        c57221Sj72.A0B = textDirectionHeuristicA00;
                        c57221Sj72.A0A = alignment3;
                        c57221Sj72.A08 = Integer.MAX_VALUE;
                        c57221Sj72.A0D = null;
                        c57221Sj72.A02 = Integer.MAX_VALUE;
                        c57221Sj72.A00 = 1.0f;
                        c57221Sj72.A05 = 0;
                        c57221Sj72.A0F = z6;
                        c57221Sj72.A0G = z7;
                        c57221Sj72.A01 = 0;
                        c57221Sj72.A06 = 0;
                        c57221Sj72.A07 = 0;
                        c57221Sj72.A04 = 0;
                        if (0 > length4) {
                            str2 = "invalid start value";
                        } else if (length4 <= spannableString.length()) {
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            StaticLayout staticLayoutAIo = u9h2.AIo(c57221Sj72);
                            fontMetricsInt = new Paint.FontMetricsInt();
                            fontMetricsInt.ascent = staticLayoutAIo.getLineAscent(0);
                            fontMetricsInt.descent = staticLayoutAIo.getLineDescent(0);
                            fontMetricsInt.top = staticLayoutAIo.getLineTop(0);
                            int lineBottom = staticLayoutAIo.getLineBottom(0);
                            fontMetricsInt.bottom = lineBottom;
                            iA04 = lineBottom - ((int) (tsm.A04(i112) - tsm.A05(i112)));
                        } else {
                            str2 = "invalid end value";
                        }
                        throw AnonymousClass001.A0L(str2);
                    }
                    fontMetricsInt = null;
                    iA04 = 0;
                    tsm.A03 = iA04;
                    tsm.A06 = fontMetricsInt;
                    tsm.A00 = AbstractC41002JaZ.A00(layoutAIo.getPaint(), layoutAIo, i112);
                    tsm.A01 = AbstractC41002JaZ.A01(layoutAIo.getPaint(), layoutAIo, i112);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return tsm;
                }
                str = "invalid width value";
            }
            throw AnonymousClass001.A0L(str);
        } catch (Throwable th) {
            C0T6.A00(-546180558);
            throw th;
        }
    }

    public static final void A02(UB7 ub7, C58743Tbu c58743Tbu) {
        Canvas canvasA00 = AbstractC58481TIl.A00(ub7);
        TSM tsm = c58743Tbu.A01;
        boolean z = tsm.A0C;
        if (z) {
            canvasA00.save();
            canvasA00.clipRect(0.0f, 0.0f, Constraints.A01(c58743Tbu.A00), c58743Tbu.ArN());
        }
        if (canvasA00.getClipBounds(tsm.A07)) {
            int i = tsm.A05;
            if (i != 0) {
                canvasA00.translate(0.0f, i);
            }
            C37047Hhg c37047Hhg = AbstractC41547JjP.A01;
            c37047Hhg.A00 = canvasA00;
            tsm.A08.draw(c37047Hhg);
            if (i != 0) {
                canvasA00.translate(0.0f, (-1.0f) * i);
            }
        }
        if (z) {
            canvasA00.restore();
        }
    }

    @Override // p000X.InterfaceC60095U7p
    public float ArN() {
        TSM tsm = this.A01;
        boolean z = tsm.A0C;
        Layout layout = tsm.A08;
        return (z ? layout.getLineBottom(tsm.A04 - 1) : layout.getHeight()) + tsm.A05 + tsm.A02 + tsm.A03;
    }
}
