package p000X;

import com.facebook.litho.LithoView;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GoX implements HNN {
    public final /* synthetic */ C30600EVo A00;
    public final /* synthetic */ boolean A01;

    public GoX(C30600EVo c30600EVo, boolean z) {
        this.A00 = c30600EVo;
        this.A01 = z;
    }

    @Override // p000X.HNN
    public void CHS(ImmutableList immutableList, String str, boolean z) {
        C30600EVo c30600EVo = this.A00;
        ImmutableList immutableListA00 = ((G8M) C273418w.A0D(c30600EVo.A06)).A00(immutableList, str, true);
        boolean z2 = this.A01;
        if (c30600EVo.getContext() != null) {
            LithoView lithoView = c30600EVo.A01;
            if (lithoView == null) {
                C24750yX.A0O("contentView");
                throw C0RU.createAndThrow();
            }
            lithoView.A11(C30600EVo.A01(c30600EVo, immutableListA00, z2));
        }
    }
}
