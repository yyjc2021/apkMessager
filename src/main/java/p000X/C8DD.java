package p000X;

import android.graphics.RectF;
import android.opengl.Matrix;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.8DD, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8DD {
    public float[] A01;
    public float[] A02;
    public float[] A03;
    public float[] A04;
    public final C174348Cb A08;
    public final C8DG A09;
    public final InterfaceC55907Rs9 A0B;
    public final Map A0C;
    public final C8D7 A0D;
    public final float[] A0E;
    public boolean A00 = false;
    public int A06 = 0;
    public int A05 = 0;
    public final RectF A07 = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
    public final C8DE A0A = new C8DE();

    public C8DD(C174348Cb c174348Cb, C8D7 c8d7, InterfaceC55907Rs9 interfaceC55907Rs9, C8D8 c8d8) {
        this.A0B = interfaceC55907Rs9;
        this.A08 = c174348Cb;
        C8DG c8dg = new C8DG(c8d8);
        this.A09 = c8dg;
        this.A0D = c8d7;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.A0C = concurrentHashMap;
        concurrentHashMap.put(c8dg, 1);
        float[] fArr = new float[16];
        this.A0E = fArr;
        Matrix.setIdentityM(fArr, 0);
    }

    public static void A00(C8DD c8dd, C9xR c9xR, C190688yP c190688yP, InterfaceC22245AiP interfaceC22245AiP) {
        int i;
        int i2;
        if (interfaceC22245AiP.AtQ() == C0RG.A00) {
            C8DF c8df = c8dd.A0A.A04;
            c8dd.A04 = c8df.A03;
            synchronized (c9xR) {
                i = c9xR.A02;
            }
            synchronized (c9xR) {
                i2 = c9xR.A00;
            }
            float[] fArrA07 = c190688yP.A07(EnumC52169Pdz.A02, i, i2, 0, false);
            c8dd.A02 = fArrA07;
            c8df.A03 = fArrA07;
        }
    }

    public ArrayList A01() {
        ArrayList arrayList = new ArrayList();
        for (C8DG c8dg : this.A0C.keySet()) {
            if (c8dg.A00()) {
                InterfaceC22245AiP interfaceC22245AiP = c8dg.A04;
                if (!(interfaceC22245AiP instanceof C8D8)) {
                    C8DJ c8dj = c8dg.A01;
                    if (c8dj != null) {
                        c8dg.A00.A00 = c8dj.AxG();
                    }
                    C8DK c8dk = c8dg.A00;
                    interfaceC22245AiP.isEnabled();
                    arrayList.add(c8dk);
                }
            }
        }
        return arrayList;
    }

    public void A02() {
        if (this.A00) {
            Iterator itA0v = C18O.A0v(this.A0C);
            while (itA0v.hasNext()) {
                C8DG c8dg = (C8DG) itA0v.next();
                c8dg.A04.CYe();
                c8dg.A03 = false;
            }
        }
        this.A00 = false;
        this.A06 = 0;
        this.A05 = 0;
    }

    public void A03(int i, int i2) {
        this.A06 = i;
        this.A05 = i2;
        Iterator itA0v = C18O.A0v(this.A0C);
        while (itA0v.hasNext()) {
            ((C8DG) itA0v.next()).A04.CYY(i, i2);
        }
    }

    public void A04(List list) {
        int i;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final C8DG c8dg = (C8DG) it.next();
            Map map = this.A0C;
            Number number = (Number) map.get(c8dg);
            if (number == null) {
                number = 0;
                final C8D7 c8d7 = this.A0D;
                InterfaceC22245AiP interfaceC22245AiP = c8dg.A04;
                interfaceC22245AiP.CwE(new InterfaceC55818RqE() { // from class: X.8FC
                    @Override // p000X.InterfaceC55818RqE
                    public void ATE(String str, Integer num, String str2) {
                    }

                    @Override // p000X.InterfaceC55818RqE
                    public void BpW(float f, float f2) {
                    }
                });
                if (this.A00) {
                    interfaceC22245AiP.CYc(this.A0B);
                    c8dg.A03 = true;
                    int i2 = this.A05;
                    if (i2 > 0 && (i = this.A06) > 0) {
                        interfaceC22245AiP.CYY(i, i2);
                        interfaceC22245AiP.CYd(this.A07);
                    }
                }
            }
            map.put(c8dg, Integer.valueOf(number.intValue() + 1));
        }
    }

    public void A05(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C8DG c8dg = (C8DG) it.next();
            Map map = this.A0C;
            Number number = (Number) map.get(c8dg);
            if (number == null) {
                Log.w("EffectManager", "Effect unregistered that wasn't previously registered");
            } else {
                int iIntValue = number.intValue() - 1;
                Integer numValueOf = Integer.valueOf(iIntValue);
                if (iIntValue <= 0) {
                    map.remove(c8dg);
                    InterfaceC22245AiP interfaceC22245AiP = c8dg.A04;
                    interfaceC22245AiP.CwE(null);
                    if (this.A00) {
                        interfaceC22245AiP.CYe();
                        c8dg.A03 = false;
                    }
                } else {
                    map.put(c8dg, numValueOf);
                }
            }
        }
    }
}
