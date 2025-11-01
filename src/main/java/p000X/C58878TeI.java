package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.chatheads.plugins.core.threadsettingsmenuitem.OpenChatHeadMenuItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.thread.plugins.platypustoggle.platypustogglemenuitem.PlatypusToggleMenuItem;
import com.facebook.messaging.publicchats.plugins.threaddetails.editchatmenuitem.EditChatMenuItemImplementation;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.TeI */
/* loaded from: classes11.dex */
public final class C58878TeI implements InterfaceC36369HPu {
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
    public OpenChatHeadMenuItem A0F;
    public PlatypusToggleMenuItem A0G;
    public EditChatMenuItemImplementation A0H;
    public Object A0I;
    public Object A0J;
    public Object A0K;
    public int[] A0L;

    /* JADX WARN: Removed duplicated region for block: B:46:0x003d A[Catch: Exception -> 0x0042, all -> 0x0048, TryCatch #1 {Exception -> 0x0042, blocks: (B:36:0x0012, B:38:0x0016, B:40:0x001c, B:43:0x0027, B:45:0x0033, B:47:0x003f, B:46:0x003d, B:41:0x0021), top: B:59:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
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
                            this.A0F = new OpenChatHeadMenuItem(fbUserSession, context);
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

    /* JADX WARN: Removed duplicated region for block: B:55:0x003b A[Catch: Exception -> 0x0065, all -> 0x006b, TryCatch #1 {Exception -> 0x0065, blocks: (B:42:0x0016, B:44:0x001a, B:46:0x0020, B:56:0x003e, B:58:0x0053, B:59:0x0062, B:55:0x003b, B:47:0x0025, B:49:0x002b, B:51:0x002f, B:52:0x0034), top: B:71:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0J == null) {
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
                            this.A0G = new PlatypusToggleMenuItem(this.A01, this.A03, threadKey, this.A0A);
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

    /* JADX WARN: Removed duplicated region for block: B:67:0x007c A[Catch: Exception -> 0x0081, all -> 0x0087, TryCatch #1 {Exception -> 0x0081, blocks: (B:46:0x0015, B:48:0x0019, B:50:0x001f, B:53:0x002a, B:56:0x0049, B:58:0x004f, B:60:0x005b, B:62:0x006d, B:64:0x0072, B:68:0x007e, B:65:0x0077, B:66:0x007b, B:67:0x007c, B:51:0x0024), top: B:80:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Object obj;
        Boolean boolBZU;
        if (this.A0K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA00 = AbstractC165597oP.A00(3);
            c1ye.A02("messaging.publicchats.threaddetails.editchatmenuitem.EditChatMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC33604FsM.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A03;
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A07;
                        C271918d c271918dA00 = C271918d.A00(100163);
                        AbstractC272018e.A05(67868);
                        boolean zA00 = C52952Xu.A00(threadSummary);
                        if (!C2TH.A04(threadSummary) || zA00 || ECJ.A1U(threadSummary) || !((C113355Tl) c271918dA00.get()).A09(threadSummary)) {
                            obj = C1Y5.A03;
                        } else {
                            InterfaceC875145m interfaceC875145m = this.A05;
                            AbstractC165637oT.A11(1, context, interfaceC875145m, fbUserSession);
                            EditChatMenuItemImplementation editChatMenuItemImplementation = new EditChatMenuItemImplementation();
                            editChatMenuItemImplementation.A00 = context;
                            editChatMenuItemImplementation.A02 = interfaceC875145m;
                            editChatMenuItemImplementation.A01 = fbUserSession;
                            if (threadSummary == null) {
                                throw AnonymousClass001.A0O();
                            }
                            editChatMenuItemImplementation.A03 = threadSummary;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0H = editChatMenuItemImplementation;
                            obj = C1Y5.A02;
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
                    if (i == 11) {
                        if (A02()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.publicchats.threaddetails.editchatmenuitem.EditChatMenuItemImplementation", "getMenuItem");
                            gclA00 = new GCL(FND.A0y, 2132034150);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 1) {
                        if (A00()) {
                            AbstractC56224RyX.A15(c1ye, "getMenuItem", atomicIntegerA15);
                            gclA00 = this.A0F.A00();
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 12 && A01()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.msys.thread.platypustoggle.platypustogglemenuitem.PlatypusToggleMenuItem", "getMenuItem");
                        gclA00 = this.A0G.A00();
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

    /* JADX WARN: Type inference failed for: r1v7, types: [boolean, int] */
    @Override // p000X.InterfaceC36369HPu
    public int[] B1e() {
        int[] iArr = this.A0L;
        if (iArr != null) {
            return iArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A02() ? 1 : 0);
            int i3 = A1N;
            if (A00()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A01()) {
                i4 = i3 + 1;
            }
            this.A00 = i4;
            i2 = i4;
        }
        int[] iArr2 = new int[i2];
        int i5 = 0;
        if (A02()) {
            iArr2[0] = 11;
            i5 = 1;
        }
        if (A00()) {
            iArr2[i5] = 1;
            i5++;
        }
        if (A01()) {
            iArr2[i5] = 12;
        }
        this.A0L = iArr2;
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
                    if (i == 11) {
                        if (A02()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.publicchats.threaddetails.editchatmenuitem.EditChatMenuItemImplementation", "onMenuItemClick");
                            EditChatMenuItemImplementation editChatMenuItemImplementation = this.A0H;
                            ThreadSummary threadSummary = editChatMenuItemImplementation.A03;
                            if (C2TH.A08(threadSummary)) {
                                C272118f.A01(100340);
                                FbUserSession fbUserSession = editChatMenuItemImplementation.A01;
                                Long lA0j = AbstractC165617oR.A0j(threadSummary.A0i);
                                C24750yX.A0G(fbUserSession, 0);
                                C30185ECc.A05(fbUserSession, lA0j, 66, 14, 12);
                            } else if (C2TH.A07(threadSummary)) {
                                C22369AkV.A00.A0G(false, threadSummary.A0i.A0w());
                            }
                            int i2 = C23337B4h.A0i;
                            InterfaceC875145m interfaceC875145m = editChatMenuItemImplementation.A02;
                            Context context = editChatMenuItemImplementation.A00;
                            ThreadKey threadKey = threadSummary.A0i;
                            ThreadKey threadKey2 = threadSummary.A0g;
                            AbstractC22407Al7.A03(context, interfaceC875145m, threadKey, threadKey2 != null ? AbstractC165617oR.A0j(threadKey2) : null, "thread_view", C18M.A00(58));
                            C18P.A18(c1ye);
                        }
                    } else if (i == 1) {
                        if (A00()) {
                            AbstractC56224RyX.A15(c1ye, "onMenuItemClick", atomicIntegerA15);
                            try {
                                try {
                                    this.A0F.A01(this.A02, this.A07);
                                    C18P.A18(c1ye);
                                } finally {
                                    th = th;
                                    if (!zA0F) {
                                    }
                                    C0CT.A00(j, 820237276);
                                    throw th;
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        }
                    } else if (i == 12 && A01()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.msys.thread.platypustoggle.platypustogglemenuitem.PlatypusToggleMenuItem", "onMenuItemClick");
                        PlatypusToggleMenuItem platypusToggleMenuItem = this.A0G;
                        ((GCC) C273418w.A0D(platypusToggleMenuItem.A01)).A00(platypusToggleMenuItem.A00, platypusToggleMenuItem.A02, true);
                        platypusToggleMenuItem.A03.CBZ();
                        C18P.A18(c1ye);
                    }
                } catch (Throwable th) {
                    th = th;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                }
            } finally {
                c1ye.A00();
            }
        } catch (Exception e2) {
            throw e2;
        }
    }
}
