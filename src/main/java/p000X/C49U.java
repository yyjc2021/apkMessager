package p000X;

import java.util.ArrayList;

/* renamed from: X.49U, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C49U extends AbstractC51872Rq {
    public C51942Rx A00;
    public C51952Ry A01;
    public InterfaceC89614Fy A03;
    public InterfaceC89614Fy A04;
    public C4BK A05;
    public ArrayList A06 = new ArrayList();
    public InterfaceC89594Fw A02 = AbstractC51872Rq.A01;

    public void A00() {
        C51952Ry c51952Ry = this.A01;
        if (c51952Ry != null) {
            this.A06.add(new C2S3(new C2S5(this.A00, c51952Ry), this.A02, this.A03, this.A04, this.A05));
            this.A01 = null;
            this.A02 = AbstractC51872Rq.A01;
            this.A03 = null;
            this.A04 = null;
            this.A05 = null;
        }
    }
}
