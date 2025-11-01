package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.pausechat.pausechatthreadsettingrow.PauseChatThreadSettingRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.pausechat.unpausechatthreadsettingrow.UnpauseChatThreadSettingRowImplementation;
import com.facebook.messaging.groups.plugins.leavegroup.threadsettingsrow.ThreadSettingsLeaveGroupRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threaddelete.plugins.threadsettingsrow.deleteconversation.ThreadSettingsDeleteConversationRow;
import com.facebook.messaging.wellbeing.reportingenforcement.plugins.frx.threadsettingsrow.ThreadSettingsFeedbackAndReportingRow;
import com.facebook.messaging.wellbeing.selfremediation.plugins.block.threadsettingsrow.blockgroupmember.ThreadSettingsGroupBlockMemberRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Nkg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49250Nkg implements HQT {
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
    public PauseChatThreadSettingRowImplementation A0I;
    public UnpauseChatThreadSettingRowImplementation A0J;
    public ThreadSettingsLeaveGroupRow A0K;
    public ThreadSettingsFeedbackAndReportingRow A0L;
    public ThreadSettingsGroupBlockMemberRow A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public Object A0S;
    public String[] A0T;

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[Catch: Exception -> 0x0049, all -> 0x004f, TryCatch #0 {Exception -> 0x0049, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:14:0x002e, B:16:0x003a, B:17:0x0046, B:13:0x002b, B:10:0x0024), top: B:29:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(2);
            c1ye.A02("messaging.communitymessaging.pausechat.pausechatthreadsettingrow.PauseChatThreadSettingRowImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC44813L6s.A1F(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A06;
                        FbUserSession fbUserSession = this.A03;
                        if (Fiw.A00(fbUserSession, threadSummary)) {
                            this.A0I = AbstractC33040Fix.A00(context, this.A02, fbUserSession, threadSummary, this.A0C);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0N = obj;
                    }
                } catch (Exception e) {
                    this.A0N = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0N != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042 A[Catch: Exception -> 0x0047, all -> 0x004d, TryCatch #0 {Exception -> 0x0047, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:12:0x002a, B:14:0x0036, B:16:0x0044, B:15:0x0042, B:10:0x0024), top: B:28:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Object obj;
        Boolean boolBZU;
        if (this.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(2);
            c1ye.A02("messaging.communitymessaging.pausechat.unpausechatthreadsettingrow.UnpauseChatThreadSettingRowImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC44813L6s.A1F(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A06;
                        FbUserSession fbUserSession = this.A03;
                        if (AbstractC33041Fiy.A00(fbUserSession, threadSummary)) {
                            this.A0J = new UnpauseChatThreadSettingRowImplementation(context, fbUserSession, threadSummary, this.A0C);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0O = obj;
                    }
                } catch (Exception e) {
                    this.A0O = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0O != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[Catch: Exception -> 0x0047, all -> 0x004d, TryCatch #0 {Exception -> 0x0047, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:14:0x002e, B:16:0x003c, B:17:0x0044, B:13:0x002b, B:10:0x0024), top: B:29:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Object obj;
        Boolean boolBZU;
        if (this.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(4);
            c1ye.A02("messaging.groups.leavegroup.threadsettingsrow.ThreadSettingsLeaveGroupRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC44813L6s.A1I(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        C31759Es8 c31759Es8 = this.A0G;
                        Capabilities capabilities = this.A0E;
                        ThreadSummary threadSummary = this.A06;
                        if (ThreadSettingsLeaveGroupRow.A00(context, threadSummary, capabilities, c31759Es8)) {
                            this.A0K = AbstractC47197Me6.A00(context, threadSummary, c31759Es8);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0P = obj;
                    }
                } catch (Exception e) {
                    this.A0P = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0P != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034 A[Catch: Exception -> 0x0046, all -> 0x004c, TryCatch #0 {Exception -> 0x0046, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:19:0x0037, B:21:0x0041, B:22:0x0043, B:18:0x0034, B:10:0x001e, B:12:0x0024, B:14:0x0028, B:15:0x002d), top: B:34:0x000f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0Q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0m = AbstractC44810L6p.A0m(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA0m)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47584Mko.A00 != i || (bool = AbstractC47584Mko.A01) == null) ? AbstractC47584Mko.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Object obj = ThreadSettingsDeleteConversationRow.A01(this.A03, this.A06) ? C1Y5.A02 : C1Y5.A03;
                        this.A0Q = obj;
                    }
                } catch (Exception e) {
                    this.A0Q = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0Q != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x0045, all -> 0x004b, TryCatch #1 {Exception -> 0x0045, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x003a, B:17:0x0042, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        Object obj;
        Boolean boolBZU;
        if (this.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0p = AbstractC44810L6p.A0p(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0p)) == null) ? GHL.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        Capabilities capabilities = this.A0E;
                        ThreadSummary threadSummary = this.A06;
                        User user = this.A0D;
                        C33901cz c33901cz = this.A0F;
                        FbUserSession fbUserSession = this.A03;
                        if (ThreadSettingsFeedbackAndReportingRow.A00(context, fbUserSession, threadSummary, user, capabilities, c33901cz)) {
                            this.A0L = AbstractC33416FpH.A00(context, fbUserSession, threadSummary);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0R = obj;
                    }
                } catch (Exception e) {
                    this.A0R = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0R != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a A[Catch: Exception -> 0x003f, all -> 0x0045, TryCatch #0 {Exception -> 0x003f, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:12:0x0024, B:14:0x002e, B:16:0x003c, B:15:0x003a, B:10:0x001e), top: B:28:0x000f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        Object obj;
        Boolean boolBZU;
        if (this.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0d = AbstractC44811L6q.A0d(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0d)) == null) ? GHM.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        if (AbstractC47239Mem.A00(this.A06, this.A0E)) {
                            this.A0M = new ThreadSettingsGroupBlockMemberRow(this.A01);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0S = obj;
                    }
                } catch (Exception e) {
                    this.A0S = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0S != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [boolean, int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0T;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A05() ? 1 : 0);
            int i3 = A1N;
            if (A04()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A00()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A01()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A02()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A03()) {
                i7 = i6 + 1;
            }
            this.A00 = i7;
            i2 = i7;
        }
        String[] strArr2 = new String[i2];
        boolean zA1W = AbstractC44813L6s.A1W(strArr2, A05() ? 1 : 0);
        boolean zA04 = A04();
        int iA03 = AbstractC44812L6r.A03(strArr2, zA04 ? 1 : 0, zA1W ? 1 : 0);
        if (A00()) {
            strArr2[iA03] = "pause_chat";
            iA03++;
        }
        if (A01()) {
            strArr2[iA03] = "resume_chat";
            iA03++;
        }
        if (A02()) {
            strArr2[iA03] = "leave_group_row";
            iA03++;
        }
        AbstractC44810L6p.A1R(strArr2, A03() ? 1 : 0, iA03);
        this.A0T = strArr2;
        return strArr2;
    }

    @Override // p000X.HQT
    public HO0 BBK(String str) {
        C35533Gtw c35533GtwA00;
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Y = AbstractC44811L6q.A0Y(c1ye);
        try {
            try {
                try {
                    if (str.equals("pause_chat") && A00()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.pausechat.pausechatthreadsettingrow.PauseChatThreadSettingRowImplementation", strA0Y);
                        c35533GtwA00 = this.A0I.A00();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!str.equals("resume_chat") || !A01()) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.pausechat.unpausechatthreadsettingrow.UnpauseChatThreadSettingRowImplementation", strA0Y);
                        c35533GtwA00 = this.A0J.A00();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return c35533GtwA00;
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
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Z = AbstractC44811L6q.A0Z(c1ye);
        C31788EtO c31788EtOA00 = null;
        try {
            try {
                try {
                    if (str.equals("group_block_member_row") && A05()) {
                        AbstractC44811L6q.A13(c1ye, strA0Z, atomicIntegerA15);
                        c31788EtOA00 = this.A0M.A00();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (AbstractC44810L6p.A1Y(str) && A04()) {
                        AbstractC44811L6q.A1H(c1ye, strA0Z, atomicIntegerA15);
                        c31788EtOA00 = this.A0L.A01();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("leave_group_row") && A02()) {
                        AbstractC44811L6q.A16(c1ye, strA0Z, atomicIntegerA15);
                        c31788EtOA00 = this.A0K.A01();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("delete_conversation_row") && A03()) {
                        AbstractC44811L6q.A14(c1ye, strA0Z, atomicIntegerA15);
                        c31788EtOA00 = ThreadSettingsDeleteConversationRow.A00(this.A01, this.A06);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return c31788EtOA00;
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
}
