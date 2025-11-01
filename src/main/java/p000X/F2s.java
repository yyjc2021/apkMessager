package p000X;

import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.user.model.User;
import kotlin.Deprecated;

/* loaded from: classes7.dex */
public final class F2s extends FSz {
    public final Member A00;
    public final RankingLoggingItem A01;
    public final DataSourceIdentifier A02;
    public final C51b A03;
    public final InterfaceC36423HSd A04;
    public final User A05;
    public final String A06;

    public F2s(G51 g51) {
        this.A05 = g51.A06;
        this.A03 = g51.A04;
        this.A04 = g51.A05;
        this.A02 = g51.A03;
        this.A01 = g51.A01;
        this.A06 = g51.A02;
        this.A00 = g51.A00;
    }

    @Deprecated(message = "Use the Builder based constructor instead")
    public F2s(RankingLoggingItem rankingLoggingItem, DataSourceIdentifier dataSourceIdentifier, C51b c51b, InterfaceC36423HSd interfaceC36423HSd, User user) {
        C24750yX.A0J(c51b, interfaceC36423HSd);
        this.A05 = user;
        this.A03 = c51b;
        this.A04 = interfaceC36423HSd;
        this.A02 = dataSourceIdentifier;
        this.A01 = rankingLoggingItem;
        this.A06 = null;
        this.A00 = null;
    }
}
