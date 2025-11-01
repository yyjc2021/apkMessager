package p000X;

import com.facebook.wearable.airshield.security.PrivateKey;
import com.facebook.wearable.airshield.security.PublicKey;
import java.util.UUID;

/* renamed from: X.Puf */
/* loaded from: classes10.dex */
public final class C52859Puf {
    public PrivateKey A00;
    public PublicKey A01;
    public UUID A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C52859Puf) {
                C52859Puf c52859Puf = (C52859Puf) obj;
                if (!C24750yX.areEqual(this.A00, c52859Puf.A00) || !C24750yX.areEqual(this.A01, c52859Puf.A01) || !C24750yX.areEqual(this.A02, c52859Puf.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, AnonymousClass002.A03(this.A01, C18N.A06(this.A00)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LinkSecurity(appKey=");
        sbA0k.append(AbstractC061004r.A06(new C51134Oki(23), this.A00.serialize()));
        sbA0k.append(", devicePublicKey=");
        sbA0k.append(AbstractC061004r.A06(new C51134Oki(23), this.A01.serialize()));
        sbA0k.append(", serviceUUID=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
