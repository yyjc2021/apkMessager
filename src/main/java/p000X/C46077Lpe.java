package p000X;

/* renamed from: X.Lpe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46077Lpe extends C0JW {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46077Lpe) {
                C46077Lpe c46077Lpe = (C46077Lpe) obj;
                if (!C24750yX.areEqual(this.A05, c46077Lpe.A05) || !C24750yX.areEqual(this.A00, c46077Lpe.A00) || !C24750yX.areEqual(this.A01, c46077Lpe.A01) || !C24750yX.areEqual(this.A02, c46077Lpe.A02) || !C24750yX.areEqual(this.A03, c46077Lpe.A03) || !C24750yX.areEqual(this.A04, c46077Lpe.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A04, AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A00, AbstractC93734aB.A03(this.A05))))));
    }
}
