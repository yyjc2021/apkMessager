package p000X;

import java.util.List;

/* renamed from: X.J9i, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40313J9i {
    public JA6 A00;
    public List A01;
    public C03R A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40313J9i) {
                C40313J9i c40313J9i = (C40313J9i) obj;
                if (!C24750yX.areEqual(this.A00, c40313J9i.A00) || !C24750yX.areEqual(this.A02, c40313J9i.A02) || !C24750yX.areEqual(this.A01, c40313J9i.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, ((AnonymousClass001.A00(this.A00) * 31) + AbstractC93734aB.A02(this.A02)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BloksParsedExtension(queryMetadata=");
        sbA0k.append(this.A00);
        sbA0k.append(", components=");
        sbA0k.append(this.A02);
        sbA0k.append(", externalDataManifestEntries=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
