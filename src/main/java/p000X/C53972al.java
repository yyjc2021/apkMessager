package p000X;

import java.util.concurrent.Future;

/* renamed from: X.2al, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C53972al extends AbstractC29761Kr {
    public C4AG A00;
    public Future A01;

    @Override // p000X.AbstractC29761Kr, p000X.C4AG
    public boolean AGF() {
        Future future;
        C4AG c4ag;
        synchronized (this) {
            future = this.A01;
            this.A01 = null;
            c4ag = this.A00;
            this.A00 = null;
        }
        if (future != null) {
            future.cancel(true);
        }
        if (c4ag != null) {
            c4ag.AGF();
        }
        return super.AGF();
    }

    @Override // p000X.AbstractC29761Kr, p000X.C4AG
    public /* bridge */ /* synthetic */ Object BAr() {
        return C2D2.A02((C2D2) super.BAr());
    }
}
