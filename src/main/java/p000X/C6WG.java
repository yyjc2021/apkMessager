package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.6WG */
/* loaded from: classes4.dex */
public final class C6WG extends AbstractC1518678r {
    public C0X0 A00;
    public ThreadSummary A01;
    public InterfaceC76673fl A02;
    public final C135246Vu A04 = (C135246Vu) AbstractC272018e.A09(null, 49329);
    public final C134916Un A05 = (C134916Un) AbstractC272018e.A09(null, 67946);
    public final HRJ A03 = (HRJ) AbstractC272018e.A09(null, 65696);

    public C6WG(C45U c45u) {
        this.A02 = c45u.BBz();
    }

    @Override // p000X.InterfaceC164787ml
    public int BK5() {
        return 2132025202;
    }

    @Override // p000X.InterfaceC164787ml
    public String BLV() {
        return "REPORT_BUYER";
    }

    @Override // p000X.InterfaceC164787ml
    public void Cgy(FbUserSession fbUserSession, Context context) {
        ThreadSummary threadSummary = this.A01;
        if (threadSummary == null || this.A00 == null) {
            return;
        }
        MarketplaceThreadData marketplaceThreadData = threadSummary.A0l;
        String str = marketplaceThreadData.A04;
        MarketplaceThreadUserData marketplaceThreadUserData = marketplaceThreadData.A00;
        if (marketplaceThreadUserData != null) {
            String str2 = marketplaceThreadUserData.A08;
            if (str2 != null && C18N.A1X(C1CO.A08(), 36311457406979295L)) {
                HRJ hrj = this.A03;
                ThreadSummary threadSummary2 = this.A01;
                hrj.D9u(this.A00, fbUserSession, threadSummary2.A0i, threadSummary2, str2);
                return;
            }
            if (str != null && C18N.A1X(C1CO.A08(), 36311457406979295L)) {
                this.A05.A01(context, fbUserSession, str);
            } else if (str2 != null) {
                this.A05.A01(context, fbUserSession, str2);
            }
        }
    }
}
