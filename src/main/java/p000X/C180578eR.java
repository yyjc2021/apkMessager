package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.avatar.plugins.dataload.thread.AvatarInThreadDataLoad;
import com.facebook.messaging.avatar.socialstickers.plugins.disclaimer.secondarydata.SocialStickersDataLoad;
import com.facebook.messaging.business.agent.plugins.biim.secondarydata.AiAgentActiveSecondaryDataLoader;
import com.facebook.messaging.business.bizrtc.plugins.entrypoint.dataload.PageRtcEntrypointDataLoad;
import com.facebook.messaging.business.bmcconversionfoundations.buyerviewcatalog.plugins.entrypoint.dataload.BuyerViewCatalogEntrypointDataLoad;
import com.facebook.messaging.business.plugins.icebreaker.reengagement.dataload.IceBreakerReEngagementDataLoad;
import com.facebook.messaging.business.plugins.marketingmessaging.ctmoptin.secondarydata.MMCTMComposerDefaultOptInSecondaryDataLoader;
import com.facebook.messaging.business.plugins.p2bdifferentiation.secondarydata.P2BDifferentiationDataLoad;
import com.facebook.messaging.communitymessaging.plugins.inthreadtranslation.secondarydataload.MessagingInThreadTranslationsToggleSecondaryDataLoad;
import com.facebook.messaging.communitymessaging.plugins.participation.secondarydata.ParticipationSecondaryDataImplementation;
import com.facebook.messaging.communitymessaging.plugins.threadview.pinnedmessagescountsecondarydata.PinnedMessagesCountSecondaryDataImplementation;
import com.facebook.messaging.communitymessaging.plugins.threadview.titlebarviewstatesecondarydata.TitleBarViewStateSecondaryDataImplementation;
import com.facebook.messaging.contextbanner.plugins.core.threadviewdata.ContextBannerThreadData;
import com.facebook.messaging.events.plugins.threadview.eventssecondarydata.EventsSecondaryData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.msys.plugins.storiesthreadviewdata.StoriesThreadViewData;
import com.facebook.messaging.msys.contacts.plugins.user.threadviewotheruser.ThreadViewOtherUserLoaderImplementation;
import com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.dataload.BiimThreadActionSystemDataLoader;
import com.facebook.messaging.presence.plugins.core.communitythreadsubtitledata.CommunityPresenceThreadSubtitleData;
import com.facebook.messaging.presence.plugins.core.groupthreadsubtitledata.GroupThreadSubtitleData;
import com.facebook.messaging.presence.plugins.core.threadpresence.loader.ThreadPresenceDataLoad;
import com.facebook.messaging.presence.plugins.core.threadsubtitledata.ThreadSubtitleData;
import com.facebook.messaging.privacyframework.cmcd.messenger.plugins.cmcddbsource.cmcddbsource.CMCDDBSourceImplementation;
import com.facebook.messaging.publicchats.plugins.seencount.secondarydataloader.BroadcastChannelSeenCountDataLoader;
import com.facebook.messaging.publicchats.plugins.threadview.threadentrypointdata.secondarydata.ThreadEntrypointSecondaryDataImplementation;
import com.facebook.messaging.quickpromotion.chatentity.plugins.quickreplies.dataload.ChatEntityQuickRepliesDataLoad;
import com.facebook.messaging.quickpromotion.chatentity.plugins.usercontrol.usercontroldataload.UserControlDataLoad;
import com.facebook.messaging.reactions.plugins.reactions.messagenux.dataload.MessageNuxDataLoad;
import com.facebook.messaging.threadview.message.detail.plugins.core.secondarydataload.MessageDetailThreadViewDataManager;
import com.facebook.messaging.threadview.message.edithistory.plugins.core.secondarydataload.MessageEditHistoryThreadViewDataManager;
import com.facebook.messaging.threadview.plugins.banner.data.ThreadViewBannerDataManager;
import com.facebook.messaging.threadview.surfaceoptions.model.ThreadViewSurfaceOptions;
import com.facebook.messaging.translation.plugins.dataloader.MessengerTranslationToggleSecondaryToggleDataLoader;
import com.facebook.messaging.wellbeing.safetyecosystem.communitymessaging.plugins.postsendfriction.dataload.UnhiddenMessagesItemSecondaryDataLoad;
import com.facebook.messaging.wellbeing.selfremediation.plugins.groupprotections.nuxsecondarydataloadinterface.GroupProtectionsNuxSecondaryDataLoad;
import com.facebook.messaging.wellbeing.selfremediation.plugins.groupprotections.secondarydataloadinterface.UnhiddenMessagesSecondaryDataLoad;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.presence.note.plugins.thread.threadsubtitledata.NotesThreadSubtitleData;
import com.facebook.systrace.Systrace;
import com.facebook.zero.messenger.plugins.messenger.threadviewprefsdata.ThreadViewPrefsData;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.8eR */
/* loaded from: classes5.dex */
public final class C180578eR {
    public AvatarInThreadDataLoad A00;
    public SocialStickersDataLoad A01;
    public AiAgentActiveSecondaryDataLoader A02;
    public PageRtcEntrypointDataLoad A03;
    public BuyerViewCatalogEntrypointDataLoad A04;
    public IceBreakerReEngagementDataLoad A05;
    public MMCTMComposerDefaultOptInSecondaryDataLoader A06;
    public P2BDifferentiationDataLoad A07;
    public MessagingInThreadTranslationsToggleSecondaryDataLoad A08;
    public ParticipationSecondaryDataImplementation A09;
    public PinnedMessagesCountSecondaryDataImplementation A0A;
    public TitleBarViewStateSecondaryDataImplementation A0B;
    public ContextBannerThreadData A0C;
    public EventsSecondaryData A0D;
    public StoriesThreadViewData A0E;
    public ThreadViewOtherUserLoaderImplementation A0F;
    public BiimThreadActionSystemDataLoader A0G;
    public CommunityPresenceThreadSubtitleData A0H;
    public GroupThreadSubtitleData A0I;
    public ThreadPresenceDataLoad A0J;
    public ThreadSubtitleData A0K;
    public CMCDDBSourceImplementation A0L;
    public BroadcastChannelSeenCountDataLoader A0M;
    public ThreadEntrypointSecondaryDataImplementation A0N;
    public ChatEntityQuickRepliesDataLoad A0O;
    public UserControlDataLoad A0P;
    public MessageNuxDataLoad A0Q;
    public MessageDetailThreadViewDataManager A0R;
    public MessageEditHistoryThreadViewDataManager A0S;
    public ThreadViewBannerDataManager A0T;
    public MessengerTranslationToggleSecondaryToggleDataLoader A0U;
    public UnhiddenMessagesItemSecondaryDataLoad A0V;
    public GroupProtectionsNuxSecondaryDataLoad A0W;
    public UnhiddenMessagesSecondaryDataLoad A0X;
    public NotesThreadSubtitleData A0Y;
    public ThreadViewPrefsData A0Z;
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
    public Object A0n;
    public Object A0o;
    public Object A0p;
    public Object A0q;
    public Object A0r;
    public Object A0s;
    public Object A0t;
    public Object A0u;
    public Object A0v;
    public Object A0w;
    public Object A0x;
    public Object A0y;
    public Object A0z;
    public Object A10;
    public Object A11;
    public Object A12;
    public Object A13;
    public Object A14;
    public Object A15;
    public Object A16;
    public Object A17;
    public Object A18;
    public Object A19;
    public final FbUserSession A1A;
    public final ThreadKey A1B;
    public final C180548eO A1D;
    public final Context A1E;
    public final AbstractC90674Kz A1G;
    public final InterfaceC165037nE A1H;
    public final ThreadViewSurfaceOptions A1I;
    public final String A1J;
    public final C4H2 A1F = C1Y9.A02;
    public final C1YE A1C = C1YE.A01;

    public C180578eR(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey, C180548eO c180548eO, InterfaceC165037nE interfaceC165037nE, ThreadViewSurfaceOptions threadViewSurfaceOptions, String str) {
        this.A1E = context;
        this.A1A = fbUserSession;
        this.A1B = threadKey;
        this.A1D = c180548eO;
        this.A1H = interfaceC165037nE;
        this.A1G = abstractC90674Kz;
        this.A1J = str;
        this.A1I = threadViewSurfaceOptions;
    }

    public static SocialStickersDataLoad A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0J(fbUserSession, context);
        SocialStickersDataLoad socialStickersDataLoad = new SocialStickersDataLoad();
        socialStickersDataLoad.A04 = threadKey;
        socialStickersDataLoad.A01 = fbUserSession;
        socialStickersDataLoad.A00 = context;
        socialStickersDataLoad.A02 = AbstractC29061Hl.A02(fbUserSession, 67785);
        socialStickersDataLoad.A03 = AbstractC29061Hl.A02(fbUserSession, 66663);
        socialStickersDataLoad.A05 = AbstractC93744aC.A10();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return socialStickersDataLoad;
    }

    public static AiAgentActiveSecondaryDataLoader A01(Context context, FbUserSession fbUserSession, C180548eO c180548eO) {
        C18P.A1J(context, c180548eO);
        AiAgentActiveSecondaryDataLoader aiAgentActiveSecondaryDataLoader = new AiAgentActiveSecondaryDataLoader();
        aiAgentActiveSecondaryDataLoader.A00 = context;
        aiAgentActiveSecondaryDataLoader.A03 = c180548eO;
        aiAgentActiveSecondaryDataLoader.A01 = AbstractC29061Hl.A02(fbUserSession, 66845);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return aiAgentActiveSecondaryDataLoader;
    }

    public static ParticipationSecondaryDataImplementation A02(Context context, FbUserSession fbUserSession, C180548eO c180548eO) {
        C18Q.A0W(context, fbUserSession, c180548eO);
        ParticipationSecondaryDataImplementation participationSecondaryDataImplementation = new ParticipationSecondaryDataImplementation();
        participationSecondaryDataImplementation.A00 = context;
        participationSecondaryDataImplementation.A03 = fbUserSession;
        participationSecondaryDataImplementation.A04 = c180548eO;
        participationSecondaryDataImplementation.A06 = AnonymousClass016.A00(C0RG.A01, new C22592AoB(participationSecondaryDataImplementation, 42));
        participationSecondaryDataImplementation.A05 = AbstractC93744aC.A10();
        participationSecondaryDataImplementation.A02 = new C188438uU(participationSecondaryDataImplementation, 2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return participationSecondaryDataImplementation;
    }

    public static TitleBarViewStateSecondaryDataImplementation A03(Context context, AbstractC90674Kz abstractC90674Kz, C180548eO c180548eO) {
        C18P.A1I(context, c180548eO);
        C24750yX.A0G(abstractC90674Kz, 3);
        TitleBarViewStateSecondaryDataImplementation titleBarViewStateSecondaryDataImplementation = new TitleBarViewStateSecondaryDataImplementation();
        titleBarViewStateSecondaryDataImplementation.A00 = context;
        titleBarViewStateSecondaryDataImplementation.A04 = c180548eO;
        titleBarViewStateSecondaryDataImplementation.A02 = abstractC90674Kz;
        titleBarViewStateSecondaryDataImplementation.A01 = new C188438uU(titleBarViewStateSecondaryDataImplementation, 3);
        titleBarViewStateSecondaryDataImplementation.A03 = (C9wG) abstractC90674Kz.A00(67741);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return titleBarViewStateSecondaryDataImplementation;
    }

    public static GroupThreadSubtitleData A04(Context context, FbUserSession fbUserSession, C180548eO c180548eO) {
        C18P.A1I(context, c180548eO);
        GroupThreadSubtitleData groupThreadSubtitleData = new GroupThreadSubtitleData();
        groupThreadSubtitleData.A00 = context;
        groupThreadSubtitleData.A02 = c180548eO;
        groupThreadSubtitleData.A01 = fbUserSession;
        AbstractC272018e.A05(99977);
        C34224GDh c34224GDh = new C34224GDh(fbUserSession, context);
        groupThreadSubtitleData.A03 = c34224GDh;
        c34224GDh.A01(new AEL(groupThreadSubtitleData, 0));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return groupThreadSubtitleData;
    }

    public static CMCDDBSourceImplementation A05(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18Q.A0W(context, fbUserSession, threadKey);
        CMCDDBSourceImplementation cMCDDBSourceImplementation = new CMCDDBSourceImplementation();
        cMCDDBSourceImplementation.A00 = context;
        cMCDDBSourceImplementation.A01 = fbUserSession;
        cMCDDBSourceImplementation.A03 = threadKey;
        cMCDDBSourceImplementation.A02 = C273518x.A00(69229);
        cMCDDBSourceImplementation.A04 = new C187388rh(cMCDDBSourceImplementation, 6);
        cMCDDBSourceImplementation.A05 = C49656Nsq.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cMCDDBSourceImplementation;
    }

    public static UserControlDataLoad A06(Context context, FbUserSession fbUserSession, C180548eO c180548eO) {
        C18Q.A0W(context, fbUserSession, c180548eO);
        UserControlDataLoad userControlDataLoad = new UserControlDataLoad();
        userControlDataLoad.A00 = context;
        userControlDataLoad.A01 = fbUserSession;
        userControlDataLoad.A05 = c180548eO;
        userControlDataLoad.A04 = AbstractC29061Hl.A02(fbUserSession, 66145);
        userControlDataLoad.A02 = AbstractC29061Hl.A02(fbUserSession, 65707);
        userControlDataLoad.A03 = AbstractC29061Hl.A02(fbUserSession, 66539);
        userControlDataLoad.A06 = new C187388rh(userControlDataLoad, 7);
        userControlDataLoad.A07 = new C187358rd(userControlDataLoad, 15);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return userControlDataLoad;
    }

    public static boolean A07(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A0a == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.avatar.dataload.thread.AvatarInThreadDataLoad");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.avatar.plugins.dataload.AvatarDataloadKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC183618kX.A00 != i || (bool = AbstractC183618kX.A01) == null) ? AbstractC183618kX.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c180578eR.A00 = new AvatarInThreadDataLoad(c180578eR.A1E, c180578eR.A1A, c180578eR.A1B, c180578eR.A1D);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c180578eR.A0a = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c180578eR.A0a = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0a != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0051 A[Catch: Exception -> 0x0076, all -> 0x007c, TryCatch #2 {Exception -> 0x0076, blocks: (B:55:0x0013, B:57:0x001b, B:73:0x0054, B:75:0x0060, B:76:0x006c, B:72:0x0051, B:58:0x0020, B:60:0x0026, B:62:0x002a, B:63:0x002f, B:69:0x0048, B:66:0x0035, B:68:0x0045, B:80:0x0072, B:81:0x0075), top: B:97:0x0013, outer: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A08(C180578eR c180578eR) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c180578eR.A0b == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.avatar.socialstickers.disclaimer.secondarydata.SocialStickersDataLoad");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.avatar.socialstickers.plugins.disclaimer.AvatarSocialstickersDisclaimerKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC198969ai.A00;
                        if (i2 != i || (bool = AbstractC198969ai.A01) == null) {
                            if (AbstractC198969ai.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.avatar.socialstickers.disclaimer.AvatarSocialstickersDisclaimerKillSwitch");
                                try {
                                    try {
                                        AbstractC198969ai.A01 = true;
                                        AbstractC198969ai.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC198969ai.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        ThreadKey threadKey = c180578eR.A1B;
                        C24750yX.A0G(threadKey, 0);
                        if (ThreadKey.A0q(threadKey)) {
                            c180578eR.A01 = A00(c180578eR.A1E, c180578eR.A1A, threadKey);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c180578eR.A0b = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e2) {
                    c180578eR.A0b = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0b != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x005f A[Catch: Exception -> 0x0064, all -> 0x006a, TryCatch #1 {Exception -> 0x0064, blocks: (B:41:0x0013, B:43:0x001b, B:51:0x0035, B:53:0x0052, B:55:0x0061, B:54:0x005f, B:44:0x0020, B:46:0x0026, B:48:0x002a, B:49:0x002f), top: B:69:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A09(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A0c == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.business.agent.biim.secondarydata.AiAgentActiveSecondaryDataLoader");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.business.agent.plugins.biim.BusinessAgentBiimKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182158he.A00 != i || (bool = AbstractC182158he.A01) == null) ? AbstractC182158he.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c180578eR.A1A;
                        C24750yX.A0G(fbUserSession, 0);
                        C272118f.A01(67830);
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322207709809327L)) {
                            c180578eR.A02 = A01(c180578eR.A1E, fbUserSession, c180578eR.A1D);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c180578eR.A0c = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c180578eR.A0c = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0c != C1Y5.A03;
    }

    public static boolean A0A(C180578eR c180578eR) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c180578eR.A0d == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.business.bizrtc.entrypoint.dataload.PageRtcEntrypointDataLoad");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.business.bizrtc.plugins.entrypoint.PageRtcEntrypointKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC198999al.A00;
                        if (i2 != i || (bool = AbstractC198999al.A01) == null) {
                            if (AbstractC198999al.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.business.bizrtc.entrypoint.PageRtcEntrypointKillSwitch");
                                try {
                                    try {
                                        AbstractC272018e.A05(67833);
                                        AbstractC198999al.A01 = Boolean.valueOf(C120015lE.A02());
                                        AbstractC198999al.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC198999al.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c180578eR.A03 = new PageRtcEntrypointDataLoad(c180578eR.A1A, c180578eR.A1E);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c180578eR.A0d = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c180578eR.A0d = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0d != C1Y5.A03;
    }

    public static boolean A0B(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A0e == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.business.bmcconversionfoundations.buyerviewcatalog.entrypoint.dataload.BuyerViewCatalogEntrypointDataLoad");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.business.bmcconversionfoundations.buyerviewcatalog.plugins.entrypoint.BuyerViewCatalogEntrypointKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC181928hH.A00 != i || (bool = AbstractC181928hH.A01) == null) ? AbstractC181928hH.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c180578eR.A04 = new BuyerViewCatalogEntrypointDataLoad(c180578eR.A1E, c180578eR.A1A, c180578eR.A1B, c180578eR.A1D);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c180578eR.A0e = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c180578eR.A0e = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0e != C1Y5.A03;
    }

    public static boolean A0C(C180578eR c180578eR) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c180578eR.A0f == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.business.icebreaker.reengagement.dataload.IceBreakerReEngagementDataLoad");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.business.plugins.icebreaker.reengagement.IceBreakerReEngagementKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC199049aq.A00;
                        if (i2 != i || (bool = AbstractC199049aq.A01) == null) {
                            if (AbstractC199049aq.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.business.icebreaker.reengagement.IceBreakerReEngagementKillSwitch");
                                try {
                                    try {
                                        Context contextA00 = FbInjector.A00();
                                        C24750yX.A0C(contextA00);
                                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                                        FbUserSession fbUserSession = C19p.A07;
                                        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                                        AbstractC272018e.A05(67879);
                                        C24750yX.A0G(fbUserSessionA06, 0);
                                        AbstractC199049aq.A01 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36314030092394547L));
                                        AbstractC199049aq.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC199049aq.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c180578eR.A05 = new IceBreakerReEngagementDataLoad(c180578eR.A1E, c180578eR.A1A, c180578eR.A1B, c180578eR.A1D);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c180578eR.A0f = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c180578eR.A0f = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0f != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x005e A[Catch: Exception -> 0x0063, all -> 0x0069, TryCatch #1 {Exception -> 0x0063, blocks: (B:41:0x0013, B:43:0x001b, B:51:0x0035, B:53:0x004c, B:55:0x0060, B:54:0x005e, B:44:0x0020, B:46:0x0026, B:48:0x002a, B:49:0x002f), top: B:69:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0D(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A0g == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.business.marketingmessaging.ctmoptin.secondarydata.MMCTMComposerDefaultOptInSecondaryDataLoader");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.business.plugins.marketingmessaging.BusinessMarketingmessagingKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC1282562d.A00 != i || (bool = AbstractC1282562d.A01) == null) ? AbstractC1282562d.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c180578eR.A1A;
                        C24750yX.A0G(fbUserSession, 0);
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325643683846826L)) {
                            c180578eR.A06 = new MMCTMComposerDefaultOptInSecondaryDataLoader(c180578eR.A1E, fbUserSession, c180578eR.A1G, c180578eR.A1B, c180578eR.A1D);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c180578eR.A0g = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c180578eR.A0g = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0g != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0051 A[Catch: Exception -> 0x0056, all -> 0x005c, TryCatch #0 {Exception -> 0x0056, blocks: (B:42:0x0013, B:44:0x001b, B:52:0x0035, B:54:0x0041, B:56:0x0053, B:55:0x0051, B:45:0x0020, B:47:0x0026, B:49:0x002a, B:50:0x002f), top: B:70:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0E(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A0h == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.business.p2bdifferentiation.secondarydata.P2BDifferentiationDataLoad");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.business.plugins.p2bdifferentiation.BusinessP2bdifferentiationKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182488iM.A00 != i || (bool = AbstractC182488iM.A01) == null) ? AbstractC182488iM.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = c180578eR.A1B;
                        C24750yX.A0G(threadKey, 0);
                        if (threadKey.A1F()) {
                            c180578eR.A07 = new P2BDifferentiationDataLoad(c180578eR.A1E, c180578eR.A1A, threadKey, c180578eR.A1D);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c180578eR.A0h = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c180578eR.A0h = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0h != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0062 A[Catch: Exception -> 0x0067, all -> 0x006d, TryCatch #0 {Exception -> 0x0067, blocks: (B:42:0x0013, B:44:0x001b, B:52:0x0035, B:54:0x0052, B:56:0x0064, B:55:0x0062, B:45:0x0020, B:47:0x0026, B:49:0x002a, B:50:0x002f), top: B:70:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0F(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A0i == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.communitymessaging.inthreadtranslation.secondarydataload.MessagingInThreadTranslationsToggleSecondaryDataLoad");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.communitymessaging.plugins.inthreadtranslation.CommunitymessagingInthreadtranslationKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC183688ke.A00 != i || (bool = AbstractC183688ke.A01) == null) ? AbstractC183688ke.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c180578eR.A1A;
                        C24750yX.A0G(fbUserSession, 0);
                        C272118f.A01(147707);
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321761033210011L)) {
                            c180578eR.A08 = new MessagingInThreadTranslationsToggleSecondaryDataLoad(c180578eR.A1E, fbUserSession, c180578eR.A1B, c180578eR.A1D);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c180578eR.A0i = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c180578eR.A0i = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0i != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0036 A[Catch: Exception -> 0x0056, all -> 0x005c, TryCatch #0 {Exception -> 0x0056, blocks: (B:43:0x0013, B:45:0x001b, B:55:0x0039, B:57:0x0045, B:58:0x0053, B:54:0x0036, B:46:0x0020, B:48:0x0026, B:50:0x002a, B:51:0x002f), top: B:72:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0G(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A0j == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.communitymessaging.participation.secondarydata.ParticipationSecondaryDataImplementation");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.communitymessaging.plugins.participation.CommunitymessagingParticipationKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC141446ja.A00 != i || (bool = AbstractC141446ja.A01) == null) ? AbstractC141446ja.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = c180578eR.A1B;
                        C24750yX.A0G(threadKey, 0);
                        if (threadKey.A17()) {
                            c180578eR.A09 = A02(c180578eR.A1E, c180578eR.A1A, c180578eR.A1D);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c180578eR.A0j = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c180578eR.A0j = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0j != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0036 A[Catch: Exception -> 0x0057, all -> 0x005d, TryCatch #0 {Exception -> 0x0057, blocks: (B:43:0x0013, B:45:0x001b, B:55:0x0039, B:57:0x0045, B:58:0x0054, B:54:0x0036, B:46:0x0020, B:48:0x0026, B:50:0x002a, B:51:0x002f), top: B:72:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0H(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A0k == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.communitymessaging.threadview.pinnedmessagescountsecondarydata.PinnedMessagesCountSecondaryDataImplementation");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.communitymessaging.plugins.threadview.CommunitymessagingThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC141336jP.A00 != i || (bool = AbstractC141336jP.A01) == null) ? AbstractC141336jP.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = c180578eR.A1B;
                        C24750yX.A0G(threadKey, 0);
                        if (threadKey.A17()) {
                            c180578eR.A0A = new PinnedMessagesCountSecondaryDataImplementation(c180578eR.A1E, c180578eR.A1A, threadKey, c180578eR.A1D);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c180578eR.A0k = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c180578eR.A0k = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0k != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0036 A[Catch: Exception -> 0x0056, all -> 0x005c, TryCatch #0 {Exception -> 0x0056, blocks: (B:43:0x0013, B:45:0x001b, B:55:0x0039, B:57:0x0045, B:58:0x0053, B:54:0x0036, B:46:0x0020, B:48:0x0026, B:50:0x002a, B:51:0x002f), top: B:72:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0I(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A0l == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.communitymessaging.threadview.titlebarviewstatesecondarydata.TitleBarViewStateSecondaryDataImplementation");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.communitymessaging.plugins.threadview.CommunitymessagingThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC141336jP.A00 != i || (bool = AbstractC141336jP.A01) == null) ? AbstractC141336jP.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = c180578eR.A1B;
                        C24750yX.A0G(threadKey, 0);
                        if (threadKey.A17()) {
                            c180578eR.A0B = A03(c180578eR.A1E, c180578eR.A1G, c180578eR.A1D);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c180578eR.A0l = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c180578eR.A0l = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0l != C1Y5.A03;
    }

    public static boolean A0J(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A0m == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.contextbanner.core.threadviewdata.ContextBannerThreadData");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.contextbanner.plugins.core.ContextbannerCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC181318g6.A00 != i || (bool = AbstractC181318g6.A01) == null) ? AbstractC181318g6.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c180578eR.A0C = new ContextBannerThreadData(c180578eR.A1E, c180578eR.A1A, c180578eR.A1B, c180578eR.A1D);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c180578eR.A0m = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c180578eR.A0m = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0m != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0036 A[Catch: Exception -> 0x005d, all -> 0x0063, TryCatch #1 {Exception -> 0x005d, blocks: (B:44:0x0013, B:46:0x001b, B:56:0x0039, B:58:0x0045, B:60:0x004b, B:61:0x005a, B:55:0x0036, B:47:0x0020, B:49:0x0026, B:51:0x002a, B:52:0x002f), top: B:75:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0K(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A0n == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.events.threadview.eventssecondarydata.EventsSecondaryData");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.events.plugins.threadview.EventsThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC179788ch.A00 != i || (bool = AbstractC179788ch.A01) == null) ? AbstractC179788ch.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = c180578eR.A1B;
                        C24750yX.A0G(threadKey, 0);
                        if (ThreadKey.A0m(threadKey) || ThreadKey.A0b(threadKey)) {
                            c180578eR.A0D = new EventsSecondaryData(c180578eR.A1E, c180578eR.A1A, threadKey, c180578eR.A1D);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c180578eR.A0n = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c180578eR.A0n = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0n != C1Y5.A03;
    }

    public static boolean A0L(C180578eR c180578eR) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c180578eR.A0o == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.montage.msys.storiesthreadviewdata.StoriesThreadViewData");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.montage.msys.plugins.MontageMsysKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC199139az.A00;
                        if (i2 != i || (bool = AbstractC199139az.A01) == null) {
                            if (AbstractC199139az.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.montage.msys.MontageMsysKillSwitch");
                                try {
                                    try {
                                        AbstractC199139az.A01 = true;
                                        AbstractC199139az.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC199139az.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c180578eR.A0E = new StoriesThreadViewData(c180578eR.A1E, c180578eR.A1A, c180578eR.A1D);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c180578eR.A0o = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c180578eR.A0o = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0o != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0051 A[Catch: Exception -> 0x0079, all -> 0x007f, TryCatch #1 {Exception -> 0x0079, blocks: (B:55:0x0013, B:57:0x001b, B:73:0x0054, B:75:0x0060, B:76:0x006f, B:72:0x0051, B:58:0x0020, B:60:0x0026, B:62:0x002a, B:63:0x002f, B:69:0x0048, B:66:0x0035, B:68:0x0045, B:80:0x0075, B:81:0x0078), top: B:96:0x0013, outer: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0M(C180578eR c180578eR) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c180578eR.A0p == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.msys.contacts.user.threadviewotheruser.ThreadViewOtherUserLoaderImplementation");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.msys.contacts.plugins.user.MsysContactsUserKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC199149b0.A00;
                        if (i2 != i || (bool = AbstractC199149b0.A01) == null) {
                            if (AbstractC199149b0.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.msys.contacts.user.MsysContactsUserKillSwitch");
                                try {
                                    try {
                                        AbstractC199149b0.A01 = true;
                                        AbstractC199149b0.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC199149b0.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        ThreadKey threadKey = c180578eR.A1B;
                        C24750yX.A0G(threadKey, 0);
                        if (ThreadKey.A0q(threadKey)) {
                            c180578eR.A0F = new ThreadViewOtherUserLoaderImplementation(c180578eR.A1E, c180578eR.A1A, threadKey, c180578eR.A1D);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c180578eR.A0p = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e2) {
                    c180578eR.A0p = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0p != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0036 A[Catch: Exception -> 0x0063, all -> 0x0069, TryCatch #1 {Exception -> 0x0063, blocks: (B:42:0x0013, B:44:0x001b, B:54:0x0039, B:56:0x0055, B:57:0x0060, B:53:0x0036, B:45:0x0020, B:47:0x0026, B:49:0x002a, B:50:0x002f), top: B:71:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0N(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A0q == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.nativepagereply.biimthreadactionsystem.dataload.BiimThreadActionSystemDataLoader");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.ThreadActionSystemKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AnonymousClass283.A00 != i || (bool = AnonymousClass283.A01) == null) ? AnonymousClass283.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = c180578eR.A1B;
                        Context context = c180578eR.A1E;
                        FbUserSession fbUserSession = c180578eR.A1A;
                        C24750yX.A0G(threadKey, 0);
                        C24750yX.A0H(context, 1, fbUserSession);
                        if (((C41H) AbstractC272018e.A05(68085)).A01(fbUserSession, threadKey)) {
                            c180578eR.A0G = new BiimThreadActionSystemDataLoader(context, fbUserSession, threadKey, c180578eR.A1D);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c180578eR.A0q = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c180578eR.A0q = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0q != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0036 A[Catch: Exception -> 0x006f, all -> 0x0075, TryCatch #0 {Exception -> 0x006f, blocks: (B:45:0x0013, B:47:0x001b, B:57:0x0039, B:59:0x004c, B:61:0x0061, B:62:0x006c, B:56:0x0036, B:48:0x0020, B:50:0x0026, B:52:0x002a, B:53:0x002f), top: B:76:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0O(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A0r == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.presence.core.communitythreadsubtitledata.CommunityPresenceThreadSubtitleData");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.presence.plugins.core.PresenceCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C2PP.A00 != i || (bool = C2PP.A01) == null) ? C2PP.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c180578eR.A1E;
                        ThreadKey threadKey = c180578eR.A1B;
                        FbUserSession fbUserSession = c180578eR.A1A;
                        C24750yX.A0G(threadKey, 1);
                        C24750yX.A0G(fbUserSession, 2);
                        if (ThreadKey.A0a(threadKey)) {
                            C272118f.A01(99147);
                            if (C18N.A1X(C1CO.A08(), 36317710879372099L)) {
                                c180578eR.A0H = new CommunityPresenceThreadSubtitleData(context, fbUserSession, threadKey, c180578eR.A1D);
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            c180578eR.A0r = obj;
                            long j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        }
                    }
                } catch (Exception e) {
                    c180578eR.A0r = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0r != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0055 A[Catch: Exception -> 0x0078, all -> 0x007e, TryCatch #1 {Exception -> 0x0078, blocks: (B:50:0x0013, B:52:0x001b, B:60:0x0035, B:62:0x0049, B:68:0x0058, B:70:0x0069, B:71:0x0075, B:66:0x0054, B:67:0x0055, B:53:0x0020, B:55:0x0026, B:57:0x002a, B:58:0x002f), top: B:87:0x0013, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0P(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A0s == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.presence.core.groupthreadsubtitledata.GroupThreadSubtitleData");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.presence.plugins.core.PresenceCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C2PP.A00 != i || (bool = C2PP.A01) == null) ? C2PP.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = c180578eR.A1B;
                        FbUserSession fbUserSession = c180578eR.A1A;
                        C24750yX.A0G(threadKey, 0);
                        C24750yX.A0G(fbUserSession, 1);
                        if (threadKey.A1L() || threadKey.A1P()) {
                            C272118f.A01(66953);
                            if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36315262748206693L)) {
                                c180578eR.A0I = A04(c180578eR.A1E, fbUserSession, c180578eR.A1D);
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            c180578eR.A0s = obj;
                            long j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        }
                    }
                } catch (Exception e) {
                    c180578eR.A0s = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0s != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0036 A[Catch: Exception -> 0x0059, all -> 0x005f, TryCatch #0 {Exception -> 0x0059, blocks: (B:43:0x0013, B:45:0x001b, B:55:0x0039, B:57:0x0049, B:58:0x0056, B:54:0x0036, B:46:0x0020, B:48:0x0026, B:50:0x002a, B:51:0x002f), top: B:72:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0Q(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A0t == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.presence.core.threadpresence.loader.ThreadPresenceDataLoad");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.presence.plugins.core.PresenceCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C2PP.A00 != i || (bool = C2PP.A01) == null) ? C2PP.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = c180578eR.A1B;
                        FbUserSession fbUserSession = c180578eR.A1A;
                        C24750yX.A0G(threadKey, 0);
                        if (!ThreadKey.A0a(threadKey)) {
                            c180578eR.A0J = new ThreadPresenceDataLoad(c180578eR.A1E, fbUserSession, threadKey, c180578eR.A1D);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c180578eR.A0t = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c180578eR.A0t = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0t != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0036 A[Catch: Exception -> 0x0066, all -> 0x006c, TryCatch #0 {Exception -> 0x0066, blocks: (B:45:0x0013, B:47:0x001b, B:57:0x0039, B:59:0x004e, B:61:0x0054, B:62:0x0063, B:56:0x0036, B:48:0x0020, B:50:0x0026, B:52:0x002a, B:53:0x002f), top: B:76:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0R(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A0u == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.presence.core.threadsubtitledata.ThreadSubtitleData");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.presence.plugins.core.PresenceCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C2PP.A00 != i || (bool = C2PP.A01) == null) ? C2PP.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = c180578eR.A1B;
                        C24750yX.A0G(threadKey, 0);
                        if (!((Boolean) AbstractC272018e.A05(66155)).booleanValue() || ThreadKey.A0R(threadKey) == null) {
                            obj = C1Y5.A03;
                        } else {
                            c180578eR.A0K = new ThreadSubtitleData(c180578eR.A1E, c180578eR.A1A, threadKey, c180578eR.A1D);
                            obj = C1Y5.A02;
                        }
                        c180578eR.A0u = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c180578eR.A0u = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0u != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0036 A[Catch: Exception -> 0x005b, all -> 0x0061, TryCatch #1 {Exception -> 0x005b, blocks: (B:44:0x0013, B:46:0x001b, B:56:0x0039, B:58:0x0046, B:60:0x004a, B:61:0x0058, B:55:0x0036, B:47:0x0020, B:49:0x0026, B:51:0x002a, B:52:0x002f), top: B:75:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0S(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A0v == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.privacyframework.cmcd.messenger.cmcddbsource.cmcddbsource.CMCDDBSourceImplementation");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.privacyframework.cmcd.messenger.plugins.cmcddbsource.PrivacyframeworkCmcdMessengerCmcddbsourceKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C2Vf.A00 != i || (bool = C2Vf.A01) == null) ? C2Vf.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C1LO c1lo = (C1LO) C272118f.A01(69229);
                        if (c1lo.A07 && c1lo.A05) {
                            c180578eR.A0L = A05(c180578eR.A1E, c180578eR.A1A, c180578eR.A1B);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c180578eR.A0v = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c180578eR.A0v = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0v != C1Y5.A03;
    }

    public static boolean A0T(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A0w == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.publicchats.seencount.secondarydataloader.BroadcastChannelSeenCountDataLoader");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.publicchats.plugins.seencount.PublicchatsSeencountKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC183698kf.A00 != i || (bool = AbstractC183698kf.A01) == null) ? AbstractC183698kf.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c180578eR.A0M = new BroadcastChannelSeenCountDataLoader(c180578eR.A1E, c180578eR.A1A, c180578eR.A1B, c180578eR.A1D);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c180578eR.A0w = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c180578eR.A0w = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0w != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0034 A[Catch: Exception -> 0x0053, all -> 0x0059, TryCatch #1 {Exception -> 0x0053, blocks: (B:40:0x0013, B:42:0x001b, B:50:0x0037, B:52:0x0043, B:53:0x0050, B:49:0x0034, B:43:0x0020, B:45:0x0028, B:46:0x002d), top: B:67:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0U(C180578eR c180578eR) {
        boolean zBooleanValue;
        Object obj;
        if (c180578eR.A0x == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.publicchats.threadview.threadentrypointdata.secondarydata.ThreadEntrypointSecondaryDataImplementation");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.publicchats.plugins.threadview.PublicchatsThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC135766Yc.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC135766Yc.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        ThreadKey threadKey = c180578eR.A1B;
                        C24750yX.A0G(threadKey, 0);
                        if (threadKey.A1J()) {
                            c180578eR.A0N = new ThreadEntrypointSecondaryDataImplementation(c180578eR.A1D, c180578eR.A1J);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c180578eR.A0x = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c180578eR.A0x = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0x != C1Y5.A03;
    }

    public static boolean A0V(C180578eR c180578eR) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c180578eR.A0y == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.quickpromotion.chatentity.quickreplies.dataload.ChatEntityQuickRepliesDataLoad");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.quickpromotion.chatentity.plugins.quickreplies.ChatEntityQuickRepliesKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC199179b3.A00;
                        if (i2 != i || (bool = AbstractC199179b3.A01) == null) {
                            if (AbstractC199179b3.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.quickpromotion.chatentity.quickreplies.ChatEntityQuickRepliesKillSwitch");
                                try {
                                    try {
                                        AbstractC199179b3.A01 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321958601705927L));
                                        AbstractC199179b3.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC199179b3.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c180578eR.A0O = new ChatEntityQuickRepliesDataLoad(c180578eR.A1B, c180578eR.A1D);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c180578eR.A0y = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c180578eR.A0y = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0y != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x005d A[Catch: Exception -> 0x0062, all -> 0x0068, TryCatch #1 {Exception -> 0x0062, blocks: (B:41:0x0013, B:43:0x001b, B:51:0x0035, B:53:0x0050, B:55:0x005f, B:54:0x005d, B:44:0x0020, B:46:0x0026, B:48:0x002a, B:49:0x002f), top: B:69:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0W(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A0z == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.quickpromotion.chatentity.usercontrol.usercontroldataload.UserControlDataLoad");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.quickpromotion.chatentity.plugins.usercontrol.QuickpromotionChatentityUsercontrolKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC183628kY.A00 != i || (bool = AbstractC183628kY.A01) == null) ? AbstractC183628kY.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c180578eR.A1E;
                        ThreadKey threadKey = c180578eR.A1B;
                        C24750yX.A0G(threadKey, 1);
                        C272118f.A01(68133);
                        if (C51682Qq.A00(String.valueOf(threadKey.A0w()))) {
                            c180578eR.A0P = A06(context, c180578eR.A1A, c180578eR.A1D);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c180578eR.A0z = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c180578eR.A0z = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A0z != C1Y5.A03;
    }

    public static boolean A0X(C180578eR c180578eR) {
        boolean zBooleanValue;
        Object obj;
        if (c180578eR.A10 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.reactions.reactions.messagenux.dataload.MessageNuxDataLoad");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.reactions.plugins.reactions.ReactionsReactionsKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC183848kw.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC183848kw.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue && (!((Boolean) ((C183708kg) C272118f.A01(100166)).A00.A00.get()).booleanValue())) {
                        c180578eR.A0Q = new MessageNuxDataLoad(c180578eR.A1A, c180578eR.A1D);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c180578eR.A10 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c180578eR.A10 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A10 != C1Y5.A03;
    }

    public static boolean A0Y(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A11 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.threadview.message.detail.core.secondarydataload.MessageDetailThreadViewDataManager");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.threadview.message.detail.plugins.core.ThreadviewMessageDetailCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC183608kW.A00 != i || (bool = AbstractC183608kW.A01) == null) ? AbstractC183608kW.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c180578eR.A0R = new MessageDetailThreadViewDataManager(c180578eR.A1E, c180578eR.A1A, c180578eR.A1G, c180578eR.A1B, c180578eR.A1D);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c180578eR.A11 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c180578eR.A11 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A11 != C1Y5.A03;
    }

    public static boolean A0Z(C180578eR c180578eR) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c180578eR.A12 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.threadview.message.edithistory.core.secondarydataload.MessageEditHistoryThreadViewDataManager");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.threadview.message.edithistory.plugins.core.ThreadviewMessageEdithistoryCoreKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC199229b8.A00;
                        if (i2 != i || (bool = AbstractC199229b8.A01) == null) {
                            if (AbstractC199229b8.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.threadview.message.edithistory.core.ThreadviewMessageEdithistoryCoreKillSwitch");
                                try {
                                    try {
                                        AbstractC199229b8.A01 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319493291654505L));
                                        AbstractC199229b8.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC199229b8.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c180578eR.A0S = new MessageEditHistoryThreadViewDataManager(c180578eR.A1E, c180578eR.A1G, c180578eR.A1D);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c180578eR.A12 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c180578eR.A12 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A12 != C1Y5.A03;
    }

    public static boolean A0a(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A13 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.threadview.banner.data.ThreadViewBannerDataManager");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.threadview.plugins.banner.ThreadviewBannerKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC135726Xx.A00 != i || (bool = AbstractC135726Xx.A01) == null) ? AbstractC135726Xx.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c180578eR.A0T = new ThreadViewBannerDataManager(c180578eR.A1E, c180578eR.A1A, c180578eR.A1G, c180578eR.A1B, c180578eR.A1D, c180578eR.A1H);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c180578eR.A13 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c180578eR.A13 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A13 != C1Y5.A03;
    }

    public static boolean A0b(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A14 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.translation.dataloader.MessengerTranslationToggleSecondaryToggleDataLoader");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.translation.plugins.TranslationKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC183638kZ.A00 != i || (bool = AbstractC183638kZ.A01) == null) ? AbstractC183638kZ.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00 && ((C1280261g) AbstractC272018e.A05(68561)).A01()) {
                        c180578eR.A0U = new MessengerTranslationToggleSecondaryToggleDataLoader(c180578eR.A1E, c180578eR.A1A, c180578eR.A1B, c180578eR.A1D);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c180578eR.A14 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c180578eR.A14 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A14 != C1Y5.A03;
    }

    public static boolean A0c(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A15 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.wellbeing.safetyecosystem.communitymessaging.postsendfriction.dataload.UnhiddenMessagesItemSecondaryDataLoad");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.wellbeing.safetyecosystem.communitymessaging.plugins.postsendfriction.WellbeingSafetyecosystemCommunitymessagingPostsendfrictionKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC183668kc.A00 != i || (bool = AbstractC183668kc.A01) == null) ? AbstractC183668kc.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c180578eR.A0V = new UnhiddenMessagesItemSecondaryDataLoad(c180578eR.A1E, c180578eR.A1A, c180578eR.A1G, c180578eR.A1D);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c180578eR.A15 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c180578eR.A15 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A15 != C1Y5.A03;
    }

    public static boolean A0d(C180578eR c180578eR) {
        boolean zBooleanValue;
        Object obj;
        if (c180578eR.A16 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.wellbeing.selfremediation.groupprotections.nuxsecondarydataloadinterface.GroupProtectionsNuxSecondaryDataLoad");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.wellbeing.selfremediation.plugins.groupprotections.WellbeingSelfremediationGroupprotectionsKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC54042au.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC54042au.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        c180578eR.A0W = new GroupProtectionsNuxSecondaryDataLoad(c180578eR.A1E, c180578eR.A1A, c180578eR.A1B, c180578eR.A1D);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c180578eR.A16 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c180578eR.A16 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A16 != C1Y5.A03;
    }

    public static boolean A0e(C180578eR c180578eR) {
        boolean zBooleanValue;
        Object obj;
        if (c180578eR.A17 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("messaging.wellbeing.selfremediation.groupprotections.secondarydataloadinterface.UnhiddenMessagesSecondaryDataLoad");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.messaging.wellbeing.selfremediation.plugins.groupprotections.WellbeingSelfremediationGroupprotectionsKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC54042au.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC54042au.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        c180578eR.A0X = new UnhiddenMessagesSecondaryDataLoad(c180578eR.A1E, c180578eR.A1A, c180578eR.A1G, c180578eR.A1D);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c180578eR.A17 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c180578eR.A17 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A17 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0060 A[Catch: Exception -> 0x0065, all -> 0x006b, TryCatch #1 {Exception -> 0x0065, blocks: (B:43:0x0013, B:45:0x001b, B:53:0x0035, B:55:0x0046, B:57:0x0052, B:59:0x0062, B:58:0x0060, B:46:0x0020, B:48:0x0026, B:50:0x002a, B:51:0x002f), top: B:73:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0f(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A18 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("presence.note.thread.threadsubtitledata.NotesThreadSubtitleData");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.presence.note.plugins.thread.NoteThreadKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC179808cj.A00 != i || (bool = AbstractC179808cj.A01) == null) ? AbstractC179808cj.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c180578eR.A1A;
                        ThreadKey threadKey = c180578eR.A1B;
                        C24750yX.A0G(fbUserSession, 0);
                        C24750yX.A0G(threadKey, 1);
                        if (ThreadKey.A0q(threadKey)) {
                            AbstractC272018e.A05(68418);
                            if (C35791gc.A04(fbUserSession)) {
                                c180578eR.A0Y = new NotesThreadSubtitleData(c180578eR.A1E, fbUserSession, threadKey, c180578eR.A1D);
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            c180578eR.A18 = obj;
                            long j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        }
                    }
                } catch (Exception e) {
                    c180578eR.A18 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A18 != C1Y5.A03;
    }

    public static boolean A0g(C180578eR c180578eR) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c180578eR.A19 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c180578eR.A1C;
            c1ye.A02("zero.messenger.messenger.threadviewprefsdata.ThreadViewPrefsData");
            try {
                try {
                    Boolean boolBZU = c180578eR.A1F.BZU("com.facebook.zero.messenger.plugins.messenger.MessengerMessengerKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC181178fl.A00 != i || (bool = AbstractC181178fl.A01) == null) ? AbstractC181178fl.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00 && ((C40691qE) C272118f.A01(16691)).A05("semi_free_messenger_setting")) {
                        c180578eR.A0Z = new ThreadViewPrefsData(c180578eR.A1A, c180578eR.A1D);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c180578eR.A19 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c180578eR.A19 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c180578eR.A19 != C1Y5.A03;
    }
}
