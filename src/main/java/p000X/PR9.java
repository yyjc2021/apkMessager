package p000X;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class PR9 extends TypeAdapter {
    public static final InterfaceC55756Ro0 A02 = new C54638REu(PjM.A00, 1);
    public Gson A00;
    public InterfaceC55755Rnz A01;

    private Object A00(JsonReader jsonReader, Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == 5) {
            return jsonReader.A0P();
        }
        if (iIntValue == 6) {
            return this.A01.Cl0(jsonReader);
        }
        if (iIntValue == 7) {
            return Boolean.valueOf(jsonReader.A0X());
        }
        if (iIntValue != 8) {
            throw C18O.A0W("Unexpected token: ", AbstractC53806Qbd.A02(num));
        }
        jsonReader.A0U();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0027 A[SYNTHETIC] */
    @Override // com.google.gson.TypeAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object read(JsonReader jsonReader) throws C52131Pcf {
        Object objA0t;
        Object objA0t2;
        boolean z;
        Integer numA0K = jsonReader.A0K();
        int iIntValue = numA0K.intValue();
        if (iIntValue == 0) {
            jsonReader.A0Q();
            objA0t = AnonymousClass001.A0t();
        } else {
            if (iIntValue != 2) {
                return A00(jsonReader, numA0K);
            }
            jsonReader.A0R();
            objA0t = new C179838cq();
        }
        ArrayDeque arrayDequeA11 = AbstractC50863Ofy.A11();
        while (true) {
            if (jsonReader.A0W()) {
                String strA0O = objA0t instanceof Map ? jsonReader.A0O() : null;
                Integer numA0K2 = jsonReader.A0K();
                int iIntValue2 = numA0K2.intValue();
                if (iIntValue2 == 0) {
                    jsonReader.A0Q();
                    objA0t2 = AnonymousClass001.A0t();
                } else if (iIntValue2 != 2) {
                    z = false;
                    objA0t2 = A00(jsonReader, numA0K2);
                    if (objA0t instanceof List) {
                        ((Map) objA0t).put(strA0O, objA0t2);
                    } else {
                        ((List) objA0t).add(objA0t2);
                    }
                    if (!z) {
                        arrayDequeA11.addLast(objA0t);
                        objA0t = objA0t2;
                    }
                } else {
                    jsonReader.A0R();
                    objA0t2 = new C179838cq();
                }
                z = true;
                if (objA0t instanceof List) {
                }
                if (!z) {
                }
            } else {
                if (objA0t instanceof List) {
                    jsonReader.A0S();
                } else {
                    jsonReader.A0T();
                }
                if (arrayDequeA11.isEmpty()) {
                    return objA0t;
                }
                objA0t = arrayDequeA11.removeLast();
            }
        }
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Object obj) throws IOException {
        if (obj == null) {
            jsonWriter.A09();
            return;
        }
        TypeAdapter typeAdapterA0k = AbstractC50864Ofz.A0k(this.A00, obj.getClass());
        if (!(typeAdapterA0k instanceof PR9)) {
            typeAdapterA0k.write(jsonWriter, obj);
        } else {
            jsonWriter.A06();
            jsonWriter.A08();
        }
    }
}
