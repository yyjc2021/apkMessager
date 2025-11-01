package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.Gux, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35596Gux implements UBW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ RankingLoggingItem A04;
    public final /* synthetic */ ThreadSummary A05;
    public final /* synthetic */ InterfaceC36398HQy A06;
    public final /* synthetic */ DataSourceIdentifier A07;
    public final /* synthetic */ C51b A08;
    public final /* synthetic */ InterfaceC36423HSd A09;

    public C35596Gux(FbUserSession fbUserSession, RankingLoggingItem rankingLoggingItem, ThreadSummary threadSummary, InterfaceC36398HQy interfaceC36398HQy, DataSourceIdentifier dataSourceIdentifier, C51b c51b, InterfaceC36423HSd interfaceC36423HSd, int i, int i2, int i3) {
        this.A05 = threadSummary;
        this.A03 = fbUserSession;
        this.A06 = interfaceC36398HQy;
        this.A00 = i;
        this.A01 = i2;
        this.A08 = c51b;
        this.A09 = interfaceC36423HSd;
        this.A02 = i3;
        this.A07 = dataSourceIdentifier;
        this.A04 = rankingLoggingItem;
    }

    @Override // p000X.UBW
    public final void onClick(View view) {
        InterfaceC36398HQy interfaceC36398HQy;
        int i;
        C51b c51b;
        InterfaceC36423HSd interfaceC36423HSd;
        int i2;
        DataSourceIdentifier dataSourceIdentifier;
        RankingLoggingItem rankingLoggingItem;
        C24750yX.A0G(view, 0);
        ThreadSummary threadSummaryA0q = this.A05;
        if (threadSummaryA0q.A0i.A1E()) {
            SettableFuture settableFutureA01 = ((C112705Py) AbstractC29061Hl.A06(this.A03, 82990)).A01(threadSummaryA0q);
            C272118f.A01(16421);
            interfaceC36398HQy = this.A06;
            i = this.A01;
            c51b = this.A08;
            interfaceC36423HSd = this.A09;
            i2 = this.A02;
            dataSourceIdentifier = this.A07;
            rankingLoggingItem = this.A04;
            C2MQ c2mqA0n = ECF.A0n(threadSummaryA0q);
            c2mqA0n.A02((ThreadKey) settableFutureA01.get());
            threadSummaryA0q = ECF.A0q(c2mqA0n);
        } else {
            interfaceC36398HQy = this.A06;
            i = this.A01;
            c51b = this.A08;
            interfaceC36423HSd = this.A09;
            i2 = this.A02;
            dataSourceIdentifier = this.A07;
            rankingLoggingItem = this.A04;
        }
        interfaceC36398HQy.CAc(rankingLoggingItem, threadSummaryA0q, dataSourceIdentifier, c51b, interfaceC36423HSd, i, i2);
    }
}
