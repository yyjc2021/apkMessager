package p000X;

import com.meta.metaai.shared.nux.data.MAITextWithEntitiesModel;
import java.util.List;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.HHl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final /* synthetic */ class C36172HHl implements C44E {
    public static final C36172HHl A00;
    public static final SerialDescriptor A01;

    static {
        C36172HHl c36172HHl = new C36172HHl();
        A00 = c36172HHl;
        C2WO c2woA0p = ECJ.A0p("com.meta.metaai.shared.nux.data.MAITextWithEntitiesModel", c36172HHl, 2);
        c2woA0p.A00("text");
        c2woA0p.A01("entities");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{C5IV.A01, MAITextWithEntitiesModel.A02[1]};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = MAITextWithEntitiesModel.A02;
        List list = null;
        String strAND = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (1 != (i & 1)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 1);
                    throw C0RU.createAndThrow();
                }
                MAITextWithEntitiesModel mAITextWithEntitiesModel = new MAITextWithEntitiesModel();
                mAITextWithEntitiesModel.A00 = strAND;
                if ((i & 2) == 0) {
                    list = C17700kr.A00;
                }
                mAITextWithEntitiesModel.A01 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mAITextWithEntitiesModel;
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else {
                if (iAMp != 1) {
                    throw C36256HLg.A00(iAMp);
                }
                list = (List) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 1);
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
        MAITextWithEntitiesModel mAITextWithEntitiesModel = (MAITextWithEntitiesModel) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, mAITextWithEntitiesModel);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = MAITextWithEntitiesModel.A02;
        oz0ABO.ARA(mAITextWithEntitiesModel.A00, serialDescriptor, 0);
        if (oz0ABO.D7h() || !C24750yX.areEqual(mAITextWithEntitiesModel.A01, C17700kr.A00)) {
            oz0ABO.AR6(mAITextWithEntitiesModel.A01, c47rArr[zA0Q ? 1 : 0], serialDescriptor, zA0Q ? 1 : 0);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
