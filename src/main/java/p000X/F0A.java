package p000X;

import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.user.model.User;
import com.google.common.base.Objects;

/* loaded from: classes7.dex */
public final class F0A extends AbstractC877746t {
    public static final F0A A00 = new F0A();

    @Override // p000X.AbstractC877746t
    public /* bridge */ /* synthetic */ Object A00(RankingLoggingItem rankingLoggingItem, Object obj) {
        C30246EEu c30246EEu = (C30246EEu) obj;
        C24750yX.A0G(c30246EEu, 0);
        if (Objects.equal(c30246EEu.A03, rankingLoggingItem)) {
            return c30246EEu;
        }
        User user = c30246EEu.A0C;
        ThreadSummary threadSummary = c30246EEu.A04;
        PlatformSearchUserData platformSearchUserData = c30246EEu.A02;
        MessageSearchThreadModel messageSearchThreadModel = c30246EEu.A0A;
        MessageSearchMessageModel messageSearchMessageModel = c30246EEu.A09;
        return new C30246EEu(platformSearchUserData, rankingLoggingItem, threadSummary, c30246EEu.A05, c30246EEu.A06, c30246EEu.A07, c30246EEu.A08, messageSearchMessageModel, messageSearchThreadModel, c30246EEu.A0B, user);
    }

    @Override // p000X.AbstractC877746t
    public /* bridge */ /* synthetic */ String A01(Object obj) {
        C30246EEu c30246EEu = (C30246EEu) obj;
        C24750yX.A0G(c30246EEu, 0);
        return (String) c30246EEu.A08(EF0.A00);
    }
}
