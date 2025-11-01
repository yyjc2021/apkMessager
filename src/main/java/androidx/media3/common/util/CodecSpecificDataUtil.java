package androidx.media3.common.util;

import android.util.Pair;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikConstants;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import com.mapbox.android.accounts.p125v1.MapboxAccounts;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p000X.AbstractC10760Rg;
import p000X.AbstractC116545dq;
import p000X.AbstractC116985ea;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C132756Mc;
import p000X.C133286Oe;
import p000X.C18P;

/* loaded from: classes4.dex */
public abstract class CodecSpecificDataUtil {
    public static final byte[] A01 = {0, 0, 0, 1};
    public static final String[] A02 = {"", "A", "B", "C"};
    public static final Pattern A00 = Pattern.compile("^\\D?(\\d+)$");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x032e, code lost:
    
        if (r2.equals("L30") == false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x014a, code lost:
    
        if (r2.equals("04") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0182, code lost:
    
        if (r1 != null) goto L440;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x05d6: INVOKE (r10 I:java.lang.String), (r0 I:java.lang.String) STATIC call: X.5dq.A04(java.lang.String, java.lang.String):void A[MD:(java.lang.String, java.lang.String):void (m)], block:B:405:0x05d2 */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0677: INVOKE (r0 I:java.lang.String) = (r10 I:java.lang.String), (r2 I:java.lang.String) STATIC call: X.0Rg.A0Z(java.lang.String, java.lang.String):java.lang.String A[MD:(java.lang.String, java.lang.String):java.lang.String (m)], block:B:442:0x0677 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x067b: INVOKE (r5 I:java.lang.String), (r0 I:java.lang.String) STATIC call: X.5dq.A04(java.lang.String, java.lang.String):void A[MD:(java.lang.String, java.lang.String):void (m)], block:B:442:0x0677 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x05d2: INVOKE (r0 I:java.lang.String) = (r9 I:java.lang.String), (r2 I:java.lang.String) STATIC call: X.0Rg.A0Z(java.lang.String, java.lang.String):java.lang.String A[MD:(java.lang.String, java.lang.String):java.lang.String (m)], block:B:405:0x05d2 */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x038c A[PHI: r7 r10
      0x038c: PHI (r7v13 java.lang.String) = (r7v9 java.lang.String), (r7v9 java.lang.String), (r7v15 java.lang.String), (r7v15 java.lang.String) binds: [B:133:0x01f1, B:135:0x0200, B:7:0x001d, B:9:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x038c: PHI (r10v13 java.lang.String) = (r10v8 java.lang.String), (r10v8 java.lang.String), (r10v17 java.lang.String), (r10v17 java.lang.String) binds: [B:133:0x01f1, B:135:0x0200, B:7:0x001d, B:9:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair A00(C132756Mc c132756Mc) throws NumberFormatException {
        String strA0Z;
        String strA04;
        String strA0Z2;
        String strA042;
        String str;
        String str2;
        int i;
        int iA01;
        StringBuilder sbA0k;
        int i2;
        int iA012;
        int iValueOf;
        int iValueOf2;
        StringBuilder sbA0k2;
        String str3;
        String string;
        String str4;
        String str5;
        int iA013;
        int iA014;
        StringBuilder sbA0k3;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        int iValueOf3;
        int i3;
        String strGroup = c132756Mc.A0W;
        Pair pair = null;
        if (strGroup != null) {
            String[] strArrSplit = strGroup.split("\\.");
            if ("video/dolby-vision".equals(c132756Mc.A0b)) {
                str10 = "Ignoring malformed Dolby Vision codec string: ";
                str5 = "CodecSpecificDataUtil";
                if (strArrSplit.length >= 3) {
                    Matcher matcher = A00.matcher(strArrSplit[1]);
                    if (matcher.matches()) {
                        strGroup = matcher.group(1);
                        if (strGroup != null) {
                            int i4 = 8;
                            switch (strGroup.hashCode()) {
                                case 1536:
                                    if (strGroup.equals(MapboxAccounts.SKU_ID_MAPS_MAUS)) {
                                        iValueOf = 1;
                                        if (iValueOf != null) {
                                            strGroup = strArrSplit[2];
                                            if (strGroup != null) {
                                                switch (strGroup.hashCode()) {
                                                    case 1537:
                                                        if (strGroup.equals("01")) {
                                                            iValueOf2 = 1;
                                                            break;
                                                        }
                                                        break;
                                                    case 1538:
                                                        if (strGroup.equals(MapboxAccounts.SKU_ID_NAVIGATION_MAUS)) {
                                                            iValueOf2 = 2;
                                                            break;
                                                        }
                                                        break;
                                                    case 1539:
                                                        if (strGroup.equals(MapboxAccounts.SKU_ID_NAVIGATION_TRIPS)) {
                                                            iValueOf2 = 4;
                                                            break;
                                                        }
                                                        break;
                                                    case 1540:
                                                        break;
                                                    case 1541:
                                                        if (strGroup.equals("05")) {
                                                            i4 = 16;
                                                            iValueOf2 = Integer.valueOf(i4);
                                                            break;
                                                        }
                                                        break;
                                                    case 1542:
                                                        if (strGroup.equals("06")) {
                                                            i4 = 32;
                                                            iValueOf2 = Integer.valueOf(i4);
                                                            break;
                                                        }
                                                        break;
                                                    case 1543:
                                                        if (strGroup.equals("07")) {
                                                            i4 = 64;
                                                            iValueOf2 = Integer.valueOf(i4);
                                                            break;
                                                        }
                                                        break;
                                                    case 1544:
                                                        if (strGroup.equals("08")) {
                                                            i4 = 128;
                                                            iValueOf2 = Integer.valueOf(i4);
                                                            break;
                                                        }
                                                        break;
                                                    case 1545:
                                                        if (strGroup.equals("09")) {
                                                            i4 = 256;
                                                            iValueOf2 = Integer.valueOf(i4);
                                                            break;
                                                        }
                                                        break;
                                                    case 1567:
                                                        if (strGroup.equals("10")) {
                                                            i4 = 512;
                                                            iValueOf2 = Integer.valueOf(i4);
                                                            break;
                                                        }
                                                        break;
                                                    case 1568:
                                                        if (strGroup.equals("11")) {
                                                            i4 = 1024;
                                                            iValueOf2 = Integer.valueOf(i4);
                                                            break;
                                                        }
                                                        break;
                                                    case 1569:
                                                        if (strGroup.equals("12")) {
                                                            i4 = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                                                            iValueOf2 = Integer.valueOf(i4);
                                                            break;
                                                        }
                                                        break;
                                                    case 1570:
                                                        if (strGroup.equals("13")) {
                                                            i4 = 4096;
                                                            iValueOf2 = Integer.valueOf(i4);
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                            sbA0k3 = AnonymousClass001.A0k();
                                            str10 = "Unknown Dolby Vision level string: ";
                                            break;
                                        }
                                    }
                                    sbA0k3 = AnonymousClass001.A0k();
                                    str10 = "Unknown Dolby Vision profile string: ";
                                    break;
                                case 1537:
                                    if (strGroup.equals("01")) {
                                        iValueOf = 2;
                                        if (iValueOf != null) {
                                        }
                                    }
                                    sbA0k3 = AnonymousClass001.A0k();
                                    str10 = "Unknown Dolby Vision profile string: ";
                                    break;
                                case 1538:
                                    if (strGroup.equals(MapboxAccounts.SKU_ID_NAVIGATION_MAUS)) {
                                        iValueOf = 4;
                                        if (iValueOf != null) {
                                        }
                                    }
                                    sbA0k3 = AnonymousClass001.A0k();
                                    str10 = "Unknown Dolby Vision profile string: ";
                                    break;
                                case 1539:
                                    if (strGroup.equals(MapboxAccounts.SKU_ID_NAVIGATION_TRIPS)) {
                                        iValueOf = 8;
                                        if (iValueOf != null) {
                                        }
                                    }
                                    sbA0k3 = AnonymousClass001.A0k();
                                    str10 = "Unknown Dolby Vision profile string: ";
                                    break;
                                case 1540:
                                    if (strGroup.equals("04")) {
                                        i3 = 16;
                                        iValueOf = Integer.valueOf(i3);
                                        if (iValueOf != null) {
                                        }
                                    }
                                    sbA0k3 = AnonymousClass001.A0k();
                                    str10 = "Unknown Dolby Vision profile string: ";
                                    break;
                                case 1541:
                                    if (strGroup.equals("05")) {
                                        i3 = 32;
                                        iValueOf = Integer.valueOf(i3);
                                        if (iValueOf != null) {
                                        }
                                    }
                                    sbA0k3 = AnonymousClass001.A0k();
                                    str10 = "Unknown Dolby Vision profile string: ";
                                    break;
                                case 1542:
                                    if (strGroup.equals("06")) {
                                        i3 = 64;
                                        iValueOf = Integer.valueOf(i3);
                                        if (iValueOf != null) {
                                        }
                                    }
                                    sbA0k3 = AnonymousClass001.A0k();
                                    str10 = "Unknown Dolby Vision profile string: ";
                                    break;
                                case 1543:
                                    if (strGroup.equals("07")) {
                                        i3 = 128;
                                        iValueOf = Integer.valueOf(i3);
                                        if (iValueOf != null) {
                                        }
                                    }
                                    sbA0k3 = AnonymousClass001.A0k();
                                    str10 = "Unknown Dolby Vision profile string: ";
                                    break;
                                case 1544:
                                    if (strGroup.equals("08")) {
                                        i3 = 256;
                                        iValueOf = Integer.valueOf(i3);
                                        if (iValueOf != null) {
                                        }
                                    }
                                    sbA0k3 = AnonymousClass001.A0k();
                                    str10 = "Unknown Dolby Vision profile string: ";
                                    break;
                                case 1545:
                                    if (strGroup.equals("09")) {
                                        i3 = 512;
                                        iValueOf = Integer.valueOf(i3);
                                        if (iValueOf != null) {
                                        }
                                    }
                                    sbA0k3 = AnonymousClass001.A0k();
                                    str10 = "Unknown Dolby Vision profile string: ";
                                    break;
                                case 1567:
                                    if (strGroup.equals("10")) {
                                        i3 = 1024;
                                        iValueOf = Integer.valueOf(i3);
                                        if (iValueOf != null) {
                                        }
                                    }
                                    sbA0k3 = AnonymousClass001.A0k();
                                    str10 = "Unknown Dolby Vision profile string: ";
                                    break;
                                default:
                                    sbA0k3 = AnonymousClass001.A0k();
                                    str10 = "Unknown Dolby Vision profile string: ";
                                    break;
                            }
                        }
                    } else {
                        sbA0k3 = AnonymousClass001.A0k();
                    }
                    sbA0k3.append(str10);
                    sbA0k3.append(strGroup);
                    AbstractC116545dq.A04(str5, sbA0k3.toString());
                }
            } else {
                String str11 = strArrSplit[0];
                try {
                    try {
                        switch (str11.hashCode()) {
                            case 2986313:
                                if (str11.equals("ac-4")) {
                                    str4 = "Ignoring malformed AC-4 codec string: ";
                                    str5 = "CodecSpecificDataUtil";
                                    if (strArrSplit.length == 4) {
                                        int iA015 = AbstractC93734aB.A01(1, strArrSplit);
                                        iA013 = AbstractC93734aB.A01(2, strArrSplit);
                                        iA014 = AbstractC93734aB.A01(3, strArrSplit);
                                        if (iA015 == 0) {
                                            i = 257;
                                            if (iA013 != 0) {
                                                i = -1;
                                            }
                                            if (i == -1) {
                                            }
                                        } else if (iA015 == 1) {
                                            if (iA013 == 0) {
                                                i = 513;
                                            } else {
                                                i = 514;
                                                if (iA013 != 1) {
                                                }
                                            }
                                            if (i == -1) {
                                            }
                                        } else if (iA015 != 2) {
                                            i = -1;
                                            if (i == -1) {
                                                iA01 = 1;
                                                if (iA014 != 0) {
                                                    if (iA014 != 1) {
                                                        iA01 = 4;
                                                        if (iA014 != 2) {
                                                            if (iA014 != 3) {
                                                                iA01 = 16;
                                                                if (iA014 != 4) {
                                                                    iA01 = -1;
                                                                }
                                                            } else {
                                                                iA01 = 8;
                                                            }
                                                        }
                                                    } else {
                                                        iA01 = 2;
                                                    }
                                                }
                                                if (iA01 == -1) {
                                                    sbA0k3 = AnonymousClass001.A0k();
                                                    str6 = "Unknown AC-4 level: ";
                                                    sbA0k3.append(str6);
                                                    sbA0k3.append(iA014);
                                                    AbstractC116545dq.A04(str5, sbA0k3.toString());
                                                }
                                                iValueOf = Integer.valueOf(i);
                                                iValueOf2 = Integer.valueOf(iA01);
                                                break;
                                            } else {
                                                sbA0k3 = AnonymousClass001.A0k();
                                                sbA0k3.append("Unknown AC-4 profile: ");
                                                sbA0k3.append(iA015);
                                                str7 = ".";
                                                sbA0k3.append(str7);
                                                sbA0k3.append(iA013);
                                                AbstractC116545dq.A04(str5, sbA0k3.toString());
                                                break;
                                            }
                                        } else {
                                            if (iA013 == 1) {
                                                i = 1026;
                                            } else {
                                                i = 1028;
                                                if (iA013 != 2) {
                                                }
                                            }
                                            if (i == -1) {
                                            }
                                        }
                                    }
                                    sbA0k3 = AnonymousClass001.A0n(str4);
                                    sbA0k3.append(strGroup);
                                    AbstractC116545dq.A04(str5, sbA0k3.toString());
                                }
                                break;
                            case 3004662:
                                if (str11.equals("av01")) {
                                    C133286Oe c133286Oe = c132756Mc.A0S;
                                    str = "Ignoring malformed AV1 codec string: ";
                                    str2 = "CodecSpecificDataUtil";
                                    if (strArrSplit.length >= 4) {
                                        int iA016 = AbstractC93734aB.A01(1, strArrSplit);
                                        int i5 = Integer.parseInt(strArrSplit[2].substring(0, 2));
                                        int iA017 = AbstractC93734aB.A01(3, strArrSplit);
                                        if (iA016 != 0) {
                                            sbA0k = AnonymousClass001.A0k();
                                            sbA0k.append("Unknown AV1 profile: ");
                                            sbA0k.append(iA016);
                                        } else if (iA017 == 8 || iA017 == 10) {
                                            i = iA017 != 8 ? (c133286Oe == null || !(c133286Oe.A06 != null || (i2 = c133286Oe.A04) == 7 || i2 == 6)) ? 2 : 4096 : 1;
                                            iA01 = AbstractC93764aE.A01(i5);
                                            if (iA01 == -1) {
                                                sbA0k = AnonymousClass001.A0k();
                                                sbA0k.append("Unknown AV1 level: ");
                                                sbA0k.append(i5);
                                            }
                                            iValueOf = Integer.valueOf(i);
                                            iValueOf2 = Integer.valueOf(iA01);
                                            break;
                                        } else {
                                            sbA0k = AnonymousClass001.A0k();
                                            sbA0k.append("Unknown AV1 bit depth: ");
                                            sbA0k.append(iA017);
                                        }
                                    } else {
                                        sbA0k = AnonymousClass001.A0n(str);
                                        sbA0k.append(strGroup);
                                    }
                                    string = sbA0k.toString();
                                    AbstractC116545dq.A04(str2, string);
                                    break;
                                }
                                break;
                            case 3006243:
                                str8 = "avc1";
                                if (str11.equals(str8)) {
                                    int length = strArrSplit.length;
                                    str4 = "Ignoring malformed AVC codec string: ";
                                    str5 = "CodecSpecificDataUtil";
                                    if (length >= 2) {
                                        String str12 = strArrSplit[1];
                                        if (str12.length() != 6) {
                                            if (length < 3) {
                                                AbstractC116545dq.A04("CodecSpecificDataUtil", AbstractC10760Rg.A0Z("Ignoring malformed AVC codec string: ", strGroup));
                                                break;
                                            } else {
                                                iA014 = Integer.parseInt(str12);
                                                iA013 = AbstractC93734aB.A01(2, strArrSplit);
                                            }
                                        } else {
                                            iA014 = Integer.parseInt(str12.substring(0, 2), 16);
                                            iA013 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                                        }
                                        if (iA014 == 66) {
                                            i = 1;
                                        } else if (iA014 == 77) {
                                            i = 2;
                                        } else if (iA014 == 88) {
                                            i = 4;
                                        } else if (iA014 == 100) {
                                            i = 8;
                                        } else if (iA014 == 110) {
                                            i = 16;
                                        } else if (iA014 != 122) {
                                            i = 64;
                                            if (iA014 != 244) {
                                                i = -1;
                                            }
                                        } else {
                                            i = 32;
                                        }
                                        if (i != -1) {
                                            switch (iA013) {
                                                case 10:
                                                    iA01 = 1;
                                                    break;
                                                case 11:
                                                    iA01 = 4;
                                                    break;
                                                case 12:
                                                    iA01 = 8;
                                                    break;
                                                case 13:
                                                    iA01 = 16;
                                                    break;
                                                default:
                                                    switch (iA013) {
                                                        case 20:
                                                            iA01 = 32;
                                                            break;
                                                        case 21:
                                                            iA01 = 64;
                                                            break;
                                                        case 22:
                                                            iA01 = 128;
                                                            break;
                                                        default:
                                                            switch (iA013) {
                                                                case 30:
                                                                    iA01 = 256;
                                                                    break;
                                                                case 31:
                                                                    iA01 = 512;
                                                                    break;
                                                                case 32:
                                                                    iA01 = 1024;
                                                                    break;
                                                                default:
                                                                    switch (iA013) {
                                                                        case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                                                                            iA01 = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                                                                            break;
                                                                        case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                                                                            iA01 = 4096;
                                                                            break;
                                                                        case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                                                                            iA01 = Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                                                                            break;
                                                                        default:
                                                                            switch (iA013) {
                                                                                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                                                                                    iA01 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
                                                                                    break;
                                                                                case 51:
                                                                                    iA01 = Constants.LOAD_RESULT_PGO;
                                                                                    break;
                                                                                case 52:
                                                                                    iA01 = 65536;
                                                                                    break;
                                                                                default:
                                                                                    iA01 = -1;
                                                                                    break;
                                                                            }
                                                                    }
                                                            }
                                                    }
                                            }
                                            if (iA01 == -1) {
                                                sbA0k3 = AnonymousClass001.A0k();
                                                str7 = "Unknown AVC level: ";
                                                sbA0k3.append(str7);
                                                sbA0k3.append(iA013);
                                                AbstractC116545dq.A04(str5, sbA0k3.toString());
                                            }
                                            iValueOf = Integer.valueOf(i);
                                            iValueOf2 = Integer.valueOf(iA01);
                                            break;
                                        } else {
                                            sbA0k3 = AnonymousClass001.A0k();
                                            str6 = "Unknown AVC profile: ";
                                            sbA0k3.append(str6);
                                            sbA0k3.append(iA014);
                                            AbstractC116545dq.A04(str5, sbA0k3.toString());
                                            break;
                                        }
                                    }
                                    sbA0k3 = AnonymousClass001.A0n(str4);
                                    sbA0k3.append(strGroup);
                                    AbstractC116545dq.A04(str5, sbA0k3.toString());
                                }
                                break;
                            case 3006244:
                                str8 = "avc2";
                                if (str11.equals(str8)) {
                                }
                                break;
                            case 3199032:
                                str9 = "hev1";
                                if (str11.equals(str9)) {
                                    C133286Oe c133286Oe2 = c132756Mc.A0S;
                                    str10 = "Ignoring malformed HEVC codec string: ";
                                    str5 = "CodecSpecificDataUtil";
                                    if (strArrSplit.length >= 4) {
                                        int i6 = 1;
                                        Matcher matcher2 = A00.matcher(strArrSplit[1]);
                                        if (matcher2.matches()) {
                                            strGroup = matcher2.group(1);
                                            if (ConstantsKt.CAMERA_ID_BACK.equals(strGroup)) {
                                                strGroup = strArrSplit[3];
                                                if (strGroup != null) {
                                                }
                                                sbA0k3 = AnonymousClass001.A0k();
                                                str10 = "Unknown HEVC level string: ";
                                            } else {
                                                i6 = 6;
                                                if ("2".equals(strGroup)) {
                                                    if (c133286Oe2 != null) {
                                                        i6 = 4096;
                                                        if (c133286Oe2.A04 != 6) {
                                                            i6 = 2;
                                                        }
                                                    }
                                                } else if (!"6".equals(strGroup)) {
                                                    sbA0k3 = AnonymousClass001.A0k();
                                                    str10 = "Unknown HEVC profile string: ";
                                                }
                                                strGroup = strArrSplit[3];
                                                if (strGroup != null) {
                                                    int i7 = 1;
                                                    switch (strGroup.hashCode()) {
                                                        case 70821:
                                                            if (strGroup.equals("H30")) {
                                                                iValueOf3 = 2;
                                                                if (iValueOf3 != null) {
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 70914:
                                                            if (strGroup.equals("H60")) {
                                                                iValueOf3 = 8;
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                        case 70917:
                                                            if (strGroup.equals("H63")) {
                                                                i7 = 32;
                                                                iValueOf3 = Integer.valueOf(i7);
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                        case 71007:
                                                            if (strGroup.equals("H90")) {
                                                                i7 = 128;
                                                                iValueOf3 = Integer.valueOf(i7);
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                        case 71010:
                                                            if (strGroup.equals("H93")) {
                                                                i7 = 512;
                                                                iValueOf3 = Integer.valueOf(i7);
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                        case 74665:
                                                            break;
                                                        case 74758:
                                                            if (strGroup.equals("L60")) {
                                                                iValueOf3 = 4;
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                        case 74761:
                                                            if (strGroup.equals("L63")) {
                                                                iValueOf3 = 16;
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                        case 74851:
                                                            if (strGroup.equals("L90")) {
                                                                i7 = 64;
                                                                iValueOf3 = Integer.valueOf(i7);
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                        case 74854:
                                                            if (strGroup.equals("L93")) {
                                                                i7 = 256;
                                                                iValueOf3 = Integer.valueOf(i7);
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                        case 2193639:
                                                            if (strGroup.equals("H120")) {
                                                                i7 = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                                                                iValueOf3 = Integer.valueOf(i7);
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                        case 2193642:
                                                            if (strGroup.equals("H123")) {
                                                                i7 = Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                                                                iValueOf3 = Integer.valueOf(i7);
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                        case 2193732:
                                                            if (strGroup.equals("H150")) {
                                                                i7 = Constants.LOAD_RESULT_PGO;
                                                                iValueOf3 = Integer.valueOf(i7);
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                        case 2193735:
                                                            if (strGroup.equals("H153")) {
                                                                i7 = 131072;
                                                                iValueOf3 = Integer.valueOf(i7);
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                        case 2193738:
                                                            if (strGroup.equals("H156")) {
                                                                i7 = Constants.LOAD_RESULT_WITH_VDEX_ODEX;
                                                                iValueOf3 = Integer.valueOf(i7);
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                        case 2193825:
                                                            if (strGroup.equals("H180")) {
                                                                i7 = 2097152;
                                                                iValueOf3 = Integer.valueOf(i7);
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                        case 2193828:
                                                            if (strGroup.equals("H183")) {
                                                                i7 = DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE;
                                                                iValueOf3 = Integer.valueOf(i7);
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                        case 2193831:
                                                            if (strGroup.equals("H186")) {
                                                                i7 = 33554432;
                                                                iValueOf3 = Integer.valueOf(i7);
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                        case 2312803:
                                                            if (strGroup.equals("L120")) {
                                                                i7 = 1024;
                                                                iValueOf3 = Integer.valueOf(i7);
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                        case 2312806:
                                                            if (strGroup.equals("L123")) {
                                                                i7 = 4096;
                                                                iValueOf3 = Integer.valueOf(i7);
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                        case 2312896:
                                                            if (strGroup.equals("L150")) {
                                                                i7 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
                                                                iValueOf3 = Integer.valueOf(i7);
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                        case 2312899:
                                                            if (strGroup.equals("L153")) {
                                                                i7 = 65536;
                                                                iValueOf3 = Integer.valueOf(i7);
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                        case 2312902:
                                                            if (strGroup.equals("L156")) {
                                                                i7 = Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED;
                                                                iValueOf3 = Integer.valueOf(i7);
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                        case 2312989:
                                                            if (strGroup.equals("L180")) {
                                                                i7 = Constants.LOAD_RESULT_NEED_REOPTIMIZATION;
                                                                iValueOf3 = Integer.valueOf(i7);
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                        case 2312992:
                                                            if (strGroup.equals("L183")) {
                                                                i7 = 4194304;
                                                                iValueOf3 = Integer.valueOf(i7);
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                        case 2312995:
                                                            if (strGroup.equals("L186")) {
                                                                i7 = EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING;
                                                                iValueOf3 = Integer.valueOf(i7);
                                                                if (iValueOf3 != null) {
                                                                }
                                                            }
                                                            break;
                                                    }
                                                }
                                                sbA0k3 = AnonymousClass001.A0k();
                                                str10 = "Unknown HEVC level string: ";
                                            }
                                        }
                                        sbA0k3.append(str10);
                                        sbA0k3.append(strGroup);
                                        AbstractC116545dq.A04(str5, sbA0k3.toString());
                                        break;
                                    }
                                }
                                break;
                            case 3214780:
                                str9 = "hvc1";
                                if (str11.equals(str9)) {
                                }
                                break;
                            case 3224753:
                                if (str11.equals("iamf")) {
                                    int i8 = 4;
                                    if (strArrSplit.length < 4) {
                                        sbA0k2 = AnonymousClass001.A0k();
                                        str3 = "Ignoring malformed IAMF codec string: ";
                                    } else {
                                        try {
                                            iA012 = 1 << (AbstractC93734aB.A01(1, strArrSplit) + 16);
                                            strGroup = strArrSplit[3];
                                            switch (strGroup) {
                                                case "Opus":
                                                    i8 = 1;
                                                    iValueOf = Integer.valueOf(16777216 | iA012 | i8);
                                                    iValueOf2 = 0;
                                                    break;
                                                case "fLaC":
                                                    iValueOf = Integer.valueOf(16777216 | iA012 | i8);
                                                    iValueOf2 = 0;
                                                    break;
                                                case "ipcm":
                                                    i8 = 8;
                                                    iValueOf = Integer.valueOf(16777216 | iA012 | i8);
                                                    iValueOf2 = 0;
                                                    break;
                                                case "mp4a":
                                                    i8 = 2;
                                                    iValueOf = Integer.valueOf(16777216 | iA012 | i8);
                                                    iValueOf2 = 0;
                                                    break;
                                                default:
                                                    sbA0k2 = AnonymousClass001.A0k();
                                                    str3 = "Ignoring unknown codec identifier for IAMF auxiliary profile: ";
                                                    break;
                                            }
                                        } catch (NumberFormatException e) {
                                            AbstractC116545dq.A06("CodecSpecificDataUtil", AbstractC10760Rg.A0Z("Ignoring malformed primary profile in IAMF codec string: ", strArrSplit[1]), e);
                                            return null;
                                        }
                                    }
                                    AbstractC116545dq.A04("CodecSpecificDataUtil", C18P.A0n(str3, strGroup, sbA0k2));
                                    break;
                                }
                                break;
                            case 3356560:
                                if (str11.equals("mp4a")) {
                                    str = "Ignoring malformed MP4A codec string: ";
                                    str2 = "CodecSpecificDataUtil";
                                    if (strArrSplit.length == 3) {
                                        if ("audio/mp4a-latm".equals(AbstractC116985ea.A01(Integer.parseInt(strArrSplit[1], 16)))) {
                                            int iA018 = AbstractC93734aB.A01(2, strArrSplit);
                                            int i9 = 17;
                                            if (iA018 != 17) {
                                                i9 = 20;
                                                if (iA018 != 20) {
                                                    i9 = 23;
                                                    if (iA018 != 23) {
                                                        i9 = 29;
                                                        if (iA018 != 29) {
                                                            i9 = 39;
                                                            if (iA018 != 39) {
                                                                i9 = 42;
                                                                if (iA018 != 42) {
                                                                    switch (iA018) {
                                                                        case 1:
                                                                            i9 = 1;
                                                                            break;
                                                                        case 2:
                                                                            i9 = 2;
                                                                            break;
                                                                        case 3:
                                                                            i9 = 3;
                                                                            break;
                                                                        case 4:
                                                                            i9 = 4;
                                                                            break;
                                                                        case 5:
                                                                            i9 = 5;
                                                                            break;
                                                                        case 6:
                                                                            i9 = 6;
                                                                            break;
                                                                        default:
                                                                            i9 = -1;
                                                                            break;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            if (i9 != -1) {
                                                break;
                                            }
                                        }
                                    }
                                    sbA0k = AnonymousClass001.A0n(str);
                                    sbA0k.append(strGroup);
                                    string = sbA0k.toString();
                                    AbstractC116545dq.A04(str2, string);
                                    break;
                                }
                                break;
                            case 3475740:
                                if (str11.equals("s263")) {
                                    pair = new Pair(1, 1);
                                    str2 = "CodecSpecificDataUtil";
                                    if (strArrSplit.length >= 3) {
                                        break;
                                    } else {
                                        string = AbstractC10760Rg.A0Z("Ignoring malformed H263 codec string: ", strGroup);
                                        AbstractC116545dq.A04(str2, string);
                                        break;
                                    }
                                }
                                break;
                            case 3624515:
                                if (str11.equals("vp09")) {
                                    str4 = "Ignoring malformed VP9 codec string: ";
                                    str5 = "CodecSpecificDataUtil";
                                    if (strArrSplit.length >= 3) {
                                        iA013 = AbstractC93734aB.A01(1, strArrSplit);
                                        iA014 = AbstractC93734aB.A01(2, strArrSplit);
                                        if (iA013 == 0) {
                                            i = 1;
                                        } else if (iA013 == 1) {
                                            i = 2;
                                        } else if (iA013 != 2) {
                                            i = 8;
                                            if (iA013 != 3) {
                                                i = -1;
                                            }
                                        } else {
                                            i = 4;
                                        }
                                        if (i != -1) {
                                            iA01 = iA014 != 10 ? AbstractC93764aE.A0f(iA014) : 1;
                                            if (iA01 == -1) {
                                                sbA0k3 = AnonymousClass001.A0k();
                                                str6 = "Unknown VP9 level: ";
                                                sbA0k3.append(str6);
                                                sbA0k3.append(iA014);
                                                AbstractC116545dq.A04(str5, sbA0k3.toString());
                                            }
                                            iValueOf = Integer.valueOf(i);
                                            iValueOf2 = Integer.valueOf(iA01);
                                            break;
                                        } else {
                                            sbA0k3 = AnonymousClass001.A0k();
                                            str7 = "Unknown VP9 profile: ";
                                            sbA0k3.append(str7);
                                            sbA0k3.append(iA013);
                                            AbstractC116545dq.A04(str5, sbA0k3.toString());
                                            break;
                                        }
                                    }
                                    sbA0k3 = AnonymousClass001.A0n(str4);
                                    sbA0k3.append(strGroup);
                                    AbstractC116545dq.A04(str5, sbA0k3.toString());
                                }
                                break;
                        }
                    } catch (NumberFormatException unused) {
                        AbstractC116545dq.A04(strA04, AbstractC10760Rg.A0Z(strA0Z, strGroup));
                        return null;
                    }
                } catch (NumberFormatException unused2) {
                    AbstractC116545dq.A04(strA042, AbstractC10760Rg.A0Z(strA0Z2, strGroup));
                    return null;
                }
            }
        }
        return null;
    }

    public static ImmutableList A01(byte b, byte b2, byte b3, byte b4) {
        return ImmutableList.m411of((Object) new byte[]{1, 1, b, 2, 1, b2, 3, 1, b3, 4, 1, b4});
    }

    public static String A02(int[] iArr, int i, int i2, int i3, int i4, boolean z) {
        StringBuilder sbA0o = AnonymousClass001.A0o(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", A02[i], Integer.valueOf(i2), Integer.valueOf(i3), Character.valueOf(z ? 'H' : 'L'), Integer.valueOf(i4)));
        int length = iArr.length;
        while (true) {
            if (length <= 0) {
                break;
            }
            if (iArr[length - 1] == 0) {
                length--;
            } else {
                int i5 = 0;
                do {
                    sbA0o.append(String.format(".%02X", AnonymousClass001.A1Z(iArr[i5])));
                    i5++;
                } while (i5 < length);
            }
        }
        return sbA0o.toString();
    }
}
