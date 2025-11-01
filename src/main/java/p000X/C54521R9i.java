package p000X;

import android.net.Uri;

/* renamed from: X.R9i, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54521R9i implements InterfaceC55711RnC {
    public final /* synthetic */ J5N A00;

    public C54521R9i(J5N j5n) {
        this.A00 = j5n;
    }

    @Override // p000X.InterfaceC55711RnC
    public final C52599Pq6 ASx(Uri uri) {
        EFY efyAT6 = ((InterfaceC55713RnE) C273418w.A0D(this.A00.A02)).AT6(uri);
        int i = efyAT6.A0C;
        int i2 = efyAT6.A0A;
        int i3 = efyAT6.A0B;
        long j = efyAT6.A0D;
        C52599Pq6 c52599Pq6 = new C52599Pq6();
        c52599Pq6.A02 = i;
        c52599Pq6.A00 = i2;
        c52599Pq6.A01 = i3;
        c52599Pq6.A03 = j;
        return c52599Pq6;
    }
}
