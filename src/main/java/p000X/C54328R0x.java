package p000X;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.common.collect.ImmutableList;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* renamed from: X.R0x, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54328R0x implements InterfaceC55784RpY {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public C6OJ A04;
    public String A05;
    public boolean A06;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        Object styleSpan;
        if (i != i2) {
            int i6 = i5 | 33;
            int i7 = 1;
            boolean zA1N = AnonymousClass001.A1N(i & 1);
            boolean zA1N2 = AnonymousClass001.A1N(i & 2);
            if (!zA1N) {
                if (zA1N2) {
                    i7 = 2;
                }
                if ((i & 4) == 0) {
                    styleSpan = new UnderlineSpan();
                } else if (zA1N || zA1N2) {
                    return;
                } else {
                    styleSpan = new StyleSpan(0);
                }
                spannableStringBuilder.setSpan(styleSpan, i3, i4, i6);
            }
            if (zA1N2) {
                i7 = 3;
            }
            spannableStringBuilder.setSpan(new StyleSpan(i7), i3, i4, i6);
            if ((i & 4) == 0) {
            }
            spannableStringBuilder.setSpan(styleSpan, i3, i4, i6);
        }
    }

    @Override // p000X.InterfaceC55784RpY
    public void CgT(InterfaceC56100Rvq interfaceC56100Rvq, C53427QGw c53427QGw, byte[] bArr, int i, int i2) {
        String strA0Q;
        ImmutableList immutableListM411of;
        C6OJ c6oj = this.A04;
        c6oj.A0Z(bArr, i + i2);
        c6oj.A0X(i);
        AbstractC116205dI.A05(C18O.A1U(c6oj.A05(), 2));
        int iA0G = c6oj.A0G();
        if (iA0G == 0) {
            strA0Q = "";
        } else {
            int i3 = c6oj.A01;
            Charset charsetA0R = c6oj.A0R();
            int i4 = iA0G - (c6oj.A01 - i3);
            if (charsetA0R == null) {
                charsetA0R = StandardCharsets.UTF_8;
            }
            strA0Q = c6oj.A0Q(charsetA0R, i4);
        }
        if (strA0Q.isEmpty()) {
            immutableListM411of = ImmutableList.m410of();
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strA0Q);
            A00(spannableStringBuilder, this.A03, 0, 0, spannableStringBuilder.length(), 16711680);
            int i5 = this.A02;
            int length = spannableStringBuilder.length();
            if (i5 != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan((i5 >>> 8) | ((i5 & 255) << 24)), 0, length, 16711713);
            }
            String str = this.A05;
            int length2 = spannableStringBuilder.length();
            if (str != "sans-serif") {
                spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length2, 16711713);
            }
            float fA04 = this.A00;
            while (c6oj.A05() >= 8) {
                int i6 = c6oj.A01;
                int iA06 = c6oj.A06();
                int iA062 = c6oj.A06();
                if (iA062 == 1937013100) {
                    AbstractC116205dI.A05(c6oj.A05() >= 2);
                    int iA0G2 = c6oj.A0G();
                    for (int i7 = 0; i7 < iA0G2; i7++) {
                        AbstractC116205dI.A05(C18O.A1U(c6oj.A05(), 12));
                        int iA0G3 = c6oj.A0G();
                        int iA0G4 = c6oj.A0G();
                        int iA0B = AbstractC50863Ofy.A0B(c6oj, 2);
                        int iA0B2 = AbstractC50865Og0.A0B(c6oj, 1);
                        if (iA0G4 > spannableStringBuilder.length()) {
                            AbstractC116545dq.A04("Tx3gParser", AbstractC10760Rg.A0q("Truncating styl end (", ") to cueText.length() (", ").", iA0G4, spannableStringBuilder.length()));
                            iA0G4 = spannableStringBuilder.length();
                        }
                        if (iA0G3 >= iA0G4) {
                            AbstractC116545dq.A04("Tx3gParser", AbstractC10760Rg.A0q("Ignoring styl with start (", ") >= end (", ").", iA0G3, iA0G4));
                        } else {
                            A00(spannableStringBuilder, iA0B, this.A03, iA0G3, iA0G4, 0);
                            if (iA0B2 != this.A02) {
                                spannableStringBuilder.setSpan(new ForegroundColorSpan((iA0B2 >>> 8) | ((iA0B2 & 255) << 24)), iA0G3, iA0G4, 33);
                            }
                        }
                    }
                } else if (iA062 == 1952608120 && this.A06) {
                    AbstractC116205dI.A05(c6oj.A05() >= 2);
                    fA04 = AbstractC50867Og2.A04(this.A01, c6oj.A0G());
                }
                c6oj.A0X(i6 + iA06);
            }
            immutableListM411of = ImmutableList.m411of((Object) new C53730QZt(null, null, null, spannableStringBuilder, fA04, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, 0.0f, 0, 0, Integer.MIN_VALUE, Integer.MIN_VALUE, -16777216, Integer.MIN_VALUE, 0, false));
        }
        InterfaceC56100Rvq.A00(interfaceC56100Rvq, immutableListM411of);
    }

    @Override // p000X.InterfaceC55784RpY
    public /* synthetic */ InterfaceC55899Rs1 CgY(byte[] bArr, int i, int i2) {
        throw C0RU.createAndThrow();
    }
}
