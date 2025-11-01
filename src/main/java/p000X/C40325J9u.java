package p000X;

/* renamed from: X.J9u, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40325J9u {
    public EnumC39812IvJ A00;
    public JAM A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40325J9u) {
                C40325J9u c40325J9u = (C40325J9u) obj;
                if (!C24750yX.areEqual(this.A02, c40325J9u.A02) || this.A00 != c40325J9u.A00 || !C24750yX.areEqual(this.A01, c40325J9u.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC93734aB.A03(this.A02) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("NuxVideoData(videoUrl=");
        sbA0k.append(this.A02);
        sbA0k.append(", artwork=");
        sbA0k.append(this.A00);
        sbA0k.append(", corners=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
