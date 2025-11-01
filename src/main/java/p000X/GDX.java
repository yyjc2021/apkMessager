package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GDX {
    public static volatile FLV A05;
    public final String A00;
    public final FLV A01;
    public final ImmutableList A02;
    public final ImmutableList A03;
    public final Set A04;

    public GDX(FLV flv, ImmutableList immutableList, ImmutableList immutableList2, String str, Set set) {
        C2N6.A07(str, "evidencePayload");
        this.A00 = str;
        this.A01 = flv;
        this.A02 = immutableList;
        this.A03 = immutableList2;
        this.A04 = Collections.unmodifiableSet(set);
    }

    public FLV A00() {
        if (this.A04.contains("evidenceType")) {
            return this.A01;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = FLV.A05;
                }
            }
        }
        return A05;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GDX) {
                GDX gdx = (GDX) obj;
                if (!C24750yX.areEqual(this.A00, gdx.A00) || A00() != gdx.A00() || !C24750yX.areEqual(this.A02, gdx.A02) || !C24750yX.areEqual(this.A03, gdx.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, (C2N6.A03(this.A00) * 31) + AbstractC165647oU.A08(A00())));
    }
}
