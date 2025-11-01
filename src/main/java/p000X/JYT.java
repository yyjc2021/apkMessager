package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JYT {
    public int A00;

    @NeverInline
    public /* synthetic */ JYT(int i) {
        this.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return (obj instanceof JYT) && this.A00 == ((JYT) obj).A00;
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        return AbstractC36439HSu.A0r("PermissionStatus(value=", this.A00);
    }
}
