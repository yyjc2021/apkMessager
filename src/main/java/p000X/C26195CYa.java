package p000X;

import java.util.Arrays;

/* renamed from: X.CYa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26195CYa {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public C34415GQg A04;
    public String A05;
    public String A06;
    public String A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C26195CYa c26195CYa = (C26195CYa) obj;
                if (this.A03 != c26195CYa.A03 || this.A02 != c26195CYa.A02 || this.A00 != c26195CYa.A00 || this.A01 != c26195CYa.A01 || !AbstractC57752iI.A00(this.A07, c26195CYa.A07) || !AbstractC57752iI.A00(this.A05, c26195CYa.A05) || !AbstractC57752iI.A00(this.A06, c26195CYa.A06) || !AbstractC57752iI.A00(this.A04, c26195CYa.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.A03), Long.valueOf(this.A02), Integer.valueOf(this.A00), this.A07, this.A05, this.A06, this.A04, Long.valueOf(this.A01)});
    }
}
