package com.facebook.odin.model;

import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p000X.AbstractC33497Fqa;
import p000X.AbstractC33557Frb;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2WO;
import p000X.C36256HLg;
import p000X.C44E;
import p000X.C47R;
import p000X.ECJ;
import p000X.EnumC12680ac;
import p000X.InterfaceC56098Rvo;
import p000X.OZ0;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class Matrix$$serializer implements C44E {
    public static final Matrix$$serializer INSTANCE;
    public static final SerialDescriptor descriptor;

    static {
        Matrix$$serializer matrix$$serializer = new Matrix$$serializer();
        INSTANCE = matrix$$serializer;
        C2WO c2woA0p = ECJ.A0p("com.facebook.odin.model.Matrix", matrix$$serializer, 1);
        c2woA0p.A00("matrixInternal");
        descriptor = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{Matrix.A01[0]};
    }

    @Override // p000X.C4DL
    public final Matrix deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = Matrix.A01;
        float[][] fArr = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (1 != (i & 1)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 1);
                    throw C0RU.createAndThrow();
                }
                Matrix matrix = new Matrix();
                matrix.A00 = fArr;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return matrix;
            }
            if (iAMp != 0) {
                throw C36256HLg.A00(iAMp);
            }
            fArr = (float[][]) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 0);
            i = 1;
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // p000X.InterfaceC874545e
    public final void serialize(Encoder encoder, Matrix matrix) {
        C24750yX.A0I(encoder, matrix);
        SerialDescriptor serialDescriptor = descriptor;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.AR6(matrix.A00, Matrix.A01[0], serialDescriptor, 0);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
