package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.adminactivitylogrow.AdminActivityLogRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.admodreview.memberreportsrow.MemberReportsRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.communityeventsrow.CommunityEventsRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.communityinvitelinkrow.CommunityInviteLinkRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.communitymembersrow.CommunityMembersRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.communitynotificationsrow.CommunityNotificationsRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.organizecommunityrow.OrganizeCommunityRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberrequest.communitymemberrequestsettingsrow.CommunityMemberRequestSettingsRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.suggestedchatrequest.suggestedchatrequestsettingsrow.SuggestedChatRequestSettingsRowImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gew, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34765Gew implements HQT {
    public int A00;
    public Context A01;
    public C0X0 A02;
    public FbUserSession A03;
    public C4H2 A04;
    public ThreadKey A05;
    public ThreadSummary A06;
    public C1YE A07;
    public HRZ A08;
    public InterfaceC30126E9m A09;
    public HPU A0A;
    public InterfaceC30127E9n A0B;
    public MigColorScheme A0C;
    public User A0D;
    public Capabilities A0E;
    public C33901cz A0F;
    public C31759Es8 A0G;
    public ImmutableList A0H;
    public AdminActivityLogRowImplementation A0I;
    public MemberReportsRowImplementation A0J;
    public CommunityEventsRowImplementation A0K;
    public CommunityInviteLinkRowImplementation A0L;
    public CommunityMembersRowImplementation A0M;
    public CommunityNotificationsRowImplementation A0N;
    public OrganizeCommunityRowImplementation A0O;
    public CommunityMemberRequestSettingsRowImplementation A0P;
    public SuggestedChatRequestSettingsRowImplementation A0Q;
    public Object A0R;
    public Object A0S;
    public Object A0T;
    public Object A0U;
    public Object A0V;
    public Object A0W;
    public Object A0X;
    public Object A0Y;
    public Object A0Z;
    public String[] A0a;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0070 A[Catch: Exception -> 0x0075, all -> 0x007b, TryCatch #1 {Exception -> 0x0075, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x003c, B:16:0x0051, B:18:0x0072, B:17:0x0070, B:10:0x0021), top: B:30:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.communitymessaging.communityinfo.adminactivitylogrow.AdminActivityLogRowImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communityinfo.CommunitymessagingCommunityinfoKillSwitch")) == null) ? AbstractC33572Frq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        C33901cz c33901cz = this.A0F;
                        int iA04 = AbstractC93754aD.A04(fbUserSession, c33901cz, 1);
                        Community community = (Community) c33901cz.A02(null, Community.class);
                        if (community == null || !((C52712Wn) C1C7.A02(null, fbUserSession, 67855)).A00(77, AbstractC22357AkI.A0B(community))) {
                            obj = C1Y5.A03;
                        } else {
                            C24750yX.A0G(context, iA04);
                            AdminActivityLogRowImplementation adminActivityLogRowImplementation = new AdminActivityLogRowImplementation();
                            adminActivityLogRowImplementation.A01 = fbUserSession;
                            adminActivityLogRowImplementation.A00 = context;
                            adminActivityLogRowImplementation.A03 = c33901cz;
                            adminActivityLogRowImplementation.A02 = C273318u.A00(100288);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0I = adminActivityLogRowImplementation;
                            obj = C1Y5.A02;
                        }
                        this.A0R = obj;
                    }
                } catch (Exception e) {
                    this.A0R = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0R != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007a A[Catch: Exception -> 0x0084, all -> 0x008a, TRY_ENTER, TryCatch #1 {Exception -> 0x0084, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:15:0x0040, B:17:0x0046, B:19:0x0063, B:22:0x007d, B:23:0x0081, B:21:0x007a, B:10:0x0021), top: B:35:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Object obj;
        Boolean boolBZU;
        if (this.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.communitymessaging.communityinfo.admodreview.memberreportsrow.MemberReportsRowImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communityinfo.CommunitymessagingCommunityinfoKillSwitch")) == null) ? AbstractC33572Frq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A06;
                        C33901cz c33901cz = this.A0F;
                        FbUserSession fbUserSession = this.A03;
                        AbstractC93764aE.A0j(0, context, c33901cz, fbUserSession);
                        Community community = (Community) c33901cz.A02(null, Community.class);
                        if (threadSummary == null || community == null || threadSummary.A0c != EnumC28011By.A0E) {
                            obj = C1Y5.A03;
                            this.A0S = obj;
                        } else {
                            long jA08 = ECF.A08(threadSummary);
                            String str = community.A0T;
                            C24750yX.A0C(str);
                            Long.parseLong(str);
                            if (((C52712Wn) C1C7.A02(null, fbUserSession, 67855)).A00(93, jA08)) {
                                MemberReportsRowImplementation memberReportsRowImplementation = new MemberReportsRowImplementation();
                                memberReportsRowImplementation.A01 = fbUserSession;
                                memberReportsRowImplementation.A00 = context;
                                memberReportsRowImplementation.A03 = threadSummary;
                                memberReportsRowImplementation.A04 = c33901cz;
                                memberReportsRowImplementation.A02 = AbstractC22354AkF.A0S();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0J = memberReportsRowImplementation;
                                obj = C1Y5.A02;
                            }
                            this.A0S = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0S = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0S != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0090 A[Catch: Exception -> 0x0095, all -> 0x009b, TryCatch #1 {Exception -> 0x0095, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:16:0x0036, B:18:0x003a, B:19:0x003e, B:21:0x004b, B:22:0x004d, B:26:0x0055, B:29:0x006b, B:31:0x007a, B:33:0x0089, B:37:0x0092, B:35:0x008f, B:36:0x0090, B:10:0x0021), top: B:49:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Object obj;
        ThreadKey threadKey;
        Boolean boolBZU;
        if (this.A0T == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.communitymessaging.communityinfo.communityeventsrow.CommunityEventsRowImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communityinfo.CommunitymessagingCommunityinfoKillSwitch")) == null) ? AbstractC33572Frq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A06;
                        FbUserSession fbUserSession = this.A03;
                        C33901cz c33901cz = this.A0F;
                        C24750yX.A0H(fbUserSession, 1, c33901cz);
                        Long lA0j = (threadSummary == null || (threadKey = threadSummary.A0i) == null) ? null : AbstractC165617oR.A0j(threadKey);
                        Community community = (Community) c33901cz.A02(null, Community.class);
                        if ((threadSummary != null ? threadSummary.A0c : null) != EnumC28011By.A0E || lA0j == null || community == null) {
                            obj = C1Y5.A03;
                            this.A0T = obj;
                        } else {
                            long jA09 = AbstractC22358AkJ.A09(community);
                            String str = community.A0U;
                            C24750yX.A0C(str);
                            if (C1289065j.A01(C18O.A0c(str), jA09)) {
                                C272118f.A01(82554);
                                if (C18N.A1X(C1CO.A08(), 36320283567472811L)) {
                                    Context context = this.A01;
                                    C24750yX.A0G(context, 1);
                                    CommunityEventsRowImplementation communityEventsRowImplementation = new CommunityEventsRowImplementation();
                                    communityEventsRowImplementation.A00 = context;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    this.A0K = communityEventsRowImplementation;
                                    obj = C1Y5.A02;
                                }
                                this.A0T = obj;
                            }
                        }
                    }
                } catch (Exception e) {
                    this.A0T = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0T != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050 A[Catch: Exception -> 0x008b, all -> 0x0091, TryCatch #1 {Exception -> 0x008b, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:16:0x0036, B:18:0x003a, B:19:0x003e, B:21:0x0047, B:22:0x0049, B:27:0x0053, B:29:0x0065, B:31:0x0072, B:32:0x0088, B:26:0x0050, B:10:0x0021), top: B:44:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        Object obj;
        ThreadKey threadKey;
        Boolean boolBZU;
        if (this.A0U == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.communitymessaging.communityinfo.communityinvitelinkrow.CommunityInviteLinkRowImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communityinfo.CommunitymessagingCommunityinfoKillSwitch")) == null) ? AbstractC33572Frq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A06;
                        FbUserSession fbUserSession = this.A03;
                        Context context = this.A01;
                        C24750yX.A0G(fbUserSession, 1);
                        Long lA0j = (threadSummary == null || (threadKey = threadSummary.A0i) == null) ? null : AbstractC165617oR.A0j(threadKey);
                        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67855);
                        if ((threadSummary != null ? threadSummary.A0c : null) == EnumC28011By.A0E && lA0j != null && ((C52712Wn) c29931LmA0L.get()).A00(13, lA0j.longValue())) {
                            HeterogeneousMap heterogeneousMapB06 = threadSummary.B06();
                            C24750yX.A0C(heterogeneousMapB06);
                            if (!AbstractC68783Db.A00(heterogeneousMapB06)) {
                                C24750yX.A0G(context, 3);
                                CommunityInviteLinkRowImplementation communityInviteLinkRowImplementation = new CommunityInviteLinkRowImplementation();
                                communityInviteLinkRowImplementation.A02 = threadSummary;
                                communityInviteLinkRowImplementation.A01 = fbUserSession;
                                communityInviteLinkRowImplementation.A00 = context;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0L = communityInviteLinkRowImplementation;
                                obj = C1Y5.A02;
                            }
                            this.A0U = obj;
                        } else {
                            obj = C1Y5.A03;
                            this.A0U = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0U = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0U != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0059 A[Catch: Exception -> 0x0063, all -> 0x0069, TRY_ENTER, TryCatch #1 {Exception -> 0x0063, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:16:0x0033, B:17:0x0035, B:19:0x0039, B:21:0x0041, B:24:0x005c, B:25:0x0060, B:23:0x0059, B:10:0x0021), top: B:37:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        Object obj;
        Boolean boolBZU;
        if (this.A0V == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.communitymessaging.communityinfo.communitymembersrow.CommunityMembersRowImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communityinfo.CommunitymessagingCommunityinfoKillSwitch")) == null) ? AbstractC33572Frq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A06;
                        C33901cz c33901cz = this.A0F;
                        C24750yX.A0G(c33901cz, 1);
                        if ((threadSummary != null ? threadSummary.A0c : null) != EnumC28011By.A0E || c33901cz.A01(Community.class) == null) {
                            obj = C1Y5.A03;
                        } else {
                            Context context = this.A01;
                            FbUserSession fbUserSession = this.A03;
                            C18O.A1M(context, 1, fbUserSession);
                            CommunityMembersRowImplementation communityMembersRowImplementation = new CommunityMembersRowImplementation();
                            communityMembersRowImplementation.A00 = context;
                            communityMembersRowImplementation.A02 = threadSummary;
                            communityMembersRowImplementation.A03 = c33901cz;
                            communityMembersRowImplementation.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0M = communityMembersRowImplementation;
                            obj = C1Y5.A02;
                        }
                        this.A0V = obj;
                    }
                } catch (Exception e) {
                    this.A0V = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0V != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0052 A[Catch: Exception -> 0x0057, all -> 0x005d, TryCatch #0 {Exception -> 0x0057, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x002b, B:15:0x002d, B:17:0x0031, B:20:0x004d, B:22:0x0054, B:21:0x0052, B:10:0x0021), top: B:34:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        Object obj;
        Boolean boolBZU;
        if (this.A0W == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.communitymessaging.communityinfo.communitynotificationsrow.CommunityNotificationsRowImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communityinfo.CommunitymessagingCommunityinfoKillSwitch")) == null) ? AbstractC33572Frq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A06;
                        if ((threadSummary != null ? threadSummary.A0c : null) == EnumC28011By.A0E) {
                            FbUserSession fbUserSession = this.A03;
                            Context context = this.A01;
                            C33901cz c33901cz = this.A0F;
                            AbstractC165637oT.A11(1, fbUserSession, context, c33901cz);
                            CommunityNotificationsRowImplementation communityNotificationsRowImplementation = new CommunityNotificationsRowImplementation();
                            communityNotificationsRowImplementation.A01 = fbUserSession;
                            communityNotificationsRowImplementation.A00 = context;
                            communityNotificationsRowImplementation.A02 = threadSummary;
                            communityNotificationsRowImplementation.A03 = c33901cz;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0N = communityNotificationsRowImplementation;
                            obj = C1Y5.A02;
                        }
                        this.A0W = obj;
                    } else {
                        obj = C1Y5.A03;
                        this.A0W = obj;
                    }
                } catch (Exception e) {
                    this.A0W = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0W != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0085 A[Catch: Exception -> 0x008f, all -> 0x0095, TRY_ENTER, TryCatch #0 {Exception -> 0x008f, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x0034, B:16:0x0038, B:18:0x004d, B:19:0x0051, B:21:0x0057, B:23:0x0065, B:27:0x0070, B:30:0x0088, B:31:0x008c, B:29:0x0085, B:10:0x0021), top: B:43:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        Object obj;
        ThreadKey threadKey;
        Boolean boolBZU;
        if (this.A0X == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.communitymessaging.communityinfo.organizecommunityrow.OrganizeCommunityRowImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communityinfo.CommunitymessagingCommunityinfoKillSwitch")) == null) ? AbstractC33572Frq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        ThreadSummary threadSummary = this.A06;
                        C33901cz c33901cz = this.A0F;
                        C18O.A1L(fbUserSession, 1, c33901cz);
                        if (threadSummary == null || (threadKey = threadSummary.A0i) == null) {
                            obj = C1Y5.A03;
                            this.A0X = obj;
                        } else {
                            long jA0w = threadKey.A0w();
                            C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67855);
                            Community community = (Community) c33901cz.A01(Community.class);
                            boolean zA00 = community != null ? AbstractC26328Cbf.A00(community) : false;
                            if (threadSummary.A0c == EnumC28011By.A0E && ((C52712Wn) c29931LmA0L.get()).A00(10, jA0w) && c33901cz.A01(Community.class) != null && !zA00) {
                                C24750yX.A0G(context, 2);
                                OrganizeCommunityRowImplementation organizeCommunityRowImplementation = new OrganizeCommunityRowImplementation();
                                organizeCommunityRowImplementation.A01 = fbUserSession;
                                organizeCommunityRowImplementation.A00 = context;
                                organizeCommunityRowImplementation.A02 = threadSummary;
                                organizeCommunityRowImplementation.A03 = c33901cz;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0O = organizeCommunityRowImplementation;
                                obj = C1Y5.A02;
                            }
                            this.A0X = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0X = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0X != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0097 A[Catch: Exception -> 0x00a1, all -> 0x00a7, TRY_ENTER, TryCatch #1 {Exception -> 0x00a1, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:22:0x0059, B:23:0x005b, B:25:0x005f, B:27:0x0071, B:30:0x009a, B:31:0x009e, B:29:0x0097, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:43:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A07() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0Y == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(17);
            c1ye.A02("messaging.communitymessaging.memberrequest.communitymemberrequestsettingsrow.CommunityMemberRequestSettingsRowImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26684Chs.A00 != i || (bool = AbstractC26684Chs.A01) == null) ? AbstractC26684Chs.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = this.A06;
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        C33901cz c33901cz = this.A0F;
                        AbstractC93764aE.A0j(1, context, fbUserSession, c33901cz);
                        C273418w c273418wA00 = AbstractC29061Hl.A00(context, fbUserSession, 67855);
                        if (c33901cz.A01(Community.class) == null) {
                            obj = C1Y5.A03;
                            this.A0Y = obj;
                        } else {
                            if ((threadSummary != null ? threadSummary.A0c : null) == EnumC28011By.A0E && ((C52712Wn) C273418w.A0D(c273418wA00)).A00(49, ECF.A08(threadSummary))) {
                                ThreadKey threadKey = this.A05;
                                C24750yX.A0G(threadKey, 2);
                                CommunityMemberRequestSettingsRowImplementation communityMemberRequestSettingsRowImplementation = new CommunityMemberRequestSettingsRowImplementation();
                                communityMemberRequestSettingsRowImplementation.A00 = context;
                                communityMemberRequestSettingsRowImplementation.A04 = threadKey;
                                communityMemberRequestSettingsRowImplementation.A05 = c33901cz;
                                communityMemberRequestSettingsRowImplementation.A01 = fbUserSession;
                                communityMemberRequestSettingsRowImplementation.A02 = AbstractC22354AkF.A0S();
                                communityMemberRequestSettingsRowImplementation.A03 = C273518x.A00(83061);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0P = communityMemberRequestSettingsRowImplementation;
                                obj = C1Y5.A02;
                            }
                            this.A0Y = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0Y = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0Y != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008c A[Catch: Exception -> 0x009d, all -> 0x00a3, TRY_ENTER, TryCatch #1 {Exception -> 0x009d, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:23:0x0051, B:25:0x0066, B:27:0x0078, B:30:0x008f, B:31:0x0093, B:29:0x008c, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030, B:21:0x0049, B:18:0x0036, B:20:0x0046, B:35:0x0099, B:36:0x009c), top: B:48:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A08() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0Z == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.communitymessaging.suggestedchatrequest.suggestedchatrequestsettingsrow.SuggestedChatRequestSettingsRowImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.suggestedchatrequest.CommunitymessagingSuggestedchatrequestKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = FRC.A00;
                        if (i2 != i || (bool = FRC.A01) == null) {
                            if (FRC.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.communitymessaging.suggestedchatrequest.CommunitymessagingSuggestedchatrequestKillSwitch");
                                try {
                                    try {
                                        FRC.A01 = true;
                                        FRC.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = FRC.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        ThreadSummary threadSummary = this.A06;
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        C33901cz c33901cz = this.A0F;
                        C24750yX.A0G(fbUserSession, 2);
                        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67855);
                        if (threadSummary == null || !((C52712Wn) c29931LmA0L.get()).A00(82, ECF.A08(threadSummary))) {
                            obj = C1Y5.A03;
                        } else {
                            C18O.A1L(context, 1, c33901cz);
                            SuggestedChatRequestSettingsRowImplementation suggestedChatRequestSettingsRowImplementation = new SuggestedChatRequestSettingsRowImplementation();
                            suggestedChatRequestSettingsRowImplementation.A00 = context;
                            suggestedChatRequestSettingsRowImplementation.A02 = threadSummary;
                            suggestedChatRequestSettingsRowImplementation.A03 = c33901cz;
                            suggestedChatRequestSettingsRowImplementation.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0Q = suggestedChatRequestSettingsRowImplementation;
                            obj = C1Y5.A02;
                        }
                        this.A0Z = obj;
                    }
                } catch (Exception e2) {
                    this.A0Z = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0Z != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0a;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A04() ? 1 : 0);
            int i3 = A1N;
            if (A02()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A07()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A01()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A08()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A00()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A06()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A03()) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (A05()) {
                i10 = i9 + 1;
            }
            this.A00 = i10;
            i2 = i10;
        }
        String[] strArr2 = new String[i2];
        int i11 = 0;
        if (A04()) {
            strArr2[0] = "community_members_row";
            i11 = 1;
        }
        if (A02()) {
            strArr2[i11] = "community_events_row";
            i11++;
        }
        if (A07()) {
            strArr2[i11] = "member_requests_row";
            i11++;
        }
        if (A01()) {
            strArr2[i11] = "member_reports_row";
            i11++;
        }
        if (A08()) {
            strArr2[i11] = "chat_requests_row";
            i11++;
        }
        if (A00()) {
            strArr2[i11] = "admin_activity_log";
            i11++;
        }
        if (A06()) {
            strArr2[i11] = "organize_community_row";
            i11++;
        }
        if (A03()) {
            strArr2[i11] = "community_invite_link_row";
            i11++;
        }
        if (A05()) {
            strArr2[i11] = "community_notifications_row";
        }
        this.A0a = strArr2;
        return strArr2;
    }

    @Override // p000X.HQT
    public HO0 BBK(String str) {
        C35533Gtw c35533GtwA01;
        long j;
        String string;
        String str2;
        String str3;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        c1ye.A05("messaging.threadsettings.row.RowInterfaceSpec", "getRow");
        try {
            try {
                try {
                    if (str.equals("community_members_row") && A04()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.communityinfo.communitymembersrow.CommunityMembersRowImplementation", "getRow");
                        CommunityMembersRowImplementation communityMembersRowImplementation = this.A0M;
                        GS9 gs9A00 = GS9.A00();
                        GS9.A01(communityMembersRowImplementation.A00, gs9A00, 2132032746);
                        gs9A00.A02 = FND.A1I;
                        gs9A00.A00 = 1609793788L;
                        GS9.A02(EnumC34141dR.A1n, null, gs9A00);
                        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A47, null, null);
                        c35533GtwA01 = C35533Gtw.A00(new DFG(communityMembersRowImplementation, 69), gs9A00);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("community_events_row") && A02()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.communityinfo.communityeventsrow.CommunityEventsRowImplementation", "getRow");
                        CommunityEventsRowImplementation communityEventsRowImplementation = this.A0K;
                        GS9 gs9A002 = GS9.A00();
                        GS9.A01(communityEventsRowImplementation.A00, gs9A002, 2132020387);
                        gs9A002.A02 = FND.A0i;
                        gs9A002.A00 = -1658956278L;
                        gs9A002.A05 = new GL2(null, null, EnumC34131dQ.A1T, null, null);
                        c35533GtwA01 = C35533Gtw.A00(ViewOnClickListenerC34503Gab.A00, gs9A002);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("member_requests_row") && A07()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.memberrequest.communitymemberrequestsettingsrow.CommunityMemberRequestSettingsRowImplementation", "getRow");
                        CommunityMemberRequestSettingsRowImplementation communityMemberRequestSettingsRowImplementation = this.A0P;
                        Object objA02 = communityMemberRequestSettingsRowImplementation.A05.A02(null, Community.class);
                        if (objA02 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        Community community = (Community) objA02;
                        GS9 gs9A003 = GS9.A00();
                        Context context = communityMemberRequestSettingsRowImplementation.A00;
                        GS9.A01(context, gs9A003, 2132025480);
                        gs9A003.A02 = FND.A1e;
                        gs9A003.A00 = -84985251L;
                        gs9A003.A0D = (community.A0B <= 0 || ((C27618Cyj) C273418w.A0D(communityMemberRequestSettingsRowImplementation.A03)).A00(communityMemberRequestSettingsRowImplementation.A01, AbstractC22358AkJ.A09(community))) ? null : context.getString(2132025479);
                        if (CommunityMemberRequestSettingsRowImplementation.A00(communityMemberRequestSettingsRowImplementation) <= 0 || !((C27618Cyj) C273418w.A0D(communityMemberRequestSettingsRowImplementation.A03)).A00(communityMemberRequestSettingsRowImplementation.A01, AbstractC22358AkJ.A09(community))) {
                            GS9.A02(EnumC34141dR.A1g, null, gs9A003);
                        } else {
                            String strValueOf = String.valueOf(CommunityMemberRequestSettingsRowImplementation.A00(communityMemberRequestSettingsRowImplementation));
                            C2N6.A07(strValueOf, "text");
                            gs9A003.A06 = new GCZ(null, null, strValueOf);
                        }
                        gs9A003.A05 = new GL2(null, null, EnumC34131dQ.A3q, null, null);
                        c35533GtwA01 = C35533Gtw.A00(new DFI(community, communityMemberRequestSettingsRowImplementation, 19), gs9A003);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("member_reports_row") && A01()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.communityinfo.admodreview.memberreportsrow.MemberReportsRowImplementation", "getRow");
                        MemberReportsRowImplementation memberReportsRowImplementation = this.A0J;
                        Object objA022 = memberReportsRowImplementation.A04.A02(null, Community.class);
                        if (objA022 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        Community community2 = (Community) objA022;
                        int i = community2.A09;
                        if (i > 0) {
                            AbstractC22357AkI.A0S(memberReportsRowImplementation.A02).A02(new CommunityMessagingLoggerModel(null, Pj8.A0U, null, community2.A0T, null, null, null, "channel_list", "review_queue_badge_rendered", null, null, null));
                        }
                        String strA0t = C18N.A0t(memberReportsRowImplementation.A00, 2132020530);
                        String strValueOf2 = i > 0 ? i > 99 ? "99+" : String.valueOf(i) : null;
                        GS9 gs9A004 = GS9.A00();
                        gs9A004.A05(strA0t);
                        gs9A004.A02 = FND.A1d;
                        gs9A004.A00 = MemberReportsRowImplementation.A05;
                        gs9A004.A06 = strValueOf2 != null ? new GCZ(null, null, strValueOf2) : null;
                        gs9A004.A05 = new GL2(null, null, EnumC34131dQ.A2x, null, null);
                        c35533GtwA01 = C35533Gtw.A02(gs9A004, community2, memberReportsRowImplementation, 14);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("chat_requests_row") && A08()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.suggestedchatrequest.suggestedchatrequestsettingsrow.SuggestedChatRequestSettingsRowImplementation", "getRow");
                        SuggestedChatRequestSettingsRowImplementation suggestedChatRequestSettingsRowImplementation = this.A0Q;
                        Community community3 = (Community) suggestedChatRequestSettingsRowImplementation.A03.A02(null, Community.class);
                        boolean z = false;
                        if (community3 != null && community3.A0A > 0) {
                            z = true;
                        }
                        GS9 gs9A005 = GS9.A00();
                        Context context2 = suggestedChatRequestSettingsRowImplementation.A00;
                        GS9.A01(context2, gs9A005, 2132020026);
                        gs9A005.A02 = FND.A0f;
                        gs9A005.A00 = SuggestedChatRequestSettingsRowImplementation.A04;
                        if (z) {
                            Community community4 = (Community) suggestedChatRequestSettingsRowImplementation.A03.A02(null, Community.class);
                            C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                            Integer numValueOf = null;
                            if (community4 != null) {
                                str2 = community4.A0U;
                                str3 = community4.A0T;
                                numValueOf = Integer.valueOf(community4.A0A);
                            } else {
                                str2 = null;
                                str3 = null;
                            }
                            c22724AqUA0a.A02(new CommunityMessagingLoggerModel(null, null, str2, str3, null, null, "chat_suggestion_badge", "community_settings", AbstractC22351AkC.A00(466), "messenger", null, C18O.A0x("badge_count", String.valueOf(numValueOf))));
                            string = context2.getString(2132020025);
                        } else {
                            string = null;
                        }
                        gs9A005.A0D = string;
                        gs9A005.A05 = new GL2(null, null, EnumC34131dQ.A52, null, null);
                        c35533GtwA01 = C35533Gtw.A02(gs9A005, community3, suggestedChatRequestSettingsRowImplementation, 17);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("admin_activity_log") && A00()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.communityinfo.adminactivitylogrow.AdminActivityLogRowImplementation", "getRow");
                        AdminActivityLogRowImplementation adminActivityLogRowImplementation = this.A0I;
                        c35533GtwA01 = ((G9K) C273418w.A0D(adminActivityLogRowImplementation.A02)).A00(adminActivityLogRowImplementation.A00, adminActivityLogRowImplementation.A01, adminActivityLogRowImplementation.A03, C0RG.A00, null);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("organize_community_row") && A06()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.communityinfo.organizecommunityrow.OrganizeCommunityRowImplementation", "getRow");
                        OrganizeCommunityRowImplementation organizeCommunityRowImplementation = this.A0O;
                        GS9 gs9A006 = GS9.A00();
                        GS9.A01(organizeCommunityRowImplementation.A00, gs9A006, 2132029842);
                        gs9A006.A02 = FND.A1x;
                        gs9A006.A00 = 2118823782L;
                        GS9.A02(EnumC34141dR.A23, null, gs9A006);
                        gs9A006.A05 = new GL2(null, null, EnumC34131dQ.A4k, null, null);
                        c35533GtwA01 = C35533Gtw.A01(gs9A006, organizeCommunityRowImplementation, 25);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("community_invite_link_row") && A03()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.communityinfo.communityinvitelinkrow.CommunityInviteLinkRowImplementation", "getRow");
                        CommunityInviteLinkRowImplementation communityInviteLinkRowImplementation = this.A0L;
                        GS9 gs9A007 = GS9.A00();
                        GS9.A01(communityInviteLinkRowImplementation.A00, gs9A007, 2132020409);
                        gs9A007.A02 = FND.A0j;
                        gs9A007.A00 = -1532149184L;
                        GS9.A02(EnumC34141dR.A22, null, gs9A007);
                        gs9A007.A05 = new GL2(null, null, EnumC34131dQ.A4j, null, null);
                        c35533GtwA01 = C35533Gtw.A00(new DFG(communityInviteLinkRowImplementation, 68), gs9A007);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!str.equals("community_notifications_row") || !A05()) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.communityinfo.communitynotificationsrow.CommunityNotificationsRowImplementation", "getRow");
                        CommunityNotificationsRowImplementation communityNotificationsRowImplementation = this.A0N;
                        GS9 gs9A008 = GS9.A00();
                        GS9.A01(communityNotificationsRowImplementation.A00, gs9A008, 2132020486);
                        gs9A008.A02 = FND.A0m;
                        gs9A008.A00 = 940497485L;
                        GS9.A02(EnumC34141dR.A0U, null, gs9A008);
                        gs9A008.A05 = new GL2(null, null, EnumC34131dQ.A14, null, null);
                        c35533GtwA01 = C35533Gtw.A01(gs9A008, communityNotificationsRowImplementation, 24);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return c35533GtwA01;
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.HQT
    public ImmutableList BBQ(String str) {
        C18N.A19();
        return ECK.A13(this.A07);
    }

    @Override // p000X.HQT
    public C31788EtO BPD(String str) {
        C18N.A19();
        return ECI.A0g(this.A07);
    }
}
