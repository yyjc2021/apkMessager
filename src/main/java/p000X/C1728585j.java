package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* renamed from: X.85j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1728585j extends C1H4 {
    public static final long A06;
    public static final long A07;
    public final long A00;
    public final InterfaceC22180Ah9 A01;
    public final InterfaceC22290AjA A02;
    public final Set A03;
    public final FbUserSession A04;
    public final boolean A05;

    static {
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(12.0d);
        A07 = jDoubleToRawLongBits;
        A06 = jDoubleToRawLongBits;
    }

    @NeverInline
    public C1728585j(FbUserSession fbUserSession, InterfaceC22180Ah9 interfaceC22180Ah9, InterfaceC22290AjA interfaceC22290AjA, Set set, long j, boolean z) {
        this.A00 = j;
        this.A01 = interfaceC22180Ah9;
        this.A02 = interfaceC22290AjA;
        this.A04 = fbUserSession;
        this.A05 = z;
        this.A03 = set;
    }

    private final SpannableStringBuilder A05(InterfaceC881248q interfaceC881248q, String str, boolean z) {
        if (str == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(str);
        C1931599i c1931599i = new C1931599i(interfaceC881248q, this, 1);
        int length = spannableStringBuilderA0A.length();
        int length2 = str.length();
        AbstractC165607oQ.A1H(spannableStringBuilderA0A, new StyleSpan(z ? 0 : 1), spannableStringBuilderA0A.length() - length2, AbstractC165627oS.A06(spannableStringBuilderA0A, c1931599i, length - length2));
        return spannableStringBuilderA0A;
    }

    public static final EnumC1728985n A06(Map map) {
        EnumC1728985n enumC1728985n = EnumC1728985n.A04;
        if (map.containsValue(enumC1728985n)) {
            return enumC1728985n;
        }
        EnumC1728985n enumC1728985n2 = EnumC1728985n.A03;
        if (map.containsValue(enumC1728985n2)) {
            return enumC1728985n2;
        }
        EnumC1728985n enumC1728985n3 = EnumC1728985n.A02;
        if (map.containsValue(enumC1728985n3)) {
            return enumC1728985n3;
        }
        EnumC1728985n enumC1728985n4 = EnumC1728985n.A07;
        if (map.containsValue(enumC1728985n4)) {
            return enumC1728985n4;
        }
        EnumC1728985n enumC1728985n5 = EnumC1728985n.A05;
        return !map.containsValue(enumC1728985n5) ? EnumC1728985n.A06 : enumC1728985n5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x01f8, code lost:
    
        if (r7 == null) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0235  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        int iOrdinal;
        String strA08;
        int i;
        CharSequence charSequenceA08;
        int i2;
        int iBHJ;
        int i3;
        int i4;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, AnonymousClass868.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, AnonymousClass869.A00);
        C2JI.A00(c479229a, new C186738qX(12, c2jgA002, this, c2jgA00), new Object[]{Long.valueOf(this.A00), this.A03});
        if (!this.A05 || c2jgA00.A00() != EnumC1728985n.A02 || !((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340525009933720L)) {
            boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343926622857481L);
            EnumC1728985n enumC1728985nA06 = (EnumC1728985n) c2jgA00.A00();
            if (zAc4) {
                Map map = (Map) c2jgA002.A00();
                if (!map.isEmpty()) {
                    enumC1728985nA06 = A06(map);
                }
                int iOrdinal2 = enumC1728985nA06.ordinal();
                if (iOrdinal2 == 1) {
                    i3 = 2132026263;
                } else if (iOrdinal2 != 3) {
                    if (iOrdinal2 != 4) {
                        charSequenceA08 = null;
                    } else {
                        i3 = 2132026261;
                    }
                } else if (map.isEmpty() || !map.containsValue(EnumC1728985n.A05)) {
                    i4 = 2132026262;
                    charSequenceA08 = A05(c479229a, AbstractC480029j.A08(c479229a, i4), true);
                } else {
                    i4 = 2132026264;
                    if (!map.containsValue(EnumC1728985n.A04)) {
                    }
                    charSequenceA08 = A05(c479229a, AbstractC480029j.A08(c479229a, i4), true);
                }
                charSequenceA08 = AbstractC480029j.A08(c479229a, i3);
            } else {
                Map map2 = (Map) c2jgA002.A00();
                if (map2.isEmpty()) {
                    iOrdinal = enumC1728985nA06.ordinal();
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            if (iOrdinal == 3) {
                                strA08 = AbstractC480029j.A08(c479229a, 2132026259);
                                charSequenceA08 = A05(c479229a, strA08, false);
                            }
                            if (iOrdinal == 4) {
                            }
                        }
                        i = 2132026260;
                        charSequenceA08 = AbstractC480029j.A08(c479229a, i);
                    }
                    i = 2132026263;
                    charSequenceA08 = AbstractC480029j.A08(c479229a, i);
                } else {
                    EnumC1728985n enumC1728985nA062 = A06(map2);
                    Collection collectionValues = map2.values();
                    if (collectionValues == null || !collectionValues.isEmpty()) {
                        i2 = 0;
                        for (Object obj : collectionValues) {
                            if (obj == EnumC1728985n.A04 || obj == EnumC1728985n.A03) {
                                i2++;
                                if (i2 < 0) {
                                    AbstractC16250gj.A1K();
                                    throw C0RU.createAndThrow();
                                }
                            }
                        }
                    } else {
                        i2 = 0;
                    }
                    iOrdinal = enumC1728985nA062.ordinal();
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            if (iOrdinal == 3) {
                                strA08 = AbstractC480329m.A01(c479229a).A02.getQuantityString(R.plurals._name_removed__res_0x7f120082, i2, Arrays.copyOf(AnonymousClass001.A1Z(i2), 1));
                                charSequenceA08 = A05(c479229a, strA08, false);
                            }
                            if (iOrdinal == 4) {
                                i = 2132026258;
                                charSequenceA08 = AbstractC480029j.A08(c479229a, i);
                            }
                        }
                        i = 2132026260;
                        charSequenceA08 = AbstractC480029j.A08(c479229a, i);
                    }
                    i = 2132026263;
                    charSequenceA08 = AbstractC480029j.A08(c479229a, i);
                }
            }
            C41681s6 c41681s6 = c479229a.A06;
            EnumC1728985n enumC1728985nA063 = (EnumC1728985n) c2jgA00.A00();
            Map map3 = (Map) c2jgA002.A00();
            if (!map3.isEmpty()) {
                enumC1728985nA063 = A06(map3);
            }
            int iOrdinal3 = enumC1728985nA063.ordinal();
            if (iOrdinal3 == 1) {
                iBHJ = this.A02.BHJ(C41681s6.A00(c41681s6));
            } else if (iOrdinal3 == 3 || iOrdinal3 == 4) {
                iBHJ = c479229a.BAl().A03(C01872._name_removed__res_0x7f1802a8);
            } else {
                InterfaceC22290AjA interfaceC22290AjA = this.A02;
                Context context = c41681s6.A0C;
                C24750yX.A0C(context);
                iBHJ = interfaceC22290AjA.BHM(context);
            }
            long j = A07;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            C29Y c29y = C29X.A02;
            C29X c29x = new C29X(null, new C61682qx(C0RG.A09, 0, A06));
            Typeface typeface = Typeface.DEFAULT;
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(0.0d);
            EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
            C2IM c2imA05 = C2IK.A05(c41681s6, 0);
            c2imA05.A34(charSequenceA08);
            c2imA05.A2z(null);
            c2imA05.A2o(iBHJ);
            c2imA05.A2s(C2H6.A00(AbstractC480329m.A01(c479229a), j));
            c2imA05.A2u(0);
            c2imA05.A2v(typeface);
            c2imA05.A2n(-7829368);
            c2imA05.A2g(C2H6.A00(AbstractC480329m.A01(c479229a), jDoubleToRawLongBits));
            c2imA05.A2c(C2H6.A00(AbstractC480329m.A01(c479229a), jDoubleToRawLongBits));
            c2imA05.A2e(C2H6.A00(AbstractC480329m.A01(c479229a), jDoubleToRawLongBits));
            c2imA05.A2b(C2H6.A00(AbstractC480329m.A01(c479229a), jDoubleToRawLongBits));
            c2imA05.A30(null);
            c2imA05.A2k(0);
            c2imA05.A31(enumC49722Gy);
            c2imA05.A2h(1.0f);
            c2imA05.A37(false);
            c2imA05.A2m(0);
            c2imA05.A2l(1);
            c2imA05.A33(null);
            c2imA05.A32(null);
            c2imA05.A2Y(C2H6.A00(AbstractC480329m.A01(c479229a), jDoubleToRawLongBits));
            c2imA05.A2Z(0.0f);
            c2imA05.A39(false);
            c2imA05.A35(false);
            c2imA05.A38(false);
            c2imA05.A36(true);
            c2imA05.A2x(truncateAt);
            c2imA05.A1m(null);
            c2imA05.A2y(null);
            AbstractC49322Fi.A00(c2imA05, c29x);
            return c2imA05.A2N();
        }
        return new C479929i();
    }
}
