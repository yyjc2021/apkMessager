package p000X;

import android.view.View;
import com.facebook.messaging.business.notificationmessages.plugins.implementations.optin.MsysNotificationMessagesOptinCtaHandler;
import java.util.Map;

/* loaded from: classes5.dex */
public final class A7v implements View.OnClickListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ MsysNotificationMessagesOptinCtaHandler A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ Map A03;
    public final /* synthetic */ boolean A04;

    public A7v(MsysNotificationMessagesOptinCtaHandler msysNotificationMessagesOptinCtaHandler, String str, Map map, int i, boolean z) {
        this.A01 = msysNotificationMessagesOptinCtaHandler;
        this.A00 = i;
        this.A04 = z;
        this.A03 = map;
        this.A02 = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05 = C0DX.A05(-1996617793);
        MsysNotificationMessagesOptinCtaHandler msysNotificationMessagesOptinCtaHandler = this.A01;
        ((C2S9) AbstractC29061Hl.A06(msysNotificationMessagesOptinCtaHandler.A02, 65705)).A00(new AF2(msysNotificationMessagesOptinCtaHandler, this.A03, this.A02, 0, this.A04), this.A00);
        C0DX.A0B(297767930, iA05);
    }
}
