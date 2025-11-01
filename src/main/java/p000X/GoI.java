package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.rtc.groupcall.notify.GroupCallUpdateNotification;
import com.facebook.messaging.rtc.groupcall.plugins.notify.callupdate.GroupCallUpdateNotificationHandler;

/* loaded from: classes7.dex */
public final class GoI implements InterfaceC44449Kwr {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ ThreadSummary A03;
    public final /* synthetic */ GroupCallUpdateNotification A04;
    public final /* synthetic */ GroupCallUpdateNotificationHandler A05;

    public GoI(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, GroupCallUpdateNotification groupCallUpdateNotification, GroupCallUpdateNotificationHandler groupCallUpdateNotificationHandler) {
        this.A05 = groupCallUpdateNotificationHandler;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A04 = groupCallUpdateNotification;
        this.A02 = threadKey;
        this.A03 = threadSummary;
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bru() {
        GroupCallUpdateNotificationHandler groupCallUpdateNotificationHandler = this.A05;
        FbUserSession fbUserSession = this.A01;
        GroupCallUpdateNotificationHandler.A03(this.A00, null, fbUserSession, this.A02, this.A03, this.A04, groupCallUpdateNotificationHandler);
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bw2(C2D2 c2d2) {
        C24750yX.A0G(c2d2, 0);
        try {
            C4LQ c4lq = (C4LQ) c2d2.A09();
            if (c4lq instanceof C2D5) {
                Bitmap bitmap = ((C2D5) c4lq).A04;
                C24750yX.A0C(bitmap);
                Bitmap.Config config = bitmap.getConfig();
                C24750yX.A0F(config);
                Bitmap bitmapCopy = bitmap.copy(config, bitmap.isMutable());
                GroupCallUpdateNotificationHandler groupCallUpdateNotificationHandler = this.A05;
                FbUserSession fbUserSession = this.A01;
                GroupCallUpdateNotificationHandler.A03(this.A00, bitmapCopy, fbUserSession, this.A02, this.A03, this.A04, groupCallUpdateNotificationHandler);
            }
        } finally {
            c2d2.close();
        }
    }
}
