package p000X;

import android.app.ActivityManager;
import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.util.ArrayMap;
import android.util.DisplayMetrics;
import android.util.Range;
import android.view.Display;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.chipset.ChipsetInfoUtil;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikConstants;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.facebook.jni.CpuCapabilitiesJni;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.Qhu */
/* loaded from: classes10.dex */
public final class C53882Qhu {
    public static ArrayList A00;
    public static final C53882Qhu A07 = new C53882Qhu();
    public static final C273418w A05 = AbstractC165607oQ.A0L();
    public static final C273418w A06 = C273318u.A00(66216);
    public static final C273418w A03 = C273518x.A00(131129);
    public static final C273418w A04 = C273518x.A00(131228);
    public static final C273418w A01 = C273518x.A00(132748);
    public static final C273418w A02 = C273518x.A00(16786);

    private final void A00(String str, Throwable th) {
        InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(A06)).ACl(AbstractC165597oP.A00(147), 817902319);
        interfaceC09250JqACl.CxF(th);
        interfaceC09250JqACl.A8c("error_category", str);
        interfaceC09250JqACl.A8c("errordomain", "MEDIA_CODEC_CAPABILITY");
        interfaceC09250JqACl.report();
    }

    public final void A01(FbUserSession fbUserSession, Context context) throws Throwable {
        long j;
        ActivityManager activityManager;
        Object next;
        Object next2;
        String str;
        C53882Qhu c53882Qhu;
        QuickPerformanceLogger quickPerformanceLoggerA0W;
        String string;
        QuickPerformanceLogger quickPerformanceLoggerA0W2;
        double dA01;
        String strA0b;
        String strA0b2;
        String string2;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints;
        Object c0ak;
        int length;
        String strA00;
        C24750yX.A0G(fbUserSession, 0);
        try {
            MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
            List<MediaCodecInfo> listUnmodifiableList = Collections.unmodifiableList(AbstractC50864Ofz.A1H(codecInfos, codecInfos.length));
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("client_device_model", Build.MODEL);
            arrayMap.put("device_brand", Build.MANUFACTURER);
            String str2 = XplatRemoteAsset.UNKNOWN;
            String str3 = XplatRemoteAsset.UNKNOWN;
            String strA02 = AbstractC12590aM.A02("ro.boot.hardware.platform");
            if (!strA02.isEmpty()) {
                str3 = strA02;
            }
            Locale locale = Locale.ROOT;
            String lowerCase = str3.toLowerCase(locale);
            C24750yX.A0C(lowerCase);
            arrayMap.put("ro.boot.hardware.platform", AbstractC93744aC.A0r(lowerCase));
            arrayMap.put("os_build", Build.ID);
            arrayMap.put("kernel", System.getProperty("os.version"));
            C1KY c1kyA00 = C1KY.A00();
            String str4 = c1kyA00.A01;
            arrayMap.put("chipset_vendor", str4);
            arrayMap.put("chipset_name", c1kyA00.A00);
            arrayMap.put("chipset_platform", AnonymousClass000.A00(257).equals(str4) ? "Qualcomm" : "mediatek".equals(str4) ? "MediaTek" : AnonymousClass000.A00(146).equals(str4) ? "Spreadtrum" : "samsung".equals(str4) ? "Samsung" : AnonymousClass000.A00(237).equals(str4) ? "Hisilicon" : "Unknown");
            C0M4 c0m4 = A01.A00;
            Map cpuinfoInfo = ((ChipsetInfoUtil) c0m4.get()).getCpuinfoInfo();
            C0M4 c0m42 = A04.A00;
            C27851Bg c27851Bg = (C27851Bg) c0m42.get();
            if (!c27851Bg.A0K) {
                C27851Bg.A04(c27851Bg);
            }
            arrayMap.put(C18M.A00(347), c27851Bg.A0B);
            String strA022 = AbstractC12590aM.A02("ro.hardware");
            if (!strA022.isEmpty()) {
                str2 = strA022;
            }
            String lowerCase2 = str2.toLowerCase(locale);
            C24750yX.A0C(lowerCase2);
            arrayMap.put("ro.hardware", AbstractC93744aC.A0r(lowerCase2));
            C27851Bg c27851Bg2 = (C27851Bg) c0m42.get();
            if (!c27851Bg2.A0K) {
                C27851Bg.A04(c27851Bg2);
            }
            arrayMap.put("cpu_abi", c27851Bg2.A0H);
            arrayMap.put("cpu_cores", cpuinfoInfo.get("cpuinfo_cores_count"));
            arrayMap.put("cpu_processors", cpuinfoInfo.get("cpuinfo_processors_count"));
            arrayMap.put("cpu_cores_big", cpuinfoInfo.get("cpuinfo_big_cores_count"));
            arrayMap.put("cpu_cores_little", cpuinfoInfo.get("cpuinfo_little_cores_count"));
            arrayMap.put("cpu_cores_clusters", cpuinfoInfo.get("cpuinfo_clusters_count"));
            arrayMap.put("cpu_package", cpuinfoInfo.get("cpuinfo_package_name"));
            C27851Bg c27851Bg3 = (C27851Bg) c0m42.get();
            if (!c27851Bg3.A0K) {
                C27851Bg.A04(c27851Bg3);
            }
            arrayMap.put("exynos_arch", c27851Bg3.A08);
            C27851Bg c27851Bg4 = (C27851Bg) c0m42.get();
            if (!c27851Bg4.A0K) {
                C27851Bg.A04(c27851Bg4);
            }
            arrayMap.put("mediatek_platform", c27851Bg4.A0F);
            C27851Bg c27851Bg5 = (C27851Bg) c0m42.get();
            if (!c27851Bg5.A0M) {
                C27851Bg.A05(c27851Bg5);
            }
            arrayMap.put("cpu_features", c27851Bg5.A04);
            C27851Bg c27851Bg6 = (C27851Bg) c0m42.get();
            if (c27851Bg6.A0J == null) {
                c27851Bg6.A0J = AnonymousClass001.A0t();
                int iA08 = c27851Bg6.A08();
                for (int i = 0; i < iA08; i++) {
                    try {
                        File fileA0G = AnonymousClass001.A0G(StringFormatUtil.formatStrLocaleSafe(C18M.A00(660), Integer.valueOf(i)));
                        if (fileA0G.exists()) {
                            BufferedReader bufferedReader = new BufferedReader(new FileReader(fileA0G));
                            try {
                                String line = bufferedReader.readLine();
                                if (line != null) {
                                    int i2 = Integer.parseInt(line);
                                    bufferedReader.close();
                                    if (i2 != -1) {
                                        C18N.A1S(c27851Bg6.A0J, i2);
                                    }
                                } else {
                                    bufferedReader.close();
                                }
                            } catch (Throwable th) {
                                bufferedReader.close();
                                throw th;
                            }
                        } else {
                            continue;
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            if (ImmutableList.copyOf((Collection) c27851Bg6.A0J) != null) {
                arrayMap.put("cpu_max_ghz_sum", Float.valueOf(AbstractC12100Xa.A0F(r0) / 1000000.0f));
            }
            C27851Bg c27851Bg7 = (C27851Bg) c0m42.get();
            if (!c27851Bg7.A0M) {
                C27851Bg.A05(c27851Bg7);
            }
            ArrayMap arrayMap2 = c27851Bg7.A0P;
            C24750yX.A0F(arrayMap2);
            if (!arrayMap2.isEmpty()) {
                arrayMap.put("cpu_parts", arrayMap2.toString());
            }
            C0M4 c0m43 = A02.A00;
            C2PE c2pe = (C2PE) c0m43.get();
            if (c2pe.A02.isEmpty()) {
                c2pe.A02 = CpuCapabilitiesJni.nativeGetArmFeatures();
            }
            List list = c2pe.A02;
            C24750yX.A0C(list);
            arrayMap.put("arm_features", AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", list, null, -1));
            C2PE c2pe2 = (C2PE) c0m43.get();
            TriState triState = c2pe2.A00;
            if (triState == TriState.UNSET) {
                triState = CpuCapabilitiesJni.nativeDeviceSupportsNeon() ? TriState.YES : TriState.NO;
                c2pe2.A00 = triState;
            }
            arrayMap.put("is_neon_supported", Boolean.valueOf(C18O.A1W(triState, TriState.YES)));
            Map openGLInfo = ((ChipsetInfoUtil) c0m4.get()).getOpenGLInfo();
            arrayMap.put(AnonymousClass000.A00(254), openGLInfo.get("gl_version"));
            arrayMap.put("opengl_renderer", openGLInfo.get("gl_renderer"));
            arrayMap.put("opengl_vendor", openGLInfo.get("gl_vendor"));
            arrayMap.put("ar_class", Long.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).AxJ(36596145018899463L, 0L)));
            arrayMap.put("disk_space", Long.valueOf(C05E.A01().A07(C0RG.A00)));
            long j2 = ((C86093zc) C273418w.A0D(A03)).A00().A00;
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            Object systemService = context.getSystemService("activity");
            C24750yX.A0K(systemService, AnonymousClass000.A00(140));
            ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
            long j3 = memoryInfo.totalMem;
            if (j2 <= 0 || j3 <= 0) {
                ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
                Object systemService2 = context.getSystemService("activity");
                if (!(systemService2 instanceof ActivityManager) || (activityManager = (ActivityManager) systemService2) == null) {
                    j = -1;
                } else {
                    activityManager.getMemoryInfo(memoryInfo2);
                    j = memoryInfo2.totalMem;
                }
            } else {
                j = -1;
            }
            if (j2 <= 0) {
                j2 = j;
            }
            if (j3 > 0) {
                j = j3;
            }
            arrayMap.put(AnonymousClass000.A00(328), Long.valueOf(j2));
            arrayMap.put("total_ram", Long.valueOf(j));
            Iterator<E> it = PfV.A00.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (j3 <= ((PfV) next).ram) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            PfV pfV = (PfV) next;
            if (pfV == null) {
                pfV = PfV.A02;
            }
            String strName = pfV.name();
            Iterator<E> it2 = Pfn.A00.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (j3 <= ((Pfn) next2).ram) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            Pfn pfn = (Pfn) next2;
            if (pfn == null) {
                pfn = Pfn.A06;
            }
            switch (pfn.ordinal()) {
                case 0:
                    str = "Unknown";
                    break;
                case 1:
                    str = "0-0.75 gb";
                    break;
                case 2:
                    str = "0.75-1 gb";
                    break;
                case 3:
                    str = "1-1.5 gb";
                    break;
                case 4:
                    str = "1.5-2 gb";
                    break;
                case 5:
                    str = "2-3 gb";
                    break;
                case 6:
                    str = "3-4 gb";
                    break;
                case 7:
                    str = "4-6 gb";
                    break;
                case 8:
                    str = "6-8 gb";
                    break;
                case 9:
                    str = "8-12 gb";
                    break;
                case 10:
                    str = "12-16 gb";
                    break;
                case 11:
                    str = "16+ gb";
                    break;
                default:
                    throw C18N.A16();
            }
            arrayMap.put("ram_class", strName);
            arrayMap.put("ram_class_v2", str);
            String[] strArr = Build.SUPPORTED_ABIS;
            C24750yX.A0D(strArr);
            int length2 = strArr.length;
            boolean z = false;
            int i3 = 0;
            while (true) {
                if (i3 < length2) {
                    String str5 = strArr[i3];
                    C24750yX.A0F(str5);
                    if (AbstractC18130li.A0V(str5, "64", false)) {
                        z = true;
                    } else {
                        i3++;
                    }
                }
            }
            arrayMap.put("is_64bit_os", Boolean.valueOf(z));
            arrayMap.put("is_64bit_app", Boolean.valueOf(BuildConstants.A03()));
            ArrayMap arrayMap3 = new ArrayMap();
            int i4 = Build.VERSION.SDK_INT;
            String strA002 = ECE.A00(487);
            String strA003 = AbstractC93724aA.A00(331);
            String strA004 = C18M.A00(2100);
            String strA005 = C18M.A00(34);
            String strA006 = C18M.A00(22);
            String strA007 = AbstractC165597oP.A00(25);
            if (i4 >= 30) {
                Object systemService3 = context.getSystemService("window");
                C24750yX.A0K(systemService3, strA007);
                WindowManager windowManager = (WindowManager) systemService3;
                WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                C24750yX.A0C(currentWindowMetrics);
                arrayMap3.put(strA006, Integer.valueOf(currentWindowMetrics.getBounds().width()));
                arrayMap3.put(strA005, Integer.valueOf(currentWindowMetrics.getBounds().height()));
                if (i4 >= 34) {
                    arrayMap3.put(strA004, Float.valueOf(currentWindowMetrics.getDensity()));
                }
                Display defaultDisplay = windowManager.getDefaultDisplay();
                arrayMap3.put(strA002, defaultDisplay.getMode().toString());
                arrayMap3.put("display_name", defaultDisplay.getName());
                arrayMap3.put(strA003, Float.valueOf(defaultDisplay.getRefreshRate()));
                arrayMap3.put("hdr_desired_max_luminance", Float.valueOf(defaultDisplay.getHdrCapabilities().getDesiredMaxLuminance()));
                arrayMap3.put("hdr_desired_min_luminance", Float.valueOf(defaultDisplay.getHdrCapabilities().getDesiredMinLuminance()));
                int[] supportedHdrTypes = i4 >= 34 ? defaultDisplay.getMode().getSupportedHdrTypes() : defaultDisplay.getHdrCapabilities().getSupportedHdrTypes();
                C24750yX.A0C(supportedHdrTypes);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append((CharSequence) "");
                int i5 = 0;
                for (int i6 : supportedHdrTypes) {
                    i5++;
                    if (i5 > 1) {
                        sbA0k.append((CharSequence) InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                    }
                    sbA0k.append((CharSequence) String.valueOf(i6));
                }
                sbA0k.append((CharSequence) "");
                arrayMap3.put("hdr_supported_types", sbA0k.toString());
                arrayMap3.put("is_hdr", Boolean.valueOf(defaultDisplay.isHdr()));
                if (i4 >= 34) {
                    arrayMap3.put("is_hdr_sdr_ratio_available", Boolean.valueOf(defaultDisplay.isHdrSdrRatioAvailable()));
                    arrayMap3.put("hdr_sdr_ratio", Float.valueOf(defaultDisplay.getHdrSdrRatio()));
                }
            } else {
                DisplayMetrics displayMetricsA08 = C18O.A08(context);
                Object systemService4 = context.getSystemService("window");
                C24750yX.A0K(systemService4, strA007);
                Display defaultDisplay2 = ((WindowManager) systemService4).getDefaultDisplay();
                defaultDisplay2.getRealMetrics(displayMetricsA08);
                arrayMap3.put(strA006, Integer.valueOf(displayMetricsA08.heightPixels));
                arrayMap3.put(strA005, Integer.valueOf(displayMetricsA08.widthPixels));
                arrayMap3.put(strA004, Float.valueOf(displayMetricsA08.density));
                arrayMap3.put(strA002, defaultDisplay2.getMode().toString());
                arrayMap3.put("display_name", defaultDisplay2.getName());
                arrayMap3.put(strA003, Float.valueOf(defaultDisplay2.getRefreshRate()));
                arrayMap3.put("is_hdr", Boolean.valueOf(defaultDisplay2.isHdr()));
                arrayMap3.put("hdr_desired_max_luminance", Float.valueOf(defaultDisplay2.getHdrCapabilities().getDesiredMaxLuminance()));
                arrayMap3.put("hdr_desired_min_luminance", Float.valueOf(defaultDisplay2.getHdrCapabilities().getDesiredMinLuminance()));
            }
            for (MediaCodecInfo mediaCodecInfo : listUnmodifiableList) {
                C09U c09uA00 = C09T.A00(mediaCodecInfo.getSupportedTypes());
                while (c09uA00.hasNext()) {
                    String str6 = (String) c09uA00.next();
                    ArrayMap arrayMap4 = new ArrayMap();
                    arrayMap4.putAll((Map) arrayMap);
                    arrayMap4.putAll((Map) arrayMap3);
                    arrayMap4.put("mime_type", str6);
                    arrayMap4.put("codec_name", mediaCodecInfo.getName());
                    arrayMap4.put("codec_type", mediaCodecInfo.isEncoder() ? "encoder" : "decoder");
                    try {
                        c53882Qhu = this;
                        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str6);
                        C24750yX.A0F(capabilitiesForType);
                        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = capabilitiesForType.profileLevels;
                        arrayMap4.put("profile_levels", (codecProfileLevelArr == null || codecProfileLevelArr.length == 0) ? null : AbstractC061004r.A05(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", Rfr.A00, codecProfileLevelArr));
                        C24750yX.A0F(str6);
                        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr2 = capabilitiesForType.profileLevels;
                        String string3 = null;
                        if (codecProfileLevelArr2 == null || (codecProfileLevelArr2.length) == 0) {
                            strA0b = null;
                        } else {
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr2) {
                                int i7 = codecProfileLevel.profile;
                                String str7 = "Unknown Profile";
                                if (C24750yX.areEqual(str6, "video/av01")) {
                                    if (i7 == 1) {
                                        str7 = "AV1 Profile Main 8";
                                    } else if (i7 == 2) {
                                        str7 = "AV1 Profile Main 10";
                                    } else if (i7 == 4096) {
                                        str7 = "AV1 Profile Main 10 HDR10";
                                    } else if (i7 == 8192) {
                                        str7 = "AV1 Profile Main 10 HDR10+";
                                    }
                                } else if (C24750yX.areEqual(str6, "video/x-vnd.on2.vp9")) {
                                    if (i7 == 1) {
                                        str7 = "VP9 Profile 0";
                                    } else if (i7 == 2) {
                                        str7 = "VP9 Profile 1";
                                    } else if (i7 == 4) {
                                        str7 = "VP9 Profile 2";
                                    } else if (i7 == 8) {
                                        str7 = "VP9 Profile 3";
                                    } else if (i7 == 4096) {
                                        str7 = "VP9 Profile 2 HDR";
                                    } else if (i7 == 8192) {
                                        str7 = "VP9 Profile 3 HDR";
                                    } else if (i7 == 16384) {
                                        str7 = "VP9 Profile 2 HDR10+";
                                    } else if (i7 == 32768) {
                                        str7 = "VP9 Profile 3 HDR10+";
                                    }
                                }
                                int i8 = codecProfileLevel.level;
                                String str8 = "Unknown Level";
                                if (C24750yX.areEqual(str6, "video/av01")) {
                                    if (i8 == 1) {
                                        str8 = "AV1 Level 2";
                                    } else if (i8 != 2) {
                                        switch (i8) {
                                            case 4:
                                                str8 = "AV1 Level 2.2";
                                                break;
                                            case 8:
                                                str8 = "AV1 Level 2.3";
                                                break;
                                            case 16:
                                                str8 = "AV1 Level 3";
                                                break;
                                            case 32:
                                                str8 = "AV1 Level 3.1";
                                                break;
                                            case 64:
                                                str8 = "AV1 Level 3.2";
                                                break;
                                            case 128:
                                                str8 = "AV1 Level 3.3";
                                                break;
                                            case 256:
                                                str8 = "AV1 Level 4";
                                                break;
                                            case 512:
                                                str8 = "AV1 Level 4.1";
                                                break;
                                            case 1024:
                                                str8 = "AV1 Level 4.2";
                                                break;
                                            case EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH /* 2048 */:
                                                str8 = "AV1 Level 4.3";
                                                break;
                                            case 4096:
                                                str8 = "AV1 Level 5";
                                                break;
                                            case Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED /* 8192 */:
                                                str8 = "AV1 Level 5.1";
                                                break;
                                            case Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET /* 16384 */:
                                                str8 = "AV1 Level 5.2";
                                                break;
                                            case Constants.LOAD_RESULT_PGO /* 32768 */:
                                                str8 = "AV1 Level 5.3";
                                                break;
                                            case 65536:
                                                str8 = "AV1 Level 6";
                                                break;
                                            case 131072:
                                                str8 = "AV1 Level 6.1";
                                                break;
                                            case Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED /* 262144 */:
                                                str8 = "AV1 Level 6.2";
                                                break;
                                            case Constants.LOAD_RESULT_WITH_VDEX_ODEX /* 524288 */:
                                                str8 = "AV1 Level 6.3";
                                                break;
                                            case Constants.LOAD_RESULT_NEED_REOPTIMIZATION /* 1048576 */:
                                                str8 = "AV1 Level 7";
                                                break;
                                            case 2097152:
                                                str8 = "AV1 Level 7.1";
                                                break;
                                            case 4194304:
                                                str8 = "AV1 Level 7.2";
                                                break;
                                            case DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE /* 8388608 */:
                                                str8 = "AV1 Level 7.3";
                                                break;
                                        }
                                    } else {
                                        str8 = "AV1 Level 2.1";
                                    }
                                } else if (C24750yX.areEqual(str6, "video/x-vnd.on2.vp9")) {
                                    if (i8 == 1) {
                                        str8 = "VP9 Level 1";
                                    } else if (i8 != 2) {
                                        switch (i8) {
                                            case 4:
                                                str8 = "VP9 Level 2";
                                                break;
                                            case 8:
                                                str8 = "VP9 Level 2.1";
                                                break;
                                            case 16:
                                                str8 = "VP9 Level 3";
                                                break;
                                            case 32:
                                                str8 = "VP9 Level 3.1";
                                                break;
                                            case 64:
                                                str8 = "VP9 Level 4";
                                                break;
                                            case 128:
                                                str8 = "VP9 Level 4.1";
                                                break;
                                            case 256:
                                                str8 = "VP9 Level 5";
                                                break;
                                            case 512:
                                                str8 = "VP9 Level 5.1";
                                                break;
                                            case 1024:
                                                str8 = "VP9 Level 5.2";
                                                break;
                                            case EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH /* 2048 */:
                                                str8 = "VP9 Level 6";
                                                break;
                                            case 4096:
                                                str8 = "VP9 Level 6.1";
                                                break;
                                            case Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED /* 8192 */:
                                                str8 = "VP9 Level 6.2";
                                                break;
                                        }
                                    } else {
                                        str8 = "VP9 Level 1.1";
                                    }
                                }
                                if (!str7.equals("Unknown Profile") && !str8.equals("Unknown Level")) {
                                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                    sbA0k2.append('(');
                                    sbA0k2.append(str7);
                                    sbA0k2.append(',');
                                    String strA0t = AbstractC22360AkL.A0t(str8, sbA0k2);
                                    if (strA0t != null) {
                                        arrayListA0t.add(strA0t);
                                    }
                                }
                            }
                            strA0b = AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", arrayListA0t, null, -1);
                        }
                        arrayMap4.put("profile_levels_string", strA0b);
                        int[] iArr = capabilitiesForType.colorFormats;
                        if (iArr != null && iArr.length != 0) {
                            StringBuilder sbA0k3 = AnonymousClass001.A0k();
                            sbA0k3.append((CharSequence) "");
                            int i9 = 0;
                            for (int i10 : iArr) {
                                i9++;
                                if (i9 > 1) {
                                    sbA0k3.append((CharSequence) InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                                }
                                sbA0k3.append((CharSequence) String.valueOf(i10));
                            }
                            sbA0k3.append((CharSequence) "");
                            string3 = sbA0k3.toString();
                        }
                        arrayMap4.put("color_formats", string3);
                        int[] iArr2 = capabilitiesForType.colorFormats;
                        if (iArr2 == null || (length = iArr2.length) == 0) {
                            strA0b2 = null;
                        } else {
                            ArrayList arrayListA0u = AnonymousClass001.A0u(length);
                            int i11 = 0;
                            do {
                                int i12 = iArr2[i11];
                                switch (i12) {
                                    case 1:
                                        strA00 = "Monochrome";
                                        break;
                                    case 2:
                                        strA00 = "8bitRGB332";
                                        break;
                                    case 3:
                                        strA00 = "12bitRGB444";
                                        break;
                                    case 4:
                                        strA00 = "16bitARGB4444";
                                        break;
                                    case 5:
                                        strA00 = "16bitARGB1555";
                                        break;
                                    case 6:
                                        strA00 = "16bitRGB565";
                                        break;
                                    case 7:
                                        strA00 = "16bitBGR565";
                                        break;
                                    case 8:
                                        strA00 = "18bitRGB666";
                                        break;
                                    case 9:
                                        strA00 = "18bitARGB1665";
                                        break;
                                    case 10:
                                        strA00 = "19bitARGB1666";
                                        break;
                                    case 11:
                                        strA00 = "24bitRGB888";
                                        break;
                                    case 12:
                                        strA00 = "24bitBGR888";
                                        break;
                                    case 13:
                                        strA00 = "24bitARGB1887";
                                        break;
                                    case 14:
                                        strA00 = "25bitARGB1888";
                                        break;
                                    case 15:
                                        strA00 = "32bitBGRA8888";
                                        break;
                                    case 16:
                                        strA00 = "32bitARGB8888";
                                        break;
                                    case 17:
                                        strA00 = "YUV411Planar";
                                        break;
                                    case 18:
                                        strA00 = "YUV411PackedPlanar";
                                        break;
                                    default:
                                        switch (i12) {
                                            case 20:
                                                strA00 = "YUV420PackedPlanar";
                                                break;
                                            case 2130708361:
                                                strA00 = AbstractC36434HSp.A00(88);
                                                break;
                                            case 2130710294:
                                                strA00 = "64bitABGRFloat";
                                                break;
                                            case 2130747392:
                                                strA00 = "32bitABGR8888";
                                                break;
                                            case 2130750114:
                                                strA00 = "32bitABGR2101010";
                                                break;
                                            case 2134288520:
                                                strA00 = "RGBAFlexible";
                                                break;
                                            case 2134292616:
                                                strA00 = "RGBFlexible";
                                                break;
                                            case 2135033992:
                                                strA00 = "YUV420Flexible";
                                                break;
                                            default:
                                                switch (i12) {
                                                    case 25:
                                                        strA00 = "YCbYCr";
                                                        break;
                                                    case 26:
                                                        strA00 = "YCrYCb";
                                                        break;
                                                    case 27:
                                                        strA00 = "CbYCrY";
                                                        break;
                                                    case 28:
                                                        strA00 = "CrYCbY";
                                                        break;
                                                    default:
                                                        switch (i12) {
                                                            case 30:
                                                                strA00 = "RawBayer8bit";
                                                                break;
                                                            case 31:
                                                                strA00 = "RawBayer10bit";
                                                                break;
                                                            case 32:
                                                                strA00 = "RawBayer8bitcompressed";
                                                                break;
                                                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                                                strA00 = "L2";
                                                                break;
                                                            case 34:
                                                                strA00 = "L4";
                                                                break;
                                                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                                                                strA00 = "L8";
                                                                break;
                                                            case 36:
                                                                strA00 = "L16";
                                                                break;
                                                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                                                strA00 = "L24";
                                                                break;
                                                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                                                strA00 = "L32";
                                                                break;
                                                            default:
                                                                switch (i12) {
                                                                    case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                                                                        strA00 = "18BitBGR666";
                                                                        break;
                                                                    case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                                                                        strA00 = "24BitARGB6666";
                                                                        break;
                                                                    case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                                                                        strA00 = "24BitABGR6666";
                                                                        break;
                                                                    default:
                                                                        strA00 = "Unknown color format";
                                                                        break;
                                                                }
                                                        }
                                                }
                                        }
                                }
                                arrayListA0u.add(strA00);
                                i11++;
                            } while (i11 < length);
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            for (Object obj : arrayListA0u) {
                                if (!C24750yX.areEqual(obj, "Unknown color format")) {
                                    arrayListA0t2.add(obj);
                                }
                            }
                            strA0b2 = AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", arrayListA0t2, null, -1);
                        }
                        arrayMap4.put("color_formats_string", strA0b2);
                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                        try {
                            ArrayList arrayListA0t4 = A00;
                            if (arrayListA0t4 == null) {
                                Field[] fields = capabilitiesForType.getClass().getFields();
                                C24750yX.A0C(fields);
                                ArrayList<Field> arrayListA0t5 = AnonymousClass001.A0t();
                                for (Field field : fields) {
                                    String name = field.getName();
                                    C24750yX.A0C(name);
                                    if (C24750yX.A0W("FEATURE_", 1, name)) {
                                        arrayListA0t5.add(field);
                                    }
                                }
                                ArrayList arrayListA0t6 = AnonymousClass001.A0t();
                                for (Field field2 : arrayListA0t5) {
                                    try {
                                        Object obj2 = field2.get(null);
                                        AbstractC44810L6p.A1J(obj2);
                                        c0ak = (String) obj2;
                                    } catch (Throwable th2) {
                                        c0ak = new C0AK(th2);
                                    }
                                    Throwable thA00 = C0AW.A00(c0ak);
                                    if (thA00 != null) {
                                        C18960nH.A0Q("DeviceMediaCodecInfoLogger", thA00, AbstractC10760Rg.A0a("Could not access feature name from field: ", field2.getName(), '.'));
                                    }
                                    if (!(c0ak instanceof C0AK) && c0ak != null) {
                                        arrayListA0t6.add(c0ak);
                                    }
                                }
                                arrayListA0t4 = AnonymousClass001.A0t();
                                AbstractC12100Xa.A14(arrayListA0t6, arrayListA0t4);
                            }
                            A00 = arrayListA0t4;
                            Iterator it3 = arrayListA0t4.iterator();
                            while (it3.hasNext()) {
                                String strA0h = AnonymousClass001.A0h(it3);
                                if (capabilitiesForType.isFeatureSupported(strA0h)) {
                                    arrayListA0t3.add(strA0h);
                                }
                            }
                        } catch (Throwable th3) {
                            c53882Qhu.A00("DeviceMediaCodecInfoLogger_get_supported_features_error", th3);
                        }
                        arrayMap4.put("features", AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", arrayListA0t3, null, -1));
                        if (i4 >= 29 && (videoCapabilities = capabilitiesForType.getVideoCapabilities()) != null && (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) != null) {
                            for (C03R c03r : AbstractC16250gj.A1H(C18N.A17("1080p@30", MediaCodecInfo.VideoCapabilities.PerformancePoint.FHD_30), C18N.A17("1080p@60", MediaCodecInfo.VideoCapabilities.PerformancePoint.FHD_60), C18N.A17("720p@30", MediaCodecInfo.VideoCapabilities.PerformancePoint.HD_30), C18N.A17("720p@60", MediaCodecInfo.VideoCapabilities.PerformancePoint.HD_60), C18N.A17("480p@30", MediaCodecInfo.VideoCapabilities.PerformancePoint.SD_30), C18N.A17("480p@60", MediaCodecInfo.VideoCapabilities.PerformancePoint.SD_60))) {
                                Object obj3 = c03r.first;
                                Object obj4 = c03r.second;
                                C24750yX.A0C(obj4);
                                MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj4;
                                boolean z2 = false;
                                if (!(supportedPerformancePoints instanceof Collection) || !supportedPerformancePoints.isEmpty()) {
                                    Iterator<MediaCodecInfo.VideoCapabilities.PerformancePoint> it4 = supportedPerformancePoints.iterator();
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            break;
                                        } else if (it4.next().covers(performancePoint)) {
                                            z2 = true;
                                        }
                                    }
                                }
                                arrayMap4.put(obj3, Boolean.valueOf(z2));
                            }
                        }
                        MediaCodecInfo.EncoderCapabilities encoderCapabilities = capabilitiesForType.getEncoderCapabilities();
                        if (encoderCapabilities != null) {
                            Range<Integer> complexityRange = encoderCapabilities.getComplexityRange();
                            arrayMap4.put("encoder_complexity_range", complexityRange != null ? complexityRange.toString() : null);
                            Range<Integer> qualityRange = encoderCapabilities.getQualityRange();
                            arrayMap4.put("encoder_quality_range", qualityRange != null ? qualityRange.toString() : null);
                            ArrayList arrayListA0t7 = AnonymousClass001.A0t();
                            if (encoderCapabilities.isBitrateModeSupported(2)) {
                                arrayListA0t7.add("CBR");
                            }
                            if (encoderCapabilities.isBitrateModeSupported(1)) {
                                arrayListA0t7.add("VBR");
                            }
                            if (encoderCapabilities.isBitrateModeSupported(0)) {
                                arrayListA0t7.add("CQ");
                            }
                            arrayMap4.put("encoder_bitrate_modes", AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", arrayListA0t7, null, -1));
                        }
                        MediaCodecInfo.AudioCapabilities audioCapabilities = capabilitiesForType.getAudioCapabilities();
                        if (audioCapabilities != null) {
                            Range<Integer> bitrateRange = audioCapabilities.getBitrateRange();
                            arrayMap4.put("audio_bitrate_range", bitrateRange != null ? bitrateRange.toString() : null);
                            arrayMap4.put("audio_max_input_channels", Integer.valueOf(audioCapabilities.getMaxInputChannelCount()));
                            Range<Integer>[] supportedSampleRateRanges = audioCapabilities.getSupportedSampleRateRanges();
                            if (supportedSampleRateRanges == null || (string2 = AbstractC061004r.A05(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", null, supportedSampleRateRanges)) == null) {
                                int[] supportedSampleRates = audioCapabilities.getSupportedSampleRates();
                                C24750yX.A0C(supportedSampleRates);
                                StringBuilder sbA0k4 = AnonymousClass001.A0k();
                                sbA0k4.append((CharSequence) "");
                                int i13 = 0;
                                for (int i14 : supportedSampleRates) {
                                    i13++;
                                    if (i13 > 1) {
                                        sbA0k4.append((CharSequence) ";");
                                    }
                                    sbA0k4.append((CharSequence) String.valueOf(i14));
                                }
                                sbA0k4.append((CharSequence) "");
                                string2 = sbA0k4.toString();
                            }
                            arrayMap4.put("audio_supported_sample_rates", string2);
                        }
                        MediaCodecInfo.VideoCapabilities videoCapabilities2 = capabilitiesForType.getVideoCapabilities();
                        if (videoCapabilities2 != null) {
                            arrayMap4.put("video_height_alignment", Integer.valueOf(videoCapabilities2.getHeightAlignment()));
                            arrayMap4.put("video_width_alignment", Integer.valueOf(videoCapabilities2.getWidthAlignment()));
                            Range<Integer> bitrateRange2 = videoCapabilities2.getBitrateRange();
                            arrayMap4.put("video_bitrate_range", bitrateRange2 != null ? bitrateRange2.toString() : null);
                            Range<Integer> supportedFrameRates = videoCapabilities2.getSupportedFrameRates();
                            arrayMap4.put("video_frame_rates", supportedFrameRates != null ? supportedFrameRates.toString() : null);
                            Range<Integer> supportedHeights = videoCapabilities2.getSupportedHeights();
                            arrayMap4.put("video_supported_heights", supportedHeights != null ? supportedHeights.toString() : null);
                            Range<Integer> supportedWidths = videoCapabilities2.getSupportedWidths();
                            arrayMap4.put("video_supported_widths", supportedWidths != null ? supportedWidths.toString() : null);
                            if (videoCapabilities2.isSizeSupported(1280, 720)) {
                                arrayMap4.put("video_hd_frame_rate", Integer.valueOf((int) AbstractC50863Ofy.A01(videoCapabilities2.getSupportedFrameRatesFor(1280, 720).getUpper())));
                            }
                            if (i4 >= 29) {
                                List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints2 = videoCapabilities2.getSupportedPerformancePoints();
                                arrayMap4.put("video_performance_points", supportedPerformancePoints2 != null ? AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", supportedPerformancePoints2, null, -1) : null);
                            }
                        }
                        arrayMap4.put("max_instances", Integer.valueOf(capabilitiesForType.getMaxSupportedInstances()));
                        if (i4 >= 29) {
                            arrayMap4.put("is_alias", Boolean.valueOf(mediaCodecInfo.isAlias()));
                            arrayMap4.put("is_hardware", Boolean.valueOf(mediaCodecInfo.isHardwareAccelerated()));
                            arrayMap4.put("is_software_only", Boolean.valueOf(mediaCodecInfo.isSoftwareOnly()));
                            arrayMap4.put("is_vendor", Boolean.valueOf(mediaCodecInfo.isVendor()));
                            arrayMap4.put(AbstractC56223RyW.A00(122), mediaCodecInfo.getCanonicalName());
                        }
                    } catch (Exception e) {
                        arrayMap4.put("extraction_error", e.getMessage());
                    }
                    try {
                        C0M4 c0m44 = A05.A00;
                        C18N.A0W(c0m44).markerStart(1910237);
                        Iterator it5 = arrayMap4.entrySet().iterator();
                        while (it5.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(it5);
                            String strA0j = AnonymousClass001.A0j(entryA13);
                            Object value = entryA13.getValue();
                            if (value != null) {
                                if (value instanceof String) {
                                    quickPerformanceLoggerA0W = C18N.A0W(c0m44);
                                    string = (String) value;
                                } else if (value instanceof Boolean) {
                                    C18N.A0W(c0m44).markerAnnotate(1910237, strA0j, AnonymousClass001.A1U(value));
                                } else if (value instanceof Integer) {
                                    C18N.A0W(c0m44).markerAnnotate(1910237, strA0j, AnonymousClass001.A01(value));
                                } else if (value instanceof Long) {
                                    C18N.A0W(c0m44).markerAnnotate(1910237, strA0j, AnonymousClass001.A07(value));
                                } else {
                                    if (value instanceof Double) {
                                        quickPerformanceLoggerA0W2 = C18N.A0W(c0m44);
                                        dA01 = AbstractC50863Ofy.A01(value);
                                    } else if (value instanceof Float) {
                                        quickPerformanceLoggerA0W2 = C18N.A0W(c0m44);
                                        dA01 = C18N.A00(value);
                                    } else {
                                        if (!(value instanceof Object[])) {
                                            if (value instanceof int[]) {
                                                C18N.A0W(c0m44).markerAnnotate(1910237, strA0j, (int[]) value);
                                            } else if (value instanceof double[]) {
                                                C18N.A0W(c0m44).markerAnnotate(1910237, strA0j, (double[]) value);
                                            } else if (value instanceof long[]) {
                                                C18N.A0W(c0m44).markerAnnotate(1910237, strA0j, (long[]) value);
                                            } else if (value instanceof boolean[]) {
                                                C18N.A0W(c0m44).markerAnnotate(1910237, strA0j, (boolean[]) value);
                                            }
                                        }
                                        quickPerformanceLoggerA0W = C18N.A0W(c0m44);
                                        string = value.toString();
                                    }
                                    quickPerformanceLoggerA0W2.markerAnnotate(1910237, strA0j, dA01);
                                }
                                quickPerformanceLoggerA0W.markerAnnotate(1910237, strA0j, string);
                            }
                        }
                        C18N.A0W(c0m44).markerEnd(1910237, (short) 2);
                    } catch (Throwable th4) {
                        C0M4 c0m45 = A05.A00;
                        C18N.A0W(c0m45).markerAnnotate(1910237, "error", th4.toString());
                        C18N.A0W(c0m45).markerEnd(1910237, (short) 3);
                        c53882Qhu.A00("mediacodec_capability_qpl_err", th4);
                    }
                }
            }
        } catch (Exception e2) {
            C18960nH.A0Q("DeviceMediaCodecInfoLogger", e2, "Error During MediaCodec info reporting");
        }
    }
}
