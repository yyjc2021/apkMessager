package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ra1, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55088Ra1 implements C47R {
    public static final C55088Ra1 A01 = new C55088Ra1();
    public static final SerialDescriptor A00 = C51142Oks.A00("X.0qV", C55082RZv.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        byte bAMj = decoder.AMx(A00).AMj();
        C20770qV c20770qV = new C20770qV();
        c20770qV.A00 = bAMj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c20770qV;
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A00;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        byte b = ((C20770qV) obj).A00;
        C24750yX.A0G(encoder, 0);
        encoder.AQz(A00).AQt(b);
    }
}
