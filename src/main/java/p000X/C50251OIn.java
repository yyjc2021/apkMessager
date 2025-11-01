package p000X;

import com.instagram.direct.modularsync.persistence.impl.AuthStoreInfoData;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.OIn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class C50251OIn implements C44E {
    public static final C50251OIn A00;
    public static final SerialDescriptor A01;

    static {
        C50251OIn c50251OIn = new C50251OIn();
        A00 = c50251OIn;
        C2WO c2woA0p = ECJ.A0p("com.instagram.direct.modularsync.persistence.impl.AuthStoreInfoData", c50251OIn, 4);
        c2woA0p.A00("snapshot_at_ms");
        c2woA0p.A01("end_cursor");
        c2woA0p.A01("last_thread_timestamp");
        c2woA0p.A01("has_more_threads");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IY c5iy = C5IY.A01;
        return new C47R[]{c5iy, AbstractC53297QAy.A00(C5IV.A01), AbstractC53297QAy.A00(c5iy), AbstractC53297QAy.A00(C55081RZu.A01)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strA0k = null;
        long jAN4 = 0;
        int i = 0;
        Long l = null;
        Boolean bool = null;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                AuthStoreInfoData.Companion companion = AuthStoreInfoData.Companion;
                if (1 != (i & 1)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 1);
                    throw C0RU.createAndThrow();
                }
                AuthStoreInfoData authStoreInfoData = new AuthStoreInfoData();
                authStoreInfoData.A00 = jAN4;
                if ((i & 2) == 0) {
                    authStoreInfoData.A03 = null;
                } else {
                    authStoreInfoData.A03 = strA0k;
                }
                if ((i & 4) == 0) {
                    authStoreInfoData.A02 = null;
                } else {
                    authStoreInfoData.A02 = l;
                }
                if ((i & 8) == 0) {
                    authStoreInfoData.A01 = null;
                } else {
                    authStoreInfoData.A01 = bool;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return authStoreInfoData;
            }
            if (iAMp == 0) {
                jAN4 = interfaceC56098RvoABN.AN4(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strA0k = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 1);
                i |= 2;
            } else if (iAMp == 2) {
                l = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 2);
                i |= 4;
            } else {
                if (iAMp != 3) {
                    throw C36256HLg.A00(iAMp);
                }
                bool = (Boolean) interfaceC56098RvoABN.AN6(C55081RZu.A01, serialDescriptor, 3);
                i |= 8;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        AuthStoreInfoData authStoreInfoData = (AuthStoreInfoData) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, authStoreInfoData);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        AuthStoreInfoData.Companion companion = AuthStoreInfoData.Companion;
        oz0ABO.AR3(serialDescriptor, 0, authStoreInfoData.A00);
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || authStoreInfoData.A03 != null) {
            oz0ABO.AR5(authStoreInfoData.A03, C5IV.A01, serialDescriptor, zA0Q ? 1 : 0);
        }
        if (zD7h || authStoreInfoData.A02 != null) {
            oz0ABO.AR5(authStoreInfoData.A02, C5IY.A01, serialDescriptor, 2);
        }
        if (zD7h || authStoreInfoData.A01 != null) {
            oz0ABO.AR5(authStoreInfoData.A01, C55081RZu.A01, serialDescriptor, 3);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
