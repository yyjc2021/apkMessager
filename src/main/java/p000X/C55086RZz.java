package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.RZz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55086RZz implements C47R {
    public static final C55086RZz A00 = new C55086RZz();
    public static final SerialDescriptor A01 = C55097RaE.A01;

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        throw new C79363mS("'kotlin.Nothing' does not have instances");
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        throw new C79363mS("'kotlin.Nothing' cannot be serialized");
    }
}
