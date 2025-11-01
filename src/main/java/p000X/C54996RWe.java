package p000X;

import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* renamed from: X.RWe */
/* loaded from: classes10.dex */
public final class C54996RWe implements GenericArrayType, Serializable {
    public static final long serialVersionUID = 0;
    public final Type componentType;

    public C54996RWe(Type type) {
        type.getClass();
        this.componentType = AbstractC54059QnM.A04(type);
    }

    public boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && AbstractC54059QnM.A06(this, (Type) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public Type getGenericComponentType() {
        return this.componentType;
    }

    public int hashCode() {
        return this.componentType.hashCode();
    }

    public String toString() {
        return AbstractC10760Rg.A0Z(AbstractC54059QnM.A01(this.componentType), "[]");
    }
}
