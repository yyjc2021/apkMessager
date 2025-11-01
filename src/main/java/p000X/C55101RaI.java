package p000X;

import com.facebook.presence.model.upi.PresenceDataStatus;
import com.facebook.presence.model.upi.PresenceResponse;
import com.facebook.presence.model.upi.PresenceResponseType;
import java.util.List;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.RaI */
/* loaded from: classes10.dex */
public final /* synthetic */ class C55101RaI implements C44E {
    public static final C55101RaI A00;
    public static final SerialDescriptor A01;

    static {
        C55101RaI c55101RaI = new C55101RaI();
        A00 = c55101RaI;
        C2WO c2wo = new C2WO("com.facebook.presence.model.upi.PresenceResponse", c55101RaI, 5);
        c2wo.A01("ds");
        c2wo.A01("ul");
        c2wo.A01("pid");
        c2wo.A01("stid");
        c2wo.A01("prt");
        A01 = c2wo;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = PresenceResponse.A05;
        C47R c47rA00 = AbstractC53297QAy.A00(c47rArr[0]);
        C47R c47rA002 = AbstractC53297QAy.A00(c47rArr[1]);
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c47rA00, c47rA002, AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c47rArr[4])};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = PresenceResponse.A05;
        PresenceDataStatus presenceDataStatus = null;
        List list = null;
        String str = null;
        String str2 = null;
        PresenceResponseType presenceResponseType = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                PresenceResponse presenceResponse = new PresenceResponse();
                if ((i & 1) == 0) {
                    presenceResponse.A00 = null;
                } else {
                    presenceResponse.A00 = presenceDataStatus;
                }
                if ((i & 2) == 0) {
                    presenceResponse.A04 = null;
                } else {
                    presenceResponse.A04 = list;
                }
                if ((i & 4) == 0) {
                    presenceResponse.A02 = null;
                } else {
                    presenceResponse.A02 = str;
                }
                if ((i & 8) == 0) {
                    presenceResponse.A03 = null;
                } else {
                    presenceResponse.A03 = str2;
                }
                if ((i & 16) == 0) {
                    presenceResponse.A01 = null;
                } else {
                    presenceResponse.A01 = presenceResponseType;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return presenceResponse;
            }
            if (iAMp == 0) {
                presenceDataStatus = (PresenceDataStatus) interfaceC56098RvoABN.AN6(c47rArr[0], serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                list = (List) interfaceC56098RvoABN.AN6(c47rArr[1], serialDescriptor, 1);
                i |= 2;
            } else if (iAMp == 2) {
                str = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 2);
                i |= 4;
            } else if (iAMp == 3) {
                str2 = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 3);
                i |= 8;
            } else {
                if (iAMp != 4) {
                    throw new C36256HLg(iAMp);
                }
                presenceResponseType = (PresenceResponseType) interfaceC56098RvoABN.AN6(c47rArr[4], serialDescriptor, 4);
                i |= 16;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        PresenceResponse presenceResponse = (PresenceResponse) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, presenceResponse);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = PresenceResponse.A05;
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || presenceResponse.A00 != null) {
            oz0ABO.AR5(presenceResponse.A00, c47rArr[0], serialDescriptor, 0);
        }
        if (zD7h || presenceResponse.A04 != null) {
            oz0ABO.AR5(presenceResponse.A04, c47rArr[zA0Q ? 1 : 0], serialDescriptor, zA0Q ? 1 : 0);
        }
        if (zD7h || presenceResponse.A02 != null) {
            oz0ABO.AR5(presenceResponse.A02, C5IV.A01, serialDescriptor, 2);
        }
        if (zD7h || presenceResponse.A03 != null) {
            oz0ABO.AR5(presenceResponse.A03, C5IV.A01, serialDescriptor, 3);
        }
        if (zD7h || presenceResponse.A01 != null) {
            oz0ABO.AR5(presenceResponse.A01, c47rArr[4], serialDescriptor, 4);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
