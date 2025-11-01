package p000X;

import android.view.View;
import com.facebook.messaging.business.notificationmessages.plugins.implementations.optout.MsysNotificationMessagesOptoutCtaHandler;
import java.util.Map;

/* loaded from: classes5.dex */
public final class A7o implements View.OnClickListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ MsysNotificationMessagesOptoutCtaHandler A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ Map A03;

    public A7o(MsysNotificationMessagesOptoutCtaHandler msysNotificationMessagesOptoutCtaHandler, String str, Map map, int i) {
        this.A01 = msysNotificationMessagesOptoutCtaHandler;
        this.A00 = i;
        this.A03 = map;
        this.A02 = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05 = C0DX.A05(-1884368979);
        MsysNotificationMessagesOptoutCtaHandler msysNotificationMessagesOptoutCtaHandler = this.A01;
        ((C2S9) AbstractC29061Hl.A06(msysNotificationMessagesOptoutCtaHandler.A02, 65705)).A00(new C35640Gwp(this.A03, msysNotificationMessagesOptoutCtaHandler, this.A02, 4), this.A00);
        C0DX.A0B(400168657, iA05);
    }
}
