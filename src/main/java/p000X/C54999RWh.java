package p000X;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;

/* renamed from: X.RWh */
/* loaded from: classes10.dex */
public final class C54999RWh implements ParameterizedType, Serializable {
    public static final long serialVersionUID = 0;
    public final Type ownerType;
    public final Type rawType;
    public final Type[] typeArguments;

    /* JADX WARN: Removed duplicated region for block: B:29:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C54999RWh(Type type, Type type2, Type... typeArr) {
        Type typeA04;
        type2.getClass();
        if (type2 instanceof Class) {
            Class cls = (Class) type2;
            if (!Modifier.isStatic(cls.getModifiers())) {
                boolean z = cls.getEnclosingClass() == null;
                if (type == null) {
                    if (!z) {
                        throw AbstractC50863Ofy.A0f();
                    }
                }
            }
        } else {
            typeA04 = type == null ? null : AbstractC54059QnM.A04(type);
        }
        this.ownerType = typeA04;
        this.rawType = AbstractC54059QnM.A04(type2);
        Type[] typeArr2 = (Type[]) typeArr.clone();
        this.typeArguments = typeArr2;
        int length = typeArr2.length;
        for (int i = 0; i < length; i++) {
            this.typeArguments[i].getClass();
            AbstractC54059QnM.A05(this.typeArguments[i]);
            Type[] typeArr3 = this.typeArguments;
            typeArr3[i] = AbstractC54059QnM.A04(typeArr3[i]);
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && AbstractC54059QnM.A06(this, (Type) obj);
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        return (Type[]) this.typeArguments.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.ownerType;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.rawType;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.typeArguments) ^ this.rawType.hashCode()) ^ AnonymousClass001.A03(this.ownerType);
    }

    public String toString() {
        int length = this.typeArguments.length;
        if (length == 0) {
            return AbstractC54059QnM.A01(this.rawType);
        }
        StringBuilder sbA0l = AnonymousClass001.A0l((length + 1) * 30);
        sbA0l.append(AbstractC54059QnM.A01(this.rawType));
        sbA0l.append("<");
        sbA0l.append(AbstractC54059QnM.A01(this.typeArguments[0]));
        for (int i = 1; i < length; i++) {
            AnonymousClass001.A1G(sbA0l);
            sbA0l.append(AbstractC54059QnM.A01(this.typeArguments[i]));
        }
        return AnonymousClass001.A0e(">", sbA0l);
    }
}
