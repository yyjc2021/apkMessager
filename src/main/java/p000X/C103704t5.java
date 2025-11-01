package p000X;

/* renamed from: X.4t5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C103704t5 {
    public final Long A00;
    public final String A01;

    public C103704t5(String str, Long l) {
        this.A01 = str;
        this.A00 = l;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C103704t5) {
                C103704t5 c103704t5 = (C103704t5) obj;
                if (!C24750yX.areEqual(this.A01, c103704t5.A01) || !C24750yX.areEqual(this.A00, c103704t5.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A01) + AnonymousClass001.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Preference(key=");
        sbA0k.append(this.A01);
        sbA0k.append(", value=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
