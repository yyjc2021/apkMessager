package p000X;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class PR2 extends TypeAdapter {
    public static final InterfaceC55756Ro0 A02 = new C51279OpD(0);
    public TypeAdapter A00;
    public Class A01;

    @Override // com.google.gson.TypeAdapter
    public Object read(JsonReader jsonReader) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        if (jsonReader.A0K() == C0RG.A1G) {
            jsonReader.A0U();
            return null;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        jsonReader.A0Q();
        while (jsonReader.A0W()) {
            arrayListA0t.add(this.A00.read(jsonReader));
        }
        jsonReader.A0S();
        int size = arrayListA0t.size();
        Class cls = this.A01;
        if (!cls.isPrimitive()) {
            return arrayListA0t.toArray((Object[]) Array.newInstance((Class<?>) cls, size));
        }
        Object objNewInstance = Array.newInstance((Class<?>) cls, size);
        for (int i = 0; i < size; i++) {
            Array.set(objNewInstance, i, arrayListA0t.get(i));
        }
        return objNewInstance;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Object obj) throws IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        if (obj == null) {
            jsonWriter.A09();
            return;
        }
        jsonWriter.A05();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.A00.write(jsonWriter, Array.get(obj, i));
        }
        jsonWriter.A07();
    }
}
