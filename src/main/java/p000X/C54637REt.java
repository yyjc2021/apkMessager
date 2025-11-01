package p000X;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.reflect.TypeToken;
import redex.C$StoreFenceHelper;

/* renamed from: X.REt */
/* loaded from: classes10.dex */
public final class C54637REt implements InterfaceC55756Ro0 {
    public QPd A00;

    public static TypeAdapter A00(Gson gson, JsonAdapter jsonAdapter, QPd qPd, TypeToken typeToken) {
        TypeAdapter typeAdapterCreate;
        Object objAHq = qPd.A01(new TypeToken(jsonAdapter.value())).AHq();
        boolean zNullSafe = jsonAdapter.nullSafe();
        if (objAHq instanceof TypeAdapter) {
            typeAdapterCreate = (TypeAdapter) objAHq;
        } else {
            if (!(objAHq instanceof InterfaceC55756Ro0)) {
                boolean z = objAHq instanceof InterfaceC55754Rny;
                if (!z && !(objAHq instanceof InterfaceC55753Rnx)) {
                    throw AnonymousClass001.A0L(AbstractC10760Rg.A12("Invalid attempt to bind an instance of ", AnonymousClass001.A0Y(objAHq), " as a @JsonAdapter for ", typeToken.toString(), ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer."));
                }
                InterfaceC55754Rny interfaceC55754Rny = z ? (InterfaceC55754Rny) objAHq : null;
                InterfaceC55753Rnx interfaceC55753Rnx = objAHq instanceof InterfaceC55753Rnx ? (InterfaceC55753Rnx) objAHq : null;
                PRK prk = new PRK();
                prk.A03 = new C54634REq(prk);
                prk.A02 = interfaceC55754Rny;
                prk.A01 = interfaceC55753Rnx;
                prk.A00 = gson;
                prk.A04 = typeToken;
                prk.A05 = zNullSafe;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return prk;
            }
            typeAdapterCreate = ((InterfaceC55756Ro0) objAHq).create(gson, typeToken);
        }
        return (typeAdapterCreate == null || !zNullSafe) ? typeAdapterCreate : new C1286464j(typeAdapterCreate);
    }

    @Override // p000X.InterfaceC55756Ro0
    public TypeAdapter create(Gson gson, TypeToken typeToken) {
        JsonAdapter jsonAdapter = (JsonAdapter) typeToken.rawType.getAnnotation(JsonAdapter.class);
        if (jsonAdapter == null) {
            return null;
        }
        return A00(gson, jsonAdapter, this.A00, typeToken);
    }
}
