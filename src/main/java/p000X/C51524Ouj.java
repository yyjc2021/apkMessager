package p000X;

import java.io.Serializable;

/* renamed from: X.Ouj */
/* loaded from: classes10.dex */
public final class C51524Ouj extends AbstractC53932QjC {
    public final Class A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C51524Ouj(Class cls) throws ClassNotFoundException {
        super(true);
        C24750yX.A0G(cls, 1);
        if (!Serializable.class.isAssignableFrom(cls)) {
            throw AnonymousClass001.A0M(" does not implement Serializable.", AbstractC44811L6q.A0o(cls));
        }
        try {
            Class<?> cls2 = Class.forName(AbstractC10760Rg.A0a("[L", cls.getName(), ';'));
            C24750yX.A0K(cls2, "null cannot be cast to non-null type java.lang.Class<kotlin.Array<D of androidx.navigation.NavType.SerializableArrayType>>");
            this.A00 = cls2;
        } catch (ClassNotFoundException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C24750yX.A0T(this, obj)) {
            return false;
        }
        return C24750yX.areEqual(this.A00, ((C51524Ouj) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
