package p000X;

/* loaded from: classes9.dex */
public abstract class NHD {
    public static final void A00(C48213Mw2 c48213Mw2, C99424kh c99424kh, BTK btk, BTP btp, C0NX c0nx, String str) {
        EnumC99524kr enumC99524kr;
        boolean zA1a = AbstractC22361AkM.A1a(c0nx, c48213Mw2, c99424kh);
        MHW mhwA00 = NQJ.A00(c48213Mw2, c99424kh);
        if (btp == null) {
            int iA01 = AnonymousClass001.A01(btk.A00);
            if (iA01 == 0) {
                btp = ((EnumC99524kr) btk.A01).ordinal() == 0 ? c48213Mw2.A08.A00 : c48213Mw2.A0A.A01;
            } else {
                if (iA01 != zA1a) {
                    throw C18N.A16();
                }
                btp = ((EnumC99524kr) btk.A01).ordinal() == 0 ? c48213Mw2.A07.A00 : c48213Mw2.A09.A01;
            }
        }
        if (mhwA00 == MHW.A04 || (enumC99524kr = (EnumC99524kr) btk.A01) == EnumC99524kr.A04 || C24750yX.areEqual(mhwA00.value, enumC99524kr.value)) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Type mismatch. Iab: ");
        sbA0k.append(c48213Mw2.A03.A03);
        sbA0k.append(" notification: ");
        sbA0k.append(btp.A02);
        sbA0k.append(" framework: ");
        sbA0k.append(AbstractC47041MbL.A00((Integer) btp.A00));
        sbA0k.append(" url: ");
        sbA0k.append(c48213Mw2.A0O.A01);
        sbA0k.append(" promptType: ");
        sbA0k.append(enumC99524kr.name());
        sbA0k.append(" formType: ");
        sbA0k.append(mhwA00.name());
        sbA0k.append(" allFieldsJS: ");
        C46103LqF c46103LqF = c48213Mw2.A04;
        sbA0k.append(AbstractC93754aD.A0s(c46103LqF.A0B));
        sbA0k.append(" allFields: ");
        sbA0k.append(c46103LqF.A0A);
        A02(c0nx, C18P.A0n(" Function: ", str, sbA0k));
    }

    public static final void A01(C0NX c0nx, Integer num, Integer num2) {
        AbstractC93764aE.A13(c0nx, num, num2);
        A02(c0nx, AbstractC10760Rg.A0x("Gap between card verification accept and verify init: ", num.intValue() != 0 ? "biometric" : "cvv", " - ", 1 - num2.intValue() != 0 ? "Life cycle owner is null" : "Card ID is null"));
    }

    public static final void A02(C0NX c0nx, String str) {
        C24750yX.A0I(c0nx, str);
        c0nx.ACl(str, 772804279).report();
    }
}
