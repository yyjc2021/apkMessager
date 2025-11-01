package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Objects;
import com.google.common.collect.ArrayTable;
import com.google.common.collect.Tables$ImmutableCell;

/* renamed from: X.JaK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40990JaK {
    public Object A00() {
        if (this instanceof Tables$ImmutableCell) {
            return ((Tables$ImmutableCell) this).columnKey;
        }
        C39336InI c39336InI = (C39336InI) this;
        return c39336InI.A02.columnList.get(c39336InI.A00);
    }

    public Object A01() {
        if (this instanceof Tables$ImmutableCell) {
            return ((Tables$ImmutableCell) this).rowKey;
        }
        C39336InI c39336InI = (C39336InI) this;
        return c39336InI.A02.rowList.get(c39336InI.A01);
    }

    public Object A02() {
        if (this instanceof Tables$ImmutableCell) {
            return ((Tables$ImmutableCell) this).value;
        }
        C39336InI c39336InI = (C39336InI) this;
        ArrayTable arrayTable = c39336InI.A02;
        int i = c39336InI.A01;
        int i2 = c39336InI.A00;
        return AbstractC41802Jnr.A00(arrayTable, i, i2)[i2];
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof AbstractC40990JaK) {
                AbstractC40990JaK abstractC40990JaK = (AbstractC40990JaK) obj;
                if (!Objects.equal(A01(), abstractC40990JaK.A01()) || !Objects.equal(A00(), abstractC40990JaK.A00()) || !Objects.equal(A02(), abstractC40990JaK.A02())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(A01(), A00(), A02());
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("(");
        sbA0k.append(A01());
        sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        sbA0k.append(A00());
        sbA0k.append(")=");
        return AnonymousClass001.A0b(A02(), sbA0k);
    }
}
