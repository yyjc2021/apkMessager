package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.service.model.NewMessageResult;

/* loaded from: classes7.dex */
public final class F6E extends F6Z {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C100914nU A06;
    public GQV A07;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        NewMessageResult newMessageResultA0a = ECG.A0a(bundle);
        if (newMessageResultA0a != null) {
            ECJ.A0N(this.A05).A08(newMessageResultA0a, ((H33) C32394FEw.A00((C32394FEw) c34199GCc.A02, 30)).newMessage, c34199GCc.A00);
        }
    }
}
