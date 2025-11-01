package p000X;

import com.facebook.common.time.RealtimeSinceBootClock;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import libraries.zero.time.MillisecsSinceBoot;
import libraries.zero.time.MillisecsSinceBootSerializer;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OJK implements C44E {
    public static final SerialDescriptor A00;
    public static final OJK A01;

    static {
        OJK ojk = new OJK();
        A01 = ojk;
        C2WO c2woA0p = ECJ.A0p("X.N37", ojk, 3);
        c2woA0p.A00("n");
        c2woA0p.A00("c");
        c2woA0p.A01("t");
        A00 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{C5IV.A01, OIH.A01, MillisecsSinceBootSerializer.A00};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A00;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        MillisecsSinceBoot millisecsSinceBoot = null;
        int iAN0 = 0;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (3 != (i & 3)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 3);
                    throw C0RU.createAndThrow();
                }
                N37 n37 = new N37();
                n37.A01 = strAND;
                n37.A00 = iAN0;
                if ((i & 4) == 0) {
                    long jNow = RealtimeSinceBootClock.A00.now();
                    millisecsSinceBoot = new MillisecsSinceBoot();
                    millisecsSinceBoot.A00 = jNow;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                n37.A02 = millisecsSinceBoot;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return n37;
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 1);
                i |= 2;
            } else {
                if (iAMp != 2) {
                    throw C36256HLg.A00(iAMp);
                }
                millisecsSinceBoot = (MillisecsSinceBoot) interfaceC56098RvoABN.AN8(MillisecsSinceBootSerializer.A00, serialDescriptor, 2);
                i |= 4;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A00;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        N37 n37 = (N37) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, n37);
        SerialDescriptor serialDescriptor = A00;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.ARA(n37.A01, serialDescriptor, 0);
        oz0ABO.AR1(serialDescriptor, zA0Q ? 1 : 0, n37.A00);
        oz0ABO.AR6(n37.A02, MillisecsSinceBootSerializer.A00, serialDescriptor, 2);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
