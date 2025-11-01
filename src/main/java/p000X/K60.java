package p000X;

import android.view.View;

/* loaded from: classes8.dex */
public final class K60 implements InterfaceC44231KtD {
    public float A00;
    public C42396K5y A01;

    @Override // p000X.InterfaceC44231KtD
    public int B6c(View view, int i) {
        C24750yX.A0G(view, 0);
        return AbstractC36435HSq.A08(AbstractC36435HSq.A08(view.getMeasuredHeight(), i), (int) (this.A01.A00 * i));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                K60 k60 = (K60) obj;
                if (!C24750yX.areEqual(this.A01, k60.A01) || this.A00 != k60.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(C18N.A06(this.A01), this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AnonymousClass001.A0X(this));
        sbA0k.append("{ ratio: ");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e(" }", sbA0k);
    }
}
