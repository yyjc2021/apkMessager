package p000X;

import android.location.Location;

/* renamed from: X.NqO */
/* loaded from: classes9.dex */
public final class C49547NqO implements OWR {
    public final /* synthetic */ C49948O5i A00;
    public final /* synthetic */ OXI A01;

    public C49547NqO(C49948O5i c49948O5i, OXI oxi) {
        this.A00 = c49948O5i;
        this.A01 = oxi;
    }

    @Override // p000X.OWR
    public void C3G(MM9 mm9) {
        this.A01.onFailure(mm9);
    }

    @Override // p000X.OWR
    public void CDB(C48673NGf c48673NGf) {
        this.A01.onSuccess(C47869Mpe.A00(new Location(c48673NGf.A00)));
    }
}
