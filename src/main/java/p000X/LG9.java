package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.plugins.core.threadsettings.aibotprofiledata.ThreadSettingsAiBotProfileDataLoader;
import com.facebook.messaging.aibot.plugins.core.threadsettings.aipagecustomcommand.data.ThreadSettingsAiPageCustomCommandLoader;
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
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsdata.ThreadSettingsMuteData;
import com.facebook.messaging.payments.plugins.core.threadsettingssecondarydata.ThreadSettingsPaymentInfoData;
import com.facebook.messaging.presence.plugins.core.threadsettingssubtitledata.ThreadSettingsSubtitleData;
import com.facebook.messaging.publicchats.plugins.threadsettingsdata.loaders.fubssubscribe.ThreadSettingsFubsSubscribeSecondaryDataLoader;
import com.facebook.messaging.rtc.marketplace.plugins.calling.threadsettingsdata.MarketplaceCallingThreadSettingData;
import com.facebook.messaging.wellbeing.selfremediation.restrict.plugins.threadsettingsdata.RestrictThreadSettingsData;
import com.facebook.messenger.neue.settings.avatar.plugins.threadsettings.secondarydata.ThreadSettingsAvatarVersionKeyDataLoader;
import com.facebook.messenger.neue.settings.namojieditflow.plugins.thread.settings.ThreadSettingsNamojiDataLoader;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LG9 {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public ThreadSettingsAiBotProfileDataLoader A03;
    public ThreadSettingsAiPageCustomCommandLoader A04;
    public MessengerThreadSettingsPageInfoData A05;
    public ThreadSettingsPlacedOrdersInfoData A06;
    public B2PCallConsentThreadSettingsData A07;
    public P2BPrivacyDisclosureThreadSettingsData A08;
    public PendingAdmodReviewBadgeCountFetcher A09;
    public CommunityData A0A;
    public EventsData A0B;
    public ChannelCommunityData A0C;
    public ShowMemberRequestsDataImplementation A0D;
    public ThreadSettingsMarketplaceSecondaryDataLoader A0E;
    public ThreadKey A0F;
    public ThreadSettingsMuteData A0G;
    public ThreadSettingsPaymentInfoData A0H;
    public C1YE A0I;
    public ThreadSettingsSubtitleData A0J;
    public ThreadSettingsFubsSubscribeSecondaryDataLoader A0K;
    public MarketplaceCallingThreadSettingData A0L;
    public C34131G8i A0M;
    public RestrictThreadSettingsData A0N;
    public ThreadSettingsAvatarVersionKeyDataLoader A0O;
    public ThreadSettingsNamojiDataLoader A0P;
    public ParcelableSecondaryData A0Q;
    public Object A0R;
    public Object A0S;
    public Object A0T;
    public Object A0U;
    public Object A0V;
    public Object A0W;
    public Object A0X;
    public Object A0Y;
    public Object A0Z;
    public Object A0a;
    public Object A0b;
    public Object A0c;
    public Object A0d;
    public Object A0e;
    public Object A0f;
    public Object A0g;
    public Object A0h;
    public Object A0i;
    public Object A0j;
    public Object A0k;
    public Object A0l;
    public Object A0m;

    public static MessengerThreadSettingsPageInfoData A00(Context context, FbUserSession fbUserSession, C34131G8i c34131G8i) {
        C18Q.A0W(context, c34131G8i, fbUserSession);
        MessengerThreadSettingsPageInfoData messengerThreadSettingsPageInfoData = new MessengerThreadSettingsPageInfoData();
        messengerThreadSettingsPageInfoData.A00 = context;
        messengerThreadSettingsPageInfoData.A05 = c34131G8i;
        messengerThreadSettingsPageInfoData.A01 = fbUserSession;
        messengerThreadSettingsPageInfoData.A03 = C273318u.A01(context, 99587);
        messengerThreadSettingsPageInfoData.A02 = C273518x.A00(131733);
        messengerThreadSettingsPageInfoData.A04 = new C47751Mna(messengerThreadSettingsPageInfoData);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return messengerThreadSettingsPageInfoData;
    }

    public static PendingAdmodReviewBadgeCountFetcher A01(Context context, FbUserSession fbUserSession, ParcelableSecondaryData parcelableSecondaryData) {
        PendingAdmodReviewBadgeCountFetcher pendingAdmodReviewBadgeCountFetcher = new PendingAdmodReviewBadgeCountFetcher();
        pendingAdmodReviewBadgeCountFetcher.A00 = context;
        pendingAdmodReviewBadgeCountFetcher.A01 = fbUserSession;
        pendingAdmodReviewBadgeCountFetcher.A02 = parcelableSecondaryData;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pendingAdmodReviewBadgeCountFetcher;
    }

    public static EventsData A02(Context context, FbUserSession fbUserSession, C34131G8i c34131G8i) {
        C18Q.A0W(context, c34131G8i, fbUserSession);
        EventsData eventsData = new EventsData();
        eventsData.A00 = context;
        eventsData.A04 = c34131G8i;
        eventsData.A03 = fbUserSession;
        eventsData.A02 = LBf.A00(eventsData, 9);
        eventsData.A05 = AbstractC93744aC.A10();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return eventsData;
    }

    public static ChannelCommunityData A03(FbUserSession fbUserSession, C34131G8i c34131G8i) {
        C24750yX.A0J(c34131G8i, fbUserSession);
        ChannelCommunityData channelCommunityData = new ChannelCommunityData();
        channelCommunityData.A04 = c34131G8i;
        channelCommunityData.A02 = fbUserSession;
        channelCommunityData.A03 = AbstractC29061Hl.A02(fbUserSession, 100309);
        channelCommunityData.A01 = LBf.A00(channelCommunityData, 10);
        channelCommunityData.A05 = AbstractC93744aC.A10();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return channelCommunityData;
    }

    public static ThreadSettingsSubtitleData A04(Context context, FbUserSession fbUserSession, C34131G8i c34131G8i) {
        int iA04 = AbstractC93754aD.A04(context, c34131G8i, 1);
        ThreadSettingsSubtitleData threadSettingsSubtitleData = new ThreadSettingsSubtitleData();
        threadSettingsSubtitleData.A00 = context;
        threadSettingsSubtitleData.A02 = c34131G8i;
        threadSettingsSubtitleData.A01 = fbUserSession;
        AbstractC272018e.A05(99977);
        C34224GDh c34224GDh = new C34224GDh(fbUserSession, context);
        threadSettingsSubtitleData.A03 = c34224GDh;
        c34224GDh.A01(new GvD(threadSettingsSubtitleData, iA04));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadSettingsSubtitleData;
    }

    public static RestrictThreadSettingsData A05(Context context, FbUserSession fbUserSession, C34131G8i c34131G8i) {
        AbstractC93764aE.A0j(1, context, c34131G8i, fbUserSession);
        RestrictThreadSettingsData restrictThreadSettingsData = new RestrictThreadSettingsData();
        restrictThreadSettingsData.A00 = context;
        restrictThreadSettingsData.A04 = c34131G8i;
        restrictThreadSettingsData.A01 = fbUserSession;
        restrictThreadSettingsData.A03 = AbstractC29061Hl.A02(fbUserSession, 100639);
        restrictThreadSettingsData.A02 = AbstractC93734aB.A0N(C1Dq.A00(AbstractC93734aB.A12(context)), new LAW(restrictThreadSettingsData, 6), AbstractC22351AkC.A00(55));
        restrictThreadSettingsData.A06 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return restrictThreadSettingsData;
    }

    public static boolean A06(LG9 lg9) {
        Object obj;
        Boolean boolBZU;
        if (lg9.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = lg9.A0I;
            c1ye.A02("messaging.aibot.core.threadsettings.aibotprofiledata.ThreadSettingsAiBotProfileDataLoader");
            try {
                try {
                    C4H2 c4h2 = lg9.A02;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        lg9.A03 = new ThreadSettingsAiBotProfileDataLoader(lg9.A00, lg9.A01, lg9.A0F, lg9.A0M);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    lg9.A0R = obj;
                } catch (Exception e) {
                    lg9.A0R = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return lg9.A0R != C1Y5.A03;
    }

    public static boolean A07(LG9 lg9) {
        Object obj;
        Boolean boolBZU;
        if (lg9.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = lg9.A0I;
            c1ye.A02("messaging.aibot.core.threadsettings.aipagecustomcommand.data.ThreadSettingsAiPageCustomCommandLoader");
            try {
                try {
                    C4H2 c4h2 = lg9.A02;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        lg9.A04 = new ThreadSettingsAiPageCustomCommandLoader(lg9.A00, lg9.A0M);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    lg9.A0S = obj;
                } catch (Exception e) {
                    lg9.A0S = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return lg9.A0S != C1Y5.A03;
    }

    public static boolean A08(LG9 lg9) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (lg9.A0T == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = lg9.A0I;
            c1ye.A02("messaging.business.ads.leadgen.messenger.threadsettingsrow.pageinfoloader.MessengerThreadSettingsPageInfoData");
            try {
                try {
                    C4H2 c4h2 = lg9.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.business.ads.leadgen.plugins.messenger.BusinessAdsLeadgenMessengerKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47568MkY.A00 != i || (bool = AbstractC47568MkY.A01) == null) ? AbstractC47568MkY.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        lg9.A05 = A00(lg9.A00, lg9.A01, lg9.A0M);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    lg9.A0T = obj;
                } catch (Exception e) {
                    lg9.A0T = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return lg9.A0T != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b A[Catch: Exception -> 0x005c, all -> 0x0062, TryCatch #1 {Exception -> 0x005c, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:19:0x003e, B:21:0x004a, B:22:0x0059, B:18:0x003b, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:34:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A09(LG9 lg9) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (lg9.A0U == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = lg9.A0I;
            String strA00 = AbstractC165597oP.A00(80);
            c1ye.A02("messaging.business.ads.orderhistory.threadorderhistory.threadsettingssecondarydata.ThreadSettingsPlacedOrdersInfoData");
            try {
                try {
                    C4H2 c4h2 = lg9.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47569MkZ.A00 != i || (bool = AbstractC47569MkZ.A01) == null) ? AbstractC47569MkZ.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = lg9.A0F;
                        C24750yX.A0G(threadKey, 0);
                        if (threadKey.A1F()) {
                            lg9.A06 = new ThreadSettingsPlacedOrdersInfoData(lg9.A00, lg9.A01, threadKey, lg9.A0M);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        lg9.A0U = obj;
                    }
                } catch (Exception e) {
                    lg9.A0U = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return lg9.A0U != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037 A[Catch: Exception -> 0x0057, all -> 0x005d, TryCatch #0 {Exception -> 0x0057, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:19:0x003a, B:21:0x0047, B:22:0x0054, B:18:0x0037, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:34:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0A(LG9 lg9) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (lg9.A0V == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = lg9.A0I;
            c1ye.A02("messaging.business.b2pcallconsent.threadsettingsdata.B2PCallConsentThreadSettingsData");
            try {
                try {
                    C4H2 c4h2 = lg9.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.business.plugins.b2pcallconsent.BusinessB2pcallconsentKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47571Mkb.A00 != i || (bool = AbstractC47571Mkb.A01) == null) ? AbstractC47571Mkb.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = lg9.A01;
                        ThreadKey threadKey = lg9.A0F;
                        C24750yX.A0G(threadKey, 1);
                        if (threadKey.A1F()) {
                            lg9.A07 = new B2PCallConsentThreadSettingsData(lg9.A00, fbUserSession, threadKey, lg9.A0M);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        lg9.A0V = obj;
                    }
                } catch (Exception e) {
                    lg9.A0V = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return lg9.A0V != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b A[Catch: Exception -> 0x0079, all -> 0x007f, TryCatch #0 {Exception -> 0x0079, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:19:0x003e, B:21:0x004b, B:23:0x005a, B:25:0x0069, B:26:0x0076, B:18:0x003b, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:38:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0B(LG9 lg9) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (lg9.A0W == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = lg9.A0I;
            String strA00 = AbstractC165597oP.A00(82);
            c1ye.A02("messaging.business.p2bdifferentiation.threadsettingsdata.P2BPrivacyDisclosureThreadSettingsData");
            try {
                try {
                    C4H2 c4h2 = lg9.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182488iM.A00 != i || (bool = AbstractC182488iM.A01) == null) ? AbstractC182488iM.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = lg9.A01;
                        ThreadKey threadKey = lg9.A0F;
                        AbstractC93754aD.A1N(fbUserSession, threadKey, 1);
                        if (threadKey.A1F() && (C18N.A1X(C1CO.A08(), 36317702289306386L) || C18N.A1X(C1CO.A08(), 36317702289437459L))) {
                            lg9.A08 = new P2BPrivacyDisclosureThreadSettingsData(lg9.A00, fbUserSession, threadKey, lg9.A0M);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        lg9.A0W = obj;
                    }
                } catch (Exception e) {
                    lg9.A0W = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return lg9.A0W != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0064 A[Catch: Exception -> 0x0069, all -> 0x006f, TryCatch #0 {Exception -> 0x0069, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:12:0x002b, B:14:0x0043, B:16:0x005b, B:18:0x0066, B:17:0x0064, B:10:0x0025), top: B:30:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0C(LG9 lg9) {
        Object obj;
        Boolean boolBZU;
        if (lg9.A0X == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = lg9.A0I;
            String strA00 = AbstractC165597oP.A00(162);
            c1ye.A02("messaging.communitymessaging.communityinfo.admodreview.badging.PendingAdmodReviewBadgeCountFetcher");
            try {
                try {
                    C4H2 c4h2 = lg9.A02;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC33572Frq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = lg9.A00;
                        FbUserSession fbUserSession = lg9.A01;
                        ParcelableSecondaryData parcelableSecondaryData = lg9.A0Q;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0H(fbUserSession, 1, parcelableSecondaryData);
                        CommunityExtraData communityExtraData = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null);
                        if (communityExtraData != null) {
                            long j = communityExtraData.A00;
                            Long.parseLong(communityExtraData.A07);
                            if (((C52712Wn) C1C7.A02(null, fbUserSession, 67855)).A00(93, j)) {
                                lg9.A09 = A01(context, fbUserSession, parcelableSecondaryData);
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            lg9.A0X = obj;
                        }
                    }
                } catch (Exception e) {
                    lg9.A0X = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return lg9.A0X != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c A[Catch: Exception -> 0x004d, all -> 0x0053, TryCatch #1 {Exception -> 0x004d, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:14:0x002f, B:16:0x003b, B:17:0x004a, B:13:0x002c, B:10:0x0025), top: B:29:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0D(LG9 lg9) {
        Object obj;
        Boolean boolBZU;
        if (lg9.A0Y == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = lg9.A0I;
            String strA00 = AbstractC165597oP.A00(162);
            c1ye.A02("messaging.communitymessaging.communityinfo.secondarydata.communitydata.CommunityData");
            try {
                try {
                    C4H2 c4h2 = lg9.A02;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC33572Frq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadKey threadKey = lg9.A0F;
                        C24750yX.A0G(threadKey, 0);
                        if (threadKey.A1K()) {
                            lg9.A0A = new CommunityData(lg9.A00, lg9.A01, threadKey, lg9.A0M);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        lg9.A0Y = obj;
                    }
                } catch (Exception e) {
                    lg9.A0Y = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return lg9.A0Y != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0057 A[Catch: Exception -> 0x006b, all -> 0x0071, TryCatch #1 {Exception -> 0x006b, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:19:0x004a, B:26:0x005a, B:27:0x0068, B:25:0x0057, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:39:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0E(LG9 lg9) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (lg9.A0Z == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = lg9.A0I;
            String strA00 = AbstractC93724aA.A00(135);
            c1ye.A02("messaging.communitymessaging.events.secondarydata.eventsdata.EventsData");
            try {
                try {
                    C4H2 c4h2 = lg9.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (C5TA.A00 != i || (bool = C5TA.A01) == null) ? C5TA.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = lg9.A0F;
                        C24750yX.A0G(threadKey, 0);
                        boolean zA0a = ThreadKey.A0a(threadKey);
                        if (!threadKey.A1L()) {
                            boolean z = threadKey.A18();
                            if (zA0a || z) {
                                lg9.A0B = A02(lg9.A00, lg9.A01, lg9.A0M);
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            lg9.A0Z = obj;
                        }
                    }
                } catch (Exception e) {
                    lg9.A0Z = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return lg9.A0Z != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b A[Catch: Exception -> 0x0059, all -> 0x005f, TryCatch #0 {Exception -> 0x0059, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:19:0x003e, B:21:0x004a, B:22:0x0056, B:18:0x003b, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:34:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0F(LG9 lg9) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (lg9.A0a == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = lg9.A0I;
            String strA00 = AbstractC165597oP.A00(85);
            c1ye.A02("messaging.communitymessaging.threadsettings.communitydata.ChannelCommunityData");
            try {
                try {
                    C4H2 c4h2 = lg9.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33575Frt.A00 != i || (bool = AbstractC33575Frt.A01) == null) ? AbstractC33575Frt.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = lg9.A0F;
                        C24750yX.A0G(threadKey, 0);
                        if (ThreadKey.A0a(threadKey)) {
                            lg9.A0C = A03(lg9.A01, lg9.A0M);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        lg9.A0a = obj;
                    }
                } catch (Exception e) {
                    lg9.A0a = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return lg9.A0a != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[Catch: Exception -> 0x0055, all -> 0x005b, TryCatch #1 {Exception -> 0x0055, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:14:0x002b, B:16:0x0037, B:18:0x003d, B:20:0x0043, B:21:0x0052, B:13:0x0028, B:10:0x0021), top: B:33:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0G(LG9 lg9) {
        Object obj;
        Boolean boolBZU;
        if (lg9.A0b == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = lg9.A0I;
            c1ye.A02("messaging.groups.core.threadsettingssecondarydata.showmemberrequestsdata.ShowMemberRequestsDataImplementation");
            try {
                try {
                    C4H2 c4h2 = lg9.A02;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadKey threadKey = lg9.A0F;
                        C24750yX.A0G(threadKey, 0);
                        if (threadKey.A1L() || threadKey.A17() || threadKey.A18()) {
                            lg9.A0D = new ShowMemberRequestsDataImplementation(lg9.A00, lg9.A01, threadKey, lg9.A0M);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        lg9.A0b = obj;
                    }
                } catch (Exception e) {
                    lg9.A0b = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return lg9.A0b != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b A[Catch: Exception -> 0x006a, all -> 0x0070, TryCatch #1 {Exception -> 0x006a, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:19:0x003e, B:21:0x004b, B:23:0x005a, B:24:0x0067, B:18:0x003b, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:36:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0H(LG9 lg9) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (lg9.A0c == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = lg9.A0I;
            String strA00 = AbstractC165597oP.A00(34);
            c1ye.A02("messaging.marketplace.threadsettings.secondarydata.ThreadSettingsMarketplaceSecondaryDataLoader");
            try {
                try {
                    C4H2 c4h2 = lg9.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47575Mkf.A00 != i || (bool = AbstractC47575Mkf.A01) == null) ? AbstractC47575Mkf.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = lg9.A0F;
                        FbUserSession fbUserSession = lg9.A01;
                        AbstractC93754aD.A1N(threadKey, fbUserSession, 1);
                        if (threadKey.A1P() && C18N.A1X(C1CO.A08(), 36319136811465708L)) {
                            lg9.A0E = new ThreadSettingsMarketplaceSecondaryDataLoader(lg9.A00, fbUserSession, threadKey, lg9.A0M);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        lg9.A0c = obj;
                    }
                } catch (Exception e) {
                    lg9.A0c = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return lg9.A0c != C1Y5.A03;
    }

    public static boolean A0I(LG9 lg9) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (lg9.A0d == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = lg9.A0I;
            c1ye.A02("messaging.mentorship.core.threadsettingssecondarydata.ThreadSettingsMentorshipInfoData");
            try {
                try {
                    C4H2 c4h2 = lg9.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.mentorship.plugins.core.MentorshipCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47577Mkh.A00 != i || (bool = AbstractC47577Mkh.A01) == null) ? AbstractC47577Mkh.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        C272118f.A01(67424);
                    }
                    lg9.A0d = C1Y5.A03;
                } catch (Exception e) {
                    lg9.A0d = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return lg9.A0d != C1Y5.A03;
    }

    public static boolean A0J(LG9 lg9) {
        Object obj;
        Boolean boolBZU;
        if (lg9.A0e == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = lg9.A0I;
            c1ye.A02("messaging.notify.mutexapp.threadsettingsdata.ThreadSettingsMuteData");
            try {
                try {
                    C4H2 c4h2 = lg9.A02;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.notify.plugins.mutexapp.NotifyMutexappKillSwitch")) == null) ? AbstractC44813L6s.A1L(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        lg9.A0G = new ThreadSettingsMuteData(lg9.A00, lg9.A01, lg9.A0F, lg9.A0M);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    lg9.A0e = obj;
                } catch (Exception e) {
                    lg9.A0e = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return lg9.A0e != C1Y5.A03;
    }

    public static boolean A0K(LG9 lg9) {
        Object obj;
        Boolean boolBZU;
        if (lg9.A0f == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = lg9.A0I;
            String strA00 = AbstractC165597oP.A00(8);
            c1ye.A02("messaging.payments.core.threadsettingssecondarydata.ThreadSettingsPaymentInfoData");
            try {
                try {
                    C4H2 c4h2 = lg9.A02;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC44813L6s.A1K(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        lg9.A0H = new ThreadSettingsPaymentInfoData(lg9.A00, lg9.A01, lg9.A0F, lg9.A0M);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    lg9.A0f = obj;
                } catch (Exception e) {
                    lg9.A0f = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return lg9.A0f != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b A[Catch: Exception -> 0x007b, all -> 0x0081, TryCatch #1 {Exception -> 0x007b, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:19:0x003e, B:21:0x0052, B:23:0x0058, B:25:0x006c, B:26:0x0078, B:18:0x003b, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:38:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0L(LG9 lg9) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (lg9.A0g == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = lg9.A0I;
            String strA00 = C18M.A00(80);
            c1ye.A02("messaging.presence.core.threadsettingssubtitledata.ThreadSettingsSubtitleData");
            try {
                try {
                    C4H2 c4h2 = lg9.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (C2PP.A00 != i || (bool = C2PP.A01) == null) ? C2PP.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = lg9.A01;
                        ThreadKey threadKey = lg9.A0F;
                        AbstractC93754aD.A1N(fbUserSession, threadKey, 1);
                        C273418w c273418wA00 = C273518x.A00(66953);
                        if (threadKey.A1L() || threadKey.A1P()) {
                            c273418wA00.get();
                            if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36315262748272230L)) {
                                lg9.A0J = A04(lg9.A00, fbUserSession, lg9.A0M);
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            lg9.A0g = obj;
                        }
                    }
                } catch (Exception e) {
                    lg9.A0g = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return lg9.A0g != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009c A[Catch: Exception -> 0x00b4, all -> 0x00ba, TryCatch #2 {Exception -> 0x00b4, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:23:0x0051, B:25:0x0078, B:27:0x007e, B:32:0x009f, B:33:0x00aa, B:31:0x009c, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030, B:21:0x0049, B:18:0x0036, B:20:0x0046, B:37:0x00b0, B:38:0x00b3), top: B:52:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0M(LG9 lg9) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (lg9.A0h == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = lg9.A0I;
            c1ye.A02("messaging.publicchats.threadsettingsdata.loaders.fubssubscribe.ThreadSettingsFubsSubscribeSecondaryDataLoader");
            try {
                try {
                    C4H2 c4h2 = lg9.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.publicchats.plugins.threadsettingsdata.loaders.PublicchatsThreadsettingsdataLoadersKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC46739MNt.A00;
                        if (i2 != i || (bool = AbstractC46739MNt.A01) == null) {
                            if (AbstractC46739MNt.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.publicchats.threadsettingsdata.loaders.PublicchatsThreadsettingsdataLoadersKillSwitch");
                                try {
                                    try {
                                        AbstractC46739MNt.A01 = true;
                                        AbstractC46739MNt.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC46739MNt.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Context context = lg9.A00;
                        FbUserSession fbUserSession = lg9.A01;
                        ThreadKey threadKey = lg9.A0F;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0H(fbUserSession, 1, threadKey);
                        if (C18N.A1X(((MP3) AbstractC93734aB.A0L(fbUserSession, 68620).get()).A00, 72343849313380581L) && threadKey.A1J()) {
                            int iA08 = C18N.A08(C1CO.A03(), 72625324290017040L);
                            boolean zA03 = C0Nt.A03(context, "com.facebook.wakizashi", iA08);
                            boolean zA032 = C0Nt.A03(context, "com.facebook.katana", iA08);
                            if (zA03 || zA032) {
                                lg9.A0K = new ThreadSettingsFubsSubscribeSecondaryDataLoader(context, fbUserSession, threadKey, lg9.A0M);
                                obj = C1Y5.A02;
                            }
                            lg9.A0h = obj;
                        } else {
                            obj = C1Y5.A03;
                            lg9.A0h = obj;
                        }
                    }
                } catch (Exception e2) {
                    lg9.A0h = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return lg9.A0h != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037 A[Catch: Exception -> 0x0066, all -> 0x006c, TryCatch #0 {Exception -> 0x0066, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:19:0x003a, B:21:0x0047, B:23:0x0056, B:24:0x0063, B:18:0x0037, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:36:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0N(LG9 lg9) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (lg9.A0i == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = lg9.A0I;
            c1ye.A02("messaging.rtc.marketplace.calling.threadsettingsdata.MarketplaceCallingThreadSettingData");
            try {
                try {
                    C4H2 c4h2 = lg9.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.rtc.marketplace.plugins.calling.RtcMarketplaceCallingKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47583Mkn.A00 != i || (bool = AbstractC47583Mkn.A01) == null) ? AbstractC47583Mkn.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = lg9.A0F;
                        FbUserSession fbUserSession = lg9.A01;
                        AbstractC93754aD.A1N(threadKey, fbUserSession, 1);
                        if (threadKey.A1P() && C18N.A1X(C1CO.A05(fbUserSession), 72343518600767484L)) {
                            lg9.A0L = new MarketplaceCallingThreadSettingData(lg9.A00, fbUserSession, threadKey, lg9.A0M);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        lg9.A0i = obj;
                    }
                } catch (Exception e) {
                    lg9.A0i = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return lg9.A0i != C1Y5.A03;
    }

    public static boolean A0O(LG9 lg9) {
        Object obj;
        Boolean boolBZU;
        if (lg9.A0j == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = lg9.A0I;
            String strA00 = AbstractC165597oP.A00(7);
            c1ye.A02("messaging.wellbeing.selfremediation.restrict.threadsettingsdata.RestrictThreadSettingsData");
            try {
                try {
                    C4H2 c4h2 = lg9.A02;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC44813L6s.A1J(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        lg9.A0N = A05(lg9.A00, lg9.A01, lg9.A0M);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    lg9.A0j = obj;
                } catch (Exception e) {
                    lg9.A0j = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return lg9.A0j != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052 A[Catch: Exception -> 0x0090, all -> 0x0096, TryCatch #0 {Exception -> 0x0090, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:25:0x0055, B:27:0x0069, B:29:0x007b, B:30:0x0086, B:24:0x0052, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030, B:21:0x0049, B:18:0x0036, B:20:0x0046, B:34:0x008c, B:35:0x008f), top: B:47:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0P(LG9 lg9) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (lg9.A0k == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = lg9.A0I;
            c1ye.A02("messenger.neue.settings.avatar.threadsettings.secondarydata.ThreadSettingsAvatarVersionKeyDataLoader");
            try {
                try {
                    C4H2 c4h2 = lg9.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messenger.neue.settings.avatar.NeueSettingsAvatarKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = MO1.A00;
                        if (i2 != i || (bool = MO1.A01) == null) {
                            if (MO1.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messenger.neue.settings.avatar.NeueSettingsAvatarKillSwitch");
                                try {
                                    try {
                                        MO1.A01 = true;
                                        MO1.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = MO1.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = lg9.A01;
                        ThreadKey threadKey = lg9.A0F;
                        AbstractC93754aD.A1N(fbUserSession, threadKey, 1);
                        C271918d c271918dA00 = C271918d.A00(68671);
                        if (threadKey.A1F()) {
                            c271918dA00.get();
                            if (C18N.A1X(C1CO.A08(), 36324471157970532L)) {
                                lg9.A0O = new ThreadSettingsAvatarVersionKeyDataLoader(fbUserSession, lg9.A0M);
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            lg9.A0k = obj;
                        }
                    }
                } catch (Exception e2) {
                    lg9.A0k = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return lg9.A0k != C1Y5.A03;
    }

    public static boolean A0Q(LG9 lg9) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (lg9.A0l == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = lg9.A0I;
            c1ye.A02("messenger.neue.settings.namojieditflow.thread.settings.ThreadSettingsNamojiDataLoader");
            try {
                try {
                    C4H2 c4h2 = lg9.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messenger.neue.settings.namojieditflow.plugins.thread.NamojiThreadKillswitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = MO2.A00;
                        if (i2 != i || (bool = MO2.A01) == null) {
                            if (MO2.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messenger.neue.settings.namojieditflow.thread.NamojiThreadKillswitch");
                                try {
                                    try {
                                        C272118f.A01(68890);
                                        MO2.A01 = C18P.A0b(C1CO.A05(C1BN.A02()), 72341525736070135L);
                                        MO2.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = MO2.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        lg9.A0P = new ThreadSettingsNamojiDataLoader(lg9.A00, lg9.A01, lg9.A0F, lg9.A0M);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    lg9.A0l = obj;
                } catch (Exception e2) {
                    lg9.A0l = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return lg9.A0l != C1Y5.A03;
    }

    public static boolean A0R(LG9 lg9) {
        boolean zBooleanValue;
        Boolean bool;
        Boolean boolBZU;
        if (lg9.A0m == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = lg9.A0I;
            c1ye.A02("presence.core.threadsettingsdata.ThreadSettingsPresenceData");
            try {
                try {
                    C4H2 c4h2 = lg9.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.presence.plugins.core.CoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = MO3.A00;
                        if (i2 != i || (bool = MO3.A01) == null) {
                            if (MO3.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("presence.core.CoreKillSwitch");
                                try {
                                    try {
                                        MO3.A01 = true;
                                        MO3.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = MO3.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        C24750yX.A0G(lg9.A01, 1);
                        AbstractC272018e.A05(148099);
                    }
                    lg9.A0m = C1Y5.A03;
                } catch (Exception e2) {
                    lg9.A0m = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return lg9.A0m != C1Y5.A03;
    }
}
