package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.RZu */
/* loaded from: classes10.dex */
public final class C55081RZu implements C47R {
    public static final C55081RZu A01 = new C55081RZu();
    public static final SerialDescriptor A00 = new C5IX("kotlin.Boolean", C55411RhR.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        return Boolean.valueOf(decoder.AMh());
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A00;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        boolean zA1U = AnonymousClass001.A1U(obj);
        C24750yX.A0G(encoder, 0);
        encoder.AQr(zA1U);
    }
}
