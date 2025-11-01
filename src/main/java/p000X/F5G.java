package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.bizrtc.model.PageMessageNotification;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.push.constants.PushProperty;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class F5G extends AbstractC35722Gzq {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        C35856H4u c35856H4u = (C35856H4u) C32393FEv.A00((C32393FEv) c34199GCc.A02, 107);
        FbUserSession fbUserSession = this.A01;
        long jAxM = C18N.A0Q(this.A03).AxM(C18N.A0S(C23A.A0K, c35856H4u.pageId.toString()), -1L);
        Long l = c35856H4u.pushTimestamp;
        if (l == null || jAxM <= TimeUnit.SECONDS.toMillis(l.longValue())) {
            C33840Fwi c33840Fwi = (C33840Fwi) this.A04.get();
            C24750yX.A0G(this.A01, 0);
            if (c33840Fwi.A00.A0A() || !C18N.A1X(C1CO.A08(), 36316005777156608L)) {
                return;
            }
            EnumC110885Ia enumC110885Ia = EnumC110885Ia.A0M;
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str = c35856H4u.messageId;
            String string = NotificationType.A5m.toString();
            String string2 = c35856H4u.senderId.toString();
            Long l2 = c35856H4u.pushTimestamp;
            PushProperty pushProperty = new PushProperty(enumC110885Ia, null, null, null, null, str, string, string2, null, null, null, null, null, null, null, 0, jCurrentTimeMillis, l2 == null ? 0L : l2.longValue(), 0L, false);
            EnumC83273tb enumC83273tb = EnumC83273tb.A3Y;
            String str2 = c35856H4u.senderProfPicUrl;
            String str3 = c35856H4u.title;
            PageMessageNotification pageMessageNotificationA00 = AbstractC156137Tz.A00(enumC83273tb, pushProperty, null, c35856H4u.messageId, null, null, c35856H4u.pageId.toString(), c35856H4u.pageName, c35856H4u.pageProfPicUrl, c35856H4u.senderId.toString(), c35856H4u.senderName, str2, c35856H4u.body, str3, null);
            ((C90774Ll) this.A05.get()).A07(this.A00, fbUserSession, pageMessageNotificationA00);
            ((C5JV) this.A02.get()).A08(((MessagingNotification) pageMessageNotificationA00).A03);
        }
    }
}
