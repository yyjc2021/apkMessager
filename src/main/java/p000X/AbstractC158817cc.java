package p000X;

import android.app.NotificationChannel;
import com.facebook.messenger.notification.engine.MSGNotificationEngineContext;
import com.facebook.messenger.notification.engine.NotificationEngineValueProviderGetterCompletionCallback;
import com.facebook.tigon.tigonhuc.HucClient;
import org.json.JSONException;

/* renamed from: X.7cc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC158817cc implements InterfaceC165377nr {
    @Override // com.facebook.messenger.notification.engine.MSGNotificationEngineValueProvider.ProviderGetterCallback
    public void getValueForKey(MSGNotificationEngineContext mSGNotificationEngineContext, String str, NotificationEngineValueProviderGetterCompletionCallback notificationEngineValueProviderGetterCompletionCallback) throws JSONException, NumberFormatException {
        C03R c03rA17;
        AbstractC93764aE.A13(mSGNotificationEngineContext, str, notificationEngineValueProviderGetterCompletionCallback);
        if ((this instanceof C94554be) || (this instanceof C94544bd) || (this instanceof C94564bf) || (this instanceof C94534bc)) {
            c03rA17 = C18N.A17(C18N.A0g(), null);
        } else {
            C94524bb c94524bb = (C94524bb) this;
            NotificationChannel notificationChannelA0D = ((C40341pU) C273418w.A0D(c94524bb.A01)).A0D(((C78753lI) C273418w.A0D(c94524bb.A00)).A05(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS));
            c03rA17 = notificationChannelA0D != null ? C18N.A17(notificationChannelA0D.getId(), null) : new C03R(null, null);
        }
        Object obj = c03rA17.first;
        Throwable th = (Throwable) c03rA17.second;
        if (th != null) {
            notificationEngineValueProviderGetterCompletionCallback.failure(mSGNotificationEngineContext, th);
        } else {
            notificationEngineValueProviderGetterCompletionCallback.success(mSGNotificationEngineContext, obj);
        }
    }
}
