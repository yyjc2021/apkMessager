package p000X;

import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import java.util.Iterator;

/* renamed from: X.OrZ */
/* loaded from: classes10.dex */
public final class HandlerC51355OrZ extends Handler {
    public final /* synthetic */ RHD A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC51355OrZ(Looper looper, RHD rhd) {
        super(looper);
        this.A00 = rhd;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Throwable e;
        int i;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i2 = message.what;
        if (i2 == 1) {
            RHD rhd = this.A00;
            if (obj == rhd.A0A) {
                int i3 = rhd.A00;
                if (i3 == 2 || i3 == 3 || i3 == 4) {
                    rhd.A0A = null;
                    if (obj2 instanceof Exception) {
                        C53544QNj c53544QNj = rhd.A06;
                        Throwable th = (Throwable) obj2;
                        c53544QNj.A00 = null;
                        C4GG c4ggA0a = AbstractC50866Og1.A0a(c53544QNj.A01);
                        while (c4ggA0a.hasNext()) {
                            RHD.A01((RHD) c4ggA0a.next(), th, 3);
                        }
                        return;
                    }
                    try {
                        rhd.A0B.Cjh((byte[]) obj2);
                        C53544QNj c53544QNj2 = rhd.A06;
                        c53544QNj2.A00 = null;
                        C4GG c4ggA0a2 = AbstractC50866Og1.A0a(c53544QNj2.A01);
                        while (c4ggA0a2.hasNext()) {
                            RHD rhd2 = (RHD) c4ggA0a2.next();
                            if (RHD.A04(rhd2)) {
                                RHD.A02(rhd2, true);
                            }
                        }
                        return;
                    } catch (Exception e2) {
                        C53544QNj c53544QNj3 = rhd.A06;
                        c53544QNj3.A00 = null;
                        C4GG c4ggA0a3 = AbstractC50866Og1.A0a(c53544QNj3.A01);
                        while (c4ggA0a3.hasNext()) {
                            RHD.A01((RHD) c4ggA0a3.next(), e2, 1);
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 != 2) {
            return;
        }
        RHD rhd3 = this.A00;
        if (obj != rhd3.A09) {
            return;
        }
        int i4 = rhd3.A00;
        if (i4 != 3 && i4 != 4) {
            return;
        }
        rhd3.A09 = null;
        if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
            e = (Throwable) obj2;
            if (!(e instanceof NotProvisionedException) && !QTj.A00(e)) {
                RHD.A01(rhd3, e, i);
                return;
            }
            rhd3.A06.A00(rhd3);
            return;
        }
        try {
            byte[] bArrCjf = rhd3.A0B.Cjf(rhd3.A0K, (byte[]) obj2);
            if (rhd3.A0J != null && bArrCjf != null && bArrCjf.length != 0) {
                rhd3.A0J = bArrCjf;
            }
            rhd3.A00 = 4;
            Iterator it = rhd3.A02.A01().iterator();
            while (it.hasNext()) {
                ((QRm) it.next()).A00();
            }
        } catch (Exception | NoSuchMethodError e3) {
            e = e3;
            i = ((e instanceof NotProvisionedException) || QTj.A00(e)) ? 2 : 1;
        }
    }
}
