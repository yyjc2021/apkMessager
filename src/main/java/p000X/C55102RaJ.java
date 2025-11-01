package p000X;

import com.facebook.presence.model.upi.AppState;
import com.facebook.presence.model.upi.PresencePollingMode;
import com.facebook.presence.model.upi.PresenceStatus;
import com.facebook.presence.model.upi.PresenceWriteRequest;
import com.facebook.presence.model.upi.PresenceWriteRequestType;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.RaJ */
/* loaded from: classes10.dex */
public final /* synthetic */ class C55102RaJ implements C44E {
    public static final C55102RaJ A00;
    public static final SerialDescriptor A01;

    static {
        C55102RaJ c55102RaJ = new C55102RaJ();
        A00 = c55102RaJ;
        C2WO c2wo = new C2WO("com.facebook.presence.model.upi.PresenceWriteRequest", c55102RaJ, 6);
        c2wo.A01("wt");
        c2wo.A01("rid");
        c2wo.A01("ps");
        c2wo.A01("as");
        c2wo.A01("c");
        c2wo.A01("pm");
        A01 = c2wo;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = PresenceWriteRequest.A06;
        return new C47R[]{AbstractC53297QAy.A00(c47rArr[0]), AbstractC53297QAy.A00(C5IV.A01), AbstractC53297QAy.A00(c47rArr[2]), AbstractC53297QAy.A00(c47rArr[3]), AbstractC53297QAy.A00(C5IY.A01), AbstractC53297QAy.A00(c47rArr[5])};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = PresenceWriteRequest.A06;
        PresenceWriteRequestType presenceWriteRequestType = null;
        String str = null;
        PresenceStatus presenceStatus = null;
        AppState appState = null;
        Long l = null;
        PresencePollingMode presencePollingMode = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    PresenceWriteRequest presenceWriteRequest = new PresenceWriteRequest();
                    if ((i & 1) == 0) {
                        presenceWriteRequest.A03 = null;
                    } else {
                        presenceWriteRequest.A03 = presenceWriteRequestType;
                    }
                    if ((i & 2) == 0) {
                        presenceWriteRequest.A05 = null;
                    } else {
                        presenceWriteRequest.A05 = str;
                    }
                    if ((i & 4) == 0) {
                        presenceWriteRequest.A02 = null;
                    } else {
                        presenceWriteRequest.A02 = presenceStatus;
                    }
                    if ((i & 8) == 0) {
                        presenceWriteRequest.A00 = null;
                    } else {
                        presenceWriteRequest.A00 = appState;
                    }
                    if ((i & 16) == 0) {
                        presenceWriteRequest.A04 = null;
                    } else {
                        presenceWriteRequest.A04 = l;
                    }
                    if ((i & 32) == 0) {
                        presenceWriteRequest.A01 = null;
                    } else {
                        presenceWriteRequest.A01 = presencePollingMode;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return presenceWriteRequest;
                case 0:
                    presenceWriteRequestType = (PresenceWriteRequestType) interfaceC56098RvoABN.AN6(c47rArr[0], serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    str = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    presenceStatus = (PresenceStatus) interfaceC56098RvoABN.AN6(c47rArr[2], serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    appState = (AppState) interfaceC56098RvoABN.AN6(c47rArr[3], serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    l = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    presencePollingMode = (PresencePollingMode) interfaceC56098RvoABN.AN6(c47rArr[5], serialDescriptor, 5);
                    i |= 32;
                    break;
                default:
                    throw new C36256HLg(iAMp);
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        PresenceWriteRequest presenceWriteRequest = (PresenceWriteRequest) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, presenceWriteRequest);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = PresenceWriteRequest.A06;
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || presenceWriteRequest.A03 != null) {
            oz0ABO.AR5(presenceWriteRequest.A03, c47rArr[0], serialDescriptor, 0);
        }
        if (zD7h || presenceWriteRequest.A05 != null) {
            oz0ABO.AR5(presenceWriteRequest.A05, C5IV.A01, serialDescriptor, zA0Q ? 1 : 0);
        }
        if (zD7h || presenceWriteRequest.A02 != null) {
            oz0ABO.AR5(presenceWriteRequest.A02, c47rArr[2], serialDescriptor, 2);
        }
        if (zD7h || presenceWriteRequest.A00 != null) {
            oz0ABO.AR5(presenceWriteRequest.A00, c47rArr[3], serialDescriptor, 3);
        }
        if (zD7h || presenceWriteRequest.A04 != null) {
            oz0ABO.AR5(presenceWriteRequest.A04, C5IY.A01, serialDescriptor, 4);
        }
        if (zD7h || presenceWriteRequest.A01 != null) {
            oz0ABO.AR5(presenceWriteRequest.A01, c47rArr[5], serialDescriptor, 5);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
