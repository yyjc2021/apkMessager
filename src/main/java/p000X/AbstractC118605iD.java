package p000X;

import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadLabel;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* renamed from: X.5iD */
/* loaded from: classes4.dex */
public abstract class AbstractC118605iD {
    public static String A00(ThreadSummary threadSummary) {
        ImmutableList immutableList;
        MarketplaceThreadData marketplaceThreadData = threadSummary.A0l;
        if (marketplaceThreadData != null && (immutableList = marketplaceThreadData.A03) != null) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                MarketplaceThreadLabel marketplaceThreadLabel = (MarketplaceThreadLabel) it.next();
                String str = marketplaceThreadLabel.A01;
                if (str != null && !str.equals(GraphQLStringDefUtil.A00().AVe("GraphQLMarketplaceThreadLabelType", "CUSTOM_LABEL"))) {
                    return marketplaceThreadLabel.A00;
                }
            }
        }
        return null;
    }

    public static boolean A01(ThreadSummary threadSummary) {
        return threadSummary.A0i.A1P() || threadSummary.A0U == EnumC52332Tp.A0C || threadSummary.A0l != null;
    }

    public static boolean A02(ThreadSummary threadSummary, String str) {
        MarketplaceThreadData marketplaceThreadData;
        if (A01(threadSummary) && (marketplaceThreadData = threadSummary.A0l) != null) {
            MarketplaceThreadUserData marketplaceThreadUserData = marketplaceThreadData.A01;
            String str2 = marketplaceThreadUserData != null ? marketplaceThreadUserData.A08 : null;
            MarketplaceThreadUserData marketplaceThreadUserData2 = marketplaceThreadData.A00;
            String str3 = marketplaceThreadUserData2 != null ? marketplaceThreadUserData2.A08 : null;
            if (str2 != null && str.equalsIgnoreCase(str2)) {
                return true;
            }
            if (str3 != null && str.equalsIgnoreCase(str3)) {
                return true;
            }
        }
        return false;
    }
}
