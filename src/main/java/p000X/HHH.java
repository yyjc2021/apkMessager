package p000X;

import com.facebook.messaging.highlightstab.model.HighlightsMemberContent;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes7.dex */
public final /* synthetic */ class HHH implements C44E {
    public static final HHH A00;
    public static final SerialDescriptor A01;

    static {
        HHH hhh = new HHH();
        A00 = hhh;
        C2WO c2woA0p = ECJ.A0p("com.facebook.messaging.highlightstab.model.HighlightsMemberContent", hhh, 10);
        c2woA0p.A00("contentId");
        c2woA0p.A00("userId");
        c2woA0p.A00("profilePictureUrl");
        c2woA0p.A00("profilePictureFallbackUrl");
        c2woA0p.A00("profilePictureUrlExpirationTimestampMs");
        c2woA0p.A00("name");
        c2woA0p.A00("shortName");
        c2woA0p.A00("socialContext");
        c2woA0p.A00("age");
        c2woA0p.A00("friendshipStatus");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        C5IY c5iy = C5IY.A01;
        C47R c47rA00 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA002 = AbstractC53297QAy.A00(c5iy);
        C47R c47rA003 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA004 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA005 = AbstractC53297QAy.A00(c5iv);
        OIH oih = OIH.A01;
        return new C47R[]{c5iv, c5iy, c5iv, c47rA00, c47rA002, c47rA003, c47rA004, c47rA005, AbstractC53297QAy.A00(oih), AbstractC53297QAy.A00(oih)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        Integer num = null;
        String strA0j = null;
        Integer num2 = null;
        String strA0j2 = null;
        String strA0j3 = null;
        Long l = null;
        long jAN4 = 0;
        int i = 0;
        String strAND2 = null;
        String strA0j4 = null;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    if (1023 != (i & 1023)) {
                        AbstractC33497Fqa.A00(serialDescriptor, i, 1023);
                        throw C0RU.createAndThrow();
                    }
                    HighlightsMemberContent highlightsMemberContent = new HighlightsMemberContent();
                    highlightsMemberContent.A04 = strAND;
                    highlightsMemberContent.A00 = jAN4;
                    highlightsMemberContent.A07 = strAND2;
                    highlightsMemberContent.A06 = strA0j4;
                    highlightsMemberContent.A03 = l;
                    highlightsMemberContent.A05 = strA0j3;
                    highlightsMemberContent.A08 = strA0j2;
                    highlightsMemberContent.A09 = strA0j;
                    highlightsMemberContent.A01 = num2;
                    highlightsMemberContent.A02 = num;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return highlightsMemberContent;
                case 0:
                    strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    jAN4 = interfaceC56098RvoABN.AN4(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    strA0j4 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 3);
                    i |= 8;
                    break;
                case 4:
                    l = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    strA0j3 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 5);
                    i |= 32;
                    break;
                case 6:
                    strA0j2 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 6);
                    i |= 64;
                    break;
                case 7:
                    strA0j = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 7);
                    i |= 128;
                    break;
                case 8:
                    num2 = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 8);
                    i |= 256;
                    break;
                case 9:
                    num = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 9);
                    i |= 512;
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
        HighlightsMemberContent highlightsMemberContent = (HighlightsMemberContent) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, highlightsMemberContent);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.ARA(highlightsMemberContent.A04, serialDescriptor, 0);
        oz0ABO.AR3(serialDescriptor, zA0Q ? 1 : 0, highlightsMemberContent.A00);
        oz0ABO.ARA(highlightsMemberContent.A07, serialDescriptor, 2);
        C5IV c5iv = C5IV.A01;
        oz0ABO.AR5(highlightsMemberContent.A06, c5iv, serialDescriptor, 3);
        oz0ABO.AR5(highlightsMemberContent.A03, C5IY.A01, serialDescriptor, 4);
        oz0ABO.AR5(highlightsMemberContent.A05, c5iv, serialDescriptor, 5);
        oz0ABO.AR5(highlightsMemberContent.A08, c5iv, serialDescriptor, 6);
        oz0ABO.AR5(highlightsMemberContent.A09, c5iv, serialDescriptor, 7);
        OIH oih = OIH.A01;
        oz0ABO.AR5(highlightsMemberContent.A01, oih, serialDescriptor, 8);
        oz0ABO.AR5(highlightsMemberContent.A02, oih, serialDescriptor, 9);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
