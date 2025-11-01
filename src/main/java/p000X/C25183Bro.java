package p000X;

import android.graphics.Color;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import java.text.BreakIterator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bro, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25183Bro extends C1H4 {
    public static final int A08 = C2IH.A0B.textSizeSp;
    public int A00;
    public long A01;
    public C29X A02;
    public C29W A03;
    public JLH A04;
    public String A05;
    public Function0 A06;
    public boolean A07;

    public static final int A05(String str, int i) {
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        int i2 = 0;
        int iCurrent = 0;
        while (i2 < i && characterInstance.next() != -1) {
            iCurrent = characterInstance.current();
            i2++;
        }
        return i2 != i ? str.length() : iCurrent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008f  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        int iA05;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29666DwL.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29668DwN.A00);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29665DwK.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C29667DwM.A00);
        C2JG c2jgA004 = C2JB.A00(c479229a, C29669DwO.A00);
        C2JI.A00(c479229a, new C22552AnX(24, c2jgA003, c2jgA002, c2jgA004, this, c1075453gA00, c2jgA00), new Object[]{this.A05});
        C2JI.A00(c479229a, new HZH(this, 14), new Object[]{c2jgA004.A00()});
        String strA0q = AbstractC22352AkD.A0q(c2jgA003);
        int iA08 = AbstractC165627oS.A08(c2jgA00);
        int iA082 = AbstractC165627oS.A08(c2jgA002);
        if (this.A07) {
            int length = strA0q.length();
            if (length == 0 || iA08 <= 0) {
                strA0q = "";
            } else {
                BreakIterator characterInstance = BreakIterator.getCharacterInstance();
                characterInstance.setText(strA0q);
                int i = 0;
                while (characterInstance.next() != -1) {
                    i++;
                }
                int iA052 = iA08 >= i ? length : A05(strA0q, iA08);
                if (iA052 < length) {
                    int iA04 = AbstractC18130li.A04(strA0q, ' ', iA052 + 1);
                    Integer numValueOf = Integer.valueOf(iA04);
                    if (iA04 < 0 || numValueOf == null) {
                        iA04 = length;
                    }
                    if (AbstractC165627oS.A08(c2jgA004) != iA04) {
                        AbstractC22353AkE.A1N(c2jgA004, iA04);
                    }
                    SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(C24750yX.A05(strA0q, 0, iA04));
                    for (int iMin = Math.min(iA08, 5); -1 < iMin; iMin--) {
                        if (iA08 - iMin >= iA082) {
                            int i2 = iA08 - iMin;
                            if (i2 >= i || (iA05 = A05(strA0q, i2)) >= length) {
                                break;
                            }
                            int iA053 = A05(strA0q, i2 + 1);
                            float f = iMin / 5.0f;
                            if (f > 1.0f) {
                                f = 1.0f;
                            }
                            int i3 = this.A00;
                            spannableStringBuilderA0A.setSpan(new ForegroundColorSpan(Color.argb((int) (f * 255.0f), Color.red(i3), Color.green(i3), Color.blue(i3))), iA05, iA053, 33);
                        }
                    }
                    if (spannableStringBuilderA0A.length() > iA052) {
                        AbstractC165607oQ.A1H(spannableStringBuilderA0A, new ForegroundColorSpan(0), iA052, 33);
                    }
                    strA0q = spannableStringBuilderA0A;
                }
            }
        }
        C29X c29x = this.A02;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        C29X c29xA0b = AbstractC22362AkN.A0b(null, EnumC49692Gu.A06, C0RG.A0j, 0);
        C29W c29w = this.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A02;
        int i4 = this.A00;
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V.A00, strA0q, 0, i4);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 0, Float.floatToRawIntBits(C2IH.A08.textSizeSp) | 9221683186994511872L);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A30(c29w);
        c2imA0Y.A2k(0);
        c2imA0Y.A31(enumC49722Gy);
        c2imA0Y.A2V();
        c2imA0Y.A37(false);
        c2imA0Y.A2m(0);
        c2imA0Y.A2T();
        c2imA0Y.A33(null);
        AbstractC22361AkM.A1M(c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A01.A03 = AbstractC22358AkJ.A01(c2h4A0V, 9221683186994511872L | Float.floatToRawIntBits(A08));
        c2imA0Y.A2S();
        c2imA0Y.A39(false);
        c2imA0Y.A35(false);
        c2imA0Y.A38(false);
        c2imA0Y.A36(true);
        c2imA0Y.A1m(null);
        AbstractC165637oT.A14(null, c2h4A0V, c29xA0b, c2imA0Y);
        return C2H5.A0F(c41681s6, c2h4A0V, c29x);
    }
}
