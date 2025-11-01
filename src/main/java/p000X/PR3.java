package p000X;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/* loaded from: classes10.dex */
public final class PR3 extends TypeAdapter {
    public final /* synthetic */ Gson A00;
    public final /* synthetic */ C54640REy A01;
    public final /* synthetic */ TypeToken A02;

    public PR3(Gson gson, C54640REy c54640REy, TypeToken typeToken) {
        this.A01 = c54640REy;
        this.A00 = gson;
        this.A02 = typeToken;
    }

    @Override // com.google.gson.TypeAdapter
    public Object read(JsonReader jsonReader) throws C52131Pcf {
        jsonReader.A0V();
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Object obj) {
        jsonWriter.A09();
    }
}
