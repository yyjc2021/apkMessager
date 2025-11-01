package p000X;

import androidx.compose.runtime.MutableState;

/* renamed from: X.TZr, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58618TZr implements U7V {
    public int A00;
    public int A01;
    public int A02;
    public MutableState A03;

    public final void A00(int i) {
        if (i != this.A01) {
            this.A01 = i;
            int i2 = this.A02;
            int i3 = this.A00;
            int i4 = (i / i2) * i2;
            this.A03.D60(AbstractC066207a.A09(Math.max(i4 - i3, 0), i4 + i2 + i3));
        }
    }

    @Override // p000X.U7V
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.A03.getValue();
    }
}
