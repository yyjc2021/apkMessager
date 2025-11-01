package p000X;

import com.fbpay.w3c.CardDetails;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class N4U {
    public static final void A00(NG9 ng9, BTK btk, CardDetails cardDetails, Integer num) {
        Map mapA0E;
        String str;
        C0NX c0nx;
        String str2;
        C24750yX.A0G(ng9, 0);
        C48213Mw2 c48213Mw2 = ng9.A07;
        Integer num2 = C0RG.A0C;
        N4d.A01(c48213Mw2, btk, num2);
        NHD.A00(c48213Mw2, ng9.A0D, btk, null, ng9.A0N, "onPaymentUsageAccepted");
        String str3 = cardDetails.A0B;
        AbstractC48723NNk.A01(ng9, btk, AbstractC22353AkE.A0q(NQ7.A09(cardDetails)), num, str3);
        EnumC99524kr enumC99524kr = (EnumC99524kr) btk.A01;
        C48213Mw2 c48213Mw22 = ng9.A07;
        C46082Lpj c46082Lpj = c48213Mw22.A05;
        MHL mhl = c46082Lpj.A04;
        String str4 = mhl == MHL.A02 ? "ACCEPTED_PREFETCH" : (mhl == MHL.A04 && c46082Lpj.A08) ? "ACCEPTED_RE_OPT_IN" : "ACCEPTED_AUTOFILL";
        Map mapA0x = c48213Mw22.A0A.A05 == num2 ? C18O.A0x("is_payment_soft_keyboard", "true") : C05A.A0E();
        Map mapA0y = AbstractC93754aD.A0y("payment_autofill_accepted", "true", C18N.A17("contact_autofill_accepted", String.valueOf(C18O.A1W(enumC99524kr, EnumC99524kr.A04))));
        C99424kh c99424kh = ng9.A0D;
        if (AbstractC44811L6q.A1W(c99424kh, AbstractC99644l3.A0G)) {
            C194979Hm c194979Hm = c46082Lpj.A05;
            mapA0E = AbstractC93754aD.A0y("payment_autofill_pux_personalization_flag", String.valueOf(c194979Hm.A01), C18N.A17("is_payment_autofill_pux_personalization_flag_available", String.valueOf(c194979Hm.A00)));
        } else {
            mapA0E = C05A.A0E();
        }
        NMR.A00(new C46101LqC(null, null, null, null, null, null, str3, null, null, enumC99524kr != null ? enumC99524kr.value : null, C05A.A05(C05A.A05(C05A.A05(C05A.A05(C05A.A05(NEQ.A00.A00(ng9, null), mapA0x), mapA0y), mapA0E), NPe.A05(c48213Mw22, c99424kh, str3)), NPe.A04(c48213Mw22, c99424kh)), NMV.A01(ng9)), ng9, str4);
        c48213Mw2.A0B.A00 = true;
        AbstractC47054MbY.A00(c48213Mw2, str3, true);
        NMQ.A01(ng9);
        if (!c48213Mw2.A0A.A0A || btk.A03 == C0RG.A01) {
            C46102LqD c46102LqD = ng9.A07.A0A;
            c46102LqD.A0A = true;
            ImmutableList immutableList = cardDetails.A01;
            if (immutableList != null && !immutableList.isEmpty() && (str = cardDetails.A0B) != null && str.length() != 0 && ng9.A0D.A01(true)) {
                ImmutableList immutableList2 = cardDetails.A01;
                if (immutableList2 == null || immutableList2.isEmpty()) {
                    c0nx = ng9.A0N;
                    str2 = "cannot perform passkey assertion because bound passkey ids is null or empty";
                } else if (cardDetails.A0B == null) {
                    c0nx = ng9.A0N;
                    str2 = "cannot perform passkey assertion because card credential id is null";
                } else {
                    C03S.A01(C18N.A17("iab_session_id", ng9.A07.A03.A03));
                    String str5 = EnumC99524kr.A06.value;
                    NHE.A01(new C46101LqC(null, null, null, null, null, null, null, null, null, str5, null, false), ng9, null, "PROMPTED_PASSKEY_VERIFICATION", str5);
                    AbstractC12100Xa.A0x(immutableList2);
                }
                NHD.A02(c0nx, str2);
            }
            N4Y.A00(EnumC99524kr.A06, ng9, C0RG.A00);
            Mb6.A00(ng9, c46102LqD.A01, C24750yX.A07(cardDetails), false);
        }
    }

    public static final void A01(NG9 ng9, BTK btk, Integer num, Integer num2) {
        Map mapA0E;
        LVK lvk;
        C48213Mw2 c48213Mw2 = ng9.A07;
        Integer num3 = C0RG.A0N;
        N4d.A01(c48213Mw2, btk, num3);
        NHD.A00(c48213Mw2, ng9.A0D, btk, null, ng9.A0N, "onPaymentUsageDeclined");
        AbstractC48723NNk.A02(ng9, btk, num2);
        EnumC99524kr enumC99524kr = (EnumC99524kr) btk.A01;
        C24750yX.A0G(enumC99524kr, 1);
        C48213Mw2 c48213Mw22 = ng9.A07;
        C46082Lpj c46082Lpj = c48213Mw22.A05;
        MHL mhl = c46082Lpj.A04;
        String str = mhl == MHL.A02 ? "DECLINED_PREFETCH" : (mhl == MHL.A04 && c46082Lpj.A08) ? "DECLINED_RE_OPT_IN" : "DECLINED_AUTOFILL";
        C99424kh c99424kh = ng9.A0D;
        if (AbstractC44811L6q.A1W(c99424kh, AbstractC99644l3.A0G)) {
            C194979Hm c194979Hm = c46082Lpj.A05;
            mapA0E = AbstractC93754aD.A0y("payment_autofill_pux_personalization_flag", String.valueOf(c194979Hm.A01), C18N.A17("is_payment_autofill_pux_personalization_flag_available", String.valueOf(c194979Hm.A00)));
        } else {
            mapA0E = C05A.A0E();
        }
        NMR.A00(new C46101LqC(null, null, null, null, null, null, null, null, null, enumC99524kr.value, C05A.A05(C05A.A05(AbstractC44813L6s.A0m("bottomsheet_dismiss_method", AbstractC47042MbM.A00(num), NEQ.A00.A00(ng9, null)), mapA0E), NPe.A04(c48213Mw22, c99424kh)), NMV.A01(ng9)), ng9, str);
        AbstractC47054MbY.A00(c48213Mw2, null, false);
        C46102LqD c46102LqD = c48213Mw2.A0A;
        C24750yX.A0G(num3, 0);
        c46102LqD.A02 = num3;
        if (NQJ.A0J(c48213Mw2.A04.A04) && (lvk = ng9.A0M) != null) {
            M1G m1gA05 = lvk.A05();
            m1gA05.postDelayed(new OEY(m1gA05, ng9, 5, 500L), 500L);
        }
        BTP btp = new BTP(EnumC46581MGk.A08, C0RG.A01);
        AbstractC48723NNk.A04(ng9, btp, null);
        Mb5.A00(ng9, btp);
        c48213Mw2.A03.A00++;
        NMQ.A03(ng9, C0RG.A00);
    }
}
