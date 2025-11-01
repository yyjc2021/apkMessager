package p000X;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* renamed from: X.QCa, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53319QCa {
    public static final ExecutorService A00;
    public static final ThreadFactory A01;

    static {
        RYN ryn = RYN.A00;
        A01 = ryn;
        A00 = Executors.newCachedThreadPool(ryn);
    }
}
