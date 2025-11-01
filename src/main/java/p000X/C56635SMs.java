package p000X;

/* renamed from: X.SMs, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56635SMs extends AbstractC39277Il6 {
    public final String A00;
    public final String A01;
    public final Exception A02;

    public C56635SMs(Exception exc, String str, String str2) {
        C24750yX.A0G(str2, 2);
        this.A00 = str;
        this.A01 = str2;
        this.A02 = exc;
    }

    @Override // p000X.AbstractC39277Il6
    public String A00() {
        return this.A00;
    }

    @Override // p000X.AbstractC39277Il6
    public String A01() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C56635SMs) {
                C56635SMs c56635SMs = (C56635SMs) obj;
                if (!C24750yX.areEqual(this.A00, c56635SMs.A00) || !C24750yX.areEqual(this.A01, c56635SMs.A01) || !C24750yX.areEqual(this.A02, c56635SMs.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A00)));
    }
}
