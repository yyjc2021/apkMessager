package p000X;

import kotlinx.datetime.DateTimePeriod$Companion;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* loaded from: classes9.dex */
public final class OIG implements C47R {
    public static final OIG A00 = new OIG();
    public static final SerialDescriptor A01 = AbstractC51136Okk.A02("X.NGn", C5IW.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        return DateTimePeriod$Companion.A01(decoder.ANC());
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        C24750yX.A0I(encoder, obj);
        encoder.AR9(obj.toString());
    }
}
