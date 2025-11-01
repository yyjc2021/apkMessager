package p000X;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.15k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C265015k {
    public static final String A04 = C265015k.class.toString();
    public static final List A05 = Collections.unmodifiableList(new C16430iG(1));
    public int A00;
    public int A01;
    public final AtomicInteger A03 = new AtomicInteger(AnonymousClass001.A05(A05));
    public C0NB A02 = null;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.15k) */
    public static synchronized boolean A00(C265015k c265015k, int i) {
        synchronized (c265015k) {
            if (i >= 0) {
                if (i < A05.size()) {
                    c265015k.A03.set(i);
                    return true;
                }
            }
            return false;
        }
    }
}
