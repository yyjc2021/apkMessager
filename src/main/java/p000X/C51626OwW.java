package p000X;

import java.util.Vector;

/* renamed from: X.OwW, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51626OwW extends OGP {
    public static final String __redex_internal_original_name = "SynchronizedPool$1";

    @Override // p000X.OGP, java.lang.Runnable
    public void run() {
        Vector vector = C53742Qa8.A02;
        synchronized (vector) {
            int size = vector.size();
            for (int i = 0; i < size; i++) {
                ((C53742Qa8) vector.get(i)).A01();
            }
        }
    }
}
