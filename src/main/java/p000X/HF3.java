package p000X;

import android.app.PendingIntent;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.bizrtc.model.PageIncomingCallNotification;

/* loaded from: classes7.dex */
public final class HF3 implements Runnable {
    public static final String __redex_internal_original_name = "PageIncomingCallNotificationHandler$getAutoStopRunnable$1";
    public final /* synthetic */ PendingIntent A00;
    public final /* synthetic */ PendingIntent A01;
    public final /* synthetic */ Context A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ PageIncomingCallNotification A04;
    public final /* synthetic */ C34685Gdd A05;

    public HF3(PendingIntent pendingIntent, PendingIntent pendingIntent2, Context context, FbUserSession fbUserSession, PageIncomingCallNotification pageIncomingCallNotification, C34685Gdd c34685Gdd) {
        this.A05 = c34685Gdd;
        this.A03 = fbUserSession;
        this.A04 = pageIncomingCallNotification;
        this.A02 = context;
        this.A00 = pendingIntent;
        this.A01 = pendingIntent2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C34685Gdd c34685Gdd = this.A05;
        FbUserSession fbUserSession = this.A03;
        PageIncomingCallNotification pageIncomingCallNotification = this.A04;
        c34685Gdd.A06(this.A00, this.A01, this.A02, fbUserSession, pageIncomingCallNotification, C0RG.A0C, 10010);
    }
}
