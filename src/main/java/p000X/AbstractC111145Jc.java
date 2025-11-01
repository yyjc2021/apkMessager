package p000X;

/* renamed from: X.5Jc */
/* loaded from: classes4.dex */
public abstract class AbstractC111145Jc {
    public abstract PeW A00();

    public abstract C4UL A01(C4MK c4mk, C4UL c4ul);

    public abstract C4UL A02(C4MK c4mk, C4UL c4ul);

    public C4UL A03(EnumC39391nP enumC39391nP, Object obj) {
        Integer num;
        Integer num2;
        C4UL c4ul = new C4UL();
        c4ul.A03 = obj;
        c4ul.A04 = null;
        c4ul.A00 = enumC39391nP;
        int iOrdinal = A00().ordinal();
        if (iOrdinal == 4) {
            num = C0RG.A0N;
        } else if (iOrdinal == 3) {
            num = C0RG.A0Y;
        } else {
            if (iOrdinal != 0) {
                if (iOrdinal == 2) {
                    num2 = C0RG.A00;
                } else {
                    if (iOrdinal != 1) {
                        throw AnonymousClass001.A0T(AbstractC76793hO.A00(122));
                    }
                    num2 = C0RG.A01;
                }
                c4ul.A02 = num2;
                return c4ul;
            }
            num = C0RG.A0C;
        }
        c4ul.A02 = num;
        c4ul.A05 = A05();
        return c4ul;
    }

    public abstract AbstractC111145Jc A04(InterfaceC56093Rvi interfaceC56093Rvi);

    public abstract String A05();
}
