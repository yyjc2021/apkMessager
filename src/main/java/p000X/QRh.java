package p000X;

import com.google.common.base.Objects;
import java.util.Collection;

/* loaded from: classes10.dex */
public abstract class QRh {
    public int A00() {
        if (!(this instanceof POV)) {
            return ((Collection) ((POU) this).A01.getValue()).size();
        }
        POV pov = (POV) this;
        C54077Qnw c54077Qnw = pov.A00;
        int i = c54077Qnw.A01;
        return i == 0 ? pov.A01.AIk(c54077Qnw.A08) : i;
    }

    public Object A01() {
        return this instanceof POV ? ((POV) this).A00.A08 : ((POU) this).A01.getKey();
    }

    public boolean equals(Object object) {
        if (!(object instanceof QRh)) {
            return false;
        }
        QRh qRh = (QRh) object;
        return A00() == qRh.A00() && Objects.equal(A01(), qRh.A01());
    }

    public int hashCode() {
        return AnonymousClass001.A00(A01()) ^ A00();
    }

    public String toString() {
        String strValueOf = String.valueOf(A01());
        int iA00 = A00();
        return iA00 == 1 ? strValueOf : AbstractC10760Rg.A0h(strValueOf, " x ", iA00);
    }
}
