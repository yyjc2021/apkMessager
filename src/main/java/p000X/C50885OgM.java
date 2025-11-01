package p000X;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;

/* renamed from: X.OgM, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50885OgM implements InterfaceC55756Ro0 {

    /* renamed from: $t */
    public final int f3065$t;
    public final Object A00;
    public final Object A01;

    public C50885OgM(TypeAdapter typeAdapter, Class cls, int i) {
        this.f3065$t = i;
        this.A00 = cls;
        this.A01 = typeAdapter;
    }

    @Override // p000X.InterfaceC55756Ro0
    public TypeAdapter create(Gson gson, TypeToken typeToken) {
        if (this.f3065$t == 0) {
            if (typeToken.rawType == this.A00) {
                return (TypeAdapter) this.A01;
            }
            return null;
        }
        Class<?> cls = typeToken.rawType;
        if (((Class) this.A00).isAssignableFrom(cls)) {
            return new PR1(this, cls);
        }
        return null;
    }

    public String toString() {
        int i = this.f3065$t;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(i != 0 ? "Factory[typeHierarchy=" : AbstractC93724aA.A00(681));
        sbA0k.append(((Class) this.A00).getName());
        sbA0k.append(",adapter=");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0e("]", sbA0k);
    }
}
