package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.Oks, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51142Oks implements C44E {
    public final /* synthetic */ C47R A00;

    public C51142Oks(C47R c47r) {
        this.A00 = c47r;
    }

    public static C75263ck A00(String str, C47R c47r) {
        return new C75263ck(str, new C51142Oks(c47r), 1);
    }

    @Override // p000X.C44E
    public C47R[] childSerializers() {
        return new C47R[]{this.A00};
    }

    @Override // p000X.C4DL
    public Object deserialize(Decoder decoder) {
        throw AnonymousClass001.A0P("unsupported");
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        throw AnonymousClass001.A0P("unsupported");
    }

    @Override // p000X.InterfaceC874545e
    public void serialize(Encoder encoder, Object obj) {
        throw AnonymousClass001.A0P("unsupported");
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
