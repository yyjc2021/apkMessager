package p000X;

import android.os.Handler;
import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.6VF */
/* loaded from: classes4.dex */
public final class C6VF {
    public String A00;
    public String A01;
    public boolean A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final ConcurrentHashMap A05;
    public final Handler A06;
    public final Runnable A07;
    public final ConcurrentHashMap A08;

    public C6VF(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        this.A04 = C273518x.A00(66086);
        this.A06 = new Handler(Looper.getMainLooper());
        this.A05 = new ConcurrentHashMap();
        this.A08 = new ConcurrentHashMap();
        this.A07 = new Runnable() { // from class: X.6VG
            public static final String __redex_internal_original_name = "MessageSearchFalcoLogger$runnable$1";

            public C6VG() {
            }

            @Override // java.lang.Runnable
            public void run() {
                this.A00.A08(C0RG.A01);
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final EU0 A00(ThreadSummary threadSummary) {
        C2M9 c2m9;
        EnumC77263iL enumC77263iL;
        EU0 eu0 = new EU0();
        if (threadSummary != null) {
            ThreadKey threadKey = threadSummary.A0i;
            if (threadKey.A1X() && !threadKey.A15()) {
                enumC77263iL = EnumC77263iL.A0I;
            } else if ((!threadKey.A1L() || !threadSummary.A2c) && (c2m9 = threadKey.A06) != null) {
                switch (c2m9.ordinal()) {
                    case 0:
                        enumC77263iL = EnumC77263iL.A0G;
                        break;
                    case 1:
                        enumC77263iL = EnumC77263iL.A0C;
                        break;
                    case 2:
                        enumC77263iL = EnumC77263iL.A0B;
                        break;
                    case 7:
                        enumC77263iL = EnumC77263iL.A0J;
                        break;
                    case 8:
                        enumC77263iL = EnumC77263iL.A0F;
                        break;
                    case 12:
                        enumC77263iL = EnumC77263iL.A03;
                        break;
                    case 13:
                        enumC77263iL = EnumC77263iL.A02;
                        break;
                    case 16:
                        enumC77263iL = EnumC77263iL.A06;
                        break;
                    case 23:
                        enumC77263iL = EnumC77263iL.A0E;
                        break;
                    default:
                        enumC77263iL = EnumC77263iL.A0L;
                        break;
                }
            }
            eu0.A01(enumC77263iL, "type");
        }
        return eu0;
    }

    public static void A01(AbstractC09640Lv abstractC09640Lv, C6VF c6vf, String str) {
        abstractC09640Lv.A07("instance_id", str);
        String str2 = c6vf.A01;
        if (str2 != null) {
            abstractC09640Lv.A07("universal_search_instance_id", str2);
        }
    }

    public final void A02() {
        this.A06.removeCallbacks(this.A07);
    }

    public final void A03(C31752Erz c31752Erz) {
        String str;
        Long l;
        if (this.A00 == null || (str = c31752Erz.A05) == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.A08;
        if (concurrentHashMap.contains(str)) {
            return;
        }
        concurrentHashMap.put(str, str);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1497));
        if (c62112rgA0A.isSampled()) {
            C152827Ct c152827Ct = new C152827Ct();
            String str2 = this.A00;
            if (str2 == null) {
                throw AnonymousClass001.A0O();
            }
            A01(c152827Ct, this, str2);
            c152827Ct.A05("surface_name", Integer.valueOf(AbstractC156097Tv.A00(c31752Erz.A03)));
            c62112rgA0A.A7h(c152827Ct, "message_search");
            C152817Cs c152817Cs = new C152817Cs();
            ThreadSummary threadSummary = c31752Erz.A00;
            Double dValueOf = null;
            if ((threadSummary == null || !threadSummary.A0i.A15()) && (l = c31752Erz.A04) != null) {
                dValueOf = Double.valueOf(l.longValue());
            }
            c152817Cs.A04("sent_time", dValueOf);
            c62112rgA0A.A7h(c152817Cs, "message");
            AbstractC93744aC.A19(A00(threadSummary), c62112rgA0A);
        }
    }

    public final void A04(C31752Erz c31752Erz) {
        Long l;
        if (this.A00 != null) {
            Iterator itA10 = AnonymousClass001.A10(this.A05);
            while (itA10.hasNext()) {
                C31752Erz c31752Erz2 = (C31752Erz) C18P.A0g(itA10);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1501));
                if (c62112rgA0A.isSampled()) {
                    C152887Cz c152887Cz = new C152887Cz();
                    String str = this.A00;
                    if (str == null) {
                        throw AnonymousClass001.A0O();
                    }
                    A01(c152887Cz, this, str);
                    c152887Cz.A05("surface_name", Integer.valueOf(AbstractC156097Tv.A00(c31752Erz2.A03)));
                    c62112rgA0A.A7h(c152887Cz, "message_search");
                    AbstractC93744aC.A19(A00(c31752Erz2.A00), c62112rgA0A);
                }
                itA10.remove();
            }
            FbUserSession fbUserSession = this.A03;
            C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1498));
            if (c62112rgA0A2.isSampled()) {
                C152847Cv c152847Cv = new C152847Cv();
                String str2 = this.A00;
                if (str2 == null) {
                    throw AnonymousClass001.A0O();
                }
                A01(c152847Cv, this, str2);
                Integer num = c31752Erz.A01;
                if (num != null) {
                    c152847Cv.A06("msg_match_cnt", C18O.A0b(num));
                }
                c62112rgA0A2.A7h(c152847Cv, "message_search");
                C62112rg.A07(c62112rgA0A2, "click_surface_name", AbstractC156097Tv.A00(c31752Erz.A03));
                C152837Cu c152837Cu = new C152837Cu();
                ThreadSummary threadSummary = c31752Erz.A00;
                Double dValueOf = null;
                if ((threadSummary == null || !threadSummary.A0i.A15()) && (l = c31752Erz.A04) != null) {
                    dValueOf = Double.valueOf(l.longValue());
                }
                c152837Cu.A04("sent_time", dValueOf);
                c62112rgA0A2.A7h(c152837Cu, "message");
                c62112rgA0A2.A7h(A00(threadSummary), "thread");
                Integer num2 = c31752Erz.A02;
                if (num2 != null) {
                    c62112rgA0A2.A7f("prev_or_next", num2 == C0RG.A00 ? "prev" : "next");
                }
                c62112rgA0A2.Beo();
                if (((C41321rL) C273418w.A0D(this.A04)).A0C(fbUserSession)) {
                    this.A06.postDelayed(this.A07, 2000L);
                }
            }
        }
    }

    public final void A05(ThreadSummary threadSummary) {
        if (this.A00 == null || threadSummary == null) {
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1502));
        if (c62112rgA0A.isSampled()) {
            C7D0 c7d0 = new C7D0();
            String str = this.A00;
            if (str == null) {
                throw AnonymousClass001.A0O();
            }
            A01(c7d0, this, str);
            c62112rgA0A.A7h(c7d0, "message_search");
            AbstractC93744aC.A19(A00(threadSummary), c62112rgA0A);
        }
    }

    public final void A06(ThreadSummary threadSummary, Integer num, Integer num2, String str) {
        int i;
        AbstractC93754aD.A1L(num, num2);
        if (this.A00 != null) {
            A08(C0RG.A00);
        }
        this.A01 = str;
        this.A00 = C18O.A0e();
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "ls_message_search_start");
        if (c62112rgA0A.isSampled()) {
            C152877Cy c152877Cy = new C152877Cy();
            String str2 = this.A00;
            if (str2 == null) {
                throw AnonymousClass001.A0O();
            }
            c152877Cy.A07("instance_id", str2);
            c152877Cy.A05("surface_name", Integer.valueOf(AbstractC156097Tv.A00(num)));
            String str3 = this.A01;
            if (str3 != null) {
                c152877Cy.A07("universal_search_instance_id", str3);
            }
            c62112rgA0A.A7h(c152877Cy, "message_search");
            switch (num2.intValue()) {
                case 0:
                    i = 0;
                    break;
                case 1:
                    i = 1;
                    break;
                case 2:
                    i = 2;
                    break;
                default:
                    i = 3;
                    break;
            }
            C62112rg.A07(c62112rgA0A, "entry_surface", i);
            c62112rgA0A.A5N("is_fts", Boolean.valueOf(threadSummary != null ? threadSummary.A0i.A15() : false));
            if (threadSummary != null) {
                c62112rgA0A.A7h(A00(threadSummary), "thread");
            }
            c62112rgA0A.Beo();
        }
    }

    public final void A07(ThreadSummary threadSummary, String str) {
        if (this.A00 == null || threadSummary == null) {
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1500));
        if (c62112rgA0A.isSampled()) {
            C152867Cx c152867Cx = new C152867Cx();
            String str2 = this.A00;
            if (str2 == null) {
                throw AnonymousClass001.A0O();
            }
            c152867Cx.A07("instance_id", str2);
            if (str != null) {
                c152867Cx.A07("query_string", str);
            }
            c62112rgA0A.A7h(c152867Cx, "message_search");
            AbstractC93744aC.A19(A00(threadSummary), c62112rgA0A);
        }
    }

    public final void A08(Integer num) {
        C24750yX.A0G(num, 0);
        this.A08.clear();
        if (this.A00 == null) {
            this.A05.clear();
            return;
        }
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A02, "ls_message_search_end");
        if (c62112rgA00.isSampled()) {
            C152807Cr c152807Cr = new C152807Cr();
            String str = this.A00;
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            c152807Cr.A07("instance_id", str);
            String str2 = this.A01;
            if (str2 != null) {
                c152807Cr.A07("universal_search_instance_id", str2);
            }
            c62112rgA00.A7h(c152807Cr, "message_search");
            c62112rgA00.A69("end_action", Integer.valueOf(num == C0RG.A00 ? 0 : 1));
            c62112rgA00.Beo();
        }
        this.A00 = null;
        this.A02 = false;
    }
}
