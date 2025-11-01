package p000X;

import java.util.BitSet;

/* renamed from: X.IJb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38378IJb extends AbstractC88894Cm {
    public ISX A00;
    public C41681s6 A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ void A2L(CharSequence charSequence) {
        this.A00.A04 = charSequence;
        this.A02.set(1);
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ void A2M(boolean z) {
        this.A00.A06 = z;
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A04(this.A02, this.A03);
        A0D();
        return this.A00;
    }
}
