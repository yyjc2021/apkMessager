package p000X;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* loaded from: classes10.dex */
public final class PR4 extends TypeAdapter {
    public final Gson A00;
    public final TypeAdapter A01;
    public final Type A02;

    public PR4(Gson gson, TypeAdapter typeAdapter, Type type) {
        this.A00 = gson;
        this.A01 = typeAdapter;
        this.A02 = type;
    }

    @Override // com.google.gson.TypeAdapter
    public Object read(JsonReader jsonReader) {
        return this.A01.read(jsonReader);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.reflect.Type] */
    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Object obj) {
        TypeAdapter typeAdapter;
        TypeAdapter typeAdapterA0k = this.A01;
        ?? r2 = this.A02;
        Class<?> cls = r2;
        if (obj != null && ((r2 instanceof Class) || (r2 instanceof TypeVariable))) {
            cls = obj.getClass();
        }
        if (cls != r2) {
            typeAdapterA0k = AbstractC50864Ofz.A0k(this.A00, cls);
            if (typeAdapterA0k instanceof AbstractC51987PQw) {
                TypeAdapter typeAdapter2 = typeAdapterA0k;
                while (typeAdapter2 instanceof AbstractC51985PQu) {
                    AbstractC51985PQu abstractC51985PQu = (AbstractC51985PQu) typeAdapter2;
                    if (abstractC51985PQu instanceof PRK) {
                        PRK prk = (PRK) abstractC51985PQu;
                        InterfaceC55754Rny interfaceC55754Rny = prk.A02;
                        typeAdapter = prk;
                        if (interfaceC55754Rny == null) {
                            TypeAdapter typeAdapterA03 = prk.A06;
                            if (typeAdapterA03 == null) {
                                typeAdapterA03 = prk.A00.A03(null, prk.A04);
                                prk.A06 = typeAdapterA03;
                            }
                            typeAdapter = typeAdapterA03;
                        }
                    } else {
                        TypeAdapter typeAdapter3 = ((PRL) abstractC51985PQu).A00;
                        typeAdapter = typeAdapter3;
                        if (typeAdapter3 == null) {
                            throw AnonymousClass001.A0P("Adapter for type with cyclic dependency has been used before dependency has been resolved");
                        }
                    }
                    if (typeAdapter == typeAdapter2) {
                        break;
                    } else {
                        typeAdapter2 = typeAdapter;
                    }
                }
                if (!(typeAdapter2 instanceof AbstractC51987PQw)) {
                    typeAdapterA0k = typeAdapterA0k;
                }
            }
        }
        typeAdapterA0k.write(jsonWriter, obj);
    }
}
