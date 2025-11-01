package p000X;

import com.facebook.messaging.reactions.model.ReactionsSet;
import java.util.Set;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes7.dex */
public final /* synthetic */ class HHW implements C44E {
    public static final HHW A00;
    public static final SerialDescriptor A01;

    static {
        HHW hhw = new HHW();
        A00 = hhw;
        C2WO c2woA0p = ECJ.A0p("com.facebook.messaging.reactions.model.ReactionsSet", hhw, 2);
        c2woA0p.A01("reactionsSet");
        c2woA0p.A01("reactionsVariant16Set");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = ReactionsSet.A02;
        return new C47R[]{c47rArr[0], c47rArr[1]};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = ReactionsSet.A02;
        Set set = null;
        Set set2 = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                ReactionsSet reactionsSet = new ReactionsSet();
                if ((i & 1) == 0) {
                    set = C18170lm.A00;
                }
                reactionsSet.A00 = set;
                if ((i & 2) == 0) {
                    set2 = C18170lm.A00;
                }
                reactionsSet.A01 = set2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return reactionsSet;
            }
            if (iAMp == 0) {
                set = (Set) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 0);
                i |= 1;
            } else {
                if (iAMp != 1) {
                    throw C36256HLg.A00(iAMp);
                }
                set2 = (Set) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 1);
                i |= 2;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0033  */
    @Override // p000X.InterfaceC874545e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        ReactionsSet reactionsSet = (ReactionsSet) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, reactionsSet);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = ReactionsSet.A02;
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || !C24750yX.areEqual(reactionsSet.A00, C18170lm.A00)) {
            oz0ABO.AR6(reactionsSet.A00, c47rArr[0], serialDescriptor, 0);
            if (zD7h) {
                oz0ABO.AR6(reactionsSet.A01, c47rArr[zA0Q ? 1 : 0], serialDescriptor, zA0Q ? 1 : 0);
            } else if (!C24750yX.areEqual(reactionsSet.A01, C18170lm.A00)) {
            }
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
