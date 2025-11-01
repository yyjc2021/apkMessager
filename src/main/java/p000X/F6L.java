package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.reliability.AggregatedReliabilityLogger;
import com.facebook.messaging.model.messages.Message;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class F6L extends F6Z {
    public FbUserSession A00;
    public AggregatedReliabilityLogger A01;
    public C1OF A02;
    public GQd A03;
    public C101144ns A04;
    public C101054ni A05;
    public C100654n3 A06;
    public C5QQ A07;
    public C34589Gc0 A08;
    public C34444GSs A09;
    public GQV A0A;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Message message = (Message) bundle.getParcelable("sentMessage");
        if (message != null) {
            C101144ns c101144ns = this.A04;
            long j = c34199GCc.A00;
            c101144ns.A03.A0Z(message, null, C34041G1k.A02, j);
            this.A08.A02(message, j);
            message.A10.isEmpty();
        }
        String string = AbstractC35722Gzq.A0P(c34199GCc.A02).messageMetadata.offlineThreadingId.toString();
        if (string != null) {
            this.A01.A08(null, C0RG.A00, string);
        }
    }
}
