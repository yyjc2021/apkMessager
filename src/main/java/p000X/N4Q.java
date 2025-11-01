package p000X;

import android.os.SystemClock;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public abstract class N4Q {
    public static final void A00(NG9 ng9, BTP btp, Integer num) {
        String str;
        Runnable runnableC50171OFf;
        Integer num2 = (Integer) btp.A00;
        List listA03 = AbstractC48725NNn.A03(ng9, num2, AbstractC48725NNn.A02(ng9, num2));
        if (listA03.isEmpty()) {
            AbstractC48723NNk.A03(ng9, btp, C0RG.A15, null);
            MbA.A00(ng9, C0RG.A0u);
            runnableC50171OFf = new O7P(ng9);
        } else {
            if (ng9.A0A != null && NHG.A01(ng9, btp) == C0RG.A01) {
                OAN oan = new OAN(ng9, btp);
                long jA0A = C18N.A0A(C1DO.A0A, ng9.A0D.A00, 36593202979407134L);
                if (AbstractC165637oT.A1V()) {
                    oan.run();
                    return;
                } else {
                    N7R.A00.postDelayed(oan, jA0A);
                    return;
                }
            }
            C48400N2s c48400N2s = ng9.A09;
            c48400N2s.A02(num, AbstractC50862Ofx.A00(9), "CONTACT_AUTOFILL", 772805755);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C48213Mw2 c48213Mw2 = ng9.A07;
            String str2 = c48213Mw2.A04.A02;
            boolean z = (str2 != null && str2.equalsIgnoreCase("click")) || (str2 != null && str2.equalsIgnoreCase("focusin"));
            C99424kh c99424kh = ng9.A0D;
            if (!AbstractC44810L6p.A1T(c99424kh, AbstractC99644l3.A0O) && !AbstractC44810L6p.A1T(c99424kh, AbstractC99644l3.A0P) && !z && num2 == C0RG.A00 && jElapsedRealtime - c48213Mw2.A0O.A00 < 2000) {
                AbstractC48723NNk.A03(ng9, btp, C0RG.A1G, null);
                c48400N2s.A02(num, "prompt_name", "NO_PROMPTED_AUTOFILL", 772805755);
                c48400N2s.A01(num, 772805755);
                return;
            }
            C46097Lq7 c46097Lq7 = c48213Mw2.A08;
            BTN btnA00 = NHG.A00(EnumC99524kr.A03, ng9, c46097Lq7.A04, c46097Lq7.A05);
            if (!btnA00.A01) {
                AbstractC48723NNk.A03(ng9, btp, btnA00.A01(C0RG.A04), null);
                MbA.A00(ng9, C0RG.A0j);
                return;
            }
            List listA0p = AbstractC12100Xa.A0p(listA03, C18N.A08(c99424kh.A00, 36593202986616096L));
            C24750yX.A0G(listA0p, 1);
            if (listA0p.isEmpty()) {
                NHD.A02(ng9.A0N, "We cannot call showContactUsageBottomsheet for an empty list of contact entries.");
                AbstractC48723NNk.A03(ng9, btp, C0RG.A0T, null);
                return;
            }
            C48213Mw2 c48213Mw22 = ng9.A07;
            Set setA0A = NQJ.A0A(c48213Mw22, btp);
            Set setA0B = NQJ.A0B(c48213Mw22, num2);
            String strA02 = NQJ.A02(c48213Mw22, num2);
            C24750yX.A0G(c48213Mw22, 0);
            int iA0E = AbstractC36436HSr.A0E(num2, 1);
            if (iA0E == 1) {
                str = c48213Mw22.A02.A06;
            } else {
                if (iA0E != 0) {
                    throw C18N.A16();
                }
                str = c48213Mw22.A02.A07;
            }
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("num_contact_entries", String.valueOf(listA0p.size()));
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = listA0p.iterator();
            while (it.hasNext()) {
                String str3 = ((ContactEntryModel) it.next()).A04;
                if (str3 != null) {
                    arrayListA0t.add(str3);
                }
            }
            mapA0w.put("available_entry", C18O.A0j(", ", arrayListA0t, null));
            C48389N2c c48389N2cA00 = C48243Mxl.A00(ng9.A06, "PROMPTED_AUTOFILL");
            c48389N2cA00.A0C = strA02;
            c48389N2cA00.A03 = AbstractC47057Mbb.A00(setA0A);
            c48389N2cA00.A0B = AbstractC47057Mbb.A00(setA0B);
            c48389N2cA00.A04 = AbstractC48725NNn.A00(c48213Mw22);
            c48389N2cA00.A06 = str;
            c48389N2cA00.A00 = listA0p.size();
            c48389N2cA00.A05 = c48213Mw22.A0O.A01;
            c48389N2cA00.A0K = NMV.A01(ng9);
            Map mapA0w2 = c48389N2cA00.A0G;
            if (mapA0w2 == null) {
                mapA0w2 = AnonymousClass001.A0w();
                c48389N2cA00.A0G = mapA0w2;
            }
            mapA0w2.putAll(mapA0w);
            runnableC50171OFf = new RunnableC50171OFf(ng9, c48389N2cA00, btp, num2, num, listA0p);
        }
        N7R.A00(runnableC50171OFf);
    }

    public static final void A01(NG9 ng9, Integer num, List list) {
        String strA0c;
        boolean zA1W = AbstractC93744aC.A1W(list);
        BTP btp = new BTP(EnumC46581MGk.A03, C0RG.A00);
        C48213Mw2 c48213Mw2 = ng9.A07;
        C24750yX.A0G(c48213Mw2, zA1W ? 1 : 0);
        Map map = c48213Mw2.A04.A08;
        if ((map == null || (strA0c = AnonymousClass001.A0c("selectedFieldValue", map)) == null || strA0c.length() != 0) && !c48213Mw2.A08.A05 && AbstractC44813L6s.A1D(ng9.A0D)) {
            return;
        }
        N4Z.A01(ng9, btp, null);
        AbstractC48723NNk.A04(ng9, btp, null);
        if (!list.isEmpty()) {
            c48213Mw2.A0K.A01 = list;
        }
        A00(ng9, btp, num);
    }
}
