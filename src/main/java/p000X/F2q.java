package p000X;

import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.DataSourceIdentifier;

/* loaded from: classes7.dex */
public final class F2q extends FSz {
    public final RankingLoggingItem A00;
    public final ThreadSummary A01;
    public final DataSourceIdentifier A02;
    public final C51b A03;
    public final InterfaceC36423HSd A04;

    public F2q(RankingLoggingItem rankingLoggingItem, ThreadSummary threadSummary, DataSourceIdentifier dataSourceIdentifier, C51b c51b, InterfaceC36423HSd interfaceC36423HSd) {
        C18P.A1J(threadSummary, interfaceC36423HSd);
        this.A01 = threadSummary;
        this.A03 = c51b;
        this.A04 = interfaceC36423HSd;
        this.A02 = dataSourceIdentifier;
        this.A00 = rankingLoggingItem;
    }
}
