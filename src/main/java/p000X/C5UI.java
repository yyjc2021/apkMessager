package p000X;

import com.facebook.msys.mci.NotificationCenter;
import com.facebook.msys.util.NotificationScope;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Deprecated
/* renamed from: X.5UI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5UI implements InterfaceC75893dr {
    public final NotificationCenter A01;
    public final Map A02 = new ConcurrentHashMap();
    public final C48T A00 = new C48T() { // from class: X.5UJ
        @Override // com.facebook.msys.mci.NotificationCenterInternal.NotificationCallbackInternal
        public void onNewNotification(String str, InterfaceC89124Do interfaceC89124Do, Map map) {
            if (interfaceC89124Do != null) {
                C5UI c5ui = this.A00;
                InterfaceC90064Id interfaceC90064Id = (InterfaceC90064Id) c5ui.A02.remove(interfaceC89124Do);
                if (interfaceC90064Id != null) {
                    c5ui.A01.removeObserver(c5ui.A00, str, interfaceC89124Do);
                    interfaceC90064Id.CQS(map);
                }
            }
        }
    };

    public C5UI(NotificationCenter notificationCenter) {
        this.A01 = notificationCenter;
    }

    @Override // p000X.InterfaceC75893dr
    public void DGq(NotificationScope notificationScope, String str) {
        this.A02.remove(notificationScope);
        this.A01.removeObserver(this.A00, str, notificationScope);
    }
}
