package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.followup.plugins.metadataloader.followup.InboxFollowupsMetadataLoader;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.inbox.TasMetadataLoader;
import com.facebook.messaging.threadlist.unread.data.plugins.dataloader.RichContextMetadataLoader;
import com.facebook.messaging.typingindicator.plugins.metadataloader.inbox.TypingIndicatorMetadataLoader;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.1jF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C37281jF {
    public InboxFollowupsMetadataLoader A00;
    public TasMetadataLoader A01;
    public RichContextMetadataLoader A02;
    public TypingIndicatorMetadataLoader A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public final Context A09;
    public final FbUserSession A0A;
    public final InterfaceC89254Ef A0C;
    public final C4H2 A0B = C1Y9.A02;
    public final C1YE A08 = C1YE.A01;

    public C37281jF(Context context, FbUserSession fbUserSession, InterfaceC89254Ef interfaceC89254Ef) {
        this.A09 = context;
        this.A0A = fbUserSession;
        this.A0C = interfaceC89254Ef;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.3UW] */
    public static InboxFollowupsMetadataLoader A00(Context context, FbUserSession fbUserSession, InterfaceC89254Ef interfaceC89254Ef) {
        AnonymousClass289 anonymousClass289 = InboxFollowupsMetadataLoader.A07;
        C18P.A1J(interfaceC89254Ef, context);
        final InboxFollowupsMetadataLoader inboxFollowupsMetadataLoader = new InboxFollowupsMetadataLoader();
        inboxFollowupsMetadataLoader.A05 = interfaceC89254Ef;
        inboxFollowupsMetadataLoader.A01 = fbUserSession;
        inboxFollowupsMetadataLoader.A00 = context;
        inboxFollowupsMetadataLoader.A03 = AbstractC29061Hl.A02(fbUserSession, 68239);
        inboxFollowupsMetadataLoader.A02 = C273518x.A00(68544);
        inboxFollowupsMetadataLoader.A06 = C18N.A10();
        inboxFollowupsMetadataLoader.A04 = new AnonymousClass499() { // from class: X.3UW
            @Override // p000X.AnonymousClass499
            public AnonymousClass289 Auy() {
                return InboxFollowupsMetadataLoader.A07;
            }

            @Override // p000X.AnonymousClass499
            public /* bridge */ /* synthetic */ C4BY B07(ThreadSummary threadSummary) {
                AnonymousClass288 anonymousClass288;
                C24750yX.A0G(threadSummary, 0);
                String strA0z = threadSummary.A0i.A0z();
                C24750yX.A0C(strA0z);
                InboxFollowupsMetadataLoader inboxFollowupsMetadataLoader2 = inboxFollowupsMetadataLoader;
                AnonymousClass289 anonymousClass2892 = InboxFollowupsMetadataLoader.A07;
                Map map = inboxFollowupsMetadataLoader2.A06;
                Map mapA12 = C18N.A12(C2AV.A03, map);
                if (mapA12 == null || !mapA12.containsKey(strA0z)) {
                    Map mapA122 = C18N.A12(C2AV.A02, map);
                    if (mapA122 == null || !mapA122.containsKey(strA0z)) {
                        return null;
                    }
                    anonymousClass288 = new AnonymousClass288();
                    anonymousClass288.A00 = false;
                } else {
                    anonymousClass288 = new AnonymousClass288();
                    anonymousClass288.A00 = true;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return anonymousClass288;
            }
        };
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return inboxFollowupsMetadataLoader;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007c A[Catch: Exception -> 0x0088, all -> 0x008e, TryCatch #1 {Exception -> 0x0088, blocks: (B:5:0x0013, B:7:0x001b, B:21:0x0050, B:23:0x006f, B:25:0x007e, B:24:0x007c, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:19:0x0048, B:16:0x0035, B:18:0x0045, B:29:0x0084, B:30:0x0087), top: B:45:0x0013, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(C37281jF c37281jF) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c37281jF.A04 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c37281jF.A08;
            c1ye.A02("messaging.followup.metadataloader.followup.InboxFollowupsMetadataLoader");
            try {
                try {
                    Boolean boolBZU = c37281jF.A0B.BZU("com.facebook.messaging.followup.plugins.metadataloader.FollowupMetadataloaderKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AnonymousClass286.A00;
                        if (i2 != i || (bool = AnonymousClass286.A01) == null) {
                            if (AnonymousClass286.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.followup.metadataloader.FollowupMetadataloaderKillSwitch");
                                try {
                                    try {
                                        AnonymousClass286.A01 = true;
                                        AnonymousClass286.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AnonymousClass286.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = c37281jF.A0A;
                        AnonymousClass289 anonymousClass289 = InboxFollowupsMetadataLoader.A07;
                        C24750yX.A0G(fbUserSession, 0);
                        C272118f.A01(68545);
                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342672492405774L)) {
                            c37281jF.A00 = A00(c37281jF.A09, fbUserSession, c37281jF.A0C);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c37281jF.A04 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e2) {
                    c37281jF.A04 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c37281jF.A04 != C1Y5.A03;
    }

    public static boolean A02(C37281jF c37281jF) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c37281jF.A05 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c37281jF.A08;
            c1ye.A02("messaging.nativepagereply.biimthreadactionsystem.inbox.TasMetadataLoader");
            try {
                try {
                    Boolean boolBZU = c37281jF.A0B.BZU("com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.ThreadActionSystemKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AnonymousClass283.A00 != i || (bool = AnonymousClass283.A01) == null) ? AnonymousClass283.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c37281jF.A01 = new TasMetadataLoader(c37281jF.A09, c37281jF.A0A, c37281jF.A0C);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c37281jF.A05 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c37281jF.A05 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c37281jF.A05 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0079 A[Catch: Exception -> 0x0085, all -> 0x008b, TryCatch #3 {Exception -> 0x0085, blocks: (B:5:0x0013, B:7:0x001b, B:21:0x0050, B:23:0x006d, B:25:0x007b, B:24:0x0079, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:19:0x0048, B:16:0x0035, B:18:0x0045, B:29:0x0081, B:30:0x0084), top: B:46:0x0013, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A03(C37281jF c37281jF) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c37281jF.A06 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c37281jF.A08;
            c1ye.A02("messaging.threadlist.unread.data.dataloader.RichContextMetadataLoader");
            try {
                try {
                    Boolean boolBZU = c37281jF.A0B.BZU("com.facebook.messaging.threadlist.unread.data.plugins.ThreadlistUnreadDataKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = C28A.A00;
                        if (i2 != i || (bool = C28A.A01) == null) {
                            if (C28A.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.threadlist.unread.data.ThreadlistUnreadDataKillSwitch");
                                try {
                                    try {
                                        C28A.A01 = true;
                                        C28A.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = C28A.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = c37281jF.A0A;
                        C24750yX.A0G(fbUserSession, 0);
                        AbstractC272018e.A05(68259);
                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340331735421700L)) {
                            c37281jF.A02 = new RichContextMetadataLoader(fbUserSession, c37281jF.A0C);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c37281jF.A06 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e2) {
                    c37281jF.A06 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c37281jF.A06 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007b A[Catch: Exception -> 0x0087, all -> 0x008d, TryCatch #2 {Exception -> 0x0087, blocks: (B:5:0x0013, B:7:0x001b, B:21:0x0050, B:23:0x006d, B:25:0x007d, B:24:0x007b, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:19:0x0048, B:16:0x0035, B:18:0x0045, B:29:0x0083, B:30:0x0086), top: B:47:0x0013, outer: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A04(C37281jF c37281jF) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c37281jF.A07 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c37281jF.A08;
            c1ye.A02("messaging.typingindicator.metadataloader.inbox.TypingIndicatorMetadataLoader");
            try {
                try {
                    Boolean boolBZU = c37281jF.A0B.BZU("com.facebook.messaging.typingindicator.plugins.metadataloader.TypingindicatorMetadataloaderKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AnonymousClass284.A00;
                        if (i2 != i || (bool = AnonymousClass284.A01) == null) {
                            if (AnonymousClass284.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.typingindicator.metadataloader.TypingindicatorMetadataloaderKillSwitch");
                                try {
                                    try {
                                        AnonymousClass284.A01 = true;
                                        AnonymousClass284.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AnonymousClass284.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = c37281jF.A0A;
                        C24750yX.A0G(fbUserSession, 0);
                        AbstractC272018e.A05(68266);
                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340993159993616L)) {
                            c37281jF.A03 = new TypingIndicatorMetadataLoader(c37281jF.A09, fbUserSession, c37281jF.A0C);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c37281jF.A07 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e2) {
                    c37281jF.A07 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c37281jF.A07 != C1Y5.A03;
    }
}
