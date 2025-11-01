package p000X;

import android.graphics.Typeface;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.2Hj */
/* loaded from: classes2.dex */
public abstract class AbstractC49822Hj {
    public static final Typeface A00(C41681s6 c41681s6, C29T c29t, MigColorScheme migColorScheme) throws Throwable {
        C2I2 c2i2A00 = JC2.A00(A01(c29t), A02(c41681s6, migColorScheme));
        String value = ((InterfaceC879647w) c2i2A00.A04).getValue();
        int iA00 = JC1.A00(c2i2A00.A03);
        C24750yX.A0C(c41681s6.A0C);
        Typeface typefaceA03 = AbstractC51271Op5.A03(AbstractC41133Jci.A00(value, 0), iA00, false);
        C24750yX.A0C(typefaceA03);
        return typefaceA03;
    }

    public static final EnumC39910Iwt A01(C29T c29t) {
        switch (c29t.ordinal()) {
            case 0:
                return EnumC39910Iwt.A0F;
            case 1:
                return EnumC39910Iwt.A0G;
            case 2:
                return EnumC39910Iwt.A0H;
            case 3:
                return EnumC39910Iwt.A0M;
            case 4:
                return EnumC39910Iwt.A0N;
            case 5:
                return EnumC39910Iwt.A0O;
            case 6:
                return EnumC39910Iwt.A0I;
            case 7:
                return EnumC39910Iwt.A02;
            case 8:
                return EnumC39910Iwt.A03;
            case 9:
                return EnumC39910Iwt.A04;
            case 10:
                return EnumC39910Iwt.A05;
            case 11:
                return EnumC39910Iwt.A0C;
            case 12:
                return EnumC39910Iwt.A0D;
            default:
                throw C18N.A16();
        }
    }

    public static final InterfaceC44222Kt4 A02(C41681s6 c41681s6, MigColorScheme migColorScheme) throws Throwable {
        Integer numA00 = ((C41061qq) C272118f.A01(66031)).A00();
        C33291be c33291be = new C33291be();
        c33291be.A01 = C18N.A0g();
        c33291be.A00 = AnonymousClass001.A0K();
        C144336oe c144336oe = new C144336oe(AnonymousClass001.A1U(migColorScheme.CsK(c33291be.A00())), numA00);
        InterfaceC44222Kt4 interfaceC44222Kt4 = (InterfaceC44222Kt4) c41681s6.A0M(InterfaceC44222Kt4.class);
        return interfaceC44222Kt4 == null ? c144336oe : interfaceC44222Kt4;
    }

    public static final C2IH A03(C29T c29t) {
        Integer numA05 = A05(c29t);
        C24750yX.A0G(numA05, 0);
        Integer numA00 = C41041qo.A00();
        C24750yX.A0G(numA00, 0);
        float f = C41051qp.A00(numA00).DGF(numA05).A00;
        if (f == 28.0f) {
            return C2IH.A0B;
        }
        if (f == 24.0f) {
            return C2IH.A0A;
        }
        if (f == 20.0f) {
            return C2IH.A09;
        }
        if (f == 16.0f) {
            return C2IH.A07;
        }
        if (f == 14.0f) {
            return C2IH.A06;
        }
        if (f == 12.0f) {
            return C2IH.A04;
        }
        if (f == 10.0f) {
            return C2IH.A02;
        }
        throw AnonymousClass001.A0L(AbstractC10760Rg.A0U("Unsupported font size: ", f));
    }

    public static final C2I4 A04(C29T c29t) {
        Integer numA05 = A05(c29t);
        C24750yX.A0G(numA05, 0);
        Integer numA00 = C41041qo.A00();
        C24750yX.A0G(numA00, 0);
        EnumC49872Ho enumC49872Ho = (EnumC49872Ho) C41051qp.A00(numA00).DGF(numA05).A04;
        if (enumC49872Ho.ordinal() != 0) {
            throw AnonymousClass002.A05(enumC49872Ho, "Invalid typeface! Typeface: ", AnonymousClass001.A0k());
        }
        Integer numA052 = A05(c29t);
        C24750yX.A0G(numA052, 0);
        Integer numA002 = C41041qo.A00();
        C24750yX.A0G(numA002, 0);
        int iIntValue = C41051qp.A00(numA002).DGF(numA052).A03.intValue();
        if (iIntValue == 0) {
            return C2I4.A04;
        }
        if (iIntValue == 1) {
            return C2I4.A03;
        }
        if (iIntValue == 3) {
            return C2I4.A02;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Invalid typeface and font weight combination! Typeface: ");
        sbA0k.append(enumC49872Ho);
        sbA0k.append(", Font weight: ");
        throw AnonymousClass001.A0M("SEMIBOLD", sbA0k);
    }

    public static final Integer A05(C29T c29t) {
        C24750yX.A0G(c29t, 0);
        switch (c29t.ordinal()) {
            case 0:
                return C0RG.A0j;
            case 1:
                return C0RG.A0u;
            case 2:
                return C0RG.A15;
            case 3:
                return C0RG.A03;
            case 4:
                return C0RG.A04;
            case 5:
                return C0RG.A06;
            case 6:
                return C0RG.A1G;
            case 7:
                return C0RG.A00;
            case 8:
                return C0RG.A01;
            case 9:
                return C0RG.A0C;
            case 10:
                return C0RG.A0N;
            case 11:
                return C0RG.A1O;
            case 12:
                return C0RG.A02;
            default:
                throw C18N.A16();
        }
    }
}
