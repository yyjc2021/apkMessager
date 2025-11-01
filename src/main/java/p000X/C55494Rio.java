package p000X;

import java.net.SocketTimeoutException;

/* renamed from: X.Rio */
/* loaded from: classes10.dex */
public final class C55494Rio extends C55496Riq {
    public final /* synthetic */ C53781Qb3 A00;

    public C55494Rio(C53781Qb3 c53781Qb3) {
        this.A00 = c53781Qb3;
    }

    public void A0A() {
        if (A09()) {
            throw new SocketTimeoutException("timeout");
        }
    }
}
