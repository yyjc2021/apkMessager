package p000X;

import com.facebook.messaging.highlightstab.model.HighlightsGenAiContent;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes7.dex */
public final /* synthetic */ class HHF implements C44E {
    public static final HHF A00;
    public static final SerialDescriptor A01;

    static {
        HHF hhf = new HHF();
        A00 = hhf;
        C2WO c2woA0p = ECJ.A0p("com.facebook.messaging.highlightstab.model.HighlightsGenAiContent", hhf, 5);
        c2woA0p.A00("genAiContentId");
        c2woA0p.A00("contentId");
        c2woA0p.A00("tone");
        c2woA0p.A00("responseText");
        c2woA0p.A00("useCase");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        OIH oih = OIH.A01;
        return new C47R[]{c5iv, c5iv, oih, c5iv, oih};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        String strAND2 = null;
        String strAND3 = null;
        int iAN0 = 0;
        int iAN02 = 0;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (31 != (i & 31)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 31);
                    throw C0RU.createAndThrow();
                }
                HighlightsGenAiContent highlightsGenAiContent = new HighlightsGenAiContent();
                highlightsGenAiContent.A03 = strAND;
                highlightsGenAiContent.A02 = strAND3;
                highlightsGenAiContent.A00 = iAN02;
                highlightsGenAiContent.A04 = strAND2;
                highlightsGenAiContent.A01 = iAN0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return highlightsGenAiContent;
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strAND3 = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                i |= 2;
            } else if (iAMp == 2) {
                iAN02 = interfaceC56098RvoABN.AN0(serialDescriptor, 2);
                i |= 4;
            } else if (iAMp == 3) {
                strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 3);
                i |= 8;
            } else {
                if (iAMp != 4) {
                    throw C36256HLg.A00(iAMp);
                }
                iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 4);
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
        HighlightsGenAiContent highlightsGenAiContent = (HighlightsGenAiContent) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, highlightsGenAiContent);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.ARA(highlightsGenAiContent.A03, serialDescriptor, 0);
        oz0ABO.ARA(highlightsGenAiContent.A02, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.AR1(serialDescriptor, 2, highlightsGenAiContent.A00);
        oz0ABO.ARA(highlightsGenAiContent.A04, serialDescriptor, 3);
        oz0ABO.AR1(serialDescriptor, 4, highlightsGenAiContent.A01);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
