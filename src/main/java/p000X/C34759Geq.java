package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.leavecommunityrow.LeaveCommunityRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.reporting.reportcommunitysettingsrow.ReportCommunitySettingsRowImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Geq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34759Geq implements HQT {
    public int A00;
    public Context A01;
    public C0X0 A02;
    public FbUserSession A03;
    public C4H2 A04;
    public ThreadKey A05;
    public ThreadSummary A06;
    public C1YE A07;
    public HRZ A08;
    public InterfaceC30126E9m A09;
    public HPU A0A;
    public InterfaceC30127E9n A0B;
    public MigColorScheme A0C;
    public User A0D;
    public Capabilities A0E;
    public C33901cz A0F;
    public C31759Es8 A0G;
    public ImmutableList A0H;
    public LeaveCommunityRowImplementation A0I;
    public ReportCommunitySettingsRowImplementation A0J;
    public Object A0K;
    public Object A0L;
    public String[] A0M;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a0 A[Catch: Exception -> 0x00a5, all -> 0x00ab, TryCatch #1 {Exception -> 0x00a5, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x0041, B:19:0x004c, B:20:0x004e, B:23:0x0054, B:26:0x0069, B:28:0x00a2, B:27:0x00a0, B:10:0x0021), top: B:40:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.communitymessaging.communityinfo.leavecommunityrow.LeaveCommunityRowImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communityinfo.CommunitymessagingCommunityinfoKillSwitch")) == null) ? AbstractC33572Frq.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A06;
                        C33901cz c33901cz = this.A0F;
                        C24750yX.A0G(c33901cz, 2);
                        Community community = (Community) c33901cz.A01(Community.class);
                        Community community2 = (Community) c33901cz.A01(Community.class);
                        boolean zA00 = community2 != null ? AbstractC26328Cbf.A00(community2) : false;
                        if ((threadSummary != null ? threadSummary.A0c : null) != EnumC28011By.A0E || community == null) {
                            obj = C1Y5.A03;
                            this.A0K = obj;
                        } else {
                            long jA09 = AbstractC22358AkJ.A09(community);
                            String str = community.A0U;
                            C24750yX.A0C(str);
                            if (C1289065j.A01(C18O.A0c(str), jA09) && !zA00) {
                                FbUserSession fbUserSession = this.A03;
                                MigColorScheme migColorScheme = this.A0C;
                                HPU hpu = this.A0A;
                                C18O.A1L(context, 2, fbUserSession);
                                AbstractC93754aD.A1M(migColorScheme, hpu);
                                LeaveCommunityRowImplementation leaveCommunityRowImplementation = new LeaveCommunityRowImplementation();
                                leaveCommunityRowImplementation.A04 = threadSummary;
                                leaveCommunityRowImplementation.A00 = context;
                                leaveCommunityRowImplementation.A01 = fbUserSession;
                                leaveCommunityRowImplementation.A07 = c33901cz;
                                leaveCommunityRowImplementation.A06 = migColorScheme;
                                leaveCommunityRowImplementation.A05 = hpu;
                                leaveCommunityRowImplementation.A03 = C273318u.A00(82683);
                                leaveCommunityRowImplementation.A02 = C273318u.A00(83053);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0I = leaveCommunityRowImplementation;
                                obj = C1Y5.A02;
                            }
                            this.A0K = obj;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa A[Catch: Exception -> 0x00b6, all -> 0x00bc, TryCatch #2 {Exception -> 0x00b6, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:23:0x0051, B:25:0x005e, B:27:0x0068, B:29:0x0074, B:31:0x0083, B:33:0x00ac, B:32:0x00aa, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030, B:21:0x0049, B:18:0x0036, B:20:0x0046, B:37:0x00b2, B:38:0x00b5), top: B:52:0x0012, outer: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Community community;
        Boolean boolBZU;
        if (this.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.communitymessaging.reporting.reportcommunitysettingsrow.ReportCommunitySettingsRowImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.reporting.CommunitymessagingReportingKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = FRB.A00;
                        if (i2 != i || (bool = FRB.A01) == null) {
                            if (FRB.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.communitymessaging.reporting.CommunitymessagingReportingKillSwitch");
                                try {
                                    try {
                                        FRB.A01 = true;
                                        FRB.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = FRB.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        C33901cz c33901cz = this.A0F;
                        ThreadSummary threadSummary = this.A06;
                        FbUserSession fbUserSession = this.A03;
                        int iA04 = AbstractC93754aD.A04(c33901cz, fbUserSession, 0);
                        if (threadSummary == null || (community = (Community) c33901cz.A01(Community.class)) == null || !C1289065j.A00.A03(AbstractC22358AkJ.A09(community)) || !C18N.A1X(C1CO.A08(), 36322800415362427L)) {
                            obj = C1Y5.A03;
                        } else {
                            Context context = this.A01;
                            C0X0 c0x0 = this.A02;
                            C18O.A1M(context, iA04, c0x0);
                            ReportCommunitySettingsRowImplementation reportCommunitySettingsRowImplementation = new ReportCommunitySettingsRowImplementation();
                            reportCommunitySettingsRowImplementation.A02 = fbUserSession;
                            reportCommunitySettingsRowImplementation.A00 = context;
                            reportCommunitySettingsRowImplementation.A04 = threadSummary;
                            reportCommunitySettingsRowImplementation.A01 = c0x0;
                            reportCommunitySettingsRowImplementation.A05 = c33901cz;
                            reportCommunitySettingsRowImplementation.A03 = C273318u.A01(context, 65696);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0J = reportCommunitySettingsRowImplementation;
                            obj = C1Y5.A02;
                        }
                        this.A0L = obj;
                    }
                } catch (Exception e2) {
                    this.A0L = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0L != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0M;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A01() ? 1 : 0);
            int i3 = A1N;
            if (A00()) {
                i3 = A1N + 1;
            }
            this.A00 = i3;
            i2 = i3;
        }
        String[] strArr2 = new String[i2];
        char c = 0;
        if (A01()) {
            strArr2[0] = "report_community";
            c = 1;
        }
        if (A00()) {
            strArr2[c] = "leave_community_row";
        }
        this.A0M = strArr2;
        return strArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x017a A[Catch: all -> 0x018f, PHI: r1 r3
      0x017a: PHI (r1v6 long) = (r1v5 long), (r1v8 long) binds: [B:62:0x0178, B:13:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x017a: PHI (r3v4 X.Gtw) = (r3v2 X.Gtw), (r3v6 X.Gtw) binds: [B:62:0x0178, B:13:0x0073] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {all -> 0x018f, blocks: (B:3:0x0010, B:5:0x001a, B:7:0x0020, B:11:0x006b, B:63:0x017a, B:69:0x0187, B:70:0x018a, B:16:0x007a, B:18:0x0082, B:20:0x0088, B:61:0x0172, B:8:0x0028, B:10:0x0034, B:14:0x0075, B:15:0x0079, B:67:0x0185, B:21:0x0090, B:23:0x00ab, B:25:0x00af, B:26:0x00b3, B:28:0x00bd, B:32:0x00c6, B:34:0x00ca, B:35:0x00ce, B:42:0x00f5, B:43:0x00fb, B:51:0x011a, B:52:0x0120, B:59:0x0137, B:60:0x013b), top: B:77:0x0010, inners: #0 }] */
    @Override // p000X.HQT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HO0 BBK(String str) {
        int i;
        int i2;
        int i3;
        C35533Gtw c35533Gtw;
        long j;
        String str2;
        String str3;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        c1ye.A05("messaging.threadsettings.row.RowInterfaceSpec", "getRow");
        try {
            try {
                try {
                    if (str.equals("report_community") && A01()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.reporting.reportcommunitysettingsrow.ReportCommunitySettingsRowImplementation", "getRow");
                        ReportCommunitySettingsRowImplementation reportCommunitySettingsRowImplementation = this.A0J;
                        Object objA02 = reportCommunitySettingsRowImplementation.A05.A02(null, Community.class);
                        if (objA02 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        GS9 gs9A00 = GS9.A00();
                        Context context = reportCommunitySettingsRowImplementation.A00;
                        GS9.A01(context, gs9A00, 2132031629);
                        gs9A00.A02 = FND.A2E;
                        gs9A00.A00 = ReportCommunitySettingsRowImplementation.A06;
                        gs9A00.A0D = context.getString(2132031628);
                        GS9.A02(EnumC34141dR.A0n, null, gs9A00);
                        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A1h, null, null);
                        c35533Gtw = C35533Gtw.A02(gs9A00, (Community) objA02, reportCommunitySettingsRowImplementation, 16);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!str.equals("leave_community_row") || !A00()) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.communityinfo.leavecommunityrow.LeaveCommunityRowImplementation", "getRow");
                        LeaveCommunityRowImplementation leaveCommunityRowImplementation = this.A0I;
                        Community community = (Community) leaveCommunityRowImplementation.A07.A02(null, Community.class);
                        C52712Wn c52712Wn = (C52712Wn) AbstractC29061Hl.A06(leaveCommunityRowImplementation.A01, 67855);
                        long j2 = 0;
                        boolean zA00 = c52712Wn.A00(47, (community == null || (str3 = community.A0U) == null) ? 0L : Long.parseLong(str3));
                        ThreadSummary threadSummary = leaveCommunityRowImplementation.A04;
                        ThreadKey threadKey = threadSummary != null ? threadSummary.A0i : null;
                        if (community != null && (str2 = community.A0U) != null) {
                            j2 = Long.parseLong(str2);
                        }
                        boolean z = !c52712Wn.A00(3, j2);
                        C03G c03g = new C03G();
                        Context context2 = leaveCommunityRowImplementation.A00;
                        c03g.element = C18N.A0t(context2, 2132019771);
                        if (zA00) {
                            i = 2132019777;
                            if (!z) {
                                i = 2132019775;
                            }
                        } else {
                            if (z) {
                                i = 2132019773;
                            }
                            C03G c03g2 = new C03G();
                            c03g2.element = C18N.A0t(context2, 2132019770);
                            if (zA00) {
                                i2 = 2132019772;
                                if (!z) {
                                }
                                String strA0t = C18N.A0t(context2, 2132021534);
                                if (zA00) {
                                    i3 = 2132024662;
                                    if (!z) {
                                        i3 = 2132024646;
                                    }
                                } else {
                                    if (z) {
                                        i3 = 2132021560;
                                    }
                                    GS9 gs9A002 = GS9.A00();
                                    gs9A002.A05(strA0t);
                                    gs9A002.A02 = FND.A1Q;
                                    gs9A002.A00 = 18089786L;
                                    EnumC34141dR enumC34141dR = EnumC34141dR.A1z;
                                    EnumC45781zm enumC45781zm = EnumC45781zm.A0F;
                                    GS9.A02(enumC34141dR, enumC45781zm, gs9A002);
                                    gs9A002.A05 = new GL2(null, null, EnumC34131dQ.A4e, enumC45781zm, null);
                                    gs9A002.A01 = new ViewOnClickListenerC27926DEz(1, community, c03g2, c03g, leaveCommunityRowImplementation, threadKey);
                                    gs9A002.A09 = CJ8.DESTRUCTIVE;
                                    c35533Gtw = new C35533Gtw(gs9A002);
                                    j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, 820237276);
                                    }
                                }
                                strA0t = context2.getString(i3);
                                GS9 gs9A0022 = GS9.A00();
                                gs9A0022.A05(strA0t);
                                gs9A0022.A02 = FND.A1Q;
                                gs9A0022.A00 = 18089786L;
                                EnumC34141dR enumC34141dR2 = EnumC34141dR.A1z;
                                EnumC45781zm enumC45781zm2 = EnumC45781zm.A0F;
                                GS9.A02(enumC34141dR2, enumC45781zm2, gs9A0022);
                                gs9A0022.A05 = new GL2(null, null, EnumC34131dQ.A4e, enumC45781zm2, null);
                                gs9A0022.A01 = new ViewOnClickListenerC27926DEz(1, community, c03g2, c03g, leaveCommunityRowImplementation, threadKey);
                                gs9A0022.A09 = CJ8.DESTRUCTIVE;
                                c35533Gtw = new C35533Gtw(gs9A0022);
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                }
                            } else {
                                i2 = 2132019776;
                                if (!z) {
                                    i2 = 2132019774;
                                }
                            }
                            c03g2.element = context2.getString(i2);
                            String strA0t2 = C18N.A0t(context2, 2132021534);
                            if (zA00) {
                            }
                            strA0t2 = context2.getString(i3);
                            GS9 gs9A00222 = GS9.A00();
                            gs9A00222.A05(strA0t2);
                            gs9A00222.A02 = FND.A1Q;
                            gs9A00222.A00 = 18089786L;
                            EnumC34141dR enumC34141dR22 = EnumC34141dR.A1z;
                            EnumC45781zm enumC45781zm22 = EnumC45781zm.A0F;
                            GS9.A02(enumC34141dR22, enumC45781zm22, gs9A00222);
                            gs9A00222.A05 = new GL2(null, null, EnumC34131dQ.A4e, enumC45781zm22, null);
                            gs9A00222.A01 = new ViewOnClickListenerC27926DEz(1, community, c03g2, c03g, leaveCommunityRowImplementation, threadKey);
                            gs9A00222.A09 = CJ8.DESTRUCTIVE;
                            c35533Gtw = new C35533Gtw(gs9A00222);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        }
                        c03g.element = context2.getString(i);
                        C03G c03g22 = new C03G();
                        c03g22.element = C18N.A0t(context2, 2132019770);
                        if (zA00) {
                        }
                        c03g22.element = context2.getString(i2);
                        String strA0t22 = C18N.A0t(context2, 2132021534);
                        if (zA00) {
                        }
                        strA0t22 = context2.getString(i3);
                        GS9 gs9A002222 = GS9.A00();
                        gs9A002222.A05(strA0t22);
                        gs9A002222.A02 = FND.A1Q;
                        gs9A002222.A00 = 18089786L;
                        EnumC34141dR enumC34141dR222 = EnumC34141dR.A1z;
                        EnumC45781zm enumC45781zm222 = EnumC45781zm.A0F;
                        GS9.A02(enumC34141dR222, enumC45781zm222, gs9A002222);
                        gs9A002222.A05 = new GL2(null, null, EnumC34131dQ.A4e, enumC45781zm222, null);
                        gs9A002222.A01 = new ViewOnClickListenerC27926DEz(1, community, c03g22, c03g, leaveCommunityRowImplementation, threadKey);
                        gs9A002222.A09 = CJ8.DESTRUCTIVE;
                        c35533Gtw = new C35533Gtw(gs9A002222);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                        }
                    }
                    return c35533Gtw;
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

    @Override // p000X.HQT
    public ImmutableList BBQ(String str) {
        C18N.A19();
        return ECK.A13(this.A07);
    }

    @Override // p000X.HQT
    public C31788EtO BPD(String str) {
        C18N.A19();
        return ECI.A0g(this.A07);
    }
}
