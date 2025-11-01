package p000X;

import android.graphics.PointF;
import java.util.Arrays;

/* renamed from: X.3sZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C82713sZ extends C2C8 {
    public static final C82713sZ A03 = new C82713sZ(new C112745Qc());
    public final boolean A00;
    public final int A01;
    public final PointF A02;

    public C82713sZ(C112745Qc c112745Qc) {
        super(c112745Qc);
        this.A01 = c112745Qc.A00;
        PointF pointF = c112745Qc.A01;
        C24750yX.A0C(pointF);
        this.A02 = pointF;
        this.A00 = c112745Qc.A02;
    }

    @Override // p000X.C2C8
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj) && super.equals(obj)) {
                C82713sZ c82713sZ = (C82713sZ) obj;
                if (this.A01 != c82713sZ.A01 || this.A02 != c82713sZ.A02 || this.A00 != c82713sZ.A00) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C2C8
    public int hashCode() {
        int iHashCode = (super.hashCode() * 31) + this.A01;
        PointF pointF = this.A02;
        return ((iHashCode + ((int) (191.0f * pointF.x)) + ((int) (137.0f * pointF.y))) * 31) + (this.A00 ? 1 : 0);
    }

    @Override // p000X.C2C8
    public String toString() {
        Integer numValueOf = Integer.valueOf(this.A01);
        PointF pointF = this.A02;
        String str = String.format(null, "%x %f %f %b %s", Arrays.copyOf(new Object[]{numValueOf, Float.valueOf(pointF.x), Float.valueOf(pointF.y), Boolean.valueOf(this.A00), super.toString()}, 5));
        C24750yX.A0C(str);
        return str;
    }
}
