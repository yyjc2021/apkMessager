package p000X;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Map;

/* renamed from: X.7MV, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7MV extends TypeAdapter {
    public Map A00;
    public Map A01;
    public Map A02;

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ Object read(JsonReader jsonReader) throws C52131Pcf {
        if (jsonReader.A0K() == C0RG.A1G) {
            jsonReader.A0U();
            return null;
        }
        String strA0P = jsonReader.A0P();
        Object obj = this.A01.get(strA0P);
        return obj == null ? this.A02.get(strA0P) : obj;
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(JsonWriter jsonWriter, Object obj) throws IOException {
        jsonWriter.A0G(obj == null ? null : AnonymousClass001.A0c(obj, this.A00));
    }
}
