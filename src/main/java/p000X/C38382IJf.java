package p000X;

import java.util.BitSet;

/* renamed from: X.IJf */
/* loaded from: classes8.dex */
public final class C38382IJf extends AbstractC88894Cm {
    public C38612ISe A00;
    public C41681s6 A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ void A1a(C89744Gn c89744Gn) {
        this.A00.A09 = c89744Gn;
        this.A02.set(1);
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ void A2L(CharSequence charSequence) {
        this.A00.A0A = charSequence;
        this.A02.set(2);
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ void A2M(boolean z) {
        this.A00.A0C = z;
        this.A02.set(4);
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 14);
        A0D();
        return this.A00;
    }
}
