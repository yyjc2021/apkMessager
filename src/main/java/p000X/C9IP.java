package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9IP, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9IP extends C0JW implements InterfaceC118405he {
    public final String A00;
    public final String A01 = "";

    @NeverInline
    public C9IP(String str) {
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9IP) {
                C9IP c9ip = (C9IP) obj;
                if (!C24750yX.areEqual(this.A00, c9ip.A00) || !C24750yX.areEqual(this.A01, c9ip.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((C18P.A05(this.A00) * 31) + C18P.A05(this.A01)) * 31 * 31;
    }

    public String toString() {
        return AbstractC10760Rg.A17("MustacheMetadata(text=", this.A00, ", uri=", this.A01, ", actionType=", StrictModeDI.empty, AnonymousClass000.A00(88), null);
    }
}
