package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;

/* loaded from: classes7.dex */
public final class EE8 implements InterfaceC75733dX {

    /* renamed from: $t */
    public final int f1631$t;
    public final Object A00;

    public EE8(Object obj, int i) {
        this.f1631$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x004c  */
    @Override // p000X.InterfaceC75733dX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CLO() {
        InterfaceC75733dX interfaceC75733dX;
        LithoView lithoView;
        String str;
        int i = this.f1631$t;
        Object obj = this.A00;
        switch (i) {
            case 0:
                EE4 ee4 = (EE4) obj;
                EnumC40731qI enumC40731qIA00 = AbstractC40711qG.A00(ee4.getContext());
                MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) ee4.A09.get();
                FbUserSession fbUserSession = ee4.A01;
                if (fbUserSession != null) {
                    messagingPerformanceLogger.A0W(fbUserSession, enumC40731qIA00);
                    return;
                } else {
                    AnonymousClass066.A00(fbUserSession);
                    throw C0RU.createAndThrow();
                }
            case 1:
                F0B f0b = (F0B) obj;
                EnumC40731qI enumC40731qIA002 = AbstractC40711qG.A00(f0b.getContext());
                MessagingPerformanceLogger messagingPerformanceLoggerA0G = ECH.A0G(f0b.A0X);
                FbUserSession fbUserSession2 = f0b.A01;
                interfaceC75733dX = null;
                if (fbUserSession2 != null) {
                    messagingPerformanceLoggerA0G.A0W(fbUserSession2, enumC40731qIA002);
                    lithoView = f0b.A05;
                    if (lithoView == null) {
                        str = "contactsListView";
                    }
                    lithoView.A03 = interfaceC75733dX;
                    return;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            default:
                EVe eVe = (EVe) obj;
                EnumC40731qI enumC40731qIA003 = AbstractC40711qG.A00(eVe.getContext());
                MessagingPerformanceLogger messagingPerformanceLoggerA0G2 = ECH.A0G(eVe.A0H);
                FbUserSession fbUserSession3 = eVe.A01;
                interfaceC75733dX = null;
                if (fbUserSession3 != null) {
                    messagingPerformanceLoggerA0G2.A0W(fbUserSession3, enumC40731qIA003);
                    lithoView = eVe.A02;
                    if (lithoView == null) {
                        str = "activeNowListView";
                    }
                    lithoView.A03 = interfaceC75733dX;
                    return;
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
        }
    }
}
