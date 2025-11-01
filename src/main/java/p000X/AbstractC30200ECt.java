package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;

/* renamed from: X.ECt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC30200ECt implements HRF {
    public final C0M4 A00 = C271918d.A00(68932);

    public abstract void A0g(MessagingNotification messagingNotification);

    public abstract void A0h(MessagingNotification messagingNotification);

    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
    @Override // p000X.HRF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ABD(MessagingNotification messagingNotification) {
        int iOrdinal;
        if ((this instanceof C1073352k) && ((iOrdinal = messagingNotification.A02.ordinal()) == 0 || iOrdinal == 4)) {
            FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
            this.A00.get();
            if (!C18N.A1X(AbstractC93734aB.A0o(fbUserSessionA06, 0), 72340958800386242L)) {
            }
        } else {
            int iOrdinal2 = messagingNotification.A02.ordinal();
            if (iOrdinal2 == 0 || iOrdinal2 == 4) {
                NewMessageNotification newMessageNotification = (NewMessageNotification) messagingNotification;
                C1073352k c1073352k = (C1073352k) this;
                ((C126335wy) c1073352k.A0M.get()).A01(newMessageNotification).A00(AbstractC93724aA.A00(1497));
                ((C876846i) c1073352k.A0N.get()).A07(C1073352k.A08(), newMessageNotification);
                return;
            }
        }
        A0g(messagingNotification);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
    @Override // p000X.HRF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Blc(FbUserSession fbUserSession, MessagingNotification messagingNotification) throws Throwable {
        int i;
        int iOrdinal;
        if ((this instanceof C1073352k) && ((iOrdinal = messagingNotification.A02.ordinal()) == 0 || iOrdinal == 4)) {
            this.A00.get();
            if (!C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72340958800386242L)) {
            }
        } else {
            int iOrdinal2 = messagingNotification.A02.ordinal();
            if (iOrdinal2 == 0 || iOrdinal2 == 4) {
                NewMessageNotification newMessageNotification = (NewMessageNotification) messagingNotification;
                C1073352k c1073352k = (C1073352k) this;
                ((C5RE) c1073352k.A0D.get()).A01(((MessagingNotification) newMessageNotification).A03, AbstractC93724aA.A00(1593), null);
                C02M.A05(AbstractC93724aA.A00(642), -1344320805);
                try {
                    c1073352k.A0k(newMessageNotification);
                    C02M.A00(1785820327);
                    C02M.A05(AbstractC93724aA.A00(641), -692005125);
                    try {
                        c1073352k.A0i(C1073352k.A08(), newMessageNotification);
                        C02M.A00(1856546409);
                        return;
                    } catch (Throwable th) {
                        th = th;
                        i = 860349814;
                        C02M.A00(i);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    i = 265512224;
                }
            }
        }
        A0h(messagingNotification);
    }
}
