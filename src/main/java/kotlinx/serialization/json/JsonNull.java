package kotlinx.serialization.json;

import kotlinx.serialization.Serializable;
import p000X.C47R;

@Serializable(with = JsonNullSerializer.class)
/* loaded from: classes10.dex */
public final class JsonNull extends JsonPrimitive {
    public static final JsonNull A00 = new JsonNull();

    public final C47R serializer() {
        return JsonNullSerializer.A01;
    }
}
