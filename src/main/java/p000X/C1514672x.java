package p000X;

import android.content.res.Resources;

/* renamed from: X.72x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1514672x implements InterfaceC22037AeZ {
    public final int A00;

    public /* synthetic */ C1514672x(int i) {
        this.A00 = i;
    }

    @Override // p000X.InterfaceC22037AeZ
    public int Cs9(Resources resources) {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C1514672x) && this.A00 == ((C1514672x) obj).A00;
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        return AbstractC10760Rg.A0R("PixelResource(px=", ')', this.A00);
    }
}
