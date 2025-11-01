package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.communitymessaging.plugins.adminactions.mutedmemberbanner.MutedMemberBannerImplementation;
import com.facebook.messaging.communitymessaging.plugins.adminactions.promotetomoderatorinvitationbanner.PromoteToModeratorInvitationBannerImplementation;
import com.facebook.messaging.communitymessaging.plugins.channellist.channellistondemandpromotionbanner.ChannelListOnDemandPromotionBannerImplementation;
import com.facebook.messaging.communitymessaging.plugins.channellist.channellistserverqpbanner.ChannelListServerPromotionBannerImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitymessagingdisabling.communitymessagingdisablingbanner.CommunityMessagingDisablingBannerImplementation;
import com.facebook.messaging.marketplace.plugins.marketplacefolder.threadlistqp.MarketplaceThreadlistPromotionalBannerImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.quickpromotion.ondemand.OnDemandControllerManager;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LBP implements InterfaceC89864Ha {
    public MutedMemberBannerImplementation A00;
    public PromoteToModeratorInvitationBannerImplementation A01;
    public ChannelListOnDemandPromotionBannerImplementation A02;
    public ChannelListServerPromotionBannerImplementation A03;
    public CommunityMessagingDisablingBannerImplementation A04;
    public MarketplaceThreadlistPromotionalBannerImplementation A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public Object A09;
    public Object A0A;
    public Object A0B;
    public final Context A0C;
    public final C0X0 A0D;
    public final LifecycleOwner A0E;
    public final FbUserSession A0F;
    public final AbstractC90674Kz A0H;
    public final InterfaceC88964Cw A0I;
    public final C44031wc A0J;
    public final ParcelableSecondaryData A0L;
    public final C4H2 A0G = C1Y9.A02;
    public final C1YE A0K = C1YE.A01;

    @NeverInline
    public LBP(Context context, C0X0 c0x0, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC88964Cw interfaceC88964Cw, C44031wc c44031wc, ParcelableSecondaryData parcelableSecondaryData) {
        this.A0C = context;
        this.A0I = interfaceC88964Cw;
        this.A0E = lifecycleOwner;
        this.A0D = c0x0;
        this.A0H = abstractC90674Kz;
        this.A0J = c44031wc;
        this.A0F = fbUserSession;
        this.A0L = parcelableSecondaryData;
    }

    public static PromoteToModeratorInvitationBannerImplementation A00(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, InterfaceC88964Cw interfaceC88964Cw, C44031wc c44031wc) {
        C18Q.A0W(context, fbUserSession, interfaceC88964Cw);
        C24750yX.A0G(lifecycleOwner, 5);
        PromoteToModeratorInvitationBannerImplementation promoteToModeratorInvitationBannerImplementation = new PromoteToModeratorInvitationBannerImplementation();
        promoteToModeratorInvitationBannerImplementation.A00 = context;
        promoteToModeratorInvitationBannerImplementation.A05 = fbUserSession;
        promoteToModeratorInvitationBannerImplementation.A07 = interfaceC88964Cw;
        promoteToModeratorInvitationBannerImplementation.A08 = c44031wc;
        promoteToModeratorInvitationBannerImplementation.A01 = lifecycleOwner;
        promoteToModeratorInvitationBannerImplementation.A06 = AbstractC29061Hl.A02(fbUserSession, 67866);
        promoteToModeratorInvitationBannerImplementation.A04 = new DGJ(promoteToModeratorInvitationBannerImplementation, 10);
        promoteToModeratorInvitationBannerImplementation.A0A = new DSP(promoteToModeratorInvitationBannerImplementation, 2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return promoteToModeratorInvitationBannerImplementation;
    }

    public static ChannelListServerPromotionBannerImplementation A01(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC88964Cw interfaceC88964Cw, C44031wc c44031wc, ParcelableSecondaryData parcelableSecondaryData) {
        AbstractC93764aE.A0k(1, interfaceC88964Cw, abstractC90674Kz, context);
        C24750yX.A0G(fbUserSession, 5);
        ChannelListServerPromotionBannerImplementation channelListServerPromotionBannerImplementation = new ChannelListServerPromotionBannerImplementation();
        channelListServerPromotionBannerImplementation.A06 = interfaceC88964Cw;
        channelListServerPromotionBannerImplementation.A07 = c44031wc;
        channelListServerPromotionBannerImplementation.A02 = abstractC90674Kz;
        channelListServerPromotionBannerImplementation.A00 = context;
        channelListServerPromotionBannerImplementation.A01 = fbUserSession;
        channelListServerPromotionBannerImplementation.A0B = parcelableSecondaryData;
        channelListServerPromotionBannerImplementation.A05 = C273518x.A00(82551);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return channelListServerPromotionBannerImplementation;
    }

    public static CommunityMessagingDisablingBannerImplementation A02(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC88964Cw interfaceC88964Cw, C44031wc c44031wc) {
        AbstractC22363AkO.A1U(context, fbUserSession, interfaceC88964Cw, c0x0);
        CommunityMessagingDisablingBannerImplementation communityMessagingDisablingBannerImplementation = new CommunityMessagingDisablingBannerImplementation();
        communityMessagingDisablingBannerImplementation.A00 = context;
        communityMessagingDisablingBannerImplementation.A04 = fbUserSession;
        communityMessagingDisablingBannerImplementation.A08 = interfaceC88964Cw;
        communityMessagingDisablingBannerImplementation.A01 = c0x0;
        communityMessagingDisablingBannerImplementation.A09 = c44031wc;
        communityMessagingDisablingBannerImplementation.A05 = AbstractC93734aB.A0d();
        communityMessagingDisablingBannerImplementation.A06 = C273318u.A00(83048);
        communityMessagingDisablingBannerImplementation.A07 = C273518x.A00(82004);
        ThreadKey threadKey = c44031wc.A01;
        if (threadKey == null) {
            throw C18N.A0j();
        }
        communityMessagingDisablingBannerImplementation.A0B = C18O.A0g(threadKey);
        communityMessagingDisablingBannerImplementation.A0C = "";
        communityMessagingDisablingBannerImplementation.A03 = new DGJ(communityMessagingDisablingBannerImplementation, 12);
        communityMessagingDisablingBannerImplementation.A0A = new DSP(communityMessagingDisablingBannerImplementation, 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return communityMessagingDisablingBannerImplementation;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0039 A[Catch: Exception -> 0x005a, all -> 0x0060, TryCatch #1 {Exception -> 0x005a, blocks: (B:40:0x0016, B:42:0x001e, B:52:0x003c, B:54:0x0048, B:55:0x0057, B:51:0x0039, B:43:0x0023, B:45:0x0029, B:47:0x002d, B:48:0x0032), top: B:67:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A06 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0K;
            String strA00 = AbstractC165597oP.A00(159);
            c1ye.A02("messaging.communitymessaging.adminactions.mutedmemberbanner.MutedMemberBannerImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0G.BZU(strA00);
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC204939nv.A00 != i || (bool = AbstractC204939nv.A01) == null) ? AbstractC204939nv.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C44031wc c44031wc = this.A0J;
                        C24750yX.A0G(c44031wc, 0);
                        if (c44031wc.A00 == EnumC28011By.A0E) {
                            this.A00 = new MutedMemberBannerImplementation(this.A0C, this.A0F, this.A0I, c44031wc);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A06 = obj;
                    }
                } catch (Exception e) {
                    this.A06 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A06 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0039 A[Catch: Exception -> 0x005a, all -> 0x0060, TryCatch #1 {Exception -> 0x005a, blocks: (B:40:0x0016, B:42:0x001e, B:52:0x003c, B:54:0x0049, B:55:0x0057, B:51:0x0039, B:43:0x0023, B:45:0x0029, B:47:0x002d, B:48:0x0032), top: B:67:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A07 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0K;
            String strA00 = AbstractC165597oP.A00(159);
            c1ye.A02("messaging.communitymessaging.adminactions.promotetomoderatorinvitationbanner.PromoteToModeratorInvitationBannerImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0G.BZU(strA00);
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC204939nv.A00 != i || (bool = AbstractC204939nv.A01) == null) ? AbstractC204939nv.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A0C;
                        C44031wc c44031wc = this.A0J;
                        C24750yX.A0G(c44031wc, 1);
                        if (c44031wc.A00 == EnumC28011By.A0E) {
                            this.A01 = A00(context, this.A0E, this.A0F, this.A0I, c44031wc);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A07 = obj;
                    }
                } catch (Exception e) {
                    this.A07 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A07 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0048 A[Catch: Exception -> 0x004b, all -> 0x0051, TRY_LEAVE, TryCatch #1 {Exception -> 0x004b, blocks: (B:31:0x0010, B:33:0x0018, B:35:0x0024, B:36:0x0045, B:37:0x0048), top: B:49:0x0010, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        Object obj;
        if (this.A08 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0K;
            c1ye.A02("messaging.communitymessaging.channellist.channellistondemandpromotionbanner.ChannelListOnDemandPromotionBannerImplementation");
            try {
                try {
                    if (C18Q.A0e(this.A0G, c1ye, atomicIntegerA15)) {
                        C44031wc c44031wc = this.A0J;
                        C24750yX.A0G(c44031wc, 0);
                        if (c44031wc.A00 == EnumC28011By.A0E) {
                            Context context = this.A0C;
                            FbUserSession fbUserSession = this.A0F;
                            InterfaceC88964Cw interfaceC88964Cw = this.A0I;
                            ParcelableSecondaryData parcelableSecondaryData = this.A0L;
                            AbstractC165637oT.A11(1, context, fbUserSession, interfaceC88964Cw);
                            ChannelListOnDemandPromotionBannerImplementation channelListOnDemandPromotionBannerImplementation = new ChannelListOnDemandPromotionBannerImplementation();
                            channelListOnDemandPromotionBannerImplementation.A00 = context;
                            channelListOnDemandPromotionBannerImplementation.A01 = fbUserSession;
                            channelListOnDemandPromotionBannerImplementation.A03 = c44031wc;
                            channelListOnDemandPromotionBannerImplementation.A02 = interfaceC88964Cw;
                            channelListOnDemandPromotionBannerImplementation.A04 = parcelableSecondaryData;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A02 = channelListOnDemandPromotionBannerImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A08 = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:37:0x0039 A[Catch: Exception -> 0x003c, all -> 0x0042, TRY_LEAVE, TryCatch #1 {Exception -> 0x003c, blocks: (B:31:0x0010, B:33:0x0018, B:35:0x0024, B:36:0x0036, B:37:0x0039), top: B:49:0x0010, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        Object obj;
        if (this.A09 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0K;
            c1ye.A02("messaging.communitymessaging.channellist.channellistserverqpbanner.ChannelListServerPromotionBannerImplementation");
            try {
                try {
                    if (C18Q.A0e(this.A0G, c1ye, atomicIntegerA15)) {
                        C44031wc c44031wc = this.A0J;
                        C24750yX.A0G(c44031wc, 0);
                        if (c44031wc.A00 == EnumC28011By.A0E) {
                            this.A03 = A01(this.A0C, this.A0F, this.A0H, this.A0I, c44031wc, this.A0L);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A09 = obj;
                    }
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

    /* JADX WARN: Removed duplicated region for block: B:71:0x0050 A[Catch: Exception -> 0x007d, all -> 0x0083, TryCatch #1 {Exception -> 0x007d, blocks: (B:54:0x0012, B:56:0x001a, B:72:0x0053, B:74:0x005f, B:76:0x0063, B:77:0x0073, B:71:0x0050, B:57:0x001f, B:59:0x0025, B:61:0x0029, B:62:0x002e, B:68:0x0047, B:65:0x0034, B:67:0x0044, B:81:0x0079, B:82:0x007c), top: B:94:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A07() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (this.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0K;
            c1ye.A02("messaging.communitymessaging.communitymessagingdisabling.communitymessagingdisablingbanner.CommunityMessagingDisablingBannerImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0G.BZU("com.facebook.messaging.communitymessaging.plugins.communitymessagingdisabling.CommunitymessagingCommunitymessagingdisablingKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC46726MNg.A00;
                        if (i2 != i || (bool = AbstractC46726MNg.A01) == null) {
                            if (AbstractC46726MNg.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.communitymessaging.communitymessagingdisabling.CommunitymessagingCommunitymessagingdisablingKillSwitch");
                                try {
                                    try {
                                        AbstractC46726MNg.A01 = true;
                                        AbstractC46726MNg.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC46726MNg.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        C44031wc c44031wc = this.A0J;
                        C24750yX.A0G(c44031wc, 0);
                        if (c44031wc.A00 != EnumC28011By.A0E || c44031wc.A01 == null) {
                            obj = C1Y5.A03;
                        } else {
                            this.A04 = A02(this.A0C, this.A0D, this.A0F, this.A0I, c44031wc);
                            obj = C1Y5.A02;
                        }
                        this.A0A = obj;
                    }
                } catch (Exception e2) {
                    this.A0A = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0A != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0039 A[Catch: Exception -> 0x007a, all -> 0x0080, TryCatch #1 {Exception -> 0x007a, blocks: (B:42:0x0016, B:44:0x001e, B:54:0x003c, B:56:0x0049, B:58:0x0058, B:59:0x0077, B:53:0x0039, B:45:0x0023, B:47:0x0029, B:49:0x002d, B:50:0x0032), top: B:71:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A08() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0K;
            String strA00 = AbstractC165597oP.A00(33);
            c1ye.A02("messaging.marketplace.marketplacefolder.threadlistqp.MarketplaceThreadlistPromotionalBannerImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0G.BZU(strA00);
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182798ix.A00 != i || (bool = AbstractC182798ix.A01) == null) ? AbstractC182798ix.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A0F;
                        C44031wc c44031wc = this.A0J;
                        AbstractC93754aD.A1N(fbUserSession, c44031wc, 1);
                        if (c44031wc.A00 == EnumC28011By.A0O && C18N.A1X(C1CO.A08(), 36319136813890561L)) {
                            InterfaceC88964Cw interfaceC88964Cw = this.A0I;
                            AbstractC90674Kz abstractC90674Kz = this.A0H;
                            Context context = this.A0C;
                            AbstractC93764aE.A0k(1, interfaceC88964Cw, abstractC90674Kz, context);
                            MarketplaceThreadlistPromotionalBannerImplementation marketplaceThreadlistPromotionalBannerImplementation = new MarketplaceThreadlistPromotionalBannerImplementation();
                            marketplaceThreadlistPromotionalBannerImplementation.A05 = interfaceC88964Cw;
                            marketplaceThreadlistPromotionalBannerImplementation.A06 = c44031wc;
                            marketplaceThreadlistPromotionalBannerImplementation.A02 = abstractC90674Kz;
                            marketplaceThreadlistPromotionalBannerImplementation.A00 = context;
                            marketplaceThreadlistPromotionalBannerImplementation.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A05 = marketplaceThreadlistPromotionalBannerImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0B = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:251:0x029b A[Catch: Exception -> 0x045e, all -> 0x0460, TRY_LEAVE, TryCatch #1 {Exception -> 0x045e, blocks: (B:185:0x0034, B:191:0x00ad, B:200:0x0162, B:209:0x01c2, B:211:0x01ce, B:306:0x03a7, B:212:0x01d3, B:214:0x01d9, B:216:0x01df, B:218:0x01e3, B:220:0x01f7, B:222:0x01fb, B:224:0x0216, B:231:0x0229, B:232:0x0243, B:234:0x024d, B:236:0x026c, B:238:0x0270, B:240:0x0278, B:242:0x027c, B:246:0x0289, B:249:0x0295, B:251:0x029b, B:248:0x028f, B:230:0x0223, B:255:0x02a7, B:245:0x0284, B:261:0x02c2, B:264:0x02cf, B:266:0x02e5, B:268:0x02ef, B:270:0x02f3, B:275:0x02ff, B:276:0x0319, B:278:0x0325, B:280:0x0333, B:282:0x0337, B:284:0x033f, B:286:0x0343, B:290:0x034f, B:295:0x035f, B:297:0x0367, B:299:0x036b, B:305:0x03a3, B:292:0x0355, B:294:0x0359, B:304:0x039e, B:289:0x034b, B:312:0x03be, B:314:0x03c8, B:316:0x03cc, B:318:0x03d0, B:320:0x03d4, B:322:0x041b, B:324:0x041f, B:326:0x0427, B:328:0x0431, B:329:0x0437, B:330:0x043e), top: B:349:0x0024, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0355 A[Catch: Exception -> 0x045e, all -> 0x0460, TryCatch #1 {Exception -> 0x045e, blocks: (B:185:0x0034, B:191:0x00ad, B:200:0x0162, B:209:0x01c2, B:211:0x01ce, B:306:0x03a7, B:212:0x01d3, B:214:0x01d9, B:216:0x01df, B:218:0x01e3, B:220:0x01f7, B:222:0x01fb, B:224:0x0216, B:231:0x0229, B:232:0x0243, B:234:0x024d, B:236:0x026c, B:238:0x0270, B:240:0x0278, B:242:0x027c, B:246:0x0289, B:249:0x0295, B:251:0x029b, B:248:0x028f, B:230:0x0223, B:255:0x02a7, B:245:0x0284, B:261:0x02c2, B:264:0x02cf, B:266:0x02e5, B:268:0x02ef, B:270:0x02f3, B:275:0x02ff, B:276:0x0319, B:278:0x0325, B:280:0x0333, B:282:0x0337, B:284:0x033f, B:286:0x0343, B:290:0x034f, B:295:0x035f, B:297:0x0367, B:299:0x036b, B:305:0x03a3, B:292:0x0355, B:294:0x0359, B:304:0x039e, B:289:0x034b, B:312:0x03be, B:314:0x03c8, B:316:0x03cc, B:318:0x03d0, B:320:0x03d4, B:322:0x041b, B:324:0x041f, B:326:0x0427, B:328:0x0431, B:329:0x0437, B:330:0x043e), top: B:349:0x0024, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0367 A[Catch: Exception -> 0x045e, all -> 0x0460, TryCatch #1 {Exception -> 0x045e, blocks: (B:185:0x0034, B:191:0x00ad, B:200:0x0162, B:209:0x01c2, B:211:0x01ce, B:306:0x03a7, B:212:0x01d3, B:214:0x01d9, B:216:0x01df, B:218:0x01e3, B:220:0x01f7, B:222:0x01fb, B:224:0x0216, B:231:0x0229, B:232:0x0243, B:234:0x024d, B:236:0x026c, B:238:0x0270, B:240:0x0278, B:242:0x027c, B:246:0x0289, B:249:0x0295, B:251:0x029b, B:248:0x028f, B:230:0x0223, B:255:0x02a7, B:245:0x0284, B:261:0x02c2, B:264:0x02cf, B:266:0x02e5, B:268:0x02ef, B:270:0x02f3, B:275:0x02ff, B:276:0x0319, B:278:0x0325, B:280:0x0333, B:282:0x0337, B:284:0x033f, B:286:0x0343, B:290:0x034f, B:295:0x035f, B:297:0x0367, B:299:0x036b, B:305:0x03a3, B:292:0x0355, B:294:0x0359, B:304:0x039e, B:289:0x034b, B:312:0x03be, B:314:0x03c8, B:316:0x03cc, B:318:0x03d0, B:320:0x03d4, B:322:0x041b, B:324:0x041f, B:326:0x0427, B:328:0x0431, B:329:0x0437, B:330:0x043e), top: B:349:0x0024, outer: #0 }] */
    @Override // p000X.InterfaceC89864Ha
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB Ab9(C41681s6 c41681s6, MigColorScheme migColorScheme, String str) {
        C1GB c479929i;
        long j;
        AbstractC120575mF abstractC120575mF;
        QuickPromotionDefinition quickPromotionDefinition;
        InterstitialTriggerContext interstitialTriggerContext;
        QuickPromotionDefinition quickPromotionDefinition2;
        InterstitialTrigger interstitialTrigger;
        C46796MQh c46796MQh;
        QuickPromotionDefinition quickPromotionDefinition3;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0K;
        String strA00 = C18M.A00(1359);
        c1ye.A05("messaging.inbox.promotionbanner.PromotionBannerInterfaceSpec", strA00);
        try {
            try {
                try {
                    if (str.equals(AbstractC22351AkC.A00(54)) && A07()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.communitymessagingdisabling.communitymessagingdisablingbanner.CommunityMessagingDisablingBannerImplementation", strA00);
                        CommunityMessagingDisablingBannerImplementation communityMessagingDisablingBannerImplementation = this.A04;
                        C24750yX.A0G(migColorScheme, 1);
                        int iA03 = ((D9f) C272118f.A01(69450)).A03(COA.A0Y, migColorScheme);
                        FbUserSession fbUserSession = communityMessagingDisablingBannerImplementation.A04;
                        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                        c49312FhA05.A2R(iA03);
                        c49312FhA05.A2Q();
                        c49312FhA05.A0t(AbstractC22353AkE.A02());
                        c49312FhA05.A0a(32.0f);
                        c49312FhA05.A0p(32.0f);
                        c479929i = new C25134Br1(fbUserSession, c49312FhA05.A2N(), null, null, communityMessagingDisablingBannerImplementation.A0A, migColorScheme, null, null, c41681s6.A0P(2132020442), c41681s6.A0P(2132020440), null, c41681s6.A0P(2132020441), false, true);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals(AbstractC22351AkC.A00(53)) && A04()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.adminactions.promotetomoderatorinvitationbanner.PromoteToModeratorInvitationBannerImplementation", strA00);
                        PromoteToModeratorInvitationBannerImplementation promoteToModeratorInvitationBannerImplementation = this.A01;
                        C24750yX.A0G(migColorScheme, 1);
                        promoteToModeratorInvitationBannerImplementation.A09 = migColorScheme;
                        int iA04 = ((C45761zk) C272118f.A01(16710)).A04(EnumC34131dQ.A6o);
                        C9JV c9jvA05 = C9PX.A05(c41681s6);
                        FbUserSession fbUserSession2 = promoteToModeratorInvitationBannerImplementation.A05;
                        C9PX c9px = c9jvA05.A00;
                        c9px.A05 = fbUserSession2;
                        c9jvA05.A02.set(1);
                        C41731sB c41731sB = ((AbstractC88894Cm) c9jvA05).A02;
                        c9px.A01 = c41731sB.A01(2.0f);
                        c9jvA05.A02.set(0);
                        c9jvA05.A00.A04 = c41731sB.A0A(iA04);
                        c9jvA05.A02.set(2);
                        c9jvA05.A00.A02 = migColorScheme.AWt();
                        c9jvA05.A0z(2.0f);
                        C9PX c9pxA2N = c9jvA05.A2N();
                        C24750yX.A0C(c9pxA2N);
                        Context context = c41681s6.A0C;
                        c479929i = new C25134Br1(fbUserSession2, c9pxA2N, null, null, promoteToModeratorInvitationBannerImplementation.A0A, migColorScheme, null, null, context.getResources().getString(2132026959), context.getResources().getString(2132026957), context.getResources().getString(2132026956), context.getResources().getString(2132026958), false, true);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("cm_channel_list_muted_member_banner") && A03()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.adminactions.mutedmemberbanner.MutedMemberBannerImplementation", strA00);
                        MutedMemberBannerImplementation mutedMemberBannerImplementation = this.A00;
                        C24750yX.A0G(migColorScheme, 1);
                        FbUserSession fbUserSession3 = mutedMemberBannerImplementation.A04;
                        Context context2 = c41681s6.A0C;
                        c479929i = new C25134Br1(fbUserSession3, null, null, null, mutedMemberBannerImplementation.A08, migColorScheme, null, null, context2.getResources().getString(2132028980), context2.getResources().getString(2132028979), null, context2.getResources().getString(2132028984), false, true);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (str.equals("cm_channel_list_server_banner") && A06()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.channellist.channellistserverqpbanner.ChannelListServerPromotionBannerImplementation", strA00);
                            ChannelListServerPromotionBannerImplementation channelListServerPromotionBannerImplementation = this.A03;
                            C24750yX.A0G(migColorScheme, 1);
                            AbstractC120575mF abstractC120575mF2 = channelListServerPromotionBannerImplementation.A08;
                            if (abstractC120575mF2 == null) {
                                C24750yX.A0O("quickPromotionController");
                            } else {
                                QuickPromotionDefinition quickPromotionDefinition4 = channelListServerPromotionBannerImplementation.A09;
                                String str2 = "currentQPDefinition";
                                if (quickPromotionDefinition4 == null) {
                                    C24750yX.A0O(str2);
                                } else {
                                    InterstitialTrigger interstitialTrigger2 = channelListServerPromotionBannerImplementation.A03;
                                    if (interstitialTrigger2 != null) {
                                        InterstitialTriggerContext interstitialTriggerContext2 = interstitialTrigger2.A01;
                                        if (interstitialTriggerContext2 == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        String strAuD = abstractC120575mF2.AuD();
                                        QuickPromotionDefinition.Creative creativeA05 = quickPromotionDefinition4.A05();
                                        HTL htlA0X = AbstractC44812L6r.A0X();
                                        Context context3 = c41681s6.A0C;
                                        FbUserSession fbUserSession4 = channelListServerPromotionBannerImplementation.A01;
                                        QuickPromotionDefinition quickPromotionDefinition5 = channelListServerPromotionBannerImplementation.A09;
                                        if (quickPromotionDefinition5 != null) {
                                            InterstitialTrigger interstitialTrigger3 = channelListServerPromotionBannerImplementation.A03;
                                            if (interstitialTrigger3 != null) {
                                                NM5 nm5A1H = htlA0X.A1H(context3, fbUserSession4, interstitialTrigger3, creativeA05, quickPromotionDefinition5, strAuD);
                                                C44031wc c44031wc = channelListServerPromotionBannerImplementation.A07;
                                                ParcelableSecondaryData parcelableSecondaryData = channelListServerPromotionBannerImplementation.A0B;
                                                C24750yX.A0G(c44031wc, 1);
                                                String strA01 = AbstractC34254GEx.A01(parcelableSecondaryData);
                                                ThreadKey threadKey = c44031wc.A01;
                                                String strA0g = threadKey != null ? C18O.A0g(threadKey) : null;
                                                if (strA01 == null || strA0g == null) {
                                                    c46796MQh = null;
                                                } else {
                                                    HashMap mapA0w = AnonymousClass001.A0w();
                                                    mapA0w.put("group_id", strA01);
                                                    mapA0w.put("community_id", strA0g);
                                                    c46796MQh = new C46796MQh();
                                                    c46796MQh.A00 = mapA0w;
                                                    c46796MQh.A01 = mapA0w;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                }
                                                ViewOnClickListenerC48818NbV viewOnClickListenerC48818NbVA00 = ViewOnClickListenerC48818NbV.A00(channelListServerPromotionBannerImplementation, 72);
                                                QuickPromotionDefinition quickPromotionDefinition6 = channelListServerPromotionBannerImplementation.A09;
                                                if (quickPromotionDefinition6 != null) {
                                                    c479929i = new Ls1(fbUserSession4, C29X.A02, c46796MQh, AbstractC47224MeX.A00(viewOnClickListenerC48818NbVA00, interstitialTriggerContext2, quickPromotionDefinition6, nm5A1H), null, null, migColorScheme, true, false);
                                                    QuickPromotionDefinition quickPromotionDefinition7 = channelListServerPromotionBannerImplementation.A09;
                                                    if (quickPromotionDefinition7 != null) {
                                                        if (channelListServerPromotionBannerImplementation.A03 != null) {
                                                            if (C24750yX.areEqual(quickPromotionDefinition7, channelListServerPromotionBannerImplementation.A0A)) {
                                                                InterstitialTrigger interstitialTrigger4 = channelListServerPromotionBannerImplementation.A03;
                                                                if (interstitialTrigger4 != null) {
                                                                    InterstitialTriggerContext interstitialTriggerContext3 = interstitialTrigger4.A01;
                                                                    InterstitialTriggerContext interstitialTriggerContext4 = channelListServerPromotionBannerImplementation.A04;
                                                                    if (interstitialTriggerContext4 == null) {
                                                                        str2 = "lastTriggerContext";
                                                                    } else {
                                                                        if (!C24750yX.areEqual(interstitialTriggerContext3, interstitialTriggerContext4)) {
                                                                        }
                                                                        channelListServerPromotionBannerImplementation.A04 = interstitialTriggerContext2;
                                                                        quickPromotionDefinition3 = channelListServerPromotionBannerImplementation.A09;
                                                                        if (quickPromotionDefinition3 != null) {
                                                                            channelListServerPromotionBannerImplementation.A0A = quickPromotionDefinition3;
                                                                            j = c1ye.A00;
                                                                            if (Systrace.A0F(j)) {
                                                                                C0CT.A00(j, 820237276);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            C24750yX.A0F(nm5A1H);
                                                            AbstractC47222MeV.A00(c46796MQh, nm5A1H);
                                                            channelListServerPromotionBannerImplementation.A04 = interstitialTriggerContext2;
                                                            quickPromotionDefinition3 = channelListServerPromotionBannerImplementation.A09;
                                                            if (quickPromotionDefinition3 != null) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        C24750yX.A0O(str2);
                                    }
                                    C24750yX.A0O("interstitialTrigger");
                                }
                            }
                            throw C0RU.createAndThrow();
                        }
                        if (str.equals("cm_channel_list_on_demand_banner") && A05()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.channellist.channellistondemandpromotionbanner.ChannelListOnDemandPromotionBannerImplementation", strA00);
                            ChannelListOnDemandPromotionBannerImplementation channelListOnDemandPromotionBannerImplementation = this.A02;
                            C24750yX.A0G(migColorScheme, 1);
                            QuickPromotionDefinition quickPromotionDefinition8 = ChannelListOnDemandPromotionBannerImplementation.A07;
                            if (quickPromotionDefinition8 != null) {
                                QuickPromotionDefinition.Creative creativeA052 = quickPromotionDefinition8.A05();
                                HTL htlA0X2 = AbstractC44812L6r.A0X();
                                C44031wc c44031wc2 = channelListOnDemandPromotionBannerImplementation.A03;
                                ParcelableSecondaryData parcelableSecondaryData2 = channelListOnDemandPromotionBannerImplementation.A04;
                                C24750yX.A0G(c44031wc2, 1);
                                String strA012 = AbstractC34254GEx.A01(parcelableSecondaryData2);
                                C46796MQh c46796MQh2 = null;
                                if (strA012 == null || Long.parseLong(strA012) <= 0) {
                                    strA012 = null;
                                }
                                ThreadKey threadKey2 = c44031wc2.A01;
                                String strA0g2 = threadKey2 != null ? C18O.A0g(threadKey2) : null;
                                if (strA012 != null && strA0g2 != null) {
                                    HashMap mapA0w2 = AnonymousClass001.A0w();
                                    mapA0w2.put("group_id", strA012);
                                    mapA0w2.put("community_id", strA0g2);
                                    c46796MQh2 = new C46796MQh();
                                    c46796MQh2.A00 = mapA0w2;
                                    c46796MQh2.A01 = mapA0w2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                }
                                Context context4 = c41681s6.A0C;
                                FbUserSession fbUserSession5 = channelListOnDemandPromotionBannerImplementation.A01;
                                QuickPromotionDefinition quickPromotionDefinition9 = ChannelListOnDemandPromotionBannerImplementation.A07;
                                InterstitialTrigger interstitialTrigger5 = ChannelListOnDemandPromotionBannerImplementation.A05;
                                String str3 = "interstitialTrigger";
                                if (interstitialTrigger5 != null) {
                                    NM5 nm5A1H2 = htlA0X2.A1H(context4, fbUserSession5, interstitialTrigger5, creativeA052, quickPromotionDefinition9, "9821");
                                    QuickPromotionDefinition quickPromotionDefinition10 = ChannelListOnDemandPromotionBannerImplementation.A07;
                                    if (quickPromotionDefinition10 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    if (ChannelListOnDemandPromotionBannerImplementation.A05 != null) {
                                        if (quickPromotionDefinition10.equals(ChannelListOnDemandPromotionBannerImplementation.A08)) {
                                            InterstitialTrigger interstitialTrigger6 = ChannelListOnDemandPromotionBannerImplementation.A05;
                                            if (interstitialTrigger6 != null) {
                                                InterstitialTriggerContext interstitialTriggerContext5 = interstitialTrigger6.A01;
                                                InterstitialTriggerContext interstitialTriggerContext6 = ChannelListOnDemandPromotionBannerImplementation.A06;
                                                if (interstitialTriggerContext6 == null) {
                                                    str3 = "lastTriggerContext";
                                                } else {
                                                    if (!C24750yX.areEqual(interstitialTriggerContext5, interstitialTriggerContext6)) {
                                                    }
                                                    QuickPromotionDefinition quickPromotionDefinition11 = ChannelListOnDemandPromotionBannerImplementation.A07;
                                                    ChannelListOnDemandPromotionBannerImplementation.A08 = quickPromotionDefinition11;
                                                    interstitialTrigger = ChannelListOnDemandPromotionBannerImplementation.A05;
                                                    if (interstitialTrigger != null) {
                                                    }
                                                }
                                            }
                                        } else {
                                            if (ChannelListOnDemandPromotionBannerImplementation.A07 != null) {
                                                C24750yX.A0F(nm5A1H2);
                                                AbstractC47222MeV.A00(c46796MQh2, nm5A1H2);
                                            }
                                            QuickPromotionDefinition quickPromotionDefinition112 = ChannelListOnDemandPromotionBannerImplementation.A07;
                                            ChannelListOnDemandPromotionBannerImplementation.A08 = quickPromotionDefinition112;
                                            interstitialTrigger = ChannelListOnDemandPromotionBannerImplementation.A05;
                                            if (interstitialTrigger != null) {
                                                InterstitialTriggerContext interstitialTriggerContext7 = interstitialTrigger.A01;
                                                if (interstitialTriggerContext7 == null) {
                                                    throw AnonymousClass001.A0O();
                                                }
                                                ChannelListOnDemandPromotionBannerImplementation.A06 = interstitialTriggerContext7;
                                                c479929i = new Ls1(fbUserSession5, C29X.A02, null, AbstractC47224MeX.A00(ViewOnClickListenerC48818NbV.A00(channelListOnDemandPromotionBannerImplementation, 71), null, quickPromotionDefinition112, nm5A1H2), null, null, migColorScheme, true, false);
                                            }
                                        }
                                    }
                                }
                                C24750yX.A0O(str3);
                                throw C0RU.createAndThrow();
                            }
                            c479929i = null;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else {
                            if (!str.equals("MARKETPLACE_THREAD_LIST_PROMOTIONAL_BANNER") || !A08()) {
                                return null;
                            }
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.marketplace.marketplacefolder.threadlistqp.MarketplaceThreadlistPromotionalBannerImplementation", strA00);
                            MarketplaceThreadlistPromotionalBannerImplementation marketplaceThreadlistPromotionalBannerImplementation = this.A05;
                            C24750yX.A0G(migColorScheme, 1);
                            InterstitialTrigger interstitialTrigger7 = marketplaceThreadlistPromotionalBannerImplementation.A03;
                            if (interstitialTrigger7 == null || (abstractC120575mF = marketplaceThreadlistPromotionalBannerImplementation.A07) == null || (quickPromotionDefinition = marketplaceThreadlistPromotionalBannerImplementation.A08) == null || (interstitialTriggerContext = interstitialTrigger7.A01) == null) {
                                c479929i = new C479929i();
                            } else {
                                String strAuD2 = abstractC120575mF.AuD();
                                QuickPromotionDefinition.Creative creativeA053 = quickPromotionDefinition.A05();
                                HTL htlA0X3 = AbstractC44812L6r.A0X();
                                Context context5 = c41681s6.A0C;
                                FbUserSession fbUserSession6 = marketplaceThreadlistPromotionalBannerImplementation.A01;
                                NM5 nm5A1H3 = htlA0X3.A1H(context5, fbUserSession6, marketplaceThreadlistPromotionalBannerImplementation.A03, creativeA053, marketplaceThreadlistPromotionalBannerImplementation.A08, strAuD2);
                                c479929i = new Ls1(fbUserSession6, C29X.A02, null, AbstractC47224MeX.A00(ViewOnClickListenerC48818NbV.A00(marketplaceThreadlistPromotionalBannerImplementation, 81), interstitialTriggerContext, marketplaceThreadlistPromotionalBannerImplementation.A08, nm5A1H3), null, null, migColorScheme, true, false);
                                InterstitialTrigger interstitialTrigger8 = marketplaceThreadlistPromotionalBannerImplementation.A03;
                                if (interstitialTrigger8 != null && (quickPromotionDefinition2 = marketplaceThreadlistPromotionalBannerImplementation.A08) != null && (!quickPromotionDefinition2.equals(marketplaceThreadlistPromotionalBannerImplementation.A09) || !C24750yX.areEqual(interstitialTrigger8.A01, marketplaceThreadlistPromotionalBannerImplementation.A04))) {
                                    C24750yX.A0F(nm5A1H3);
                                    AbstractC47222MeV.A00(null, nm5A1H3);
                                }
                                marketplaceThreadlistPromotionalBannerImplementation.A04 = interstitialTriggerContext;
                                marketplaceThreadlistPromotionalBannerImplementation.A09 = marketplaceThreadlistPromotionalBannerImplementation.A08;
                            }
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                    }
                    return c479929i;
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

    @Override // p000X.InterfaceC89864Ha
    public boolean BVa(String str) {
        boolean z;
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0K;
        c1ye.A05("messaging.inbox.promotionbanner.PromotionBannerInterfaceSpec", "isBannerSticky");
        try {
            if (str.equals(AbstractC22351AkC.A00(54)) && A07()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.communitymessagingdisabling.communitymessagingdisablingbanner.CommunityMessagingDisablingBannerImplementation", "isBannerSticky");
                z = true;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else if (str.equals(AbstractC22351AkC.A00(53)) && A04()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.adminactions.promotetomoderatorinvitationbanner.PromoteToModeratorInvitationBannerImplementation", "isBannerSticky");
                z = true;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else if (str.equals("cm_channel_list_muted_member_banner") && A03()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.adminactions.mutedmemberbanner.MutedMemberBannerImplementation", "isBannerSticky");
                z = true;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else if (str.equals("cm_channel_list_server_banner") && A06()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.channellist.channellistserverqpbanner.ChannelListServerPromotionBannerImplementation", "isBannerSticky");
                z = true;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else if (str.equals("cm_channel_list_on_demand_banner") && A05()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.channellist.channellistondemandpromotionbanner.ChannelListOnDemandPromotionBannerImplementation", "isBannerSticky");
                z = true;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else {
                if (!str.equals("MARKETPLACE_THREAD_LIST_PROMOTIONAL_BANNER") || !A08()) {
                    c1ye.A00();
                    return false;
                }
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.marketplace.marketplacefolder.threadlistqp.MarketplaceThreadlistPromotionalBannerImplementation", "isBannerSticky");
                z = true;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            }
            return z;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC89864Ha
    public void BzF(C35581gE c35581gE) {
        C18N.A19();
        C1YE c1ye = this.A0K;
        c1ye.A05("messaging.inbox.promotionbanner.PromotionBannerInterfaceSpec", "onDataChanged");
        c1ye.A00();
    }

    @Override // p000X.InterfaceC89864Ha
    public void DDt() {
        String str;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0K;
        c1ye.A05("messaging.inbox.promotionbanner.PromotionBannerInterfaceSpec", "subscribe");
        try {
            try {
                if (A07()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.communitymessagingdisabling.communitymessagingdisablingbanner.CommunityMessagingDisablingBannerImplementation", "subscribe");
                    try {
                        CommunityMessagingDisablingBannerImplementation communityMessagingDisablingBannerImplementation = this.A04;
                        ThreadKey threadKey = communityMessagingDisablingBannerImplementation.A09.A01;
                        if (threadKey != null) {
                            LiveData liveDataA01 = ((C30392ELa) AbstractC29061Hl.A06(communityMessagingDisablingBannerImplementation.A04, 100309)).A01(threadKey);
                            communityMessagingDisablingBannerImplementation.A02 = liveDataA01;
                            if (liveDataA01 != null) {
                                liveDataA01.observeForever(communityMessagingDisablingBannerImplementation.A03);
                            }
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A04()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.adminactions.promotetomoderatorinvitationbanner.PromoteToModeratorInvitationBannerImplementation", "subscribe");
                    PromoteToModeratorInvitationBannerImplementation promoteToModeratorInvitationBannerImplementation = this.A01;
                    ThreadKey threadKey2 = promoteToModeratorInvitationBannerImplementation.A08.A01;
                    if (threadKey2 != null) {
                        LiveData liveDataA012 = ((C30392ELa) C273418w.A0D(((C177708Wo) C273418w.A0D(promoteToModeratorInvitationBannerImplementation.A06)).A03)).A01(threadKey2);
                        promoteToModeratorInvitationBannerImplementation.A02 = liveDataA012;
                        if (liveDataA012 != null) {
                            liveDataA012.observeForever(promoteToModeratorInvitationBannerImplementation.A04);
                        }
                    }
                    C18P.A18(c1ye);
                }
                if (A03()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.adminactions.mutedmemberbanner.MutedMemberBannerImplementation", "subscribe");
                    MutedMemberBannerImplementation mutedMemberBannerImplementation = this.A00;
                    ThreadKey threadKey3 = mutedMemberBannerImplementation.A07.A01;
                    if (threadKey3 != null) {
                        LiveData liveDataA013 = ((C30392ELa) C273418w.A0D(((C177708Wo) C273418w.A0D(mutedMemberBannerImplementation.A05)).A03)).A01(threadKey3);
                        mutedMemberBannerImplementation.A00 = liveDataA013;
                        if (liveDataA013 != null) {
                            liveDataA013.observeForever(mutedMemberBannerImplementation.A03);
                        }
                    }
                    C18P.A18(c1ye);
                }
                if (A06()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.channellist.channellistserverqpbanner.ChannelListServerPromotionBannerImplementation", "subscribe");
                    ChannelListServerPromotionBannerImplementation channelListServerPromotionBannerImplementation = this.A03;
                    ChannelListServerPromotionBannerImplementation.A00(AbstractC464322m.A00, channelListServerPromotionBannerImplementation);
                    AbstractC90674Kz abstractC90674Kz = channelListServerPromotionBannerImplementation.A02;
                    C24750yX.A0G(abstractC90674Kz, 1);
                    ((AnonymousClass230) abstractC90674Kz.A00(68138)).A00 = new C49613NrS(channelListServerPromotionBannerImplementation);
                    C18P.A18(c1ye);
                }
                if (A05()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.channellist.channellistondemandpromotionbanner.ChannelListOnDemandPromotionBannerImplementation", "subscribe");
                    ChannelListOnDemandPromotionBannerImplementation channelListOnDemandPromotionBannerImplementation = this.A02;
                    OnDemandControllerManager onDemandControllerManager = (OnDemandControllerManager) AbstractC29061Hl.A06(channelListOnDemandPromotionBannerImplementation.A01, 131950);
                    ParcelableSecondaryData parcelableSecondaryData = channelListOnDemandPromotionBannerImplementation.A04;
                    String strA01 = AbstractC34254GEx.A01(parcelableSecondaryData);
                    if (strA01 == null || Long.parseLong(strA01) <= 0) {
                        strA01 = null;
                    }
                    C44031wc c44031wc = channelListOnDemandPromotionBannerImplementation.A03;
                    ThreadKey threadKey4 = c44031wc.A01;
                    NyP nyP = new NyP(threadKey4 != null ? C18O.A0g(threadKey4) : null, strA01, null);
                    Context context = channelListOnDemandPromotionBannerImplementation.A00;
                    InterstitialTrigger interstitialTrigger = AbstractC464322m.A00;
                    C24750yX.A0I(context, interstitialTrigger);
                    HashMap mapA0w = AnonymousClass001.A0w();
                    ThreadKey threadKey5 = c44031wc.A01;
                    if (threadKey5 != null) {
                        String strA0g = C18O.A0g(threadKey5);
                        mapA0w.put("community_id", strA0g);
                        mapA0w.put("client_context_id", strA0g);
                        String strA012 = AbstractC34254GEx.A01(parcelableSecondaryData);
                        if (strA012 != null && Long.parseLong(strA012) > 0) {
                            mapA0w.put("fb_group_id", strA012);
                        }
                    }
                    User userA0Y = C18P.A0Y();
                    if (userA0Y != null && (str = userA0Y.A17) != null) {
                        mapA0w.put("user_id", str);
                    }
                    InterstitialTrigger interstitialTrigger2 = new InterstitialTrigger(interstitialTrigger, new InterstitialTriggerContext(mapA0w));
                    ChannelListOnDemandPromotionBannerImplementation.A05 = interstitialTrigger2;
                    OnDemandControllerManager.A00(interstitialTrigger2, nyP, onDemandControllerManager, new NyS(channelListOnDemandPromotionBannerImplementation, strA01), EnumC46596MHe.A06);
                }
                if (A08()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.marketplace.marketplacefolder.threadlistqp.MarketplaceThreadlistPromotionalBannerImplementation", "subscribe");
                    MarketplaceThreadlistPromotionalBannerImplementation marketplaceThreadlistPromotionalBannerImplementation = this.A05;
                    InterstitialTrigger interstitialTrigger3 = AbstractC464322m.A01;
                    C273418w c273418wA0W = AbstractC93734aB.A0W();
                    C273418w c273418wA00 = C273518x.A00(131098);
                    marketplaceThreadlistPromotionalBannerImplementation.A03 = new InterstitialTrigger(interstitialTrigger3, new InterstitialTriggerContext(AnonymousClass001.A0w()));
                    ((Executor) C272118f.A01(16436)).execute(new RunnableC50149OEj(interstitialTrigger3, c273418wA00, c273418wA0W, marketplaceThreadlistPromotionalBannerImplementation));
                    C18P.A18(c1ye);
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC89864Ha
    public void DHE() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0K;
        c1ye.A05("messaging.inbox.promotionbanner.PromotionBannerInterfaceSpec", "unsubscribe");
        try {
            if (A07()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.communitymessagingdisabling.communitymessagingdisablingbanner.CommunityMessagingDisablingBannerImplementation", "unsubscribe");
                try {
                    try {
                        CommunityMessagingDisablingBannerImplementation communityMessagingDisablingBannerImplementation = this.A04;
                        LiveData liveData = communityMessagingDisablingBannerImplementation.A02;
                        if (liveData != null) {
                            liveData.removeObserver(communityMessagingDisablingBannerImplementation.A03);
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            }
            if (A04()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.adminactions.promotetomoderatorinvitationbanner.PromoteToModeratorInvitationBannerImplementation", "unsubscribe");
                PromoteToModeratorInvitationBannerImplementation promoteToModeratorInvitationBannerImplementation = this.A01;
                LiveData liveData2 = promoteToModeratorInvitationBannerImplementation.A02;
                if (liveData2 != null) {
                    liveData2.removeObserver(promoteToModeratorInvitationBannerImplementation.A04);
                }
                C18P.A18(c1ye);
            }
            if (A03()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.adminactions.mutedmemberbanner.MutedMemberBannerImplementation", "unsubscribe");
                MutedMemberBannerImplementation mutedMemberBannerImplementation = this.A00;
                LiveData liveData3 = mutedMemberBannerImplementation.A00;
                if (liveData3 != null) {
                    liveData3.removeObserver(mutedMemberBannerImplementation.A03);
                }
            }
            if (A06()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.channellist.channellistserverqpbanner.ChannelListServerPromotionBannerImplementation", "unsubscribe");
                AbstractC90674Kz abstractC90674Kz = this.A03.A02;
                C24750yX.A0G(abstractC90674Kz, 1);
                ((AnonymousClass230) abstractC90674Kz.A00(68138)).A00 = null;
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }
}
