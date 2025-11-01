package p000X;

import android.view.View;

/* loaded from: classes5.dex */
public final class AEX implements S2B {
    public final /* synthetic */ EA0 A00;
    public final /* synthetic */ String A01;

    public AEX(EA0 ea0, String str) {
        this.A00 = ea0;
        this.A01 = str;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        C24750yX.A0G(view, 0);
        this.A00.BsJ(view, this.A01, 42);
    }
}
