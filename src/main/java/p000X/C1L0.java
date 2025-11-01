package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: X.1L0, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1L0 {
    public static C1L0 A01;
    public final Handler A00;

    public C1L0(final Looper looper, final C1L2 c1l2, final C1KU c1ku) {
        this.A00 = new Handler(looper, c1l2, c1ku) { // from class: X.1L4
            public C1KU A00;
            public final C1L2 A01;

            {
                this.A00 = c1ku;
                this.A01 = c1l2;
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                C1L2 c1l22;
                Object obj = message.obj;
                if (obj instanceof C48K) {
                    C48K c48k = (C48K) obj;
                    try {
                        if (!c48k.A07(true) || (c1l22 = this.A01) == null) {
                            return;
                        }
                        c1l22.A00(c48k, message.arg1, message.arg2, true);
                    } catch (Error | Exception e) {
                        this.A00.A03(c48k, e);
                    }
                }
            }
        };
    }
}
