package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.Map;

/* renamed from: X.J9p, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40320J9p {
    public Integer A00;
    public Map A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40320J9p) {
                C40320J9p c40320J9p = (C40320J9p) obj;
                if (this.A00 != c40320J9p.A00 || this.A02 != c40320J9p.A02 || !C24750yX.areEqual(this.A01, c40320J9p.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AbstractC56782gY.A01((710694501 + this.A00.intValue()) * 31, this.A02));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ServerResponseEventLogData(endpoint=");
        sbA0k.append(this.A00 != null ? "VIDEO_UPLOAD" : StrictModeDI.empty);
        sbA0k.append(", isSuccessResponse=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC93724aA.A00(523));
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
