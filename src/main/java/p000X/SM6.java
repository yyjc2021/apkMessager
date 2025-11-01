package p000X;

import android.graphics.drawable.StateListDrawable;
import android.view.View;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class SM6 extends SMD {
    public static final InterfaceC50541OXp A01 = new C59241Tkk(6);
    public final StateListDrawable A00;

    public SM6(StateListDrawable stateListDrawable, View view, NMM nmm) {
        super(view, nmm, stateListDrawable);
        this.A00 = stateListDrawable;
        A00();
    }

    private void A00() {
        CallableC59793Txl.A02(this.A04, SX7.A0B, this, 22);
    }

    @Override // p000X.NMM
    public List A0q() {
        return Collections.singletonList(this.A00.getCurrent());
    }

    public /* synthetic */ SM6(StateListDrawable stateListDrawable, View view, C59241Tkk c59241Tkk, NMM nmm) {
        this(stateListDrawable, view, nmm);
    }
}
