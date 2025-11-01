package p000X;

import android.app.Notification;
import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;

/* loaded from: classes7.dex */
public final class GoM implements InterfaceC44449Kwr {
    public final /* synthetic */ C1518078k A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ NewMessageNotification A03;
    public final /* synthetic */ C1073352k A04;
    public final /* synthetic */ String A05;

    public GoM(C1518078k c1518078k, FbUserSession fbUserSession, ThreadKey threadKey, NewMessageNotification newMessageNotification, C1073352k c1073352k, String str) {
        this.A04 = c1073352k;
        this.A00 = c1518078k;
        this.A05 = str;
        this.A03 = newMessageNotification;
        this.A02 = threadKey;
        this.A01 = fbUserSession;
    }

    private void A00(Bitmap bitmap) {
        if (bitmap != null) {
            this.A00.A0D(bitmap);
        }
        C1073352k c1073352k = this.A04;
        C1073652n c1073652n = C1073352k.A0z;
        C0M4 c0m4 = c1073352k.A0U;
        AnonymousClass531 anonymousClass531 = (AnonymousClass531) c0m4.get();
        String str = this.A05;
        anonymousClass531.A09(str, 10041);
        AnonymousClass531 anonymousClass5312 = (AnonymousClass531) c0m4.get();
        Notification notificationA06 = this.A00.A06();
        NewMessageNotification newMessageNotification = this.A03;
        anonymousClass5312.A08(notificationA06, newMessageNotification, str, 10041);
        C209379xT c209379xT = (C209379xT) c1073352k.A0c.get();
        Long lValueOf = Long.valueOf(this.A02.A0w());
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(c209379xT.A03);
        C70343Kp.A00((C70343Kp) C273418w.A0D(c209379xT.A00), 10041, lValueOf, "GROUP", null, null);
        ((MessagingNotification) newMessageNotification).A00 = true;
        ((C5JQ) c1073352k.A0O.get()).A02(this.A01, newMessageNotification);
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bru() {
        A00(null);
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bw2(C2D2 c2d2) {
        try {
            A00(c2d2.A09() instanceof C2D5 ? ((C2D5) c2d2.A09()).A04 : null);
        } finally {
            c2d2.close();
        }
    }
}
