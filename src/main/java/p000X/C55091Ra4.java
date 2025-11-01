package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ra4, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55091Ra4 implements C47R {
    public static final C55091Ra4 A01 = new C55091Ra4();
    public static final SerialDescriptor A00 = C51142Oks.A00("X.0aY", C55087Ra0.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        short sANA = decoder.AMx(A00).ANA();
        C12650aY c12650aY = new C12650aY();
        c12650aY.A00 = sANA;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c12650aY;
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A00;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        short s = ((C12650aY) obj).A00;
        C24750yX.A0G(encoder, 0);
        encoder.AQz(A00).AR8(s);
    }
}
