package p000X;

/* renamed from: X.CHj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25863CHj extends CQA {
    public Object A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C25863CHj) && C24750yX.areEqual(this.A00, ((C25863CHj) obj).A00));
    }

    public int hashCode() {
        Object obj = this.A00;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Result(value=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
