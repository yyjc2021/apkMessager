package p000X;

import android.animation.TimeInterpolator;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.79Q */
/* loaded from: classes4.dex */
public abstract class C79Q extends AbstractC56261RzD {
    public final C123445rW A00;

    public C79Q() {
        C123415rT c123415rT = C123415rT.A08;
        if (c123415rT == null) {
            C123425rU c123425rU = new C123425rU();
            c123415rT = new C123415rT(c123425rU);
            C123415rT.A08 = c123415rT;
            c123425rU.A01 = c123415rT;
        }
        C123445rW c123445rW = new C123445rW(c123415rT);
        this.A00 = c123445rW;
        C123465rY c123465rY = new C123465rY(this);
        if (c123445rW.A00 != null) {
            throw AnonymousClass001.A0T("Overriding existing listener!");
        }
        c123445rW.A00 = c123465rY;
    }

    @Override // p000X.AbstractC56261RzD
    public void A07() {
        A04();
    }

    @Override // p000X.AbstractC56261RzD
    public void A08() {
        C123445rW c123445rW = this.A00;
        if (c123445rW.A02) {
            c123445rW.A00();
        }
    }

    @Override // p000X.AbstractC56261RzD
    public void A09(InterfaceC163547kd interfaceC163547kd) {
        AbstractC64232va abstractC64232va;
        C123445rW c123445rW;
        String str;
        if (!A06()) {
            A02();
            return;
        }
        A05();
        if (this instanceof C123405rS) {
            C123405rS c123405rS = (C123405rS) this;
            C123505rc c123505rc = new C123505rc(c123405rS.A00);
            C123395rR c123395rR = c123405rS.A02;
            C123385rQ c123385rQ = c123395rR.A01;
            C123515rd c123515rd = new AbstractC64232va(interfaceC163547kd.Ahz(c123385rQ)) { // from class: X.5rd
                public final float A00;

                public C123515rd(float f) {
                    this.A00 = f;
                }

                @Override // p000X.AbstractC64232va
                public float A03(long j) {
                    return this.A00;
                }
            };
            C123515rd c123515rd2 = new AbstractC64232va(c123395rR.A00) { // from class: X.5rd
                public final float A00;

                public C123515rd(float f) {
                    this.A00 = f;
                }

                @Override // p000X.AbstractC64232va
                public float A03(long j) {
                    return this.A00;
                }
            };
            C123525re c123525re = new C123525re();
            Interpolator interpolator = c123405rS.A01;
            if (interpolator != null) {
                C123535rf c123535rf = new AbstractC64232va(interpolator) { // from class: X.5rf
                    public final TimeInterpolator A00;

                    public C123535rf(TimeInterpolator interpolator2) {
                        this.A00 = interpolator2;
                    }

                    @Override // p000X.AbstractC64232va
                    public float A03(long j) {
                        return this.A00.getInterpolation(A02("default_input").A00);
                    }
                };
                c123445rW = ((C79Q) c123405rS).A00;
                str = "default_input";
                c123445rW.A01(c123505rc, c123535rf, "default_input");
                c123445rW.A01(c123535rf, c123525re, "default_input");
            } else {
                c123445rW = ((C79Q) c123405rS).A00;
                str = "default_input";
                c123445rW.A01(c123505rc, c123525re, "default_input");
            }
            c123445rW.A01(c123515rd, c123525re, "initial");
            c123445rW.A01(c123515rd2, c123525re, "end");
            c123445rW.A01(c123525re, interfaceC163547kd.AZ7(c123385rQ), str);
        } else {
            C1285964e c1285964e = (C1285964e) this;
            C1286064f c1286064f = new C1286064f(c1285964e.A01);
            C123395rR c123395rR2 = c1285964e.A00;
            C123385rQ c123385rQ2 = c123395rR2.A01;
            C123515rd c123515rd3 = new AbstractC64232va(interfaceC163547kd.Ahz(c123385rQ2)) { // from class: X.5rd
                public final float A00;

                public C123515rd(float f) {
                    this.A00 = f;
                }

                @Override // p000X.AbstractC64232va
                public float A03(long j) {
                    return this.A00;
                }
            };
            C123515rd c123515rd4 = new AbstractC64232va(c123395rR2.A00) { // from class: X.5rd
                public final float A00;

                public C123515rd(float f) {
                    this.A00 = f;
                }

                @Override // p000X.AbstractC64232va
                public float A03(long j) {
                    return this.A00;
                }
            };
            C123445rW c123445rW2 = ((C79Q) c1285964e).A00;
            c123445rW2.A01(c123515rd3, c1286064f, "initial");
            c123445rW2.A01(c123515rd4, c1286064f, "end");
            c123445rW2.A01(c1286064f, interfaceC163547kd.AZ7(c123385rQ2), "default_input");
        }
        C123445rW c123445rW3 = this.A00;
        C123455rX c123455rX = c123445rW3.A04;
        int i = 0;
        while (true) {
            ArrayList arrayList = c123455rX.A00;
            if (i >= arrayList.size()) {
                c123445rW3.A01 = true;
                c123445rW3.A02 = true;
                c123445rW3.A03.A00(c123445rW3);
                return;
            }
            AbstractC64232va abstractC64232va2 = (AbstractC64232va) arrayList.get(i);
            AbstractC64232va abstractC64232va3 = (AbstractC64232va) c123455rX.A02.get(i);
            String str2 = (String) c123455rX.A01.get(i);
            Map map = abstractC64232va3.A03;
            if (map != null && (abstractC64232va = (AbstractC64232va) map.get(str2)) != null) {
                C123455rX.A00(abstractC64232va, abstractC64232va3, str2);
            }
            ArrayList arrayList2 = abstractC64232va2.A02;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                abstractC64232va2.A02 = arrayList2;
            }
            arrayList2.add(abstractC64232va3);
            Map linkedHashMap = abstractC64232va3.A03;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                abstractC64232va3.A03 = linkedHashMap;
            }
            linkedHashMap.put(str2, abstractC64232va2);
            i++;
        }
    }

    @Override // p000X.AbstractC56261RzD
    public boolean A0B() {
        return this.A00.A02;
    }
}
