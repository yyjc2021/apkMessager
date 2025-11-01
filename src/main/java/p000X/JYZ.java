package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JYZ {
    public List A00;

    public JYZ(List list) {
        this.A00 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof JYZ) && C24750yX.areEqual(this.A00, ((JYZ) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineCreateResponse(images=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
