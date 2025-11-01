package p000X;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.ColorSpaceTransform;
import android.hardware.camera2.params.RggbChannelVector;
import android.os.Build;
import android.util.Range;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.QSz */
/* loaded from: classes10.dex */
public abstract class AbstractC53614QSz {
    public static int A00(CameraManager cameraManager, CaptureRequest.Builder builder, C51801P3g c51801P3g, QYE qye, String str, int i) {
        CaptureRequest.Key key;
        if (c51801P3g == null || qye == null) {
            throw AnonymousClass001.A0P("Trying to update builder after camera closed.");
        }
        int i2 = 0;
        if (i != 0) {
            int iA0D = AbstractC50865Og0.A0D(AbstractC53883Qhv.A10, c51801P3g);
            if (iA0D == -1) {
                return iA0D;
            }
            if (iA0D == 1 && AbstractC50864Ofz.A1a(QYE.A0J, qye)) {
                i2 = 1;
            }
            key = CaptureRequest.CONTROL_AWB_MODE;
        } else {
            int iA0D2 = AbstractC50865Og0.A0D(AbstractC53883Qhv.A0E, c51801P3g);
            if (iA0D2 == 4) {
                if (AbstractC50864Ofz.A1a(QYE.A0H, qye)) {
                    i2 = 4;
                }
            } else if (iA0D2 == 3) {
                if (AbstractC50864Ofz.A1a(QYE.A0I, qye)) {
                    i2 = 3;
                }
            } else if (iA0D2 == 1) {
                if (AbstractC50864Ofz.A1a(QYE.A0G, qye)) {
                    i2 = 1;
                }
            } else if (iA0D2 == 0 && AbstractC50864Ofz.A1a(QYE.A0S, qye)) {
                Number number = (Number) AbstractC50863Ofy.A0l(AbstractC53883Qhv.A0d, c51801P3g);
                float fFloatValue = number.floatValue();
                CameraCharacteristics.Key key2 = CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE;
                if (str == null) {
                    throw new C55160RbY("Camera ID must be provided to check supported modes.");
                }
                Object obj = QUT.A00(cameraManager, str).get(key2);
                C06D.A02(obj);
                if (fFloatValue >= C18N.A00(obj)) {
                    builder.set(CaptureRequest.LENS_FOCUS_DISTANCE, number);
                }
            }
            key = CaptureRequest.CONTROL_AF_MODE;
        }
        AbstractC50863Ofy.A1F(builder, key, i2);
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:243:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x02c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(CaptureRequest.Builder builder, C51801P3g c51801P3g, QYE qye, int i) {
        CaptureRequest.Key key;
        Object objValueOf;
        C53392QFd c53392QFd;
        String str;
        String str2;
        C53393QFe c53393QFe;
        CaptureRequest.Key key2;
        Object obj;
        Integer numValueOf;
        Integer numValueOf2;
        if (c51801P3g == null || qye == null) {
            throw AnonymousClass001.A0P("Trying to update builder after camera closed.");
        }
        int iA02 = 3;
        switch (i) {
            case 0:
                boolean zA1a = AbstractC50865Og0.A1a(AbstractC53883Qhv.A0O, c51801P3g);
                Number number = (Number) AbstractC50863Ofy.A0l(AbstractC53883Qhv.A0B, c51801P3g);
                int iIntValue = number.intValue();
                Number numberValueOf = (Number) c51801P3g.A05(AbstractC53883Qhv.A0C);
                if (numberValueOf != null) {
                    numberValueOf = Float.valueOf(AbstractC50864Ofz.A01(1.0f, numberValueOf.floatValue(), 0.0f));
                }
                if (!AbstractC50863Ofy.A13(QYE.A0y, qye).contains(number)) {
                    iA02 = zA1a ? 1 : 0;
                    if (!zA1a && !AbstractC50864Ofz.A1a(QYE.A06, qye)) {
                        return;
                    }
                    key = CaptureRequest.CONTROL_AE_MODE;
                    objValueOf = Integer.valueOf(iA02);
                } else if (iIntValue == 0) {
                    AbstractC50863Ofy.A1F(builder, CaptureRequest.FLASH_MODE, 0);
                    if (Build.VERSION.SDK_INT >= 35 && AbstractC50864Ofz.A1a(QYE.A0E, qye)) {
                        iA02 = 6;
                        if (!AbstractC50865Og0.A1a(AbstractC53883Qhv.A0e, c51801P3g)) {
                        }
                        if (!zA1a) {
                        }
                        key = CaptureRequest.CONTROL_AE_MODE;
                        objValueOf = Integer.valueOf(iA02);
                    }
                } else if (iIntValue == 1) {
                    CaptureRequest.Key key3 = CaptureRequest.FLASH_MODE;
                    if (zA1a) {
                        AbstractC50863Ofy.A1F(builder, key3, 0);
                        key = CaptureRequest.CONTROL_AE_MODE;
                        objValueOf = Integer.valueOf(iA02);
                    } else {
                        AbstractC50863Ofy.A1F(builder, key3, 1);
                        if (numberValueOf != null && Build.VERSION.SDK_INT >= 35) {
                            c53392QFd = QYE.A04;
                            float f = 1.0f - 0.0f;
                            AbstractC50863Ofy.A1F(builder, new CaptureRequest.Key("android.flash.strengthLevel", Integer.TYPE), (int) (1.0f + (AbstractC50863Ofy.A02(numberValueOf.floatValue(), 0.0f, f, (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1))) * (AbstractC50864Ofz.A09(c53392QFd, qye) - 1.0f))));
                        }
                        iA02 = zA1a ? 1 : 0;
                        if (!zA1a) {
                        }
                        key = CaptureRequest.CONTROL_AE_MODE;
                        objValueOf = Integer.valueOf(iA02);
                    }
                } else if (iIntValue != 2) {
                    if (iIntValue == 3) {
                        AbstractC50863Ofy.A1F(builder, CaptureRequest.FLASH_MODE, 2);
                        if (numberValueOf != null && Build.VERSION.SDK_INT >= 35) {
                            c53392QFd = QYE.A05;
                            float f2 = 1.0f - 0.0f;
                            AbstractC50863Ofy.A1F(builder, new CaptureRequest.Key("android.flash.strengthLevel", Integer.TYPE), (int) (1.0f + (AbstractC50863Ofy.A02(numberValueOf.floatValue(), 0.0f, f2, (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1))) * (AbstractC50864Ofz.A09(c53392QFd, qye) - 1.0f))));
                        }
                    }
                    iA02 = zA1a ? 1 : 0;
                    if (!zA1a) {
                        return;
                    }
                    key = CaptureRequest.CONTROL_AE_MODE;
                    objValueOf = Integer.valueOf(iA02);
                } else {
                    iA02 = AbstractC36437HSs.A02(zA1a ? 1 : 0);
                    AbstractC50863Ofy.A1F(builder, CaptureRequest.FLASH_MODE, 0);
                    if (!zA1a) {
                    }
                    key = CaptureRequest.CONTROL_AE_MODE;
                    objValueOf = Integer.valueOf(iA02);
                }
                builder.set(key, objValueOf);
                return;
            case 1:
                if (AbstractC50864Ofz.A1a(QYE.A0L, qye)) {
                    key = CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION;
                    c53393QFe = AbstractC53883Qhv.A09;
                    objValueOf = c51801P3g.A05(c53393QFe);
                    builder.set(key, objValueOf);
                    return;
                }
                return;
            case 2:
                if (AbstractC50865Og0.A1a(AbstractC53883Qhv.A0O, c51801P3g)) {
                    C53393QFe c53393QFe2 = AbstractC53883Qhv.A08;
                    if (AbstractC50865Og0.A0D(c53393QFe2, c51801P3g) == 0 || AbstractC50865Og0.A0D(c53393QFe2, c51801P3g) == 3) {
                    }
                    if (AbstractC50864Ofz.A1a(QYE.A0M, qye) || z) {
                        str = "CaptureRequestHelper";
                        str2 = "EXPOSURE_TIME not supported or AE on";
                        AbstractC54007Qlg.A03(str, str2);
                        return;
                    } else {
                        key = CaptureRequest.SENSOR_EXPOSURE_TIME;
                        objValueOf = c51801P3g.A05(AbstractC53883Qhv.A0A);
                        builder.set(key, objValueOf);
                        return;
                    }
                }
                z = false;
                if (AbstractC50864Ofz.A1a(QYE.A0M, qye)) {
                }
                str = "CaptureRequestHelper";
                str2 = "EXPOSURE_TIME not supported or AE on";
                AbstractC54007Qlg.A03(str, str2);
                return;
            case 3:
                boolean zA02 = AbstractC58553TNs.A02(TKY.A00);
                C53393QFe c53393QFe3 = AbstractC53883Qhv.A0t;
                Object objA0l = AbstractC50863Ofy.A0l(c53393QFe3, c51801P3g);
                if (!zA02) {
                    Number number2 = (Number) objA0l;
                    int iIntValue2 = number2.intValue();
                    if (iIntValue2 != 17) {
                        if (iIntValue2 != 0) {
                        }
                        key = CaptureRequest.CONTROL_SCENE_MODE;
                    } else if (AbstractC50865Og0.A1a(AbstractC53883Qhv.A0W, c51801P3g) && AbstractC50864Ofz.A1a(QYE.A0Q, qye)) {
                        key = CaptureRequest.CONTROL_SCENE_MODE;
                        objValueOf = 18;
                    }
                    if (AbstractC50863Ofy.A13(QYE.A19, qye).contains(number2)) {
                        key2 = CaptureRequest.CONTROL_SCENE_MODE;
                        obj = number2;
                        builder.set(key2, obj);
                        return;
                    }
                    key = CaptureRequest.CONTROL_SCENE_MODE;
                } else if (AnonymousClass001.A01(objA0l) == 0 || !AbstractC50864Ofz.A1a(QYE.A0Q, qye)) {
                    AbstractC50863Ofy.A1F(builder, CaptureRequest.CONTROL_MODE, 1);
                    key = CaptureRequest.CONTROL_SCENE_MODE;
                } else {
                    AbstractC50863Ofy.A1F(builder, CaptureRequest.CONTROL_MODE, 2);
                    key = CaptureRequest.CONTROL_SCENE_MODE;
                    objValueOf = c51801P3g.A05(c53393QFe3);
                }
                builder.set(key, objValueOf);
                return;
            case 4:
                if (AbstractC50864Ofz.A1a(QYE.A0g, qye)) {
                    if (AbstractC50865Og0.A1a(AbstractC53883Qhv.A0Z, c51801P3g)) {
                        key = CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE;
                        builder.set(key, objValueOf);
                        return;
                    }
                    key = CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE;
                    builder.set(key, objValueOf);
                    return;
                }
                return;
            case 5:
                if (AbstractC50865Og0.A1a(AbstractC53883Qhv.A0Z, c51801P3g)) {
                    return;
                }
                if (AbstractC50865Og0.A1a(AbstractC53883Qhv.A0Y, c51801P3g)) {
                    int iA1N = (Build.VERSION.SDK_INT < 33 || !AbstractC50864Ofz.A1a(QYE.A0W, qye)) ? AnonymousClass001.A1N(AbstractC50864Ofz.A1a(QYE.A0X, qye) ? 1 : 0) : 2;
                    key = CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE;
                    objValueOf = Integer.valueOf(iA1N);
                    builder.set(key, objValueOf);
                    return;
                }
                key = CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE;
                builder.set(key, objValueOf);
                return;
            case 6:
                if (AbstractC50864Ofz.A1a(QYE.A0V, qye)) {
                    boolean zA1a2 = AbstractC50865Og0.A1a(AbstractC53883Qhv.A0X, c51801P3g);
                    key = CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE;
                    objValueOf = zA1a2 ? 1 : 0;
                    builder.set(key, objValueOf);
                    return;
                }
                return;
            case 7:
                if (AbstractC50865Og0.A1a(AbstractC53883Qhv.A0O, c51801P3g)) {
                    C53393QFe c53393QFe4 = AbstractC53883Qhv.A08;
                    z = (AbstractC50865Og0.A0D(c53393QFe4, c51801P3g) == 0 || AbstractC50865Og0.A0D(c53393QFe4, c51801P3g) == 3) ? false : true;
                    if (!AbstractC50864Ofz.A1a(QYE.A0R, qye) || z) {
                        str = "CaptureRequestHelper";
                        str2 = "ISO_RANGE not supported or AE on";
                        AbstractC54007Qlg.A03(str, str2);
                        return;
                    } else {
                        key = CaptureRequest.SENSOR_SENSITIVITY;
                        c53393QFe = AbstractC53883Qhv.A0L;
                        objValueOf = c51801P3g.A05(c53393QFe);
                    }
                }
                builder.set(key, objValueOf);
                return;
            case 8:
                Object objA0l2 = AbstractC50863Ofy.A0l(AbstractC53883Qhv.A00, c51801P3g);
                if (AbstractC50863Ofy.A13(QYE.A0s, qye).contains(objA0l2)) {
                    key2 = CaptureRequest.CONTROL_AE_ANTIBANDING_MODE;
                    obj = objA0l2;
                    builder.set(key2, obj);
                    return;
                }
                return;
            case 9:
                if (AbstractC58553TNs.A02(TKY.A00)) {
                    return;
                }
                key = CaptureRequest.CONTROL_MODE;
                c53393QFe = AbstractC53883Qhv.A08;
                objValueOf = c51801P3g.A05(c53393QFe);
                builder.set(key, objValueOf);
                return;
            case 10:
                if (AbstractC50864Ofz.A1a(QYE.A0e, qye)) {
                    C53393QFe c53393QFe5 = AbstractC53883Qhv.A08;
                    if (AbstractC50865Og0.A0D(c53393QFe5, c51801P3g) == 0 || AbstractC50865Og0.A0D(c53393QFe5, c51801P3g) == 3) {
                        key = CaptureRequest.LENS_APERTURE;
                        objValueOf = c51801P3g.A05(AbstractC53883Qhv.A01);
                        builder.set(key, objValueOf);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                if (AbstractC50864Ofz.A1a(QYE.A0F, qye) && AbstractC50865Og0.A0D(AbstractC53883Qhv.A05, c51801P3g) == 0) {
                    float[] fArr = (float[]) AbstractC50863Ofy.A0l(AbstractC53883Qhv.A04, c51801P3g);
                    objValueOf = new RggbChannelVector(fArr[0], fArr[1], fArr[2], fArr[3]);
                    key = CaptureRequest.COLOR_CORRECTION_GAINS;
                    builder.set(key, objValueOf);
                    return;
                }
                return;
            case 12:
                if (AbstractC50864Ofz.A1a(QYE.A0F, qye)) {
                    key = CaptureRequest.COLOR_CORRECTION_MODE;
                    c53393QFe = AbstractC53883Qhv.A05;
                    objValueOf = c51801P3g.A05(c53393QFe);
                    builder.set(key, objValueOf);
                    return;
                }
                return;
            case 13:
                if (AbstractC50864Ofz.A1a(QYE.A0F, qye) && AbstractC50865Og0.A0D(AbstractC53883Qhv.A05, c51801P3g) == 0) {
                    objValueOf = new ColorSpaceTransform((int[]) AbstractC50863Ofy.A0l(AbstractC53883Qhv.A06, c51801P3g));
                    key = CaptureRequest.COLOR_CORRECTION_TRANSFORM;
                    builder.set(key, objValueOf);
                    return;
                }
                return;
            case 14:
                if (AbstractC50864Ofz.A1a(QYE.A08, qye)) {
                    builder.set(CaptureRequest.CONTROL_AE_LOCK, c51801P3g.A05(AbstractC53883Qhv.A0P));
                }
                if (AbstractC50864Ofz.A1a(QYE.A0B, qye)) {
                    key = CaptureRequest.CONTROL_AWB_LOCK;
                    objValueOf = c51801P3g.A05(AbstractC53883Qhv.A0R);
                    builder.set(key, objValueOf);
                    return;
                }
                return;
            default:
                int[] iArr = (int[]) c51801P3g.A05(AbstractC53883Qhv.A0o);
                if (C54055QnF.A05(AbstractC50863Ofy.A13(QYE.A14, qye), iArr)) {
                    C06D.A02(iArr);
                    boolean zA1a3 = AbstractC50864Ofz.A1a(QYE.A0r, qye);
                    int i2 = iArr[0];
                    if (zA1a3) {
                        numValueOf = Integer.valueOf(i2 / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                        numValueOf2 = Integer.valueOf(iArr[1] / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                    } else {
                        numValueOf = Integer.valueOf(i2);
                        numValueOf2 = Integer.valueOf(iArr[1]);
                    }
                    Range rangeCreate = Range.create(numValueOf, numValueOf2);
                    key2 = CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE;
                    obj = rangeCreate;
                    builder.set(key2, obj);
                    return;
                }
                return;
        }
    }
}
