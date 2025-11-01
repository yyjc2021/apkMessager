package p000X;

import android.graphics.Typeface;
import android.text.Editable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KL9 implements InterfaceC89164Ds {
    public final /* synthetic */ JZS A00;
    public final /* synthetic */ C41957JsS A01;
    public final /* synthetic */ String A02;

    public KL9(JZS jzs, C41957JsS c41957JsS, String str) {
        this.A00 = jzs;
        this.A01 = c41957JsS;
        this.A02 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007e A[PHI: r5
      0x007e: PHI (r5v3 int) = (r5v0 int), (r5v4 int) binds: [B:32:0x007c, B:30:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0086 A[PHI: r5
      0x0086: PHI (r5v2 int) = (r5v0 int), (r5v3 int) binds: [B:32:0x007c, B:34:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e4  */
    @Override // p000X.InterfaceC89164Ds
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List ALt(JTX jtx) {
        boolean z;
        JZ1 jz1;
        J9L j9l;
        int i;
        int i2;
        boolean z2;
        Object styleSpan;
        EnumC39889IwY enumC39889IwY;
        EnumC39889IwY enumC39889IwY2;
        C24750yX.A0G(jtx, 0);
        JZS jzs = this.A00;
        if (jzs.A00 > 1) {
            z = true;
            CharSequence charSequenceSubSequence = jtx.A02.subSequence(jtx.A01, jtx.A00);
            int length = charSequenceSubSequence.length();
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                }
                if (charSequenceSubSequence.charAt(i3) != '#') {
                    break;
                }
                i3++;
            }
            Map map = jzs.A04;
            EnumC39889IwY[] enumC39889IwYArrValues = EnumC39889IwY.values();
            int length2 = enumC39889IwYArrValues.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length2) {
                    enumC39889IwY = null;
                    break;
                }
                enumC39889IwY = enumC39889IwYArrValues[i4];
                if (enumC39889IwY.level == i3) {
                    break;
                }
                i4++;
            }
            jz1 = (JZ1) map.get(enumC39889IwY);
            if (jz1 == null) {
                jz1 = C41957JsS.A0P;
            }
            Map map2 = jzs.A03;
            EnumC39889IwY[] enumC39889IwYArrValues2 = EnumC39889IwY.values();
            int length3 = enumC39889IwYArrValues2.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length3) {
                    enumC39889IwY2 = null;
                    break;
                }
                enumC39889IwY2 = enumC39889IwYArrValues2[i5];
                if (enumC39889IwY2.level == i3) {
                    break;
                }
                i5++;
            }
            j9l = (J9L) map2.get(enumC39889IwY2);
        } else {
            z = false;
            jz1 = null;
            j9l = null;
        }
        int i6 = jzs.A02;
        int i7 = jzs.A01;
        if (j9l != null) {
            i = j9l.A01;
            if (Integer.valueOf(i) == null) {
                i = 0;
                if (j9l != null) {
                    i2 = j9l.A00;
                    if (Integer.valueOf(i2) == null) {
                        i2 = 0;
                    }
                }
            }
        }
        int i8 = jtx.A01;
        boolean zA1O = AnonymousClass001.A1O(i8);
        int i9 = jtx.A00;
        Editable editable = jtx.A02;
        boolean zA1P = AnonymousClass001.A1P(i9, editable.length());
        if (z) {
            String strA0u = AbstractC22356AkH.A0u(editable, i8, editable.length());
            String str = this.A02;
            int iA04 = AbstractC18130li.A04(strA0u, '\n', 0);
            if (iA04 != -1) {
                C24750yX.A0G(strA0u, 0);
                int length4 = strA0u.length();
                if (iA04 == length4 - 1) {
                    z2 = false;
                } else {
                    int i10 = iA04 + 1;
                    int iA042 = AbstractC18130li.A04(strA0u, '\n', i10);
                    if (iA042 == -1) {
                        iA042 = length4;
                    }
                    boolean zA1V = C18O.A1V(strA0u.subSequence(i10, iA042).toString(), Pattern.compile(AbstractC10760Rg.A0k("(^", str, C18M.A00(314)), 8));
                    z2 = true;
                    if (!zA1V) {
                    }
                }
            }
        }
        Integer num = jz1 != null ? jz1.A02 : null;
        C42166Jyl c42166Jyl = new C42166Jyl();
        c42166Jyl.A07 = i6;
        c42166Jyl.A06 = i7;
        c42166Jyl.A05 = i;
        c42166Jyl.A00 = i2;
        c42166Jyl.A0B = zA1O;
        c42166Jyl.A09 = zA1P;
        c42166Jyl.A0A = z2;
        c42166Jyl.A08 = num;
        c42166Jyl.A01 = Integer.MAX_VALUE;
        c42166Jyl.A03 = Integer.MAX_VALUE;
        c42166Jyl.A04 = Integer.MAX_VALUE;
        c42166Jyl.A02 = Integer.MAX_VALUE;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (z) {
            styleSpan = new TypefaceSpan(Typeface.create(Typeface.DEFAULT, jz1 != null ? jz1.A01 : 700, false));
        } else {
            styleSpan = new StyleSpan(1);
        }
        ArrayList arrayListA1E = AbstractC16250gj.A1E(c42166Jyl, styleSpan);
        if (z) {
            arrayListA1E.add(new AbsoluteSizeSpan(AbstractC36438HSt.A0A(this.A01.A01, jz1 != null ? jz1.A00 : 16.0f, 2)));
        }
        return arrayListA1E;
    }
}
