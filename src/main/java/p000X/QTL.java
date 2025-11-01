package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.mapbox.mapboxsdk.C0424R;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QTL {
    /* JADX WARN: Code restructure failed: missing block: B:152:0x01d5, code lost:
    
        if (r1 != false) goto L153;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PTC A00(C45843Ll8 c45843Ll8) throws NumberFormatException {
        String strA0n;
        PjR pjR;
        PSU psuNewBuilder = PTC.newBuilder();
        C24750yX.A0C(psuNewBuilder);
        String strA0m = c45843Ll8.A0m();
        if (strA0m == null) {
            strA0m = "";
        }
        PTC ptcA01 = A01(psuNewBuilder);
        ptcA01.A01 |= 1;
        ptcA01.A09 = strA0m;
        String strA0t = c45843Ll8.A0t(152890366);
        if (strA0t == null) {
            strA0t = "";
        }
        PTC ptcA012 = A01(psuNewBuilder);
        ptcA012.A01 |= 2;
        ptcA012.A0B = strA0t;
        C2TI c2ti = (C2TI) c45843Ll8.A0h(C2TI.A0W, 1931046991);
        if (c2ti != null) {
            switch (c2ti.ordinal()) {
                case 23:
                    pjR = PjR.FOLDER;
                    break;
                case 25:
                    pjR = PjR.OPEN_GROUP;
                    break;
                case 28:
                    pjR = PjR.MARKETPLACE;
                    break;
                case 31:
                    pjR = PjR.OPEN_ONE_TO_ONE;
                    break;
                case 36:
                    pjR = PjR.E2EE_OVER_WA_GROUP;
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    pjR = PjR.E2EE_OVER_WA_ONE_TO_ONE;
                    break;
                default:
                    pjR = PjR.UNKNOWN_THREAD_TYPE;
                    break;
            }
            PTC ptcA013 = A01(psuNewBuilder);
            ptcA013.A04 = pjR.value;
            ptcA013.A01 |= 4;
        }
        Enum enumA0h = c45843Ll8.A0h(SXV.A02, -1268966290);
        C24750yX.A0C(enumA0h);
        PjN pjN = 17 - AbstractC22359AkK.A03((SXV) enumA0h) != 0 ? PjN.UNKNOWN_FOLDER : PjN.INBOX;
        PTC ptcA014 = A01(psuNewBuilder);
        ptcA014.A02 = pjN.value;
        ptcA014.A01 |= 8;
        String strA0t2 = c45843Ll8.A0t(1930845088);
        if (strA0t2 != null) {
            PTC ptcA015 = A01(psuNewBuilder);
            ptcA015.A01 |= 16;
            ptcA015.A0A = strA0t2;
        }
        HT4 ht4 = (HT4) c45843Ll8.A0L(-277615898, C31569Eou.class, -631187026);
        if (ht4 != null && (strA0n = ht4.A0n()) != null) {
            PTC ptcA016 = A01(psuNewBuilder);
            ptcA016.A01 |= 32;
            ptcA016.A0C = strA0n;
        }
        String strA0t3 = c45843Ll8.A0t(-719065162);
        if (strA0t3 == null) {
            strA0t3 = "";
        }
        long j = Long.parseLong(strA0t3);
        PTC ptcA017 = A01(psuNewBuilder);
        ptcA017.A01 |= 64;
        ptcA017.A06 = j;
        String strA0t4 = c45843Ll8.A0t(308051320);
        if (strA0t4 == null) {
            strA0t4 = "";
        }
        long j2 = Long.parseLong(strA0t4);
        PTC ptcA018 = A01(psuNewBuilder);
        ptcA018.A01 |= 128;
        ptcA018.A07 = j2;
        boolean booleanValue = c45843Ll8.getBooleanValue(-376233884);
        PTC ptcA019 = A01(psuNewBuilder);
        ptcA019.A01 |= 256;
        ptcA019.A0E = booleanValue;
        long intValue = c45843Ll8.getIntValue(-808715055);
        PTC ptcA0110 = A01(psuNewBuilder);
        ptcA0110.A01 |= 512;
        ptcA0110.A08 = intValue;
        boolean booleanValue2 = c45843Ll8.getBooleanValue(789942935);
        PTC ptcA0111 = A01(psuNewBuilder);
        ptcA0111.A01 |= 1024;
        ptcA0111.A0D = booleanValue2;
        Ph7 ph7 = (Ph7) c45843Ll8.A0h(Ph7.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1634927073);
        if (ph7 != null) {
            int iOrdinal = ph7.ordinal();
            PjO pjO = iOrdinal != 1 ? iOrdinal != 2 ? PjO.UNKNOWN_APPROVAL_MODE : PjO.OPEN : PjO.APPROVALS;
            PTC ptcA0112 = A01(psuNewBuilder);
            ptcA0112.A00 = pjO.value;
            ptcA0112.A01 |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
        }
        PhC phC = (PhC) c45843Ll8.A0h(PhC.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 817242489);
        if (phC != null) {
            int iOrdinal2 = phC.ordinal();
            PjP pjP = iOrdinal2 != 3 ? iOrdinal2 != 1 ? iOrdinal2 != 2 ? PjP.UNKNOWN_JOIN_REQUEST_APPROVAL_SETTING : PjP.ALL_MEMBERS : PjP.ADMIN_AND_MODERATORS_ONLY : PjP.UNSET;
            PTC ptcA0113 = A01(psuNewBuilder);
            ptcA0113.A03 = pjP.value;
            ptcA0113.A01 |= 4096;
        }
        PhB phB = (PhB) c45843Ll8.A0h(PhB.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1248008426);
        if (phB != null) {
            int iOrdinal3 = phB.ordinal();
            PjQ pjQ = iOrdinal3 != 1 ? iOrdinal3 != 2 ? iOrdinal3 != 3 ? PjQ.UNKNOWN_TYPING_INDICATOR_SETTING : PjQ.ENABLED : PjQ.DISABLED : PjQ.DEFAULT;
            PTC ptcA0114 = A01(psuNewBuilder);
            ptcA0114.A05 = pjQ.value;
            ptcA0114.A01 |= Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
        }
        AbstractC51992PRh abstractC51992PRh = psuNewBuilder.A00;
        if (abstractC51992PRh.A0B()) {
            AbstractC50866Og1.A0b(abstractC51992PRh).Bi4(abstractC51992PRh);
            abstractC51992PRh.A00 &= Integer.MAX_VALUE;
        }
        AbstractC51992PRh abstractC51992PRh2 = psuNewBuilder.A00;
        byte bByteValue = ((Number) abstractC51992PRh2.A0A(C0RG.A00)).byteValue();
        if (bByteValue != 1) {
            if (bByteValue != 0) {
                boolean zBYN = AbstractC50866Og1.A0b(abstractC51992PRh2).BYN(abstractC51992PRh2);
                abstractC51992PRh2.A0A(C0RG.A01);
            }
            C55175Rbo c55175Rbo = new C55175Rbo("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
            c55175Rbo.missingFields = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            throw c55175Rbo;
        }
        return (PTC) abstractC51992PRh2;
    }

    public static PTC A01(PSV psv) {
        psv.A00();
        return (PTC) psv.A00;
    }
}
