package p000X;

import com.facebook.messaging.threadcapabilities.graphql.cache.impl.ThreadKeyCapabilitiesGraphQLState;
import java.util.Set;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OIS implements C44E {
    public static final OIS A00;
    public static final SerialDescriptor A01;

    static {
        OIS ois = new OIS();
        A00 = ois;
        C2WO c2woA0p = ECJ.A0p("com.facebook.messaging.threadcapabilities.graphql.cache.impl.ThreadKeyCapabilitiesGraphQLState", ois, 2);
        c2woA0p.A00("capabilityNames");
        c2woA0p.A00("expirationMillis");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{ThreadKeyCapabilitiesGraphQLState.A02[0], C5IY.A01};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = ThreadKeyCapabilitiesGraphQLState.A02;
        Set set = null;
        long jAN4 = 0;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (3 != (i & 3)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 3);
                    throw C0RU.createAndThrow();
                }
                ThreadKeyCapabilitiesGraphQLState threadKeyCapabilitiesGraphQLState = new ThreadKeyCapabilitiesGraphQLState();
                threadKeyCapabilitiesGraphQLState.A01 = set;
                threadKeyCapabilitiesGraphQLState.A00 = jAN4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return threadKeyCapabilitiesGraphQLState;
            }
            if (iAMp == 0) {
                set = (Set) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 0);
                i |= 1;
            } else {
                if (iAMp != 1) {
                    throw C36256HLg.A00(iAMp);
                }
                jAN4 = interfaceC56098RvoABN.AN4(serialDescriptor, 1);
                i |= 2;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        ThreadKeyCapabilitiesGraphQLState threadKeyCapabilitiesGraphQLState = (ThreadKeyCapabilitiesGraphQLState) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, threadKeyCapabilitiesGraphQLState);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.AR6(threadKeyCapabilitiesGraphQLState.A01, ThreadKeyCapabilitiesGraphQLState.A02[0], serialDescriptor, 0);
        oz0ABO.AR3(serialDescriptor, zA0Q ? 1 : 0, threadKeyCapabilitiesGraphQLState.A00);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
