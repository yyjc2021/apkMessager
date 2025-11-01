package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.RZw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55083RZw implements C47R {
    public static final C55083RZw A00 = new C55083RZw();
    public static final SerialDescriptor A01 = new C5IX("kotlin.Char", C55413RhT.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        return Character.valueOf(decoder.AMl());
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        char cCharValue = ((Character) obj).charValue();
        C24750yX.A0G(encoder, 0);
        ((AbstractC50881OgI) encoder).AR9(String.valueOf(cCharValue));
    }
}
