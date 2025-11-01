package p000X;

import com.facebook.presence.model.upi.PresenceInfo;
import com.facebook.presence.model.upi.PresenceStatus;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.RaH */
/* loaded from: classes10.dex */
public final /* synthetic */ class C55100RaH implements C44E {
    public static final C55100RaH A00;
    public static final SerialDescriptor A01;

    static {
        C55100RaH c55100RaH = new C55100RaH();
        A00 = c55100RaH;
        C2WO c2wo = new C2WO("com.facebook.presence.model.upi.PresenceInfo", c55100RaH, 7);
        c2wo.A01("uid");
        c2wo.A01("ps");
        c2wo.A01("lat");
        c2wo.A01("vc");
        c2wo.A01("c");
        c2wo.A01("apu");
        c2wo.A01("cid");
        A01 = c2wo;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = PresenceInfo.A07;
        C5IY c5iy = C5IY.A01;
        return new C47R[]{AbstractC53297QAy.A00(c5iy), AbstractC53297QAy.A00(c47rArr[1]), AbstractC53297QAy.A00(c5iy), AbstractC53297QAy.A00(c5iy), AbstractC53297QAy.A00(c5iy), AbstractC53297QAy.A00(c5iy), AbstractC53297QAy.A00(c5iy)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = PresenceInfo.A07;
        Long l = null;
        Long l2 = null;
        Long l3 = null;
        PresenceStatus presenceStatus = null;
        Long l4 = null;
        Long l5 = null;
        Long l6 = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    PresenceInfo presenceInfo = new PresenceInfo();
                    if ((i & 1) == 0) {
                        presenceInfo.A05 = null;
                    } else {
                        presenceInfo.A05 = l;
                    }
                    if ((i & 2) == 0) {
                        presenceInfo.A00 = null;
                    } else {
                        presenceInfo.A00 = presenceStatus;
                    }
                    if ((i & 4) == 0) {
                        presenceInfo.A04 = null;
                    } else {
                        presenceInfo.A04 = l4;
                    }
                    if ((i & 8) == 0) {
                        presenceInfo.A06 = null;
                    } else {
                        presenceInfo.A06 = l5;
                    }
                    if ((i & 16) == 0) {
                        presenceInfo.A02 = null;
                    } else {
                        presenceInfo.A02 = l6;
                    }
                    if ((i & 32) == 0) {
                        presenceInfo.A01 = null;
                    } else {
                        presenceInfo.A01 = l3;
                    }
                    if ((i & 64) == 0) {
                        presenceInfo.A03 = null;
                    } else {
                        presenceInfo.A03 = l2;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return presenceInfo;
                case 0:
                    l = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    presenceStatus = (PresenceStatus) interfaceC56098RvoABN.AN6(c47rArr[1], serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    l4 = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    l5 = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    l6 = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    l3 = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    l2 = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 6);
                    i |= 64;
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
        PresenceInfo presenceInfo = (PresenceInfo) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, presenceInfo);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = PresenceInfo.A07;
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || presenceInfo.A05 != null) {
            oz0ABO.AR5(presenceInfo.A05, C5IY.A01, serialDescriptor, 0);
        }
        if (zD7h || presenceInfo.A00 != null) {
            oz0ABO.AR5(presenceInfo.A00, c47rArr[zA0Q ? 1 : 0], serialDescriptor, zA0Q ? 1 : 0);
        }
        if (zD7h || presenceInfo.A04 != null) {
            oz0ABO.AR5(presenceInfo.A04, C5IY.A01, serialDescriptor, 2);
        }
        if (zD7h || presenceInfo.A06 != null) {
            oz0ABO.AR5(presenceInfo.A06, C5IY.A01, serialDescriptor, 3);
        }
        if (zD7h || presenceInfo.A02 != null) {
            oz0ABO.AR5(presenceInfo.A02, C5IY.A01, serialDescriptor, 4);
        }
        if (zD7h || presenceInfo.A01 != null) {
            oz0ABO.AR5(presenceInfo.A01, C5IY.A01, serialDescriptor, 5);
        }
        if (zD7h || presenceInfo.A03 != null) {
            oz0ABO.AR5(presenceInfo.A03, C5IY.A01, serialDescriptor, 6);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
