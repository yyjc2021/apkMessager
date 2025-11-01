package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* loaded from: classes9.dex */
public final class OIH implements C47R {
    public static final OIH A01 = new OIH();
    public static final SerialDescriptor A00 = new C5IX("kotlin.Int", C50392OQc.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        return Integer.valueOf(decoder.AMz());
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A00;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int iA01 = AnonymousClass001.A01(obj);
        C24750yX.A0G(encoder, 0);
        encoder.AR0(iA01);
    }
}
