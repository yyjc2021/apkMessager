package p000X;

import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ParagraphStyle;

@Deprecated
/* renamed from: X.Jtd */
/* loaded from: classes8.dex */
public abstract class AbstractC42005Jtd {
    public static int A00(JTW jtw, CharSequence charSequence, int i) {
        C40288J8j c40288J8j;
        int lineEnd;
        int iA02;
        int iA022;
        int i2 = -1;
        if (!AbstractC29281Ij.A0A(charSequence)) {
            CharSequence charSequenceA03 = AbstractC29281Ij.A03(charSequence, true);
            Integer num = jtw.A02;
            if (num != null) {
                int iIntValue = num.intValue();
                Integer num2 = jtw.A01;
                int iMin = Math.min(charSequenceA03.length(), num2 != null ? num2.intValue() : Integer.MAX_VALUE);
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    if (i3 >= iMin) {
                        break;
                    }
                    if (charSequenceA03.charAt(i3) == '\n') {
                        i4++;
                    }
                    if (i4 >= iIntValue) {
                        if ((charSequenceA03 instanceof Spanned) && (charSequenceA03.length() <= i3 || charSequenceA03.charAt(i3) == '\n')) {
                            Spanned spanned = (Spanned) charSequenceA03;
                            int i5 = i3 + 1;
                            ParagraphStyle[] paragraphStyleArr = (ParagraphStyle[]) spanned.getSpans(0, i5, ParagraphStyle.class);
                            int length = paragraphStyleArr.length - 1;
                            while (true) {
                                if (length < 0) {
                                    break;
                                }
                                int spanStart = spanned.getSpanStart(paragraphStyleArr[length]);
                                int spanEnd = spanned.getSpanEnd(paragraphStyleArr[length]);
                                if (spanStart < i3 && spanEnd == i5) {
                                    i3 = i5;
                                    break;
                                }
                                length--;
                            }
                        }
                        if (i3 < charSequenceA03.length() && i3 != -1) {
                            i2 = i3;
                        }
                    } else {
                        i3++;
                    }
                }
            }
            Integer num3 = jtw.A01;
            if (num3 != null && (iA022 = A02(charSequenceA03, num3.intValue(), i)) != -1 && (i2 == -1 || i2 > iA022)) {
                i2 = iA022;
            }
            Integer num4 = jtw.A03;
            if (num4 != null && (c40288J8j = jtw.A00) != null) {
                Layout layoutA03 = A03(c40288J8j, charSequenceA03, false);
                int iIntValue2 = num4.intValue();
                if (layoutA03 != null && iIntValue2 < layoutA03.getLineCount() && (lineEnd = layoutA03.getLineEnd(iIntValue2 - 1)) > 0 && (iA02 = A02(charSequenceA03, lineEnd, i)) != -1 && (i2 == -1 || i2 > iA02)) {
                    return iA02;
                }
            }
        }
        return i2;
    }

    public static int A01(JTW jtw, CharSequence charSequence, String str) {
        C40288J8j c40288J8j;
        int length;
        int i;
        if (!AbstractC29281Ij.A0A(charSequence)) {
            CharSequence charSequenceA03 = AbstractC29281Ij.A03(charSequence, true);
            Integer num = jtw.A03;
            if (num != null && (c40288J8j = jtw.A00) != null) {
                Layout layoutA03 = A03(c40288J8j, charSequenceA03, true);
                int iIntValue = num.intValue();
                try {
                    C02M.A05("truncation#NoLayoutCreation", -1920145723);
                    if (layoutA03 != null && iIntValue <= layoutA03.getLineCount()) {
                        int i2 = iIntValue - 1;
                        if (layoutA03.getEllipsisCount(i2) != 0) {
                            int lineStart = layoutA03.getLineStart(i2);
                            int ellipsisStart = lineStart + layoutA03.getEllipsisStart(i2);
                            int i3 = 0;
                            CharSequence charSequenceA032 = AbstractC29281Ij.A03(charSequenceA03.subSequence(0, ellipsisStart), false);
                            if (layoutA03.getLineForOffset(charSequenceA032.length() - 1) < i2) {
                                length = charSequenceA032.length();
                                i = -1532822722;
                            } else {
                                CharSequence charSequenceA033 = AbstractC29281Ij.A03(charSequenceA03.subSequence(lineStart, ellipsisStart), false);
                                while (true) {
                                    if (i3 < charSequenceA033.length()) {
                                        char cCharAt = charSequenceA033.charAt(i3);
                                        if (Character.isAlphabetic(cCharAt) || Character.isDigit(cCharAt)) {
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        int i4 = iIntValue - 2;
                                        if (i4 >= 0) {
                                            lineStart = layoutA03.getLineStart(i4);
                                            charSequenceA033 = AbstractC29281Ij.A03(charSequenceA03.subSequence(lineStart, layoutA03.getLineEnd(i4)), false);
                                        }
                                    }
                                }
                                TextPaint paint = layoutA03.getPaint();
                                int length2 = charSequenceA033.length();
                                int i5 = 0;
                                do {
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append((Object) charSequenceA033);
                                    sbA0k.append("\u2026");
                                    if (paint.measureText(C18P.A0n(" ", str, sbA0k)) <= c40288J8j.A03) {
                                        break;
                                    }
                                    i5++;
                                    if (length2 - i5 < 0) {
                                        break;
                                    }
                                    charSequenceA033 = charSequenceA033.subSequence(0, length2 - i5);
                                } while (!AbstractC29281Ij.A0A(charSequenceA033));
                                length = lineStart + charSequenceA033.length();
                                i = -646567020;
                            }
                            C02M.A00(i);
                            if (length != -1) {
                                return length;
                            }
                        }
                    }
                    C02M.A00(-689418814);
                    return -1;
                } catch (Throwable th) {
                    C02M.A00(-82161705);
                    throw th;
                }
            }
        }
        return -1;
    }

    public static int A02(CharSequence charSequence, int i, int i2) {
        if (charSequence.length() <= i2 + i) {
            return -1;
        }
        int iA06 = AbstractC22358AkJ.A06(AbstractC29281Ij.A03(charSequence.subSequence(0, i), false).toString());
        while (true) {
            if ((!Character.isLowSurrogate(charSequence.charAt(iA06)) && !Character.isHighSurrogate(charSequence.charAt(iA06))) || iA06 <= 0) {
                return iA06;
            }
            iA06--;
        }
    }

    public static Layout A03(C40288J8j c40288J8j, CharSequence charSequence, boolean z) {
        C50122Iq c50122Iq = new C50122Iq();
        c50122Iq.A0G(charSequence);
        int i = c40288J8j.A03;
        c50122Iq.A00 = i;
        c50122Iq.A01 = 2;
        c50122Iq.A0E(c40288J8j.A05);
        c50122Iq.A04(c40288J8j.A00);
        c50122Iq.A0A(c40288J8j.A02);
        c50122Iq.A0D(c40288J8j.A04);
        c50122Iq.A05 = false;
        if (z) {
            c50122Iq.A0B(i, 1);
            int i2 = c40288J8j.A01;
            c50122Iq.A0F(i2 >= 0 ? TextUtils.TruncateAt.END : null);
            c50122Iq.A08(i2 >= 0 ? i2 : Integer.MAX_VALUE);
        }
        return c50122Iq.A00();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannableString A04(CharacterStyle characterStyle, JTW jtw, CharSequence charSequence, String str) {
        boolean z;
        String str2;
        String str3;
        if (characterStyle != null) {
            z = AbstractC29281Ij.A0A(str) ? false : true;
        }
        String str4 = "";
        int iA01 = jtw.A04 ? A01(jtw, charSequence, z ? str : "") : A00(jtw, charSequence, z ? AbstractC22358AkJ.A06(str) : 0);
        if (iA01 == -1) {
            return null;
        }
        CharSequence charSequenceA00 = AbstractC40472JFr.A00(iA01, charSequence);
        charSequenceA00.length();
        if (z) {
            str2 = " ";
            SpannableString spannableStringValueOf = SpannableString.valueOf(str);
            spannableStringValueOf.setSpan(characterStyle, 0, str.length(), 33);
            str3 = spannableStringValueOf;
        } else {
            str2 = "";
            str3 = str4;
        }
        SpannableString spannableStringValueOf2 = SpannableString.valueOf(TextUtils.concat(charSequenceA00, "", "\u2026", str2, str3));
        for (ParagraphStyle paragraphStyle : (ParagraphStyle[]) spannableStringValueOf2.getSpans(0, spannableStringValueOf2.length(), ParagraphStyle.class)) {
            int spanEnd = spannableStringValueOf2.getSpanEnd(paragraphStyle);
            int length = spannableStringValueOf2.length();
            if (spanEnd != 0 && spanEnd != length) {
                spanEnd--;
                while (spanEnd < length && spannableStringValueOf2.charAt(spanEnd) != '\n') {
                    spanEnd++;
                }
                if (spanEnd != length) {
                    spanEnd++;
                }
            }
            spannableStringValueOf2.setSpan(paragraphStyle, spannableStringValueOf2.getSpanStart(paragraphStyle), spanEnd, spannableStringValueOf2.getSpanFlags(paragraphStyle));
        }
        return spannableStringValueOf2;
    }

    public static boolean A05(JTW jtw, CharSequence charSequence, String str) {
        int iA00;
        boolean zA0A = AbstractC29281Ij.A0A(str);
        if (jtw.A04) {
            if (zA0A) {
                str = "";
            }
            iA00 = A01(jtw, charSequence, str);
        } else {
            iA00 = A00(jtw, charSequence, !zA0A ? AbstractC22358AkJ.A06(str) : 0);
        }
        return iA00 != -1;
    }
}
