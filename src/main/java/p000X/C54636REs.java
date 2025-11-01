package p000X;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Map;
import java.util.Properties;

/* renamed from: X.REs */
/* loaded from: classes10.dex */
public final class C54636REs implements InterfaceC55756Ro0 {
    public QPd A00;

    /* JADX WARN: Removed duplicated region for block: B:46:0x0043  */
    @Override // p000X.InterfaceC55756Ro0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TypeAdapter create(Gson gson, TypeToken typeToken) {
        Type[] actualTypeArguments;
        Type type;
        Type type2 = typeToken.type;
        Class cls = typeToken.rawType;
        if (!Map.class.isAssignableFrom(cls)) {
            return null;
        }
        if (type2 == Properties.class) {
            actualTypeArguments = new Type[2];
            type = String.class;
        } else {
            if (type2 instanceof WildcardType) {
                type2 = ((WildcardType) type2).getUpperBounds()[0];
            }
            if (!Map.class.isAssignableFrom(cls)) {
                throw AbstractC50863Ofy.A0f();
            }
            Type typeA03 = AbstractC54059QnM.A03(cls, type2, AbstractC54059QnM.A02(cls, Map.class, type2), AnonymousClass001.A0w());
            if (typeA03 instanceof ParameterizedType) {
                actualTypeArguments = ((ParameterizedType) typeA03).getActualTypeArguments();
                Type type3 = actualTypeArguments[0];
                return new PR5(gson, (type3 != Boolean.TYPE || type3 == Boolean.class) ? AbstractC1286364i.A07 : AbstractC50864Ofz.A0k(gson, type3), AbstractC50864Ofz.A0k(gson, actualTypeArguments[1]), this.A00.A01(typeToken), this, actualTypeArguments[0], actualTypeArguments[1]);
            }
            actualTypeArguments = new Type[2];
            type = Object.class;
        }
        actualTypeArguments[0] = type;
        actualTypeArguments[1] = type;
        Type type32 = actualTypeArguments[0];
        return new PR5(gson, (type32 != Boolean.TYPE || type32 == Boolean.class) ? AbstractC1286364i.A07 : AbstractC50864Ofz.A0k(gson, type32), AbstractC50864Ofz.A0k(gson, actualTypeArguments[1]), this.A00.A01(typeToken), this, actualTypeArguments[0], actualTypeArguments[1]);
    }
}
