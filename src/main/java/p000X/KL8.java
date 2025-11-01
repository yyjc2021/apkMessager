package p000X;

import android.graphics.Typeface;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KL8 implements InterfaceC89164Ds {

    /* renamed from: $t */
    public final int f2454$t;
    public final Object A00;
    public final Object A01;

    public KL8(Object obj, Object obj2, int i) {
        this.f2454$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c8 A[PHI: r6
      0x00c8: PHI (r6v3 int) = (r6v0 int), (r6v4 int) binds: [B:48:0x00c6, B:46:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d0 A[PHI: r6
      0x00d0: PHI (r6v2 int) = (r6v0 int), (r6v3 int) binds: [B:48:0x00c6, B:50:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC89164Ds
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List ALt(JTX jtx) {
        boolean z;
        int i;
        C54222bM c54222bM;
        IF2 if2;
        int i2;
        int i3;
        Object styleSpan;
        EnumC140136h7 enumC140136h7;
        EnumC140136h7 enumC140136h72;
        if (this.f2454$t != 0) {
            C24750yX.A0G(jtx, 0);
            String strA0r = AbstractC93744aC.A0r(AbstractC22356AkH.A0u(jtx.A02, jtx.A01, jtx.A00));
            boolean z2 = true;
            if (!AbstractC22352AkD.A0y("^\\s*[*-]\\s+.*").A08(strA0r) && !AbstractC22352AkD.A0y("^\\s*[1-9][0-9]?\\.\\s+.*").A08(strA0r)) {
                z2 = false;
            }
            J9M j9m = (J9M) this.A00;
            int i4 = z2 ? j9m.A00 : j9m.A01;
            C42165Jyk c42165Jyk = new C42165Jyk();
            c42165Jyk.A00 = i4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return C24750yX.A07(c42165Jyk);
        }
        C24750yX.A0G(jtx, 0);
        C127095yq c127095yq = (C127095yq) this.A00;
        if (c127095yq.A00 > 1) {
            z = true;
            CharSequence charSequenceSubSequence = jtx.A02.subSequence(jtx.A01, jtx.A00);
            int length = charSequenceSubSequence.length();
            i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                }
                if (charSequenceSubSequence.charAt(i) != '#') {
                    break;
                }
                i++;
            }
        } else {
            z = false;
            i = 1;
        }
        if (z) {
            Map map = c127095yq.A04;
            EnumC140136h7[] enumC140136h7ArrValues = EnumC140136h7.values();
            int length2 = enumC140136h7ArrValues.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length2) {
                    enumC140136h7 = null;
                    break;
                }
                enumC140136h7 = enumC140136h7ArrValues[i5];
                if (enumC140136h7.level == i) {
                    break;
                }
                i5++;
            }
            c54222bM = (C54222bM) map.get(enumC140136h7);
            if (c54222bM == null) {
                c54222bM = C54212bL.A0O;
            }
            Map map2 = c127095yq.A03;
            EnumC140136h7[] enumC140136h7ArrValues2 = EnumC140136h7.values();
            int length3 = enumC140136h7ArrValues2.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length3) {
                    enumC140136h72 = null;
                    break;
                }
                enumC140136h72 = enumC140136h7ArrValues2[i6];
                if (enumC140136h72.level == i) {
                    break;
                }
                i6++;
            }
            if2 = (IF2) map2.get(enumC140136h72);
        } else {
            c54222bM = null;
            if2 = null;
        }
        int i7 = c127095yq.A02;
        int i8 = c127095yq.A01;
        if (if2 != null) {
            i2 = if2.A01;
            if (Integer.valueOf(i2) == null) {
                i2 = 0;
                if (if2 != null) {
                    i3 = if2.A00;
                    if (Integer.valueOf(i3) == null) {
                        i3 = 0;
                    }
                }
            }
        }
        boolean zA1O = AnonymousClass001.A1O(jtx.A01);
        boolean zA1P = AnonymousClass001.A1P(jtx.A00, jtx.A02.length());
        C42166Jyl c42166Jyl = new C42166Jyl();
        c42166Jyl.A07 = i7;
        c42166Jyl.A06 = i8;
        c42166Jyl.A05 = i2;
        c42166Jyl.A00 = i3;
        c42166Jyl.A0B = zA1O;
        c42166Jyl.A09 = zA1P;
        c42166Jyl.A0A = false;
        c42166Jyl.A08 = null;
        c42166Jyl.A01 = Integer.MAX_VALUE;
        c42166Jyl.A03 = Integer.MAX_VALUE;
        c42166Jyl.A04 = Integer.MAX_VALUE;
        c42166Jyl.A02 = Integer.MAX_VALUE;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (z) {
            styleSpan = new TypefaceSpan(Typeface.create(Typeface.DEFAULT, c54222bM != null ? c54222bM.A01 : 700, false));
        } else {
            styleSpan = new StyleSpan(1);
        }
        ArrayList arrayListA1E = AbstractC16250gj.A1E(c42166Jyl, styleSpan);
        if (z) {
            arrayListA1E.add(new AbsoluteSizeSpan(AbstractC36438HSt.A0A(((C54212bL) this.A01).A02, c54222bM != null ? c54222bM.A00 : 16.0f, 2)));
        }
        return arrayListA1E;
    }
}
