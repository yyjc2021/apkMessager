package p000X;

import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.user.model.User;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.EEu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30246EEu {
    public C32731FaG A00;
    public C31768EsK A01;
    public final PlatformSearchUserData A02;
    public final RankingLoggingItem A03;
    public final ThreadSummary A04;
    public final G3O A05;
    public final C31757Es4 A06;
    public final DataSourceIdentifier A07;
    public final C51b A08;
    public final MessageSearchMessageModel A09;
    public final MessageSearchThreadModel A0A;
    public final C32998Fgy A0B;
    public final User A0C;

    public C30246EEu(PlatformSearchUserData platformSearchUserData, RankingLoggingItem rankingLoggingItem, ThreadSummary threadSummary, G3O g3o, C31757Es4 c31757Es4, DataSourceIdentifier dataSourceIdentifier, C51b c51b, MessageSearchMessageModel messageSearchMessageModel, MessageSearchThreadModel messageSearchThreadModel, C32998Fgy c32998Fgy, User user) {
        this.A0C = user;
        this.A04 = threadSummary;
        this.A02 = platformSearchUserData;
        this.A0A = messageSearchThreadModel;
        this.A09 = messageSearchMessageModel;
        this.A05 = g3o;
        this.A06 = c31757Es4;
        this.A0B = c32998Fgy;
        this.A07 = dataSourceIdentifier;
        this.A08 = c51b;
        this.A03 = rankingLoggingItem;
    }

    public static C30246EEu A00(RankingLoggingItem rankingLoggingItem, ThreadSummary threadSummary, DataSourceIdentifier dataSourceIdentifier, C51b c51b) {
        return new C30246EEu(null, rankingLoggingItem, threadSummary, null, null, dataSourceIdentifier, c51b, null, null, null, null);
    }

    public static C30246EEu A01(RankingLoggingItem rankingLoggingItem, DataSourceIdentifier dataSourceIdentifier, C51b c51b, MessageSearchMessageModel messageSearchMessageModel) {
        return new C30246EEu(null, rankingLoggingItem, null, null, null, dataSourceIdentifier, c51b, messageSearchMessageModel, null, null, null);
    }

    public static C30246EEu A02(RankingLoggingItem rankingLoggingItem, DataSourceIdentifier dataSourceIdentifier, C51b c51b, MessageSearchThreadModel messageSearchThreadModel) {
        return new C30246EEu(null, rankingLoggingItem, null, null, null, dataSourceIdentifier, c51b, null, messageSearchThreadModel, null, null);
    }

    @NeverInline
    public static C30246EEu A03(RankingLoggingItem rankingLoggingItem, DataSourceIdentifier dataSourceIdentifier, C51b c51b, User user) {
        return new C30246EEu(null, rankingLoggingItem, null, null, null, dataSourceIdentifier, c51b, null, null, null, user);
    }

    public static C30246EEu A04(G3O g3o, DataSourceIdentifier dataSourceIdentifier, C51b c51b) {
        return new C30246EEu(null, null, null, g3o, null, dataSourceIdentifier, c51b, null, null, null, null);
    }

    public static C30246EEu A05(DataSourceIdentifier dataSourceIdentifier, C51b c51b) {
        return new C30246EEu(null, null, null, null, null, dataSourceIdentifier, c51b, null, null, null, null);
    }

    public static String A06(C30246EEu c30246EEu) {
        return (String) c30246EEu.A08(EF0.A00);
    }

    public Object A07(HR5 hr5, Object obj) {
        User user = this.A0C;
        if (user != null) {
            return hr5.DKx(user, obj);
        }
        ThreadSummary threadSummary = this.A04;
        if (threadSummary != null) {
            return hr5.DKk(threadSummary, obj);
        }
        PlatformSearchUserData platformSearchUserData = this.A02;
        if (platformSearchUserData != null) {
            return hr5.DKi(platformSearchUserData, obj);
        }
        MessageSearchThreadModel messageSearchThreadModel = this.A0A;
        if (messageSearchThreadModel != null) {
            return hr5.DKs(messageSearchThreadModel, obj);
        }
        MessageSearchMessageModel messageSearchMessageModel = this.A09;
        if (messageSearchMessageModel != null) {
            return hr5.DKq(messageSearchMessageModel, obj);
        }
        C32731FaG c32731FaG = this.A00;
        if (c32731FaG != null) {
            return hr5.DL7(c32731FaG);
        }
        G3O g3o = this.A05;
        if (g3o != null) {
            return hr5.DKl(g3o, obj);
        }
        C31757Es4 c31757Es4 = this.A06;
        if (c31757Es4 != null) {
            return hr5.DKm(c31757Es4, obj);
        }
        throw ECG.A0l();
    }

    public Object A08(HR2 hr2) {
        C51b c51b;
        User user = this.A0C;
        if (user != null) {
            return hr2.DKw(user);
        }
        ThreadSummary threadSummary = this.A04;
        if (threadSummary != null) {
            return hr2.DKj(threadSummary);
        }
        PlatformSearchUserData platformSearchUserData = this.A02;
        if (platformSearchUserData != null) {
            return hr2.DKh(platformSearchUserData);
        }
        MessageSearchThreadModel messageSearchThreadModel = this.A0A;
        if (messageSearchThreadModel != null) {
            return hr2.DKr(messageSearchThreadModel);
        }
        MessageSearchMessageModel messageSearchMessageModel = this.A09;
        if (messageSearchMessageModel != null) {
            return hr2.DKp(messageSearchMessageModel);
        }
        if (this.A00 != null) {
            return hr2.DL6();
        }
        if (this.A05 != null || this.A06 != null || (c51b = this.A08) == C51b.A0O || c51b == C51b.A0N) {
            return null;
        }
        C32998Fgy c32998Fgy = this.A0B;
        if (c32998Fgy != null) {
            return hr2.DKv(c32998Fgy);
        }
        throw ECG.A0l();
    }

    public void A09(InterfaceC36302HNd interfaceC36302HNd) {
        User user = this.A0C;
        if (user != null) {
            interfaceC36302HNd.DKz(user);
            return;
        }
        if (this.A04 == null && this.A02 == null && this.A0A == null && this.A09 == null && this.A00 == null && this.A0B == null && this.A05 == null && this.A06 == null) {
            throw ECG.A0l();
        }
    }
}
