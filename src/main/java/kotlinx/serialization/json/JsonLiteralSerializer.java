package kotlinx.serialization.json;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p000X.AbstractC17850l8;
import p000X.AbstractC18130li;
import p000X.AbstractC18180ln;
import p000X.AbstractC18190lo;
import p000X.AbstractC50865Og0;
import p000X.AbstractC51125OkW;
import p000X.AbstractC51136Okk;
import p000X.AbstractC53957Qjq;
import p000X.AnonymousClass001;
import p000X.C0U4;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C55090Ra3;
import p000X.C5IW;

/* loaded from: classes10.dex */
public final class JsonLiteralSerializer implements C47R {
    public static final JsonLiteralSerializer A01 = new JsonLiteralSerializer();
    public static final SerialDescriptor A00 = AbstractC51136Okk.A02("kotlinx.serialization.json.JsonLiteral", C5IW.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        JsonElement jsonElementAN2 = AbstractC51125OkW.A00(decoder).AN2();
        if (jsonElementAN2 instanceof JsonLiteral) {
            return jsonElementAN2;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AbstractC50865Og0.A1T(jsonElementAN2, "Unexpected JSON element, expected JsonLiteral, had ", sbA0k);
        throw AbstractC53957Qjq.A01(jsonElementAN2.toString(), sbA0k.toString(), -1);
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A00;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        long jLongValue;
        JsonLiteral jsonLiteral = (JsonLiteral) obj;
        C24750yX.A0I(encoder, jsonLiteral);
        AbstractC51125OkW.A01(encoder);
        if (!jsonLiteral.A01) {
            String str = jsonLiteral.A00;
            Long lA0g = AbstractC18180ln.A0g(str);
            if (lA0g != null) {
                jLongValue = lA0g.longValue();
            } else {
                C24750yX.A0G(str, 0);
                C0U4 c0u4A02 = AbstractC17850l8.A02(str);
                if (c0u4A02 != null) {
                    jLongValue = c0u4A02.A00;
                    encoder = encoder.AQz(C55090Ra3.A00);
                } else {
                    Double dA0j = AbstractC18190lo.A0j(str);
                    if (dA0j != null) {
                        encoder.AQu(dA0j.doubleValue());
                        return;
                    }
                    Boolean boolA09 = AbstractC18130li.A09(str);
                    if (boolA09 != null) {
                        encoder.AQr(boolA09.booleanValue());
                        return;
                    }
                }
            }
            encoder.AR2(jLongValue);
            return;
        }
        encoder.AR9(jsonLiteral.A00);
    }
}
