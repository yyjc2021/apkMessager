package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraExtensionCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Range;
import android.util.Size;
import android.util.SizeF;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.P3e, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51799P3e extends QYE {
    public static final Integer A1X = AbstractC22354AkF.A0r();
    public C53992Qki A00;
    public Boolean A01;
    public Boolean A02;
    public Boolean A03;
    public Boolean A04;
    public Boolean A05;
    public Boolean A06;
    public Boolean A07;
    public Boolean A08;
    public Boolean A09;
    public Boolean A0A;
    public Boolean A0B;
    public Boolean A0C;
    public Boolean A0D;
    public Boolean A0E;
    public Boolean A0F;
    public Boolean A0G;
    public Boolean A0H;
    public Boolean A0I;
    public Boolean A0J;
    public Boolean A0K;
    public Boolean A0L;
    public Boolean A0M;
    public Boolean A0N;
    public Boolean A0O;
    public Boolean A0P;
    public Boolean A0Q;
    public Boolean A0R;
    public Boolean A0S;
    public Boolean A0T;
    public Boolean A0U;
    public Boolean A0V;
    public Boolean A0W;
    public Boolean A0X;
    public Boolean A0Y;
    public Boolean A0Z;
    public Boolean A0a;
    public Boolean A0b;
    public Boolean A0c;
    public Float A0d;
    public Float A0e;
    public Float A0f;
    public Integer A0g;
    public Integer A0h;
    public Integer A0i;
    public Integer A0j;
    public Integer A0k;
    public Integer A0l;
    public Integer A0m;
    public Integer A0n;
    public Integer A0o;
    public Integer A0p;
    public Integer A0q;
    public Integer A0r;
    public List A0s;
    public List A0t;
    public List A0u;
    public List A0v;
    public List A0w;
    public List A0x;
    public List A0y;
    public List A0z;
    public List A10;
    public List A11;
    public List A12;
    public List A13;
    public List A14;
    public List A15;
    public List A16;
    public List A17;
    public List A18;
    public List A19;
    public List A1A;
    public List A1B;
    public List A1C;
    public List A1D;
    public List A1E;
    public List A1F;
    public List A1G;
    public List A1H;
    public List A1I;
    public List A1J;
    public List A1K;
    public List A1L;
    public List A1M;
    public List A1N;
    public List A1O;
    public List A1P;
    public List A1Q;
    public final int A1R;
    public final int A1S;
    public final Context A1T;
    public final CameraCharacteristics A1U;
    public final CameraExtensionCharacteristics A1V;
    public final StreamConfigurationMap A1W;

    public C51799P3e(Context context, CameraCharacteristics cameraCharacteristics, CameraExtensionCharacteristics cameraExtensionCharacteristics, int i, int i2) {
        this.A1T = context;
        this.A1R = i;
        this.A1S = i2;
        this.A1U = cameraCharacteristics;
        this.A1W = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        this.A1V = cameraExtensionCharacteristics;
    }

    public static Boolean A00(CameraCharacteristics.Key key, CameraCharacteristics cameraCharacteristics, int i) {
        return Boolean.valueOf(AbstractC54091QoY.A0A(key, cameraCharacteristics, i));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        if (p000X.TKY.A00() != false) goto L4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:155:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x077b  */
    /* JADX WARN: Removed duplicated region for block: B:629:0x092f  */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.QYE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A02(C53392QFd c53392QFd) {
        Object obj;
        boolean z;
        List listEmptyList;
        int length;
        List listA1G;
        ?? SingletonList;
        ArrayList arrayListA03;
        ArrayList arrayListA0t;
        int i;
        int iValueOf;
        int i2;
        List listA1G2;
        int iValueOf2;
        List listA1G3;
        int i3;
        List listUnmodifiableList;
        List listA1G4;
        List listUnmodifiableList2;
        List listA1G5;
        int i4;
        List listA1G6;
        List listEmptyList2;
        List listEmptyList3;
        int length2;
        int iA08;
        List listA1G7;
        List listA1G8;
        boolean z2;
        List listA08;
        int i5;
        boolean zContains;
        int i6 = c53392QFd.A00;
        boolean zValueOf = false;
        switch (i6) {
            case 1:
                obj = this.A0n;
                if (obj == null) {
                    Integer numValueOf = Integer.valueOf(AbstractC54091QoY.A01(CameraCharacteristics.CONTROL_MAX_REGIONS_AF, this.A1U));
                    this.A0n = numValueOf;
                    return numValueOf;
                }
                return obj;
            case 2:
                obj = this.A0m;
                if (obj == null) {
                    Integer numValueOf2 = Integer.valueOf(AbstractC54091QoY.A01(CameraCharacteristics.CONTROL_MAX_REGIONS_AE, this.A1U));
                    this.A0m = numValueOf2;
                    return numValueOf2;
                }
                return obj;
            case 3:
                obj = this.A0o;
                if (obj == null) {
                    Integer numValueOf3 = Integer.valueOf(AbstractC50864Ofz.A1a(QYE.A0k, this) ? AnonymousClass001.A05(AbstractC50863Ofy.A13(QYE.A1F, this)) : 0);
                    this.A0o = numValueOf3;
                    return numValueOf3;
                }
                return obj;
            case 4:
                obj = this.A0q;
                if (obj == null) {
                    Integer numValueOf4 = Integer.valueOf(AbstractC50864Ofz.A1a(QYE.A0k, this) ? -AbstractC22353AkE.A05(AbstractC50863Ofy.A13(QYE.A1E, this), 1) : 0);
                    this.A0q = numValueOf4;
                    return numValueOf4;
                }
                return obj;
            case 5:
                obj = this.A0e;
                if (obj == null) {
                    Float f = (Float) AbstractC54091QoY.A02(this.A1U).getUpper();
                    this.A0e = f;
                    return f;
                }
                return obj;
            case 6:
                obj = this.A0f;
                if (obj == null) {
                    Float f2 = (Float) AbstractC54091QoY.A02(this.A1U).getLower();
                    this.A0f = f2;
                    return f2;
                }
                return obj;
            case 7:
                obj = this.A0p;
                if (obj == null) {
                    Range range = (Range) this.A1U.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
                    Integer numValueOf5 = Integer.valueOf(range != null ? AnonymousClass001.A01(range.getLower()) : 0);
                    this.A0p = numValueOf5;
                    return numValueOf5;
                }
                return obj;
            case 8:
                obj = this.A0l;
                if (obj == null) {
                    Range range2 = (Range) this.A1U.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
                    Integer numValueOf6 = Integer.valueOf(range2 != null ? AbstractC50864Ofz.A08(range2) : 0);
                    this.A0l = numValueOf6;
                    return numValueOf6;
                }
                return obj;
            case 9:
                return A1X;
            case 10:
                obj = this.A0d;
                if (obj == null) {
                    Number number = (Number) this.A1U.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP);
                    Float fValueOf = Float.valueOf(number != null ? number.floatValue() : 0.0f);
                    this.A0d = fValueOf;
                    return fValueOf;
                }
                return obj;
            case 11:
                obj = this.A0I;
                if (obj == null) {
                    CameraCharacteristics cameraCharacteristics = this.A1U;
                    CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AE_LOCK_AVAILABLE;
                    boolean z3 = AbstractC54091QoY.A02;
                    Boolean boolValueOf = Boolean.valueOf(AbstractC22358AkJ.A1a((Boolean) cameraCharacteristics.get(key)));
                    this.A0I = boolValueOf;
                    return boolValueOf;
                }
                return obj;
            case 12:
                obj = this.A0J;
                if (obj == null) {
                    CameraCharacteristics cameraCharacteristics2 = this.A1U;
                    CameraCharacteristics.Key key2 = CameraCharacteristics.CONTROL_AWB_LOCK_AVAILABLE;
                    boolean z4 = AbstractC54091QoY.A02;
                    Boolean boolValueOf2 = Boolean.valueOf(AbstractC22358AkJ.A1a((Boolean) cameraCharacteristics2.get(key2)));
                    this.A0J = boolValueOf2;
                    return boolValueOf2;
                }
                return obj;
            case 13:
                return A02(QYE.A0k);
            case 14:
                obj = this.A0Y;
                if (obj == null) {
                    Boolean boolValueOf3 = Boolean.valueOf(AbstractC54091QoY.A0E(this.A1U, 0));
                    this.A0Y = boolValueOf3;
                    return boolValueOf3;
                }
                return obj;
            case 15:
                obj = this.A0Z;
                if (obj == null) {
                    Boolean boolA00 = A00(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES, this.A1U, 1);
                    this.A0Z = boolA00;
                    return boolA00;
                }
                return obj;
            case 16:
                obj = this.A0P;
                if (obj == null) {
                    if (!AbstractC58553TNs.A02(TKY.A01)) {
                        if (!AbstractC54091QoY.A0A(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION, this.A1U, 1)) {
                            z = false;
                        }
                    }
                    Boolean boolValueOf4 = Boolean.valueOf(z);
                    this.A0P = boolValueOf4;
                    return boolValueOf4;
                }
                return obj;
            case 17:
                obj = this.A0b;
                if (obj == null) {
                    CameraCharacteristics cameraCharacteristics3 = this.A1U;
                    boolean z5 = AbstractC54091QoY.A02;
                    Number number2 = (Number) cameraCharacteristics3.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
                    if (number2 != null) {
                        z = number2.floatValue() > 0.0f;
                    }
                    Boolean boolValueOf5 = Boolean.valueOf(z);
                    this.A0b = boolValueOf5;
                    return boolValueOf5;
                }
                return obj;
            case 18:
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return Boolean.FALSE;
            case 19:
                obj = this.A0W;
                if (obj == null) {
                    Boolean boolValueOf6 = Boolean.valueOf(AbstractC50864Ofz.A1Y(3, AbstractC50863Ofy.A13(QYE.A0y, this)));
                    this.A0W = boolValueOf6;
                    return boolValueOf6;
                }
                return obj;
            case 20:
                obj = this.A03;
                if (obj == null) {
                    Boolean boolValueOf7 = Boolean.valueOf(AbstractC50863Ofy.A13(QYE.A0z, this).contains(1));
                    this.A03 = boolValueOf7;
                    return boolValueOf7;
                }
                return obj;
            case 21:
                obj = this.A0U;
                if (obj == null) {
                    Boolean boolValueOf8 = Boolean.valueOf(AbstractC50864Ofz.A09(QYE.A0n, this) > 0);
                    this.A0U = boolValueOf8;
                    return boolValueOf8;
                }
                return obj;
            case 22:
                obj = this.A0T;
                if (obj == null) {
                    Boolean boolValueOf9 = Boolean.valueOf(AbstractC50864Ofz.A09(QYE.A0m, this) > 0);
                    this.A0T = boolValueOf9;
                    return boolValueOf9;
                }
                return obj;
            case 23:
                obj = this.A0D;
                if (obj == null) {
                    Boolean boolA002 = A00(CameraCharacteristics.CONTROL_AVAILABLE_SCENE_MODES, this.A1U, 18);
                    this.A0D = boolA002;
                    return boolA002;
                }
                return obj;
            case 24:
                obj = this.A0B;
                if (obj == null) {
                    Boolean boolA003 = A00(CameraCharacteristics.STATISTICS_INFO_AVAILABLE_FACE_DETECT_MODES, this.A1U, 1);
                    this.A0B = boolA003;
                    return boolA003;
                }
                return obj;
            case 25:
                obj = this.A09;
                if (obj == null) {
                    Boolean boolValueOf10 = Boolean.valueOf(AbstractC50864Ofz.A09(QYE.A0l, this) - AbstractC50864Ofz.A09(QYE.A0p, this) > 0);
                    this.A09 = boolValueOf10;
                    return boolValueOf10;
                }
                return obj;
            case 26:
                obj = this.A0M;
                if (obj == null) {
                    Boolean boolValueOf11 = Boolean.valueOf(AbstractC54091QoY.A0E(this.A1U, 0));
                    this.A0M = boolValueOf11;
                    return boolValueOf11;
                }
                return obj;
            case 27:
                obj = this.A04;
                if (obj == null) {
                    Boolean boolA004 = A00(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES, this.A1U, 8);
                    this.A04 = boolA004;
                    return boolA004;
                }
                return obj;
            case 28:
                obj = this.A0C;
                if (obj == null) {
                    Boolean boolValueOf12 = Boolean.valueOf(AbstractC54091QoY.A0E(this.A1U, 0));
                    this.A0C = boolValueOf12;
                    return boolValueOf12;
                }
                return obj;
            case 29:
            case 30:
            case 62:
            case 67:
            case 77:
            case 84:
            default:
                return Boolean.TRUE;
            case 31:
                obj = this.A0S;
                if (obj == null) {
                    Boolean boolValueOf13 = Boolean.valueOf(AbstractC54091QoY.A01(CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE, this.A1U) == 1);
                    this.A0S = boolValueOf13;
                    return boolValueOf13;
                }
                return obj;
            case 32:
                obj = this.A0N;
                if (obj == null) {
                    Boolean boolA005 = A00(CameraCharacteristics.NOISE_REDUCTION_AVAILABLE_NOISE_REDUCTION_MODES, this.A1U, 1);
                    this.A0N = boolA005;
                    return boolA005;
                }
                return obj;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj = this.A0O;
                if (obj == null) {
                    Boolean boolA006 = A00(CameraCharacteristics.NOISE_REDUCTION_AVAILABLE_NOISE_REDUCTION_MODES, this.A1U, 2);
                    this.A0O = boolA006;
                    return boolA006;
                }
                return obj;
            case 34:
                obj = this.A0c;
                if (obj == null) {
                    CameraCharacteristics cameraCharacteristics4 = this.A1U;
                    boolean z6 = AbstractC54091QoY.A02;
                    Range[] rangeArr = (Range[]) cameraCharacteristics4.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                    boolean z7 = false;
                    if (rangeArr != null && rangeArr.length != 0) {
                        Range range3 = rangeArr[0];
                        if (AnonymousClass001.A01(range3.getLower()) < 1000 && AbstractC50864Ofz.A08(range3) < 1000) {
                            z7 = true;
                        }
                    }
                    Boolean boolValueOf14 = Boolean.valueOf(z7);
                    this.A0c = boolValueOf14;
                    return boolValueOf14;
                }
                return obj;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj = this.A1G;
                if (obj == null) {
                    CameraCharacteristics cameraCharacteristics5 = this.A1U;
                    boolean zA1a = AbstractC50864Ofz.A1a(QYE.A0r, this);
                    boolean z8 = AbstractC54091QoY.A02;
                    Range[] rangeArr2 = (Range[]) cameraCharacteristics5.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                    if (rangeArr2 == null || (length = rangeArr2.length) == 0) {
                        listEmptyList = Collections.emptyList();
                    } else {
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        while (i < length) {
                            Range range4 = rangeArr2[i];
                            if (range4.getLower() == range4.getUpper()) {
                                Number numberValueOf = (Number) range4.getUpper();
                                if (zA1a) {
                                    numberValueOf = Integer.valueOf(numberValueOf.intValue() * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                                }
                                arrayListA0t2.add(numberValueOf);
                            }
                            i++;
                        }
                        listEmptyList = Collections.unmodifiableList(arrayListA0t2);
                    }
                    this.A1G = listEmptyList;
                    return listEmptyList;
                }
                return obj;
            case 36:
                obj = this.A1Q;
                if (obj == null) {
                    List listA07 = AbstractC50864Ofz.A1a(QYE.A0k, this) ? AbstractC54091QoY.A07(this.A1U) : Collections.emptyList();
                    this.A1Q = listA07;
                    return listA07;
                }
                return obj;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj = this.A1P;
                if (obj == null) {
                    if (AbstractC50864Ofz.A1a(QYE.A0k, this)) {
                        float fA00 = C18N.A00(AbstractC54091QoY.A02(this.A1U).getLower());
                        Float fValueOf2 = Float.valueOf(100.0f);
                        if (fA00 <= 0.0f || fA00 >= 100.0f || (arrayListA03 = AbstractC54091QoY.A03(100.0f / fA00)) == null || arrayListA03.isEmpty()) {
                            SingletonList = Collections.singletonList(fValueOf2);
                        } else {
                            SingletonList = AnonymousClass001.A0t();
                            Iterator it = arrayListA03.iterator();
                            float f3 = -1.0f;
                            while (it.hasNext()) {
                                float fA002 = (100.0f / C18N.A00(it.next())) * 100.0f;
                                if (fA002 != f3) {
                                    AbstractC50863Ofy.A1S(SingletonList, fA002);
                                    f3 = fA002;
                                }
                            }
                        }
                        listA1G = SingletonList != 0 ? AbstractC50864Ofz.A1G(SingletonList) : Collections.emptyList();
                    }
                    this.A1P = listA1G;
                    return listA1G;
                }
                return obj;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj = this.A16;
                if (obj == null) {
                    CameraCharacteristics cameraCharacteristics6 = this.A1U;
                    boolean z9 = AbstractC54091QoY.A02;
                    int[] iArrA1b = AbstractC50864Ofz.A1b(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES, cameraCharacteristics6);
                    int length3 = iArrA1b.length;
                    if (length3 > 0) {
                        arrayListA0t = AnonymousClass001.A0t();
                        while (i < length3) {
                            int i7 = iArrA1b[i];
                            if (i7 != 0) {
                                int i8 = 1;
                                if (i7 != 1) {
                                    i8 = 2;
                                    if (i7 != 2) {
                                        i8 = 3;
                                        if (i7 != 3) {
                                            i8 = 4;
                                            if (i7 != 4) {
                                                i8 = 5;
                                                i = i7 != 5 ? i + 1 : 0;
                                            }
                                        }
                                    }
                                }
                                iValueOf = Integer.valueOf(i8);
                            } else {
                                iValueOf = 0;
                            }
                            arrayListA0t.add(iValueOf);
                        }
                    } else {
                        arrayListA0t = null;
                    }
                    List listEmptyList4 = arrayListA0t == null ? Collections.emptyList() : AbstractC50864Ofz.A1G(arrayListA0t);
                    this.A16 = listEmptyList4;
                    return listEmptyList4;
                }
                return obj;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj = this.A0u;
                if (obj == null) {
                    CameraCharacteristics cameraCharacteristics7 = this.A1U;
                    boolean z10 = AbstractC54091QoY.A02;
                    int[] iArrA1b2 = AbstractC50864Ofz.A1b(CameraCharacteristics.CONTROL_AE_AVAILABLE_ANTIBANDING_MODES, cameraCharacteristics7);
                    int length4 = iArrA1b2.length;
                    if (length4 == 0) {
                        listA1G2 = Collections.emptyList();
                    } else {
                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                        while (i2 < length4) {
                            int i9 = iArrA1b2[i2];
                            if (i9 != 0) {
                                int i10 = 1;
                                if (i9 != 1) {
                                    i10 = 2;
                                    if (i9 != 2) {
                                        i10 = 3;
                                        i2 = i9 != 3 ? i2 + 1 : 0;
                                    }
                                }
                                iValueOf2 = Integer.valueOf(i10);
                            } else {
                                iValueOf2 = 0;
                            }
                            arrayListA0t3.add(iValueOf2);
                        }
                        listA1G2 = AbstractC50864Ofz.A1G(arrayListA0t3);
                    }
                    this.A0u = listA1G2;
                    return listA1G2;
                }
                return obj;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj = this.A0y;
                if (obj == null) {
                    CameraCharacteristics cameraCharacteristics8 = this.A1U;
                    boolean z11 = AbstractC54091QoY.A02;
                    int[] iArrA1b3 = AbstractC50864Ofz.A1b(CameraCharacteristics.CONTROL_AVAILABLE_EFFECTS, cameraCharacteristics8);
                    if (iArrA1b3.length == 0) {
                        listA1G3 = Collections.emptyList();
                    } else {
                        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                        for (int i11 : iArrA1b3) {
                            switch (i11) {
                                case 0:
                                    i3 = 0;
                                    AnonymousClass001.A1J(arrayListA0t4, i3);
                                    break;
                                case 1:
                                    i3 = 1;
                                    AnonymousClass001.A1J(arrayListA0t4, i3);
                                    break;
                                case 2:
                                    i3 = 2;
                                    AnonymousClass001.A1J(arrayListA0t4, i3);
                                    break;
                                case 3:
                                    i3 = 3;
                                    AnonymousClass001.A1J(arrayListA0t4, i3);
                                    break;
                                case 4:
                                    i3 = 4;
                                    AnonymousClass001.A1J(arrayListA0t4, i3);
                                    break;
                                case 5:
                                    i3 = 5;
                                    AnonymousClass001.A1J(arrayListA0t4, i3);
                                    break;
                                case 6:
                                    i3 = 6;
                                    AnonymousClass001.A1J(arrayListA0t4, i3);
                                    break;
                                case 7:
                                    i3 = 7;
                                    AnonymousClass001.A1J(arrayListA0t4, i3);
                                    break;
                                case 8:
                                    i3 = 8;
                                    AnonymousClass001.A1J(arrayListA0t4, i3);
                                    break;
                            }
                        }
                        listA1G3 = AbstractC50864Ofz.A1G(arrayListA0t4);
                    }
                    this.A0y = listA1G3;
                    return listA1G3;
                }
                return obj;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj = this.A15;
                if (obj == null) {
                    CameraCharacteristics cameraCharacteristics9 = this.A1U;
                    boolean z12 = AbstractC54091QoY.A02;
                    ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                    AnonymousClass001.A1J(arrayListA0t5, 0);
                    Boolean bool = (Boolean) cameraCharacteristics9.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
                    if (bool != null && bool.booleanValue()) {
                        AnonymousClass001.A1J(arrayListA0t5, 3);
                        for (int i12 : AbstractC50864Ofz.A1b(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES, cameraCharacteristics9)) {
                            int i13 = 2;
                            if (i12 == 2) {
                                AnonymousClass001.A1J(arrayListA0t5, i13);
                            } else if (i12 == 3) {
                                i13 = 1;
                                AnonymousClass001.A1J(arrayListA0t5, i13);
                            }
                        }
                    }
                    List listA1G9 = AbstractC50864Ofz.A1G(arrayListA0t5);
                    this.A15 = listA1G9;
                    return listA1G9;
                }
                return obj;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                obj = this.A1C;
                if (obj == null) {
                    StreamConfigurationMap streamConfigurationMap = this.A1W;
                    boolean z13 = AbstractC54091QoY.A02;
                    ArrayList arrayListA0t6 = AnonymousClass001.A0t();
                    if (streamConfigurationMap == null) {
                        listUnmodifiableList = Collections.emptyList();
                    } else {
                        int[] outputFormats = streamConfigurationMap.getOutputFormats();
                        for (int i14 : outputFormats) {
                            AnonymousClass001.A1J(arrayListA0t6, i14);
                        }
                        listUnmodifiableList = Collections.unmodifiableList(arrayListA0t6);
                    }
                    this.A1C = listUnmodifiableList;
                    return listUnmodifiableList;
                }
                return obj;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj = this.A1K;
                if (obj == null) {
                    CameraCharacteristics cameraCharacteristics10 = this.A1U;
                    boolean z14 = AbstractC54091QoY.A02;
                    int[] iArrA1b4 = AbstractC50864Ofz.A1b(CameraCharacteristics.CONTROL_AVAILABLE_SCENE_MODES, cameraCharacteristics10);
                    if (iArrA1b4.length == 0) {
                        listA1G4 = Collections.emptyList();
                    } else {
                        ArrayList arrayListA0t7 = AnonymousClass001.A0t();
                        for (int i15 : iArrA1b4) {
                            int iA00 = AbstractC54091QoY.A00(i15);
                            if (iA00 != -1) {
                                AnonymousClass001.A1J(arrayListA0t7, iA00);
                            }
                        }
                        listA1G4 = AbstractC50864Ofz.A1G(arrayListA0t7);
                    }
                    this.A1K = listA1G4;
                    return listA1G4;
                }
                return obj;
            case 44:
                obj = this.A1E;
                if (obj == null) {
                    StreamConfigurationMap streamConfigurationMap2 = this.A1W;
                    boolean z15 = AbstractC54091QoY.A02;
                    if (streamConfigurationMap2 == null) {
                        listUnmodifiableList2 = Collections.emptyList();
                    } else {
                        ArrayList arrayListA0t8 = AnonymousClass001.A0t();
                        int[] outputFormats2 = streamConfigurationMap2.getOutputFormats();
                        if (outputFormats2 != null) {
                            for (int i16 : outputFormats2) {
                                if (i16 == 35) {
                                    AnonymousClass001.A1J(arrayListA0t8, i16);
                                }
                            }
                        }
                        listUnmodifiableList2 = Collections.unmodifiableList(arrayListA0t8);
                    }
                    this.A1E = listUnmodifiableList2;
                    return listUnmodifiableList2;
                }
                return obj;
            case 45:
                obj = this.A1O;
                if (obj == null) {
                    CameraCharacteristics cameraCharacteristics11 = this.A1U;
                    boolean z16 = AbstractC54091QoY.A02;
                    int[] iArrA1b5 = AbstractC50864Ofz.A1b(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES, cameraCharacteristics11);
                    if (iArrA1b5.length == 0) {
                        listA1G5 = Collections.emptyList();
                    } else {
                        ArrayList arrayListA0t9 = AnonymousClass001.A0t();
                        for (int i17 : iArrA1b5) {
                            switch (i17) {
                                case 0:
                                    i4 = 0;
                                    AnonymousClass001.A1J(arrayListA0t9, i4);
                                    break;
                                case 1:
                                    i4 = 1;
                                    AnonymousClass001.A1J(arrayListA0t9, i4);
                                    break;
                                case 2:
                                    i4 = 2;
                                    AnonymousClass001.A1J(arrayListA0t9, i4);
                                    break;
                                case 3:
                                    i4 = 3;
                                    AnonymousClass001.A1J(arrayListA0t9, i4);
                                    break;
                                case 4:
                                    i4 = 4;
                                    AnonymousClass001.A1J(arrayListA0t9, i4);
                                    break;
                                case 5:
                                    i4 = 5;
                                    AnonymousClass001.A1J(arrayListA0t9, i4);
                                    break;
                                case 6:
                                    i4 = 6;
                                    AnonymousClass001.A1J(arrayListA0t9, i4);
                                    break;
                                case 7:
                                    i4 = 7;
                                    AnonymousClass001.A1J(arrayListA0t9, i4);
                                    break;
                                case 8:
                                    i4 = 8;
                                    AnonymousClass001.A1J(arrayListA0t9, i4);
                                    break;
                            }
                        }
                        listA1G5 = AbstractC50864Ofz.A1G(arrayListA0t9);
                    }
                    this.A1O = listA1G5;
                    return listA1G5;
                }
                return obj;
            case 46:
                obj = this.A18;
                if (obj == null) {
                    CameraCharacteristics cameraCharacteristics12 = this.A1U;
                    boolean z17 = AbstractC54091QoY.A02;
                    Range range5 = (Range) cameraCharacteristics12.get(CameraCharacteristics.SENSOR_INFO_SENSITIVITY_RANGE);
                    if (range5 == null) {
                        listA1G6 = Collections.emptyList();
                    } else {
                        ArrayList arrayListA0t10 = AnonymousClass001.A0t();
                        arrayListA0t10.add(range5.getLower());
                        arrayListA0t10.add(range5.getUpper());
                        listA1G6 = AbstractC50864Ofz.A1G(arrayListA0t10);
                    }
                    this.A18 = listA1G6;
                    return listA1G6;
                }
                return obj;
            case 47:
                obj = this.A0s;
                if (obj == null) {
                    float[] fArr = (float[]) this.A1U.get(CameraCharacteristics.LENS_INTRINSIC_CALIBRATION);
                    if (fArr != null) {
                        ArrayList arrayListA0u = AnonymousClass001.A0u(5);
                        while (i < fArr.length) {
                            AbstractC50863Ofy.A1S(arrayListA0u, fArr[i]);
                            i++;
                        }
                        boolean z18 = AbstractC54091QoY.A02;
                        listEmptyList2 = AbstractC50864Ofz.A1G(arrayListA0u);
                    } else {
                        listEmptyList2 = Collections.emptyList();
                    }
                    this.A0s = listEmptyList2;
                    return listEmptyList2;
                }
                return obj;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj = this.A1A;
                if (obj == null) {
                    CameraCharacteristics cameraCharacteristics13 = this.A1U;
                    boolean z19 = AbstractC54091QoY.A02;
                    List listA01 = AbstractC53831Qgw.A01((Size[]) cameraCharacteristics13.get(CameraCharacteristics.JPEG_AVAILABLE_THUMBNAIL_SIZES));
                    this.A1A = listA01;
                    return listA01;
                }
                return obj;
            case 49:
                obj = this.A1D;
                if (obj == null) {
                    List listA09 = AbstractC54091QoY.A09(this.A1W, 256);
                    this.A1D = listA09;
                    return listA09;
                }
                return obj;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                obj = this.A1H;
                if (obj == null) {
                    StreamConfigurationMap streamConfigurationMap3 = this.A1W;
                    boolean z20 = AbstractC54091QoY.A02;
                    List listA012 = AbstractC53831Qgw.A01(streamConfigurationMap3 != null ? streamConfigurationMap3.getOutputSizes(SurfaceTexture.class) : null);
                    this.A1H = listA012;
                    return listA012;
                }
                return obj;
            case 51:
                obj = this.A1N;
                if (obj == null) {
                    StreamConfigurationMap streamConfigurationMap4 = this.A1W;
                    boolean z21 = AbstractC54091QoY.A02;
                    List listA013 = AbstractC53831Qgw.A01(streamConfigurationMap4 != null ? streamConfigurationMap4.getOutputSizes(MediaRecorder.class) : null);
                    this.A1N = listA013;
                    return listA013;
                }
                return obj;
            case 52:
                obj = this.A0z;
                if (obj == null) {
                    List listA092 = AbstractC54091QoY.A09(this.A1W, 35);
                    this.A0z = listA092;
                    return listA092;
                }
                return obj;
            case 53:
                obj = this.A1F;
                if (obj == null) {
                    CameraCharacteristics cameraCharacteristics14 = this.A1U;
                    boolean zA1a2 = AbstractC50864Ofz.A1a(QYE.A0r, this);
                    boolean z22 = AbstractC54091QoY.A02;
                    Range[] rangeArr3 = (Range[]) cameraCharacteristics14.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                    if (rangeArr3 == null || (length2 = rangeArr3.length) == 0) {
                        listEmptyList3 = Collections.emptyList();
                    } else {
                        ArrayList arrayListA0u2 = AnonymousClass001.A0u(length2);
                        for (Range range6 : rangeArr3) {
                            int[] iArr = new int[2];
                            int iA01 = AnonymousClass001.A01(range6.getLower());
                            if (zA1a2) {
                                iArr[0] = iA01 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                iA08 = AbstractC50864Ofz.A08(range6) * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                            } else {
                                iArr[0] = iA01;
                                iA08 = AbstractC50864Ofz.A08(range6);
                            }
                            iArr[1] = iA08;
                            arrayListA0u2.add(iArr);
                        }
                        listEmptyList3 = AbstractC50864Ofz.A1G(arrayListA0u2);
                    }
                    this.A1F = listEmptyList3;
                    return listEmptyList3;
                }
                return obj;
            case 54:
                return "ISO_UNSUPPORTED";
            case 55:
                obj = this.A13;
                if (obj == null) {
                    CameraCharacteristics cameraCharacteristics15 = this.A1U;
                    boolean z23 = AbstractC54091QoY.A02;
                    Range range7 = (Range) cameraCharacteristics15.get(CameraCharacteristics.SENSOR_INFO_EXPOSURE_TIME_RANGE);
                    if (range7 == null) {
                        listA1G7 = Collections.emptyList();
                    } else {
                        ArrayList arrayListA0t11 = AnonymousClass001.A0t();
                        arrayListA0t11.add(range7.getLower());
                        arrayListA0t11.add(range7.getUpper());
                        listA1G7 = AbstractC50864Ofz.A1G(arrayListA0t11);
                    }
                    this.A13 = listA1G7;
                    return listA1G7;
                }
                return obj;
            case 57:
                obj = this.A0A;
                if (obj == null) {
                    Boolean boolValueOf15 = Boolean.valueOf(AbstractC165607oQ.A1b(AbstractC50863Ofy.A13(QYE.A0x, this)));
                    this.A0A = boolValueOf15;
                    return boolValueOf15;
                }
                return obj;
            case 58:
                obj = this.A0v;
                if (obj == null) {
                    CameraCharacteristics cameraCharacteristics16 = this.A1U;
                    boolean z24 = AbstractC54091QoY.A02;
                    float[] fArr2 = (float[]) cameraCharacteristics16.get(CameraCharacteristics.LENS_INFO_AVAILABLE_APERTURES);
                    if (fArr2 == null) {
                        listA1G8 = Collections.emptyList();
                    } else {
                        ArrayList arrayListA0t12 = AnonymousClass001.A0t();
                        for (float f4 : fArr2) {
                            AbstractC50863Ofy.A1S(arrayListA0t12, f4);
                        }
                        listA1G8 = AbstractC50864Ofz.A1G(arrayListA0t12);
                    }
                    this.A0v = listA1G8;
                    return listA1G8;
                }
                return obj;
            case 59:
                obj = this.A02;
                if (obj == null) {
                    Boolean boolValueOf16 = Boolean.valueOf(AbstractC50863Ofy.A13(QYE.A0t, this).size() > 1);
                    this.A02 = boolValueOf16;
                    return boolValueOf16;
                }
                return obj;
            case 60:
            case 70:
                obj = this.A0G;
                if (obj == null) {
                    Boolean boolValueOf17 = Boolean.valueOf(AbstractC54091QoY.A0E(this.A1U, 1));
                    this.A0G = boolValueOf17;
                    return boolValueOf17;
                }
                return obj;
            case 61:
                obj = this.A0H;
                if (obj == null) {
                    List listA13 = AbstractC50863Ofy.A13(QYE.A10, this);
                    Boolean boolValueOf18 = Boolean.valueOf(listA13 != null && listA13.size() == 2);
                    this.A0H = boolValueOf18;
                    return boolValueOf18;
                }
                return obj;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                obj = this.A1J;
                if (obj == null) {
                    List listA093 = AbstractC54091QoY.A09(this.A1W, 32);
                    this.A1J = listA093;
                    return listA093;
                }
                return obj;
            case 64:
                obj = this.A1I;
                if (obj == null) {
                    List listA094 = AbstractC54091QoY.A09(this.A1W, 37);
                    this.A1I = listA094;
                    return listA094;
                }
                return obj;
            case 65:
                obj = this.A0V;
                if (obj == null) {
                    Boolean boolA007 = A00(CameraCharacteristics.TONEMAP_AVAILABLE_TONE_MAP_MODES, this.A1U, 2);
                    this.A0V = boolA007;
                    return boolA007;
                }
                return obj;
            case 66:
                obj = this.A0K;
                if (obj == null) {
                    Boolean boolValueOf19 = Boolean.valueOf(AbstractC54091QoY.A0C(this.A1U));
                    this.A0K = boolValueOf19;
                    return boolValueOf19;
                }
                return obj;
            case 68:
                break;
            case 69:
                obj = this.A01;
                if (obj == null) {
                    Boolean boolA008 = A00(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES, this.A1U, 0);
                    this.A01 = boolA008;
                    return boolA008;
                }
                return obj;
            case 71:
                obj = this.A0a;
                if (obj == null) {
                    if (!AbstractC58553TNs.A02(AbstractC58512TKh.A08) && AbstractC50864Ofz.A1Y(35, AbstractC50863Ofy.A13(QYE.A11, this)) && AbstractC54091QoY.A0E(this.A1U, 1)) {
                        zValueOf = Boolean.valueOf((AbstractC50863Ofy.A13(QYE.A12, this).isEmpty() || AbstractC50863Ofy.A13(QYE.A0v, this).isEmpty()) ? false : true);
                    }
                    this.A0a = zValueOf;
                    return zValueOf;
                }
                return obj;
            case 72:
                obj = this.A0E;
                if (obj == null) {
                    Boolean boolValueOf20 = Boolean.valueOf(AbstractC50864Ofz.A1a(QYE.A0i, this) && AbstractC50864Ofz.A1a(QYE.A0L, this));
                    this.A0E = boolValueOf20;
                    return boolValueOf20;
                }
                return obj;
            case 73:
            case 86:
                throw AbstractC50864Ofz.A11("Invalid capability key: ", i6);
            case 74:
                obj = this.A0t;
                if (obj == null) {
                    SizeF sizeF = (SizeF) this.A1U.get(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE);
                    List listAsList = sizeF != null ? Arrays.asList(Float.valueOf(sizeF.getWidth()), Float.valueOf(sizeF.getHeight())) : Collections.emptyList();
                    this.A0t = listAsList;
                    return listAsList;
                }
                return obj;
            case 75:
                obj = this.A00;
                if (obj == null) {
                    Size size = (Size) this.A1U.get(CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE);
                    C53992Qki c53992Qki = size != null ? new C53992Qki(size.getWidth(), size.getHeight()) : new C53992Qki(0, 0);
                    this.A00 = c53992Qki;
                    return c53992Qki;
                }
                return obj;
            case 76:
                obj = this.A0r;
                if (obj == null) {
                    Integer num = (Integer) this.A1U.get(CameraCharacteristics.SENSOR_INFO_WHITE_LEVEL);
                    if (num == null) {
                        num = QYE.A1G;
                    }
                    this.A0r = num;
                    return num;
                }
                return obj;
            case 78:
                obj = this.A0R;
                if (obj == null) {
                    Context context = this.A1T;
                    int i18 = this.A1R;
                    boolean z25 = AbstractC54091QoY.A02;
                    PackageManager packageManager = context.getPackageManager();
                    if (packageManager == null || AbstractC58553TNs.A02(AbstractC58512TKh.A05)) {
                        z2 = false;
                    } else {
                        z2 = true;
                        if (!packageManager.hasSystemFeature(i18 == 1 ? "vendor.android.hardware.camera.preview-dis.front" : "vendor.android.hardware.camera.preview-dis.back")) {
                        }
                    }
                    Boolean boolValueOf21 = Boolean.valueOf(z2);
                    this.A0R = boolValueOf21;
                    return boolValueOf21;
                }
                return obj;
            case 79:
                obj = this.A05;
                if (obj == null) {
                    Boolean boolA009 = A00(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES, this.A1U, 1);
                    this.A05 = boolA009;
                    return boolA009;
                }
                return obj;
            case 80:
                obj = this.A06;
                if (obj == null) {
                    Boolean boolA0010 = A00(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES, this.A1U, 4);
                    this.A06 = boolA0010;
                    return boolA0010;
                }
                return obj;
            case 81:
                obj = this.A07;
                if (obj == null) {
                    Boolean boolA0011 = A00(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES, this.A1U, 3);
                    this.A07 = boolA0011;
                    return boolA0011;
                }
                return obj;
            case 82:
                obj = this.A08;
                if (obj == null) {
                    Boolean boolA0012 = A00(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES, this.A1U, 1);
                    this.A08 = boolA0012;
                    return boolA0012;
                }
                return obj;
            case 83:
                listA08 = this.A14;
                if (listA08 == null) {
                    listA08 = AbstractC54091QoY.A08(this.A1V);
                    this.A14 = listA08;
                }
                i5 = 0;
                zContains = listA08.contains(i5);
                return Boolean.valueOf(zContains);
            case 85:
                listA08 = this.A14;
                if (listA08 == null) {
                    listA08 = AbstractC54091QoY.A08(this.A1V);
                    this.A14 = listA08;
                }
                i5 = 4;
                zContains = listA08.contains(i5);
                return Boolean.valueOf(zContains);
            case 87:
                obj = this.A1M;
                if (obj == null) {
                    List listA06 = AbstractC54091QoY.A06(this.A1U);
                    this.A1M = listA06;
                    return listA06;
                }
                return obj;
            case 88:
                return EnumC52151Pdb.CAMERA2;
            case 89:
                obj = this.A0F;
                if (obj == null) {
                    Boolean boolValueOf22 = Boolean.valueOf(AbstractC54091QoY.A0B(this.A1U));
                    this.A0F = boolValueOf22;
                    return boolValueOf22;
                }
                return obj;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                obj = this.A0k;
                if (obj == null) {
                    Integer num2 = (Integer) this.A1U.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
                    this.A0k = num2;
                    return num2;
                }
                return obj;
            case 91:
                obj = this.A0Q;
                if (obj == null) {
                    Boolean boolValueOf23 = Boolean.valueOf(AbstractC54091QoY.A0D(this.A1U));
                    this.A0Q = boolValueOf23;
                    return boolValueOf23;
                }
                return obj;
            case 92:
                obj = this.A0X;
                if (obj == null) {
                    List listUnmodifiableList3 = this.A1C;
                    if (listUnmodifiableList3 == null) {
                        StreamConfigurationMap streamConfigurationMap5 = this.A1W;
                        boolean z26 = AbstractC54091QoY.A02;
                        ArrayList arrayListA0t13 = AnonymousClass001.A0t();
                        if (streamConfigurationMap5 == null) {
                            listUnmodifiableList3 = Collections.emptyList();
                        } else {
                            int[] outputFormats3 = streamConfigurationMap5.getOutputFormats();
                            for (int i19 : outputFormats3) {
                                AnonymousClass001.A1J(arrayListA0t13, i19);
                            }
                            listUnmodifiableList3 = Collections.unmodifiableList(arrayListA0t13);
                        }
                        this.A1C = listUnmodifiableList3;
                    }
                    Boolean boolValueOf24 = Boolean.valueOf(AbstractC54091QoY.A0F(listUnmodifiableList3));
                    this.A0X = boolValueOf24;
                    return boolValueOf24;
                }
                return obj;
            case 93:
                obj = this.A19;
                if (obj == null) {
                    List listA095 = AbstractC54091QoY.A09(this.A1W, 4101);
                    this.A19 = listA095;
                    return listA095;
                }
                return obj;
            case 94:
                obj = this.A0x;
                if (obj == null) {
                    ArrayList arrayListA04 = AbstractC54091QoY.A04(CameraCharacteristics.COLOR_CORRECTION_AVAILABLE_ABERRATION_MODES, this.A1U);
                    this.A0x = arrayListA04;
                    return arrayListA04;
                }
                return obj;
            case 95:
                obj = this.A10;
                if (obj == null) {
                    ArrayList arrayListA042 = AbstractC54091QoY.A04(CameraCharacteristics.DISTORTION_CORRECTION_AVAILABLE_MODES, this.A1U);
                    this.A10 = arrayListA042;
                    return arrayListA042;
                }
                return obj;
            case 96:
                obj = this.A12;
                if (obj == null) {
                    ArrayList arrayListA043 = AbstractC54091QoY.A04(CameraCharacteristics.EDGE_AVAILABLE_EDGE_MODES, this.A1U);
                    this.A12 = arrayListA043;
                    return arrayListA043;
                }
                return obj;
            case 97:
                obj = this.A17;
                if (obj == null) {
                    ArrayList arrayListA044 = AbstractC54091QoY.A04(CameraCharacteristics.HOT_PIXEL_AVAILABLE_HOT_PIXEL_MODES, this.A1U);
                    this.A17 = arrayListA044;
                    return arrayListA044;
                }
                return obj;
            case 98:
                obj = this.A1B;
                if (obj == null) {
                    ArrayList arrayListA045 = AbstractC54091QoY.A04(CameraCharacteristics.NOISE_REDUCTION_AVAILABLE_NOISE_REDUCTION_MODES, this.A1U);
                    this.A1B = arrayListA045;
                    return arrayListA045;
                }
                return obj;
            case 99:
                obj = this.A1L;
                if (obj == null) {
                    ArrayList arrayListA046 = AbstractC54091QoY.A04(CameraCharacteristics.SHADING_AVAILABLE_MODES, this.A1U);
                    this.A1L = arrayListA046;
                    return arrayListA046;
                }
                return obj;
            case 100:
                listA08 = this.A14;
                if (listA08 == null) {
                    listA08 = AbstractC54091QoY.A08(this.A1V);
                    this.A14 = listA08;
                }
                i5 = 2;
                zContains = listA08.contains(i5);
                return Boolean.valueOf(zContains);
            case 101:
                obj = this.A0L;
                if (obj == null) {
                    if (Build.VERSION.SDK_INT >= 35) {
                        Boolean boolA0013 = A00(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES, this.A1U, 6);
                        this.A0L = boolA0013;
                        return boolA0013;
                    }
                    return Boolean.FALSE;
                }
                return obj;
            case 102:
                obj = this.A0g;
                if (obj == null) {
                    Integer numValueOf7 = Integer.valueOf(Build.VERSION.SDK_INT >= 35 ? AbstractC54091QoY.A01(new CameraCharacteristics.Key("android.flash.singleStrengthDefaultLevel", Integer.TYPE), this.A1U) : 0);
                    this.A0g = numValueOf7;
                    return numValueOf7;
                }
                return obj;
            case 103:
                obj = this.A0h;
                if (obj == null) {
                    Integer numValueOf8 = Integer.valueOf(Build.VERSION.SDK_INT >= 35 ? AbstractC54091QoY.A01(new CameraCharacteristics.Key("android.flash.singleStrengthMaxLevel", Integer.TYPE), this.A1U) : 0);
                    this.A0h = numValueOf8;
                    return numValueOf8;
                }
                return obj;
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                obj = this.A0i;
                if (obj == null) {
                    Integer numValueOf9 = Integer.valueOf(Build.VERSION.SDK_INT >= 35 ? AbstractC54091QoY.A01(new CameraCharacteristics.Key("android.flash.torchStrengthDefaultLevel", Integer.TYPE), this.A1U) : 0);
                    this.A0i = numValueOf9;
                    return numValueOf9;
                }
                return obj;
            case 105:
                obj = this.A0j;
                if (obj == null) {
                    Integer numValueOf10 = Integer.valueOf(Build.VERSION.SDK_INT >= 35 ? AbstractC54091QoY.A01(new CameraCharacteristics.Key("android.flash.torchStrengthMaxLevel", Integer.TYPE), this.A1U) : 0);
                    this.A0j = numValueOf10;
                    return numValueOf10;
                }
                return obj;
            case 106:
                List listA082 = this.A14;
                if (listA082 == null) {
                    listA082 = AbstractC54091QoY.A08(this.A1V);
                    this.A14 = listA082;
                }
                zContains = listA082.contains(1);
                return Boolean.valueOf(zContains);
            case 107:
                obj = this.A0w;
                if (obj == null) {
                    List listA00 = Q6L.A00(this.A1S);
                    this.A0w = listA00;
                    return listA00;
                }
                return obj;
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                obj = this.A11;
                if (obj == null) {
                    ArrayList arrayListA05 = AbstractC54091QoY.A05(this.A1U);
                    this.A11 = arrayListA05;
                    return arrayListA05;
                }
                return obj;
        }
    }
}
