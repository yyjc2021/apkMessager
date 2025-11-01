package p000X;

import java.util.BitSet;

/* renamed from: X.9Jb */
/* loaded from: classes5.dex */
public final class C195289Jb extends AbstractC88894Cm {
    public C197049Px A00;
    public C41681s6 A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C197049Px A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        A0D();
        return this.A00;
    }

    public void A2P(float f) {
        this.A00.A03 = super.A02.A01(f);
        this.A02.set(1);
    }

    public void A2Q(C1GB c1gb) {
        this.A00.A05 = AbstractC165627oS.A0U(c1gb);
        this.A02.set(0);
    }
}
