package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.5IY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5IY implements C47R {
    public static final C5IY A01 = new C5IY();
    public static final SerialDescriptor A00 = new C5IX("kotlin.Long", C5IZ.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        return Long.valueOf(decoder.AN3());
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A00;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        C24750yX.A0G(encoder, 0);
        encoder.AR2(jLongValue);
    }
}
