package p000X;

import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.RZj, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55070RZj implements C47R {
    public List A00 = C17700kr.A00;
    public final Object A01;
    public final C0K4 A02;

    public C55070RZj(String str, Object obj) {
        this.A01 = obj;
        this.A02 = AnonymousClass016.A00(C0RG.A01, new C55041RYe(str, this, 1));
    }

    @Override // p000X.C4DL
    public Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor descriptor = getDescriptor();
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(descriptor);
        int iAMp = interfaceC56098RvoABN.AMp(getDescriptor());
        if (iAMp != -1) {
            throw new C79363mS(AbstractC10760Rg.A0V("Unexpected index ", iAMp));
        }
        interfaceC56098RvoABN.ARV(descriptor);
        return this.A01;
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return (SerialDescriptor) this.A02.getValue();
    }

    @Override // p000X.InterfaceC874545e
    public void serialize(Encoder encoder, Object obj) {
        C24750yX.A0G(encoder, 0);
        OZ0 oz0ABO = encoder.ABO(getDescriptor());
        getDescriptor();
        oz0ABO.ARW();
    }
}
