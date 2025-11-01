package p000X;

/* loaded from: classes7.dex */
public abstract class EEe {
    public static final EnumC32533FOj A00(FN5 fn5) {
        C24750yX.A0G(fn5, 0);
        AbstractC33295FnB abstractC33295FnB = AbstractC33295FnB.$redex_init_class;
        switch (fn5.ordinal()) {
            case 1:
                return EnumC32533FOj.A06;
            case 2:
                return EnumC32533FOj.A09;
            case 3:
                return EnumC32533FOj.A02;
            case 5:
            case 12:
                return EnumC32533FOj.A08;
            case 6:
            case 13:
                return EnumC32533FOj.A07;
            case 9:
            case 14:
                return EnumC32533FOj.A05;
            case 24:
                return EnumC32533FOj.A04;
            case 25:
                return EnumC32533FOj.A03;
            default:
                C18960nH.A0N("SearchResultSurface", "Unknown tab type: %s", fn5.loggingName);
                return EnumC32533FOj.A0A;
        }
    }
}
