package p000X;

import com.facebook.msys.mci.SessionedNotificationCenter;
import com.facebook.msys.util.NotificationScope;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1s1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C41651s1 implements InterfaceC75893dr {
    public final SessionedNotificationCenter A01;
    public final Map A02 = new ConcurrentHashMap();
    public final C4BH A00 = new C62412sB(this, 9);

    public C41651s1(SessionedNotificationCenter sessionedNotificationCenter) {
        this.A01 = sessionedNotificationCenter;
    }

    public final NotificationScope A00(InterfaceC90064Id interfaceC90064Id, String str) {
        return A01(interfaceC90064Id, str, 1);
    }

    public NotificationScope A01(InterfaceC90064Id interfaceC90064Id, String str, int i) {
        NotificationScope notificationScope = new NotificationScope();
        this.A01.addObserver(this.A00, str, i, notificationScope);
        this.A02.put(notificationScope, interfaceC90064Id);
        return notificationScope;
    }

    @Override // p000X.InterfaceC75893dr
    public void DGq(NotificationScope notificationScope, String str) {
        this.A02.remove(notificationScope);
        this.A01.removeObserver(this.A00, str, notificationScope);
    }
}
