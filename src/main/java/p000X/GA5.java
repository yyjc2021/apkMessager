package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import java.util.List;

/* loaded from: classes7.dex */
public final class GA5 {
    public FO4 A00;
    public C273418w A01;
    public ThreadKey A02;

    public static final void A00(EnumC32523FNz enumC32523FNz, FNj fNj, GA5 ga5, ThreadKey threadKey, User user) {
        if (threadKey.A1L()) {
            CNO cno = CNO.SINGLE_CLICK;
            FO4 fo4 = FO4.OMNIPICKER;
            String strA0g = C18O.A0g(threadKey);
            List listA0j = AbstractC12100Xa.A0j(C24750yX.A07(AbstractC22357AkI.A0i(user)));
            C08540Fu c08540FuA0E = C05A.A0E();
            C24750yX.A0G(c08540FuA0E, 10);
            C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(ga5.A01), "messenger_group_chat_click_event"), 97);
            if (C0JZ.A00(c56332fOA0I)) {
                c56332fOA0I.A08(cno, "event_type");
                EST est = new EST();
                est.A01(fo4, "surface");
                ECH.A1D(fNj, null, est, "section");
                c56332fOA0I.A09(est, "surface");
                EUA.A00(enumC32523FNz, c56332fOA0I, strA0g, listA0j);
                c56332fOA0I.A0C("error_code_description", null);
                c56332fOA0I.A0F(c08540FuA0E);
                c56332fOA0I.Beo();
            }
        }
    }

    public final void A01(FO4 fo4, ThreadKey threadKey, String str) {
        C24750yX.A0G(threadKey, 0);
        if (threadKey.A1L()) {
            this.A02 = threadKey;
            this.A00 = fo4;
            CNO cno = CNO.SINGLE_CLICK;
            String strA0g = C18O.A0g(threadKey);
            EnumC32523FNz enumC32523FNz = EnumC32523FNz.ADD_USERS_INTENT;
            C17700kr c17700kr = C17700kr.A00;
            C08540Fu c08540FuA0E = C05A.A0E();
            AbstractC93744aC.A1L(c17700kr, 8, c08540FuA0E);
            C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(this.A01), "messenger_group_chat_click_event"), 97);
            if (C0JZ.A00(c56332fOA0I)) {
                c56332fOA0I.A08(cno, "event_type");
                EST est = new EST();
                est.A01(fo4, "surface");
                est.A01(null, "section");
                est.A01(null, "entry_point");
                c56332fOA0I.A09(est, "surface");
                EUA.A00(enumC32523FNz, c56332fOA0I, strA0g, c17700kr);
                c56332fOA0I.A0C("error_code_description", str);
                c56332fOA0I.A0F(c08540FuA0E);
                c56332fOA0I.Beo();
            }
        }
    }
}
