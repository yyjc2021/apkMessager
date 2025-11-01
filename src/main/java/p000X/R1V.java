package p000X;

import android.content.Context;
import android.graphics.Matrix;
import com.facebook.android.maps.model.CameraPosition;
import com.facebook.android.maps.model.LatLng;
import com.facebook.android.maps.model.LatLngBounds;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R1V implements InterfaceC55620Rlh {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public Context A09;
    public Matrix A0A;
    public InterfaceC55618Rlf A0B;
    public InterfaceC55619Rlg A0C;
    public AbstractC53782Qb4 A0D;
    public AbstractC51389OsH A0E;
    public C53938QjL A0F;
    public C52776PtC A0G;
    public C51614OwK A0H;
    public C51634Owe A0I;
    public C51618OwO A0J;
    public C51619OwP A0K;
    public C48993Nee A0L;
    public C54018QmA A0M;
    public C54018QmA A0N;
    public C54018QmA A0O;
    public C54018QmA A0P;
    public C53369QEe A0Q;
    public QHW A0R;
    public QHX A0S;
    public C54416R4y A0T;
    public ArrayList A0U;
    public List A0V;
    public boolean A0W;
    public boolean A0X;
    public float[] A0Y;

    public final float A00() {
        int i = this.A06;
        return i + AbstractC36435HSq.A01((this.A0E.A0G - i) - this.A07);
    }

    public final float A01() {
        int i = this.A08;
        return i + AbstractC36435HSq.A01((this.A0E.A0E - i) - this.A05);
    }

    public final CameraPosition A02() {
        float[] fArr = this.A0Y;
        AbstractC51389OsH abstractC51389OsH = this.A0E;
        fArr[0] = abstractC51389OsH.A04 - A00();
        fArr[1] = abstractC51389OsH.A05 - A01();
        abstractC51389OsH.A0Q.mapVectors(fArr);
        double d = abstractC51389OsH.A02;
        float f = fArr[0];
        float f2 = abstractC51389OsH.A0K;
        LatLng latLng = new LatLng(C53938QjL.A02(abstractC51389OsH.A03 - (fArr[1] / f2)), ((d - (f / f2)) * 360.0d) - 180.0d);
        float f3 = (abstractC51389OsH.A0H + abstractC51389OsH.A0C) - 1.0f;
        float f4 = abstractC51389OsH.A0B;
        CameraPosition cameraPosition = new CameraPosition();
        cameraPosition.A03 = latLng;
        cameraPosition.A02 = f3;
        cameraPosition.A01 = 0.0f;
        cameraPosition.A00 = f4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cameraPosition;
    }

    public void A03() {
        List list = this.A0V;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            AbstractC53782Qb4 abstractC53782Qb4 = (AbstractC53782Qb4) list.get(i);
            if (abstractC53782Qb4 instanceof AbstractC51615OwL) {
                ((AbstractC51615OwL) abstractC53782Qb4).A0A();
            }
        }
    }

    public void A04() {
        ArrayList arrayList = this.A0U;
        if (arrayList.isEmpty()) {
            return;
        }
        CameraPosition cameraPositionA02 = A02();
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((QHV) it.next()).A01.Bsj(cameraPositionA02);
        }
    }

    public void A05() {
        C54416R4y c54416R4y = this.A0T;
        if (c54416R4y != null) {
            ArrayList arrayList = c54416R4y.A02;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((R1X) it.next()).A01();
                }
                c54416R4y.A02 = null;
            }
            this.A0T = null;
        }
    }

    public final void A06() {
        C54018QmA c54018QmA = this.A0N;
        if (c54018QmA != null) {
            c54018QmA.A03();
        }
        C54018QmA c54018QmA2 = this.A0O;
        if (c54018QmA2 != null) {
            c54018QmA2.A03();
        }
        C54018QmA c54018QmA3 = this.A0P;
        if (c54018QmA3 != null) {
            c54018QmA3.A03();
        }
        C54018QmA c54018QmA4 = this.A0M;
        if (c54018QmA4 != null) {
            c54018QmA4.A03();
        }
    }

    public final void A07(C53560QOb c53560QOb, InterfaceC55618Rlf interfaceC55618Rlf, int i) {
        float[] fArr;
        double d;
        AbstractC51389OsH abstractC51389OsH = this.A0E;
        if (abstractC51389OsH.A0i) {
            return;
        }
        if (i != 0) {
            C53923Qiy c53923Qiy = ((AbstractC51615OwL) this.A0I).A04;
            if (c53923Qiy.A03 == -1) {
                c53923Qiy.A03 = 1;
            }
        }
        A06();
        this.A0W = true;
        float fA00 = A00();
        float fA01 = A01();
        float fMin = (abstractC51389OsH.A0H + abstractC51389OsH.A0C) - 1.0f;
        this.A02 = fA00;
        this.A03 = fA01;
        float f = c53560QOb.A03;
        if (f != -2.1474836E9f) {
            fMin = f;
        } else {
            float f2 = c53560QOb.A04;
            if (f2 != -2.1474836E9f) {
                fMin += f2;
                float f3 = c53560QOb.A05;
                if (f3 != -2.1474836E9f || c53560QOb.A06 != -2.1474836E9f) {
                    this.A02 = f3;
                    this.A03 = c53560QOb.A06;
                }
            } else {
                LatLngBounds latLngBounds = c53560QOb.A09;
                if (latLngBounds != null) {
                    AbstractC51389OsH abstractC51389OsH2 = this.A0E;
                    int i2 = (abstractC51389OsH2.A0G - this.A06) - this.A07;
                    int i3 = (abstractC51389OsH2.A0E - this.A08) - this.A05;
                    if (i2 == 0 && i3 == 0) {
                        throw AnonymousClass001.A0P("Error using newLatLngBounds(LatLngBounds, int): Map size can't be 0. Most likely, layout has not yet occured for the map view.  Either wait until layout has occurred or use newLatLngBounds(LatLngBounds, int, int, int) which allows you to specify the map's dimensions.");
                    }
                    int i4 = c53560QOb.A07 * 2;
                    if (i2 + i4 > i2) {
                        i2 -= i4;
                    }
                    if (i3 + i4 > i3) {
                        i3 -= i4;
                    }
                    int iMax = Math.max(0, i2);
                    int iMax2 = Math.max(0, i3);
                    LatLng latLng = latLngBounds.A00;
                    double dA01 = C53938QjL.A01(latLng.A01);
                    LatLng latLng2 = latLngBounds.A01;
                    double dA00 = AbstractC50863Ofy.A00(dA01, C53938QjL.A01(latLng2.A01));
                    double dA002 = AbstractC50863Ofy.A00(C53938QjL.A00(latLng2.A00), C53938QjL.A00(latLng.A00));
                    double d2 = this.A04;
                    double dLog = Math.log((iMax / dA00) / d2);
                    double d3 = AbstractC51389OsH.A0p;
                    fMin = Math.min((float) (dLog / d3), (float) (Math.log((iMax2 / dA002) / d2) / d3));
                }
            }
        }
        float fA012 = AbstractC50864Ofz.A01(this.A00, fMin, this.A01);
        double dA012 = abstractC51389OsH.A02;
        double dA003 = abstractC51389OsH.A03;
        LatLng latLng3 = c53560QOb.A08;
        float f4 = 0.0f;
        if (latLng3 != null) {
            dA012 = C53938QjL.A01(latLng3.A01);
            dA003 = C53938QjL.A00(latLng3.A00);
            fArr = this.A0Y;
            fArr[0] = abstractC51389OsH.A04 - fA00;
            float f5 = abstractC51389OsH.A05 - fA01;
            fArr[1] = f5;
            if (fArr[0] == 0.0f || f5 != 0.0f) {
                int i5 = (1 << ((int) fA012)) * this.A04;
                float f6 = (fA012 % 1.0f) + 1.0f;
                Matrix matrix = this.A0A;
                matrix.setScale(f6, f6);
                matrix.postRotate(abstractC51389OsH.A0B);
                matrix.invert(matrix);
                matrix.mapVectors(fArr);
                dA012 += fArr[0] / r13;
                f4 = fArr[1] / i5;
                dA003 += f4;
            }
        } else {
            LatLngBounds latLngBounds2 = c53560QOb.A09;
            if (latLngBounds2 != null) {
                LatLng latLng4 = latLngBounds2.A01;
                double d4 = latLng4.A00;
                LatLng latLng5 = latLngBounds2.A00;
                double d5 = (d4 + latLng5.A00) / 2.0d;
                double d6 = latLng4.A01;
                double d7 = latLng5.A01;
                double d8 = d6 + d7;
                if (d6 <= d7) {
                    d = d8 / 2.0d;
                } else {
                    double d9 = (d8 + 360.0d) / 2.0d;
                    d = d9 - (d9 <= 180.0d ? 0.0d : 360.0d);
                }
                latLng3 = new LatLng(d5, d);
                dA012 = C53938QjL.A01(latLng3.A01);
                dA003 = C53938QjL.A00(latLng3.A00);
                fArr = this.A0Y;
                fArr[0] = abstractC51389OsH.A04 - fA00;
                float f52 = abstractC51389OsH.A05 - fA01;
                fArr[1] = f52;
                if (fArr[0] == 0.0f) {
                }
                int i52 = (1 << ((int) fA012)) * this.A04;
                float f62 = (fA012 % 1.0f) + 1.0f;
                Matrix matrix2 = this.A0A;
                matrix2.setScale(f62, f62);
                matrix2.postRotate(abstractC51389OsH.A0B);
                matrix2.invert(matrix2);
                matrix2.mapVectors(fArr);
                dA012 += fArr[0] / r13;
                f4 = fArr[1] / i52;
                dA003 += f4;
            } else {
                float f7 = c53560QOb.A01;
                if (f7 != -2.1474836E9f || c53560QOb.A02 != -2.1474836E9f) {
                    dA012 += f7 != -2.1474836E9f ? f7 / abstractC51389OsH.A0K : 0.0f;
                    float f8 = c53560QOb.A02;
                    if (f8 != -2.1474836E9f) {
                        f4 = f8 / abstractC51389OsH.A0K;
                    }
                    dA003 += f4;
                }
            }
        }
        float f9 = abstractC51389OsH.A0B;
        float f10 = c53560QOb.A00;
        if (f10 != -2.1474836E9f) {
            float f11 = f10 % 360.0f;
            f9 = f9 - f11 > 180.0f ? 360.0f + f11 : f11 - f9 > 180.0f ? f11 - 360.0f : f11;
        }
        double dA004 = AbstractC51389OsH.A00(dA012);
        double dA0B = abstractC51389OsH.A0B((1 << ((int) fA012)) * this.A04, dA003);
        if (i <= 0) {
            if (fA012 != (abstractC51389OsH.A0H + abstractC51389OsH.A0C) - 1.0f) {
                abstractC51389OsH.A0E(fA012, this.A02, this.A03);
            }
            if (dA004 != abstractC51389OsH.A02 || dA0B != abstractC51389OsH.A03) {
                abstractC51389OsH.A0C(dA004, dA0B);
            }
            if (f9 != abstractC51389OsH.A0B) {
                abstractC51389OsH.A0D(f9, fA00, fA01);
            }
            this.A0E.invalidate();
            A04();
        } else {
            this.A0B = interfaceC55618Rlf;
            float f12 = (abstractC51389OsH.A0H + abstractC51389OsH.A0C) - 1.0f;
            if (fA012 != f12) {
                C54018QmA c54018QmAA00 = C54018QmA.A00(f12, fA012);
                this.A0P = c54018QmAA00;
                c54018QmAA00.A07(this);
                c54018QmAA00.A08(this);
                c54018QmAA00.A06(i);
            }
            double d10 = abstractC51389OsH.A02;
            if (dA004 != d10) {
                double d11 = dA004 - d10;
                if (d11 > 0.5d) {
                    dA004 -= 1.0d;
                } else if (d11 < -0.5d) {
                    dA004 += 1.0d;
                }
                C54018QmA c54018QmAA002 = C54018QmA.A00((float) d10, (float) dA004);
                this.A0N = c54018QmAA002;
                c54018QmAA002.A07(this);
                c54018QmAA002.A08(this);
                c54018QmAA002.A06(i);
            }
            double d12 = abstractC51389OsH.A03;
            if (dA0B != d12) {
                C54018QmA c54018QmAA003 = C54018QmA.A00((float) d12, (float) dA0B);
                this.A0O = c54018QmAA003;
                c54018QmAA003.A07(this);
                c54018QmAA003.A08(this);
                c54018QmAA003.A06(i);
            }
            float f13 = abstractC51389OsH.A0B;
            if (f9 != f13) {
                C54018QmA c54018QmAA004 = C54018QmA.A00(f13, f9);
                this.A0M = c54018QmAA004;
                c54018QmAA004.A07(this);
                c54018QmAA004.A08(this);
                c54018QmAA004.A06(i);
            }
            C54018QmA c54018QmA = this.A0N;
            if (c54018QmA != null) {
                c54018QmA.A05();
            }
            C54018QmA c54018QmA2 = this.A0O;
            if (c54018QmA2 != null) {
                c54018QmA2.A05();
            }
            C54018QmA c54018QmA3 = this.A0P;
            if (c54018QmA3 != null) {
                c54018QmA3.A05();
            }
            C54018QmA c54018QmA4 = this.A0M;
            if (c54018QmA4 != null) {
                c54018QmA4.A05();
            }
        }
        if (this.A0N == null && this.A0O == null && this.A0P == null && this.A0M == null && interfaceC55618Rlf != null) {
            this.A0B = null;
            interfaceC55618Rlf.onFinish();
        }
    }

    public final void A08(AbstractC53782Qb4 abstractC53782Qb4) {
        List list = this.A0V;
        int iBinarySearch = Collections.binarySearch(list, abstractC53782Qb4, AbstractC53782Qb4.A0E);
        if (iBinarySearch <= 0) {
            list.add((-1) - iBinarySearch, abstractC53782Qb4);
            abstractC53782Qb4.A04();
            this.A0E.invalidate();
        }
    }

    @Override // p000X.InterfaceC55620Rlh
    public void BpD(C54018QmA c54018QmA) {
        AbstractC51389OsH abstractC51389OsH;
        double d;
        double d2;
        C54018QmA c54018QmA2 = this.A0N;
        if (c54018QmA == c54018QmA2) {
            abstractC51389OsH = this.A0E;
            d = c54018QmA2.A00;
            d2 = abstractC51389OsH.A03;
        } else {
            C54018QmA c54018QmA3 = this.A0O;
            if (c54018QmA != c54018QmA3) {
                if (c54018QmA == this.A0P) {
                    AbstractC51389OsH abstractC51389OsH2 = this.A0E;
                    if (abstractC51389OsH2.A0E(c54018QmA.A00, this.A02, this.A03)) {
                        abstractC51389OsH2.A0T.A04();
                    }
                } else if (c54018QmA != this.A0M) {
                    return;
                } else {
                    this.A0E.A0D(c54018QmA.A00, A00(), A01());
                }
                this.A0E.invalidate();
            }
            abstractC51389OsH = this.A0E;
            d = abstractC51389OsH.A02;
            d2 = c54018QmA3.A00;
        }
        abstractC51389OsH.A0C(d, d2);
        this.A0E.invalidate();
    }
}
