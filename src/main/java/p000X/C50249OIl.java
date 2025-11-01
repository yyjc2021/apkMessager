package p000X;

import com.instagram.direct.modularsync.manager.intf.MDCoreSyncConfig;
import com.instagram.direct.modularsync.manager.intf.MDCoreSyncEngineTarget;
import com.instagram.direct.modularsync.manager.intf.SyncParams;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.OIl */
/* loaded from: classes9.dex */
public final /* synthetic */ class C50249OIl implements C44E {
    public static final C50249OIl A00;
    public static final SerialDescriptor A01;

    static {
        C50249OIl c50249OIl = new C50249OIl();
        A00 = c50249OIl;
        C2WO c2woA0p = ECJ.A0p("com.instagram.direct.modularsync.manager.intf.MDCoreSyncConfig", c50249OIl, 6);
        c2woA0p.A00("syncParams");
        c2woA0p.A00("useMqtt");
        c2woA0p.A00("useNetworkRequestsVTable");
        c2woA0p.A00("targetNetwork");
        c2woA0p.A01("restartSyncForMessageRequestFolderLoad");
        c2woA0p.A01("isSkipSyncIfNoNetwork");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = MDCoreSyncConfig.A06;
        C47R c47rA00 = AbstractC53297QAy.A00(C50250OIm.A00);
        C55081RZu c55081RZu = C55081RZu.A01;
        return new C47R[]{c47rA00, c55081RZu, c55081RZu, c47rArr[3], c55081RZu, c55081RZu};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = MDCoreSyncConfig.A06;
        SyncParams syncParams = null;
        MDCoreSyncEngineTarget mDCoreSyncEngineTarget = null;
        boolean zAMi = false;
        int i = 0;
        boolean zAMi2 = false;
        boolean zAMi3 = false;
        boolean zAMi4 = false;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    if (15 != (i & 15)) {
                        AbstractC33497Fqa.A00(serialDescriptor, i, 15);
                        throw C0RU.createAndThrow();
                    }
                    MDCoreSyncConfig mDCoreSyncConfig = new MDCoreSyncConfig();
                    mDCoreSyncConfig.A01 = syncParams;
                    mDCoreSyncConfig.A04 = zAMi4;
                    mDCoreSyncConfig.A05 = zAMi3;
                    mDCoreSyncConfig.A00 = mDCoreSyncEngineTarget;
                    if ((i & 16) == 0) {
                        mDCoreSyncConfig.A03 = false;
                    } else {
                        mDCoreSyncConfig.A03 = zAMi2;
                    }
                    if ((i & 32) == 0) {
                        mDCoreSyncConfig.A02 = false;
                    } else {
                        mDCoreSyncConfig.A02 = zAMi;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mDCoreSyncConfig;
                case 0:
                    syncParams = (SyncParams) interfaceC56098RvoABN.AN6(C50250OIm.A00, serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    zAMi4 = interfaceC56098RvoABN.AMi(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    zAMi3 = interfaceC56098RvoABN.AMi(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    mDCoreSyncEngineTarget = (MDCoreSyncEngineTarget) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 3);
                    i |= 8;
                    break;
                case 4:
                    zAMi2 = interfaceC56098RvoABN.AMi(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    zAMi = interfaceC56098RvoABN.AMi(serialDescriptor, 5);
                    i |= 32;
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
        MDCoreSyncConfig mDCoreSyncConfig = (MDCoreSyncConfig) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, mDCoreSyncConfig);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = MDCoreSyncConfig.A06;
        oz0ABO.AR5(mDCoreSyncConfig.A01, C50250OIm.A00, serialDescriptor, 0);
        oz0ABO.AQs(serialDescriptor, zA0Q ? 1 : 0, mDCoreSyncConfig.A04);
        oz0ABO.AQs(serialDescriptor, 2, mDCoreSyncConfig.A05);
        oz0ABO.AR6(mDCoreSyncConfig.A00, c47rArr[3], serialDescriptor, 3);
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || mDCoreSyncConfig.A03) {
            oz0ABO.AQs(serialDescriptor, 4, mDCoreSyncConfig.A03);
        }
        if (zD7h || mDCoreSyncConfig.A02) {
            oz0ABO.AQs(serialDescriptor, 5, mDCoreSyncConfig.A02);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
