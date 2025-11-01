package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.56n, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C56n {
    public final String A00;
    public final String[] A01;
    public final String A02;

    public C56n(String str, String str2, String[] strArr) {
        this.A02 = str;
        this.A01 = strArr;
        this.A00 = str2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C56n)) {
            return false;
        }
        C56n c56n = (C56n) obj;
        return C24750yX.areEqual(this.A02, c56n.A02) && Arrays.deepEquals(this.A01, c56n.A01) && C24750yX.areEqual(this.A00, c56n.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        return Arrays.deepHashCode(new Serializable[]{(Serializable) this.A01, this.A02, this.A00});
    }

    public String toString() {
        return AbstractC10760Rg.A14("QueryArguments(providerPath=", this.A02, ", projection=", Arrays.toString(this.A01), ", selection=", this.A00, ')');
    }
}
