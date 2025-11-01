package p000X;

/* renamed from: X.TsU, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59565TsU implements Comparable {
    public float A00;

    public static String A00(float f) {
        if (Float.isNaN(f)) {
            return "Dp.Unspecified";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(f);
        return AnonymousClass001.A0e(".dp", sbA0k);
    }

    public static final boolean A01(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Float.compare(this.A00, ((C59565TsU) obj).A00);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C59565TsU) && Float.compare(this.A00, ((C59565TsU) obj).A00) == 0;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.A00);
    }

    public String toString() {
        return A00(this.A00);
    }
}
