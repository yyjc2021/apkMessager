package p000X;

import android.app.AppOpsManager;
import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.facebook.location.platform.api.Location;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import redex.C$StoreFenceHelper;

/* renamed from: X.L8z */
/* loaded from: classes9.dex */
public final class HandlerC44861L8z extends Handler {
    public final ComponentName A00;
    public final /* synthetic */ AbstractServiceC44860L8y A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC44861L8z(ComponentName componentName, Looper looper, AbstractServiceC44860L8y abstractServiceC44860L8y) {
        super(looper);
        this.A01 = abstractServiceC44860L8y;
        this.A00 = componentName;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message != null) {
            AbstractServiceC44860L8y abstractServiceC44860L8y = this.A01;
            Object systemService = abstractServiceC44860L8y.getApplicationContext().getSystemService("appops");
            try {
                AnonymousClass066.A00(systemService);
                ((AppOpsManager) systemService).checkPackage(message.sendingUid, SignInWithGoogleFetchHelper.PROVIDER_PACKAGE);
                int i = message.what;
                if (i != 1) {
                    if (i == 2 || i == 4) {
                        return;
                    }
                    C18960nH.A0N("GcmTaskService", "Unrecognized message received: %s", message);
                    return;
                }
                Bundle data = message.getData();
                Messenger messenger = message.replyTo;
                String string = data.getString(FalcoACSProvider.TAG);
                if (messenger == null || string == null) {
                    return;
                }
                ComponentName componentName = this.A00;
                C49198Njc c49198Njc = new C49198Njc();
                c49198Njc.A01 = messenger;
                c49198Njc.A02 = string;
                c49198Njc.A00 = componentName;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                OGI ogiA00 = AbstractServiceC44860L8y.A00(data.getBundle(Location.EXTRAS), abstractServiceC44860L8y, c49198Njc, string);
                if (ogiA00 != null) {
                    ogiA00.A01();
                }
            } catch (SecurityException e) {
                C18960nH.A0H("GcmTaskService", "Message was not sent from GCM.", e);
            }
        }
    }
}
