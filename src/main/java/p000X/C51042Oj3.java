package p000X;

import com.facebook.presence.model.upi.PresenceReadRequest;
import com.facebook.presence.model.upi.PresenceRequest;
import com.facebook.presence.model.upi.PresenceRequestType;
import com.facebook.presence.model.upi.PresenceWriteRequest;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.Oj3, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final /* synthetic */ class C51042Oj3 implements C44E {
    public static final C51042Oj3 A00;
    public static final SerialDescriptor A01;

    static {
        C51042Oj3 c51042Oj3 = new C51042Oj3();
        A00 = c51042Oj3;
        C2WO c2wo = new C2WO("com.facebook.presence.model.upi.PresenceRequest", c51042Oj3, 3);
        c2wo.A01("t");
        c2wo.A01("r");
        c2wo.A01("w");
        A01 = c2wo;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{AbstractC53297QAy.A00(PresenceRequest.A03[0]), AbstractC53297QAy.A00(C51044Oj6.A00), AbstractC53297QAy.A00(C55102RaJ.A00)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = PresenceRequest.A03;
        PresenceRequestType presenceRequestType = null;
        PresenceReadRequest presenceReadRequest = null;
        PresenceWriteRequest presenceWriteRequest = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                return new PresenceRequest(presenceReadRequest, presenceRequestType, presenceWriteRequest, i);
            }
            if (iAMp == 0) {
                presenceRequestType = (PresenceRequestType) interfaceC56098RvoABN.AN6(c47rArr[0], serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                presenceReadRequest = (PresenceReadRequest) interfaceC56098RvoABN.AN6(C51044Oj6.A00, serialDescriptor, 1);
                i |= 2;
            } else {
                if (iAMp != 2) {
                    throw new C36256HLg(iAMp);
                }
                presenceWriteRequest = (PresenceWriteRequest) interfaceC56098RvoABN.AN6(C55102RaJ.A00, serialDescriptor, 2);
                i |= 4;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        PresenceRequest presenceRequest = (PresenceRequest) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, presenceRequest);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = PresenceRequest.A03;
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || presenceRequest.A01 != null) {
            oz0ABO.AR5(presenceRequest.A01, c47rArr[0], serialDescriptor, 0);
        }
        if (zD7h || presenceRequest.A00 != null) {
            oz0ABO.AR5(presenceRequest.A00, C51044Oj6.A00, serialDescriptor, zA0Q ? 1 : 0);
        }
        if (zD7h || presenceRequest.A02 != null) {
            oz0ABO.AR5(presenceRequest.A02, C55102RaJ.A00, serialDescriptor, 2);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
