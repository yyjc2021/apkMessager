package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.Ra9, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55092Ra9 implements C47R {
    public static final C55092Ra9 A01 = new C55092Ra9();
    public final /* synthetic */ C55070RZj A00 = new C55070RZj("X.0Es", C0Es.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        this.A00.deserialize(decoder);
        return C0Es.A00;
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return this.A00.getDescriptor();
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        C24750yX.A0I(encoder, obj);
        this.A00.serialize(encoder, obj);
    }
}
