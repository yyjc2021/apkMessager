package p000X;

import com.facebook.messenger.notification.engine.MSGNotificationEngineContext;
import com.facebook.messenger.notification.engine.NotificationEngineValueProviderGetterCompletionCallback;
import com.facebook.messenger.notification.engine.NotificationEngineValueType;

/* renamed from: X.4bz */
/* loaded from: classes4.dex */
public final class C94654bz implements InterfaceC165377nr {
    @Override // p000X.InterfaceC165377nr
    public String Av1() {
        return "context.enableEngineAnnotation";
    }

    @Override // p000X.InterfaceC165377nr
    public NotificationEngineValueType BMn() {
        return NotificationEngineValueType.NOTIFICATION_ENGINE_VALUE_TYPE_BOOLEAN;
    }

    @Override // com.facebook.messenger.notification.engine.MSGNotificationEngineValueProvider.ProviderGetterCallback
    public void getValueForKey(MSGNotificationEngineContext mSGNotificationEngineContext, String str, NotificationEngineValueProviderGetterCompletionCallback notificationEngineValueProviderGetterCompletionCallback) {
        AbstractC93754aD.A1K(mSGNotificationEngineContext, notificationEngineValueProviderGetterCompletionCallback);
        C1BN.A0A();
        notificationEngineValueProviderGetterCompletionCallback.success(mSGNotificationEngineContext, C18P.A0b(C1CO.A08(), 36314073042853957L));
    }
}
