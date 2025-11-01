package com.facebook.odin.model;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p000X.AbstractC33557Frb;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53297QAy;
import p000X.C05A;
import p000X.C17700kr;
import p000X.C24750yX;
import p000X.C2WO;
import p000X.C36256HLg;
import p000X.C44E;
import p000X.C47R;
import p000X.C55081RZu;
import p000X.C55084RZx;
import p000X.C5IV;
import p000X.C5IY;
import p000X.ECJ;
import p000X.EnumC12680ac;
import p000X.InterfaceC56098Rvo;
import p000X.OZ0;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class FeatureData$$serializer implements C44E {
    public static final FeatureData$$serializer INSTANCE;
    public static final SerialDescriptor descriptor;

    static {
        FeatureData$$serializer featureData$$serializer = new FeatureData$$serializer();
        INSTANCE = featureData$$serializer;
        C2WO c2woA0p = ECJ.A0p("com.facebook.odin.model.FeatureData", featureData$$serializer, 14);
        c2woA0p.A01("id");
        c2woA0p.A01("type");
        c2woA0p.A01("longVal");
        c2woA0p.A01("doubleVal");
        c2woA0p.A01("stringVal");
        c2woA0p.A01("booleanVal");
        c2woA0p.A01("longList");
        c2woA0p.A01("doubleList");
        c2woA0p.A01("stringList");
        AbstractC44815L6u.A1M("booleanList", c2woA0p);
        c2woA0p.A01("booleanMap");
        descriptor = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = FeatureData.A0E;
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, c47rArr[1], C5IY.A01, C55084RZx.A00, AbstractC53297QAy.A00(c5iv), C55081RZu.A01, c47rArr[6], c47rArr[7], c47rArr[8], c47rArr[9], c47rArr[10], c47rArr[11], c47rArr[12], c47rArr[13]};
    }

    @Override // p000X.C4DL
    public final FeatureData deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = FeatureData.A0E;
        String strAND = null;
        List list = null;
        List list2 = null;
        String strA0j = null;
        Type type = null;
        Map mapA0E = null;
        Map mapA0E2 = null;
        Map mapA0E3 = null;
        List list3 = null;
        List list4 = null;
        Map mapA0E4 = null;
        long jAN4 = 0;
        double dAMo = 0.0d;
        boolean zAMi = false;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    FeatureData featureData = new FeatureData();
                    if ((i & 1) == 0) {
                        strAND = "";
                    }
                    featureData.A03 = strAND;
                    if ((i & 2) == 0) {
                        type = Type.A06;
                    }
                    featureData.A02 = type;
                    if ((i & 4) == 0) {
                        jAN4 = -1;
                    }
                    featureData.A01 = jAN4;
                    if ((i & 8) == 0) {
                        dAMo = -1.0d;
                    }
                    featureData.A00 = dAMo;
                    if ((i & 16) == 0) {
                        strA0j = null;
                    }
                    featureData.A04 = strA0j;
                    featureData.A0D = (i & 32) == 0 ? false : zAMi;
                    if ((i & 64) == 0) {
                        list4 = C17700kr.A00;
                    }
                    featureData.A07 = list4;
                    if ((i & 128) == 0) {
                        list2 = C17700kr.A00;
                    }
                    featureData.A06 = list2;
                    if ((i & 256) == 0) {
                        list3 = C17700kr.A00;
                    }
                    featureData.A08 = list3;
                    if ((i & 512) == 0) {
                        list = C17700kr.A00;
                    }
                    featureData.A05 = list;
                    if ((i & 1024) == 0) {
                        mapA0E3 = C05A.A0E();
                    }
                    featureData.A0B = mapA0E3;
                    if ((i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) == 0) {
                        mapA0E2 = C05A.A0E();
                    }
                    featureData.A0A = mapA0E2;
                    if ((i & 4096) == 0) {
                        mapA0E4 = C05A.A0E();
                    }
                    featureData.A0C = mapA0E4;
                    if ((i & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) == 0) {
                        mapA0E = C05A.A0E();
                    }
                    featureData.A09 = mapA0E;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return featureData;
                case 0:
                    strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    type = (Type) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 1);
                    i |= 2;
                    break;
                case 2:
                    jAN4 = interfaceC56098RvoABN.AN4(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    dAMo = interfaceC56098RvoABN.AMo(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    strA0j = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 4);
                    i |= 16;
                    break;
                case 5:
                    zAMi = interfaceC56098RvoABN.AMi(serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    list4 = (List) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 6);
                    i |= 64;
                    break;
                case 7:
                    list2 = (List) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 7);
                    i |= 128;
                    break;
                case 8:
                    list3 = (List) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 8);
                    i |= 256;
                    break;
                case 9:
                    list = (List) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 9);
                    i |= 512;
                    break;
                case 10:
                    mapA0E3 = (Map) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 10);
                    i |= 1024;
                    break;
                case 11:
                    mapA0E2 = (Map) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 11);
                    i |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                    break;
                case 12:
                    mapA0E4 = (Map) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 12);
                    i |= 4096;
                    break;
                case 13:
                    mapA0E = (Map) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 13);
                    i |= Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                    break;
                default:
                    throw C36256HLg.A00(iAMp);
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // p000X.InterfaceC874545e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void serialize(Encoder encoder, FeatureData featureData) {
        boolean zA0Q = C24750yX.A0Q(0, encoder, featureData);
        SerialDescriptor serialDescriptor = descriptor;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = FeatureData.A0E;
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || !C24750yX.areEqual(featureData.A03, "")) {
            oz0ABO.ARA(featureData.A03, serialDescriptor, 0);
            if (zD7h) {
                oz0ABO.AR6(featureData.A02, c47rArr[zA0Q ? 1 : 0], serialDescriptor, zA0Q ? 1 : 0);
            } else if (featureData.A02 != Type.A06) {
            }
        }
        if (zD7h || featureData.A01 != -1) {
            oz0ABO.AR3(serialDescriptor, 2, featureData.A01);
        }
        if (zD7h || Double.compare(featureData.A00, -1.0d) != 0) {
            oz0ABO.AQv(serialDescriptor, featureData.A00, 3);
        }
        if (zD7h || featureData.A04 != null) {
            oz0ABO.AR5(featureData.A04, C5IV.A01, serialDescriptor, 4);
        }
        if (zD7h || featureData.A0D) {
            oz0ABO.AQs(serialDescriptor, 5, featureData.A0D);
        }
        if (zD7h || !C24750yX.areEqual(featureData.A07, C17700kr.A00)) {
            oz0ABO.AR6(featureData.A07, c47rArr[6], serialDescriptor, 6);
        }
        if (zD7h || !C24750yX.areEqual(featureData.A06, C17700kr.A00)) {
            oz0ABO.AR6(featureData.A06, c47rArr[7], serialDescriptor, 7);
        }
        if (zD7h || !C24750yX.areEqual(featureData.A08, C17700kr.A00)) {
            oz0ABO.AR6(featureData.A08, c47rArr[8], serialDescriptor, 8);
        }
        if (zD7h || !C24750yX.areEqual(featureData.A05, C17700kr.A00)) {
            oz0ABO.AR6(featureData.A05, c47rArr[9], serialDescriptor, 9);
        }
        if (zD7h || !C24750yX.areEqual(featureData.A0B, C05A.A0E())) {
            oz0ABO.AR6(featureData.A0B, c47rArr[10], serialDescriptor, 10);
        }
        if (zD7h || !C24750yX.areEqual(featureData.A0A, C05A.A0E())) {
            oz0ABO.AR6(featureData.A0A, c47rArr[11], serialDescriptor, 11);
        }
        if (zD7h || !C24750yX.areEqual(featureData.A0C, C05A.A0E())) {
            oz0ABO.AR6(featureData.A0C, c47rArr[12], serialDescriptor, 12);
        }
        if (zD7h || !C24750yX.areEqual(featureData.A09, C05A.A0E())) {
            oz0ABO.AR6(featureData.A09, c47rArr[13], serialDescriptor, 13);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
