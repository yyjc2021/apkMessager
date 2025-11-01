package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.proxygen.TraceEventType;
import com.facebook.push.constants.PushProperty;

/* renamed from: X.2tZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63232tZ implements InterfaceC90154In {

    /* renamed from: $t */
    public final int f223$t;
    public final Object A00;

    public C63232tZ(Object obj, int i) {
        this.f223$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC90154In
    public void CHt(PushProperty pushProperty, String str) {
        C1T1 c1t1;
        int i;
        C74863bz c74863bz;
        switch (this.f223$t) {
            case 0:
                FbUserSession fbUserSessionA03 = C1BN.A03();
                NotificationType notificationType = NotificationType.A6C;
                String str2 = pushProperty.A0D;
                if (notificationType.A00(str2)) {
                    c1t1 = (C1T1) this.A00;
                    i = 1;
                    c74863bz = new C74863bz(fbUserSessionA03, c1t1.A01, c1t1, pushProperty.A05, pushProperty.A06, str, str2, pushProperty.A04.toString(), 1);
                } else {
                    if (!NotificationType.A5e.A00(str2)) {
                        return;
                    }
                    c1t1 = (C1T1) this.A00;
                    i = 2;
                    c74863bz = new C74863bz(fbUserSessionA03, c1t1.A00, c1t1, pushProperty.A05, pushProperty.A06, null, str2, pushProperty.A04.toString(), 2);
                }
                C1T1.A04(c1t1, c74863bz, i);
                return;
            case 1:
                if (NotificationType.A6C.A00(pushProperty.A0D)) {
                    C31441St.A00((C31441St) this.A00);
                    return;
                }
                return;
            default:
                synchronized (this) {
                    C31461Sv c31461Sv = (C31461Sv) this.A00;
                    NotificationType notificationType2 = NotificationType.A6C;
                    String str3 = pushProperty.A0D;
                    if (notificationType2.A00(str3)) {
                        C31461Sv.A01(C1BN.A03(), c31461Sv, TraceEventType.Push);
                        C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "push_source", pushProperty.A04.toString());
                        C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "push_type", str3);
                    }
                }
                return;
        }
    }
}
