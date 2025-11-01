package p000X;

import java.util.Map;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes7.dex */
public final /* synthetic */ class HHZ implements C44E {
    public static final HHZ A00;
    public static final SerialDescriptor A01;

    static {
        HHZ hhz = new HHZ();
        A00 = hhz;
        C2WO c2woA0p = ECJ.A0p("com.facebook.payments.p2m.messenger.plugins.payment.ctahandler.bloksasynccontroller.P2mBloksAsyncControllerXmaHandler.ActionContentBlob", hhz, 3);
        c2woA0p.A00("action_type");
        c2woA0p.A00("entry_point");
        c2woA0p.A01("extra_data");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = C31741Erg.A03;
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, c5iv, AbstractC53297QAy.A00(c47rArr[2])};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = C31741Erg.A03;
        String strAND = null;
        String strAND2 = null;
        Map map = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (3 != (i & 3)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 3);
                    throw C0RU.createAndThrow();
                }
                C31741Erg c31741Erg = new C31741Erg();
                c31741Erg.A00 = strAND;
                c31741Erg.A01 = strAND2;
                if ((i & 4) != 0) {
                    c31741Erg.A02 = map;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c31741Erg;
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                i |= 2;
            } else {
                if (iAMp != 2) {
                    throw C36256HLg.A00(iAMp);
                }
                map = (Map) interfaceC56098RvoABN.AN6(c47rArr[2], serialDescriptor, 2);
                i |= 4;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        C31741Erg c31741Erg = (C31741Erg) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, c31741Erg);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = C31741Erg.A03;
        oz0ABO.ARA(c31741Erg.A00, serialDescriptor, 0);
        oz0ABO.ARA(c31741Erg.A01, serialDescriptor, zA0Q ? 1 : 0);
        if (oz0ABO.D7h() || c31741Erg.A02 != null) {
            oz0ABO.AR5(c31741Erg.A02, c47rArr[2], serialDescriptor, 2);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
