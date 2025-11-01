package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.DeliverySetting;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.MultiIgSetting;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySection;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySetting;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySettingsData;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.HashMap;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GJn {
    public final C273418w A00 = ECF.A0X();

    public static final ReachabilitySettingsData A00(GraphQLResult graphQLResult) {
        HT4 ht4;
        HT4 ht4A0F;
        HT4 ht4A0J;
        String strA0u;
        MIL mil;
        String strA0q;
        DeliverySetting deliverySetting;
        DeliverySetting deliverySetting2;
        String strA0t;
        String strA0t2;
        DeliverySetting deliverySetting3;
        String strA0q2;
        if (graphQLResult == null || (ht4 = (HT4) ((AbstractC1519679d) graphQLResult).A03) == null || (ht4A0F = AbstractC165607oQ.A0F(ht4, C31429EmU.class, 48049496)) == null || (ht4A0J = C18N.A0J(ht4A0F, C31428EmT.class, -571158137, -1795944464)) == null) {
            return null;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList.Builder builder2 = ImmutableList.builder();
        String strA0t3 = ht4A0J.A0t(-1113602519);
        if (strA0t3 == null) {
            strA0t3 = "";
        }
        C4GG c4ggA0h = AbstractC93754aD.A0h(ht4A0J, C31425EmQ.class, 947936814, 181685658);
        C24750yX.A0C(c4ggA0h);
        while (c4ggA0h.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0h);
            C24750yX.A0F(ht4A0V);
            MIL mil2 = (MIL) ht4A0V.A0g(MIL.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
            if (mil2 != null && (strA0q2 = ht4A0V.A0q()) != null && strA0q2.length() != 0) {
                ReachabilitySection reachabilitySection = new ReachabilitySection();
                reachabilitySection.A01 = strA0q2;
                reachabilitySection.A00 = mil2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder2.add((Object) reachabilitySection);
            }
        }
        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J, C31424EmP.class, 387585363, 963949598);
        HashMap mapA0w = AnonymousClass001.A0w();
        C4GG c4ggA0e = C18N.A0e(immutableListA0x);
        while (c4ggA0e.hasNext()) {
            HT4 ht4A0V2 = AbstractC93734aB.A0V(c4ggA0e);
            if (ht4A0V2.A0u(GraphQLStringDefUtil.A00(), "GraphQLMessagingReachabilitySettingsDeliveryOption") != null) {
                String strA0u2 = ht4A0V2.A0u(GraphQLStringDefUtil.A00(), "GraphQLMessagingReachabilitySettingsDeliveryOption");
                if (strA0u2 != null) {
                    String strA0q3 = ht4A0V2.A0q();
                    if (strA0q3 == null) {
                        strA0q3 = "";
                    }
                    deliverySetting3 = new DeliverySetting();
                    deliverySetting3.A00 = strA0u2;
                    ECF.A1Y(strA0q3);
                    deliverySetting3.A01 = strA0q3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    deliverySetting3 = null;
                }
                mapA0w.put(ht4A0V2.A0u(GraphQLStringDefUtil.A00(), "GraphQLMessagingReachabilitySettingsDeliveryOption"), deliverySetting3);
            }
        }
        C4GG c4ggA0h2 = AbstractC93754aD.A0h(ht4A0J, C31427EmS.class, 1434631203, -1033793437);
        C24750yX.A0C(c4ggA0h2);
        while (c4ggA0h2.hasNext()) {
            HT4 ht4A0V3 = AbstractC93734aB.A0V(c4ggA0h2);
            C24750yX.A0F(ht4A0V3);
            String strA0v = ht4A0V3.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessagingReachabilitySettingsDeliveryOption", -1715965556);
            if (strA0v != null && (strA0u = ht4A0V3.A0u(GraphQLStringDefUtil.A00(), "GraphQLMessagingReachabilitySettingsAudience")) != null && (mil = (MIL) ht4A0V3.A0h(MIL.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1970241253)) != null && (strA0q = ht4A0V3.A0q()) != null && (deliverySetting = (DeliverySetting) mapA0w.get(strA0v)) != null && strA0q.length() != 0) {
                HashSet hashSetA0x = AnonymousClass001.A0x();
                ImmutableList.m410of();
                ImmutableList.m410of();
                ImmutableList immutableListM410of = ImmutableList.m410of();
                String strA0r = AbstractC22356AkH.A0r(ht4A0V3, -323798376);
                ImmutableList immutableListA0d = ht4A0V3.A0d(GraphQLStringDefUtil.A00(), "GraphQLMessagingReachabilitySettingsDeliveryOption", 376551433);
                C24750yX.A0C(immutableListA0d);
                ImmutableList.Builder builder3 = ImmutableList.builder();
                C4GG c4ggA0e2 = C18N.A0e(immutableListA0d);
                while (c4ggA0e2.hasNext()) {
                    Object obj = mapA0w.get(c4ggA0e2.next());
                    if (obj != null) {
                        builder3.add(obj);
                    }
                }
                ImmutableList immutableListA01 = C1C4.A01(builder3);
                ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x(ht4A0V3, C31426EmR.class, -292918657, 920116889);
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                C4GG c4ggA0e3 = C18N.A0e(immutableListA0x2);
                while (c4ggA0e3.hasNext()) {
                    HT4 ht4A0V4 = AbstractC93734aB.A0V(c4ggA0e3);
                    String strA0v2 = ht4A0V4.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessagingReachabilitySettingsDeliveryOption", -1715965556);
                    if (strA0v2 != null && (deliverySetting2 = (DeliverySetting) mapA0w.get(strA0v2)) != null && (strA0t = ht4A0V4.A0t(-1058204444)) != null && strA0t.length() != 0 && (strA0t2 = ht4A0V4.A0t(-1058204444)) != null) {
                        MultiIgSetting multiIgSetting = new MultiIgSetting();
                        multiIgSetting.A00 = deliverySetting2;
                        multiIgSetting.A01 = strA0t2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builderA0x.add((Object) multiIgSetting);
                    }
                }
                ImmutableList immutableListA012 = C1C4.A01(builderA0x);
                ECF.A1Y(strA0q);
                builder.add((Object) new ReachabilitySetting(mil, (EnumC32498FMq) ht4A0V3.A0h(EnumC32498FMq.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 932952525), deliverySetting, immutableListA01, immutableListA012, immutableListM410of, strA0u, strA0r, ht4A0V3.A0t(68016673), ht4A0V3.A0t(1426913395), ht4A0V3.A0t(1897645849), strA0q, "", "", AbstractC93764aE.A0e("accessType", hashSetA0x, hashSetA0x)));
            }
        }
        Parcelable.Creator creator = ReachabilitySettingsData.CREATOR;
        ImmutableList immutableListA013 = C1C4.A01(builder2);
        ImmutableList immutableListA014 = C1C4.A01(builder);
        ReachabilitySettingsData reachabilitySettingsData = new ReachabilitySettingsData();
        reachabilitySettingsData.A00 = immutableListA013;
        reachabilitySettingsData.A01 = immutableListA014;
        reachabilitySettingsData.A02 = strA0t3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return reachabilitySettingsData;
    }

    public final C2AH A01(Context context, FbUserSession fbUserSession) {
        SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C31430EmV.class, null, "ReachabilitySettingsQuery", null, "fbandroid", null, 920995225, 0, 3148486396L, 3148486396L, false, C24750yX.A0Q(0, context, fbUserSession))));
        return ECJ.A0Z(this.A00, ECW.A01(new ECa(this, 32), 68), settableFutureA0T);
    }
}
