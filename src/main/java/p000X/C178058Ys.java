package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.plugins.core.montagereplydecorationsupplier.MontageReplyDecorationSupplier;
import com.facebook.messaging.threadview.plugins.timestamp.timestampdecorationsupplier.TimestampDecorationSupplier;
import com.facebook.messaging.threadview.plugins.unreaditem.unreaddividerdecorationsupplier.UnreadDividerDecorationSupplier;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.UserKey;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8Ys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C178058Ys {
    public final InterfaceC21934Act A00;

    public C178058Ys(final Context context, final FbUserSession fbUserSession, final Message message, final Message message2, final Message message3, final C181248fy c181248fy, final C181298g4 c181298g4, final InterfaceC22329Ajq interfaceC22329Ajq, String str) {
        InterfaceC21934Act interfaceC21934Act;
        if (str.equals("Trailing")) {
            interfaceC21934Act = new InterfaceC21934Act(context, fbUserSession, message, message2, message3, c181248fy, c181298g4, interfaceC22329Ajq) { // from class: X.8Yz
                public Object A01;
                public final Context A02;
                public final FbUserSession A03;
                public final Message A05;
                public final Message A06;
                public final Message A07;
                public final C181248fy A09;
                public final C181298g4 A0A;
                public final InterfaceC22329Ajq A0B;
                public final C4H2 A04 = C1Y9.A02;
                public int A00 = -1;
                public final C1YE A08 = C1YE.A01;

                {
                    this.A02 = context;
                    this.A03 = fbUserSession;
                    this.A07 = message;
                    this.A05 = message2;
                    this.A06 = message3;
                    this.A0B = interfaceC22329Ajq;
                    this.A09 = c181248fy;
                    this.A0A = c181298g4;
                }

                /* JADX WARN: Removed duplicated region for block: B:27:0x0082 A[Catch: Exception -> 0x00ce, all -> 0x00d4, TryCatch #0 {Exception -> 0x00ce, blocks: (B:5:0x0013, B:7:0x001b, B:21:0x0050, B:23:0x0074, B:25:0x0078, B:33:0x0096, B:35:0x009a, B:38:0x00a8, B:41:0x00b1, B:43:0x00c2, B:28:0x0084, B:50:0x00cd, B:27:0x0082, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:19:0x0048, B:16:0x0035, B:18:0x0045, B:49:0x00ca), top: B:64:0x0013, outer: #1 }] */
                /* JADX WARN: Removed duplicated region for block: B:59:0x00e1  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private boolean A00() {
                    boolean zBooleanValue;
                    Boolean bool;
                    Object obj;
                    long j;
                    if (this.A01 == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A08;
                        c1ye.A02("messaging.threadview.readreceipts.deliveryandreadreceiptsdecorationsupplier.DeliveryAndReadReceiptsDecorationSupplier");
                        try {
                            try {
                                Boolean boolBZU = this.A04.BZU("com.facebook.messaging.threadview.plugins.readreceipts.ThreadviewReadreceiptsKillSwitch");
                                if (boolBZU != null) {
                                    zBooleanValue = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    int i2 = C8Z0.A00;
                                    if (i2 != i || (bool = C8Z0.A01) == null) {
                                        if (C8Z0.A01 == null || i2 != i) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A03("messaging.threadview.readreceipts.ThreadviewReadreceiptsKillSwitch");
                                            try {
                                                try {
                                                    C8Z0.A01 = true;
                                                    C8Z0.A00 = i;
                                                    c1ye.A01();
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } catch (Throwable th) {
                                                c1ye.A01();
                                                throw th;
                                            }
                                        }
                                        zBooleanValue = C8Z0.A01.booleanValue();
                                    } else {
                                        zBooleanValue = bool.booleanValue();
                                    }
                                }
                                if (zBooleanValue) {
                                    Message message4 = this.A05;
                                    InterfaceC22329Ajq interfaceC22329Ajq2 = this.A0B;
                                    C181248fy c181248fy2 = this.A09;
                                    C181298g4 c181298g42 = this.A0A;
                                    FbUserSession fbUserSession2 = this.A03;
                                    C24750yX.A0G(message4, 0);
                                    C24750yX.A0G(c181248fy2, 2);
                                    C24750yX.A0G(c181298g42, 3);
                                    C24750yX.A0G(fbUserSession2, 4);
                                    AbstractC272018e.A05(66109);
                                    boolean z = c181248fy2.A0E;
                                    if (!z && (interfaceC22329Ajq2 instanceof C181488gO) && C8ZE.A00(((C181488gO) interfaceC22329Ajq2).A0F)) {
                                        obj = C1Y5.A03;
                                        this.A01 = obj;
                                        j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                        }
                                    } else {
                                        try {
                                            if (z) {
                                                C272118f.A01(67706);
                                            } else {
                                                C272118f.A01(67706);
                                                if ((message4 != c181298g42.A01 || c181248fy2.A03.A0i.A1L() || !((C181398gE) C272118f.A01(66800)).A00(c181248fy2)) && c181298g42.A0D.containsKey(new C8YB(message4.A1f, message4.A1q))) {
                                                    obj = C1Y5.A02;
                                                    this.A01 = obj;
                                                    j = c1ye.A00;
                                                    if (Systrace.A0F(j)) {
                                                        C0CT.A00(j, -1763805368);
                                                    }
                                                }
                                            }
                                            obj = C1Y5.A03;
                                            this.A01 = obj;
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                this.A01 = C1Y5.A03;
                                throw e2;
                            }
                        } catch (Throwable th3) {
                            C18P.A17(c1ye);
                            throw th3;
                        }
                    }
                    return this.A01 != C1Y5.A03;
                }

                @Override // p000X.InterfaceC21934Act
                public ArrayList ALg() {
                    C8WP c8wp;
                    UserKey userKey;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = this.A08;
                    c1ye.A05("messaging.threadview.messagelist.decorationrow.DecorationRowInterfaceSpec", "createRow");
                    try {
                        int i = this.A00;
                        if (i == -1) {
                            i = A00() ? 1 : 0;
                            this.A00 = i;
                        }
                        ArrayList arrayList = new ArrayList(i);
                        if (A00()) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.threadview.readreceipts.deliveryandreadreceiptsdecorationsupplier.DeliveryAndReadReceiptsDecorationSupplier", "createRow");
                            try {
                                try {
                                    FbUserSession fbUserSession2 = this.A03;
                                    Message message4 = this.A05;
                                    C181248fy c181248fy2 = this.A09;
                                    C181298g4 c181298g42 = this.A0A;
                                    C24750yX.A0G(fbUserSession2, 0);
                                    C24750yX.A0G(message4, 1);
                                    C24750yX.A0G(c181248fy2, 2);
                                    C24750yX.A0G(c181298g42, 3);
                                    String str2 = ((FbUserSessionImpl) fbUserSession2).A00;
                                    C8YC c8yc = (C8YC) c181298g42.A0D.get(new C8YB(message4.A1f, message4.A1q));
                                    ParticipantInfo participantInfo = message4.A0L;
                                    boolean zAreEqual = C24750yX.areEqual((participantInfo == null || (userKey = participantInfo.A0G) == null) ? null : userKey.f3830id, str2);
                                    ThreadSummary threadSummary = c181248fy2.A03;
                                    boolean z = c181248fy2.A0E;
                                    C24750yX.A0G(threadSummary, 2);
                                    ThreadKey threadKey = threadSummary.A0i;
                                    C24750yX.A0C(threadKey);
                                    C24750yX.A0F(c8yc);
                                    Integer num = c8yc.A03;
                                    if (num.intValue() != 0) {
                                        c8wp = new C8WP(message4, num == C0RG.A01 ? c8yc.A01 : null, C8WO.A08, null, 0, -1L, zAreEqual, z);
                                    } else {
                                        boolean zA0q = ThreadKey.A0q(threadKey);
                                        Integer num2 = C0RG.A00;
                                        if (zA0q) {
                                            c8wp = new C8WP(message4, null, C8WO.A06, num == num2 ? c8yc.A02 : null, 0, c8yc.A00, zAreEqual, z);
                                        } else {
                                            c8wp = new C8WP(message4, null, C8WO.A04, num == num2 ? c8yc.A02 : null, threadSummary.A1B.size(), -1L, zAreEqual, z);
                                        }
                                    }
                                    arrayList.add(c8wp);
                                    long j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, 820237276);
                                    }
                                } catch (Throwable th) {
                                    C18P.A18(c1ye);
                                    throw th;
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        }
                        while (true) {
                            int size = arrayList.size();
                            int i2 = this.A00;
                            if (i2 == -1) {
                                i2 = A00() ? 1 : 0;
                                this.A00 = i2;
                            }
                            if (size >= i2) {
                                return arrayList;
                            }
                            arrayList.add(null);
                        }
                    } finally {
                        c1ye.A00();
                    }
                }
            };
        } else {
            if (!str.equals("Leading")) {
                throw C18P.A0h(str);
            }
            interfaceC21934Act = new InterfaceC21934Act(context, fbUserSession, message, message2, message3, c181248fy, c181298g4, interfaceC22329Ajq) { // from class: X.8Yt
                public TimestampDecorationSupplier A01;
                public UnreadDividerDecorationSupplier A02;
                public Object A03;
                public Object A04;
                public Object A05;
                public final Context A06;
                public final FbUserSession A07;
                public final Message A09;
                public final Message A0A;
                public final Message A0B;
                public final C181248fy A0D;
                public final C181298g4 A0E;
                public final InterfaceC22329Ajq A0F;
                public final C4H2 A08 = C1Y9.A02;
                public int A00 = -1;
                public final C1YE A0C = C1YE.A01;

                {
                    this.A06 = context;
                    this.A07 = fbUserSession;
                    this.A0B = message;
                    this.A09 = message2;
                    this.A0A = message3;
                    this.A0F = interfaceC22329Ajq;
                    this.A0D = c181248fy;
                    this.A0E = c181298g4;
                }

                public static final long A00(C181248fy c181248fy2) {
                    C28051Cd c28051Cd;
                    String strValueOf;
                    ThreadSummary threadSummary = c181248fy2.A03;
                    if (threadSummary != null) {
                        ThreadKey threadKey = threadSummary.A0i;
                        if (threadKey != null && (strValueOf = String.valueOf(threadKey.A0w())) != null) {
                            C28051Cd c28051Cd2 = C1DM.A5F;
                            C4JC c4jcA06 = C1DM.A46.A06(Uri.encode(strValueOf)).A06("/last_opened_thread_timestamp_ms");
                            C24750yX.A0C(c4jcA06);
                            c28051Cd = (C28051Cd) c4jcA06;
                        }
                        return threadSummary.A0C;
                    }
                    c28051Cd = null;
                    if (c28051Cd != null) {
                        return ((FbSharedPreferences) UnreadDividerDecorationSupplier.A02.A00.get()).AxM(c28051Cd, 0L);
                    }
                    if (threadSummary == null) {
                        return 0L;
                    }
                    return threadSummary.A0C;
                }

                private boolean A01() {
                    boolean zA00;
                    Boolean bool;
                    if (this.A03 == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A0C;
                        c1ye.A02("messaging.montage.core.montagereplydecorationsupplier.MontageReplyDecorationSupplier");
                        try {
                            try {
                                Boolean boolBZU = this.A08.BZU("com.facebook.messaging.montage.plugins.core.MontageCoreKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (AbstractC178078Yv.A00 != i || (bool = AbstractC178078Yv.A01) == null) ? AbstractC178078Yv.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                }
                                if (zA00) {
                                    C24750yX.A0G(this.A09, 2);
                                    C272118f.A01(67424);
                                }
                                this.A03 = C1Y5.A03;
                                long j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, -1763805368);
                                }
                            } catch (Exception e) {
                                this.A03 = C1Y5.A03;
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A03 != C1Y5.A03;
                }

                /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
                /* JADX WARN: Removed duplicated region for block: B:20:0x0057 A[Catch: Exception -> 0x006c, all -> 0x0072, TryCatch #1 {Exception -> 0x006c, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x0050, B:21:0x005a, B:23:0x0060, B:24:0x0069, B:20:0x0057, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:38:0x0013, outer: #0 }] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private boolean A02() {
                    boolean zA00;
                    Boolean bool;
                    Object obj;
                    if (this.A04 == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A0C;
                        c1ye.A02("messaging.threadview.timestamp.timestampdecorationsupplier.TimestampDecorationSupplier");
                        try {
                            try {
                                Boolean boolBZU = this.A08.BZU("com.facebook.messaging.threadview.plugins.timestamp.ThreadviewTimestampKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (AbstractC181348g9.A00 != i || (bool = AbstractC181348g9.A01) == null) ? AbstractC181348g9.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                }
                                if (zA00) {
                                    Message message4 = this.A0B;
                                    Message message5 = this.A09;
                                    C181248fy c181248fy2 = this.A0D;
                                    FbUserSession fbUserSession2 = this.A07;
                                    C24750yX.A0G(message5, 1);
                                    C24750yX.A0G(c181248fy2, 2);
                                    C24750yX.A0G(fbUserSession2, 4);
                                    AbstractC29061Hl.A06(fbUserSession2, 68326);
                                    if (message4 == null) {
                                        boolean z = c181248fy2.A0F;
                                        if (C181358gA.A01(message5, message4, z)) {
                                            this.A01 = new TimestampDecorationSupplier();
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A04 = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                this.A04 = C1Y5.A03;
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A04 != C1Y5.A03;
                }

                /* JADX WARN: Removed duplicated region for block: B:31:0x00a0 A[Catch: Exception -> 0x00af, all -> 0x00b5, TryCatch #0 {Exception -> 0x00af, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x004a, B:19:0x004e, B:21:0x0058, B:23:0x0072, B:24:0x0084, B:26:0x008e, B:29:0x009a, B:33:0x00a5, B:32:0x00a2, B:31:0x00a0, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:47:0x0013, outer: #1 }] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private boolean A03() {
                    boolean zA00;
                    Boolean bool;
                    Object obj;
                    ThreadKey threadKey;
                    String strValueOf;
                    if (this.A05 == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A0C;
                        c1ye.A02("messaging.threadview.unreaditem.unreaddividerdecorationsupplier.UnreadDividerDecorationSupplier");
                        try {
                            try {
                                Boolean boolBZU = this.A08.BZU("com.facebook.messaging.threadview.plugins.unreaditem.ThreadviewUnreaditemKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (AbstractC178088Yw.A00 != i || (bool = AbstractC178088Yw.A01) == null) ? AbstractC178088Yw.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                }
                                if (zA00) {
                                    FbUserSession fbUserSession2 = this.A07;
                                    Message message4 = this.A0B;
                                    Message message5 = this.A09;
                                    C181248fy c181248fy2 = this.A0D;
                                    C24750yX.A0G(message5, 2);
                                    C24750yX.A0G(c181248fy2, 3);
                                    ThreadSummary threadSummary = c181248fy2.A03;
                                    Boolean boolValueOf = null;
                                    if (threadSummary != null && (threadKey = threadSummary.A0i) != null && (strValueOf = String.valueOf(threadKey.A0w())) != null) {
                                        C28051Cd c28051Cd = C1DM.A5F;
                                        C4JC c4jcA06 = C1DM.A46.A06(Uri.encode(strValueOf)).A06("/has_unread_messages");
                                        C24750yX.A0C(c4jcA06);
                                        C28051Cd c28051Cd2 = (C28051Cd) c4jcA06;
                                        if (c28051Cd2 != null) {
                                            boolValueOf = Boolean.valueOf(((FbSharedPreferences) UnreadDividerDecorationSupplier.A02.A00.get()).Ac7(c28051Cd2, false));
                                        }
                                    }
                                    if (C24750yX.areEqual(boolValueOf, true)) {
                                        long jA00 = A00(c181248fy2);
                                        if (jA00 >= message5.A05 || (message4 != null && jA00 < message4.A05)) {
                                            obj = C1Y5.A03;
                                        } else {
                                            this.A02 = new UnreadDividerDecorationSupplier(fbUserSession2);
                                            obj = C1Y5.A02;
                                        }
                                        this.A05 = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                this.A05 = C1Y5.A03;
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A05 != C1Y5.A03;
                }

                @Override // p000X.InterfaceC21934Act
                public ArrayList ALg() {
                    long j;
                    boolean zA0F;
                    C8WQ c8wq;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = this.A0C;
                    c1ye.A05("messaging.threadview.messagelist.decorationrow.DecorationRowInterfaceSpec", "createRow");
                    try {
                        int i = this.A00;
                        if (i == -1) {
                            i = A02() ? 1 : 0;
                            if (A01()) {
                                i++;
                            }
                            if (A03()) {
                                i++;
                            }
                            this.A00 = i;
                        }
                        ArrayList arrayList = new ArrayList(i);
                        try {
                            if (A02()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.threadview.timestamp.timestampdecorationsupplier.TimestampDecorationSupplier", "createRow");
                                try {
                                    TimestampDecorationSupplier timestampDecorationSupplier = this.A01;
                                    Message message4 = this.A09;
                                    C24750yX.A0G(message4, 0);
                                    long jNow = ((InterfaceC17960lN) timestampDecorationSupplier.A00.A00.get()).now();
                                    long jA00 = message4.A05;
                                    if (jNow - jA00 <= 1800000) {
                                        jA00 = C2A7.A00(message4);
                                    }
                                    arrayList.add(new C178098Yy(jA00));
                                    long j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            if (A01()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.montage.core.montagereplydecorationsupplier.MontageReplyDecorationSupplier", "createRow");
                                try {
                                    try {
                                        arrayList.add(MontageReplyDecorationSupplier.A00(this.A07, this.A09, this.A0D, this.A0E, this.A0F));
                                        C18P.A18(c1ye);
                                    } catch (Exception e2) {
                                        throw e2;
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
                            if (A03()) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.threadview.unreaditem.unreaddividerdecorationsupplier.UnreadDividerDecorationSupplier", "createRow");
                                UnreadDividerDecorationSupplier unreadDividerDecorationSupplier = this.A02;
                                C181248fy c181248fy2 = this.A0D;
                                C24750yX.A0G(c181248fy2, 0);
                                long jA002 = A00(c181248fy2);
                                ThreadKey threadKey = c181248fy2.A03.A0i;
                                C24750yX.A0C(threadKey);
                                List list = c181248fy2.A0A;
                                if (list.isEmpty()) {
                                    c8wq = new C8WQ(0, 0L);
                                } else {
                                    Object c186298pl = new C186298pl(threadKey, 1, jA002);
                                    AbstractC29061Hl.A06(unreadDividerDecorationSupplier.A01, 68535);
                                    long jAxI = ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72621239778017755L);
                                    InterfaceC50553OYf interfaceC50553OYfA02 = unreadDividerDecorationSupplier.A00;
                                    if (interfaceC50553OYfA02 == null) {
                                        C31701Wa c31701Wa = new C31701Wa();
                                        c31701Wa.A05(jAxI, TimeUnit.MILLISECONDS);
                                        interfaceC50553OYfA02 = c31701Wa.A02();
                                        unreadDividerDecorationSupplier.A00 = interfaceC50553OYfA02;
                                    }
                                    if (interfaceC50553OYfA02 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    c8wq = (C8WQ) interfaceC50553OYfA02.AsH(c186298pl);
                                    if (c8wq == null) {
                                        long j3 = 0;
                                        int size = 0;
                                        for (Message message5 : AbstractC12100Xa.A0k(list)) {
                                            if (message5.A05 <= jA002) {
                                                break;
                                            }
                                            j3++;
                                            String str2 = message5.A0F().A00;
                                            if (str2 == null) {
                                                str2 = "";
                                            }
                                            size += new C03L("\\s+").A04(AbstractC18130li.A0A(str2).toString(), 0).size();
                                        }
                                        c8wq = new C8WQ(size, j3);
                                        if (jAxI > 0) {
                                            interfaceC50553OYfA02.Cju(c186298pl, c8wq);
                                        }
                                    }
                                }
                                arrayList.add(new C8WR(c8wq.A01, c8wq.A00, jA002));
                                long j4 = c1ye.A00;
                                if (Systrace.A0F(j4)) {
                                    C0CT.A00(j4, 820237276);
                                }
                            }
                            while (true) {
                                int size2 = arrayList.size();
                                int i2 = this.A00;
                                if (i2 == -1) {
                                    i2 = A02() ? 1 : 0;
                                    if (A01()) {
                                        i2++;
                                    }
                                    if (A03()) {
                                        i2++;
                                    }
                                    this.A00 = i2;
                                }
                                if (size2 >= i2) {
                                    return arrayList;
                                }
                                arrayList.add(null);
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
            };
        }
        this.A00 = interfaceC21934Act;
    }
}
