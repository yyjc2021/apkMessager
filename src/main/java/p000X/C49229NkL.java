package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.graph.plugins.sharecontact.entrypoints.threadsettingsrow.ThreadSettingsShareContactRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.messages.plugins.core.threadsettingsrow.ThreadSettingsSearchInConversationRow;
import com.facebook.messaging.sharedcontent.plugins.core.threadsettingsrow.ThreadSettingsSharedContentRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.NkL, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49229NkL implements HQT {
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
    public ThreadSettingsShareContactRow A0I;
    public Object A0J;
    public Object A0K;
    public Object A0L;
    public String[] A0M;

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b A[Catch: Exception -> 0x0057, all -> 0x005d, TryCatch #0 {Exception -> 0x0057, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:19:0x003e, B:21:0x004c, B:22:0x0054, B:18:0x003b, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:34:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(11);
            c1ye.A02("messaging.graph.sharecontact.entrypoints.threadsettingsrow.ThreadSettingsShareContactRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47572Mkc.A00 != i || (bool = AbstractC47572Mkc.A01) == null) ? AbstractC47572Mkc.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = this.A05;
                        User user = this.A0D;
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        if (AbstractC33093Fjp.A00(fbUserSession, threadKey, user)) {
                            this.A0I = AbstractC47195Me4.A00(context, fbUserSession, user);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0J = obj;
                    }
                } catch (Exception e) {
                    this.A0J = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0J != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x003b, all -> 0x0041, TryCatch #1 {Exception -> 0x003b, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x0036, B:17:0x0038, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Boolean boolBZU;
        if (this.A0K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0o = AbstractC44810L6p.A0o(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0o)) == null) ? AbstractC48590NBg.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsSearchInConversationRow.A01(this.A03, this.A05, this.A06, this.A0E) ? C1Y5.A02 : C1Y5.A03;
                        this.A0K = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x0039, all -> 0x003f, TryCatch #0 {Exception -> 0x0039, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x0034, B:17:0x0036, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Boolean boolBZU;
        if (this.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0b = AbstractC44811L6q.A0b(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0b)) == null) ? AbstractC48591NBh.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsSharedContentRow.A01(this.A03, this.A06, this.A0E) ? C1Y5.A02 : C1Y5.A03;
                        this.A0L = obj;
                    }
                } catch (Exception e) {
                    this.A0L = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0L != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0M;
        if (strArr == null) {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A02() ? 1 : 0);
                int i3 = A1N;
                if (A01()) {
                    i3 = A1N + 1;
                }
                int i4 = i3;
                if (A00()) {
                    i4 = i3 + 1;
                }
                this.A00 = i4;
                i2 = i4;
            }
            strArr = new String[i2];
            boolean zA1U = AbstractC44813L6s.A1U(strArr, A02() ? 1 : 0);
            boolean zA01 = A01();
            int iA05 = AbstractC44812L6r.A05(strArr, zA01 ? 1 : 0, zA1U ? 1 : 0);
            if (A00()) {
                strArr[iA05] = "share_contact_row";
            }
            this.A0M = strArr;
        }
        return strArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0080, code lost:
    
        if (com.facebook.systrace.Systrace.A0F(r1) != false) goto L35;
     */
    @Override // p000X.HQT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HO0 BBK(String str) {
        C35533Gtw c35533GtwA00;
        long j;
        Throwable th;
        long j2;
        boolean zA0F;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Y = AbstractC44811L6q.A0Y(c1ye);
        try {
            if (!AbstractC44810L6p.A1W(str) || !A02()) {
                try {
                    try {
                        if (AbstractC44810L6p.A1Z(str) && A01()) {
                            AbstractC44811L6q.A1G(c1ye, strA0Y, atomicIntegerA15);
                            c35533GtwA00 = ThreadSettingsSearchInConversationRow.A00(this.A01, this.A06);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        } else {
                            if (!str.equals("share_contact_row") || !A00()) {
                                return null;
                            }
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.graph.sharecontact.entrypoints.threadsettingsrow.ThreadSettingsShareContactRow", strA0Y);
                            c35533GtwA00 = this.A0I.A00();
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        }
                        return c35533GtwA00;
                    } finally {
                        th = th;
                        if (!zA0F) {
                        }
                        C0CT.A00(j2, 820237276);
                        throw th;
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
            AbstractC44811L6q.A17(c1ye, strA0Y, atomicIntegerA15);
            try {
                try {
                    Context context = this.A01;
                    User user = this.A0D;
                    c35533GtwA00 = ThreadSettingsSharedContentRow.A00(context, this.A03, this.A06, this.A0B, user);
                    j = c1ye.A00;
                } catch (Exception e2) {
                    throw e2;
                }
            } catch (Throwable th2) {
                th = th2;
                j2 = c1ye.A00;
                if (!Systrace.A0F(j2)) {
                    throw th;
                }
                C0CT.A00(j2, 820237276);
                throw th;
            }
            C0CT.A00(j, 820237276);
            return c35533GtwA00;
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
