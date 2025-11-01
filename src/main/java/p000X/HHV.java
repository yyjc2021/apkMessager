package p000X;

import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapMedia;
import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.style.layers.Property;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes7.dex */
public final /* synthetic */ class HHV implements C44E {
    public static final HHV A00;
    public static final SerialDescriptor A01;

    static {
        HHV hhv = new HHV();
        A00 = hhv;
        C2WO c2woA1J = ECK.A1J("com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapMedia", hhv, 4);
        c2woA1J.A00(TraceFieldType.Uri);
        c2woA1J.A00(Property.ICON_TEXT_FIT_WIDTH);
        c2woA1J.A00(Property.ICON_TEXT_FIT_HEIGHT);
        A01 = c2woA1J;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        C47R c47rA00 = AbstractC53297QAy.A00(c5iv);
        OIH oih = OIH.A01;
        return new C47R[]{c47rA00, c5iv, oih, oih};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strA0k = null;
        String strAND = null;
        int iAN0 = 0;
        int iAN02 = 0;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (15 != (i & 15)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 15);
                    throw C0RU.createAndThrow();
                }
                MsgrQuicksnapMedia msgrQuicksnapMedia = new MsgrQuicksnapMedia();
                msgrQuicksnapMedia.A02 = strA0k;
                msgrQuicksnapMedia.A03 = strAND;
                msgrQuicksnapMedia.A01 = iAN02;
                msgrQuicksnapMedia.A00 = iAN0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return msgrQuicksnapMedia;
            }
            if (iAMp == 0) {
                strA0k = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                i |= 2;
            } else if (iAMp == 2) {
                iAN02 = interfaceC56098RvoABN.AN0(serialDescriptor, 2);
                i |= 4;
            } else {
                if (iAMp != 3) {
                    throw C36256HLg.A00(iAMp);
                }
                iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 3);
                i |= 8;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        MsgrQuicksnapMedia msgrQuicksnapMedia = (MsgrQuicksnapMedia) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, msgrQuicksnapMedia);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.AR5(msgrQuicksnapMedia.A02, C5IV.A01, serialDescriptor, 0);
        oz0ABO.ARA(msgrQuicksnapMedia.A03, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.AR1(serialDescriptor, 2, msgrQuicksnapMedia.A01);
        oz0ABO.AR1(serialDescriptor, 3, msgrQuicksnapMedia.A00);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
