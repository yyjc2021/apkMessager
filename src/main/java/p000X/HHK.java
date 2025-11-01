package p000X;

import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes7.dex */
public final /* synthetic */ class HHK implements C44E {
    public static final HHK A00;
    public static final SerialDescriptor A01;

    static {
        HHK hhk = new HHK();
        A00 = hhk;
        C2WO c2woA0p = ECJ.A0p("com.facebook.messaging.inbox.tab.fbtoolbarbutton.gating.FbToolBarButtonBadgingGating.XUniverseExperiment", hhk, 1);
        c2woA0p.A00("enabled");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{AbstractC53297QAy.A00(C55081RZu.A01)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        Boolean bool = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (1 != (i & 1)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 1);
                    throw C0RU.createAndThrow();
                }
                C31758Es5 c31758Es5 = new C31758Es5();
                c31758Es5.A00 = bool;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c31758Es5;
            }
            if (iAMp != 0) {
                throw C36256HLg.A00(iAMp);
            }
            bool = (Boolean) interfaceC56098RvoABN.AN6(C55081RZu.A01, serialDescriptor, 0);
            i = 1;
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        C31758Es5 c31758Es5 = (C31758Es5) obj;
        C24750yX.A0I(encoder, c31758Es5);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.AR5(c31758Es5.A00, C55081RZu.A01, serialDescriptor, 0);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
