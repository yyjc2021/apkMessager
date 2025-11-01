package p000X;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/* loaded from: classes10.dex */
public final class PR1 extends TypeAdapter {
    public final /* synthetic */ C50885OgM A00;
    public final /* synthetic */ Class A01;

    public PR1(C50885OgM c50885OgM, Class cls) {
        this.A00 = c50885OgM;
        this.A01 = cls;
    }

    @Override // com.google.gson.TypeAdapter
    public Object read(JsonReader jsonReader) {
        Object obj = ((TypeAdapter) this.A00.A01).read(jsonReader);
        if (obj != null) {
            Class cls = this.A01;
            if (!cls.isInstance(obj)) {
                throw new C79503mi(AbstractC10760Rg.A13("Expected a ", cls.getName(), " but was ", AnonymousClass001.A0Y(obj), "; at path ", jsonReader.A0M()));
            }
        }
        return obj;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Object obj) {
        ((TypeAdapter) this.A00.A01).write(jsonWriter, obj);
    }
}
