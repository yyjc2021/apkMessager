package p000X;

import androidx.compose.runtime.MutableState;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S8L extends AbstractC52803Pte {
    public final /* synthetic */ MutableState A00;
    public final /* synthetic */ C58752Tc4 A01;

    public S8L(MutableState mutableState, C58752Tc4 c58752Tc4) {
        this.A00 = mutableState;
        this.A01 = c58752Tc4;
    }

    @Override // p000X.AbstractC52803Pte
    public void A00() {
        this.A01.A00 = AbstractC57777Suz.A00;
    }

    @Override // p000X.AbstractC52803Pte
    public void A01() {
        MutableState.A01(this.A00, true);
        C58752Tc4 c58752Tc4 = this.A01;
        C58617TZq c58617TZq = new C58617TZq();
        c58617TZq.A00 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c58752Tc4.A00 = c58617TZq;
    }
}
