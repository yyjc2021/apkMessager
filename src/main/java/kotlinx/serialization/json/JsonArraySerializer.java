package kotlinx.serialization.json;

import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p000X.AbstractC51125OkW;
import p000X.C24750yX;
import p000X.C2WP;
import p000X.C47R;
import p000X.C55096RaD;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class JsonArraySerializer implements C47R {
    public static final JsonArraySerializer A01 = new JsonArraySerializer();
    public static final SerialDescriptor A00 = C55096RaD.A01;

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        AbstractC51125OkW.A00(decoder);
        JsonElementSerializer jsonElementSerializer = JsonElementSerializer.A00;
        C24750yX.A0G(jsonElementSerializer, 0);
        List list = (List) new C2WP(jsonElementSerializer).deserialize(decoder);
        C24750yX.A0G(list, 1);
        JsonArray jsonArray = new JsonArray();
        jsonArray.A00 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jsonArray;
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A00;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        C24750yX.A0I(encoder, obj);
        AbstractC51125OkW.A01(encoder);
        JsonElementSerializer jsonElementSerializer = JsonElementSerializer.A00;
        C24750yX.A0G(jsonElementSerializer, 0);
        new C2WP(jsonElementSerializer).serialize(encoder, obj);
    }
}
