package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GCS {
    public final ImmutableList A00;
    public final ImmutableList A01;
    public final String A02;

    public GCS(ImmutableList immutableList, ImmutableList immutableList2, String str) {
        C2N6.A07(immutableList, AbstractC50862Ofx.A00(205));
        this.A00 = immutableList;
        C2N6.A07(str, C18M.A00(78));
        this.A02 = str;
        C2N6.A07(immutableList2, "styles");
        this.A01 = immutableList2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GCS) {
                GCS gcs = (GCS) obj;
                if (!C24750yX.areEqual(this.A00, gcs.A00) || !C24750yX.areEqual(this.A02, gcs.A02) || !C24750yX.areEqual(this.A01, gcs.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A02, C2N6.A03(this.A00)));
    }
}
