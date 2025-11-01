package p000X;

/* renamed from: X.TfF */
/* loaded from: classes11.dex */
public final class C58931TfF implements UAp {
    public final /* synthetic */ SI0 A00;

    public C58931TfF(SI0 si0) {
        this.A00 = si0;
    }

    @Override // p000X.UAp
    public void BtG(AbstractC56261RzD abstractC56261RzD) {
        C5k(abstractC56261RzD);
    }

    @Override // p000X.UAp
    public void C5k(AbstractC56261RzD abstractC56261RzD) {
        abstractC56261RzD.A01.remove(this);
        SI0 si0 = this.A00;
        si0.A04 = false;
        si0.A03();
    }

    @Override // p000X.UAp
    public void CRa(AbstractC56261RzD abstractC56261RzD) {
    }

    @Override // p000X.UAp
    public void Cet(AbstractC56261RzD abstractC56261RzD) {
    }

    @Override // p000X.UAp
    public boolean D8t(AbstractC56261RzD abstractC56261RzD) {
        return true;
    }
}
