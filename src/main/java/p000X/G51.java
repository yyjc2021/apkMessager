package p000X;

import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class G51 {
    public Member A00;
    public RankingLoggingItem A01;
    public String A02;
    public final DataSourceIdentifier A03;
    public final C51b A04;
    public final InterfaceC36423HSd A05;
    public final User A06;

    public G51(DataSourceIdentifier dataSourceIdentifier, C51b c51b, InterfaceC36423HSd interfaceC36423HSd, User user) {
        AbstractC22363AkO.A1U(user, c51b, interfaceC36423HSd, dataSourceIdentifier);
        this.A06 = user;
        this.A04 = c51b;
        this.A05 = interfaceC36423HSd;
        this.A03 = dataSourceIdentifier;
    }
}
