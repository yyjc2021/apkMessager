package p000X;

import android.view.View;

/* renamed from: X.7ct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158987ct implements S2B {
    public long A00;
    public long A01;
    public C273418w A02;
    public S2B A03;

    @Override // p000X.S2B
    public void onClick(View view) {
        C24750yX.A0G(view, 0);
        long jA01 = C273418w.A01(this.A02);
        long j = this.A00;
        if (j == -1 || jA01 - j >= this.A01) {
            this.A00 = jA01;
            this.A03.onClick(view);
        }
    }
}
