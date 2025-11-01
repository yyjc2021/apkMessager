package p000X;

import android.content.res.Resources;

/* renamed from: X.70m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1509370m implements InterfaceC22037AeZ {
    public final int A00;

    @Override // p000X.InterfaceC22037AeZ
    public int Cs9(Resources resources) {
        return resources.getDimensionPixelSize(this.A00);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C1509370m) && this.A00 == ((C1509370m) obj).A00;
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        return AbstractC10760Rg.A0R("ResIdResource(resId=", ')', this.A00);
    }
}
