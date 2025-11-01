package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.RZx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55084RZx implements C47R {
    public static final C55084RZx A00 = new C55084RZx();
    public static final SerialDescriptor A01 = new C5IX("kotlin.Double", C55414RhU.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        return Double.valueOf(decoder.AMn());
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        double dA01 = AbstractC50863Ofy.A01(obj);
        C24750yX.A0G(encoder, 0);
        encoder.AQu(dA01);
    }
}
