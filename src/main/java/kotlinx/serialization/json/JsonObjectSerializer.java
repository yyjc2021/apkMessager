package kotlinx.serialization.json;

import java.util.Map;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p000X.AbstractC51125OkW;
import p000X.AbstractC93754aD;
import p000X.C111075It;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C51133Okh;
import p000X.C5IV;
import p000X.InterfaceC56219RyN;

/* loaded from: classes10.dex */
public final class JsonObjectSerializer implements C47R {
    public static final JsonObjectSerializer A01 = new JsonObjectSerializer();
    public static final SerialDescriptor A00 = C51133Okh.A01;

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        if (!(decoder instanceof InterfaceC56219RyN)) {
            AbstractC51125OkW.A00(decoder);
        }
        C5IV c5iv = C5IV.A01;
        JsonElementSerializer jsonElementSerializer = JsonElementSerializer.A00;
        C24750yX.A0G(c5iv, 0);
        C24750yX.A0G(jsonElementSerializer, 1);
        return new JsonObject((Map) new C111075It(c5iv, jsonElementSerializer).deserialize(decoder));
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A00;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        boolean zA0V = C24750yX.A0V(encoder, obj);
        AbstractC51125OkW.A01(encoder);
        C5IV c5iv = C5IV.A01;
        JsonElementSerializer jsonElementSerializer = JsonElementSerializer.A00;
        AbstractC93754aD.A1N(c5iv, jsonElementSerializer, zA0V ? 1 : 0);
        new C111075It(c5iv, jsonElementSerializer).serialize(encoder, obj);
    }
}
