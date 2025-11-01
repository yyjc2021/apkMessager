package p000X;

import com.meta.mfa.credentials.CreatePublicKeyCredentialRequest;
import com.meta.mfa.credentials.CreatePublicKeyCredentialRequestData;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.OIy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class C50262OIy implements C44E {
    public static final C50262OIy A00;
    public static final SerialDescriptor A01;

    static {
        C50262OIy c50262OIy = new C50262OIy();
        A00 = c50262OIy;
        C2WO c2woA0p = ECJ.A0p("com.meta.mfa.credentials.CreatePublicKeyCredentialRequest", c50262OIy, 1);
        c2woA0p.A00("publicKey");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{C50263OIz.A00};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        CreatePublicKeyCredentialRequestData createPublicKeyCredentialRequestData = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                return new CreatePublicKeyCredentialRequest(i, createPublicKeyCredentialRequestData, null);
            }
            if (iAMp != 0) {
                throw C36256HLg.A00(iAMp);
            }
            createPublicKeyCredentialRequestData = (CreatePublicKeyCredentialRequestData) interfaceC56098RvoABN.AN8(C50263OIz.A00, serialDescriptor, 0);
            i = 1;
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        CreatePublicKeyCredentialRequest createPublicKeyCredentialRequest = (CreatePublicKeyCredentialRequest) obj;
        C24750yX.A0I(encoder, createPublicKeyCredentialRequest);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.AR6(createPublicKeyCredentialRequest.publicKey, C50263OIz.A00, serialDescriptor, 0);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
