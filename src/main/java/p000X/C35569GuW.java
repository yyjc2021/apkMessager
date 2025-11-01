package p000X;

import android.app.NotificationChannel;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.GuW, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35569GuW implements UBW {
    public FbUserSession A00;
    public C273418w A01;
    public ThreadSummary A02;

    @Override // p000X.UBW
    public void onClick(View view) {
        Intent intentA08;
        C24750yX.A0G(view, 0);
        G2P g2p = (G2P) C273418w.A0D(this.A01);
        FbUserSession fbUserSession = this.A00;
        Context contextA0B = AbstractC93734aB.A0B(view);
        ThreadSummary threadSummary = this.A02;
        C24750yX.A0H(fbUserSession, 0, threadSummary);
        NotificationChannel notificationChannelAUV = ((C5V4) C273418w.A0D(g2p.A02)).A00().AUV(fbUserSession, threadSummary);
        String id = notificationChannelAUV != null ? notificationChannelAUV.getId() : null;
        if (id != null) {
            intentA08 = AnonymousClass001.A08(AbstractC76793hO.A00(134));
            intentA08.putExtra("android.provider.extra.APP_PACKAGE", contextA0B.getPackageName());
            C24750yX.A0F(intentA08.putExtra(AbstractC76793hO.A00(133), id));
        } else {
            intentA08 = AnonymousClass001.A08("android.settings.APP_NOTIFICATION_SETTINGS");
            intentA08.putExtra("android.provider.extra.APP_PACKAGE", contextA0B.getPackageName());
            C18960nH.A0P("ChannelSettingsNavigator", "not able to get the thread channel for %s", threadSummary.A0i.A0z());
        }
        C34305GHj.A00(threadSummary.A0i, (C34305GHj) C273418w.A0D(g2p.A00), "customize_notifications");
        ((C06I) C273418w.A0D(g2p.A01)).A01().A0B(contextA0B, intentA08);
    }
}
