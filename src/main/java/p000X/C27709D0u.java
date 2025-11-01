package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchiveReaction;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudience;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapMedia;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.D0u */
/* loaded from: classes6.dex */
public final class C27709D0u {
    /* JADX WARN: Multi-variable type inference failed */
    public static final MsgrQuicksnapArchive A00(C23858BOl c23858BOl) {
        C23856BOj c23856BOjA0w;
        BJY bjyA0w;
        String strA0m;
        C23857BOk c23857BOk;
        C23856BOj c23856BOjA0w2;
        BJY bjyA0w2;
        HT4 ht4;
        String strA0n;
        C23857BOk c23857BOk2;
        C23856BOj c23856BOjA0w3;
        BJY bjyA0w3;
        TreeJNI treeJNIA0R;
        C23856BOj c23856BOjA0w4;
        BJY bjyA0w4;
        TreeJNI treeJNIA0R2;
        HT4 ht4A0J;
        String strA0t;
        C23721BJe c23721BJeA0w;
        String strA0t2;
        String strA0l;
        HT4 ht42;
        String strA0n2;
        String strA0l2;
        List listA0w;
        String strA0m2;
        String strA0t3;
        C24750yX.A0G(c23858BOl, 0);
        String strA0m3 = c23858BOl.A0m();
        if (strA0m3 != null) {
            long timeValue = c23858BOl.getTimeValue(1932333101);
            C23857BOk c23857BOk3 = (C23857BOk) AbstractC165607oQ.A0x(c23858BOl, C23857BOk.class, -738997328, 1829994444).get(0);
            if (c23857BOk3 != null && (c23856BOjA0w = c23857BOk3.A0w()) != null && (bjyA0w = c23856BOjA0w.A0w()) != null && (strA0m = bjyA0w.A0m()) != null && (c23857BOk = (C23857BOk) AbstractC165607oQ.A0x(c23858BOl, C23857BOk.class, -738997328, 1829994444).get(0)) != null && (c23856BOjA0w2 = c23857BOk.A0w()) != null && (bjyA0w2 = c23856BOjA0w2.A0w()) != null && (ht4 = (HT4) bjyA0w2.A0R(BJX.class, 2181529)) != null && (strA0n = ht4.A0n()) != null && (c23857BOk2 = (C23857BOk) AbstractC165607oQ.A0x(c23858BOl, C23857BOk.class, -738997328, 1829994444).get(0)) != null && (c23856BOjA0w3 = c23857BOk2.A0w()) != null && (bjyA0w3 = c23856BOjA0w3.A0w()) != null && (treeJNIA0R = bjyA0w3.A0R(BJX.class, 2181529)) != null) {
                int iA05 = AbstractC165607oQ.A05(treeJNIA0R);
                C23857BOk c23857BOk4 = (C23857BOk) AbstractC165607oQ.A0x(c23858BOl, C23857BOk.class, -738997328, 1829994444).get(0);
                if (c23857BOk4 != null && (c23856BOjA0w4 = c23857BOk4.A0w()) != null && (bjyA0w4 = c23856BOjA0w4.A0w()) != null && (treeJNIA0R2 = bjyA0w4.A0R(BJX.class, 2181529)) != null) {
                    MsgrQuicksnapMedia msgrQuicksnapMedia = new MsgrQuicksnapMedia(strA0m, strA0n, iA05, AbstractC165607oQ.A04(treeJNIA0R2));
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    C23721BJe c23721BJeA0w2 = c23858BOl.A0w();
                    if (c23721BJeA0w2 != null && (ht4A0J = C18N.A0J(c23721BJeA0w2, C23720BJd.class, -1122997398, 155144652)) != null) {
                        C4GG c4ggA0e = C18N.A0e(AbstractC22353AkE.A0p(ht4A0J, C23719BJc.class, 1549765568));
                        while (c4ggA0e.hasNext()) {
                            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                            HT4 ht4A0J2 = C18N.A0J(ht4A0V, C23718BJb.class, 92645877, -1234471644);
                            if (ht4A0J2 != null && (strA0m2 = ht4A0J2.A0m()) != null && (strA0t3 = ht4A0V.A0t(-1429046782)) != null) {
                                MsgrQuicksnapArchiveReaction msgrQuicksnapArchiveReaction = new MsgrQuicksnapArchiveReaction();
                                msgrQuicksnapArchiveReaction.A00 = strA0m2;
                                msgrQuicksnapArchiveReaction.A01 = strA0t3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0t.add(msgrQuicksnapArchiveReaction);
                            }
                        }
                        C23721BJe c23721BJeA0w3 = c23858BOl.A0w();
                        if (c23721BJeA0w3 != null && (strA0t = c23721BJeA0w3.A0t(-2015564826)) != null && (c23721BJeA0w = c23858BOl.A0w()) != null && (strA0t2 = c23721BJeA0w.A0t(1934047819)) != null) {
                            C23721BJe c23721BJeA0w4 = c23858BOl.A0w();
                            boolean booleanValue = c23721BJeA0w4 != null ? c23721BJeA0w4.getBooleanValue(-2016929500) : false;
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            C23721BJe c23721BJeA0w5 = c23858BOl.A0w();
                            if (c23721BJeA0w5 != null) {
                                C4GG c4ggA0h = AbstractC93754aD.A0h(c23721BJeA0w5, C23717BJa.class, -1103850859, 412146019);
                                C24750yX.A0C(c4ggA0h);
                                while (c4ggA0h.hasNext()) {
                                    HT4 ht4A0V2 = AbstractC93734aB.A0V(c4ggA0h);
                                    String strA0m4 = ht4A0V2.A0m();
                                    if (strA0m4 != null && (strA0l = ht4A0V2.A0l()) != null && (ht42 = (HT4) ht4A0V2.A0P(BJZ.class, 1501485537)) != null && (strA0n2 = ht42.A0n()) != null) {
                                        String strA0l3 = ht4A0V2.A0l();
                                        if (strA0l3 == null || (listA0w = C18O.A0w(strA0l3, " ", 0)) == null || (strA0l2 = (String) AbstractC12100Xa.A0V(listA0w)) == null) {
                                            strA0l2 = ht4A0V2.A0l();
                                        }
                                        arrayListA0t2.add(new MsgrQuicksnapAudience(strA0m4, strA0l, strA0n2, strA0l2, false));
                                    }
                                }
                                MsgrQuicksnapArchive msgrQuicksnapArchive = MsgrQuicksnapArchive.A09;
                                return new MsgrQuicksnapArchive(FKT.A03, msgrQuicksnapMedia, strA0m3, strA0t, strA0t2, arrayListA0t, arrayListA0t2, TimeUnit.SECONDS.toMillis(timeValue), booleanValue);
                            }
                        }
                    }
                }
            }
        }
        return null;
    }
}
