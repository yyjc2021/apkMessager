package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.5IV */
/* loaded from: classes4.dex */
public final class C5IV implements C47R {
    public static final C5IV A01 = new C5IV();
    public static final SerialDescriptor A00 = new C5IX("kotlin.String", C5IW.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        return decoder.ANC();
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A00;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        String str = (String) obj;
        C24750yX.A0G(encoder, 0);
        C24750yX.A0G(str, 1);
        encoder.AR9(str);
    }
}
