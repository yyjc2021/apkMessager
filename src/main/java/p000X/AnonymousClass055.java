package p000X;

import java.util.Arrays;

/* renamed from: X.055, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass055 {
    public static final AnonymousClass055 A01 = new AnonymousClass055(-1);
    public static final AnonymousClass055 A02 = new AnonymousClass055(-2);
    public static final AnonymousClass055 A03 = new AnonymousClass055(new int[0]);
    public final int[] A00;

    public boolean equals(Object obj) {
        return this == obj || (obj != null && getClass() == obj.getClass() && Arrays.equals(this.A00, ((AnonymousClass055) obj).A00) && Arrays.equals((int[]) null, (int[]) null));
    }

    public int hashCode() {
        return (Arrays.hashCode(this.A00) * 31) + Arrays.hashCode((int[]) null);
    }

    public String toString() {
        return AbstractC10760Rg.A12("{normalMarkers: ", Arrays.toString(this.A00), ", metadataMarkers: ", Arrays.toString((int[]) null), "}");
    }

    public AnonymousClass055(int[] iArr, int[] iArr2) {
        this.A00 = iArr;
    }

    public AnonymousClass055(int... iArr) {
        this.A00 = iArr;
    }
}
