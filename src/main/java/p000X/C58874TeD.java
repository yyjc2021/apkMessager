package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.plugins.core.threadsettingsmenuitem.changegroupname.ChangeGroupNameMenuItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.TeD */
/* loaded from: classes11.dex */
public final class C58874TeD implements InterfaceC36369HPu {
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
    public int[] A0G;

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

    @Override // p000X.InterfaceC36369HPu
    public GCL Ayy(int i) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.threadsettings.menuitem.MenuItemInterfaceSpec", "getMenuItem");
        if (i == 3) {
            try {
                if (A00()) {
                    AbstractC56224RyX.A0y(c1ye, "getMenuItem", atomicIntegerA15);
                    try {
                        try {
                            return ChangeGroupNameMenuItem.A00();
                        } catch (Exception e) {
                            throw e;
                        }
                    } finally {
                        C18P.A18(c1ye);
                    }
                }
            } finally {
                c1ye.A00();
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    @Override // p000X.InterfaceC36369HPu
    public int[] B1e() {
        int[] iArr = this.A0G;
        if (iArr == null) {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                this.A00 = A1N;
                i2 = A1N;
            }
            iArr = new int[i2];
            if (A00()) {
                iArr[0] = 3;
            }
            this.A0G = iArr;
        }
        return iArr;
    }

    @Override // p000X.InterfaceC36369HPu
    public void CEh(int i) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.threadsettings.menuitem.MenuItemInterfaceSpec", "onMenuItemClick");
        if (i == 3) {
            try {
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
                        C18P.A18(c1ye);
                        throw th;
                    }
                }
            } finally {
                c1ye.A00();
            }
        }
    }
}
