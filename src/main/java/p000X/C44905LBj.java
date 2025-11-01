package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.advancedcrypto.plugins.core.threadviewbanner.ArmadilloThreadCutoverBanner;
import com.facebook.messaging.business.bmcconsiderationgrowth.conversationfeedback.plugins.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation;
import com.facebook.messaging.communitymessaging.plugins.ccdeprecation.threadbanner.MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl;
import com.facebook.messaging.communitymessaging.plugins.groupchatupgrades.countdownthreadviewbanner.GroupChatUpgradeCountdownThreadViewBannerImplementation;
import com.facebook.messaging.copresence.plugins.threadheader.p039qp.banner.CopresenceQPBannerImplementation;
import com.facebook.messaging.events.plugins.p048qp.communitymessaging.CommunityEventBanner;
import com.facebook.messaging.events.plugins.p048qp.publicchats.EventBanner;
import com.facebook.messaging.marketingmessages.plugins.threadview.MarketingMessageOptInThreadViewOnDemandBannerImplementation;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.quickpromotion.ThreadActionSystemBanner;
import com.facebook.messaging.nativepagereply.plugins.orders.threadviewbanner.BusinessInboxOrdersUpsellBanner;
import com.facebook.messaging.quickpromotion.plugins.threadview.banner.ThreadViewServerQpBanner;
import com.facebook.messaging.quickpromotion.plugins.threadviewmsys.banner.ThreadViewMsysQpBanner;
import com.facebook.messaging.threadview.notificationbanner.model.animated.AnimatedThreadActivityBannerDataModel;
import com.facebook.messaging.wellbeing.supportinclusion.plugins.proactivewarning.threadviewbanner.ProactiveWarningThreadViewBanner;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quickpromotion.ondemand.OnDemandControllerManager;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.BuildConfig;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.LBj */
/* loaded from: classes9.dex */
public final class C44905LBj implements OY2 {
    public ArmadilloThreadCutoverBanner A01;
    public ThreadViewOnDemandBannerImplementation A02;
    public MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl A03;
    public GroupChatUpgradeCountdownThreadViewBannerImplementation A04;
    public com.facebook.messaging.communitymessaging.plugins.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation A05;
    public CopresenceQPBannerImplementation A06;
    public CommunityEventBanner A07;
    public EventBanner A08;
    public MarketingMessageOptInThreadViewOnDemandBannerImplementation A09;
    public ThreadActionSystemBanner A0A;
    public BusinessInboxOrdersUpsellBanner A0B;
    public ThreadViewServerQpBanner A0C;
    public ThreadViewMsysQpBanner A0D;
    public ProactiveWarningThreadViewBanner A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;
    public Object A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public Object A0S;
    public Object A0T;
    public String[] A0U;
    public final Context A0V;
    public final FbUserSession A0W;
    public final AbstractC90674Kz A0Y;
    public final ThreadKey A0Z;
    public final InterfaceC165037nE A0b;
    public final C4H2 A0X = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A0a = C1YE.A01;

    public C44905LBj(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey, InterfaceC165037nE interfaceC165037nE) {
        this.A0V = context;
        this.A0W = fbUserSession;
        this.A0Z = threadKey;
        this.A0b = interfaceC165037nE;
        this.A0Y = abstractC90674Kz;
    }

    public static CommunityEventBanner A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18P.A1I(context, fbUserSession);
        CommunityEventBanner communityEventBanner = new CommunityEventBanner();
        communityEventBanner.A00 = context;
        communityEventBanner.A03 = fbUserSession;
        communityEventBanner.A06 = threadKey;
        communityEventBanner.A04 = C273318u.A01(context, 66203);
        communityEventBanner.A05 = C273318u.A00(69466);
        C17700kr c17700kr = C17700kr.A00;
        communityEventBanner.A01 = AbstractC22352AkD.A0B(c17700kr);
        communityEventBanner.A02 = C48895Ncr.A00;
        communityEventBanner.A08 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return communityEventBanner;
    }

    public static EventBanner A01(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18P.A1J(context, fbUserSession);
        EventBanner eventBanner = new EventBanner();
        eventBanner.A00 = context;
        eventBanner.A07 = threadKey;
        eventBanner.A03 = fbUserSession;
        eventBanner.A06 = C18N.A0L();
        eventBanner.A05 = C273518x.A00(100340);
        eventBanner.A04 = AbstractC93734aB.A0d();
        eventBanner.A01 = AbstractC22352AkD.A0B(C17700kr.A00);
        eventBanner.A02 = C48896Ncs.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return eventBanner;
    }

    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0F == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0a;
            c1ye.A02("messaging.advancedcrypto.core.threadviewbanner.ArmadilloThreadCutoverBanner");
            try {
                try {
                    Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.advancedcrypto.plugins.core.AdvancedcryptoCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC124295tE.A00 != i || (bool = AbstractC124295tE.A01) == null) ? AbstractC124295tE.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        this.A01 = new ArmadilloThreadCutoverBanner();
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0F = obj;
                } catch (Exception e) {
                    this.A0F = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0F != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0059 A[Catch: Exception -> 0x007f, all -> 0x0085, TryCatch #0 {Exception -> 0x007f, blocks: (B:54:0x0012, B:56:0x001a, B:72:0x005c, B:74:0x0068, B:75:0x0075, B:71:0x0059, B:57:0x001f, B:59:0x0025, B:61:0x0029, B:62:0x002e, B:68:0x0050, B:65:0x0034, B:67:0x004d, B:79:0x007b, B:80:0x007e), top: B:92:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (this.A0G == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0a;
            c1ye.A02("messaging.business.bmcconsiderationgrowth.conversationfeedback.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.business.bmcconsiderationgrowth.conversationfeedback.plugins.threadview.BusinessBmcconsiderationgrowthConversationfeedbackThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC46723MNd.A00;
                        if (i2 != i || (bool = AbstractC46723MNd.A01) == null) {
                            if (AbstractC46723MNd.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.business.bmcconsiderationgrowth.conversationfeedback.threadview.BusinessBmcconsiderationgrowthConversationfeedbackThreadviewKillSwitch");
                                try {
                                    try {
                                        AbstractC46723MNd.A01 = C18P.A0b(C1CO.A08(), 36320176190275634L);
                                        AbstractC46723MNd.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC46723MNd.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        ThreadKey threadKey = this.A0Z;
                        C24750yX.A0G(threadKey, 0);
                        if (ThreadKey.A0q(threadKey)) {
                            this.A02 = new ThreadViewOnDemandBannerImplementation(this.A0W, this.A0V);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0G = obj;
                    }
                } catch (Exception e2) {
                    this.A0G = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0G != C1Y5.A03;
    }

    private boolean A04() {
        int i;
        if (this.A0H == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0a;
            String strA00 = AbstractC165597oP.A00(81);
            c1ye.A02("messaging.business.marketingmessaging.byosthreadbanner.BYOSTopComposerThreadBannerImplementation");
            try {
                try {
                    if (this.A0X.BZU(strA00) == null && (AbstractC1282562d.A00 != (i = C1Y5.A00) || AbstractC1282562d.A01 == null)) {
                        AbstractC1282562d.A00(c1ye, atomicIntegerA15, i);
                    }
                    this.A0H = C1Y5.A03;
                } catch (Exception e) {
                    this.A0H = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0H != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0066 A[Catch: Exception -> 0x0091, all -> 0x0097, TRY_ENTER, TryCatch #4 {Exception -> 0x0091, blocks: (B:60:0x0012, B:62:0x001a, B:76:0x004f, B:82:0x0069, B:84:0x007a, B:85:0x0087, B:90:0x0090, B:81:0x0066, B:63:0x001f, B:65:0x0025, B:67:0x0029, B:68:0x002e, B:74:0x0047, B:71:0x0034, B:73:0x0044, B:89:0x008d), top: B:106:0x0012, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (this.A0I == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0a;
            c1ye.A02("messaging.communitymessaging.ccdeprecation.threadbanner.MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl");
            try {
                try {
                    Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.communitymessaging.plugins.ccdeprecation.CommunitymessagingCcdeprecationKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC46725MNf.A00;
                        if (i2 != i || (bool = AbstractC46725MNf.A01) == null) {
                            if (AbstractC46725MNf.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.communitymessaging.ccdeprecation.CommunitymessagingCcdeprecationKillSwitch");
                                try {
                                    try {
                                        AbstractC46725MNf.A01 = true;
                                        AbstractC46725MNf.A00 = i;
                                        c1ye.A01();
                                    } catch (Throwable th) {
                                        c1ye.A01();
                                        throw th;
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC46725MNf.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A0W;
                        ThreadKey threadKey = this.A0Z;
                        C24750yX.A0G(threadKey, 1);
                        if (threadKey.A17()) {
                            try {
                                if (C18N.A1X(C22937Au9.A01((C22937Au9) C272118f.A01(82551)), 36314786019287880L)) {
                                    this.A03 = new MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl(this.A0V, fbUserSession, this.A0Y, threadKey);
                                    obj = C1Y5.A02;
                                } else {
                                    obj = C1Y5.A03;
                                }
                                this.A0I = obj;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Exception e2) {
                    this.A0I = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0I != C1Y5.A03;
    }

    private boolean A06() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0a;
            c1ye.A02("messaging.communitymessaging.groupchatupgrades.countdownthreadviewbanner.GroupChatUpgradeCountdownThreadViewBannerImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.communitymessaging.plugins.groupchatupgrades.CommunitymessagingGroupchatupgradesKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (LCQ.A00 != i || (bool = LCQ.A01) == null) ? LCQ.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        this.A04 = new GroupChatUpgradeCountdownThreadViewBannerImplementation(this.A0V, this.A0W, this.A0Z, this.A0b);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0J = obj;
                } catch (Exception e) {
                    this.A0J = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0J != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0035 A[Catch: Exception -> 0x0062, all -> 0x0068, TryCatch #1 {Exception -> 0x0062, blocks: (B:44:0x0012, B:46:0x001a, B:56:0x0038, B:58:0x0044, B:60:0x004a, B:62:0x0050, B:63:0x005f, B:55:0x0035, B:47:0x001f, B:49:0x0025, B:51:0x0029, B:52:0x002e), top: B:75:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A07() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0a;
            c1ye.A02("messaging.communitymessaging.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.communitymessaging.plugins.threadview.CommunitymessagingThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC141336jP.A00 != i || (bool = AbstractC141336jP.A01) == null) ? AbstractC141336jP.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = this.A0Z;
                        C24750yX.A0G(threadKey, 0);
                        if (ThreadKey.A0a(threadKey) || ThreadKey.A0m(threadKey) || ThreadKey.A0b(threadKey)) {
                            this.A05 = new com.facebook.messaging.communitymessaging.plugins.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation(this.A0V, this.A0W, this.A0Y, threadKey);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0K = obj;
                    }
                } catch (Exception e) {
                    this.A0K = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0K != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0060 A[Catch: Exception -> 0x0065, all -> 0x006b, TryCatch #1 {Exception -> 0x0065, blocks: (B:39:0x0012, B:41:0x001a, B:49:0x0034, B:51:0x0052, B:53:0x0062, B:52:0x0060, B:42:0x001f, B:44:0x0025, B:46:0x0029, B:47:0x002e), top: B:65:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A08() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0a;
            c1ye.A02("messaging.copresence.threadheader.qp.banner.CopresenceQPBannerImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.copresence.plugins.threadheader.ThreadheaderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC136576ak.A00 != i || (bool = AbstractC136576ak.A01) == null) ? AbstractC136576ak.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A0V;
                        FbUserSession fbUserSession = this.A0W;
                        AbstractC93754aD.A1N(context, fbUserSession, 1);
                        int iA00 = ((C182958jG) AbstractC272018e.A05(67896)).A00(fbUserSession, C182958jG.A01);
                        C272118f.A01(67898);
                        if (iA00 < 1) {
                            this.A06 = new CopresenceQPBannerImplementation(context, fbUserSession, this.A0Y, this.A0Z);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0L = obj;
                    }
                } catch (Exception e) {
                    this.A0L = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0L != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0035 A[Catch: Exception -> 0x0053, all -> 0x0059, TryCatch #1 {Exception -> 0x0053, blocks: (B:40:0x0012, B:42:0x001a, B:52:0x0038, B:54:0x0044, B:55:0x0050, B:51:0x0035, B:43:0x001f, B:45:0x0025, B:47:0x0029, B:48:0x002e), top: B:67:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A09() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0M == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0a;
            c1ye.A02("messaging.events.qp.communitymessaging.CommunityEventBanner");
            try {
                try {
                    Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.events.plugins.qp.EventsQpKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (LCK.A00 != i || (bool = LCK.A01) == null) ? LCK.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = this.A0Z;
                        C24750yX.A0G(threadKey, 0);
                        if (ThreadKey.A0a(threadKey)) {
                            this.A07 = A00(this.A0V, this.A0W, threadKey);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0M = obj;
                    }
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

    /* JADX WARN: Removed duplicated region for block: B:54:0x0035 A[Catch: Exception -> 0x0059, all -> 0x005f, TryCatch #0 {Exception -> 0x0059, blocks: (B:43:0x0012, B:45:0x001a, B:55:0x0038, B:57:0x0044, B:59:0x004a, B:60:0x0056, B:54:0x0035, B:46:0x001f, B:48:0x0025, B:50:0x0029, B:51:0x002e), top: B:72:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0A() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0a;
            c1ye.A02("messaging.events.qp.publicchats.EventBanner");
            try {
                try {
                    Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.events.plugins.qp.EventsQpKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (LCK.A00 != i || (bool = LCK.A01) == null) ? LCK.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = this.A0Z;
                        C24750yX.A0G(threadKey, 0);
                        if (ThreadKey.A0m(threadKey) || ThreadKey.A0b(threadKey)) {
                            this.A08 = A01(this.A0V, this.A0W, threadKey);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0N = obj;
                    }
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

    /* JADX WARN: Removed duplicated region for block: B:51:0x0035 A[Catch: Exception -> 0x0054, all -> 0x005a, TryCatch #1 {Exception -> 0x0054, blocks: (B:40:0x0012, B:42:0x001a, B:52:0x0038, B:54:0x0044, B:55:0x0051, B:51:0x0035, B:43:0x001f, B:45:0x0025, B:47:0x0029, B:48:0x002e), top: B:67:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0B() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0a;
            c1ye.A02("messaging.marketingmessages.threadview.MarketingMessageOptInThreadViewOnDemandBannerImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.marketingmessages.plugins.MarketingmessagesKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (LCJ.A00 != i || (bool = LCJ.A01) == null) ? LCJ.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = this.A0Z;
                        C24750yX.A0G(threadKey, 0);
                        if (ThreadKey.A0q(threadKey)) {
                            this.A09 = new MarketingMessageOptInThreadViewOnDemandBannerImplementation(this.A0W, this.A0V);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0O = obj;
                    }
                } catch (Exception e) {
                    this.A0O = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0O != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0035 A[Catch: Exception -> 0x0062, all -> 0x0068, TryCatch #1 {Exception -> 0x0062, blocks: (B:40:0x0012, B:42:0x001a, B:52:0x0038, B:54:0x0054, B:55:0x005f, B:51:0x0035, B:43:0x001f, B:45:0x0025, B:47:0x0029, B:48:0x002e), top: B:67:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0C() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0a;
            c1ye.A02("messaging.nativepagereply.biimthreadactionsystem.quickpromotion.ThreadActionSystemBanner");
            try {
                try {
                    Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.ThreadActionSystemKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AnonymousClass283.A00 != i || (bool = AnonymousClass283.A01) == null) ? AnonymousClass283.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = this.A0Z;
                        Context context = this.A0V;
                        FbUserSession fbUserSession = this.A0W;
                        C24750yX.A0G(threadKey, 0);
                        C24750yX.A0H(context, 1, fbUserSession);
                        if (((C41H) AbstractC272018e.A05(68085)).A02(fbUserSession, threadKey)) {
                            this.A0A = new ThreadActionSystemBanner(context, fbUserSession, threadKey, this.A0b);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0P = obj;
                    }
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

    /* JADX WARN: Removed duplicated region for block: B:53:0x0035 A[Catch: Exception -> 0x0064, all -> 0x006a, TryCatch #1 {Exception -> 0x0064, blocks: (B:42:0x0012, B:44:0x001a, B:54:0x0038, B:56:0x0046, B:58:0x0055, B:59:0x0061, B:53:0x0035, B:45:0x001f, B:47:0x0025, B:49:0x0029, B:50:0x002e), top: B:71:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0D() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0Q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0a;
            c1ye.A02("messaging.nativepagereply.orders.threadviewbanner.BusinessInboxOrdersUpsellBanner");
            try {
                try {
                    Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.nativepagereply.plugins.orders.BiiMOrdersKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C97V.A00 != i || (bool = C97V.A01) == null) ? C97V.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A0W;
                        C24750yX.A0G(fbUserSession, 0);
                        if (C1CL.A02(fbUserSession).mIsPageContext && C18N.A1X(C1CO.A08(), 36317478950941260L)) {
                            this.A0B = AbstractC47216MeP.A00(this.A0V, fbUserSession, this.A0b);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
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

    private boolean A0E() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (this.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0a;
            c1ye.A02("messaging.quickpromotion.threadview.banner.ThreadViewServerQpBanner");
            try {
                try {
                    Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.quickpromotion.plugins.threadview.QuickpromotionThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC46740MNu.A00;
                        if (i2 != i || (bool = AbstractC46740MNu.A01) == null) {
                            if (AbstractC46740MNu.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.quickpromotion.threadview.QuickpromotionThreadviewKillSwitch");
                                try {
                                    try {
                                        AbstractC46740MNu.A01 = true;
                                        AbstractC46740MNu.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC46740MNu.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        this.A0C = new ThreadViewServerQpBanner(this.A0V, this.A0W, this.A0Y, this.A0Z);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0R = obj;
                } catch (Exception e2) {
                    this.A0R = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0R != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x007f A[Catch: Exception -> 0x008b, all -> 0x0091, TryCatch #1 {Exception -> 0x008b, blocks: (B:51:0x0012, B:53:0x001a, B:67:0x0058, B:69:0x0071, B:71:0x0081, B:70:0x007f, B:54:0x001f, B:56:0x0025, B:58:0x0029, B:59:0x002e, B:65:0x0050, B:62:0x0034, B:64:0x004d, B:75:0x0087, B:76:0x008a), top: B:88:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0F() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (this.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0a;
            c1ye.A02("messaging.quickpromotion.threadviewmsys.banner.ThreadViewMsysQpBanner");
            try {
                try {
                    Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.quickpromotion.plugins.threadviewmsys.QuickpromotionThreadviewmsysKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC46741MNv.A00;
                        if (i2 != i || (bool = AbstractC46741MNv.A01) == null) {
                            if (AbstractC46741MNv.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.quickpromotion.threadviewmsys.QuickpromotionThreadviewmsysKillSwitch");
                                try {
                                    try {
                                        AbstractC46741MNv.A01 = C18P.A0b(C1CO.A08(), 36316087381535256L);
                                        AbstractC46741MNv.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC46741MNv.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        Context context = this.A0V;
                        ThreadKey threadKey = this.A0Z;
                        C24750yX.A0G(threadKey, 1);
                        C272118f.A01(68133);
                        if (!C51682Qq.A00(C18O.A0g(threadKey))) {
                            this.A0D = new ThreadViewMsysQpBanner(context, this.A0W, this.A0Y, threadKey);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0S = obj;
                    }
                } catch (Exception e2) {
                    this.A0S = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0S != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0035 A[Catch: Exception -> 0x0073, all -> 0x0079, TryCatch #1 {Exception -> 0x0073, blocks: (B:42:0x0012, B:44:0x001a, B:54:0x0038, B:56:0x0054, B:58:0x0065, B:59:0x0070, B:53:0x0035, B:45:0x001f, B:47:0x0025, B:49:0x0029, B:50:0x002e), top: B:71:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0G() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0T == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0a;
            c1ye.A02("messaging.wellbeing.supportinclusion.proactivewarning.threadviewbanner.ProactiveWarningThreadViewBanner");
            try {
                try {
                    Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.wellbeing.supportinclusion.plugins.proactivewarning.ProactiveWarningKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (LCM.A00 != i || (bool = LCM.A01) == null) ? LCM.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A0V;
                        FbUserSession fbUserSession = this.A0W;
                        C24750yX.A0G(fbUserSession, 1);
                        AbstractC272018e.A05(67134);
                        if (!C18N.A1X(C1CO.A08(), 36315060884350372L)) {
                            if (!C18N.A1V(C1DO.A0A, C1CO.A08(), 36315060884678055L)) {
                                obj = C1Y5.A03;
                            }
                            this.A0T = obj;
                        }
                        this.A0E = new ProactiveWarningThreadViewBanner(context, fbUserSession, this.A0b);
                        obj = C1Y5.A02;
                        this.A0T = obj;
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

    /* JADX WARN: Type inference failed for: r1v15, types: [boolean, int] */
    @Override // p000X.OY2
    public String[] B1f() {
        String[] strArr = this.A0U;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A04() ? 1 : 0);
            int i3 = A1N;
            if (A0F()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A0E()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A0G()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A02()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A08()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A0D()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A07()) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (A03()) {
                i10 = i9 + 1;
            }
            int i11 = i10;
            if (A0A()) {
                i11 = i10 + 1;
            }
            int i12 = i11;
            if (A09()) {
                i12 = i11 + 1;
            }
            int i13 = i12;
            if (A0C()) {
                i13 = i12 + 1;
            }
            int i14 = i13;
            if (A0B()) {
                i14 = i13 + 1;
            }
            int i15 = i14;
            if (A06()) {
                i15 = i14 + 1;
            }
            int i16 = i15;
            if (A05()) {
                i16 = i15 + 1;
            }
            this.A00 = i16;
            i2 = i16;
        }
        String[] strArr2 = new String[i2];
        int i17 = 0;
        if (A04()) {
            strArr2[0] = "byos_top_thread_banner";
            i17 = 1;
        }
        if (A0F()) {
            strArr2[i17] = "msys_qp";
            i17++;
        }
        if (A0E()) {
            strArr2[i17] = "server_qp";
            i17++;
        }
        if (A0G()) {
            strArr2[i17] = "proactive_warning_banner";
            i17++;
        }
        if (A02()) {
            strArr2[i17] = "armadillo_thread_cutover";
            i17++;
        }
        if (A08()) {
            strArr2[i17] = "messenger_thread_co_present_banner";
            i17++;
        }
        if (A0D()) {
            strArr2[i17] = "business_inbox_orders_upsell_banner";
            i17++;
        }
        if (A07()) {
            strArr2[i17] = "cm_thread_view_banner";
            i17++;
        }
        if (A03()) {
            strArr2[i17] = "conversation_feedback_thread_view_banner";
            i17++;
        }
        if (A0A()) {
            strArr2[i17] = "cm_and_pc_event_in_thread_banner";
            i17++;
        }
        if (A09()) {
            strArr2[i17] = "cm_event_in_thread_banner_with_subscription";
            i17++;
        }
        if (A0C()) {
            strArr2[i17] = "thread_action_system_banner";
            i17++;
        }
        if (A0B()) {
            strArr2[i17] = "marketing_message_opt_in_banner";
            i17++;
        }
        if (A06()) {
            strArr2[i17] = "group_chat_upgrade_countdown_banner";
            i17++;
        }
        if (A05()) {
            strArr2[i17] = "communities_cc_deprecation_thread_banner";
        }
        this.A0U = strArr2;
        return strArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:519:0x048f A[Catch: Exception -> 0x0786, all -> 0x0788, TRY_LEAVE, TryCatch #3 {Exception -> 0x0786, blocks: (B:330:0x002c, B:537:0x05c8, B:336:0x0089, B:338:0x009c, B:339:0x009e, B:346:0x00c5, B:348:0x00d8, B:349:0x00da, B:356:0x0101, B:357:0x0103, B:362:0x0141, B:581:0x06f1, B:372:0x015e, B:374:0x016e, B:376:0x0172, B:378:0x017e, B:380:0x0195, B:381:0x0199, B:383:0x019d, B:385:0x01a7, B:387:0x01ad, B:534:0x0590, B:536:0x059a, B:538:0x05cd, B:397:0x01d0, B:403:0x01ed, B:404:0x01ef, B:426:0x028c, B:436:0x02a9, B:437:0x02ab, B:480:0x03ca, B:490:0x03e7, B:492:0x03f3, B:493:0x03f5, B:495:0x03fb, B:497:0x0401, B:499:0x041a, B:501:0x041e, B:503:0x0422, B:504:0x0424, B:506:0x042a, B:508:0x0444, B:510:0x0448, B:515:0x0475, B:514:0x0455, B:517:0x047b, B:519:0x048f, B:516:0x0477, B:525:0x04b2, B:531:0x04d5, B:533:0x04f1, B:544:0x05e8, B:545:0x05ea, B:577:0x06ec, B:587:0x0708, B:593:0x0724, B:595:0x072e, B:597:0x0732, B:599:0x0742, B:607:0x0761, B:609:0x0767, B:611:0x076b, B:612:0x0780, B:603:0x0755, B:605:0x075c), top: B:627:0x001c, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:603:0x0755 A[Catch: Exception -> 0x0786, all -> 0x0788, TryCatch #3 {Exception -> 0x0786, blocks: (B:330:0x002c, B:537:0x05c8, B:336:0x0089, B:338:0x009c, B:339:0x009e, B:346:0x00c5, B:348:0x00d8, B:349:0x00da, B:356:0x0101, B:357:0x0103, B:362:0x0141, B:581:0x06f1, B:372:0x015e, B:374:0x016e, B:376:0x0172, B:378:0x017e, B:380:0x0195, B:381:0x0199, B:383:0x019d, B:385:0x01a7, B:387:0x01ad, B:534:0x0590, B:536:0x059a, B:538:0x05cd, B:397:0x01d0, B:403:0x01ed, B:404:0x01ef, B:426:0x028c, B:436:0x02a9, B:437:0x02ab, B:480:0x03ca, B:490:0x03e7, B:492:0x03f3, B:493:0x03f5, B:495:0x03fb, B:497:0x0401, B:499:0x041a, B:501:0x041e, B:503:0x0422, B:504:0x0424, B:506:0x042a, B:508:0x0444, B:510:0x0448, B:515:0x0475, B:514:0x0455, B:517:0x047b, B:519:0x048f, B:516:0x0477, B:525:0x04b2, B:531:0x04d5, B:533:0x04f1, B:544:0x05e8, B:545:0x05ea, B:577:0x06ec, B:587:0x0708, B:593:0x0724, B:595:0x072e, B:597:0x0732, B:599:0x0742, B:607:0x0761, B:609:0x0767, B:611:0x076b, B:612:0x0780, B:603:0x0755, B:605:0x075c), top: B:627:0x001c, outer: #2 }] */
    @Override // p000X.OY2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CMP(C60P c60p, LC1 lc1, String str) {
        SettableFuture settableFutureA00;
        ThreadKey threadKey;
        String str2;
        MessagesCollection messagesCollection;
        ImmutableList immutableList;
        C6Y8 c6y8;
        LiveData liveDataA0B;
        ThreadKey threadKey2;
        String str3;
        MessagesCollection messagesCollection2;
        ImmutableList immutableList2;
        String str4;
        String str5;
        String strA0g;
        AnimatedThreadActivityBannerDataModel animatedThreadActivityBannerDataModel;
        List listA0N;
        String strA0w;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0a;
        c1ye.A05("messaging.threadview.banner.ThreadViewBannerInterfaceSpec", "onPrimaryDataChanged");
        try {
            try {
                try {
                    if (!str.equals("byos_top_thread_banner") || !A04()) {
                        if (str.equals("msys_qp") && A0F()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.quickpromotion.threadviewmsys.banner.ThreadViewMsysQpBanner", "onPrimaryDataChanged");
                            ThreadViewMsysQpBanner threadViewMsysQpBanner = this.A0D;
                            C24750yX.A0I(c60p, lc1);
                            threadViewMsysQpBanner.A02 = lc1;
                            C171527zV c171527zV = (C171527zV) C273418w.A0D(threadViewMsysQpBanner.A0A);
                            User user = c60p.A04;
                            c171527zV.A00 = user != null ? user.A0a : null;
                            threadViewMsysQpBanner.A01 = c60p.A02;
                            threadViewMsysQpBanner.A0D.A01(threadViewMsysQpBanner.A0E, c60p);
                        } else if (str.equals("server_qp") && A0E()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.quickpromotion.threadview.banner.ThreadViewServerQpBanner", "onPrimaryDataChanged");
                            ThreadViewServerQpBanner threadViewServerQpBanner = this.A0C;
                            C24750yX.A0I(c60p, lc1);
                            threadViewServerQpBanner.A02 = lc1;
                            C171527zV c171527zV2 = (C171527zV) C273418w.A0D(threadViewServerQpBanner.A0A);
                            User user2 = c60p.A04;
                            c171527zV2.A00 = user2 != null ? user2.A0a : null;
                            threadViewServerQpBanner.A01 = c60p.A02;
                            threadViewServerQpBanner.A0C.A01(threadViewServerQpBanner.A0D, c60p);
                        } else {
                            if (!str.equals("proactive_warning_banner") || !A0G()) {
                                if (str.equals("armadillo_thread_cutover") && A02()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.advancedcrypto.core.threadviewbanner.ArmadilloThreadCutoverBanner", "onPrimaryDataChanged");
                                    ArmadilloThreadCutoverBanner armadilloThreadCutoverBanner = this.A01;
                                    Context context = this.A0V;
                                    C24750yX.A0G(context, 0);
                                    C18P.A1I(c60p, lc1);
                                    ThreadSummary threadSummary = c60p.A02;
                                    Integer numA0e = null;
                                    if (threadSummary != null && (animatedThreadActivityBannerDataModel = threadSummary.A12) != null && "ARMADILLO_THREAD_CUTOVER".equals(animatedThreadActivityBannerDataModel.A00())) {
                                        C273418w.A0G(armadilloThreadCutoverBanner.A00);
                                        String strA0w2 = C18N.A0w(AbstractC18130li.A0N(BuildConfig.VERSION_NAME, new String[]{"."}, 0), 0);
                                        Integer numA0e2 = strA0w2 != null ? AbstractC18180ln.A0e(strA0w2) : null;
                                        String str6 = animatedThreadActivityBannerDataModel.A03;
                                        if (str6 != null && (listA0N = AbstractC18130li.A0N(str6, new String[]{"."}, 0)) != null && (strA0w = C18N.A0w(listA0N, 0)) != null) {
                                            numA0e = AbstractC18180ln.A0e(strA0w);
                                        }
                                        if (numA0e2 != null && numA0e != null && numA0e2.intValue() <= numA0e.intValue()) {
                                            c6y8 = new C6Y8(null, lc1, new C27294Cs9(ViewOnClickListenerC48818NbV.A00(context, 65), MFO.SECONDARY, context.getString(2132018719)), null, null, null, context.getString(2132018720), null, context.getString(2132018721));
                                        }
                                    }
                                    lc1.A00();
                                } else if (str.equals("business_inbox_orders_upsell_banner") && A0D()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.nativepagereply.orders.threadviewbanner.BusinessInboxOrdersUpsellBanner", "onPrimaryDataChanged");
                                    this.A0B.A01(c60p, lc1);
                                } else if (str.equals("cm_thread_view_banner") && A07()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.communitymessaging.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation", "onPrimaryDataChanged");
                                    com.facebook.messaging.communitymessaging.plugins.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation threadViewOnDemandBannerImplementation = this.A05;
                                    synchronized (threadViewOnDemandBannerImplementation) {
                                        try {
                                            C24750yX.A0I(c60p, lc1);
                                            com.facebook.messaging.communitymessaging.plugins.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation.A0E = lc1;
                                            ThreadSummary threadSummary2 = c60p.A02;
                                            com.facebook.messaging.communitymessaging.plugins.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation.A0D = threadSummary2;
                                            if (threadSummary2 != null) {
                                                ThreadKey threadKey3 = threadSummary2.A0i;
                                                if (ThreadKey.A0a(threadKey3)) {
                                                    ThreadKey threadKey4 = threadSummary2.A0g;
                                                    String strA0g2 = threadKey4 != null ? C18O.A0g(threadKey4) : null;
                                                    String strA00 = com.facebook.messaging.communitymessaging.plugins.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation.A00(threadSummary2);
                                                    String strA0g3 = C18O.A0g(threadKey3);
                                                    NyP nyP = new NyP(strA0g2, strA00, strA0g3);
                                                    InterstitialTrigger interstitialTrigger = AbstractC464322m.A0C;
                                                    HashMap mapA0w = AnonymousClass001.A0w();
                                                    String strA002 = com.facebook.messaging.communitymessaging.plugins.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation.A00(threadSummary2);
                                                    if (threadKey4 != null && (strA0g = C18O.A0g(threadKey4)) != null) {
                                                        mapA0w.put("community_id", strA0g);
                                                    }
                                                    if (strA002 != null) {
                                                        mapA0w.put("fb_group_id", strA002);
                                                    }
                                                    mapA0w.put("thread_id", strA0g3);
                                                    mapA0w.put("thread_type", threadKey3.A06.name());
                                                    mapA0w.put("client_context_id", strA0g3);
                                                    User userA0Y = C18P.A0Y();
                                                    if (userA0Y != null && (str5 = userA0Y.A17) != null) {
                                                        mapA0w.put("user_id", str5);
                                                    }
                                                    InterstitialTrigger interstitialTrigger2 = new InterstitialTrigger(interstitialTrigger, new InterstitialTriggerContext(mapA0w));
                                                    com.facebook.messaging.communitymessaging.plugins.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation.A0B = interstitialTrigger2;
                                                    FbUserSession fbUserSession = threadViewOnDemandBannerImplementation.A03;
                                                    OnDemandControllerManager.A00(interstitialTrigger2, nyP, (OnDemandControllerManager) AbstractC29061Hl.A06(fbUserSession, 131950), new NyU(fbUserSession, threadViewOnDemandBannerImplementation, threadSummary2, lc1, nyP), EnumC46596MHe.A05);
                                                    threadViewOnDemandBannerImplementation.A07.A01(threadViewOnDemandBannerImplementation.A08, c60p);
                                                }
                                            } else {
                                                threadViewOnDemandBannerImplementation.A07.A01(threadViewOnDemandBannerImplementation.A08, c60p);
                                            }
                                        } finally {
                                        }
                                    }
                                } else if (str.equals("conversation_feedback_thread_view_banner") && A03()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.business.bmcconsiderationgrowth.conversationfeedback.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation", "onPrimaryDataChanged");
                                    ThreadViewOnDemandBannerImplementation threadViewOnDemandBannerImplementation2 = this.A02;
                                    synchronized (threadViewOnDemandBannerImplementation2) {
                                        try {
                                            boolean zA0Q = C24750yX.A0Q(0, c60p, lc1);
                                            if (!ThreadViewOnDemandBannerImplementation.A09) {
                                                FbUserSession fbUserSession2 = threadViewOnDemandBannerImplementation2.A03;
                                                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession2, 131950);
                                                User user3 = c60p.A04;
                                                if (user3 != null && (str3 = user3.A17) != null && user3.A0D() && !C24750yX.areEqual(fbUserSession2, C19p.A07)) {
                                                    String str7 = ((FbUserSessionImpl) fbUserSession2).A02;
                                                    ThreadSummary threadSummary3 = c60p.A02;
                                                    if (threadSummary3 != null) {
                                                        ThreadKey threadKey5 = threadSummary3.A0i;
                                                        if (ThreadKey.A0q(threadKey5)) {
                                                            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                                                            long jA0B = C18N.A0B(interfaceC90164IoA08, 36601651167238015L);
                                                            if (jA0B >= 1 && (messagesCollection2 = c60p.A01) != null && (immutableList2 = messagesCollection2.A01) != null && ThreadViewOnDemandBannerImplementation.A05 != immutableList2.size()) {
                                                                ThreadViewOnDemandBannerImplementation.A05 = immutableList2.size();
                                                                long jCurrentTimeMillis = System.currentTimeMillis();
                                                                int size = immutableList2.size() - (zA0Q ? 1 : 0);
                                                                int i = 1;
                                                                int i2 = 0;
                                                                for (int i3 = 1; i3 < size && Math.abs(jCurrentTimeMillis - ((Message) immutableList2.get(i3)).A05) < TimeUnit.DAYS.toMillis(jA0B); i3++) {
                                                                    if (C2A7.A0z((Message) immutableList2.get(i3), (Message) immutableList2.get(0))) {
                                                                        i++;
                                                                    } else {
                                                                        i2++;
                                                                    }
                                                                }
                                                                int iMin = Math.min(i, i2);
                                                                threadViewOnDemandBannerImplementation2.A00 = iMin;
                                                                NyQ nyQ = new NyQ(str7, Integer.valueOf(iMin), str3);
                                                                InterstitialTrigger interstitialTrigger3 = AbstractC464322m.A08;
                                                                HashMap mapA0w2 = AnonymousClass001.A0w();
                                                                C24750yX.A0C(threadKey5);
                                                                String strA0g4 = C18O.A0g(threadKey5);
                                                                mapA0w2.put("thread_id", strA0g4);
                                                                mapA0w2.put("thread_type", threadKey5.A06.name());
                                                                mapA0w2.put("client_context_id", strA0g4);
                                                                User userA0Y2 = C18P.A0Y();
                                                                if (userA0Y2 != null && (str4 = userA0Y2.A17) != null) {
                                                                    mapA0w2.put("user_id", str4);
                                                                }
                                                                mapA0w2.put("conversation_depth", String.valueOf(threadViewOnDemandBannerImplementation2.A00));
                                                                ThreadViewOnDemandBannerImplementation.A07 = new InterstitialTrigger(interstitialTrigger3, new InterstitialTriggerContext(mapA0w2));
                                                                OnDemandControllerManager onDemandControllerManager = (OnDemandControllerManager) C273418w.A0D(c273418wA02);
                                                                EnumC46596MHe enumC46596MHe = EnumC46596MHe.A04;
                                                                InterstitialTrigger interstitialTrigger4 = ThreadViewOnDemandBannerImplementation.A07;
                                                                if (interstitialTrigger4 == null) {
                                                                    C24750yX.A0O("interstitialTrigger");
                                                                    throw C0RU.createAndThrow();
                                                                }
                                                                OnDemandControllerManager.A00(interstitialTrigger4, nyQ, onDemandControllerManager, new NyT(threadViewOnDemandBannerImplementation2, lc1, interfaceC90164IoA08), enumC46596MHe);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } finally {
                                        }
                                    }
                                } else if (str.equals("cm_and_pc_event_in_thread_banner") && A0A()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.events.qp.publicchats.EventBanner", "onPrimaryDataChanged");
                                    EventBanner eventBanner = this.A08;
                                    boolean zA0Q2 = C24750yX.A0Q(0, c60p, lc1);
                                    ThreadSummary threadSummary4 = c60p.A02;
                                    if (ThreadKey.A0m(threadSummary4 != null ? threadSummary4.A0i : null) || C2TH.A08(threadSummary4)) {
                                        ThreadSummary threadSummary5 = eventBanner.A08;
                                        if (!C24750yX.areEqual(threadSummary5 != null ? threadSummary5.A0i : null, threadSummary4 != null ? threadSummary4.A0i : null)) {
                                            ((N3J) AbstractC29061Hl.A06(eventBanner.A03, 131658)).A03();
                                            eventBanner.A01.removeObserver(eventBanner.A02);
                                            eventBanner.A08 = threadSummary4;
                                            C17700kr c17700kr = null;
                                            if (threadSummary4 == null || (threadKey2 = threadSummary4.A0i) == null) {
                                                liveDataA0B = AbstractC22352AkD.A0B(c17700kr);
                                                eventBanner.A01 = liveDataA0B;
                                                C48897Nct c48897Nct = new C48897Nct(eventBanner, lc1, zA0Q2 ? 1 : 0);
                                                eventBanner.A02 = c48897Nct;
                                                liveDataA0B.observeForever(c48897Nct);
                                                if (C2TH.A08(eventBanner.A08)) {
                                                    ((N3J) AbstractC29061Hl.A06(eventBanner.A03, 131658)).A02();
                                                }
                                            } else {
                                                boolean zA08 = C2TH.A08(threadSummary4);
                                                if (threadSummary4.A0c == EnumC28011By.A0E || zA08) {
                                                    Context context2 = eventBanner.A00;
                                                    FbUserSession fbUserSession3 = eventBanner.A03;
                                                    C24750yX.A0G(threadKey2, 0);
                                                    C24750yX.A0H(context2, zA0Q2 ? 1 : 0, fbUserSession3);
                                                    liveDataA0B = Transformations.map(((N3J) C1C7.A05(fbUserSession3, 131658)).A01(threadKey2.A04), new E3Z(context2, zA0Q2 ? 1 : 0));
                                                    eventBanner.A01 = liveDataA0B;
                                                    C48897Nct c48897Nct2 = new C48897Nct(eventBanner, lc1, zA0Q2 ? 1 : 0);
                                                    eventBanner.A02 = c48897Nct2;
                                                    liveDataA0B.observeForever(c48897Nct2);
                                                    if (C2TH.A08(eventBanner.A08)) {
                                                    }
                                                } else {
                                                    c17700kr = C17700kr.A00;
                                                    liveDataA0B = AbstractC22352AkD.A0B(c17700kr);
                                                    eventBanner.A01 = liveDataA0B;
                                                    C48897Nct c48897Nct22 = new C48897Nct(eventBanner, lc1, zA0Q2 ? 1 : 0);
                                                    eventBanner.A02 = c48897Nct22;
                                                    liveDataA0B.observeForever(c48897Nct22);
                                                    if (C2TH.A08(eventBanner.A08)) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        ((N3J) AbstractC29061Hl.A06(eventBanner.A03, 131658)).A03();
                                        eventBanner.A01.removeObserver(eventBanner.A02);
                                    }
                                } else if (str.equals("cm_event_in_thread_banner_with_subscription") && A09()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.events.qp.communitymessaging.CommunityEventBanner", "onPrimaryDataChanged");
                                    CommunityEventBanner communityEventBanner = this.A07;
                                    C24750yX.A0G(c60p, 0);
                                    communityEventBanner.A07 = c60p.A02;
                                } else if (str.equals("thread_action_system_banner") && A0C()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.nativepagereply.biimthreadactionsystem.quickpromotion.ThreadActionSystemBanner", "onPrimaryDataChanged");
                                    ThreadActionSystemBanner threadActionSystemBanner = this.A0A;
                                    C24750yX.A0G(lc1, 1);
                                    C0M4 c0m4 = threadActionSystemBanner.A03.A00;
                                    C41H c41h = (C41H) c0m4.get();
                                    FbUserSession fbUserSession4 = threadActionSystemBanner.A01;
                                    Context context3 = threadActionSystemBanner.A00;
                                    if (c41h.A02(fbUserSession4, threadActionSystemBanner.A04)) {
                                        C41H c41h2 = (C41H) c0m4.get();
                                        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
                                        C18P.A13(c41h2.A02.A00, fbSharedPreferencesA0W.edit(), C41H.A04);
                                        C28061Ce c28061Ce = C41H.A05;
                                        C18O.A1H(fbSharedPreferencesA0W.edit(), c28061Ce, C18N.A05(fbSharedPreferencesA0W, c28061Ce));
                                        Uri.Builder builderAppendPath = new Uri.Builder().scheme(C18M.A00(157)).authority(context3.getResources().getResourcePackageName(C01892.messenger_qps_messenger_label_qp)).authority(context3.getResources().getResourcePackageName(C01892.messenger_qps_messenger_label_qp)).appendPath(context3.getResources().getResourceTypeName(C01892.messenger_qps_messenger_label_qp));
                                        context3.getResources();
                                        c6y8 = new C6Y8(new C49618NrX(threadActionSystemBanner, 1), lc1, new C27294Cs9(new A8B(threadActionSystemBanner, 20), MFO.SECONDARY, context3.getString(2132034098)), null, null, null, context3.getString(2132034097), builderAppendPath.appendPath("messenger_qps_messenger_label_qp").build().toString(), context3.getString(2132034099));
                                    }
                                } else if (str.equals("marketing_message_opt_in_banner") && A0B()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.marketingmessages.threadview.MarketingMessageOptInThreadViewOnDemandBannerImplementation", "onPrimaryDataChanged");
                                    MarketingMessageOptInThreadViewOnDemandBannerImplementation marketingMessageOptInThreadViewOnDemandBannerImplementation = this.A09;
                                    synchronized (marketingMessageOptInThreadViewOnDemandBannerImplementation) {
                                        try {
                                            boolean zA0Q3 = C24750yX.A0Q(0, c60p, lc1);
                                            C47209MeI c47209MeI = (C47209MeI) AbstractC272018e.A05(131653);
                                            FbUserSession fbUserSession5 = marketingMessageOptInThreadViewOnDemandBannerImplementation.A05;
                                            if (C18N.A1X(C1CO.A03(), 72339455561827744L)) {
                                                C273418w c273418wA022 = AbstractC29061Hl.A02(fbUserSession5, 131950);
                                                User user4 = c60p.A04;
                                                if (user4 != null && (str2 = user4.A17) != null && user4.A0D() && !C24750yX.areEqual(fbUserSession5, C19p.A07)) {
                                                    String str8 = ((FbUserSessionImpl) fbUserSession5).A02;
                                                    ThreadSummary threadSummary6 = c60p.A02;
                                                    if (threadSummary6 != null) {
                                                        ThreadKey threadKey6 = threadSummary6.A0i;
                                                        if (ThreadKey.A0q(threadKey6) && (messagesCollection = c60p.A01) != null && (immutableList = messagesCollection.A01) != null && marketingMessageOptInThreadViewOnDemandBannerImplementation.A00 != immutableList.size()) {
                                                            marketingMessageOptInThreadViewOnDemandBannerImplementation.A00 = immutableList.size();
                                                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                                                            int size2 = immutableList.size() - (zA0Q3 ? 1 : 0);
                                                            int i4 = 1;
                                                            int i5 = 0;
                                                            for (int i6 = 1; i6 < size2 && Math.abs(jCurrentTimeMillis2 - ((Message) immutableList.get(i6)).A05) < AbstractC22360AkL.A08(); i6++) {
                                                                if (C2A7.A0z((Message) immutableList.get(i6), (Message) immutableList.get(0))) {
                                                                    i4++;
                                                                } else {
                                                                    i5++;
                                                                }
                                                            }
                                                            int iMin2 = Math.min(i4, i5);
                                                            NyR nyR = new NyR(Integer.valueOf(iMin2), str8, str2);
                                                            InterstitialTrigger interstitialTrigger5 = AbstractC464322m.A08;
                                                            HashMap mapA0w3 = AnonymousClass001.A0w();
                                                            C24750yX.A0C(threadKey6);
                                                            String strA0g5 = C18O.A0g(threadKey6);
                                                            mapA0w3.put("thread_id", strA0g5);
                                                            mapA0w3.put("thread_type", threadKey6.A06.name());
                                                            mapA0w3.put("client_context_id", strA0g5);
                                                            mapA0w3.put("user_id", str8);
                                                            AbstractC44810L6p.A1M("conversation_depth", mapA0w3, iMin2);
                                                            InterstitialTrigger interstitialTrigger6 = new InterstitialTrigger(interstitialTrigger5, new InterstitialTriggerContext(mapA0w3));
                                                            OnDemandControllerManager.A00(interstitialTrigger6, nyR, (OnDemandControllerManager) C273418w.A0D(c273418wA022), new NyV(interstitialTrigger6, c47209MeI, marketingMessageOptInThreadViewOnDemandBannerImplementation, lc1, str2), EnumC46596MHe.A04);
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                } else if (str.equals("group_chat_upgrade_countdown_banner") && A06()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.communitymessaging.groupchatupgrades.countdownthreadviewbanner.GroupChatUpgradeCountdownThreadViewBannerImplementation", "onPrimaryDataChanged");
                                    this.A04.A00(c60p);
                                } else if (str.equals("communities_cc_deprecation_thread_banner") && A05()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.communitymessaging.ccdeprecation.threadbanner.MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl", "onPrimaryDataChanged");
                                    MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl = this.A03;
                                    boolean zA0V = C24750yX.A0V(c60p, lc1);
                                    ThreadSummary threadSummary7 = c60p.A02;
                                    if (threadSummary7 == null || (threadKey = threadSummary7.A0g) == null) {
                                        lc1.A00();
                                        Future future = messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl.A00;
                                        if (future != null) {
                                            future.cancel(zA0V);
                                        }
                                        settableFutureA00 = null;
                                        messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl.A00 = settableFutureA00;
                                    } else {
                                        long jA0w = threadKey.A0w();
                                        long j = threadSummary7.A06;
                                        Long lValueOf = Long.valueOf(jA0w);
                                        if (!C1289065j.A01(lValueOf, j)) {
                                            C22937Au9 c22937Au9 = (C22937Au9) C273418w.A0D(messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl.A04);
                                            FbUserSession fbUserSession6 = messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl.A02;
                                            if (c22937Au9.A03(fbUserSession6) && lValueOf != null && MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl.A00(messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl)) {
                                                if (messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl.A00 == null) {
                                                    messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl.A00 = null;
                                                    settableFutureA00 = ((C208319ul) C273418w.A0D(messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl.A05)).A00(messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl.A01, fbUserSession6, new C49569Nqk(messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl, lc1, jA0w), jA0w);
                                                }
                                            }
                                            messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl.A00 = settableFutureA00;
                                        }
                                    }
                                }
                            }
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.supportinclusion.proactivewarning.threadviewbanner.ProactiveWarningThreadViewBanner", "onPrimaryDataChanged");
                            ProactiveWarningThreadViewBanner proactiveWarningThreadViewBanner = this.A0E;
                            synchronized (proactiveWarningThreadViewBanner) {
                                try {
                                    boolean zA0V2 = C24750yX.A0V(c60p, lc1);
                                    ThreadSummary threadSummary8 = c60p.A02;
                                    if (!proactiveWarningThreadViewBanner.A04 && threadSummary8 != null) {
                                        C141486je c141486je = (C141486je) C273418w.A0D(proactiveWarningThreadViewBanner.A0E);
                                        long j2 = threadSummary8.A0i.A04;
                                        FbUserSession fbUserSession7 = proactiveWarningThreadViewBanner.A06;
                                        proactiveWarningThreadViewBanner.A03 = c141486je.A01(fbUserSession7, j2);
                                        C141526ji c141526jiA01 = ((C141506jg) C273418w.A0D(proactiveWarningThreadViewBanner.A0A)).A01(fbUserSession7, j2);
                                        proactiveWarningThreadViewBanner.A02 = c141526jiA01;
                                        c141526jiA01.A04();
                                        proactiveWarningThreadViewBanner.A04 = zA0V2;
                                        proactiveWarningThreadViewBanner.A0H.execute(new RunnableC22815As9(threadSummary8, lc1, proactiveWarningThreadViewBanner));
                                    }
                                } finally {
                                }
                            }
                        }
                        C18P.A18(c1ye);
                    }
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.business.marketingmessaging.byosthreadbanner.BYOSTopComposerThreadBannerImplementation", "onPrimaryDataChanged");
                    boolean zA0Q4 = C24750yX.A0Q(0, c60p, lc1);
                    Resources resources = (Resources) C272118f.A01(65574);
                    c6y8 = new C6Y8(new C49618NrX(lc1, 0), lc1, new C27294Cs9(new A8B(c60p, 7), MFO.SECONDARY, resources.getString(2132019606)), null, null, Boolean.valueOf(zA0Q4), resources.getString(2132019607), "ls://icon?icon=megaphone-alt&iconColor=gray", resources.getString(2132019608));
                    lc1.A01(c6y8);
                    C18P.A18(c1ye);
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th2) {
                C18P.A18(c1ye);
                throw th2;
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.OY2
    public void DDx(LC1 lc1, String str) {
        MarketingMessageOptInThreadViewOnDemandBannerImplementation marketingMessageOptInThreadViewOnDemandBannerImplementation;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0a;
        c1ye.A05("messaging.threadview.banner.ThreadViewBannerInterfaceSpec", "subscribe");
        try {
            try {
                try {
                    if (str.equals("msys_qp") && A0F()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.quickpromotion.threadviewmsys.banner.ThreadViewMsysQpBanner", "subscribe");
                        ThreadViewMsysQpBanner threadViewMsysQpBanner = this.A0D;
                        C24750yX.A0G(lc1, 0);
                        threadViewMsysQpBanner.A02 = lc1;
                        threadViewMsysQpBanner.A0D.A02(threadViewMsysQpBanner.A0E, "msys_qp");
                    } else if (str.equals("server_qp") && A0E()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.quickpromotion.threadview.banner.ThreadViewServerQpBanner", "subscribe");
                        ThreadViewServerQpBanner threadViewServerQpBanner = this.A0C;
                        C24750yX.A0G(lc1, 0);
                        threadViewServerQpBanner.A02 = lc1;
                        threadViewServerQpBanner.A0C.A02(threadViewServerQpBanner.A0D, "server_qp");
                    } else {
                        if (str.equals("proactive_warning_banner") && A0G()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.supportinclusion.proactivewarning.threadviewbanner.ProactiveWarningThreadViewBanner", "subscribe");
                            ProactiveWarningThreadViewBanner proactiveWarningThreadViewBanner = this.A0E;
                            synchronized (proactiveWarningThreadViewBanner) {
                                try {
                                    proactiveWarningThreadViewBanner.A05 = true;
                                    marketingMessageOptInThreadViewOnDemandBannerImplementation = proactiveWarningThreadViewBanner;
                                } finally {
                                }
                            }
                        } else if (str.equals("messenger_thread_co_present_banner") && A08()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.copresence.threadheader.qp.banner.CopresenceQPBannerImplementation", "subscribe");
                            CopresenceQPBannerImplementation copresenceQPBannerImplementation = this.A06;
                            C24750yX.A0G(lc1, 0);
                            if (ThreadKey.A0q(copresenceQPBannerImplementation.A03)) {
                                int iA00 = ((C182958jG) AbstractC272018e.A05(67896)).A00(copresenceQPBannerImplementation.A01, C182958jG.A01);
                                C272118f.A01(67898);
                                if (iA00 < 1) {
                                    AbstractC90674Kz abstractC90674Kz = copresenceQPBannerImplementation.A02;
                                    C24750yX.A0G(abstractC90674Kz, 1);
                                    ((C48030MsO) abstractC90674Kz.A00(131652)).A01 = new C47928Mqd(copresenceQPBannerImplementation, lc1);
                                }
                            }
                        } else if (str.equals("cm_thread_view_banner") && A07()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation", "subscribe");
                            com.facebook.messaging.communitymessaging.plugins.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation threadViewOnDemandBannerImplementation = this.A05;
                            synchronized (threadViewOnDemandBannerImplementation) {
                                try {
                                    C24750yX.A0G(lc1, 0);
                                    threadViewOnDemandBannerImplementation.A01 = true;
                                    com.facebook.messaging.communitymessaging.plugins.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation.A0E = lc1;
                                    threadViewOnDemandBannerImplementation.A07.A02(threadViewOnDemandBannerImplementation.A08, "cm_thread_view_banner");
                                } finally {
                                }
                            }
                        } else if (str.equals("conversation_feedback_thread_view_banner") && A03()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.business.bmcconsiderationgrowth.conversationfeedback.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation", "subscribe");
                            ThreadViewOnDemandBannerImplementation threadViewOnDemandBannerImplementation2 = this.A02;
                            synchronized (threadViewOnDemandBannerImplementation2) {
                                try {
                                    threadViewOnDemandBannerImplementation2.A01 = true;
                                    marketingMessageOptInThreadViewOnDemandBannerImplementation = threadViewOnDemandBannerImplementation2;
                                } finally {
                                }
                            }
                        } else if (str.equals("cm_event_in_thread_banner_with_subscription") && A09()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.events.qp.communitymessaging.CommunityEventBanner", "subscribe");
                            CommunityEventBanner communityEventBanner = this.A07;
                            InterfaceC165037nE interfaceC165037nE = this.A0b;
                            boolean zA0Q = C24750yX.A0Q(0, lc1, interfaceC165037nE);
                            ThreadKey threadKey = communityEventBanner.A06;
                            Context context = communityEventBanner.A00;
                            FbUserSession fbUserSession = communityEventBanner.A03;
                            C24750yX.A0G(threadKey, 0);
                            C24750yX.A0H(context, zA0Q ? 1 : 0, fbUserSession);
                            LiveData map = Transformations.map(((N3J) C1C7.A05(fbUserSession, 131658)).A01(threadKey.A04), new E3Z(context, zA0Q ? 1 : 0));
                            communityEventBanner.A01 = map;
                            DGK dgk = new DGK(3, communityEventBanner, lc1, interfaceC165037nE);
                            communityEventBanner.A02 = dgk;
                            map.observeForever(dgk);
                            ((N3J) AbstractC29061Hl.A06(fbUserSession, 131658)).A02();
                        } else {
                            if (!str.equals("marketing_message_opt_in_banner") || !A0B()) {
                                if (str.equals("group_chat_upgrade_countdown_banner") && A06()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.communitymessaging.groupchatupgrades.countdownthreadviewbanner.GroupChatUpgradeCountdownThreadViewBannerImplementation", "subscribe");
                                    this.A04.A01(lc1);
                                }
                            }
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.marketingmessages.threadview.MarketingMessageOptInThreadViewOnDemandBannerImplementation", "subscribe");
                            MarketingMessageOptInThreadViewOnDemandBannerImplementation marketingMessageOptInThreadViewOnDemandBannerImplementation2 = this.A09;
                            synchronized (marketingMessageOptInThreadViewOnDemandBannerImplementation2) {
                                try {
                                    marketingMessageOptInThreadViewOnDemandBannerImplementation2.A03 = true;
                                    marketingMessageOptInThreadViewOnDemandBannerImplementation = marketingMessageOptInThreadViewOnDemandBannerImplementation2;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    }
                    C18P.A18(c1ye);
                } catch (Throwable th2) {
                    C18P.A18(c1ye);
                    throw th2;
                }
            } catch (Exception e) {
                throw e;
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.OY2
    public void DHG(String str) {
        ThreadViewOnDemandBannerImplementation threadViewOnDemandBannerImplementation;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0a;
        c1ye.A05("messaging.threadview.banner.ThreadViewBannerInterfaceSpec", "unsubscribe");
        try {
            try {
                try {
                    if (str.equals("msys_qp") && A0F()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.quickpromotion.threadviewmsys.banner.ThreadViewMsysQpBanner", "unsubscribe");
                        ThreadViewMsysQpBanner threadViewMsysQpBanner = this.A0D;
                        threadViewMsysQpBanner.A01 = null;
                        threadViewMsysQpBanner.A02 = null;
                        threadViewMsysQpBanner.A00 = null;
                        threadViewMsysQpBanner.A0D.A00();
                        C273418w.A0G(threadViewMsysQpBanner.A08);
                        if (C18N.A1X(C1CO.A08(), 36325446116202992L)) {
                            ListenableFuture listenableFuture = threadViewMsysQpBanner.A03;
                            if (listenableFuture != null) {
                                listenableFuture.cancel(false);
                            }
                            threadViewMsysQpBanner.A03 = null;
                        }
                    } else if (str.equals("server_qp") && A0E()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.quickpromotion.threadview.banner.ThreadViewServerQpBanner", "unsubscribe");
                        ThreadViewServerQpBanner threadViewServerQpBanner = this.A0C;
                        threadViewServerQpBanner.A01 = null;
                        threadViewServerQpBanner.A02 = null;
                        threadViewServerQpBanner.A00 = null;
                        Future future = threadViewServerQpBanner.A03;
                        if (future != null) {
                            future.cancel(false);
                        }
                        threadViewServerQpBanner.A0C.A00();
                    } else {
                        if (str.equals("proactive_warning_banner") && A0G()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.supportinclusion.proactivewarning.threadviewbanner.ProactiveWarningThreadViewBanner", "unsubscribe");
                            ProactiveWarningThreadViewBanner proactiveWarningThreadViewBanner = this.A0E;
                            synchronized (proactiveWarningThreadViewBanner) {
                                try {
                                    ProactiveWarningThreadViewBanner.A00(proactiveWarningThreadViewBanner);
                                    C141496jf c141496jf = proactiveWarningThreadViewBanner.A03;
                                    if (c141496jf != null) {
                                        c141496jf.A01();
                                    }
                                    proactiveWarningThreadViewBanner.A03 = null;
                                    C141526ji c141526ji = proactiveWarningThreadViewBanner.A02;
                                    if (c141526ji != null) {
                                        c141526ji.A05(proactiveWarningThreadViewBanner.A0J);
                                    }
                                    proactiveWarningThreadViewBanner.A02 = null;
                                    proactiveWarningThreadViewBanner.A04 = false;
                                    proactiveWarningThreadViewBanner.A05 = false;
                                    threadViewOnDemandBannerImplementation = proactiveWarningThreadViewBanner;
                                } finally {
                                }
                            }
                        } else if (str.equals("messenger_thread_co_present_banner") && A08()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.copresence.threadheader.qp.banner.CopresenceQPBannerImplementation", "unsubscribe");
                            CopresenceQPBannerImplementation copresenceQPBannerImplementation = this.A06;
                            if (ThreadKey.A0q(copresenceQPBannerImplementation.A03)) {
                                AbstractC90674Kz abstractC90674Kz = copresenceQPBannerImplementation.A02;
                                C24750yX.A0G(abstractC90674Kz, 1);
                                ((C48030MsO) abstractC90674Kz.A00(131652)).A01 = null;
                            }
                        } else if (str.equals("cm_thread_view_banner") && A07()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation", "unsubscribe");
                            com.facebook.messaging.communitymessaging.plugins.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation threadViewOnDemandBannerImplementation2 = this.A05;
                            synchronized (threadViewOnDemandBannerImplementation2) {
                                try {
                                    threadViewOnDemandBannerImplementation2.A01 = false;
                                    com.facebook.messaging.communitymessaging.plugins.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation.A0E = null;
                                    com.facebook.messaging.communitymessaging.plugins.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation.A0D = null;
                                    com.facebook.messaging.communitymessaging.plugins.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation.A0C = null;
                                    Future future2 = threadViewOnDemandBannerImplementation2.A00;
                                    if (future2 != null) {
                                        future2.cancel(false);
                                    }
                                    threadViewOnDemandBannerImplementation2.A07.A00();
                                    threadViewOnDemandBannerImplementation = threadViewOnDemandBannerImplementation2;
                                } finally {
                                }
                            }
                        } else if (str.equals("conversation_feedback_thread_view_banner") && A03()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.business.bmcconsiderationgrowth.conversationfeedback.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation", "unsubscribe");
                            ThreadViewOnDemandBannerImplementation threadViewOnDemandBannerImplementation3 = this.A02;
                            synchronized (threadViewOnDemandBannerImplementation3) {
                                try {
                                    threadViewOnDemandBannerImplementation3.A01 = false;
                                    ThreadViewOnDemandBannerImplementation.A05 = -1;
                                    ThreadViewOnDemandBannerImplementation.A09 = false;
                                    threadViewOnDemandBannerImplementation = threadViewOnDemandBannerImplementation3;
                                } finally {
                                }
                            }
                        } else if (str.equals("cm_event_in_thread_banner_with_subscription") && A09()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.events.qp.communitymessaging.CommunityEventBanner", "unsubscribe");
                            CommunityEventBanner communityEventBanner = this.A07;
                            AbstractC27860DAt.A05(communityEventBanner.A08);
                            ((N3J) AbstractC29061Hl.A06(communityEventBanner.A03, 131658)).A03();
                            communityEventBanner.A01.removeObserver(communityEventBanner.A02);
                        } else if (str.equals("marketing_message_opt_in_banner") && A0B()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.marketingmessages.threadview.MarketingMessageOptInThreadViewOnDemandBannerImplementation", "unsubscribe");
                            MarketingMessageOptInThreadViewOnDemandBannerImplementation marketingMessageOptInThreadViewOnDemandBannerImplementation = this.A09;
                            synchronized (marketingMessageOptInThreadViewOnDemandBannerImplementation) {
                                try {
                                    marketingMessageOptInThreadViewOnDemandBannerImplementation.A03 = false;
                                    marketingMessageOptInThreadViewOnDemandBannerImplementation.A00 = 0;
                                    marketingMessageOptInThreadViewOnDemandBannerImplementation.A01 = null;
                                    marketingMessageOptInThreadViewOnDemandBannerImplementation.A02 = false;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        } else {
                            if (!str.equals("group_chat_upgrade_countdown_banner") || !A06()) {
                                if (str.equals("communities_cc_deprecation_thread_banner") && A05()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.communitymessaging.ccdeprecation.threadbanner.MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl", "unsubscribe");
                                    MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl = this.A03;
                                    Future future3 = messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl.A00;
                                    if (future3 != null) {
                                        future3.cancel(true);
                                    }
                                    messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl.A00 = null;
                                }
                            }
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.groupchatupgrades.countdownthreadviewbanner.GroupChatUpgradeCountdownThreadViewBannerImplementation", "unsubscribe");
                            ((C44914LBx) C273418w.A0D(this.A04.A00)).A01(995);
                        }
                    }
                    C18P.A18(c1ye);
                } catch (Throwable th2) {
                    C18P.A18(c1ye);
                    throw th2;
                }
            } catch (Exception e) {
                throw e;
            }
        } finally {
            c1ye.A00();
        }
    }
}
