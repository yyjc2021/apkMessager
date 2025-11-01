package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.Ra0, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55087Ra0 implements C47R {
    public static final C55087Ra0 A00 = new C55087Ra0();
    public static final SerialDescriptor A01 = new C5IX("kotlin.Short", C55416RhW.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        return Short.valueOf(decoder.ANA());
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        short sShortValue = ((Number) obj).shortValue();
        C24750yX.A0G(encoder, 0);
        encoder.AR8(sShortValue);
    }
}
