package p000X;

/* renamed from: X.PuS, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52848PuS {
    public Class A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C52848PuS) {
                C52848PuS c52848PuS = (C52848PuS) obj;
                if (!C24750yX.areEqual(this.A01, c52848PuS.A01) || !C24750yX.areEqual(this.A00, c52848PuS.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC93734aB.A03(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FieldCacheKey(fieldName=");
        sbA0k.append(this.A01);
        sbA0k.append(", clazz=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
