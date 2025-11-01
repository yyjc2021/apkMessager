package p000X;

import java.util.concurrent.TimeUnit;

/* renamed from: X.6ES, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C6ES {
    public static final long A00;
    public static final long A01;

    static {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        TimeUnit timeUnit2 = TimeUnit.MINUTES;
        A00 = timeUnit.convert(10L, timeUnit2);
        A01 = timeUnit.convert(1L, timeUnit2);
    }
}
