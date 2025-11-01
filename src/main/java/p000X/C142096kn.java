package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.communitymessaging.plugins.channellist.clickhandler.joined.JoinedChannelClickImplementation;
import com.facebook.messaging.communitymessaging.plugins.channellist.clickhandler.unjoined.UnjoinedChannelClickImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycontainers.inboxcommunityrowclickhandler.InboxCommunityRowClickHandlerImplementation;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.subthreadlist.itemclickhandler.SubThreadListItemClickImplementation;
import com.facebook.messaging.integrity.threadwarnings.plugins.core.inboxthreadwarning.ReportedThreadWarningInboxClickHandler;
import com.facebook.messaging.marketplace.plugins.folder.clickhandler.MarketplaceClickHandlerImpl;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.newfriendbump.plugins.logging.onclickthread.NewFriendBumpOnClickThreadImplementation;
import com.facebook.messaging.publicchats.plugins.threadlist.clickhandler.DisabledChannelClickHandlerImplementation;
import com.facebook.messaging.publicchats.plugins.threadlist.clickhandler.unjoined.UnjoinedPublicChannelClickHandlerImplementation;
import com.facebook.messaging.publicchats.plugins.threadlist.voiceswitchconsentdialog.VoiceSwitchConsentDialogImplementation;
import com.facebook.messaging.threadlist.plugins.core.clickhandler.DefaultThreadListClickHandler;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.inboxgroupblock.BlockGroupInboxClickHandler;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.groupinvite.plugins.clickhandler.groupinviteclickhandler.GroupInviteClickHandler;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.thread.MsysThreadTypeMetadata;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6kn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C142096kn {
    public JoinedChannelClickImplementation A00;
    public UnjoinedChannelClickImplementation A01;
    public InboxCommunityRowClickHandlerImplementation A02;
    public SubThreadListItemClickImplementation A03;
    public ReportedThreadWarningInboxClickHandler A04;
    public MarketplaceClickHandlerImpl A05;
    public NewFriendBumpOnClickThreadImplementation A06;
    public DisabledChannelClickHandlerImplementation A07;
    public UnjoinedPublicChannelClickHandlerImplementation A08;
    public VoiceSwitchConsentDialogImplementation A09;
    public DefaultThreadListClickHandler A0A;
    public BlockGroupInboxClickHandler A0B;
    public GroupInviteClickHandler A0C;
    public Object A0D;
    public Object A0E;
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
    public final Context A0R;
    public final C0X0 A0S;
    public final FbUserSession A0T;
    public final InterfaceC875145m A0V;
    public final InterfaceC88804Cb A0W;
    public final C29B A0Y;
    public final C77783jP A0Z;
    public final AbstractC10740Re A0a;
    public final LifecycleOwner A0b;
    public final CallerContext A0c;
    public final String A0d;
    public final C4H2 A0U = C1Y9.A02;
    public final C1YE A0X = C1YE.A01;

    public C142096kn(Context context, AbstractC10740Re abstractC10740Re, C0X0 c0x0, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, CallerContext callerContext, InterfaceC875145m interfaceC875145m, InterfaceC88804Cb interfaceC88804Cb, C29B c29b, C77783jP c77783jP, String str) {
        this.A0R = context;
        this.A0Y = c29b;
        this.A0S = c0x0;
        this.A0b = lifecycleOwner;
        this.A0V = interfaceC875145m;
        this.A0T = fbUserSession;
        this.A0Z = c77783jP;
        this.A0c = callerContext;
        this.A0d = str;
        this.A0a = abstractC10740Re;
        this.A0W = interfaceC88804Cb;
    }

    public static JoinedChannelClickImplementation A00(Context context, AbstractC10740Re abstractC10740Re, C0X0 c0x0, FbUserSession fbUserSession, CallerContext callerContext, InterfaceC88804Cb interfaceC88804Cb, C29B c29b, C77783jP c77783jP, String str) {
        C18Q.A0J(1, context, c77783jP, callerContext, str);
        AbstractC93754aD.A1M(c0x0, fbUserSession);
        C24750yX.A0G(interfaceC88804Cb, 8);
        JoinedChannelClickImplementation joinedChannelClickImplementation = new JoinedChannelClickImplementation();
        joinedChannelClickImplementation.A00 = context;
        joinedChannelClickImplementation.A0A = c77783jP;
        joinedChannelClickImplementation.A04 = callerContext;
        joinedChannelClickImplementation.A0B = str;
        joinedChannelClickImplementation.A02 = c0x0;
        joinedChannelClickImplementation.A03 = fbUserSession;
        joinedChannelClickImplementation.A09 = c29b;
        joinedChannelClickImplementation.A08 = interfaceC88804Cb;
        joinedChannelClickImplementation.A01 = abstractC10740Re;
        joinedChannelClickImplementation.A07 = C273318u.A00(32961);
        joinedChannelClickImplementation.A05 = C273318u.A00(82927);
        joinedChannelClickImplementation.A06 = C273318u.A00(67133);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return joinedChannelClickImplementation;
    }

    public static UnjoinedChannelClickImplementation A01(Context context, C0X0 c0x0, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, InterfaceC88804Cb interfaceC88804Cb, C29B c29b) {
        C18Q.A0J(1, context, fbUserSession, interfaceC88804Cb, interfaceC875145m);
        C18O.A1P(c0x0, 6, lifecycleOwner);
        UnjoinedChannelClickImplementation unjoinedChannelClickImplementation = new UnjoinedChannelClickImplementation();
        unjoinedChannelClickImplementation.A00 = context;
        unjoinedChannelClickImplementation.A03 = fbUserSession;
        unjoinedChannelClickImplementation.A07 = interfaceC88804Cb;
        unjoinedChannelClickImplementation.A04 = interfaceC875145m;
        unjoinedChannelClickImplementation.A08 = c29b;
        unjoinedChannelClickImplementation.A01 = c0x0;
        unjoinedChannelClickImplementation.A02 = lifecycleOwner;
        unjoinedChannelClickImplementation.A06 = C273318u.A00(82927);
        unjoinedChannelClickImplementation.A05 = C273318u.A01(context, 82747);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return unjoinedChannelClickImplementation;
    }

    public static InboxCommunityRowClickHandlerImplementation A02(Context context, AbstractC10740Re abstractC10740Re, C0X0 c0x0, FbUserSession fbUserSession, CallerContext callerContext, InterfaceC88804Cb interfaceC88804Cb, C29B c29b, String str) {
        AbstractC93764aE.A0k(1, context, interfaceC88804Cb, callerContext);
        AbstractC93764aE.A14(str, c0x0, fbUserSession);
        InboxCommunityRowClickHandlerImplementation inboxCommunityRowClickHandlerImplementation = new InboxCommunityRowClickHandlerImplementation();
        inboxCommunityRowClickHandlerImplementation.A00 = context;
        inboxCommunityRowClickHandlerImplementation.A09 = c29b;
        inboxCommunityRowClickHandlerImplementation.A08 = interfaceC88804Cb;
        inboxCommunityRowClickHandlerImplementation.A04 = callerContext;
        inboxCommunityRowClickHandlerImplementation.A0B = str;
        inboxCommunityRowClickHandlerImplementation.A02 = c0x0;
        inboxCommunityRowClickHandlerImplementation.A03 = fbUserSession;
        inboxCommunityRowClickHandlerImplementation.A01 = abstractC10740Re;
        inboxCommunityRowClickHandlerImplementation.A0A = ((C4M7) C271918d.A00(32961).get()).A02(context, abstractC10740Re, c0x0, fbUserSession, callerContext, str);
        inboxCommunityRowClickHandlerImplementation.A06 = C273318u.A00(82927);
        inboxCommunityRowClickHandlerImplementation.A05 = C273518x.A00(99993);
        inboxCommunityRowClickHandlerImplementation.A07 = C273518x.A00(83024);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return inboxCommunityRowClickHandlerImplementation;
    }

    public static SubThreadListItemClickImplementation A03(Context context, AbstractC10740Re abstractC10740Re, C0X0 c0x0, FbUserSession fbUserSession, CallerContext callerContext, InterfaceC88804Cb interfaceC88804Cb, C29B c29b, String str) {
        C18Q.A0J(1, context, callerContext, str, c0x0);
        C18O.A1P(fbUserSession, 5, interfaceC88804Cb);
        SubThreadListItemClickImplementation subThreadListItemClickImplementation = new SubThreadListItemClickImplementation();
        subThreadListItemClickImplementation.A00 = context;
        subThreadListItemClickImplementation.A04 = callerContext;
        subThreadListItemClickImplementation.A09 = str;
        subThreadListItemClickImplementation.A02 = c0x0;
        subThreadListItemClickImplementation.A03 = fbUserSession;
        subThreadListItemClickImplementation.A08 = c29b;
        subThreadListItemClickImplementation.A07 = interfaceC88804Cb;
        subThreadListItemClickImplementation.A01 = abstractC10740Re;
        subThreadListItemClickImplementation.A05 = C273318u.A00(82927);
        subThreadListItemClickImplementation.A06 = C273318u.A00(32961);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return subThreadListItemClickImplementation;
    }

    public static UnjoinedPublicChannelClickHandlerImplementation A04(Context context, AbstractC10740Re abstractC10740Re, C0X0 c0x0, FbUserSession fbUserSession, CallerContext callerContext, InterfaceC88804Cb interfaceC88804Cb, C29B c29b, C77783jP c77783jP, String str) {
        C18Q.A0W(context, c77783jP, callerContext);
        C24750yX.A0G(str, 4);
        C18O.A1P(c0x0, 5, interfaceC88804Cb);
        C24750yX.A0G(fbUserSession, 8);
        UnjoinedPublicChannelClickHandlerImplementation unjoinedPublicChannelClickHandlerImplementation = new UnjoinedPublicChannelClickHandlerImplementation();
        unjoinedPublicChannelClickHandlerImplementation.A00 = context;
        unjoinedPublicChannelClickHandlerImplementation.A09 = c29b;
        unjoinedPublicChannelClickHandlerImplementation.A08 = interfaceC88804Cb;
        unjoinedPublicChannelClickHandlerImplementation.A02 = fbUserSession;
        unjoinedPublicChannelClickHandlerImplementation.A01 = abstractC10740Re;
        unjoinedPublicChannelClickHandlerImplementation.A07 = C273318u.A00(32961);
        unjoinedPublicChannelClickHandlerImplementation.A0A = AnonymousClass016.A00(C0RG.A00, new L9D(callerContext, unjoinedPublicChannelClickHandlerImplementation, c0x0, str, 4));
        unjoinedPublicChannelClickHandlerImplementation.A05 = C273518x.A00(32951);
        unjoinedPublicChannelClickHandlerImplementation.A03 = C273518x.A00(68126);
        unjoinedPublicChannelClickHandlerImplementation.A06 = AbstractC29061Hl.A02(fbUserSession, 69567);
        unjoinedPublicChannelClickHandlerImplementation.A04 = C273518x.A00(68618);
        c77783jP.A00((C77763jN) C18N.A0q(unjoinedPublicChannelClickHandlerImplementation.A0A));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return unjoinedPublicChannelClickHandlerImplementation;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036 A[Catch: Exception -> 0x0066, all -> 0x006c, TryCatch #0 {Exception -> 0x0066, blocks: (B:5:0x0015, B:7:0x001d, B:15:0x0039, B:17:0x0047, B:19:0x004b, B:20:0x0063, B:14:0x0036, B:8:0x0022, B:10:0x002a, B:11:0x002f), top: B:34:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A05(C142096kn c142096kn) {
        boolean zBooleanValue;
        Object obj;
        if (c142096kn.A0L == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c142096kn.A0X;
            c1ye.A02("messaging.communitymessaging.channellist.clickhandler.joined.JoinedChannelClickImplementation");
            try {
                try {
                    Boolean boolBZU = c142096kn.A0U.BZU("com.facebook.messaging.communitymessaging.plugins.channellist.CommunitymessagingChannellistKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C2ZO.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C2ZO.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        C29B c29b = c142096kn.A0Y;
                        C24750yX.A0G(c29b, 0);
                        ThreadSummary threadSummary = c29b.A01;
                        if (threadSummary.A0c == EnumC28011By.A0E && threadSummary.A2W) {
                            Context context = c142096kn.A0R;
                            C77783jP c77783jP = c142096kn.A0Z;
                            c142096kn.A00 = A00(context, c142096kn.A0a, c142096kn.A0S, c142096kn.A0T, c142096kn.A0c, c142096kn.A0W, c29b, c77783jP, c142096kn.A0d);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c142096kn.A0L = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c142096kn.A0L = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c142096kn.A0L != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036 A[Catch: Exception -> 0x0062, all -> 0x0068, TryCatch #1 {Exception -> 0x0062, blocks: (B:5:0x0015, B:7:0x001d, B:15:0x0039, B:17:0x0047, B:19:0x004b, B:20:0x005f, B:14:0x0036, B:8:0x0022, B:10:0x002a, B:11:0x002f), top: B:34:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A06(C142096kn c142096kn) {
        boolean zBooleanValue;
        Object obj;
        if (c142096kn.A0M == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c142096kn.A0X;
            c1ye.A02("messaging.communitymessaging.channellist.clickhandler.unjoined.UnjoinedChannelClickImplementation");
            try {
                try {
                    Boolean boolBZU = c142096kn.A0U.BZU("com.facebook.messaging.communitymessaging.plugins.channellist.CommunitymessagingChannellistKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C2ZO.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C2ZO.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        C29B c29b = c142096kn.A0Y;
                        C24750yX.A0G(c29b, 0);
                        ThreadSummary threadSummary = c29b.A01;
                        if (threadSummary.A0c != EnumC28011By.A0E || threadSummary.A2W) {
                            obj = C1Y5.A03;
                        } else {
                            c142096kn.A01 = A01(c142096kn.A0R, c142096kn.A0S, c142096kn.A0b, c142096kn.A0T, c142096kn.A0V, c142096kn.A0W, c29b);
                            obj = C1Y5.A02;
                        }
                        c142096kn.A0M = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c142096kn.A0M = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c142096kn.A0M != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[Catch: Exception -> 0x0085, all -> 0x008b, TryCatch #1 {Exception -> 0x0085, blocks: (B:5:0x0015, B:7:0x001d, B:15:0x0037, B:17:0x004d, B:18:0x0053, B:25:0x0064, B:27:0x006c, B:28:0x0082, B:24:0x0061, B:8:0x0022, B:10:0x0028, B:12:0x002c, B:13:0x0031), top: B:42:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A07(C142096kn c142096kn) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c142096kn.A0N == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c142096kn.A0X;
            c1ye.A02("messaging.communitymessaging.communitycontainers.inboxcommunityrowclickhandler.InboxCommunityRowClickHandlerImplementation");
            try {
                try {
                    Boolean boolBZU = c142096kn.A0U.BZU("com.facebook.messaging.communitymessaging.plugins.communitycontainers.CommunitymessagingCommunitycontainersKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC142106ko.A00 != i || (bool = AbstractC142106ko.A01) == null) ? AbstractC142106ko.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C29B c29b = c142096kn.A0Y;
                        C24750yX.A0G(c29b, 0);
                        ThreadSummary threadSummary = c29b.A01;
                        MsysThreadTypeMetadata msysThreadTypeMetadata = (MsysThreadTypeMetadata) threadSummary.B06().A00(MsysThreadTypeMetadata.A01);
                        Integer numValueOf = msysThreadTypeMetadata != null ? Integer.valueOf(msysThreadTypeMetadata.A00) : null;
                        if (threadSummary.A0i.A1K() && numValueOf != null && numValueOf.intValue() == 17) {
                            c142096kn.A02 = A02(c142096kn.A0R, c142096kn.A0a, c142096kn.A0S, c142096kn.A0T, c142096kn.A0c, c142096kn.A0W, c29b, c142096kn.A0d);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c142096kn.A0N = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c142096kn.A0N = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c142096kn.A0N != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0054 A[Catch: Exception -> 0x0087, all -> 0x008d, TryCatch #2 {Exception -> 0x0087, blocks: (B:5:0x0015, B:7:0x001d, B:23:0x0057, B:25:0x0067, B:26:0x007d, B:22:0x0054, B:8:0x0022, B:10:0x0028, B:12:0x002c, B:13:0x0031, B:19:0x004b, B:16:0x0037, B:18:0x0048, B:30:0x0083, B:31:0x0086), top: B:48:0x0015, outer: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A08(C142096kn c142096kn) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c142096kn.A0O == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c142096kn.A0X;
            c1ye.A02("messaging.communitymessaging.threadedreplies.subthreadlist.itemclickhandler.SubThreadListItemClickImplementation");
            try {
                try {
                    Boolean boolBZU = c142096kn.A0U.BZU("com.facebook.messaging.communitymessaging.threadedreplies.plugins.subthreadlist.CommunitymessagingThreadedrepliesSubthreadlistKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC142116kp.A00;
                        if (i2 != i || (bool = AbstractC142116kp.A01) == null) {
                            if (AbstractC142116kp.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.communitymessaging.threadedreplies.subthreadlist.CommunitymessagingThreadedrepliesSubthreadlistKillSwitch");
                                try {
                                    try {
                                        AbstractC142116kp.A01 = true;
                                        AbstractC142116kp.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC142116kp.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        C29B c29b = c142096kn.A0Y;
                        C24750yX.A0G(c29b, 0);
                        if (c29b.A01.A0i.A1I()) {
                            c142096kn.A03 = A03(c142096kn.A0R, c142096kn.A0a, c142096kn.A0S, c142096kn.A0T, c142096kn.A0c, c142096kn.A0W, c29b, c142096kn.A0d);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c142096kn.A0O = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e2) {
                    c142096kn.A0O = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c142096kn.A0O != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038 A[Catch: Exception -> 0x0064, all -> 0x006a, TryCatch #1 {Exception -> 0x0064, blocks: (B:5:0x0015, B:7:0x001d, B:17:0x003b, B:19:0x0049, B:20:0x0061, B:16:0x0038, B:8:0x0022, B:10:0x0028, B:12:0x002c, B:13:0x0031), top: B:34:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A09(C142096kn c142096kn) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c142096kn.A0P == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c142096kn.A0X;
            c1ye.A02("messaging.publicchats.threadlist.clickhandler.unjoined.UnjoinedPublicChannelClickHandlerImplementation");
            try {
                try {
                    Boolean boolBZU = c142096kn.A0U.BZU("com.facebook.messaging.publicchats.plugins.threadlist.PublicchatsThreadlistKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C2VE.A00 != i || (bool = C2VE.A01) == null) ? C2VE.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C29B c29b = c142096kn.A0Y;
                        C24750yX.A0G(c29b, 0);
                        if (C2TH.A09(c29b.A01)) {
                            Context context = c142096kn.A0R;
                            C77783jP c77783jP = c142096kn.A0Z;
                            c142096kn.A08 = A04(context, c142096kn.A0a, c142096kn.A0S, c142096kn.A0T, c142096kn.A0c, c142096kn.A0W, c29b, c77783jP, c142096kn.A0d);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c142096kn.A0P = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c142096kn.A0P = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c142096kn.A0P != C1Y5.A03;
    }

    public static boolean A0A(C142096kn c142096kn) {
        boolean zBooleanValue;
        Object obj;
        if (c142096kn.A0Q == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c142096kn.A0X;
            c1ye.A02("messaging.threadlist.core.clickhandler.DefaultThreadListClickHandler");
            try {
                try {
                    Boolean boolBZU = c142096kn.A0U.BZU("com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC37031io.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC37031io.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        Context context = c142096kn.A0R;
                        C77783jP c77783jP = c142096kn.A0Z;
                        CallerContext callerContext = c142096kn.A0c;
                        String str = c142096kn.A0d;
                        C0X0 c0x0 = c142096kn.A0S;
                        C29B c29b = c142096kn.A0Y;
                        c142096kn.A0A = new DefaultThreadListClickHandler(context, c142096kn.A0a, c0x0, c142096kn.A0T, callerContext, c142096kn.A0W, c29b, c77783jP, str);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c142096kn.A0Q = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c142096kn.A0Q = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c142096kn.A0Q != C1Y5.A03;
    }
}
