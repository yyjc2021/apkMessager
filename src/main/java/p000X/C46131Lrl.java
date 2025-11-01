package p000X;

import java.util.BitSet;

/* renamed from: X.Lrl */
/* loaded from: classes9.dex */
public final class C46131Lrl extends AbstractC88894Cm {
    public C41681s6 A00;
    public C46154LsP A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2O(float f) {
        this.A01.A00 = f;
        this.A02.set(0);
    }

    public void A2P(OYF oyf) {
        this.A01.A02 = oyf;
        this.A02.set(1);
    }

    public void A2Q(String str) {
        this.A01.A03 = str;
        this.A02.set(2);
    }
}
