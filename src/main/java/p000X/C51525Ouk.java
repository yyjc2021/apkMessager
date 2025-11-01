package p000X;

import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ouk */
/* loaded from: classes10.dex */
public class C51525Ouk extends AbstractC53932QjC {
    public Class A00;

    public C51525Ouk(Class cls) {
        super(true);
        if (!Serializable.class.isAssignableFrom(cls)) {
            throw AnonymousClass001.A0M(" does not implement Serializable.", AbstractC44811L6q.A0o(cls));
        }
        if (cls.isEnum()) {
            throw AnonymousClass001.A0M(" is an Enum. You should use EnumType instead.", AbstractC44811L6q.A0o(cls));
        }
        this.A00 = cls;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C51525Ouk) {
            return C24750yX.areEqual(this.A00, ((C51525Ouk) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
