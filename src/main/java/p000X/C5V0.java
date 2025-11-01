package p000X;

import android.app.PendingIntent;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.push.constants.PushProperty;
import java.util.HashMap;

/* renamed from: X.5V0 */
/* loaded from: classes4.dex */
public final class C5V0 extends C1518078k {
    public final int A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final MessagingNotification A07;

    public C5V0(Context context, FbUserSession fbUserSession, MessagingNotification messagingNotification, int i) {
        super(context, (String) null);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A00 = i;
        this.A07 = messagingNotification;
        this.A05 = C273318u.A00(100491);
        this.A03 = C273318u.A00(67833);
        this.A06 = C273518x.A00(66068);
        this.A04 = C273518x.A00(49272);
    }

    private final void A00(FbUserSession fbUserSession) {
        MessagingNotification messagingNotification = this.A07;
        if (messagingNotification != null) {
            C5JV c5jv = (C5JV) C273418w.A0D(this.A04);
            HashMap mapA03 = messagingNotification.A03();
            if (mapA03 != null) {
                String strA01 = C5JV.A01(mapA03);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_business_notification_extension_impression");
                if (C5JV.A04(c5jv) && C5JV.A05(c5jv, strA01) && c62112rgA0A.isSampled()) {
                    C62112rg.A06(c62112rgA0A, "business_inbox_notification");
                    C7DG c7dg = new C7DG();
                    c7dg.A07("notification_message_id", mapA03.containsKey("message_id") ? AbstractC93734aB.A17("message_id", mapA03) : "");
                    c7dg.A07("notification_type", C5JV.A01(mapA03));
                    c7dg.A03("notification_extension", AnonymousClass001.A0K());
                    C5JV.A02(c7dg, c62112rgA0A, fbUserSession);
                }
            }
        }
    }

    private final boolean A01() {
        int i;
        MessagingNotification messagingNotification;
        PushProperty pushProperty;
        if (!C18P.A1O() || (((C2AO) C273418w.A0D(this.A06)).A0D() && ((i = this.A00) == 10051 || (!((messagingNotification = this.A07) == null || (pushProperty = messagingNotification.A03) == null || pushProperty.A04 != EnumC110885Ia.A0M) || i == 10084)))) {
            return true;
        }
        C273418w.A0G(this.A03);
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        AbstractC93754aD.A13(contextA0H);
        if (!C18N.A1X(C1CO.A08(), 36313570530762079L)) {
            return false;
        }
        int i2 = this.A00;
        return i2 == 20023 || i2 == 20002;
    }

    @Override // p000X.C1518078k
    public /* bridge */ /* synthetic */ void A0C(PendingIntent pendingIntent, CharSequence charSequence, int i) {
        if (A01()) {
            A00(this.A02);
            super.A0C(pendingIntent, charSequence, i);
        }
    }

    @Override // p000X.C1518078k
    public /* bridge */ /* synthetic */ void A0G(C125735vu c125735vu) {
        if (A01()) {
            A00(this.A02);
            super.A0G(c125735vu);
        }
    }

    @Override // p000X.C1518078k
    public /* bridge */ /* synthetic */ void A0H(InterfaceC161677hV interfaceC161677hV) {
        if (A01()) {
            interfaceC161677hV.ASw(this);
            A00(this.A02);
        }
    }
}
