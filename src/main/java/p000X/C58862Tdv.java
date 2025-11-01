package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.plugins.core.threadsettings.addmembersaction.AddMembersThreadSettingsAction;
import com.facebook.messaging.marketplace.plugins.threadsettings.threadsettingsaction.ViewListingThreadSettingsAction;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsaction.MuteUnmuteAction;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Tdv */
/* loaded from: classes11.dex */
public final class C58862Tdv implements HQS {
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
    public AddMembersThreadSettingsAction A0G;
    public ViewListingThreadSettingsAction A0H;
    public MuteUnmuteAction A0I;
    public Object A0J;
    public Object A0K;
    public Object A0L;
    public String[] A0M;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0028 A[Catch: Exception -> 0x004a, all -> 0x0050, TryCatch #1 {Exception -> 0x004a, blocks: (B:37:0x0012, B:39:0x0016, B:41:0x001c, B:46:0x002b, B:48:0x003b, B:49:0x0047, B:45:0x0028, B:42:0x0021), top: B:61:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.groups.core.threadsettings.addmembersaction.AddMembersThreadSettingsAction");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A04;
                        Context context = this.A01;
                        Capabilities capabilities = this.A0E;
                        ThreadKey threadKey = this.A06;
                        ThreadSummary threadSummary = this.A07;
                        if (AbstractC57509Spc.A00(threadKey, threadSummary, capabilities)) {
                            this.A0G = AbstractC33101Fjx.A00(context, this.A02, fbUserSession, threadKey, threadSummary, this.A09);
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

    /* JADX WARN: Removed duplicated region for block: B:56:0x003b A[Catch: Exception -> 0x0059, all -> 0x005f, TryCatch #0 {Exception -> 0x0059, blocks: (B:43:0x0016, B:45:0x001a, B:47:0x0020, B:57:0x003e, B:59:0x004c, B:60:0x0056, B:56:0x003b, B:48:0x0025, B:50:0x002b, B:52:0x002f, B:53:0x0034), top: B:72:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA00 = AbstractC165597oP.A00(34);
            c1ye.A02("messaging.marketplace.threadsettings.threadsettingsaction.ViewListingThreadSettingsAction");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47575Mkf.A00 != i || (bool = AbstractC47575Mkf.A01) == null) ? AbstractC47575Mkf.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        ThreadKey threadKey = this.A06;
                        C33901cz c33901cz = this.A0F;
                        FbUserSession fbUserSession = this.A04;
                        if (AbstractC57514Spt.A00(fbUserSession, threadKey, c33901cz)) {
                            this.A0H = AbstractC33145Fki.A00(context, fbUserSession, threadKey, this.A09, c33901cz);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:46:0x0025 A[Catch: Exception -> 0x0049, all -> 0x004f, TryCatch #0 {Exception -> 0x0049, blocks: (B:38:0x000f, B:40:0x0013, B:42:0x0019, B:47:0x0028, B:49:0x0036, B:50:0x0046, B:46:0x0025, B:43:0x001e), top: B:62:0x000f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Object obj;
        Boolean boolBZU;
        if (this.A0L == null) {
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
                            this.A0I = AbstractC33228Fm4.A00(this.A01, this.A03, fbUserSession, threadKey, threadSummary, this.A09, this.A0F);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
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
                    if (str.equals("add_members") && A00()) {
                        AbstractC56224RyX.A17(c1ye, strA0i, atomicIntegerA15);
                        c209469xcA00 = this.A0G.A00();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!AbstractC56224RyX.A1V(str) || !A02()) {
                            return null;
                        }
                        AbstractC56224RyX.A19(c1ye, strA0i, atomicIntegerA15);
                        c209469xcA00 = this.A0I.A00();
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

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    @Override // p000X.HQS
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
            int i4 = i3;
            if (A02()) {
                i4 = i3 + 1;
            }
            this.A00 = i4;
            i2 = i4;
        }
        String[] strArr2 = new String[i2];
        int i5 = 0;
        if (A01()) {
            strArr2[0] = "view_listing";
            i5 = 1;
        }
        if (A00()) {
            strArr2[i5] = "add_members";
            i5++;
        }
        AbstractC56224RyX.A1P(strArr2, A02() ? 1 : 0, i5);
        this.A0M = strArr2;
        return strArr2;
    }

    @Override // p000X.HQS
    public C31732ErX BPC(String str) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.threadsettings.actionbutton.ActionButtonInterfaceSpec", "getXappActionButton");
        try {
            if (!str.equals("view_listing") || !A01()) {
                return null;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.marketplace.threadsettings.threadsettingsaction.ViewListingThreadSettingsAction", "getXappActionButton");
            try {
                try {
                    return ViewListingThreadSettingsAction.A00();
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

    @Override // p000X.HQS
    public HOZ Bub(String str) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.threadsettings.actionbutton.ActionButtonInterfaceSpec", "onClick");
        try {
            if (!str.equals("view_listing") || !A01()) {
                return null;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.marketplace.threadsettings.threadsettingsaction.ViewListingThreadSettingsAction", "onClick");
            try {
                try {
                    return new C35893H6f(this.A0H, 5);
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
}
