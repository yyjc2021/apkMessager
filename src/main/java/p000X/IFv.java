package p000X;

import android.graphics.Matrix;

/* loaded from: classes8.dex */
public final class IFv extends C0JW implements InterfaceC44326Kul {
    public float A00;
    public float A01;

    @Override // p000X.InterfaceC44326Kul
    public void A9G(Matrix matrix) {
        matrix.postTranslate(this.A00, this.A01);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IFv) {
                IFv iFv = (IFv) obj;
                if (Float.compare(this.A00, iFv.A00) != 0 || Float.compare(this.A01, iFv.A01) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(AbstractC36435HSq.A09(this.A00), this.A01);
    }
}
