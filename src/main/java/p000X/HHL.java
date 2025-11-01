package p000X;

import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes7.dex */
public final /* synthetic */ class HHL implements C44E {
    public static final HHL A00;
    public static final SerialDescriptor A01;

    static {
        HHL hhl = new HHL();
        A00 = hhl;
        C2WO c2woA0p = ECJ.A0p("com.facebook.messaging.leadgen.plugins.xmactas.filledinthreadformssuccess.FilledInThreadFormSuccessCtaHandler.InThreadFormActionContentBlob", hhl, 3);
        c2woA0p.A01("form_id");
        c2woA0p.A01("form_response_id");
        c2woA0p.A01("thread_ad_id");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        return new C47R[]{AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strA0k = null;
        String strA0k2 = null;
        String strA0k3 = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                C194909Hf c194909Hf = new C194909Hf();
                if ((i & 1) == 0) {
                    c194909Hf.A00 = null;
                } else {
                    c194909Hf.A00 = strA0k;
                }
                if ((i & 2) == 0) {
                    c194909Hf.A01 = null;
                } else {
                    c194909Hf.A01 = strA0k2;
                }
                if ((i & 4) == 0) {
                    c194909Hf.A02 = null;
                } else {
                    c194909Hf.A02 = strA0k3;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c194909Hf;
            }
            if (iAMp == 0) {
                strA0k = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strA0k2 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 1);
                i |= 2;
            } else {
                if (iAMp != 2) {
                    throw C36256HLg.A00(iAMp);
                }
                strA0k3 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 2);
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
        C194909Hf c194909Hf = (C194909Hf) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, c194909Hf);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || c194909Hf.A00 != null) {
            oz0ABO.AR5(c194909Hf.A00, C5IV.A01, serialDescriptor, 0);
        }
        if (zD7h || c194909Hf.A01 != null) {
            oz0ABO.AR5(c194909Hf.A01, C5IV.A01, serialDescriptor, zA0Q ? 1 : 0);
        }
        if (zD7h || c194909Hf.A02 != null) {
            oz0ABO.AR5(c194909Hf.A02, C5IV.A01, serialDescriptor, 2);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
