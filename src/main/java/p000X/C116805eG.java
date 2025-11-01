package p000X;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.util.Pair;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.media3.common.util.Util;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikConstants;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import com.mapbox.android.accounts.p125v1.MapboxAccounts;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Deprecated
/* renamed from: X.5eG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C116805eG {
    public static final Pattern A00 = Pattern.compile("^\\D?(\\d+)$");
    public static final HashMap A01 = new HashMap();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0182, code lost:
    
        if (r1 != null) goto L364;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x032d, code lost:
    
        if (r2.equals("L30") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x014a, code lost:
    
        if (r2.equals("04") == false) goto L59;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0461: INVOKE (r0 I:java.lang.String) = (r6 I:java.lang.String), (r2 I:java.lang.String) STATIC call: X.0Rg.A0Z(java.lang.String, java.lang.String):java.lang.String A[MD:(java.lang.String, java.lang.String):java.lang.String (m)], block:B:298:0x0461 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x053e: INVOKE (r0 I:java.lang.String) = (r7 I:java.lang.String), (r2 I:java.lang.String) STATIC call: X.0Rg.A0Z(java.lang.String, java.lang.String):java.lang.String A[MD:(java.lang.String, java.lang.String):java.lang.String (m)], block:B:357:0x053e */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0383 A[PHI: r4 r6
      0x0383: PHI (r4v10 java.lang.String) = (r4v5 java.lang.String), (r4v5 java.lang.String), (r4v15 java.lang.String), (r4v15 java.lang.String) binds: [B:134:0x01f1, B:136:0x0200, B:7:0x001d, B:9:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x0383: PHI (r6v9 java.lang.String) = (r6v3 java.lang.String), (r6v3 java.lang.String), (r6v11 java.lang.String), (r6v11 java.lang.String) binds: [B:134:0x01f1, B:136:0x0200, B:7:0x001d, B:9:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair A00(C132756Mc c132756Mc) {
        String strA0Z;
        String strA0Z2;
        String strA0Z3;
        String str;
        String str2;
        int i;
        int iA01;
        StringBuilder sbA0k;
        int i2;
        String str3;
        String str4;
        int iA012;
        int iA013;
        StringBuilder sbA0k2;
        String str5;
        String str6;
        String str7;
        String str8;
        int iValueOf;
        int iValueOf2;
        int iValueOf3;
        int i3;
        String strGroup = c132756Mc.A0W;
        if (strGroup != null) {
            String[] strArrSplit = strGroup.split("\\.");
            if (!"video/dolby-vision".equals(c132756Mc.A0b)) {
                String str9 = strArrSplit[0];
                try {
                    try {
                    } catch (NumberFormatException unused) {
                        strA0Z2 = AbstractC10760Rg.A0Z(strA0Z, strGroup);
                    }
                } catch (NumberFormatException unused2) {
                    strA0Z2 = AbstractC10760Rg.A0Z(strA0Z3, strGroup);
                }
                switch (str9.hashCode()) {
                    case 3004662:
                        if (str9.equals("av01")) {
                            C133286Oe c133286Oe = c132756Mc.A0S;
                            str = "Ignoring malformed AV1 codec string: ";
                            str2 = "MediaCodecUtil";
                            if (strArrSplit.length >= 4) {
                                int iA014 = AbstractC93734aB.A01(1, strArrSplit);
                                int i4 = Integer.parseInt(strArrSplit[2].substring(0, 2));
                                int iA015 = AbstractC93734aB.A01(3, strArrSplit);
                                if (iA014 != 0) {
                                    sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append("Unknown AV1 profile: ");
                                    sbA0k.append(iA014);
                                } else if (iA015 == 8 || iA015 == 10) {
                                    i = iA015 != 8 ? (c133286Oe == null || !(c133286Oe.A06 != null || (i2 = c133286Oe.A04) == 7 || i2 == 6)) ? 2 : 4096 : 1;
                                    iA01 = AbstractC93764aE.A01(i4);
                                    if (iA01 == -1) {
                                        sbA0k = AnonymousClass001.A0k();
                                        sbA0k.append("Unknown AV1 level: ");
                                        sbA0k.append(i4);
                                    }
                                    iValueOf2 = Integer.valueOf(i);
                                    iValueOf3 = Integer.valueOf(iA01);
                                    break;
                                } else {
                                    sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append("Unknown AV1 bit depth: ");
                                    sbA0k.append(iA015);
                                }
                            } else {
                                sbA0k = AnonymousClass001.A0n(str);
                                sbA0k.append(strGroup);
                            }
                            strA0Z2 = sbA0k.toString();
                            AbstractC116545dq.A04(str2, strA0Z2);
                            break;
                        }
                        break;
                    case 3006243:
                        str3 = "avc1";
                        if (str9.equals(str3)) {
                            int length = strArrSplit.length;
                            str4 = "Ignoring malformed AVC codec string: ";
                            str2 = "MediaCodecUtil";
                            if (length >= 2) {
                                String str10 = strArrSplit[1];
                                if (str10.length() != 6) {
                                    if (length < 3) {
                                        AbstractC116545dq.A04("MediaCodecUtil", AbstractC10760Rg.A0Z("Ignoring malformed AVC codec string: ", strGroup));
                                        break;
                                    } else {
                                        iA012 = Integer.parseInt(str10);
                                        iA013 = AbstractC93734aB.A01(2, strArrSplit);
                                    }
                                } else {
                                    iA012 = Integer.parseInt(str10.substring(0, 2), 16);
                                    iA013 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                                }
                                if (iA012 == 66) {
                                    i = 1;
                                } else if (iA012 == 77) {
                                    i = 2;
                                } else if (iA012 == 88) {
                                    i = 4;
                                } else if (iA012 == 100) {
                                    i = 8;
                                } else if (iA012 == 110) {
                                    i = 16;
                                } else if (iA012 != 122) {
                                    i = 64;
                                    if (iA012 != 244) {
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
                                        sbA0k2 = AnonymousClass001.A0k();
                                        str5 = "Unknown AVC level: ";
                                        sbA0k2.append(str5);
                                        sbA0k2.append(iA013);
                                        strA0Z2 = sbA0k2.toString();
                                        AbstractC116545dq.A04(str2, strA0Z2);
                                    }
                                    iValueOf2 = Integer.valueOf(i);
                                    iValueOf3 = Integer.valueOf(iA01);
                                    break;
                                } else {
                                    sbA0k2 = AnonymousClass001.A0k();
                                    str6 = "Unknown AVC profile: ";
                                    sbA0k2.append(str6);
                                    sbA0k2.append(iA012);
                                    strA0Z2 = sbA0k2.toString();
                                    AbstractC116545dq.A04(str2, strA0Z2);
                                    break;
                                }
                            }
                            sbA0k2 = AnonymousClass001.A0n(str4);
                            sbA0k2.append(strGroup);
                            strA0Z2 = sbA0k2.toString();
                            AbstractC116545dq.A04(str2, strA0Z2);
                        }
                        break;
                    case 3006244:
                        str3 = "avc2";
                        if (str9.equals(str3)) {
                        }
                        break;
                    case 3199032:
                        str7 = "hev1";
                        if (str9.equals(str7)) {
                            C133286Oe c133286Oe2 = c132756Mc.A0S;
                            str8 = "Ignoring malformed HEVC codec string: ";
                            str2 = "MediaCodecUtil";
                            if (strArrSplit.length >= 4) {
                                int i5 = 1;
                                Matcher matcher = A00.matcher(strArrSplit[1]);
                                if (matcher.matches()) {
                                    strGroup = matcher.group(1);
                                    if (ConstantsKt.CAMERA_ID_BACK.equals(strGroup)) {
                                        strGroup = strArrSplit[3];
                                        if (strGroup != null) {
                                            int i6 = 1;
                                            switch (strGroup.hashCode()) {
                                                case 70821:
                                                    if (strGroup.equals("H30")) {
                                                        iValueOf = 2;
                                                        if (iValueOf != null) {
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                case 70914:
                                                    if (strGroup.equals("H60")) {
                                                        iValueOf = 8;
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                                case 70917:
                                                    if (strGroup.equals("H63")) {
                                                        i6 = 32;
                                                        iValueOf = Integer.valueOf(i6);
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                                case 71007:
                                                    if (strGroup.equals("H90")) {
                                                        i6 = 128;
                                                        iValueOf = Integer.valueOf(i6);
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                                case 71010:
                                                    if (strGroup.equals("H93")) {
                                                        i6 = 512;
                                                        iValueOf = Integer.valueOf(i6);
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                                case 74665:
                                                    break;
                                                case 74758:
                                                    if (strGroup.equals("L60")) {
                                                        iValueOf = 4;
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                                case 74761:
                                                    if (strGroup.equals("L63")) {
                                                        iValueOf = 16;
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                                case 74851:
                                                    if (strGroup.equals("L90")) {
                                                        i6 = 64;
                                                        iValueOf = Integer.valueOf(i6);
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                                case 74854:
                                                    if (strGroup.equals("L93")) {
                                                        i6 = 256;
                                                        iValueOf = Integer.valueOf(i6);
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                                case 2193639:
                                                    if (strGroup.equals("H120")) {
                                                        i6 = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                                                        iValueOf = Integer.valueOf(i6);
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                                case 2193642:
                                                    if (strGroup.equals("H123")) {
                                                        i6 = Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                                                        iValueOf = Integer.valueOf(i6);
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                                case 2193732:
                                                    if (strGroup.equals("H150")) {
                                                        i6 = Constants.LOAD_RESULT_PGO;
                                                        iValueOf = Integer.valueOf(i6);
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                                case 2193735:
                                                    if (strGroup.equals("H153")) {
                                                        i6 = 131072;
                                                        iValueOf = Integer.valueOf(i6);
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                                case 2193738:
                                                    if (strGroup.equals("H156")) {
                                                        i6 = Constants.LOAD_RESULT_WITH_VDEX_ODEX;
                                                        iValueOf = Integer.valueOf(i6);
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                                case 2193825:
                                                    if (strGroup.equals("H180")) {
                                                        i6 = 2097152;
                                                        iValueOf = Integer.valueOf(i6);
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                                case 2193828:
                                                    if (strGroup.equals("H183")) {
                                                        i6 = DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE;
                                                        iValueOf = Integer.valueOf(i6);
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                                case 2193831:
                                                    if (strGroup.equals("H186")) {
                                                        i6 = 33554432;
                                                        iValueOf = Integer.valueOf(i6);
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                                case 2312803:
                                                    if (strGroup.equals("L120")) {
                                                        i6 = 1024;
                                                        iValueOf = Integer.valueOf(i6);
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                                case 2312806:
                                                    if (strGroup.equals("L123")) {
                                                        i6 = 4096;
                                                        iValueOf = Integer.valueOf(i6);
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                                case 2312896:
                                                    if (strGroup.equals("L150")) {
                                                        i6 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
                                                        iValueOf = Integer.valueOf(i6);
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                                case 2312899:
                                                    if (strGroup.equals("L153")) {
                                                        i6 = 65536;
                                                        iValueOf = Integer.valueOf(i6);
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                                case 2312902:
                                                    if (strGroup.equals("L156")) {
                                                        i6 = Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED;
                                                        iValueOf = Integer.valueOf(i6);
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                                case 2312989:
                                                    if (strGroup.equals("L180")) {
                                                        i6 = Constants.LOAD_RESULT_NEED_REOPTIMIZATION;
                                                        iValueOf = Integer.valueOf(i6);
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                                case 2312992:
                                                    if (strGroup.equals("L183")) {
                                                        i6 = 4194304;
                                                        iValueOf = Integer.valueOf(i6);
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                                case 2312995:
                                                    if (strGroup.equals("L186")) {
                                                        i6 = EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING;
                                                        iValueOf = Integer.valueOf(i6);
                                                        if (iValueOf != null) {
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                        sbA0k2 = AnonymousClass001.A0k();
                                        str8 = "Unknown HEVC level string: ";
                                    } else if (!"2".equals(strGroup)) {
                                        sbA0k2 = AnonymousClass001.A0k();
                                        str8 = "Unknown HEVC profile string: ";
                                    } else if (c133286Oe2 != null) {
                                        i5 = 4096;
                                        if (c133286Oe2.A04 != 6) {
                                            i5 = 2;
                                        }
                                        strGroup = strArrSplit[3];
                                        if (strGroup != null) {
                                        }
                                        sbA0k2 = AnonymousClass001.A0k();
                                        str8 = "Unknown HEVC level string: ";
                                    }
                                }
                                sbA0k2.append(str8);
                                sbA0k2.append(strGroup);
                                strA0Z2 = sbA0k2.toString();
                                AbstractC116545dq.A04(str2, strA0Z2);
                                break;
                            }
                        }
                        break;
                    case 3214780:
                        str7 = "hvc1";
                        if (str9.equals(str7)) {
                        }
                        break;
                    case 3356560:
                        if (str9.equals("mp4a")) {
                            str = "Ignoring malformed MP4A codec string: ";
                            str2 = "MediaCodecUtil";
                            if (strArrSplit.length == 3) {
                                if ("audio/mp4a-latm".equals(AbstractC116985ea.A01(Integer.parseInt(strArrSplit[1], 16)))) {
                                    int i7 = Integer.parseInt(strArrSplit[2]);
                                    int i8 = 17;
                                    if (i7 != 17) {
                                        i8 = 20;
                                        if (i7 != 20) {
                                            i8 = 23;
                                            if (i7 != 23) {
                                                i8 = 29;
                                                if (i7 != 29) {
                                                    i8 = 39;
                                                    if (i7 != 39) {
                                                        i8 = 42;
                                                        if (i7 != 42) {
                                                            switch (i7) {
                                                                case 1:
                                                                    i8 = 1;
                                                                    break;
                                                                case 2:
                                                                    i8 = 2;
                                                                    break;
                                                                case 3:
                                                                    i8 = 3;
                                                                    break;
                                                                case 4:
                                                                    i8 = 4;
                                                                    break;
                                                                case 5:
                                                                    i8 = 5;
                                                                    break;
                                                                case 6:
                                                                    i8 = 6;
                                                                    break;
                                                                default:
                                                                    i8 = -1;
                                                                    break;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (i8 != -1) {
                                        break;
                                    }
                                }
                            }
                            sbA0k = AnonymousClass001.A0n(str);
                            sbA0k.append(strGroup);
                            strA0Z2 = sbA0k.toString();
                            AbstractC116545dq.A04(str2, strA0Z2);
                            break;
                        }
                        break;
                    case 3624515:
                        if (str9.equals("vp09")) {
                            str4 = "Ignoring malformed VP9 codec string: ";
                            str2 = "MediaCodecUtil";
                            if (strArrSplit.length >= 3) {
                                iA013 = AbstractC93734aB.A01(1, strArrSplit);
                                iA012 = AbstractC93734aB.A01(2, strArrSplit);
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
                                    iA01 = iA012 != 10 ? AbstractC93764aE.A0f(iA012) : 1;
                                    if (iA01 == -1) {
                                        sbA0k2 = AnonymousClass001.A0k();
                                        str6 = "Unknown VP9 level: ";
                                        sbA0k2.append(str6);
                                        sbA0k2.append(iA012);
                                        strA0Z2 = sbA0k2.toString();
                                        AbstractC116545dq.A04(str2, strA0Z2);
                                    }
                                    iValueOf2 = Integer.valueOf(i);
                                    iValueOf3 = Integer.valueOf(iA01);
                                    break;
                                } else {
                                    sbA0k2 = AnonymousClass001.A0k();
                                    str5 = "Unknown VP9 profile: ";
                                    sbA0k2.append(str5);
                                    sbA0k2.append(iA013);
                                    strA0Z2 = sbA0k2.toString();
                                    AbstractC116545dq.A04(str2, strA0Z2);
                                    break;
                                }
                            }
                            sbA0k2 = AnonymousClass001.A0n(str4);
                            sbA0k2.append(strGroup);
                            strA0Z2 = sbA0k2.toString();
                            AbstractC116545dq.A04(str2, strA0Z2);
                        }
                        break;
                }
            } else {
                str8 = "Ignoring malformed Dolby Vision codec string: ";
                str2 = "MediaCodecUtil";
                if (strArrSplit.length >= 3) {
                    Matcher matcher2 = A00.matcher(strArrSplit[1]);
                    if (matcher2.matches()) {
                        strGroup = matcher2.group(1);
                        if (strGroup != null) {
                            int i9 = 8;
                            switch (strGroup.hashCode()) {
                                case 1536:
                                    if (strGroup.equals(MapboxAccounts.SKU_ID_MAPS_MAUS)) {
                                        iValueOf2 = 1;
                                        if (iValueOf2 != null) {
                                            strGroup = strArrSplit[2];
                                            if (strGroup != null) {
                                                switch (strGroup.hashCode()) {
                                                    case 1537:
                                                        if (strGroup.equals("01")) {
                                                            iValueOf3 = 1;
                                                            break;
                                                        }
                                                        break;
                                                    case 1538:
                                                        if (strGroup.equals(MapboxAccounts.SKU_ID_NAVIGATION_MAUS)) {
                                                            iValueOf3 = 2;
                                                            break;
                                                        }
                                                        break;
                                                    case 1539:
                                                        if (strGroup.equals(MapboxAccounts.SKU_ID_NAVIGATION_TRIPS)) {
                                                            iValueOf3 = 4;
                                                            break;
                                                        }
                                                        break;
                                                    case 1540:
                                                        break;
                                                    case 1541:
                                                        if (strGroup.equals("05")) {
                                                            i9 = 16;
                                                            iValueOf3 = Integer.valueOf(i9);
                                                            break;
                                                        }
                                                        break;
                                                    case 1542:
                                                        if (strGroup.equals("06")) {
                                                            i9 = 32;
                                                            iValueOf3 = Integer.valueOf(i9);
                                                            break;
                                                        }
                                                        break;
                                                    case 1543:
                                                        if (strGroup.equals("07")) {
                                                            i9 = 64;
                                                            iValueOf3 = Integer.valueOf(i9);
                                                            break;
                                                        }
                                                        break;
                                                    case 1544:
                                                        if (strGroup.equals("08")) {
                                                            i9 = 128;
                                                            iValueOf3 = Integer.valueOf(i9);
                                                            break;
                                                        }
                                                        break;
                                                    case 1545:
                                                        if (strGroup.equals("09")) {
                                                            i9 = 256;
                                                            iValueOf3 = Integer.valueOf(i9);
                                                            break;
                                                        }
                                                        break;
                                                    case 1567:
                                                        if (strGroup.equals("10")) {
                                                            i9 = 512;
                                                            iValueOf3 = Integer.valueOf(i9);
                                                            break;
                                                        }
                                                        break;
                                                    case 1568:
                                                        if (strGroup.equals("11")) {
                                                            i9 = 1024;
                                                            iValueOf3 = Integer.valueOf(i9);
                                                            break;
                                                        }
                                                        break;
                                                    case 1569:
                                                        if (strGroup.equals("12")) {
                                                            i9 = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                                                            iValueOf3 = Integer.valueOf(i9);
                                                            break;
                                                        }
                                                        break;
                                                    case 1570:
                                                        if (strGroup.equals("13")) {
                                                            i9 = 4096;
                                                            iValueOf3 = Integer.valueOf(i9);
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                            sbA0k2 = AnonymousClass001.A0k();
                                            str8 = "Unknown Dolby Vision level string: ";
                                            break;
                                        }
                                    }
                                    sbA0k2 = AnonymousClass001.A0k();
                                    str8 = "Unknown Dolby Vision profile string: ";
                                    break;
                                case 1537:
                                    if (strGroup.equals("01")) {
                                        iValueOf2 = 2;
                                        if (iValueOf2 != null) {
                                        }
                                    }
                                    sbA0k2 = AnonymousClass001.A0k();
                                    str8 = "Unknown Dolby Vision profile string: ";
                                    break;
                                case 1538:
                                    if (strGroup.equals(MapboxAccounts.SKU_ID_NAVIGATION_MAUS)) {
                                        iValueOf2 = 4;
                                        if (iValueOf2 != null) {
                                        }
                                    }
                                    sbA0k2 = AnonymousClass001.A0k();
                                    str8 = "Unknown Dolby Vision profile string: ";
                                    break;
                                case 1539:
                                    if (strGroup.equals(MapboxAccounts.SKU_ID_NAVIGATION_TRIPS)) {
                                        iValueOf2 = 8;
                                        if (iValueOf2 != null) {
                                        }
                                    }
                                    sbA0k2 = AnonymousClass001.A0k();
                                    str8 = "Unknown Dolby Vision profile string: ";
                                    break;
                                case 1540:
                                    if (strGroup.equals("04")) {
                                        i3 = 16;
                                        iValueOf2 = Integer.valueOf(i3);
                                        if (iValueOf2 != null) {
                                        }
                                    }
                                    sbA0k2 = AnonymousClass001.A0k();
                                    str8 = "Unknown Dolby Vision profile string: ";
                                    break;
                                case 1541:
                                    if (strGroup.equals("05")) {
                                        i3 = 32;
                                        iValueOf2 = Integer.valueOf(i3);
                                        if (iValueOf2 != null) {
                                        }
                                    }
                                    sbA0k2 = AnonymousClass001.A0k();
                                    str8 = "Unknown Dolby Vision profile string: ";
                                    break;
                                case 1542:
                                    if (strGroup.equals("06")) {
                                        i3 = 64;
                                        iValueOf2 = Integer.valueOf(i3);
                                        if (iValueOf2 != null) {
                                        }
                                    }
                                    sbA0k2 = AnonymousClass001.A0k();
                                    str8 = "Unknown Dolby Vision profile string: ";
                                    break;
                                case 1543:
                                    if (strGroup.equals("07")) {
                                        i3 = 128;
                                        iValueOf2 = Integer.valueOf(i3);
                                        if (iValueOf2 != null) {
                                        }
                                    }
                                    sbA0k2 = AnonymousClass001.A0k();
                                    str8 = "Unknown Dolby Vision profile string: ";
                                    break;
                                case 1544:
                                    if (strGroup.equals("08")) {
                                        i3 = 256;
                                        iValueOf2 = Integer.valueOf(i3);
                                        if (iValueOf2 != null) {
                                        }
                                    }
                                    sbA0k2 = AnonymousClass001.A0k();
                                    str8 = "Unknown Dolby Vision profile string: ";
                                    break;
                                case 1545:
                                    if (strGroup.equals("09")) {
                                        i3 = 512;
                                        iValueOf2 = Integer.valueOf(i3);
                                        if (iValueOf2 != null) {
                                        }
                                    }
                                    sbA0k2 = AnonymousClass001.A0k();
                                    str8 = "Unknown Dolby Vision profile string: ";
                                    break;
                                case 1567:
                                    if (strGroup.equals("10")) {
                                        i3 = 1024;
                                        iValueOf2 = Integer.valueOf(i3);
                                        if (iValueOf2 != null) {
                                        }
                                    }
                                    sbA0k2 = AnonymousClass001.A0k();
                                    str8 = "Unknown Dolby Vision profile string: ";
                                    break;
                                default:
                                    sbA0k2 = AnonymousClass001.A0k();
                                    str8 = "Unknown Dolby Vision profile string: ";
                                    break;
                            }
                        }
                    } else {
                        sbA0k2 = AnonymousClass001.A0k();
                    }
                    sbA0k2.append(str8);
                    sbA0k2.append(strGroup);
                    strA0Z2 = sbA0k2.toString();
                    AbstractC116545dq.A04(str2, strA0Z2);
                }
            }
        }
        return null;
    }

    public static C116975eZ A01(String str) {
        List listA04 = A04(str, false, false);
        if (listA04.isEmpty()) {
            return null;
        }
        return (C116975eZ) listA04.get(0);
    }

    public static String A02(C132756Mc c132756Mc) {
        Pair pairA00;
        String str = c132756Mc.A0b;
        if ("audio/eac3-joc".equals(str)) {
            return "audio/eac3";
        }
        if (!"video/dolby-vision".equals(str) || (pairA00 = A00(c132756Mc)) == null) {
            return null;
        }
        int iA01 = AnonymousClass001.A01(pairA00.first);
        if (iA01 == 16 || iA01 == 256) {
            return "video/hevc";
        }
        if (iA01 == 512) {
            return "video/avc";
        }
        if (iA01 == 1024) {
            return "video/av01";
        }
        return null;
    }

    public static ArrayList A03(final C132756Mc c132756Mc, List list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList, new C187428rm(new InterfaceC21922Acg() { // from class: X.6PE
            /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
            @Override // p000X.InterfaceC21922Acg
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final int BC3(Object obj) {
                boolean z;
                C132756Mc c132756Mc2 = c132756Mc;
                C116975eZ c116975eZ = (C116975eZ) obj;
                String str = c116975eZ.A02;
                if (!str.equals(c132756Mc2.A0b)) {
                    z = str.equals(C116805eG.A02(c132756Mc2));
                }
                return (z && C116975eZ.A03(c132756Mc2, c116975eZ, false)) ? 1 : 0;
            }
        }, 0));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized List A04(String str, boolean z, boolean z2) {
        String str2;
        C116815eH c116815eH = new C116815eH(str, z, z2);
        HashMap map = A01;
        List list = (List) map.get(c116815eH);
        if (list != null) {
            return list;
        }
        int i = Util.A00;
        if (!z) {
            int i2 = z2 ? 1 : 0;
            try {
                ArrayList arrayList = new ArrayList();
                String str3 = c116815eH.A00;
                MediaCodecInfo[] codecInfos = new MediaCodecList(i2).getCodecInfos();
                int length = codecInfos.length;
                for (int i3 = 0; i3 < length; i3++) {
                    if (codecInfos == null) {
                        codecInfos = new MediaCodecList(i2).getCodecInfos();
                    }
                    MediaCodecInfo mediaCodecInfo = codecInfos[i3];
                    if (i >= 29) {
                        boolean z3 = A06(mediaCodecInfo);
                        if (!z3) {
                            String name = mediaCodecInfo.getName();
                            if (mediaCodecInfo.isEncoder() ? false : true) {
                                String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                                int length2 = supportedTypes.length;
                                int i4 = 0;
                                while (true) {
                                    if (i4 < length2) {
                                        str2 = supportedTypes[i4];
                                        if (str2.equalsIgnoreCase(str3)) {
                                            break;
                                        }
                                        i4++;
                                    } else if (str3.equals("video/dolby-vision")) {
                                        str2 = "OMX.MS.HEVCDV.Decoder".equals(name) ? "video/hevcdv" : ("OMX.RTK.video.decoder".equals(name) || "OMX.realtek.video.decoder.tunneled".equals(name)) ? "video/dv_hevc" : null;
                                    } else if (str3.equals("audio/alac") && "OMX.lge.alac.decoder".equals(name)) {
                                        str2 = "audio/x-lg-alac";
                                    } else if (str3.equals("audio/flac") && "OMX.lge.flac.decoder".equals(name)) {
                                        str2 = "audio/x-lg-flac";
                                    } else if (str3.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(name)) {
                                        str2 = "audio/lg-ac3";
                                    }
                                }
                                if (str2 != null) {
                                    try {
                                        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str2);
                                        boolean zIsFeatureSupported = capabilitiesForType.isFeatureSupported("tunneled-playback");
                                        boolean zIsFeatureRequired = capabilitiesForType.isFeatureRequired("tunneled-playback");
                                        boolean z4 = c116815eH.A02;
                                        if ((z4 || !zIsFeatureRequired) && (!z4 || zIsFeatureSupported)) {
                                            boolean zIsFeatureSupported2 = capabilitiesForType.isFeatureSupported("secure-playback");
                                            boolean zIsFeatureRequired2 = capabilitiesForType.isFeatureRequired("secure-playback");
                                            boolean z5 = c116815eH.A01;
                                            if ((z5 || !zIsFeatureRequired2) && (!z5 || zIsFeatureSupported2)) {
                                                boolean zA07 = i >= 29 ? A07(mediaCodecInfo) : !A09(mediaCodecInfo, str3);
                                                boolean zA09 = A09(mediaCodecInfo, str3);
                                                if (i >= 29) {
                                                    A05(mediaCodecInfo);
                                                } else {
                                                    Ascii.toLowerCase(mediaCodecInfo.getName());
                                                }
                                                if (z5 == zIsFeatureSupported2) {
                                                    arrayList.add(C116975eZ.A00(capabilitiesForType, name, str3, str2, zA07, zA09));
                                                }
                                            }
                                        }
                                    } catch (Exception e) {
                                        AbstractC116545dq.A03("MediaCodecUtil", AbstractC10760Rg.A12("Failed to query codec ", name, " (", str2, ")"));
                                        throw e;
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                if (z) {
                    arrayList.isEmpty();
                }
                if ("audio/raw".equals(str)) {
                    Collections.sort(arrayList, new C187428rm(new InterfaceC21922Acg() { // from class: X.7be
                        @Override // p000X.InterfaceC21922Acg
                        public final int BC3(Object obj) {
                            String str4 = ((C116975eZ) obj).A03;
                            return (str4.startsWith("OMX.google") || str4.startsWith("c2.android")) ? 1 : 0;
                        }
                    }, 0));
                }
                if (i < 32 && arrayList.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((C116975eZ) arrayList.get(0)).A03)) {
                    arrayList.add(arrayList.remove(0));
                }
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList);
                map.put(c116815eH, immutableListCopyOf);
                return immutableListCopyOf;
            } catch (Exception e2) {
                throw new C52280Pjn("Failed to query underlying media codecs", e2);
            }
        }
    }

    public static void A05(MediaCodecInfo mediaCodecInfo) {
        mediaCodecInfo.isVendor();
    }

    public static boolean A06(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    public static boolean A07(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    public static boolean A08(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    public static boolean A09(MediaCodecInfo mediaCodecInfo, String str) {
        if (Util.A00 >= 29) {
            return A08(mediaCodecInfo);
        }
        if (!AbstractC116985ea.A05(str)) {
            String lowerCase = Ascii.toLowerCase(mediaCodecInfo.getName());
            if (lowerCase.startsWith("arc.")) {
                return false;
            }
            if (!lowerCase.startsWith("omx.google.") && !lowerCase.startsWith("omx.ffmpeg.") && ((!lowerCase.startsWith("omx.sec.") || !lowerCase.contains(".sw.")) && !lowerCase.equals("omx.qcom.video.decoder.hevcswvdec") && !lowerCase.startsWith("c2.android.") && !lowerCase.startsWith("c2.google.") && (lowerCase.startsWith("omx.") || lowerCase.startsWith("c2.")))) {
                return false;
            }
        }
        return true;
    }
}
