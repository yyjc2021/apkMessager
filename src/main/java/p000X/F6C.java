package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.service.model.NewMessageResult;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class F6C extends F6Z {
    public FbUserSession A00;
    public InterfaceC17960lN A01;
    public C0M4 A02;
    public C100654n3 A03;
    public C34682Gda A04;
    public C34589Gc0 A05;
    public C34444GSs A06;
    public GQV A07;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        NewMessageResult newMessageResultA0a = ECG.A0a(bundle);
        if (newMessageResultA0a != null) {
            ECF.A0g(this.A02).A0B(newMessageResultA0a, c34199GCc.A00);
            C34589Gc0.A00(newMessageResultA0a.A01.A0V, this.A05);
        }
    }
}
