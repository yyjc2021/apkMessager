package p000X;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Date;
import redex.C$StoreFenceHelper;

/* renamed from: X.OpD */
/* loaded from: classes10.dex */
public final class C51279OpD implements InterfaceC55756Ro0 {

    /* renamed from: $t */
    public final int f3091$t;

    public C51279OpD(int i) {
        this.f3091$t = i;
    }

    @Override // p000X.InterfaceC55756Ro0
    public TypeAdapter create(Gson gson, TypeToken typeToken) {
        switch (this.f3091$t) {
            case 0:
                Type type = typeToken.type;
                if ((type instanceof GenericArrayType) || ((type instanceof Class) && ((Class) type).isArray())) {
                    Type genericComponentType = type instanceof GenericArrayType ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
                    TypeAdapter typeAdapterA0k = AbstractC50864Ofz.A0k(gson, genericComponentType);
                    Class clsA00 = AbstractC54059QnM.A00(genericComponentType);
                    PR2 pr2 = new PR2();
                    pr2.A00 = new PR4(gson, typeAdapterA0k, clsA00);
                    pr2.A01 = clsA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    break;
                }
                break;
            case 1:
                if (typeToken.rawType == Date.class) {
                    break;
                }
                break;
            case 2:
                if (typeToken.rawType == java.sql.Date.class) {
                    break;
                }
                break;
            case 3:
                if (typeToken.rawType == Time.class) {
                    break;
                }
                break;
            case 4:
                if (typeToken.rawType == Timestamp.class) {
                    TypeAdapter typeAdapterA0k2 = AbstractC50864Ofz.A0k(gson, Date.class);
                    C51990PQz c51990PQz = new C51990PQz();
                    c51990PQz.A00 = typeAdapterA0k2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    break;
                }
                break;
        }
        return null;
    }
}
