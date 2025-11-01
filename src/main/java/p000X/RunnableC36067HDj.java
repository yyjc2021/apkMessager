package p000X;

import java.util.Iterator;

/* renamed from: X.HDj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36067HDj implements Runnable {
    public static final String __redex_internal_original_name = "MediaOperationManager$1";
    public final /* synthetic */ C47g A00;
    public final /* synthetic */ C117415fW A01;
    public final /* synthetic */ GLD A02;

    public RunnableC36067HDj(C47g c47g, C117415fW c117415fW, GLD gld) {
        this.A01 = c117415fW;
        this.A02 = gld;
        this.A00 = c47g;
    }

    @Override // java.lang.Runnable
    public void run() {
        C117415fW c117415fW = this.A01;
        GLD gld = this.A02;
        C47g c47g = this.A00;
        synchronized (c117415fW) {
            c117415fW.A02.remove(gld, c47g);
            if (C117415fW.A00(c117415fW, gld).isEmpty()) {
                Iterator it = c117415fW.A01.CoB(gld).iterator();
                while (it.hasNext()) {
                    c117415fW.A00.remove(AnonymousClass001.A0h(it), gld);
                }
            }
        }
    }
}
