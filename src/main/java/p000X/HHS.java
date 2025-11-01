package p000X;

import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudience;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes7.dex */
public final /* synthetic */ class HHS implements C44E {
    public static final HHS A00;
    public static final SerialDescriptor A01;

    static {
        HHS hhs = new HHS();
        A00 = hhs;
        C2WO c2woA1J = ECK.A1J("com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudience", hhs, 6);
        c2woA1J.A00("name");
        c2woA1J.A00("profilePictureUri");
        c2woA1J.A01("isSuggested");
        c2woA1J.A01("shortName");
        c2woA1J.A01("shortOrFullName");
        A01 = c2woA1J;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), C55081RZu.A01, AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strA0j = null;
        String strAND = null;
        String strA0j2 = null;
        String strA0j3 = null;
        String strA0j4 = null;
        boolean zAMi = false;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    if (7 != (i & 7)) {
                        AbstractC33497Fqa.A00(serialDescriptor, i, 7);
                        throw C0RU.createAndThrow();
                    }
                    MsgrQuicksnapAudience msgrQuicksnapAudience = new MsgrQuicksnapAudience();
                    msgrQuicksnapAudience.A00 = strAND;
                    msgrQuicksnapAudience.A01 = strA0j2;
                    msgrQuicksnapAudience.A02 = strA0j3;
                    if ((i & 8) == 0) {
                        zAMi = false;
                    }
                    msgrQuicksnapAudience.A05 = zAMi;
                    if ((i & 16) == 0) {
                        strA0j4 = null;
                        msgrQuicksnapAudience.A03 = null;
                    } else {
                        msgrQuicksnapAudience.A03 = strA0j4;
                    }
                    if ((i & 32) == 0) {
                        if (strA0j4 != null) {
                            strA0j2 = strA0j4;
                        }
                        msgrQuicksnapAudience.A04 = strA0j2;
                    } else {
                        msgrQuicksnapAudience.A04 = strA0j;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return msgrQuicksnapAudience;
                case 0:
                    strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    strA0j2 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 1);
                    i |= 2;
                    break;
                case 2:
                    strA0j3 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 2);
                    i |= 4;
                    break;
                case 3:
                    zAMi = interfaceC56098RvoABN.AMi(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    strA0j4 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 4);
                    i |= 16;
                    break;
                case 5:
                    strA0j = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 5);
                    i |= 32;
                    break;
                default:
                    throw C36256HLg.A00(iAMp);
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0049  */
    @Override // p000X.InterfaceC874545e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        String str;
        MsgrQuicksnapAudience msgrQuicksnapAudience = (MsgrQuicksnapAudience) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, msgrQuicksnapAudience);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.ARA(msgrQuicksnapAudience.A00, serialDescriptor, 0);
        C5IV c5iv = C5IV.A01;
        String str2 = msgrQuicksnapAudience.A01;
        oz0ABO.AR5(str2, c5iv, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.AR5(msgrQuicksnapAudience.A02, c5iv, serialDescriptor, 2);
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || msgrQuicksnapAudience.A05) {
            oz0ABO.AQs(serialDescriptor, 3, msgrQuicksnapAudience.A05);
        }
        if (zD7h || (str = msgrQuicksnapAudience.A03) != null) {
            str = msgrQuicksnapAudience.A03;
            oz0ABO.AR5(str, c5iv, serialDescriptor, 4);
        }
        if (!zD7h) {
            String str3 = msgrQuicksnapAudience.A04;
            if (str == null) {
                str = str2;
            }
            if (!C24750yX.areEqual(str3, str)) {
                oz0ABO.AR5(msgrQuicksnapAudience.A04, c5iv, serialDescriptor, 5);
            }
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
