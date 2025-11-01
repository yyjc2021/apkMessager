package p000X;

import android.graphics.Matrix;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IFx extends C0JW implements InterfaceC44326Kul {
    public static final IFx A07;
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public List A06;

    static {
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 7);
        IFx iFx = new IFx();
        iFx.A00 = 1.0f;
        iFx.A01 = 0.0f;
        iFx.A02 = 0.0f;
        iFx.A03 = 1.0f;
        iFx.A04 = 0.0f;
        iFx.A05 = 0.0f;
        iFx.A06 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A07 = iFx;
    }

    @Override // p000X.InterfaceC44326Kul
    public void A9G(Matrix matrix) {
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        float[] fArr = {this.A00, this.A02, this.A04, this.A01, this.A03, this.A05, 0.0f, 0.0f, 0.0f};
        matrixA0T.getValues(fArr);
        matrixA0T.setValues(fArr);
        List list = this.A06;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((InterfaceC44326Kul) list.get(i)).A9G(matrixA0T);
        }
        matrix.postConcat(matrixA0T);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IFx) {
                IFx iFx = (IFx) obj;
                if (Float.compare(this.A00, iFx.A00) != 0 || Float.compare(this.A01, iFx.A01) != 0 || Float.compare(this.A02, iFx.A02) != 0 || Float.compare(this.A03, iFx.A03) != 0 || Float.compare(this.A04, iFx.A04) != 0 || Float.compare(this.A05, iFx.A05) != 0 || !C24750yX.areEqual(this.A06, iFx.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A06, C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(AbstractC36435HSq.A09(this.A00), this.A01), this.A02), this.A03), this.A04), this.A05));
    }
}
