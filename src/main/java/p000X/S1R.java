package p000X;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingCommunityType;
import com.facebook.messaging.communitymessaging.plugins.adminonboarding.adminsuggestedactions.adminsuggestedactionsitemsupplier.AdminSuggestedActionsItemSupplierImplementation;
import com.facebook.messaging.communitymessaging.plugins.channellist.channellistitemsupplier.ChannelListItemSupplierImplementation;
import com.facebook.messaging.communitymessaging.plugins.channellist.createorsuggestchatentrypointitemsupplier.CreateOrSuggestChatEntryPointItemSupplierImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitydeprecationnotice.communitydeprecationnoticeitemsupplier.CommunityDeprecationNoticeItemSupplierImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityhighlights.itemsupplier.CommunityHighlightsModuleItemSupplierImpl;
import com.facebook.messaging.communitymessaging.plugins.insights.insightsdashboardentrypointitemsupplier.InsightsDashboardEntryPointItemSupplierImplementation;
import com.facebook.messaging.communitymessaging.plugins.pausechat.pausegroupchannellistitem.PauseGroupChannelListItemImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S1R implements InterfaceC89644Gd {
    public AdminSuggestedActionsItemSupplierImplementation A01;
    public ChannelListItemSupplierImplementation A02;
    public CreateOrSuggestChatEntryPointItemSupplierImplementation A03;
    public CommunityDeprecationNoticeItemSupplierImplementation A04;
    public CommunityHighlightsModuleItemSupplierImpl A05;
    public InsightsDashboardEntryPointItemSupplierImplementation A06;
    public PauseGroupChannelListItemImplementation A07;
    public Object A08;
    public Object A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;
    public String[] A0F;
    public final Context A0G;
    public final FbUserSession A0H;
    public final AbstractC90674Kz A0J;
    public final C35611gH A0K;
    public final C35641gK A0L;
    public final C4H2 A0I = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A0M = C1YE.A01;

    @NeverInline
    public S1R(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C35611gH c35611gH, C35641gK c35641gK) {
        this.A0G = context;
        this.A0H = fbUserSession;
        this.A0J = abstractC90674Kz;
        this.A0K = c35611gH;
        this.A0L = c35641gK;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    private int A00() {
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A05() ? 1 : 0);
            int i3 = A1N;
            if (A08()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A07()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A02()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A06()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A03()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A04()) {
                i8 = i7 + 1;
            }
            this.A00 = i8;
            i2 = i8;
        }
        return i2;
    }

    public static PauseGroupChannelListItemImplementation A01(FbUserSession fbUserSession, C35611gH c35611gH, C35641gK c35641gK) {
        C24750yX.A0G(c35611gH, 3);
        PauseGroupChannelListItemImplementation pauseGroupChannelListItemImplementation = new PauseGroupChannelListItemImplementation();
        pauseGroupChannelListItemImplementation.A02 = fbUserSession;
        pauseGroupChannelListItemImplementation.A06 = c35641gK;
        pauseGroupChannelListItemImplementation.A05 = c35611gH;
        pauseGroupChannelListItemImplementation.A04 = AbstractC29061Hl.A02(fbUserSession, 100309);
        pauseGroupChannelListItemImplementation.A07 = AnonymousClass001.A0t();
        pauseGroupChannelListItemImplementation.A03 = AbstractC29061Hl.A02(fbUserSession, 67855);
        pauseGroupChannelListItemImplementation.A01 = new C56255Rz7(pauseGroupChannelListItemImplementation, 15);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pauseGroupChannelListItemImplementation;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0068 A[Catch: Exception -> 0x006d, all -> 0x0073, TryCatch #1 {Exception -> 0x006d, blocks: (B:43:0x0016, B:45:0x001e, B:53:0x0038, B:55:0x0042, B:57:0x0046, B:59:0x0058, B:61:0x006a, B:60:0x0068, B:46:0x0023, B:48:0x0029, B:50:0x002d, B:51:0x0032), top: B:73:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Object obj;
        ThreadKey threadKey;
        if (this.A08 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0M;
            String strA00 = AbstractC165597oP.A00(160);
            c1ye.A02("messaging.communitymessaging.adminonboarding.adminsuggestedactions.adminsuggestedactionsitemsupplier.AdminSuggestedActionsItemSupplierImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0I.BZU(strA00);
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58297T8j.A00 != i || (bool = AbstractC58297T8j.A01) == null) ? AbstractC58297T8j.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C35641gK c35641gK = this.A0L;
                        C24750yX.A0G(c35641gK, 0);
                        String str = c35641gK.A05;
                        if (str == null || (threadKey = c35641gK.A02) == null) {
                            obj = C1Y5.A03;
                            this.A08 = obj;
                        } else {
                            if (C1289065j.A01(Long.valueOf(threadKey.A0w()), Long.parseLong(str))) {
                                this.A01 = new AdminSuggestedActionsItemSupplierImplementation(this.A0G, this.A0H, this.A0K, c35641gK);
                                obj = C1Y5.A02;
                            }
                            this.A08 = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A08 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A08 != C1Y5.A03;
    }

    private boolean A03() {
        Object obj;
        if (this.A09 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0M;
            c1ye.A02("messaging.communitymessaging.channellist.channellistitemsupplier.ChannelListItemSupplierImplementation");
            try {
                try {
                    if (C18Q.A0e(this.A0I, c1ye, atomicIntegerA15)) {
                        this.A02 = new ChannelListItemSupplierImplementation(this.A0G, this.A0H, this.A0K, this.A0L);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A09 = obj;
                } catch (Exception e) {
                    this.A09 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A09 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0057 A[Catch: Exception -> 0x0068, all -> 0x006e, TryCatch #0 {Exception -> 0x0068, blocks: (B:43:0x0010, B:45:0x0018, B:47:0x0026, B:49:0x002a, B:51:0x003d, B:54:0x0046, B:59:0x005a, B:60:0x0065, B:58:0x0057), top: B:72:0x0010, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        Object obj;
        String str;
        if (this.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0M;
            c1ye.A02("messaging.communitymessaging.channellist.createorsuggestchatentrypointitemsupplier.CreateOrSuggestChatEntryPointItemSupplierImplementation");
            try {
                try {
                    if (C18Q.A0e(this.A0I, c1ye, atomicIntegerA15)) {
                        Context context = this.A0G;
                        FbUserSession fbUserSession = this.A0H;
                        C35641gK c35641gK = this.A0L;
                        C24750yX.A0H(fbUserSession, 1, c35641gK);
                        ThreadKey threadKey = c35641gK.A02;
                        if (threadKey == null || (str = c35641gK.A05) == null) {
                            obj = C1Y5.A03;
                            this.A0A = obj;
                        } else {
                            long jA0w = threadKey.A0w();
                            C52712Wn c52712Wn = (C52712Wn) C1C7.A05(fbUserSession, 67855);
                            boolean z = c52712Wn.A00(0, jA0w) || c52712Wn.A00(32, jA0w);
                            if (C1289065j.A01(Long.valueOf(jA0w), Long.parseLong(str)) && z) {
                                this.A03 = new CreateOrSuggestChatEntryPointItemSupplierImplementation(context, fbUserSession, this.A0K, c35641gK);
                                obj = C1Y5.A02;
                            }
                            this.A0A = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0A = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0A != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0062 A[Catch: Exception -> 0x0084, all -> 0x008a, TryCatch #2 {Exception -> 0x0084, blocks: (B:49:0x0016, B:51:0x001e, B:59:0x0038, B:61:0x0043, B:63:0x0047, B:69:0x0065, B:71:0x0074, B:72:0x0081, B:67:0x0061, B:68:0x0062, B:52:0x0023, B:54:0x0029, B:56:0x002d, B:57:0x0032), top: B:86:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        boolean zA00;
        Boolean bool;
        Object obj;
        ThreadKey threadKey;
        if (this.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0M;
            String strA00 = C18M.A00(1146);
            c1ye.A02("messaging.communitymessaging.communitydeprecationnotice.communitydeprecationnoticeitemsupplier.CommunityDeprecationNoticeItemSupplierImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0I.BZU(strA00);
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58299T8l.A00 != i || (bool = AbstractC58299T8l.A01) == null) ? AbstractC58299T8l.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A0H;
                        C35641gK c35641gK = this.A0L;
                        AbstractC93754aD.A1N(fbUserSession, c35641gK, 1);
                        String str = c35641gK.A05;
                        if (str == null || (threadKey = c35641gK.A02) == null) {
                            obj = C1Y5.A03;
                            this.A0B = obj;
                        } else {
                            if (!C1289065j.A01(Long.valueOf(threadKey.A0w()), Long.parseLong(str))) {
                                C272118f.A01(82554);
                                if (C18N.A1X(C1CO.A08(), 36326313698614307L)) {
                                    this.A04 = new CommunityDeprecationNoticeItemSupplierImplementation(this.A0G, fbUserSession, this.A0K, c35641gK);
                                    obj = C1Y5.A02;
                                }
                                this.A0B = obj;
                            }
                        }
                    }
                } catch (Exception e) {
                    this.A0B = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0B != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0073 A[Catch: Exception -> 0x0093, all -> 0x0099, TryCatch #2 {Exception -> 0x0093, blocks: (B:52:0x0016, B:54:0x001e, B:62:0x0038, B:64:0x0045, B:65:0x0049, B:69:0x005b, B:75:0x0076, B:77:0x0085, B:78:0x0090, B:73:0x0072, B:74:0x0073, B:55:0x0023, B:57:0x0029, B:59:0x002d, B:60:0x0032), top: B:92:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0M;
            String strA00 = AbstractC165597oP.A00(161);
            c1ye.A02("messaging.communitymessaging.communityhighlights.itemsupplier.CommunityHighlightsModuleItemSupplierImpl");
            try {
                try {
                    Boolean boolBZU = this.A0I.BZU(strA00);
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58300T8m.A00 != i || (bool = AbstractC58300T8m.A01) == null) ? AbstractC58300T8m.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A0G;
                        C35641gK c35641gK = this.A0L;
                        FbUserSession fbUserSession = this.A0H;
                        C24750yX.A0H(c35641gK, 1, fbUserSession);
                        ThreadKey threadKey = c35641gK.A02;
                        Long lA0j = threadKey != null ? AbstractC165617oR.A0j(threadKey) : null;
                        Integer num = C1C7.A00;
                        C29931Lm c29931Lm = new C29931Lm(fbUserSession, 67855);
                        if (lA0j == null || !((C52712Wn) c29931Lm.get()).A00(91, lA0j.longValue())) {
                            obj = C1Y5.A03;
                            this.A0C = obj;
                        } else {
                            C272118f.A01(147715);
                            if (C18N.A1X(C1CO.A08(), 36322847660002751L)) {
                                this.A05 = new CommunityHighlightsModuleItemSupplierImpl(context, fbUserSession, this.A0K, c35641gK);
                                obj = C1Y5.A02;
                            }
                            this.A0C = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0C = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0C != C1Y5.A03;
    }

    private boolean A07() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0M;
            String strA00 = AbstractC165597oP.A00(83);
            c1ye.A02("messaging.communitymessaging.insights.insightsdashboardentrypointitemsupplier.InsightsDashboardEntryPointItemSupplierImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0I.BZU(strA00);
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC69403Fp.A00 != i || (bool = AbstractC69403Fp.A01) == null) ? AbstractC69403Fp.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A0G;
                        FbUserSession fbUserSession = this.A0H;
                        C35641gK c35641gK = this.A0L;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0H(fbUserSession, 1, c35641gK);
                        if (!A09(fbUserSession, c35641gK)) {
                            ThreadKey threadKey = c35641gK.A02;
                            if (threadKey != null) {
                                long jA0w = threadKey.A0w();
                                if (c35641gK.A05 == null || !((C52712Wn) AbstractC29061Hl.A06(fbUserSession, 67855)).A00(93, jA0w)) {
                                }
                                this.A0D = obj;
                            }
                            obj = C1Y5.A03;
                            this.A0D = obj;
                        }
                        this.A06 = new InsightsDashboardEntryPointItemSupplierImplementation(context, fbUserSession, this.A0K, c35641gK);
                        obj = C1Y5.A02;
                        this.A0D = obj;
                    } else {
                        obj = C1Y5.A03;
                        this.A0D = obj;
                    }
                } catch (Exception e) {
                    this.A0D = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0D != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0036 A[Catch: Exception -> 0x0066, all -> 0x006c, TryCatch #0 {Exception -> 0x0066, blocks: (B:41:0x0015, B:43:0x001d, B:51:0x0039, B:53:0x0044, B:55:0x0059, B:56:0x0063, B:50:0x0036, B:44:0x0022, B:46:0x002a, B:47:0x002f), top: B:68:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A08() {
        boolean zBooleanValue;
        Object obj;
        if (this.A0E == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0M;
            String strA00 = AbstractC165597oP.A00(2);
            c1ye.A02("messaging.communitymessaging.pausechat.pausegroupchannellistitem.PauseGroupChannelListItemImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0I.BZU(strA00);
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC182148hd.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC182148hd.A01(c1ye, atomicIntegerA15, i);
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A0H;
                        C35641gK c35641gK = this.A0L;
                        AbstractC93754aD.A1N(fbUserSession, c35641gK, 1);
                        ThreadKey threadKey = c35641gK.A02;
                        if (threadKey != null) {
                            if (((C52712Wn) C1C7.A05(fbUserSession, 67855)).A00(85, threadKey.A0w())) {
                                this.A07 = A01(fbUserSession, this.A0K, c35641gK);
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            this.A0E = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0E = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0E != C1Y5.A03;
    }

    public static final boolean A09(FbUserSession fbUserSession, C35641gK c35641gK) {
        ThreadKey threadKey = c35641gK.A02;
        if (threadKey == null) {
            return false;
        }
        return ((C52712Wn) AbstractC29061Hl.A06(fbUserSession, 67855)).A00(82, threadKey.A0w());
    }

    @Override // p000X.InterfaceC89644Gd
    public ImmutableList Asn(String str) {
        ImmutableList immutableListA00;
        long j;
        SIU siu;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0M;
        c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getInboxItems");
        try {
            try {
                try {
                    if (str.equals("COMMUNITY_DEPRECATION_NOTICE") && A05()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.communitydeprecationnotice.communitydeprecationnoticeitemsupplier.CommunityDeprecationNoticeItemSupplierImplementation", "getInboxItems");
                        immutableListA00 = this.A04.A01();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("COMMUNITY_CHATS_PAUSED_BANNER") && A08()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.pausechat.pausegroupchannellistitem.PauseGroupChannelListItemImplementation", "getInboxItems");
                        immutableListA00 = C18N.A0d(this.A07.A07);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("COMMUNITY_INSIGHTS_ENTRY_POINT") && A07()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.insights.insightsdashboardentrypointitemsupplier.InsightsDashboardEntryPointItemSupplierImplementation", "getInboxItems");
                        immutableListA00 = this.A06.A00();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("COMMUNITY_ADMIN_SUGGESTED_ACTIONS") && A02()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.adminonboarding.adminsuggestedactions.adminsuggestedactionsitemsupplier.AdminSuggestedActionsItemSupplierImplementation", "getInboxItems");
                        immutableListA00 = this.A01.A00();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("COMMUNITY_HIGHLIGHTS_MODULE") && A06()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.communityhighlights.itemsupplier.CommunityHighlightsModuleItemSupplierImpl", "getInboxItems");
                        C57186SiH c57186SiH = this.A05.A01;
                        immutableListA00 = (c57186SiH == null || !c57186SiH.A06 || (siu = c57186SiH.A03) == null) ? ImmutableList.m410of() : ImmutableList.m411of((Object) siu);
                        C24750yX.A0E(immutableListA00);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("COMMUNITY_CHANNEL_LIST") && A03()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.channellist.channellistitemsupplier.ChannelListItemSupplierImplementation", "getInboxItems");
                        ChannelListItemSupplierImplementation channelListItemSupplierImplementation = this.A02;
                        Context context = this.A0G;
                        C24750yX.A0G(context, 0);
                        immutableListA00 = ((C22806As0) C273418w.A0D(channelListItemSupplierImplementation.A08)).A00(context, channelListItemSupplierImplementation.A07, channelListItemSupplierImplementation.A02, AbstractC07670Bu.A00(channelListItemSupplierImplementation.A03), channelListItemSupplierImplementation.A0D.A04);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!str.equals("CREATE_OR_SUGGEST_CHAT_ENTRYPOINT") || !A04()) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.channellist.createorsuggestchatentrypointitemsupplier.CreateOrSuggestChatEntryPointItemSupplierImplementation", "getInboxItems");
                        immutableListA00 = this.A03.A00();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return immutableListA00;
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

    @Override // p000X.InterfaceC89644Gd
    public String[] B1f() {
        String[] strArr = this.A0F;
        if (strArr != null) {
            return strArr;
        }
        String[] strArr2 = new String[A00()];
        int i = 0;
        if (A05()) {
            strArr2[0] = "COMMUNITY_DEPRECATION_NOTICE";
            i = 1;
        }
        if (A08()) {
            strArr2[i] = "COMMUNITY_CHATS_PAUSED_BANNER";
            i++;
        }
        if (A07()) {
            strArr2[i] = "COMMUNITY_INSIGHTS_ENTRY_POINT";
            i++;
        }
        if (A02()) {
            strArr2[i] = "COMMUNITY_ADMIN_SUGGESTED_ACTIONS";
            i++;
        }
        if (A06()) {
            strArr2[i] = "COMMUNITY_HIGHLIGHTS_MODULE";
            i++;
        }
        if (A03()) {
            strArr2[i] = "COMMUNITY_CHANNEL_LIST";
            i++;
        }
        if (A04()) {
            strArr2[i] = "CREATE_OR_SUGGEST_CHAT_ENTRYPOINT";
        }
        this.A0F = strArr2;
        return strArr2;
    }

    @Override // p000X.InterfaceC89644Gd
    public void BCN(C478428q c478428q) {
        SUJ suj;
        Community community;
        U9T u9t;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0M;
        c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getSecondaryData");
        try {
            if (A03()) {
                try {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.channellist.channellistitemsupplier.ChannelListItemSupplierImplementation", "getSecondaryData");
                    try {
                        ChannelListItemSupplierImplementation channelListItemSupplierImplementation = this.A02;
                        C24750yX.A0G(c478428q, 0);
                        LiveData liveData = channelListItemSupplierImplementation.A00;
                        if (liveData == null || (u9t = (U9T) liveData.getValue()) == null || S1V.A00(0, u9t)) {
                            suj = SUJ.A05;
                        } else if (u9t instanceof C56558SHp) {
                            suj = SUJ.A03;
                        } else {
                            if (!S1V.A00(1, u9t)) {
                                throw C18N.A16();
                            }
                            List<E6T> list = (List) ((S1V) u9t).A00;
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            for (E6T e6t : list) {
                                if (e6t instanceof C30433EMw) {
                                    arrayListA0t.add(((C30433EMw) e6t).A00);
                                }
                            }
                            suj = arrayListA0t.isEmpty() ? SUJ.A02 : SUJ.A04;
                        }
                        c478428q.A03(suj);
                        LiveData liveData2 = channelListItemSupplierImplementation.A01;
                        if (liveData2 != null && (community = (Community) liveData2.getValue()) != null) {
                            C26809Cju c26809Cju = (C26809Cju) C273418w.A0D(channelListItemSupplierImplementation.A0B);
                            FbUserSession fbUserSession = channelListItemSupplierImplementation.A07;
                            ThreadKey threadKey = channelListItemSupplierImplementation.A0D.A02;
                            Long lA0j = threadKey != null ? AbstractC165617oR.A0j(threadKey) : null;
                            String str = community.A0W;
                            C24750yX.A0C(str);
                            int i = community.A0B + community.A0A;
                            int i2 = 0;
                            int i3 = lA0j != null ? ((C52712Wn) C1C7.A05(fbUserSession, 67855)).A00(93, lA0j.longValue()) : false ? community.A09 : 0;
                            long j = community.A0H;
                            if (j > 0) {
                                C27618Cyj c27618Cyj = (C27618Cyj) C273418w.A0D(c26809Cju.A00);
                                String str2 = community.A0T;
                                C24750yX.A0C(str2);
                                if (c27618Cyj.A00(fbUserSession, Long.parseLong(str2))) {
                                    i2 = (int) j;
                                }
                            }
                            IFG ifg = new IFG(i + i3 + i2, 1);
                            CommunityMessagingCommunityType communityMessagingCommunityType = community.A0J;
                            C52712Wn c52712Wn = (C52712Wn) C1C7.A05(fbUserSession, 67855);
                            if (lA0j == null) {
                                throw AnonymousClass001.A0O();
                            }
                            c478428q.A01(ENH.class, new ENH((c52712Wn.A00(94, lA0j.longValue()) && communityMessagingCommunityType == CommunityMessagingCommunityType.A03) ? Uri.parse(community.A0X) : null, ifg, str, 1 - community.A05().intValue() == 0 ? 2 : 1, AbstractC26328Cbf.A00(community)));
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC89644Gd
    public void Bdk() {
        C18N.A19();
        C1YE c1ye = this.A0M;
        c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentInvisible");
        c1ye.A00();
    }

    @Override // p000X.InterfaceC89644Gd
    public void Bdl() {
        C18N.A19();
        C1YE c1ye = this.A0M;
        c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentVisible");
        c1ye.A00();
    }

    @Override // p000X.InterfaceC89644Gd
    public void Bdm(String str) {
        C18N.A19();
        C1YE c1ye = this.A0M;
        c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyStartLoadMoreThreads");
        c1ye.A00();
    }

    @Override // p000X.InterfaceC89644Gd
    public void CXX() {
        ThreadKey threadKey;
        ThreadKey threadKey2;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0M;
        c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onSubscribe");
        try {
            try {
                if (A05()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.communitydeprecationnotice.communitydeprecationnoticeitemsupplier.CommunityDeprecationNoticeItemSupplierImplementation", "onSubscribe");
                    try {
                        CommunityDeprecationNoticeItemSupplierImplementation communityDeprecationNoticeItemSupplierImplementation = this.A04;
                        FbUserSession fbUserSession = communityDeprecationNoticeItemSupplierImplementation.A01;
                        if (!((C95214d3) C273418w.A0D(communityDeprecationNoticeItemSupplierImplementation.A02)).A0F(CommunityDeprecationNoticeItemSupplierImplementation.A00(communityDeprecationNoticeItemSupplierImplementation))) {
                            GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
                            graphQlQueryParamSet.A06("community_id", String.valueOf(communityDeprecationNoticeItemSupplierImplementation.A00));
                            graphQlQueryParamSet.A06("surface", "COMMUNITY_HOME");
                            C84783ws c84783ws = new C84783ws(SDH.class, null, "CommunityOnboardingTasksQuery", null, "fbandroid", null, 564500780, 0, 3626008586L, 3626008586L, false, true);
                            c84783ws.A00 = graphQlQueryParamSet;
                            C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
                            C24750yX.A0F(c84793wtA00);
                            c84793wtA00.A0B(900L);
                            c84793wtA00.A0C(1200L);
                            ((C95214d3) C273418w.A0D(communityDeprecationNoticeItemSupplierImplementation.A02)).A09(fbUserSession, Tf4.A00, new Tf5(communityDeprecationNoticeItemSupplierImplementation, 1), c84793wtA00, CommunityDeprecationNoticeItemSupplierImplementation.A00(communityDeprecationNoticeItemSupplierImplementation), (ExecutorService) C273418w.A0D(communityDeprecationNoticeItemSupplierImplementation.A03));
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A08()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.pausechat.pausegroupchannellistitem.PauseGroupChannelListItemImplementation", "onSubscribe");
                    PauseGroupChannelListItemImplementation pauseGroupChannelListItemImplementation = this.A07;
                    pauseGroupChannelListItemImplementation.A07.clear();
                    ThreadKey threadKey3 = pauseGroupChannelListItemImplementation.A06.A02;
                    if (threadKey3 != null) {
                        LiveData liveDataA01 = ((C30392ELa) C273418w.A0D(pauseGroupChannelListItemImplementation.A04)).A01(threadKey3);
                        pauseGroupChannelListItemImplementation.A00 = liveDataA01;
                        if (liveDataA01 != null) {
                            liveDataA01.observeForever(pauseGroupChannelListItemImplementation.A01);
                        }
                    }
                    C18P.A18(c1ye);
                }
                if (A07()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.insights.insightsdashboardentrypointitemsupplier.InsightsDashboardEntryPointItemSupplierImplementation", "onSubscribe");
                    InsightsDashboardEntryPointItemSupplierImplementation insightsDashboardEntryPointItemSupplierImplementation = this.A06;
                    FbUserSession fbUserSession2 = insightsDashboardEntryPointItemSupplierImplementation.A02;
                    C35641gK c35641gK = insightsDashboardEntryPointItemSupplierImplementation.A08;
                    if (A09(fbUserSession2, c35641gK) && (threadKey2 = insightsDashboardEntryPointItemSupplierImplementation.A08.A02) != null) {
                        long jA0w = threadKey2.A0w();
                        C0M4 c0m4 = insightsDashboardEntryPointItemSupplierImplementation.A05.A00;
                        ((C27619Cyk) c0m4.get()).A01(insightsDashboardEntryPointItemSupplierImplementation.A02, jA0w);
                        ((D3L) C273418w.A0D(((C27619Cyk) c0m4.get()).A00)).A02.observeForever(insightsDashboardEntryPointItemSupplierImplementation.A01);
                    }
                    ThreadKey threadKey4 = c35641gK.A02;
                    if (threadKey4 != null) {
                        long jA0w2 = threadKey4.A0w();
                        if (c35641gK.A05 != null && ((C52712Wn) AbstractC29061Hl.A06(fbUserSession2, 67855)).A00(93, jA0w2) && (threadKey = insightsDashboardEntryPointItemSupplierImplementation.A08.A02) != null) {
                            long jA0w3 = threadKey.A0w();
                            C52742Wq c52742Wq = (C52742Wq) AbstractC29061Hl.A06(insightsDashboardEntryPointItemSupplierImplementation.A02, 65699);
                            c52742Wq.A0A(new C28276DSw(17, jA0w3, c52742Wq, insightsDashboardEntryPointItemSupplierImplementation), jA0w3);
                        }
                    }
                    C18P.A18(c1ye);
                }
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.adminonboarding.adminsuggestedactions.adminsuggestedactionsitemsupplier.AdminSuggestedActionsItemSupplierImplementation", "onSubscribe");
                    AdminSuggestedActionsItemSupplierImplementation adminSuggestedActionsItemSupplierImplementation = this.A01;
                    FbUserSession fbUserSession3 = adminSuggestedActionsItemSupplierImplementation.A02;
                    GraphQlQueryParamSet graphQlQueryParamSet2 = new GraphQlQueryParamSet();
                    graphQlQueryParamSet2.A06("community_id", String.valueOf(adminSuggestedActionsItemSupplierImplementation.A01));
                    graphQlQueryParamSet2.A06("surface", "COMMUNITY_HOME");
                    C84783ws c84783ws2 = new C84783ws(SDH.class, null, "CommunityOnboardingTasksQuery", null, "fbandroid", null, 564500780, 0, 3626008586L, 3626008586L, false, true);
                    c84783ws2.A00 = graphQlQueryParamSet2;
                    C84793wt c84793wtA002 = C84793wt.A00(c84783ws2);
                    C24750yX.A0F(c84793wtA002);
                    C0M4 c0m42 = adminSuggestedActionsItemSupplierImplementation.A03.A00;
                    if (!((C95214d3) c0m42.get()).A0F("admin_suggested_actions:")) {
                        B6G b6g = new B6G(adminSuggestedActionsItemSupplierImplementation, 1);
                        ((C95214d3) c0m42.get()).A09(fbUserSession3, new C58923Tf3(b6g, 6), new Tf5(b6g, 0), c84793wtA002, "admin_suggested_actions:", (ExecutorService) C273418w.A0D(adminSuggestedActionsItemSupplierImplementation.A04));
                    }
                    C18P.A18(c1ye);
                }
                if (A06()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.communityhighlights.itemsupplier.CommunityHighlightsModuleItemSupplierImpl", "onSubscribe");
                    CommunityHighlightsModuleItemSupplierImpl communityHighlightsModuleItemSupplierImpl = this.A05;
                    CommunityHighlightsModuleItemSupplierImpl.A00(communityHighlightsModuleItemSupplierImpl, true);
                    ThreadKey threadKey5 = communityHighlightsModuleItemSupplierImpl.A08.A02;
                    if (threadKey5 != null) {
                        LiveData liveDataA012 = ((C30392ELa) C273418w.A0D(communityHighlightsModuleItemSupplierImpl.A06)).A01(threadKey5);
                        communityHighlightsModuleItemSupplierImpl.A00 = liveDataA012;
                        if (liveDataA012 != null) {
                            liveDataA012.observeForever(communityHighlightsModuleItemSupplierImpl.A03);
                        }
                    }
                    C18P.A18(c1ye);
                }
                if (A03()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.channellist.channellistitemsupplier.ChannelListItemSupplierImplementation", "onSubscribe");
                    ChannelListItemSupplierImplementation channelListItemSupplierImplementation = this.A02;
                    LiveData liveData = channelListItemSupplierImplementation.A00;
                    if (liveData != null) {
                        liveData.observeForever(channelListItemSupplierImplementation.A05);
                    }
                    LiveData liveData2 = channelListItemSupplierImplementation.A01;
                    if (liveData2 != null) {
                        liveData2.observeForever(channelListItemSupplierImplementation.A06);
                    }
                }
                if (A04()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.channellist.createorsuggestchatentrypointitemsupplier.CreateOrSuggestChatEntryPointItemSupplierImplementation", "onSubscribe");
                    CreateOrSuggestChatEntryPointItemSupplierImplementation createOrSuggestChatEntryPointItemSupplierImplementation = this.A03;
                    C35641gK c35641gK2 = createOrSuggestChatEntryPointItemSupplierImplementation.A09;
                    ThreadKey threadKey6 = c35641gK2.A02;
                    if (threadKey6 != null) {
                        if (c35641gK2.A04 == null) {
                            LiveData liveDataA013 = ((C30392ELa) C273418w.A0D(createOrSuggestChatEntryPointItemSupplierImplementation.A07)).A01(threadKey6);
                            createOrSuggestChatEntryPointItemSupplierImplementation.A01 = liveDataA013;
                            if (liveDataA013 != null) {
                                liveDataA013.observeForever(createOrSuggestChatEntryPointItemSupplierImplementation.A04);
                            }
                        }
                        String str = c35641gK2.A05;
                        if (str != null) {
                            C273418w.A0G(createOrSuggestChatEntryPointItemSupplierImplementation.A06);
                            C30431EMu c30431EMuA00 = C34240GEj.A00(createOrSuggestChatEntryPointItemSupplierImplementation.A05, null, threadKey6, str, false, false);
                            createOrSuggestChatEntryPointItemSupplierImplementation.A00 = c30431EMuA00;
                            c30431EMuA00.observeForever(createOrSuggestChatEntryPointItemSupplierImplementation.A03);
                        }
                    }
                    C18P.A18(c1ye);
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC89644Gd
    public void CcC() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0M;
        c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onUnsubscribe");
        try {
            try {
                if (A05()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.communitydeprecationnotice.communitydeprecationnoticeitemsupplier.CommunityDeprecationNoticeItemSupplierImplementation", "onUnsubscribe");
                    try {
                        CommunityDeprecationNoticeItemSupplierImplementation communityDeprecationNoticeItemSupplierImplementation = this.A04;
                        ((C95214d3) C273418w.A0D(communityDeprecationNoticeItemSupplierImplementation.A02)).A0E(CommunityDeprecationNoticeItemSupplierImplementation.A00(communityDeprecationNoticeItemSupplierImplementation));
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A08()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.pausechat.pausegroupchannellistitem.PauseGroupChannelListItemImplementation", "onUnsubscribe");
                    PauseGroupChannelListItemImplementation pauseGroupChannelListItemImplementation = this.A07;
                    LiveData liveData = pauseGroupChannelListItemImplementation.A00;
                    if (liveData != null) {
                        liveData.removeObserver(pauseGroupChannelListItemImplementation.A01);
                    }
                    pauseGroupChannelListItemImplementation.A07.clear();
                    C18P.A18(c1ye);
                }
                if (A07()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.insights.insightsdashboardentrypointitemsupplier.InsightsDashboardEntryPointItemSupplierImplementation", "onUnsubscribe");
                    InsightsDashboardEntryPointItemSupplierImplementation insightsDashboardEntryPointItemSupplierImplementation = this.A06;
                    ((D3L) C273418w.A0D(((C27619Cyk) C273418w.A0D(insightsDashboardEntryPointItemSupplierImplementation.A05)).A00)).A02.removeObserver(insightsDashboardEntryPointItemSupplierImplementation.A01);
                    C0M4 c0m4 = insightsDashboardEntryPointItemSupplierImplementation.A05.A00;
                    C27619Cyk c27619Cyk = (C27619Cyk) c0m4.get();
                    FbUserSession fbUserSession = insightsDashboardEntryPointItemSupplierImplementation.A02;
                    c27619Cyk.A02(fbUserSession, null);
                    if (A09(fbUserSession, insightsDashboardEntryPointItemSupplierImplementation.A08) && C18N.A1X(insightsDashboardEntryPointItemSupplierImplementation.A09, 72341890808815494L)) {
                        ((C27619Cyk) c0m4.get()).A00(fbUserSession);
                    }
                    C18P.A18(c1ye);
                }
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.adminonboarding.adminsuggestedactions.adminsuggestedactionsitemsupplier.AdminSuggestedActionsItemSupplierImplementation", "onUnsubscribe");
                    ((C95214d3) C273418w.A0D(this.A01.A03)).A0E("admin_suggested_actions:");
                    C18P.A18(c1ye);
                }
                if (A06()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.communityhighlights.itemsupplier.CommunityHighlightsModuleItemSupplierImpl", "onUnsubscribe");
                    CommunityHighlightsModuleItemSupplierImpl communityHighlightsModuleItemSupplierImpl = this.A05;
                    LiveData liveData2 = communityHighlightsModuleItemSupplierImpl.A00;
                    if (liveData2 != null) {
                        liveData2.removeObserver(communityHighlightsModuleItemSupplierImpl.A03);
                    }
                    communityHighlightsModuleItemSupplierImpl.A00 = null;
                    CommunityHighlightsModuleItemSupplierImpl.A00(communityHighlightsModuleItemSupplierImpl, true);
                    C18P.A18(c1ye);
                }
                if (A03()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.channellist.channellistitemsupplier.ChannelListItemSupplierImplementation", "onUnsubscribe");
                    ChannelListItemSupplierImplementation channelListItemSupplierImplementation = this.A02;
                    LiveData liveData3 = channelListItemSupplierImplementation.A00;
                    if (liveData3 != null) {
                        liveData3.removeObserver(channelListItemSupplierImplementation.A05);
                    }
                    LiveData liveData4 = channelListItemSupplierImplementation.A01;
                    if (liveData4 != null) {
                        liveData4.removeObserver(channelListItemSupplierImplementation.A06);
                    }
                }
                if (A04()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.channellist.createorsuggestchatentrypointitemsupplier.CreateOrSuggestChatEntryPointItemSupplierImplementation", "onUnsubscribe");
                    CreateOrSuggestChatEntryPointItemSupplierImplementation createOrSuggestChatEntryPointItemSupplierImplementation = this.A03;
                    LiveData liveData5 = createOrSuggestChatEntryPointItemSupplierImplementation.A01;
                    if (liveData5 != null) {
                        liveData5.removeObserver(createOrSuggestChatEntryPointItemSupplierImplementation.A04);
                    }
                    LiveData liveData6 = createOrSuggestChatEntryPointItemSupplierImplementation.A00;
                    if (liveData6 != null) {
                        liveData6.removeObserver(createOrSuggestChatEntryPointItemSupplierImplementation.A03);
                    }
                    C18P.A18(c1ye);
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC89644Gd
    public void Clw() {
        C18N.A19();
        C1YE c1ye = this.A0M;
        c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "refreshOnUserRequest");
        c1ye.A00();
    }

    @Override // p000X.InterfaceC89644Gd
    public boolean[] DB7(C35641gK c35641gK, C35641gK c35641gK2) {
        C18N.A19();
        C1YE c1ye = this.A0M;
        c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "skipRecreation");
        try {
            return new boolean[A00()];
        } finally {
            c1ye.A00();
        }
    }
}
