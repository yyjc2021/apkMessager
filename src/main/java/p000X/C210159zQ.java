package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.9zQ */
/* loaded from: classes5.dex */
public final class C210159zQ {
    public static final InterfaceC22206Ahh A00(C200949g7 c200949g7) {
        InterfaceC22206Ahh interfaceC22206Ahh;
        C39274Il3 c39274Il3;
        C24750yX.A0G(c200949g7, 1);
        EnumC113145Sj enumC113145SjA00 = c200949g7.A00();
        AbstractC57696StW abstractC57696StW = AbstractC57696StW.$redex_init_class;
        switch (enumC113145SjA00.ordinal()) {
            case 1:
                interfaceC22206Ahh = AL2.A00;
                break;
            case 2:
                interfaceC22206Ahh = AL1.A00;
                break;
            case 3:
                interfaceC22206Ahh = AKz.A00;
                break;
            case 4:
                interfaceC22206Ahh = AL0.A00;
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                if ((c200949g7 instanceof C39274Il3) && (c39274Il3 = (C39274Il3) c200949g7) != null) {
                    AKv aKv = new AKv();
                    aKv.A00 = c39274Il3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return aKv;
                }
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            default:
                return null;
        }
        return interfaceC22206Ahh;
    }
}
