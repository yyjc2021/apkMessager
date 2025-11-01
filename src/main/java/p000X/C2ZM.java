package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.channellist.threaditemcta.CommunityChannelThreadItemCTA;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadlist.plugins.messengerui.aisummary.AiSummaryThreadItemCTAImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.2ZM, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2ZM {
    public final AnonymousClass496 A00;

    public C2ZM(final Context context, final C0X0 c0x0, final FbUserSession fbUserSession, final InterfaceC88804Cb interfaceC88804Cb, final C29B c29b, String str) {
        AnonymousClass496 anonymousClass496;
        if (str.equals("All")) {
            anonymousClass496 = new AnonymousClass496(context, c0x0, fbUserSession, interfaceC88804Cb, c29b) { // from class: X.2ZN
                public CommunityChannelThreadItemCTA A00;
                public Object A01;
                public final Context A02;
                public final C0X0 A03;
                public final FbUserSession A04;
                public final InterfaceC88804Cb A06;
                public final C29B A08;
                public final C4H2 A05 = C1Y9.A02;
                public final C1YE A07 = C1YE.A01;

                {
                    this.A02 = context;
                    this.A04 = fbUserSession;
                    this.A08 = c29b;
                    this.A03 = c0x0;
                    this.A06 = interfaceC88804Cb;
                }

                public static CommunityChannelThreadItemCTA A00(Context context2, C0X0 c0x02, FbUserSession fbUserSession2, InterfaceC88804Cb interfaceC88804Cb2, C29B c29b2) {
                    C24750yX.A0J(c0x02, interfaceC88804Cb2);
                    C18P.A1K(context2, fbUserSession2);
                    CommunityChannelThreadItemCTA communityChannelThreadItemCTA = new CommunityChannelThreadItemCTA();
                    communityChannelThreadItemCTA.A08 = c29b2;
                    communityChannelThreadItemCTA.A01 = c0x02;
                    communityChannelThreadItemCTA.A07 = interfaceC88804Cb2;
                    communityChannelThreadItemCTA.A00 = context2;
                    communityChannelThreadItemCTA.A02 = fbUserSession2;
                    communityChannelThreadItemCTA.A06 = (GCU) AbstractC272018e.A05(99870);
                    communityChannelThreadItemCTA.A05 = C273318u.A00(83048);
                    communityChannelThreadItemCTA.A03 = C273318u.A01(context2, 82747);
                    communityChannelThreadItemCTA.A04 = C273318u.A00(82927);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return communityChannelThreadItemCTA;
                }

                /* JADX WARN: Removed duplicated region for block: B:19:0x0066 A[Catch: Exception -> 0x006b, all -> 0x0071, TryCatch #3 {Exception -> 0x006b, blocks: (B:6:0x001e, B:8:0x0026, B:14:0x003e, B:16:0x0051, B:18:0x0057, B:20:0x0068, B:19:0x0066, B:9:0x002b, B:11:0x0033, B:12:0x0038), top: B:51:0x001e, outer: #0 }] */
                /* JADX WARN: Removed duplicated region for block: B:33:0x0093 A[Catch: all -> 0x0142, TRY_LEAVE, TryCatch #1 {all -> 0x0142, blocks: (B:3:0x000f, B:5:0x0014, B:28:0x007f, B:30:0x0087, B:25:0x0072, B:44:0x013a, B:45:0x013d, B:31:0x008d, B:33:0x0093, B:35:0x0125, B:41:0x012f, B:6:0x001e, B:8:0x0026, B:14:0x003e, B:16:0x0051, B:18:0x0057, B:20:0x0068, B:19:0x0066, B:9:0x002b, B:11:0x0033, B:12:0x0038, B:22:0x006c, B:23:0x0070, B:34:0x009b, B:39:0x012d), top: B:52:0x000f, inners: #0, #4 }] */
                /* JADX WARN: Removed duplicated region for block: B:46:0x013e A[DONT_GENERATE] */
                @Override // p000X.AnonymousClass496
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public C1GB BIv(C41681s6 c41681s6, MigColorScheme migColorScheme) {
                    long j;
                    int i;
                    boolean zBooleanValue;
                    Object obj;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = this.A07;
                    c1ye.A05("messaging.threadlist.calltoaction.ThreadListCallToActionInterfaceSpec", "getThreadItemCallToActionComponent");
                    try {
                        if (this.A01 == null) {
                            atomicInteger.getAndIncrement();
                            c1ye.A02("messaging.communitymessaging.channellist.threaditemcta.CommunityChannelThreadItemCTA");
                            try {
                                try {
                                    Boolean boolBZU = this.A05.BZU("com.facebook.messaging.communitymessaging.plugins.channellist.CommunitymessagingChannellistKillSwitch");
                                    if (boolBZU != null) {
                                        zBooleanValue = boolBZU.booleanValue();
                                    } else {
                                        int i2 = C1Y5.A00;
                                        Boolean boolA00 = C2ZO.A00(i2);
                                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C2ZO.A01(c1ye, atomicInteger, i2);
                                    }
                                    if (zBooleanValue) {
                                        FbUserSession fbUserSession2 = this.A04;
                                        C29B c29b2 = this.A08;
                                        C24750yX.A0G(c29b2, 1);
                                        ThreadSummary threadSummary = c29b2.A01;
                                        C24750yX.A0G(threadSummary, 0);
                                        if (!C2P5.A0B(threadSummary) || AbstractC52392Tx.A02(threadSummary)) {
                                            obj = C1Y5.A03;
                                        } else {
                                            this.A00 = A00(this.A02, this.A03, fbUserSession2, this.A06, c29b2);
                                            obj = C1Y5.A02;
                                        }
                                        this.A01 = obj;
                                        long j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, -1763805368);
                                        }
                                        if (this.A01 != C1Y5.A03) {
                                            return null;
                                        }
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.channellist.threaditemcta.CommunityChannelThreadItemCTA", "getThreadItemCallToActionComponent");
                                        try {
                                            try {
                                                CommunityChannelThreadItemCTA communityChannelThreadItemCTA = this.A00;
                                                C24750yX.A0G(migColorScheme, 0);
                                                ImmutableList.Builder builder = ImmutableList.builder();
                                                C79063lu c79063luA05 = C79053lt.A05(c41681s6);
                                                FbUserSession fbUserSession3 = communityChannelThreadItemCTA.A02;
                                                c79063luA05.A2R(fbUserSession3);
                                                c79063luA05.A2S(EnumC34141dR.A0t);
                                                c79063luA05.A2Q();
                                                c79063luA05.A2Y(migColorScheme);
                                                c79063luA05.A1a(new C49332Fj(new C29964E3f(communityChannelThreadItemCTA, 14)));
                                                Context context2 = communityChannelThreadItemCTA.A00;
                                                c79063luA05.A2L(context2.getString(2132017745));
                                                builder.add((Object) c79063luA05.A2O());
                                                C79063lu c79063luA052 = C79053lt.A05(c41681s6);
                                                c79063luA052.A2R(fbUserSession3);
                                                c79063luA052.A2S(EnumC34141dR.A14);
                                                c79063luA052.A2Q();
                                                c79063luA052.A2Y(migColorScheme);
                                                c79063luA052.A1a(new C49332Fj(new C29964E3f(communityChannelThreadItemCTA, 15)));
                                                c79063luA052.A2L(context2.getString(2132021473));
                                                builder.add((Object) c79063luA052.A2O());
                                                C2GK c2gkA05 = C2GI.A05(c41681s6);
                                                c2gkA05.A0L();
                                                c2gkA05.A2Q(builder.build());
                                                c2gkA05.A2O(16.0f);
                                                c2gkA05.A0D();
                                                C2GI c2gi = c2gkA05.A01;
                                                C18P.A18(c1ye);
                                                return c2gi;
                                            } catch (Throwable th) {
                                                th = th;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i = 820237276;
                                            }
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                } catch (Exception e2) {
                                    this.A01 = C1Y5.A03;
                                    throw e2;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                            }
                        } else if (this.A01 != C1Y5.A03) {
                        }
                        C0CT.A00(j, i);
                        throw th;
                    } finally {
                        c1ye.A00();
                    }
                }
            };
        } else {
            if (!str.equals("Inbox")) {
                throw C18P.A0h(str);
            }
            anonymousClass496 = new AnonymousClass496(context, c0x0, fbUserSession, interfaceC88804Cb, c29b) { // from class: X.3u0
                public AiSummaryThreadItemCTAImplementation A00;
                public Object A01;
                public final FbUserSession A02;
                public final C4H2 A03 = C1Y9.A02;
                public final C1YE A04 = C1YE.A01;
                public final C29B A05;
                public final Context A06;
                public final C0X0 A07;
                public final InterfaceC88804Cb A08;

                {
                    this.A06 = context;
                    this.A02 = fbUserSession;
                    this.A05 = c29b;
                    this.A07 = c0x0;
                    this.A08 = interfaceC88804Cb;
                }

                /* JADX WARN: Removed duplicated region for block: B:30:0x0078 A[Catch: all -> 0x00d1, TRY_LEAVE, TryCatch #0 {all -> 0x00d1, blocks: (B:3:0x000f, B:5:0x0013, B:25:0x0064, B:27:0x006c, B:22:0x0058, B:50:0x00c9, B:51:0x00cc, B:28:0x0072, B:30:0x0078, B:39:0x00a9, B:41:0x00b1, B:47:0x00be, B:6:0x001d, B:8:0x0025, B:16:0x0041, B:17:0x004e, B:15:0x003e, B:9:0x002a, B:11:0x0032, B:12:0x0037, B:19:0x0052, B:20:0x0056, B:31:0x0080, B:33:0x0097, B:35:0x009b, B:37:0x00a3, B:45:0x00bc), top: B:57:0x000f, inners: #2, #3 }] */
                /* JADX WARN: Removed duplicated region for block: B:52:0x00cd A[DONT_GENERATE] */
                @Override // p000X.AnonymousClass496
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public C1GB BIv(C41681s6 c41681s6, MigColorScheme migColorScheme) {
                    long j;
                    int i;
                    ThreadKey threadKey;
                    boolean zBooleanValue;
                    Object obj;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = this.A04;
                    c1ye.A05("messaging.threadlist.calltoaction.ThreadListCallToActionInterfaceSpec", "getThreadItemCallToActionComponent");
                    try {
                        if (this.A01 == null) {
                            atomicInteger.getAndIncrement();
                            c1ye.A02("messaging.threadlist.messengerui.aisummary.AiSummaryThreadItemCTAImplementation");
                            try {
                                try {
                                    Boolean boolBZU = this.A03.BZU("com.facebook.messaging.threadlist.plugins.messengerui.ThreadlistMessengeruiKillSwitch");
                                    if (boolBZU != null) {
                                        zBooleanValue = boolBZU.booleanValue();
                                    } else {
                                        int i2 = C1Y5.A00;
                                        Boolean boolA00 = C2QX.A00(i2);
                                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C2QX.A01(c1ye, atomicInteger, i2);
                                    }
                                    if (zBooleanValue) {
                                        this.A00 = new AiSummaryThreadItemCTAImplementation(this.A02, this.A05);
                                        obj = C1Y5.A02;
                                    } else {
                                        obj = C1Y5.A03;
                                    }
                                    this.A01 = obj;
                                    long j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, -1763805368);
                                    }
                                    if (this.A01 != C1Y5.A03) {
                                        return null;
                                    }
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.threadlist.messengerui.aisummary.AiSummaryThreadItemCTAImplementation", "getThreadItemCallToActionComponent");
                                    try {
                                        try {
                                            AiSummaryThreadItemCTAImplementation aiSummaryThreadItemCTAImplementation = this.A00;
                                            C24750yX.A0G(migColorScheme, 0);
                                            C2AT c2at = (C2AT) AbstractC29061Hl.A06(aiSummaryThreadItemCTAImplementation.A00, 68239);
                                            ThreadSummary threadSummary = aiSummaryThreadItemCTAImplementation.A01.A01;
                                            IQE iqeA0B = (threadSummary == null || (threadKey = threadSummary.A0i) == null || !c2at.A04.contains(threadKey)) ? null : c2at.A0B(c41681s6, threadSummary, migColorScheme);
                                            long j3 = c1ye.A00;
                                            if (Systrace.A0F(j3)) {
                                                C0CT.A00(j3, 820237276);
                                            }
                                            return iqeA0B;
                                        } catch (Throwable th) {
                                            th = th;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i = 820237276;
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } catch (Exception e2) {
                                    this.A01 = C1Y5.A03;
                                    throw e2;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                            }
                        } else if (this.A01 != C1Y5.A03) {
                        }
                        C0CT.A00(j, i);
                        throw th;
                    } finally {
                        c1ye.A00();
                    }
                }
            };
        }
        this.A00 = anonymousClass496;
    }
}
