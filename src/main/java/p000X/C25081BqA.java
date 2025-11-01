package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BqA */
/* loaded from: classes6.dex */
public final class C25081BqA extends C1H4 {
    public final Function0 A00;
    public final int A01;
    public final EnumC34131dQ A02;
    public final EnumC34131dQ A03;
    public final C29X A04;
    public final MigColorScheme A05;
    public final Integer A06;
    public final Integer A07;
    public final String A08;

    public C25081BqA(EnumC34131dQ enumC34131dQ, EnumC34131dQ enumC34131dQ2, C29X c29x, MigColorScheme migColorScheme, Integer num, Integer num2, String str, Function0 function0, int i) {
        C18P.A1I(migColorScheme, str);
        AbstractC93754aD.A1M(num, num2);
        this.A05 = migColorScheme;
        this.A08 = str;
        this.A03 = enumC34131dQ;
        this.A02 = enumC34131dQ2;
        this.A06 = num;
        this.A07 = num2;
        this.A00 = function0;
        this.A04 = c29x;
        this.A01 = i;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        EnumC44601xd enumC44601xd;
        int iIntValue;
        C29V c29v;
        EnumC45781zm enumC45781zm;
        C24750yX.A0G(c479229a, 0);
        Integer num = this.A06;
        Integer num2 = this.A07;
        boolean zA0Q = C24750yX.A0Q(0, num, num2);
        int iIntValue2 = num2.intValue();
        if (iIntValue2 == 0) {
            int iIntValue3 = num.intValue();
            if (iIntValue3 == 0) {
                enumC44601xd = EnumC44601xd.A09;
            } else {
                if (iIntValue3 != zA0Q) {
                    throw C18N.A16();
                }
                enumC44601xd = EnumC44601xd.A05;
            }
        } else {
            if (iIntValue2 != zA0Q) {
                throw C18N.A16();
            }
            int iIntValue4 = num.intValue();
            if (iIntValue4 == 0) {
                enumC44601xd = EnumC44601xd.A0B;
            } else {
                if (iIntValue4 != zA0Q) {
                    throw C18N.A16();
                }
                enumC44601xd = EnumC44601xd.A07;
            }
        }
        int iIntValue5 = num2.intValue();
        if (iIntValue5 == 0) {
            iIntValue = num.intValue();
            if (iIntValue == 0) {
                c29v = C29V.A09;
            } else {
                if (iIntValue != zA0Q) {
                    throw C18N.A16();
                }
                c29v = C29V.A07;
            }
        } else {
            if (iIntValue5 != zA0Q) {
                throw C18N.A16();
            }
            iIntValue = num.intValue();
            if (iIntValue == 0) {
                c29v = C29V.A0G;
            } else {
                if (iIntValue != zA0Q) {
                    throw C18N.A16();
                }
                c29v = C29V.A04;
            }
        }
        int iIntValue6 = num2.intValue();
        if (iIntValue6 != 0) {
            if (iIntValue6 != zA0Q) {
                throw C18N.A16();
            }
            if (iIntValue == 0) {
                enumC45781zm = EnumC45781zm.A04;
            } else {
                if (iIntValue != zA0Q) {
                    throw C18N.A16();
                }
                enumC45781zm = EnumC45781zm.A05;
            }
        } else if (iIntValue == 0) {
            enumC45781zm = EnumC45781zm.A0J;
        } else {
            if (iIntValue != zA0Q) {
                throw C18N.A16();
            }
            enumC45781zm = EnumC45781zm.A02;
        }
        C29Y c29y = C29X.A02;
        long jA0D = AbstractC165627oS.A0D();
        Integer num3 = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num3, 0, jA0D);
        MigColorScheme migColorScheme = this.A05;
        Drawable drawableA01 = AbstractC50172Iv.A01(enumC44601xd, migColorScheme, AbstractC165637oT.A05(c479229a, 16.0d));
        Integer num4 = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA00, num4, drawableA01, 2);
        C22399Akz c22399Akz = new C22399Akz(this, 11);
        Integer num5 = C0RG.A1G;
        C29X c29xA012 = C61692qy.A01(c29xA01, num5, c22399Akz, 2);
        EnumC34131dQ enumC34131dQ = this.A03;
        C29X c29xA0U = AbstractC22362AkN.A0U(c29xA012, AbstractC165607oQ.A0s(num5, 0, enumC34131dQ != null ? C18O.A05(EnumC45451zD.A04) : AbstractC22359AkK.A07()), 0, AbstractC22359AkK.A07());
        String str = this.A08;
        if (str != null) {
            c29xA0U = AbstractC165637oT.A0U(c29xA0U, str, 0);
        }
        Integer num6 = C0RG.A01;
        C29X c29xA002 = AbstractC165637oT.A0R(C61692qy.A01(c29xA0U, num6, "android.widget.Button", 0), C0RG.A06, 2, C18O.A1W(num, num6)).A00(this.A04);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (enumC34131dQ != null) {
            EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_24;
            long jA0E = AbstractC165627oS.A0E();
            c2h4A0V.A00(new C4A4(ImageView.ScaleType.CENTER_INSIDE, enumC34131dQ, enumC45771zl, AbstractC22360AkL.A0U(AbstractC22362AkN.A0O(C61682qx.A00(C61682qx.A00(null, num4, 0, jA0E), num3, 0, jA0E), AbstractC22352AkD.A00(EnumC45451zD.A07), 0), num3, zA0Q ? 1 : 0), enumC45781zm, migColorScheme, num6));
        }
        C2HE c2heA0h = AbstractC22359AkK.A0h(c2h4A0V.A00, migColorScheme, str, 0);
        c2heA0h.A2n(c29v);
        c2heA0h.A2b();
        c2heA0h.A0Z(0.0f);
        c2heA0h.A2g(this.A01);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0h);
        EnumC34131dQ enumC34131dQ2 = this.A02;
        if (enumC34131dQ2 != null) {
            EnumC45771zl enumC45771zl2 = EnumC45771zl.SIZE_8;
            long jA0B = AbstractC165627oS.A0B();
            c2h4A0V.A00(new C4A4(ImageView.ScaleType.CENTER_INSIDE, enumC34131dQ2, enumC45771zl2, AbstractC22361AkM.A0M(C61682qx.A00(C61682qx.A00(null, num4, 0, jA0B), num3, 0, jA0B), AbstractC22354AkF.A0o(0, AbstractC22359AkK.A06()), num3, 0.0f, zA0Q ? 1 : 0), enumC45781zm, migColorScheme, num6));
        }
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA002);
    }
}
