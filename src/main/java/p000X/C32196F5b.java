package p000X;

import android.os.Bundle;
import com.facebook.messaging.service.model.NewMessageResult;

/* renamed from: X.F5b */
/* loaded from: classes7.dex */
public final class C32196F5b extends F6Z {
    public C0M4 A00;
    public GQV A01;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        NewMessageResult newMessageResultA0a = ECG.A0a(bundle);
        if (newMessageResultA0a != null) {
            ECJ.A0N(this.A00).A08(newMessageResultA0a, ((C35809H2z) C32394FEw.A00((C32394FEw) c34199GCc.A02, 33)).deltaNewMessage, c34199GCc.A00);
        }
    }
}
