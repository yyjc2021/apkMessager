package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1Su */
/* loaded from: classes2.dex */
public final class C31451Su {
    public long A00;
    public long A01;
    public final List A03 = new ArrayList();
    public final C273418w A02 = C273518x.A00(65750);
    public final String[] A04 = {"com.facebook.push", "com.google.firebase"};

    public final void A00(InterfaceC90154In interfaceC90154In) {
        C24750yX.A0G(interfaceC90154In, 0);
        List list = this.A03;
        synchronized (list) {
            list.add(interfaceC90154In);
        }
    }
}
