package p000X;

/* renamed from: X.0mX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18610mX {
    public String A00;
    public C066307b A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C18610mX) {
                C18610mX c18610mX = (C18610mX) obj;
                if (!C24750yX.areEqual(this.A00, c18610mX.A00) || !C24750yX.areEqual(this.A01, c18610mX.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00.hashCode() * 31) + this.A01.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MatchGroup(value=");
        sbA0k.append(this.A00);
        sbA0k.append(", range=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
