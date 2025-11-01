package p000X;

import com.facebook.messaging.highlightstab.model.HighlightsReactionContent;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes7.dex */
public final /* synthetic */ class HHI implements C44E {
    public static final HHI A00;
    public static final SerialDescriptor A01;

    static {
        HHI hhi = new HHI();
        A00 = hhi;
        C2WO c2woA0p = ECJ.A0p("com.facebook.messaging.highlightstab.model.HighlightsReactionContent", hhi, 5);
        c2woA0p.A00("reaction");
        c2woA0p.A00("viewerIsReactor");
        c2woA0p.A00("timestampMs");
        c2woA0p.A00("authorityLevel");
        c2woA0p.A00("count");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        C55081RZu c55081RZu = C55081RZu.A01;
        C5IY c5iy = C5IY.A01;
        return new C47R[]{c5iv, c55081RZu, c5iy, OIH.A01, c5iy};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        long jAN4 = 0;
        long jAN42 = 0;
        int iAN0 = 0;
        int i = 0;
        boolean zAMi = false;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (31 != (i & 31)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 31);
                    throw C0RU.createAndThrow();
                }
                HighlightsReactionContent highlightsReactionContent = new HighlightsReactionContent();
                highlightsReactionContent.A03 = strAND;
                highlightsReactionContent.A04 = zAMi;
                highlightsReactionContent.A02 = jAN4;
                highlightsReactionContent.A00 = iAN0;
                highlightsReactionContent.A01 = jAN42;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return highlightsReactionContent;
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                zAMi = interfaceC56098RvoABN.AMi(serialDescriptor, 1);
                i |= 2;
            } else if (iAMp == 2) {
                jAN4 = interfaceC56098RvoABN.AN4(serialDescriptor, 2);
                i |= 4;
            } else if (iAMp == 3) {
                iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 3);
                i |= 8;
            } else {
                if (iAMp != 4) {
                    throw C36256HLg.A00(iAMp);
                }
                jAN42 = interfaceC56098RvoABN.AN4(serialDescriptor, 4);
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
        HighlightsReactionContent highlightsReactionContent = (HighlightsReactionContent) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, highlightsReactionContent);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.ARA(highlightsReactionContent.A03, serialDescriptor, 0);
        oz0ABO.AQs(serialDescriptor, zA0Q ? 1 : 0, highlightsReactionContent.A04);
        oz0ABO.AR3(serialDescriptor, 2, highlightsReactionContent.A02);
        oz0ABO.AR1(serialDescriptor, 3, highlightsReactionContent.A00);
        oz0ABO.AR3(serialDescriptor, 4, highlightsReactionContent.A01);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
