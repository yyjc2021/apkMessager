package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.Ra3, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55090Ra3 implements C47R {
    public static final C55090Ra3 A01 = new C55090Ra3();
    public static final SerialDescriptor A00 = C51142Oks.A00("X.0U4", C5IY.A01);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        return new C0U4(decoder.AMx(A00).AN3());
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A00;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        long j = ((C0U4) obj).A00;
        C24750yX.A0G(encoder, 0);
        encoder.AQz(A00).AR2(j);
    }
}
