package p000X;

import fxcache.model.FxCalAccountLinkageInfo;
import java.util.List;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OJH implements C44E {
    public static final OJH A00;
    public static final SerialDescriptor A01;

    static {
        OJH ojh = new OJH();
        A00 = ojh;
        C2WO c2woA0p = ECJ.A0p("fxcache.model.FxCalAccountLinkageInfo", ojh, 3);
        c2woA0p.A01("accounts");
        c2woA0p.A01("lastUpdateTimeMs");
        c2woA0p.A01("dataSource");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = FxCalAccountLinkageInfo.A03;
        return new C47R[]{c47rArr[0], C5IY.A01, c47rArr[2]};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = FxCalAccountLinkageInfo.A03;
        List list = null;
        long jAN4 = 0;
        int i = 0;
        C2WR c2wr = null;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                FxCalAccountLinkageInfo fxCalAccountLinkageInfo = new FxCalAccountLinkageInfo();
                if ((i & 1) == 0) {
                    list = C17700kr.A00;
                }
                fxCalAccountLinkageInfo.A01 = list;
                if ((i & 2) == 0) {
                    fxCalAccountLinkageInfo.A00 = System.currentTimeMillis();
                } else {
                    fxCalAccountLinkageInfo.A00 = jAN4;
                }
                if ((i & 4) == 0) {
                    c2wr = C2WR.A0D;
                }
                fxCalAccountLinkageInfo.A02 = c2wr;
                return fxCalAccountLinkageInfo;
            }
            if (iAMp == 0) {
                list = (List) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 0);
                i |= 1;
            } else if (iAMp == 1) {
                jAN4 = interfaceC56098RvoABN.AN4(serialDescriptor, 1);
                i |= 2;
            } else {
                if (iAMp != 2) {
                    throw C36256HLg.A00(iAMp);
                }
                c2wr = (C2WR) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 2);
                i |= 4;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0041  */
    @Override // p000X.InterfaceC874545e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        FxCalAccountLinkageInfo fxCalAccountLinkageInfo = (FxCalAccountLinkageInfo) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, fxCalAccountLinkageInfo);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = FxCalAccountLinkageInfo.A03;
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || !C24750yX.areEqual(fxCalAccountLinkageInfo.A01, C17700kr.A00)) {
            oz0ABO.AR6(fxCalAccountLinkageInfo.A01, c47rArr[0], serialDescriptor, 0);
            if (zD7h) {
                oz0ABO.AR3(serialDescriptor, zA0Q ? 1 : 0, fxCalAccountLinkageInfo.A00);
            } else if (fxCalAccountLinkageInfo.A00 != System.currentTimeMillis()) {
            }
        }
        if (zD7h || fxCalAccountLinkageInfo.A02 != C2WR.A0D) {
            oz0ABO.AR6(fxCalAccountLinkageInfo.A02, c47rArr[2], serialDescriptor, 2);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
