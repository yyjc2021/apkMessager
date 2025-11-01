package p000X;

import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.meta.metaai.shared.nux.data.MAINuxPrivacyConfig;
import com.meta.metaai.shared.nux.data.MAITextWithEntitiesModel;
import java.util.Date;
import java.util.List;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.HHk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final /* synthetic */ class C36171HHk implements C44E {
    public static final C36171HHk A00;
    public static final SerialDescriptor A01;

    static {
        C36171HHk c36171HHk = new C36171HHk();
        A00 = c36171HHk;
        C2WO c2woA0p = ECJ.A0p("com.meta.metaai.shared.nux.data.MAINuxPrivacyConfig", c36171HHk, 8);
        c2woA0p.A01("fetchedAt");
        c2woA0p.A00("nuxRequired");
        c2woA0p.A01("attributedText");
        c2woA0p.A00(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY);
        c2woA0p.A00("cacheValidUntil");
        c2woA0p.A00("minimumDurationMs");
        c2woA0p.A00("isBlocking");
        c2woA0p.A01("entryPointsNuxed");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = MAINuxPrivacyConfig.A08;
        OIE oie = OIE.A00;
        C47R c47rA00 = AbstractC53297QAy.A00(oie);
        C55081RZu c55081RZu = C55081RZu.A01;
        return new C47R[]{c47rA00, c55081RZu, AbstractC53297QAy.A00(C36172HHl.A00), C5IV.A01, oie, OIH.A01, c55081RZu, c47rArr[7]};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = MAINuxPrivacyConfig.A08;
        List list = null;
        Date date = null;
        MAITextWithEntitiesModel mAITextWithEntitiesModel = null;
        Date date2 = null;
        String strAND = null;
        boolean zAMi = false;
        int iAN0 = 0;
        int i = 0;
        boolean zAMi2 = false;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    if (122 != (i & 122)) {
                        AbstractC33497Fqa.A00(serialDescriptor, i, 122);
                        throw C0RU.createAndThrow();
                    }
                    MAINuxPrivacyConfig mAINuxPrivacyConfig = new MAINuxPrivacyConfig();
                    if ((i & 1) != 0) {
                        mAINuxPrivacyConfig.A04 = date2;
                    }
                    mAINuxPrivacyConfig.A07 = zAMi2;
                    if ((i & 4) != 0) {
                        mAINuxPrivacyConfig.A01 = mAITextWithEntitiesModel;
                    }
                    mAINuxPrivacyConfig.A02 = strAND;
                    mAINuxPrivacyConfig.A03 = date;
                    mAINuxPrivacyConfig.A00 = iAN0;
                    mAINuxPrivacyConfig.A06 = zAMi;
                    if ((i & 128) == 0) {
                        list = C17700kr.A00;
                    }
                    mAINuxPrivacyConfig.A05 = list;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mAINuxPrivacyConfig;
                case 0:
                    date2 = (Date) interfaceC56098RvoABN.AN6(OIE.A00, serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    zAMi2 = interfaceC56098RvoABN.AMi(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    mAITextWithEntitiesModel = (MAITextWithEntitiesModel) interfaceC56098RvoABN.AN6(C36172HHl.A00, serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    strAND = interfaceC56098RvoABN.AND(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    date = (Date) interfaceC56098RvoABN.AN8(OIE.A00, serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    zAMi = interfaceC56098RvoABN.AMi(serialDescriptor, 6);
                    i |= 64;
                    break;
                case 7:
                    list = (List) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 7);
                    i |= 128;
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
        MAINuxPrivacyConfig mAINuxPrivacyConfig = (MAINuxPrivacyConfig) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, mAINuxPrivacyConfig);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = MAINuxPrivacyConfig.A08;
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || mAINuxPrivacyConfig.A04 != null) {
            oz0ABO.AR5(mAINuxPrivacyConfig.A04, OIE.A00, serialDescriptor, 0);
        }
        oz0ABO.AQs(serialDescriptor, zA0Q ? 1 : 0, mAINuxPrivacyConfig.A07);
        if (zD7h || mAINuxPrivacyConfig.A01 != null) {
            oz0ABO.AR5(mAINuxPrivacyConfig.A01, C36172HHl.A00, serialDescriptor, 2);
        }
        oz0ABO.ARA(mAINuxPrivacyConfig.A02, serialDescriptor, 3);
        oz0ABO.AR6(mAINuxPrivacyConfig.A03, OIE.A00, serialDescriptor, 4);
        oz0ABO.AR1(serialDescriptor, 5, mAINuxPrivacyConfig.A00);
        oz0ABO.AQs(serialDescriptor, 6, mAINuxPrivacyConfig.A06);
        if (zD7h || !C24750yX.areEqual(mAINuxPrivacyConfig.A05, C17700kr.A00)) {
            oz0ABO.AR6(mAINuxPrivacyConfig.A05, c47rArr[7], serialDescriptor, 7);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
