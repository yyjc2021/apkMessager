package p000X;

import java.util.Date;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* loaded from: classes9.dex */
public final class OIE implements C47R {
    public static final OIE A00 = new OIE();
    public static final SerialDescriptor A01 = AbstractC51136Okk.A02("Date", C5IZ.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        return new Date(decoder.AN3());
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        Date date = (Date) obj;
        C24750yX.A0I(encoder, date);
        encoder.AR2(date.getTime());
    }
}
