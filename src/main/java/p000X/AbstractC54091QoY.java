package p000X;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraExtensionCharacteristics;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* renamed from: X.QoY, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC54091QoY {
    public static final int[] A00 = new int[0];
    public static final Range A01;
    public static final boolean A02;

    static {
        Float fA0o = AbstractC22355AkG.A0o();
        A01 = Range.create(fA0o, fA0o);
        A02 = Build.VERSION.SDK_INT >= 30;
    }

    public static int A00(int i) {
        switch (i) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            case 9:
                return 9;
            case 10:
                return 10;
            case 11:
                return 11;
            case 12:
                return 12;
            case 13:
                return 13;
            case 14:
                return 14;
            case 15:
                return 15;
            case 16:
                return 16;
            case 17:
                return 18;
            case 18:
                return 17;
            default:
                return -1;
        }
    }

    public static int A01(CameraCharacteristics.Key key, CameraCharacteristics cameraCharacteristics) {
        Number number = (Number) cameraCharacteristics.get(key);
        if (number != null) {
            return number.intValue();
        }
        return 0;
    }

    public static Range A02(CameraCharacteristics cameraCharacteristics) {
        Float fValueOf;
        Float fValueOf2;
        if (A02) {
            Range range = (Range) cameraCharacteristics.get(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
            if (range != null) {
                Number number = (Number) range.getLower();
                Number number2 = (Number) range.getUpper();
                if (number != null && number2 != null) {
                    fValueOf = Float.valueOf(number.floatValue() * 100.0f);
                    fValueOf2 = Float.valueOf(number2.floatValue() * 100.0f);
                }
            }
            return A01;
        }
        List listA07 = A07(cameraCharacteristics);
        fValueOf = (Float) C18N.A0p(listA07);
        fValueOf2 = (Float) AbstractC50864Ofz.A0y(listA07);
        return new Range(fValueOf, fValueOf2);
    }

    public static ArrayList A03(float f) {
        if (f <= 0.0f) {
            return null;
        }
        double d = f;
        int iLog = (int) ((Math.log(d + 1.0E-11d) * 20.0d) / Math.log(2.0d));
        double d2 = 1.0d;
        double dPow = Math.pow(d, 1.0d / iLog);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        AbstractC50863Ofy.A1S(arrayListA0t, 100.0f);
        for (int i = 0; i < iLog - 1; i++) {
            d2 *= dPow;
            AbstractC50863Ofy.A1S(arrayListA0t, (float) (100.0d * d2));
        }
        AbstractC50863Ofy.A1S(arrayListA0t, f * 100.0f);
        return arrayListA0t;
    }

    public static ArrayList A04(CameraCharacteristics.Key key, CameraCharacteristics cameraCharacteristics) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int[] iArr = (int[]) cameraCharacteristics.get(key);
        if (iArr != null) {
            for (int i : iArr) {
                AnonymousClass001.A1J(arrayListA0t, i);
            }
        }
        return arrayListA0t;
    }

    public static ArrayList A05(CameraCharacteristics cameraCharacteristics) {
        DynamicRangeProfiles dynamicRangeProfiles;
        Number number;
        if (Build.VERSION.SDK_INT >= 33 && A0A(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES, cameraCharacteristics, 18) && (dynamicRangeProfiles = (DynamicRangeProfiles) cameraCharacteristics.get(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES)) != null) {
            Set<Long> supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
            ArrayList arrayListA0v = AnonymousClass001.A0v(supportedProfiles);
            if (supportedProfiles != null) {
                if (!"samsung".equals(Build.MANUFACTURER) || ((AbstractC12590aM.A06 && (number = (Number) AbstractC12590aM.A01(AbstractC12590aM.A01, AnonymousClass001.A1a("ro.build.version.oneui", 0))) != null && number.intValue() >= 60100) || !supportedProfiles.contains(2L))) {
                    return arrayListA0v;
                }
                arrayListA0v.remove((Object) 2L);
                return arrayListA0v;
            }
        }
        return AnonymousClass001.A0t();
    }

    public static List A06(CameraCharacteristics cameraCharacteristics) {
        long[] jArr;
        if (Build.VERSION.SDK_INT < 33 || (jArr = (long[]) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null) {
            return Collections.emptyList();
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (long j : jArr) {
            C18N.A1R(arrayListA0t, j);
        }
        return AbstractC50864Ofz.A1G(arrayListA0t);
    }

    public static List A07(CameraCharacteristics cameraCharacteristics) {
        float fFloatValue;
        Range range;
        if (!A02 || (range = (Range) cameraCharacteristics.get(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE)) == null) {
            Number number = (Number) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
            fFloatValue = number != null ? number.floatValue() : 0.0f;
        } else {
            fFloatValue = C18N.A00(range.getUpper());
        }
        ArrayList arrayListA03 = A03(fFloatValue);
        return arrayListA03 == null ? Collections.emptyList() : AbstractC50864Ofz.A1G(arrayListA03);
    }

    public static List A08(CameraExtensionCharacteristics cameraExtensionCharacteristics) {
        List listEmptyList = Collections.emptyList();
        return (cameraExtensionCharacteristics == null || Build.VERSION.SDK_INT < 33) ? listEmptyList : cameraExtensionCharacteristics.getSupportedExtensions();
    }

    public static List A09(StreamConfigurationMap streamConfigurationMap, int i) {
        Size[] outputSizes;
        int length;
        if (streamConfigurationMap != null) {
            Size[] highResolutionOutputSizes = streamConfigurationMap.getHighResolutionOutputSizes(i);
            outputSizes = streamConfigurationMap.getOutputSizes(i);
            if (highResolutionOutputSizes != null && (length = highResolutionOutputSizes.length) != 0) {
                C06D.A02(outputSizes);
                int length2 = outputSizes.length;
                Size[] sizeArr = new Size[length + length2];
                System.arraycopy(highResolutionOutputSizes, 0, sizeArr, 0, length);
                System.arraycopy(outputSizes, 0, sizeArr, length, length2);
                outputSizes = sizeArr;
            }
        } else {
            outputSizes = null;
        }
        return AbstractC53831Qgw.A01(outputSizes);
    }

    public static boolean A0A(CameraCharacteristics.Key key, CameraCharacteristics cameraCharacteristics, int i) {
        for (int i2 : AbstractC50864Ofz.A1b(key, cameraCharacteristics)) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static boolean A0B(CameraCharacteristics cameraCharacteristics) {
        if (Build.VERSION.SDK_INT >= 34) {
            return A05(cameraCharacteristics).contains(2L);
        }
        return false;
    }

    public static boolean A0C(CameraCharacteristics cameraCharacteristics) {
        Number number;
        return A02 && cameraCharacteristics.get(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE) != null && A0E(cameraCharacteristics, 0) && (number = (Number) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)) != null && number.floatValue() > 0.0f;
    }

    public static boolean A0D(CameraCharacteristics cameraCharacteristics) {
        if (Build.VERSION.SDK_INT >= 33) {
            return A0A(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES, cameraCharacteristics, 2);
        }
        return false;
    }

    public static boolean A0E(CameraCharacteristics cameraCharacteristics, int i) {
        Object obj = cameraCharacteristics.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        C06D.A02(obj);
        int iA01 = AnonymousClass001.A01(obj);
        return iA01 != 2 && iA01 >= i;
    }

    public static boolean A0F(List list) {
        return Build.VERSION.SDK_INT >= 34 && list != null && AbstractC50864Ofz.A1Y(4101, list);
    }
}
