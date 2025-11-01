package p000X;

import com.facebook.privacy.e2ee.genericimpl.store.PublicKeyStoreImplKt;
import java.util.List;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OIK implements C44E {
    public final SerialDescriptor A00;
    public /* synthetic */ C47R A01;

    public OIK() {
        C2WO c2woA0p = ECJ.A0p("androidx.savedstate.serialization.serializers.SparseArraySerializer.SparseArraySurrogate", this, 2);
        c2woA0p.A00(PublicKeyStoreImplKt.DEVICE_TO_DEVICE_KEYS_VALUE);
        c2woA0p.A00("values");
        this.A00 = c2woA0p;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{(C47R) C48003Mru.A03[0].getValue(), new C2WP(this.A01)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = this.A00;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C0K4[] c0k4Arr = C48003Mru.A03;
        List list = null;
        List list2 = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (3 != (i & 3)) {
                    AbstractC33497Fqa.A00(C48003Mru.A02, i, 3);
                    throw C0RU.createAndThrow();
                }
                C48003Mru c48003Mru = new C48003Mru();
                c48003Mru.A00 = list;
                c48003Mru.A01 = list2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c48003Mru;
            }
            if (iAMp == 0) {
                list = (List) interfaceC56098RvoABN.AN8((C4DL) c0k4Arr[0].getValue(), serialDescriptor, 0);
                i |= 1;
            } else {
                if (iAMp != 1) {
                    throw C36256HLg.A00(iAMp);
                }
                list2 = (List) interfaceC56098RvoABN.AN8(new C2WP(this.A01), serialDescriptor, 1);
                i |= 2;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return this.A00;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        C48003Mru c48003Mru = (C48003Mru) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, c48003Mru);
        SerialDescriptor serialDescriptor = this.A00;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R c47r = this.A01;
        oz0ABO.AR6(c48003Mru.A00, (InterfaceC874545e) C48003Mru.A03[0].getValue(), serialDescriptor, 0);
        oz0ABO.AR6(c48003Mru.A01, new C2WP(c47r), serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public final C47R[] typeParametersSerializers() {
        return new C47R[]{this.A01};
    }
}
