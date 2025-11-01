package p000X;

import android.content.res.Resources;

/* renamed from: X.2ZJ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2ZJ implements InterfaceC22037AeZ {
    public final int A00;

    @Override // p000X.InterfaceC22037AeZ
    public int Cs9(Resources resources) {
        return C27L.A00(this.A00 * resources.getDisplayMetrics().density);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2ZJ) && this.A00 == ((C2ZJ) obj).A00;
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        return AbstractC10760Rg.A0R("DipResource(dp=", ')', this.A00);
    }
}
