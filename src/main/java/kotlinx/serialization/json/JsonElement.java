package kotlinx.serialization.json;

import kotlinx.serialization.Serializable;
import p000X.C47R;

@Serializable(with = JsonElementSerializer.class)
/* loaded from: classes10.dex */
public abstract class JsonElement {
    public static final Companion Companion = new Companion();

    public final class Companion {
        public final C47R serializer() {
            return JsonElementSerializer.A00;
        }
    }
}
