package p000X;

import android.os.HandlerThread;

/* renamed from: X.HcR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36739HcR {
    public static final HandlerThread A00;

    static {
        HandlerThread handlerThreadA08 = AbstractC93744aC.A08("Bloks_ACQ_ResponseThread", -4);
        handlerThreadA08.start();
        A00 = handlerThreadA08;
    }
}
