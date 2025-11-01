package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.messaging.highlightstab.model.HighlightsEventContent;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes7.dex */
public final /* synthetic */ class HHD implements C44E {
    public static final HHD A00;
    public static final SerialDescriptor A01;

    static {
        HHD hhd = new HHD();
        A00 = hhd;
        C2WO c2woA0p = ECJ.A0p("com.facebook.messaging.highlightstab.model.HighlightsEventContent", hhd, 7);
        c2woA0p.A00("eventId");
        c2woA0p.A00("eventName");
        c2woA0p.A00("goingCount");
        c2woA0p.A00("interestedCount");
        c2woA0p.A00("location");
        c2woA0p.A00("eventTimestampMs");
        c2woA0p.A00("description");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        C5IY c5iy = C5IY.A01;
        return new C47R[]{c5iv, c5iv, c5iy, c5iy, AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iy), c5iv};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        Long l = null;
        String strAND2 = null;
        long jAN4 = 0;
        long jAN42 = 0;
        int i = 0;
        String strAND3 = null;
        String strA0j = null;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    if (127 != (i & StringTreeSet.OFFSET_BASE_ENCODING)) {
                        AbstractC33497Fqa.A00(serialDescriptor, i, StringTreeSet.OFFSET_BASE_ENCODING);
                        throw C0RU.createAndThrow();
                    }
                    HighlightsEventContent highlightsEventContent = new HighlightsEventContent();
                    highlightsEventContent.A04 = strAND;
                    highlightsEventContent.A05 = strAND3;
                    highlightsEventContent.A00 = jAN4;
                    highlightsEventContent.A01 = jAN42;
                    highlightsEventContent.A06 = strA0j;
                    highlightsEventContent.A02 = l;
                    highlightsEventContent.A03 = strAND2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return highlightsEventContent;
                case 0:
                    strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    strAND3 = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    jAN4 = interfaceC56098RvoABN.AN4(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    jAN42 = interfaceC56098RvoABN.AN4(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    strA0j = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 4);
                    i |= 16;
                    break;
                case 5:
                    l = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 6);
                    i |= 64;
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
        HighlightsEventContent highlightsEventContent = (HighlightsEventContent) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, highlightsEventContent);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.ARA(highlightsEventContent.A04, serialDescriptor, 0);
        oz0ABO.ARA(highlightsEventContent.A05, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.AR3(serialDescriptor, 2, highlightsEventContent.A00);
        oz0ABO.AR3(serialDescriptor, 3, highlightsEventContent.A01);
        oz0ABO.AR5(highlightsEventContent.A06, C5IV.A01, serialDescriptor, 4);
        oz0ABO.AR5(highlightsEventContent.A02, C5IY.A01, serialDescriptor, 5);
        oz0ABO.ARA(highlightsEventContent.A03, serialDescriptor, 6);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
