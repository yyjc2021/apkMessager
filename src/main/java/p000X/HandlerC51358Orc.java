package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: X.Orc */
/* loaded from: classes10.dex */
public final class HandlerC51358Orc extends Handler {

    /* renamed from: $t */
    public final int f3097$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC51358Orc(Looper looper, Object obj, int i) {
        super(looper);
        this.f3097$t = i;
        this.A00 = obj;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        LinkedList linkedList;
        if (this.f3097$t != 0) {
            if (message.what == 1) {
                R4Z r4z = (R4Z) this.A00;
                if (r4z.A00 != null) {
                    synchronized (r4z.A03) {
                        r4z.A00.removeMessages(1);
                        r4z.A02 = false;
                        linkedList = r4z.A01;
                        r4z.A01 = C18N.A11();
                    }
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    return;
                }
                return;
            }
            return;
        }
        C51415Osw c51415Osw = (C51415Osw) this.A00;
        int i = message.what;
        if (i == 0) {
            C53988QkT c53988QkTA01 = (C53988QkT) message.obj;
            int i2 = message.arg1;
            int i3 = message.arg2;
            boolean z = i3 != -1;
            int i4 = c51415Osw.A02 - i2;
            c51415Osw.A02 = i4;
            if (i4 == 0) {
                if (c53988QkTA01.A02 == -9223372036854775807L) {
                    c53988QkTA01 = c53988QkTA01.A01(c53988QkTA01.A05, 0L, c53988QkTA01.A01, c53988QkTA01.A0D);
                }
                if ((!c51415Osw.A0H.A03.A0D() || c51415Osw.A0L) && c53988QkTA01.A03.A0D()) {
                    c51415Osw.A00 = 0;
                    c51415Osw.A01 = 0;
                    c51415Osw.A06 = 0L;
                    c51415Osw.A05 = 0L;
                }
                int i5 = c51415Osw.A0L ? 0 : 2;
                c51415Osw.A0L = false;
                C51415Osw.A04(c51415Osw, c53988QkTA01, i3, i5, z);
                return;
            }
            return;
        }
        if (i == 1) {
            C6K1 c6k1 = (C6K1) message.obj;
            if (c51415Osw.A0B.equals(c6k1)) {
                return;
            }
            c51415Osw.A0B = c6k1;
            Iterator it2 = c51415Osw.A0f.iterator();
            while (it2.hasNext()) {
                ((InterfaceC56027RuY) it2.next()).CKc(c6k1);
            }
            return;
        }
        if (i == 2) {
            Ot0 ot0 = (Ot0) message.obj;
            c51415Osw.A0G = ot0;
            Iterator it3 = c51415Osw.A0f.iterator();
            while (it3.hasNext()) {
                ((InterfaceC56027RuY) it3.next()).CKv(ot0);
            }
            return;
        }
        if (i != 3) {
            if (i != 4 && i != 5) {
                throw AbstractC50863Ofy.A0g();
            }
            return;
        }
        int i6 = c51415Osw.A03 - 1;
        c51415Osw.A03 = i6;
        if (i6 == 0) {
            c51415Osw.A0N = AnonymousClass001.A1U(message.obj);
            Iterator it4 = c51415Osw.A0f.iterator();
            while (it4.hasNext()) {
                InterfaceC56027RuY interfaceC56027RuY = (InterfaceC56027RuY) it4.next();
                boolean z2 = c51415Osw.A0N;
                if (z2) {
                    interfaceC56027RuY.CL2(z2, c51415Osw.A0H.A00);
                }
            }
        }
    }
}
