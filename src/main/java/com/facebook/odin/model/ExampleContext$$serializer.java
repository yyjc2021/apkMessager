package com.facebook.odin.model;

import java.util.Map;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p000X.AbstractC33557Frb;
import p000X.AbstractC44815L6u;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2WO;
import p000X.C36256HLg;
import p000X.C44E;
import p000X.C47R;
import p000X.C5IV;
import p000X.ECJ;
import p000X.EnumC12680ac;
import p000X.InterfaceC56098Rvo;
import p000X.OZ0;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class ExampleContext$$serializer implements C44E {
    public static final ExampleContext$$serializer INSTANCE;
    public static final SerialDescriptor descriptor;

    static {
        ExampleContext$$serializer exampleContext$$serializer = new ExampleContext$$serializer();
        INSTANCE = exampleContext$$serializer;
        C2WO c2woA0p = ECJ.A0p("com.facebook.odin.model.ExampleContext", exampleContext$$serializer, 5);
        c2woA0p.A01("id");
        AbstractC44815L6u.A1M("type", c2woA0p);
        descriptor = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = ExampleContext.A06;
        return new C47R[]{C5IV.A01, c47rArr[1], c47rArr[2], c47rArr[3], c47rArr[4]};
    }

    @Override // p000X.C4DL
    public final ExampleContext deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = ExampleContext.A06;
        String strAND = null;
        Type type = null;
        Map map = null;
        Map map2 = null;
        Map map3 = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                ExampleContext exampleContext = new ExampleContext();
                if ((i & 1) == 0) {
                    strAND = "";
                }
                exampleContext.A01 = strAND;
                if ((i & 2) == 0) {
                    exampleContext.A00 = Type.A0C;
                } else {
                    exampleContext.A00 = type;
                }
                if ((i & 4) == 0) {
                    exampleContext.A03 = C18N.A10();
                } else {
                    exampleContext.A03 = map;
                }
                if ((i & 8) == 0) {
                    exampleContext.A02 = C18N.A10();
                } else {
                    exampleContext.A02 = map2;
                }
                if ((i & 16) == 0) {
                    exampleContext.A04 = C18N.A10();
                } else {
                    exampleContext.A04 = map3;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return exampleContext;
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                type = (Type) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 1);
                i |= 2;
            } else if (iAMp == 2) {
                map = (Map) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 2);
                i |= 4;
            } else if (iAMp == 3) {
                map2 = (Map) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 3);
                i |= 8;
            } else {
                if (iAMp != 4) {
                    throw C36256HLg.A00(iAMp);
                }
                map3 = (Map) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 4);
                i |= 16;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // p000X.InterfaceC874545e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void serialize(Encoder encoder, ExampleContext exampleContext) {
        boolean zA0Q = C24750yX.A0Q(0, encoder, exampleContext);
        SerialDescriptor serialDescriptor = descriptor;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = ExampleContext.A06;
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || !C24750yX.areEqual(exampleContext.A01, "")) {
            oz0ABO.ARA(exampleContext.A01, serialDescriptor, 0);
            if (zD7h) {
                oz0ABO.AR6(exampleContext.A00, c47rArr[zA0Q ? 1 : 0], serialDescriptor, zA0Q ? 1 : 0);
            } else if (exampleContext.A00 != Type.A0C) {
            }
        }
        if (zD7h || !C24750yX.areEqual(exampleContext.A03, C18N.A10())) {
            oz0ABO.AR6(exampleContext.A03, c47rArr[2], serialDescriptor, 2);
        }
        if (zD7h || !C24750yX.areEqual(exampleContext.A02, C18N.A10())) {
            oz0ABO.AR6(exampleContext.A02, c47rArr[3], serialDescriptor, 3);
        }
        if (zD7h || !C24750yX.areEqual(exampleContext.A04, C18N.A10())) {
            oz0ABO.AR6(exampleContext.A04, c47rArr[4], serialDescriptor, 4);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
