package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;

/* renamed from: X.GiT, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34975GiT implements U9R {
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ Intent A02;
    public final /* synthetic */ Uri A03;
    public final /* synthetic */ FbUserSession A04;
    public final /* synthetic */ GTB A05;
    public final /* synthetic */ Message A06;
    public final /* synthetic */ MessengerInAppBrowserLaunchParam A07;
    public final /* synthetic */ MessengerInAppBrowserLaunchParam A08;
    public final /* synthetic */ Integer A09;
    public final /* synthetic */ boolean A0A;

    public C34975GiT(Activity activity, Context context, Intent intent, Uri uri, FbUserSession fbUserSession, GTB gtb, Message message, MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam, MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam2, Integer num, boolean z) {
        this.A05 = gtb;
        this.A04 = fbUserSession;
        this.A07 = messengerInAppBrowserLaunchParam;
        this.A01 = context;
        this.A03 = uri;
        this.A02 = intent;
        this.A09 = num;
        this.A00 = activity;
        this.A06 = message;
        this.A08 = messengerInAppBrowserLaunchParam2;
        this.A0A = z;
    }

    @Override // p000X.U9R
    public void onFailure(Throwable th) {
        GTB gtb = this.A05;
        C18N.A0I(gtb.A07).DBS("MessengerBrowserLauncher", "Failed to re-fetch session cookies for Messenger's in app browser", th);
        C62162rm c62162rm = (C62162rm) gtb.A09.get();
        FbUserSession fbUserSession = this.A04;
        EnumC93794aH enumC93794aH = this.A07.A03;
        C24750yX.A0G(enumC93794aH, 1);
        if (enumC93794aH == EnumC93794aH.A0H) {
            C62162rm.A02(c62162rm).markerAnnotate(263198927, "failed_to_reload_cookies", true);
            ((C0NX) C273418w.A0D(c62162rm.A01)).ACl("failed_to_reload_cookies", 263198927).report();
        }
        Context context = this.A01;
        Uri uri = this.A03;
        GTB.A02(this.A00, context, this.A02, uri, fbUserSession, gtb, this.A06, this.A08, this.A09, this.A0A);
    }

    @Override // p000X.U9R
    public void onSuccess() {
        GTB gtb = this.A05;
        C62162rm c62162rm = (C62162rm) gtb.A09.get();
        FbUserSession fbUserSession = this.A04;
        EnumC93794aH enumC93794aH = this.A07.A03;
        C24750yX.A0G(enumC93794aH, 1);
        if (enumC93794aH == EnumC93794aH.A0H) {
            C62162rm.A02(c62162rm).markerAnnotate(263198927, "successfully_reloaded_cookies", true);
        }
        Context context = this.A01;
        Uri uri = this.A03;
        GTB.A02(this.A00, context, this.A02, uri, fbUserSession, gtb, this.A06, this.A08, this.A09, this.A0A);
    }
}
