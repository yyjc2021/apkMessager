package p000X;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import redex.C$StoreFenceHelper;

/* renamed from: X.REr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54635REr implements InterfaceC55756Ro0 {
    public QPd A00;

    @Override // p000X.InterfaceC55756Ro0
    public TypeAdapter create(Gson gson, TypeToken typeToken) throws NoSuchMethodException, SecurityException {
        Type type = typeToken.type;
        Class cls = typeToken.rawType;
        if (!Collection.class.isAssignableFrom(cls)) {
            return null;
        }
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        if (!Collection.class.isAssignableFrom(cls)) {
            throw AbstractC50863Ofy.A0f();
        }
        Type typeA03 = AbstractC54059QnM.A03(cls, type, AbstractC54059QnM.A02(cls, Collection.class, type), AnonymousClass001.A0w());
        Class cls2 = typeA03 instanceof ParameterizedType ? ((ParameterizedType) typeA03).getActualTypeArguments()[0] : Object.class;
        TypeAdapter typeAdapterA0k = AbstractC50864Ofz.A0k(gson, cls2);
        InterfaceC55757Ro1 interfaceC55757Ro1A01 = this.A00.A01(typeToken);
        C51986PQv c51986PQv = new C51986PQv();
        c51986PQv.A00 = new PR4(gson, typeAdapterA0k, cls2);
        c51986PQv.A01 = interfaceC55757Ro1A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51986PQv;
    }
}
