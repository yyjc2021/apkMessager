package p000X;

/* loaded from: classes6.dex */
public final class CZB {
    public InterfaceC30169EBd A00;
    public InterfaceC30171EBf A01;
    public InterfaceC30172EBg A02;
    public Integer A03;
    public Integer A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CZB) {
                CZB czb = (CZB) obj;
                if (!C24750yX.areEqual(this.A00, czb.A00) || !C24750yX.areEqual(this.A02, czb.A02) || !C24750yX.areEqual(this.A01, czb.A01) || !C24750yX.areEqual(this.A04, czb.A04) || !C24750yX.areEqual(this.A03, czb.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((AnonymousClass001.A00(this.A00) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AbstractC93734aB.A02(this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FetchBackupGraphQLResponse(backup=");
        sbA0k.append(this.A00);
        sbA0k.append(", userPreferences=");
        sbA0k.append(this.A02);
        sbA0k.append(", user=");
        sbA0k.append(this.A01);
        sbA0k.append(", onboardingSoftNuxTimestamp=");
        sbA0k.append(this.A04);
        sbA0k.append(", onboardingHardNuxTimestamp=");
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }
}
