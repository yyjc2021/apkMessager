package p000X;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* renamed from: X.3hd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C76893hd {
    public static final C76893hd A00 = new C76893hd();

    private final void A00(JsonReader jsonReader, C066006y c066006y, String str) throws IOException {
        Object objValueOf;
        while (jsonReader.hasNext()) {
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek == JsonToken.NUMBER) {
                objValueOf = Double.valueOf(jsonReader.nextDouble());
            } else if (jsonTokenPeek == JsonToken.STRING) {
                objValueOf = jsonReader.nextString();
            } else if (jsonTokenPeek == JsonToken.BOOLEAN) {
                objValueOf = Boolean.valueOf(jsonReader.nextBoolean());
            } else if (jsonTokenPeek == JsonToken.BEGIN_OBJECT) {
                jsonReader.beginObject();
                A01(jsonReader, c066006y.A0D(), this);
            } else if (jsonTokenPeek == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                A00(jsonReader, c066006y.A0C(), str);
            } else {
                jsonReader.skipValue();
                C18960nH.A0D(C76893hd.class, "Ignoring extra array field in %s, unsupported type %s", str, jsonTokenPeek.name());
            }
            C066006y.A00(c066006y, objValueOf);
        }
        jsonReader.endArray();
    }

    public static final void A01(JsonReader jsonReader, C06T c06t, C76893hd c76893hd) throws IOException {
        Object objValueOf;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek == JsonToken.NUMBER) {
                objValueOf = Double.valueOf(jsonReader.nextDouble());
            } else if (jsonTokenPeek == JsonToken.STRING) {
                objValueOf = jsonReader.nextString();
            } else if (jsonTokenPeek == JsonToken.BOOLEAN) {
                objValueOf = Boolean.valueOf(jsonReader.nextBoolean());
            } else if (jsonTokenPeek == JsonToken.BEGIN_OBJECT) {
                jsonReader.beginObject();
                if (strNextName == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                A01(jsonReader, c06t.A0D(strNextName), c76893hd);
            } else if (jsonTokenPeek == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                if (strNextName == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                c76893hd.A00(jsonReader, c06t.A0C(strNextName), strNextName);
            } else {
                jsonReader.skipValue();
            }
            C06T.A00(c06t, objValueOf, strNextName);
        }
        jsonReader.endObject();
    }
}
