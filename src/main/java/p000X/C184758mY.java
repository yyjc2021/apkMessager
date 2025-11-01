package p000X;

import java.util.concurrent.CountDownLatch;

/* renamed from: X.8mY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C184758mY {
    public final C80113nm A00;
    public final C80113nm A01;
    public final CountDownLatch A02 = new CountDownLatch(1);
    public final C80003nb A03;

    public C184758mY(C80113nm c80113nm, C80113nm c80113nm2, C80003nb c80003nb, int i) {
        this.A03 = c80003nb;
        this.A01 = c80113nm;
        this.A00 = c80113nm2;
        if (c80003nb != null) {
            c80003nb.A00.markerAnnotate(16267571, i, "is_dispatch_sync", true);
        }
    }
}
