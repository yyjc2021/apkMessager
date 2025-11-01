package p000X;

import android.os.Parcelable;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.aibot.plugins.core.threadsettings.aibotprofiledata.ThreadSettingsAiBotProfileDataLoader;
import com.facebook.messaging.business.ads.leadgen.plugins.messenger.threadsettingsrow.pageinfoloader.MessengerThreadSettingsPageInfoData;
import com.facebook.messaging.business.ads.orderhistory.plugins.threadorderhistory.threadsettingssecondarydata.ThreadSettingsPlacedOrdersInfoData;
import com.facebook.messaging.business.plugins.b2pcallconsent.threadsettingsdata.B2PCallConsentThreadSettingsData;
import com.facebook.messaging.business.plugins.p2bdifferentiation.threadsettingsdata.P2BPrivacyDisclosureThreadSettingsData;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.admodreview.badging.PendingAdmodReviewBadgeCountFetcher;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.secondarydata.communitydata.CommunityData;
import com.facebook.messaging.communitymessaging.plugins.events.secondarydata.eventsdata.EventsData;
import com.facebook.messaging.communitymessaging.plugins.threadsettings.communitydata.ChannelCommunityData;
import com.facebook.messaging.groups.plugins.core.threadsettingssecondarydata.showmemberrequestsdata.ShowMemberRequestsDataImplementation;
import com.facebook.messaging.marketplace.plugins.threadsettings.secondarydata.ThreadSettingsMarketplaceSecondaryDataLoader;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsdata.ThreadSettingsMuteData;
import com.facebook.messaging.payments.plugins.core.threadsettingssecondarydata.ThreadSettingsPaymentInfoData;
import com.facebook.messaging.presence.plugins.core.threadsettingssubtitledata.ThreadSettingsSubtitleData;
import com.facebook.messaging.publicchats.plugins.threadsettingsdata.loaders.fubssubscribe.ThreadSettingsFubsSubscribeSecondaryDataLoader;
import com.facebook.messaging.rtc.marketplace.plugins.calling.threadsettingsdata.MarketplaceCallingThreadSettingData;
import com.facebook.messaging.wellbeing.selfremediation.restrict.plugins.threadsettingsdata.RestrictThreadSettingsData;
import com.facebook.messenger.neue.settings.avatar.plugins.threadsettings.secondarydata.ThreadSettingsAvatarVersionKeyDataLoader;
import com.facebook.messenger.neue.settings.namojieditflow.plugins.thread.settings.ThreadSettingsNamojiDataLoader;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public final class LG8 extends C4EQ {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public ThreadSummary A03;
    public MWS A04;
    public User A05;

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        MWS mws = this.A04;
        LG9 lg9 = mws.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = lg9.A0I;
        c1ye.A05("messaging.threadsettings.secondarydata.ThreadSettingsSecondaryDataInterfaceSpec", "onSubscribe");
        try {
            try {
                if (LG9.A0J(lg9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.notify.mutexapp.threadsettingsdata.ThreadSettingsMuteData", "onSubscribe");
                    try {
                        ThreadSettingsMuteData threadSettingsMuteData = lg9.A0G;
                        C34131G8i c34131G8i = threadSettingsMuteData.A06;
                        C40321pS c40321pS = (C40321pS) C273418w.A0D(threadSettingsMuteData.A04);
                        ThreadKey threadKey = threadSettingsMuteData.A05;
                        c34131G8i.A00(AbstractC22353AkE.A0q(c40321pS.A02(threadKey).A02()), "is_muted");
                        threadSettingsMuteData.A06.A00(AbstractC22353AkE.A0q(((C40321pS) C273418w.A0D(threadSettingsMuteData.A04)).A01(threadSettingsMuteData.A02, threadKey).A02()), "is_call_muted");
                        C4EB c4ebA0N = threadSettingsMuteData.A00;
                        if (c4ebA0N == null) {
                            LAW law = new LAW(threadSettingsMuteData, 4);
                            C1Dq c1DqA00 = C1Dq.A00(C273418w.A0D(threadSettingsMuteData.A03));
                            c1DqA00.A05(law, C18M.A00(365));
                            c4ebA0N = AbstractC93734aB.A0N(c1DqA00, law, C18M.A00(10));
                            threadSettingsMuteData.A00 = c4ebA0N;
                        }
                        if (c4ebA0N == null) {
                            throw AnonymousClass001.A0O();
                        }
                        c4ebA0N.Cm1();
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (LG9.A0L(lg9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.presence.core.threadsettingssubtitledata.ThreadSettingsSubtitleData", "onSubscribe");
                    ThreadSettingsSubtitleData threadSettingsSubtitleData = lg9.A0J;
                    C34131G8i c34131G8i2 = threadSettingsSubtitleData.A02;
                    C56K c56k = C56K.A08;
                    C24750yX.A0D(c56k);
                    c34131G8i2.A00(c56k, null);
                    threadSettingsSubtitleData.A03.A02(true);
                }
                if (LG9.A0O(lg9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.wellbeing.selfremediation.restrict.threadsettingsdata.RestrictThreadSettingsData", "onSubscribe");
                    RestrictThreadSettingsData restrictThreadSettingsData = lg9.A0N;
                    restrictThreadSettingsData.A04.A00(RestrictThreadSettingsData.A00(restrictThreadSettingsData), null);
                    restrictThreadSettingsData.A02.Cm1();
                }
                if (LG9.A0I(lg9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.mentorship.core.threadsettingssecondarydata.ThreadSettingsMentorshipInfoData", "onSubscribe");
                    throw AnonymousClass001.A0R("dataLoader$delegate");
                }
                if (LG9.A0R(lg9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("presence.core.threadsettingsdata.ThreadSettingsPresenceData", "onSubscribe");
                    throw AnonymousClass001.A0R("presenceManager$delegate");
                }
                if (LG9.A0D(lg9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.communityinfo.secondarydata.communitydata.CommunityData", "onSubscribe");
                    CommunityData communityData = lg9.A0A;
                    communityData.A00.observeForever(communityData.A01);
                    C18P.A18(c1ye);
                }
                if (LG9.A0G(lg9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.groups.core.threadsettingssecondarydata.showmemberrequestsdata.ShowMemberRequestsDataImplementation", "onSubscribe");
                    ShowMemberRequestsDataImplementation showMemberRequestsDataImplementation = lg9.A0D;
                    showMemberRequestsDataImplementation.A07.set(true);
                    C272118f.A01(83061);
                    FbUserSession fbUserSession = showMemberRequestsDataImplementation.A00;
                    if (C18N.A1X(C1CO.A08(), 36320489722954162L)) {
                        ((C52742Wq) AbstractC29061Hl.A06(fbUserSession, 65699)).A05(showMemberRequestsDataImplementation.A04.A0w());
                    } else if (((C54182bI) C273418w.A0D(showMemberRequestsDataImplementation.A02)).A00(showMemberRequestsDataImplementation.A04)) {
                        ShowMemberRequestsDataImplementation.A00(showMemberRequestsDataImplementation);
                        ((C23K) AbstractC29061Hl.A06(fbUserSession, 66145)).A00(showMemberRequestsDataImplementation.A06);
                    }
                    C18P.A18(c1ye);
                }
                if (LG9.A0C(lg9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.communityinfo.admodreview.badging.PendingAdmodReviewBadgeCountFetcher", "onSubscribe");
                    PendingAdmodReviewBadgeCountFetcher pendingAdmodReviewBadgeCountFetcher = lg9.A09;
                    C52742Wq c52742Wq = (C52742Wq) AbstractC29061Hl.A06(pendingAdmodReviewBadgeCountFetcher.A01, 65699);
                    Parcelable parcelableA01 = ParcelableSecondaryData.A01(pendingAdmodReviewBadgeCountFetcher.A02, CommunityExtraData.class, null);
                    if (parcelableA01 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c52742Wq.A0A(null, ((CommunityExtraData) parcelableA01).A00);
                }
                if (LG9.A0H(lg9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.marketplace.threadsettings.secondarydata.ThreadSettingsMarketplaceSecondaryDataLoader", "onSubscribe");
                    ThreadSettingsMarketplaceSecondaryDataLoader threadSettingsMarketplaceSecondaryDataLoader = lg9.A0E;
                    threadSettingsMarketplaceSecondaryDataLoader.A04.set(true);
                    C0M4 c0m4 = threadSettingsMarketplaceSecondaryDataLoader.A01.A00;
                    F7i f7i = (F7i) c0m4.get();
                    ThreadKey threadKey2 = threadSettingsMarketplaceSecondaryDataLoader.A02;
                    long jA0w = threadKey2.A0w();
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = f7i.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C35646Gwv(19, jA0w, new F8E(f7i, interfaceExecutorC879147rARm), f7i, mailboxFutureImplA04), false);
                    mailboxFutureImplA04.addResultCallback(new ECr(threadSettingsMarketplaceSecondaryDataLoader, 41));
                    F7i f7i2 = (F7i) c0m4.get();
                    long j = threadKey2.A04;
                    ECr eCr = new ECr(threadSettingsMarketplaceSecondaryDataLoader, 42);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(f7i2, 0);
                    MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, eCr);
                    C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new C35681Gye(20, j, f7i2, mailboxFutureImplA06), false);
                }
                if (LG9.A0M(lg9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.publicchats.threadsettingsdata.loaders.fubssubscribe.ThreadSettingsFubsSubscribeSecondaryDataLoader", "onSubscribe");
                    ThreadSettingsFubsSubscribeSecondaryDataLoader threadSettingsFubsSubscribeSecondaryDataLoader = lg9.A0K;
                    if (C18N.A1X(((MP3) C273418w.A0D(threadSettingsFubsSubscribeSecondaryDataLoader.A02)).A00, 72343849313380581L)) {
                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                        graphQlQueryParamSetA0U.A06("thread_fbid", String.valueOf(threadSettingsFubsSubscribeSecondaryDataLoader.A04.A04));
                        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C45639LhZ.class, null, "FubsBroadcastChannelThreadSettingsEntrypointQuery", null, "fbandroid", null, -214118255, 0, 2425801738L, 2425801738L, false, true));
                        C95214d3 c95214d3 = threadSettingsFubsSubscribeSecondaryDataLoader.A01;
                        FbUserSession fbUserSession2 = threadSettingsFubsSubscribeSecondaryDataLoader.A00;
                        String str = threadSettingsFubsSubscribeSecondaryDataLoader.A06;
                        c95214d3.A09(fbUserSession2, C49370Nmu.A00, new C34864Ggf(threadSettingsFubsSubscribeSecondaryDataLoader, 4), c84793wtA0F, str, ECH.A18(threadSettingsFubsSubscribeSecondaryDataLoader.A03));
                    }
                    C18P.A18(c1ye);
                }
                c1ye.A00();
                ThreadSummary threadSummary = this.A03;
                if (threadSummary == null && this.A05 == null) {
                    return;
                }
                mws.A00(threadSummary, this.A05);
            } finally {
                C18P.A18(c1ye);
            }
        } catch (Throwable th) {
            c1ye.A00();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0229 A[Catch: all -> 0x038f, TRY_LEAVE, TryCatch #2 {all -> 0x038f, blocks: (B:3:0x0014, B:5:0x001a, B:9:0x002b, B:183:0x0383, B:184:0x0386, B:10:0x002e, B:12:0x0034, B:14:0x0047, B:15:0x004a, B:17:0x0050, B:19:0x005f, B:20:0x0062, B:22:0x0068, B:24:0x0094, B:25:0x0097, B:27:0x009d, B:32:0x00ca, B:33:0x00cd, B:35:0x00d3, B:37:0x00e3, B:39:0x00e9, B:59:0x0126, B:60:0x0129, B:62:0x012f, B:63:0x0139, B:65:0x013f, B:70:0x015a, B:71:0x015d, B:73:0x0163, B:75:0x0174, B:76:0x0177, B:78:0x017d, B:83:0x0198, B:84:0x019b, B:86:0x01a1, B:94:0x01bf, B:95:0x01c2, B:97:0x01c8, B:104:0x0220, B:105:0x0223, B:107:0x0229, B:112:0x0242, B:113:0x0245, B:115:0x024b, B:122:0x0288, B:123:0x028b, B:125:0x0291, B:126:0x029c, B:128:0x02a2, B:133:0x02bb, B:134:0x02be, B:136:0x02c4, B:140:0x02e2, B:141:0x02e5, B:143:0x02eb, B:148:0x0304, B:149:0x0307, B:151:0x030d, B:159:0x032b, B:160:0x032e, B:162:0x0334, B:174:0x0362, B:175:0x0365, B:177:0x036b, B:179:0x037c, B:6:0x0022, B:8:0x0028, B:181:0x0381, B:13:0x003c, B:18:0x0058, B:23:0x0070, B:28:0x00a5, B:30:0x00c1, B:31:0x00c7, B:36:0x00db, B:173:0x0361, B:40:0x00f1, B:42:0x00f7, B:44:0x00fb, B:46:0x0103, B:48:0x0107, B:170:0x0353, B:49:0x010b, B:51:0x010f, B:53:0x0113, B:55:0x011b, B:57:0x011f, B:58:0x0123, B:172:0x035b, B:66:0x0147, B:68:0x0153, B:69:0x0158, B:74:0x016b, B:79:0x0185, B:81:0x0191, B:82:0x0196, B:87:0x01a9, B:89:0x01af, B:91:0x01b7, B:93:0x01bb, B:98:0x01d0, B:100:0x01ef, B:101:0x0202, B:103:0x0212, B:108:0x0231, B:110:0x023d, B:111:0x0240, B:116:0x0253, B:118:0x0272, B:120:0x0283, B:121:0x0286, B:129:0x02aa, B:131:0x02b6, B:132:0x02b9, B:137:0x02cc, B:139:0x02df, B:144:0x02f3, B:146:0x02ff, B:147:0x0302, B:152:0x0315, B:154:0x031b, B:156:0x0323, B:158:0x0327, B:163:0x033c, B:165:0x0342, B:167:0x034a, B:169:0x034e, B:178:0x0373), top: B:192:0x0014, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x024b A[Catch: all -> 0x038f, TRY_LEAVE, TryCatch #2 {all -> 0x038f, blocks: (B:3:0x0014, B:5:0x001a, B:9:0x002b, B:183:0x0383, B:184:0x0386, B:10:0x002e, B:12:0x0034, B:14:0x0047, B:15:0x004a, B:17:0x0050, B:19:0x005f, B:20:0x0062, B:22:0x0068, B:24:0x0094, B:25:0x0097, B:27:0x009d, B:32:0x00ca, B:33:0x00cd, B:35:0x00d3, B:37:0x00e3, B:39:0x00e9, B:59:0x0126, B:60:0x0129, B:62:0x012f, B:63:0x0139, B:65:0x013f, B:70:0x015a, B:71:0x015d, B:73:0x0163, B:75:0x0174, B:76:0x0177, B:78:0x017d, B:83:0x0198, B:84:0x019b, B:86:0x01a1, B:94:0x01bf, B:95:0x01c2, B:97:0x01c8, B:104:0x0220, B:105:0x0223, B:107:0x0229, B:112:0x0242, B:113:0x0245, B:115:0x024b, B:122:0x0288, B:123:0x028b, B:125:0x0291, B:126:0x029c, B:128:0x02a2, B:133:0x02bb, B:134:0x02be, B:136:0x02c4, B:140:0x02e2, B:141:0x02e5, B:143:0x02eb, B:148:0x0304, B:149:0x0307, B:151:0x030d, B:159:0x032b, B:160:0x032e, B:162:0x0334, B:174:0x0362, B:175:0x0365, B:177:0x036b, B:179:0x037c, B:6:0x0022, B:8:0x0028, B:181:0x0381, B:13:0x003c, B:18:0x0058, B:23:0x0070, B:28:0x00a5, B:30:0x00c1, B:31:0x00c7, B:36:0x00db, B:173:0x0361, B:40:0x00f1, B:42:0x00f7, B:44:0x00fb, B:46:0x0103, B:48:0x0107, B:170:0x0353, B:49:0x010b, B:51:0x010f, B:53:0x0113, B:55:0x011b, B:57:0x011f, B:58:0x0123, B:172:0x035b, B:66:0x0147, B:68:0x0153, B:69:0x0158, B:74:0x016b, B:79:0x0185, B:81:0x0191, B:82:0x0196, B:87:0x01a9, B:89:0x01af, B:91:0x01b7, B:93:0x01bb, B:98:0x01d0, B:100:0x01ef, B:101:0x0202, B:103:0x0212, B:108:0x0231, B:110:0x023d, B:111:0x0240, B:116:0x0253, B:118:0x0272, B:120:0x0283, B:121:0x0286, B:129:0x02aa, B:131:0x02b6, B:132:0x02b9, B:137:0x02cc, B:139:0x02df, B:144:0x02f3, B:146:0x02ff, B:147:0x0302, B:152:0x0315, B:154:0x031b, B:156:0x0323, B:158:0x0327, B:163:0x033c, B:165:0x0342, B:167:0x034a, B:169:0x034e, B:178:0x0373), top: B:192:0x0014, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0291 A[Catch: all -> 0x038f, TryCatch #2 {all -> 0x038f, blocks: (B:3:0x0014, B:5:0x001a, B:9:0x002b, B:183:0x0383, B:184:0x0386, B:10:0x002e, B:12:0x0034, B:14:0x0047, B:15:0x004a, B:17:0x0050, B:19:0x005f, B:20:0x0062, B:22:0x0068, B:24:0x0094, B:25:0x0097, B:27:0x009d, B:32:0x00ca, B:33:0x00cd, B:35:0x00d3, B:37:0x00e3, B:39:0x00e9, B:59:0x0126, B:60:0x0129, B:62:0x012f, B:63:0x0139, B:65:0x013f, B:70:0x015a, B:71:0x015d, B:73:0x0163, B:75:0x0174, B:76:0x0177, B:78:0x017d, B:83:0x0198, B:84:0x019b, B:86:0x01a1, B:94:0x01bf, B:95:0x01c2, B:97:0x01c8, B:104:0x0220, B:105:0x0223, B:107:0x0229, B:112:0x0242, B:113:0x0245, B:115:0x024b, B:122:0x0288, B:123:0x028b, B:125:0x0291, B:126:0x029c, B:128:0x02a2, B:133:0x02bb, B:134:0x02be, B:136:0x02c4, B:140:0x02e2, B:141:0x02e5, B:143:0x02eb, B:148:0x0304, B:149:0x0307, B:151:0x030d, B:159:0x032b, B:160:0x032e, B:162:0x0334, B:174:0x0362, B:175:0x0365, B:177:0x036b, B:179:0x037c, B:6:0x0022, B:8:0x0028, B:181:0x0381, B:13:0x003c, B:18:0x0058, B:23:0x0070, B:28:0x00a5, B:30:0x00c1, B:31:0x00c7, B:36:0x00db, B:173:0x0361, B:40:0x00f1, B:42:0x00f7, B:44:0x00fb, B:46:0x0103, B:48:0x0107, B:170:0x0353, B:49:0x010b, B:51:0x010f, B:53:0x0113, B:55:0x011b, B:57:0x011f, B:58:0x0123, B:172:0x035b, B:66:0x0147, B:68:0x0153, B:69:0x0158, B:74:0x016b, B:79:0x0185, B:81:0x0191, B:82:0x0196, B:87:0x01a9, B:89:0x01af, B:91:0x01b7, B:93:0x01bb, B:98:0x01d0, B:100:0x01ef, B:101:0x0202, B:103:0x0212, B:108:0x0231, B:110:0x023d, B:111:0x0240, B:116:0x0253, B:118:0x0272, B:120:0x0283, B:121:0x0286, B:129:0x02aa, B:131:0x02b6, B:132:0x02b9, B:137:0x02cc, B:139:0x02df, B:144:0x02f3, B:146:0x02ff, B:147:0x0302, B:152:0x0315, B:154:0x031b, B:156:0x0323, B:158:0x0327, B:163:0x033c, B:165:0x0342, B:167:0x034a, B:169:0x034e, B:178:0x0373), top: B:192:0x0014, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02a2 A[Catch: all -> 0x038f, TRY_LEAVE, TryCatch #2 {all -> 0x038f, blocks: (B:3:0x0014, B:5:0x001a, B:9:0x002b, B:183:0x0383, B:184:0x0386, B:10:0x002e, B:12:0x0034, B:14:0x0047, B:15:0x004a, B:17:0x0050, B:19:0x005f, B:20:0x0062, B:22:0x0068, B:24:0x0094, B:25:0x0097, B:27:0x009d, B:32:0x00ca, B:33:0x00cd, B:35:0x00d3, B:37:0x00e3, B:39:0x00e9, B:59:0x0126, B:60:0x0129, B:62:0x012f, B:63:0x0139, B:65:0x013f, B:70:0x015a, B:71:0x015d, B:73:0x0163, B:75:0x0174, B:76:0x0177, B:78:0x017d, B:83:0x0198, B:84:0x019b, B:86:0x01a1, B:94:0x01bf, B:95:0x01c2, B:97:0x01c8, B:104:0x0220, B:105:0x0223, B:107:0x0229, B:112:0x0242, B:113:0x0245, B:115:0x024b, B:122:0x0288, B:123:0x028b, B:125:0x0291, B:126:0x029c, B:128:0x02a2, B:133:0x02bb, B:134:0x02be, B:136:0x02c4, B:140:0x02e2, B:141:0x02e5, B:143:0x02eb, B:148:0x0304, B:149:0x0307, B:151:0x030d, B:159:0x032b, B:160:0x032e, B:162:0x0334, B:174:0x0362, B:175:0x0365, B:177:0x036b, B:179:0x037c, B:6:0x0022, B:8:0x0028, B:181:0x0381, B:13:0x003c, B:18:0x0058, B:23:0x0070, B:28:0x00a5, B:30:0x00c1, B:31:0x00c7, B:36:0x00db, B:173:0x0361, B:40:0x00f1, B:42:0x00f7, B:44:0x00fb, B:46:0x0103, B:48:0x0107, B:170:0x0353, B:49:0x010b, B:51:0x010f, B:53:0x0113, B:55:0x011b, B:57:0x011f, B:58:0x0123, B:172:0x035b, B:66:0x0147, B:68:0x0153, B:69:0x0158, B:74:0x016b, B:79:0x0185, B:81:0x0191, B:82:0x0196, B:87:0x01a9, B:89:0x01af, B:91:0x01b7, B:93:0x01bb, B:98:0x01d0, B:100:0x01ef, B:101:0x0202, B:103:0x0212, B:108:0x0231, B:110:0x023d, B:111:0x0240, B:116:0x0253, B:118:0x0272, B:120:0x0283, B:121:0x0286, B:129:0x02aa, B:131:0x02b6, B:132:0x02b9, B:137:0x02cc, B:139:0x02df, B:144:0x02f3, B:146:0x02ff, B:147:0x0302, B:152:0x0315, B:154:0x031b, B:156:0x0323, B:158:0x0327, B:163:0x033c, B:165:0x0342, B:167:0x034a, B:169:0x034e, B:178:0x0373), top: B:192:0x0014, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02c4 A[Catch: all -> 0x038f, TRY_LEAVE, TryCatch #2 {all -> 0x038f, blocks: (B:3:0x0014, B:5:0x001a, B:9:0x002b, B:183:0x0383, B:184:0x0386, B:10:0x002e, B:12:0x0034, B:14:0x0047, B:15:0x004a, B:17:0x0050, B:19:0x005f, B:20:0x0062, B:22:0x0068, B:24:0x0094, B:25:0x0097, B:27:0x009d, B:32:0x00ca, B:33:0x00cd, B:35:0x00d3, B:37:0x00e3, B:39:0x00e9, B:59:0x0126, B:60:0x0129, B:62:0x012f, B:63:0x0139, B:65:0x013f, B:70:0x015a, B:71:0x015d, B:73:0x0163, B:75:0x0174, B:76:0x0177, B:78:0x017d, B:83:0x0198, B:84:0x019b, B:86:0x01a1, B:94:0x01bf, B:95:0x01c2, B:97:0x01c8, B:104:0x0220, B:105:0x0223, B:107:0x0229, B:112:0x0242, B:113:0x0245, B:115:0x024b, B:122:0x0288, B:123:0x028b, B:125:0x0291, B:126:0x029c, B:128:0x02a2, B:133:0x02bb, B:134:0x02be, B:136:0x02c4, B:140:0x02e2, B:141:0x02e5, B:143:0x02eb, B:148:0x0304, B:149:0x0307, B:151:0x030d, B:159:0x032b, B:160:0x032e, B:162:0x0334, B:174:0x0362, B:175:0x0365, B:177:0x036b, B:179:0x037c, B:6:0x0022, B:8:0x0028, B:181:0x0381, B:13:0x003c, B:18:0x0058, B:23:0x0070, B:28:0x00a5, B:30:0x00c1, B:31:0x00c7, B:36:0x00db, B:173:0x0361, B:40:0x00f1, B:42:0x00f7, B:44:0x00fb, B:46:0x0103, B:48:0x0107, B:170:0x0353, B:49:0x010b, B:51:0x010f, B:53:0x0113, B:55:0x011b, B:57:0x011f, B:58:0x0123, B:172:0x035b, B:66:0x0147, B:68:0x0153, B:69:0x0158, B:74:0x016b, B:79:0x0185, B:81:0x0191, B:82:0x0196, B:87:0x01a9, B:89:0x01af, B:91:0x01b7, B:93:0x01bb, B:98:0x01d0, B:100:0x01ef, B:101:0x0202, B:103:0x0212, B:108:0x0231, B:110:0x023d, B:111:0x0240, B:116:0x0253, B:118:0x0272, B:120:0x0283, B:121:0x0286, B:129:0x02aa, B:131:0x02b6, B:132:0x02b9, B:137:0x02cc, B:139:0x02df, B:144:0x02f3, B:146:0x02ff, B:147:0x0302, B:152:0x0315, B:154:0x031b, B:156:0x0323, B:158:0x0327, B:163:0x033c, B:165:0x0342, B:167:0x034a, B:169:0x034e, B:178:0x0373), top: B:192:0x0014, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02eb A[Catch: all -> 0x038f, TRY_LEAVE, TryCatch #2 {all -> 0x038f, blocks: (B:3:0x0014, B:5:0x001a, B:9:0x002b, B:183:0x0383, B:184:0x0386, B:10:0x002e, B:12:0x0034, B:14:0x0047, B:15:0x004a, B:17:0x0050, B:19:0x005f, B:20:0x0062, B:22:0x0068, B:24:0x0094, B:25:0x0097, B:27:0x009d, B:32:0x00ca, B:33:0x00cd, B:35:0x00d3, B:37:0x00e3, B:39:0x00e9, B:59:0x0126, B:60:0x0129, B:62:0x012f, B:63:0x0139, B:65:0x013f, B:70:0x015a, B:71:0x015d, B:73:0x0163, B:75:0x0174, B:76:0x0177, B:78:0x017d, B:83:0x0198, B:84:0x019b, B:86:0x01a1, B:94:0x01bf, B:95:0x01c2, B:97:0x01c8, B:104:0x0220, B:105:0x0223, B:107:0x0229, B:112:0x0242, B:113:0x0245, B:115:0x024b, B:122:0x0288, B:123:0x028b, B:125:0x0291, B:126:0x029c, B:128:0x02a2, B:133:0x02bb, B:134:0x02be, B:136:0x02c4, B:140:0x02e2, B:141:0x02e5, B:143:0x02eb, B:148:0x0304, B:149:0x0307, B:151:0x030d, B:159:0x032b, B:160:0x032e, B:162:0x0334, B:174:0x0362, B:175:0x0365, B:177:0x036b, B:179:0x037c, B:6:0x0022, B:8:0x0028, B:181:0x0381, B:13:0x003c, B:18:0x0058, B:23:0x0070, B:28:0x00a5, B:30:0x00c1, B:31:0x00c7, B:36:0x00db, B:173:0x0361, B:40:0x00f1, B:42:0x00f7, B:44:0x00fb, B:46:0x0103, B:48:0x0107, B:170:0x0353, B:49:0x010b, B:51:0x010f, B:53:0x0113, B:55:0x011b, B:57:0x011f, B:58:0x0123, B:172:0x035b, B:66:0x0147, B:68:0x0153, B:69:0x0158, B:74:0x016b, B:79:0x0185, B:81:0x0191, B:82:0x0196, B:87:0x01a9, B:89:0x01af, B:91:0x01b7, B:93:0x01bb, B:98:0x01d0, B:100:0x01ef, B:101:0x0202, B:103:0x0212, B:108:0x0231, B:110:0x023d, B:111:0x0240, B:116:0x0253, B:118:0x0272, B:120:0x0283, B:121:0x0286, B:129:0x02aa, B:131:0x02b6, B:132:0x02b9, B:137:0x02cc, B:139:0x02df, B:144:0x02f3, B:146:0x02ff, B:147:0x0302, B:152:0x0315, B:154:0x031b, B:156:0x0323, B:158:0x0327, B:163:0x033c, B:165:0x0342, B:167:0x034a, B:169:0x034e, B:178:0x0373), top: B:192:0x0014, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x030d A[Catch: all -> 0x038f, TRY_LEAVE, TryCatch #2 {all -> 0x038f, blocks: (B:3:0x0014, B:5:0x001a, B:9:0x002b, B:183:0x0383, B:184:0x0386, B:10:0x002e, B:12:0x0034, B:14:0x0047, B:15:0x004a, B:17:0x0050, B:19:0x005f, B:20:0x0062, B:22:0x0068, B:24:0x0094, B:25:0x0097, B:27:0x009d, B:32:0x00ca, B:33:0x00cd, B:35:0x00d3, B:37:0x00e3, B:39:0x00e9, B:59:0x0126, B:60:0x0129, B:62:0x012f, B:63:0x0139, B:65:0x013f, B:70:0x015a, B:71:0x015d, B:73:0x0163, B:75:0x0174, B:76:0x0177, B:78:0x017d, B:83:0x0198, B:84:0x019b, B:86:0x01a1, B:94:0x01bf, B:95:0x01c2, B:97:0x01c8, B:104:0x0220, B:105:0x0223, B:107:0x0229, B:112:0x0242, B:113:0x0245, B:115:0x024b, B:122:0x0288, B:123:0x028b, B:125:0x0291, B:126:0x029c, B:128:0x02a2, B:133:0x02bb, B:134:0x02be, B:136:0x02c4, B:140:0x02e2, B:141:0x02e5, B:143:0x02eb, B:148:0x0304, B:149:0x0307, B:151:0x030d, B:159:0x032b, B:160:0x032e, B:162:0x0334, B:174:0x0362, B:175:0x0365, B:177:0x036b, B:179:0x037c, B:6:0x0022, B:8:0x0028, B:181:0x0381, B:13:0x003c, B:18:0x0058, B:23:0x0070, B:28:0x00a5, B:30:0x00c1, B:31:0x00c7, B:36:0x00db, B:173:0x0361, B:40:0x00f1, B:42:0x00f7, B:44:0x00fb, B:46:0x0103, B:48:0x0107, B:170:0x0353, B:49:0x010b, B:51:0x010f, B:53:0x0113, B:55:0x011b, B:57:0x011f, B:58:0x0123, B:172:0x035b, B:66:0x0147, B:68:0x0153, B:69:0x0158, B:74:0x016b, B:79:0x0185, B:81:0x0191, B:82:0x0196, B:87:0x01a9, B:89:0x01af, B:91:0x01b7, B:93:0x01bb, B:98:0x01d0, B:100:0x01ef, B:101:0x0202, B:103:0x0212, B:108:0x0231, B:110:0x023d, B:111:0x0240, B:116:0x0253, B:118:0x0272, B:120:0x0283, B:121:0x0286, B:129:0x02aa, B:131:0x02b6, B:132:0x02b9, B:137:0x02cc, B:139:0x02df, B:144:0x02f3, B:146:0x02ff, B:147:0x0302, B:152:0x0315, B:154:0x031b, B:156:0x0323, B:158:0x0327, B:163:0x033c, B:165:0x0342, B:167:0x034a, B:169:0x034e, B:178:0x0373), top: B:192:0x0014, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x032e A[Catch: all -> 0x038f, TryCatch #2 {all -> 0x038f, blocks: (B:3:0x0014, B:5:0x001a, B:9:0x002b, B:183:0x0383, B:184:0x0386, B:10:0x002e, B:12:0x0034, B:14:0x0047, B:15:0x004a, B:17:0x0050, B:19:0x005f, B:20:0x0062, B:22:0x0068, B:24:0x0094, B:25:0x0097, B:27:0x009d, B:32:0x00ca, B:33:0x00cd, B:35:0x00d3, B:37:0x00e3, B:39:0x00e9, B:59:0x0126, B:60:0x0129, B:62:0x012f, B:63:0x0139, B:65:0x013f, B:70:0x015a, B:71:0x015d, B:73:0x0163, B:75:0x0174, B:76:0x0177, B:78:0x017d, B:83:0x0198, B:84:0x019b, B:86:0x01a1, B:94:0x01bf, B:95:0x01c2, B:97:0x01c8, B:104:0x0220, B:105:0x0223, B:107:0x0229, B:112:0x0242, B:113:0x0245, B:115:0x024b, B:122:0x0288, B:123:0x028b, B:125:0x0291, B:126:0x029c, B:128:0x02a2, B:133:0x02bb, B:134:0x02be, B:136:0x02c4, B:140:0x02e2, B:141:0x02e5, B:143:0x02eb, B:148:0x0304, B:149:0x0307, B:151:0x030d, B:159:0x032b, B:160:0x032e, B:162:0x0334, B:174:0x0362, B:175:0x0365, B:177:0x036b, B:179:0x037c, B:6:0x0022, B:8:0x0028, B:181:0x0381, B:13:0x003c, B:18:0x0058, B:23:0x0070, B:28:0x00a5, B:30:0x00c1, B:31:0x00c7, B:36:0x00db, B:173:0x0361, B:40:0x00f1, B:42:0x00f7, B:44:0x00fb, B:46:0x0103, B:48:0x0107, B:170:0x0353, B:49:0x010b, B:51:0x010f, B:53:0x0113, B:55:0x011b, B:57:0x011f, B:58:0x0123, B:172:0x035b, B:66:0x0147, B:68:0x0153, B:69:0x0158, B:74:0x016b, B:79:0x0185, B:81:0x0191, B:82:0x0196, B:87:0x01a9, B:89:0x01af, B:91:0x01b7, B:93:0x01bb, B:98:0x01d0, B:100:0x01ef, B:101:0x0202, B:103:0x0212, B:108:0x0231, B:110:0x023d, B:111:0x0240, B:116:0x0253, B:118:0x0272, B:120:0x0283, B:121:0x0286, B:129:0x02aa, B:131:0x02b6, B:132:0x02b9, B:137:0x02cc, B:139:0x02df, B:144:0x02f3, B:146:0x02ff, B:147:0x0302, B:152:0x0315, B:154:0x031b, B:156:0x0323, B:158:0x0327, B:163:0x033c, B:165:0x0342, B:167:0x034a, B:169:0x034e, B:178:0x0373), top: B:192:0x0014, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0334 A[Catch: all -> 0x038f, TRY_LEAVE, TryCatch #2 {all -> 0x038f, blocks: (B:3:0x0014, B:5:0x001a, B:9:0x002b, B:183:0x0383, B:184:0x0386, B:10:0x002e, B:12:0x0034, B:14:0x0047, B:15:0x004a, B:17:0x0050, B:19:0x005f, B:20:0x0062, B:22:0x0068, B:24:0x0094, B:25:0x0097, B:27:0x009d, B:32:0x00ca, B:33:0x00cd, B:35:0x00d3, B:37:0x00e3, B:39:0x00e9, B:59:0x0126, B:60:0x0129, B:62:0x012f, B:63:0x0139, B:65:0x013f, B:70:0x015a, B:71:0x015d, B:73:0x0163, B:75:0x0174, B:76:0x0177, B:78:0x017d, B:83:0x0198, B:84:0x019b, B:86:0x01a1, B:94:0x01bf, B:95:0x01c2, B:97:0x01c8, B:104:0x0220, B:105:0x0223, B:107:0x0229, B:112:0x0242, B:113:0x0245, B:115:0x024b, B:122:0x0288, B:123:0x028b, B:125:0x0291, B:126:0x029c, B:128:0x02a2, B:133:0x02bb, B:134:0x02be, B:136:0x02c4, B:140:0x02e2, B:141:0x02e5, B:143:0x02eb, B:148:0x0304, B:149:0x0307, B:151:0x030d, B:159:0x032b, B:160:0x032e, B:162:0x0334, B:174:0x0362, B:175:0x0365, B:177:0x036b, B:179:0x037c, B:6:0x0022, B:8:0x0028, B:181:0x0381, B:13:0x003c, B:18:0x0058, B:23:0x0070, B:28:0x00a5, B:30:0x00c1, B:31:0x00c7, B:36:0x00db, B:173:0x0361, B:40:0x00f1, B:42:0x00f7, B:44:0x00fb, B:46:0x0103, B:48:0x0107, B:170:0x0353, B:49:0x010b, B:51:0x010f, B:53:0x0113, B:55:0x011b, B:57:0x011f, B:58:0x0123, B:172:0x035b, B:66:0x0147, B:68:0x0153, B:69:0x0158, B:74:0x016b, B:79:0x0185, B:81:0x0191, B:82:0x0196, B:87:0x01a9, B:89:0x01af, B:91:0x01b7, B:93:0x01bb, B:98:0x01d0, B:100:0x01ef, B:101:0x0202, B:103:0x0212, B:108:0x0231, B:110:0x023d, B:111:0x0240, B:116:0x0253, B:118:0x0272, B:120:0x0283, B:121:0x0286, B:129:0x02aa, B:131:0x02b6, B:132:0x02b9, B:137:0x02cc, B:139:0x02df, B:144:0x02f3, B:146:0x02ff, B:147:0x0302, B:152:0x0315, B:154:0x031b, B:156:0x0323, B:158:0x0327, B:163:0x033c, B:165:0x0342, B:167:0x034a, B:169:0x034e, B:178:0x0373), top: B:192:0x0014, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x036b A[Catch: all -> 0x038f, TRY_LEAVE, TryCatch #2 {all -> 0x038f, blocks: (B:3:0x0014, B:5:0x001a, B:9:0x002b, B:183:0x0383, B:184:0x0386, B:10:0x002e, B:12:0x0034, B:14:0x0047, B:15:0x004a, B:17:0x0050, B:19:0x005f, B:20:0x0062, B:22:0x0068, B:24:0x0094, B:25:0x0097, B:27:0x009d, B:32:0x00ca, B:33:0x00cd, B:35:0x00d3, B:37:0x00e3, B:39:0x00e9, B:59:0x0126, B:60:0x0129, B:62:0x012f, B:63:0x0139, B:65:0x013f, B:70:0x015a, B:71:0x015d, B:73:0x0163, B:75:0x0174, B:76:0x0177, B:78:0x017d, B:83:0x0198, B:84:0x019b, B:86:0x01a1, B:94:0x01bf, B:95:0x01c2, B:97:0x01c8, B:104:0x0220, B:105:0x0223, B:107:0x0229, B:112:0x0242, B:113:0x0245, B:115:0x024b, B:122:0x0288, B:123:0x028b, B:125:0x0291, B:126:0x029c, B:128:0x02a2, B:133:0x02bb, B:134:0x02be, B:136:0x02c4, B:140:0x02e2, B:141:0x02e5, B:143:0x02eb, B:148:0x0304, B:149:0x0307, B:151:0x030d, B:159:0x032b, B:160:0x032e, B:162:0x0334, B:174:0x0362, B:175:0x0365, B:177:0x036b, B:179:0x037c, B:6:0x0022, B:8:0x0028, B:181:0x0381, B:13:0x003c, B:18:0x0058, B:23:0x0070, B:28:0x00a5, B:30:0x00c1, B:31:0x00c7, B:36:0x00db, B:173:0x0361, B:40:0x00f1, B:42:0x00f7, B:44:0x00fb, B:46:0x0103, B:48:0x0107, B:170:0x0353, B:49:0x010b, B:51:0x010f, B:53:0x0113, B:55:0x011b, B:57:0x011f, B:58:0x0123, B:172:0x035b, B:66:0x0147, B:68:0x0153, B:69:0x0158, B:74:0x016b, B:79:0x0185, B:81:0x0191, B:82:0x0196, B:87:0x01a9, B:89:0x01af, B:91:0x01b7, B:93:0x01bb, B:98:0x01d0, B:100:0x01ef, B:101:0x0202, B:103:0x0212, B:108:0x0231, B:110:0x023d, B:111:0x0240, B:116:0x0253, B:118:0x0272, B:120:0x0283, B:121:0x0286, B:129:0x02aa, B:131:0x02b6, B:132:0x02b9, B:137:0x02cc, B:139:0x02df, B:144:0x02f3, B:146:0x02ff, B:147:0x0302, B:152:0x0315, B:154:0x031b, B:156:0x0323, B:158:0x0327, B:163:0x033c, B:165:0x0342, B:167:0x034a, B:169:0x034e, B:178:0x0373), top: B:192:0x0014, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010b A[Catch: Exception -> 0x0380, all -> 0x0382, TryCatch #0 {Exception -> 0x0380, blocks: (B:6:0x0022, B:8:0x0028, B:13:0x003c, B:18:0x0058, B:23:0x0070, B:28:0x00a5, B:30:0x00c1, B:31:0x00c7, B:36:0x00db, B:173:0x0361, B:40:0x00f1, B:42:0x00f7, B:44:0x00fb, B:46:0x0103, B:48:0x0107, B:170:0x0353, B:49:0x010b, B:51:0x010f, B:53:0x0113, B:55:0x011b, B:57:0x011f, B:58:0x0123, B:172:0x035b, B:66:0x0147, B:68:0x0153, B:69:0x0158, B:74:0x016b, B:79:0x0185, B:81:0x0191, B:82:0x0196, B:87:0x01a9, B:89:0x01af, B:91:0x01b7, B:93:0x01bb, B:98:0x01d0, B:100:0x01ef, B:101:0x0202, B:103:0x0212, B:108:0x0231, B:110:0x023d, B:111:0x0240, B:116:0x0253, B:118:0x0272, B:120:0x0283, B:121:0x0286, B:129:0x02aa, B:131:0x02b6, B:132:0x02b9, B:137:0x02cc, B:139:0x02df, B:144:0x02f3, B:146:0x02ff, B:147:0x0302, B:152:0x0315, B:154:0x031b, B:156:0x0323, B:158:0x0327, B:163:0x033c, B:165:0x0342, B:167:0x034a, B:169:0x034e, B:178:0x0373), top: B:190:0x0022, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011b A[Catch: Exception -> 0x0380, all -> 0x0382, TryCatch #0 {Exception -> 0x0380, blocks: (B:6:0x0022, B:8:0x0028, B:13:0x003c, B:18:0x0058, B:23:0x0070, B:28:0x00a5, B:30:0x00c1, B:31:0x00c7, B:36:0x00db, B:173:0x0361, B:40:0x00f1, B:42:0x00f7, B:44:0x00fb, B:46:0x0103, B:48:0x0107, B:170:0x0353, B:49:0x010b, B:51:0x010f, B:53:0x0113, B:55:0x011b, B:57:0x011f, B:58:0x0123, B:172:0x035b, B:66:0x0147, B:68:0x0153, B:69:0x0158, B:74:0x016b, B:79:0x0185, B:81:0x0191, B:82:0x0196, B:87:0x01a9, B:89:0x01af, B:91:0x01b7, B:93:0x01bb, B:98:0x01d0, B:100:0x01ef, B:101:0x0202, B:103:0x0212, B:108:0x0231, B:110:0x023d, B:111:0x0240, B:116:0x0253, B:118:0x0272, B:120:0x0283, B:121:0x0286, B:129:0x02aa, B:131:0x02b6, B:132:0x02b9, B:137:0x02cc, B:139:0x02df, B:144:0x02f3, B:146:0x02ff, B:147:0x0302, B:152:0x0315, B:154:0x031b, B:156:0x0323, B:158:0x0327, B:163:0x033c, B:165:0x0342, B:167:0x034a, B:169:0x034e, B:178:0x0373), top: B:190:0x0022, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012f A[Catch: all -> 0x038f, TryCatch #2 {all -> 0x038f, blocks: (B:3:0x0014, B:5:0x001a, B:9:0x002b, B:183:0x0383, B:184:0x0386, B:10:0x002e, B:12:0x0034, B:14:0x0047, B:15:0x004a, B:17:0x0050, B:19:0x005f, B:20:0x0062, B:22:0x0068, B:24:0x0094, B:25:0x0097, B:27:0x009d, B:32:0x00ca, B:33:0x00cd, B:35:0x00d3, B:37:0x00e3, B:39:0x00e9, B:59:0x0126, B:60:0x0129, B:62:0x012f, B:63:0x0139, B:65:0x013f, B:70:0x015a, B:71:0x015d, B:73:0x0163, B:75:0x0174, B:76:0x0177, B:78:0x017d, B:83:0x0198, B:84:0x019b, B:86:0x01a1, B:94:0x01bf, B:95:0x01c2, B:97:0x01c8, B:104:0x0220, B:105:0x0223, B:107:0x0229, B:112:0x0242, B:113:0x0245, B:115:0x024b, B:122:0x0288, B:123:0x028b, B:125:0x0291, B:126:0x029c, B:128:0x02a2, B:133:0x02bb, B:134:0x02be, B:136:0x02c4, B:140:0x02e2, B:141:0x02e5, B:143:0x02eb, B:148:0x0304, B:149:0x0307, B:151:0x030d, B:159:0x032b, B:160:0x032e, B:162:0x0334, B:174:0x0362, B:175:0x0365, B:177:0x036b, B:179:0x037c, B:6:0x0022, B:8:0x0028, B:181:0x0381, B:13:0x003c, B:18:0x0058, B:23:0x0070, B:28:0x00a5, B:30:0x00c1, B:31:0x00c7, B:36:0x00db, B:173:0x0361, B:40:0x00f1, B:42:0x00f7, B:44:0x00fb, B:46:0x0103, B:48:0x0107, B:170:0x0353, B:49:0x010b, B:51:0x010f, B:53:0x0113, B:55:0x011b, B:57:0x011f, B:58:0x0123, B:172:0x035b, B:66:0x0147, B:68:0x0153, B:69:0x0158, B:74:0x016b, B:79:0x0185, B:81:0x0191, B:82:0x0196, B:87:0x01a9, B:89:0x01af, B:91:0x01b7, B:93:0x01bb, B:98:0x01d0, B:100:0x01ef, B:101:0x0202, B:103:0x0212, B:108:0x0231, B:110:0x023d, B:111:0x0240, B:116:0x0253, B:118:0x0272, B:120:0x0283, B:121:0x0286, B:129:0x02aa, B:131:0x02b6, B:132:0x02b9, B:137:0x02cc, B:139:0x02df, B:144:0x02f3, B:146:0x02ff, B:147:0x0302, B:152:0x0315, B:154:0x031b, B:156:0x0323, B:158:0x0327, B:163:0x033c, B:165:0x0342, B:167:0x034a, B:169:0x034e, B:178:0x0373), top: B:192:0x0014, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0139 A[Catch: all -> 0x038f, TryCatch #2 {all -> 0x038f, blocks: (B:3:0x0014, B:5:0x001a, B:9:0x002b, B:183:0x0383, B:184:0x0386, B:10:0x002e, B:12:0x0034, B:14:0x0047, B:15:0x004a, B:17:0x0050, B:19:0x005f, B:20:0x0062, B:22:0x0068, B:24:0x0094, B:25:0x0097, B:27:0x009d, B:32:0x00ca, B:33:0x00cd, B:35:0x00d3, B:37:0x00e3, B:39:0x00e9, B:59:0x0126, B:60:0x0129, B:62:0x012f, B:63:0x0139, B:65:0x013f, B:70:0x015a, B:71:0x015d, B:73:0x0163, B:75:0x0174, B:76:0x0177, B:78:0x017d, B:83:0x0198, B:84:0x019b, B:86:0x01a1, B:94:0x01bf, B:95:0x01c2, B:97:0x01c8, B:104:0x0220, B:105:0x0223, B:107:0x0229, B:112:0x0242, B:113:0x0245, B:115:0x024b, B:122:0x0288, B:123:0x028b, B:125:0x0291, B:126:0x029c, B:128:0x02a2, B:133:0x02bb, B:134:0x02be, B:136:0x02c4, B:140:0x02e2, B:141:0x02e5, B:143:0x02eb, B:148:0x0304, B:149:0x0307, B:151:0x030d, B:159:0x032b, B:160:0x032e, B:162:0x0334, B:174:0x0362, B:175:0x0365, B:177:0x036b, B:179:0x037c, B:6:0x0022, B:8:0x0028, B:181:0x0381, B:13:0x003c, B:18:0x0058, B:23:0x0070, B:28:0x00a5, B:30:0x00c1, B:31:0x00c7, B:36:0x00db, B:173:0x0361, B:40:0x00f1, B:42:0x00f7, B:44:0x00fb, B:46:0x0103, B:48:0x0107, B:170:0x0353, B:49:0x010b, B:51:0x010f, B:53:0x0113, B:55:0x011b, B:57:0x011f, B:58:0x0123, B:172:0x035b, B:66:0x0147, B:68:0x0153, B:69:0x0158, B:74:0x016b, B:79:0x0185, B:81:0x0191, B:82:0x0196, B:87:0x01a9, B:89:0x01af, B:91:0x01b7, B:93:0x01bb, B:98:0x01d0, B:100:0x01ef, B:101:0x0202, B:103:0x0212, B:108:0x0231, B:110:0x023d, B:111:0x0240, B:116:0x0253, B:118:0x0272, B:120:0x0283, B:121:0x0286, B:129:0x02aa, B:131:0x02b6, B:132:0x02b9, B:137:0x02cc, B:139:0x02df, B:144:0x02f3, B:146:0x02ff, B:147:0x0302, B:152:0x0315, B:154:0x031b, B:156:0x0323, B:158:0x0327, B:163:0x033c, B:165:0x0342, B:167:0x034a, B:169:0x034e, B:178:0x0373), top: B:192:0x0014, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01c8 A[Catch: all -> 0x038f, TRY_LEAVE, TryCatch #2 {all -> 0x038f, blocks: (B:3:0x0014, B:5:0x001a, B:9:0x002b, B:183:0x0383, B:184:0x0386, B:10:0x002e, B:12:0x0034, B:14:0x0047, B:15:0x004a, B:17:0x0050, B:19:0x005f, B:20:0x0062, B:22:0x0068, B:24:0x0094, B:25:0x0097, B:27:0x009d, B:32:0x00ca, B:33:0x00cd, B:35:0x00d3, B:37:0x00e3, B:39:0x00e9, B:59:0x0126, B:60:0x0129, B:62:0x012f, B:63:0x0139, B:65:0x013f, B:70:0x015a, B:71:0x015d, B:73:0x0163, B:75:0x0174, B:76:0x0177, B:78:0x017d, B:83:0x0198, B:84:0x019b, B:86:0x01a1, B:94:0x01bf, B:95:0x01c2, B:97:0x01c8, B:104:0x0220, B:105:0x0223, B:107:0x0229, B:112:0x0242, B:113:0x0245, B:115:0x024b, B:122:0x0288, B:123:0x028b, B:125:0x0291, B:126:0x029c, B:128:0x02a2, B:133:0x02bb, B:134:0x02be, B:136:0x02c4, B:140:0x02e2, B:141:0x02e5, B:143:0x02eb, B:148:0x0304, B:149:0x0307, B:151:0x030d, B:159:0x032b, B:160:0x032e, B:162:0x0334, B:174:0x0362, B:175:0x0365, B:177:0x036b, B:179:0x037c, B:6:0x0022, B:8:0x0028, B:181:0x0381, B:13:0x003c, B:18:0x0058, B:23:0x0070, B:28:0x00a5, B:30:0x00c1, B:31:0x00c7, B:36:0x00db, B:173:0x0361, B:40:0x00f1, B:42:0x00f7, B:44:0x00fb, B:46:0x0103, B:48:0x0107, B:170:0x0353, B:49:0x010b, B:51:0x010f, B:53:0x0113, B:55:0x011b, B:57:0x011f, B:58:0x0123, B:172:0x035b, B:66:0x0147, B:68:0x0153, B:69:0x0158, B:74:0x016b, B:79:0x0185, B:81:0x0191, B:82:0x0196, B:87:0x01a9, B:89:0x01af, B:91:0x01b7, B:93:0x01bb, B:98:0x01d0, B:100:0x01ef, B:101:0x0202, B:103:0x0212, B:108:0x0231, B:110:0x023d, B:111:0x0240, B:116:0x0253, B:118:0x0272, B:120:0x0283, B:121:0x0286, B:129:0x02aa, B:131:0x02b6, B:132:0x02b9, B:137:0x02cc, B:139:0x02df, B:144:0x02f3, B:146:0x02ff, B:147:0x0302, B:152:0x0315, B:154:0x031b, B:156:0x0323, B:158:0x0327, B:163:0x033c, B:165:0x0342, B:167:0x034a, B:169:0x034e, B:178:0x0373), top: B:192:0x0014, inners: #1 }] */
    @Override // androidx.lifecycle.LiveData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onInactive() {
        String str;
        C46795MQg c46795MQg;
        ListenableFuture listenableFuture;
        ListenableFuture listenableFuture2;
        LG9 lg9 = this.A04.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = lg9.A0I;
        c1ye.A05("messaging.threadsettings.secondarydata.ThreadSettingsSecondaryDataInterfaceSpec", "onUnsubscribe");
        try {
            try {
                if (LG9.A0J(lg9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.notify.mutexapp.threadsettingsdata.ThreadSettingsMuteData", "onUnsubscribe");
                    try {
                        C4EB c4eb = lg9.A0G.A00;
                        if (c4eb != null) {
                            c4eb.DGl();
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (LG9.A0L(lg9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.presence.core.threadsettingssubtitledata.ThreadSettingsSubtitleData", "onUnsubscribe");
                    C34224GDh c34224GDh = lg9.A0J.A03;
                    c34224GDh.A02(false);
                    c34224GDh.A00(null);
                    C18P.A18(c1ye);
                }
                if (LG9.A0O(lg9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.wellbeing.selfremediation.restrict.threadsettingsdata.RestrictThreadSettingsData", "onUnsubscribe");
                    lg9.A0N.A02.DGl();
                    C18P.A18(c1ye);
                }
                if (LG9.A08(lg9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.business.ads.leadgen.messenger.threadsettingsrow.pageinfoloader.MessengerThreadSettingsPageInfoData", "onUnsubscribe");
                    MessengerThreadSettingsPageInfoData messengerThreadSettingsPageInfoData = lg9.A05;
                    C47750MnZ c47750MnZ = (C47750MnZ) C273418w.A0D(messengerThreadSettingsPageInfoData.A02);
                    C47751Mna c47751Mna = messengerThreadSettingsPageInfoData.A04;
                    C24750yX.A0G(c47751Mna, 0);
                    c47750MnZ.A00.remove(c47751Mna);
                    ((GJ0) C273418w.A0D(messengerThreadSettingsPageInfoData.A03)).A06.A02();
                    messengerThreadSettingsPageInfoData.A07 = false;
                    C18P.A18(c1ye);
                }
                if (LG9.A0K(lg9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.payments.core.threadsettingssecondarydata.ThreadSettingsPaymentInfoData", "onUnsubscribe");
                    ThreadSettingsPaymentInfoData threadSettingsPaymentInfoData = lg9.A0H;
                    ((C48175MvK) C273418w.A0D(threadSettingsPaymentInfoData.A02)).A00 = null;
                    C48175MvK c48175MvK = (C48175MvK) C273418w.A0D(threadSettingsPaymentInfoData.A02);
                    if (AbstractC85763z2.A02(c48175MvK.A01)) {
                        c48175MvK.A01.cancel(true);
                    }
                    threadSettingsPaymentInfoData.A00 = false;
                }
                if (LG9.A0I(lg9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.mentorship.core.threadsettingssecondarydata.ThreadSettingsMentorshipInfoData", "onUnsubscribe");
                    throw AnonymousClass001.A0R("dataLoader$delegate");
                }
                if (LG9.A09(lg9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.business.ads.orderhistory.threadorderhistory.threadsettingssecondarydata.ThreadSettingsPlacedOrdersInfoData", "onUnsubscribe");
                    ThreadSettingsPlacedOrdersInfoData threadSettingsPlacedOrdersInfoData = lg9.A06;
                    C46801MQo c46801MQo = threadSettingsPlacedOrdersInfoData.A01;
                    if (c46801MQo == null || (listenableFuture2 = c46801MQo.A01) == null) {
                        c46795MQg = threadSettingsPlacedOrdersInfoData.A00;
                        if (c46795MQg != null && (listenableFuture = c46795MQg.A01) != null) {
                            str = "fetchOrdersQueryFuture";
                            if (AbstractC85763z2.A02(listenableFuture)) {
                                ListenableFuture listenableFuture3 = c46795MQg.A01;
                                if (listenableFuture3 != null) {
                                    listenableFuture3.cancel(true);
                                }
                            }
                        }
                        threadSettingsPlacedOrdersInfoData.A02 = false;
                        if (LG9.A0R(lg9)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("presence.core.threadsettingsdata.ThreadSettingsPresenceData", "onUnsubscribe");
                            throw AnonymousClass001.A0R("presenceManager$delegate");
                        }
                        if (LG9.A0F(lg9)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.threadsettings.communitydata.ChannelCommunityData", "onUnsubscribe");
                            ChannelCommunityData channelCommunityData = lg9.A0C;
                            channelCommunityData.A05.set(false);
                            LiveData liveData = channelCommunityData.A00;
                            if (liveData != null) {
                                liveData.removeObserver(channelCommunityData.A01);
                            }
                            channelCommunityData.A00 = null;
                            C18P.A18(c1ye);
                        }
                        if (LG9.A0D(lg9)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.communityinfo.secondarydata.communitydata.CommunityData", "onUnsubscribe");
                            CommunityData communityData = lg9.A0A;
                            communityData.A00.removeObserver(communityData.A01);
                            C18P.A18(c1ye);
                        }
                        if (LG9.A0E(lg9)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.events.secondarydata.eventsdata.EventsData", "onUnsubscribe");
                            EventsData eventsData = lg9.A0B;
                            eventsData.A05.set(false);
                            LiveData liveData2 = eventsData.A01;
                            if (liveData2 != null) {
                                liveData2.removeObserver(eventsData.A02);
                            }
                            eventsData.A01 = null;
                            C18P.A18(c1ye);
                        }
                        if (LG9.A0B(lg9)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.business.p2bdifferentiation.threadsettingsdata.P2BPrivacyDisclosureThreadSettingsData", "onUnsubscribe");
                            P2BPrivacyDisclosureThreadSettingsData p2BPrivacyDisclosureThreadSettingsData = lg9.A08;
                            ListenableFuture listenableFuture4 = p2BPrivacyDisclosureThreadSettingsData.A00;
                            if (listenableFuture4 != null) {
                                str = "queryFuture";
                                if (AbstractC85763z2.A02(listenableFuture4)) {
                                    ListenableFuture listenableFuture5 = p2BPrivacyDisclosureThreadSettingsData.A00;
                                    if (listenableFuture5 != null) {
                                        listenableFuture5.cancel(true);
                                    }
                                }
                            }
                            C18P.A18(c1ye);
                            if (LG9.A0G(lg9)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.groups.core.threadsettingssecondarydata.showmemberrequestsdata.ShowMemberRequestsDataImplementation", "onUnsubscribe");
                                ShowMemberRequestsDataImplementation showMemberRequestsDataImplementation = lg9.A0D;
                                showMemberRequestsDataImplementation.A07.set(false);
                                C272118f.A01(83061);
                                FbUserSession fbUserSession = showMemberRequestsDataImplementation.A00;
                                if (C18N.A1X(C1CO.A08(), 36320489722954162L)) {
                                    ((C52742Wq) AbstractC29061Hl.A06(fbUserSession, 65699)).A05(showMemberRequestsDataImplementation.A04.A0w());
                                } else if (!((C54182bI) C273418w.A0D(showMemberRequestsDataImplementation.A02)).A00(showMemberRequestsDataImplementation.A04)) {
                                    ((C23K) AbstractC29061Hl.A06(fbUserSession, 66145)).A01(showMemberRequestsDataImplementation.A06);
                                }
                                C18P.A18(c1ye);
                            }
                            if (LG9.A06(lg9)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.aibot.core.threadsettings.aibotprofiledata.ThreadSettingsAiBotProfileDataLoader", "onUnsubscribe");
                                ThreadSettingsAiBotProfileDataLoader threadSettingsAiBotProfileDataLoader = lg9.A03;
                                threadSettingsAiBotProfileDataLoader.A03.set(false);
                                C4AO c4ao = threadSettingsAiBotProfileDataLoader.A00;
                                if (c4ao != null) {
                                    c4ao.removeAllResultCallbacks();
                                }
                                threadSettingsAiBotProfileDataLoader.A00 = null;
                                C18P.A18(c1ye);
                            }
                            if (LG9.A07(lg9)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.aibot.core.threadsettings.aipagecustomcommand.data.ThreadSettingsAiPageCustomCommandLoader", "onUnsubscribe");
                                C866941r c866941r = (C866941r) C273418w.A0D(lg9.A04.A00);
                                C273418w.A0G(c866941r.A02);
                                if (C18N.A1X(C1CO.A08(), 36321052367209558L)) {
                                    C4O0 c4o0 = (C4O0) C273418w.A0D(c866941r.A01);
                                    c4o0.A03.set(false);
                                    C4AO c4ao2 = c4o0.A00;
                                    if (c4ao2 != null) {
                                        c4ao2.removeAllResultCallbacks();
                                    }
                                    c4o0.A00 = null;
                                }
                                C18P.A18(c1ye);
                            }
                            if (LG9.A0C(lg9)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.communitymessaging.communityinfo.admodreview.badging.PendingAdmodReviewBadgeCountFetcher", "onUnsubscribe");
                                C18P.A18(c1ye);
                            }
                            if (LG9.A0Q(lg9)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messenger.neue.settings.namojieditflow.thread.settings.ThreadSettingsNamojiDataLoader", "onUnsubscribe");
                                ThreadSettingsNamojiDataLoader threadSettingsNamojiDataLoader = lg9.A0P;
                                threadSettingsNamojiDataLoader.A03.set(false);
                                C4AO c4ao3 = threadSettingsNamojiDataLoader.A00;
                                if (c4ao3 != null) {
                                    c4ao3.removeAllResultCallbacks();
                                }
                                threadSettingsNamojiDataLoader.A00 = null;
                                C18P.A18(c1ye);
                            }
                            if (LG9.A0H(lg9)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.marketplace.threadsettings.secondarydata.ThreadSettingsMarketplaceSecondaryDataLoader", "onUnsubscribe");
                                ThreadSettingsMarketplaceSecondaryDataLoader threadSettingsMarketplaceSecondaryDataLoader = lg9.A0E;
                                threadSettingsMarketplaceSecondaryDataLoader.A04.set(false);
                                threadSettingsMarketplaceSecondaryDataLoader.A05.set(0L);
                                F8E f8e = threadSettingsMarketplaceSecondaryDataLoader.A00;
                                if (f8e != null) {
                                    f8e.DGk();
                                }
                                C18P.A18(c1ye);
                            }
                            if (LG9.A0P(lg9)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messenger.neue.settings.avatar.threadsettings.secondarydata.ThreadSettingsAvatarVersionKeyDataLoader", "onUnsubscribe");
                                ThreadSettingsAvatarVersionKeyDataLoader threadSettingsAvatarVersionKeyDataLoader = lg9.A0O;
                                threadSettingsAvatarVersionKeyDataLoader.A03.set(false);
                                InterfaceC880948m interfaceC880948m = threadSettingsAvatarVersionKeyDataLoader.A00;
                                if (interfaceC880948m != null) {
                                    interfaceC880948m.ADv(null);
                                }
                                threadSettingsAvatarVersionKeyDataLoader.A00 = null;
                                C18P.A18(c1ye);
                            }
                            if (LG9.A0A(lg9)) {
                                if (LG9.A0N(lg9)) {
                                }
                                if (LG9.A0M(lg9)) {
                                }
                                c1ye.A00();
                                this.A03 = null;
                                this.A05 = null;
                                return;
                            }
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.business.b2pcallconsent.threadsettingsdata.B2PCallConsentThreadSettingsData", "onUnsubscribe");
                            B2PCallConsentThreadSettingsData b2PCallConsentThreadSettingsData = lg9.A07;
                            ListenableFuture listenableFuture6 = b2PCallConsentThreadSettingsData.A00;
                            if (listenableFuture6 != null) {
                                str = "queryFuture";
                                if (AbstractC85763z2.A02(listenableFuture6)) {
                                    ListenableFuture listenableFuture7 = b2PCallConsentThreadSettingsData.A00;
                                    if (listenableFuture7 != null) {
                                        listenableFuture7.cancel(true);
                                    }
                                }
                            }
                            C18P.A18(c1ye);
                            if (LG9.A0N(lg9)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.rtc.marketplace.calling.threadsettingsdata.MarketplaceCallingThreadSettingData", "onUnsubscribe");
                                MarketplaceCallingThreadSettingData marketplaceCallingThreadSettingData = lg9.A0L;
                                ListenableFuture listenableFuture8 = marketplaceCallingThreadSettingData.A00;
                                if (listenableFuture8 != null) {
                                    str = "queryFuture";
                                    if (AbstractC85763z2.A02(listenableFuture8)) {
                                        ListenableFuture listenableFuture9 = marketplaceCallingThreadSettingData.A00;
                                        if (listenableFuture9 != null) {
                                            listenableFuture9.cancel(true);
                                        }
                                    }
                                }
                            }
                            if (LG9.A0M(lg9)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.publicchats.threadsettingsdata.loaders.fubssubscribe.ThreadSettingsFubsSubscribeSecondaryDataLoader", "onUnsubscribe");
                                ThreadSettingsFubsSubscribeSecondaryDataLoader threadSettingsFubsSubscribeSecondaryDataLoader = lg9.A0K;
                                threadSettingsFubsSubscribeSecondaryDataLoader.A01.A0E(threadSettingsFubsSubscribeSecondaryDataLoader.A06);
                                C18P.A18(c1ye);
                            }
                            c1ye.A00();
                            this.A03 = null;
                            this.A05 = null;
                            return;
                        }
                        if (LG9.A0G(lg9)) {
                        }
                        if (LG9.A06(lg9)) {
                        }
                        if (LG9.A07(lg9)) {
                        }
                        if (LG9.A0C(lg9)) {
                        }
                        if (LG9.A0Q(lg9)) {
                        }
                        if (LG9.A0H(lg9)) {
                        }
                        if (LG9.A0P(lg9)) {
                        }
                        if (LG9.A0A(lg9)) {
                        }
                    } else {
                        str = "fetchPlacedOrdersQueryFuture";
                        if (AbstractC85763z2.A02(listenableFuture2)) {
                            ListenableFuture listenableFuture10 = c46801MQo.A01;
                            if (listenableFuture10 != null) {
                                listenableFuture10.cancel(true);
                                c46795MQg = threadSettingsPlacedOrdersInfoData.A00;
                                if (c46795MQg != null) {
                                    str = "fetchOrdersQueryFuture";
                                    if (AbstractC85763z2.A02(listenableFuture)) {
                                    }
                                }
                                threadSettingsPlacedOrdersInfoData.A02 = false;
                                if (LG9.A0R(lg9)) {
                                }
                            }
                        }
                    }
                } else if (LG9.A0R(lg9)) {
                }
                C24750yX.A0O(str);
            } finally {
                C18P.A18(c1ye);
            }
        } catch (Throwable th) {
            c1ye.A00();
            throw th;
        }
    }
}
