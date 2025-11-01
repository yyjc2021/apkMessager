package p000X;

import android.graphics.PathEffect;
import java.util.Arrays;

/* renamed from: X.6kv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C142166kv {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public PathEffect A08;
    public float[] A09;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), obj != null ? obj.getClass() : null)) {
                if (obj == null) {
                    C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.litho.drawable.BorderColorDrawable.State");
                    throw C0RU.createAndThrow();
                }
                C142166kv c142166kv = (C142166kv) obj;
                if (this.A01 != c142166kv.A01 || this.A03 != c142166kv.A03 || this.A02 != c142166kv.A02 || this.A00 != c142166kv.A00 || this.A05 != c142166kv.A05 || this.A07 != c142166kv.A07 || this.A06 != c142166kv.A06 || this.A04 != c142166kv.A04 || !C24750yX.areEqual(this.A08, c142166kv.A08) || Arrays.equals(this.A09, c142166kv.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = ((((((((((((((((((int) this.A01) * 31) + ((int) this.A03)) * 31) + ((int) this.A02)) * 31) + ((int) this.A00)) * 31) + this.A05) * 31) + this.A07) * 31) + this.A06) * 31) + this.A04) * 31) + AnonymousClass001.A03(this.A08)) * 31;
        float[] fArr = this.A09;
        return iA03 + (fArr != null ? Arrays.hashCode(fArr) : 0);
    }
}
