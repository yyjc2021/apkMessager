package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.6F6 */
/* loaded from: classes4.dex */
public final class C6F6 implements InterfaceC90384Js {
    public final List A00;
    public final boolean A01;

    @NeverInline
    public C6F6(List list, boolean z) {
        boolean z2 = !list.isEmpty();
        if (!z2) {
            C0CO.A05(z2, "List of suppliers is empty!");
            throw C0RU.createAndThrow();
        }
        this.A00 = list;
        this.A01 = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C6F6) {
            return AbstractC54002ao.A01(this.A00, ((C6F6) obj).A00);
        }
        return false;
    }

    @Override // p000X.InterfaceC90384Js
    public /* bridge */ /* synthetic */ Object get() {
        return new C6F7(this);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        C82733sb c82733sbA00 = AbstractC54002ao.A00(this);
        C82733sb.A00(c82733sbA00, this.A00, "list");
        return c82733sbA00.toString();
    }
}
