package p000X;

import android.view.Choreographer;
import com.facebook.fury.context.ReqContext;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.48Z, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C48Z {
    public Choreographer.FrameCallback A00;
    public Runnable A01;
    public final AtomicReference A02 = new AtomicReference();

    public static void A00(C48Z c48z, long j) {
        Object andSet = c48z.A02.getAndSet(null);
        C29651Kg c29651Kg = AbstractC29661Kh.A00;
        ReqContext reqContextA01 = (c29651Kg == null || andSet == null || !(andSet instanceof ReqContext)) ? null : C03H.A01((ReqContext) andSet, "ChoreographerCompat_doFrame", ((C45q) c29651Kg).A00);
        try {
            c48z.A01(j);
        } finally {
        }
    }

    public abstract void A01(long j);
}
