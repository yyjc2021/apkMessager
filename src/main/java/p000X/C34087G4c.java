package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;

/* renamed from: X.G4c, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final /* synthetic */ class C34087G4c {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Intent A01;
    public final /* synthetic */ Uri A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ GTB A04;
    public final /* synthetic */ MessengerInAppBrowserLaunchParam A05;

    public /* synthetic */ C34087G4c(Context context, Intent intent, Uri uri, FbUserSession fbUserSession, GTB gtb, MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam) {
        this.A04 = gtb;
        this.A01 = intent;
        this.A03 = fbUserSession;
        this.A05 = messengerInAppBrowserLaunchParam;
        this.A02 = uri;
        this.A00 = context;
    }
}
