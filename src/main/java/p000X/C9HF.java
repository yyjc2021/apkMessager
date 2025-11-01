package p000X;

/* renamed from: X.9HF, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9HF extends C0JW {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9HF) {
                C9HF c9hf = (C9HF) obj;
                if (!C24750yX.areEqual(this.A00, c9hf.A00) || !C24750yX.areEqual(this.A06, c9hf.A06) || !C24750yX.areEqual(this.A01, c9hf.A01) || !C24750yX.areEqual(this.A03, c9hf.A03) || !C24750yX.areEqual(this.A02, c9hf.A02) || !C24750yX.areEqual(this.A05, c9hf.A05) || !C24750yX.areEqual(this.A04, c9hf.A04) || this.A07 != c9hf.A07) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A05, AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A06, AbstractC93734aB.A03(this.A00))))))), this.A07);
    }
}
