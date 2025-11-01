package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.plugins.icebreaker.rowsupplier.ThreadViewIceBreaker;
import com.facebook.messaging.communitymessaging.plugins.helperbot.rowsupplier.HelperBotResponsesFooterRowSupplier;
import com.facebook.messaging.composer.quickreply.logging.type.QuickReplyLoggingType;
import com.facebook.messaging.groups.plugins.optimisticgroup.messagerowheadersupplier.OptimisticGroupFakeAdminMessageRowSupplier;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.presence.plugins.typingindicator.messagerowfootersupplier.TypingIndicatorRowSupplier;
import com.facebook.messaging.threadview.plugins.timestamp.messagerowfootersupplier.TrailingTimestampRowSupplier;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.8g5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C181308g5 {
    public final InterfaceC162077i9 A00;

    public C181308g5(final Context context, final FbUserSession fbUserSession, final C181248fy c181248fy, final C181298g4 c181298g4, String str) {
        InterfaceC162077i9 interfaceC162077i9;
        if (str.equals("Headers")) {
            interfaceC162077i9 = new InterfaceC162077i9(context, fbUserSession, c181248fy, c181298g4) { // from class: X.8Um
                public OptimisticGroupFakeAdminMessageRowSupplier A01;
                public Object A02;
                public Object A03;
                public Object A04;
                public final Context A05;
                public final FbUserSession A06;
                public final C181248fy A09;
                public final C181298g4 A0A;
                public final C4H2 A07 = C1Y9.A02;
                public int A00 = -1;
                public final C1YE A08 = C1YE.A01;

                {
                    this.A05 = context;
                    this.A09 = c181248fy;
                    this.A0A = c181298g4;
                    this.A06 = fbUserSession;
                }

                /* JADX WARN: Removed duplicated region for block: B:18:0x005f A[Catch: Exception -> 0x006d, all -> 0x0073, TryCatch #1 {Exception -> 0x006d, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:19:0x0062, B:21:0x0068, B:22:0x006a, B:18:0x005f, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:36:0x0013, outer: #0 }] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private boolean A00() {
                    boolean zA00;
                    Boolean bool;
                    if (this.A02 == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A08;
                        c1ye.A02("messaging.contextbanner.core.rowsupplier.SocialContextRowSupplier");
                        try {
                            try {
                                Boolean boolBZU = this.A07.BZU("com.facebook.messaging.contextbanner.plugins.core.ContextbannerCoreKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (AbstractC181318g6.A00 != i || (bool = AbstractC181318g6.A01) == null) ? AbstractC181318g6.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                }
                                if (zA00) {
                                    C181248fy c181248fy2 = this.A09;
                                    C181298g4 c181298g42 = this.A0A;
                                    FbUserSession fbUserSession2 = this.A06;
                                    C24750yX.A0G(c181248fy2, 0);
                                    C24750yX.A0G(c181298g42, 1);
                                    C24750yX.A0G(fbUserSession2, 2);
                                    ThreadSummary threadSummary = c181248fy2.A03;
                                    ThreadKey threadKey = threadSummary.A0i;
                                    C24750yX.A0C(threadKey);
                                    Object obj = ((C177378Uo) C272118f.A01(67208)).A00(threadKey, threadSummary, c181298g42.A0A, c181298g42.A07 == null) ? C1Y5.A02 : C1Y5.A03;
                                    this.A02 = obj;
                                    long j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, -1763805368);
                                    }
                                }
                            } catch (Exception e) {
                                this.A02 = C1Y5.A03;
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A02 != C1Y5.A03;
                }

                /* JADX WARN: Removed duplicated region for block: B:22:0x0051 A[Catch: Exception -> 0x0077, all -> 0x007d, TryCatch #2 {Exception -> 0x0077, blocks: (B:5:0x0013, B:7:0x001b, B:23:0x0054, B:25:0x0064, B:26:0x006d, B:22:0x0051, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:19:0x0048, B:16:0x0035, B:18:0x0045, B:30:0x0073, B:31:0x0076), top: B:48:0x0013, outer: #3 }] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private boolean A01() {
                    boolean zBooleanValue;
                    Boolean bool;
                    Object obj;
                    if (this.A03 == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A08;
                        c1ye.A02("messaging.groups.optimisticgroup.messagerowheadersupplier.OptimisticGroupFakeAdminMessageRowSupplier");
                        try {
                            try {
                                Boolean boolBZU = this.A07.BZU("com.facebook.messaging.groups.plugins.optimisticgroup.GroupsOptimisticgroupKillSwitch");
                                if (boolBZU != null) {
                                    zBooleanValue = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    int i2 = C8Un.A00;
                                    if (i2 != i || (bool = C8Un.A01) == null) {
                                        if (C8Un.A01 == null || i2 != i) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A03("messaging.groups.optimisticgroup.GroupsOptimisticgroupKillSwitch");
                                            try {
                                                try {
                                                    C8Un.A01 = true;
                                                    C8Un.A00 = i;
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } finally {
                                                c1ye.A01();
                                            }
                                        }
                                        zBooleanValue = C8Un.A01.booleanValue();
                                    } else {
                                        zBooleanValue = bool.booleanValue();
                                    }
                                }
                                if (zBooleanValue) {
                                    C181248fy c181248fy2 = this.A09;
                                    C24750yX.A0G(c181248fy2, 0);
                                    if (c181248fy2.A03.A0i.A1U()) {
                                        this.A01 = new OptimisticGroupFakeAdminMessageRowSupplier();
                                        obj = C1Y5.A02;
                                    } else {
                                        obj = C1Y5.A03;
                                    }
                                    this.A03 = obj;
                                    long j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, -1763805368);
                                    }
                                }
                            } catch (Exception e2) {
                                this.A03 = C1Y5.A03;
                                throw e2;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A03 != C1Y5.A03;
                }

                /* JADX WARN: Removed duplicated region for block: B:28:0x0085 A[Catch: Exception -> 0x009c, all -> 0x00a2, TryCatch #1 {Exception -> 0x009c, blocks: (B:5:0x0013, B:7:0x001b, B:13:0x0033, B:15:0x0051, B:17:0x0055, B:20:0x006b, B:26:0x0081, B:28:0x0085, B:35:0x0097, B:36:0x0099, B:24:0x007f, B:34:0x0094, B:8:0x0020, B:10:0x0028, B:11:0x002d), top: B:50:0x0013, outer: #0 }] */
                /* JADX WARN: Removed duplicated region for block: B:30:0x008e  */
                /* JADX WARN: Removed duplicated region for block: B:34:0x0094 A[Catch: Exception -> 0x009c, all -> 0x00a2, TryCatch #1 {Exception -> 0x009c, blocks: (B:5:0x0013, B:7:0x001b, B:13:0x0033, B:15:0x0051, B:17:0x0055, B:20:0x006b, B:26:0x0081, B:28:0x0085, B:35:0x0097, B:36:0x0099, B:24:0x007f, B:34:0x0094, B:8:0x0020, B:10:0x0028, B:11:0x002d), top: B:50:0x0013, outer: #0 }] */
                /* JADX WARN: Removed duplicated region for block: B:45:0x00af  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private boolean A02() {
                    boolean zBooleanValue;
                    Object obj;
                    long j;
                    Capabilities capabilities;
                    if (this.A04 == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A08;
                        c1ye.A02("messaging.publicchats.threadview.nullstaterowsupplier.BroadcastChannelNullStateRowSupplier");
                        try {
                            try {
                                Boolean boolBZU = this.A07.BZU("com.facebook.messaging.publicchats.plugins.threadview.PublicchatsThreadviewKillSwitch");
                                if (boolBZU != null) {
                                    zBooleanValue = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    Boolean boolA00 = AbstractC135766Yc.A00(i);
                                    zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC135766Yc.A01(c1ye, atomicInteger, i);
                                }
                                if (zBooleanValue) {
                                    C181248fy c181248fy2 = this.A09;
                                    C181298g4 c181298g42 = this.A0A;
                                    FbUserSession fbUserSession2 = this.A06;
                                    C24750yX.A0G(c181248fy2, 0);
                                    C24750yX.A0G(c181298g42, 1);
                                    C24750yX.A0G(fbUserSession2, 2);
                                    ThreadSummary threadSummary = c181248fy2.A03;
                                    ThreadKey threadKey = threadSummary.A0i;
                                    C24750yX.A0C(threadKey);
                                    if (!threadKey.A1J() || c181298g42.A07 != null) {
                                        obj = C1Y5.A03;
                                        this.A04 = obj;
                                        j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } else if (((C113355Tl) AbstractC272018e.A05(100163)).A0A(threadSummary)) {
                                        boolean z = C18N.A1X(C53222Yx.A00((C53222Yx) C272118f.A01(68618)), 36318990788475744L);
                                        capabilities = threadSummary.A13;
                                        if (capabilities == null) {
                                            boolean z2 = capabilities.A00(223);
                                            if (z || z2) {
                                                obj = C1Y5.A02;
                                            }
                                            this.A04 = obj;
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        }
                                    } else {
                                        capabilities = threadSummary.A13;
                                        if (capabilities == null) {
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

                /* JADX WARN: Removed duplicated region for block: B:29:0x00b2 A[Catch: Exception -> 0x00e0, all -> 0x00e2, TRY_LEAVE, TryCatch #0 {Exception -> 0x00e0, blocks: (B:18:0x0043, B:23:0x005f, B:25:0x0071, B:27:0x0087, B:28:0x00ab, B:29:0x00b2, B:36:0x00d3), top: B:62:0x0043, outer: #1 }] */
                @Override // p000X.InterfaceC162077i9
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public ArrayList BBR() {
                    ImmutableList immutableListM410of;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = this.A08;
                    c1ye.A05("messaging.threadview.messagelist.headerfooter.MessageListHeaderFooterInterfaceSpec", "getRows");
                    try {
                        int i = this.A00;
                        if (i == -1) {
                            i = A01() ? 1 : 0;
                            if (A00()) {
                                i++;
                            }
                            if (A02()) {
                                i++;
                            }
                            this.A00 = i;
                        }
                        ArrayList arrayList = new ArrayList(i);
                        if (A01()) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.groups.optimisticgroup.messagerowheadersupplier.OptimisticGroupFakeAdminMessageRowSupplier", "getRows");
                            try {
                                try {
                                    arrayList.add(this.A01.A00(this.A09));
                                    C18P.A18(c1ye);
                                } catch (Exception e) {
                                    throw e;
                                }
                            } finally {
                                C18P.A18(c1ye);
                            }
                        }
                        if (A00()) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.contextbanner.core.rowsupplier.SocialContextRowSupplier", "getRows");
                            C181248fy c181248fy2 = this.A09;
                            FbUserSession fbUserSession2 = this.A06;
                            C24750yX.A0G(c181248fy2, 1);
                            C24750yX.A0G(fbUserSession2, 2);
                            ThreadSummary threadSummary = c181248fy2.A03;
                            EnumC28011By enumC28011By = threadSummary.A0c;
                            if (enumC28011By != null) {
                                C5TM c5tm = (C5TM) C1C7.A02(null, fbUserSession2, 65584);
                                C29931Lm c29931Lm = new C29931Lm(fbUserSession2, 16670);
                                C5TN c5tnA04 = c5tm.A04(threadSummary);
                                if (c5tnA04 != null) {
                                    InterfaceC182638if interfaceC182638if = c181248fy2.A02;
                                    ThreadKey threadKey = threadSummary.A0i;
                                    C24750yX.A0C(threadKey);
                                    immutableListM410of = ImmutableList.m411of((Object) new C177388Up(interfaceC182638if, enumC28011By, threadKey, c5tnA04, ((C36571hz) c29931Lm.get()).A0I(threadSummary, true), c181248fy2.A0H));
                                } else {
                                    immutableListM410of = ImmutableList.m410of();
                                }
                                C24750yX.A0C(immutableListM410of);
                                arrayList.add(immutableListM410of);
                                long j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            }
                        }
                        if (A02()) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.publicchats.threadview.nullstaterowsupplier.BroadcastChannelNullStateRowSupplier", "getRows");
                            arrayList.add(AbstractC93734aB.A0y(new AEE()));
                        }
                        while (true) {
                            int size = arrayList.size();
                            int i2 = this.A00;
                            if (i2 == -1) {
                                i2 = A01() ? 1 : 0;
                                if (A00()) {
                                    i2++;
                                }
                                if (A02()) {
                                    i2++;
                                }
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
            if (!str.equals("Footers")) {
                throw C18P.A0h(str);
            }
            interfaceC162077i9 = new InterfaceC162077i9(context, fbUserSession, c181248fy, c181298g4) { // from class: X.8g7
                public ThreadViewIceBreaker A01;
                public HelperBotResponsesFooterRowSupplier A02;
                public TypingIndicatorRowSupplier A03;
                public TrailingTimestampRowSupplier A04;
                public Object A05;
                public Object A06;
                public Object A07;
                public Object A08;
                public Object A09;
                public Object A0A;
                public final Context A0B;
                public final FbUserSession A0C;
                public final C181248fy A0F;
                public final C181298g4 A0G;
                public final C4H2 A0D = C1Y9.A02;
                public int A00 = -1;
                public final C1YE A0E = C1YE.A01;

                {
                    this.A0B = context;
                    this.A0F = c181248fy;
                    this.A0G = c181298g4;
                    this.A0C = fbUserSession;
                }

                private int A00() {
                    int i = this.A00;
                    if (i == -1) {
                        i = A03() ? 1 : 0;
                        if (A08()) {
                            i++;
                        }
                        if (A05()) {
                            i++;
                        }
                        if (A04()) {
                            i++;
                        }
                        if (A06()) {
                            i++;
                        }
                        if (A07()) {
                            i++;
                        }
                        this.A00 = i;
                    }
                    return i;
                }

                @NeverInline
                public static HelperBotResponsesFooterRowSupplier A01(Context context2, FbUserSession fbUserSession2, C181248fy c181248fy2) {
                    C18P.A1I(fbUserSession2, context2);
                    HelperBotResponsesFooterRowSupplier helperBotResponsesFooterRowSupplier = new HelperBotResponsesFooterRowSupplier();
                    helperBotResponsesFooterRowSupplier.A01 = fbUserSession2;
                    helperBotResponsesFooterRowSupplier.A00 = context2;
                    helperBotResponsesFooterRowSupplier.A02 = c181248fy2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return helperBotResponsesFooterRowSupplier;
                }

                @NeverInline
                public static TypingIndicatorRowSupplier A02(FbUserSession fbUserSession2, C181248fy c181248fy2, C181298g4 c181298g42) {
                    C18P.A1J(fbUserSession2, c181298g42);
                    TypingIndicatorRowSupplier typingIndicatorRowSupplier = new TypingIndicatorRowSupplier();
                    typingIndicatorRowSupplier.A00 = fbUserSession2;
                    typingIndicatorRowSupplier.A02 = c181248fy2;
                    typingIndicatorRowSupplier.A03 = c181298g42;
                    typingIndicatorRowSupplier.A01 = AbstractC29061Hl.A02(fbUserSession2, 68326);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return typingIndicatorRowSupplier;
                }

                private boolean A03() {
                    boolean zA00;
                    Boolean bool;
                    Object obj;
                    User user;
                    if (this.A05 == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A0E;
                        c1ye.A02("messaging.business.icebreaker.rowsupplier.ThreadViewIceBreaker");
                        try {
                            try {
                                Boolean boolBZU = this.A0D.BZU("com.facebook.messaging.business.plugins.icebreaker.ThreadViewIceBreakerKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (AbstractC181338g8.A00 != i || (bool = AbstractC181338g8.A01) == null) ? AbstractC181338g8.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                }
                                if (zA00 && (user = this.A0F.A05.A04) != null && user.A0D()) {
                                    this.A01 = new ThreadViewIceBreaker(this.A0C);
                                    obj = C1Y5.A02;
                                } else {
                                    obj = C1Y5.A03;
                                }
                                this.A05 = obj;
                                long j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, -1763805368);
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

                /* JADX WARN: Removed duplicated region for block: B:28:0x0074 A[Catch: Exception -> 0x0084, all -> 0x008a, TryCatch #1 {Exception -> 0x0084, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x0048, B:19:0x005d, B:21:0x0061, B:23:0x0065, B:25:0x006c, B:26:0x006e, B:30:0x0079, B:29:0x0076, B:28:0x0074, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:44:0x0013, outer: #0 }] */
                /* JADX WARN: Removed duplicated region for block: B:39:0x0097  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private boolean A04() {
                    boolean zA00;
                    Boolean bool;
                    Object obj;
                    long j;
                    Message message;
                    if (this.A06 == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A0E;
                        c1ye.A02("messaging.communitymessaging.helperbot.rowsupplier.HelperBotResponsesFooterRowSupplier");
                        try {
                            try {
                                Boolean boolBZU = this.A0D.BZU("com.facebook.messaging.communitymessaging.plugins.helperbot.CommunitymessagingHelperbotKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (AbstractC181408gF.A00 != i || (bool = AbstractC181408gF.A01) == null) ? AbstractC181408gF.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                }
                                if (zA00) {
                                    Context context2 = this.A0B;
                                    C181248fy c181248fy2 = this.A0F;
                                    C181298g4 c181298g42 = this.A0G;
                                    C24750yX.A0H(c181248fy2, 1, c181298g42);
                                    if (c181248fy2.A03.A0i.A17()) {
                                        ImmutableList immutableListM414of = ImmutableList.m414of((Object) "What can I do with a community?", (Object) "How do I get my members to chat?", (Object) "How do I moderate here?", (Object) "I have other questions.");
                                        C24750yX.A0C(immutableListM414of);
                                        if (immutableListM414of.isEmpty()) {
                                            obj = C1Y5.A03;
                                            this.A06 = obj;
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        } else {
                                            if (!c181298g42.A0E && (message = c181298g42.A01) != null) {
                                                String str2 = message.A1f;
                                                Message message2 = c181298g42.A03;
                                                if (C24750yX.areEqual(str2, message2 != null ? message2.A1f : null)) {
                                                }
                                                this.A06 = obj;
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                }
                                            }
                                            this.A02 = A01(context2, this.A0C, c181248fy2);
                                            obj = C1Y5.A02;
                                            this.A06 = obj;
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                this.A06 = C1Y5.A03;
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A06 != C1Y5.A03;
                }

                /* JADX WARN: Removed duplicated region for block: B:28:0x005f A[Catch: Exception -> 0x006f, all -> 0x0075, TryCatch #1 {Exception -> 0x006f, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:18:0x0047, B:24:0x0054, B:29:0x0062, B:30:0x006c, B:22:0x0052, B:28:0x005f, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:46:0x0013, outer: #2 }] */
                /* JADX WARN: Removed duplicated region for block: B:39:0x0082  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private boolean A05() {
                    boolean zA00;
                    Boolean bool;
                    Object obj;
                    long j;
                    boolean z;
                    if (this.A07 == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A0E;
                        c1ye.A02("messaging.presence.typingindicator.messagerowfootersupplier.TypingIndicatorRowSupplier");
                        try {
                            try {
                                Boolean boolBZU = this.A0D.BZU("com.facebook.messaging.presence.plugins.typingindicator.PresenceTypingindicatorKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (AbstractC180218dg.A00 != i || (bool = AbstractC180218dg.A01) == null) ? AbstractC180218dg.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                }
                                if (zA00) {
                                    FbUserSession fbUserSession2 = this.A0C;
                                    C181248fy c181248fy2 = this.A0F;
                                    C24750yX.A0G(c181248fy2, 1);
                                    if (c181248fy2.A03 != null) {
                                        z = ((C181398gE) C272118f.A01(66800)).A00(c181248fy2);
                                        boolean zIsEmpty = c181248fy2.A08.isEmpty();
                                        if (z && zIsEmpty) {
                                            obj = C1Y5.A03;
                                        } else {
                                            this.A03 = A02(fbUserSession2, c181248fy2, this.A0G);
                                            obj = C1Y5.A02;
                                        }
                                        this.A07 = obj;
                                        j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } else {
                                        boolean zIsEmpty2 = c181248fy2.A08.isEmpty();
                                        if (z) {
                                        }
                                        this.A03 = A02(fbUserSession2, c181248fy2, this.A0G);
                                        obj = C1Y5.A02;
                                        this.A07 = obj;
                                        j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                this.A07 = C1Y5.A03;
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A07 != C1Y5.A03;
                }

                private boolean A06() {
                    boolean zA00;
                    Boolean bool;
                    if (this.A08 == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A0E;
                        c1ye.A02("messaging.threadview.hotlikes.core.messagerowfootersupplier.HotLikePreviewRowSupplier");
                        try {
                            try {
                                Boolean boolBZU = this.A0D.BZU("com.facebook.messaging.threadview.hotlikes.plugins.core.ThreadviewHotlikesCoreKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (AbstractC181418gG.A00 != i || (bool = AbstractC181418gG.A01) == null) ? AbstractC181418gG.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                }
                                this.A08 = zA00 ? C1Y5.A02 : C1Y5.A03;
                                long j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, -1763805368);
                                }
                            } catch (Exception e) {
                                this.A08 = C1Y5.A03;
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A08 != C1Y5.A03;
                }

                private boolean A07() {
                    boolean zA00;
                    Boolean bool;
                    if (this.A09 == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A0E;
                        c1ye.A02("messaging.threadview.spacers.rowsupplier.TrailingSpacer");
                        try {
                            try {
                                Boolean boolBZU = this.A0D.BZU("com.facebook.messaging.threadview.plugins.spacers.ThreadviewSpacersKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (AbstractC181428gH.A00 != i || (bool = AbstractC181428gH.A01) == null) ? AbstractC181428gH.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                }
                                this.A09 = zA00 ? C1Y5.A02 : C1Y5.A03;
                                long j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, -1763805368);
                                }
                            } catch (Exception e) {
                                this.A09 = C1Y5.A03;
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A09 != C1Y5.A03;
                }

                /* JADX WARN: Removed duplicated region for block: B:33:0x009d A[Catch: Exception -> 0x00a2, all -> 0x00a8, TryCatch #2 {Exception -> 0x00a2, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:18:0x005b, B:24:0x0068, B:26:0x0078, B:32:0x0093, B:34:0x009f, B:22:0x0066, B:33:0x009d, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:50:0x0013, outer: #1 }] */
                /* JADX WARN: Removed duplicated region for block: B:43:0x00b5  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private boolean A08() {
                    boolean zA00;
                    Boolean bool;
                    Object obj;
                    long j;
                    Message message;
                    if (this.A0A == null) {
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = this.A0E;
                        c1ye.A02("messaging.threadview.timestamp.messagerowfootersupplier.TrailingTimestampRowSupplier");
                        try {
                            try {
                                Boolean boolBZU = this.A0D.BZU("com.facebook.messaging.threadview.plugins.timestamp.ThreadviewTimestampKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i = C1Y5.A00;
                                    zA00 = (AbstractC181348g9.A00 != i || (bool = AbstractC181348g9.A01) == null) ? AbstractC181348g9.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                }
                                if (zA00) {
                                    C181298g4 c181298g42 = this.A0G;
                                    C181248fy c181248fy2 = this.A0F;
                                    FbUserSession fbUserSession2 = this.A0C;
                                    C24750yX.A0G(c181298g42, 0);
                                    C24750yX.A0G(c181248fy2, 1);
                                    C24750yX.A0G(fbUserSession2, 3);
                                    C181358gA c181358gA = (C181358gA) C1C7.A02(null, fbUserSession2, 68326);
                                    if (c181248fy2.A03 != null) {
                                        boolean z = ((C181398gE) C272118f.A01(66800)).A00(c181248fy2);
                                        boolean zIsEmpty = c181248fy2.A09.isEmpty();
                                        message = c181298g42.A01;
                                        long jNow = c181358gA.A00.now();
                                        if ((message != null || Math.abs(jNow - C2A7.A00(message)) >= 600000) && jNow != -1 && (z || !zIsEmpty)) {
                                            this.A04 = new TrailingTimestampRowSupplier(fbUserSession2);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0A = obj;
                                        j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } else {
                                        boolean zIsEmpty2 = c181248fy2.A09.isEmpty();
                                        message = c181298g42.A01;
                                        long jNow2 = c181358gA.A00.now();
                                        if (message != null) {
                                            this.A04 = new TrailingTimestampRowSupplier(fbUserSession2);
                                            obj = C1Y5.A02;
                                            this.A0A = obj;
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        } else {
                                            this.A04 = new TrailingTimestampRowSupplier(fbUserSession2);
                                            obj = C1Y5.A02;
                                            this.A0A = obj;
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                this.A0A = C1Y5.A03;
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A17(c1ye);
                            throw th;
                        }
                    }
                    return this.A0A != C1Y5.A03;
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x004f  */
                /* JADX WARN: Removed duplicated region for block: B:121:0x02e4 A[Catch: all -> 0x02ec, LOOP:0: B:119:0x02da->B:121:0x02e4, LOOP_END, TRY_LEAVE, TryCatch #3 {all -> 0x02ec, blocks: (B:3:0x0011, B:5:0x0020, B:67:0x01af, B:69:0x01b7, B:64:0x01a5, B:114:0x02c5, B:115:0x02cb, B:70:0x01bd, B:72:0x01c3, B:79:0x0207, B:112:0x02bd, B:80:0x020a, B:82:0x0210, B:84:0x0221, B:85:0x0224, B:87:0x022a, B:89:0x023b, B:90:0x023e, B:92:0x0244, B:94:0x025e, B:96:0x0266, B:97:0x026c, B:99:0x0272, B:116:0x02cc, B:118:0x02d4, B:119:0x02da, B:121:0x02e4, B:6:0x0028, B:8:0x0049, B:11:0x0051, B:13:0x0064, B:16:0x006a, B:21:0x007b, B:58:0x0195, B:59:0x0199, B:60:0x019d, B:22:0x0088, B:24:0x0094, B:53:0x0167, B:55:0x016b, B:57:0x0173, B:30:0x00b1, B:32:0x00c3, B:34:0x00c9, B:36:0x00d7, B:38:0x00f1, B:43:0x0107, B:44:0x0132, B:48:0x013c, B:50:0x0140, B:52:0x0148, B:42:0x0102, B:62:0x01a3, B:73:0x01cb, B:75:0x01e8, B:78:0x01fb, B:110:0x02bb, B:83:0x0218, B:88:0x0232, B:93:0x024c, B:100:0x027a, B:102:0x028e, B:104:0x0296, B:106:0x029e, B:107:0x02a3, B:108:0x02ae), top: B:131:0x0011, inners: #0, #2 }] */
                /* JADX WARN: Removed duplicated region for block: B:20:0x007a  */
                /* JADX WARN: Removed duplicated region for block: B:28:0x00ad  */
                /* JADX WARN: Removed duplicated region for block: B:38:0x00f1 A[Catch: Exception -> 0x01a2, all -> 0x01a4, TryCatch #4 {Exception -> 0x01a2, blocks: (B:6:0x0028, B:8:0x0049, B:11:0x0051, B:13:0x0064, B:16:0x006a, B:21:0x007b, B:58:0x0195, B:59:0x0199, B:60:0x019d, B:22:0x0088, B:24:0x0094, B:53:0x0167, B:55:0x016b, B:57:0x0173, B:30:0x00b1, B:32:0x00c3, B:34:0x00c9, B:36:0x00d7, B:38:0x00f1, B:43:0x0107, B:44:0x0132, B:48:0x013c, B:50:0x0140, B:52:0x0148, B:42:0x0102), top: B:127:0x0028, outer: #0 }] */
                /* JADX WARN: Removed duplicated region for block: B:42:0x0102 A[Catch: Exception -> 0x01a2, all -> 0x01a4, TryCatch #4 {Exception -> 0x01a2, blocks: (B:6:0x0028, B:8:0x0049, B:11:0x0051, B:13:0x0064, B:16:0x006a, B:21:0x007b, B:58:0x0195, B:59:0x0199, B:60:0x019d, B:22:0x0088, B:24:0x0094, B:53:0x0167, B:55:0x016b, B:57:0x0173, B:30:0x00b1, B:32:0x00c3, B:34:0x00c9, B:36:0x00d7, B:38:0x00f1, B:43:0x0107, B:44:0x0132, B:48:0x013c, B:50:0x0140, B:52:0x0148, B:42:0x0102), top: B:127:0x0028, outer: #0 }] */
                /* JADX WARN: Removed duplicated region for block: B:46:0x0138  */
                /* JADX WARN: Removed duplicated region for block: B:72:0x01c3 A[Catch: all -> 0x02ec, TRY_LEAVE, TryCatch #3 {all -> 0x02ec, blocks: (B:3:0x0011, B:5:0x0020, B:67:0x01af, B:69:0x01b7, B:64:0x01a5, B:114:0x02c5, B:115:0x02cb, B:70:0x01bd, B:72:0x01c3, B:79:0x0207, B:112:0x02bd, B:80:0x020a, B:82:0x0210, B:84:0x0221, B:85:0x0224, B:87:0x022a, B:89:0x023b, B:90:0x023e, B:92:0x0244, B:94:0x025e, B:96:0x0266, B:97:0x026c, B:99:0x0272, B:116:0x02cc, B:118:0x02d4, B:119:0x02da, B:121:0x02e4, B:6:0x0028, B:8:0x0049, B:11:0x0051, B:13:0x0064, B:16:0x006a, B:21:0x007b, B:58:0x0195, B:59:0x0199, B:60:0x019d, B:22:0x0088, B:24:0x0094, B:53:0x0167, B:55:0x016b, B:57:0x0173, B:30:0x00b1, B:32:0x00c3, B:34:0x00c9, B:36:0x00d7, B:38:0x00f1, B:43:0x0107, B:44:0x0132, B:48:0x013c, B:50:0x0140, B:52:0x0148, B:42:0x0102, B:62:0x01a3, B:73:0x01cb, B:75:0x01e8, B:78:0x01fb, B:110:0x02bb, B:83:0x0218, B:88:0x0232, B:93:0x024c, B:100:0x027a, B:102:0x028e, B:104:0x0296, B:106:0x029e, B:107:0x02a3, B:108:0x02ae), top: B:131:0x0011, inners: #0, #2 }] */
                /* JADX WARN: Removed duplicated region for block: B:82:0x0210 A[Catch: all -> 0x02ec, TRY_LEAVE, TryCatch #3 {all -> 0x02ec, blocks: (B:3:0x0011, B:5:0x0020, B:67:0x01af, B:69:0x01b7, B:64:0x01a5, B:114:0x02c5, B:115:0x02cb, B:70:0x01bd, B:72:0x01c3, B:79:0x0207, B:112:0x02bd, B:80:0x020a, B:82:0x0210, B:84:0x0221, B:85:0x0224, B:87:0x022a, B:89:0x023b, B:90:0x023e, B:92:0x0244, B:94:0x025e, B:96:0x0266, B:97:0x026c, B:99:0x0272, B:116:0x02cc, B:118:0x02d4, B:119:0x02da, B:121:0x02e4, B:6:0x0028, B:8:0x0049, B:11:0x0051, B:13:0x0064, B:16:0x006a, B:21:0x007b, B:58:0x0195, B:59:0x0199, B:60:0x019d, B:22:0x0088, B:24:0x0094, B:53:0x0167, B:55:0x016b, B:57:0x0173, B:30:0x00b1, B:32:0x00c3, B:34:0x00c9, B:36:0x00d7, B:38:0x00f1, B:43:0x0107, B:44:0x0132, B:48:0x013c, B:50:0x0140, B:52:0x0148, B:42:0x0102, B:62:0x01a3, B:73:0x01cb, B:75:0x01e8, B:78:0x01fb, B:110:0x02bb, B:83:0x0218, B:88:0x0232, B:93:0x024c, B:100:0x027a, B:102:0x028e, B:104:0x0296, B:106:0x029e, B:107:0x02a3, B:108:0x02ae), top: B:131:0x0011, inners: #0, #2 }] */
                /* JADX WARN: Removed duplicated region for block: B:87:0x022a A[Catch: all -> 0x02ec, TRY_LEAVE, TryCatch #3 {all -> 0x02ec, blocks: (B:3:0x0011, B:5:0x0020, B:67:0x01af, B:69:0x01b7, B:64:0x01a5, B:114:0x02c5, B:115:0x02cb, B:70:0x01bd, B:72:0x01c3, B:79:0x0207, B:112:0x02bd, B:80:0x020a, B:82:0x0210, B:84:0x0221, B:85:0x0224, B:87:0x022a, B:89:0x023b, B:90:0x023e, B:92:0x0244, B:94:0x025e, B:96:0x0266, B:97:0x026c, B:99:0x0272, B:116:0x02cc, B:118:0x02d4, B:119:0x02da, B:121:0x02e4, B:6:0x0028, B:8:0x0049, B:11:0x0051, B:13:0x0064, B:16:0x006a, B:21:0x007b, B:58:0x0195, B:59:0x0199, B:60:0x019d, B:22:0x0088, B:24:0x0094, B:53:0x0167, B:55:0x016b, B:57:0x0173, B:30:0x00b1, B:32:0x00c3, B:34:0x00c9, B:36:0x00d7, B:38:0x00f1, B:43:0x0107, B:44:0x0132, B:48:0x013c, B:50:0x0140, B:52:0x0148, B:42:0x0102, B:62:0x01a3, B:73:0x01cb, B:75:0x01e8, B:78:0x01fb, B:110:0x02bb, B:83:0x0218, B:88:0x0232, B:93:0x024c, B:100:0x027a, B:102:0x028e, B:104:0x0296, B:106:0x029e, B:107:0x02a3, B:108:0x02ae), top: B:131:0x0011, inners: #0, #2 }] */
                /* JADX WARN: Removed duplicated region for block: B:92:0x0244 A[Catch: all -> 0x02ec, TRY_LEAVE, TryCatch #3 {all -> 0x02ec, blocks: (B:3:0x0011, B:5:0x0020, B:67:0x01af, B:69:0x01b7, B:64:0x01a5, B:114:0x02c5, B:115:0x02cb, B:70:0x01bd, B:72:0x01c3, B:79:0x0207, B:112:0x02bd, B:80:0x020a, B:82:0x0210, B:84:0x0221, B:85:0x0224, B:87:0x022a, B:89:0x023b, B:90:0x023e, B:92:0x0244, B:94:0x025e, B:96:0x0266, B:97:0x026c, B:99:0x0272, B:116:0x02cc, B:118:0x02d4, B:119:0x02da, B:121:0x02e4, B:6:0x0028, B:8:0x0049, B:11:0x0051, B:13:0x0064, B:16:0x006a, B:21:0x007b, B:58:0x0195, B:59:0x0199, B:60:0x019d, B:22:0x0088, B:24:0x0094, B:53:0x0167, B:55:0x016b, B:57:0x0173, B:30:0x00b1, B:32:0x00c3, B:34:0x00c9, B:36:0x00d7, B:38:0x00f1, B:43:0x0107, B:44:0x0132, B:48:0x013c, B:50:0x0140, B:52:0x0148, B:42:0x0102, B:62:0x01a3, B:73:0x01cb, B:75:0x01e8, B:78:0x01fb, B:110:0x02bb, B:83:0x0218, B:88:0x0232, B:93:0x024c, B:100:0x027a, B:102:0x028e, B:104:0x0296, B:106:0x029e, B:107:0x02a3, B:108:0x02ae), top: B:131:0x0011, inners: #0, #2 }] */
                /* JADX WARN: Removed duplicated region for block: B:99:0x0272 A[Catch: all -> 0x02ec, TRY_LEAVE, TryCatch #3 {all -> 0x02ec, blocks: (B:3:0x0011, B:5:0x0020, B:67:0x01af, B:69:0x01b7, B:64:0x01a5, B:114:0x02c5, B:115:0x02cb, B:70:0x01bd, B:72:0x01c3, B:79:0x0207, B:112:0x02bd, B:80:0x020a, B:82:0x0210, B:84:0x0221, B:85:0x0224, B:87:0x022a, B:89:0x023b, B:90:0x023e, B:92:0x0244, B:94:0x025e, B:96:0x0266, B:97:0x026c, B:99:0x0272, B:116:0x02cc, B:118:0x02d4, B:119:0x02da, B:121:0x02e4, B:6:0x0028, B:8:0x0049, B:11:0x0051, B:13:0x0064, B:16:0x006a, B:21:0x007b, B:58:0x0195, B:59:0x0199, B:60:0x019d, B:22:0x0088, B:24:0x0094, B:53:0x0167, B:55:0x016b, B:57:0x0173, B:30:0x00b1, B:32:0x00c3, B:34:0x00c9, B:36:0x00d7, B:38:0x00f1, B:43:0x0107, B:44:0x0132, B:48:0x013c, B:50:0x0140, B:52:0x0148, B:42:0x0102, B:62:0x01a3, B:73:0x01cb, B:75:0x01e8, B:78:0x01fb, B:110:0x02bb, B:83:0x0218, B:88:0x0232, B:93:0x024c, B:100:0x027a, B:102:0x028e, B:104:0x0296, B:106:0x029e, B:107:0x02a3, B:108:0x02ae), top: B:131:0x0011, inners: #0, #2 }] */
                @Override // p000X.InterfaceC162077i9
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public ArrayList BBR() {
                    long j;
                    boolean zA0F;
                    ImmutableList immutableListM410of;
                    String str2;
                    AnonymousClass957 anonymousClass957;
                    String str3;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = this.A0E;
                    c1ye.A05("messaging.threadview.messagelist.headerfooter.MessageListHeaderFooterInterfaceSpec", "getRows");
                    try {
                        ArrayList arrayList = new ArrayList(A00());
                        if (!A03()) {
                            if (A08()) {
                            }
                            if (A05()) {
                            }
                            if (A04()) {
                            }
                            if (A06()) {
                            }
                            if (A07()) {
                            }
                            while (arrayList.size() < A00()) {
                            }
                            return arrayList;
                        }
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.business.icebreaker.rowsupplier.ThreadViewIceBreaker", "getRows");
                        try {
                            try {
                                ThreadViewIceBreaker threadViewIceBreaker = this.A01;
                                C181298g4 c181298g42 = this.A0G;
                                C181248fy c181248fy2 = this.A0F;
                                Context context2 = this.A0B;
                                C181278g2 c181278g2 = (C181278g2) C1C7.A04(this.A0C, 66539);
                                C33901cz c33901cz = c181248fy2.A05.A05;
                                C182978jK c182978jK = (C182978jK) c33901cz.A02(null, C182978jK.class);
                                if (c182978jK != null) {
                                    boolean z = c182978jK.A02;
                                    boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320816140403584L);
                                    Message message = c181298g42.A01;
                                    if (message == null) {
                                        ThreadSummary threadSummary = c181248fy2.A03;
                                        if (threadSummary != null && c182978jK != null) {
                                            threadViewIceBreaker.A03.get();
                                            ThreadKey threadKey = threadSummary.A0i;
                                            ImmutableList immutableList = c182978jK.A00;
                                            QuickReplyLoggingType quickReplyLoggingType = QuickReplyLoggingType.A06;
                                            if (z) {
                                                boolean z2 = zAc4 ? false : true;
                                                anonymousClass957 = new AnonymousClass957(quickReplyLoggingType, threadKey, immutableList, null, "", null, true, z2);
                                                immutableListM410of = ImmutableList.m411of((Object) anonymousClass957);
                                            }
                                        }
                                        immutableListM410of = ImmutableList.m410of();
                                    } else {
                                        ThreadKey threadKey2 = message.A0V;
                                        C8ZF c8zf = (C8ZF) c33901cz.A02(null, C8ZF.class);
                                        if (threadKey2 != null) {
                                            threadViewIceBreaker.A01.get();
                                            if (C24750yX.areEqual(String.valueOf(threadKey2.A0w()), "272444046603812")) {
                                                if (c8zf != null && (str3 = c8zf.A01) != null) {
                                                    String str4 = message.A1f;
                                                    if (str3.equals(str4)) {
                                                        ImmutableList immutableList2 = c8zf.A00;
                                                        boolean z3 = c8zf.A02;
                                                        QuickReplyLoggingType quickReplyLoggingType2 = QuickReplyLoggingType.A02;
                                                        threadViewIceBreaker.A04.get();
                                                        anonymousClass957 = new AnonymousClass957(quickReplyLoggingType2, threadKey2, immutableList2, str4, "", C183658kb.A02(message), z3, false);
                                                        immutableListM410of = ImmutableList.m411of((Object) anonymousClass957);
                                                    }
                                                }
                                                immutableListM410of = ImmutableList.m410of();
                                            } else if (c181278g2 == null || context2 == null) {
                                                immutableListM410of = ImmutableList.m410of();
                                                if (immutableListM410of.isEmpty()) {
                                                    if (threadKey2 != null && c182978jK != null && (str2 = c182978jK.A01) != null) {
                                                        String str5 = message.A1f;
                                                        if (str2.equals(str5)) {
                                                            ImmutableList immutableList3 = c182978jK.A00;
                                                            QuickReplyLoggingType quickReplyLoggingType3 = QuickReplyLoggingType.A06;
                                                            threadViewIceBreaker.A04.get();
                                                            anonymousClass957 = new AnonymousClass957(quickReplyLoggingType3, threadKey2, immutableList3, str5, "", C183658kb.A02(message), true, z);
                                                            immutableListM410of = ImmutableList.m411of((Object) anonymousClass957);
                                                        }
                                                    }
                                                    immutableListM410of = ImmutableList.m410of();
                                                }
                                            } else {
                                                C0M4 c0m4 = threadViewIceBreaker.A04;
                                                c0m4.get();
                                                EnumC113895Vy enumC113895Vy = EnumC113895Vy.A0B;
                                                ImmutableMap immutableMap = message.A1D;
                                                C24750yX.A0C(immutableMap);
                                                if (AbstractC126755xw.A01(enumC113895Vy, immutableMap) != null && !c181278g2.A00(message)) {
                                                    C183658kb c183658kb = (C183658kb) c0m4.get();
                                                    FbUserSession fbUserSession2 = threadViewIceBreaker.A00;
                                                    if (!c183658kb.A05(message)) {
                                                        threadViewIceBreaker.A02.get();
                                                        C24750yX.A0G(fbUserSession2, 0);
                                                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314030092329010L)) {
                                                            ImmutableList immutableList4 = ((C183658kb) c0m4.get()).A03(context2, fbUserSession2, message).A00;
                                                            if (immutableList4 != null && threadKey2 != null) {
                                                                String str6 = message.A1f;
                                                                c0m4.get();
                                                                String strA01 = C183658kb.A01(message);
                                                                boolean zA05 = ((C183658kb) c0m4.get()).A05(message);
                                                                QuickReplyLoggingType quickReplyLoggingType4 = QuickReplyLoggingType.A04;
                                                                c0m4.get();
                                                                immutableListM410of = ImmutableList.m411of((Object) new AnonymousClass957(quickReplyLoggingType4, threadKey2, immutableList4, str6, strA01, C183658kb.A02(message), zA05, z));
                                                            }
                                                            if (immutableListM410of.isEmpty()) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    arrayList.add(immutableListM410of);
                                    long j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                    if (A08()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.threadview.timestamp.messagerowfootersupplier.TrailingTimestampRowSupplier", "getRows");
                                        try {
                                            try {
                                                TrailingTimestampRowSupplier trailingTimestampRowSupplier = this.A04;
                                                C181298g4 c181298g43 = this.A0G;
                                                C24750yX.A0G(c181298g43, 0);
                                                C181358gA c181358gA = (C181358gA) AbstractC29061Hl.A06(trailingTimestampRowSupplier.A00, 68326);
                                                Message message2 = c181298g43.A01;
                                                long jNow = c181358gA.A00.now();
                                                if (message2 != null && Math.abs(jNow - C2A7.A00(message2)) < 600000) {
                                                    jNow = -1;
                                                }
                                                arrayList.add(AbstractC93734aB.A0y(new C178098Yy(jNow)));
                                                C18P.A18(c1ye);
                                            } catch (Exception e) {
                                                throw e;
                                            }
                                        } finally {
                                            th = th;
                                            if (!zA0F) {
                                            }
                                            C0CT.A00(j, 820237276);
                                            throw th;
                                        }
                                    }
                                    if (A05()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.presence.typingindicator.messagerowfootersupplier.TypingIndicatorRowSupplier", "getRows");
                                        arrayList.add(this.A03.A00());
                                        C18P.A18(c1ye);
                                    }
                                    if (A04()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.helperbot.rowsupplier.HelperBotResponsesFooterRowSupplier", "getRows");
                                        arrayList.add(this.A02.A00());
                                        C18P.A18(c1ye);
                                    }
                                    if (A06()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.threadview.hotlikes.core.messagerowfootersupplier.HotLikePreviewRowSupplier", "getRows");
                                        C181248fy c181248fy3 = this.A0F;
                                        C24750yX.A0G(c181248fy3, 0);
                                        ImmutableList immutableListCopyOf = ImmutableList.copyOf(c181248fy3.A09);
                                        C24750yX.A0C(immutableListCopyOf);
                                        arrayList.add(immutableListCopyOf);
                                        long j3 = c1ye.A00;
                                        if (Systrace.A0F(j3)) {
                                            C0CT.A00(j3, 820237276);
                                        }
                                    }
                                    if (A07()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.threadview.spacers.rowsupplier.TrailingSpacer", "getRows");
                                        Context context3 = this.A0B;
                                        C181248fy c181248fy4 = this.A0F;
                                        C24750yX.A0G(context3, 0);
                                        C24750yX.A0G(c181248fy4, 1);
                                        ImmutableList immutableListM411of = ImmutableList.m411of((Object) ((c181248fy4.A0B.isEmpty() || !c181248fy4.A09.isEmpty() || AbstractC77633j9.A00(c181248fy4.A03)) ? new C181438gI(C0CS.A00(context3, 12.0f)) : new C181438gI(1)));
                                        C24750yX.A0C(immutableListM411of);
                                        arrayList.add(immutableListM411of);
                                        long j4 = c1ye.A00;
                                        if (Systrace.A0F(j4)) {
                                            C0CT.A00(j4, 820237276);
                                        }
                                    }
                                    while (arrayList.size() < A00()) {
                                        arrayList.add(null);
                                    }
                                    return arrayList;
                                }
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                        }
                        C0CT.A00(j, 820237276);
                        throw th;
                    } finally {
                        c1ye.A00();
                    }
                }
            };
        }
        this.A00 = interfaceC162077i9;
    }
}
