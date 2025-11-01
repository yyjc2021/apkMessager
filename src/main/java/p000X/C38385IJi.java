package p000X;

import java.util.BitSet;

/* renamed from: X.IJi */
/* loaded from: classes8.dex */
public final class C38385IJi extends AbstractC88894Cm {
    public C41681s6 A00;
    public IVC A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ void A2L(CharSequence charSequence) {
        super.A2L(charSequence);
        this.A01.A03 = charSequence;
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A04(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public void A2J(boolean z) {
        super.A2J(z);
        this.A01.A05 = z;
        this.A02.set(4);
    }
}
