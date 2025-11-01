package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.bugreporter.plugins.threadsettings.reportbugmenuitem.ReportBugMenuItemImplementation;
import com.facebook.messaging.chatheads.plugins.core.threadsettingsmenuitem.OpenChatHeadMenuItem;
import com.facebook.messaging.chatheads.plugins.core.threadsettingsmenuitem.openfullview.OpenFullViewMenuItem;
import com.facebook.messaging.groups.plugins.core.threadsettingsmenuitem.changegroupname.ChangeGroupNameMenuItem;
import com.facebook.messaging.groups.plugins.groupphoto.threadsettingsmenuitem.ChangeGroupImageMenuItem;
import com.facebook.messaging.groups.plugins.leavegroup.threadsettingsmenuitem.LeaveConversationMenuItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.thread.plugins.platypustoggle.platypustogglemenuitem.PlatypusToggleMenuItem;
import com.facebook.messaging.threaddelete.plugins.threadsettingsmenuitem.deleteconversation.ThreadSettingsDeleteConversationMenuItem;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.blockoverflowmenuitem.BlockOverflowMenuItemImplementation;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.TeM */
/* loaded from: classes11.dex */
public final class C58882TeM implements InterfaceC36369HPu {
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
    public OpenFullViewMenuItem A0H;
    public ChangeGroupImageMenuItem A0I;
    public LeaveConversationMenuItem A0J;
    public PlatypusToggleMenuItem A0K;
    public BlockOverflowMenuItemImplementation A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public Object A0S;
    public Object A0T;
    public Object A0U;
    public int[] A0V;

    /* JADX WARN: Removed duplicated region for block: B:47:0x0041 A[Catch: Exception -> 0x0046, all -> 0x004c, TryCatch #0 {Exception -> 0x0046, blocks: (B:37:0x0016, B:39:0x001a, B:41:0x0020, B:44:0x002b, B:46:0x0035, B:48:0x0043, B:47:0x0041, B:42:0x0025), top: B:60:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0M == null) {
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

    /* JADX WARN: Removed duplicated region for block: B:46:0x003d A[Catch: Exception -> 0x0042, all -> 0x0048, TryCatch #1 {Exception -> 0x0042, blocks: (B:36:0x0012, B:38:0x0016, B:40:0x001c, B:43:0x0027, B:45:0x0033, B:47:0x003f, B:46:0x003d, B:41:0x0021), top: B:59:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Object obj;
        Boolean boolBZU;
        if (this.A0N == null) {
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

    /* JADX WARN: Removed duplicated region for block: B:45:0x0028 A[Catch: Exception -> 0x0042, all -> 0x0048, TryCatch #1 {Exception -> 0x0042, blocks: (B:37:0x0012, B:39:0x0016, B:41:0x001c, B:46:0x002b, B:48:0x0033, B:49:0x003f, B:45:0x0028, B:42:0x0021), top: B:61:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Object obj;
        Boolean boolBZU;
        if (this.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.chatheads.core.threadsettingsmenuitem.openfullview.OpenFullViewMenuItem");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.chatheads.plugins.core.ChatheadsCoreKillSwitch")) == null) ? AbstractC56225RyY.A1T(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        if (AbstractC202309ik.A00(context)) {
                            this.A0H = FiY.A00(context, this.A03, this.A07);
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

    /* JADX WARN: Removed duplicated region for block: B:45:0x0028 A[Catch: Exception -> 0x003a, all -> 0x0040, TryCatch #1 {Exception -> 0x003a, blocks: (B:37:0x0012, B:39:0x0016, B:41:0x001c, B:46:0x002b, B:48:0x0035, B:49:0x0037, B:45:0x0028, B:42:0x0021), top: B:61:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        Boolean boolBZU;
        if (this.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.groups.core.threadsettingsmenuitem.changegroupname.ChangeGroupNameMenuItem");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ChangeGroupNameMenuItem.A02(this.A07, this.A0D) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:55:0x0037 A[Catch: Exception -> 0x0055, all -> 0x005b, TryCatch #1 {Exception -> 0x0055, blocks: (B:42:0x0012, B:44:0x0016, B:46:0x001c, B:56:0x003a, B:58:0x0048, B:59:0x0052, B:55:0x0037, B:47:0x0021, B:49:0x0027, B:51:0x002b, B:52:0x0030), top: B:71:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0Q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.groups.groupphoto.threadsettingsmenuitem.ChangeGroupImageMenuItem");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.groupphoto.GroupsGroupphotoKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58305T8s.A00 != i || (bool = AbstractC58305T8s.A01) == null) ? AbstractC58305T8s.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        Capabilities capabilities = this.A0D;
                        ThreadSummary threadSummary = this.A07;
                        FbUserSession fbUserSession = this.A03;
                        if (AbstractC33106Fk2.A00(fbUserSession, threadSummary, capabilities)) {
                            this.A0I = AbstractC33107Fk3.A00(context, this.A02, fbUserSession, threadSummary, capabilities);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:45:0x002b A[Catch: Exception -> 0x004d, all -> 0x0053, TryCatch #1 {Exception -> 0x004d, blocks: (B:37:0x0015, B:39:0x0019, B:41:0x001f, B:46:0x002e, B:48:0x003a, B:49:0x004a, B:45:0x002b, B:42:0x0024), top: B:61:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        Object obj;
        Boolean boolBZU;
        if (this.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA00 = AbstractC165597oP.A00(4);
            c1ye.A02("messaging.groups.leavegroup.threadsettingsmenuitem.LeaveConversationMenuItem");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC44813L6s.A1I(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        Capabilities capabilities = this.A0D;
                        ThreadSummary threadSummary = this.A07;
                        if (AbstractC57510Spd.A00(threadSummary, capabilities)) {
                            this.A0J = AbstractC33108Fk4.A00(context, this.A02, this.A03, threadSummary, this.A0A, this.A0B);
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

    /* JADX WARN: Removed duplicated region for block: B:55:0x003b A[Catch: Exception -> 0x0065, all -> 0x006b, TryCatch #1 {Exception -> 0x0065, blocks: (B:42:0x0016, B:44:0x001a, B:46:0x0020, B:56:0x003e, B:58:0x0053, B:59:0x0062, B:55:0x003b, B:47:0x0025, B:49:0x002b, B:51:0x002f, B:52:0x0034), top: B:71:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA00 = AbstractC93724aA.A00(71);
            c1ye.A02("messaging.msys.thread.platypustoggle.platypustogglemenuitem.PlatypusToggleMenuItem");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC1282662e.A00 != i || (bool = AbstractC1282662e.A01) == null) ? AbstractC1282662e.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = this.A06;
                        C24750yX.A0G(threadKey, 0);
                        if (((GCC) C272118f.A01(100596)).A01(threadKey)) {
                            this.A0K = new PlatypusToggleMenuItem(this.A01, this.A03, threadKey, this.A0A);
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

    private boolean A07() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0T == null) {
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
                    this.A0T = (zA00 && ThreadSettingsDeleteConversationMenuItem.A02(this.A07, this.A0D, this.A0E)) ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    this.A0T = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0T != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x002b A[Catch: Exception -> 0x004b, all -> 0x0051, TryCatch #1 {Exception -> 0x004b, blocks: (B:37:0x0015, B:39:0x0019, B:41:0x001f, B:46:0x002e, B:48:0x003a, B:49:0x0048, B:45:0x002b, B:42:0x0024), top: B:61:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A08() {
        Object obj;
        Boolean boolBZU;
        if (this.A0U == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA00 = C18M.A00(3);
            c1ye.A02("messaging.wellbeing.selfremediation.block.core.blockoverflowmenuitem.BlockOverflowMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? ECJ.A1V(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        ThreadKey threadKey = this.A06;
                        FbUserSession fbUserSession = this.A03;
                        if (AbstractC57647SsO.A00(fbUserSession, threadKey)) {
                            this.A0L = AbstractC33424FpP.A00(context, this.A02, fbUserSession, this.A07, this.A0C);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0U = obj;
                    }
                } catch (Exception e) {
                    this.A0U = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0U != C1Y5.A03;
    }

    @Override // p000X.InterfaceC36369HPu
    public GCL Ayy(int i) {
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.threadsettings.menuitem.MenuItemInterfaceSpec", "getMenuItem");
        GCL gclA00 = null;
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
                    } else if (i == 8) {
                        if (A02()) {
                            AbstractC56224RyX.A18(c1ye, "getMenuItem", atomicIntegerA15);
                            gclA00 = this.A0H.A00();
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                    } else if (i == 2) {
                        if (A04()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.groups.groupphoto.threadsettingsmenuitem.ChangeGroupImageMenuItem", "getMenuItem");
                            gclA00 = this.A0I.A00();
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                    } else if (i == 3) {
                        if (A03()) {
                            AbstractC56224RyX.A0y(c1ye, "getMenuItem", atomicIntegerA15);
                            gclA00 = ChangeGroupNameMenuItem.A00();
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                    } else if (i == 4) {
                        if (A07()) {
                            AbstractC56224RyX.A13(c1ye, "getMenuItem", atomicIntegerA15);
                            gclA00 = ThreadSettingsDeleteConversationMenuItem.A00(this.A03, this.A07);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                    } else if (i == 5) {
                        if (A05()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.groups.leavegroup.threadsettingsmenuitem.LeaveConversationMenuItem", "getMenuItem");
                            gclA00 = this.A0J.A00();
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                    } else if (i == 13) {
                        if (A08()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.selfremediation.block.core.blockoverflowmenuitem.BlockOverflowMenuItemImplementation", "getMenuItem");
                            gclA00 = this.A0L.A00();
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                    } else if (i == 7) {
                        if (A00()) {
                            AbstractC56224RyX.A11(c1ye, "getMenuItem", atomicIntegerA15);
                            gclA00 = ReportBugMenuItemImplementation.A00();
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                    } else if (i == 12 && A06()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.msys.thread.platypustoggle.platypustogglemenuitem.PlatypusToggleMenuItem", "getMenuItem");
                        gclA00 = this.A0K.A00();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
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
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // p000X.InterfaceC36369HPu
    public int[] B1e() {
        int[] iArr = this.A0V;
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
            if (A04()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A03()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A07()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A05()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A08()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A00()) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (A06()) {
                i10 = i9 + 1;
            }
            this.A00 = i10;
            i2 = i10;
        }
        int[] iArr2 = new int[i2];
        boolean zA1W = AbstractC56224RyX.A1W(iArr2, A01() ? 1 : 0);
        boolean z = zA1W;
        if (A02()) {
            ?? r1 = (zA1W ? 1 : 0) + 1;
            iArr2[zA1W ? 1 : 0] = 8;
            z = r1;
        }
        boolean z2 = z;
        if (A04()) {
            ?? r12 = (z ? 1 : 0) + 1;
            iArr2[z ? 1 : 0] = 2;
            z2 = r12;
        }
        boolean z3 = z2;
        if (A03()) {
            ?? r13 = (z2 ? 1 : 0) + 1;
            iArr2[z2 ? 1 : 0] = 3;
            z3 = r13;
        }
        boolean z4 = z3;
        if (A07()) {
            ?? r14 = (z3 ? 1 : 0) + 1;
            iArr2[z3 ? 1 : 0] = 4;
            z4 = r14;
        }
        boolean z5 = z4;
        if (A05()) {
            ?? r15 = (z4 ? 1 : 0) + 1;
            iArr2[z4 ? 1 : 0] = 5;
            z5 = r15;
        }
        boolean z6 = z5;
        if (A08()) {
            ?? r16 = (z5 ? 1 : 0) + 1;
            iArr2[z5 ? 1 : 0] = 13;
            z6 = r16;
        }
        ?? r3 = z6;
        if (A00()) {
            int i11 = (z6 ? 1 : 0) + 1;
            iArr2[z6 ? 1 : 0] = 7;
            r3 = i11;
        }
        if (A06()) {
            iArr2[r3] = 12;
        }
        this.A0V = iArr2;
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
            try {
                try {
                    if (i == 1) {
                        if (A01()) {
                            AbstractC56224RyX.A15(c1ye, "onMenuItemClick", atomicIntegerA15);
                            this.A0G.A01(this.A02, this.A07);
                        }
                    }
                    try {
                        try {
                            if (i == 8) {
                                if (A02()) {
                                    AbstractC56224RyX.A18(c1ye, "onMenuItemClick", atomicIntegerA15);
                                    this.A0H.A01();
                                }
                            }
                            if (i == 2) {
                                if (A04()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.groups.groupphoto.threadsettingsmenuitem.ChangeGroupImageMenuItem", "onMenuItemClick");
                                    this.A0I.A01();
                                }
                            }
                            if (i == 3) {
                                if (A03()) {
                                    AbstractC56224RyX.A0y(c1ye, "onMenuItemClick", atomicIntegerA15);
                                    ChangeGroupNameMenuItem.A01(this.A02, this.A06, this.A07);
                                }
                            } else if (i == 4) {
                                if (A07()) {
                                    AbstractC56224RyX.A13(c1ye, "onMenuItemClick", atomicIntegerA15);
                                    try {
                                        try {
                                            Context context = this.A01;
                                            ThreadSummary threadSummary = this.A07;
                                            ThreadSettingsDeleteConversationMenuItem.A01(context, this.A02, this.A03, threadSummary, this.A0A);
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
                            } else if (i == 5) {
                                if (A05()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.groups.leavegroup.threadsettingsmenuitem.LeaveConversationMenuItem", "onMenuItemClick");
                                    this.A0J.A01();
                                }
                            } else if (i == 13) {
                                if (A08()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.wellbeing.selfremediation.block.core.blockoverflowmenuitem.BlockOverflowMenuItemImplementation", "onMenuItemClick");
                                    this.A0L.A01();
                                }
                            } else if (i == 7) {
                                if (A00()) {
                                    AbstractC56224RyX.A11(c1ye, "onMenuItemClick", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A0F.A01(this.A01, this.A09);
                                        } catch (Throwable th) {
                                            th = th;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            C0CT.A00(j, 820237276);
                                            throw th;
                                        }
                                    } catch (Exception e2) {
                                        throw e2;
                                    }
                                }
                            } else if (i == 12 && A06()) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.msys.thread.platypustoggle.platypustogglemenuitem.PlatypusToggleMenuItem", "onMenuItemClick");
                                PlatypusToggleMenuItem platypusToggleMenuItem = this.A0K;
                                ((GCC) C273418w.A0D(platypusToggleMenuItem.A01)).A00(platypusToggleMenuItem.A00, platypusToggleMenuItem.A02, true);
                                platypusToggleMenuItem.A03.CBZ();
                            }
                        } catch (Exception e3) {
                            throw e3;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                    }
                    C18P.A18(c1ye);
                } finally {
                    c1ye.A00();
                }
            } catch (Exception e4) {
                throw e4;
            }
        } catch (Throwable th3) {
            th = th3;
            j = c1ye.A00;
            if (!Systrace.A0F(j)) {
                throw th;
            }
        }
    }
}
