package p000X;

import android.util.Pair;
import java.util.List;

/* renamed from: X.J9h, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40312J9h {
    public Pair A00;
    public JA6 A01;
    public List A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40312J9h) {
                C40312J9h c40312J9h = (C40312J9h) obj;
                if (!C24750yX.areEqual(this.A01, c40312J9h.A01) || !C24750yX.areEqual(this.A00, c40312J9h.A00) || !C24750yX.areEqual(this.A02, c40312J9h.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, (C18N.A06(this.A01) + AnonymousClass001.A00(this.A00)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BloksParsedComponentQueryInitialResponse(metadata=");
        sbA0k.append(this.A01);
        sbA0k.append(", parsedPayload=");
        sbA0k.append(this.A00);
        sbA0k.append(", externalDataManifestEntries=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
