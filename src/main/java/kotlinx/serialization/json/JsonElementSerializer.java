package kotlinx.serialization.json;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p000X.AbstractC51125OkW;
import p000X.AbstractC51136Okk;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C51134Oki;
import p000X.C51135Okj;
import p000X.InterfaceC56219RyN;
import p000X.InterfaceC874545e;

/* loaded from: classes10.dex */
public final class JsonElementSerializer implements C47R {
    public static final JsonElementSerializer A00 = new JsonElementSerializer();
    public static final SerialDescriptor A01 = AbstractC51136Okk.A01("kotlinx.serialization.json.JsonElement", new C51134Oki(32), C51135Okj.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        InterfaceC56219RyN interfaceC56219RyNA00;
        C24750yX.A0G(decoder, 0);
        if (!(decoder instanceof InterfaceC56219RyN) || (interfaceC56219RyNA00 = (InterfaceC56219RyN) decoder) == null) {
            interfaceC56219RyNA00 = AbstractC51125OkW.A00(decoder);
        }
        return interfaceC56219RyNA00.AN2();
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        InterfaceC874545e interfaceC874545e;
        C24750yX.A0I(encoder, obj);
        AbstractC51125OkW.A01(encoder);
        if (obj instanceof JsonPrimitive) {
            interfaceC874545e = JsonPrimitiveSerializer.A01;
        } else if (obj instanceof JsonObject) {
            interfaceC874545e = JsonObjectSerializer.A01;
        } else {
            if (!(obj instanceof JsonArray)) {
                throw C18N.A16();
            }
            interfaceC874545e = JsonArraySerializer.A01;
        }
        encoder.AR7(obj, interfaceC874545e);
    }
}
