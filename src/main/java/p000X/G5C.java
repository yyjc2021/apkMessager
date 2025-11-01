package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;

/* loaded from: classes7.dex */
public final /* synthetic */ class G5C {
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ Intent A02;
    public final /* synthetic */ Uri A03;
    public final /* synthetic */ FbUserSession A04;
    public final /* synthetic */ GTB A05;
    public final /* synthetic */ MessengerInAppBrowserLaunchParam A06;
    public final /* synthetic */ Integer A07;

    public /* synthetic */ G5C(Activity activity, Context context, Intent intent, Uri uri, FbUserSession fbUserSession, GTB gtb, MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam, Integer num) {
        this.A05 = gtb;
        this.A02 = intent;
        this.A04 = fbUserSession;
        this.A06 = messengerInAppBrowserLaunchParam;
        this.A03 = uri;
        this.A01 = context;
        this.A07 = num;
        this.A00 = activity;
    }
}
