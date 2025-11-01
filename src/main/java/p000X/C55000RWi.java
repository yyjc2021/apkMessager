package p000X;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

/* renamed from: X.RWi, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55000RWi implements WildcardType, Serializable {
    public static final long serialVersionUID = 0;
    public final Type lowerBound;
    public final Type upperBound;

    public C55000RWi(Type[] typeArr, Type[] typeArr2) {
        Type typeA04;
        int length = typeArr2.length;
        if (!AbstractC36437HSs.A1Z(length, 1)) {
            throw AbstractC50863Ofy.A0f();
        }
        if (!AnonymousClass001.A1P(typeArr.length, 1)) {
            throw AbstractC50863Ofy.A0f();
        }
        if (length == 1) {
            typeArr2[0].getClass();
            AbstractC54059QnM.A05(typeArr2[0]);
            typeA04 = Object.class;
            if (typeArr[0] != typeA04) {
                throw AbstractC50863Ofy.A0f();
            }
            this.lowerBound = AbstractC54059QnM.A04(typeArr2[0]);
        } else {
            typeArr[0].getClass();
            AbstractC54059QnM.A05(typeArr[0]);
            this.lowerBound = null;
            typeA04 = AbstractC54059QnM.A04(typeArr[0]);
        }
        this.upperBound = typeA04;
    }

    public boolean equals(Object obj) {
        return (obj instanceof WildcardType) && AbstractC54059QnM.A06(this, (Type) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getLowerBounds() {
        Type type = this.lowerBound;
        return type != null ? new Type[]{type} : AbstractC54059QnM.A00;
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getUpperBounds() {
        return new Type[]{this.upperBound};
    }

    public int hashCode() {
        Type type = this.lowerBound;
        return (type != null ? type.hashCode() + 31 : 1) ^ (this.upperBound.hashCode() + 31);
    }

    public String toString() {
        StringBuilder sbA0k;
        String str;
        Type type = this.lowerBound;
        if (type != null) {
            sbA0k = AnonymousClass001.A0k();
            str = "? super ";
        } else {
            type = this.upperBound;
            if (type == Object.class) {
                return "?";
            }
            sbA0k = AnonymousClass001.A0k();
            str = "? extends ";
        }
        sbA0k.append(str);
        return AnonymousClass001.A0e(AbstractC54059QnM.A01(type), sbA0k);
    }
}
