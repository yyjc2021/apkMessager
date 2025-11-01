package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import java.util.Iterator;

/* renamed from: X.OrV */
/* loaded from: classes10.dex */
public final class HandlerC51352OrV extends Handler {
    public final /* synthetic */ C54264QzJ A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC51352OrV(Looper looper, C54264QzJ c54264QzJ) {
        super(looper);
        this.A00 = c54264QzJ;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i != 0) {
            if (i == 1) {
                C54264QzJ c54264QzJ = this.A00;
                if (obj == c54264QzJ.A07) {
                    int i2 = c54264QzJ.A00;
                    if (i2 == 3 || i2 == 4) {
                        c54264QzJ.A07 = null;
                        if (obj2 instanceof Exception) {
                            C54264QzJ.A02(c54264QzJ, (Exception) obj2, false);
                            return;
                        }
                        try {
                            byte[] bArrCjf = c54264QzJ.A09.Cjf(c54264QzJ.A0I, (byte[]) obj2);
                            if (c54264QzJ.A0H != null && bArrCjf != null && bArrCjf.length != 0) {
                                c54264QzJ.A0H = bArrCjf;
                            }
                            c54264QzJ.A00 = 4;
                            Iterator it = c54264QzJ.A02.A01().iterator();
                            while (it.hasNext()) {
                                ((C6N2) it.next()).A00();
                            }
                            return;
                        } catch (Exception e) {
                            C54264QzJ.A02(c54264QzJ, e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        C54264QzJ c54264QzJ2 = this.A00;
        if (obj == c54264QzJ2.A08) {
            int i3 = c54264QzJ2.A00;
            if (i3 == 2 || i3 == 3 || i3 == 4) {
                c54264QzJ2.A08 = null;
                if (obj2 instanceof Exception) {
                    Exception exc = (Exception) obj2;
                    C54262QzG c54262QzG = (C54262QzG) c54264QzJ2.A04;
                    c54262QzG.A00 = null;
                    C4GG c4ggA0a = AbstractC50866Og1.A0a(c54262QzG.A01);
                    while (c4ggA0a.hasNext()) {
                        C54264QzJ.A01((C54264QzJ) c4ggA0a.next(), exc, 3);
                    }
                    return;
                }
                try {
                    c54264QzJ2.A09.Cjh((byte[]) obj2);
                    C54262QzG c54262QzG2 = (C54262QzG) c54264QzJ2.A04;
                    c54262QzG2.A00 = null;
                    C4GG c4ggA0a2 = AbstractC50866Og1.A0a(c54262QzG2.A01);
                    while (c4ggA0a2.hasNext()) {
                        C54264QzJ c54264QzJ3 = (C54264QzJ) c4ggA0a2.next();
                        if (C54264QzJ.A05(c54264QzJ3)) {
                            C54264QzJ.A03(c54264QzJ3, true);
                        }
                    }
                } catch (Exception e2) {
                    C54262QzG c54262QzG3 = (C54262QzG) c54264QzJ2.A04;
                    c54262QzG3.A00 = null;
                    C4GG c4ggA0a3 = AbstractC50866Og1.A0a(c54262QzG3.A01);
                    while (c4ggA0a3.hasNext()) {
                        C54264QzJ.A01((C54264QzJ) c4ggA0a3.next(), e2, 1);
                    }
                }
            }
        }
    }
}
