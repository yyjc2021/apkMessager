package kotlinx.serialization.json;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p000X.AbstractC51125OkW;
import p000X.AbstractC51136Okk;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C51134Oki;
import p000X.C55418RhY;
import p000X.C55463RiJ;

/* loaded from: classes10.dex */
public final class JsonNullSerializer implements C47R {
    public static final JsonNullSerializer A01 = new JsonNullSerializer();
    public static final SerialDescriptor A00 = AbstractC51136Okk.A01("kotlinx.serialization.json.JsonNull", new C51134Oki(31), C55418RhY.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        AbstractC51125OkW.A00(decoder);
        if (decoder.AN5()) {
            throw new C55463RiJ("Expected 'null' literal");
        }
        return JsonNull.A00;
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A00;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        C24750yX.A0G(encoder, 0);
        AbstractC51125OkW.A01(encoder);
        encoder.AR4();
    }
}
