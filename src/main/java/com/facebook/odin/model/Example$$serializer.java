package com.facebook.odin.model;

import java.util.HashMap;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p000X.AbstractC33557Frb;
import p000X.AbstractC53297QAy;
import p000X.AnonymousClass001;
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
public final /* synthetic */ class Example$$serializer implements C44E {
    public static final Example$$serializer INSTANCE;
    public static final SerialDescriptor descriptor;

    static {
        Example$$serializer example$$serializer = new Example$$serializer();
        INSTANCE = example$$serializer;
        C2WO c2woA0p = ECJ.A0p("com.facebook.odin.model.Example", example$$serializer, 4);
        c2woA0p.A01("id");
        c2woA0p.A01("exampleContext");
        c2woA0p.A01("features");
        c2woA0p.A01("metadataBlob");
        descriptor = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = Example.A04;
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, ExampleContext$$serializer.INSTANCE, c47rArr[2], AbstractC53297QAy.A00(c5iv)};
    }

    @Override // p000X.C4DL
    public final Example deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = Example.A04;
        String strAND = null;
        ExampleContext exampleContext = null;
        HashMap map = null;
        String strA0k = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                Example example = new Example();
                if ((i & 1) == 0) {
                    strAND = "identity";
                }
                example.A01 = strAND;
                if ((i & 2) == 0) {
                    example.A00 = ExampleContext.A05;
                } else {
                    example.A00 = exampleContext;
                }
                if ((i & 4) == 0) {
                    example.A03 = AnonymousClass001.A0w();
                } else {
                    example.A03 = map;
                }
                if ((i & 8) == 0) {
                    example.A02 = null;
                } else {
                    example.A02 = strA0k;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return example;
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                exampleContext = (ExampleContext) interfaceC56098RvoABN.AN8(ExampleContext$$serializer.INSTANCE, serialDescriptor, 1);
                i |= 2;
            } else if (iAMp == 2) {
                map = (HashMap) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 2);
                i |= 4;
            } else {
                if (iAMp != 3) {
                    throw C36256HLg.A00(iAMp);
                }
                strA0k = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 3);
                i |= 8;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // p000X.InterfaceC874545e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void serialize(Encoder encoder, Example example) {
        boolean zA0Q = C24750yX.A0Q(0, encoder, example);
        SerialDescriptor serialDescriptor = descriptor;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = Example.A04;
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || !C24750yX.areEqual(example.A01, "identity")) {
            oz0ABO.ARA(example.A01, serialDescriptor, 0);
            if (zD7h) {
                oz0ABO.AR6(example.A00, ExampleContext$$serializer.INSTANCE, serialDescriptor, zA0Q ? 1 : 0);
            } else if (!C24750yX.areEqual(example.A00, ExampleContext.A05)) {
            }
        }
        if (zD7h || !C24750yX.areEqual(example.A03, AnonymousClass001.A0w())) {
            oz0ABO.AR6(example.A03, c47rArr[2], serialDescriptor, 2);
        }
        if (zD7h || example.A02 != null) {
            oz0ABO.AR5(example.A02, C5IV.A01, serialDescriptor, 3);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
