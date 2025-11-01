package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.TeB */
/* loaded from: classes11.dex */
public final class C58873TeB implements InterfaceC36369HPu {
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
    public int[] A0F;

    @Override // p000X.InterfaceC36369HPu
    public GCL Ayy(int i) {
        C18N.A19();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.threadsettings.menuitem.MenuItemInterfaceSpec", "getMenuItem");
        c1ye.A00();
        return null;
    }

    @Override // p000X.InterfaceC36369HPu
    public int[] B1e() {
        int[] iArr = this.A0F;
        if (iArr != null) {
            return iArr;
        }
        int i = this.A00;
        if (i == -1) {
            i = 0;
            this.A00 = 0;
        }
        int[] iArr2 = new int[i];
        this.A0F = iArr2;
        return iArr2;
    }

    @Override // p000X.InterfaceC36369HPu
    public void CEh(int i) {
        C18N.A19();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.threadsettings.menuitem.MenuItemInterfaceSpec", "onMenuItemClick");
        c1ye.A00();
    }
}
