package p000X;

import kotlinx.datetime.DateTimePeriod$Companion;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* loaded from: classes9.dex */
public final class OIF implements C47R {
    public static final OIF A00 = new OIF();
    public static final SerialDescriptor A01 = AbstractC51136Okk.A02("X.OQb", C5IW.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        AbstractC48676NGn abstractC48676NGnA01 = DateTimePeriod$Companion.A01(decoder.ANC());
        if (abstractC48676NGnA01 instanceof C50391OQb) {
            return abstractC48676NGnA01;
        }
        throw new C79363mS(AnonymousClass001.A0e(" is not a date-based period", AbstractC44811L6q.A0o(abstractC48676NGnA01)));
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
