package p000X;

import com.facebook.msys.mci.Execution;
import com.facebook.msys.mci.NetworkSession;

/* renamed from: X.NoC, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49435NoC implements InterfaceC93314Yr {
    public long A00 = 0;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C33091bI A03;
    public final /* synthetic */ NetworkSession A04;
    public final /* synthetic */ String A05;

    public C49435NoC(C33091bI c33091bI, NetworkSession networkSession, String str, long j, long j2) {
        this.A03 = c33091bI;
        this.A02 = j;
        this.A01 = j2;
        this.A04 = networkSession;
        this.A05 = str;
    }

    @Override // p000X.InterfaceC93314Yr
    public void CMs(long j) {
        long j2 = j - this.A00;
        if (j2 >= this.A02 || j >= this.A01) {
            this.A00 = j;
            Execution.executeOnNetworkContext(new C46302Lvu(this, j2, j), 0, 0L, false);
        }
    }
}
