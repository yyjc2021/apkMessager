package p000X;

import fxcache.model.FxCalAccountInternalOnlyDONOTUSE;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.2WN */
/* loaded from: classes2.dex */
public final /* synthetic */ class C2WN implements C44E {
    public static final C2WN A00;
    public static final SerialDescriptor A01;

    static {
        C2WN c2wn = new C2WN();
        A00 = c2wn;
        C2WO c2wo = new C2WO("fxcache.model.FxCalAccountInternalOnlyDONOTUSE", c2wn, 7);
        c2wo.A02("accountId", true);
        c2wo.A02("instagramId", true);
        c2wo.A02("accountType", true);
        c2wo.A02("name", true);
        c2wo.A02("profilePictureUrl", true);
        c2wo.A02("username", true);
        c2wo.A02("obfuscatedId", true);
        A01 = c2wo;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, AbstractC53297QAy.A00(c5iv), c5iv, AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        String str = null;
        String str2 = null;
        String strAND2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    FxCalAccountInternalOnlyDONOTUSE fxCalAccountInternalOnlyDONOTUSE = new FxCalAccountInternalOnlyDONOTUSE();
                    if ((i & 1) == 0) {
                        fxCalAccountInternalOnlyDONOTUSE.A00 = "";
                    } else {
                        fxCalAccountInternalOnlyDONOTUSE.A00 = strAND;
                    }
                    if ((i & 2) == 0) {
                        fxCalAccountInternalOnlyDONOTUSE.A02 = "";
                    } else {
                        fxCalAccountInternalOnlyDONOTUSE.A02 = str2;
                    }
                    if ((i & 4) == 0) {
                        fxCalAccountInternalOnlyDONOTUSE.A01 = "";
                    } else {
                        fxCalAccountInternalOnlyDONOTUSE.A01 = strAND2;
                    }
                    if ((i & 8) == 0) {
                        fxCalAccountInternalOnlyDONOTUSE.A03 = "";
                    } else {
                        fxCalAccountInternalOnlyDONOTUSE.A03 = str3;
                    }
                    if ((i & 16) == 0) {
                        fxCalAccountInternalOnlyDONOTUSE.A05 = "";
                    } else {
                        fxCalAccountInternalOnlyDONOTUSE.A05 = str4;
                    }
                    if ((i & 32) == 0) {
                        fxCalAccountInternalOnlyDONOTUSE.A06 = "";
                    } else {
                        fxCalAccountInternalOnlyDONOTUSE.A06 = str5;
                    }
                    if ((i & 64) == 0) {
                        fxCalAccountInternalOnlyDONOTUSE.A04 = "";
                        return fxCalAccountInternalOnlyDONOTUSE;
                    }
                    fxCalAccountInternalOnlyDONOTUSE.A04 = str;
                    return fxCalAccountInternalOnlyDONOTUSE;
                case 0:
                    strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    str2 = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    str3 = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    str4 = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    str5 = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    str = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 6);
                    i |= 64;
                    break;
                default:
                    throw new C36256HLg(iAMp);
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0087  */
    @Override // p000X.InterfaceC874545e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        FxCalAccountInternalOnlyDONOTUSE fxCalAccountInternalOnlyDONOTUSE = (FxCalAccountInternalOnlyDONOTUSE) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, fxCalAccountInternalOnlyDONOTUSE);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || !C24750yX.areEqual(fxCalAccountInternalOnlyDONOTUSE.A00, "")) {
            oz0ABO.ARA(fxCalAccountInternalOnlyDONOTUSE.A00, serialDescriptor, 0);
            if (zD7h) {
                oz0ABO.AR5(fxCalAccountInternalOnlyDONOTUSE.A02, C5IV.A01, serialDescriptor, zA0Q ? 1 : 0);
            } else if (!C24750yX.areEqual(fxCalAccountInternalOnlyDONOTUSE.A02, "")) {
            }
        }
        if (zD7h || !C24750yX.areEqual(fxCalAccountInternalOnlyDONOTUSE.A01, "")) {
            oz0ABO.ARA(fxCalAccountInternalOnlyDONOTUSE.A01, serialDescriptor, 2);
        }
        if (zD7h || !C24750yX.areEqual(fxCalAccountInternalOnlyDONOTUSE.A03, "")) {
            oz0ABO.AR5(fxCalAccountInternalOnlyDONOTUSE.A03, C5IV.A01, serialDescriptor, 3);
        }
        if (zD7h || !C24750yX.areEqual(fxCalAccountInternalOnlyDONOTUSE.A05, "")) {
            oz0ABO.AR5(fxCalAccountInternalOnlyDONOTUSE.A05, C5IV.A01, serialDescriptor, 4);
        }
        if (zD7h || !C24750yX.areEqual(fxCalAccountInternalOnlyDONOTUSE.A06, "")) {
            oz0ABO.AR5(fxCalAccountInternalOnlyDONOTUSE.A06, C5IV.A01, serialDescriptor, 5);
        }
        if (zD7h || !C24750yX.areEqual(fxCalAccountInternalOnlyDONOTUSE.A04, "")) {
            oz0ABO.AR5(fxCalAccountInternalOnlyDONOTUSE.A04, C5IV.A01, serialDescriptor, 6);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
