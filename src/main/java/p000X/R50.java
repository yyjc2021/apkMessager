package p000X;

import com.facebook.android.maps.model.LatLng;

/* loaded from: classes10.dex */
public final class R50 implements L0G {
    public C51616OwM A00;

    @Override // p000X.L0G
    public LatLng B6e() {
        return this.A00.A0J;
    }

    @Override // p000X.L0G
    public String BEa() {
        return this.A00.A0M;
    }

    @Override // p000X.L0G
    public Object BHm() {
        return this.A00.A0L;
    }

    @Override // p000X.L0G
    public void Czs(JKG jkg) {
        C51616OwM c51616OwM = this.A00;
        c51616OwM.A0K = jkg;
        C51616OwM.A00(c51616OwM);
        c51616OwM.A03();
    }

    @Override // p000X.InterfaceC44208Ksq
    public void D3B(LatLng latLng) {
        this.A00.D3B(latLng);
    }

    @Override // p000X.L0G
    public void D5A(Object obj) {
        this.A00.A0L = obj;
    }

    @Override // p000X.L0G
    public void DAB() {
        this.A00.A0A();
    }

    @Override // p000X.L0G
    public void remove() {
        C51616OwM c51616OwM = this.A00;
        if (c51616OwM.A0Q) {
            if (((AbstractC53782Qb4) c51616OwM).A03 != 1) {
                ((AbstractC53782Qb4) c51616OwM).A03 = 1;
                c51616OwM.A09();
            }
            c51616OwM.A0Q = false;
        }
        R1V r1v = ((AbstractC53782Qb4) c51616OwM).A08;
        r1v.A0V.remove(c51616OwM);
        r1v.A0E.invalidate();
    }
}
