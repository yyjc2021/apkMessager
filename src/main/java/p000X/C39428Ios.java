package p000X;

import android.graphics.Paint;
import android.text.Editable;
import android.text.Spanned;
import android.text.style.LineHeightSpan;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.Ios */
/* loaded from: classes8.dex */
public final class C39428Ios extends C39431Iov implements LineHeightSpan {
    public final float A00;
    public final String A01;
    public final int A02;
    public final int A03;
    public final boolean A04;

    public C39428Ios(Editable editable, DisplayMetrics displayMetrics, int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2) {
        String strA09;
        StringBuilder sbA0k;
        super(editable, displayMetrics, i, i2, i3, i4);
        this.A03 = i5;
        this.A04 = z2;
        this.A02 = i6;
        if (!z || i == 0) {
            strA09 = AbstractC10760Rg.A09('.', ((AbstractC39426Ioq) this).A01);
        } else {
            int i7 = ((AbstractC39426Ioq) this).A01;
            if (i == 1) {
                sbA0k = AnonymousClass001.A0k();
                while (i7 > 0) {
                    int i8 = i7 - 1;
                    sbA0k.insert(0, (char) ((i8 % 26) + 97));
                    i7 = i8 / 26;
                }
            } else if (i7 > 0) {
                int[] iArr = {SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
                int i9 = 0;
                String[] strArr = {"m", "cm", "d", "cd", "c", "xc", OG9.__redex_internal_original_name, "xl", "x", "ix", "v", "iv", "i"};
                sbA0k = AnonymousClass001.A0k();
                while (true) {
                    if (i7 < iArr[i9]) {
                        i9++;
                        if (i9 >= 13) {
                            break;
                        }
                    } else {
                        sbA0k.append(strArr[i9]);
                        i7 -= iArr[i9];
                    }
                }
            } else {
                strA09 = "";
            }
            sbA0k.append('.');
            strA09 = C24750yX.A03(sbA0k);
        }
        this.A01 = strA09;
        this.A00 = TypedValue.applyDimension(2, 8.0f, displayMetrics);
        ((AbstractC42158Jyd) this).A00 = TypedValue.applyDimension(2, 28.0f, displayMetrics) * (i + 1);
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int i5;
        C18O.A1N(charSequence, 0, fontMetricsInt);
        Spanned spanned = (Spanned) charSequence;
        spanned.getSpanStart(this);
        boolean zA1U = C18O.A1U(i2, spanned.getSpanEnd(this));
        if (this.A04) {
            int i6 = fontMetricsInt.descent;
            int i7 = fontMetricsInt.ascent;
            int i8 = i6 - i7;
            int i9 = this.A03;
            if (i8 > i9) {
                float f = i9 / i8;
                fontMetricsInt.ascent = (int) (i7 * f);
                i5 = (int) (i6 * f);
                fontMetricsInt.descent = i5;
            } else {
                int i10 = i9 - i8;
                i5 = i6 + (i10 / 2);
                fontMetricsInt.descent = i5;
                fontMetricsInt.ascent = i7 - (i10 / 2);
            }
            if (zA1U) {
                int i11 = this.A02;
                fontMetricsInt.descent = i5 + i11;
                fontMetricsInt.bottom += i11;
            }
        }
    }
}
