package p000X;

import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.marketplace.banner.messagingcommerce.ShippingCarrier;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.JuA */
/* loaded from: classes8.dex */
public abstract class AbstractC42030JuA {
    public static C0CW A00(C0CW c0cw, int i) {
        return c0cw.A00(new C42725KIx(i));
    }

    public static ImmutableList A01(C58462jc c58462jc) {
        ImmutableList.Builder builder = ImmutableList.builder();
        C58462jc c58462jcA0y = c58462jc.A0y();
        if (c58462jcA0y != null) {
            C4GG c4ggA0T = AbstractC36440HSv.A0T(c58462jcA0y, C58462jc.class, 1448007660, -1383919242);
            while (c4ggA0T.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0T);
                String strA0t = ht4A0V.A0t(3533483);
                String strA0l = ht4A0V.A0l();
                ShippingCarrier shippingCarrier = new ShippingCarrier();
                shippingCarrier.A00 = strA0l;
                shippingCarrier.A01 = strA0t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) shippingCarrier);
            }
        }
        return builder.build();
    }

    public static String A02(C58462jc c58462jc) {
        HT4 ht4A0J;
        String strA0m;
        C58462jc c58462jcA0y = c58462jc.A0y();
        if (c58462jcA0y == null || (ht4A0J = C18N.A0J(c58462jcA0y, C58462jc.class, 94110131, -243669009)) == null || (strA0m = ht4A0J.A0m()) == null) {
            return null;
        }
        return strA0m;
    }

    public static String A03(C58462jc c58462jc) {
        C58462jc c58462jcA0y;
        if (c58462jc == null || (c58462jcA0y = c58462jc.A0y()) == null) {
            return null;
        }
        return c58462jcA0y.A0v(GraphQLStringDefUtil.A00(), "GraphQLMarketplaceInventoryType", -1962572968);
    }

    public static String A04(ThreadSummary threadSummary) {
        MarketplaceThreadData marketplaceThreadData;
        MarketplaceThreadUserData marketplaceThreadUserData;
        String str;
        if (threadSummary == null || (marketplaceThreadData = threadSummary.A0l) == null || (marketplaceThreadUserData = marketplaceThreadData.A00) == null || (str = marketplaceThreadUserData.A07) == null) {
            return null;
        }
        return str;
    }

    public static String A05(ThreadSummary threadSummary) {
        ThreadKey threadKey;
        if (threadSummary == null || (threadKey = threadSummary.A0i) == null) {
            return null;
        }
        return C18O.A0g(threadKey);
    }

    public static boolean A06(C58462jc c58462jc) {
        C58462jc c58462jcA0y;
        if (c58462jc == null || (c58462jcA0y = c58462jc.A0y()) == null) {
            return false;
        }
        if (C18N.A0J(c58462jcA0y, C58462jc.class, -1416854638, 739436124) != null) {
            return !"SHIPPED".equals(r4.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(253), 737873220));
        }
        return true;
    }

    public static boolean A07(C58462jc c58462jc) {
        return (c58462jc == null || c58462jc.getIntValue(-1042655124) == 0 || c58462jc.A0e(EnumC39970Ixr.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1447227282).contains(EnumC39970Ixr.SHIPPING_ONSITE)) ? false : true;
    }

    public static boolean A08(C58462jc c58462jc) {
        C0CW c0cwA00 = A00(C0CW.A01.A00(c58462jc), 1);
        Object objA0g = C18N.A0g();
        Object obj = c0cwA00.A00;
        if (obj != null) {
            objA0g = obj;
        }
        return AnonymousClass001.A1U(objA0g);
    }

    public static boolean A09(I5J i5j) {
        return i5j == null || i5j.A0u(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(708)) == null || i5j.A0s() == null || i5j.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(707), 1583758243) == null;
    }
}
