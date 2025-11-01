package p000X;

import java.util.Map;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.HHb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final /* synthetic */ class C36162HHb implements C44E {
    public static final C36162HHb A00;
    public static final SerialDescriptor A01;

    static {
        C36162HHb c36162HHb = new C36162HHb();
        A00 = c36162HHb;
        C2WO c2woA0p = ECJ.A0p("com.facebook.payments.p2m.messenger.plugins.payment.ctahandler.onlinepayment.P2mOnlinePaymentXMAHandler.ActionContentBlob", c36162HHb, 1);
        c2woA0p.A02("extra_data", true);
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{AbstractC53297QAy.A00(C31764EsE.A01[0])};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = C31764EsE.A01;
        Map map = null;
        boolean z = false;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                C31764EsE c31764EsE = new C31764EsE();
                if (!z || !true) {
                    c31764EsE.A00 = null;
                } else {
                    c31764EsE.A00 = map;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c31764EsE;
            }
            if (iAMp != 0) {
                throw C36256HLg.A00(iAMp);
            }
            map = (Map) interfaceC56098RvoABN.AN6(c47rArr[0], serialDescriptor, 0);
            z = true;
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        C31764EsE c31764EsE = (C31764EsE) obj;
        C24750yX.A0I(encoder, c31764EsE);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = C31764EsE.A01;
        if (oz0ABO.D7h() || c31764EsE.A00 != null) {
            oz0ABO.AR5(c31764EsE.A00, c47rArr[0], serialDescriptor, 0);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
