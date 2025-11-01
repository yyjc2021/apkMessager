package p000X;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;

/* renamed from: X.Mn8, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47723Mn8 {
    public final ConcurrentLinkedQueue A00 = new ConcurrentLinkedQueue();

    public C47723Mn8() {
        int i = 0;
        do {
            this.A00.add(Executors.newSingleThreadExecutor());
            i++;
        } while (i < 4);
    }
}
