package p000X;

import android.graphics.Rect;
import android.hardware.Camera;
import com.mapbox.mapboxsdk.C0424R;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Qhd */
/* loaded from: classes10.dex */
public final class C53866Qhd {
    public static final AtomicInteger A05 = AbstractC50863Ofy.A18(Integer.MIN_VALUE);
    public int A00;
    public Camera.Parameters A01;
    public Camera A02;
    public C51797P3c A03;
    public C51800P3f A04;

    public static boolean A00(C53866Qhd c53866Qhd, C53393QFe c53393QFe, Object obj) {
        C53393QFe c53393QFe2;
        Object obj2;
        C51800P3f c51800P3f;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        int i = c53393QFe.A00;
        if (i == 0) {
            C06D.A02(obj);
            Boolean bool = (Boolean) obj;
            boolean zBooleanValue = bool.booleanValue();
            if (AbstractC50864Ofz.A1a(QYE.A08, c53866Qhd.A03)) {
                c53866Qhd.A01.setAutoExposureLock(zBooleanValue);
                C51800P3f c51800P3f2 = c53866Qhd.A04;
                c53393QFe2 = AbstractC53883Qhv.A0P;
                c51800P3f = c51800P3f2;
                obj2 = bool;
                c51800P3f.A07(c53393QFe2, obj2);
                return true;
            }
            return false;
        }
        if (i == 1) {
            C06D.A02(obj);
            Boolean bool2 = (Boolean) obj;
            boolean zBooleanValue2 = bool2.booleanValue();
            if (AbstractC50864Ofz.A1a(QYE.A0B, c53866Qhd.A03)) {
                c53866Qhd.A01.setAutoWhiteBalanceLock(zBooleanValue2);
                C51800P3f c51800P3f3 = c53866Qhd.A04;
                c53393QFe2 = AbstractC53883Qhv.A0R;
                c51800P3f = c51800P3f3;
                obj2 = bool2;
                c51800P3f.A07(c53393QFe2, obj2);
                return true;
            }
            return false;
        }
        if (i == 2) {
            C06D.A02(obj);
            boolean zA1U = AnonymousClass001.A1U(obj);
            if (AbstractC50864Ofz.A1a(QYE.A0Q, c53866Qhd.A03)) {
                int i2 = zA1U ? 17 : 0;
                Camera.Parameters parameters = c53866Qhd.A01;
                if (i2 != 0) {
                    switch (i2) {
                        case 16:
                            str = "barcode";
                            break;
                        case 17:
                            Rect rect = AbstractC54004Qlc.A00;
                            str = "hdr";
                            break;
                        default:
                            str = null;
                            break;
                    }
                } else {
                    str = "auto";
                }
                parameters.setSceneMode(str);
                c53866Qhd.A04.A07(AbstractC53883Qhv.A0t, Integer.valueOf(i2));
                if (zA1U) {
                    A00(c53866Qhd, AbstractC53883Qhv.A0s, false);
                    return true;
                }
                return true;
            }
            return false;
        }
        if (i == 3) {
            C06D.A02(obj);
            Boolean bool3 = (Boolean) obj;
            boolean zBooleanValue3 = bool3.booleanValue();
            if (AbstractC50864Ofz.A1a(QYE.A0g, c53866Qhd.A03) && !AbstractC58553TNs.A02(AbstractC58512TKh.A07)) {
                c53866Qhd.A01.setVideoStabilization(zBooleanValue3);
                C51800P3f c51800P3f4 = c53866Qhd.A04;
                c53393QFe2 = AbstractC53883Qhv.A0Z;
                c51800P3f = c51800P3f4;
                obj2 = bool3;
                c51800P3f.A07(c53393QFe2, obj2);
                return true;
            }
            return false;
        }
        if (i == 27) {
            C06D.A02(obj);
            Number number = (Number) obj;
            c53866Qhd.A01.setGpsTimestamp(number.longValue());
            C51800P3f c51800P3f5 = c53866Qhd.A04;
            c53393QFe2 = AbstractC53883Qhv.A0J;
            c51800P3f = c51800P3f5;
            obj2 = number;
        } else {
            if (i == 42) {
                String str8 = (String) obj;
                c53866Qhd.A01.setGpsProcessingMethod(str8);
                c53866Qhd.A04.A07(AbstractC53883Qhv.A0I, str8);
                return true;
            }
            if (i != 45) {
                if (i != 52) {
                    if (i != 57) {
                        if (i != 59) {
                            switch (i) {
                                case 8:
                                    C06D.A02(obj);
                                    Boolean bool4 = (Boolean) obj;
                                    boolean zBooleanValue4 = bool4.booleanValue();
                                    if (!AbstractC58553TNs.A02(AbstractC58512TKh.A06)) {
                                        c53866Qhd.A01.setRecordingHint(zBooleanValue4);
                                        C51800P3f c51800P3f6 = c53866Qhd.A04;
                                        c53393QFe2 = AbstractC53883Qhv.A0s;
                                        c51800P3f = c51800P3f6;
                                        obj2 = bool4;
                                        break;
                                    }
                                    break;
                                case 9:
                                    C06D.A02(obj);
                                    Number number2 = (Number) obj;
                                    switch (number2.intValue()) {
                                        case 0:
                                            str5 = "fixed";
                                            break;
                                        case 1:
                                            str5 = "auto";
                                            break;
                                        case 2:
                                            str5 = "macro";
                                            break;
                                        case 3:
                                            str5 = "continuous-video";
                                            break;
                                        case 4:
                                            str5 = "continuous-picture";
                                            break;
                                        case 5:
                                            str5 = "edof";
                                            break;
                                        case 6:
                                            str5 = "infinity";
                                            break;
                                        default:
                                            return false;
                                    }
                                    if (A01(QYE.A0z, c53866Qhd.A03, number2)) {
                                        c53866Qhd.A01.setFocusMode(str5);
                                        C51800P3f c51800P3f7 = c53866Qhd.A04;
                                        c53393QFe2 = AbstractC53883Qhv.A0E;
                                        c51800P3f = c51800P3f7;
                                        obj2 = number2;
                                        break;
                                    }
                                    break;
                                case 10:
                                    C06D.A02(obj);
                                    Number number3 = (Number) obj;
                                    int iIntValue = number3.intValue();
                                    if (iIntValue == 0) {
                                        str4 = "off";
                                    } else if (iIntValue == 1) {
                                        str4 = "on";
                                    } else if (iIntValue == 2) {
                                        str4 = "auto";
                                    } else if (iIntValue == 3) {
                                        str4 = "torch";
                                    } else if (iIntValue == 4) {
                                        str4 = "red-eye";
                                    }
                                    if (A01(QYE.A0y, c53866Qhd.A03, number3)) {
                                        c53866Qhd.A01.setFlashMode(str4);
                                        C51800P3f c51800P3f8 = c53866Qhd.A04;
                                        c53393QFe2 = AbstractC53883Qhv.A0B;
                                        c51800P3f = c51800P3f8;
                                        obj2 = number3;
                                        break;
                                    }
                                    break;
                                case 11:
                                    C06D.A02(obj);
                                    Number number4 = (Number) obj;
                                    int iIntValue2 = number4.intValue();
                                    if (iIntValue2 == 0) {
                                        str3 = "off";
                                    } else if (iIntValue2 == 1) {
                                        str3 = "50hz";
                                    } else if (iIntValue2 == 2) {
                                        str3 = "60hz";
                                    } else if (iIntValue2 == 3) {
                                        str3 = "auto";
                                    }
                                    if (A01(QYE.A0s, c53866Qhd.A03, number4)) {
                                        c53866Qhd.A01.setAntibanding(str3);
                                        C51800P3f c51800P3f9 = c53866Qhd.A04;
                                        c53393QFe2 = AbstractC53883Qhv.A00;
                                        c51800P3f = c51800P3f9;
                                        obj2 = number4;
                                        break;
                                    }
                                    break;
                                case 12:
                                    C06D.A02(obj);
                                    Number number5 = (Number) obj;
                                    switch (number5.intValue()) {
                                        case 0:
                                            str2 = "none";
                                            break;
                                        case 1:
                                            str2 = "mono";
                                            break;
                                        case 2:
                                            str2 = "negative";
                                            break;
                                        case 3:
                                            str2 = "solarize";
                                            break;
                                        case 4:
                                            str2 = "sepia";
                                            break;
                                        case 5:
                                            str2 = "posterize";
                                            break;
                                        case 6:
                                            str2 = "whiteboard";
                                            break;
                                        case 7:
                                            str2 = "blackboard";
                                            break;
                                        case 8:
                                            str2 = "aqua";
                                            break;
                                        default:
                                            return false;
                                    }
                                    if (A01(QYE.A0u, c53866Qhd.A03, number5)) {
                                        c53866Qhd.A01.setColorEffect(str2);
                                        C51800P3f c51800P3f10 = c53866Qhd.A04;
                                        c53393QFe2 = AbstractC53883Qhv.A07;
                                        c51800P3f = c51800P3f10;
                                        obj2 = number5;
                                        break;
                                    }
                                    break;
                                case 13:
                                    C06D.A02(obj);
                                    Number number6 = (Number) obj;
                                    int iIntValue3 = number6.intValue();
                                    if (AbstractC50864Ofz.A1a(QYE.A0L, c53866Qhd.A03)) {
                                        c53866Qhd.A01.setExposureCompensation(iIntValue3);
                                        C51800P3f c51800P3f11 = c53866Qhd.A04;
                                        c53393QFe2 = AbstractC53883Qhv.A09;
                                        c51800P3f = c51800P3f11;
                                        obj2 = number6;
                                        break;
                                    }
                                    break;
                                case 14:
                                    C06D.A02(obj);
                                    Number number7 = (Number) obj;
                                    int iIntValue4 = number7.intValue();
                                    if (iIntValue4 > 0 && iIntValue4 <= 100) {
                                        c53866Qhd.A01.setJpegQuality(iIntValue4);
                                        C51800P3f c51800P3f12 = c53866Qhd.A04;
                                        c53393QFe2 = AbstractC53883Qhv.A0a;
                                        c51800P3f = c51800P3f12;
                                        obj2 = number7;
                                        break;
                                    }
                                    break;
                                case 15:
                                    C06D.A02(obj);
                                    Number number8 = (Number) obj;
                                    int iIntValue5 = number8.intValue();
                                    if (iIntValue5 > 0 && iIntValue5 <= 100) {
                                        c53866Qhd.A01.setJpegThumbnailQuality(iIntValue5);
                                        C51800P3f c51800P3f13 = c53866Qhd.A04;
                                        c53393QFe2 = AbstractC53883Qhv.A0b;
                                        c51800P3f = c51800P3f13;
                                        obj2 = number8;
                                        break;
                                    }
                                    break;
                                default:
                                    switch (i) {
                                        case 17:
                                            C06D.A02(obj);
                                            Number number9 = (Number) obj;
                                            int iIntValue6 = number9.intValue();
                                            if (A01(QYE.A11, c53866Qhd.A03, number9)) {
                                                c53866Qhd.A01.setPictureFormat(iIntValue6);
                                                C51800P3f c51800P3f14 = c53866Qhd.A04;
                                                c53393QFe2 = AbstractC53883Qhv.A0j;
                                                c51800P3f = c51800P3f14;
                                                obj2 = number9;
                                                break;
                                            }
                                            break;
                                        case 18:
                                            C06D.A02(obj);
                                            Number number10 = (Number) obj;
                                            int iIntValue7 = number10.intValue();
                                            if (A01(QYE.A13, c53866Qhd.A03, number10)) {
                                                c53866Qhd.A01.setPreviewFormat(iIntValue7);
                                                C51800P3f c51800P3f15 = c53866Qhd.A04;
                                                c53393QFe2 = AbstractC53883Qhv.A0n;
                                                c51800P3f = c51800P3f15;
                                                obj2 = number10;
                                                break;
                                            }
                                            break;
                                        case 19:
                                            C06D.A02(obj);
                                            Number number11 = (Number) obj;
                                            int iIntValue8 = number11.intValue();
                                            if (A01(QYE.A15, c53866Qhd.A03, number11)) {
                                                c53866Qhd.A01.setPreviewFrameRate(iIntValue8);
                                                C51800P3f c51800P3f16 = c53866Qhd.A04;
                                                c53393QFe2 = AbstractC53883Qhv.A0p;
                                                c51800P3f = c51800P3f16;
                                                obj2 = number11;
                                                break;
                                            }
                                            break;
                                        default:
                                            switch (i) {
                                                case 21:
                                                    C06D.A02(obj);
                                                    Number number12 = (Number) obj;
                                                    int iIntValue9 = number12.intValue();
                                                    Camera.Parameters parameters2 = c53866Qhd.A01;
                                                    parameters2.setRotation(iIntValue9);
                                                    C51800P3f c51800P3f17 = c53866Qhd.A04;
                                                    c51800P3f17.A07(AbstractC53883Qhv.A0h, number12);
                                                    if (AbstractC50865Og0.A1a(AbstractC53883Qhv.A0V, c51800P3f17)) {
                                                        if (AbstractC50864Ofz.A1a(QYE.A0N, c53866Qhd.A03)) {
                                                            if (iIntValue9 == 90 || iIntValue9 == 270) {
                                                                parameters2.set("snapshot-picture-flip", "flip-v");
                                                                return true;
                                                            }
                                                            parameters2.set("snapshot-picture-flip", "flip-h");
                                                            return true;
                                                        }
                                                    }
                                                    break;
                                                case 22:
                                                    C06D.A02(obj);
                                                    Number number13 = (Number) obj;
                                                    int iIntValue10 = number13.intValue();
                                                    C52646Pqs c52646Pqs = c53866Qhd.A03.A01;
                                                    if (c52646Pqs != null) {
                                                        c53866Qhd.A01.set(c52646Pqs.A03, (String) c52646Pqs.A01.get(iIntValue10));
                                                        C51800P3f c51800P3f18 = c53866Qhd.A04;
                                                        c53393QFe2 = AbstractC53883Qhv.A0L;
                                                        c51800P3f = c51800P3f18;
                                                        obj2 = number13;
                                                        break;
                                                    }
                                                    break;
                                                case 23:
                                                    C06D.A02(obj);
                                                    Number number14 = (Number) obj;
                                                    int iIntValue11 = number14.intValue();
                                                    if (iIntValue11 != 0) {
                                                        switch (iIntValue11) {
                                                            case 2:
                                                                str6 = "action";
                                                                break;
                                                            case 3:
                                                                str6 = "portrait";
                                                                break;
                                                            case 4:
                                                                str6 = "landscape";
                                                                break;
                                                            case 5:
                                                                str6 = "night";
                                                                break;
                                                            case 6:
                                                                str6 = "night-portrait";
                                                                break;
                                                            case 7:
                                                                str6 = "theatre";
                                                                break;
                                                            case 8:
                                                                str6 = "beach";
                                                                break;
                                                            case 9:
                                                                str6 = "snow";
                                                                break;
                                                            case 10:
                                                                str6 = "sunset";
                                                                break;
                                                            case 11:
                                                                str6 = "steadyphoto";
                                                                break;
                                                            case 12:
                                                                str6 = "fireworks";
                                                                break;
                                                            case 13:
                                                                str6 = "sports";
                                                                break;
                                                            case 14:
                                                                str6 = "party";
                                                                break;
                                                            case 15:
                                                                str6 = "candlelight";
                                                                break;
                                                            case 16:
                                                                str6 = "barcode";
                                                                break;
                                                            case 17:
                                                                Rect rect2 = AbstractC54004Qlc.A00;
                                                                str6 = "hdr";
                                                                break;
                                                        }
                                                    } else {
                                                        str6 = "auto";
                                                    }
                                                    if (A01(QYE.A19, c53866Qhd.A03, number14)) {
                                                        c53866Qhd.A01.setSceneMode(str6);
                                                        C51800P3f c51800P3f19 = c53866Qhd.A04;
                                                        c53393QFe2 = AbstractC53883Qhv.A0t;
                                                        c51800P3f = c51800P3f19;
                                                        obj2 = number14;
                                                        break;
                                                    }
                                                    break;
                                                case 24:
                                                    C06D.A02(obj);
                                                    Number number15 = (Number) obj;
                                                    switch (number15.intValue()) {
                                                        case 1:
                                                            str7 = "auto";
                                                            break;
                                                        case 2:
                                                            str7 = "incandescent";
                                                            break;
                                                        case 3:
                                                            str7 = "fluorescent";
                                                            break;
                                                        case 4:
                                                            str7 = "warm-fluorescent";
                                                            break;
                                                        case 5:
                                                            str7 = "daylight";
                                                            break;
                                                        case 6:
                                                            str7 = "cloudy-daylight";
                                                            break;
                                                        case 7:
                                                            str7 = "twilight";
                                                            break;
                                                        case 8:
                                                            str7 = "shade";
                                                            break;
                                                        default:
                                                            return false;
                                                    }
                                                    if (A01(QYE.A1D, c53866Qhd.A03, number15)) {
                                                        c53866Qhd.A01.setWhiteBalance(str7);
                                                        C51800P3f c51800P3f20 = c53866Qhd.A04;
                                                        c53393QFe2 = AbstractC53883Qhv.A10;
                                                        c51800P3f = c51800P3f20;
                                                        obj2 = number15;
                                                        break;
                                                    }
                                                    break;
                                                case 25:
                                                    C06D.A02(obj);
                                                    Number number16 = (Number) obj;
                                                    int iIntValue12 = number16.intValue();
                                                    if (AbstractC50864Ofz.A1a(QYE.A0k, c53866Qhd.A03)) {
                                                        c53866Qhd.A01.setZoom(iIntValue12);
                                                        C51800P3f c51800P3f21 = c53866Qhd.A04;
                                                        c53393QFe2 = AbstractC53883Qhv.A12;
                                                        c51800P3f = c51800P3f21;
                                                        obj2 = number16;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    switch (i) {
                                                        case 30:
                                                            C06D.A02(obj);
                                                            Number number17 = (Number) obj;
                                                            c53866Qhd.A01.setGpsAltitude(number17.doubleValue());
                                                            C51800P3f c51800P3f22 = c53866Qhd.A04;
                                                            c53393QFe2 = AbstractC53883Qhv.A0F;
                                                            c51800P3f = c51800P3f22;
                                                            obj2 = number17;
                                                            break;
                                                        case 31:
                                                            C06D.A02(obj);
                                                            Number number18 = (Number) obj;
                                                            c53866Qhd.A01.setGpsLongitude(number18.doubleValue());
                                                            C51800P3f c51800P3f23 = c53866Qhd.A04;
                                                            c53393QFe2 = AbstractC53883Qhv.A0H;
                                                            c51800P3f = c51800P3f23;
                                                            obj2 = number18;
                                                            break;
                                                        case 32:
                                                            C06D.A02(obj);
                                                            Number number19 = (Number) obj;
                                                            c53866Qhd.A01.setGpsLatitude(number19.doubleValue());
                                                            C51800P3f c51800P3f24 = c53866Qhd.A04;
                                                            c53393QFe2 = AbstractC53883Qhv.A0G;
                                                            c51800P3f = c51800P3f24;
                                                            obj2 = number19;
                                                            break;
                                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                                            C53992Qki c53992Qki = (C53992Qki) obj;
                                                            if (A01(QYE.A16, c53866Qhd.A03, c53992Qki)) {
                                                                Camera.Parameters parameters3 = c53866Qhd.A01;
                                                                C06D.A02(c53992Qki);
                                                                parameters3.setPreviewSize(c53992Qki.A02, c53992Qki.A01);
                                                                c53866Qhd.A04.A07(AbstractC53883Qhv.A0r, c53992Qki);
                                                                return true;
                                                            }
                                                            break;
                                                        case 34:
                                                            C53992Qki c53992Qki2 = (C53992Qki) obj;
                                                            if (A01(QYE.A12, c53866Qhd.A03, c53992Qki2)) {
                                                                Camera.Parameters parameters4 = c53866Qhd.A01;
                                                                C06D.A02(c53992Qki2);
                                                                parameters4.setPictureSize(c53992Qki2.A02, c53992Qki2.A01);
                                                                c53866Qhd.A04.A07(AbstractC53883Qhv.A0l, c53992Qki2);
                                                                return true;
                                                            }
                                                            break;
                                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                                                            if (AbstractC50864Ofz.A1a(QYE.A0K, c53866Qhd.A03)) {
                                                                Camera.Parameters parameters5 = c53866Qhd.A01;
                                                                C06D.A02(obj);
                                                                parameters5.set("video-size", obj.toString());
                                                            }
                                                            c53866Qhd.A04.A07(AbstractC53883Qhv.A0z, obj);
                                                            return true;
                                                        case 36:
                                                            C06D.A02(obj);
                                                            C53992Qki c53992Qki3 = (C53992Qki) obj;
                                                            c53866Qhd.A01.setJpegThumbnailSize(c53992Qki3.A02, c53992Qki3.A01);
                                                            C51800P3f c51800P3f25 = c53866Qhd.A04;
                                                            c53393QFe2 = AbstractC53883Qhv.A0c;
                                                            c51800P3f = c51800P3f25;
                                                            obj2 = c53992Qki3;
                                                            break;
                                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                                            List<Camera.Area> list = (List) obj;
                                                            C51797P3c c51797P3c = c53866Qhd.A03;
                                                            if (AbstractC50864Ofz.A1a(QYE.A0a, c51797P3c)) {
                                                                C06D.A02(list);
                                                                if (list.size() <= AbstractC50864Ofz.A09(QYE.A0m, c51797P3c)) {
                                                                    c53866Qhd.A01.setFocusAreas(list.isEmpty() ? null : list);
                                                                    c53866Qhd.A04.A07(AbstractC53883Qhv.A0D, list);
                                                                    return true;
                                                                }
                                                            }
                                                            break;
                                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                                            List<Camera.Area> list2 = (List) obj;
                                                            C51797P3c c51797P3c2 = c53866Qhd.A03;
                                                            if (AbstractC50864Ofz.A1a(QYE.A0b, c51797P3c2)) {
                                                                C06D.A02(list2);
                                                                if (list2.size() <= AbstractC50864Ofz.A09(QYE.A0n, c51797P3c2)) {
                                                                    c53866Qhd.A01.setMeteringAreas(list2.isEmpty() ? null : list2);
                                                                    c53866Qhd.A04.A07(AbstractC53883Qhv.A0g, list2);
                                                                    return true;
                                                                }
                                                            }
                                                            break;
                                                        case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                                            int[] iArr = (int[]) obj;
                                                            List<int[]> listA13 = AbstractC50863Ofy.A13(QYE.A14, c53866Qhd.A03);
                                                            if (listA13 != null && iArr != null) {
                                                                for (int[] iArr2 : listA13) {
                                                                    int i3 = iArr2[0];
                                                                    int i4 = iArr[0];
                                                                    if (i3 == i4) {
                                                                        int i5 = iArr2[1];
                                                                        int i6 = iArr[1];
                                                                        if (i5 == i6) {
                                                                            c53866Qhd.A01.setPreviewFpsRange(i4, i6);
                                                                            c53866Qhd.A04.A07(AbstractC53883Qhv.A0o, iArr);
                                                                            return true;
                                                                        }
                                                                    }
                                                                }
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            throw AbstractC50864Ofz.A11("Invalid Settings key: ", i);
                                                    }
                                            }
                                    }
                            }
                        } else {
                            C51800P3f c51800P3f26 = c53866Qhd.A04;
                            if (AbstractC50865Og0.A1a(AbstractC53883Qhv.A0V, c51800P3f26)) {
                                if (AbstractC50864Ofz.A1a(QYE.A0N, c53866Qhd.A03)) {
                                    C06D.A02(obj);
                                    Number number20 = (Number) obj;
                                    int iIntValue13 = number20.intValue();
                                    c51800P3f26.A07(AbstractC53883Qhv.A0y, number20);
                                    if (iIntValue13 == 90 || iIntValue13 == 270) {
                                        c53866Qhd.A01.set("video-flip", "flip-v");
                                        return true;
                                    }
                                    c53866Qhd.A01.set("video-flip", "flip-h");
                                    return true;
                                }
                            }
                        }
                        return true;
                    }
                    C06D.A02(obj);
                    if (c53866Qhd.A00 == 1) {
                        if (AbstractC50864Ofz.A1a(QYE.A0N, c53866Qhd.A03)) {
                            C51800P3f c51800P3f27 = c53866Qhd.A04;
                            c53393QFe2 = AbstractC53883Qhv.A0V;
                            c51800P3f = c51800P3f27;
                            obj2 = obj;
                        }
                    }
                } else if (AbstractC50864Ofz.A1a(QYE.A0K, c53866Qhd.A03)) {
                    C06D.A02(null);
                    throw C0RU.createAndThrow();
                }
                return false;
            }
            C06D.A02(obj);
            C51800P3f c51800P3f28 = c53866Qhd.A04;
            c53393QFe2 = AbstractC53883Qhv.A0N;
            c51800P3f = c51800P3f28;
            obj2 = obj;
        }
        c51800P3f.A07(c53393QFe2, obj2);
        return true;
    }

    public static boolean A01(C53392QFd c53392QFd, QYE qye, Object obj) {
        List list = (List) qye.A02(c53392QFd);
        return (list == null || obj == null || !list.contains(obj)) ? false : true;
    }
}
