package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.messaging.highlightstab.model.HighlightsImmersiveMessageContent;
import java.util.List;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes7.dex */
public final /* synthetic */ class HHG implements C44E {
    public static final HHG A00;
    public static final SerialDescriptor A01;

    static {
        HHG hhg = new HHG();
        A00 = hhg;
        C2WO c2woA0p = ECJ.A0p("com.facebook.messaging.highlightstab.model.HighlightsImmersiveMessageContent", hhg, 12);
        ECL.A0O("messageId", c2woA0p);
        c2woA0p.A00("rankingScore");
        c2woA0p.A00("reactionList");
        c2woA0p.A00("xmaAttachmentList");
        c2woA0p.A00("mediaAttachmentList");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = HighlightsImmersiveMessageContent.A0C;
        C5IV c5iv = C5IV.A01;
        C47R c47rA00 = AbstractC53297QAy.A00(c5iv);
        C5IY c5iy = C5IY.A01;
        return new C47R[]{c47rA00, c5iy, AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), c5iy, AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), C55081RZu.A01, AbstractC53297QAy.A00(C55084RZx.A00), c47rArr[9], c47rArr[10], c47rArr[11]};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = HighlightsImmersiveMessageContent.A0C;
        int i = 0;
        List list = null;
        List list2 = null;
        Double d = null;
        String strA0j = null;
        List list3 = null;
        String strA0j2 = null;
        String strA0j3 = null;
        String strA0j4 = null;
        String strA0j5 = null;
        long jAN4 = 0;
        long jAN42 = 0;
        boolean zAMi = false;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    if (4095 != (i & 4095)) {
                        AbstractC33497Fqa.A00(serialDescriptor, i, 4095);
                        throw C0RU.createAndThrow();
                    }
                    HighlightsImmersiveMessageContent highlightsImmersiveMessageContent = new HighlightsImmersiveMessageContent();
                    highlightsImmersiveMessageContent.A05 = strA0j5;
                    highlightsImmersiveMessageContent.A01 = jAN4;
                    highlightsImmersiveMessageContent.A03 = strA0j4;
                    highlightsImmersiveMessageContent.A04 = strA0j3;
                    highlightsImmersiveMessageContent.A00 = jAN42;
                    highlightsImmersiveMessageContent.A06 = strA0j;
                    highlightsImmersiveMessageContent.A07 = strA0j2;
                    highlightsImmersiveMessageContent.A0B = zAMi;
                    highlightsImmersiveMessageContent.A02 = d;
                    highlightsImmersiveMessageContent.A09 = list2;
                    highlightsImmersiveMessageContent.A0A = list;
                    highlightsImmersiveMessageContent.A08 = list3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return highlightsImmersiveMessageContent;
                case 0:
                    strA0j5 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 0);
                    i |= 1;
                    break;
                case 1:
                    jAN4 = interfaceC56098RvoABN.AN4(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    strA0j4 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 2);
                    i |= 4;
                    break;
                case 3:
                    strA0j3 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 3);
                    i |= 8;
                    break;
                case 4:
                    jAN42 = interfaceC56098RvoABN.AN4(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    strA0j = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 5);
                    i |= 32;
                    break;
                case 6:
                    strA0j2 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 6);
                    i |= 64;
                    break;
                case 7:
                    zAMi = interfaceC56098RvoABN.AMi(serialDescriptor, 7);
                    i |= 128;
                    break;
                case 8:
                    d = (Double) interfaceC56098RvoABN.AN6(C55084RZx.A00, serialDescriptor, 8);
                    i |= 256;
                    break;
                case 9:
                    list2 = (List) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 9);
                    i |= 512;
                    break;
                case 10:
                    list = (List) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 10);
                    i |= 1024;
                    break;
                case 11:
                    list3 = (List) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 11);
                    i |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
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
        HighlightsImmersiveMessageContent highlightsImmersiveMessageContent = (HighlightsImmersiveMessageContent) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, highlightsImmersiveMessageContent);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = HighlightsImmersiveMessageContent.A0C;
        C5IV c5iv = C5IV.A01;
        oz0ABO.AR5(highlightsImmersiveMessageContent.A05, c5iv, serialDescriptor, 0);
        oz0ABO.AR3(serialDescriptor, zA0Q ? 1 : 0, highlightsImmersiveMessageContent.A01);
        oz0ABO.AR5(highlightsImmersiveMessageContent.A03, c5iv, serialDescriptor, 2);
        oz0ABO.AR5(highlightsImmersiveMessageContent.A04, c5iv, serialDescriptor, 3);
        oz0ABO.AR3(serialDescriptor, 4, highlightsImmersiveMessageContent.A00);
        oz0ABO.AR5(highlightsImmersiveMessageContent.A06, c5iv, serialDescriptor, 5);
        oz0ABO.AR5(highlightsImmersiveMessageContent.A07, c5iv, serialDescriptor, 6);
        oz0ABO.AQs(serialDescriptor, 7, highlightsImmersiveMessageContent.A0B);
        oz0ABO.AR5(highlightsImmersiveMessageContent.A02, C55084RZx.A00, serialDescriptor, 8);
        oz0ABO.AR6(highlightsImmersiveMessageContent.A09, c47rArr[9], serialDescriptor, 9);
        oz0ABO.AR6(highlightsImmersiveMessageContent.A0A, c47rArr[10], serialDescriptor, 10);
        oz0ABO.AR6(highlightsImmersiveMessageContent.A08, c47rArr[11], serialDescriptor, 11);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
