package p000X;

import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;

/* loaded from: classes7.dex */
public final class GoC implements InterfaceC162437ij {
    public final /* synthetic */ C1518078k A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ NewMessageNotification A02;
    public final /* synthetic */ C1073352k A03;
    public final /* synthetic */ boolean A04;

    public GoC(C1518078k c1518078k, FbUserSession fbUserSession, NewMessageNotification newMessageNotification, C1073352k c1073352k, boolean z) {
        this.A03 = c1073352k;
        this.A02 = newMessageNotification;
        this.A01 = fbUserSession;
        this.A00 = c1518078k;
        this.A04 = z;
    }

    @Override // p000X.InterfaceC162437ij
    public void Blb(Bitmap bitmap, C126575xd c126575xd) {
        C02M.A05("DefaultNotifHandler.buildSend", -2074831309);
        C1073352k c1073352k = this.A03;
        C1073652n c1073652n = C1073352k.A0z;
        C5RE c5re = (C5RE) c1073352k.A0D.get();
        NewMessageNotification newMessageNotification = this.A02;
        c5re.A01(((MessagingNotification) newMessageNotification).A03, "notificationRendered", null);
        try {
            c1073352k.A0j(bitmap, this.A00, c126575xd, this.A01, newMessageNotification, this.A04);
            C02M.A00(119035754);
        } catch (Throwable th) {
            C02M.A00(1510532419);
            throw th;
        }
    }
}
