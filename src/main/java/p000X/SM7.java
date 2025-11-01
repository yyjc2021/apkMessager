package p000X;

import android.view.View;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class SM7 extends SMD {
    public static final InterfaceC50541OXp A01 = new C59241Tkk(12);
    public final C2K6 A00;

    public SM7(View view, C2K6 c2k6, NMM nmm) {
        super(view, nmm, c2k6);
        this.A00 = c2k6;
        A01();
    }

    private void A01() {
        CallableC59793Txl.A02(this.A04, SX7.A0B, this, 74);
    }

    @Override // p000X.NMM
    public List A0q() {
        return Collections.singletonList(this.A00.A00);
    }
}
