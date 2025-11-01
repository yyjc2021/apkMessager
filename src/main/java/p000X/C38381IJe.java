package p000X;

import java.util.BitSet;

/* renamed from: X.IJe */
/* loaded from: classes8.dex */
public final class C38381IJe extends AbstractC88894Cm {
    public C38654ITv A00;
    public C41681s6 A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C38654ITv A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        A0D();
        return this.A00;
    }

    public void A2P(C36798HdS c36798HdS) {
        this.A00.A00 = c36798HdS;
        this.A02.set(0);
    }

    public void A2Q(String str) {
        this.A00.A02 = str;
        this.A02.set(1);
    }
}
