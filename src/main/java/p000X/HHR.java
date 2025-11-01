package p000X;

import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchiveReaction;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes7.dex */
public final /* synthetic */ class HHR implements C44E {
    public static final HHR A00;
    public static final SerialDescriptor A01;

    static {
        HHR hhr = new HHR();
        A00 = hhr;
        C2WO c2woA1J = ECK.A1J("com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchiveReaction", hhr, 2);
        c2woA1J.A00("reaction");
        A01 = c2woA1J;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, c5iv};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        String strAND2 = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (3 != (i & 3)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 3);
                    throw C0RU.createAndThrow();
                }
                MsgrQuicksnapArchiveReaction msgrQuicksnapArchiveReaction = new MsgrQuicksnapArchiveReaction();
                msgrQuicksnapArchiveReaction.A00 = strAND;
                msgrQuicksnapArchiveReaction.A01 = strAND2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return msgrQuicksnapArchiveReaction;
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else {
                if (iAMp != 1) {
                    throw C36256HLg.A00(iAMp);
                }
                strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                i |= 2;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        MsgrQuicksnapArchiveReaction msgrQuicksnapArchiveReaction = (MsgrQuicksnapArchiveReaction) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, msgrQuicksnapArchiveReaction);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.ARA(msgrQuicksnapArchiveReaction.A00, serialDescriptor, 0);
        oz0ABO.ARA(msgrQuicksnapArchiveReaction.A01, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
