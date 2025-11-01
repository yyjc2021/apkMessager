package kotlinx.serialization.json;

import com.facebook.secure.strictmodedi.StrictModeDI;
import kotlinx.serialization.Serializable;
import p000X.C47R;

@Serializable(with = JsonPrimitiveSerializer.class)
/* loaded from: classes10.dex */
public abstract class JsonPrimitive extends JsonElement {
    public static final Companion Companion = new Companion();

    public final class Companion {
        public final C47R serializer() {
            return JsonPrimitiveSerializer.A01;
        }
    }

    public String A00() {
        return this instanceof JsonLiteral ? ((JsonLiteral) this).A00 : StrictModeDI.empty;
    }

    public String toString() {
        return A00();
    }
}
