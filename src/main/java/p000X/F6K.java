package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.service.model.NewMessageResult;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class F6K extends F6Z {
    public FbUserSession A00;
    public InterfaceC17960lN A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C101054ni A05;
    public C100654n3 A06;
    public C34589Gc0 A07;
    public C34444GSs A08;
    public GQV A09;
    public String A0A;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        NewMessageResult newMessageResultA0a = ECG.A0a(bundle);
        if (newMessageResultA0a != null) {
            C0M4 c0m4 = this.A02;
            ECF.A0g(c0m4).A0C(newMessageResultA0a, AbstractC33389Foi.A00(((H3H) C32394FEw.A00((C32394FEw) c34199GCc.A02, 9)).messageMetadata), c34199GCc.A00);
            C101144ns c101144nsA0g = ECF.A0g(c0m4);
            c101144nsA0g.A03.A0c(newMessageResultA0a.A03);
            C34589Gc0.A00(newMessageResultA0a.A01.A0V, this.A07);
        }
        if (AbstractC35722Gzq.A0X(this.A03)) {
            GQV gqv = this.A09;
            C32394FEw c32394FEw = (C32394FEw) c34199GCc.A02;
            AbstractC35722Gzq.A0U(this.A04, gqv.A01(((H3H) C32394FEw.A00(c32394FEw, 9)).messageMetadata.threadKey), c32394FEw);
        }
    }
}
