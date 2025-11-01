package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G6y {
    public final C31750Ers A00(C32270F8v c32270F8v) {
        FNU fnu;
        FOK fok;
        String str;
        Long lA0b;
        Long lA0b2;
        C30596ETx c30596ETx = new C30596ETx();
        Integer nullableInteger = c32270F8v.mResultSet.getNullableInteger(0, 3);
        if (nullableInteger == null || (lA0b2 = C18O.A0b(nullableInteger)) == null) {
            fnu = FNU.PROACTIVE_WARNING_BANNER;
        } else {
            FNU[] fnuArrValues = FNU.values();
            int length = fnuArrValues.length;
            for (int i = 0; i < length; i++) {
                fnu = fnuArrValues[i];
                if (C24750yX.areEqual(Long.valueOf(fnu.mValue), lA0b2)) {
                    break;
                }
            }
            fnu = FNU.PROACTIVE_WARNING_BANNER;
        }
        c30596ETx.A01(fnu, "entry_point");
        Integer nullableInteger2 = c32270F8v.mResultSet.getNullableInteger(0, 2);
        if (nullableInteger2 == null || (lA0b = C18O.A0b(nullableInteger2)) == null) {
            fok = FOK.A01;
        } else {
            FOK[] fokArrValues = FOK.values();
            int length2 = fokArrValues.length;
            for (int i2 = 0; i2 < length2; i2++) {
                fok = fokArrValues[i2];
                if (C24750yX.areEqual(Long.valueOf(fok.mValue), lA0b)) {
                    break;
                }
            }
            fok = FOK.A01;
        }
        c30596ETx.A01(fok, "surface");
        c30596ETx.A08("feedback_tags", C24750yX.A07(AbstractC22357AkI.A0n(c32270F8v, 0)));
        String string = c32270F8v.mResultSet.getString(0, 7);
        C24750yX.A0C(string);
        Long lA0g = AbstractC18180ln.A0g(string);
        EU3 eu3 = new EU3();
        EU0 eu0 = new EU0();
        if (lA0g != null) {
            str = "id";
            eu0.A07("id", AbstractC93734aB.A16(c32270F8v, 0, 7));
        } else {
            str = "id";
            eu0.A07("id", "-1");
            lA0g = ECI.A0s();
        }
        eu3.A06(str, lA0g);
        AbstractC22352AkD.A1A(EnumC77263iL.A03, eu0);
        C31750Ers c31750Ers = new C31750Ers();
        c31750Ers.A00 = c30596ETx;
        c31750Ers.A02 = eu3;
        c31750Ers.A01 = eu0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31750Ers;
    }
}
