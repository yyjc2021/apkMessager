package p000X;

import com.facebook.presence.model.upi.PresenceReadRequest;
import com.facebook.presence.model.upi.PresenceReadRequestType;
import java.util.List;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.Oj6 */
/* loaded from: classes10.dex */
public final /* synthetic */ class C51044Oj6 implements C44E {
    public static final C51044Oj6 A00;
    public static final SerialDescriptor A01;

    static {
        C51044Oj6 c51044Oj6 = new C51044Oj6();
        A00 = c51044Oj6;
        C2WO c2wo = new C2WO("com.facebook.presence.model.upi.PresenceReadRequest", c51044Oj6, 3);
        c2wo.A01("rt");
        c2wo.A01("rid");
        c2wo.A01("cl");
        A01 = c2wo;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = PresenceReadRequest.A03;
        return new C47R[]{AbstractC53297QAy.A00(c47rArr[0]), AbstractC53297QAy.A00(C5IV.A01), c47rArr[2]};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = PresenceReadRequest.A03;
        PresenceReadRequestType presenceReadRequestType = null;
        String str = null;
        List list = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                return new PresenceReadRequest(presenceReadRequestType, str, list, i);
            }
            if (iAMp == 0) {
                presenceReadRequestType = (PresenceReadRequestType) interfaceC56098RvoABN.AN6(c47rArr[0], serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                str = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 1);
                i |= 2;
            } else {
                if (iAMp != 2) {
                    throw new C36256HLg(iAMp);
                }
                list = (List) interfaceC56098RvoABN.AN8(c47rArr[2], serialDescriptor, 2);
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
        PresenceReadRequest presenceReadRequest = (PresenceReadRequest) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, presenceReadRequest);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = PresenceReadRequest.A03;
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || presenceReadRequest.A00 != null) {
            oz0ABO.AR5(presenceReadRequest.A00, c47rArr[0], serialDescriptor, 0);
        }
        if (zD7h || presenceReadRequest.A01 != null) {
            oz0ABO.AR5(presenceReadRequest.A01, C5IV.A01, serialDescriptor, zA0Q ? 1 : 0);
        }
        if (zD7h || !C24750yX.areEqual(presenceReadRequest.A02, C17700kr.A00)) {
            oz0ABO.AR6(presenceReadRequest.A02, c47rArr[2], serialDescriptor, 2);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
