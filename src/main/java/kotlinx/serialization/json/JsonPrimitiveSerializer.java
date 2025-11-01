package kotlinx.serialization.json;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p000X.AbstractC50865Og0;
import p000X.AbstractC51125OkW;
import p000X.AbstractC51136Okk;
import p000X.AbstractC53957Qjq;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C51134Oki;
import p000X.C5IW;

/* loaded from: classes10.dex */
public final class JsonPrimitiveSerializer implements C47R {
    public static final JsonPrimitiveSerializer A01 = new JsonPrimitiveSerializer();
    public static final SerialDescriptor A00 = AbstractC51136Okk.A01("kotlinx.serialization.json.JsonPrimitive", new C51134Oki(31), C5IW.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        JsonElement jsonElementAN2 = AbstractC51125OkW.A00(decoder).AN2();
        if (jsonElementAN2 instanceof JsonPrimitive) {
            return jsonElementAN2;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AbstractC50865Og0.A1T(jsonElementAN2, "Unexpected JSON element, expected JsonPrimitive, had ", sbA0k);
        throw AbstractC53957Qjq.A01(jsonElementAN2.toString(), sbA0k.toString(), -1);
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A00;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        C24750yX.A0I(encoder, obj);
        AbstractC51125OkW.A01(encoder);
        if (!(obj instanceof JsonNull)) {
            encoder.AR7(obj, JsonLiteralSerializer.A01);
        } else {
            encoder.AR7(JsonNull.A00, JsonNullSerializer.A01);
        }
    }
}
