package p000X;

import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.OkW */
/* loaded from: classes10.dex */
public abstract class AbstractC51125OkW {
    public static final InterfaceC56219RyN A00(Decoder decoder) {
        InterfaceC56219RyN interfaceC56219RyN;
        if ((decoder instanceof InterfaceC56219RyN) && (interfaceC56219RyN = (InterfaceC56219RyN) decoder) != null) {
            return interfaceC56219RyN;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AbstractC50865Og0.A1T(decoder, "This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ", sbA0k);
        throw AbstractC50864Ofz.A0q(sbA0k);
    }

    public static final void A01(Encoder encoder) {
        if (!(encoder instanceof InterfaceC111115Ix) || encoder == null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AbstractC50865Og0.A1T(encoder, "This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ", sbA0k);
            throw AbstractC50864Ofz.A0q(sbA0k);
        }
    }
}
