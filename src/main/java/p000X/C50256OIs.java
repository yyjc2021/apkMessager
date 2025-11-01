package p000X;

import com.meta.mfa.credentials.AllowCredential;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.OIs */
/* loaded from: classes9.dex */
public final /* synthetic */ class C50256OIs implements C44E {
    public static final C50256OIs A00;
    public static final SerialDescriptor A01;

    static {
        C50256OIs c50256OIs = new C50256OIs();
        A00 = c50256OIs;
        A01 = ECK.A1J("com.meta.mfa.credentials.AllowCredential", c50256OIs, 1);
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{C55073RZm.A00};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        byte[] bArr = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                return new AllowCredential(i, bArr, null);
            }
            if (iAMp != 0) {
                throw C36256HLg.A00(iAMp);
            }
            bArr = (byte[]) interfaceC56098RvoABN.AN8(C55073RZm.A00, serialDescriptor, 0);
            i = 1;
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        AllowCredential allowCredential = (AllowCredential) obj;
        C24750yX.A0I(encoder, allowCredential);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.AR6(allowCredential.f3851id, C55073RZm.A00, serialDescriptor, 0);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
