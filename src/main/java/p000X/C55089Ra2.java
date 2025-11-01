package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.Ra2, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55089Ra2 implements C47R {
    public static final C55089Ra2 A01 = new C55089Ra2();
    public static final SerialDescriptor A00 = C51142Oks.A00("X.0SZ", OIH.A01);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        return new C0SZ(decoder.AMx(A00).AMz());
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A00;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = ((C0SZ) obj).A00;
        C24750yX.A0G(encoder, 0);
        encoder.AQz(A00).AR0(i);
    }
}
