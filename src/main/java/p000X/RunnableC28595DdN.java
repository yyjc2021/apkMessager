package p000X;

import java.util.List;

/* renamed from: X.DdN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28595DdN implements Runnable {
    public static final String __redex_internal_original_name = "DirectShareChooserTargetServiceDelegate$1";
    public final /* synthetic */ C3L6 A00;

    public RunnableC28595DdN(C3L6 c3l6) {
        this.A00 = c3l6;
    }

    @Override // java.lang.Runnable
    public void run() {
        C3L6 c3l6 = this.A00;
        D3C d3c = c3l6.A03;
        List listA01 = C3L6.A01(c3l6);
        synchronized (d3c) {
            d3c.A01 = listA01;
            d3c.A00 = C18P.A0D(d3c.A02);
        }
    }
}
