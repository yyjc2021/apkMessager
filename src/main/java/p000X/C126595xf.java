package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.type.MessagingNotification;

/* renamed from: X.5xf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C126595xf implements InterfaceC44449Kwr {
    public boolean A00 = false;
    public final FbUserSession A01;
    public final C82823sl A02;
    public final MessagingNotification A03;
    public final InterfaceC44449Kwr A04;
    public final C1ZI A05;

    public C126595xf(FbUserSession fbUserSession, C82823sl c82823sl, MessagingNotification messagingNotification, InterfaceC44449Kwr interfaceC44449Kwr, C1ZI c1zi) {
        this.A01 = fbUserSession;
        this.A04 = interfaceC44449Kwr;
        this.A03 = messagingNotification;
        this.A02 = c82823sl;
        this.A05 = c1zi;
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bru() {
        synchronized (this) {
            if (this.A00) {
                return;
            }
            this.A00 = true;
            this.A04.Bru();
        }
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bw2(C2D2 c2d2) {
        synchronized (this) {
            if (this.A00) {
                c2d2.close();
            } else {
                this.A00 = true;
                this.A04.Bw2(c2d2);
            }
        }
    }
}
