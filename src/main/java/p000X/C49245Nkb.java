package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.bugreporter.plugins.threadsettings.reportbugrow.ReportBugRowImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.reportingenforcement.plugins.frx.threadsettingsrow.ThreadSettingsFeedbackAndReportingRow;
import com.facebook.messaging.wellbeing.selfremediation.ignore.plugins.core.threadsettingsrow.IgnoreMessagesThreadSettingsRow;
import com.facebook.messaging.wellbeing.selfremediation.plugins.block.threadsettingsrow.blockuser.ThreadSettingsBlockUserRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Nkb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49245Nkb implements HQT {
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
    public ReportBugRowImplementation A0I;
    public ThreadSettingsFeedbackAndReportingRow A0J;
    public IgnoreMessagesThreadSettingsRow A0K;
    public ThreadSettingsBlockUserRow A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public String[] A0Q;

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c A[Catch: Exception -> 0x0041, all -> 0x0047, TryCatch #1 {Exception -> 0x0041, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:12:0x0024, B:14:0x0030, B:16:0x003e, B:15:0x003c, B:10:0x001e), top: B:28:0x000f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0M == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0a = AbstractC44811L6q.A0a(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0a)) == null) ? GPO.A01(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        if (Fi8.A00(this.A03, this.A05, this.A06)) {
                            this.A0I = new ReportBugRowImplementation(this.A01);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0M = obj;
                    }
                } catch (Exception e) {
                    this.A0M = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0M != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x0045, all -> 0x004b, TryCatch #1 {Exception -> 0x0045, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x003a, B:17:0x0042, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Object obj;
        Boolean boolBZU;
        if (this.A0N == null) {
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
                            this.A0J = AbstractC33416FpH.A00(context, fbUserSession, threadSummary);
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[Catch: Exception -> 0x004d, all -> 0x0053, TryCatch #1 {Exception -> 0x004d, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:14:0x002e, B:16:0x003a, B:17:0x004a, B:13:0x002b, B:10:0x0024), top: B:29:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Object obj;
        Boolean boolBZU;
        if (this.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(5);
            c1ye.A02("messaging.wellbeing.selfremediation.ignore.core.threadsettingsrow.IgnoreMessagesThreadSettingsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? ECJ.A1X(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A03;
                        Capabilities capabilities = this.A0E;
                        ThreadSummary threadSummary = this.A06;
                        if (IgnoreMessagesThreadSettingsRow.A00(threadSummary, capabilities)) {
                            this.A0K = AbstractC33443Fpi.A00(this.A01, this.A02, fbUserSession, this.A05, threadSummary, this.A0A);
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

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c A[Catch: Exception -> 0x0041, all -> 0x0047, TryCatch #1 {Exception -> 0x0041, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:12:0x0024, B:14:0x0030, B:16:0x003e, B:15:0x003c, B:10:0x001e), top: B:28:0x000f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        Object obj;
        Boolean boolBZU;
        if (this.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0c = AbstractC44811L6q.A0c(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0c)) == null) ? GHM.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Capabilities capabilities = this.A0E;
                        User user = this.A0D;
                        if (AbstractC47240Men.A00(user, capabilities, this.A0F)) {
                            this.A0L = new ThreadSettingsBlockUserRow(this.A01, user);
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

    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0Q;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A02() ? 1 : 0);
            int i3 = A1N;
            if (A03()) {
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
            this.A00 = i5;
            i2 = i5;
        }
        String[] strArr2 = new String[i2];
        int i6 = 0;
        if (A02()) {
            strArr2[0] = "ignore_messages";
            i6 = 1;
        }
        if (A03()) {
            strArr2[i6] = "block_row";
            i6++;
        }
        if (A00()) {
            strArr2[i6] = "report_bug_row";
            i6++;
        }
        if (A01()) {
            strArr2[i6] = "feedback_and_report_row";
        }
        this.A0Q = strArr2;
        return strArr2;
    }

    @Override // p000X.HQT
    public HO0 BBK(String str) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Y = AbstractC44811L6q.A0Y(c1ye);
        try {
            if (!str.equals("ignore_messages") || !A02()) {
                return null;
            }
            AbstractC44811L6q.A15(c1ye, strA0Y, atomicIntegerA15);
            try {
                try {
                    return this.A0K.A01();
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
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
        C31788EtO c31788EtOA01;
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Z = AbstractC44811L6q.A0Z(c1ye);
        try {
            try {
                try {
                    if (str.equals("block_row") && A03()) {
                        AbstractC44811L6q.A12(c1ye, strA0Z, atomicIntegerA15);
                        c31788EtOA01 = this.A0L.A00();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("report_bug_row") && A00()) {
                        AbstractC44811L6q.A1L(c1ye, strA0Z, atomicIntegerA15);
                        c31788EtOA01 = this.A0I.A00();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!AbstractC44810L6p.A1Y(str) || !A01()) {
                            return null;
                        }
                        AbstractC44811L6q.A1H(c1ye, strA0Z, atomicIntegerA15);
                        c31788EtOA01 = this.A0J.A01();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return c31788EtOA01;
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
