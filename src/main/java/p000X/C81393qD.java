package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.3qD */
/* loaded from: classes3.dex */
public final class C81393qD {
    public final C273418w A00 = C273518x.A00(131160);
    public final C273418w A01 = C273318u.A00(99880);
    public final C273418w A02 = C273318u.A00(99879);

    public static final int A00(C81393qD c81393qD, C56K c56k) {
        if (c56k == C56K.A08) {
            return 3;
        }
        long j = c56k.A03;
        if (j >= 0) {
            long jA00 = C273418w.A00(c81393qD.A00) - j;
            if (jA00 >= 240000) {
                return jA00 < 14400000 ? 2 : 0;
            }
        } else if (c56k.A06 != C0RG.A00) {
            return 0;
        }
        return 1;
    }

    public static final C104234uA A01(C81393qD c81393qD) {
        return (C104234uA) c81393qD.A02.A00.get();
    }

    public static void A02(FbUserSession fbUserSession, C81393qD c81393qD, String str, String str2, String str3, int i, int i2, int i3, long j) {
        C24750yX.A0G(str, 1);
        Long lValueOf = Long.valueOf(j);
        Integer numValueOf = Integer.valueOf(i3);
        ImmutableMap.Builder builder = new ImmutableMap.Builder();
        builder.put("surface", str);
        builder.put("product", str2);
        builder.put("target_id", lValueOf);
        builder.put("timestamp_ms", Long.valueOf(((InterfaceC17960lN) c81393qD.A00.A00.get()).now()));
        long j2 = 0;
        if (str3 != null) {
            try {
                j2 = Long.parseLong(str3);
            } catch (NumberFormatException unused) {
            }
        }
        builder.put("ranking_request_id", Long.valueOf(j2));
        if (i == 5) {
            builder.put(AbstractC50862Ofx.A00(274), numValueOf);
            builder.put("is_reply", 0);
        }
        if (i2 > 0) {
            builder.put("num", Integer.valueOf(i2));
        }
        ImmutableMap immutableMapBuild = builder.build();
        C24750yX.A0C(immutableMapBuild);
        A03(fbUserSession, immutableMapBuild, i);
    }

    public static final void A03(final FbUserSession fbUserSession, final ImmutableMap immutableMap, final int i) {
        Execution.initialize();
        final C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 99763);
        final C273418w c273418wA00 = C273318u.A00(99478);
        Execution.executeOnMainContext(new AbstractRunnableC50869Og6() { // from class: X.5XO
            public static final String __redex_internal_original_name = "FeatureWalletEventHandler$logEventInternal$1";

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("feature-wallet-handle-event-low-priority");
            }

            @Override // java.lang.Runnable
            public void run() {
                C06A c06a = new C06A(0);
                PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "802523197203077");
                C24750yX.A0C(privacyContextNewPrivacyContextNative);
                C5XP c5xp = (C5XP) c273418wA02.A00.get();
                int i2 = i;
                Integer numValueOf = Integer.valueOf(i2);
                ImmutableMap immutableMap2 = immutableMap;
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = c5xp.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                if (!interfaceExecutorC879147rARm.CtE(new C5XQ(c5xp, mailboxFutureImpl, privacyContextNewPrivacyContextNative, -1, numValueOf, 0, 0, c06a, immutableMap2))) {
                    mailboxFutureImpl.cancel(false);
                }
                mailboxFutureImpl.addResultCallback(new EDH(i2, 1, fbUserSession, c273418wA00));
            }
        }, -1000, 500L, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A04(C4SM c4sm, FbUserSession fbUserSession, RankingLoggingItem rankingLoggingItem, C51b c51b, FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, String str, long j) throws NumberFormatException {
        long j2;
        String str2;
        C24750yX.A0G(fbUserSession, 7);
        if (C18N.A1X(C104234uA.A00(A01(this)), 72341444131625884L)) {
            if (rankingLoggingItem != null) {
                String str3 = rankingLoggingItem.A03;
                j2 = 0;
                if (str3 != null) {
                    try {
                        j2 = Long.parseLong(str3);
                    } catch (NumberFormatException unused) {
                    }
                } else {
                    j2 = 0;
                }
            }
            if (fn5 == null) {
                str2 = "null_state";
                if (str != null && str.length() != 0) {
                    str2 = "query_session";
                }
            } else {
                str2 = fn5.loggingName;
            }
            ImmutableMap.Builder builder = new ImmutableMap.Builder();
            String strA00 = AbstractC93724aA.A00(180);
            builder.put("product", strA00);
            builder.put("surface", str2);
            Long lValueOf = Long.valueOf(j);
            builder.put("target_id", lValueOf);
            C0M4 c0m4 = this.A00.A00;
            builder.put("timestamp_ms", Long.valueOf(C18P.A0F(c0m4)));
            Long lValueOf2 = Long.valueOf(j2);
            builder.put("ranking_request_id", lValueOf2);
            ImmutableMap immutableMapBuild = builder.build();
            C24750yX.A0C(immutableMapBuild);
            A03(fbUserSession, immutableMapBuild, 4);
            ImmutableMap.Builder builder2 = new ImmutableMap.Builder();
            builder2.put("product", strA00);
            builder2.put("surface", str2);
            builder2.put("target_id", lValueOf);
            builder2.put("timestamp_ms", Long.valueOf(C18P.A0F(c0m4)));
            builder2.put("ranking_request_id", lValueOf2);
            builder2.put(AbstractC93724aA.A00(1520), interfaceC36423HSd == null ? XplatRemoteAsset.UNKNOWN : EG7.A00(interfaceC36423HSd).loggingName);
            builder2.put("num", 0);
            builder2.put("thread_fbid", -1);
            builder2.put("session_id", -1);
            String str4 = "null_state";
            String str5 = "null_state";
            if (str != null && str.length() != 0) {
                str4 = "query_session";
            }
            builder2.put(TraceFieldType.SessionType, str4);
            String strA002 = C18M.A00(2041);
            if (str != null) {
                builder2.put(strA002, str);
            } else {
                builder2.put(strA002, "");
            }
            builder2.put(C18M.A00(565), c51b == null ? XplatRemoteAsset.UNKNOWN : c51b == C51b.A07 ? AbstractC93724aA.A00(324) : c51b == C51b.A0F ? "group" : c51b.loggingName);
            String strA003 = AbstractC93724aA.A00(146);
            if (c4sm != null) {
                builder2.put(strA003, c4sm == C4SM.SEND ? "send" : c4sm == C4SM.DWELL ? "dwell" : c4sm == C4SM.CALL ? "call" : c4sm == C4SM.CREATE_GROUP ? "create_group" : c4sm == C4SM.ADD_GROUP_MEMBER ? "add_group_member" : c4sm == C4SM.CREATE_GROUP_FROM_ADDING_GROUP_MEMBER ? "create_group_from_adding_group_member" : c4sm == C4SM.SUCCESS ? "success" : c4sm == C4SM.ABANDON ? "abandon" : c4sm == C4SM.SEND_INVITE ? "send_invite" : c4sm == C4SM.JOIN ? "join" : c4sm == C4SM.CREATE_BROADCAST_FLOW_CHAT ? "create_broadcast_flow_chat" : c4sm == C4SM.CREATE_PUBLIC_FLOW_CHAT ? "create_public_flow_chat" : c4sm == C4SM.VIEW_ON_FACEBOOK ? "view_on_facebook" : c4sm == C4SM.VIEW_PROFILE_ON_FACEBOOK ? "view_profile_on_facebook" : c4sm == C4SM.VIEW_PROFILE_ON_INSTAGRAM ? "view_profile_on_instagram" : c4sm == C4SM.JOIN_SOCIAL_CHANNEL ? "join_social_channel" : c4sm == C4SM.JOIN_BROADCAST_CHANNEL ? "join_broadcast_channel" : c4sm == C4SM.JOIN_SUBSCRIBER_SOCIAL_CHANNEL ? "join_subscriber_social_channel" : c4sm == C4SM.JOIN_SUBSCRIBER_BROADCAST_CHANNEL ? "join_subscriber_broadcast_channel" : c4sm == C4SM.CREATE_AI_AGENT ? "create_ai_agent" : c4sm == C4SM.ADD_FRIEND ? "add_friend" : c4sm == C4SM.INVITE_CONTACT ? "invite_contact" : XplatRemoteAsset.UNKNOWN);
                builder2.put("good_click", Integer.valueOf(c4sm != C4SM.ABANDON ? 1 : 0));
            } else {
                builder2.put(strA003, XplatRemoteAsset.UNKNOWN);
                builder2.put("good_click", 0);
            }
            ImmutableMap immutableMapBuild2 = builder2.build();
            C24750yX.A0C(immutableMapBuild2);
            A03(fbUserSession, immutableMapBuild2, 25);
            if (C18N.A1X(C104234uA.A00(A01(this)), 72341444131625884L)) {
                String str6 = rankingLoggingItem != null ? rankingLoggingItem.A03 : null;
                if (str != null && str.length() != 0) {
                    str5 = "query_session";
                }
                if (c4sm == null || c4sm == C4SM.ABANDON) {
                    return;
                }
                A02(fbUserSession, this, str5, strA00, str6, 15, -1, 3, j);
            }
        }
    }

    public final void A05(FbUserSession fbUserSession, String str, long j) {
        if (((MobileConfigUnsafeContext) C104234uA.A00(A01(this))).Ac4(72341444131625884L)) {
            A02(fbUserSession, this, "inbox", "story", str, 4, -1, 3, j);
        }
    }

    public final void A06(FbUserSession fbUserSession, String str, long j) {
        if (((MobileConfigUnsafeContext) C104234uA.A00(A01(this))).Ac4(72341444131625884L)) {
            C273418w.A0G(this.A01);
            C1BN.A0A();
            A02(fbUserSession, this, "inbox", "story", str, C18N.A08(C1CO.A08(), 36597038374325885L), 1, 3, j);
        }
    }
}
