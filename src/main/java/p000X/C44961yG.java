package p000X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.business.inboxads.plugins.inboxads.itemviewbinder.InboxAdsItemViewBinderImplementation;
import com.facebook.messaging.communitymessaging.plugins.adminonboarding.adminsuggestedactions.AdminSuggestedActionsViewBinderImplementation;
import com.facebook.messaging.communitymessaging.plugins.channellist.categories.CategoryItemViewBinderImplementation;
import com.facebook.messaging.communitymessaging.plugins.channellist.createorsuggestchatentrypointviewbinder.CreateOrSuggestChatEntryPointViewBinderImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelorganization.itemviewbinder.managechannelviewbinder.ManageChannelItemViewBinderImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitieschatsdrawerfoldersection.sectionheader.C0132x6a52ce0;
import com.facebook.messaging.communitymessaging.plugins.communitieschatsdrawerfoldersection.sectionheaderfbgroups.FbGroupChatSectionHeaderViewBinderImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitydeprecationnotice.communitydeprecationnoticeviewbinder.CommunityDeprecationNoticeItemViewBinderImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityhighlights.itemviewbinder.CommunityHighlightsModuleItemViewBinderImpl;
import com.facebook.messaging.communitymessaging.plugins.insights.insightsdashboardentrypointviewbinder.InsightsDashboardEntryPointViewBinderImplementation;
import com.facebook.messaging.communitymessaging.plugins.pausechat.pausegroupitemviewbinder.PauseGroupBannerViewBinderImplementation;
import com.facebook.messaging.communitymessaging.plugins.suggestedcommunitychats.suggestedcommunitychatsheaderviewbinder.SuggestedCommunityChatsHeaderViewBinderImplementation;
import com.facebook.messaging.communitymessaging.plugins.suggestedcommunitychats.suggestedcommunitychatsviewbinder.SuggestedCommunityChatsViewBinderImplementation;
import com.facebook.messaging.friending.plugins.friendrequestinboxviewbinders.headerviewbinder.FriendRequestHeaderViewBinderImplementation;
import com.facebook.messaging.friending.plugins.friendrequestinboxviewbinders.hscrollitemviewbinder.FriendRequestHScrollItemViewBinderImplementation;
import com.facebook.messaging.friending.plugins.friendrequestinboxviewbinders.vlistitemviewbinder.FriendRequestVListItemViewBinderImplementation;
import com.facebook.messaging.friending.plugins.pymkinboxviewbinders.dividerviewbinder.PeopleYouMayKnowDividerViewBinderImplementation;
import com.facebook.messaging.friending.plugins.pymkinboxviewbinders.headerviewbinder.PeopleYouMayKnowHeaderViewBinderImplementation;
import com.facebook.messaging.friending.plugins.pymkinboxviewbinders.hscrollitemviewbinder.PeopleYouMayKnowHscrollViewBinderImplementation;
import com.facebook.messaging.friending.plugins.pymkinboxviewbinders.itemviewbinder.PeopleYouMayKnowItemViewBinderImplementation;
import com.facebook.messaging.inboxsubtabs.plugins.subtabs.itemviewbinder.InboxSubtabsItemViewBinderImplementation;
import com.facebook.messaging.inboxsubtabs.plugins.subtabs.nullstateviewbinder.InboxSubtabsNullStateItemViewBinderImplementation;
import com.facebook.messaging.marketplace.plugins.folder.itemviewbinder.MarketplaceFolderItemViewBinderImplementation;
import com.facebook.messaging.msplit.plugins.conversationstarters.viewbinders.headerviewbinder.MSplitConversationStartersHeaderViewBinderImplementation;
import com.facebook.messaging.msplit.plugins.conversationstarters.viewbinders.itemviewbinder.MSplitConversationStartersThreadItemViewBinderImplementation;
import com.facebook.messaging.nativepagereply.plugins.filters.filtersegmentedcontrolviewbinder.FilterSegmentedControlViewBinderImplementation;
import com.facebook.messaging.newfriendbump.plugins.inboxfolder.itemviewbinder.NewFriendBumpOverflowFolderItemViewBinderImplementation;
import com.facebook.messaging.publicchats.plugins.suggestedpublicchannels.viewbinder.header.SuggestedPublicChannelsHeaderViewBinderImplementation;
import com.facebook.messaging.publicchats.plugins.suggestedpublicchannels.viewbinder.threaditem.SuggestedPublicChannelsThreadItemViewBinderImplementation;
import com.facebook.messaging.publicchats.plugins.threadlist.leftnav.nullstateviewbinder.PublicChannelInvitesNullStateViewBinderImplementation;
import com.facebook.messaging.support.plugins.inboxfolder.itemviewbinder.SupportInboxFolderItemViewBinderImpl;
import com.facebook.messaging.threadlist.plugins.messengerui.itemviewbinder.threaditem.ThreadItemComponentPlugin;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.inboxfolder.itemviewbinder.MessageRequestInboxFolderItemViewBinderImpl;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.1yG */
/* loaded from: classes2.dex */
public final class C44961yG {
    public InboxAdsItemViewBinderImplementation A00;
    public AdminSuggestedActionsViewBinderImplementation A01;
    public CategoryItemViewBinderImplementation A02;
    public CreateOrSuggestChatEntryPointViewBinderImplementation A03;
    public ManageChannelItemViewBinderImplementation A04;
    public C0132x6a52ce0 A05;
    public FbGroupChatSectionHeaderViewBinderImplementation A06;
    public CommunityDeprecationNoticeItemViewBinderImplementation A07;
    public CommunityHighlightsModuleItemViewBinderImpl A08;
    public InsightsDashboardEntryPointViewBinderImplementation A09;
    public PauseGroupBannerViewBinderImplementation A0A;
    public SuggestedCommunityChatsHeaderViewBinderImplementation A0B;
    public SuggestedCommunityChatsViewBinderImplementation A0C;
    public FriendRequestHeaderViewBinderImplementation A0D;
    public FriendRequestHScrollItemViewBinderImplementation A0E;
    public FriendRequestVListItemViewBinderImplementation A0F;
    public PeopleYouMayKnowDividerViewBinderImplementation A0G;
    public PeopleYouMayKnowHeaderViewBinderImplementation A0H;
    public PeopleYouMayKnowHscrollViewBinderImplementation A0I;
    public PeopleYouMayKnowItemViewBinderImplementation A0J;
    public InboxSubtabsItemViewBinderImplementation A0K;
    public InboxSubtabsNullStateItemViewBinderImplementation A0L;
    public MarketplaceFolderItemViewBinderImplementation A0M;
    public MSplitConversationStartersHeaderViewBinderImplementation A0N;
    public MSplitConversationStartersThreadItemViewBinderImplementation A0O;
    public FilterSegmentedControlViewBinderImplementation A0P;
    public NewFriendBumpOverflowFolderItemViewBinderImplementation A0Q;
    public SuggestedPublicChannelsHeaderViewBinderImplementation A0R;
    public PublicChannelInvitesNullStateViewBinderImplementation A0S;
    public SupportInboxFolderItemViewBinderImpl A0T;
    public ThreadItemComponentPlugin A0U;
    public MessageRequestInboxFolderItemViewBinderImpl A0V;
    public Object A0W;
    public Object A0X;
    public Object A0Y;
    public Object A0Z;
    public Object A0a;
    public Object A0b;
    public Object A0c;
    public SuggestedPublicChannelsThreadItemViewBinderImplementation A0d;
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
    public Object A1A;
    public final Context A1B;
    public final AbstractC10740Re A1C;
    public final C0X0 A1D;
    public final LifecycleOwner A1E;
    public final FbUserSession A1F;
    public final CallerContext A1G;
    public final AbstractC90674Kz A1I;
    public final InterfaceC875145m A1J;
    public final C41681s6 A1K;
    public final C44791xx A1L;
    public final C44751xt A1M;
    public final InterfaceC88804Cb A1N;
    public final InterfaceC875945w A1P;
    public final String A1Q;
    public final EnumC35341fo A1R;
    public final C4H2 A1H = C1Y9.A02;
    public final C1YE A1O = C1YE.A01;

    public C44961yG(Context context, AbstractC10740Re abstractC10740Re, C0X0 c0x0, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, CallerContext callerContext, AbstractC90674Kz abstractC90674Kz, InterfaceC875145m interfaceC875145m, C41681s6 c41681s6, C44791xx c44791xx, C44751xt c44751xt, InterfaceC88804Cb interfaceC88804Cb, EnumC35341fo enumC35341fo, InterfaceC875945w interfaceC875945w, String str) {
        this.A1B = context;
        this.A1K = c41681s6;
        this.A1G = callerContext;
        this.A1Q = str;
        this.A1R = enumC35341fo;
        this.A1I = abstractC90674Kz;
        this.A1F = fbUserSession;
        this.A1M = c44751xt;
        this.A1L = c44791xx;
        this.A1D = c0x0;
        this.A1E = lifecycleOwner;
        this.A1J = interfaceC875145m;
        this.A1P = interfaceC875945w;
        this.A1C = abstractC10740Re;
        this.A1N = interfaceC88804Cb;
    }

    public static FilterSegmentedControlViewBinderImplementation A00(Context context, FbUserSession fbUserSession, C41681s6 c41681s6) {
        C18P.A1J(context, c41681s6);
        FilterSegmentedControlViewBinderImplementation filterSegmentedControlViewBinderImplementation = new FilterSegmentedControlViewBinderImplementation();
        filterSegmentedControlViewBinderImplementation.A00 = context;
        filterSegmentedControlViewBinderImplementation.A01 = fbUserSession;
        filterSegmentedControlViewBinderImplementation.A05 = c41681s6;
        filterSegmentedControlViewBinderImplementation.A03 = AbstractC29061Hl.A02(fbUserSession, 69567);
        filterSegmentedControlViewBinderImplementation.A04 = C273318u.A00(82369);
        filterSegmentedControlViewBinderImplementation.A02 = C273318u.A00(68092);
        filterSegmentedControlViewBinderImplementation.A06 = new C57162hE();
        filterSegmentedControlViewBinderImplementation.A07 = AnonymousClass016.A01(new C188458uW(filterSegmentedControlViewBinderImplementation, 44));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return filterSegmentedControlViewBinderImplementation;
    }

    public static Boolean A01(C44961yG c44961yG, String str) {
        return c44961yG.A1H.BZU(str);
    }

    public static boolean A02(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        C44791xx c44791xx;
        if (c44961yG.A0e == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.business.inboxads.inboxads.itemviewbinder.InboxAdsItemViewBinderImplementation");
            try {
                try {
                    Boolean boolBZU = c44961yG.A1H.BZU("com.facebook.messaging.business.inboxads.plugins.inboxads.InboxAdsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC36741iH.A00 != i || (bool = AbstractC36741iH.A01) == null) ? AbstractC36741iH.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (!zA00 || (c44791xx = c44961yG.A1L) == null) {
                        obj = C1Y5.A03;
                    } else {
                        c44961yG.A00 = new InboxAdsItemViewBinderImplementation(c44961yG.A1B, c44961yG.A1D, c44961yG.A1F, c44791xx);
                        obj = C1Y5.A02;
                    }
                    c44961yG.A0e = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c44961yG.A0e = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c44961yG.A0e != C1Y5.A03;
    }

    public static boolean A03(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A0f == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            String strA00 = AbstractC165597oP.A00(160);
            c1ye.A02("messaging.communitymessaging.adminonboarding.adminsuggestedactions.AdminSuggestedActionsViewBinderImplementation");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, strA00);
                    if (boolA01 != null) {
                        zA00 = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58297T8j.A00 != i || (bool = AbstractC58297T8j.A01) == null) ? AbstractC58297T8j.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C41681s6 c41681s6 = c44961yG.A1K;
                        InterfaceC875145m interfaceC875145m = c44961yG.A1J;
                        FbUserSession fbUserSession = c44961yG.A1F;
                        C0X0 c0x0 = c44961yG.A1D;
                        C18Q.A0J(1, c41681s6, interfaceC875145m, fbUserSession, c0x0);
                        AdminSuggestedActionsViewBinderImplementation adminSuggestedActionsViewBinderImplementation = new AdminSuggestedActionsViewBinderImplementation();
                        adminSuggestedActionsViewBinderImplementation.A03 = c41681s6;
                        adminSuggestedActionsViewBinderImplementation.A02 = interfaceC875145m;
                        adminSuggestedActionsViewBinderImplementation.A01 = fbUserSession;
                        adminSuggestedActionsViewBinderImplementation.A00 = c0x0;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c44961yG.A01 = adminSuggestedActionsViewBinderImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A0f = obj;
                } catch (Exception e) {
                    c44961yG.A0f = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A0f != C1Y5.A03;
    }

    public static boolean A04(C44961yG c44961yG) {
        Object obj;
        if (c44961yG.A0g == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.communitymessaging.channellist.categories.CategoryItemViewBinderImplementation");
            try {
                try {
                    if (C18Q.A0e(c44961yG.A1H, c1ye, atomicIntegerA15)) {
                        C41681s6 c41681s6 = c44961yG.A1K;
                        C0X0 c0x0 = c44961yG.A1D;
                        FbUserSession fbUserSession = c44961yG.A1F;
                        C24750yX.A0G(c41681s6, 1);
                        C24750yX.A0J(c0x0, fbUserSession);
                        CategoryItemViewBinderImplementation categoryItemViewBinderImplementation = new CategoryItemViewBinderImplementation();
                        categoryItemViewBinderImplementation.A02 = c41681s6;
                        categoryItemViewBinderImplementation.A00 = c0x0;
                        categoryItemViewBinderImplementation.A01 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c44961yG.A02 = categoryItemViewBinderImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A0g = obj;
                } catch (Exception e) {
                    c44961yG.A0g = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A0g != C1Y5.A03;
    }

    public static boolean A05(C44961yG c44961yG) {
        Object obj;
        if (c44961yG.A0h == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.communitymessaging.channellist.createorsuggestchatentrypointviewbinder.CreateOrSuggestChatEntryPointViewBinderImplementation");
            try {
                try {
                    if (C18Q.A0e(c44961yG.A1H, c1ye, atomicIntegerA15)) {
                        Context context = c44961yG.A1B;
                        C41681s6 c41681s6 = c44961yG.A1K;
                        InterfaceC875145m interfaceC875145m = c44961yG.A1J;
                        FbUserSession fbUserSession = c44961yG.A1F;
                        C18Q.A0J(1, context, c41681s6, interfaceC875145m, fbUserSession);
                        CreateOrSuggestChatEntryPointViewBinderImplementation createOrSuggestChatEntryPointViewBinderImplementation = new CreateOrSuggestChatEntryPointViewBinderImplementation();
                        createOrSuggestChatEntryPointViewBinderImplementation.A00 = context;
                        createOrSuggestChatEntryPointViewBinderImplementation.A04 = c41681s6;
                        createOrSuggestChatEntryPointViewBinderImplementation.A02 = interfaceC875145m;
                        createOrSuggestChatEntryPointViewBinderImplementation.A01 = fbUserSession;
                        createOrSuggestChatEntryPointViewBinderImplementation.A03 = C273318u.A00(83048);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c44961yG.A03 = createOrSuggestChatEntryPointViewBinderImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A0h = obj;
                } catch (Exception e) {
                    c44961yG.A0h = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A0h != C1Y5.A03;
    }

    public static boolean A06(C44961yG c44961yG) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c44961yG.A0i == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.communitymessaging.channelorganization.itemviewbinder.managechannelviewbinder.ManageChannelItemViewBinderImplementation");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, "com.facebook.messaging.communitymessaging.plugins.channelorganization.itemviewbinder.CommunitymessagingChannelorganizationItemviewbinderKillSwitch");
                    if (boolA01 != null) {
                        zBooleanValue = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = C3A9.A00;
                        if (i2 != i || (bool = C3A9.A01) == null) {
                            if (C3A9.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.communitymessaging.channelorganization.itemviewbinder.CommunitymessagingChannelorganizationItemviewbinderKillSwitch");
                                try {
                                    try {
                                        C3A9.A01 = true;
                                        C3A9.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = C3A9.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        C41681s6 c41681s6 = c44961yG.A1K;
                        CallerContext callerContext = c44961yG.A1G;
                        C0X0 c0x0 = c44961yG.A1D;
                        FbUserSession fbUserSession = c44961yG.A1F;
                        C18Q.A0J(1, c41681s6, callerContext, c0x0, fbUserSession);
                        ManageChannelItemViewBinderImplementation manageChannelItemViewBinderImplementation = new ManageChannelItemViewBinderImplementation();
                        manageChannelItemViewBinderImplementation.A03 = c41681s6;
                        manageChannelItemViewBinderImplementation.A02 = callerContext;
                        manageChannelItemViewBinderImplementation.A00 = c0x0;
                        manageChannelItemViewBinderImplementation.A01 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c44961yG.A04 = manageChannelItemViewBinderImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A0i = obj;
                } catch (Exception e2) {
                    c44961yG.A0i = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A0i != C1Y5.A03;
    }

    public static boolean A07(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A0j == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            String strA00 = ECE.A00(2);
            c1ye.A02("messaging.communitymessaging.communitieschatsdrawerfoldersection.sectionheader.CommunitiesChatsDrawerFolderSectionHeaderViewBinderImplementation");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, strA00);
                    if (boolA01 != null) {
                        zA00 = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC69393Fo.A00 != i || (bool = AbstractC69393Fo.A01) == null) ? AbstractC69393Fo.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c44961yG.A1B;
                        C24750yX.A0G(context, 1);
                        C0132x6a52ce0 c0132x6a52ce0 = new C0132x6a52ce0();
                        c0132x6a52ce0.A00 = context;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c44961yG.A05 = c0132x6a52ce0;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A0j = obj;
                } catch (Exception e) {
                    c44961yG.A0j = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A0j != C1Y5.A03;
    }

    public static boolean A08(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A0k == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            String strA00 = ECE.A00(2);
            c1ye.A02("messaging.communitymessaging.communitieschatsdrawerfoldersection.sectionheaderfbgroups.FbGroupChatSectionHeaderViewBinderImplementation");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, strA00);
                    if (boolA01 != null) {
                        zA00 = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC69393Fo.A00 != i || (bool = AbstractC69393Fo.A01) == null) ? AbstractC69393Fo.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c44961yG.A1B;
                        C24750yX.A0G(context, 1);
                        FbGroupChatSectionHeaderViewBinderImplementation fbGroupChatSectionHeaderViewBinderImplementation = new FbGroupChatSectionHeaderViewBinderImplementation();
                        fbGroupChatSectionHeaderViewBinderImplementation.A00 = context;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c44961yG.A06 = fbGroupChatSectionHeaderViewBinderImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A0k = obj;
                } catch (Exception e) {
                    c44961yG.A0k = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A0k != C1Y5.A03;
    }

    public static boolean A09(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A0l == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.communitymessaging.communitydeprecationnotice.communitydeprecationnoticeviewbinder.CommunityDeprecationNoticeItemViewBinderImplementation");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, "com.facebook.messaging.communitymessaging.plugins.communitydeprecationnotice.CommunitymessagingCommunitydeprecationnoticeKillSwitch");
                    if (boolA01 != null) {
                        zA00 = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58299T8l.A00 != i || (bool = AbstractC58299T8l.A01) == null) ? AbstractC58299T8l.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c44961yG.A1F;
                        C24750yX.A0G(fbUserSession, 1);
                        CommunityDeprecationNoticeItemViewBinderImplementation communityDeprecationNoticeItemViewBinderImplementation = new CommunityDeprecationNoticeItemViewBinderImplementation();
                        communityDeprecationNoticeItemViewBinderImplementation.A00 = fbUserSession;
                        communityDeprecationNoticeItemViewBinderImplementation.A01 = C273318u.A00(69485);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c44961yG.A07 = communityDeprecationNoticeItemViewBinderImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A0l = obj;
                } catch (Exception e) {
                    c44961yG.A0l = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A0l != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0068 A[Catch: Exception -> 0x006d, all -> 0x0073, TryCatch #1 {Exception -> 0x006d, blocks: (B:41:0x0016, B:43:0x001c, B:51:0x0036, B:53:0x0051, B:55:0x0063, B:57:0x006a, B:56:0x0068, B:44:0x0021, B:46:0x0027, B:48:0x002b, B:49:0x0030), top: B:69:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0A(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A0m == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            String strA00 = AbstractC165597oP.A00(161);
            c1ye.A02("messaging.communitymessaging.communityhighlights.itemviewbinder.CommunityHighlightsModuleItemViewBinderImpl");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, strA00);
                    if (boolA01 != null) {
                        zA00 = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58300T8m.A00 != i || (bool = AbstractC58300T8m.A01) == null) ? AbstractC58300T8m.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c44961yG.A1F;
                        C24750yX.A0G(fbUserSession, 0);
                        C272118f.A01(147715);
                        if (C18N.A1X(C1CO.A08(), 36322847660002751L)) {
                            C0X0 c0x0 = c44961yG.A1D;
                            C24750yX.A0G(c0x0, 2);
                            CommunityHighlightsModuleItemViewBinderImpl communityHighlightsModuleItemViewBinderImpl = new CommunityHighlightsModuleItemViewBinderImpl();
                            communityHighlightsModuleItemViewBinderImpl.A01 = fbUserSession;
                            communityHighlightsModuleItemViewBinderImpl.A00 = c0x0;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c44961yG.A08 = communityHighlightsModuleItemViewBinderImpl;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c44961yG.A0m = obj;
                    }
                } catch (Exception e) {
                    c44961yG.A0m = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A0m != C1Y5.A03;
    }

    public static boolean A0B(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A0n == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            String strA00 = AbstractC165597oP.A00(83);
            c1ye.A02("messaging.communitymessaging.insights.insightsdashboardentrypointviewbinder.InsightsDashboardEntryPointViewBinderImplementation");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, strA00);
                    if (boolA01 != null) {
                        zA00 = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC69403Fp.A00 != i || (bool = AbstractC69403Fp.A01) == null) ? AbstractC69403Fp.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c44961yG.A1F;
                        C41681s6 c41681s6 = c44961yG.A1K;
                        C24750yX.A0H(fbUserSession, 1, c41681s6);
                        InsightsDashboardEntryPointViewBinderImplementation insightsDashboardEntryPointViewBinderImplementation = new InsightsDashboardEntryPointViewBinderImplementation();
                        insightsDashboardEntryPointViewBinderImplementation.A00 = fbUserSession;
                        insightsDashboardEntryPointViewBinderImplementation.A01 = c41681s6;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c44961yG.A09 = insightsDashboardEntryPointViewBinderImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A0n = obj;
                } catch (Exception e) {
                    c44961yG.A0n = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A0n != C1Y5.A03;
    }

    public static boolean A0C(C44961yG c44961yG) {
        boolean zBooleanValue;
        Object obj;
        if (c44961yG.A0o == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            String strA00 = AbstractC165597oP.A00(2);
            c1ye.A02("messaging.communitymessaging.pausechat.pausegroupitemviewbinder.PauseGroupBannerViewBinderImplementation");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, strA00);
                    if (boolA01 != null) {
                        zBooleanValue = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC182148hd.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC182148hd.A01(c1ye, atomicIntegerA15, i);
                    }
                    if (zBooleanValue) {
                        Context context = c44961yG.A1B;
                        C41681s6 c41681s6 = c44961yG.A1K;
                        C0X0 c0x0 = c44961yG.A1D;
                        FbUserSession fbUserSession = c44961yG.A1F;
                        C18Q.A0J(1, context, c41681s6, c0x0, fbUserSession);
                        PauseGroupBannerViewBinderImplementation pauseGroupBannerViewBinderImplementation = new PauseGroupBannerViewBinderImplementation();
                        pauseGroupBannerViewBinderImplementation.A00 = context;
                        pauseGroupBannerViewBinderImplementation.A03 = c41681s6;
                        pauseGroupBannerViewBinderImplementation.A01 = c0x0;
                        pauseGroupBannerViewBinderImplementation.A02 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c44961yG.A0A = pauseGroupBannerViewBinderImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A0o = obj;
                } catch (Exception e) {
                    c44961yG.A0o = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A0o != C1Y5.A03;
    }

    public static boolean A0D(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A0p == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.communitymessaging.suggestedcommunitychats.suggestedcommunitychatsheaderviewbinder.SuggestedCommunityChatsHeaderViewBinderImplementation");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, "com.facebook.messaging.communitymessaging.plugins.suggestedcommunitychats.CommunitymessagingSuggestedcommunitychatsKillSwitch");
                    if (boolA01 != null) {
                        zA00 = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC37331jK.A00 != i || (bool = AbstractC37331jK.A01) == null) ? AbstractC37331jK.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c44961yG.A1B;
                        C0X0 c0x0 = c44961yG.A1D;
                        InterfaceC875145m interfaceC875145m = c44961yG.A1J;
                        InterfaceC88804Cb interfaceC88804Cb = c44961yG.A1N;
                        FbUserSession fbUserSession = c44961yG.A1F;
                        C18Q.A0J(1, context, c0x0, interfaceC875145m, interfaceC88804Cb);
                        C24750yX.A0G(fbUserSession, 5);
                        SuggestedCommunityChatsHeaderViewBinderImplementation suggestedCommunityChatsHeaderViewBinderImplementation = new SuggestedCommunityChatsHeaderViewBinderImplementation();
                        suggestedCommunityChatsHeaderViewBinderImplementation.A00 = context;
                        suggestedCommunityChatsHeaderViewBinderImplementation.A01 = c0x0;
                        suggestedCommunityChatsHeaderViewBinderImplementation.A03 = interfaceC875145m;
                        suggestedCommunityChatsHeaderViewBinderImplementation.A04 = interfaceC88804Cb;
                        suggestedCommunityChatsHeaderViewBinderImplementation.A02 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c44961yG.A0B = suggestedCommunityChatsHeaderViewBinderImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A0p = obj;
                } catch (Exception e) {
                    c44961yG.A0p = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A0p != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0033 A[Catch: Exception -> 0x006a, all -> 0x0070, TryCatch #1 {Exception -> 0x006a, blocks: (B:40:0x0012, B:42:0x0018, B:52:0x0036, B:54:0x0042, B:55:0x0067, B:51:0x0033, B:43:0x001d, B:45:0x0023, B:47:0x0027, B:48:0x002c), top: B:67:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0E(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A0q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.communitymessaging.suggestedcommunitychats.suggestedcommunitychatsviewbinder.SuggestedCommunityChatsViewBinderImplementation");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, "com.facebook.messaging.communitymessaging.plugins.suggestedcommunitychats.CommunitymessagingSuggestedcommunitychatsKillSwitch");
                    if (boolA01 != null) {
                        zA00 = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC37331jK.A00 != i || (bool = AbstractC37331jK.A01) == null) ? AbstractC37331jK.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c44961yG.A1F;
                        if (C18P.A0R(fbUserSession).A04(fbUserSession)) {
                            Context context = c44961yG.A1B;
                            C0X0 c0x0 = c44961yG.A1D;
                            InterfaceC88804Cb interfaceC88804Cb = c44961yG.A1N;
                            EnumC35341fo enumC35341fo = c44961yG.A1R;
                            C24750yX.A0H(context, 1, c0x0);
                            C24750yX.A0G(interfaceC88804Cb, 4);
                            SuggestedCommunityChatsViewBinderImplementation suggestedCommunityChatsViewBinderImplementation = new SuggestedCommunityChatsViewBinderImplementation();
                            suggestedCommunityChatsViewBinderImplementation.A00 = context;
                            suggestedCommunityChatsViewBinderImplementation.A01 = c0x0;
                            suggestedCommunityChatsViewBinderImplementation.A02 = fbUserSession;
                            suggestedCommunityChatsViewBinderImplementation.A03 = interfaceC88804Cb;
                            suggestedCommunityChatsViewBinderImplementation.A04 = enumC35341fo;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c44961yG.A0C = suggestedCommunityChatsViewBinderImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c44961yG.A0q = obj;
                    }
                } catch (Exception e) {
                    c44961yG.A0q = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A0q != C1Y5.A03;
    }

    public static boolean A0F(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A0r == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.friending.friendrequestinboxviewbinders.headerviewbinder.FriendRequestHeaderViewBinderImplementation");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, "com.facebook.messaging.friending.plugins.friendrequestinboxviewbinders.FriendingFriendrequestinboxviewbindersKillSwitch");
                    if (boolA01 != null) {
                        zA00 = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC69423Fr.A00 != i || (bool = AbstractC69423Fr.A01) == null) ? AbstractC69423Fr.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c44961yG.A1B;
                        FbUserSession fbUserSession = c44961yG.A1F;
                        C41681s6 c41681s6 = c44961yG.A1K;
                        InterfaceC875145m interfaceC875145m = c44961yG.A1J;
                        C0X0 c0x0 = c44961yG.A1D;
                        C18Q.A0J(1, context, fbUserSession, c41681s6, interfaceC875145m);
                        C24750yX.A0G(c0x0, 5);
                        FriendRequestHeaderViewBinderImplementation friendRequestHeaderViewBinderImplementation = new FriendRequestHeaderViewBinderImplementation();
                        friendRequestHeaderViewBinderImplementation.A00 = context;
                        friendRequestHeaderViewBinderImplementation.A02 = fbUserSession;
                        friendRequestHeaderViewBinderImplementation.A04 = c41681s6;
                        friendRequestHeaderViewBinderImplementation.A03 = interfaceC875145m;
                        friendRequestHeaderViewBinderImplementation.A01 = c0x0;
                        friendRequestHeaderViewBinderImplementation.A05 = (C27565Cxi) AbstractC272018e.A05(82506);
                        friendRequestHeaderViewBinderImplementation.A06 = new C22832AsQ(friendRequestHeaderViewBinderImplementation, 39);
                        friendRequestHeaderViewBinderImplementation.A07 = new C22832AsQ(friendRequestHeaderViewBinderImplementation, 40);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c44961yG.A0D = friendRequestHeaderViewBinderImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A0r = obj;
                } catch (Exception e) {
                    c44961yG.A0r = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A0r != C1Y5.A03;
    }

    public static boolean A0G(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A0s == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.friending.friendrequestinboxviewbinders.hscrollitemviewbinder.FriendRequestHScrollItemViewBinderImplementation");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, "com.facebook.messaging.friending.plugins.friendrequestinboxviewbinders.FriendingFriendrequestinboxviewbindersKillSwitch");
                    if (boolA01 != null) {
                        zA00 = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC69423Fr.A00 != i || (bool = AbstractC69423Fr.A01) == null) ? AbstractC69423Fr.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c44961yG.A1B;
                        FbUserSession fbUserSession = c44961yG.A1F;
                        InterfaceC88804Cb interfaceC88804Cb = c44961yG.A1N;
                        C0X0 c0x0 = c44961yG.A1D;
                        InterfaceC875145m interfaceC875145m = c44961yG.A1J;
                        C18Q.A0J(1, context, fbUserSession, interfaceC88804Cb, c0x0);
                        C24750yX.A0G(interfaceC875145m, 5);
                        FriendRequestHScrollItemViewBinderImplementation friendRequestHScrollItemViewBinderImplementation = new FriendRequestHScrollItemViewBinderImplementation();
                        friendRequestHScrollItemViewBinderImplementation.A00 = context;
                        friendRequestHScrollItemViewBinderImplementation.A02 = fbUserSession;
                        friendRequestHScrollItemViewBinderImplementation.A0C = interfaceC88804Cb;
                        friendRequestHScrollItemViewBinderImplementation.A01 = c0x0;
                        friendRequestHScrollItemViewBinderImplementation.A03 = interfaceC875145m;
                        friendRequestHScrollItemViewBinderImplementation.A0A = (C477828k) C1C7.A05(fbUserSession, 82499);
                        C21D c21d = (C21D) C1C7.A05(fbUserSession, 82500);
                        friendRequestHScrollItemViewBinderImplementation.A0B = c21d;
                        friendRequestHScrollItemViewBinderImplementation.A07 = (D0X) AbstractC272018e.A05(82508);
                        friendRequestHScrollItemViewBinderImplementation.A06 = D0X.A00(context, c0x0, c21d);
                        friendRequestHScrollItemViewBinderImplementation.A04 = C273318u.A00(82502);
                        friendRequestHScrollItemViewBinderImplementation.A05 = (C27565Cxi) AbstractC272018e.A05(82506);
                        friendRequestHScrollItemViewBinderImplementation.A08 = new DN1(friendRequestHScrollItemViewBinderImplementation);
                        friendRequestHScrollItemViewBinderImplementation.A0D = new C22832AsQ(friendRequestHScrollItemViewBinderImplementation, 41);
                        friendRequestHScrollItemViewBinderImplementation.A0E = new C22832AsQ(friendRequestHScrollItemViewBinderImplementation, 42);
                        friendRequestHScrollItemViewBinderImplementation.A09 = new InterfaceC30066E7d() { // from class: X.3RZ
                            public C3RZ() {
                            }

                            @Override // p000X.InterfaceC30066E7d
                            public void C6W(C122265pH c122265pH) {
                                C24750yX.A0G(c122265pH, 0);
                                FriendRequestHScrollItemViewBinderImplementation friendRequestHScrollItemViewBinderImplementation2 = friendRequestHScrollItemViewBinderImplementation;
                                ((C37371jP) C273418w.A0D(friendRequestHScrollItemViewBinderImplementation2.A04)).A02();
                                friendRequestHScrollItemViewBinderImplementation2.A05.A00(Long.parseLong(c122265pH.A06));
                            }
                        };
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c44961yG.A0E = friendRequestHScrollItemViewBinderImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A0s = obj;
                } catch (Exception e) {
                    c44961yG.A0s = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A0s != C1Y5.A03;
    }

    public static boolean A0H(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A0t == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.friending.friendrequestinboxviewbinders.vlistitemviewbinder.FriendRequestVListItemViewBinderImplementation");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, "com.facebook.messaging.friending.plugins.friendrequestinboxviewbinders.FriendingFriendrequestinboxviewbindersKillSwitch");
                    if (boolA01 != null) {
                        zA00 = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC69423Fr.A00 != i || (bool = AbstractC69423Fr.A01) == null) ? AbstractC69423Fr.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c44961yG.A1B;
                        FbUserSession fbUserSession = c44961yG.A1F;
                        InterfaceC88804Cb interfaceC88804Cb = c44961yG.A1N;
                        C0X0 c0x0 = c44961yG.A1D;
                        C18Q.A0J(1, context, fbUserSession, interfaceC88804Cb, c0x0);
                        FriendRequestVListItemViewBinderImplementation friendRequestVListItemViewBinderImplementation = new FriendRequestVListItemViewBinderImplementation();
                        friendRequestVListItemViewBinderImplementation.A00 = context;
                        friendRequestVListItemViewBinderImplementation.A02 = fbUserSession;
                        friendRequestVListItemViewBinderImplementation.A0B = interfaceC88804Cb;
                        friendRequestVListItemViewBinderImplementation.A01 = c0x0;
                        friendRequestVListItemViewBinderImplementation.A09 = (C477828k) C1C7.A05(fbUserSession, 82499);
                        C21D c21d = (C21D) C1C7.A05(fbUserSession, 82500);
                        friendRequestVListItemViewBinderImplementation.A0A = c21d;
                        friendRequestVListItemViewBinderImplementation.A03 = C273318u.A00(82502);
                        friendRequestVListItemViewBinderImplementation.A06 = (D0X) AbstractC272018e.A05(82508);
                        friendRequestVListItemViewBinderImplementation.A05 = D0X.A00(context, c0x0, c21d);
                        friendRequestVListItemViewBinderImplementation.A04 = (C27565Cxi) AbstractC272018e.A05(82506);
                        friendRequestVListItemViewBinderImplementation.A07 = new DN2(friendRequestVListItemViewBinderImplementation);
                        friendRequestVListItemViewBinderImplementation.A08 = new InterfaceC30066E7d() { // from class: X.3Ra
                            public C71653Ra() {
                            }

                            @Override // p000X.InterfaceC30066E7d
                            public void C6W(C122265pH c122265pH) {
                                C24750yX.A0G(c122265pH, 0);
                                FriendRequestVListItemViewBinderImplementation friendRequestVListItemViewBinderImplementation2 = friendRequestVListItemViewBinderImplementation;
                                ((C37371jP) C273418w.A0D(friendRequestVListItemViewBinderImplementation2.A03)).A02();
                                friendRequestVListItemViewBinderImplementation2.A04.A00(Long.parseLong(c122265pH.A06));
                            }
                        };
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c44961yG.A0F = friendRequestVListItemViewBinderImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A0t = obj;
                } catch (Exception e) {
                    c44961yG.A0t = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A0t != C1Y5.A03;
    }

    public static boolean A0I(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A0u == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.friending.pymkinboxviewbinders.dividerviewbinder.PeopleYouMayKnowDividerViewBinderImplementation");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, "com.facebook.messaging.friending.plugins.pymkinboxviewbinders.FriendingPymkinboxviewbindersKillSwitch");
                    if (boolA01 != null) {
                        zA00 = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC69433Fs.A00 != i || (bool = AbstractC69433Fs.A01) == null) ? AbstractC69433Fs.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C41681s6 c41681s6 = c44961yG.A1K;
                        C24750yX.A0G(c41681s6, 1);
                        PeopleYouMayKnowDividerViewBinderImplementation peopleYouMayKnowDividerViewBinderImplementation = new PeopleYouMayKnowDividerViewBinderImplementation();
                        peopleYouMayKnowDividerViewBinderImplementation.A00 = c41681s6;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c44961yG.A0G = peopleYouMayKnowDividerViewBinderImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A0u = obj;
                } catch (Exception e) {
                    c44961yG.A0u = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A0u != C1Y5.A03;
    }

    public static boolean A0J(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A0v == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.friending.pymkinboxviewbinders.headerviewbinder.PeopleYouMayKnowHeaderViewBinderImplementation");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, "com.facebook.messaging.friending.plugins.pymkinboxviewbinders.FriendingPymkinboxviewbindersKillSwitch");
                    if (boolA01 != null) {
                        zA00 = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC69433Fs.A00 != i || (bool = AbstractC69433Fs.A01) == null) ? AbstractC69433Fs.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c44961yG.A1B;
                        FbUserSession fbUserSession = c44961yG.A1F;
                        C41681s6 c41681s6 = c44961yG.A1K;
                        InterfaceC875145m interfaceC875145m = c44961yG.A1J;
                        C0X0 c0x0 = c44961yG.A1D;
                        C18Q.A0J(1, context, fbUserSession, c41681s6, interfaceC875145m);
                        C24750yX.A0G(c0x0, 5);
                        PeopleYouMayKnowHeaderViewBinderImplementation peopleYouMayKnowHeaderViewBinderImplementation = new PeopleYouMayKnowHeaderViewBinderImplementation();
                        peopleYouMayKnowHeaderViewBinderImplementation.A00 = context;
                        peopleYouMayKnowHeaderViewBinderImplementation.A02 = fbUserSession;
                        peopleYouMayKnowHeaderViewBinderImplementation.A07 = c41681s6;
                        peopleYouMayKnowHeaderViewBinderImplementation.A03 = interfaceC875145m;
                        peopleYouMayKnowHeaderViewBinderImplementation.A01 = c0x0;
                        peopleYouMayKnowHeaderViewBinderImplementation.A06 = C273518x.A00(82512);
                        peopleYouMayKnowHeaderViewBinderImplementation.A04 = AbstractC29061Hl.A02(fbUserSession, 82500);
                        peopleYouMayKnowHeaderViewBinderImplementation.A05 = C273318u.A00(82504);
                        peopleYouMayKnowHeaderViewBinderImplementation.A0A = new C22832AsQ(peopleYouMayKnowHeaderViewBinderImplementation, 44);
                        peopleYouMayKnowHeaderViewBinderImplementation.A08 = new E9T() { // from class: X.3RW
                            public C3RW() {
                            }

                            @Override // p000X.E9T
                            public void C8R(View view, MigColorScheme migColorScheme) {
                                C24750yX.A0G(migColorScheme, 1);
                                PeopleYouMayKnowHeaderViewBinderImplementation peopleYouMayKnowHeaderViewBinderImplementation2 = peopleYouMayKnowHeaderViewBinderImplementation;
                                C37611jp c37611jp = (C37611jp) C273418w.A0D(peopleYouMayKnowHeaderViewBinderImplementation2.A05);
                                C18P.A13(c37611jp.A00.A00, C18O.A0J(c37611jp), C37611jp.A03);
                                C48c c48cA0J = C18O.A0J(c37611jp);
                                C28061Ce c28061Ce = C37611jp.A07;
                                C18O.A1H(c48cA0J, c28061Ce, C37611jp.A00(c37611jp).Atr(c28061Ce, 0));
                                C21D c21d = (C21D) C273418w.A0D(peopleYouMayKnowHeaderViewBinderImplementation2.A04);
                                c21d.A07 = true;
                                c21d.A02();
                                Context context2 = peopleYouMayKnowHeaderViewBinderImplementation2.A00;
                                ((C93834aM) C273318u.A05(context2, 67082)).A01(new DFH(peopleYouMayKnowHeaderViewBinderImplementation2, 10), view, migColorScheme, null, C18N.A0t(context2, 2132030344), context2.getString(2132030345), -1);
                                C22833AsR c22833AsR = (C22833AsR) C272118f.A01(82512);
                                FbUserSession fbUserSession2 = peopleYouMayKnowHeaderViewBinderImplementation2.A02;
                                C2KN c2kn = C2KN.A0C;
                                C2KO c2ko = C2KO.A0x;
                                C24750yX.A0G(fbUserSession2, 0);
                                c22833AsR.A05(EnumC81693qi.A0g, null, c2kn, c2ko);
                            }

                            @Override // p000X.E9T
                            public void CSe() {
                            }
                        };
                        peopleYouMayKnowHeaderViewBinderImplementation.A09 = new C22832AsQ(peopleYouMayKnowHeaderViewBinderImplementation, 43);
                        peopleYouMayKnowHeaderViewBinderImplementation.A0B = new C22832AsQ(peopleYouMayKnowHeaderViewBinderImplementation, 45);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c44961yG.A0H = peopleYouMayKnowHeaderViewBinderImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A0v = obj;
                } catch (Exception e) {
                    c44961yG.A0v = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A0v != C1Y5.A03;
    }

    public static boolean A0K(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A0w == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.friending.pymkinboxviewbinders.hscrollitemviewbinder.PeopleYouMayKnowHscrollViewBinderImplementation");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, "com.facebook.messaging.friending.plugins.pymkinboxviewbinders.FriendingPymkinboxviewbindersKillSwitch");
                    if (boolA01 != null) {
                        zA00 = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC69433Fs.A00 != i || (bool = AbstractC69433Fs.A01) == null) ? AbstractC69433Fs.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c44961yG.A1B;
                        FbUserSession fbUserSession = c44961yG.A1F;
                        InterfaceC88804Cb interfaceC88804Cb = c44961yG.A1N;
                        C0X0 c0x0 = c44961yG.A1D;
                        C44791xx c44791xx = c44961yG.A1L;
                        C44751xt c44751xt = c44961yG.A1M;
                        InterfaceC875145m interfaceC875145m = c44961yG.A1J;
                        C18Q.A0J(1, context, fbUserSession, interfaceC88804Cb, c0x0);
                        C18O.A1P(c44751xt, 6, interfaceC875145m);
                        PeopleYouMayKnowHscrollViewBinderImplementation peopleYouMayKnowHscrollViewBinderImplementation = new PeopleYouMayKnowHscrollViewBinderImplementation();
                        peopleYouMayKnowHscrollViewBinderImplementation.A00 = context;
                        peopleYouMayKnowHscrollViewBinderImplementation.A02 = fbUserSession;
                        peopleYouMayKnowHscrollViewBinderImplementation.A0C = interfaceC88804Cb;
                        peopleYouMayKnowHscrollViewBinderImplementation.A01 = c0x0;
                        peopleYouMayKnowHscrollViewBinderImplementation.A0A = c44791xx;
                        peopleYouMayKnowHscrollViewBinderImplementation.A0B = c44751xt;
                        peopleYouMayKnowHscrollViewBinderImplementation.A03 = interfaceC875145m;
                        peopleYouMayKnowHscrollViewBinderImplementation.A04 = AbstractC29061Hl.A02(fbUserSession, 82500);
                        C271918d.A00(82508).get();
                        peopleYouMayKnowHscrollViewBinderImplementation.A07 = D0X.A00(context, c0x0, (C21D) C273418w.A0D(peopleYouMayKnowHscrollViewBinderImplementation.A04));
                        peopleYouMayKnowHscrollViewBinderImplementation.A06 = C273518x.A00(82512);
                        peopleYouMayKnowHscrollViewBinderImplementation.A08 = new C27518Cwa((C22833AsR) C273418w.A0D(peopleYouMayKnowHscrollViewBinderImplementation.A06), (C21D) C273418w.A0D(peopleYouMayKnowHscrollViewBinderImplementation.A04), "PYMK_MESSENGER_INBOX_ALL_COUNT");
                        peopleYouMayKnowHscrollViewBinderImplementation.A05 = C273318u.A00(82504);
                        peopleYouMayKnowHscrollViewBinderImplementation.A0D = new C22832AsQ(peopleYouMayKnowHscrollViewBinderImplementation, 47);
                        peopleYouMayKnowHscrollViewBinderImplementation.A0E = new E3Z(peopleYouMayKnowHscrollViewBinderImplementation, 5);
                        peopleYouMayKnowHscrollViewBinderImplementation.A09 = new C26894ClJ(peopleYouMayKnowHscrollViewBinderImplementation);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c44961yG.A0I = peopleYouMayKnowHscrollViewBinderImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A0w = obj;
                } catch (Exception e) {
                    c44961yG.A0w = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A0w != C1Y5.A03;
    }

    public static boolean A0L(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A0x == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.friending.pymkinboxviewbinders.itemviewbinder.PeopleYouMayKnowItemViewBinderImplementation");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, "com.facebook.messaging.friending.plugins.pymkinboxviewbinders.FriendingPymkinboxviewbindersKillSwitch");
                    if (boolA01 != null) {
                        zA00 = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC69433Fs.A00 != i || (bool = AbstractC69433Fs.A01) == null) ? AbstractC69433Fs.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c44961yG.A1B;
                        FbUserSession fbUserSession = c44961yG.A1F;
                        InterfaceC88804Cb interfaceC88804Cb = c44961yG.A1N;
                        C0X0 c0x0 = c44961yG.A1D;
                        C44791xx c44791xx = c44961yG.A1L;
                        C44751xt c44751xt = c44961yG.A1M;
                        C18Q.A0J(1, context, fbUserSession, interfaceC88804Cb, c0x0);
                        C24750yX.A0G(c44751xt, 6);
                        PeopleYouMayKnowItemViewBinderImplementation peopleYouMayKnowItemViewBinderImplementation = new PeopleYouMayKnowItemViewBinderImplementation();
                        peopleYouMayKnowItemViewBinderImplementation.A00 = context;
                        peopleYouMayKnowItemViewBinderImplementation.A02 = fbUserSession;
                        peopleYouMayKnowItemViewBinderImplementation.A0D = interfaceC88804Cb;
                        peopleYouMayKnowItemViewBinderImplementation.A01 = c0x0;
                        peopleYouMayKnowItemViewBinderImplementation.A0B = c44791xx;
                        peopleYouMayKnowItemViewBinderImplementation.A0C = c44751xt;
                        peopleYouMayKnowItemViewBinderImplementation.A03 = C273318u.A00(82508);
                        peopleYouMayKnowItemViewBinderImplementation.A04 = AbstractC29061Hl.A00(context, fbUserSession, 82500);
                        C273418w.A0G(peopleYouMayKnowItemViewBinderImplementation.A03);
                        peopleYouMayKnowItemViewBinderImplementation.A09 = D0X.A00(context, c0x0, (C21D) C273418w.A0D(peopleYouMayKnowItemViewBinderImplementation.A04));
                        peopleYouMayKnowItemViewBinderImplementation.A08 = C273518x.A00(82512);
                        peopleYouMayKnowItemViewBinderImplementation.A0A = new C27518Cwa((C22833AsR) C273418w.A0D(peopleYouMayKnowItemViewBinderImplementation.A08), (C21D) C273418w.A0D(peopleYouMayKnowItemViewBinderImplementation.A04), "pymk_messenger_inbox");
                        peopleYouMayKnowItemViewBinderImplementation.A05 = C273318u.A00(82504);
                        peopleYouMayKnowItemViewBinderImplementation.A07 = C273518x.A00(66943);
                        peopleYouMayKnowItemViewBinderImplementation.A06 = C273518x.A00(66945);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c44961yG.A0J = peopleYouMayKnowItemViewBinderImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A0x = obj;
                } catch (Exception e) {
                    c44961yG.A0x = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A0x != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0036 A[Catch: Exception -> 0x0060, all -> 0x0066, TryCatch #0 {Exception -> 0x0060, blocks: (B:43:0x0013, B:45:0x001b, B:55:0x0039, B:57:0x004e, B:58:0x005d, B:54:0x0036, B:46:0x0020, B:48:0x0026, B:50:0x002a, B:51:0x002f), top: B:72:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0M(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A0y == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.inboxsubtabs.subtabs.itemviewbinder.InboxSubtabsItemViewBinderImplementation");
            try {
                try {
                    Boolean boolBZU = c44961yG.A1H.BZU("com.facebook.messaging.inboxsubtabs.plugins.subtabs.InboxSubtabsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC36731iG.A00 != i || (bool = AbstractC36731iG.A01) == null) ? AbstractC36731iG.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c44961yG.A1F;
                        C24750yX.A0G(fbUserSession, 0);
                        if (((C35701gQ) C272118f.A01(163937)).A02(fbUserSession)) {
                            c44961yG.A0K = new InboxSubtabsItemViewBinderImplementation(fbUserSession, c44961yG.A1I, c44961yG.A1K, c44961yG.A1R);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c44961yG.A0y = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c44961yG.A0y = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c44961yG.A0y != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0055 A[Catch: Exception -> 0x005a, all -> 0x0060, TryCatch #1 {Exception -> 0x005a, blocks: (B:41:0x0012, B:43:0x0018, B:51:0x0032, B:53:0x003e, B:55:0x0050, B:57:0x0057, B:56:0x0055, B:44:0x001d, B:46:0x0023, B:48:0x0027, B:49:0x002c), top: B:69:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0N(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A0z == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.inboxsubtabs.subtabs.nullstateviewbinder.InboxSubtabsNullStateItemViewBinderImplementation");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, "com.facebook.messaging.inboxsubtabs.plugins.subtabs.InboxSubtabsKillSwitch");
                    if (boolA01 != null) {
                        zA00 = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC36731iG.A00 != i || (bool = AbstractC36731iG.A01) == null) ? AbstractC36731iG.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c44961yG.A1F;
                        if (C18P.A0R(fbUserSession).A01(fbUserSession)) {
                            C41681s6 c41681s6 = c44961yG.A1K;
                            C24750yX.A0G(c41681s6, 2);
                            InboxSubtabsNullStateItemViewBinderImplementation inboxSubtabsNullStateItemViewBinderImplementation = new InboxSubtabsNullStateItemViewBinderImplementation();
                            inboxSubtabsNullStateItemViewBinderImplementation.A00 = fbUserSession;
                            inboxSubtabsNullStateItemViewBinderImplementation.A01 = c41681s6;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c44961yG.A0L = inboxSubtabsNullStateItemViewBinderImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c44961yG.A0z = obj;
                    }
                } catch (Exception e) {
                    c44961yG.A0z = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A0z != C1Y5.A03;
    }

    public static boolean A0O(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A10 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.marketplace.folder.itemviewbinder.MarketplaceFolderItemViewBinderImplementation");
            try {
                try {
                    Boolean boolBZU = c44961yG.A1H.BZU("com.facebook.messaging.marketplace.plugins.folder.MarketplaceFolderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC78503kn.A00 != i || (bool = AbstractC78503kn.A01) == null) ? AbstractC78503kn.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c44961yG.A0M = new MarketplaceFolderItemViewBinderImplementation(c44961yG.A1F);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A10 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c44961yG.A10 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c44961yG.A10 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0056 A[Catch: Exception -> 0x005b, all -> 0x0061, TryCatch #1 {Exception -> 0x005b, blocks: (B:41:0x0012, B:43:0x0018, B:51:0x0032, B:53:0x0047, B:55:0x0051, B:57:0x0058, B:56:0x0056, B:44:0x001d, B:46:0x0023, B:48:0x0027, B:49:0x002c), top: B:69:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0P(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A11 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.msplit.conversationstarters.viewbinders.headerviewbinder.MSplitConversationStartersHeaderViewBinderImplementation");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, "com.facebook.messaging.msplit.plugins.conversationstarters.MsplitConversationstartersKillSwitch");
                    if (boolA01 != null) {
                        zA00 = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC37641jt.A00 != i || (bool = AbstractC37641jt.A01) == null) ? AbstractC37641jt.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c44961yG.A1F;
                        C24750yX.A0G(fbUserSession, 0);
                        if (((C37651ju) C272118f.A01(68039)).A01()) {
                            MSplitConversationStartersHeaderViewBinderImplementation mSplitConversationStartersHeaderViewBinderImplementation = new MSplitConversationStartersHeaderViewBinderImplementation();
                            mSplitConversationStartersHeaderViewBinderImplementation.A00 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c44961yG.A0N = mSplitConversationStartersHeaderViewBinderImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c44961yG.A11 = obj;
                    }
                } catch (Exception e) {
                    c44961yG.A11 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A11 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x007b A[Catch: Exception -> 0x0080, all -> 0x0086, TryCatch #0 {Exception -> 0x0080, blocks: (B:42:0x0012, B:44:0x0018, B:52:0x0032, B:54:0x0047, B:56:0x0076, B:58:0x007d, B:57:0x007b, B:45:0x001d, B:47:0x0023, B:49:0x0027, B:50:0x002c), top: B:70:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0Q(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A12 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.msplit.conversationstarters.viewbinders.itemviewbinder.MSplitConversationStartersThreadItemViewBinderImplementation");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, "com.facebook.messaging.msplit.plugins.conversationstarters.MsplitConversationstartersKillSwitch");
                    if (boolA01 != null) {
                        zA00 = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC37641jt.A00 != i || (bool = AbstractC37641jt.A01) == null) ? AbstractC37641jt.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c44961yG.A1F;
                        C24750yX.A0G(fbUserSession, 0);
                        if (((C37651ju) C272118f.A01(68039)).A01()) {
                            Context context = c44961yG.A1B;
                            LifecycleOwner lifecycleOwner = c44961yG.A1E;
                            InterfaceC88804Cb interfaceC88804Cb = c44961yG.A1N;
                            C18O.A1L(context, 1, lifecycleOwner);
                            C24750yX.A0G(interfaceC88804Cb, 4);
                            MSplitConversationStartersThreadItemViewBinderImplementation mSplitConversationStartersThreadItemViewBinderImplementation = new MSplitConversationStartersThreadItemViewBinderImplementation();
                            mSplitConversationStartersThreadItemViewBinderImplementation.A00 = context;
                            mSplitConversationStartersThreadItemViewBinderImplementation.A02 = fbUserSession;
                            mSplitConversationStartersThreadItemViewBinderImplementation.A01 = lifecycleOwner;
                            mSplitConversationStartersThreadItemViewBinderImplementation.A05 = interfaceC88804Cb;
                            mSplitConversationStartersThreadItemViewBinderImplementation.A04 = C27791Ba.A00(context, 65901);
                            mSplitConversationStartersThreadItemViewBinderImplementation.A03 = C273318u.A01(context, 82912);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c44961yG.A0O = mSplitConversationStartersThreadItemViewBinderImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c44961yG.A12 = obj;
                    }
                } catch (Exception e) {
                    c44961yG.A12 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A12 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0036 A[Catch: Exception -> 0x0054, all -> 0x005a, TryCatch #1 {Exception -> 0x0054, blocks: (B:42:0x0013, B:44:0x001b, B:54:0x0039, B:56:0x0047, B:57:0x0051, B:53:0x0036, B:45:0x0020, B:47:0x0026, B:49:0x002a, B:50:0x002f), top: B:71:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0R(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A13 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.nativepagereply.filters.filtersegmentedcontrolviewbinder.FilterSegmentedControlViewBinderImplementation");
            try {
                try {
                    Boolean boolBZU = c44961yG.A1H.BZU("com.facebook.messaging.nativepagereply.plugins.filters.BusinessInboxFiltersKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC36681iA.A00 != i || (bool = AbstractC36681iA.A01) == null) ? AbstractC36681iA.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c44961yG.A1F;
                        Context context = c44961yG.A1B;
                        if (C18P.A0S(fbUserSession).A06(fbUserSession)) {
                            c44961yG.A0P = A00(context, fbUserSession, c44961yG.A1K);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c44961yG.A13 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c44961yG.A13 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c44961yG.A13 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0033 A[Catch: Exception -> 0x00af, all -> 0x00b5, TryCatch #0 {Exception -> 0x00af, blocks: (B:41:0x0012, B:43:0x0018, B:53:0x0036, B:55:0x0051, B:56:0x00ac, B:52:0x0033, B:44:0x001d, B:46:0x0023, B:48:0x0027, B:49:0x002c), top: B:68:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0S(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A14 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.newfriendbump.inboxfolder.itemviewbinder.NewFriendBumpOverflowFolderItemViewBinderImplementation");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, "com.facebook.messaging.newfriendbump.plugins.inboxfolder.NewfriendbumpInboxfolderKillSwitch");
                    if (boolA01 != null) {
                        zA00 = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC69443Ft.A00 != i || (bool = AbstractC69443Ft.A01) == null) ? AbstractC69443Ft.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c44961yG.A1F;
                        C24750yX.A0G(fbUserSession, 0);
                        C272118f.A01(66945);
                        if (C18N.A1X(C1CO.A03(), 72341349642935107L)) {
                            C41681s6 c41681s6 = c44961yG.A1K;
                            C0X0 c0x0 = c44961yG.A1D;
                            Context context = c44961yG.A1B;
                            InterfaceC88804Cb interfaceC88804Cb = c44961yG.A1N;
                            CallerContext callerContext = c44961yG.A1G;
                            AbstractC90674Kz abstractC90674Kz = c44961yG.A1I;
                            String str = c44961yG.A1Q;
                            AbstractC10740Re abstractC10740Re = c44961yG.A1C;
                            C24750yX.A0G(c41681s6, 1);
                            C24750yX.A0J(c0x0, context);
                            C18O.A1O(interfaceC88804Cb, 5, callerContext);
                            C24750yX.A0G(abstractC90674Kz, 7);
                            C24750yX.A0G(str, 8);
                            NewFriendBumpOverflowFolderItemViewBinderImplementation newFriendBumpOverflowFolderItemViewBinderImplementation = new NewFriendBumpOverflowFolderItemViewBinderImplementation();
                            newFriendBumpOverflowFolderItemViewBinderImplementation.A06 = c41681s6;
                            newFriendBumpOverflowFolderItemViewBinderImplementation.A02 = c0x0;
                            newFriendBumpOverflowFolderItemViewBinderImplementation.A00 = context;
                            newFriendBumpOverflowFolderItemViewBinderImplementation.A03 = fbUserSession;
                            newFriendBumpOverflowFolderItemViewBinderImplementation.A07 = interfaceC88804Cb;
                            newFriendBumpOverflowFolderItemViewBinderImplementation.A04 = callerContext;
                            newFriendBumpOverflowFolderItemViewBinderImplementation.A05 = abstractC90674Kz;
                            newFriendBumpOverflowFolderItemViewBinderImplementation.A01 = abstractC10740Re;
                            newFriendBumpOverflowFolderItemViewBinderImplementation.A08 = ((C4M7) C271918d.A00(32961).get()).A02(c41681s6.A0C, abstractC10740Re, c0x0, fbUserSession, callerContext, str);
                            newFriendBumpOverflowFolderItemViewBinderImplementation.A09 = new C71753Rk(newFriendBumpOverflowFolderItemViewBinderImplementation, 0);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c44961yG.A0Q = newFriendBumpOverflowFolderItemViewBinderImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c44961yG.A14 = obj;
                    }
                } catch (Exception e) {
                    c44961yG.A14 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A14 != C1Y5.A03;
    }

    public static boolean A0T(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A15 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            String strA00 = AbstractC165597oP.A00(90);
            c1ye.A02("messaging.publicchats.suggestedpublicchannels.viewbinder.header.SuggestedPublicChannelsHeaderViewBinderImplementation");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, strA00);
                    if (boolA01 != null) {
                        zA00 = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156897Wy.A00 != i || (bool = AbstractC156897Wy.A01) == null) ? AbstractC156897Wy.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C41681s6 c41681s6 = c44961yG.A1K;
                        InterfaceC875145m interfaceC875145m = c44961yG.A1J;
                        FbUserSession fbUserSession = c44961yG.A1F;
                        C24750yX.A0G(c41681s6, 1);
                        C24750yX.A0J(interfaceC875145m, fbUserSession);
                        SuggestedPublicChannelsHeaderViewBinderImplementation suggestedPublicChannelsHeaderViewBinderImplementation = new SuggestedPublicChannelsHeaderViewBinderImplementation();
                        suggestedPublicChannelsHeaderViewBinderImplementation.A02 = c41681s6;
                        suggestedPublicChannelsHeaderViewBinderImplementation.A01 = interfaceC875145m;
                        suggestedPublicChannelsHeaderViewBinderImplementation.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c44961yG.A0R = suggestedPublicChannelsHeaderViewBinderImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A15 = obj;
                } catch (Exception e) {
                    c44961yG.A15 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A15 != C1Y5.A03;
    }

    public static boolean A0U(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A16 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            String strA00 = AbstractC165597oP.A00(90);
            c1ye.A02("messaging.publicchats.suggestedpublicchannels.viewbinder.threaditem.SuggestedPublicChannelsThreadItemViewBinderImplementation");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, strA00);
                    if (boolA01 != null) {
                        zA00 = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156897Wy.A00 != i || (bool = AbstractC156897Wy.A01) == null) ? AbstractC156897Wy.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c44961yG.A1B;
                        FbUserSession fbUserSession = c44961yG.A1F;
                        C24750yX.A0H(context, 1, fbUserSession);
                        SuggestedPublicChannelsThreadItemViewBinderImplementation suggestedPublicChannelsThreadItemViewBinderImplementation = new SuggestedPublicChannelsThreadItemViewBinderImplementation();
                        suggestedPublicChannelsThreadItemViewBinderImplementation.A00 = context;
                        suggestedPublicChannelsThreadItemViewBinderImplementation.A01 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c44961yG.A0d = suggestedPublicChannelsThreadItemViewBinderImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A16 = obj;
                } catch (Exception e) {
                    c44961yG.A16 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A16 != C1Y5.A03;
    }

    public static boolean A0V(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A17 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.publicchats.threadlist.leftnav.nullstateviewbinder.PublicChannelInvitesNullStateViewBinderImplementation");
            try {
                try {
                    Boolean boolA01 = A01(c44961yG, "com.facebook.messaging.publicchats.plugins.threadlist.PublicchatsThreadlistKillSwitch");
                    if (boolA01 != null) {
                        zA00 = boolA01.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C2VE.A00 != i || (bool = C2VE.A01) == null) ? C2VE.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c44961yG.A1F;
                        C24750yX.A0G(fbUserSession, 1);
                        PublicChannelInvitesNullStateViewBinderImplementation publicChannelInvitesNullStateViewBinderImplementation = new PublicChannelInvitesNullStateViewBinderImplementation();
                        publicChannelInvitesNullStateViewBinderImplementation.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c44961yG.A0S = publicChannelInvitesNullStateViewBinderImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A17 = obj;
                } catch (Exception e) {
                    c44961yG.A17 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c44961yG.A17 != C1Y5.A03;
    }

    public static boolean A0W(C44961yG c44961yG) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c44961yG.A18 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.support.inboxfolder.itemviewbinder.SupportInboxFolderItemViewBinderImpl");
            try {
                try {
                    Boolean boolBZU = c44961yG.A1H.BZU("com.facebook.messaging.support.plugins.inboxfolder.SupportInboxfolderKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC120395lt.A00;
                        if (i2 != i || (bool = AbstractC120395lt.A01) == null) {
                            if (AbstractC120395lt.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.support.inboxfolder.SupportInboxfolderKillSwitch");
                                try {
                                    try {
                                        AbstractC120395lt.A01 = true;
                                        AbstractC120395lt.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC120395lt.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        C41681s6 c41681s6 = c44961yG.A1K;
                        c44961yG.A0T = new SupportInboxFolderItemViewBinderImpl(c44961yG.A1C, c44961yG.A1D, c44961yG.A1F, c44961yG.A1G, c44961yG.A1I, c41681s6, c44961yG.A1N, c44961yG.A1Q);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A18 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c44961yG.A18 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c44961yG.A18 != C1Y5.A03;
    }

    public static boolean A0X(C44961yG c44961yG) {
        boolean zBooleanValue;
        Object obj;
        if (c44961yG.A19 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.threadlist.messengerui.itemviewbinder.threaditem.ThreadItemComponentPlugin");
            try {
                try {
                    Boolean boolBZU = c44961yG.A1H.BZU("com.facebook.messaging.threadlist.plugins.messengerui.ThreadlistMessengeruiKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C2QX.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C2QX.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        C41681s6 c41681s6 = c44961yG.A1K;
                        C0X0 c0x0 = c44961yG.A1D;
                        LifecycleOwner lifecycleOwner = c44961yG.A1E;
                        InterfaceC875145m interfaceC875145m = c44961yG.A1J;
                        C44751xt c44751xt = c44961yG.A1M;
                        InterfaceC88804Cb interfaceC88804Cb = c44961yG.A1N;
                        CallerContext callerContext = c44961yG.A1G;
                        String str = c44961yG.A1Q;
                        c44961yG.A0U = new ThreadItemComponentPlugin(c44961yG.A1C, c0x0, lifecycleOwner, c44961yG.A1F, callerContext, c44961yG.A1I, interfaceC875145m, c41681s6, c44751xt, interfaceC88804Cb, str);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A19 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c44961yG.A19 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c44961yG.A19 != C1Y5.A03;
    }

    public static boolean A0Y(C44961yG c44961yG) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c44961yG.A1A == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A02("messaging.wellbeing.unknowncontact.messagerequests.inboxfolder.itemviewbinder.MessageRequestInboxFolderItemViewBinderImpl");
            try {
                try {
                    Boolean boolBZU = c44961yG.A1H.BZU("com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.inboxfolder.WellbeingUnknowncontactMessagerequestsInboxfolderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC77753jL.A00 != i || (bool = AbstractC77753jL.A01) == null) ? AbstractC77753jL.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C41681s6 c41681s6 = c44961yG.A1K;
                        c44961yG.A0V = new MessageRequestInboxFolderItemViewBinderImpl(c44961yG.A1C, c44961yG.A1D, c44961yG.A1F, c44961yG.A1G, c44961yG.A1I, c41681s6, c44961yG.A1N, c44961yG.A1Q);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44961yG.A1A = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c44961yG.A1A = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c44961yG.A1A != C1Y5.A03;
    }
}
