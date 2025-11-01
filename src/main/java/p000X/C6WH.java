package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.base.Preconditions;

/* renamed from: X.6WH */
/* loaded from: classes4.dex */
public final class C6WH extends AbstractC1518678r {
    public C0X0 A00;
    public ThreadSummary A01;
    public InterfaceC76673fl A02;
    public final C135246Vu A04 = (C135246Vu) AbstractC272018e.A09(null, 49329);
    public final C134916Un A05 = (C134916Un) AbstractC272018e.A09(null, 67946);
    public final HRJ A03 = (HRJ) AbstractC272018e.A09(null, 65696);

    public C6WH(C45U c45u) {
        this.A02 = c45u.BBz();
    }

    @Override // p000X.InterfaceC164787ml
    public int BK5() {
        return 2132025204;
    }

    @Override // p000X.InterfaceC164787ml
    public String BLV() {
        return "REPORT_SELLER";
    }

    @Override // p000X.InterfaceC164787ml
    public void Cgy(FbUserSession fbUserSession, Context context) {
        String str;
        String str2;
        String str3;
        String str4;
        ThreadSummary threadSummary = this.A01;
        if (threadSummary == null || this.A00 == null) {
            return;
        }
        MarketplaceThreadData marketplaceThreadData = threadSummary.A0l;
        Preconditions.checkNotNull(marketplaceThreadData);
        String str5 = marketplaceThreadData.A04;
        MarketplaceThreadData marketplaceThreadData2 = this.A01.A0l;
        Preconditions.checkNotNull(marketplaceThreadData2);
        MarketplaceThreadUserData marketplaceThreadUserData = marketplaceThreadData2.A01;
        MarketplaceThreadData marketplaceThreadData3 = this.A01.A0l;
        str = "";
        if (marketplaceThreadData3 != null) {
            if (marketplaceThreadUserData == null || (str3 = marketplaceThreadUserData.A08) == null) {
                str3 = "";
            }
            MarketplaceThreadUserData marketplaceThreadUserData2 = marketplaceThreadData3.A00;
            if (marketplaceThreadUserData2 == null || (str4 = marketplaceThreadUserData2.A08) == null) {
                str4 = "";
            }
            String str6 = marketplaceThreadData3.A05;
            str2 = str6 != null ? str6 : "";
            str = str4;
        } else {
            str2 = "";
            str3 = "";
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "marketplace_report");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("surface", "MESSENGER_THREAD_VIEW");
            c62112rgA0A.A7f("event", "attempt");
            AbstractC93734aB.A1M(c62112rgA0A, "messenger");
            c62112rgA0A.A7f("entity", "actor");
            c62112rgA0A.A7f("reportee", str3);
            c62112rgA0A.A7f("reporter", str);
            c62112rgA0A.A7f(ECE.A00(79), str2);
            c62112rgA0A.Beo();
        }
        if (marketplaceThreadUserData == null) {
            if (str5 == null || !C18N.A1X(C1CO.A08(), 36311457406979295L)) {
                return;
            }
            this.A05.A02(context, fbUserSession, str5);
            return;
        }
        if (str3 != null) {
            if (!C18N.A1X(C1CO.A08(), 36311457406979295L)) {
                this.A05.A02(context, fbUserSession, str3);
                return;
            }
            HRJ hrj = this.A03;
            ThreadSummary threadSummary2 = this.A01;
            hrj.D9w(this.A00, fbUserSession, threadSummary2.A0i, threadSummary2, str3);
        }
    }
}
