package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Jd0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41151Jd0 {
    public static final EnumC56836SXz A00(Integer num) {
        switch (C18P.A02(num)) {
            case 0:
                return EnumC56836SXz.A07;
            case 1:
            case 2:
                return EnumC56836SXz.A09;
            case 3:
                return EnumC56836SXz.A0F;
            case 4:
                return EnumC56836SXz.A0I;
            case 5:
            default:
                return EnumC56836SXz.A0y;
            case 6:
                return EnumC56836SXz.A0D;
            case 7:
                return EnumC56836SXz.A0i;
            case 8:
                return EnumC56836SXz.A0j;
            case 9:
                return EnumC56836SXz.A0g;
            case 10:
                return EnumC56836SXz.A0U;
            case 11:
                return EnumC56836SXz.A0R;
            case 12:
                return EnumC56836SXz.A0S;
            case 13:
                return EnumC56836SXz.A0T;
            case 14:
                return EnumC56836SXz.A0M;
            case 15:
                return EnumC56836SXz.A0h;
            case 16:
                return EnumC56836SXz.A0d;
            case 17:
                return EnumC56836SXz.A0L;
            case 18:
                return EnumC56836SXz.A01;
            case 19:
                return EnumC56836SXz.A0k;
            case 20:
                return EnumC56836SXz.A0X;
            case 21:
                return EnumC56836SXz.A0l;
            case 22:
                return EnumC56836SXz.A0f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC44627Kzl A01(C40946JZb c40946JZb) {
        C42878KPa c42878KPa;
        InterfaceC44198Ksg interfaceC44198Ksg = c40946JZb.A01;
        if (interfaceC44198Ksg instanceof C42879KPb) {
            String str = c40946JZb.A05;
            if (str == null) {
                str = "";
            }
            String str2 = ((C42879KPb) interfaceC44198Ksg).A01;
            EnumC39756IuP enumC39756IuP = EnumC39756IuP.A03;
            KPZ kpz = new KPZ();
            kpz.A03 = str;
            kpz.A01 = null;
            kpz.A02 = str2;
            kpz.A00 = enumC39756IuP;
            c42878KPa = kpz;
        } else {
            String str3 = c40946JZb.A05;
            String str4 = str3 != null ? str3 : "";
            C42878KPa c42878KPa2 = new C42878KPa();
            c42878KPa2.A00 = str4;
            c42878KPa = c42878KPa2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c42878KPa;
    }
}
