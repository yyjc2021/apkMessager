package p000X;

import com.fbpay.w3c.CardDetails;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function2;

/* loaded from: classes9.dex */
public final class OMP extends C0L1 implements Function2 {

    /* renamed from: $t */
    public final int f3047$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public OMP(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.f3047$t = i;
        switch (i) {
            case 0:
            case 1:
                cls = C45168LUk.class;
                str = "onSuccess(Lcom/fbpay/w3c/CardDetails;J)V";
                i2 = 0;
                i3 = 2;
                str2 = "onSuccess";
                break;
            default:
                cls = NKK.class;
                str = "reportException(Ljava/lang/Exception;Ljava/lang/String;)V";
                i2 = 0;
                i3 = 2;
                str2 = "reportException";
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        if (2 - this.f3047$t != 0) {
            CardDetails cardDetails = (CardDetails) obj;
            long jA07 = AnonymousClass001.A07(obj2);
            C24750yX.A0G(cardDetails, 0);
            C45168LUk c45168LUk = (C45168LUk) this.receiver;
            boolean zA09 = NQ7.A09(cardDetails);
            if (!zA09) {
                String str = (String) c45168LUk.A01.getValue();
                String str2 = (String) c45168LUk.A00.getValue();
                C03R c03rA01 = AbstractC48417N4f.A01(str);
                NE6 ne6 = new NE6(cardDetails);
                if (c03rA01 != null) {
                    ne6.A04 = (Integer) c03rA01.first;
                    ne6.A05 = (Integer) c03rA01.second;
                }
                if (str2 != null) {
                    ne6.A0C = str2;
                }
                cardDetails = new CardDetails(ne6);
            }
            NG9 ng9 = c45168LUk.A08;
            Long lValueOf = Long.valueOf(jA07);
            BTK btk = c45168LUk.A09;
            C18O.A1L(ng9, 0, btk);
            C48213Mw2 c48213Mw2 = ng9.A07;
            C46102LqD c46102LqD = c48213Mw2.A0A;
            Integer num = C0RG.A01;
            C24750yX.A0G(num, 0);
            c46102LqD.A04 = num;
            c48213Mw2.A02.A01 = new BSQ(cardDetails.A0A, cardDetails.A0C, String.valueOf(cardDetails.A04), String.valueOf(cardDetails.A05), null, 0);
            Integer numValueOf = lValueOf != null ? Integer.valueOf((int) jA07) : null;
            String strA00 = AbstractC47055MbZ.A00(c48213Mw2, ng9.A0D);
            AbstractC18130li.A0Q("SUCCEEDED_CVV_VERIFICATION");
            LinkedHashMap linkedHashMapA00 = NEQ.A00.A00(ng9, numValueOf);
            C99424kh c99424kh = ng9.A0D;
            C48213Mw2 c48213Mw22 = ng9.A07;
            LinkedHashMap linkedHashMapA05 = C05A.A05(linkedHashMapA00, NPe.A04(c48213Mw22, c99424kh));
            Integer num2 = C0RG.A00;
            EnumC99524kr enumC99524krA00 = NNm.A00(c48213Mw22, num2);
            NMR.A00(new C46101LqC(numValueOf, null, null, null, null, null, null, null, strA00, enumC99524krA00 != null ? enumC99524krA00.value : null, linkedHashMapA05, false), ng9, "SUCCEEDED_CVV_VERIFICATION");
            EnumC99524kr enumC99524kr = EnumC99524kr.A06;
            String str3 = cardDetails.A0B;
            C24750yX.A0G(num2, 2);
            C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, C0RG.A0u, C0RG.A0Y, num2, num);
            BTP btpA00 = NG9.A00(ng9, c99544ktA00);
            AbstractC47039MbJ.A00(c99544ktA00, btk, null, num2);
            NMT.A02(ng9, c99544ktA00, btpA00);
            c99544ktA00.A01("credential_id", str3);
            NG9.A01(ng9, c99544ktA00);
            N4R.A01(ng9, cardDetails);
            if (c48213Mw2.A0N.A01 && NQC.A00(c48213Mw2, cardDetails) != null) {
                NMS.A02(enumC99524kr, EnumC46598MHg.A02, ng9.A0J, null, num, c48213Mw2.A03.A03, null, AbstractC48419N4h.A00(cardDetails), false);
            }
            if (!zA09) {
                NHC.A01(null, EnumC46598MHg.A04, ng9, btk, cardDetails, new HTW(ng9, 13));
            }
            c45168LUk.A05();
        } else {
            C18960nH.A0H("CdsContainerLauncher", AbstractC22356AkH.A0w(obj2), (Throwable) obj);
        }
        return C0Es.A00;
    }
}
