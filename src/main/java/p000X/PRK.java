package p000X;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/* loaded from: classes10.dex */
public final class PRK extends AbstractC51985PQu {
    public Gson A00;
    public InterfaceC55753Rnx A01;
    public InterfaceC55754Rny A02;
    public C54634REq A03;
    public TypeToken A04;
    public boolean A05;
    public volatile TypeAdapter A06;

    @Override // com.google.gson.TypeAdapter
    public Object read(JsonReader jsonReader) {
        InterfaceC55753Rnx interfaceC55753Rnx = this.A01;
        if (interfaceC55753Rnx == null) {
            TypeAdapter typeAdapterA03 = this.A06;
            if (typeAdapterA03 == null) {
                typeAdapterA03 = this.A00.A03(null, this.A04);
                this.A06 = typeAdapterA03;
            }
            return typeAdapterA03.read(jsonReader);
        }
        JsonElement jsonElementA00 = QAJ.A00(jsonReader);
        if (this.A05 && (jsonElementA00 instanceof C179858ct)) {
            return null;
        }
        return interfaceC55753Rnx.deserialize(jsonElementA00, this.A04.type, this.A03);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Object obj) {
        InterfaceC55754Rny interfaceC55754Rny = this.A02;
        if (interfaceC55754Rny == null) {
            TypeAdapter typeAdapterA03 = this.A06;
            if (typeAdapterA03 == null) {
                typeAdapterA03 = this.A00.A03(null, this.A04);
                this.A06 = typeAdapterA03;
            }
            typeAdapterA03.write(jsonWriter, obj);
            return;
        }
        if (this.A05 && obj == null) {
            jsonWriter.A09();
        } else {
            AbstractC1286364i.A0F.write(jsonWriter, interfaceC55754Rny.serialize(obj, this.A04.type, this.A03));
        }
    }
}
