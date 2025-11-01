package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.plugins.core.threadsettingsmenuitem.changegroupname.ChangeGroupNameMenuItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threaddelete.plugins.threadsettingsmenuitem.deleteconversation.ThreadSettingsDeleteConversationMenuItem;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class TeE implements InterfaceC36369HPu {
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
    public Object A0F;
    public Object A0G;
    public int[] A0H;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0028 A[Catch: Exception -> 0x003a, all -> 0x0040, TryCatch #1 {Exception -> 0x003a, blocks: (B:37:0x0012, B:39:0x0016, B:41:0x001c, B:46:0x002b, B:48:0x0035, B:49:0x0037, B:45:0x0028, B:42:0x0021), top: B:61:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Boolean boolBZU;
        if (this.A0F == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.groups.core.threadsettingsmenuitem.changegroupname.ChangeGroupNameMenuItem");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ChangeGroupNameMenuItem.A02(this.A07, this.A0D) ? C1Y5.A02 : C1Y5.A03;
                        this.A0F = obj;
                    }
                } catch (Exception e) {
                    this.A0F = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0F != C1Y5.A03;
    }

    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0G == null) {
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
                    this.A0G = (zA00 && ThreadSettingsDeleteConversationMenuItem.A02(this.A07, this.A0D, this.A0E)) ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    this.A0G = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0G != C1Y5.A03;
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
                    if (i == 3) {
                        if (A00()) {
                            AbstractC56224RyX.A0y(c1ye, "getMenuItem", atomicIntegerA15);
                            gclA00 = ChangeGroupNameMenuItem.A00();
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 4 && A01()) {
                        AbstractC56224RyX.A13(c1ye, "getMenuItem", atomicIntegerA15);
                        gclA00 = ThreadSettingsDeleteConversationMenuItem.A00(this.A03, this.A07);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return null;
                    return gclA00;
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            } finally {
                c1ye.A00();
            }
        } catch (Exception e) {
            throw e;
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    @Override // p000X.InterfaceC36369HPu
    public int[] B1e() {
        int[] iArr = this.A0H;
        if (iArr != null) {
            return iArr;
        }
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
        int[] iArr2 = new int[i2];
        char c = 0;
        if (A00()) {
            iArr2[0] = 3;
            c = 1;
        }
        if (A01()) {
            iArr2[c] = 4;
        }
        this.A0H = iArr2;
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
            if (i == 3) {
                if (A00()) {
                    AbstractC56224RyX.A0y(c1ye, "onMenuItemClick", atomicIntegerA15);
                    try {
                        try {
                            ChangeGroupNameMenuItem.A01(this.A02, this.A06, this.A07);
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
            } else if (i == 4 && A01()) {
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
        } finally {
            c1ye.A00();
        }
    }
}
