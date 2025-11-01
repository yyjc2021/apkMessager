package p000X;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* renamed from: X.PQx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51988PQx extends TypeAdapter {
    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ Object read(JsonReader jsonReader) {
        if (jsonReader.A0K() != C0RG.A1G) {
            return Long.valueOf(jsonReader.A0J());
        }
        jsonReader.A0U();
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(JsonWriter jsonWriter, Object obj) throws IOException {
        if (obj == null) {
            jsonWriter.A09();
        } else {
            jsonWriter.A0G(obj.toString());
        }
    }
}
