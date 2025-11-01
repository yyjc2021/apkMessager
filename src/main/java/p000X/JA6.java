package p000X;

import com.instagram.common.bloks.payload.BloksComponentQueryResources;
import java.util.Map;

/* loaded from: classes8.dex */
public final class JA6 {
    public BloksComponentQueryResources A00;
    public String A01;
    public Map A02;
    public Map A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JA6) {
                JA6 ja6 = (JA6) obj;
                if (!C24750yX.areEqual(this.A01, ja6.A01) || !C24750yX.areEqual(this.A02, ja6.A02) || !C24750yX.areEqual(this.A00, ja6.A00) || !C24750yX.areEqual(this.A03, ja6.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.A02, AbstractC93734aB.A03(this.A01)) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A02(this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BloksComponentQueryMetadata(appId=");
        sbA0k.append(this.A01);
        sbA0k.append(", consumedParams=");
        sbA0k.append(this.A02);
        sbA0k.append(", componentQueryResources=");
        sbA0k.append(this.A00);
        sbA0k.append(", serverParams=");
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }
}
