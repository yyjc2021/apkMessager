package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.channellist.threadtimestamp.CommunityChatThreadListTimestampImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitieschatsdrawerfoldersection.threadtimestamp.CommunityFolderThreadTimestamp;
import com.facebook.messaging.draftsnippet.plugins.threadtimestamp.DraftThreadListTimestamp;
import com.facebook.messaging.followup.plugins.timestamp.followuptimestamp.FollowupTimeStampImplementation;
import com.facebook.messaging.model.messages.MessageDraft;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadlist.plugins.messengerui.threadtimestamp.MessengerThreadListTimestamp;
import com.facebook.messaging.threadview.plugins.sendstatus.inboxthreadtimestamp.InboxThreadTimestampImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.invitestatus.CommunityInviteStatusMetadata;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.2V9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2V9 {
    public final InterfaceC90854Lx A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public C2V9(final Context context, final FbUserSession fbUserSession, String str) {
        InterfaceC90854Lx interfaceC90854Lx;
        switch (str.hashCode()) {
            case -1499877767:
                if (str.equals("MarketplaceFolder")) {
                    interfaceC90854Lx = new InterfaceC90854Lx(fbUserSession, context) { // from class: X.3nN
                        public MessengerThreadListTimestamp A00;
                        public Object A01;
                        public final Context A02;
                        public final FbUserSession A03;
                        public final C4H2 A04 = C1Y9.A02;
                        public final C1YE A05 = C1YE.A01;

                        {
                            this.A02 = context;
                            this.A03 = fbUserSession;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:30:0x0079  */
                        /* JADX WARN: Removed duplicated region for block: B:32:0x007c A[Catch: all -> 0x00bc, TRY_LEAVE, TryCatch #3 {all -> 0x00bc, blocks: (B:3:0x000f, B:5:0x0014, B:25:0x0065, B:27:0x006d, B:22:0x0059, B:47:0x00b4, B:48:0x00b7, B:28:0x0073, B:32:0x007c, B:35:0x0090, B:37:0x0098, B:40:0x00a2, B:44:0x00a9, B:33:0x0084, B:42:0x00a7, B:6:0x001e, B:8:0x0026, B:16:0x0042, B:17:0x004f, B:15:0x003f, B:9:0x002b, B:11:0x0033, B:12:0x0038, B:19:0x0053, B:20:0x0057), top: B:57:0x000f, inners: #0, #1 }] */
                        @Override // p000X.InterfaceC90854Lx
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public CharSequence BJq(C0Kf c0Kf, ThreadSummary threadSummary) {
                            long j;
                            int i;
                            boolean zBooleanValue;
                            Object obj;
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A05;
                            c1ye.A05("messaging.threadlist.threadtimestamp.ThreadTimestampInterfaceSpec", "getTimestampString");
                            try {
                                if (this.A01 != null) {
                                    if (this.A01 != C1Y5.A03) {
                                    }
                                    return null;
                                }
                                atomicInteger.getAndIncrement();
                                c1ye.A02("messaging.threadlist.messengerui.threadtimestamp.MessengerThreadListTimestamp");
                                try {
                                    try {
                                        Boolean boolBZU = this.A04.BZU("com.facebook.messaging.threadlist.plugins.messengerui.ThreadlistMessengeruiKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i2 = C1Y5.A00;
                                            Boolean boolA00 = C2QX.A00(i2);
                                            zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C2QX.A01(c1ye, atomicInteger, i2);
                                        }
                                        if (zBooleanValue) {
                                            this.A00 = new MessengerThreadListTimestamp(this.A03, this.A02);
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
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.threadlist.messengerui.threadtimestamp.MessengerThreadListTimestamp", "getTimestampString");
                                            try {
                                                try {
                                                    String strA00 = this.A00.A00(threadSummary);
                                                    if (c0Kf.test(strA00)) {
                                                        long j3 = c1ye.A00;
                                                        if (Systrace.A0F(j3)) {
                                                            C0CT.A00(j3, 820237276);
                                                        }
                                                        return strA00;
                                                    }
                                                    C18P.A18(c1ye);
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i = 820237276;
                                            }
                                        }
                                        return null;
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
                                C0CT.A00(j, i);
                                throw th;
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC90854Lx
                        public C78553kt BJr(C0Kf c0Kf, ThreadSummary threadSummary) {
                            C1Y5.A04.getAndIncrement();
                            C1YE c1ye = this.A05;
                            c1ye.A05("messaging.threadlist.threadtimestamp.ThreadTimestampInterfaceSpec", "getTimestampTextConfig");
                            c1ye.A00();
                            return null;
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -1396269673:
                if (str.equals("CommunityFolder")) {
                    interfaceC90854Lx = new InterfaceC90854Lx(fbUserSession, context) { // from class: X.3PR
                        public CommunityFolderThreadTimestamp A00;
                        public Object A01;
                        public final Context A02;
                        public final C4H2 A03 = C1Y9.A02;
                        public final C1YE A04 = C1YE.A01;
                        public final FbUserSession A05;

                        {
                            this.A02 = context;
                            this.A05 = fbUserSession;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:31:0x0078  */
                        /* JADX WARN: Removed duplicated region for block: B:33:0x007b A[Catch: all -> 0x00eb, TRY_LEAVE, TryCatch #4 {all -> 0x00eb, blocks: (B:3:0x000e, B:5:0x0013, B:17:0x004e, B:28:0x006f, B:25:0x0063, B:56:0x00e3, B:57:0x00e6, B:29:0x0072, B:33:0x007b, B:46:0x00ca, B:49:0x00d1, B:53:0x00d8, B:6:0x0020, B:8:0x0028, B:16:0x0042, B:19:0x0055, B:20:0x0059, B:18:0x0052, B:9:0x002d, B:11:0x0033, B:13:0x0037, B:14:0x003c, B:22:0x005d, B:23:0x0061, B:34:0x0083, B:36:0x0098, B:37:0x009e, B:39:0x00a6, B:41:0x00b7, B:42:0x00c1, B:51:0x00d6), top: B:67:0x000e, inners: #0, #2 }] */
                        @Override // p000X.InterfaceC90854Lx
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public CharSequence BJq(C0Kf c0Kf, ThreadSummary threadSummary) {
                            long j;
                            int i;
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A04;
                            c1ye.A05("messaging.threadlist.threadtimestamp.ThreadTimestampInterfaceSpec", "getTimestampString");
                            try {
                                if (this.A01 != null) {
                                    if (this.A01 != C1Y5.A03) {
                                    }
                                    return null;
                                }
                                atomicIntegerA15.getAndIncrement();
                                String strA00 = ECE.A00(2);
                                c1ye.A02("messaging.communitymessaging.communitieschatsdrawerfoldersection.threadtimestamp.CommunityFolderThreadTimestamp");
                                try {
                                    try {
                                        Boolean boolBZU = this.A03.BZU(strA00);
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i2 = C1Y5.A00;
                                            zA00 = (AbstractC69393Fo.A00 != i2 || (bool = AbstractC69393Fo.A01) == null) ? AbstractC69393Fo.A00(c1ye, atomicIntegerA15, i2) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            Context context2 = this.A02;
                                            C24750yX.A0G(context2, 1);
                                            CommunityFolderThreadTimestamp communityFolderThreadTimestamp = new CommunityFolderThreadTimestamp();
                                            communityFolderThreadTimestamp.A00 = context2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A00 = communityFolderThreadTimestamp;
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A01 = obj;
                                        C18P.A17(c1ye);
                                        if (this.A01 != C1Y5.A03) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.communitieschatsdrawerfoldersection.threadtimestamp.CommunityFolderThreadTimestamp", "getTimestampString");
                                            try {
                                                try {
                                                    CommunityFolderThreadTimestamp communityFolderThreadTimestamp2 = this.A00;
                                                    C24750yX.A0G(threadSummary, 0);
                                                    CommunityInviteStatusMetadata communityInviteStatusMetadata = (CommunityInviteStatusMetadata) threadSummary.B06().A00(CommunityInviteStatusMetadata.A02);
                                                    String strA03 = null;
                                                    if (AbstractC181028fT.A00(communityInviteStatusMetadata != null ? Integer.valueOf(communityInviteStatusMetadata.A00) : null) == EnumC182918jA.A04) {
                                                        C273418w c273418wA00 = C27791Ba.A00(communityFolderThreadTimestamp2.A00, 68519);
                                                        long j2 = threadSummary.A0N;
                                                        if (j2 > 0) {
                                                            strA03 = ((C2VJ) C273418w.A0D(c273418wA00)).A03(j2);
                                                        }
                                                    }
                                                    if (c0Kf.test(strA03)) {
                                                        C18P.A18(c1ye);
                                                        return strA03;
                                                    }
                                                    C18P.A18(c1ye);
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i = 820237276;
                                            }
                                        }
                                        return null;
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
                                C0CT.A00(j, i);
                                throw th;
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC90854Lx
                        public C78553kt BJr(C0Kf c0Kf, ThreadSummary threadSummary) {
                            C18N.A19();
                            return C18P.A0Z(this.A04);
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -1284039920:
                if (str.equals("ArchivedFolder")) {
                    interfaceC90854Lx = new InterfaceC90854Lx(fbUserSession, context) { // from class: X.3PQ
                        public MessengerThreadListTimestamp A00;
                        public Object A01;
                        public final Context A02;
                        public final FbUserSession A03;
                        public final C4H2 A04 = C1Y9.A02;
                        public final C1YE A05 = C1YE.A01;

                        {
                            this.A02 = context;
                            this.A03 = fbUserSession;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
                        /* JADX WARN: Removed duplicated region for block: B:23:0x0055 A[Catch: all -> 0x008a, TRY_LEAVE, TryCatch #2 {all -> 0x008a, blocks: (B:3:0x000e, B:5:0x0013, B:18:0x0049, B:15:0x003d, B:36:0x0082, B:37:0x0085, B:19:0x004c, B:23:0x0055, B:26:0x0069, B:29:0x0070, B:33:0x0077, B:24:0x005d, B:31:0x0075, B:6:0x001b, B:8:0x0023, B:9:0x0030, B:10:0x0033, B:12:0x0037, B:13:0x003b), top: B:46:0x000e, inners: #0, #4 }] */
                        @Override // p000X.InterfaceC90854Lx
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public CharSequence BJq(C0Kf c0Kf, ThreadSummary threadSummary) {
                            long j;
                            int i;
                            Object obj;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A05;
                            c1ye.A05("messaging.threadlist.threadtimestamp.ThreadTimestampInterfaceSpec", "getTimestampString");
                            try {
                                if (this.A01 != null) {
                                    if (this.A01 != C1Y5.A03) {
                                    }
                                    return null;
                                }
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A02("messaging.threadlist.messengerui.threadtimestamp.MessengerThreadListTimestamp");
                                try {
                                    try {
                                        if (C18Q.A0g(this.A04, c1ye, atomicIntegerA15)) {
                                            this.A00 = new MessengerThreadListTimestamp(this.A03, this.A02);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A01 = obj;
                                        C18P.A17(c1ye);
                                        if (this.A01 != C1Y5.A03) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.threadlist.messengerui.threadtimestamp.MessengerThreadListTimestamp", "getTimestampString");
                                            try {
                                                try {
                                                    String strA00 = this.A00.A00(threadSummary);
                                                    if (c0Kf.test(strA00)) {
                                                        C18P.A18(c1ye);
                                                        return strA00;
                                                    }
                                                    C18P.A18(c1ye);
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i = 820237276;
                                            }
                                        }
                                        return null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                    }
                                } catch (Exception e2) {
                                    this.A01 = C1Y5.A03;
                                    throw e2;
                                }
                                C0CT.A00(j, i);
                                throw th;
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC90854Lx
                        public C78553kt BJr(C0Kf c0Kf, ThreadSummary threadSummary) {
                            C18N.A19();
                            return C18P.A0Z(this.A05);
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -590969653:
                if (str.equals("MessageRequests")) {
                    interfaceC90854Lx = new InterfaceC90854Lx(fbUserSession, context) { // from class: X.2yO
                        public MessengerThreadListTimestamp A00;
                        public Object A01;
                        public final Context A02;
                        public final FbUserSession A03;
                        public final C4H2 A04 = C1Y9.A02;
                        public final C1YE A05 = C1YE.A01;

                        {
                            this.A02 = context;
                            this.A03 = fbUserSession;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
                        /* JADX WARN: Removed duplicated region for block: B:23:0x0055 A[Catch: all -> 0x008a, TRY_LEAVE, TryCatch #2 {all -> 0x008a, blocks: (B:3:0x000e, B:5:0x0013, B:18:0x0049, B:15:0x003d, B:36:0x0082, B:37:0x0085, B:19:0x004c, B:23:0x0055, B:26:0x0069, B:29:0x0070, B:33:0x0077, B:24:0x005d, B:31:0x0075, B:6:0x001b, B:8:0x0023, B:9:0x0030, B:10:0x0033, B:12:0x0037, B:13:0x003b), top: B:46:0x000e, inners: #0, #4 }] */
                        @Override // p000X.InterfaceC90854Lx
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public CharSequence BJq(C0Kf c0Kf, ThreadSummary threadSummary) {
                            long j;
                            int i;
                            Object obj;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A05;
                            c1ye.A05("messaging.threadlist.threadtimestamp.ThreadTimestampInterfaceSpec", "getTimestampString");
                            try {
                                if (this.A01 != null) {
                                    if (this.A01 != C1Y5.A03) {
                                    }
                                    return null;
                                }
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A02("messaging.threadlist.messengerui.threadtimestamp.MessengerThreadListTimestamp");
                                try {
                                    try {
                                        if (C18Q.A0g(this.A04, c1ye, atomicIntegerA15)) {
                                            this.A00 = new MessengerThreadListTimestamp(this.A03, this.A02);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A01 = obj;
                                        C18P.A17(c1ye);
                                        if (this.A01 != C1Y5.A03) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.threadlist.messengerui.threadtimestamp.MessengerThreadListTimestamp", "getTimestampString");
                                            try {
                                                try {
                                                    String strA00 = this.A00.A00(threadSummary);
                                                    if (c0Kf.test(strA00)) {
                                                        C18P.A18(c1ye);
                                                        return strA00;
                                                    }
                                                    C18P.A18(c1ye);
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i = 820237276;
                                            }
                                        }
                                        return null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                    }
                                } catch (Exception e2) {
                                    this.A01 = C1Y5.A03;
                                    throw e2;
                                }
                                C0CT.A00(j, i);
                                throw th;
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC90854Lx
                        public C78553kt BJr(C0Kf c0Kf, ThreadSummary threadSummary) {
                            C18N.A19();
                            return C18P.A0Z(this.A05);
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -555589379:
                if (str.equals("SupportFolder")) {
                    interfaceC90854Lx = new InterfaceC90854Lx(fbUserSession, context) { // from class: X.3PU
                        public MessengerThreadListTimestamp A00;
                        public Object A01;
                        public final Context A02;
                        public final FbUserSession A03;
                        public final C4H2 A04 = C1Y9.A02;
                        public final C1YE A05 = C1YE.A01;

                        {
                            this.A02 = context;
                            this.A03 = fbUserSession;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
                        /* JADX WARN: Removed duplicated region for block: B:23:0x0055 A[Catch: all -> 0x008a, TRY_LEAVE, TryCatch #2 {all -> 0x008a, blocks: (B:3:0x000e, B:5:0x0013, B:18:0x0049, B:15:0x003d, B:36:0x0082, B:37:0x0085, B:19:0x004c, B:23:0x0055, B:26:0x0069, B:29:0x0070, B:33:0x0077, B:24:0x005d, B:31:0x0075, B:6:0x001b, B:8:0x0023, B:9:0x0030, B:10:0x0033, B:12:0x0037, B:13:0x003b), top: B:46:0x000e, inners: #0, #4 }] */
                        @Override // p000X.InterfaceC90854Lx
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public CharSequence BJq(C0Kf c0Kf, ThreadSummary threadSummary) {
                            long j;
                            int i;
                            Object obj;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A05;
                            c1ye.A05("messaging.threadlist.threadtimestamp.ThreadTimestampInterfaceSpec", "getTimestampString");
                            try {
                                if (this.A01 != null) {
                                    if (this.A01 != C1Y5.A03) {
                                    }
                                    return null;
                                }
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A02("messaging.threadlist.messengerui.threadtimestamp.MessengerThreadListTimestamp");
                                try {
                                    try {
                                        if (C18Q.A0g(this.A04, c1ye, atomicIntegerA15)) {
                                            this.A00 = new MessengerThreadListTimestamp(this.A03, this.A02);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A01 = obj;
                                        C18P.A17(c1ye);
                                        if (this.A01 != C1Y5.A03) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.threadlist.messengerui.threadtimestamp.MessengerThreadListTimestamp", "getTimestampString");
                                            try {
                                                try {
                                                    String strA00 = this.A00.A00(threadSummary);
                                                    if (c0Kf.test(strA00)) {
                                                        C18P.A18(c1ye);
                                                        return strA00;
                                                    }
                                                    C18P.A18(c1ye);
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i = 820237276;
                                            }
                                        }
                                        return null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                    }
                                } catch (Exception e2) {
                                    this.A01 = C1Y5.A03;
                                    throw e2;
                                }
                                C0CT.A00(j, i);
                                throw th;
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC90854Lx
                        public C78553kt BJr(C0Kf c0Kf, ThreadSummary threadSummary) {
                            C18N.A19();
                            return C18P.A0Z(this.A05);
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 70791782:
                if (str.equals("Inbox")) {
                    interfaceC90854Lx = new InterfaceC90854Lx(fbUserSession, context) { // from class: X.2VA
                        public DraftThreadListTimestamp A00;
                        public MessengerThreadListTimestamp A01;
                        public InboxThreadTimestampImplementation A02;
                        public Object A03;
                        public Object A04;
                        public Object A05;
                        public Object A06;
                        public Object A07;
                        public FollowupTimeStampImplementation A08;
                        public Object A09;
                        public final Context A0A;
                        public final FbUserSession A0B;
                        public final C4H2 A0C = C1Y9.A02;
                        public final C1YE A0D = C1YE.A01;

                        {
                            this.A0A = context;
                            this.A0B = fbUserSession;
                        }

                        private boolean A00() {
                            boolean zBooleanValue;
                            Boolean bool;
                            Object obj;
                            if (this.A09 == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0D;
                                c1ye.A02("messaging.followup.timestamp.followuptimestamp.FollowupTimeStampImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0C.BZU("com.facebook.messaging.followup.plugins.timestamp.FollowupTimestampKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            int i2 = C2VG.A00;
                                            if (i2 != i || (bool = C2VG.A01) == null) {
                                                if (C2VG.A01 == null || i2 != i) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A03("messaging.followup.timestamp.FollowupTimestampKillSwitch");
                                                    try {
                                                        try {
                                                            C2VG.A01 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342164972110957004L));
                                                            C2VG.A00 = i;
                                                        } catch (Exception e) {
                                                            throw e;
                                                        }
                                                    } finally {
                                                        c1ye.A01();
                                                    }
                                                }
                                                zBooleanValue = C2VG.A01.booleanValue();
                                            } else {
                                                zBooleanValue = bool.booleanValue();
                                            }
                                        }
                                        if (zBooleanValue) {
                                            this.A08 = new FollowupTimeStampImplementation(this.A0B, this.A0A);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A09 = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e2) {
                                        this.A09 = C1Y5.A03;
                                        throw e2;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A09 != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:106:0x017f A[Catch: all -> 0x04b2, TryCatch #8 {all -> 0x04b2, blocks: (B:3:0x000f, B:5:0x0014, B:27:0x006f, B:29:0x0077, B:24:0x0065, B:291:0x04aa, B:292:0x04ad, B:30:0x007d, B:34:0x0086, B:48:0x00bf, B:50:0x00c7, B:279:0x0486, B:281:0x048e, B:45:0x00b5, B:51:0x00cd, B:53:0x00d2, B:86:0x0137, B:88:0x013f, B:83:0x012d, B:89:0x0145, B:93:0x014c, B:103:0x0171, B:105:0x0179, B:288:0x049f, B:106:0x017f, B:108:0x0184, B:130:0x01c7, B:132:0x01cf, B:127:0x01bd, B:133:0x01d5, B:137:0x01dc, B:147:0x01fd, B:149:0x0205, B:150:0x020b, B:152:0x0210, B:174:0x025e, B:176:0x0266, B:171:0x0254, B:177:0x026c, B:181:0x0273, B:194:0x02cc, B:196:0x02d4, B:197:0x02da, B:199:0x02e0, B:241:0x03f3, B:243:0x03fb, B:244:0x0401, B:246:0x0406, B:266:0x0454, B:268:0x045c, B:263:0x0448, B:269:0x0462, B:273:0x0469, B:276:0x047d, B:284:0x0498, B:6:0x001e, B:8:0x0026, B:18:0x0044, B:19:0x005b, B:17:0x0041, B:9:0x002b, B:11:0x0031, B:13:0x0035, B:14:0x003a, B:21:0x005f, B:22:0x0063, B:247:0x0410, B:249:0x0418, B:257:0x0433, B:258:0x0440, B:250:0x041d, B:252:0x0425, B:253:0x042a, B:260:0x0444, B:261:0x0446, B:54:0x00dc, B:56:0x00e4, B:72:0x011c, B:73:0x011e, B:57:0x00e9, B:59:0x00ef, B:61:0x00f3, B:62:0x00f8, B:68:0x0111, B:65:0x00fe, B:67:0x010e, B:77:0x0124, B:78:0x0127, B:80:0x0129, B:81:0x012b, B:153:0x021a, B:155:0x0222, B:165:0x023f, B:166:0x024c, B:156:0x0227, B:158:0x022d, B:160:0x0231, B:161:0x0236, B:168:0x0250, B:169:0x0252, B:35:0x008e, B:38:0x00a9, B:43:0x00b3, B:109:0x018e, B:111:0x0196, B:121:0x01b3, B:122:0x01b5, B:112:0x019b, B:114:0x01a1, B:116:0x01a5, B:117:0x01aa, B:124:0x01b9, B:125:0x01bb, B:94:0x0154, B:96:0x0160, B:99:0x0168, B:286:0x049d, B:138:0x01e4, B:140:0x01ee, B:143:0x01f4, B:182:0x027b, B:184:0x0293, B:187:0x02ad, B:189:0x02b8, B:191:0x02be, B:192:0x02c5, B:200:0x02e8, B:239:0x03ed, B:203:0x0302, B:205:0x0309, B:207:0x0317, B:209:0x0323, B:210:0x0325, B:212:0x032b, B:214:0x0332, B:216:0x0346, B:217:0x034e, B:219:0x0364, B:238:0x03e9, B:222:0x0372, B:223:0x039a, B:225:0x03a4, B:227:0x03b0, B:228:0x03b2, B:230:0x03b8, B:232:0x03be, B:234:0x03d2, B:235:0x03da, B:274:0x0471), top: B:309:0x000f, inners: #2, #3, #5, #9, #11, #13, #15 }] */
                        /* JADX WARN: Removed duplicated region for block: B:108:0x0184 A[Catch: all -> 0x04b2, TRY_LEAVE, TryCatch #8 {all -> 0x04b2, blocks: (B:3:0x000f, B:5:0x0014, B:27:0x006f, B:29:0x0077, B:24:0x0065, B:291:0x04aa, B:292:0x04ad, B:30:0x007d, B:34:0x0086, B:48:0x00bf, B:50:0x00c7, B:279:0x0486, B:281:0x048e, B:45:0x00b5, B:51:0x00cd, B:53:0x00d2, B:86:0x0137, B:88:0x013f, B:83:0x012d, B:89:0x0145, B:93:0x014c, B:103:0x0171, B:105:0x0179, B:288:0x049f, B:106:0x017f, B:108:0x0184, B:130:0x01c7, B:132:0x01cf, B:127:0x01bd, B:133:0x01d5, B:137:0x01dc, B:147:0x01fd, B:149:0x0205, B:150:0x020b, B:152:0x0210, B:174:0x025e, B:176:0x0266, B:171:0x0254, B:177:0x026c, B:181:0x0273, B:194:0x02cc, B:196:0x02d4, B:197:0x02da, B:199:0x02e0, B:241:0x03f3, B:243:0x03fb, B:244:0x0401, B:246:0x0406, B:266:0x0454, B:268:0x045c, B:263:0x0448, B:269:0x0462, B:273:0x0469, B:276:0x047d, B:284:0x0498, B:6:0x001e, B:8:0x0026, B:18:0x0044, B:19:0x005b, B:17:0x0041, B:9:0x002b, B:11:0x0031, B:13:0x0035, B:14:0x003a, B:21:0x005f, B:22:0x0063, B:247:0x0410, B:249:0x0418, B:257:0x0433, B:258:0x0440, B:250:0x041d, B:252:0x0425, B:253:0x042a, B:260:0x0444, B:261:0x0446, B:54:0x00dc, B:56:0x00e4, B:72:0x011c, B:73:0x011e, B:57:0x00e9, B:59:0x00ef, B:61:0x00f3, B:62:0x00f8, B:68:0x0111, B:65:0x00fe, B:67:0x010e, B:77:0x0124, B:78:0x0127, B:80:0x0129, B:81:0x012b, B:153:0x021a, B:155:0x0222, B:165:0x023f, B:166:0x024c, B:156:0x0227, B:158:0x022d, B:160:0x0231, B:161:0x0236, B:168:0x0250, B:169:0x0252, B:35:0x008e, B:38:0x00a9, B:43:0x00b3, B:109:0x018e, B:111:0x0196, B:121:0x01b3, B:122:0x01b5, B:112:0x019b, B:114:0x01a1, B:116:0x01a5, B:117:0x01aa, B:124:0x01b9, B:125:0x01bb, B:94:0x0154, B:96:0x0160, B:99:0x0168, B:286:0x049d, B:138:0x01e4, B:140:0x01ee, B:143:0x01f4, B:182:0x027b, B:184:0x0293, B:187:0x02ad, B:189:0x02b8, B:191:0x02be, B:192:0x02c5, B:200:0x02e8, B:239:0x03ed, B:203:0x0302, B:205:0x0309, B:207:0x0317, B:209:0x0323, B:210:0x0325, B:212:0x032b, B:214:0x0332, B:216:0x0346, B:217:0x034e, B:219:0x0364, B:238:0x03e9, B:222:0x0372, B:223:0x039a, B:225:0x03a4, B:227:0x03b0, B:228:0x03b2, B:230:0x03b8, B:232:0x03be, B:234:0x03d2, B:235:0x03da, B:274:0x0471), top: B:309:0x000f, inners: #2, #3, #5, #9, #11, #13, #15 }] */
                        /* JADX WARN: Removed duplicated region for block: B:133:0x01d5 A[Catch: all -> 0x04b2, TryCatch #8 {all -> 0x04b2, blocks: (B:3:0x000f, B:5:0x0014, B:27:0x006f, B:29:0x0077, B:24:0x0065, B:291:0x04aa, B:292:0x04ad, B:30:0x007d, B:34:0x0086, B:48:0x00bf, B:50:0x00c7, B:279:0x0486, B:281:0x048e, B:45:0x00b5, B:51:0x00cd, B:53:0x00d2, B:86:0x0137, B:88:0x013f, B:83:0x012d, B:89:0x0145, B:93:0x014c, B:103:0x0171, B:105:0x0179, B:288:0x049f, B:106:0x017f, B:108:0x0184, B:130:0x01c7, B:132:0x01cf, B:127:0x01bd, B:133:0x01d5, B:137:0x01dc, B:147:0x01fd, B:149:0x0205, B:150:0x020b, B:152:0x0210, B:174:0x025e, B:176:0x0266, B:171:0x0254, B:177:0x026c, B:181:0x0273, B:194:0x02cc, B:196:0x02d4, B:197:0x02da, B:199:0x02e0, B:241:0x03f3, B:243:0x03fb, B:244:0x0401, B:246:0x0406, B:266:0x0454, B:268:0x045c, B:263:0x0448, B:269:0x0462, B:273:0x0469, B:276:0x047d, B:284:0x0498, B:6:0x001e, B:8:0x0026, B:18:0x0044, B:19:0x005b, B:17:0x0041, B:9:0x002b, B:11:0x0031, B:13:0x0035, B:14:0x003a, B:21:0x005f, B:22:0x0063, B:247:0x0410, B:249:0x0418, B:257:0x0433, B:258:0x0440, B:250:0x041d, B:252:0x0425, B:253:0x042a, B:260:0x0444, B:261:0x0446, B:54:0x00dc, B:56:0x00e4, B:72:0x011c, B:73:0x011e, B:57:0x00e9, B:59:0x00ef, B:61:0x00f3, B:62:0x00f8, B:68:0x0111, B:65:0x00fe, B:67:0x010e, B:77:0x0124, B:78:0x0127, B:80:0x0129, B:81:0x012b, B:153:0x021a, B:155:0x0222, B:165:0x023f, B:166:0x024c, B:156:0x0227, B:158:0x022d, B:160:0x0231, B:161:0x0236, B:168:0x0250, B:169:0x0252, B:35:0x008e, B:38:0x00a9, B:43:0x00b3, B:109:0x018e, B:111:0x0196, B:121:0x01b3, B:122:0x01b5, B:112:0x019b, B:114:0x01a1, B:116:0x01a5, B:117:0x01aa, B:124:0x01b9, B:125:0x01bb, B:94:0x0154, B:96:0x0160, B:99:0x0168, B:286:0x049d, B:138:0x01e4, B:140:0x01ee, B:143:0x01f4, B:182:0x027b, B:184:0x0293, B:187:0x02ad, B:189:0x02b8, B:191:0x02be, B:192:0x02c5, B:200:0x02e8, B:239:0x03ed, B:203:0x0302, B:205:0x0309, B:207:0x0317, B:209:0x0323, B:210:0x0325, B:212:0x032b, B:214:0x0332, B:216:0x0346, B:217:0x034e, B:219:0x0364, B:238:0x03e9, B:222:0x0372, B:223:0x039a, B:225:0x03a4, B:227:0x03b0, B:228:0x03b2, B:230:0x03b8, B:232:0x03be, B:234:0x03d2, B:235:0x03da, B:274:0x0471), top: B:309:0x000f, inners: #2, #3, #5, #9, #11, #13, #15 }] */
                        /* JADX WARN: Removed duplicated region for block: B:135:0x01d9  */
                        /* JADX WARN: Removed duplicated region for block: B:137:0x01dc A[Catch: all -> 0x04b2, TRY_LEAVE, TryCatch #8 {all -> 0x04b2, blocks: (B:3:0x000f, B:5:0x0014, B:27:0x006f, B:29:0x0077, B:24:0x0065, B:291:0x04aa, B:292:0x04ad, B:30:0x007d, B:34:0x0086, B:48:0x00bf, B:50:0x00c7, B:279:0x0486, B:281:0x048e, B:45:0x00b5, B:51:0x00cd, B:53:0x00d2, B:86:0x0137, B:88:0x013f, B:83:0x012d, B:89:0x0145, B:93:0x014c, B:103:0x0171, B:105:0x0179, B:288:0x049f, B:106:0x017f, B:108:0x0184, B:130:0x01c7, B:132:0x01cf, B:127:0x01bd, B:133:0x01d5, B:137:0x01dc, B:147:0x01fd, B:149:0x0205, B:150:0x020b, B:152:0x0210, B:174:0x025e, B:176:0x0266, B:171:0x0254, B:177:0x026c, B:181:0x0273, B:194:0x02cc, B:196:0x02d4, B:197:0x02da, B:199:0x02e0, B:241:0x03f3, B:243:0x03fb, B:244:0x0401, B:246:0x0406, B:266:0x0454, B:268:0x045c, B:263:0x0448, B:269:0x0462, B:273:0x0469, B:276:0x047d, B:284:0x0498, B:6:0x001e, B:8:0x0026, B:18:0x0044, B:19:0x005b, B:17:0x0041, B:9:0x002b, B:11:0x0031, B:13:0x0035, B:14:0x003a, B:21:0x005f, B:22:0x0063, B:247:0x0410, B:249:0x0418, B:257:0x0433, B:258:0x0440, B:250:0x041d, B:252:0x0425, B:253:0x042a, B:260:0x0444, B:261:0x0446, B:54:0x00dc, B:56:0x00e4, B:72:0x011c, B:73:0x011e, B:57:0x00e9, B:59:0x00ef, B:61:0x00f3, B:62:0x00f8, B:68:0x0111, B:65:0x00fe, B:67:0x010e, B:77:0x0124, B:78:0x0127, B:80:0x0129, B:81:0x012b, B:153:0x021a, B:155:0x0222, B:165:0x023f, B:166:0x024c, B:156:0x0227, B:158:0x022d, B:160:0x0231, B:161:0x0236, B:168:0x0250, B:169:0x0252, B:35:0x008e, B:38:0x00a9, B:43:0x00b3, B:109:0x018e, B:111:0x0196, B:121:0x01b3, B:122:0x01b5, B:112:0x019b, B:114:0x01a1, B:116:0x01a5, B:117:0x01aa, B:124:0x01b9, B:125:0x01bb, B:94:0x0154, B:96:0x0160, B:99:0x0168, B:286:0x049d, B:138:0x01e4, B:140:0x01ee, B:143:0x01f4, B:182:0x027b, B:184:0x0293, B:187:0x02ad, B:189:0x02b8, B:191:0x02be, B:192:0x02c5, B:200:0x02e8, B:239:0x03ed, B:203:0x0302, B:205:0x0309, B:207:0x0317, B:209:0x0323, B:210:0x0325, B:212:0x032b, B:214:0x0332, B:216:0x0346, B:217:0x034e, B:219:0x0364, B:238:0x03e9, B:222:0x0372, B:223:0x039a, B:225:0x03a4, B:227:0x03b0, B:228:0x03b2, B:230:0x03b8, B:232:0x03be, B:234:0x03d2, B:235:0x03da, B:274:0x0471), top: B:309:0x000f, inners: #2, #3, #5, #9, #11, #13, #15 }] */
                        /* JADX WARN: Removed duplicated region for block: B:150:0x020b A[Catch: all -> 0x04b2, TryCatch #8 {all -> 0x04b2, blocks: (B:3:0x000f, B:5:0x0014, B:27:0x006f, B:29:0x0077, B:24:0x0065, B:291:0x04aa, B:292:0x04ad, B:30:0x007d, B:34:0x0086, B:48:0x00bf, B:50:0x00c7, B:279:0x0486, B:281:0x048e, B:45:0x00b5, B:51:0x00cd, B:53:0x00d2, B:86:0x0137, B:88:0x013f, B:83:0x012d, B:89:0x0145, B:93:0x014c, B:103:0x0171, B:105:0x0179, B:288:0x049f, B:106:0x017f, B:108:0x0184, B:130:0x01c7, B:132:0x01cf, B:127:0x01bd, B:133:0x01d5, B:137:0x01dc, B:147:0x01fd, B:149:0x0205, B:150:0x020b, B:152:0x0210, B:174:0x025e, B:176:0x0266, B:171:0x0254, B:177:0x026c, B:181:0x0273, B:194:0x02cc, B:196:0x02d4, B:197:0x02da, B:199:0x02e0, B:241:0x03f3, B:243:0x03fb, B:244:0x0401, B:246:0x0406, B:266:0x0454, B:268:0x045c, B:263:0x0448, B:269:0x0462, B:273:0x0469, B:276:0x047d, B:284:0x0498, B:6:0x001e, B:8:0x0026, B:18:0x0044, B:19:0x005b, B:17:0x0041, B:9:0x002b, B:11:0x0031, B:13:0x0035, B:14:0x003a, B:21:0x005f, B:22:0x0063, B:247:0x0410, B:249:0x0418, B:257:0x0433, B:258:0x0440, B:250:0x041d, B:252:0x0425, B:253:0x042a, B:260:0x0444, B:261:0x0446, B:54:0x00dc, B:56:0x00e4, B:72:0x011c, B:73:0x011e, B:57:0x00e9, B:59:0x00ef, B:61:0x00f3, B:62:0x00f8, B:68:0x0111, B:65:0x00fe, B:67:0x010e, B:77:0x0124, B:78:0x0127, B:80:0x0129, B:81:0x012b, B:153:0x021a, B:155:0x0222, B:165:0x023f, B:166:0x024c, B:156:0x0227, B:158:0x022d, B:160:0x0231, B:161:0x0236, B:168:0x0250, B:169:0x0252, B:35:0x008e, B:38:0x00a9, B:43:0x00b3, B:109:0x018e, B:111:0x0196, B:121:0x01b3, B:122:0x01b5, B:112:0x019b, B:114:0x01a1, B:116:0x01a5, B:117:0x01aa, B:124:0x01b9, B:125:0x01bb, B:94:0x0154, B:96:0x0160, B:99:0x0168, B:286:0x049d, B:138:0x01e4, B:140:0x01ee, B:143:0x01f4, B:182:0x027b, B:184:0x0293, B:187:0x02ad, B:189:0x02b8, B:191:0x02be, B:192:0x02c5, B:200:0x02e8, B:239:0x03ed, B:203:0x0302, B:205:0x0309, B:207:0x0317, B:209:0x0323, B:210:0x0325, B:212:0x032b, B:214:0x0332, B:216:0x0346, B:217:0x034e, B:219:0x0364, B:238:0x03e9, B:222:0x0372, B:223:0x039a, B:225:0x03a4, B:227:0x03b0, B:228:0x03b2, B:230:0x03b8, B:232:0x03be, B:234:0x03d2, B:235:0x03da, B:274:0x0471), top: B:309:0x000f, inners: #2, #3, #5, #9, #11, #13, #15 }] */
                        /* JADX WARN: Removed duplicated region for block: B:152:0x0210 A[Catch: all -> 0x04b2, TRY_LEAVE, TryCatch #8 {all -> 0x04b2, blocks: (B:3:0x000f, B:5:0x0014, B:27:0x006f, B:29:0x0077, B:24:0x0065, B:291:0x04aa, B:292:0x04ad, B:30:0x007d, B:34:0x0086, B:48:0x00bf, B:50:0x00c7, B:279:0x0486, B:281:0x048e, B:45:0x00b5, B:51:0x00cd, B:53:0x00d2, B:86:0x0137, B:88:0x013f, B:83:0x012d, B:89:0x0145, B:93:0x014c, B:103:0x0171, B:105:0x0179, B:288:0x049f, B:106:0x017f, B:108:0x0184, B:130:0x01c7, B:132:0x01cf, B:127:0x01bd, B:133:0x01d5, B:137:0x01dc, B:147:0x01fd, B:149:0x0205, B:150:0x020b, B:152:0x0210, B:174:0x025e, B:176:0x0266, B:171:0x0254, B:177:0x026c, B:181:0x0273, B:194:0x02cc, B:196:0x02d4, B:197:0x02da, B:199:0x02e0, B:241:0x03f3, B:243:0x03fb, B:244:0x0401, B:246:0x0406, B:266:0x0454, B:268:0x045c, B:263:0x0448, B:269:0x0462, B:273:0x0469, B:276:0x047d, B:284:0x0498, B:6:0x001e, B:8:0x0026, B:18:0x0044, B:19:0x005b, B:17:0x0041, B:9:0x002b, B:11:0x0031, B:13:0x0035, B:14:0x003a, B:21:0x005f, B:22:0x0063, B:247:0x0410, B:249:0x0418, B:257:0x0433, B:258:0x0440, B:250:0x041d, B:252:0x0425, B:253:0x042a, B:260:0x0444, B:261:0x0446, B:54:0x00dc, B:56:0x00e4, B:72:0x011c, B:73:0x011e, B:57:0x00e9, B:59:0x00ef, B:61:0x00f3, B:62:0x00f8, B:68:0x0111, B:65:0x00fe, B:67:0x010e, B:77:0x0124, B:78:0x0127, B:80:0x0129, B:81:0x012b, B:153:0x021a, B:155:0x0222, B:165:0x023f, B:166:0x024c, B:156:0x0227, B:158:0x022d, B:160:0x0231, B:161:0x0236, B:168:0x0250, B:169:0x0252, B:35:0x008e, B:38:0x00a9, B:43:0x00b3, B:109:0x018e, B:111:0x0196, B:121:0x01b3, B:122:0x01b5, B:112:0x019b, B:114:0x01a1, B:116:0x01a5, B:117:0x01aa, B:124:0x01b9, B:125:0x01bb, B:94:0x0154, B:96:0x0160, B:99:0x0168, B:286:0x049d, B:138:0x01e4, B:140:0x01ee, B:143:0x01f4, B:182:0x027b, B:184:0x0293, B:187:0x02ad, B:189:0x02b8, B:191:0x02be, B:192:0x02c5, B:200:0x02e8, B:239:0x03ed, B:203:0x0302, B:205:0x0309, B:207:0x0317, B:209:0x0323, B:210:0x0325, B:212:0x032b, B:214:0x0332, B:216:0x0346, B:217:0x034e, B:219:0x0364, B:238:0x03e9, B:222:0x0372, B:223:0x039a, B:225:0x03a4, B:227:0x03b0, B:228:0x03b2, B:230:0x03b8, B:232:0x03be, B:234:0x03d2, B:235:0x03da, B:274:0x0471), top: B:309:0x000f, inners: #2, #3, #5, #9, #11, #13, #15 }] */
                        /* JADX WARN: Removed duplicated region for block: B:177:0x026c A[Catch: all -> 0x04b2, TryCatch #8 {all -> 0x04b2, blocks: (B:3:0x000f, B:5:0x0014, B:27:0x006f, B:29:0x0077, B:24:0x0065, B:291:0x04aa, B:292:0x04ad, B:30:0x007d, B:34:0x0086, B:48:0x00bf, B:50:0x00c7, B:279:0x0486, B:281:0x048e, B:45:0x00b5, B:51:0x00cd, B:53:0x00d2, B:86:0x0137, B:88:0x013f, B:83:0x012d, B:89:0x0145, B:93:0x014c, B:103:0x0171, B:105:0x0179, B:288:0x049f, B:106:0x017f, B:108:0x0184, B:130:0x01c7, B:132:0x01cf, B:127:0x01bd, B:133:0x01d5, B:137:0x01dc, B:147:0x01fd, B:149:0x0205, B:150:0x020b, B:152:0x0210, B:174:0x025e, B:176:0x0266, B:171:0x0254, B:177:0x026c, B:181:0x0273, B:194:0x02cc, B:196:0x02d4, B:197:0x02da, B:199:0x02e0, B:241:0x03f3, B:243:0x03fb, B:244:0x0401, B:246:0x0406, B:266:0x0454, B:268:0x045c, B:263:0x0448, B:269:0x0462, B:273:0x0469, B:276:0x047d, B:284:0x0498, B:6:0x001e, B:8:0x0026, B:18:0x0044, B:19:0x005b, B:17:0x0041, B:9:0x002b, B:11:0x0031, B:13:0x0035, B:14:0x003a, B:21:0x005f, B:22:0x0063, B:247:0x0410, B:249:0x0418, B:257:0x0433, B:258:0x0440, B:250:0x041d, B:252:0x0425, B:253:0x042a, B:260:0x0444, B:261:0x0446, B:54:0x00dc, B:56:0x00e4, B:72:0x011c, B:73:0x011e, B:57:0x00e9, B:59:0x00ef, B:61:0x00f3, B:62:0x00f8, B:68:0x0111, B:65:0x00fe, B:67:0x010e, B:77:0x0124, B:78:0x0127, B:80:0x0129, B:81:0x012b, B:153:0x021a, B:155:0x0222, B:165:0x023f, B:166:0x024c, B:156:0x0227, B:158:0x022d, B:160:0x0231, B:161:0x0236, B:168:0x0250, B:169:0x0252, B:35:0x008e, B:38:0x00a9, B:43:0x00b3, B:109:0x018e, B:111:0x0196, B:121:0x01b3, B:122:0x01b5, B:112:0x019b, B:114:0x01a1, B:116:0x01a5, B:117:0x01aa, B:124:0x01b9, B:125:0x01bb, B:94:0x0154, B:96:0x0160, B:99:0x0168, B:286:0x049d, B:138:0x01e4, B:140:0x01ee, B:143:0x01f4, B:182:0x027b, B:184:0x0293, B:187:0x02ad, B:189:0x02b8, B:191:0x02be, B:192:0x02c5, B:200:0x02e8, B:239:0x03ed, B:203:0x0302, B:205:0x0309, B:207:0x0317, B:209:0x0323, B:210:0x0325, B:212:0x032b, B:214:0x0332, B:216:0x0346, B:217:0x034e, B:219:0x0364, B:238:0x03e9, B:222:0x0372, B:223:0x039a, B:225:0x03a4, B:227:0x03b0, B:228:0x03b2, B:230:0x03b8, B:232:0x03be, B:234:0x03d2, B:235:0x03da, B:274:0x0471), top: B:309:0x000f, inners: #2, #3, #5, #9, #11, #13, #15 }] */
                        /* JADX WARN: Removed duplicated region for block: B:179:0x0270  */
                        /* JADX WARN: Removed duplicated region for block: B:181:0x0273 A[Catch: all -> 0x04b2, TRY_LEAVE, TryCatch #8 {all -> 0x04b2, blocks: (B:3:0x000f, B:5:0x0014, B:27:0x006f, B:29:0x0077, B:24:0x0065, B:291:0x04aa, B:292:0x04ad, B:30:0x007d, B:34:0x0086, B:48:0x00bf, B:50:0x00c7, B:279:0x0486, B:281:0x048e, B:45:0x00b5, B:51:0x00cd, B:53:0x00d2, B:86:0x0137, B:88:0x013f, B:83:0x012d, B:89:0x0145, B:93:0x014c, B:103:0x0171, B:105:0x0179, B:288:0x049f, B:106:0x017f, B:108:0x0184, B:130:0x01c7, B:132:0x01cf, B:127:0x01bd, B:133:0x01d5, B:137:0x01dc, B:147:0x01fd, B:149:0x0205, B:150:0x020b, B:152:0x0210, B:174:0x025e, B:176:0x0266, B:171:0x0254, B:177:0x026c, B:181:0x0273, B:194:0x02cc, B:196:0x02d4, B:197:0x02da, B:199:0x02e0, B:241:0x03f3, B:243:0x03fb, B:244:0x0401, B:246:0x0406, B:266:0x0454, B:268:0x045c, B:263:0x0448, B:269:0x0462, B:273:0x0469, B:276:0x047d, B:284:0x0498, B:6:0x001e, B:8:0x0026, B:18:0x0044, B:19:0x005b, B:17:0x0041, B:9:0x002b, B:11:0x0031, B:13:0x0035, B:14:0x003a, B:21:0x005f, B:22:0x0063, B:247:0x0410, B:249:0x0418, B:257:0x0433, B:258:0x0440, B:250:0x041d, B:252:0x0425, B:253:0x042a, B:260:0x0444, B:261:0x0446, B:54:0x00dc, B:56:0x00e4, B:72:0x011c, B:73:0x011e, B:57:0x00e9, B:59:0x00ef, B:61:0x00f3, B:62:0x00f8, B:68:0x0111, B:65:0x00fe, B:67:0x010e, B:77:0x0124, B:78:0x0127, B:80:0x0129, B:81:0x012b, B:153:0x021a, B:155:0x0222, B:165:0x023f, B:166:0x024c, B:156:0x0227, B:158:0x022d, B:160:0x0231, B:161:0x0236, B:168:0x0250, B:169:0x0252, B:35:0x008e, B:38:0x00a9, B:43:0x00b3, B:109:0x018e, B:111:0x0196, B:121:0x01b3, B:122:0x01b5, B:112:0x019b, B:114:0x01a1, B:116:0x01a5, B:117:0x01aa, B:124:0x01b9, B:125:0x01bb, B:94:0x0154, B:96:0x0160, B:99:0x0168, B:286:0x049d, B:138:0x01e4, B:140:0x01ee, B:143:0x01f4, B:182:0x027b, B:184:0x0293, B:187:0x02ad, B:189:0x02b8, B:191:0x02be, B:192:0x02c5, B:200:0x02e8, B:239:0x03ed, B:203:0x0302, B:205:0x0309, B:207:0x0317, B:209:0x0323, B:210:0x0325, B:212:0x032b, B:214:0x0332, B:216:0x0346, B:217:0x034e, B:219:0x0364, B:238:0x03e9, B:222:0x0372, B:223:0x039a, B:225:0x03a4, B:227:0x03b0, B:228:0x03b2, B:230:0x03b8, B:232:0x03be, B:234:0x03d2, B:235:0x03da, B:274:0x0471), top: B:309:0x000f, inners: #2, #3, #5, #9, #11, #13, #15 }] */
                        /* JADX WARN: Removed duplicated region for block: B:197:0x02da A[Catch: all -> 0x04b2, TryCatch #8 {all -> 0x04b2, blocks: (B:3:0x000f, B:5:0x0014, B:27:0x006f, B:29:0x0077, B:24:0x0065, B:291:0x04aa, B:292:0x04ad, B:30:0x007d, B:34:0x0086, B:48:0x00bf, B:50:0x00c7, B:279:0x0486, B:281:0x048e, B:45:0x00b5, B:51:0x00cd, B:53:0x00d2, B:86:0x0137, B:88:0x013f, B:83:0x012d, B:89:0x0145, B:93:0x014c, B:103:0x0171, B:105:0x0179, B:288:0x049f, B:106:0x017f, B:108:0x0184, B:130:0x01c7, B:132:0x01cf, B:127:0x01bd, B:133:0x01d5, B:137:0x01dc, B:147:0x01fd, B:149:0x0205, B:150:0x020b, B:152:0x0210, B:174:0x025e, B:176:0x0266, B:171:0x0254, B:177:0x026c, B:181:0x0273, B:194:0x02cc, B:196:0x02d4, B:197:0x02da, B:199:0x02e0, B:241:0x03f3, B:243:0x03fb, B:244:0x0401, B:246:0x0406, B:266:0x0454, B:268:0x045c, B:263:0x0448, B:269:0x0462, B:273:0x0469, B:276:0x047d, B:284:0x0498, B:6:0x001e, B:8:0x0026, B:18:0x0044, B:19:0x005b, B:17:0x0041, B:9:0x002b, B:11:0x0031, B:13:0x0035, B:14:0x003a, B:21:0x005f, B:22:0x0063, B:247:0x0410, B:249:0x0418, B:257:0x0433, B:258:0x0440, B:250:0x041d, B:252:0x0425, B:253:0x042a, B:260:0x0444, B:261:0x0446, B:54:0x00dc, B:56:0x00e4, B:72:0x011c, B:73:0x011e, B:57:0x00e9, B:59:0x00ef, B:61:0x00f3, B:62:0x00f8, B:68:0x0111, B:65:0x00fe, B:67:0x010e, B:77:0x0124, B:78:0x0127, B:80:0x0129, B:81:0x012b, B:153:0x021a, B:155:0x0222, B:165:0x023f, B:166:0x024c, B:156:0x0227, B:158:0x022d, B:160:0x0231, B:161:0x0236, B:168:0x0250, B:169:0x0252, B:35:0x008e, B:38:0x00a9, B:43:0x00b3, B:109:0x018e, B:111:0x0196, B:121:0x01b3, B:122:0x01b5, B:112:0x019b, B:114:0x01a1, B:116:0x01a5, B:117:0x01aa, B:124:0x01b9, B:125:0x01bb, B:94:0x0154, B:96:0x0160, B:99:0x0168, B:286:0x049d, B:138:0x01e4, B:140:0x01ee, B:143:0x01f4, B:182:0x027b, B:184:0x0293, B:187:0x02ad, B:189:0x02b8, B:191:0x02be, B:192:0x02c5, B:200:0x02e8, B:239:0x03ed, B:203:0x0302, B:205:0x0309, B:207:0x0317, B:209:0x0323, B:210:0x0325, B:212:0x032b, B:214:0x0332, B:216:0x0346, B:217:0x034e, B:219:0x0364, B:238:0x03e9, B:222:0x0372, B:223:0x039a, B:225:0x03a4, B:227:0x03b0, B:228:0x03b2, B:230:0x03b8, B:232:0x03be, B:234:0x03d2, B:235:0x03da, B:274:0x0471), top: B:309:0x000f, inners: #2, #3, #5, #9, #11, #13, #15 }] */
                        /* JADX WARN: Removed duplicated region for block: B:199:0x02e0 A[Catch: all -> 0x04b2, TRY_LEAVE, TryCatch #8 {all -> 0x04b2, blocks: (B:3:0x000f, B:5:0x0014, B:27:0x006f, B:29:0x0077, B:24:0x0065, B:291:0x04aa, B:292:0x04ad, B:30:0x007d, B:34:0x0086, B:48:0x00bf, B:50:0x00c7, B:279:0x0486, B:281:0x048e, B:45:0x00b5, B:51:0x00cd, B:53:0x00d2, B:86:0x0137, B:88:0x013f, B:83:0x012d, B:89:0x0145, B:93:0x014c, B:103:0x0171, B:105:0x0179, B:288:0x049f, B:106:0x017f, B:108:0x0184, B:130:0x01c7, B:132:0x01cf, B:127:0x01bd, B:133:0x01d5, B:137:0x01dc, B:147:0x01fd, B:149:0x0205, B:150:0x020b, B:152:0x0210, B:174:0x025e, B:176:0x0266, B:171:0x0254, B:177:0x026c, B:181:0x0273, B:194:0x02cc, B:196:0x02d4, B:197:0x02da, B:199:0x02e0, B:241:0x03f3, B:243:0x03fb, B:244:0x0401, B:246:0x0406, B:266:0x0454, B:268:0x045c, B:263:0x0448, B:269:0x0462, B:273:0x0469, B:276:0x047d, B:284:0x0498, B:6:0x001e, B:8:0x0026, B:18:0x0044, B:19:0x005b, B:17:0x0041, B:9:0x002b, B:11:0x0031, B:13:0x0035, B:14:0x003a, B:21:0x005f, B:22:0x0063, B:247:0x0410, B:249:0x0418, B:257:0x0433, B:258:0x0440, B:250:0x041d, B:252:0x0425, B:253:0x042a, B:260:0x0444, B:261:0x0446, B:54:0x00dc, B:56:0x00e4, B:72:0x011c, B:73:0x011e, B:57:0x00e9, B:59:0x00ef, B:61:0x00f3, B:62:0x00f8, B:68:0x0111, B:65:0x00fe, B:67:0x010e, B:77:0x0124, B:78:0x0127, B:80:0x0129, B:81:0x012b, B:153:0x021a, B:155:0x0222, B:165:0x023f, B:166:0x024c, B:156:0x0227, B:158:0x022d, B:160:0x0231, B:161:0x0236, B:168:0x0250, B:169:0x0252, B:35:0x008e, B:38:0x00a9, B:43:0x00b3, B:109:0x018e, B:111:0x0196, B:121:0x01b3, B:122:0x01b5, B:112:0x019b, B:114:0x01a1, B:116:0x01a5, B:117:0x01aa, B:124:0x01b9, B:125:0x01bb, B:94:0x0154, B:96:0x0160, B:99:0x0168, B:286:0x049d, B:138:0x01e4, B:140:0x01ee, B:143:0x01f4, B:182:0x027b, B:184:0x0293, B:187:0x02ad, B:189:0x02b8, B:191:0x02be, B:192:0x02c5, B:200:0x02e8, B:239:0x03ed, B:203:0x0302, B:205:0x0309, B:207:0x0317, B:209:0x0323, B:210:0x0325, B:212:0x032b, B:214:0x0332, B:216:0x0346, B:217:0x034e, B:219:0x0364, B:238:0x03e9, B:222:0x0372, B:223:0x039a, B:225:0x03a4, B:227:0x03b0, B:228:0x03b2, B:230:0x03b8, B:232:0x03be, B:234:0x03d2, B:235:0x03da, B:274:0x0471), top: B:309:0x000f, inners: #2, #3, #5, #9, #11, #13, #15 }] */
                        /* JADX WARN: Removed duplicated region for block: B:246:0x0406 A[Catch: all -> 0x04b2, TRY_LEAVE, TryCatch #8 {all -> 0x04b2, blocks: (B:3:0x000f, B:5:0x0014, B:27:0x006f, B:29:0x0077, B:24:0x0065, B:291:0x04aa, B:292:0x04ad, B:30:0x007d, B:34:0x0086, B:48:0x00bf, B:50:0x00c7, B:279:0x0486, B:281:0x048e, B:45:0x00b5, B:51:0x00cd, B:53:0x00d2, B:86:0x0137, B:88:0x013f, B:83:0x012d, B:89:0x0145, B:93:0x014c, B:103:0x0171, B:105:0x0179, B:288:0x049f, B:106:0x017f, B:108:0x0184, B:130:0x01c7, B:132:0x01cf, B:127:0x01bd, B:133:0x01d5, B:137:0x01dc, B:147:0x01fd, B:149:0x0205, B:150:0x020b, B:152:0x0210, B:174:0x025e, B:176:0x0266, B:171:0x0254, B:177:0x026c, B:181:0x0273, B:194:0x02cc, B:196:0x02d4, B:197:0x02da, B:199:0x02e0, B:241:0x03f3, B:243:0x03fb, B:244:0x0401, B:246:0x0406, B:266:0x0454, B:268:0x045c, B:263:0x0448, B:269:0x0462, B:273:0x0469, B:276:0x047d, B:284:0x0498, B:6:0x001e, B:8:0x0026, B:18:0x0044, B:19:0x005b, B:17:0x0041, B:9:0x002b, B:11:0x0031, B:13:0x0035, B:14:0x003a, B:21:0x005f, B:22:0x0063, B:247:0x0410, B:249:0x0418, B:257:0x0433, B:258:0x0440, B:250:0x041d, B:252:0x0425, B:253:0x042a, B:260:0x0444, B:261:0x0446, B:54:0x00dc, B:56:0x00e4, B:72:0x011c, B:73:0x011e, B:57:0x00e9, B:59:0x00ef, B:61:0x00f3, B:62:0x00f8, B:68:0x0111, B:65:0x00fe, B:67:0x010e, B:77:0x0124, B:78:0x0127, B:80:0x0129, B:81:0x012b, B:153:0x021a, B:155:0x0222, B:165:0x023f, B:166:0x024c, B:156:0x0227, B:158:0x022d, B:160:0x0231, B:161:0x0236, B:168:0x0250, B:169:0x0252, B:35:0x008e, B:38:0x00a9, B:43:0x00b3, B:109:0x018e, B:111:0x0196, B:121:0x01b3, B:122:0x01b5, B:112:0x019b, B:114:0x01a1, B:116:0x01a5, B:117:0x01aa, B:124:0x01b9, B:125:0x01bb, B:94:0x0154, B:96:0x0160, B:99:0x0168, B:286:0x049d, B:138:0x01e4, B:140:0x01ee, B:143:0x01f4, B:182:0x027b, B:184:0x0293, B:187:0x02ad, B:189:0x02b8, B:191:0x02be, B:192:0x02c5, B:200:0x02e8, B:239:0x03ed, B:203:0x0302, B:205:0x0309, B:207:0x0317, B:209:0x0323, B:210:0x0325, B:212:0x032b, B:214:0x0332, B:216:0x0346, B:217:0x034e, B:219:0x0364, B:238:0x03e9, B:222:0x0372, B:223:0x039a, B:225:0x03a4, B:227:0x03b0, B:228:0x03b2, B:230:0x03b8, B:232:0x03be, B:234:0x03d2, B:235:0x03da, B:274:0x0471), top: B:309:0x000f, inners: #2, #3, #5, #9, #11, #13, #15 }] */
                        /* JADX WARN: Removed duplicated region for block: B:271:0x0466  */
                        /* JADX WARN: Removed duplicated region for block: B:273:0x0469 A[Catch: all -> 0x04b2, TRY_LEAVE, TryCatch #8 {all -> 0x04b2, blocks: (B:3:0x000f, B:5:0x0014, B:27:0x006f, B:29:0x0077, B:24:0x0065, B:291:0x04aa, B:292:0x04ad, B:30:0x007d, B:34:0x0086, B:48:0x00bf, B:50:0x00c7, B:279:0x0486, B:281:0x048e, B:45:0x00b5, B:51:0x00cd, B:53:0x00d2, B:86:0x0137, B:88:0x013f, B:83:0x012d, B:89:0x0145, B:93:0x014c, B:103:0x0171, B:105:0x0179, B:288:0x049f, B:106:0x017f, B:108:0x0184, B:130:0x01c7, B:132:0x01cf, B:127:0x01bd, B:133:0x01d5, B:137:0x01dc, B:147:0x01fd, B:149:0x0205, B:150:0x020b, B:152:0x0210, B:174:0x025e, B:176:0x0266, B:171:0x0254, B:177:0x026c, B:181:0x0273, B:194:0x02cc, B:196:0x02d4, B:197:0x02da, B:199:0x02e0, B:241:0x03f3, B:243:0x03fb, B:244:0x0401, B:246:0x0406, B:266:0x0454, B:268:0x045c, B:263:0x0448, B:269:0x0462, B:273:0x0469, B:276:0x047d, B:284:0x0498, B:6:0x001e, B:8:0x0026, B:18:0x0044, B:19:0x005b, B:17:0x0041, B:9:0x002b, B:11:0x0031, B:13:0x0035, B:14:0x003a, B:21:0x005f, B:22:0x0063, B:247:0x0410, B:249:0x0418, B:257:0x0433, B:258:0x0440, B:250:0x041d, B:252:0x0425, B:253:0x042a, B:260:0x0444, B:261:0x0446, B:54:0x00dc, B:56:0x00e4, B:72:0x011c, B:73:0x011e, B:57:0x00e9, B:59:0x00ef, B:61:0x00f3, B:62:0x00f8, B:68:0x0111, B:65:0x00fe, B:67:0x010e, B:77:0x0124, B:78:0x0127, B:80:0x0129, B:81:0x012b, B:153:0x021a, B:155:0x0222, B:165:0x023f, B:166:0x024c, B:156:0x0227, B:158:0x022d, B:160:0x0231, B:161:0x0236, B:168:0x0250, B:169:0x0252, B:35:0x008e, B:38:0x00a9, B:43:0x00b3, B:109:0x018e, B:111:0x0196, B:121:0x01b3, B:122:0x01b5, B:112:0x019b, B:114:0x01a1, B:116:0x01a5, B:117:0x01aa, B:124:0x01b9, B:125:0x01bb, B:94:0x0154, B:96:0x0160, B:99:0x0168, B:286:0x049d, B:138:0x01e4, B:140:0x01ee, B:143:0x01f4, B:182:0x027b, B:184:0x0293, B:187:0x02ad, B:189:0x02b8, B:191:0x02be, B:192:0x02c5, B:200:0x02e8, B:239:0x03ed, B:203:0x0302, B:205:0x0309, B:207:0x0317, B:209:0x0323, B:210:0x0325, B:212:0x032b, B:214:0x0332, B:216:0x0346, B:217:0x034e, B:219:0x0364, B:238:0x03e9, B:222:0x0372, B:223:0x039a, B:225:0x03a4, B:227:0x03b0, B:228:0x03b2, B:230:0x03b8, B:232:0x03be, B:234:0x03d2, B:235:0x03da, B:274:0x0471), top: B:309:0x000f, inners: #2, #3, #5, #9, #11, #13, #15 }] */
                        /* JADX WARN: Removed duplicated region for block: B:32:0x0083  */
                        /* JADX WARN: Removed duplicated region for block: B:34:0x0086 A[Catch: all -> 0x04b2, TRY_LEAVE, TryCatch #8 {all -> 0x04b2, blocks: (B:3:0x000f, B:5:0x0014, B:27:0x006f, B:29:0x0077, B:24:0x0065, B:291:0x04aa, B:292:0x04ad, B:30:0x007d, B:34:0x0086, B:48:0x00bf, B:50:0x00c7, B:279:0x0486, B:281:0x048e, B:45:0x00b5, B:51:0x00cd, B:53:0x00d2, B:86:0x0137, B:88:0x013f, B:83:0x012d, B:89:0x0145, B:93:0x014c, B:103:0x0171, B:105:0x0179, B:288:0x049f, B:106:0x017f, B:108:0x0184, B:130:0x01c7, B:132:0x01cf, B:127:0x01bd, B:133:0x01d5, B:137:0x01dc, B:147:0x01fd, B:149:0x0205, B:150:0x020b, B:152:0x0210, B:174:0x025e, B:176:0x0266, B:171:0x0254, B:177:0x026c, B:181:0x0273, B:194:0x02cc, B:196:0x02d4, B:197:0x02da, B:199:0x02e0, B:241:0x03f3, B:243:0x03fb, B:244:0x0401, B:246:0x0406, B:266:0x0454, B:268:0x045c, B:263:0x0448, B:269:0x0462, B:273:0x0469, B:276:0x047d, B:284:0x0498, B:6:0x001e, B:8:0x0026, B:18:0x0044, B:19:0x005b, B:17:0x0041, B:9:0x002b, B:11:0x0031, B:13:0x0035, B:14:0x003a, B:21:0x005f, B:22:0x0063, B:247:0x0410, B:249:0x0418, B:257:0x0433, B:258:0x0440, B:250:0x041d, B:252:0x0425, B:253:0x042a, B:260:0x0444, B:261:0x0446, B:54:0x00dc, B:56:0x00e4, B:72:0x011c, B:73:0x011e, B:57:0x00e9, B:59:0x00ef, B:61:0x00f3, B:62:0x00f8, B:68:0x0111, B:65:0x00fe, B:67:0x010e, B:77:0x0124, B:78:0x0127, B:80:0x0129, B:81:0x012b, B:153:0x021a, B:155:0x0222, B:165:0x023f, B:166:0x024c, B:156:0x0227, B:158:0x022d, B:160:0x0231, B:161:0x0236, B:168:0x0250, B:169:0x0252, B:35:0x008e, B:38:0x00a9, B:43:0x00b3, B:109:0x018e, B:111:0x0196, B:121:0x01b3, B:122:0x01b5, B:112:0x019b, B:114:0x01a1, B:116:0x01a5, B:117:0x01aa, B:124:0x01b9, B:125:0x01bb, B:94:0x0154, B:96:0x0160, B:99:0x0168, B:286:0x049d, B:138:0x01e4, B:140:0x01ee, B:143:0x01f4, B:182:0x027b, B:184:0x0293, B:187:0x02ad, B:189:0x02b8, B:191:0x02be, B:192:0x02c5, B:200:0x02e8, B:239:0x03ed, B:203:0x0302, B:205:0x0309, B:207:0x0317, B:209:0x0323, B:210:0x0325, B:212:0x032b, B:214:0x0332, B:216:0x0346, B:217:0x034e, B:219:0x0364, B:238:0x03e9, B:222:0x0372, B:223:0x039a, B:225:0x03a4, B:227:0x03b0, B:228:0x03b2, B:230:0x03b8, B:232:0x03be, B:234:0x03d2, B:235:0x03da, B:274:0x0471), top: B:309:0x000f, inners: #2, #3, #5, #9, #11, #13, #15 }] */
                        /* JADX WARN: Removed duplicated region for block: B:51:0x00cd A[Catch: all -> 0x04b2, TryCatch #8 {all -> 0x04b2, blocks: (B:3:0x000f, B:5:0x0014, B:27:0x006f, B:29:0x0077, B:24:0x0065, B:291:0x04aa, B:292:0x04ad, B:30:0x007d, B:34:0x0086, B:48:0x00bf, B:50:0x00c7, B:279:0x0486, B:281:0x048e, B:45:0x00b5, B:51:0x00cd, B:53:0x00d2, B:86:0x0137, B:88:0x013f, B:83:0x012d, B:89:0x0145, B:93:0x014c, B:103:0x0171, B:105:0x0179, B:288:0x049f, B:106:0x017f, B:108:0x0184, B:130:0x01c7, B:132:0x01cf, B:127:0x01bd, B:133:0x01d5, B:137:0x01dc, B:147:0x01fd, B:149:0x0205, B:150:0x020b, B:152:0x0210, B:174:0x025e, B:176:0x0266, B:171:0x0254, B:177:0x026c, B:181:0x0273, B:194:0x02cc, B:196:0x02d4, B:197:0x02da, B:199:0x02e0, B:241:0x03f3, B:243:0x03fb, B:244:0x0401, B:246:0x0406, B:266:0x0454, B:268:0x045c, B:263:0x0448, B:269:0x0462, B:273:0x0469, B:276:0x047d, B:284:0x0498, B:6:0x001e, B:8:0x0026, B:18:0x0044, B:19:0x005b, B:17:0x0041, B:9:0x002b, B:11:0x0031, B:13:0x0035, B:14:0x003a, B:21:0x005f, B:22:0x0063, B:247:0x0410, B:249:0x0418, B:257:0x0433, B:258:0x0440, B:250:0x041d, B:252:0x0425, B:253:0x042a, B:260:0x0444, B:261:0x0446, B:54:0x00dc, B:56:0x00e4, B:72:0x011c, B:73:0x011e, B:57:0x00e9, B:59:0x00ef, B:61:0x00f3, B:62:0x00f8, B:68:0x0111, B:65:0x00fe, B:67:0x010e, B:77:0x0124, B:78:0x0127, B:80:0x0129, B:81:0x012b, B:153:0x021a, B:155:0x0222, B:165:0x023f, B:166:0x024c, B:156:0x0227, B:158:0x022d, B:160:0x0231, B:161:0x0236, B:168:0x0250, B:169:0x0252, B:35:0x008e, B:38:0x00a9, B:43:0x00b3, B:109:0x018e, B:111:0x0196, B:121:0x01b3, B:122:0x01b5, B:112:0x019b, B:114:0x01a1, B:116:0x01a5, B:117:0x01aa, B:124:0x01b9, B:125:0x01bb, B:94:0x0154, B:96:0x0160, B:99:0x0168, B:286:0x049d, B:138:0x01e4, B:140:0x01ee, B:143:0x01f4, B:182:0x027b, B:184:0x0293, B:187:0x02ad, B:189:0x02b8, B:191:0x02be, B:192:0x02c5, B:200:0x02e8, B:239:0x03ed, B:203:0x0302, B:205:0x0309, B:207:0x0317, B:209:0x0323, B:210:0x0325, B:212:0x032b, B:214:0x0332, B:216:0x0346, B:217:0x034e, B:219:0x0364, B:238:0x03e9, B:222:0x0372, B:223:0x039a, B:225:0x03a4, B:227:0x03b0, B:228:0x03b2, B:230:0x03b8, B:232:0x03be, B:234:0x03d2, B:235:0x03da, B:274:0x0471), top: B:309:0x000f, inners: #2, #3, #5, #9, #11, #13, #15 }] */
                        /* JADX WARN: Removed duplicated region for block: B:53:0x00d2 A[Catch: all -> 0x04b2, TRY_LEAVE, TryCatch #8 {all -> 0x04b2, blocks: (B:3:0x000f, B:5:0x0014, B:27:0x006f, B:29:0x0077, B:24:0x0065, B:291:0x04aa, B:292:0x04ad, B:30:0x007d, B:34:0x0086, B:48:0x00bf, B:50:0x00c7, B:279:0x0486, B:281:0x048e, B:45:0x00b5, B:51:0x00cd, B:53:0x00d2, B:86:0x0137, B:88:0x013f, B:83:0x012d, B:89:0x0145, B:93:0x014c, B:103:0x0171, B:105:0x0179, B:288:0x049f, B:106:0x017f, B:108:0x0184, B:130:0x01c7, B:132:0x01cf, B:127:0x01bd, B:133:0x01d5, B:137:0x01dc, B:147:0x01fd, B:149:0x0205, B:150:0x020b, B:152:0x0210, B:174:0x025e, B:176:0x0266, B:171:0x0254, B:177:0x026c, B:181:0x0273, B:194:0x02cc, B:196:0x02d4, B:197:0x02da, B:199:0x02e0, B:241:0x03f3, B:243:0x03fb, B:244:0x0401, B:246:0x0406, B:266:0x0454, B:268:0x045c, B:263:0x0448, B:269:0x0462, B:273:0x0469, B:276:0x047d, B:284:0x0498, B:6:0x001e, B:8:0x0026, B:18:0x0044, B:19:0x005b, B:17:0x0041, B:9:0x002b, B:11:0x0031, B:13:0x0035, B:14:0x003a, B:21:0x005f, B:22:0x0063, B:247:0x0410, B:249:0x0418, B:257:0x0433, B:258:0x0440, B:250:0x041d, B:252:0x0425, B:253:0x042a, B:260:0x0444, B:261:0x0446, B:54:0x00dc, B:56:0x00e4, B:72:0x011c, B:73:0x011e, B:57:0x00e9, B:59:0x00ef, B:61:0x00f3, B:62:0x00f8, B:68:0x0111, B:65:0x00fe, B:67:0x010e, B:77:0x0124, B:78:0x0127, B:80:0x0129, B:81:0x012b, B:153:0x021a, B:155:0x0222, B:165:0x023f, B:166:0x024c, B:156:0x0227, B:158:0x022d, B:160:0x0231, B:161:0x0236, B:168:0x0250, B:169:0x0252, B:35:0x008e, B:38:0x00a9, B:43:0x00b3, B:109:0x018e, B:111:0x0196, B:121:0x01b3, B:122:0x01b5, B:112:0x019b, B:114:0x01a1, B:116:0x01a5, B:117:0x01aa, B:124:0x01b9, B:125:0x01bb, B:94:0x0154, B:96:0x0160, B:99:0x0168, B:286:0x049d, B:138:0x01e4, B:140:0x01ee, B:143:0x01f4, B:182:0x027b, B:184:0x0293, B:187:0x02ad, B:189:0x02b8, B:191:0x02be, B:192:0x02c5, B:200:0x02e8, B:239:0x03ed, B:203:0x0302, B:205:0x0309, B:207:0x0317, B:209:0x0323, B:210:0x0325, B:212:0x032b, B:214:0x0332, B:216:0x0346, B:217:0x034e, B:219:0x0364, B:238:0x03e9, B:222:0x0372, B:223:0x039a, B:225:0x03a4, B:227:0x03b0, B:228:0x03b2, B:230:0x03b8, B:232:0x03be, B:234:0x03d2, B:235:0x03da, B:274:0x0471), top: B:309:0x000f, inners: #2, #3, #5, #9, #11, #13, #15 }] */
                        /* JADX WARN: Removed duplicated region for block: B:89:0x0145 A[Catch: all -> 0x04b2, TryCatch #8 {all -> 0x04b2, blocks: (B:3:0x000f, B:5:0x0014, B:27:0x006f, B:29:0x0077, B:24:0x0065, B:291:0x04aa, B:292:0x04ad, B:30:0x007d, B:34:0x0086, B:48:0x00bf, B:50:0x00c7, B:279:0x0486, B:281:0x048e, B:45:0x00b5, B:51:0x00cd, B:53:0x00d2, B:86:0x0137, B:88:0x013f, B:83:0x012d, B:89:0x0145, B:93:0x014c, B:103:0x0171, B:105:0x0179, B:288:0x049f, B:106:0x017f, B:108:0x0184, B:130:0x01c7, B:132:0x01cf, B:127:0x01bd, B:133:0x01d5, B:137:0x01dc, B:147:0x01fd, B:149:0x0205, B:150:0x020b, B:152:0x0210, B:174:0x025e, B:176:0x0266, B:171:0x0254, B:177:0x026c, B:181:0x0273, B:194:0x02cc, B:196:0x02d4, B:197:0x02da, B:199:0x02e0, B:241:0x03f3, B:243:0x03fb, B:244:0x0401, B:246:0x0406, B:266:0x0454, B:268:0x045c, B:263:0x0448, B:269:0x0462, B:273:0x0469, B:276:0x047d, B:284:0x0498, B:6:0x001e, B:8:0x0026, B:18:0x0044, B:19:0x005b, B:17:0x0041, B:9:0x002b, B:11:0x0031, B:13:0x0035, B:14:0x003a, B:21:0x005f, B:22:0x0063, B:247:0x0410, B:249:0x0418, B:257:0x0433, B:258:0x0440, B:250:0x041d, B:252:0x0425, B:253:0x042a, B:260:0x0444, B:261:0x0446, B:54:0x00dc, B:56:0x00e4, B:72:0x011c, B:73:0x011e, B:57:0x00e9, B:59:0x00ef, B:61:0x00f3, B:62:0x00f8, B:68:0x0111, B:65:0x00fe, B:67:0x010e, B:77:0x0124, B:78:0x0127, B:80:0x0129, B:81:0x012b, B:153:0x021a, B:155:0x0222, B:165:0x023f, B:166:0x024c, B:156:0x0227, B:158:0x022d, B:160:0x0231, B:161:0x0236, B:168:0x0250, B:169:0x0252, B:35:0x008e, B:38:0x00a9, B:43:0x00b3, B:109:0x018e, B:111:0x0196, B:121:0x01b3, B:122:0x01b5, B:112:0x019b, B:114:0x01a1, B:116:0x01a5, B:117:0x01aa, B:124:0x01b9, B:125:0x01bb, B:94:0x0154, B:96:0x0160, B:99:0x0168, B:286:0x049d, B:138:0x01e4, B:140:0x01ee, B:143:0x01f4, B:182:0x027b, B:184:0x0293, B:187:0x02ad, B:189:0x02b8, B:191:0x02be, B:192:0x02c5, B:200:0x02e8, B:239:0x03ed, B:203:0x0302, B:205:0x0309, B:207:0x0317, B:209:0x0323, B:210:0x0325, B:212:0x032b, B:214:0x0332, B:216:0x0346, B:217:0x034e, B:219:0x0364, B:238:0x03e9, B:222:0x0372, B:223:0x039a, B:225:0x03a4, B:227:0x03b0, B:228:0x03b2, B:230:0x03b8, B:232:0x03be, B:234:0x03d2, B:235:0x03da, B:274:0x0471), top: B:309:0x000f, inners: #2, #3, #5, #9, #11, #13, #15 }] */
                        /* JADX WARN: Removed duplicated region for block: B:91:0x0149  */
                        /* JADX WARN: Removed duplicated region for block: B:93:0x014c A[Catch: all -> 0x04b2, TRY_LEAVE, TryCatch #8 {all -> 0x04b2, blocks: (B:3:0x000f, B:5:0x0014, B:27:0x006f, B:29:0x0077, B:24:0x0065, B:291:0x04aa, B:292:0x04ad, B:30:0x007d, B:34:0x0086, B:48:0x00bf, B:50:0x00c7, B:279:0x0486, B:281:0x048e, B:45:0x00b5, B:51:0x00cd, B:53:0x00d2, B:86:0x0137, B:88:0x013f, B:83:0x012d, B:89:0x0145, B:93:0x014c, B:103:0x0171, B:105:0x0179, B:288:0x049f, B:106:0x017f, B:108:0x0184, B:130:0x01c7, B:132:0x01cf, B:127:0x01bd, B:133:0x01d5, B:137:0x01dc, B:147:0x01fd, B:149:0x0205, B:150:0x020b, B:152:0x0210, B:174:0x025e, B:176:0x0266, B:171:0x0254, B:177:0x026c, B:181:0x0273, B:194:0x02cc, B:196:0x02d4, B:197:0x02da, B:199:0x02e0, B:241:0x03f3, B:243:0x03fb, B:244:0x0401, B:246:0x0406, B:266:0x0454, B:268:0x045c, B:263:0x0448, B:269:0x0462, B:273:0x0469, B:276:0x047d, B:284:0x0498, B:6:0x001e, B:8:0x0026, B:18:0x0044, B:19:0x005b, B:17:0x0041, B:9:0x002b, B:11:0x0031, B:13:0x0035, B:14:0x003a, B:21:0x005f, B:22:0x0063, B:247:0x0410, B:249:0x0418, B:257:0x0433, B:258:0x0440, B:250:0x041d, B:252:0x0425, B:253:0x042a, B:260:0x0444, B:261:0x0446, B:54:0x00dc, B:56:0x00e4, B:72:0x011c, B:73:0x011e, B:57:0x00e9, B:59:0x00ef, B:61:0x00f3, B:62:0x00f8, B:68:0x0111, B:65:0x00fe, B:67:0x010e, B:77:0x0124, B:78:0x0127, B:80:0x0129, B:81:0x012b, B:153:0x021a, B:155:0x0222, B:165:0x023f, B:166:0x024c, B:156:0x0227, B:158:0x022d, B:160:0x0231, B:161:0x0236, B:168:0x0250, B:169:0x0252, B:35:0x008e, B:38:0x00a9, B:43:0x00b3, B:109:0x018e, B:111:0x0196, B:121:0x01b3, B:122:0x01b5, B:112:0x019b, B:114:0x01a1, B:116:0x01a5, B:117:0x01aa, B:124:0x01b9, B:125:0x01bb, B:94:0x0154, B:96:0x0160, B:99:0x0168, B:286:0x049d, B:138:0x01e4, B:140:0x01ee, B:143:0x01f4, B:182:0x027b, B:184:0x0293, B:187:0x02ad, B:189:0x02b8, B:191:0x02be, B:192:0x02c5, B:200:0x02e8, B:239:0x03ed, B:203:0x0302, B:205:0x0309, B:207:0x0317, B:209:0x0323, B:210:0x0325, B:212:0x032b, B:214:0x0332, B:216:0x0346, B:217:0x034e, B:219:0x0364, B:238:0x03e9, B:222:0x0372, B:223:0x039a, B:225:0x03a4, B:227:0x03b0, B:228:0x03b2, B:230:0x03b8, B:232:0x03be, B:234:0x03d2, B:235:0x03da, B:274:0x0471), top: B:309:0x000f, inners: #2, #3, #5, #9, #11, #13, #15 }] */
                        @Override // p000X.InterfaceC90854Lx
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public CharSequence BJq(C0Kf c0Kf, ThreadSummary threadSummary) {
                            Object obj;
                            Object obj2;
                            String strA00;
                            long j;
                            long j2;
                            boolean zBooleanValue;
                            Object obj3;
                            Resources resources;
                            int i;
                            ThreadSummary threadSummary2;
                            ThreadSummary threadSummary3;
                            boolean zA00;
                            Boolean bool;
                            Object obj4;
                            boolean zA002;
                            Boolean bool2;
                            boolean zA0F;
                            boolean zBooleanValue2;
                            Boolean bool3;
                            int i2;
                            boolean zA003;
                            Boolean bool4;
                            Object obj5;
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0D;
                            c1ye.A05("messaging.threadlist.threadtimestamp.ThreadTimestampInterfaceSpec", "getTimestampString");
                            try {
                                if (this.A07 != null) {
                                    obj = this.A07;
                                    obj2 = C1Y5.A03;
                                    if (obj != obj2) {
                                    }
                                    return strA00;
                                }
                                atomicInteger.getAndIncrement();
                                c1ye.A02("messaging.threadview.sendstatus.inboxthreadtimestamp.InboxThreadTimestampImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0C.BZU("com.facebook.messaging.threadview.plugins.sendstatus.ThreadviewSendstatusKillSwitch");
                                        if (boolBZU != null) {
                                            zA003 = boolBZU.booleanValue();
                                        } else {
                                            int i3 = C1Y5.A00;
                                            zA003 = (AbstractC52412Tz.A00 != i3 || (bool4 = AbstractC52412Tz.A01) == null) ? AbstractC52412Tz.A00(c1ye, atomicInteger, i3) : bool4.booleanValue();
                                        }
                                        if (zA003) {
                                            FbUserSession fbUserSession2 = this.A0B;
                                            C24750yX.A0G(fbUserSession2, 0);
                                            C272118f.A01(67706);
                                            this.A02 = new InboxThreadTimestampImplementation(fbUserSession2, this.A0A);
                                            obj5 = C1Y5.A02;
                                        } else {
                                            obj5 = C1Y5.A03;
                                        }
                                        this.A07 = obj5;
                                        long j3 = c1ye.A00;
                                        if (Systrace.A0F(j3)) {
                                            C0CT.A00(j3, -1763805368);
                                        }
                                        obj = this.A07;
                                        obj2 = C1Y5.A03;
                                        if (obj != obj2) {
                                            if (this.A04 != null) {
                                            }
                                        } else {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.threadview.sendstatus.inboxthreadtimestamp.InboxThreadTimestampImplementation", "getTimestampString");
                                            try {
                                                try {
                                                    InboxThreadTimestampImplementation inboxThreadTimestampImplementation = this.A02;
                                                    C24750yX.A0G(threadSummary, 0);
                                                    strA00 = ((C2U2) C1C7.A01(null, null, inboxThreadTimestampImplementation.A00, 68258)).A00(threadSummary) == C0RG.A00 ? "" : null;
                                                    if (!c0Kf.test(strA00)) {
                                                        long j4 = c1ye.A00;
                                                        if (Systrace.A0F(j4)) {
                                                            C0CT.A00(j4, 820237276);
                                                        }
                                                        if (this.A04 != null) {
                                                            atomicInteger.getAndIncrement();
                                                            c1ye.A02("messaging.publicchats.takedowns.threadtimestamp.TakenDownThreadTimestampImplementation");
                                                            try {
                                                                try {
                                                                    Boolean boolBZU2 = this.A0C.BZU("com.facebook.messaging.publicchats.plugins.takedowns.PublicchatsTakedownsKillSwitch");
                                                                    if (boolBZU2 != null) {
                                                                        zBooleanValue2 = boolBZU2.booleanValue();
                                                                    } else {
                                                                        int i4 = C1Y5.A00;
                                                                        int i5 = C2VD.A00;
                                                                        if (i5 != i4 || (bool3 = C2VD.A01) == null) {
                                                                            if (C2VD.A01 == null || i5 != i4) {
                                                                                atomicInteger.getAndIncrement();
                                                                                c1ye.A03("messaging.publicchats.takedowns.PublicchatsTakedownsKillSwitch");
                                                                                try {
                                                                                    try {
                                                                                        C2VD.A01 = true;
                                                                                        C2VD.A00 = i4;
                                                                                    } catch (Exception e) {
                                                                                        throw e;
                                                                                    }
                                                                                } finally {
                                                                                    c1ye.A01();
                                                                                }
                                                                            }
                                                                            zBooleanValue2 = C2VD.A01.booleanValue();
                                                                        } else {
                                                                            zBooleanValue2 = bool3.booleanValue();
                                                                        }
                                                                    }
                                                                    this.A04 = zBooleanValue2 ? C1Y5.A02 : obj2;
                                                                    long j5 = c1ye.A00;
                                                                    if (Systrace.A0F(j5)) {
                                                                        C0CT.A00(j5, -1763805368);
                                                                    }
                                                                    if (this.A04 != obj2) {
                                                                        if (this.A05 != null) {
                                                                        }
                                                                    } else {
                                                                        atomicInteger.getAndIncrement();
                                                                        c1ye.A04("messaging.publicchats.takedowns.threadtimestamp.TakenDownThreadTimestampImplementation", "getTimestampString");
                                                                        try {
                                                                            try {
                                                                                C24750yX.A0G(threadSummary, 0);
                                                                                Integer num = threadSummary.A1T;
                                                                                strA00 = (num == null || num.intValue() != C2TG.A05.takedownState) ? null : "";
                                                                                if (!c0Kf.test(strA00)) {
                                                                                    long j6 = c1ye.A00;
                                                                                    if (Systrace.A0F(j6)) {
                                                                                        C0CT.A00(j6, 820237276);
                                                                                    }
                                                                                    if (this.A05 != null) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A02("messaging.publicchats.threadlist.invites.threadtimestamp.PublicChannelInviteThreadTimestampImplementation");
                                                                                        try {
                                                                                            try {
                                                                                                Boolean boolBZU3 = this.A0C.BZU("com.facebook.messaging.publicchats.plugins.threadlist.PublicchatsThreadlistKillSwitch");
                                                                                                if (boolBZU3 != null) {
                                                                                                    zA002 = boolBZU3.booleanValue();
                                                                                                } else {
                                                                                                    int i6 = C1Y5.A00;
                                                                                                    zA002 = (C2VE.A00 != i6 || (bool2 = C2VE.A01) == null) ? C2VE.A00(c1ye, atomicInteger, i6) : bool2.booleanValue();
                                                                                                }
                                                                                                this.A05 = zA002 ? C1Y5.A02 : obj2;
                                                                                                long j7 = c1ye.A00;
                                                                                                if (Systrace.A0F(j7)) {
                                                                                                    C0CT.A00(j7, -1763805368);
                                                                                                }
                                                                                                if (this.A05 != obj2) {
                                                                                                    if (this.A03 != null) {
                                                                                                    }
                                                                                                } else {
                                                                                                    atomicInteger.getAndIncrement();
                                                                                                    c1ye.A04("messaging.publicchats.threadlist.invites.threadtimestamp.PublicChannelInviteThreadTimestampImplementation", "getTimestampString");
                                                                                                    C24750yX.A0G(threadSummary, 0);
                                                                                                    strA00 = (C2TH.A09(threadSummary) && threadSummary.A2F) ? "" : null;
                                                                                                    if (!c0Kf.test(strA00)) {
                                                                                                        long j8 = c1ye.A00;
                                                                                                        if (Systrace.A0F(j8)) {
                                                                                                            C0CT.A00(j8, 820237276);
                                                                                                        }
                                                                                                        if (this.A03 != null) {
                                                                                                            atomicInteger.getAndIncrement();
                                                                                                            c1ye.A02("messaging.draftsnippet.threadtimestamp.DraftThreadListTimestamp");
                                                                                                            try {
                                                                                                                try {
                                                                                                                    Boolean boolBZU4 = this.A0C.BZU("com.facebook.messaging.draftsnippet.plugins.DraftsnippetKillSwitch");
                                                                                                                    if (boolBZU4 != null) {
                                                                                                                        zA00 = boolBZU4.booleanValue();
                                                                                                                    } else {
                                                                                                                        int i7 = C1Y5.A00;
                                                                                                                        zA00 = (C2PT.A00 != i7 || (bool = C2PT.A01) == null) ? C2PT.A00(c1ye, atomicInteger, i7) : bool.booleanValue();
                                                                                                                    }
                                                                                                                    if (zA00) {
                                                                                                                        this.A00 = new DraftThreadListTimestamp(this.A0B, this.A0A);
                                                                                                                        obj4 = C1Y5.A02;
                                                                                                                    } else {
                                                                                                                        obj4 = obj2;
                                                                                                                    }
                                                                                                                    this.A03 = obj4;
                                                                                                                    long j9 = c1ye.A00;
                                                                                                                    if (Systrace.A0F(j9)) {
                                                                                                                        C0CT.A00(j9, -1763805368);
                                                                                                                    }
                                                                                                                    if (this.A03 != obj2) {
                                                                                                                        if (A00()) {
                                                                                                                        }
                                                                                                                        if (this.A06 == null) {
                                                                                                                        }
                                                                                                                        if (this.A06 != obj2) {
                                                                                                                        }
                                                                                                                        return null;
                                                                                                                    }
                                                                                                                    atomicInteger.getAndIncrement();
                                                                                                                    c1ye.A04("messaging.draftsnippet.threadtimestamp.DraftThreadListTimestamp", "getTimestampString");
                                                                                                                    DraftThreadListTimestamp draftThreadListTimestamp = this.A00;
                                                                                                                    C24750yX.A0G(threadSummary, 0);
                                                                                                                    C2PV c2pv = (C2PV) draftThreadListTimestamp.A01.A00.get();
                                                                                                                    FbUserSession fbUserSession3 = draftThreadListTimestamp.A00;
                                                                                                                    if (c2pv.A01(fbUserSession3, threadSummary, false)) {
                                                                                                                        C2PV c2pv2 = (C2PV) AbstractC272018e.A05(67904);
                                                                                                                        C2PV.A00(fbUserSession3, threadSummary);
                                                                                                                        MessageDraft messageDraftA00 = C2PV.A00(fbUserSession3, threadSummary);
                                                                                                                        if (threadSummary.A0O <= 0 && messageDraftA00 != null) {
                                                                                                                            String str2 = messageDraftA00.A03;
                                                                                                                            C24750yX.A0C(str2);
                                                                                                                            if (!AbstractC18130li.A0Q(str2) && str2.length() >= 0) {
                                                                                                                                c2pv2.A00.A00.get();
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                    strA00 = null;
                                                                                                                    if (!c0Kf.test(null)) {
                                                                                                                        long j10 = c1ye.A00;
                                                                                                                        if (Systrace.A0F(j10)) {
                                                                                                                            C0CT.A00(j10, 820237276);
                                                                                                                        }
                                                                                                                        if (A00()) {
                                                                                                                            atomicInteger.getAndIncrement();
                                                                                                                            c1ye.A04("messaging.followup.timestamp.followuptimestamp.FollowupTimeStampImplementation", "getTimestampString");
                                                                                                                            FollowupTimeStampImplementation followupTimeStampImplementation = this.A08;
                                                                                                                            C24750yX.A0G(threadSummary, 0);
                                                                                                                            C2AT c2at = (C2AT) AbstractC29061Hl.A06(followupTimeStampImplementation.A00, 68239);
                                                                                                                            if (c2at.A0D(threadSummary)) {
                                                                                                                                strA00 = null;
                                                                                                                                if (c2at.A0D(threadSummary)) {
                                                                                                                                    ThreadKey threadKey = threadSummary.A0i;
                                                                                                                                    Map map = c2at.A05;
                                                                                                                                    Map map2 = (Map) map.get(C2AV.A03);
                                                                                                                                    if (!C24750yX.areEqual(threadKey, (map2 == null || (threadSummary3 = (ThreadSummary) map2.get(threadKey.A0z())) == null) ? null : threadSummary3.A0i)) {
                                                                                                                                        Map map3 = (Map) map.get(C2AV.A02);
                                                                                                                                        if (C24750yX.areEqual(threadKey, (map3 == null || (threadSummary2 = (ThreadSummary) map3.get(threadKey.A0z())) == null) ? null : threadSummary2.A0i) && C2AT.A09(threadSummary, c2at, false)) {
                                                                                                                                            C54022as c54022as = (C54022as) c2at.A0F.A00.get();
                                                                                                                                            EnumC54032at enumC54032at = EnumC54032at.FOLLOW_UP_RECEIVER;
                                                                                                                                            Map map4 = c54022as.A02;
                                                                                                                                            if (map4.get(threadKey) != enumC54032at) {
                                                                                                                                                C54022as.A01(enumC54032at, threadSummary, c54022as, 0, Integer.MIN_VALUE);
                                                                                                                                                map4.put(threadKey, enumC54032at);
                                                                                                                                            }
                                                                                                                                            resources = c2at.A06.getResources();
                                                                                                                                            C24750yX.A0C(resources);
                                                                                                                                            i = C0424R.string.mapbox_telemetryImproveMap;
                                                                                                                                            strA00 = resources.getString(i);
                                                                                                                                        }
                                                                                                                                    } else if (C2AT.A09(threadSummary, c2at, true)) {
                                                                                                                                        C54022as c54022as2 = (C54022as) c2at.A0F.A00.get();
                                                                                                                                        EnumC54032at enumC54032at2 = EnumC54032at.FOLLOW_UP;
                                                                                                                                        Map map5 = c54022as2.A02;
                                                                                                                                        if (map5.get(threadKey) != enumC54032at2) {
                                                                                                                                            C54022as.A01(enumC54032at2, threadSummary, c54022as2, 0, Integer.MIN_VALUE);
                                                                                                                                            map5.put(threadKey, enumC54032at2);
                                                                                                                                        }
                                                                                                                                        C2AT.A03(c2at);
                                                                                                                                        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342672492209164L);
                                                                                                                                        Context context2 = c2at.A06;
                                                                                                                                        if (zAc4) {
                                                                                                                                            resources = context2.getResources();
                                                                                                                                            C24750yX.A0C(resources);
                                                                                                                                            i = 2132032879;
                                                                                                                                            strA00 = resources.getString(i);
                                                                                                                                        } else {
                                                                                                                                            Resources resources2 = context2.getResources();
                                                                                                                                            C24750yX.A0C(resources2);
                                                                                                                                            String strA0U = ((C78543ks) c2at.A0G.A00.get()).A0U(C0RG.A0M, threadSummary.A0N);
                                                                                                                                            C24750yX.A0C(strA0U);
                                                                                                                                            strA00 = resources2.getString(2132032880, strA0U);
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                strA00 = null;
                                                                                                                            }
                                                                                                                            if (!c0Kf.test(strA00)) {
                                                                                                                                long j11 = c1ye.A00;
                                                                                                                                if (Systrace.A0F(j11)) {
                                                                                                                                    C0CT.A00(j11, 820237276);
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                        if (this.A06 == null) {
                                                                                                                            atomicInteger.getAndIncrement();
                                                                                                                            c1ye.A02("messaging.threadlist.messengerui.threadtimestamp.MessengerThreadListTimestamp");
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    Boolean boolBZU5 = this.A0C.BZU("com.facebook.messaging.threadlist.plugins.messengerui.ThreadlistMessengeruiKillSwitch");
                                                                                                                                    if (boolBZU5 != null) {
                                                                                                                                        zBooleanValue = boolBZU5.booleanValue();
                                                                                                                                    } else {
                                                                                                                                        int i8 = C1Y5.A00;
                                                                                                                                        Boolean boolA00 = C2QX.A00(i8);
                                                                                                                                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C2QX.A01(c1ye, atomicInteger, i8);
                                                                                                                                    }
                                                                                                                                    if (zBooleanValue) {
                                                                                                                                        this.A01 = new MessengerThreadListTimestamp(this.A0B, this.A0A);
                                                                                                                                        obj3 = C1Y5.A02;
                                                                                                                                    } else {
                                                                                                                                        obj3 = obj2;
                                                                                                                                    }
                                                                                                                                    this.A06 = obj3;
                                                                                                                                    long j12 = c1ye.A00;
                                                                                                                                    if (Systrace.A0F(j12)) {
                                                                                                                                        C0CT.A00(j12, -1763805368);
                                                                                                                                    }
                                                                                                                                } catch (Exception e2) {
                                                                                                                                    this.A06 = obj2;
                                                                                                                                    throw e2;
                                                                                                                                }
                                                                                                                            } finally {
                                                                                                                                th = th;
                                                                                                                                j2 = c1ye.A00;
                                                                                                                                if (!Systrace.A0F(j2)) {
                                                                                                                                }
                                                                                                                                i2 = -1763805368;
                                                                                                                                C0CT.A00(j2, i2);
                                                                                                                                throw th;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        if (this.A06 != obj2) {
                                                                                                                            atomicInteger.getAndIncrement();
                                                                                                                            c1ye.A04("messaging.threadlist.messengerui.threadtimestamp.MessengerThreadListTimestamp", "getTimestampString");
                                                                                                                            strA00 = this.A01.A00(threadSummary);
                                                                                                                            if (c0Kf.test(strA00)) {
                                                                                                                                j = c1ye.A00;
                                                                                                                                if (Systrace.A0F(j)) {
                                                                                                                                    C0CT.A00(j, 820237276);
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                C18P.A18(c1ye);
                                                                                                                            }
                                                                                                                        }
                                                                                                                        return null;
                                                                                                                    }
                                                                                                                } catch (Throwable th) {
                                                                                                                    th = th;
                                                                                                                    j2 = c1ye.A00;
                                                                                                                    if (!Systrace.A0F(j2)) {
                                                                                                                        throw th;
                                                                                                                    }
                                                                                                                    i2 = -1763805368;
                                                                                                                    C0CT.A00(j2, i2);
                                                                                                                    throw th;
                                                                                                                }
                                                                                                            } catch (Exception e3) {
                                                                                                                this.A03 = obj2;
                                                                                                                throw e3;
                                                                                                            }
                                                                                                        } else {
                                                                                                            if (this.A03 != obj2) {
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            } catch (Throwable th2) {
                                                                                                th = th2;
                                                                                                j2 = c1ye.A00;
                                                                                                if (!Systrace.A0F(j2)) {
                                                                                                    throw th;
                                                                                                }
                                                                                                i2 = -1763805368;
                                                                                                C0CT.A00(j2, i2);
                                                                                                throw th;
                                                                                            }
                                                                                        } catch (Exception e4) {
                                                                                            this.A05 = obj2;
                                                                                            throw e4;
                                                                                        }
                                                                                    } else {
                                                                                        if (this.A05 != obj2) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } finally {
                                                                                th = th;
                                                                                if (!zA0F) {
                                                                                }
                                                                                i2 = 820237276;
                                                                                C0CT.A00(j2, i2);
                                                                                throw th;
                                                                            }
                                                                        } catch (Exception e5) {
                                                                            throw e5;
                                                                        }
                                                                    }
                                                                } catch (Exception e6) {
                                                                    this.A04 = obj2;
                                                                    throw e6;
                                                                }
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                j2 = c1ye.A00;
                                                                if (!Systrace.A0F(j2)) {
                                                                    throw th;
                                                                }
                                                                i2 = -1763805368;
                                                                C0CT.A00(j2, i2);
                                                                throw th;
                                                            }
                                                        } else {
                                                            if (this.A04 != obj2) {
                                                            }
                                                        }
                                                    }
                                                    j = c1ye.A00;
                                                    if (Systrace.A0F(j)) {
                                                        C0CT.A00(j, 820237276);
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    j2 = c1ye.A00;
                                                    if (!Systrace.A0F(j2)) {
                                                        throw th;
                                                    }
                                                    i2 = 820237276;
                                                    C0CT.A00(j2, i2);
                                                    throw th;
                                                }
                                            } catch (Exception e7) {
                                                throw e7;
                                            }
                                        }
                                        return strA00;
                                    } catch (Exception e8) {
                                        this.A07 = C1Y5.A03;
                                        throw e8;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    j2 = c1ye.A00;
                                    if (!Systrace.A0F(j2)) {
                                        throw th;
                                    }
                                    i2 = -1763805368;
                                    C0CT.A00(j2, i2);
                                    throw th;
                                }
                                C0CT.A00(j2, i2);
                                throw th;
                            } finally {
                                c1ye.A00();
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:13:0x005d  */
                        @Override // p000X.InterfaceC90854Lx
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public C78553kt BJr(C0Kf c0Kf, ThreadSummary threadSummary) {
                            C78553kt c78553kt;
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0D;
                            c1ye.A05("messaging.threadlist.threadtimestamp.ThreadTimestampInterfaceSpec", "getTimestampTextConfig");
                            try {
                                if (A00()) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.followup.timestamp.followuptimestamp.FollowupTimeStampImplementation", "getTimestampTextConfig");
                                    try {
                                        try {
                                            FollowupTimeStampImplementation followupTimeStampImplementation = this.A08;
                                            C24750yX.A0G(threadSummary, 0);
                                            C2AT c2at = (C2AT) AbstractC29061Hl.A06(followupTimeStampImplementation.A00, 68239);
                                            if (c2at.A0D(threadSummary)) {
                                                Integer num = C0RG.A01;
                                                C2AT.A03(c2at);
                                                if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(2378185681705968653L)) {
                                                    boolean z = C24750yX.areEqual(threadSummary.A0i, c2at.A05.get(C2AV.A03));
                                                    c78553kt = new C78553kt(z, num);
                                                }
                                            } else {
                                                c78553kt = null;
                                            }
                                            if (c0Kf.test(c78553kt)) {
                                                long j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                                return c78553kt;
                                            }
                                            long j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                                return null;
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 745521661:
                if (str.equals("WorkchatInbox")) {
                    interfaceC90854Lx = new InterfaceC90854Lx(fbUserSession, context) { // from class: X.3PP
                        public final Context A00;
                        public final FbUserSession A01;
                        public final C4H2 A02 = C1Y9.A02;
                        public final C1YE A03 = C1YE.A01;

                        {
                            this.A00 = context;
                            this.A01 = fbUserSession;
                        }

                        @Override // p000X.InterfaceC90854Lx
                        public CharSequence BJq(C0Kf c0Kf, ThreadSummary threadSummary) {
                            C18N.A19();
                            C1YE c1ye = this.A03;
                            c1ye.A05("messaging.threadlist.threadtimestamp.ThreadTimestampInterfaceSpec", "getTimestampString");
                            c1ye.A00();
                            return null;
                        }

                        @Override // p000X.InterfaceC90854Lx
                        public C78553kt BJr(C0Kf c0Kf, ThreadSummary threadSummary) {
                            C18N.A19();
                            return C18P.A0Z(this.A03);
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 1487485112:
                if (str.equals("CommunityChannelList")) {
                    interfaceC90854Lx = new InterfaceC90854Lx(fbUserSession, context) { // from class: X.3PV
                        public CommunityChatThreadListTimestampImplementation A00;
                        public MessengerThreadListTimestamp A01;
                        public Object A02;
                        public Object A03;
                        public final Context A04;
                        public final FbUserSession A05;
                        public final C4H2 A06 = C1Y9.A02;
                        public final C1YE A07 = C1YE.A01;

                        {
                            this.A04 = context;
                            this.A05 = fbUserSession;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
                        /* JADX WARN: Removed duplicated region for block: B:25:0x005b A[Catch: all -> 0x0126, TRY_LEAVE, TryCatch #5 {all -> 0x0126, blocks: (B:3:0x000e, B:5:0x0013, B:9:0x0030, B:20:0x004f, B:17:0x0045, B:85:0x011e, B:86:0x0121, B:21:0x0052, B:25:0x005b, B:40:0x008c, B:75:0x0102, B:49:0x00a1, B:46:0x0098, B:50:0x00a4, B:52:0x00a9, B:65:0x00dc, B:62:0x00d0, B:66:0x00df, B:70:0x00e6, B:73:0x00fa, B:78:0x010c, B:82:0x0113, B:71:0x00ee, B:80:0x0111, B:6:0x001b, B:8:0x0023, B:11:0x0037, B:12:0x003b, B:10:0x0034, B:14:0x003f, B:15:0x0043, B:26:0x0063, B:28:0x006d, B:33:0x0078, B:35:0x007e, B:38:0x0086, B:44:0x0096, B:53:0x00b1, B:55:0x00b9, B:56:0x00c6, B:59:0x00cc, B:60:0x00ce), top: B:100:0x000e, inners: #1, #3, #6, #8 }] */
                        /* JADX WARN: Removed duplicated region for block: B:40:0x008c A[Catch: all -> 0x0126, TRY_ENTER, TryCatch #5 {all -> 0x0126, blocks: (B:3:0x000e, B:5:0x0013, B:9:0x0030, B:20:0x004f, B:17:0x0045, B:85:0x011e, B:86:0x0121, B:21:0x0052, B:25:0x005b, B:40:0x008c, B:75:0x0102, B:49:0x00a1, B:46:0x0098, B:50:0x00a4, B:52:0x00a9, B:65:0x00dc, B:62:0x00d0, B:66:0x00df, B:70:0x00e6, B:73:0x00fa, B:78:0x010c, B:82:0x0113, B:71:0x00ee, B:80:0x0111, B:6:0x001b, B:8:0x0023, B:11:0x0037, B:12:0x003b, B:10:0x0034, B:14:0x003f, B:15:0x0043, B:26:0x0063, B:28:0x006d, B:33:0x0078, B:35:0x007e, B:38:0x0086, B:44:0x0096, B:53:0x00b1, B:55:0x00b9, B:56:0x00c6, B:59:0x00cc, B:60:0x00ce), top: B:100:0x000e, inners: #1, #3, #6, #8 }] */
                        /* JADX WARN: Removed duplicated region for block: B:49:0x00a1 A[Catch: all -> 0x0126, TryCatch #5 {all -> 0x0126, blocks: (B:3:0x000e, B:5:0x0013, B:9:0x0030, B:20:0x004f, B:17:0x0045, B:85:0x011e, B:86:0x0121, B:21:0x0052, B:25:0x005b, B:40:0x008c, B:75:0x0102, B:49:0x00a1, B:46:0x0098, B:50:0x00a4, B:52:0x00a9, B:65:0x00dc, B:62:0x00d0, B:66:0x00df, B:70:0x00e6, B:73:0x00fa, B:78:0x010c, B:82:0x0113, B:71:0x00ee, B:80:0x0111, B:6:0x001b, B:8:0x0023, B:11:0x0037, B:12:0x003b, B:10:0x0034, B:14:0x003f, B:15:0x0043, B:26:0x0063, B:28:0x006d, B:33:0x0078, B:35:0x007e, B:38:0x0086, B:44:0x0096, B:53:0x00b1, B:55:0x00b9, B:56:0x00c6, B:59:0x00cc, B:60:0x00ce), top: B:100:0x000e, inners: #1, #3, #6, #8 }] */
                        /* JADX WARN: Removed duplicated region for block: B:52:0x00a9 A[Catch: all -> 0x0126, TRY_LEAVE, TryCatch #5 {all -> 0x0126, blocks: (B:3:0x000e, B:5:0x0013, B:9:0x0030, B:20:0x004f, B:17:0x0045, B:85:0x011e, B:86:0x0121, B:21:0x0052, B:25:0x005b, B:40:0x008c, B:75:0x0102, B:49:0x00a1, B:46:0x0098, B:50:0x00a4, B:52:0x00a9, B:65:0x00dc, B:62:0x00d0, B:66:0x00df, B:70:0x00e6, B:73:0x00fa, B:78:0x010c, B:82:0x0113, B:71:0x00ee, B:80:0x0111, B:6:0x001b, B:8:0x0023, B:11:0x0037, B:12:0x003b, B:10:0x0034, B:14:0x003f, B:15:0x0043, B:26:0x0063, B:28:0x006d, B:33:0x0078, B:35:0x007e, B:38:0x0086, B:44:0x0096, B:53:0x00b1, B:55:0x00b9, B:56:0x00c6, B:59:0x00cc, B:60:0x00ce), top: B:100:0x000e, inners: #1, #3, #6, #8 }] */
                        /* JADX WARN: Removed duplicated region for block: B:68:0x00e3  */
                        /* JADX WARN: Removed duplicated region for block: B:70:0x00e6 A[Catch: all -> 0x0126, TRY_LEAVE, TryCatch #5 {all -> 0x0126, blocks: (B:3:0x000e, B:5:0x0013, B:9:0x0030, B:20:0x004f, B:17:0x0045, B:85:0x011e, B:86:0x0121, B:21:0x0052, B:25:0x005b, B:40:0x008c, B:75:0x0102, B:49:0x00a1, B:46:0x0098, B:50:0x00a4, B:52:0x00a9, B:65:0x00dc, B:62:0x00d0, B:66:0x00df, B:70:0x00e6, B:73:0x00fa, B:78:0x010c, B:82:0x0113, B:71:0x00ee, B:80:0x0111, B:6:0x001b, B:8:0x0023, B:11:0x0037, B:12:0x003b, B:10:0x0034, B:14:0x003f, B:15:0x0043, B:26:0x0063, B:28:0x006d, B:33:0x0078, B:35:0x007e, B:38:0x0086, B:44:0x0096, B:53:0x00b1, B:55:0x00b9, B:56:0x00c6, B:59:0x00cc, B:60:0x00ce), top: B:100:0x000e, inners: #1, #3, #6, #8 }] */
                        @Override // p000X.InterfaceC90854Lx
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public CharSequence BJq(C0Kf c0Kf, ThreadSummary threadSummary) {
                            Object obj;
                            Object obj2;
                            long j;
                            boolean zA0F;
                            String strA00;
                            long j2;
                            Object obj3;
                            int i;
                            boolean z;
                            Object obj4;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A07;
                            c1ye.A05("messaging.threadlist.threadtimestamp.ThreadTimestampInterfaceSpec", "getTimestampString");
                            try {
                                if (this.A02 != null) {
                                    obj = this.A02;
                                    obj2 = C1Y5.A03;
                                    if (obj != obj2) {
                                    }
                                    if (this.A03 == null) {
                                    }
                                    if (this.A03 != obj2) {
                                    }
                                    return null;
                                }
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A02("messaging.communitymessaging.channellist.threadtimestamp.CommunityChatThreadListTimestampImplementation");
                                try {
                                    try {
                                        if (C18Q.A0e(this.A06, c1ye, atomicIntegerA15)) {
                                            FbUserSession fbUserSession2 = this.A05;
                                            C24750yX.A0G(fbUserSession2, 2);
                                            CommunityChatThreadListTimestampImplementation communityChatThreadListTimestampImplementation = new CommunityChatThreadListTimestampImplementation();
                                            communityChatThreadListTimestampImplementation.A00 = fbUserSession2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A00 = communityChatThreadListTimestampImplementation;
                                            obj4 = C1Y5.A02;
                                        } else {
                                            obj4 = C1Y5.A03;
                                        }
                                        this.A02 = obj4;
                                        C18P.A17(c1ye);
                                        obj = this.A02;
                                        obj2 = C1Y5.A03;
                                        if (obj != obj2) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.channellist.threadtimestamp.CommunityChatThreadListTimestampImplementation", "getTimestampString");
                                            try {
                                                try {
                                                    C24750yX.A0G(threadSummary, 0);
                                                    if (C2P5.A0H(threadSummary)) {
                                                        z = true;
                                                        if (!AbstractC52392Tx.A03(threadSummary)) {
                                                        }
                                                        strA00 = null;
                                                        if (!z && (AbstractC52392Tx.A03(threadSummary) || AbstractC52392Tx.A02(threadSummary))) {
                                                            strA00 = "";
                                                        }
                                                        if (!c0Kf.test(strA00)) {
                                                            j2 = c1ye.A00;
                                                            if (Systrace.A0F(j2)) {
                                                                C0CT.A00(j2, 820237276);
                                                            }
                                                            return strA00;
                                                        }
                                                        C18P.A18(c1ye);
                                                    }
                                                    z = false;
                                                    strA00 = null;
                                                    if (!z) {
                                                        strA00 = "";
                                                    }
                                                    if (!c0Kf.test(strA00)) {
                                                    }
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i = 820237276;
                                                C0CT.A00(j, i);
                                                throw th;
                                            }
                                        }
                                        if (this.A03 == null) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A02("messaging.threadlist.messengerui.threadtimestamp.MessengerThreadListTimestamp");
                                            try {
                                                try {
                                                    if (C18Q.A0g(this.A06, c1ye, atomicIntegerA15)) {
                                                        this.A01 = new MessengerThreadListTimestamp(this.A05, this.A04);
                                                        obj3 = C1Y5.A02;
                                                    } else {
                                                        obj3 = obj2;
                                                    }
                                                    this.A03 = obj3;
                                                    C18P.A17(c1ye);
                                                } finally {
                                                    th = th;
                                                    j = c1ye.A00;
                                                    if (!Systrace.A0F(j)) {
                                                    }
                                                    i = -1763805368;
                                                    C0CT.A00(j, i);
                                                    throw th;
                                                }
                                            } catch (Exception e2) {
                                                this.A03 = obj2;
                                                throw e2;
                                            }
                                        }
                                        if (this.A03 != obj2) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.threadlist.messengerui.threadtimestamp.MessengerThreadListTimestamp", "getTimestampString");
                                            try {
                                                try {
                                                    strA00 = this.A01.A00(threadSummary);
                                                    if (c0Kf.test(strA00)) {
                                                        j2 = c1ye.A00;
                                                        if (Systrace.A0F(j2)) {
                                                            C0CT.A00(j2, 820237276);
                                                        }
                                                        return strA00;
                                                    }
                                                    C18P.A18(c1ye);
                                                } catch (Exception e3) {
                                                    throw e3;
                                                }
                                            } finally {
                                                th = th;
                                                if (!zA0F) {
                                                }
                                                i = 820237276;
                                                C0CT.A00(j, i);
                                                throw th;
                                            }
                                        }
                                        return null;
                                    } catch (Exception e4) {
                                        this.A02 = C1Y5.A03;
                                        throw e4;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = -1763805368;
                                    C0CT.A00(j, i);
                                    throw th;
                                }
                                C0CT.A00(j, i);
                                throw th;
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC90854Lx
                        public C78553kt BJr(C0Kf c0Kf, ThreadSummary threadSummary) {
                            C18N.A19();
                            return C18P.A0Z(this.A07);
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 1659467487:
                if (str.equals("CommunitySubThreadList")) {
                    interfaceC90854Lx = new InterfaceC90854Lx(fbUserSession, context) { // from class: X.3PS
                        public MessengerThreadListTimestamp A00;
                        public Object A01;
                        public final Context A02;
                        public final FbUserSession A03;
                        public final C4H2 A04 = C1Y9.A02;
                        public final C1YE A05 = C1YE.A01;

                        {
                            this.A02 = context;
                            this.A03 = fbUserSession;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
                        /* JADX WARN: Removed duplicated region for block: B:23:0x0055 A[Catch: all -> 0x008a, TRY_LEAVE, TryCatch #2 {all -> 0x008a, blocks: (B:3:0x000e, B:5:0x0013, B:18:0x0049, B:15:0x003d, B:36:0x0082, B:37:0x0085, B:19:0x004c, B:23:0x0055, B:26:0x0069, B:29:0x0070, B:33:0x0077, B:24:0x005d, B:31:0x0075, B:6:0x001b, B:8:0x0023, B:9:0x0030, B:10:0x0033, B:12:0x0037, B:13:0x003b), top: B:46:0x000e, inners: #0, #4 }] */
                        @Override // p000X.InterfaceC90854Lx
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public CharSequence BJq(C0Kf c0Kf, ThreadSummary threadSummary) {
                            long j;
                            int i;
                            Object obj;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A05;
                            c1ye.A05("messaging.threadlist.threadtimestamp.ThreadTimestampInterfaceSpec", "getTimestampString");
                            try {
                                if (this.A01 != null) {
                                    if (this.A01 != C1Y5.A03) {
                                    }
                                    return null;
                                }
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A02("messaging.threadlist.messengerui.threadtimestamp.MessengerThreadListTimestamp");
                                try {
                                    try {
                                        if (C18Q.A0g(this.A04, c1ye, atomicIntegerA15)) {
                                            this.A00 = new MessengerThreadListTimestamp(this.A03, this.A02);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A01 = obj;
                                        C18P.A17(c1ye);
                                        if (this.A01 != C1Y5.A03) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.threadlist.messengerui.threadtimestamp.MessengerThreadListTimestamp", "getTimestampString");
                                            try {
                                                try {
                                                    String strA00 = this.A00.A00(threadSummary);
                                                    if (c0Kf.test(strA00)) {
                                                        C18P.A18(c1ye);
                                                        return strA00;
                                                    }
                                                    C18P.A18(c1ye);
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i = 820237276;
                                            }
                                        }
                                        return null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                    }
                                } catch (Exception e2) {
                                    this.A01 = C1Y5.A03;
                                    throw e2;
                                }
                                C0CT.A00(j, i);
                                throw th;
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC90854Lx
                        public C78553kt BJr(C0Kf c0Kf, ThreadSummary threadSummary) {
                            C18N.A19();
                            return C18P.A0Z(this.A05);
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 1753592634:
                if (str.equals("NFBOverflowFolder")) {
                    interfaceC90854Lx = new InterfaceC90854Lx(fbUserSession, context) { // from class: X.3PT
                        public MessengerThreadListTimestamp A00;
                        public Object A01;
                        public final Context A02;
                        public final FbUserSession A03;
                        public final C4H2 A04 = C1Y9.A02;
                        public final C1YE A05 = C1YE.A01;

                        {
                            this.A02 = context;
                            this.A03 = fbUserSession;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
                        /* JADX WARN: Removed duplicated region for block: B:23:0x0055 A[Catch: all -> 0x008a, TRY_LEAVE, TryCatch #2 {all -> 0x008a, blocks: (B:3:0x000e, B:5:0x0013, B:18:0x0049, B:15:0x003d, B:36:0x0082, B:37:0x0085, B:19:0x004c, B:23:0x0055, B:26:0x0069, B:29:0x0070, B:33:0x0077, B:24:0x005d, B:31:0x0075, B:6:0x001b, B:8:0x0023, B:9:0x0030, B:10:0x0033, B:12:0x0037, B:13:0x003b), top: B:46:0x000e, inners: #0, #4 }] */
                        @Override // p000X.InterfaceC90854Lx
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public CharSequence BJq(C0Kf c0Kf, ThreadSummary threadSummary) {
                            long j;
                            int i;
                            Object obj;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A05;
                            c1ye.A05("messaging.threadlist.threadtimestamp.ThreadTimestampInterfaceSpec", "getTimestampString");
                            try {
                                if (this.A01 != null) {
                                    if (this.A01 != C1Y5.A03) {
                                    }
                                    return null;
                                }
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A02("messaging.threadlist.messengerui.threadtimestamp.MessengerThreadListTimestamp");
                                try {
                                    try {
                                        if (C18Q.A0g(this.A04, c1ye, atomicIntegerA15)) {
                                            this.A00 = new MessengerThreadListTimestamp(this.A03, this.A02);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A01 = obj;
                                        C18P.A17(c1ye);
                                        if (this.A01 != C1Y5.A03) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.threadlist.messengerui.threadtimestamp.MessengerThreadListTimestamp", "getTimestampString");
                                            try {
                                                try {
                                                    String strA00 = this.A00.A00(threadSummary);
                                                    if (c0Kf.test(strA00)) {
                                                        C18P.A18(c1ye);
                                                        return strA00;
                                                    }
                                                    C18P.A18(c1ye);
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i = 820237276;
                                            }
                                        }
                                        return null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                    }
                                } catch (Exception e2) {
                                    this.A01 = C1Y5.A03;
                                    throw e2;
                                }
                                C0CT.A00(j, i);
                                throw th;
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC90854Lx
                        public C78553kt BJr(C0Kf c0Kf, ThreadSummary threadSummary) {
                            C18N.A19();
                            return C18P.A0Z(this.A05);
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            default:
                throw C18P.A0h(str);
        }
        this.A00 = interfaceC90854Lx;
    }
}
