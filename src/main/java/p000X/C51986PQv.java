package p000X;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.PQv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51986PQv extends TypeAdapter {
    public TypeAdapter A00;
    public InterfaceC55757Ro1 A01;

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ Object read(JsonReader jsonReader) {
        if (jsonReader.A0K() == C0RG.A1G) {
            jsonReader.A0U();
            return null;
        }
        Collection collection = (Collection) this.A01.AHq();
        jsonReader.A0Q();
        while (jsonReader.A0W()) {
            collection.add(this.A00.read(jsonReader));
        }
        jsonReader.A0S();
        return collection;
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(JsonWriter jsonWriter, Object obj) throws IOException {
        Collection collection = (Collection) obj;
        if (collection == null) {
            jsonWriter.A09();
            return;
        }
        jsonWriter.A05();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            this.A00.write(jsonWriter, it.next());
        }
        jsonWriter.A07();
    }
}
