package p000X;

import com.google.gson.Gson;
import com.google.gson.JsonPrimitive;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public final class PR5 extends TypeAdapter {
    public final TypeAdapter A00;
    public final TypeAdapter A01;
    public final InterfaceC55757Ro1 A02;
    public final /* synthetic */ C54636REs A03;

    public PR5(Gson gson, TypeAdapter typeAdapter, TypeAdapter typeAdapter2, InterfaceC55757Ro1 interfaceC55757Ro1, C54636REs c54636REs, Type type, Type type2) {
        this.A03 = c54636REs;
        this.A00 = new PR4(gson, typeAdapter, type);
        this.A01 = new PR4(gson, typeAdapter2, type2);
        this.A02 = interfaceC55757Ro1;
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ Object read(JsonReader jsonReader) throws C52131Pcf {
        int i;
        Integer numA0K = jsonReader.A0K();
        if (numA0K == C0RG.A1G) {
            jsonReader.A0U();
            return null;
        }
        Map map = (Map) this.A02.AHq();
        Integer num = C0RG.A00;
        String strA00 = AbstractC93724aA.A00(1117);
        if (numA0K == num) {
            jsonReader.A0Q();
            while (jsonReader.A0W()) {
                jsonReader.A0Q();
                Object obj = this.A00.read(jsonReader);
                if (map.put(obj, this.A01.read(jsonReader)) != null) {
                    throw new C79503mi(AbstractC36438HSt.A0y(obj, strA00).toString());
                }
                jsonReader.A0S();
            }
            jsonReader.A0S();
            return map;
        }
        jsonReader.A0R();
        while (jsonReader.A0W()) {
            if (jsonReader instanceof C51991PRg) {
                C51991PRg c51991PRg = (C51991PRg) jsonReader;
                C51991PRg.A02(c51991PRg, C0RG.A0Y);
                Map.Entry entryA13 = AnonymousClass001.A13((Iterator) AbstractC50863Ofy.A0m(c51991PRg));
                C51991PRg.A03(c51991PRg, entryA13.getValue());
                C51991PRg.A03(c51991PRg, new JsonPrimitive(AnonymousClass001.A0j(entryA13)));
            } else {
                int iA0A = AbstractC50864Ofz.A0A(jsonReader);
                if (iA0A == 13) {
                    i = 9;
                } else if (iA0A == 12) {
                    i = 8;
                } else {
                    if (iA0A != 14) {
                        throw AbstractC53806Qbd.A01(jsonReader, AbstractC93724aA.A00(246));
                    }
                    i = 10;
                }
                jsonReader.A03 = i;
            }
            Object obj2 = this.A00.read(jsonReader);
            if (map.put(obj2, this.A01.read(jsonReader)) != null) {
                throw new C79503mi(AbstractC36438HSt.A0y(obj2, strA00).toString());
            }
        }
        jsonReader.A0T();
        return map;
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(JsonWriter jsonWriter, Object obj) throws IOException {
        Map map = (Map) obj;
        if (map == null) {
            jsonWriter.A09();
            return;
        }
        jsonWriter.A06();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            jsonWriter.A0F(String.valueOf(entryA13.getKey()));
            this.A01.write(jsonWriter, entryA13.getValue());
        }
        jsonWriter.A08();
    }
}
