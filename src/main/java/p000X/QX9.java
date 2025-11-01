package p000X;

import android.os.Message;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingDeque;

/* loaded from: classes10.dex */
public final class QX9 {
    public volatile C54039Qmn A06;
    public final Object A02 = AnonymousClass001.A0S();
    public final ConcurrentLinkedQueue A05 = new ConcurrentLinkedQueue();
    public final BlockingDeque A04 = new LinkedBlockingDeque();
    public boolean A01 = false;
    public boolean A00 = false;
    public final Thread A03 = new C55194RcG(this);

    public static void A00(Message message, QX9 qx9) {
        int i = message.what;
        if (i == 8 || i == 9) {
            qx9.A04.addFirst(message);
        } else {
            qx9.A04.addLast(message);
        }
    }
}
