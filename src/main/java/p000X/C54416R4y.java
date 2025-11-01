package p000X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.location.Location;
import com.facebook.android.maps.model.CameraPosition;
import com.facebook.android.maps.model.LatLng;
import com.facebook.android.maps.model.LatLngBounds;
import com.facebook.maps.ttrc.common.MapboxTTRC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.R4y, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54416R4y implements InterfaceC44620Kze {
    public R1V A00;
    public InterfaceC44434Kwc A01;
    public ArrayList A02;
    public ArrayList A03;
    public Map A04;

    public static C53560QOb A00(C41619JkZ c41619JkZ) {
        float f;
        C53560QOb c53560QOb;
        float f2;
        switch (c41619JkZ.A01) {
            case 0:
                throw AnonymousClass001.A0R("target");
            case 1:
                LatLng latLng = c41619JkZ.A03;
                C53560QOb c53560QOb2 = new C53560QOb();
                c53560QOb2.A08 = latLng;
                return c53560QOb2;
            case 2:
            case 3:
                LatLngBounds latLngBounds = c41619JkZ.A04;
                int i = c41619JkZ.A02;
                C53560QOb c53560QOb3 = new C53560QOb();
                c53560QOb3.A09 = latLngBounds;
                c53560QOb3.A07 = i;
                return c53560QOb3;
            case 4:
                LatLng latLng2 = c41619JkZ.A03;
                f = c41619JkZ.A00;
                c53560QOb = new C53560QOb();
                c53560QOb.A08 = latLng2;
                break;
            case 5:
                C53560QOb c53560QOb4 = new C53560QOb();
                c53560QOb4.A01 = 0.0f;
                c53560QOb4.A02 = 0.0f;
                return c53560QOb4;
            case 6:
            case 7:
            default:
                f2 = 0.0f;
                C53560QOb c53560QOb5 = new C53560QOb();
                c53560QOb5.A04 = f2;
                return c53560QOb5;
            case 8:
                f2 = 1.0f;
                C53560QOb c53560QOb52 = new C53560QOb();
                c53560QOb52.A04 = f2;
                return c53560QOb52;
            case 9:
                f2 = -1.0f;
                C53560QOb c53560QOb522 = new C53560QOb();
                c53560QOb522.A04 = f2;
                return c53560QOb522;
            case 10:
                f = c41619JkZ.A00;
                c53560QOb = new C53560QOb();
                break;
        }
        c53560QOb.A03 = f;
        return c53560QOb;
    }

    public static L0G A01(C51616OwM c51616OwM, C54416R4y c54416R4y) {
        Map map = c54416R4y.A04;
        L0G l0g = (L0G) map.get(c51616OwM);
        if (l0g != null) {
            return l0g;
        }
        R50 r50 = new R50();
        r50.A00 = c51616OwM;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map.put(c51616OwM, r50);
        return r50;
    }

    @Override // p000X.InterfaceC44620Kze
    public final AbstractC53782Qb4 A6a(AbstractC53782Qb4 abstractC53782Qb4) {
        this.A00.A08(abstractC53782Qb4);
        return abstractC53782Qb4;
    }

    @Override // p000X.InterfaceC44620Kze
    public L0G A6b(QXI qxi) {
        R1V r1v = this.A00;
        C51616OwM c51616OwM = new C51616OwM(r1v);
        float[] fArr = new float[2];
        c51616OwM.A0T = fArr;
        float[] fArr2 = new float[2];
        c51616OwM.A0S = fArr2;
        c51616OwM.A0U = new float[2];
        LatLng latLng = qxi.A01;
        c51616OwM.A0J = latLng;
        ((AbstractC53782Qb4) c51616OwM).A00 = C53938QjL.A01(latLng.A01);
        ((AbstractC53782Qb4) c51616OwM).A01 = C53938QjL.A00(latLng.A00);
        JKG jkgA00 = qxi.A02;
        if (jkgA00 == null) {
            jkgA00 = AbstractC41948JsI.A00();
        }
        c51616OwM.A0K = jkgA00;
        c51616OwM.A0N = qxi.A04;
        c51616OwM.A0M = qxi.A03;
        c51616OwM.A00 = 1.0f;
        ((AbstractC53782Qb4) c51616OwM).A04 = true;
        ((AbstractC53782Qb4) c51616OwM).A02 = qxi.A00;
        float[] fArr3 = qxi.A07;
        fArr2[0] = fArr3[0];
        fArr2[1] = fArr3[1];
        float[] fArr4 = qxi.A08;
        fArr[0] = fArr4[0];
        fArr[1] = fArr4[1];
        float f = ((AbstractC53782Qb4) c51616OwM).A05;
        c51616OwM.A06 = 48.0f * f;
        c51616OwM.A0E = (int) (8.0f * f);
        c51616OwM.A04 = f * 5.0f;
        C51616OwM.A00(c51616OwM);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r1v.A08(c51616OwM);
        c51616OwM.A0I = r1v;
        return A01(c51616OwM, this);
    }

    @Override // p000X.InterfaceC44620Kze
    public final void A6r(InterfaceC55671RmY interfaceC55671RmY) {
        R1V r1v = this.A00;
        r1v.A0U.add(new QHV(this, interfaceC55671RmY));
    }

    @Override // p000X.InterfaceC44620Kze
    public final void A6s(R1X r1x) {
        throw AnonymousClass001.A0q("Facebook map doesn't support on start move listener");
    }

    @Override // p000X.InterfaceC44620Kze
    public void A6x(R1X r1x) {
    }

    @Override // p000X.InterfaceC44620Kze
    public void A6y(R1X r1x) {
        C0SN c0sn = QBX.A00;
        synchronized (MapboxTTRC.class) {
            C4D5 c4d5 = MapboxTTRC.sTTRCTrace;
            if (c4d5 != null) {
                c4d5.DD5("style_loaded");
            }
        }
    }

    @Override // p000X.InterfaceC44620Kze
    public void A6z(R1X r1x) {
        ArrayList arrayList = this.A02;
        if (arrayList == null) {
            r1x.A01();
        } else {
            arrayList.add(r1x);
        }
    }

    @Override // p000X.InterfaceC44620Kze
    public final void A71(InterfaceC55672RmZ interfaceC55672RmZ) {
        this.A03.add(interfaceC55672RmZ);
    }

    @Override // p000X.InterfaceC44620Kze
    public void A7J(JRG jrg) {
        double[] dArr;
        R1V r1v = this.A00;
        C51613OwJ c51613OwJ = new C51613OwJ(r1v);
        Paint paint = new Paint(1);
        c51613OwJ.A02 = paint;
        c51613OwJ.A05 = new C53550QNp();
        c51613OwJ.A04 = new C53550QNp();
        c51613OwJ.A06 = new C53550QNp();
        c51613OwJ.A03 = AbstractC36435HSq.A0a();
        ((AbstractC53782Qb4) c51613OwJ).A02 = 0.0f;
        ((AbstractC53782Qb4) c51613OwJ).A04 = true;
        c51613OwJ.A07 = jrg.A02;
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        int i = jrg.A01;
        c51613OwJ.A01 = Color.alpha(i);
        c51613OwJ.A02.setColor(i | (-16777216));
        c51613OwJ.A03();
        float f = jrg.A00;
        c51613OwJ.A00 = f / 2.0f;
        c51613OwJ.A02.setStrokeWidth(f);
        c51613OwJ.A03();
        List list = c51613OwJ.A07;
        if (list.isEmpty()) {
            dArr = new double[0];
        } else {
            int size = list.size();
            int i2 = (size * 4) - 4;
            dArr = new double[i2];
            LatLng latLng = (LatLng) list.get(0);
            int i3 = i2 - 2;
            dArr[i3] = C53938QjL.A01(latLng.A01);
            dArr[i2 - 1] = C53938QjL.A00(latLng.A00);
            int i4 = size - 1;
            int i5 = 0;
            int i6 = 0;
            while (i5 < i4) {
                int i7 = i6 - 2;
                if (i6 == 0) {
                    i7 = i3;
                }
                int i8 = i6 + 1;
                dArr[i6] = dArr[i7];
                int i9 = i8 + 1;
                dArr[i8] = dArr[i7 + 1];
                i5++;
                LatLng latLng2 = (LatLng) list.get(i5);
                int i10 = i9 + 1;
                dArr[i9] = C53938QjL.A01(latLng2.A01);
                i6 = i10 + 1;
                dArr[i10] = C53938QjL.A00(latLng2.A00);
            }
            for (int i11 = 0; i11 < i2; i11 += 4) {
                double d = dArr[i11 + 2];
                double d2 = dArr[i11];
                double d3 = d - d2;
                if (d3 > 0.5d) {
                    dArr[i11] = d2 + 1.0d;
                } else if (d3 < -0.5d) {
                    int i12 = i11 + 2;
                    dArr[i12] = dArr[i12] + 1.0d;
                }
            }
        }
        c51613OwJ.A08 = dArr;
        C53550QNp c53550QNp = c51613OwJ.A04;
        double d4 = Double.POSITIVE_INFINITY;
        c53550QNp.A03 = Double.POSITIVE_INFINITY;
        double d5 = Double.POSITIVE_INFINITY;
        c53550QNp.A00 = Double.NEGATIVE_INFINITY;
        double d6 = Double.NEGATIVE_INFINITY;
        c53550QNp.A01 = Double.POSITIVE_INFINITY;
        c53550QNp.A02 = Double.NEGATIVE_INFINITY;
        double d7 = Double.NEGATIVE_INFINITY;
        int length = dArr.length;
        for (int i13 = 0; i13 < length; i13 += 2) {
            double d8 = dArr[i13];
            double d9 = dArr[i13 + 1];
            if (d9 < d5) {
                c53550QNp.A03 = d9;
                d5 = d9;
            }
            if (d6 < d9) {
                c53550QNp.A00 = d9;
                d6 = d9;
            }
            if (d8 < d4) {
                c53550QNp.A01 = d8;
                d4 = d8;
            }
            if (d7 < d8) {
                c53550QNp.A02 = d8;
                d7 = d8;
            }
        }
        ((AbstractC53782Qb4) c51613OwJ).A00 = (d4 + d7) / 2.0d;
        ((AbstractC53782Qb4) c51613OwJ).A01 = (d5 + d6) / 2.0d;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r1v.A08(c51613OwJ);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC44620Kze
    public final void A8J(C41619JkZ c41619JkZ, InterfaceC44102Kr8 interfaceC44102Kr8, int i) {
        this.A00.A07(A00(c41619JkZ), interfaceC44102Kr8 != null ? new R1S(this, interfaceC44102Kr8) : null, i);
    }

    @Override // p000X.InterfaceC44620Kze
    public final CameraPosition Add() {
        return this.A00.A02();
    }

    @Override // p000X.InterfaceC44620Kze
    public final Integer Axr() {
        return C0RG.A00;
    }

    @Override // p000X.InterfaceC44620Kze
    public final AbstractC52733PsR B7s() {
        R1V r1v = this.A00;
        C51766P1j c51766P1j = new C51766P1j();
        c51766P1j.A00 = r1v;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51766P1j;
    }

    @Override // p000X.InterfaceC44620Kze
    public InterfaceC44434Kwc BLe() {
        return this.A01;
    }

    @Override // p000X.InterfaceC44620Kze
    public final void Bke(C41619JkZ c41619JkZ) {
        this.A00.A07(A00(c41619JkZ), null, 0);
    }

    @Override // p000X.InterfaceC44620Kze
    public void D0z(InterfaceC50502OVt interfaceC50502OVt) {
        this.A00.A0L.A03 = interfaceC50502OVt;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
    @Override // p000X.InterfaceC44620Kze
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D1e(boolean z) {
        boolean z2;
        R1V r1v = this.A00;
        Context context = r1v.A09;
        if (AbstractC08530Ft.A00(context, AnonymousClass000.A00(13)) != 0) {
            z2 = AbstractC08530Ft.A00(context, AnonymousClass000.A00(38)) == 0;
        }
        r1v.A0X = z2;
        boolean z3 = z & z2;
        r1v.A0L.A02(z3);
        if (!z3) {
            C51619OwP c51619OwP = r1v.A0K;
            if (c51619OwP != null) {
                c51619OwP.A0A.A03();
                c51619OwP.A03();
                r1v.A0V.remove(r1v.A0K);
                r1v.A0E.invalidate();
                r1v.A0K = null;
            }
        } else if (r1v.A0K == null) {
            C51619OwP c51619OwP2 = new C51619OwP(r1v);
            c51619OwP2.A07 = new Paint(1);
            c51619OwP2.A08 = AbstractC36435HSq.A0W();
            c51619OwP2.A09 = new C53550QNp();
            ((AbstractC53782Qb4) c51619OwP2).A03 = 3;
            ((AbstractC53782Qb4) c51619OwP2).A02 = 0.0f;
            float f = ((AbstractC53782Qb4) c51619OwP2).A05;
            c51619OwP2.A04 = 8.0f * f;
            float f2 = f * 11.0f;
            c51619OwP2.A06 = f2;
            c51619OwP2.A05 = f2 + 1.5f;
            c51619OwP2.A03 = 12.0f * f;
            c51619OwP2.A02 = 10.0f * f;
            float f3 = f * 24.0f;
            c51619OwP2.A01 = f3;
            c51619OwP2.A00 = f3 * 2.0f;
            C54018QmA c54018QmAA00 = C54018QmA.A00(0.0f, 1.0f);
            c51619OwP2.A0A = c54018QmAA00;
            c54018QmAA00.A05 = -1;
            c54018QmAA00.A08(c51619OwP2);
            c54018QmAA00.A07 = 2100L;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            r1v.A0K = c51619OwP2;
            r1v.A08(c51619OwP2);
            C54018QmA c54018QmA = r1v.A0K.A0A;
            if (!c54018QmA.A0G) {
                c54018QmA.A05();
            }
        }
        r1v.A0G.A00();
    }

    @Override // p000X.InterfaceC44620Kze
    public final void D23(C40726JPv c40726JPv) {
        this.A00.A0S = new QHX(this, c40726JPv);
    }

    @Override // p000X.InterfaceC44620Kze
    public final void D26(InterfaceC55673Rma interfaceC55673Rma) {
        this.A00.A0R = new QHW(this, interfaceC55673Rma);
    }

    @Override // p000X.InterfaceC44620Kze
    public final void D28(InterfaceC55674Rmb interfaceC55674Rmb) {
        R1V r1v = this.A00;
        R1U r1u = new R1U(this, interfaceC55674Rmb);
        r1v.A0C = r1u;
        C48993Nee c48993Nee = r1v.A0L;
        Location location = c48993Nee.A01;
        if (location == null || !c48993Nee.A06) {
            return;
        }
        r1u.CGg(location);
    }

    @Override // p000X.InterfaceC44620Kze
    public final void D2U(int i, int i2, int i3, int i4) {
        R1V r1v = this.A00;
        AbstractC51389OsH abstractC51389OsH = r1v.A0E;
        double d = abstractC51389OsH.A02;
        long j = (r1v.A06 - r1v.A07) - (i - i3);
        long j2 = abstractC51389OsH.A0K << 1;
        abstractC51389OsH.A0C(d + (j / j2), abstractC51389OsH.A03 + (((r1v.A08 - r1v.A05) - (i2 - i4)) / j2));
        r1v.A06 = i;
        r1v.A08 = i2;
        r1v.A07 = i3;
        r1v.A05 = i4;
        abstractC51389OsH.requestLayout();
        r1v.A0E.invalidate();
    }

    @Override // p000X.InterfaceC44620Kze
    public final void clear() {
        R1V r1v = this.A00;
        Iterator it = r1v.A0V.iterator();
        while (it.hasNext()) {
            int i = ((AbstractC53782Qb4) it.next()).A03;
            if (i == 1 || i == 2 || i == 4) {
                it.remove();
            }
        }
        r1v.A0E.invalidate();
        this.A04.clear();
    }
}
