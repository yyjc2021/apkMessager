package p000X;

import com.facebook.inspiration.model.InspirationFormModel;
import com.facebook.ipc.inspiration.config.InspirationConfiguration;

/* renamed from: X.Qo7, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54080Qo7 {
    public static EnumC52187Pes A00(InterfaceC55653RmG interfaceC55653RmG) {
        C24750yX.A0G(interfaceC55653RmG, 0);
        return interfaceC55653RmG.AtX().A01();
    }

    public static final boolean A01(InspirationFormModel inspirationFormModel) {
        C24750yX.A0G(inspirationFormModel, 0);
        return inspirationFormModel.A01() == EnumC52187Pes.A09;
    }

    public static final boolean A02(InterfaceC55653RmG interfaceC55653RmG) {
        return A00(interfaceC55653RmG) == EnumC52187Pes.A05;
    }

    public static final boolean A03(InterfaceC55653RmG interfaceC55653RmG) {
        return A00(interfaceC55653RmG) == EnumC52187Pes.A07;
    }

    public static final boolean A04(InterfaceC55653RmG interfaceC55653RmG) {
        return A00(interfaceC55653RmG) == EnumC52187Pes.A08;
    }

    public static final boolean A05(InterfaceC55653RmG interfaceC55653RmG) {
        EnumC52187Pes enumC52187PesA00 = A00(interfaceC55653RmG);
        PxQ pxQ = PxQ.$redex_init_class;
        int iOrdinal = enumC52187PesA00.ordinal();
        return iOrdinal == 1 || iOrdinal == 4;
    }

    public static final boolean A06(InterfaceC55653RmG interfaceC55653RmG) {
        return A00(interfaceC55653RmG) == EnumC52187Pes.A0A;
    }

    public static final boolean A07(InterfaceC55653RmG interfaceC55653RmG, InterfaceC55653RmG interfaceC55653RmG2) {
        boolean zA0Q = C24750yX.A0Q(0, interfaceC55653RmG, interfaceC55653RmG2);
        if (interfaceC55653RmG.AtX().A01() != interfaceC55653RmG2.AtX().A01()) {
            return zA0Q;
        }
        return false;
    }

    public static final boolean A08(InterfaceC56063RvD interfaceC56063RvD) {
        InspirationConfiguration inspirationConfigurationA00 = InterfaceC56063RvD.A00(interfaceC56063RvD, 0);
        if (inspirationConfigurationA00 != null) {
            return A09(inspirationConfigurationA00);
        }
        return false;
    }

    public static final boolean A09(InspirationConfiguration inspirationConfiguration) {
        return (inspirationConfiguration != null ? inspirationConfiguration.At0() : null) == EnumC52187Pes.A09;
    }

    public final boolean A0A(InterfaceC55653RmG interfaceC55653RmG) {
        C24750yX.A0G(interfaceC55653RmG, 0);
        return A06(interfaceC55653RmG) || A02(interfaceC55653RmG) || interfaceC55653RmG.AtX().A01() == EnumC52187Pes.A06;
    }

    public final boolean A0B(InterfaceC55653RmG interfaceC55653RmG) {
        C24750yX.A0G(interfaceC55653RmG, 0);
        return A01(interfaceC55653RmG.AtX());
    }

    public final boolean A0C(InterfaceC55653RmG interfaceC55653RmG) {
        EnumC52187Pes enumC52187PesA00 = A00(interfaceC55653RmG);
        C24750yX.A0C(enumC52187PesA00);
        return enumC52187PesA00 != EnumC52187Pes.A08;
    }

    public final boolean A0D(InterfaceC55666RmT interfaceC55666RmT) {
        C24750yX.A0G(interfaceC55666RmT, 0);
        if (A01(((InterfaceC55653RmG) interfaceC55666RmT).AtX())) {
            return true;
        }
        InterfaceC09250Jq interfaceC09250JqA03 = ((C51155Ol7) C272118f.A01(99493)).A03("expecting_multi_capture_mode", "InspirationFormTypeUtil", interfaceC55666RmT.BDO(), null);
        if (interfaceC09250JqA03 != null) {
            interfaceC09250JqA03.report();
        }
        return false;
    }
}
