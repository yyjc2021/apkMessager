package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.msys.pushnotifications.plugins.armadilloprefetch.impl.ArmadilloPrefetchMediaPreviewImplementation;
import com.facebook.messaging.notify.type.MessageRequestNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.48L, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C48L {
    public C883049l A00;

    public void A00(FbUserSession fbUserSession, NewMessageNotification newMessageNotification) {
        C878447f c878447f = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c878447f.A05;
        c1ye.A05("messaging.msys.pushnotifications.armadillonotificationclient.ArmadilloNotificationClientInterfaceSpec", "afterNotifyNewMessage");
        try {
            if (C878447f.A00(c878447f)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.msys.pushnotifications.armadilloprefetch.impl.ArmadilloPrefetchMediaPreviewImplementation", "afterNotifyNewMessage");
                try {
                    try {
                        ArmadilloPrefetchMediaPreviewImplementation armadilloPrefetchMediaPreviewImplementation = c878447f.A03;
                        C24750yX.A0G(fbUserSession, 1);
                        if (!C18N.A1X(C1CO.A03(), 72341607340776746L)) {
                            ArmadilloPrefetchMediaPreviewImplementation.A00(fbUserSession, armadilloPrefetchMediaPreviewImplementation, newMessageNotification);
                        }
                        C18P.A18(c1ye);
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    public void A01(FbUserSession fbUserSession, NewMessageNotification newMessageNotification) {
        C878447f c878447f = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c878447f.A05;
        c1ye.A05("messaging.msys.pushnotifications.armadillonotificationclient.ArmadilloNotificationClientInterfaceSpec", "beforeNotifyNewMessage");
        try {
            if (C878447f.A00(c878447f)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.msys.pushnotifications.armadilloprefetch.impl.ArmadilloPrefetchMediaPreviewImplementation", "beforeNotifyNewMessage");
                try {
                    try {
                        ArmadilloPrefetchMediaPreviewImplementation armadilloPrefetchMediaPreviewImplementation = c878447f.A03;
                        C24750yX.A0G(fbUserSession, 1);
                        if (C18N.A1X(C1CO.A03(), 72341607340776746L)) {
                            ArmadilloPrefetchMediaPreviewImplementation.A00(fbUserSession, armadilloPrefetchMediaPreviewImplementation, newMessageNotification);
                        }
                        C18P.A18(c1ye);
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    public void A02(MessageRequestNotification messageRequestNotification) {
        C878447f c878447f = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c878447f.A05;
        c1ye.A05("messaging.msys.pushnotifications.armadillonotificationclient.ArmadilloNotificationClientInterfaceSpec", "notifyMessageRequestNotification");
        try {
            if (!C878447f.A01(c878447f)) {
                if (C878447f.A00(c878447f)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.msys.pushnotifications.armadilloprefetch.impl.ArmadilloPrefetchMediaPreviewImplementation", "notifyMessageRequestNotification");
                }
            } else {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.msys.pushnotifications.defaultarmadillonotification.client.DefaultArmadilloNotificationClientImplementation", "notifyMessageRequestNotification");
                try {
                    try {
                        ((C45E) C273418w.A0D(c878447f.A04.A01)).BmA(messageRequestNotification);
                    } finally {
                        C18P.A18(c1ye);
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    public void A03(NewMessageNotification newMessageNotification) {
        C878447f c878447f = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c878447f.A05;
        c1ye.A05("messaging.msys.pushnotifications.armadillonotificationclient.ArmadilloNotificationClientInterfaceSpec", "notifyNewMessage");
        try {
            if (!C878447f.A01(c878447f)) {
                if (C878447f.A00(c878447f)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.msys.pushnotifications.armadilloprefetch.impl.ArmadilloPrefetchMediaPreviewImplementation", "notifyNewMessage");
                }
            } else {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.msys.pushnotifications.defaultarmadillonotification.client.DefaultArmadilloNotificationClientImplementation", "notifyNewMessage");
                try {
                    try {
                        ((C45E) C273418w.A0D(c878447f.A04.A01)).BmW(newMessageNotification);
                    } finally {
                        C18P.A18(c1ye);
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
