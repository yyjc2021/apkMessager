package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.RZy */
/* loaded from: classes10.dex */
public final class C55085RZy implements C47R {
    public static final C55085RZy A00 = new C55085RZy();
    public static final SerialDescriptor A01 = new C5IX("kotlin.Float", C55415RhV.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        return Float.valueOf(decoder.AMr());
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        float fA00 = C18N.A00(obj);
        C24750yX.A0G(encoder, 0);
        encoder.AQx(fA00);
    }
}
