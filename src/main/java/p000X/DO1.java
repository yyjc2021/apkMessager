package p000X;

import android.view.View;

/* loaded from: classes6.dex */
public final class DO1 implements InterfaceC44521Ky3 {
    public final /* synthetic */ View A00;
    public final /* synthetic */ BtV A01;

    public DO1(View view, BtV btV) {
        this.A00 = view;
        this.A01 = btV;
    }

    @Override // p000X.InterfaceC44521Ky3
    public C0X0 Apn() {
        return AbstractC22355AkG.A0C(this.A01.A01);
    }

    @Override // p000X.InterfaceC44521Ky3
    public boolean BW4() {
        return true;
    }

    @Override // p000X.InterfaceC44521Ky3
    public boolean BW5() {
        return this.A00.getVisibility() == 0;
    }
}
