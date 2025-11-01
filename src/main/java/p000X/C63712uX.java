package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.messengerprefs.notif.NotifSettingsUpdateHandler;
import java.util.Map;
import java.util.Set;

/* renamed from: X.2uX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63712uX implements InterfaceC76223ei {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ NotifSettingsUpdateHandler A01;

    public C63712uX(FbUserSession fbUserSession, NotifSettingsUpdateHandler notifSettingsUpdateHandler) {
        this.A01 = notifSettingsUpdateHandler;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC76223ei
    public final void CXC(Set set) {
        if (set.contains("notification_settings")) {
            NotifSettingsUpdateHandler.A00(this.A00, this.A01);
        }
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }
}
