package p000X;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.RZq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55077RZq implements C47R {
    public static final C55077RZq A00 = new C55077RZq();
    public static final SerialDescriptor A01 = AbstractC51136Okk.A02("X.RKL", C5IW.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        String strANC = decoder.ANC();
        C18O.A1K(strANC, 0, QCT.A00);
        try {
            return new RKL(LocalDateTime.parse(strANC));
        } catch (DateTimeParseException e) {
            throw new C52322Pkd(e);
        }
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
