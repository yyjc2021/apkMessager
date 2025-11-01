package p000X;

/* renamed from: X.35p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C677635p extends C3A1 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public long A06;
    public Long A07;
    public String A08;
    public String A09;
    public String A0A;
    public C06E A0B;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C677635p) {
                C677635p c677635p = (C677635p) obj;
                if (this.A06 != c677635p.A06 || !C24750yX.areEqual(this.A0A, c677635p.A0A) || !C24750yX.areEqual(this.A08, c677635p.A08) || !C24750yX.areEqual(this.A0B, c677635p.A0B) || !C24750yX.areEqual(this.A07, c677635p.A07) || this.A00 != c677635p.A00 || this.A01 != c677635p.A01 || this.A03 != c677635p.A03 || this.A04 != c677635p.A04 || this.A02 != c677635p.A02 || !C24750yX.areEqual(this.A09, c677635p.A09) || this.A05 != c677635p.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A09, (((((((((((((AnonymousClass002.A03(this.A0B, AnonymousClass001.A04(this.A08, AnonymousClass001.A04(this.A0A, C18O.A00(this.A06) * 31))) + AnonymousClass001.A00(this.A07)) * 31) + this.A00) * 31) + this.A01) * 31) + this.A03) * 31) + this.A04) * 31) + AbstractC56782gY.A00()) * 31) + this.A02) * 31) + this.A05;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SLNavigationData(timeStamp=");
        sbA0k.append(this.A06);
        sbA0k.append(", sourceModule=");
        sbA0k.append(this.A0A);
        sbA0k.append(", destModule=");
        sbA0k.append(this.A08);
        sbA0k.append(", history=");
        sbA0k.append(this.A0B);
        sbA0k.append(", fromSurfaceDuration=");
        sbA0k.append(this.A07);
        sbA0k.append(", appSessionAdCount=");
        sbA0k.append(this.A00);
        sbA0k.append(", appSessionUnitCount=");
        sbA0k.append(this.A01);
        sbA0k.append(", fromSurfaceSessionAdCount=");
        sbA0k.append(this.A03);
        sbA0k.append(", fromSurfaceSessionUnitCount=");
        sbA0k.append(this.A04);
        sbA0k.append(", fromSurfaceLastUnitWasAd=");
        sbA0k.append(false);
        sbA0k.append(", fromSurfaceLastUnitPosition=");
        sbA0k.append(this.A02);
        sbA0k.append(", fromSurfaceSessionId=");
        sbA0k.append(this.A09);
        sbA0k.append(", toSurfaceEntryPosition=");
        sbA0k.append(this.A05);
        return C18P.A0o(sbA0k);
    }
}
