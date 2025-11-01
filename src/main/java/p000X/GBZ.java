package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.rtc.callstatus.notification.MissedCallNotification;
import java.util.concurrent.ExecutionException;

/* loaded from: classes7.dex */
public final class GBZ {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;

    public GBZ() {
        Context contextA0D = C18N.A0D();
        this.A00 = contextA0D;
        this.A08 = C273318u.A00(100478);
        this.A02 = C273318u.A00(98353);
        this.A01 = C273518x.A00(131140);
        this.A06 = C273518x.A00(32937);
        this.A04 = C273318u.A01(contextA0D, 67056);
        this.A09 = C273318u.A01(contextA0D, 67054);
        this.A07 = C273518x.A00(100514);
        this.A05 = C273518x.A00(49731);
        this.A0A = C273518x.A00(65718);
        this.A03 = C18N.A0L();
        this.A0B = C273518x.A00(68228);
    }

    public final Integer A00(FbUserSession fbUserSession, MessagingNotification messagingNotification) throws Resources.NotFoundException {
        int iA01;
        Long lA0c;
        C24750yX.A0G(fbUserSession, 0);
        MissedCallNotification missedCallNotification = (MissedCallNotification) messagingNotification;
        C4MI c4mi = missedCallNotification.A03;
        if (c4mi != null && c4mi.A05) {
            return C0RG.A0N;
        }
        ThreadKey threadKey = missedCallNotification.A02;
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        try {
            iA01 = AnonymousClass001.A01(ECF.A1D(((HQM) C273418w.A0D(this.A02)).BLz(fbUserSession, threadKey)));
        } catch (InterruptedException | ExecutionException e) {
            C78343kV.A03.A06("DefaultMessagingNotificationHandler", "Error loading unseen missed calls for thread", e);
            iA01 = 0;
        }
        String str = missedCallNotification.A07;
        if (str == null || (lA0c = C18O.A0c(str)) == null) {
            return C0RG.A00;
        }
        C79113lz c79113lzA0l = ECF.A0l();
        ECF.A1T(c79113lzA0l, EnumC27841Bf.FACEBOOK, lA0c.toString());
        c79113lzA0l.A0E = null;
        C876846i.A02(fbUserSession, c79113lzA0l.A00(), threadKey, null, new GoL(fbUserSession, messagingNotification, missedCallNotification, this, lA0c, iA01), (C876846i) C273418w.A0D(this.A06));
        return C0RG.A0Y;
    }
}
