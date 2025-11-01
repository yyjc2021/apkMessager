package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* renamed from: X.6WV */
/* loaded from: classes4.dex */
public final class C6WV {
    public final C0M4 A00 = new C271818c(65723);

    public void A00(ImmutableMap immutableMap, Integer num) {
        String strA00;
        C35291fi c35291fi = (C35291fi) this.A00.get();
        if (C7CY.A00 == null) {
            synchronized (C7CY.class) {
                if (C7CY.A00 == null) {
                    C7CY.A00 = new C7CY(c35291fi);
                }
            }
        }
        C7CY c7cy = C7CY.A00;
        switch (num.intValue()) {
            case 0:
                strA00 = C18M.A00(2158);
                break;
            case 1:
                strA00 = "thread_activity_banner_tapped";
                break;
            default:
                strA00 = "thread_activity_banner_dismissed";
                break;
        }
        AbstractC62122ri abstractC62122riA3q = c7cy.A00.A3q(strA00);
        if (abstractC62122riA3q.A0C()) {
            abstractC62122riA3q.A09("pigeon_reserved_keyword_module", "messenger_thread_activity_banner");
            if (immutableMap != null) {
                C4GG c4ggA0S = AbstractC93744aC.A0S(immutableMap);
                while (c4ggA0S.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0S);
                    abstractC62122riA3q.A09(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                }
                abstractC62122riA3q.A03();
            }
        }
    }
}
