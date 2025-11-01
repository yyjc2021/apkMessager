package p000X;

/* renamed from: X.6Le, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132516Le {
    public final float A00;
    public final float A01;
    public final long A02;
    public final long A03;
    public final long A04;

    public C132516Le(float f, float f2, long j, long j2, long j3) {
        this.A04 = j3;
        this.A03 = j2;
        this.A02 = j;
        this.A01 = f2;
        this.A00 = f;
    }

    public C132516Le(C132476La c132476La) {
        long j = c132476La.A04;
        long j2 = c132476La.A03;
        long j3 = c132476La.A02;
        float f = c132476La.A01;
        float f2 = c132476La.A00;
        this.A04 = j;
        this.A03 = j2;
        this.A02 = j3;
        this.A01 = f;
        this.A00 = f2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C132516Le) {
                C132516Le c132516Le = (C132516Le) obj;
                if (this.A04 != c132516Le.A04 || this.A03 != c132516Le.A03 || this.A02 != c132516Le.A02 || this.A01 != c132516Le.A01 || this.A00 != c132516Le.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = AnonymousClass002.A01(this.A02, AnonymousClass002.A01(this.A03, AnonymousClass002.A00(this.A04)));
        float f = this.A01;
        int iFloatToIntBits = (iA01 + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
        float f2 = this.A00;
        return iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0);
    }
}
