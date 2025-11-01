package p000X;

import com.facebook.neko.directinstall.digitalturbine.DTApplication;
import com.facebook.neko.directinstall.digitalturbine.DTTaskInfo;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.OIb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class C50241OIb implements C44E {
    public static final C50241OIb A00;
    public static final SerialDescriptor A01;

    static {
        C50241OIb c50241OIb = new C50241OIb();
        A00 = c50241OIb;
        C2WO c2woA0p = ECJ.A0p("com.facebook.neko.directinstall.digitalturbine.DTTaskInfo", c50241OIb, 5);
        c2woA0p.A00("taskId");
        c2woA0p.A00("status");
        c2woA0p.A01("application");
        c2woA0p.A01("progressValue");
        c2woA0p.A01("partnerMetadata");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, OIH.A01, AbstractC53297QAy.A00(OIU.A00), AbstractC53297QAy.A00(C55084RZx.A00), AbstractC53297QAy.A00(c5iv)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        DTApplication dTApplication = null;
        Double d = null;
        String strA0k = null;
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
                DTTaskInfo dTTaskInfo = new DTTaskInfo();
                dTTaskInfo.A04 = strAND;
                dTTaskInfo.A00 = iAN0;
                if ((i & 4) != 0) {
                    dTTaskInfo.A01 = dTApplication;
                }
                if ((i & 8) != 0) {
                    dTTaskInfo.A02 = d;
                }
                if ((i & 16) != 0) {
                    dTTaskInfo.A03 = strA0k;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return dTTaskInfo;
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 1);
                i |= 2;
            } else if (iAMp == 2) {
                dTApplication = (DTApplication) interfaceC56098RvoABN.AN6(OIU.A00, serialDescriptor, 2);
                i |= 4;
            } else if (iAMp == 3) {
                d = (Double) interfaceC56098RvoABN.AN6(C55084RZx.A00, serialDescriptor, 3);
                i |= 8;
            } else {
                if (iAMp != 4) {
                    throw C36256HLg.A00(iAMp);
                }
                strA0k = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 4);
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
        DTTaskInfo dTTaskInfo = (DTTaskInfo) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, dTTaskInfo);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.ARA(dTTaskInfo.A04, serialDescriptor, 0);
        oz0ABO.AR1(serialDescriptor, zA0Q ? 1 : 0, dTTaskInfo.A00);
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || dTTaskInfo.A01 != null) {
            oz0ABO.AR5(dTTaskInfo.A01, OIU.A00, serialDescriptor, 2);
        }
        if (zD7h || dTTaskInfo.A02 != null) {
            oz0ABO.AR5(dTTaskInfo.A02, C55084RZx.A00, serialDescriptor, 3);
        }
        if (zD7h || dTTaskInfo.A03 != null) {
            oz0ABO.AR5(dTTaskInfo.A03, C5IV.A01, serialDescriptor, 4);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
