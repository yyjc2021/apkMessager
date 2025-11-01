package p000X;

import com.facebook.darts.EventId;
import com.facebook.darts.EventIdSerializer;
import com.facebook.darts.SignalConfig;
import java.util.List;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OIR implements C44E {
    public static final OIR A00;
    public static final SerialDescriptor A01;

    static {
        OIR oir = new OIR();
        A00 = oir;
        C2WO c2woA0p = ECJ.A0p("com.facebook.darts.SignalConfig", oir, 9);
        c2woA0p.A00("event");
        c2woA0p.A00("window");
        c2woA0p.A00("aggregation");
        c2woA0p.A01("min_value");
        c2woA0p.A01("head");
        c2woA0p.A01("tail");
        c2woA0p.A01("ac");
        c2woA0p.A01("last_n");
        c2woA0p.A01("requests");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = SignalConfig.A09;
        EventIdSerializer eventIdSerializer = EventIdSerializer.A00;
        C5IY c5iy = C5IY.A01;
        C5IV c5iv = C5IV.A01;
        C47R c47rA00 = AbstractC53297QAy.A00(C55085RZy.A00);
        OIH oih = OIH.A01;
        return new C47R[]{eventIdSerializer, c5iy, c5iv, c47rA00, oih, oih, oih, AbstractC53297QAy.A00(oih), c47rArr[8]};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = SignalConfig.A09;
        List list = null;
        Integer num = null;
        Float f = null;
        EventId eventId = null;
        String strAND = null;
        long jAN4 = 0;
        int iAN0 = 0;
        int iAN02 = 0;
        int iAN03 = 0;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    if (7 != (i & 7)) {
                        AbstractC33497Fqa.A00(serialDescriptor, i, 7);
                        throw C0RU.createAndThrow();
                    }
                    SignalConfig signalConfig = new SignalConfig();
                    signalConfig.A04 = eventId;
                    signalConfig.A03 = jAN4;
                    signalConfig.A07 = strAND;
                    if ((i & 8) == 0) {
                        signalConfig.A05 = null;
                    } else {
                        signalConfig.A05 = f;
                    }
                    if ((i & 16) == 0) {
                        signalConfig.A01 = 0;
                    } else {
                        signalConfig.A01 = iAN03;
                    }
                    if ((i & 32) == 0) {
                        signalConfig.A02 = 0;
                    } else {
                        signalConfig.A02 = iAN02;
                    }
                    if ((i & 64) == 0) {
                        signalConfig.A00 = 0;
                    } else {
                        signalConfig.A00 = iAN0;
                    }
                    if ((i & 128) == 0) {
                        signalConfig.A06 = null;
                    } else {
                        signalConfig.A06 = num;
                    }
                    if ((i & 256) == 0) {
                        list = C17700kr.A00;
                    }
                    signalConfig.A08 = list;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return signalConfig;
                case 0:
                    eventId = (EventId) interfaceC56098RvoABN.AN8(EventIdSerializer.A00, serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    jAN4 = interfaceC56098RvoABN.AN4(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    strAND = interfaceC56098RvoABN.AND(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    f = (Float) interfaceC56098RvoABN.AN6(C55085RZy.A00, serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    iAN03 = interfaceC56098RvoABN.AN0(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    iAN02 = interfaceC56098RvoABN.AN0(serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 6);
                    i |= 64;
                    break;
                case 7:
                    num = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 7);
                    i |= 128;
                    break;
                case 8:
                    list = (List) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 8);
                    i |= 256;
                    break;
                default:
                    throw C36256HLg.A00(iAMp);
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        SignalConfig signalConfig = (SignalConfig) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, signalConfig);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = SignalConfig.A09;
        oz0ABO.AR6(signalConfig.A04, EventIdSerializer.A00, serialDescriptor, 0);
        oz0ABO.AR3(serialDescriptor, zA0Q ? 1 : 0, signalConfig.A03);
        oz0ABO.ARA(signalConfig.A07, serialDescriptor, 2);
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || signalConfig.A05 != null) {
            oz0ABO.AR5(signalConfig.A05, C55085RZy.A00, serialDescriptor, 3);
        }
        if (zD7h || signalConfig.A01 != 0) {
            oz0ABO.AR1(serialDescriptor, 4, signalConfig.A01);
        }
        if (zD7h || signalConfig.A02 != 0) {
            oz0ABO.AR1(serialDescriptor, 5, signalConfig.A02);
        }
        if (zD7h || signalConfig.A00 != 0) {
            oz0ABO.AR1(serialDescriptor, 6, signalConfig.A00);
        }
        if (zD7h || signalConfig.A06 != null) {
            oz0ABO.AR5(signalConfig.A06, OIH.A01, serialDescriptor, 7);
        }
        if (zD7h || !C24750yX.areEqual(signalConfig.A08, C17700kr.A00)) {
            oz0ABO.AR6(signalConfig.A08, c47rArr[8], serialDescriptor, 8);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
