package p000X;

import android.net.Uri;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class QZS {
    public static final C4AP A02 = C54393R3t.A00;
    public Uri A00;
    public float[] A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                QZS qzs = (QZS) obj;
                float[] fArr = this.A01;
                if (fArr == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                float[] fArr2 = qzs.A01;
                if (fArr2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                int length = fArr2.length;
                int length2 = fArr.length;
                if (length == length2) {
                    Iterable c066307b = new C066307b(0, length2 - 1);
                    if (!(c066307b instanceof Collection) || !((Collection) c066307b).isEmpty()) {
                        Iterator it = c066307b.iterator();
                        while (it.hasNext()) {
                            int iA00 = ((AbstractC09700Me) it).A00();
                            if (Float.compare(fArr2[iA00], fArr[iA00]) != 0) {
                                return false;
                            }
                        }
                    }
                    if (C24750yX.areEqual(this.A00, qzs.A00)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        float[] fArr = this.A01;
        if (fArr == null) {
            throw AnonymousClass001.A0O();
        }
        int iA03 = AnonymousClass001.A03(this.A00);
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = iA03 * 31;
            float f = fArr[i];
            iA03 = i2 + (f == 0.0f ? 0 : Float.floatToIntBits(f));
        }
        return iA03;
    }
}
