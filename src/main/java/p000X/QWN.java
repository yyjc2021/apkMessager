package p000X;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes10.dex */
public final class QWN {
    public final C8F9 A00 = AbstractC50863Ofy.A0U();
    public final AtomicBoolean A01 = new AtomicBoolean();

    public static final PnK A00(QWN qwn, InterfaceC55821RqH interfaceC55821RqH) {
        List list = qwn.A00.A00;
        int iA0F = AbstractC50863Ofy.A0F(list);
        for (int i = 0; i < iA0F; i++) {
            PnK pnK = (PnK) list.get(i);
            if (pnK.A00 == interfaceC55821RqH) {
                return pnK;
            }
        }
        return null;
    }
}
