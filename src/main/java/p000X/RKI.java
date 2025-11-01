package p000X;

import android.os.SystemClock;

/* loaded from: classes10.dex */
public final class RKI implements Comparable {
    public long A00 = SystemClock.elapsedRealtime();
    public EnumC132056Jj A01;
    public Long A02;

    public RKI(EnumC132056Jj enumC132056Jj, Long l) {
        this.A02 = l;
        this.A01 = enumC132056Jj;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        RKI rki = (RKI) obj;
        EnumC132056Jj enumC132056Jj = this.A01;
        EnumC132056Jj enumC132056Jj2 = rki.A01;
        return enumC132056Jj != enumC132056Jj2 ? enumC132056Jj.compareTo(enumC132056Jj2) : (this.A00 > rki.A00 ? 1 : (this.A00 == rki.A00 ? 0 : -1));
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof RKI)) {
            return false;
        }
        RKI rki = (RKI) obj;
        return this.A02.equals(rki.A02) && this.A01 == rki.A01 && this.A00 == rki.A00;
    }

    public int hashCode() {
        return C18N.A06(this.A02) + C18N.A06(this.A01) + (C18O.A00(this.A00) * 31);
    }
}
