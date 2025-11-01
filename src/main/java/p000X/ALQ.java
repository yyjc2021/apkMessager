package p000X;

import java.util.List;

/* loaded from: classes5.dex */
public final class ALQ implements InterfaceC22142AgS {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C196499Ns A01;
    public final /* synthetic */ List A02;

    public ALQ(C196499Ns c196499Ns, List list, long j) {
        this.A01 = c196499Ns;
        this.A02 = list;
        this.A00 = j;
    }

    @Override // p000X.InterfaceC22142AgS
    public void CNv(C41681s6 c41681s6, String str, String str2, int i, boolean z) {
        C24750yX.A0G(str, 1);
        C196499Ns c196499Ns = this.A01;
        c196499Ns.A03.CNy(c41681s6, c196499Ns.A04, str, z);
    }

    @Override // p000X.InterfaceC22142AgS
    public boolean CNx(String str) {
        C24750yX.A0G(str, 1);
        C196499Ns c196499Ns = this.A01;
        c196499Ns.A03.CNz(c196499Ns.A04, str, this.A02, (int) this.A00);
        return true;
    }
}
