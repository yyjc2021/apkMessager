package p000X;

import android.view.View;

/* loaded from: classes6.dex */
public final class DRC implements UBW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C24576Bi1 A01;
    public final /* synthetic */ String A02;

    public DRC(C24576Bi1 c24576Bi1, String str, int i) {
        this.A01 = c24576Bi1;
        this.A00 = i;
        this.A02 = str;
    }

    @Override // p000X.UBW
    public final void onClick(View view) {
        C24576Bi1 c24576Bi1 = this.A01;
        c24576Bi1.A01.A0D(this.A00, this.A02, c24576Bi1.A05);
    }
}
