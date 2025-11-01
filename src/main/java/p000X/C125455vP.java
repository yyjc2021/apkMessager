package p000X;

import android.graphics.Paint;
import android.text.TextPaint;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.5vP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C125455vP {
    public final StringBuilder A01 = new StringBuilder(30);
    public final C53762aQ A00 = (C53762aQ) AbstractC272018e.A05(65553);

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0159 A[PHI: r11
      0x0159: PHI (r11v4 int) = (r11v2 int), (r11v5 int) binds: [B:56:0x00fb, B:74:0x0152] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J75 A00(TextPaint textPaint, List list, float[] fArr, float f, float f2, int i) {
        float f3;
        float f4;
        int length;
        char c;
        C24750yX.A0G(textPaint, 4);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        float f5 = fontMetrics.bottom - fontMetrics.top;
        float fMax = (float) Math.max(f2, f5);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C74073aW c74073aWA02 = AbstractC29311Iu.A02(list.iterator());
        C24750yX.A0C(c74073aWA02);
        int size = list.size();
        C53762aQ c53762aQ = this.A00;
        char c2 = C3G5.A02.contains(((Locale) c53762aQ.A01.get()).getLanguage()) ? '\u3001' : ',';
        float fMeasureText = textPaint.measureText(String.valueOf(c2));
        StringBuilder sbA0l = AnonymousClass001.A0l(100);
        int i2 = -1;
        while (i > 0 && size > 0 && fMax >= f5) {
            i--;
            fMax -= f5;
            sbA0l.setLength(0);
            float f6 = f;
            while (true) {
                if (!c74073aWA02.hasNext()) {
                    break;
                }
                String str = (String) c74073aWA02.A00();
                boolean zA1N = AnonymousClass001.A1N(sbA0l.length());
                StringBuilder sb = this.A01;
                sb.setLength(0);
                if (zA1N) {
                    sb.append(c53762aQ.A00());
                }
                sb.append((CharSequence) str);
                float fMeasureText2 = textPaint.measureText(sb, 0, sb.length());
                if (size > 1) {
                    if (i > 0) {
                        f3 = fMeasureText2 + fMeasureText;
                        if (fMax < f5) {
                            if (f3 >= f6) {
                                sbA0l.append(c2);
                                break;
                            }
                            c74073aWA02.next();
                            size--;
                            if (sbA0l.length() > 0) {
                                sbA0l.append(c53762aQ.A00());
                            }
                            sbA0l.append(str);
                        }
                    }
                    int i3 = size;
                    if (size != 1) {
                        if (f6 < fMeasureText2) {
                            i2 = 1;
                        } else {
                            if (sbA0l.length() > 0) {
                                sbA0l.append(c53762aQ.A00());
                            }
                            sbA0l.append(str);
                        }
                        c74073aWA02.next();
                        size = 0;
                    } else {
                        if (fArr == null || (length = fArr.length) == 0) {
                            f4 = 0.0f;
                        } else {
                            if (length == 1 || size < 10) {
                                c = 0;
                            } else {
                                c = 2;
                                if (length == 2 || size < 100) {
                                    f4 = fArr[1];
                                }
                            }
                            f4 = fArr[c];
                        }
                        if (f6 - fMeasureText2 < f4) {
                            if (size < 5) {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                while (c74073aWA02.hasNext()) {
                                    size--;
                                    String str2 = (String) c74073aWA02.next();
                                    if (sbA0l.length() != 0 || sbA0k.length() != 0) {
                                        sbA0k.append(c53762aQ.A00());
                                    }
                                    sbA0k.append(str2);
                                }
                                sb.setLength(0);
                                sb.append((CharSequence) sbA0k);
                                if (textPaint.measureText(sb, 0, sb.length()) <= f6) {
                                    sbA0l.append((CharSequence) sbA0k);
                                } else {
                                    if (sbA0l.length() == 0) {
                                        float f7 = f6 - f4;
                                        StringBuilder sbA0l2 = AnonymousClass001.A0l(3);
                                        sbA0l2.append("\u2026");
                                        sbA0l2.append(c53762aQ.A00());
                                        float fMeasureText3 = textPaint.measureText(sbA0l2, 0, sbA0l2.length());
                                        int length2 = str.length();
                                        float fMeasureText4 = textPaint.measureText(str);
                                        while (f7 < fMeasureText4 && length2 > sbA0l2.length()) {
                                            length2 -= Character.charCount(str.codePointBefore(length2));
                                            fMeasureText4 = textPaint.measureText(str, 0, length2) + fMeasureText3;
                                        }
                                        if (f7 >= fMeasureText4) {
                                            sbA0l.append(C24750yX.A05(str, 0, length2));
                                            sbA0l.append("\u2026");
                                            i3--;
                                        }
                                    }
                                    i2 = i3;
                                }
                            }
                        }
                        c74073aWA02.next();
                        size--;
                        if (sbA0l.length() > 0) {
                        }
                        sbA0l.append(str);
                    }
                } else {
                    f3 = fMeasureText2;
                    if (i > 0) {
                        if (fMax < f5) {
                            int i32 = size;
                            if (size != 1) {
                            }
                        }
                    }
                }
                f6 -= fMeasureText2;
            }
            if (sbA0l.length() != 0) {
                arrayListA0t.add(C24750yX.A03(sbA0l));
            }
        }
        J75 j75 = new J75();
        j75.A01 = arrayListA0t;
        j75.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j75;
    }
}
