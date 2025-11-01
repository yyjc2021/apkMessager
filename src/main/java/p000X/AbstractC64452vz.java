package p000X;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* renamed from: X.2vz */
/* loaded from: classes2.dex */
public abstract class AbstractC64452vz<T> implements Comparable<AbstractC64452vz<T>> {
    public final Type _type;

    public AbstractC64452vz() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            throw AnonymousClass001.A0L("Internal error: TypeReference constructed without actual type information");
        }
        this._type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
    }

    public int compareTo(AbstractC64452vz abstractC64452vz) {
        return 0;
    }

    public Type getType() {
        return this._type;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return 0;
    }
}
