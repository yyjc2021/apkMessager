package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.enforcementfairness.plugins.takedown.thread.channel.BroadcastChannelTakeDownWarningDialogImplementation;
import com.facebook.messaging.wellbeing.enforcementfairness.plugins.takedown.thread.community.CommunityThreadTakeDownWarningDialogImplementation;
import com.facebook.messaging.wellbeing.enforcementfairness.plugins.takedown.thread.groupthread.GroupThreadLimitWarningDialogImplementation;
import com.facebook.messaging.wellbeing.selfremediation.plugins.threadwarning.warningcard.GroupThreadWarningCardImplementation;
import com.facebook.systrace.Systrace;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Ri */
/* loaded from: classes4.dex */
public final class C134096Ri {
    public BroadcastChannelTakeDownWarningDialogImplementation A00;
    public CommunityThreadTakeDownWarningDialogImplementation A01;
    public GroupThreadLimitWarningDialogImplementation A02;
    public GroupThreadWarningCardImplementation A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public final int A09;
    public final Context A0A;
    public final FbUserSession A0B;
    public final ThreadSummary A0D;
    public final C4H2 A0C = C1Y9.A02;
    public final C1YE A08 = C1YE.A01;

    public C134096Ri(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, int i) {
        this.A0A = context;
        this.A0D = threadSummary;
        this.A09 = i;
        this.A0B = fbUserSession;
    }

    @NeverInline
    public static BroadcastChannelTakeDownWarningDialogImplementation A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C18P.A1J(context, fbUserSession);
        BroadcastChannelTakeDownWarningDialogImplementation broadcastChannelTakeDownWarningDialogImplementation = new BroadcastChannelTakeDownWarningDialogImplementation();
        broadcastChannelTakeDownWarningDialogImplementation.A00 = context;
        broadcastChannelTakeDownWarningDialogImplementation.A03 = threadSummary;
        broadcastChannelTakeDownWarningDialogImplementation.A01 = fbUserSession;
        broadcastChannelTakeDownWarningDialogImplementation.A02 = C273318u.A00(100212);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return broadcastChannelTakeDownWarningDialogImplementation;
    }

    @NeverInline
    public static CommunityThreadTakeDownWarningDialogImplementation A01(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C18P.A1J(context, fbUserSession);
        CommunityThreadTakeDownWarningDialogImplementation communityThreadTakeDownWarningDialogImplementation = new CommunityThreadTakeDownWarningDialogImplementation();
        communityThreadTakeDownWarningDialogImplementation.A00 = context;
        communityThreadTakeDownWarningDialogImplementation.A03 = threadSummary;
        communityThreadTakeDownWarningDialogImplementation.A01 = fbUserSession;
        communityThreadTakeDownWarningDialogImplementation.A02 = C273318u.A00(100212);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return communityThreadTakeDownWarningDialogImplementation;
    }

    @NeverInline
    public static GroupThreadWarningCardImplementation A02(Context context, ThreadSummary threadSummary, int i) {
        GroupThreadWarningCardImplementation groupThreadWarningCardImplementation = new GroupThreadWarningCardImplementation();
        groupThreadWarningCardImplementation.A01 = context;
        groupThreadWarningCardImplementation.A03 = threadSummary;
        groupThreadWarningCardImplementation.A00 = i;
        groupThreadWarningCardImplementation.A02 = C273318u.A00(100623);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return groupThreadWarningCardImplementation;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0059 A[Catch: Exception -> 0x0082, all -> 0x0088, TryCatch #1 {Exception -> 0x0082, blocks: (B:47:0x0015, B:49:0x001d, B:57:0x0037, B:62:0x005c, B:64:0x0060, B:66:0x0075, B:67:0x007f, B:61:0x0059, B:50:0x0022, B:52:0x0028, B:54:0x002c, B:55:0x0031), top: B:81:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A03(C134096Ri c134096Ri) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c134096Ri.A04 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c134096Ri.A08;
            c1ye.A02("messaging.wellbeing.enforcementfairness.takedown.thread.channel.BroadcastChannelTakeDownWarningDialogImplementation");
            try {
                try {
                    Boolean boolBZU = c134096Ri.A0C.BZU("com.facebook.messaging.wellbeing.enforcementfairness.plugins.takedown.thread.WellbeingEnforcementfairnessTakedownThreadKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC134126Rl.A00 != i || (bool = AbstractC134126Rl.A01) == null) ? AbstractC134126Rl.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c134096Ri.A0A;
                        ThreadSummary threadSummary = c134096Ri.A0D;
                        C24750yX.A0G(threadSummary, 1);
                        C271918d c271918d = new C271918d(67133);
                        C2TG c2tg = (C2TG) C2TG.A00.get(threadSummary.A1T);
                        if (!C2TH.A04(threadSummary) || c2tg == null || c2tg == C2TG.A04 || !C18N.A1X(C461821h.A00((C461821h) c271918d.get()), 36317461773431329L)) {
                            obj = C1Y5.A03;
                        } else {
                            c134096Ri.A00 = A00(context, c134096Ri.A0B, threadSummary);
                            obj = C1Y5.A02;
                        }
                        c134096Ri.A04 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c134096Ri.A04 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c134096Ri.A04 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x005b A[Catch: Exception -> 0x0084, all -> 0x008a, TryCatch #1 {Exception -> 0x0084, blocks: (B:47:0x0015, B:49:0x001d, B:57:0x0037, B:62:0x005e, B:64:0x0062, B:66:0x0077, B:67:0x0081, B:61:0x005b, B:50:0x0022, B:52:0x0028, B:54:0x002c, B:55:0x0031), top: B:81:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A04(C134096Ri c134096Ri) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c134096Ri.A05 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c134096Ri.A08;
            c1ye.A02("messaging.wellbeing.enforcementfairness.takedown.thread.community.CommunityThreadTakeDownWarningDialogImplementation");
            try {
                try {
                    Boolean boolBZU = c134096Ri.A0C.BZU("com.facebook.messaging.wellbeing.enforcementfairness.plugins.takedown.thread.WellbeingEnforcementfairnessTakedownThreadKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC134126Rl.A00 != i || (bool = AbstractC134126Rl.A01) == null) ? AbstractC134126Rl.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c134096Ri.A0A;
                        ThreadSummary threadSummary = c134096Ri.A0D;
                        C24750yX.A0G(threadSummary, 1);
                        C271918d c271918d = new C271918d(67133);
                        C2TG c2tg = (C2TG) C2TG.A00.get(threadSummary.A1T);
                        if (!ThreadKey.A0i(threadSummary.A0i) || c2tg == null || c2tg == C2TG.A04 || !C18N.A1X(C461821h.A00((C461821h) c271918d.get()), 36317461773496866L)) {
                            obj = C1Y5.A03;
                        } else {
                            c134096Ri.A01 = A01(context, c134096Ri.A0B, threadSummary);
                            obj = C1Y5.A02;
                        }
                        c134096Ri.A05 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c134096Ri.A05 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c134096Ri.A05 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0038 A[Catch: Exception -> 0x00ab, all -> 0x00b1, TryCatch #1 {Exception -> 0x00ab, blocks: (B:56:0x0015, B:58:0x001d, B:68:0x003b, B:70:0x004e, B:72:0x0054, B:74:0x0058, B:76:0x005e, B:78:0x0071, B:80:0x0084, B:82:0x008a, B:84:0x009d, B:85:0x00a8, B:67:0x0038, B:59:0x0022, B:61:0x0028, B:63:0x002c, B:64:0x0031), top: B:99:0x0015, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A05(C134096Ri c134096Ri) {
        boolean zA00;
        Boolean bool;
        Object obj;
        long j;
        if (c134096Ri.A06 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c134096Ri.A08;
            c1ye.A02("messaging.wellbeing.enforcementfairness.takedown.thread.groupthread.GroupThreadLimitWarningDialogImplementation");
            try {
                try {
                    Boolean boolBZU = c134096Ri.A0C.BZU("com.facebook.messaging.wellbeing.enforcementfairness.plugins.takedown.thread.WellbeingEnforcementfairnessTakedownThreadKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC134126Rl.A00 != i || (bool = AbstractC134126Rl.A01) == null) ? AbstractC134126Rl.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c134096Ri.A0A;
                        ThreadSummary threadSummary = c134096Ri.A0D;
                        FbUserSession fbUserSession = c134096Ri.A0B;
                        C24750yX.A0G(threadSummary, 1);
                        C24750yX.A0G(fbUserSession, 2);
                        EnumC134146Rn enumC134146RnA00 = AbstractC134136Rm.A00(fbUserSession, threadSummary);
                        if (enumC134146RnA00 == null) {
                            obj = C1Y5.A03;
                            c134096Ri.A06 = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        } else {
                            if (!enumC134146RnA00.A00() && enumC134146RnA00 != EnumC134146Rn.A03) {
                                if (enumC134146RnA00.A01()) {
                                    AbstractC272018e.A05(148055);
                                    G1I g1i = new G1I(fbUserSession);
                                    ThreadKey threadKey = threadSummary.A0i;
                                    if ((!threadKey.A1L() || !C18N.A1X((C4A5) g1i.A01.getValue(), 72343338212140914L)) && (!threadKey.A1A() || !C18N.A1X((C4A5) g1i.A01.getValue(), 72343338212206451L))) {
                                    }
                                    c134096Ri.A06 = obj;
                                    j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                    }
                                }
                                obj = C1Y5.A03;
                                c134096Ri.A06 = obj;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                }
                            }
                            c134096Ri.A02 = new GroupThreadLimitWarningDialogImplementation(context, fbUserSession, threadSummary, c134096Ri.A09);
                            obj = C1Y5.A02;
                            c134096Ri.A06 = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        }
                    }
                } catch (Exception e) {
                    c134096Ri.A06 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c134096Ri.A06 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00e0 A[Catch: all -> 0x014b, TryCatch #3 {all -> 0x014b, blocks: (B:135:0x00a0, B:137:0x00aa, B:139:0x00b0, B:142:0x00b8, B:144:0x00c6, B:156:0x00f0, B:146:0x00cd, B:148:0x00d7, B:151:0x00e0), top: B:205:0x00a0, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x00f0 A[Catch: all -> 0x014b, TryCatch #3 {all -> 0x014b, blocks: (B:135:0x00a0, B:137:0x00aa, B:139:0x00b0, B:142:0x00b8, B:144:0x00c6, B:156:0x00f0, B:146:0x00cd, B:148:0x00d7, B:151:0x00e0), top: B:205:0x00a0, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0103 A[Catch: all -> 0x0153, TryCatch #0 {all -> 0x0153, blocks: (B:127:0x0075, B:129:0x007e, B:131:0x008c, B:134:0x0098, B:159:0x00f7, B:162:0x0103, B:164:0x0118, B:166:0x0128, B:168:0x0131, B:176:0x014c, B:177:0x0152, B:135:0x00a0, B:137:0x00aa, B:139:0x00b0, B:142:0x00b8, B:144:0x00c6, B:156:0x00f0, B:146:0x00cd, B:148:0x00d7, B:151:0x00e0), top: B:201:0x0075, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x015b A[Catch: Exception -> 0x0172, all -> 0x0178, TryCatch #5 {Exception -> 0x0172, blocks: (B:110:0x0015, B:112:0x001d, B:126:0x0053, B:172:0x0145, B:181:0x015e, B:182:0x0168, B:179:0x0154, B:187:0x0171, B:180:0x015b, B:113:0x0022, B:115:0x0028, B:117:0x002c, B:118:0x0031, B:124:0x004b, B:121:0x0037, B:123:0x0048, B:186:0x016e), top: B:204:0x0015, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A06(C134096Ri c134096Ri) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        boolean z;
        Integer num;
        Integer num2;
        int i;
        Integer num3;
        if (c134096Ri.A07 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c134096Ri.A08;
            c1ye.A02("messaging.wellbeing.selfremediation.threadwarning.warningcard.GroupThreadWarningCardImplementation");
            try {
                try {
                    Boolean boolBZU = c134096Ri.A0C.BZU("com.facebook.messaging.wellbeing.selfremediation.plugins.threadwarning.WellbeingSelfremediationThreadwarningKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i2 = C1Y5.A00;
                        int i3 = AbstractC134106Rj.A00;
                        if (i3 != i2 || (bool = AbstractC134106Rj.A01) == null) {
                            if (AbstractC134106Rj.A01 == null || i3 != i2) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.wellbeing.selfremediation.threadwarning.WellbeingSelfremediationThreadwarningKillSwitch");
                                try {
                                    try {
                                        AbstractC134106Rj.A01 = true;
                                        AbstractC134106Rj.A00 = i2;
                                        c1ye.A01();
                                    } catch (Throwable th) {
                                        c1ye.A01();
                                        throw th;
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC134106Rj.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        Context context = c134096Ri.A0A;
                        FbUserSession fbUserSession = c134096Ri.A0B;
                        ThreadSummary threadSummary = c134096Ri.A0D;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0G(fbUserSession, 1);
                        C24750yX.A0G(threadSummary, 2);
                        C134116Rk c134116Rk = (C134116Rk) AbstractC272018e.A05(68886);
                        C02M.A05("GroupThreadWarningCardEligibilityChecker.shouldShowWarningCard", -1706257914);
                        try {
                            ThreadKey threadKey = threadSummary.A0i;
                            boolean zA0a = ThreadKey.A0a(threadKey);
                            boolean z2 = false;
                            if (zA0a && (num3 = ((C461721e) c134116Rk.A01.A00.get()).A01) != null && num3.intValue() == 5) {
                                i = -1645776801;
                            } else {
                                C02M.A05("GroupThreadWarningCardEligibilityChecker.isEligibleThread", -593870244);
                                try {
                                    C24750yX.A0C(threadKey);
                                    boolean z3 = false;
                                    if (threadKey.A11() || threadKey.A1L()) {
                                        z = true;
                                        C0M4 c0m4 = c134116Rk.A01.A00;
                                        num = ((C461721e) c0m4.get()).A01;
                                        if (!(num == null && num.intValue() == 3) && ((num2 = ((C461721e) c0m4.get()).A01) == null || num2.intValue() != 6)) {
                                            if (!z || !C5T5.A04(threadSummary, ((FbUserSessionImpl) fbUserSession).A00)) {
                                                if (zA0a) {
                                                    if (C2TH.A04(threadSummary)) {
                                                    }
                                                    C02M.A00(-53290850);
                                                    if (z3) {
                                                        C03R c03rA00 = C6SN.A00(fbUserSession, threadSummary);
                                                        List list = (List) c03rA00.first;
                                                        List list2 = (List) c03rA00.second;
                                                        C24750yX.A0G(list, 1);
                                                        if (list.isEmpty() || !(!((C34373GKj) C273418w.A0D(c134116Rk.A00)).A02(threadSummary, list))) {
                                                            C24750yX.A0G(list2, 1);
                                                            if (!list2.isEmpty() && (!((C34374GKk) C273418w.A0D(c134116Rk.A02)).A02(threadSummary, list2))) {
                                                                z2 = true;
                                                            }
                                                            i = 507691813;
                                                        }
                                                    } else {
                                                        i = -158097390;
                                                    }
                                                }
                                            }
                                            z3 = true;
                                            C02M.A00(-53290850);
                                            if (z3) {
                                            }
                                        } else if (z) {
                                            z3 = true;
                                            C02M.A00(-53290850);
                                            if (z3) {
                                            }
                                        }
                                    } else {
                                        z = false;
                                        if (threadKey.A1N()) {
                                        }
                                        C0M4 c0m42 = c134116Rk.A01.A00;
                                        num = ((C461721e) c0m42.get()).A01;
                                        if (num == null) {
                                            if (!z) {
                                                if (zA0a) {
                                                }
                                            }
                                        } else if (!z) {
                                        }
                                    }
                                } catch (Throwable th2) {
                                    C02M.A00(2041543973);
                                    throw th2;
                                }
                            }
                            C02M.A00(i);
                            if (z2) {
                                c134096Ri.A03 = A02(context, threadSummary, c134096Ri.A09);
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            c134096Ri.A07 = obj;
                            long j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        } catch (Throwable th3) {
                            C02M.A00(-942552299);
                            throw th3;
                        }
                    }
                } catch (Exception e2) {
                    c134096Ri.A07 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th4) {
                C18P.A17(c1ye);
                throw th4;
            }
        }
        return c134096Ri.A07 != C1Y5.A03;
    }
}
