package p000X;

import android.view.View;

/* renamed from: X.K5y, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42396K5y implements InterfaceC44231KtD {
    public float A00;

    @Override // p000X.InterfaceC44231KtD
    public int B6c(View view, int i) {
        return (int) (this.A00 * i);
    }

    public boolean equals(Object obj) {
        return this == obj || (obj != null && C24750yX.A0T(this, obj) && Float.compare(((C42396K5y) obj).A00, this.A00) == 0);
    }

    public int hashCode() {
        return Float.floatToIntBits(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AnonymousClass001.A0X(this));
        sbA0k.append("{ ratio: ");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e(" }", sbA0k);
    }
}
