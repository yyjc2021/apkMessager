package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.service.model.NewMessageResult;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class F6V extends F6Z {
    public FbUserSession A00;
    public InterfaceC17960lN A01;
    public C0M4 A02;
    public C101054ni A03;
    public C100654n3 A04;
    public C34589Gc0 A05;
    public C34444GSs A06;
    public GQV A07;
    public String A08;

    public static boolean A00(F6V f6v, C32394FEw c32394FEw) {
        Iterator it = ((H3W) C32394FEw.A00(c32394FEw, 8)).addedParticipants.iterator();
        while (it.hasNext()) {
            Long l = ((C35855H4t) it.next()).userFbId;
            if (l != null && f6v.A08.equals(ECG.A13(l))) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        NewMessageResult newMessageResultA0a = ECG.A0a(bundle);
        if (newMessageResultA0a != null) {
            C0M4 c0m4 = this.A02;
            C101144ns c101144nsA0g = ECF.A0g(c0m4);
            long j = c34199GCc.A00;
            C32394FEw c32394FEw = (C32394FEw) c34199GCc.A02;
            c101144nsA0g.A0C(newMessageResultA0a, AbstractC33389Foi.A00(((H3W) C32394FEw.A00(c32394FEw, 8)).messageMetadata), j);
            C101144ns c101144nsA0g2 = ECF.A0g(c0m4);
            c101144nsA0g2.A03.A0c(newMessageResultA0a.A03);
            ECF.A0g(c0m4).A0D(GG5.A01(((H3W) C32394FEw.A00(c32394FEw, 8)).addedParticipants));
            C34589Gc0.A00(newMessageResultA0a.A01.A0V, this.A05);
        }
    }
}
