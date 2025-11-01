package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import libraries.fxcache.model.switcher.FxCalAccountWithSwitcherInfo;
import libraries.fxcache.model.switcher.SwitcherCategorizedNotifMap;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.2Wb */
/* loaded from: classes2.dex */
public final /* synthetic */ class C52622Wb implements C44E {
    public static final SerialDescriptor A00;
    public static final C52622Wb A01;

    static {
        C52622Wb c52622Wb = new C52622Wb();
        A01 = c52622Wb;
        C2WO c2wo = new C2WO("libraries.fxcache.model.switcher.FxCalAccountWithSwitcherInfo", c52622Wb, 18);
        c2wo.A02("accountType", true);
        c2wo.A02("name", true);
        c2wo.A02("profilePictureUrl", true);
        c2wo.A02("username", true);
        c2wo.A02("obfuscatedId", true);
        c2wo.A02("badgeCount", true);
        c2wo.A02("unfilteredBadgeCount", true);
        c2wo.A02("igL28", true);
        c2wo.A02("unpackedNotifications", true);
        c2wo.A02("hasThreadsAccount", true);
        c2wo.A02("threadsProfilePictureUrl", true);
        c2wo.A02("threadsBadgeCount", true);
        c2wo.A02("switcherCategoryNotifData", true);
        c2wo.A02("threadsUserIgid", true);
        c2wo.A02("isExcludedFromSharedFiltering", true);
        c2wo.A02("isIGAIProfile", true);
        c2wo.A02("currentAccountStatus", true);
        c2wo.A02("daysSinceLastActive", true);
        A00 = c2wo;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        C47R c47rA00 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA002 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA003 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA004 = AbstractC53297QAy.A00(c5iv);
        OIH oih = OIH.A01;
        C47R c47rA005 = AbstractC53297QAy.A00(c5iv);
        C55081RZu c55081RZu = C55081RZu.A01;
        return new C47R[]{c5iv, c47rA00, c47rA002, c47rA003, c47rA004, oih, oih, oih, c47rA005, c55081RZu, AbstractC53297QAy.A00(c5iv), oih, OJJ.A01, AbstractC53297QAy.A00(c5iv), c55081RZu, c55081RZu, AbstractC53297QAy.A00(c5iv), oih};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        int i;
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A00;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        SwitcherCategorizedNotifMap switcherCategorizedNotifMap = null;
        String str8 = null;
        int i2 = 0;
        boolean zAMi = false;
        int iAN0 = 0;
        boolean zAMi2 = false;
        boolean zAMi3 = false;
        int iAN02 = 0;
        int iAN03 = 0;
        int iAN04 = 0;
        int iAN05 = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    FxCalAccountWithSwitcherInfo fxCalAccountWithSwitcherInfo = new FxCalAccountWithSwitcherInfo();
                    if ((i2 & 1) == 0) {
                        fxCalAccountWithSwitcherInfo.A05 = "";
                    } else {
                        fxCalAccountWithSwitcherInfo.A05 = strAND;
                    }
                    if ((i2 & 2) == 0) {
                        fxCalAccountWithSwitcherInfo.A07 = "";
                    } else {
                        fxCalAccountWithSwitcherInfo.A07 = str3;
                    }
                    if ((i2 & 4) == 0) {
                        fxCalAccountWithSwitcherInfo.A09 = "";
                    } else {
                        fxCalAccountWithSwitcherInfo.A09 = str7;
                    }
                    if ((i2 & 8) == 0) {
                        fxCalAccountWithSwitcherInfo.A0D = "";
                    } else {
                        fxCalAccountWithSwitcherInfo.A0D = str2;
                    }
                    if ((i2 & 16) == 0) {
                        fxCalAccountWithSwitcherInfo.A08 = "";
                    } else {
                        fxCalAccountWithSwitcherInfo.A08 = str;
                    }
                    if ((i2 & 32) == 0) {
                        fxCalAccountWithSwitcherInfo.A00 = 0;
                    } else {
                        fxCalAccountWithSwitcherInfo.A00 = iAN04;
                    }
                    if ((i2 & 64) == 0) {
                        fxCalAccountWithSwitcherInfo.A04 = 0;
                    } else {
                        fxCalAccountWithSwitcherInfo.A04 = iAN03;
                    }
                    if ((i2 & 128) == 0) {
                        fxCalAccountWithSwitcherInfo.A02 = 0;
                    } else {
                        fxCalAccountWithSwitcherInfo.A02 = iAN02;
                    }
                    if ((i2 & 256) == 0) {
                        fxCalAccountWithSwitcherInfo.A0C = "";
                    } else {
                        fxCalAccountWithSwitcherInfo.A0C = str8;
                    }
                    if ((i2 & 512) == 0) {
                        fxCalAccountWithSwitcherInfo.A0F = false;
                    } else {
                        fxCalAccountWithSwitcherInfo.A0F = zAMi3;
                    }
                    if ((i2 & 1024) == 0) {
                        fxCalAccountWithSwitcherInfo.A0A = "";
                    } else {
                        fxCalAccountWithSwitcherInfo.A0A = str6;
                    }
                    if ((i2 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) == 0) {
                        fxCalAccountWithSwitcherInfo.A03 = 0;
                    } else {
                        fxCalAccountWithSwitcherInfo.A03 = iAN05;
                    }
                    if ((i2 & 4096) == 0) {
                        switcherCategorizedNotifMap = new SwitcherCategorizedNotifMap(0, 0, 0, 0, 0, 0, 0, 0, 0);
                    }
                    fxCalAccountWithSwitcherInfo.A0E = switcherCategorizedNotifMap;
                    if ((i2 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) == 0) {
                        fxCalAccountWithSwitcherInfo.A0B = "";
                    } else {
                        fxCalAccountWithSwitcherInfo.A0B = str5;
                    }
                    if ((i2 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) == 0) {
                        fxCalAccountWithSwitcherInfo.A0G = false;
                    } else {
                        fxCalAccountWithSwitcherInfo.A0G = zAMi2;
                    }
                    if ((32768 & i2) == 0) {
                        fxCalAccountWithSwitcherInfo.A0H = false;
                    } else {
                        fxCalAccountWithSwitcherInfo.A0H = zAMi;
                    }
                    if ((65536 & i2) == 0) {
                        fxCalAccountWithSwitcherInfo.A06 = "";
                    } else {
                        fxCalAccountWithSwitcherInfo.A06 = str4;
                    }
                    if ((i2 & 131072) == 0) {
                        fxCalAccountWithSwitcherInfo.A01 = 0;
                        return fxCalAccountWithSwitcherInfo;
                    }
                    fxCalAccountWithSwitcherInfo.A01 = iAN0;
                    return fxCalAccountWithSwitcherInfo;
                case 0:
                    strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                    i2 |= 1;
                    continue;
                case 1:
                    str3 = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 1);
                    i2 |= 2;
                    continue;
                case 2:
                    str7 = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 2);
                    i2 |= 4;
                    continue;
                case 3:
                    str2 = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 3);
                    i2 |= 8;
                    continue;
                case 4:
                    str = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 4);
                    i2 |= 16;
                    continue;
                case 5:
                    iAN04 = interfaceC56098RvoABN.AN0(serialDescriptor, 5);
                    i2 |= 32;
                    continue;
                case 6:
                    iAN03 = interfaceC56098RvoABN.AN0(serialDescriptor, 6);
                    i2 |= 64;
                    continue;
                case 7:
                    iAN02 = interfaceC56098RvoABN.AN0(serialDescriptor, 7);
                    i2 |= 128;
                    continue;
                case 8:
                    str8 = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 8);
                    i2 |= 256;
                    continue;
                case 9:
                    zAMi3 = interfaceC56098RvoABN.AMi(serialDescriptor, 9);
                    i2 |= 512;
                    continue;
                case 10:
                    str6 = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 10);
                    i2 |= 1024;
                    continue;
                case 11:
                    iAN05 = interfaceC56098RvoABN.AN0(serialDescriptor, 11);
                    i2 |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                    continue;
                case 12:
                    switcherCategorizedNotifMap = (SwitcherCategorizedNotifMap) interfaceC56098RvoABN.AN8(OJJ.A01, serialDescriptor, 12);
                    i2 |= 4096;
                    continue;
                case 13:
                    str5 = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 13);
                    i2 |= Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                    continue;
                case 14:
                    zAMi2 = interfaceC56098RvoABN.AMi(serialDescriptor, 14);
                    i2 |= Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
                    continue;
                case 15:
                    zAMi = interfaceC56098RvoABN.AMi(serialDescriptor, 15);
                    i = Constants.LOAD_RESULT_PGO;
                    break;
                case 16:
                    str4 = (String) interfaceC56098RvoABN.AN6(C5IV.A01, serialDescriptor, 16);
                    i = 65536;
                    break;
                case 17:
                    iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 17);
                    i = 131072;
                    break;
                default:
                    throw new C36256HLg(iAMp);
            }
            i2 |= i;
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x013c  */
    @Override // p000X.InterfaceC874545e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        FxCalAccountWithSwitcherInfo fxCalAccountWithSwitcherInfo = (FxCalAccountWithSwitcherInfo) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, fxCalAccountWithSwitcherInfo);
        SerialDescriptor serialDescriptor = A00;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || !C24750yX.areEqual(fxCalAccountWithSwitcherInfo.A05, "")) {
            oz0ABO.ARA(fxCalAccountWithSwitcherInfo.A05, serialDescriptor, 0);
            if (zD7h) {
                oz0ABO.AR5(fxCalAccountWithSwitcherInfo.A07, C5IV.A01, serialDescriptor, zA0Q ? 1 : 0);
            } else if (!C24750yX.areEqual(fxCalAccountWithSwitcherInfo.A07, "")) {
            }
        }
        if (zD7h || !C24750yX.areEqual(fxCalAccountWithSwitcherInfo.A09, "")) {
            oz0ABO.AR5(fxCalAccountWithSwitcherInfo.A09, C5IV.A01, serialDescriptor, 2);
        }
        if (zD7h || !C24750yX.areEqual(fxCalAccountWithSwitcherInfo.A0D, "")) {
            oz0ABO.AR5(fxCalAccountWithSwitcherInfo.A0D, C5IV.A01, serialDescriptor, 3);
        }
        if (zD7h || !C24750yX.areEqual(fxCalAccountWithSwitcherInfo.A08, "")) {
            oz0ABO.AR5(fxCalAccountWithSwitcherInfo.A08, C5IV.A01, serialDescriptor, 4);
        }
        if (zD7h || fxCalAccountWithSwitcherInfo.A00 != 0) {
            oz0ABO.AR1(serialDescriptor, 5, fxCalAccountWithSwitcherInfo.A00);
        }
        if (zD7h || fxCalAccountWithSwitcherInfo.A04 != 0) {
            oz0ABO.AR1(serialDescriptor, 6, fxCalAccountWithSwitcherInfo.A04);
        }
        if (zD7h || fxCalAccountWithSwitcherInfo.A02 != 0) {
            oz0ABO.AR1(serialDescriptor, 7, fxCalAccountWithSwitcherInfo.A02);
        }
        if (zD7h || !C24750yX.areEqual(fxCalAccountWithSwitcherInfo.A0C, "")) {
            oz0ABO.AR5(fxCalAccountWithSwitcherInfo.A0C, C5IV.A01, serialDescriptor, 8);
        }
        if (zD7h || fxCalAccountWithSwitcherInfo.A0F) {
            oz0ABO.AQs(serialDescriptor, 9, fxCalAccountWithSwitcherInfo.A0F);
        }
        if (zD7h || !C24750yX.areEqual(fxCalAccountWithSwitcherInfo.A0A, "")) {
            oz0ABO.AR5(fxCalAccountWithSwitcherInfo.A0A, C5IV.A01, serialDescriptor, 10);
        }
        if (zD7h || fxCalAccountWithSwitcherInfo.A03 != 0) {
            oz0ABO.AR1(serialDescriptor, 11, fxCalAccountWithSwitcherInfo.A03);
        }
        if (zD7h || !C24750yX.areEqual(fxCalAccountWithSwitcherInfo.A0E, new SwitcherCategorizedNotifMap(0, 0, 0, 0, 0, 0, 0, 0, 0))) {
            oz0ABO.AR6(fxCalAccountWithSwitcherInfo.A0E, OJJ.A01, serialDescriptor, 12);
        }
        if (zD7h || !C24750yX.areEqual(fxCalAccountWithSwitcherInfo.A0B, "")) {
            oz0ABO.AR5(fxCalAccountWithSwitcherInfo.A0B, C5IV.A01, serialDescriptor, 13);
        }
        if (zD7h || fxCalAccountWithSwitcherInfo.A0G) {
            oz0ABO.AQs(serialDescriptor, 14, fxCalAccountWithSwitcherInfo.A0G);
        }
        if (zD7h || fxCalAccountWithSwitcherInfo.A0H) {
            oz0ABO.AQs(serialDescriptor, 15, fxCalAccountWithSwitcherInfo.A0H);
        }
        if (zD7h || !C24750yX.areEqual(fxCalAccountWithSwitcherInfo.A06, "")) {
            oz0ABO.AR5(fxCalAccountWithSwitcherInfo.A06, C5IV.A01, serialDescriptor, 16);
        }
        if (zD7h || fxCalAccountWithSwitcherInfo.A01 != 0) {
            oz0ABO.AR1(serialDescriptor, 17, fxCalAccountWithSwitcherInfo.A01);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
