package p000X;

import android.os.Message;
import java.util.List;

/* renamed from: X.6Ma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132736Ma {
    public Message A00;
    public C6LR A01;

    public static void A00(C132736Ma c132736Ma) {
        c132736Ma.A00 = null;
        c132736Ma.A01 = null;
        List list = C6LR.A01;
        synchronized (list) {
            if (list.size() < 50) {
                list.add(c132736Ma);
            }
        }
    }

    public void A01() {
        Message message = this.A00;
        if (message == null) {
            AbstractC116205dI.A01(message);
            throw C0RU.createAndThrow();
        }
        message.sendToTarget();
        A00(this);
    }
}
