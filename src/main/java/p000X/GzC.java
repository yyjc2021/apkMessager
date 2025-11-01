package p000X;

import android.view.View;

/* loaded from: classes7.dex */
public final class GzC implements InterfaceC22019AeH {
    public final /* synthetic */ View A00;
    public final /* synthetic */ GL0 A01;
    public final /* synthetic */ Integer A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public GzC(View view, GL0 gl0, Integer num, String str, String str2) {
        this.A01 = gl0;
        this.A00 = view;
        this.A04 = str;
        this.A02 = num;
        this.A03 = str2;
    }

    @Override // p000X.InterfaceC22019AeH
    public final void CB9() {
        GL0 gl0 = this.A01;
        GL0.A00(this.A00, gl0, this.A02, this.A04, this.A03);
    }
}
