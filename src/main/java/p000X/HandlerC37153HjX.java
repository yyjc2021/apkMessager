package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: X.HjX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class HandlerC37153HjX extends Handler {
    public HandlerC37153HjX(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        HTZ htz;
        InterfaceC44543KyP interfaceC44543KyPA0C;
        super.handleMessage(message);
        C40240J6d c40240J6d = (C40240J6d) message.obj;
        if (message.what != 0 || c40240J6d == null || (htz = c40240J6d.A0F) == null || c40240J6d.A0E == null || (interfaceC44543KyPA0C = htz.A0C()) == null) {
            return;
        }
        HTZ htz2 = c40240J6d.A0F;
        C36443HSz c36443HSz = new C36443HSz();
        c36443HSz.A02(Float.valueOf(c40240J6d.A08 / 2.1474836E9f));
        C118825ig c118825ig = c40240J6d.A0E;
        c36443HSz.A03(c118825ig);
        AbstractC36766Hcw.A03(htz2, c118825ig, c36443HSz, interfaceC44543KyPA0C);
    }
}
