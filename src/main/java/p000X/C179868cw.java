package p000X;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.stream.JsonWriter;
import java.io.Writer;
import java.util.List;

/* renamed from: X.8cw */
/* loaded from: classes5.dex */
public final class C179868cw extends JsonWriter {
    public JsonElement A00;
    public String A01;
    public final List A02;
    public static final Writer A04 = new PdN();
    public static final JsonPrimitive A03 = new JsonPrimitive("closed");

    public C179868cw() {
        super(A04);
        this.A02 = AnonymousClass001.A0t();
        this.A00 = C179858ct.A00;
    }

    public static void A00(JsonElement jsonElement, C179868cw c179868cw) {
        if (c179868cw.A01 != null) {
            if (!(jsonElement instanceof C179858ct) || c179868cw.A03) {
                List list = c179868cw.A02;
                ((JsonObject) ((JsonElement) list.get(AnonymousClass001.A05(list)))).add(c179868cw.A01, jsonElement);
            }
            c179868cw.A01 = null;
            return;
        }
        List list2 = c179868cw.A02;
        if (list2.isEmpty()) {
            c179868cw.A00 = jsonElement;
            return;
        }
        JsonElement jsonElement2 = (JsonElement) list2.get(AnonymousClass001.A05(list2));
        if (!(jsonElement2 instanceof JsonArray)) {
            throw new IllegalStateException();
        }
        ((JsonArray) jsonElement2).add(jsonElement);
    }
}
