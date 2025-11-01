package p000X;

import com.facebook.browser.lite.crossapp.AttentionLeverBudget;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes7.dex */
public final /* synthetic */ class HH9 implements C44E {
    public static final HH9 A00;
    public static final SerialDescriptor A01;

    static {
        HH9 hh9 = new HH9();
        A00 = hh9;
        C2WO c2woA0p = ECJ.A0p("com.facebook.browser.lite.crossapp.AttentionLeverBudget", hh9, 3);
        c2woA0p.A00("lever_type");
        c2woA0p.A00("extension");
        c2woA0p.A00("value");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, c5iv, OIH.A01};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        String strAND2 = null;
        int iAN0 = 0;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (7 != (i & 7)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 7);
                    throw C0RU.createAndThrow();
                }
                AttentionLeverBudget attentionLeverBudget = new AttentionLeverBudget();
                attentionLeverBudget.A02 = strAND;
                attentionLeverBudget.A01 = strAND2;
                attentionLeverBudget.A00 = iAN0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return attentionLeverBudget;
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
                iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 2);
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
        AttentionLeverBudget attentionLeverBudget = (AttentionLeverBudget) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, attentionLeverBudget);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.ARA(attentionLeverBudget.A02, serialDescriptor, 0);
        oz0ABO.ARA(attentionLeverBudget.A01, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.AR1(serialDescriptor, 2, attentionLeverBudget.A00);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
