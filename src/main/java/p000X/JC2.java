package p000X;

/* loaded from: classes8.dex */
public abstract class JC2 {
    public static C2I2 A00(EnumC39910Iwt enumC39910Iwt, InterfaceC44222Kt4 interfaceC44222Kt4) {
        Integer num;
        C144336oe c144336oe;
        IFY ify;
        C24750yX.A0G(enumC39910Iwt, 1);
        if (IFY.A00(0, interfaceC44222Kt4)) {
            num = C0RG.A00;
        } else if (IFY.A00(1, interfaceC44222Kt4)) {
            num = C0RG.A01;
        } else {
            if (!(interfaceC44222Kt4 instanceof C144336oe)) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Unrecognized theme config: ");
                throw AnonymousClass001.A0T(AnonymousClass001.A0b(AbstractC93734aB.A1G(interfaceC44222Kt4.getClass()), sbA0k));
            }
            num = C0RG.A0C;
        }
        EnumC84963xC enumC84963xC = null;
        if (IFY.A00(1, interfaceC44222Kt4) && (ify = (IFY) interfaceC44222Kt4) != null) {
            enumC84963xC = (EnumC84963xC) ify.A00;
        }
        Integer num2 = C0RG.A00;
        C41922Jrn c41922Jrn = new C41922Jrn(JCX.A00(enumC84963xC, num2), C41829JpK.A00);
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            EnumC36988Hgc enumC36988HgcA03 = AbstractC41928Jrt.A03(interfaceC44222Kt4);
            Integer num3 = enumC39910Iwt.tokens.A01;
            C24750yX.A0G(num3, 1);
            return S27.A00(enumC36988HgcA03).DGG(num3);
        }
        if (iIntValue == 1) {
            EnumC39850Ivv enumC39850Ivv = enumC39910Iwt.tokens.A00;
            C24750yX.A0G(enumC39850Ivv, 0);
            return C41989JtK.A01(enumC39850Ivv, c41922Jrn.A01);
        }
        if ((interfaceC44222Kt4 instanceof C144336oe) && (c144336oe = (C144336oe) interfaceC44222Kt4) != null) {
            num2 = c144336oe.A00;
        }
        Integer num4 = enumC39910Iwt.tokens.A02;
        C24750yX.A0G(num2, 0);
        C24750yX.A0G(num4, 1);
        return C41051qp.A00(num2).DGF(num4);
    }
}
