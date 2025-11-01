package p000X;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.business.ads.inthreadwarning.plugins.reinstatedbanner.InThreadWarningReinstatedBanner;
import com.facebook.messaging.business.plugins.suggestasyoutype.disclosure.SAYTDisclosureBanner;
import com.facebook.messaging.business.plugins.suggestedreply.disclosure.SuggestedReplyDisclosureBanner;
import com.facebook.messaging.business.plugins.threadcreation.banner.ThreadCreationBanner;
import com.facebook.messaging.communitymessaging.plugins.groupchatupgrades.countdownthreadviewbanner.GroupChatUpgradeCountdownThreadViewBannerImplementation;
import com.facebook.messaging.communitymessaging.plugins.pinnedmessages.pinnedmessagethreadviewbanner.PinnedMessageThreadViewBannerImplementation;
import com.facebook.messaging.cutover.plugins.secretconversations.legacyopenthreadbanner.SecretConversationLegacyOpenThreadBannerImplementation;
import com.facebook.messaging.groups.plugins.core.banner.joinrequest.GroupJoinRequestBanner;
import com.facebook.messaging.interop.plugins.banner.xacsunset.XacSunsetImplementation;
import com.facebook.messaging.livelocation.plugins.core.activitybanner.LiveLocationActivityBanner;
import com.facebook.messaging.marketplace.banner.plugins.marketplacemsysthreadbanner.MarketplaceMsysThreadBanner;
import com.facebook.messaging.marketplace.banner.plugins.marketplacethreadbanner.MarketplaceThreadBanner;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ads.AdContextData;
import com.facebook.messaging.msys.thread.banner.experimental.plugins.legacytv.legacyopenthreadbanner.LegacyOrcaTvBanner;
import com.facebook.messaging.nativepagereply.plugins.orders.threadviewbanner.BusinessInboxOrdersUpsellBanner;
import com.facebook.messaging.neo.plugins.banner.mkbotthreadbanner.MkBotThreadBanner;
import com.facebook.messaging.notify.plugins.mute.activitybanner.ThreadMutedActivityBanner;
import com.facebook.messaging.payments.plugins.invoicecreation.banner.InvoiceCreationBanner;
import com.facebook.messaging.threadview.notificationbanner.model.animated.AnimatedThreadActivityBannerButtonModel;
import com.facebook.messaging.threadview.notificationbanner.model.animated.AnimatedThreadActivityBannerDataModel;
import com.facebook.messaging.threadview.notificationbanner.model.animated.AnimatedThreadActivityBannerSingleViewModel;
import com.facebook.messaging.wellbeing.reportingenforcement.plugins.unsend.unsendwarningbanner.UnsendWarningBanner;
import com.facebook.payments.p2p.messenger.plugins.banner.irisnotificationbanner.PaymentIRISNotificationBanner;
import com.facebook.payments.p2p.messenger.plugins.banner.msysbanner.PaymentMsysBanner;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.requesttojoin.PendingJoinRequestsCountMetadata;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.LBi */
/* loaded from: classes9.dex */
public final class C44904LBi implements OY2 {
    public InThreadWarningReinstatedBanner A01;
    public SAYTDisclosureBanner A02;
    public SuggestedReplyDisclosureBanner A03;
    public ThreadCreationBanner A04;
    public GroupChatUpgradeCountdownThreadViewBannerImplementation A05;
    public PinnedMessageThreadViewBannerImplementation A06;
    public SecretConversationLegacyOpenThreadBannerImplementation A07;
    public GroupJoinRequestBanner A08;
    public XacSunsetImplementation A09;
    public LiveLocationActivityBanner A0A;
    public MarketplaceMsysThreadBanner A0B;
    public MarketplaceThreadBanner A0C;
    public LegacyOrcaTvBanner A0D;
    public BusinessInboxOrdersUpsellBanner A0E;
    public MkBotThreadBanner A0F;
    public ThreadMutedActivityBanner A0G;
    public InvoiceCreationBanner A0H;
    public UnsendWarningBanner A0I;
    public PaymentIRISNotificationBanner A0J;
    public PaymentMsysBanner A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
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
    public String[] A0f;
    public final Context A0h;
    public final FbUserSession A0i;
    public final AbstractC90674Kz A0j;
    public final ThreadKey A0k;
    public final InterfaceC165037nE A0m;
    public final C4H2 A0g = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A0l = C1YE.A01;

    public C44904LBi(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey, InterfaceC165037nE interfaceC165037nE) {
        this.A0h = context;
        this.A0i = fbUserSession;
        this.A0k = threadKey;
        this.A0m = interfaceC165037nE;
        this.A0j = abstractC90674Kz;
    }

    public static ThreadCreationBanner A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18P.A1J(context, threadKey);
        ThreadCreationBanner threadCreationBanner = new ThreadCreationBanner();
        threadCreationBanner.A01 = context;
        threadCreationBanner.A02 = fbUserSession;
        threadCreationBanner.A06 = threadKey;
        threadCreationBanner.A04 = C273318u.A00(68277);
        threadCreationBanner.A05 = C273318u.A00(49277);
        threadCreationBanner.A00 = C18N.A0D();
        threadCreationBanner.A03 = C273318u.A01(context, 65790);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadCreationBanner;
    }

    public static InterfaceC164787ml A01(C0M4 c0m4) {
        return (InterfaceC164787ml) c0m4.get();
    }

    public static Boolean A02(C44904LBi c44904LBi, String str) {
        return c44904LBi.A0g.BZU(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x004e A[Catch: Exception -> 0x0074, all -> 0x007a, TryCatch #2 {Exception -> 0x0074, blocks: (B:53:0x0012, B:55:0x0018, B:71:0x0051, B:73:0x005d, B:74:0x006a, B:70:0x004e, B:56:0x001d, B:58:0x0023, B:60:0x0027, B:61:0x002c, B:67:0x0045, B:64:0x0032, B:66:0x0042, B:78:0x0070, B:79:0x0073), top: B:93:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (this.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0l;
            c1ye.A02("messaging.business.ads.inthreadwarning.reinstatedbanner.InThreadWarningReinstatedBanner");
            try {
                try {
                    Boolean boolA02 = A02(this, "com.facebook.messaging.business.ads.inthreadwarning.plugins.BusinessAdsInthreadwarningKillSwitch");
                    if (boolA02 != null) {
                        zBooleanValue = boolA02.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC46722MNc.A00;
                        if (i2 != i || (bool = AbstractC46722MNc.A01) == null) {
                            if (AbstractC46722MNc.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.business.ads.inthreadwarning.BusinessAdsInthreadwarningKillSwitch");
                                try {
                                    try {
                                        AbstractC46722MNc.A01 = true;
                                        AbstractC46722MNc.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC46722MNc.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        ThreadKey threadKey = this.A0k;
                        C24750yX.A0G(threadKey, 0);
                        if (ThreadKey.A0q(threadKey)) {
                            this.A01 = new InThreadWarningReinstatedBanner(this.A0i, this.A0h);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0L = obj;
                    }
                } catch (Exception e2) {
                    this.A0L = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0L != C1Y5.A03;
    }

    private boolean A04() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0M == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0l;
            c1ye.A02("messaging.business.suggestasyoutype.disclosure.SAYTDisclosureBanner");
            try {
                try {
                    Boolean boolA02 = A02(this, "com.facebook.messaging.business.plugins.suggestasyoutype.SAYTKillSwitch");
                    if (boolA02 != null) {
                        zA00 = boolA02.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180318dr.A00 != i || (bool = AbstractC180318dr.A01) == null) ? AbstractC180318dr.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        this.A02 = new SAYTDisclosureBanner(this.A0i, this.A0h);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0M = obj;
                } catch (Exception e) {
                    this.A0M = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0M != C1Y5.A03;
    }

    private boolean A05() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0l;
            c1ye.A02("messaging.business.suggestedreply.disclosure.SuggestedReplyDisclosureBanner");
            try {
                try {
                    Boolean boolA02 = A02(this, "com.facebook.messaging.business.plugins.suggestedreply.SuggestedReplyKillSwitch");
                    if (boolA02 != null) {
                        zA00 = boolA02.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180308dq.A00 != i || (bool = AbstractC180308dq.A01) == null) ? AbstractC180308dq.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        this.A03 = new SuggestedReplyDisclosureBanner(this.A0i, this.A0h);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0N = obj;
                } catch (Exception e) {
                    this.A0N = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0N != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0061 A[Catch: Exception -> 0x0095, all -> 0x009b, TryCatch #3 {Exception -> 0x0095, blocks: (B:52:0x0012, B:54:0x0018, B:70:0x0064, B:72:0x007f, B:73:0x008b, B:69:0x0061, B:55:0x001d, B:57:0x0023, B:59:0x0027, B:60:0x002c, B:66:0x0058, B:63:0x0032, B:65:0x0055, B:77:0x0091, B:78:0x0094), top: B:92:0x0012, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (this.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0l;
            c1ye.A02("messaging.business.threadcreation.banner.ThreadCreationBanner");
            try {
                try {
                    Boolean boolA02 = A02(this, "com.facebook.messaging.business.plugins.threadcreation.ThreadCreationKillSwitch");
                    if (boolA02 != null) {
                        zBooleanValue = boolA02.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC46724MNe.A00;
                        if (i2 != i || (bool = AbstractC46724MNe.A01) == null) {
                            if (AbstractC46724MNe.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.business.threadcreation.ThreadCreationKillSwitch");
                                try {
                                    try {
                                        FbUserSession fbUserSessionA02 = C1BN.A02();
                                        AbstractC272018e.A05(147717);
                                        AbstractC46724MNe.A01 = C18P.A0b(C1CO.A0A(fbUserSessionA02), 36314360804614532L);
                                        AbstractC46724MNe.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC46724MNe.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A0i;
                        C24750yX.A0G(fbUserSession, 0);
                        AbstractC272018e.A05(147717);
                        if (C18N.A1X(C1CO.A08(), 36314360804614532L)) {
                            this.A04 = A00(this.A0h, fbUserSession, this.A0k);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0O = obj;
                    }
                } catch (Exception e2) {
                    this.A0O = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0O != C1Y5.A03;
    }

    private boolean A07() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0l;
            c1ye.A02("messaging.communitymessaging.groupchatupgrades.countdownthreadviewbanner.GroupChatUpgradeCountdownThreadViewBannerImplementation");
            try {
                try {
                    Boolean boolA02 = A02(this, "com.facebook.messaging.communitymessaging.plugins.groupchatupgrades.CommunitymessagingGroupchatupgradesKillSwitch");
                    if (boolA02 != null) {
                        zA00 = boolA02.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (LCQ.A00 != i || (bool = LCQ.A01) == null) ? LCQ.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        this.A05 = new GroupChatUpgradeCountdownThreadViewBannerImplementation(this.A0h, this.A0i, this.A0k, this.A0m);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0P = obj;
                } catch (Exception e) {
                    this.A0P = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0P != C1Y5.A03;
    }

    private boolean A08() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0Q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0l;
            c1ye.A02("messaging.communitymessaging.pinnedmessages.pinnedmessagethreadviewbanner.PinnedMessageThreadViewBannerImplementation");
            try {
                try {
                    Boolean boolA02 = A02(this, "com.facebook.messaging.communitymessaging.plugins.pinnedmessages.CommunitymessagingPinnedmessagesKillSwitch");
                    if (boolA02 != null) {
                        zA00 = boolA02.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (LCP.A00 != i || (bool = LCP.A01) == null) ? LCP.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A0h;
                        ThreadKey threadKey = this.A0k;
                        FbUserSession fbUserSession = this.A0i;
                        C24750yX.A0H(threadKey, 1, fbUserSession);
                        if (!ThreadKey.A0i(threadKey)) {
                            if (threadKey.A1R()) {
                                AbstractC272018e.A05(68109);
                                if (C18N.A1X(C1CO.A03(), 72341903693062043L)) {
                                }
                                this.A0Q = obj;
                            }
                            obj = C1Y5.A03;
                            this.A0Q = obj;
                        }
                        this.A06 = new PinnedMessageThreadViewBannerImplementation(context, fbUserSession, threadKey, this.A0m);
                        obj = C1Y5.A02;
                        this.A0Q = obj;
                    } else {
                        obj = C1Y5.A03;
                        this.A0Q = obj;
                    }
                } catch (Exception e) {
                    this.A0Q = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0Q != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0046 A[Catch: Exception -> 0x004b, all -> 0x0051, TryCatch #1 {Exception -> 0x004b, blocks: (B:36:0x0012, B:38:0x0018, B:41:0x0023, B:43:0x0030, B:45:0x0038, B:47:0x0048, B:46:0x0046, B:39:0x001d), top: B:59:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A09() {
        Object obj;
        if (this.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0l;
            c1ye.A02("messaging.cutover.secretconversations.legacyopenthreadbanner.SecretConversationLegacyOpenThreadBannerImplementation");
            try {
                try {
                    Boolean boolA02 = A02(this, "com.facebook.messaging.cutover.plugins.CutoverKillSwitch");
                    if (boolA02 != null ? boolA02.booleanValue() : AbstractC44813L6s.A1H(c1ye, atomicIntegerA15)) {
                        FbUserSession fbUserSession = this.A0i;
                        ThreadKey threadKey = this.A0k;
                        AbstractC93754aD.A1N(fbUserSession, threadKey, 1);
                        if (threadKey.A1W()) {
                            AnonymousClass289 anonymousClass289 = C171167ys.A0G;
                            if (AbstractC171177yt.A00(threadKey)) {
                                this.A07 = new SecretConversationLegacyOpenThreadBannerImplementation(this.A0h, fbUserSession, threadKey, this.A0m);
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            this.A0R = obj;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:46:0x0024 A[Catch: Exception -> 0x004f, all -> 0x0055, TryCatch #0 {Exception -> 0x004f, blocks: (B:40:0x0012, B:42:0x0018, B:47:0x0027, B:49:0x0033, B:51:0x0039, B:53:0x003f, B:54:0x004c, B:46:0x0024, B:43:0x001d), top: B:66:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0A() {
        Object obj;
        if (this.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0l;
            c1ye.A02("messaging.groups.core.banner.joinrequest.GroupJoinRequestBanner");
            try {
                try {
                    Boolean boolA02 = A02(this, "com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch");
                    if (boolA02 != null ? boolA02.booleanValue() : ECJ.A1Z(c1ye, atomicIntegerA15)) {
                        ThreadKey threadKey = this.A0k;
                        C24750yX.A0G(threadKey, 0);
                        if (threadKey.A1L() || threadKey.A18() || threadKey.A17()) {
                            this.A08 = new GroupJoinRequestBanner(this.A0i, this.A0h);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0S = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:71:0x0057 A[Catch: Exception -> 0x007f, all -> 0x0085, TryCatch #0 {Exception -> 0x007f, blocks: (B:54:0x0012, B:56:0x0018, B:72:0x005a, B:74:0x0066, B:75:0x0075, B:71:0x0057, B:57:0x001d, B:59:0x0023, B:61:0x0027, B:62:0x002c, B:68:0x004e, B:65:0x0032, B:67:0x004b, B:79:0x007b, B:80:0x007e), top: B:92:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0B() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (this.A0T == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0l;
            c1ye.A02("messaging.interop.banner.xacsunset.XacSunsetImplementation");
            try {
                try {
                    Boolean boolA02 = A02(this, "com.facebook.messaging.interop.plugins.banner.InteropBannerKillSwitch");
                    if (boolA02 != null) {
                        zBooleanValue = boolA02.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC46729MNj.A00;
                        if (i2 != i || (bool = AbstractC46729MNj.A01) == null) {
                            if (AbstractC46729MNj.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.interop.banner.InteropBannerKillSwitch");
                                try {
                                    try {
                                        AbstractC46729MNj.A01 = C18P.A0b(C1CO.A08(), 2342164757362002054L);
                                        AbstractC46729MNj.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC46729MNj.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        ThreadKey threadKey = this.A0k;
                        C24750yX.A0G(threadKey, 0);
                        if (threadKey.A1R()) {
                            this.A09 = new XacSunsetImplementation(this.A0h, this.A0i, threadKey, this.A0m);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0T = obj;
                    }
                } catch (Exception e2) {
                    this.A0T = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0T != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0033 A[Catch: Exception -> 0x0067, all -> 0x006d, TryCatch #0 {Exception -> 0x0067, blocks: (B:41:0x0012, B:43:0x0018, B:53:0x0036, B:55:0x0059, B:56:0x0064, B:52:0x0033, B:44:0x001d, B:46:0x0023, B:48:0x0027, B:49:0x002c), top: B:68:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0C() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0U == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0l;
            c1ye.A02("messaging.livelocation.core.activitybanner.LiveLocationActivityBanner");
            try {
                try {
                    Boolean boolA02 = A02(this, "com.facebook.messaging.livelocation.plugins.core.LiveLocationKillSwitch");
                    if (boolA02 != null) {
                        zA00 = boolA02.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C97U.A00 != i || (bool = C97U.A01) == null) ? C97U.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A0i;
                        ThreadKey threadKey = this.A0k;
                        AbstractC93754aD.A1N(fbUserSession, threadKey, 1);
                        C142996mO c142996mO = (C142996mO) C272118f.A01(67921);
                        C24750yX.A0C(threadKey.A0z());
                        if (!C142996mO.A00(c142996mO, r0).isEmpty()) {
                            this.A0A = new LiveLocationActivityBanner(fbUserSession, this.A0h);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0U = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:49:0x0051 A[Catch: Exception -> 0x0056, all -> 0x005c, TryCatch #0 {Exception -> 0x0056, blocks: (B:38:0x0012, B:40:0x0018, B:46:0x0030, B:48:0x003d, B:50:0x0053, B:49:0x0051, B:41:0x001d, B:43:0x0025, B:44:0x002a), top: B:62:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0D() {
        boolean zBooleanValue;
        Object obj;
        if (this.A0V == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0l;
            c1ye.A02("messaging.marketplace.banner.marketplacemsysthreadbanner.MarketplaceMsysThreadBanner");
            try {
                try {
                    Boolean boolA02 = A02(this, "com.facebook.messaging.marketplace.banner.plugins.MarketplaceThreadBannerKillSwitch");
                    if (boolA02 != null) {
                        zBooleanValue = boolA02.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = LC9.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : LC9.A01(c1ye, atomicIntegerA15, i);
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A0i;
                        ThreadKey threadKey = this.A0k;
                        C24750yX.A0G(threadKey, 1);
                        if (threadKey.A1P()) {
                            C272118f.A01(67424);
                            this.A0B = new MarketplaceMsysThreadBanner(this.A0h, fbUserSession, threadKey, this.A0m);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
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

    private boolean A0E() {
        boolean zBooleanValue;
        Object obj;
        if (this.A0W == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0l;
            c1ye.A02("messaging.marketplace.banner.marketplacethreadbanner.MarketplaceThreadBanner");
            try {
                try {
                    Boolean boolA02 = A02(this, "com.facebook.messaging.marketplace.banner.plugins.MarketplaceThreadBannerKillSwitch");
                    if (boolA02 != null) {
                        zBooleanValue = boolA02.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = LC9.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : LC9.A01(c1ye, atomicIntegerA15, i);
                    }
                    if (zBooleanValue) {
                        this.A0C = new MarketplaceThreadBanner(this.A0i, this.A0h);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0W = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:78:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0099 A[Catch: Exception -> 0x00a5, all -> 0x00ab, TryCatch #3 {Exception -> 0x00a5, blocks: (B:58:0x0012, B:60:0x0018, B:74:0x004d, B:76:0x0069, B:79:0x007a, B:83:0x008d, B:85:0x009b, B:84:0x0099, B:61:0x001d, B:63:0x0023, B:65:0x0027, B:66:0x002c, B:72:0x0045, B:69:0x0032, B:71:0x0042, B:89:0x00a1, B:90:0x00a4), top: B:104:0x0012, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0F() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (this.A0X == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0l;
            c1ye.A02("messaging.msys.thread.banner.experimental.legacytv.legacyopenthreadbanner.LegacyOrcaTvBanner");
            try {
                try {
                    Boolean boolA02 = A02(this, "com.facebook.messaging.msys.thread.banner.experimental.plugins.legacytv.MsysThreadBannerExperimentalLegacytvKillSwitch");
                    if (boolA02 != null) {
                        zBooleanValue = boolA02.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC46730MNk.A00;
                        if (i2 != i || (bool = AbstractC46730MNk.A01) == null) {
                            if (AbstractC46730MNk.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.msys.thread.banner.experimental.legacytv.MsysThreadBannerExperimentalLegacytvKillSwitch");
                                try {
                                    try {
                                        AbstractC46730MNk.A01 = true;
                                        AbstractC46730MNk.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC46730MNk.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A0i;
                        C24750yX.A0G(fbUserSession, 0);
                        boolean zA1U = AnonymousClass001.A1U(C272118f.A01(98454));
                        if (AbstractC272018e.A05(66263) != TriState.YES) {
                            boolean z = C18N.A1X(C1CO.A08(), 36310572643910110L);
                            boolean zA1X = C18N.A1X(C1CO.A08(), 36325746762996466L);
                            if ((zA1U || z) && !zA1X) {
                                this.A0D = new LegacyOrcaTvBanner(fbUserSession, this.A0k);
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            this.A0X = obj;
                        }
                    }
                } catch (Exception e2) {
                    this.A0X = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0X != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0033 A[Catch: Exception -> 0x0062, all -> 0x0068, TryCatch #1 {Exception -> 0x0062, blocks: (B:42:0x0012, B:44:0x0018, B:54:0x0036, B:56:0x0044, B:58:0x0053, B:59:0x005f, B:53:0x0033, B:45:0x001d, B:47:0x0023, B:49:0x0027, B:50:0x002c), top: B:71:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0G() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0Y == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0l;
            c1ye.A02("messaging.nativepagereply.orders.threadviewbanner.BusinessInboxOrdersUpsellBanner");
            try {
                try {
                    Boolean boolA02 = A02(this, "com.facebook.messaging.nativepagereply.plugins.orders.BiiMOrdersKillSwitch");
                    if (boolA02 != null) {
                        zA00 = boolA02.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C97V.A00 != i || (bool = C97V.A01) == null) ? C97V.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A0i;
                        C24750yX.A0G(fbUserSession, 0);
                        if (C1CL.A02(fbUserSession).mIsPageContext && C18N.A1X(C1CO.A08(), 36317478950941260L)) {
                            this.A0E = AbstractC47216MeP.A00(this.A0h, fbUserSession, this.A0m);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0Y = obj;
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

    private boolean A0H() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0Z == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0l;
            c1ye.A02("messaging.neo.banner.mkbotthreadbanner.MkBotThreadBanner");
            try {
                try {
                    Boolean boolA02 = A02(this, "com.facebook.messaging.neo.plugins.banner.NeoBannerKillSwitch");
                    if (boolA02 != null) {
                        zA00 = boolA02.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (LCO.A00 != i || (bool = LCO.A01) == null) ? LCO.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        this.A0F = new MkBotThreadBanner();
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0Z = obj;
                } catch (Exception e) {
                    this.A0Z = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0Z != C1Y5.A03;
    }

    private boolean A0I() {
        boolean zBooleanValue;
        Object obj;
        if (this.A0a == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0l;
            c1ye.A02("messaging.notify.mute.activitybanner.ThreadMutedActivityBanner");
            try {
                try {
                    Boolean boolA02 = A02(this, "com.facebook.messaging.notify.plugins.mute.NotifyMuteKillSwitch");
                    if (boolA02 != null) {
                        zBooleanValue = boolA02.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C2US.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C2US.A01(c1ye, atomicIntegerA15, i);
                    }
                    if (zBooleanValue) {
                        this.A0G = new ThreadMutedActivityBanner(this.A0h, this.A0i, this.A0k);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0a = obj;
                } catch (Exception e) {
                    this.A0a = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0a != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x005e A[Catch: Exception -> 0x009c, all -> 0x00a2, TryCatch #1 {Exception -> 0x009c, blocks: (B:61:0x0012, B:63:0x0018, B:77:0x004d, B:81:0x0061, B:83:0x0067, B:85:0x007c, B:87:0x0082, B:88:0x008b, B:89:0x008e, B:80:0x005e, B:64:0x001d, B:66:0x0023, B:68:0x0027, B:69:0x002c, B:75:0x0045, B:72:0x0032, B:74:0x0042, B:95:0x0098, B:96:0x009b), top: B:108:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0J() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        User userA0f;
        if (this.A0b == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0l;
            c1ye.A02("messaging.payments.invoicecreation.banner.InvoiceCreationBanner");
            try {
                try {
                    Boolean boolA02 = A02(this, "com.facebook.messaging.payments.plugins.invoicecreation.PaymentsInvoicecreationKillSwitch");
                    if (boolA02 != null) {
                        zBooleanValue = boolA02.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC46736MNq.A00;
                        if (i2 != i || (bool = AbstractC46736MNq.A01) == null) {
                            if (AbstractC46736MNq.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.payments.invoicecreation.PaymentsInvoicecreationKillSwitch");
                                try {
                                    try {
                                        AbstractC46736MNq.A01 = true;
                                        AbstractC46736MNq.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC46736MNq.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A0i;
                        ThreadKey threadKey = this.A0k;
                        AbstractC272018e.A05(99179);
                        C24750yX.A0G(fbUserSession, 0);
                        if ((threadKey == null || !ThreadKey.A0q(threadKey) || (userA0f = ECI.A0f((C48332Ba) C1C7.A05(fbUserSession, 65744), String.valueOf(threadKey.A05))) == null || !userA0f.A0D()) && !LCA.A00(fbUserSession, threadKey)) {
                            obj = C1Y5.A03;
                        } else {
                            this.A0H = new InvoiceCreationBanner();
                            obj = C1Y5.A02;
                        }
                        this.A0b = obj;
                    }
                } catch (Exception e2) {
                    this.A0b = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0b != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x004e A[Catch: Exception -> 0x007b, all -> 0x0081, TryCatch #1 {Exception -> 0x007b, blocks: (B:52:0x0012, B:54:0x0018, B:70:0x0051, B:72:0x0068, B:73:0x0071, B:69:0x004e, B:55:0x001d, B:57:0x0023, B:59:0x0027, B:60:0x002c, B:66:0x0045, B:63:0x0032, B:65:0x0042, B:77:0x0077, B:78:0x007a), top: B:90:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0K() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (this.A0c == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0l;
            c1ye.A02("messaging.wellbeing.reportingenforcement.unsend.unsendwarningbanner.UnsendWarningBanner");
            try {
                try {
                    Boolean boolA02 = A02(this, "com.facebook.messaging.wellbeing.reportingenforcement.plugins.unsend.WellbeingReportingenforcementUnsendKillSwitch");
                    if (boolA02 != null) {
                        zBooleanValue = boolA02.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = MO0.A00;
                        if (i2 != i || (bool = MO0.A01) == null) {
                            if (MO0.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.wellbeing.reportingenforcement.unsend.WellbeingReportingenforcementUnsendKillSwitch");
                                try {
                                    try {
                                        MO0.A01 = true;
                                        MO0.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = MO0.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A0i;
                        Context context = this.A0h;
                        C24750yX.A0G(fbUserSession, 0);
                        if (((C82Y) AbstractC272018e.A05(67958)).A02(fbUserSession)) {
                            this.A0I = new UnsendWarningBanner(fbUserSession, context);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0c = obj;
                    }
                } catch (Exception e2) {
                    this.A0c = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0c != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0033 A[Catch: Exception -> 0x0060, all -> 0x0066, TryCatch #0 {Exception -> 0x0060, blocks: (B:41:0x0012, B:43:0x0018, B:53:0x0036, B:55:0x0052, B:56:0x005d, B:52:0x0033, B:44:0x001d, B:46:0x0023, B:48:0x0027, B:49:0x002c), top: B:68:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0L() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0d == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0l;
            c1ye.A02("payments.p2p.messenger.banner.irisnotificationbanner.PaymentIRISNotificationBanner");
            try {
                try {
                    Boolean boolA02 = A02(this, "com.facebook.payments.p2p.messenger.plugins.banner.P2pMessengerBannerKillSwitch");
                    if (boolA02 != null) {
                        zA00 = boolA02.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (LCL.A00 != i || (bool = LCL.A01) == null) ? LCL.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A0h;
                        if (C18N.A1X(AbstractC44812L6r.A0e(((C182898j8) AbstractC272018e.A05(68409)).A00), 36312651410773368L)) {
                            this.A0J = new PaymentIRISNotificationBanner(this.A0i, context);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0d = obj;
                    }
                } catch (Exception e) {
                    this.A0d = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0d != C1Y5.A03;
    }

    private boolean A0M() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0e == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0l;
            c1ye.A02("payments.p2p.messenger.banner.msysbanner.PaymentMsysBanner");
            try {
                try {
                    Boolean boolA02 = A02(this, "com.facebook.payments.p2p.messenger.plugins.banner.P2pMessengerBannerKillSwitch");
                    if (boolA02 != null) {
                        zA00 = boolA02.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (LCL.A00 != i || (bool = LCL.A01) == null) ? LCL.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A0i;
                        C272118f.A01(67424);
                        this.A0K = new PaymentMsysBanner(this.A0h, fbUserSession, this.A0k, this.A0m);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0e = obj;
                } catch (Exception e) {
                    this.A0e = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0e != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r1v20, types: [boolean, int] */
    @Override // p000X.OY2
    public String[] B1f() {
        String[] strArr = this.A0f;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A0K() ? 1 : 0);
            int i3 = A1N;
            if (A0I()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A0J()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A0E()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A06()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A0L()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A0M()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A03()) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (A0C()) {
                i10 = i9 + 1;
            }
            int i11 = i10;
            if (A0A()) {
                i11 = i10 + 1;
            }
            int i12 = i11;
            if (A0H()) {
                i12 = i11 + 1;
            }
            int i13 = i12;
            if (A05()) {
                i13 = i12 + 1;
            }
            int i14 = i13;
            if (A0D()) {
                i14 = i13 + 1;
            }
            int i15 = i14;
            if (A04()) {
                i15 = i14 + 1;
            }
            int i16 = i15;
            if (A0G()) {
                i16 = i15 + 1;
            }
            int i17 = i16;
            if (A08()) {
                i17 = i16 + 1;
            }
            int i18 = i17;
            if (A0B()) {
                i18 = i17 + 1;
            }
            int i19 = i18;
            if (A07()) {
                i19 = i18 + 1;
            }
            int i20 = i19;
            if (A09()) {
                i20 = i19 + 1;
            }
            int i21 = i20;
            if (A0F()) {
                i21 = i20 + 1;
            }
            this.A00 = i21;
            i2 = i21;
        }
        String[] strArr2 = new String[i2];
        int i22 = 0;
        if (A0K()) {
            strArr2[0] = "unsend_warning_banner";
            i22 = 1;
        }
        if (A0I()) {
            strArr2[i22] = "thread_muted_banner";
            i22++;
        }
        if (A0J()) {
            strArr2[i22] = "invoice_creation_banner";
            i22++;
        }
        if (A0E()) {
            strArr2[i22] = "marketplace_thread_banner";
            i22++;
        }
        if (A06()) {
            strArr2[i22] = "thread_creation_banner";
            i22++;
        }
        if (A0L()) {
            strArr2[i22] = "payment_iris_banner";
            i22++;
        }
        if (A0M()) {
            strArr2[i22] = "payment_msys_banner";
            i22++;
        }
        if (A03()) {
            strArr2[i22] = "in_thread_warning_reinstated_banner";
            i22++;
        }
        if (A0C()) {
            strArr2[i22] = "live_location_banner";
            i22++;
        }
        if (A0A()) {
            strArr2[i22] = "group_join_request_banner";
            i22++;
        }
        if (A0H()) {
            strArr2[i22] = "messenger_kids_bot_thread_banner";
            i22++;
        }
        if (A05()) {
            strArr2[i22] = "suggested_reply_disclosure_banner";
            i22++;
        }
        if (A0D()) {
            strArr2[i22] = "marketplace_thread_msys_banner";
            i22++;
        }
        if (A04()) {
            strArr2[i22] = "suggest_as_you_type_disclosure_banner";
            i22++;
        }
        if (A0G()) {
            strArr2[i22] = "business_inbox_orders_upsell_banner";
            i22++;
        }
        if (A08()) {
            strArr2[i22] = "pinned_message_banner";
            i22++;
        }
        if (A0B()) {
            strArr2[i22] = "xac_sunset_banner";
            i22++;
        }
        if (A07()) {
            strArr2[i22] = "group_chat_upgrade_countdown_banner";
            i22++;
        }
        if (A09()) {
            strArr2[i22] = "secret_conversation_open_thread_banner";
            i22++;
        }
        if (A0F()) {
            strArr2[i22] = "legacy_orca_tv_banner";
        }
        this.A0f = strArr2;
        return strArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0071 A[Catch: Exception -> 0x09d6, all -> 0x09d8, TRY_LEAVE, TryCatch #5 {Exception -> 0x09d6, blocks: (B:295:0x002e, B:297:0x0039, B:299:0x003d, B:301:0x0057, B:303:0x006a, B:304:0x0071, B:310:0x00a3, B:312:0x00b1, B:314:0x00b5, B:315:0x00c6, B:317:0x00ef, B:319:0x00f3, B:320:0x00f7, B:322:0x0100, B:321:0x00fc, B:367:0x0560, B:370:0x056f, B:372:0x0575, B:374:0x0584, B:419:0x06e2, B:422:0x06f4, B:424:0x06fa, B:426:0x06fe, B:428:0x070d, B:527:0x098e, B:429:0x074e, B:477:0x0850, B:479:0x085b, B:481:0x0861, B:483:0x0869, B:489:0x0898, B:495:0x08b5, B:501:0x08ee, B:503:0x08fe, B:509:0x091b, B:515:0x0938, B:517:0x0943, B:523:0x095e, B:526:0x096f, B:528:0x0992, B:530:0x0998, B:532:0x099c, B:535:0x09a5, B:537:0x09ab, B:538:0x09b2, B:541:0x09bb), top: B:569:0x001e, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0828 A[Catch: Exception -> 0x082d, all -> 0x082f, TRY_LEAVE, TryCatch #1 {Exception -> 0x082d, blocks: (B:380:0x05f4, B:382:0x05fe, B:384:0x0602, B:386:0x060e, B:388:0x0616, B:390:0x0621, B:392:0x0629, B:394:0x0633, B:396:0x063b, B:398:0x063f, B:400:0x0649, B:402:0x0652, B:403:0x065c, B:405:0x0662, B:409:0x066a, B:411:0x0670, B:413:0x0676, B:465:0x0828, B:445:0x0795, B:447:0x07a6, B:449:0x07ae, B:451:0x07be, B:453:0x07c4, B:455:0x07ca, B:464:0x081f, B:456:0x07cc, B:458:0x07db, B:459:0x0805, B:461:0x0815, B:463:0x081b), top: B:566:0x05e4, outer: #7 }] */
    @Override // p000X.OY2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CMP(C60P c60p, LC1 lc1, String str) {
        long j;
        ThreadSummary threadSummary;
        C6YA c6ya;
        int size;
        AdContextData adContextData;
        AnimatedThreadActivityBannerDataModel animatedThreadActivityBannerDataModel;
        AnimatedThreadActivityBannerSingleViewModel animatedThreadActivityBannerSingleViewModel;
        Long l;
        ThreadSummary threadSummary2;
        MarketplaceThreadData marketplaceThreadData;
        String str2;
        boolean zA0F;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = this.A0l;
        c1ye.A05("messaging.threadview.banner.ThreadViewBannerInterfaceSpec", "onPrimaryDataChanged");
        try {
            try {
                try {
                    if (str.equals("unsend_warning_banner") && A0K()) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.wellbeing.reportingenforcement.unsend.unsendwarningbanner.UnsendWarningBanner", "onPrimaryDataChanged");
                        UnsendWarningBanner unsendWarningBanner = this.A0I;
                        Context context = this.A0h;
                        AbstractC93764aE.A13(context, c60p, lc1);
                        ThreadSummary threadSummary3 = c60p.A02;
                        if (threadSummary3 != null && unsendWarningBanner.A00 == null) {
                            unsendWarningBanner.A00 = new Ny8(1, context, threadSummary3, lc1, unsendWarningBanner);
                            ThreadKey threadKey = threadSummary3.A0i;
                            C24750yX.A0C(threadKey);
                            C82Y c82y = unsendWarningBanner.A05;
                            if (c82y.A02(unsendWarningBanner.A01)) {
                                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c82y.A00);
                                C28051Cd c28051Cd = C1DM.A4D;
                                if (fbSharedPreferencesA0B.Ac7(C5S3.A04(threadKey), false)) {
                                    UnsendWarningBanner.A00(context, unsendWarningBanner.A01, threadSummary3, lc1, unsendWarningBanner);
                                } else {
                                    lc1.A00();
                                    C82Y c82y2 = unsendWarningBanner.A05;
                                    C4GU c4gu = unsendWarningBanner.A00;
                                    FbSharedPreferences fbSharedPreferencesA0B2 = C273418w.A0B(c82y2.A00);
                                    C28051Cd c28051Cd2 = C1DM.A4D;
                                    C28051Cd c28051CdA04 = C5S3.A04(threadKey);
                                    C24750yX.A0F(c4gu);
                                    fbSharedPreferencesA0B2.CmX(c4gu, c28051CdA04);
                                }
                            }
                        }
                    } else if (str.equals("thread_muted_banner") && A0I()) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.notify.mute.activitybanner.ThreadMutedActivityBanner", "onPrimaryDataChanged");
                        ThreadMutedActivityBanner threadMutedActivityBanner = this.A0G;
                        C24750yX.A0G(c60p, 0);
                        C24750yX.A0G(lc1, 1);
                        if (threadMutedActivityBanner.A01 == null || threadMutedActivityBanner.A00 == null) {
                            Context context2 = threadMutedActivityBanner.A03;
                            FbUserSession fbUserSession = threadMutedActivityBanner.A04;
                            ThreadKey threadKey2 = threadMutedActivityBanner.A0D;
                            C28051Cd c28051Cd3 = C1DM.A4D;
                            threadMutedActivityBanner.A01 = C5S3.A07(threadKey2);
                            threadMutedActivityBanner.A00 = new LCZ(context2, fbUserSession, threadKey2, threadMutedActivityBanner, c60p, lc1);
                            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) threadMutedActivityBanner.A07.A00.get();
                            C28051Cd c28051Cd4 = threadMutedActivityBanner.A01;
                            if (c28051Cd4 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            C4GU c4gu2 = threadMutedActivityBanner.A00;
                            if (c4gu2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            fbSharedPreferences.CmX(c4gu2, c28051Cd4);
                        }
                        threadMutedActivityBanner.A00(threadMutedActivityBanner.A03, threadMutedActivityBanner.A04, threadMutedActivityBanner.A0D, c60p, lc1);
                    } else {
                        try {
                            try {
                                if (str.equals("marketplace_thread_banner") && A0E()) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.marketplace.banner.marketplacethreadbanner.MarketplaceThreadBanner", "onPrimaryDataChanged");
                                    MarketplaceThreadBanner marketplaceThreadBanner = this.A0C;
                                    Context context3 = this.A0h;
                                    ThreadKey threadKey3 = this.A0k;
                                    InterfaceC165037nE interfaceC165037nE = this.A0m;
                                    if (c60p == null || (threadSummary2 = c60p.A02) == null || (marketplaceThreadData = threadSummary2.A0l) == null || marketplaceThreadData.A05 == null) {
                                        lc1.A00();
                                        marketplaceThreadBanner.A03.A0C();
                                        marketplaceThreadBanner.A00 = null;
                                        marketplaceThreadBanner.A01 = false;
                                    } else if (!marketplaceThreadBanner.A01) {
                                        marketplaceThreadBanner.A01 = true;
                                        Fragment fragmentApi = interfaceC165037nE.Api();
                                        if (fragmentApi != null) {
                                            MWF mwf = (MWF) marketplaceThreadBanner.A04.get();
                                            C0X0 childFragmentManager = fragmentApi.getChildFragmentManager();
                                            mwf.A00 = childFragmentManager;
                                            ((C135266Vw) mwf.A0P.get()).A00 = childFragmentManager;
                                            ((C6W1) mwf.A0O.get()).A00 = childFragmentManager;
                                            ((C7LA) mwf.A0G.get()).A01 = childFragmentManager;
                                            ((C7LA) mwf.A0H.get()).A01 = childFragmentManager;
                                            ((C7LA) mwf.A0U.get()).A01 = childFragmentManager;
                                            ((C6WP) mwf.A0E.get()).A00 = childFragmentManager;
                                            ((C6WN) mwf.A0C.get()).A00 = childFragmentManager;
                                            ((C6WG) mwf.A0I.get()).A00 = childFragmentManager;
                                            ((C6WI) mwf.A0J.get()).A00 = childFragmentManager;
                                            ((C6WH) mwf.A0K.get()).A00 = childFragmentManager;
                                            ((C6WS) mwf.A0S.get()).A00 = childFragmentManager;
                                        }
                                        MWF mwf2 = (MWF) marketplaceThreadBanner.A04.get();
                                        FbUserSession fbUserSession2 = marketplaceThreadBanner.A02;
                                        C6WK c6wk = (C6WK) mwf2.A0B.get();
                                        long jA0w = threadKey3.A0w();
                                        String strValueOf = String.valueOf(jA0w);
                                        c6wk.A00 = strValueOf;
                                        InterfaceC76673fl interfaceC76673fl = mwf2.A0V;
                                        C186188pa c186188pa = (C186188pa) AbstractC272018e.A09(interfaceC76673fl, 169);
                                        mwf2.A0W = c186188pa.A04(ECF.A0A(interfaceC76673fl), "OUT_OF_STOCK");
                                        mwf2.A0X = c186188pa.A04(ECF.A0A(interfaceC76673fl), "IN_STOCK");
                                        mwf2.A0Y = c186188pa.A04(ECF.A0A(interfaceC76673fl), "PENDING");
                                        mwf2.A0Z = c186188pa.A04(ECF.A0A(interfaceC76673fl), "OUT_OF_STOCK");
                                        UserKey userKey = (UserKey) AbstractC272018e.A09(interfaceC76673fl, 66271);
                                        if (userKey == null || userKey.type != EnumC27841Bf.FACEBOOK || (str2 = userKey.f3830id) == null) {
                                            str2 = null;
                                        }
                                        mwf2.A0b = str2;
                                        C0M4 c0m4 = mwf2.A0P;
                                        ((C135266Vw) c0m4.get()).A03 = mwf2.A0b;
                                        C0M4 c0m42 = mwf2.A0O;
                                        ((C6W1) c0m42.get()).A03 = mwf2.A0b;
                                        C0M4 c0m43 = mwf2.A0G;
                                        ((C7LA) c0m43.get()).A05 = mwf2.A0b;
                                        C0M4 c0m44 = mwf2.A0H;
                                        ((C7LA) c0m44.get()).A05 = mwf2.A0b;
                                        ((C7LA) mwf2.A0U.get()).A05 = mwf2.A0b;
                                        C0M4 c0m45 = mwf2.A0S;
                                        ((C6WS) c0m45.get()).A02 = mwf2.A0b;
                                        C0M4 c0m46 = mwf2.A07;
                                        ((C6W5) c0m46.get()).A00 = (C135266Vw) c0m4.get();
                                        C0M4 c0m47 = mwf2.A06;
                                        ((C6W7) c0m47.get()).A00 = (C6W1) c0m42.get();
                                        C0M4 c0m48 = mwf2.A05;
                                        ((C6W8) c0m48.get()).A00 = (C6W2) c0m43.get();
                                        ((C6WK) mwf2.A0B.get()).A03(ImmutableSet.A07(mwf2.A04.get(), c0m48.get(), c0m46.get(), c0m47.get(), mwf2.A08.get(), mwf2.A09.get(), A01(mwf2.A0A), A01(mwf2.A0C), mwf2.A0W, mwf2.A0X, mwf2.A0Y, A01(mwf2.A0D), A01(mwf2.A0E), A01(mwf2.A0F), A01(c0m43), A01(c0m44), A01(mwf2.A0I), A01(mwf2.A0M), A01(mwf2.A0J), A01(mwf2.A0K), A01(mwf2.A0L), A01(mwf2.A0N), A01(mwf2.A0T), A01(c0m4), A01(c0m42), A01(mwf2.A0Q), A01(mwf2.A0R), A01(c0m45)));
                                        C49602NrH c49602NrH = new C49602NrH(context3, fbUserSession2, mwf2, threadSummary2);
                                        ((C7LA) mwf2.A0G.get()).A02 = c49602NrH;
                                        ((C7LA) mwf2.A0H.get()).A02 = c49602NrH;
                                        C0X0 c0x0 = mwf2.A00;
                                        if (c0x0 != null) {
                                            mwf2.A01 = new C49201Njf(0, c0x0, fbUserSession2, mwf2, threadSummary2);
                                            mwf2.A02 = new C42356K4k(context3, c0x0, fbUserSession2, mwf2, threadSummary2);
                                            EXi eXi = (EXi) C28231Dh.A01(context3, 100793);
                                            mwf2.A0a = eXi;
                                            eXi.A00(AbstractC93724aA.A00(1521), mwf2.A01);
                                            mwf2.A0a.A00(AbstractC93724aA.A00(1522), mwf2.A02);
                                        }
                                        ((C135266Vw) mwf2.A0P.get()).A01 = threadSummary2;
                                        ((C6W1) mwf2.A0O.get()).A01 = threadSummary2;
                                        ((C7LA) mwf2.A0G.get()).A03 = threadSummary2;
                                        ((C7LA) mwf2.A0H.get()).A03 = threadSummary2;
                                        ((C7LA) mwf2.A0U.get()).A03 = threadSummary2;
                                        ((AbstractC46230LuO) mwf2.A0M.get()).A00 = threadSummary2;
                                        ((C6WM) mwf2.A08.get()).A00 = threadSummary2;
                                        ((C6WL) mwf2.A04.get()).A02 = threadSummary2;
                                        ((AbstractC46230LuO) mwf2.A0T.get()).A00 = threadSummary2;
                                        mwf2.A0W.A00 = threadSummary2;
                                        mwf2.A0X.A00 = threadSummary2;
                                        mwf2.A0Y.A00 = threadSummary2;
                                        mwf2.A0Z.A00 = threadSummary2;
                                        ((C6WO) mwf2.A0D.get()).A00 = threadSummary2;
                                        ((C6WP) mwf2.A0E.get()).A01 = threadSummary2;
                                        ((C6WR) mwf2.A0R.get()).A00 = threadSummary2;
                                        ((C6W4) mwf2.A0L.get()).A00 = threadSummary2;
                                        ((C6WN) mwf2.A0C.get()).A02 = threadSummary2;
                                        C6W6 c6w6 = ((C6W8) mwf2.A05.get()).A02;
                                        if (c6w6 != null) {
                                            c6w6.A00 = threadSummary2;
                                        }
                                        C6W6 c6w62 = ((C6W5) mwf2.A07.get()).A02;
                                        if (c6w62 != null) {
                                            c6w62.A00 = threadSummary2;
                                        }
                                        C6W6 c6w63 = ((C6W7) mwf2.A06.get()).A02;
                                        if (c6w63 != null) {
                                            c6w63.A00 = threadSummary2;
                                        }
                                        ((C6WQ) mwf2.A0F.get()).A00 = threadSummary2;
                                        ((C6WG) mwf2.A0I.get()).A01 = threadSummary2;
                                        ((C6WI) mwf2.A0J.get()).A01 = threadSummary2;
                                        ((C6WH) mwf2.A0K.get()).A01 = threadSummary2;
                                        ((C6WS) mwf2.A0S.get()).A01 = threadSummary2;
                                        C64352vo c64352voA00 = C64352vo.A00(53);
                                        c64352voA00.A0A(strValueOf, "message_thread_id");
                                        C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
                                        C64352vo c64352voA002 = C64352vo.A00(54);
                                        c64352voA002.A0A(marketplaceThreadData.A05, AbstractC93724aA.A00(1342));
                                        C84793wt c84793wtA002 = C84793wt.A00(c64352voA002);
                                        KJP kjp = new KJP(0, context3, marketplaceThreadBanner, c60p, lc1);
                                        KJP kjp2 = new KJP(1, context3, marketplaceThreadBanner, c60p, lc1);
                                        C95214d3 c95214d3 = marketplaceThreadBanner.A03;
                                        String strA0W = AbstractC10760Rg.A0W(AbstractC93724aA.A00(475), jA0w);
                                        AbstractC93734aB.A1N(c84793wtA00, 267235184257586L);
                                        C44823L7f c44823L7f = new C44823L7f(kjp, 3);
                                        C63942v2 c63942v2 = new C63942v2(kjp, 1);
                                        C0M4 c0m49 = marketplaceThreadBanner.A05;
                                        c95214d3.A09(fbUserSession2, c63942v2, c44823L7f, c84793wtA00, strA0W, C18N.A14(c0m49));
                                        String strA0Z = AbstractC10760Rg.A0Z("item:", marketplaceThreadData.A05);
                                        AbstractC93734aB.A1N(c84793wtA002, 267235184257586L);
                                        c95214d3.A09(fbUserSession2, new C63942v2(kjp2, 1), new C44823L7f(kjp2, 3), c84793wtA002, strA0Z, (Executor) c0m49.get());
                                    }
                                } else {
                                    if (!str.equals("thread_creation_banner") || !A06()) {
                                        try {
                                            try {
                                                if (str.equals("payment_iris_banner") && A0L()) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("payments.p2p.messenger.banner.irisnotificationbanner.PaymentIRISNotificationBanner", "onPrimaryDataChanged");
                                                    PaymentIRISNotificationBanner paymentIRISNotificationBanner = this.A0J;
                                                    ThreadKey threadKey4 = this.A0k;
                                                    FbUserSession fbUserSession3 = this.A0i;
                                                    ThreadSummary threadSummary4 = c60p.A02;
                                                    if (threadSummary4 != null && (animatedThreadActivityBannerDataModel = threadSummary4.A12) != null && "MESSENGER_PAYMENTS".equals(animatedThreadActivityBannerDataModel.A00()) && !animatedThreadActivityBannerDataModel.A01.isEmpty() && (animatedThreadActivityBannerSingleViewModel = (AnimatedThreadActivityBannerSingleViewModel) animatedThreadActivityBannerDataModel.A01.get(0)) != null) {
                                                        String str3 = animatedThreadActivityBannerSingleViewModel.A07;
                                                        if (!AbstractC29281Ij.A0A(str3)) {
                                                            long j2 = Long.parseLong(str3);
                                                            if (Long.valueOf(j2) != null && j2 == threadKey4.A0w() && (l = animatedThreadActivityBannerSingleViewModel.A02) != null && l.longValue() == 0) {
                                                                String str4 = animatedThreadActivityBannerSingleViewModel.A08;
                                                                String str5 = animatedThreadActivityBannerSingleViewModel.A05;
                                                                String str6 = animatedThreadActivityBannerSingleViewModel.A04;
                                                                String queryParameter = null;
                                                                if (str6 != null) {
                                                                    try {
                                                                        queryParameter = C0C4.A04(str6).getQueryParameter("product_id");
                                                                    } catch (NullPointerException unused) {
                                                                    }
                                                                }
                                                                String str7 = animatedThreadActivityBannerSingleViewModel.A06;
                                                                AnimatedThreadActivityBannerButtonModel animatedThreadActivityBannerButtonModel = animatedThreadActivityBannerSingleViewModel.A00;
                                                                String str8 = animatedThreadActivityBannerButtonModel != null ? animatedThreadActivityBannerButtonModel.A01 : null;
                                                                if (str4 != null && queryParameter != null && !TextUtils.isEmpty(str8) && !TextUtils.isEmpty(str7)) {
                                                                    C0M4 c0m410 = paymentIRISNotificationBanner.A00;
                                                                    ((C6UO) c0m410.get()).A02(fbUserSession3, LBH.A0F, LBI.RECEIVE, LBJ.A01);
                                                                    lc1.A01(new C6YA(null, null, null, null, AbstractC47232Mef.A00(new ViewOnClickListenerC48819NbW(paymentIRISNotificationBanner, fbUserSession3, queryParameter, 3), str8), null, null, str7, str5, str4, C135346We.class, null, 0, false));
                                                                    C6UO c6uo = (C6UO) c0m410.get();
                                                                    MZp mZpA04 = C45074LNr.A04("custom");
                                                                    mZpA04.A05("iris_banner_impression");
                                                                    mZpA04.A01(MLA.A0T);
                                                                    c6uo.A06(mZpA04);
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else if (str.equals("in_thread_warning_reinstated_banner") && A03()) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.business.ads.inthreadwarning.reinstatedbanner.InThreadWarningReinstatedBanner", "onPrimaryDataChanged");
                                                    InThreadWarningReinstatedBanner inThreadWarningReinstatedBanner = this.A01;
                                                    C24750yX.A0G(c60p, 0);
                                                    C24750yX.A0G(lc1, 1);
                                                    User user = c60p.A04;
                                                    ThreadSummary threadSummary5 = c60p.A02;
                                                    if (threadSummary5 != null && user != null && user.A0D() && (adContextData = threadSummary5.A0z) != null) {
                                                        FbUserSession fbUserSession4 = inThreadWarningReinstatedBanner.A01;
                                                        ThreadKey threadKey5 = threadSummary5.A0i;
                                                        C24750yX.A0C(threadKey5);
                                                        if (adContextData.A00() == C0RG.A0j) {
                                                            Context context4 = inThreadWarningReinstatedBanner.A00;
                                                            String string = context4.getString(2132021230);
                                                            ECF.A1Y(string);
                                                            c6ya = new C6YA(null, null, null, null, AbstractC47232Mef.A00(new ViewOnClickListenerC34486GaJ(0, adContextData, threadKey5, fbUserSession4, lc1, inThreadWarningReinstatedBanner), C18N.A0t(context4, 2132021228)), null, null, "ls://circleicon?icon=shield&iconColor=staticwhite&circleColor=green", context4.getString(2132021229), string, null, null, 0, false);
                                                            lc1.A01(c6ya);
                                                        } else {
                                                            lc1.A00();
                                                        }
                                                    }
                                                } else if (str.equals("live_location_banner") && A0C()) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.livelocation.core.activitybanner.LiveLocationActivityBanner", "onPrimaryDataChanged");
                                                    this.A0A.A00(this.A0h, this.A0k, c60p, this.A0m, lc1);
                                                } else if (str.equals("group_join_request_banner") && A0A()) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.groups.core.banner.joinrequest.GroupJoinRequestBanner", "onPrimaryDataChanged");
                                                    GroupJoinRequestBanner groupJoinRequestBanner = this.A08;
                                                    Context context5 = this.A0h;
                                                    InterfaceC165037nE interfaceC165037nE2 = this.A0m;
                                                    C24750yX.A0G(context5, 0);
                                                    C18Q.A0W(interfaceC165037nE2, c60p, lc1);
                                                    ThreadSummary threadSummary6 = c60p.A02;
                                                    if (threadSummary6 != null) {
                                                        ThreadKey threadKey6 = threadSummary6.A0i;
                                                        if (threadKey6.A17()) {
                                                            PendingJoinRequestsCountMetadata pendingJoinRequestsCountMetadata = (PendingJoinRequestsCountMetadata) threadSummary6.B06().A00(PendingJoinRequestsCountMetadata.A01);
                                                            if (pendingJoinRequestsCountMetadata != null) {
                                                                long j3 = pendingJoinRequestsCountMetadata.A00;
                                                                if (j3 > 0 && GroupJoinRequestBanner.A01(groupJoinRequestBanner, threadSummary6)) {
                                                                    size = (int) j3;
                                                                    lc1.A01(GroupJoinRequestBanner.A00(context5, groupJoinRequestBanner, threadSummary6, interfaceC165037nE2, size));
                                                                }
                                                            }
                                                            lc1.A00();
                                                        } else if (((C54182bI) C272118f.A01(67425)).A00(threadKey6)) {
                                                            ((C140206hE) AbstractC272018e.A05(66870)).A00(null, Long.valueOf(threadKey6.A0x())).addResultCallback(ECH.A18(groupJoinRequestBanner.A04), new C30259EFm(2, context5, interfaceC165037nE2, lc1, groupJoinRequestBanner, threadSummary6));
                                                        } else {
                                                            ImmutableList immutableList = threadSummary6.Aqk().A06.A02.A00;
                                                            if (!immutableList.isEmpty() && GroupJoinRequestBanner.A01(groupJoinRequestBanner, threadSummary6)) {
                                                                size = immutableList.size();
                                                                lc1.A01(GroupJoinRequestBanner.A00(context5, groupJoinRequestBanner, threadSummary6, interfaceC165037nE2, size));
                                                            }
                                                            lc1.A00();
                                                        }
                                                    } else {
                                                        lc1.A00();
                                                    }
                                                } else if (str.equals("marketplace_thread_msys_banner") && A0D()) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.marketplace.banner.marketplacemsysthreadbanner.MarketplaceMsysThreadBanner", "onPrimaryDataChanged");
                                                    MarketplaceMsysThreadBanner marketplaceMsysThreadBanner = this.A0B;
                                                    boolean zA0Q = C24750yX.A0Q(0, c60p, lc1);
                                                    ThreadSummary threadSummary7 = c60p.A02;
                                                    if (threadSummary7 != null && AbstractC118605iD.A01(threadSummary7) && !marketplaceMsysThreadBanner.A04.getAndSet(zA0Q)) {
                                                        C44914LBx.A00(marketplaceMsysThreadBanner.A01, marketplaceMsysThreadBanner.A02, (C44914LBx) AbstractC93744aC.A0c(marketplaceMsysThreadBanner.A00, zA0Q ? 1 : 0, 131557), marketplaceMsysThreadBanner.A03, lc1, 0);
                                                    }
                                                } else if (str.equals("business_inbox_orders_upsell_banner") && A0G()) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.nativepagereply.orders.threadviewbanner.BusinessInboxOrdersUpsellBanner", "onPrimaryDataChanged");
                                                    this.A0E.A01(c60p, lc1);
                                                } else if (str.equals("pinned_message_banner") && A08()) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.communitymessaging.pinnedmessages.pinnedmessagethreadviewbanner.PinnedMessageThreadViewBannerImplementation", "onPrimaryDataChanged");
                                                    PinnedMessageThreadViewBannerImplementation pinnedMessageThreadViewBannerImplementation = this.A06;
                                                    C24750yX.A0G(c60p, 0);
                                                    ((LBl) AbstractC165627oS.A12(((C44914LBx) C273418w.A0D(pinnedMessageThreadViewBannerImplementation.A01)).A00, 131556)).A0G.set(c60p.A02);
                                                } else if (str.equals("xac_sunset_banner") && A0B()) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.interop.banner.xacsunset.XacSunsetImplementation", "onPrimaryDataChanged");
                                                    XacSunsetImplementation xacSunsetImplementation = this.A09;
                                                    C24750yX.A0G(c60p, 0);
                                                    C24750yX.A0G(lc1, 1);
                                                    xacSunsetImplementation.A00 = lc1;
                                                    ThreadSummary threadSummary8 = c60p.A02;
                                                    if (threadSummary8 != null) {
                                                        XacSunsetImplementation.A00(xacSunsetImplementation.A03, xacSunsetImplementation, threadSummary8, lc1);
                                                    }
                                                } else if (str.equals("group_chat_upgrade_countdown_banner") && A07()) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.communitymessaging.groupchatupgrades.countdownthreadviewbanner.GroupChatUpgradeCountdownThreadViewBannerImplementation", "onPrimaryDataChanged");
                                                    this.A05.A00(c60p);
                                                } else if (str.equals("secret_conversation_open_thread_banner") && A09()) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.cutover.secretconversations.legacyopenthreadbanner.SecretConversationLegacyOpenThreadBannerImplementation", "onPrimaryDataChanged");
                                                    SecretConversationLegacyOpenThreadBannerImplementation secretConversationLegacyOpenThreadBannerImplementation = this.A07;
                                                    C24750yX.A0I(c60p, lc1);
                                                    ThreadSummary threadSummary9 = c60p.A02;
                                                    secretConversationLegacyOpenThreadBannerImplementation.A00 = lc1;
                                                    if (threadSummary9 != null) {
                                                        SecretConversationLegacyOpenThreadBannerImplementation.A01(secretConversationLegacyOpenThreadBannerImplementation, threadSummary9, lc1);
                                                    }
                                                } else if (str.equals("legacy_orca_tv_banner") && A0F()) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.msys.thread.banner.experimental.legacytv.legacyopenthreadbanner.LegacyOrcaTvBanner", "onPrimaryDataChanged");
                                                    LegacyOrcaTvBanner legacyOrcaTvBanner = this.A0D;
                                                    boolean zA0Q2 = C24750yX.A0Q(0, c60p, lc1);
                                                    ThreadKey threadKey7 = legacyOrcaTvBanner.A00;
                                                    String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("[Employees Only] Legacy %s Thread View", threadKey7.A1J() ? "Broadcast Channel" : (threadKey7.A1F() && (threadSummary = c60p.A02) != null && C2P5.A0A(threadSummary) == zA0Q2) ? "Kid" : threadKey7.A1P() ? C18M.A00(293) : ThreadKey.A0r(threadKey7) ? "Open" : threadKey7.A17() ? "Community" : "Unknown");
                                                    ECF.A1Y(strLocaleSafe);
                                                    c6ya = new C6YA(null, null, null, null, null, null, null, null, null, strLocaleSafe, null, null, 0, false);
                                                    lc1.A01(c6ya);
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                C0CT.A00(j, 820237276);
                                                throw th;
                                            }
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.business.threadcreation.banner.ThreadCreationBanner", "onPrimaryDataChanged");
                                    ThreadCreationBanner threadCreationBanner = this.A04;
                                    boolean zA0Q3 = C24750yX.A0Q(0, c60p, lc1);
                                    User user2 = c60p.A04;
                                    if (!threadCreationBanner.A07 && user2 != null && user2.A0D()) {
                                        C273418w.A0G(threadCreationBanner.A04);
                                        FbUserSession fbUserSession5 = threadCreationBanner.A02;
                                        if (!C5UL.A00(fbUserSession5, user2.A0n)) {
                                            threadCreationBanner.A07 = zA0Q3;
                                            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                            String str9 = user2.A17;
                                            C24750yX.A0C(str9);
                                            graphQlQueryParamSetA0U.A06("page_id", str9);
                                            ECH.A0d(threadCreationBanner.A05).A04(new EWn(2, threadCreationBanner, lc1, user2), AbstractC119455kA.A00(((C1OB) AbstractC29061Hl.A06(fbUserSession5, 16586)).A06(C84793wt.A00(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(Lh7.class, null, "ThreadCreationContextQuery", null, "fbandroid", null, 563937551, 0, 2728822730L, 2728822730L, false, zA0Q3)).A0N))), "biz_thread_creation_banner_query");
                                        }
                                    }
                                }
                            } finally {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                }
                                C0CT.A00(j, 820237276);
                                throw th;
                            }
                        } catch (Exception e2) {
                            throw e2;
                        }
                    }
                    if (zA0F) {
                        C0CT.A00(c1ye.A00, 820237276);
                    }
                } catch (Exception e3) {
                    throw e3;
                }
            } catch (Throwable th2) {
                th = th2;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.OY2
    public void DDx(LC1 lc1, String str) {
        long j;
        boolean zA0F;
        C44914LBx c44914LBx;
        FbUserSession fbUserSession;
        ThreadKey threadKey;
        InterfaceC165037nE interfaceC165037nE;
        int i;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0l;
        c1ye.A05("messaging.threadview.banner.ThreadViewBannerInterfaceSpec", "subscribe");
        try {
            try {
                try {
                    if (!str.equals("invoice_creation_banner") || !A0J()) {
                        if (str.equals("thread_creation_banner") && A06()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.business.threadcreation.banner.ThreadCreationBanner", "subscribe");
                        } else {
                            try {
                                try {
                                    if (str.equals("payment_msys_banner") && A0M()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("payments.p2p.messenger.banner.msysbanner.PaymentMsysBanner", "subscribe");
                                        PaymentMsysBanner paymentMsysBanner = this.A0K;
                                        C24750yX.A0G(lc1, 0);
                                        c44914LBx = (C44914LBx) C273418w.A0D(paymentMsysBanner.A01);
                                        fbUserSession = paymentMsysBanner.A00;
                                        threadKey = paymentMsysBanner.A02;
                                        interfaceC165037nE = paymentMsysBanner.A03;
                                        i = 6;
                                    } else if (str.equals("messenger_kids_bot_thread_banner") && A0H()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.neo.banner.mkbotthreadbanner.MkBotThreadBanner", "subscribe");
                                        MkBotThreadBanner mkBotThreadBanner = this.A0F;
                                        Context context = this.A0h;
                                        ThreadKey threadKey2 = this.A0k;
                                        FbUserSession fbUserSession2 = this.A0i;
                                        C24750yX.A0G(context, 0);
                                        AbstractC93764aE.A0j(1, threadKey2, fbUserSession2, lc1);
                                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                        graphQlQueryParamSetA0U.A06("id", AbstractC93734aB.A15(threadKey2));
                                        C84783ws c84783ws = new C84783ws(C45632LhS.class, null, "MkBotThreadBannerQuery", null, "fbandroid", null, 1943910275, 0, 1526845886L, 1526845886L, false, true);
                                        c84783ws.A00 = graphQlQueryParamSetA0U;
                                        SettableFuture settableFutureA06 = AbstractC36438HSt.A0f(fbUserSession2).A06(C84793wt.A00(c84783ws));
                                        mkBotThreadBanner.A00 = settableFutureA06;
                                        C1E6.A0E(new O54(4, fbUserSession2, lc1, mkBotThreadBanner, context), settableFutureA06, ECH.A18(mkBotThreadBanner.A01));
                                    } else if (str.equals("suggested_reply_disclosure_banner") && A05()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.business.suggestedreply.disclosure.SuggestedReplyDisclosureBanner", "subscribe");
                                        SuggestedReplyDisclosureBanner suggestedReplyDisclosureBanner = this.A03;
                                        suggestedReplyDisclosureBanner.A00 = new KFW(1, suggestedReplyDisclosureBanner, lc1, this.A0h);
                                        C18N.A0Q(suggestedReplyDisclosureBanner.A02).CmX(suggestedReplyDisclosureBanner.A00, suggestedReplyDisclosureBanner.A05);
                                    } else if (str.equals("marketplace_thread_msys_banner") && A0D()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.marketplace.banner.marketplacemsysthreadbanner.MarketplaceMsysThreadBanner", "subscribe");
                                    } else if (str.equals("suggest_as_you_type_disclosure_banner") && A04()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.business.suggestasyoutype.disclosure.SAYTDisclosureBanner", "subscribe");
                                        SAYTDisclosureBanner sAYTDisclosureBanner = this.A02;
                                        Context context2 = this.A0h;
                                        C24750yX.A0I(context2, lc1);
                                        KFW kfw = new KFW(0, context2, sAYTDisclosureBanner, lc1);
                                        sAYTDisclosureBanner.A00 = kfw;
                                        C273418w.A0B(sAYTDisclosureBanner.A02).CmX(kfw, SAYTDisclosureBanner.A06);
                                    } else if (str.equals("pinned_message_banner") && A08()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.pinnedmessages.pinnedmessagethreadviewbanner.PinnedMessageThreadViewBannerImplementation", "subscribe");
                                        PinnedMessageThreadViewBannerImplementation pinnedMessageThreadViewBannerImplementation = this.A06;
                                        C24750yX.A0G(lc1, 0);
                                        c44914LBx = (C44914LBx) C273418w.A0D(pinnedMessageThreadViewBannerImplementation.A01);
                                        fbUserSession = pinnedMessageThreadViewBannerImplementation.A00;
                                        threadKey = pinnedMessageThreadViewBannerImplementation.A02;
                                        interfaceC165037nE = pinnedMessageThreadViewBannerImplementation.A03;
                                        i = 988;
                                    } else if (str.equals("xac_sunset_banner") && A0B()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.interop.banner.xacsunset.XacSunsetImplementation", "subscribe");
                                        XacSunsetImplementation xacSunsetImplementation = this.A09;
                                        C24750yX.A0G(lc1, 0);
                                        xacSunsetImplementation.A00 = lc1;
                                        if (C18N.A1X(C273418w.A09(xacSunsetImplementation.A04), 36321748148439175L)) {
                                            ((E9N) C273418w.A0D(xacSunsetImplementation.A06)).AU7(xacSunsetImplementation.A07).observe(xacSunsetImplementation.A08.Api().getViewLifecycleOwner(), xacSunsetImplementation.A02);
                                        }
                                    } else {
                                        if (!str.equals("group_chat_upgrade_countdown_banner") || !A07()) {
                                            if (str.equals("secret_conversation_open_thread_banner") && A09()) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.cutover.secretconversations.legacyopenthreadbanner.SecretConversationLegacyOpenThreadBannerImplementation", "subscribe");
                                                SecretConversationLegacyOpenThreadBannerImplementation secretConversationLegacyOpenThreadBannerImplementation = this.A07;
                                                C24750yX.A0G(lc1, 0);
                                                secretConversationLegacyOpenThreadBannerImplementation.A00 = lc1;
                                                ((E9N) C273418w.A0D(secretConversationLegacyOpenThreadBannerImplementation.A04)).AU8(secretConversationLegacyOpenThreadBannerImplementation.A03, secretConversationLegacyOpenThreadBannerImplementation.A05).observe(secretConversationLegacyOpenThreadBannerImplementation.A07.Api().getViewLifecycleOwner(), secretConversationLegacyOpenThreadBannerImplementation.A02);
                                            }
                                        }
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.groupchatupgrades.countdownthreadviewbanner.GroupChatUpgradeCountdownThreadViewBannerImplementation", "subscribe");
                                        this.A05.A01(lc1);
                                    }
                                    C44914LBx.A00(fbUserSession, threadKey, c44914LBx, interfaceC165037nE, lc1, i);
                                } catch (Exception e) {
                                    throw e;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                C0CT.A00(j, 820237276);
                                throw th;
                            }
                        }
                        C18P.A18(c1ye);
                    }
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.payments.invoicecreation.banner.InvoiceCreationBanner", "subscribe");
                    InvoiceCreationBanner invoiceCreationBanner = this.A0H;
                    Context context3 = this.A0h;
                    FbUserSession fbUserSession3 = this.A0i;
                    ThreadKey threadKey3 = this.A0k;
                    GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U2.A06("thread_id", C18O.A0g(threadKey3));
                    invoiceCreationBanner.A00 = ((C1OB) C1C7.A04(fbUserSession3, 16586)).A06(C18O.A0F(graphQlQueryParamSetA0U2, new C84783ws(C45637LhX.class, null, "InvoiceCreationBannerInfoQuery", null, "fbandroid", null, -1035026108, 0, 2508502157L, 2508502157L, false, true)));
                    Executor executor = (Executor) C272118f.A01(16421);
                    ND1 nd1 = (ND1) C272118f.A01(99840);
                    C1E6.A0E(new C49937O4w(5, context3, threadKey3, fbUserSession3, nd1, invoiceCreationBanner, lc1), invoiceCreationBanner.A00, executor);
                    C18P.A18(c1ye);
                } catch (Exception e2) {
                    throw e2;
                }
            } finally {
                th = th;
                if (!zA0F) {
                }
                C0CT.A00(j, 820237276);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.OY2
    public void DHG(String str) {
        C44914LBx c44914LBx;
        int i;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0l;
        c1ye.A05("messaging.threadview.banner.ThreadViewBannerInterfaceSpec", "unsubscribe");
        try {
            try {
                try {
                    if (str.equals("unsend_warning_banner") && A0K()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.wellbeing.reportingenforcement.unsend.unsendwarningbanner.UnsendWarningBanner", "unsubscribe");
                        UnsendWarningBanner unsendWarningBanner = this.A0I;
                        ThreadKey threadKey = this.A0k;
                        C24750yX.A0G(threadKey, 0);
                        C4GU c4gu = unsendWarningBanner.A00;
                        if (c4gu != null) {
                            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(unsendWarningBanner.A05.A00);
                            C28051Cd c28051Cd = C1DM.A4D;
                            fbSharedPreferencesA0B.DH1(c4gu, C5S3.A04(threadKey));
                            unsendWarningBanner.A00 = null;
                        }
                    } else if (str.equals("thread_muted_banner") && A0I()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.notify.mute.activitybanner.ThreadMutedActivityBanner", "unsubscribe");
                        ThreadMutedActivityBanner threadMutedActivityBanner = this.A0G;
                        if (threadMutedActivityBanner.A01 != null && threadMutedActivityBanner.A00 != null) {
                            FbSharedPreferences fbSharedPreferencesA0B2 = C273418w.A0B(threadMutedActivityBanner.A07);
                            C28051Cd c28051Cd2 = threadMutedActivityBanner.A01;
                            if (c28051Cd2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            C4GU c4gu2 = threadMutedActivityBanner.A00;
                            if (c4gu2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            fbSharedPreferencesA0B2.DH1(c4gu2, c28051Cd2);
                        }
                        threadMutedActivityBanner.A01 = null;
                        threadMutedActivityBanner.A00 = null;
                    } else if (str.equals("invoice_creation_banner") && A0J()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.payments.invoicecreation.banner.InvoiceCreationBanner", "unsubscribe");
                        InvoiceCreationBanner invoiceCreationBanner = this.A0H;
                        ListenableFuture listenableFuture = invoiceCreationBanner.A00;
                        if (listenableFuture != null && !listenableFuture.isDone()) {
                            invoiceCreationBanner.A00.cancel(true);
                        }
                    } else if (str.equals("marketplace_thread_banner") && A0E()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.marketplace.banner.marketplacethreadbanner.MarketplaceThreadBanner", "unsubscribe");
                        MarketplaceThreadBanner marketplaceThreadBanner = this.A0C;
                        marketplaceThreadBanner.A03.A0C();
                        marketplaceThreadBanner.A00 = null;
                        marketplaceThreadBanner.A01 = false;
                    } else if (str.equals("thread_creation_banner") && A06()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.business.threadcreation.banner.ThreadCreationBanner", "unsubscribe");
                        this.A04.A07 = false;
                    } else {
                        if (str.equals("payment_msys_banner") && A0M()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("payments.p2p.messenger.banner.msysbanner.PaymentMsysBanner", "unsubscribe");
                            c44914LBx = (C44914LBx) C273418w.A0D(this.A0K.A01);
                            i = 6;
                        } else if (str.equals("in_thread_warning_reinstated_banner") && A03()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.business.ads.inthreadwarning.reinstatedbanner.InThreadWarningReinstatedBanner", "unsubscribe");
                        } else if (str.equals("live_location_banner") && A0C()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.livelocation.core.activitybanner.LiveLocationActivityBanner", "unsubscribe");
                            LiveLocationActivityBanner liveLocationActivityBanner = this.A0A;
                            C37744Hvw c37744Hvw = liveLocationActivityBanner.A00;
                            if (c37744Hvw != null) {
                                c37744Hvw.A0E();
                                C37744Hvw c37744Hvw2 = liveLocationActivityBanner.A00;
                                C24750yX.A0F(c37744Hvw2);
                                c37744Hvw2.A08();
                                liveLocationActivityBanner.A00 = null;
                            }
                        } else if (str.equals("messenger_kids_bot_thread_banner") && A0H()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.neo.banner.mkbotthreadbanner.MkBotThreadBanner", "unsubscribe");
                            MkBotThreadBanner mkBotThreadBanner = this.A0F;
                            ListenableFuture listenableFuture2 = mkBotThreadBanner.A00;
                            if (listenableFuture2 != null && !listenableFuture2.isDone()) {
                                listenableFuture2.cancel(false);
                                mkBotThreadBanner.A00 = null;
                            }
                        } else if (str.equals("suggested_reply_disclosure_banner") && A05()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.business.suggestedreply.disclosure.SuggestedReplyDisclosureBanner", "unsubscribe");
                            SuggestedReplyDisclosureBanner suggestedReplyDisclosureBanner = this.A03;
                            if (suggestedReplyDisclosureBanner.A00 != null) {
                                C18N.A0Q(suggestedReplyDisclosureBanner.A02).DH1(suggestedReplyDisclosureBanner.A00, suggestedReplyDisclosureBanner.A05);
                            }
                        } else if (str.equals("marketplace_thread_msys_banner") && A0D()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.marketplace.banner.marketplacemsysthreadbanner.MarketplaceMsysThreadBanner", "unsubscribe");
                            MarketplaceMsysThreadBanner marketplaceMsysThreadBanner = this.A0B;
                            if (marketplaceMsysThreadBanner.A04.getAndSet(false)) {
                                ((C44914LBx) AbstractC165627oS.A12(marketplaceMsysThreadBanner.A00, 131557)).A01(0);
                            }
                        } else if (str.equals("suggest_as_you_type_disclosure_banner") && A04()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.business.suggestasyoutype.disclosure.SAYTDisclosureBanner", "unsubscribe");
                            SAYTDisclosureBanner sAYTDisclosureBanner = this.A02;
                            C4GU c4gu3 = sAYTDisclosureBanner.A00;
                            if (c4gu3 != null) {
                                C273418w.A0B(sAYTDisclosureBanner.A02).DH1(c4gu3, SAYTDisclosureBanner.A06);
                            }
                        } else if (str.equals("pinned_message_banner") && A08()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.pinnedmessages.pinnedmessagethreadviewbanner.PinnedMessageThreadViewBannerImplementation", "unsubscribe");
                            c44914LBx = (C44914LBx) C273418w.A0D(this.A06.A01);
                            i = 988;
                        } else if (str.equals("xac_sunset_banner") && A0B()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.interop.banner.xacsunset.XacSunsetImplementation", "unsubscribe");
                            XacSunsetImplementation xacSunsetImplementation = this.A09;
                            xacSunsetImplementation.A00 = null;
                            ((E9N) C273418w.A0D(xacSunsetImplementation.A06)).AU7(xacSunsetImplementation.A07).removeObserver(xacSunsetImplementation.A02);
                        } else {
                            if (!str.equals("group_chat_upgrade_countdown_banner") || !A07()) {
                                if (str.equals("secret_conversation_open_thread_banner") && A09()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.cutover.secretconversations.legacyopenthreadbanner.SecretConversationLegacyOpenThreadBannerImplementation", "unsubscribe");
                                    SecretConversationLegacyOpenThreadBannerImplementation secretConversationLegacyOpenThreadBannerImplementation = this.A07;
                                    secretConversationLegacyOpenThreadBannerImplementation.A00 = null;
                                    ((E9N) C273418w.A0D(secretConversationLegacyOpenThreadBannerImplementation.A04)).AU8(secretConversationLegacyOpenThreadBannerImplementation.A03, secretConversationLegacyOpenThreadBannerImplementation.A05).removeObserver(secretConversationLegacyOpenThreadBannerImplementation.A02);
                                }
                            }
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.groupchatupgrades.countdownthreadviewbanner.GroupChatUpgradeCountdownThreadViewBannerImplementation", "unsubscribe");
                            c44914LBx = (C44914LBx) C273418w.A0D(this.A05.A00);
                            i = 995;
                        }
                        c44914LBx.A01(i);
                    }
                    C18P.A18(c1ye);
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
}
