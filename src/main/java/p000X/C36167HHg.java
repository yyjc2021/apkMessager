package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.mapbox.mapboxsdk.style.layers.Property;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.HHg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final /* synthetic */ class C36167HHg implements C44E {
    public static final C36167HHg A00;
    public static final SerialDescriptor A01;

    static {
        C36167HHg c36167HHg = new C36167HHg();
        A00 = c36167HHg;
        C2WO c2woA0p = ECJ.A0p("com.facebook.presence.note.presentation.models.NotePresentationDecoration.NotePresentationDecorationSerialized", c36167HHg, 14);
        c2woA0p.A01("type");
        c2woA0p.A01("use");
        c2woA0p.A01("anchor_x");
        c2woA0p.A01("anchor_y");
        c2woA0p.A01("offset_x");
        c2woA0p.A01("offset_y");
        c2woA0p.A01("rotation");
        c2woA0p.A01("asset_id");
        c2woA0p.A01(Property.SYMBOL_Z_ORDER_SOURCE);
        c2woA0p.A01(Property.ICON_TEXT_FIT_WIDTH);
        c2woA0p.A01(Property.ICON_TEXT_FIT_HEIGHT);
        c2woA0p.A01("animation_play_count");
        c2woA0p.A01("emoji");
        c2woA0p.A01("font_size");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = C31769EsM.A0E;
        C47R c47rA00 = AbstractC53297QAy.A00(c47rArr[0]);
        C47R c47rA002 = AbstractC53297QAy.A00(c47rArr[1]);
        C55085RZy c55085RZy = C55085RZy.A00;
        C47R c47rA003 = AbstractC53297QAy.A00(c55085RZy);
        C47R c47rA004 = AbstractC53297QAy.A00(c55085RZy);
        C47R c47rA005 = AbstractC53297QAy.A00(c55085RZy);
        C47R c47rA006 = AbstractC53297QAy.A00(c55085RZy);
        C47R c47rA007 = AbstractC53297QAy.A00(c55085RZy);
        C5IV c5iv = C5IV.A01;
        C47R c47rA008 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA009 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA0010 = AbstractC53297QAy.A00(c55085RZy);
        C47R c47rA0011 = AbstractC53297QAy.A00(c55085RZy);
        OIH oih = OIH.A01;
        return new C47R[]{c47rA00, c47rA002, c47rA003, c47rA004, c47rA005, c47rA006, c47rA007, c47rA008, c47rA009, c47rA0010, c47rA0011, AbstractC53297QAy.A00(oih), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(oih)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = C31769EsM.A0E;
        String strA0j = null;
        Integer num = null;
        Integer num2 = null;
        Float f = null;
        String strA0j2 = null;
        String strA0j3 = null;
        Float f2 = null;
        Float f3 = null;
        Float f4 = null;
        Float f5 = null;
        Float f6 = null;
        Float f7 = null;
        EnumC32444FKl enumC32444FKl = null;
        EnumC32445FKm enumC32445FKm = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    C31769EsM c31769EsM = new C31769EsM();
                    if ((i & 1) == 0) {
                        c31769EsM.A00 = null;
                    } else {
                        c31769EsM.A00 = enumC32444FKl;
                    }
                    if ((i & 2) == 0) {
                        c31769EsM.A01 = null;
                    } else {
                        c31769EsM.A01 = enumC32445FKm;
                    }
                    if ((i & 4) == 0) {
                        c31769EsM.A02 = null;
                    } else {
                        c31769EsM.A02 = f7;
                    }
                    if ((i & 8) == 0) {
                        c31769EsM.A03 = null;
                    } else {
                        c31769EsM.A03 = f6;
                    }
                    if ((i & 16) == 0) {
                        c31769EsM.A05 = null;
                    } else {
                        c31769EsM.A05 = f3;
                    }
                    if ((i & 32) == 0) {
                        c31769EsM.A06 = null;
                    } else {
                        c31769EsM.A06 = f5;
                    }
                    if ((i & 64) == 0) {
                        c31769EsM.A07 = null;
                    } else {
                        c31769EsM.A07 = f2;
                    }
                    if ((i & 128) == 0) {
                        c31769EsM.A0B = null;
                    } else {
                        c31769EsM.A0B = strA0j3;
                    }
                    if ((i & 256) == 0) {
                        c31769EsM.A0D = null;
                    } else {
                        c31769EsM.A0D = strA0j2;
                    }
                    if ((i & 512) == 0) {
                        c31769EsM.A08 = null;
                    } else {
                        c31769EsM.A08 = f4;
                    }
                    if ((i & 1024) == 0) {
                        c31769EsM.A04 = null;
                    } else {
                        c31769EsM.A04 = f;
                    }
                    if ((i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) == 0) {
                        c31769EsM.A09 = null;
                    } else {
                        c31769EsM.A09 = num2;
                    }
                    if ((i & 4096) == 0) {
                        c31769EsM.A0C = null;
                    } else {
                        c31769EsM.A0C = strA0j;
                    }
                    if ((i & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) == 0) {
                        c31769EsM.A0A = null;
                    } else {
                        c31769EsM.A0A = num;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c31769EsM;
                case 0:
                    enumC32444FKl = (EnumC32444FKl) interfaceC56098RvoABN.AN6(c47rArr[0], serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    enumC32445FKm = (EnumC32445FKm) interfaceC56098RvoABN.AN6(c47rArr[1], serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    f7 = (Float) interfaceC56098RvoABN.AN6(C55085RZy.A00, serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    f6 = (Float) interfaceC56098RvoABN.AN6(C55085RZy.A00, serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    f3 = (Float) interfaceC56098RvoABN.AN6(C55085RZy.A00, serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    f5 = (Float) interfaceC56098RvoABN.AN6(C55085RZy.A00, serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    f2 = (Float) interfaceC56098RvoABN.AN6(C55085RZy.A00, serialDescriptor, 6);
                    i |= 64;
                    break;
                case 7:
                    strA0j3 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 7);
                    i |= 128;
                    break;
                case 8:
                    strA0j2 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 8);
                    i |= 256;
                    break;
                case 9:
                    f4 = (Float) interfaceC56098RvoABN.AN6(C55085RZy.A00, serialDescriptor, 9);
                    i |= 512;
                    break;
                case 10:
                    f = (Float) interfaceC56098RvoABN.AN6(C55085RZy.A00, serialDescriptor, 10);
                    i |= 1024;
                    break;
                case 11:
                    num2 = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 11);
                    i |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                    break;
                case 12:
                    strA0j = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 12);
                    i |= 4096;
                    break;
                case 13:
                    num = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 13);
                    i |= Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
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

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        C31769EsM c31769EsM = (C31769EsM) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, c31769EsM);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = C31769EsM.A0E;
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || c31769EsM.A00 != null) {
            oz0ABO.AR5(c31769EsM.A00, c47rArr[0], serialDescriptor, 0);
        }
        if (zD7h || c31769EsM.A01 != null) {
            oz0ABO.AR5(c31769EsM.A01, c47rArr[zA0Q ? 1 : 0], serialDescriptor, zA0Q ? 1 : 0);
        }
        if (zD7h || c31769EsM.A02 != null) {
            oz0ABO.AR5(c31769EsM.A02, C55085RZy.A00, serialDescriptor, 2);
        }
        if (zD7h || c31769EsM.A03 != null) {
            oz0ABO.AR5(c31769EsM.A03, C55085RZy.A00, serialDescriptor, 3);
        }
        if (zD7h || c31769EsM.A05 != null) {
            oz0ABO.AR5(c31769EsM.A05, C55085RZy.A00, serialDescriptor, 4);
        }
        if (zD7h || c31769EsM.A06 != null) {
            oz0ABO.AR5(c31769EsM.A06, C55085RZy.A00, serialDescriptor, 5);
        }
        if (zD7h || c31769EsM.A07 != null) {
            oz0ABO.AR5(c31769EsM.A07, C55085RZy.A00, serialDescriptor, 6);
        }
        if (zD7h || c31769EsM.A0B != null) {
            oz0ABO.AR5(c31769EsM.A0B, C5IV.A01, serialDescriptor, 7);
        }
        if (zD7h || c31769EsM.A0D != null) {
            oz0ABO.AR5(c31769EsM.A0D, C5IV.A01, serialDescriptor, 8);
        }
        if (zD7h || c31769EsM.A08 != null) {
            oz0ABO.AR5(c31769EsM.A08, C55085RZy.A00, serialDescriptor, 9);
        }
        if (zD7h || c31769EsM.A04 != null) {
            oz0ABO.AR5(c31769EsM.A04, C55085RZy.A00, serialDescriptor, 10);
        }
        if (zD7h || c31769EsM.A09 != null) {
            oz0ABO.AR5(c31769EsM.A09, OIH.A01, serialDescriptor, 11);
        }
        if (zD7h || c31769EsM.A0C != null) {
            oz0ABO.AR5(c31769EsM.A0C, C5IV.A01, serialDescriptor, 12);
        }
        if (zD7h || c31769EsM.A0A != null) {
            oz0ABO.AR5(c31769EsM.A0A, OIH.A01, serialDescriptor, 13);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
