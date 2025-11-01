package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.pushlite.model.PushInfraMetaData;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.5ID, reason: invalid class name */
/* loaded from: classes4.dex */
public final /* synthetic */ class C5ID implements C44E {
    public static final C5ID A00;
    public static final SerialDescriptor A01;

    static {
        C5ID c5id = new C5ID();
        A00 = c5id;
        C2WO c2wo = new C2WO("com.facebook.pushlite.model.PushInfraMetaData", c5id, 16);
        c2wo.A02(OG9.__redex_internal_original_name, true);
        c2wo.A02("ui", true);
        c2wo.A02("pjid", true);
        c2wo.A02("hcs", true);
        c2wo.A02("hek", true);
        c2wo.A02("hki", true);
        c2wo.A02("tid", true);
        c2wo.A02("nid", true);
        c2wo.A02("ca", true);
        c2wo.A02("mit", true);
        c2wo.A02("iad", true);
        c2wo.A02("t", true);
        c2wo.A02("sid", true);
        c2wo.A02("d", true);
        c2wo.A02("u", true);
        c2wo.A02("nt", true);
        A01 = c2wo;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        C47R c47rA00 = AbstractC53297QAy.A00(c5iv);
        C5IY c5iy = C5IY.A01;
        return new C47R[]{c47rA00, AbstractC53297QAy.A00(c5iy), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iy), AbstractC53297QAy.A00(c5iy), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iy), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iy), AbstractC53297QAy.A00(c5iv)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String str = null;
        Long l = null;
        Long l2 = null;
        String str2 = null;
        Long l3 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        Long l4 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        Long l5 = null;
        String str11 = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    return new PushInfraMetaData(l5, l3, l4, l2, l, str10, str11, str8, str7, str5, str6, str4, str3, str2, str, str9, i);
                case 0:
                    str10 = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    l5 = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    str11 = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    str8 = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    str7 = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    str5 = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    str6 = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 6);
                    i |= 64;
                    break;
                case 7:
                    str4 = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 7);
                    i |= 128;
                    break;
                case 8:
                    str3 = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 8);
                    i |= 256;
                    break;
                case 9:
                    l3 = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 9);
                    i |= 512;
                    break;
                case 10:
                    l4 = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 10);
                    i |= 1024;
                    break;
                case 11:
                    str2 = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 11);
                    i |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                    break;
                case 12:
                    l2 = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 12);
                    i |= 4096;
                    break;
                case 13:
                    str = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 13);
                    i |= Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                    break;
                case 14:
                    l = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 14);
                    i |= Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
                    break;
                case 15:
                    str9 = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 15);
                    i |= Constants.LOAD_RESULT_PGO;
                    break;
                default:
                    throw new C36256HLg(iAMp);
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        PushInfraMetaData pushInfraMetaData = (PushInfraMetaData) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, pushInfraMetaData);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C5I4 c5i4 = PushInfraMetaData.A0G;
        boolean z = ((C111135Iz) oz0ABO).A04.A09;
        if (z || pushInfraMetaData.A0B != null) {
            oz0ABO.AR5(pushInfraMetaData.A0B, C5IV.A01, serialDescriptor, 0);
        }
        if (z || pushInfraMetaData.A03 != null) {
            oz0ABO.AR5(pushInfraMetaData.A03, C5IY.A01, serialDescriptor, zA0Q ? 1 : 0);
        }
        if (z || pushInfraMetaData.A0E != null) {
            oz0ABO.AR5(pushInfraMetaData.A0E, C5IV.A01, serialDescriptor, 2);
        }
        if (z || pushInfraMetaData.A06 != null) {
            oz0ABO.AR5(pushInfraMetaData.A06, C5IV.A01, serialDescriptor, 3);
        }
        if (z || pushInfraMetaData.A07 != null) {
            oz0ABO.AR5(pushInfraMetaData.A07, C5IV.A01, serialDescriptor, 4);
        }
        if (z || pushInfraMetaData.A08 != null) {
            oz0ABO.AR5(pushInfraMetaData.A08, C5IV.A01, serialDescriptor, 5);
        }
        if (z || pushInfraMetaData.A0F != null) {
            oz0ABO.AR5(pushInfraMetaData.A0F, C5IV.A01, serialDescriptor, 6);
        }
        if (z || pushInfraMetaData.A0D != null) {
            oz0ABO.AR5(pushInfraMetaData.A0D, C5IV.A01, serialDescriptor, 7);
        }
        if (z || pushInfraMetaData.A05 != null) {
            oz0ABO.AR5(pushInfraMetaData.A05, C5IV.A01, serialDescriptor, 8);
        }
        if (z || pushInfraMetaData.A02 != null) {
            oz0ABO.AR5(pushInfraMetaData.A02, C5IY.A01, serialDescriptor, 9);
        }
        if (z || pushInfraMetaData.A00 != null) {
            oz0ABO.AR5(pushInfraMetaData.A00, C5IY.A01, serialDescriptor, 10);
        }
        if (z || pushInfraMetaData.A0A != null) {
            oz0ABO.AR5(pushInfraMetaData.A0A, C5IV.A01, serialDescriptor, 11);
        }
        if (z || pushInfraMetaData.A01 != null) {
            oz0ABO.AR5(pushInfraMetaData.A01, C5IY.A01, serialDescriptor, 12);
        }
        if (z || pushInfraMetaData.A09 != null) {
            oz0ABO.AR5(pushInfraMetaData.A09, C5IV.A01, serialDescriptor, 13);
        }
        if (z || pushInfraMetaData.A04 != null) {
            oz0ABO.AR5(pushInfraMetaData.A04, C5IY.A01, serialDescriptor, 14);
        }
        if (z || pushInfraMetaData.A0C != null) {
            oz0ABO.AR5(pushInfraMetaData.A0C, C5IV.A01, serialDescriptor, 15);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
