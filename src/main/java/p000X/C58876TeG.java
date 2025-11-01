package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.bugreporter.plugins.threadsettings.reportbugmenuitem.ReportBugMenuItemImplementation;
import com.facebook.messaging.chatheads.plugins.core.threadsettingsmenuitem.OpenChatHeadMenuItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threaddelete.plugins.threadsettingsmenuitem.deleteconversation.ThreadSettingsDeleteConversationMenuItem;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.TeG */
/* loaded from: classes11.dex */
public final class C58876TeG implements InterfaceC36369HPu {
    public int A00;
    public Context A01;
    public C0X0 A02;
    public FbUserSession A03;
    public C4H2 A04;
    public InterfaceC875145m A05;
    public ThreadKey A06;
    public ThreadSummary A07;
    public C1YE A08;
    public InterfaceC30126E9m A09;
    public HPU A0A;
    public InterfaceC30127E9n A0B;
    public User A0C;
    public Capabilities A0D;
    public C33901cz A0E;
    public ReportBugMenuItemImplementation A0F;
    public OpenChatHeadMenuItem A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;
    public int[] A0K;

    /* JADX WARN: Removed duplicated region for block: B:47:0x0041 A[Catch: Exception -> 0x0046, all -> 0x004c, TryCatch #0 {Exception -> 0x0046, blocks: (B:37:0x0016, B:39:0x001a, B:41:0x0020, B:44:0x002b, B:46:0x0035, B:48:0x0043, B:47:0x0041, B:42:0x0025), top: B:60:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0H == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA00 = AbstractC165597oP.A00(10);
            c1ye.A02("messaging.bugreporter.threadsettings.reportbugmenuitem.ReportBugMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? GPO.A01(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        if (Fi7.A00(this.A03, this.A07)) {
                            this.A0F = new ReportBugMenuItemImplementation(this.A06);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0H = obj;
                    }
                } catch (Exception e) {
                    this.A0H = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0H != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x003d A[Catch: Exception -> 0x0042, all -> 0x0048, TryCatch #1 {Exception -> 0x0042, blocks: (B:36:0x0012, B:38:0x0016, B:40:0x001c, B:43:0x0027, B:45:0x0033, B:47:0x003f, B:46:0x003d, B:41:0x0021), top: B:59:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Object obj;
        Boolean boolBZU;
        if (this.A0I == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.chatheads.core.threadsettingsmenuitem.OpenChatHeadMenuItem");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.chatheads.plugins.core.ChatheadsCoreKillSwitch")) == null) ? AbstractC56225RyY.A1T(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A07;
                        FbUserSession fbUserSession = this.A03;
                        if (FiX.A00(context, fbUserSession, threadSummary)) {
                            this.A0G = new OpenChatHeadMenuItem(fbUserSession, context);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0I = obj;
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

    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.threaddelete.threadsettingsmenuitem.deleteconversation.ThreadSettingsDeleteConversationMenuItem");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.threaddelete.plugins.threadsettingsmenuitem.ThreaddeleteThreadsettingsmenuitemKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (T91.A00 != i || (bool = T91.A01) == null) ? T91.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    this.A0J = (zA00 && ThreadSettingsDeleteConversationMenuItem.A02(this.A07, this.A0D, this.A0E)) ? C1Y5.A02 : C1Y5.A03;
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

    @Override // p000X.InterfaceC36369HPu
    public GCL Ayy(int i) {
        GCL gclA00;
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.threadsettings.menuitem.MenuItemInterfaceSpec", "getMenuItem");
        try {
            try {
                try {
                    if (i == 1) {
                        if (A01()) {
                            AbstractC56224RyX.A15(c1ye, "getMenuItem", atomicIntegerA15);
                            gclA00 = this.A0G.A00();
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 4) {
                        if (A02()) {
                            AbstractC56224RyX.A13(c1ye, "getMenuItem", atomicIntegerA15);
                            gclA00 = ThreadSettingsDeleteConversationMenuItem.A00(this.A03, this.A07);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 7 && A00()) {
                        AbstractC56224RyX.A11(c1ye, "getMenuItem", atomicIntegerA15);
                        gclA00 = ReportBugMenuItemImplementation.A00();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return null;
                    return gclA00;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // p000X.InterfaceC36369HPu
    public int[] B1e() {
        int[] iArr = this.A0K;
        if (iArr != null) {
            return iArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A01() ? 1 : 0);
            int i3 = A1N;
            if (A02()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A00()) {
                i4 = i3 + 1;
            }
            this.A00 = i4;
            i2 = i4;
        }
        int[] iArr2 = new int[i2];
        boolean zA1W = AbstractC56224RyX.A1W(iArr2, A01() ? 1 : 0);
        ?? r2 = zA1W;
        if (A02()) {
            int i5 = (zA1W ? 1 : 0) + 1;
            iArr2[zA1W ? 1 : 0] = 4;
            r2 = i5;
        }
        if (A00()) {
            iArr2[r2] = 7;
        }
        this.A0K = iArr2;
        return iArr2;
    }

    @Override // p000X.InterfaceC36369HPu
    public void CEh(int i) {
        long j;
        boolean zA0F;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.threadsettings.menuitem.MenuItemInterfaceSpec", "onMenuItemClick");
        try {
            if (i == 1) {
                if (A01()) {
                    AbstractC56224RyX.A15(c1ye, "onMenuItemClick", atomicIntegerA15);
                    try {
                        try {
                            this.A0G.A01(this.A02, this.A07);
                            C18P.A18(c1ye);
                        } catch (Exception e) {
                            throw e;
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
            } else if (i == 4) {
                if (A02()) {
                    AbstractC56224RyX.A13(c1ye, "onMenuItemClick", atomicIntegerA15);
                    try {
                        try {
                            Context context = this.A01;
                            ThreadSummary threadSummary = this.A07;
                            ThreadSettingsDeleteConversationMenuItem.A01(context, this.A02, this.A03, threadSummary, this.A0A);
                            C18P.A18(c1ye);
                        } finally {
                            th = th;
                            if (!zA0F) {
                            }
                            C0CT.A00(j, 820237276);
                            throw th;
                        }
                    } catch (Exception e2) {
                        throw e2;
                    }
                }
            } else if (i == 7 && A00()) {
                AbstractC56224RyX.A11(c1ye, "onMenuItemClick", atomicIntegerA15);
                try {
                    try {
                        this.A0F.A01(this.A01, this.A09);
                        C18P.A18(c1ye);
                    } catch (Exception e3) {
                        throw e3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    C0CT.A00(j, 820237276);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
