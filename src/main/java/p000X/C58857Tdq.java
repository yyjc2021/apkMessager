package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.plugins.core.threadsettings.shareactivitybutton.ThreadSettingsShareAiGroupActivityButton;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsaction.MuteUnmuteAction;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tdq */
/* loaded from: classes11.dex */
public final class C58857Tdq implements HQS {
    public int A00;
    public Context A01;
    public AbstractC10740Re A02;
    public C0X0 A03;
    public FbUserSession A04;
    public C4H2 A05;
    public ThreadKey A06;
    public ThreadSummary A07;
    public C1YE A08;
    public HRZ A09;
    public InterfaceC30126E9m A0A;
    public HPU A0B;
    public InterfaceC30127E9n A0C;
    public User A0D;
    public Capabilities A0E;
    public C33901cz A0F;
    public ThreadSettingsShareAiGroupActivityButton A0G;
    public MuteUnmuteAction A0H;
    public Object A0I;
    public Object A0J;
    public String[] A0K;

    /* JADX WARN: Removed duplicated region for block: B:68:0x0064 A[Catch: Exception -> 0x0069, all -> 0x006f, TryCatch #1 {Exception -> 0x0069, blocks: (B:48:0x0012, B:50:0x0016, B:52:0x001c, B:55:0x0027, B:58:0x003d, B:61:0x0044, B:63:0x0053, B:65:0x005d, B:69:0x0066, B:67:0x0063, B:68:0x0064, B:53:0x0021), top: B:83:0x0012, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0I == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.aibot.core.threadsettings.shareactivitybutton.ThreadSettingsShareAiGroupActivityButton");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Capabilities capabilities = this.A0E;
                        ThreadSummary threadSummary = this.A07;
                        AbstractC93754aD.A1K(capabilities, this.A04);
                        if (!capabilities.A00(270) || threadSummary == null || threadSummary.A1V == null) {
                            obj = C1Y5.A03;
                            this.A0I = obj;
                        } else {
                            C272118f.A01(67762);
                            if (C18N.A1X(C1CO.A03(), 72342406204367610L)) {
                                ThreadSettingsShareAiGroupActivityButton threadSettingsShareAiGroupActivityButton = new ThreadSettingsShareAiGroupActivityButton();
                                threadSettingsShareAiGroupActivityButton.A00 = threadSummary;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0G = threadSettingsShareAiGroupActivityButton;
                                obj = C1Y5.A02;
                            }
                            this.A0I = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0I = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0I != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0025 A[Catch: Exception -> 0x0049, all -> 0x004f, TryCatch #0 {Exception -> 0x0049, blocks: (B:38:0x000f, B:40:0x0013, B:42:0x0019, B:47:0x0028, B:49:0x0036, B:50:0x0046, B:46:0x0025, B:43:0x001e), top: B:62:0x000f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Object obj;
        Boolean boolBZU;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA0j = AbstractC56224RyX.A0j(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0j)) == null) ? AbstractC44813L6s.A1L(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A04;
                        Capabilities capabilities = this.A0E;
                        ThreadKey threadKey = this.A06;
                        ThreadSummary threadSummary = this.A07;
                        if (AbstractC33227Fm3.A00(fbUserSession, threadKey, threadSummary, capabilities)) {
                            this.A0H = AbstractC33228Fm4.A00(this.A01, this.A03, fbUserSession, threadKey, threadSummary, this.A09, this.A0F);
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

    @Override // p000X.HQS
    public C209469xc AX8(String str) {
        C209469xc c209469xcA00;
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        String strA0i = AbstractC56224RyX.A0i(c1ye);
        try {
            try {
                try {
                    if (str.equals("share_ai_group_activity") && A00()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.aibot.core.threadsettings.shareactivitybutton.ThreadSettingsShareAiGroupActivityButton", strA0i);
                        ThreadSummary threadSummary = this.A0G.A00;
                        if (threadSummary == null || threadSummary.A1V == null) {
                            throw AnonymousClass001.A0O();
                        }
                        TXr tXr = TXr.A00;
                        C2N6.A07(tXr, "clickListener");
                        c209469xcA00 = new C209469xc(null, tXr, EnumC34141dR.A3C, 2132018228, 2132018229, true, false, false);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!AbstractC56224RyX.A1V(str) || !A01()) {
                            return null;
                        }
                        AbstractC56224RyX.A19(c1ye, strA0i, atomicIntegerA15);
                        c209469xcA00 = this.A0H.A00();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return c209469xcA00;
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

    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    @Override // p000X.HQS
    public String[] B1f() {
        String[] strArr = this.A0K;
        if (strArr == null) {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                int i3 = A1N;
                if (A01()) {
                    i3 = A1N + 1;
                }
                this.A00 = i3;
                i2 = i3;
            }
            strArr = new String[i2];
            int i4 = 0;
            if (A00()) {
                strArr[0] = "share_ai_group_activity";
                i4 = 1;
            }
            AbstractC56224RyX.A1P(strArr, A01() ? 1 : 0, i4);
            this.A0K = strArr;
        }
        return strArr;
    }

    @Override // p000X.HQS
    public C31732ErX BPC(String str) {
        C18N.A19();
        return AbstractC56224RyX.A0d(this.A08);
    }

    @Override // p000X.HQS
    public HOZ Bub(String str) {
        C18N.A19();
        return AbstractC56226RyZ.A0d(this.A08);
    }
}
