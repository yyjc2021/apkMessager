package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.instagram.direct.modularsync.manager.intf.SyncParams;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.OIm */
/* loaded from: classes9.dex */
public final /* synthetic */ class C50250OIm implements C44E {
    public static final C50250OIm A00;
    public static final SerialDescriptor A01;

    static {
        C50250OIm c50250OIm = new C50250OIm();
        A00 = c50250OIm;
        C2WO c2woA0p = ECJ.A0p("com.instagram.direct.modularsync.manager.intf.SyncParams", c50250OIm, 12);
        c2woA0p.A00("app_id");
        c2woA0p.A00("device_id");
        c2woA0p.A00("user_agent");
        c2woA0p.A00("timestamp");
        c2woA0p.A00("subscription_type");
        c2woA0p.A00("timezone_offset");
        c2woA0p.A00("bloks_versioning_id");
        c2woA0p.A00("snapshot_at_ms");
        c2woA0p.A00("snapshot_app_version");
        c2woA0p.A01("is_standalone_test_client");
        c2woA0p.A01("graphql_doc_id");
        c2woA0p.A01("subscribe_reason");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        C5IY c5iy = C5IY.A01;
        return new C47R[]{c5iv, c5iv, c5iv, c5iy, c5iv, OIH.A01, AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iy), AbstractC53297QAy.A00(c5iv), C55081RZu.A01, c5iv, AbstractC53297QAy.A00(c5iv)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        int i = 0;
        String strA0j = null;
        String strA0j2 = null;
        Long l = null;
        String strA0j3 = null;
        String strAND = null;
        String strAND2 = null;
        String strAND3 = null;
        long jAN4 = 0;
        boolean zAMi = false;
        String strAND4 = null;
        String strAND5 = null;
        int iAN0 = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    if (511 != (i & 511)) {
                        AbstractC33497Fqa.A00(serialDescriptor, i, 511);
                        throw C0RU.createAndThrow();
                    }
                    SyncParams syncParams = new SyncParams();
                    syncParams.A03 = strAND4;
                    syncParams.A05 = strAND5;
                    syncParams.A0A = strAND;
                    syncParams.A01 = jAN4;
                    syncParams.A09 = strAND2;
                    syncParams.A00 = iAN0;
                    syncParams.A04 = strA0j3;
                    syncParams.A02 = l;
                    syncParams.A07 = strA0j;
                    if ((i & 512) == 0) {
                        zAMi = false;
                    }
                    syncParams.A0B = zAMi;
                    if ((i & 1024) == 0) {
                        strAND3 = "";
                    }
                    syncParams.A06 = strAND3;
                    if ((i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) == 0) {
                        strA0j2 = null;
                    }
                    syncParams.A08 = strA0j2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return syncParams;
                case 0:
                    strAND4 = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    strAND5 = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    strAND = interfaceC56098RvoABN.AND(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    jAN4 = interfaceC56098RvoABN.AN4(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    strA0j3 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 6);
                    i |= 64;
                    break;
                case 7:
                    l = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 7);
                    i |= 128;
                    break;
                case 8:
                    strA0j = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 8);
                    i |= 256;
                    break;
                case 9:
                    zAMi = interfaceC56098RvoABN.AMi(serialDescriptor, 9);
                    i |= 512;
                    break;
                case 10:
                    strAND3 = interfaceC56098RvoABN.AND(serialDescriptor, 10);
                    i |= 1024;
                    break;
                case 11:
                    strA0j2 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 11);
                    i |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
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
        SyncParams syncParams = (SyncParams) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, syncParams);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.ARA(syncParams.A03, serialDescriptor, 0);
        oz0ABO.ARA(syncParams.A05, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.ARA(syncParams.A0A, serialDescriptor, 2);
        oz0ABO.AR3(serialDescriptor, 3, syncParams.A01);
        oz0ABO.ARA(syncParams.A09, serialDescriptor, 4);
        oz0ABO.AR1(serialDescriptor, 5, syncParams.A00);
        C5IV c5iv = C5IV.A01;
        oz0ABO.AR5(syncParams.A04, c5iv, serialDescriptor, 6);
        oz0ABO.AR5(syncParams.A02, C5IY.A01, serialDescriptor, 7);
        oz0ABO.AR5(syncParams.A07, c5iv, serialDescriptor, 8);
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || syncParams.A0B) {
            oz0ABO.AQs(serialDescriptor, 9, syncParams.A0B);
        }
        if (zD7h || !C24750yX.areEqual(syncParams.A06, "")) {
            oz0ABO.ARA(syncParams.A06, serialDescriptor, 10);
        }
        if (zD7h || syncParams.A08 != null) {
            oz0ABO.AR5(syncParams.A08, c5iv, serialDescriptor, 11);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
