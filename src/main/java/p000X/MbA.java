package p000X;

/* loaded from: classes9.dex */
public abstract class MbA {
    public static final void A00(NG9 ng9, Integer num) {
        String str;
        boolean zA0U = C24750yX.A0U(ng9, num);
        switch (num.intValue()) {
            case 1:
                str = "INVALID_NONCE";
                break;
            case 2:
                str = "AUTOFILL_DISABLED";
                break;
            case 3:
                str = "SYSTEM_AUTOFILL_ONLY";
                break;
            case 4:
                str = "QRT_BLACKOUT";
                break;
            case 5:
                str = "USER_PREVIOUSLY_DECLINED_FOR_DOMAIN";
                break;
            default:
                str = "MISSING_RELEVANT_CONTACT_INFO";
                break;
        }
        String strA0Z = AbstractC10760Rg.A0Z("NO_AUTOFILL_PROMPT_REASON_", str);
        NHE.A00(new C46101LqC(null, null, null, null, null, null, null, null, null, EnumC99524kr.A03.value, AbstractC44813L6s.A0m(strA0Z, str, N4V.A01(ng9.A07)), zA0U), MHW.A03, ng9, null, "NO_PROMPTED_AUTOFILL");
    }
}
