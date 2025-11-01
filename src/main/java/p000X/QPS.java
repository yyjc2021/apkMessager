package p000X;

/* loaded from: classes10.dex */
public final class QPS {
    public final long A00;
    public final String A01;
    public final String A02;

    public QPS(C53459QIg c53459QIg) {
        String str = c53459QIg.A01;
        C2N6.A07(str, "modelAssetName");
        this.A01 = str;
        String str2 = c53459QIg.A02;
        C2N6.A07(str2, "modelName");
        this.A02 = str2;
        this.A00 = c53459QIg.A00;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof QPS) {
                QPS qps = (QPS) obj;
                if (!C24750yX.areEqual(this.A01, qps.A01) || !C24750yX.areEqual(this.A02, qps.A02) || this.A00 != qps.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((C2N6.A01(C2N6.A04(this.A02, C2N6.A04(this.A01, 1268)), this.A00) * 31) + 1) * 31 * 31) + 3) * 31) + 4) * 31) + 2) * 31 * 31) + 5) * 31;
    }
}
