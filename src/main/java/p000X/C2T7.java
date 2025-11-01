package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.takedowns.threadname.TakedownThreadNameImplementation;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadlist.plugins.core.threadname.standard.StandardThreadNameImplementation;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.2T7, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2T7 {
    public final C4CB A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public C2T7(final Context context, final FbUserSession fbUserSession, String str) {
        C4CB c4cb;
        switch (str.hashCode()) {
            case -1709177359:
                if (str.equals("CategoryChannelsManagement")) {
                    c4cb = new C4CB(fbUserSession, context) { // from class: X.3PG
                        public TakedownThreadNameImplementation A00;
                        public StandardThreadNameImplementation A01;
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

                        /* JADX WARN: Removed duplicated region for block: B:30:0x0069 A[Catch: all -> 0x0108, TRY_LEAVE, TryCatch #4 {all -> 0x0108, blocks: (B:3:0x000e, B:5:0x0012, B:27:0x0060, B:24:0x0057, B:76:0x0100, B:77:0x0103, B:28:0x0063, B:30:0x0069, B:33:0x007d, B:66:0x00e4, B:42:0x0092, B:39:0x0089, B:43:0x0095, B:45:0x0099, B:58:0x00c6, B:55:0x00ba, B:59:0x00c9, B:61:0x00cd, B:64:0x00dc, B:69:0x00ee, B:73:0x00f5, B:62:0x00d0, B:71:0x00f3, B:6:0x001c, B:8:0x0024, B:18:0x0042, B:19:0x004d, B:17:0x003f, B:9:0x0029, B:11:0x002f, B:13:0x0033, B:14:0x0038, B:21:0x0051, B:22:0x0055, B:31:0x0071, B:37:0x0087, B:46:0x009d, B:48:0x00a5, B:49:0x00b0, B:52:0x00b6, B:53:0x00b8), top: B:88:0x000e, inners: #1, #2, #3, #5 }] */
                        /* JADX WARN: Removed duplicated region for block: B:45:0x0099 A[Catch: all -> 0x0108, TRY_LEAVE, TryCatch #4 {all -> 0x0108, blocks: (B:3:0x000e, B:5:0x0012, B:27:0x0060, B:24:0x0057, B:76:0x0100, B:77:0x0103, B:28:0x0063, B:30:0x0069, B:33:0x007d, B:66:0x00e4, B:42:0x0092, B:39:0x0089, B:43:0x0095, B:45:0x0099, B:58:0x00c6, B:55:0x00ba, B:59:0x00c9, B:61:0x00cd, B:64:0x00dc, B:69:0x00ee, B:73:0x00f5, B:62:0x00d0, B:71:0x00f3, B:6:0x001c, B:8:0x0024, B:18:0x0042, B:19:0x004d, B:17:0x003f, B:9:0x0029, B:11:0x002f, B:13:0x0033, B:14:0x0038, B:21:0x0051, B:22:0x0055, B:31:0x0071, B:37:0x0087, B:46:0x009d, B:48:0x00a5, B:49:0x00b0, B:52:0x00b6, B:53:0x00b8), top: B:88:0x000e, inners: #1, #2, #3, #5 }] */
                        /* JADX WARN: Removed duplicated region for block: B:61:0x00cd A[Catch: all -> 0x0108, TRY_LEAVE, TryCatch #4 {all -> 0x0108, blocks: (B:3:0x000e, B:5:0x0012, B:27:0x0060, B:24:0x0057, B:76:0x0100, B:77:0x0103, B:28:0x0063, B:30:0x0069, B:33:0x007d, B:66:0x00e4, B:42:0x0092, B:39:0x0089, B:43:0x0095, B:45:0x0099, B:58:0x00c6, B:55:0x00ba, B:59:0x00c9, B:61:0x00cd, B:64:0x00dc, B:69:0x00ee, B:73:0x00f5, B:62:0x00d0, B:71:0x00f3, B:6:0x001c, B:8:0x0024, B:18:0x0042, B:19:0x004d, B:17:0x003f, B:9:0x0029, B:11:0x002f, B:13:0x0033, B:14:0x0038, B:21:0x0051, B:22:0x0055, B:31:0x0071, B:37:0x0087, B:46:0x009d, B:48:0x00a5, B:49:0x00b0, B:52:0x00b6, B:53:0x00b8), top: B:88:0x000e, inners: #1, #2, #3, #5 }] */
                        @Override // p000X.C4CB
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public C44K BJ3(C0Kf c0Kf, ThreadSummary threadSummary) {
                            Object obj;
                            Object obj2;
                            long j;
                            boolean zA0F;
                            C44K c44kA00;
                            long j2;
                            Object obj3;
                            int i;
                            boolean zA00;
                            Boolean bool;
                            Object obj4;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A07;
                            c1ye.A05("messaging.threadlist.threadname.ThreadNameInterfaceSpec", "getThreadName");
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
                                c1ye.A02("messaging.communitymessaging.takedowns.threadname.TakedownThreadNameImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A06.BZU("com.facebook.messaging.communitymessaging.plugins.takedowns.CommunitymessagingTakedownsKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i2 = C1Y5.A00;
                                            zA00 = (C2TE.A00 != i2 || (bool = C2TE.A01) == null) ? C2TE.A00(c1ye, atomicIntegerA15, i2) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A00 = new TakedownThreadNameImplementation(this.A04);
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
                                            c1ye.A04("messaging.communitymessaging.takedowns.threadname.TakedownThreadNameImplementation", "getThreadName");
                                            try {
                                                try {
                                                    c44kA00 = this.A00.A00(threadSummary);
                                                    if (c0Kf.test(c44kA00)) {
                                                        j2 = c1ye.A00;
                                                        if (Systrace.A0F(j2)) {
                                                            C0CT.A00(j2, 820237276);
                                                        }
                                                        return c44kA00;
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
                                                C0CT.A00(j, i);
                                                throw th;
                                            }
                                        }
                                        if (this.A03 == null) {
                                            try {
                                                try {
                                                    if (C18Q.A0d(this.A06, c1ye, C18P.A0m(c1ye, atomicIntegerA15), atomicIntegerA15)) {
                                                        this.A01 = new StandardThreadNameImplementation(this.A05);
                                                        obj3 = C1Y5.A02;
                                                    } else {
                                                        obj3 = obj2;
                                                    }
                                                    this.A03 = obj3;
                                                    C18P.A17(c1ye);
                                                } catch (Exception e2) {
                                                    this.A03 = obj2;
                                                    throw e2;
                                                }
                                            } finally {
                                                th = th;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                }
                                                i = -1763805368;
                                                C0CT.A00(j, i);
                                                throw th;
                                            }
                                        }
                                        if (this.A03 != obj2) {
                                            C18O.A1D(c1ye, atomicIntegerA15);
                                            try {
                                                try {
                                                    c44kA00 = this.A01.A00(threadSummary);
                                                    if (c0Kf.test(c44kA00)) {
                                                        j2 = c1ye.A00;
                                                        if (Systrace.A0F(j2)) {
                                                            C0CT.A00(j2, 820237276);
                                                        }
                                                        return c44kA00;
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
                                } catch (Exception e4) {
                                    this.A02 = C1Y5.A03;
                                    throw e4;
                                }
                                C0CT.A00(j, i);
                                throw th;
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -1499877767:
                if (str.equals("MarketplaceFolder")) {
                    c4cb = new C4CB(fbUserSession, context) { // from class: X.3PD
                        public StandardThreadNameImplementation A00;
                        public Object A01;
                        public final Context A02;
                        public final FbUserSession A03;
                        public final C4H2 A04 = C1Y9.A02;
                        public final C1YE A05 = C1YE.A01;

                        {
                            this.A02 = context;
                            this.A03 = fbUserSession;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:21:0x004b A[Catch: all -> 0x007b, TRY_LEAVE, TryCatch #4 {all -> 0x007b, blocks: (B:3:0x000e, B:5:0x0012, B:18:0x0042, B:15:0x0036, B:34:0x0073, B:35:0x0076, B:19:0x0045, B:21:0x004b, B:24:0x005a, B:27:0x0061, B:31:0x0068, B:6:0x0016, B:8:0x001e, B:9:0x0029, B:10:0x002c, B:12:0x0030, B:13:0x0034, B:22:0x004e, B:29:0x0066), top: B:46:0x000e, inners: #1, #2 }] */
                        @Override // p000X.C4CB
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public C44K BJ3(C0Kf c0Kf, ThreadSummary threadSummary) {
                            long j;
                            int i;
                            Object obj;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A05;
                            c1ye.A05("messaging.threadlist.threadname.ThreadNameInterfaceSpec", "getThreadName");
                            try {
                                if (this.A01 != null) {
                                    if (this.A01 != C1Y5.A03) {
                                    }
                                    return null;
                                }
                                try {
                                    try {
                                        if (C18Q.A0d(this.A04, c1ye, C18P.A0m(c1ye, atomicIntegerA15), atomicIntegerA15)) {
                                            this.A00 = new StandardThreadNameImplementation(this.A03);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A01 = obj;
                                        C18P.A17(c1ye);
                                        if (this.A01 != C1Y5.A03) {
                                            C18O.A1D(c1ye, atomicIntegerA15);
                                            try {
                                                try {
                                                    C52342Tr c52342TrA00 = this.A00.A00(threadSummary);
                                                    if (c0Kf.test(c52342TrA00)) {
                                                        C18P.A18(c1ye);
                                                        return c52342TrA00;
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
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -1284039920:
                if (str.equals("ArchivedFolder")) {
                    c4cb = new C4CB(fbUserSession, context) { // from class: X.3PA
                        public StandardThreadNameImplementation A00;
                        public Object A01;
                        public final Context A02;
                        public final FbUserSession A03;
                        public final C4H2 A04 = C1Y9.A02;
                        public final C1YE A05 = C1YE.A01;

                        {
                            this.A02 = context;
                            this.A03 = fbUserSession;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:21:0x004b A[Catch: all -> 0x007b, TRY_LEAVE, TryCatch #4 {all -> 0x007b, blocks: (B:3:0x000e, B:5:0x0012, B:18:0x0042, B:15:0x0036, B:34:0x0073, B:35:0x0076, B:19:0x0045, B:21:0x004b, B:24:0x005a, B:27:0x0061, B:31:0x0068, B:6:0x0016, B:8:0x001e, B:9:0x0029, B:10:0x002c, B:12:0x0030, B:13:0x0034, B:22:0x004e, B:29:0x0066), top: B:46:0x000e, inners: #1, #2 }] */
                        @Override // p000X.C4CB
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public C44K BJ3(C0Kf c0Kf, ThreadSummary threadSummary) {
                            long j;
                            int i;
                            Object obj;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A05;
                            c1ye.A05("messaging.threadlist.threadname.ThreadNameInterfaceSpec", "getThreadName");
                            try {
                                if (this.A01 != null) {
                                    if (this.A01 != C1Y5.A03) {
                                    }
                                    return null;
                                }
                                try {
                                    try {
                                        if (C18Q.A0d(this.A04, c1ye, C18P.A0m(c1ye, atomicIntegerA15), atomicIntegerA15)) {
                                            this.A00 = new StandardThreadNameImplementation(this.A03);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A01 = obj;
                                        C18P.A17(c1ye);
                                        if (this.A01 != C1Y5.A03) {
                                            C18O.A1D(c1ye, atomicIntegerA15);
                                            try {
                                                try {
                                                    C52342Tr c52342TrA00 = this.A00.A00(threadSummary);
                                                    if (c0Kf.test(c52342TrA00)) {
                                                        C18P.A18(c1ye);
                                                        return c52342TrA00;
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
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -924061313:
                if (str.equals("BubblesInbox")) {
                    c4cb = new C4CB(fbUserSession, context) { // from class: X.3PB
                        public StandardThreadNameImplementation A00;
                        public Object A01;
                        public final Context A02;
                        public final FbUserSession A03;
                        public final C4H2 A04 = C1Y9.A02;
                        public final C1YE A05 = C1YE.A01;

                        {
                            this.A02 = context;
                            this.A03 = fbUserSession;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:21:0x004b A[Catch: all -> 0x007b, TRY_LEAVE, TryCatch #4 {all -> 0x007b, blocks: (B:3:0x000e, B:5:0x0012, B:18:0x0042, B:15:0x0036, B:34:0x0073, B:35:0x0076, B:19:0x0045, B:21:0x004b, B:24:0x005a, B:27:0x0061, B:31:0x0068, B:6:0x0016, B:8:0x001e, B:9:0x0029, B:10:0x002c, B:12:0x0030, B:13:0x0034, B:22:0x004e, B:29:0x0066), top: B:46:0x000e, inners: #1, #2 }] */
                        @Override // p000X.C4CB
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public C44K BJ3(C0Kf c0Kf, ThreadSummary threadSummary) {
                            long j;
                            int i;
                            Object obj;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A05;
                            c1ye.A05("messaging.threadlist.threadname.ThreadNameInterfaceSpec", "getThreadName");
                            try {
                                if (this.A01 != null) {
                                    if (this.A01 != C1Y5.A03) {
                                    }
                                    return null;
                                }
                                try {
                                    try {
                                        if (C18Q.A0d(this.A04, c1ye, C18P.A0m(c1ye, atomicIntegerA15), atomicIntegerA15)) {
                                            this.A00 = new StandardThreadNameImplementation(this.A03);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A01 = obj;
                                        C18P.A17(c1ye);
                                        if (this.A01 != C1Y5.A03) {
                                            C18O.A1D(c1ye, atomicIntegerA15);
                                            try {
                                                try {
                                                    C52342Tr c52342TrA00 = this.A00.A00(threadSummary);
                                                    if (c0Kf.test(c52342TrA00)) {
                                                        C18P.A18(c1ye);
                                                        return c52342TrA00;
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
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -590969653:
                if (str.equals("MessageRequests")) {
                    c4cb = new C4CB(fbUserSession, context) { // from class: X.2yM
                        public StandardThreadNameImplementation A00;
                        public Object A01;
                        public final Context A02;
                        public final FbUserSession A03;
                        public final C4H2 A04 = C1Y9.A02;
                        public final C1YE A05 = C1YE.A01;

                        {
                            this.A02 = context;
                            this.A03 = fbUserSession;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:21:0x004b A[Catch: all -> 0x007b, TRY_LEAVE, TryCatch #4 {all -> 0x007b, blocks: (B:3:0x000e, B:5:0x0012, B:18:0x0042, B:15:0x0036, B:34:0x0073, B:35:0x0076, B:19:0x0045, B:21:0x004b, B:24:0x005a, B:27:0x0061, B:31:0x0068, B:6:0x0016, B:8:0x001e, B:9:0x0029, B:10:0x002c, B:12:0x0030, B:13:0x0034, B:22:0x004e, B:29:0x0066), top: B:46:0x000e, inners: #1, #2 }] */
                        @Override // p000X.C4CB
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public C44K BJ3(C0Kf c0Kf, ThreadSummary threadSummary) {
                            long j;
                            int i;
                            Object obj;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A05;
                            c1ye.A05("messaging.threadlist.threadname.ThreadNameInterfaceSpec", "getThreadName");
                            try {
                                if (this.A01 != null) {
                                    if (this.A01 != C1Y5.A03) {
                                    }
                                    return null;
                                }
                                try {
                                    try {
                                        if (C18Q.A0d(this.A04, c1ye, C18P.A0m(c1ye, atomicIntegerA15), atomicIntegerA15)) {
                                            this.A00 = new StandardThreadNameImplementation(this.A03);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A01 = obj;
                                        C18P.A17(c1ye);
                                        if (this.A01 != C1Y5.A03) {
                                            C18O.A1D(c1ye, atomicIntegerA15);
                                            try {
                                                try {
                                                    C52342Tr c52342TrA00 = this.A00.A00(threadSummary);
                                                    if (c0Kf.test(c52342TrA00)) {
                                                        C18P.A18(c1ye);
                                                        return c52342TrA00;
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
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -555589379:
                if (str.equals("SupportFolder")) {
                    c4cb = new C4CB(fbUserSession, context) { // from class: X.3PF
                        public StandardThreadNameImplementation A00;
                        public Object A01;
                        public final Context A02;
                        public final FbUserSession A03;
                        public final C4H2 A04 = C1Y9.A02;
                        public final C1YE A05 = C1YE.A01;

                        {
                            this.A02 = context;
                            this.A03 = fbUserSession;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:21:0x004b A[Catch: all -> 0x007b, TRY_LEAVE, TryCatch #4 {all -> 0x007b, blocks: (B:3:0x000e, B:5:0x0012, B:18:0x0042, B:15:0x0036, B:34:0x0073, B:35:0x0076, B:19:0x0045, B:21:0x004b, B:24:0x005a, B:27:0x0061, B:31:0x0068, B:6:0x0016, B:8:0x001e, B:9:0x0029, B:10:0x002c, B:12:0x0030, B:13:0x0034, B:22:0x004e, B:29:0x0066), top: B:46:0x000e, inners: #1, #2 }] */
                        @Override // p000X.C4CB
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public C44K BJ3(C0Kf c0Kf, ThreadSummary threadSummary) {
                            long j;
                            int i;
                            Object obj;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A05;
                            c1ye.A05("messaging.threadlist.threadname.ThreadNameInterfaceSpec", "getThreadName");
                            try {
                                if (this.A01 != null) {
                                    if (this.A01 != C1Y5.A03) {
                                    }
                                    return null;
                                }
                                try {
                                    try {
                                        if (C18Q.A0d(this.A04, c1ye, C18P.A0m(c1ye, atomicIntegerA15), atomicIntegerA15)) {
                                            this.A00 = new StandardThreadNameImplementation(this.A03);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A01 = obj;
                                        C18P.A17(c1ye);
                                        if (this.A01 != C1Y5.A03) {
                                            C18O.A1D(c1ye, atomicIntegerA15);
                                            try {
                                                try {
                                                    C52342Tr c52342TrA00 = this.A00.A00(threadSummary);
                                                    if (c0Kf.test(c52342TrA00)) {
                                                        C18P.A18(c1ye);
                                                        return c52342TrA00;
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
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 70791782:
                if (str.equals("Inbox")) {
                    c4cb = new C4CB(fbUserSession, context) { // from class: X.2T8
                        public TakedownThreadNameImplementation A00;
                        public StandardThreadNameImplementation A01;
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

                        /* JADX WARN: Removed duplicated region for block: B:32:0x0076 A[Catch: all -> 0x0151, TRY_LEAVE, TryCatch #0 {all -> 0x0151, blocks: (B:3:0x000f, B:5:0x0013, B:27:0x0062, B:29:0x006a, B:24:0x0058, B:89:0x0149, B:90:0x014c, B:30:0x0070, B:32:0x0076, B:35:0x008a, B:79:0x012d, B:44:0x00a1, B:46:0x00a9, B:41:0x0097, B:47:0x00af, B:49:0x00b3, B:69:0x00ff, B:71:0x0107, B:66:0x00f3, B:72:0x010d, B:74:0x0111, B:77:0x0125, B:82:0x0137, B:86:0x013e, B:50:0x00bd, B:52:0x00c5, B:60:0x00e0, B:61:0x00eb, B:53:0x00ca, B:55:0x00d2, B:56:0x00d7, B:63:0x00ef, B:64:0x00f1, B:33:0x007e, B:39:0x0095, B:6:0x001d, B:8:0x0025, B:18:0x0043, B:19:0x004e, B:17:0x0040, B:9:0x002a, B:11:0x0030, B:13:0x0034, B:14:0x0039, B:21:0x0052, B:22:0x0056, B:75:0x0119, B:84:0x013c), top: B:96:0x000f, inners: #1, #4, #5, #7 }] */
                        /* JADX WARN: Removed duplicated region for block: B:49:0x00b3 A[Catch: all -> 0x0151, TRY_LEAVE, TryCatch #0 {all -> 0x0151, blocks: (B:3:0x000f, B:5:0x0013, B:27:0x0062, B:29:0x006a, B:24:0x0058, B:89:0x0149, B:90:0x014c, B:30:0x0070, B:32:0x0076, B:35:0x008a, B:79:0x012d, B:44:0x00a1, B:46:0x00a9, B:41:0x0097, B:47:0x00af, B:49:0x00b3, B:69:0x00ff, B:71:0x0107, B:66:0x00f3, B:72:0x010d, B:74:0x0111, B:77:0x0125, B:82:0x0137, B:86:0x013e, B:50:0x00bd, B:52:0x00c5, B:60:0x00e0, B:61:0x00eb, B:53:0x00ca, B:55:0x00d2, B:56:0x00d7, B:63:0x00ef, B:64:0x00f1, B:33:0x007e, B:39:0x0095, B:6:0x001d, B:8:0x0025, B:18:0x0043, B:19:0x004e, B:17:0x0040, B:9:0x002a, B:11:0x0030, B:13:0x0034, B:14:0x0039, B:21:0x0052, B:22:0x0056, B:75:0x0119, B:84:0x013c), top: B:96:0x000f, inners: #1, #4, #5, #7 }] */
                        /* JADX WARN: Removed duplicated region for block: B:74:0x0111 A[Catch: all -> 0x0151, TRY_LEAVE, TryCatch #0 {all -> 0x0151, blocks: (B:3:0x000f, B:5:0x0013, B:27:0x0062, B:29:0x006a, B:24:0x0058, B:89:0x0149, B:90:0x014c, B:30:0x0070, B:32:0x0076, B:35:0x008a, B:79:0x012d, B:44:0x00a1, B:46:0x00a9, B:41:0x0097, B:47:0x00af, B:49:0x00b3, B:69:0x00ff, B:71:0x0107, B:66:0x00f3, B:72:0x010d, B:74:0x0111, B:77:0x0125, B:82:0x0137, B:86:0x013e, B:50:0x00bd, B:52:0x00c5, B:60:0x00e0, B:61:0x00eb, B:53:0x00ca, B:55:0x00d2, B:56:0x00d7, B:63:0x00ef, B:64:0x00f1, B:33:0x007e, B:39:0x0095, B:6:0x001d, B:8:0x0025, B:18:0x0043, B:19:0x004e, B:17:0x0040, B:9:0x002a, B:11:0x0030, B:13:0x0034, B:14:0x0039, B:21:0x0052, B:22:0x0056, B:75:0x0119, B:84:0x013c), top: B:96:0x000f, inners: #1, #4, #5, #7 }] */
                        @Override // p000X.C4CB
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public C44K BJ3(C0Kf c0Kf, ThreadSummary threadSummary) {
                            Object obj;
                            Object obj2;
                            long j;
                            boolean zA0F;
                            C44K c44kA00;
                            long j2;
                            boolean zBooleanValue;
                            Object obj3;
                            int i;
                            boolean zA00;
                            Boolean bool;
                            Object obj4;
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A07;
                            c1ye.A05("messaging.threadlist.threadname.ThreadNameInterfaceSpec", "getThreadName");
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
                                atomicInteger.getAndIncrement();
                                c1ye.A02("messaging.communitymessaging.takedowns.threadname.TakedownThreadNameImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A06.BZU("com.facebook.messaging.communitymessaging.plugins.takedowns.CommunitymessagingTakedownsKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i2 = C1Y5.A00;
                                            zA00 = (C2TE.A00 != i2 || (bool = C2TE.A01) == null) ? C2TE.A00(c1ye, atomicInteger, i2) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A00 = new TakedownThreadNameImplementation(this.A04);
                                            obj4 = C1Y5.A02;
                                        } else {
                                            obj4 = C1Y5.A03;
                                        }
                                        this.A02 = obj4;
                                        long j3 = c1ye.A00;
                                        if (Systrace.A0F(j3)) {
                                            C0CT.A00(j3, -1763805368);
                                        }
                                        obj = this.A02;
                                        obj2 = C1Y5.A03;
                                        if (obj != obj2) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.takedowns.threadname.TakedownThreadNameImplementation", "getThreadName");
                                            try {
                                                try {
                                                    c44kA00 = this.A00.A00(threadSummary);
                                                    if (c0Kf.test(c44kA00)) {
                                                        j2 = c1ye.A00;
                                                        if (Systrace.A0F(j2)) {
                                                            C0CT.A00(j2, 820237276);
                                                        }
                                                        return c44kA00;
                                                    }
                                                    long j4 = c1ye.A00;
                                                    if (Systrace.A0F(j4)) {
                                                        C0CT.A00(j4, 820237276);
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
                                            atomicInteger.getAndIncrement();
                                            c1ye.A02("messaging.threadlist.core.threadname.standard.StandardThreadNameImplementation");
                                            try {
                                                try {
                                                    Boolean boolBZU2 = this.A06.BZU("com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch");
                                                    if (boolBZU2 != null) {
                                                        zBooleanValue = boolBZU2.booleanValue();
                                                    } else {
                                                        int i3 = C1Y5.A00;
                                                        Boolean boolA00 = AbstractC37031io.A00(i3);
                                                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC37031io.A01(c1ye, atomicInteger, i3);
                                                    }
                                                    if (zBooleanValue) {
                                                        this.A01 = new StandardThreadNameImplementation(this.A05);
                                                        obj3 = C1Y5.A02;
                                                    } else {
                                                        obj3 = obj2;
                                                    }
                                                    this.A03 = obj3;
                                                    long j5 = c1ye.A00;
                                                    if (Systrace.A0F(j5)) {
                                                        C0CT.A00(j5, -1763805368);
                                                    }
                                                } catch (Exception e2) {
                                                    this.A03 = obj2;
                                                    throw e2;
                                                }
                                            } finally {
                                                th = th;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                }
                                                i = -1763805368;
                                                C0CT.A00(j, i);
                                                throw th;
                                            }
                                        }
                                        if (this.A03 != obj2) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.threadlist.core.threadname.standard.StandardThreadNameImplementation", "getThreadName");
                                            try {
                                                try {
                                                    c44kA00 = this.A01.A00(threadSummary);
                                                    if (c0Kf.test(c44kA00)) {
                                                        j2 = c1ye.A00;
                                                        if (Systrace.A0F(j2)) {
                                                            C0CT.A00(j2, 820237276);
                                                        }
                                                        return c44kA00;
                                                    }
                                                    C18P.A18(c1ye);
                                                } finally {
                                                    th = th;
                                                    if (!zA0F) {
                                                    }
                                                    i = 820237276;
                                                    C0CT.A00(j, i);
                                                    throw th;
                                                }
                                            } catch (Exception e3) {
                                                throw e3;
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
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 1487485112:
                if (str.equals("CommunityChannelList")) {
                    c4cb = new C4CB(fbUserSession, context) { // from class: X.3PH
                        public TakedownThreadNameImplementation A00;
                        public StandardThreadNameImplementation A01;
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

                        /* JADX WARN: Removed duplicated region for block: B:30:0x0069 A[Catch: all -> 0x0108, TRY_LEAVE, TryCatch #4 {all -> 0x0108, blocks: (B:3:0x000e, B:5:0x0012, B:27:0x0060, B:24:0x0057, B:76:0x0100, B:77:0x0103, B:28:0x0063, B:30:0x0069, B:33:0x007d, B:66:0x00e4, B:42:0x0092, B:39:0x0089, B:43:0x0095, B:45:0x0099, B:58:0x00c6, B:55:0x00ba, B:59:0x00c9, B:61:0x00cd, B:64:0x00dc, B:69:0x00ee, B:73:0x00f5, B:62:0x00d0, B:71:0x00f3, B:6:0x001c, B:8:0x0024, B:18:0x0042, B:19:0x004d, B:17:0x003f, B:9:0x0029, B:11:0x002f, B:13:0x0033, B:14:0x0038, B:21:0x0051, B:22:0x0055, B:31:0x0071, B:37:0x0087, B:46:0x009d, B:48:0x00a5, B:49:0x00b0, B:52:0x00b6, B:53:0x00b8), top: B:88:0x000e, inners: #1, #2, #3, #5 }] */
                        /* JADX WARN: Removed duplicated region for block: B:45:0x0099 A[Catch: all -> 0x0108, TRY_LEAVE, TryCatch #4 {all -> 0x0108, blocks: (B:3:0x000e, B:5:0x0012, B:27:0x0060, B:24:0x0057, B:76:0x0100, B:77:0x0103, B:28:0x0063, B:30:0x0069, B:33:0x007d, B:66:0x00e4, B:42:0x0092, B:39:0x0089, B:43:0x0095, B:45:0x0099, B:58:0x00c6, B:55:0x00ba, B:59:0x00c9, B:61:0x00cd, B:64:0x00dc, B:69:0x00ee, B:73:0x00f5, B:62:0x00d0, B:71:0x00f3, B:6:0x001c, B:8:0x0024, B:18:0x0042, B:19:0x004d, B:17:0x003f, B:9:0x0029, B:11:0x002f, B:13:0x0033, B:14:0x0038, B:21:0x0051, B:22:0x0055, B:31:0x0071, B:37:0x0087, B:46:0x009d, B:48:0x00a5, B:49:0x00b0, B:52:0x00b6, B:53:0x00b8), top: B:88:0x000e, inners: #1, #2, #3, #5 }] */
                        /* JADX WARN: Removed duplicated region for block: B:61:0x00cd A[Catch: all -> 0x0108, TRY_LEAVE, TryCatch #4 {all -> 0x0108, blocks: (B:3:0x000e, B:5:0x0012, B:27:0x0060, B:24:0x0057, B:76:0x0100, B:77:0x0103, B:28:0x0063, B:30:0x0069, B:33:0x007d, B:66:0x00e4, B:42:0x0092, B:39:0x0089, B:43:0x0095, B:45:0x0099, B:58:0x00c6, B:55:0x00ba, B:59:0x00c9, B:61:0x00cd, B:64:0x00dc, B:69:0x00ee, B:73:0x00f5, B:62:0x00d0, B:71:0x00f3, B:6:0x001c, B:8:0x0024, B:18:0x0042, B:19:0x004d, B:17:0x003f, B:9:0x0029, B:11:0x002f, B:13:0x0033, B:14:0x0038, B:21:0x0051, B:22:0x0055, B:31:0x0071, B:37:0x0087, B:46:0x009d, B:48:0x00a5, B:49:0x00b0, B:52:0x00b6, B:53:0x00b8), top: B:88:0x000e, inners: #1, #2, #3, #5 }] */
                        @Override // p000X.C4CB
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public C44K BJ3(C0Kf c0Kf, ThreadSummary threadSummary) {
                            Object obj;
                            Object obj2;
                            long j;
                            boolean zA0F;
                            C44K c44kA00;
                            long j2;
                            Object obj3;
                            int i;
                            boolean zA00;
                            Boolean bool;
                            Object obj4;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A07;
                            c1ye.A05("messaging.threadlist.threadname.ThreadNameInterfaceSpec", "getThreadName");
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
                                c1ye.A02("messaging.communitymessaging.takedowns.threadname.TakedownThreadNameImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A06.BZU("com.facebook.messaging.communitymessaging.plugins.takedowns.CommunitymessagingTakedownsKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i2 = C1Y5.A00;
                                            zA00 = (C2TE.A00 != i2 || (bool = C2TE.A01) == null) ? C2TE.A00(c1ye, atomicIntegerA15, i2) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A00 = new TakedownThreadNameImplementation(this.A04);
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
                                            c1ye.A04("messaging.communitymessaging.takedowns.threadname.TakedownThreadNameImplementation", "getThreadName");
                                            try {
                                                try {
                                                    c44kA00 = this.A00.A00(threadSummary);
                                                    if (c0Kf.test(c44kA00)) {
                                                        j2 = c1ye.A00;
                                                        if (Systrace.A0F(j2)) {
                                                            C0CT.A00(j2, 820237276);
                                                        }
                                                        return c44kA00;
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
                                                C0CT.A00(j, i);
                                                throw th;
                                            }
                                        }
                                        if (this.A03 == null) {
                                            try {
                                                try {
                                                    if (C18Q.A0d(this.A06, c1ye, C18P.A0m(c1ye, atomicIntegerA15), atomicIntegerA15)) {
                                                        this.A01 = new StandardThreadNameImplementation(this.A05);
                                                        obj3 = C1Y5.A02;
                                                    } else {
                                                        obj3 = obj2;
                                                    }
                                                    this.A03 = obj3;
                                                    C18P.A17(c1ye);
                                                } catch (Exception e2) {
                                                    this.A03 = obj2;
                                                    throw e2;
                                                }
                                            } finally {
                                                th = th;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                }
                                                i = -1763805368;
                                                C0CT.A00(j, i);
                                                throw th;
                                            }
                                        }
                                        if (this.A03 != obj2) {
                                            C18O.A1D(c1ye, atomicIntegerA15);
                                            try {
                                                try {
                                                    c44kA00 = this.A01.A00(threadSummary);
                                                    if (c0Kf.test(c44kA00)) {
                                                        j2 = c1ye.A00;
                                                        if (Systrace.A0F(j2)) {
                                                            C0CT.A00(j2, 820237276);
                                                        }
                                                        return c44kA00;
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
                                } catch (Exception e4) {
                                    this.A02 = C1Y5.A03;
                                    throw e4;
                                }
                                C0CT.A00(j, i);
                                throw th;
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 1659467487:
                if (str.equals("CommunitySubThreadList")) {
                    c4cb = new C4CB(fbUserSession, context) { // from class: X.3PC
                        public StandardThreadNameImplementation A00;
                        public Object A01;
                        public final Context A02;
                        public final FbUserSession A03;
                        public final C4H2 A04 = C1Y9.A02;
                        public final C1YE A05 = C1YE.A01;

                        {
                            this.A02 = context;
                            this.A03 = fbUserSession;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:21:0x004b A[Catch: all -> 0x007b, TRY_LEAVE, TryCatch #4 {all -> 0x007b, blocks: (B:3:0x000e, B:5:0x0012, B:18:0x0042, B:15:0x0036, B:34:0x0073, B:35:0x0076, B:19:0x0045, B:21:0x004b, B:24:0x005a, B:27:0x0061, B:31:0x0068, B:6:0x0016, B:8:0x001e, B:9:0x0029, B:10:0x002c, B:12:0x0030, B:13:0x0034, B:22:0x004e, B:29:0x0066), top: B:46:0x000e, inners: #1, #2 }] */
                        @Override // p000X.C4CB
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public C44K BJ3(C0Kf c0Kf, ThreadSummary threadSummary) {
                            long j;
                            int i;
                            Object obj;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A05;
                            c1ye.A05("messaging.threadlist.threadname.ThreadNameInterfaceSpec", "getThreadName");
                            try {
                                if (this.A01 != null) {
                                    if (this.A01 != C1Y5.A03) {
                                    }
                                    return null;
                                }
                                try {
                                    try {
                                        if (C18Q.A0d(this.A04, c1ye, C18P.A0m(c1ye, atomicIntegerA15), atomicIntegerA15)) {
                                            this.A00 = new StandardThreadNameImplementation(this.A03);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A01 = obj;
                                        C18P.A17(c1ye);
                                        if (this.A01 != C1Y5.A03) {
                                            C18O.A1D(c1ye, atomicIntegerA15);
                                            try {
                                                try {
                                                    C52342Tr c52342TrA00 = this.A00.A00(threadSummary);
                                                    if (c0Kf.test(c52342TrA00)) {
                                                        C18P.A18(c1ye);
                                                        return c52342TrA00;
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
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 1753592634:
                if (str.equals("NFBOverflowFolder")) {
                    c4cb = new C4CB(fbUserSession, context) { // from class: X.3PE
                        public StandardThreadNameImplementation A00;
                        public Object A01;
                        public final Context A02;
                        public final FbUserSession A03;
                        public final C4H2 A04 = C1Y9.A02;
                        public final C1YE A05 = C1YE.A01;

                        {
                            this.A02 = context;
                            this.A03 = fbUserSession;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:21:0x004b A[Catch: all -> 0x007b, TRY_LEAVE, TryCatch #4 {all -> 0x007b, blocks: (B:3:0x000e, B:5:0x0012, B:18:0x0042, B:15:0x0036, B:34:0x0073, B:35:0x0076, B:19:0x0045, B:21:0x004b, B:24:0x005a, B:27:0x0061, B:31:0x0068, B:6:0x0016, B:8:0x001e, B:9:0x0029, B:10:0x002c, B:12:0x0030, B:13:0x0034, B:22:0x004e, B:29:0x0066), top: B:46:0x000e, inners: #1, #2 }] */
                        @Override // p000X.C4CB
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public C44K BJ3(C0Kf c0Kf, ThreadSummary threadSummary) {
                            long j;
                            int i;
                            Object obj;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A05;
                            c1ye.A05("messaging.threadlist.threadname.ThreadNameInterfaceSpec", "getThreadName");
                            try {
                                if (this.A01 != null) {
                                    if (this.A01 != C1Y5.A03) {
                                    }
                                    return null;
                                }
                                try {
                                    try {
                                        if (C18Q.A0d(this.A04, c1ye, C18P.A0m(c1ye, atomicIntegerA15), atomicIntegerA15)) {
                                            this.A00 = new StandardThreadNameImplementation(this.A03);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A01 = obj;
                                        C18P.A17(c1ye);
                                        if (this.A01 != C1Y5.A03) {
                                            C18O.A1D(c1ye, atomicIntegerA15);
                                            try {
                                                try {
                                                    C52342Tr c52342TrA00 = this.A00.A00(threadSummary);
                                                    if (c0Kf.test(c52342TrA00)) {
                                                        C18P.A18(c1ye);
                                                        return c52342TrA00;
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
                    };
                    break;
                }
                throw C18P.A0h(str);
            default:
                throw C18P.A0h(str);
        }
        this.A00 = c4cb;
    }
}
