package p000X;

import android.opengl.Matrix;
import android.util.SparseArray;
import com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.basic.FilterChain;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.transformmatrix.model.TransformMatrixParams;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.HashMap;

/* renamed from: X.Qam */
/* loaded from: classes10.dex */
public final class C53773Qam {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public boolean A04;
    public final ValueMapFilterModel A05;
    public final ValueMapFilterModel A06;
    public final ValueMapFilterModel A07;
    public final ValueMapFilterModel A08;
    public final ValueMapFilterModel A09;
    public final FilterChain A0A;
    public final HashMap A0B = AnonymousClass001.A0w();
    public final boolean A0C;
    public final boolean A0D;
    public final float[] A0E;
    public final float[] A0F;
    public final ValueMapFilterModel A0G;

    public C53773Qam(boolean z, boolean z2) {
        this.A0D = z;
        this.A0C = z2;
        Integer num = C0RG.A0C;
        this.A0A = new FilterChain(AbstractC36435HSq.A0f(), AbstractC36435HSq.A0f(), new TransformMatrixParams(num, num, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, false, false, false, false, false, false), "filter_chain", QV6.A00(), QV6.A00(), true, true, true, false, false);
        this.A08 = AbstractC41810Jo3.A02(true);
        ValueMapFilterModel valueMapFilterModelA02 = AbstractC41810Jo3.A02(true);
        valueMapFilterModelA02.A03("clamp_to_border", true);
        this.A06 = valueMapFilterModelA02;
        Integer num2 = C0RG.A01;
        ValueMapFilterModel valueMapFilterModelA01 = QSg.A01(new TransformMatrixParams(num2, num2, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, false, false, false, false, false, false), "fast_super_resolution", null, null, 110, false);
        valueMapFilterModelA01.A03("is_linearspace", true);
        valueMapFilterModelA01.A03("is_blend_enabled", true);
        valueMapFilterModelA01.A03("clamp_to_border", true);
        this.A09 = valueMapFilterModelA01;
        this.A0G = AbstractC41810Jo3.A02(true);
        this.A05 = AbstractC41810Jo3.A02(true);
        ValueMapFilterModel valueMapFilterModelA022 = AbstractC41810Jo3.A02(true);
        AbstractC50863Ofy.A1L(valueMapFilterModelA022, "alpha_multiplier", 1.0f);
        valueMapFilterModelA022.setEnabled(z);
        valueMapFilterModelA022.getTransformMatrixParams().A0I = true;
        this.A07 = valueMapFilterModelA022;
        float[] fArr = new float[16];
        this.A0F = fArr;
        float[] fArr2 = new float[16];
        this.A0E = fArr2;
        Matrix.setIdentityM(fArr2, 0);
        Matrix.setIdentityM(fArr, 0);
        Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
    }

    private final FilterModel A00() {
        SparseArray sparseArray = this.A0A.A04;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            if (iKeyAt >= 1000 && iKeyAt <= 2997) {
                return (FilterModel) sparseArray.valueAt(i);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final FilterChain A01(ValueMapFilterModel valueMapFilterModel, QFQ qfq, QX4 qx4, float f, boolean z, boolean z2) {
        ValueMapFilterModel valueMapFilterModel2;
        String str;
        ValueMapFilterModel valueMapFilterModel3;
        boolean z3;
        C24750yX.A0G(qx4, 4);
        A02(qx4, f);
        FilterChain filterChain = this.A0A;
        if (z) {
            valueMapFilterModel2 = null;
            if (qfq != null && (str = qfq.A00) != null) {
                FilterModel filterModelA00 = A00();
                boolean z4 = filterModelA00 instanceof ValueMapFilterModel;
                String strA00 = AbstractC22351AkC.A00(766);
                if (z4) {
                    SparseArray sparseArray = filterChain.A04;
                    int size = sparseArray.size();
                    ValueMapFilterModel valueMapFilterModel4 = null;
                    int i = 0;
                    for (int i2 = 0; i2 < size; i2++) {
                        int iKeyAt = sparseArray.keyAt(i2);
                        if (iKeyAt >= 1000 && iKeyAt <= 2997) {
                            FilterModel filterModel = (FilterModel) sparseArray.valueAt(i2);
                            if (filterModel instanceof ValueMapFilterModel) {
                                valueMapFilterModel4 = (ValueMapFilterModel) filterModel;
                                valueMapFilterModel4.A06("default", null);
                                float[] fArr = this.A0F;
                                QSf.A01(valueMapFilterModel4, fArr);
                                QSf.A00(valueMapFilterModel4, fArr);
                                i++;
                            }
                        }
                    }
                    if (i == 1) {
                        if (valueMapFilterModel4 != null) {
                            QSf.A00(valueMapFilterModel4, this.A0E);
                            QSf.A01(valueMapFilterModel4, this.A0E);
                        }
                        ValueMapFilterModel valueMapFilterModel5 = (ValueMapFilterModel) filterModelA00;
                        C24750yX.A0G(valueMapFilterModel5, 0);
                        valueMapFilterModel5.A06("default", str);
                        valueMapFilterModel5.A05(strA00, AbstractC22354AkF.A0r());
                    } else {
                        if (valueMapFilterModel4 != null) {
                            QSf.A01(valueMapFilterModel4, this.A0E);
                        }
                        ValueMapFilterModel valueMapFilterModel52 = (ValueMapFilterModel) filterModelA00;
                        C24750yX.A0G(valueMapFilterModel52, 0);
                        valueMapFilterModel52.A06("default", str);
                        valueMapFilterModel52.A05(strA00, AbstractC22354AkF.A0r());
                    }
                } else {
                    valueMapFilterModel2 = this.A04 ? this.A09 : this.A06;
                    valueMapFilterModel2.A06("default", str);
                    valueMapFilterModel2.A05(strA00, AbstractC22354AkF.A0r());
                }
            }
        } else {
            valueMapFilterModel2 = this.A08;
        }
        filterChain.A00(valueMapFilterModel2, 999);
        if (A00() != null) {
            filterChain.A00(this.A0G, 2998);
        }
        filterChain.A00(null, 2999);
        if (this.A0C) {
            SparseArray sparseArray2 = filterChain.A04;
            int size2 = sparseArray2.size() - 1;
            while (true) {
                if (-1 >= size2) {
                    break;
                }
                int iKeyAt2 = sparseArray2.keyAt(size2);
                if (iKeyAt2 < 5002 || iKeyAt2 > 6998) {
                    size2--;
                } else {
                    for (int size3 = sparseArray2.size() - 1; -1 < size3; size3--) {
                        int iKeyAt3 = sparseArray2.keyAt(size3);
                        if (iKeyAt3 < 7000 || iKeyAt3 > 8997) {
                        }
                    }
                    valueMapFilterModel3 = this.A05;
                }
            }
            valueMapFilterModel3 = null;
        } else {
            valueMapFilterModel3 = null;
        }
        filterChain.A00(valueMapFilterModel3, 6999);
        filterChain.A00(null, 8998);
        filterChain.A00(valueMapFilterModel, 8999);
        ValueMapFilterModel valueMapFilterModel6 = this.A07;
        if (!valueMapFilterModel6.isEnabled()) {
            if (this.A0D) {
                SparseArray sparseArray3 = filterChain.A04;
                for (int size4 = sparseArray3.size() - 1; -1 < size4; size4--) {
                    int iKeyAt4 = sparseArray3.keyAt(size4);
                    if (iKeyAt4 >= 5002 && iKeyAt4 <= 6998) {
                        break;
                    }
                }
                valueMapFilterModel6 = null;
            } else {
                valueMapFilterModel6 = null;
            }
        }
        filterChain.A00(valueMapFilterModel6, 11000);
        if (qfq != null) {
            z3 = z ? false : true;
        }
        filterChain.A02 = z3;
        filterChain.A00 = z2;
        filterChain.A01 = z;
        TransformMatrixParams transformMatrixParams = filterChain.A06;
        Integer num = !z ? C0RG.A00 : C0RG.A0C;
        C24750yX.A0G(num, 0);
        transformMatrixParams.A0C = num;
        Integer num2 = !z ? C0RG.A00 : C0RG.A0C;
        C24750yX.A0G(num2, 0);
        transformMatrixParams.A0D = num2;
        return filterChain;
    }

    public final void A02(QX4 qx4, float f) {
        TransformMatrixParams transformMatrixParams = this.A0A.A06;
        QR3 qr3 = qx4.A05;
        transformMatrixParams.A07 = qr3.A03;
        transformMatrixParams.A06 = qr3.A02;
        transformMatrixParams.A08 = qr3.A00;
        transformMatrixParams.A09 = qr3.A01;
        transformMatrixParams.A0F = qr3.A04;
        transformMatrixParams.A0G = qr3.A05;
        transformMatrixParams.A00 = f;
        QQr qQr = qx4.A04;
        transformMatrixParams.A03 = qQr.A03;
        transformMatrixParams.A02 = qQr.A02;
        transformMatrixParams.A04 = qQr.A00;
        transformMatrixParams.A05 = qQr.A01;
        transformMatrixParams.A01 = qx4.A00;
        transformMatrixParams.A0E = qx4.A01;
    }

    public final boolean A03(FilterModel filterModel, Integer num, Integer num2, String str) {
        int iIntValue;
        Object obj;
        C24750yX.A0G(str, 0);
        C24750yX.A0G(num, 2);
        if (num2 != null) {
            int iIntValue2 = num.intValue();
            iIntValue = iIntValue2 != 1 ? iIntValue2 != 2 ? iIntValue2 != 3 ? num2.intValue() + 9000 : num2.intValue() + 7000 : num2.intValue() + 5002 : num2.intValue() + MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS;
        } else {
            Number numberA0j = AbstractC50863Ofy.A0j(str, this.A0B);
            if (numberA0j != null) {
                iIntValue = numberA0j.intValue();
            } else {
                int iIntValue3 = num.intValue();
                if (iIntValue3 == 1) {
                    int i = this.A03;
                    this.A03 = i + 1;
                    iIntValue = i + ProcessErrorMonitorANRDetector.START_DELAY_MS;
                } else if (iIntValue3 == 2) {
                    int i2 = this.A01;
                    this.A01 = i2 + 1;
                    iIntValue = i2 + 6000;
                } else if (iIntValue3 != 3) {
                    int i3 = this.A02;
                    this.A02 = i3 + 1;
                    iIntValue = i3 + HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                } else {
                    int i4 = this.A00;
                    this.A00 = i4 + 1;
                    iIntValue = i4 + 8000;
                }
            }
        }
        HashMap map = this.A0B;
        Number numberA0j2 = AbstractC50863Ofy.A0j(str, map);
        if (numberA0j2 != null) {
            FilterChain filterChain = this.A0A;
            int iIntValue4 = numberA0j2.intValue();
            obj = filterChain.A04.get(iIntValue4);
            if (iIntValue4 != iIntValue) {
                map.remove(str);
                filterChain.A00(null, iIntValue4);
            }
        } else {
            obj = null;
        }
        if (iIntValue >= 9000) {
            filterModel.getTransformMatrixParams().A0I = true;
        }
        AnonymousClass001.A1E(str, map, iIntValue);
        this.A0A.A00(filterModel, iIntValue);
        return (C24750yX.areEqual(obj, filterModel) && numberA0j2 != null && numberA0j2.intValue() == iIntValue) ? false : true;
    }

    public final boolean A04(String str) {
        C24750yX.A0G(str, 0);
        HashMap map = this.A0B;
        Number numberA0j = AbstractC50863Ofy.A0j(str, map);
        if (numberA0j == null) {
            return false;
        }
        map.remove(str);
        this.A0A.A00(null, numberA0j.intValue());
        return true;
    }
}
