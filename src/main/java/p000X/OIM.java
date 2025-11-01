package p000X;

import com.facebook.browser.lite.crossapp.AttentionLeverBudget;
import com.facebook.browser.lite.crossapp.AttentionLeverImpressionBudgetConfig;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OIM implements C44E {
    public static final OIM A00;
    public static final SerialDescriptor A01;

    static {
        OIM oim = new OIM();
        A00 = oim;
        C2WO c2woA0p = ECJ.A0p("com.facebook.browser.lite.crossapp.AttentionLeverImpressionBudgetConfig", oim, 3);
        c2woA0p.A00("session_cap");
        c2woA0p.A00("per_lever_session_cap");
        c2woA0p.A00("life_time_cap");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = AttentionLeverImpressionBudgetConfig.A03;
        return new C47R[]{OIH.A01, c47rArr[1], c47rArr[2]};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = AttentionLeverImpressionBudgetConfig.A03;
        AttentionLeverBudget[] attentionLeverBudgetArr = null;
        AttentionLeverBudget[] attentionLeverBudgetArr2 = null;
        int iAN0 = 0;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (7 != (i & 7)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 7);
                    throw C0RU.createAndThrow();
                }
                AttentionLeverImpressionBudgetConfig attentionLeverImpressionBudgetConfig = new AttentionLeverImpressionBudgetConfig();
                attentionLeverImpressionBudgetConfig.A00 = iAN0;
                attentionLeverImpressionBudgetConfig.A02 = attentionLeverBudgetArr;
                attentionLeverImpressionBudgetConfig.A01 = attentionLeverBudgetArr2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return attentionLeverImpressionBudgetConfig;
            }
            if (iAMp == 0) {
                iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                attentionLeverBudgetArr = (AttentionLeverBudget[]) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 1);
                i |= 2;
            } else {
                if (iAMp != 2) {
                    throw C36256HLg.A00(iAMp);
                }
                attentionLeverBudgetArr2 = (AttentionLeverBudget[]) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 2);
                i |= 4;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        AttentionLeverImpressionBudgetConfig attentionLeverImpressionBudgetConfig = (AttentionLeverImpressionBudgetConfig) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, attentionLeverImpressionBudgetConfig);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = AttentionLeverImpressionBudgetConfig.A03;
        oz0ABO.AR1(serialDescriptor, 0, attentionLeverImpressionBudgetConfig.A00);
        oz0ABO.AR6(attentionLeverImpressionBudgetConfig.A02, c47rArr[zA0Q ? 1 : 0], serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.AR6(attentionLeverImpressionBudgetConfig.A01, c47rArr[2], serialDescriptor, 2);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
