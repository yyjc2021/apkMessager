package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.6Ey */
/* loaded from: classes4.dex */
public final class C131136Ey implements InterfaceC90384Js {
    public final List A00;

    @NeverInline
    public C131136Ey(List list) {
        boolean z = !list.isEmpty();
        if (z) {
            this.A00 = list;
        } else {
            C0CO.A05(z, "List of suppliers is empty!");
            throw C0RU.createAndThrow();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C131136Ey) {
            return AbstractC54002ao.A01(this.A00, ((C131136Ey) obj).A00);
        }
        return false;
    }

    @Override // p000X.InterfaceC90384Js
    public /* bridge */ /* synthetic */ Object get() {
        return new C131146Ez(this);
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
