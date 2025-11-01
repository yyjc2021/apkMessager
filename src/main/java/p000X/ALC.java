package p000X;

import com.facebook.litho.LithoView;
import com.google.common.collect.ImmutableList;

/* loaded from: classes5.dex */
public final class ALC implements InterfaceC22055Aer {
    public final /* synthetic */ LithoView A00;
    public final /* synthetic */ A2C A01;
    public final /* synthetic */ ImmutableList A02;

    public ALC(LithoView lithoView, A2C a2c, ImmutableList immutableList) {
        this.A01 = a2c;
        this.A00 = lithoView;
        this.A02 = immutableList;
    }

    @Override // p000X.InterfaceC22055Aer
    public final void C5J(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        A2C a2c = this.A01;
        LithoView lithoView = this.A00;
        C23132Axj c23132Axj = a2c.A0A;
        a2c.A03(lithoView, null, c23132Axj.A00.A04(this.A02, immutableList, a2c.A0U));
    }
}
