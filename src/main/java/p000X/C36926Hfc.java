package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.List;

/* renamed from: X.Hfc */
/* loaded from: classes8.dex */
public final class C36926Hfc implements Serializable {
    public static final long serialVersionUID = 1;
    public final List extensions;
    public final String initialResponse;

    @NeverInline
    public C36926Hfc(String str, List list) {
        C18P.A1I(str, list);
        this.initialResponse = str;
        this.extensions = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C36926Hfc) {
                C36926Hfc c36926Hfc = (C36926Hfc) obj;
                if (!C24750yX.areEqual(this.initialResponse, c36926Hfc.initialResponse) || !C24750yX.areEqual(this.extensions, c36926Hfc.extensions)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.extensions, AbstractC93734aB.A03(this.initialResponse));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DiskCacheData(initialResponse=");
        sbA0k.append(this.initialResponse);
        sbA0k.append(", extensions=");
        return AnonymousClass001.A0a(this.extensions, sbA0k);
    }
}
