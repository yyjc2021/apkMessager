package p000X;

/* renamed from: X.6Cg */
/* loaded from: classes4.dex */
public final class C130526Cg extends C0JW {
    public static final C130526Cg A01 = new C130526Cg(null);
    public final String A00;

    public C130526Cg(String str) {
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C130526Cg) && C24750yX.areEqual(this.A00, ((C130526Cg) obj).A00));
    }

    public int hashCode() {
        String str = this.A00;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("IntentDetectionPredictionStatus(messageId=", this.A00);
    }

    public C130526Cg() {
        this(null);
    }
}
