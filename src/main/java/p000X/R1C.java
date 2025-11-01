package p000X;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class R1C implements InterfaceC55614Rlb, InterfaceC165237nb, InterfaceC165247nc {
    public float A00;
    public AbstractC50930OhC A01;
    public AbstractC50930OhC A02;
    public R1B A03;
    public final Paint A04;
    public final AbstractC50930OhC A08;
    public final List A09;
    public final float[] A0A;
    public final C5MC A0C;
    public final AbstractC50930OhC A0D;
    public final AbstractC50930OhC A0E;
    public final AbstractC50929OhB A0G;
    public final PathMeasure A07 = new PathMeasure();
    public final Path A05 = AbstractC36435HSq.A0W();
    public final Path A06 = AbstractC36435HSq.A0W();
    public final RectF A0B = AbstractC36435HSq.A0a();
    public final List A0F = AnonymousClass001.A0t();

    public R1C(Paint.Cap cap, Paint.Join join, C5MC c5mc, C5N0 c5n0, C5N0 c5n02, C112075My c112075My, AbstractC50929OhB abstractC50929OhB, List list, float f) {
        C127655zs c127655zs = new C127655zs(1);
        this.A04 = c127655zs;
        this.A00 = 0.0f;
        this.A0C = c5mc;
        this.A0G = abstractC50929OhB;
        c127655zs.setStyle(Paint.Style.STROKE);
        c127655zs.setStrokeCap(cap);
        c127655zs.setStrokeJoin(join);
        c127655zs.setStrokeMiter(f);
        this.A0D = new AnonymousClass602(c112075My.A00);
        this.A0E = AbstractC50930OhC.A02(c5n0);
        this.A08 = c5n02 == null ? null : AbstractC50930OhC.A02(c5n02);
        this.A09 = C18O.A0r(list);
        this.A0A = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.A09.add(AbstractC50930OhC.A02((C7BG) list.get(i)));
        }
        abstractC50929OhB.A0A(this.A0D);
        abstractC50929OhB.A0A(this.A0E);
        for (int i2 = 0; i2 < this.A09.size(); i2++) {
            abstractC50929OhB.A0A((AbstractC50930OhC) this.A09.get(i2));
        }
        AbstractC50930OhC abstractC50930OhC = this.A08;
        if (abstractC50930OhC != null) {
            abstractC50929OhB.A0A(abstractC50930OhC);
        }
        this.A0D.A0B(this);
        this.A0E.A0B(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((AbstractC50930OhC) this.A09.get(i3)).A0B(this);
        }
        AbstractC50930OhC abstractC50930OhC2 = this.A08;
        if (abstractC50930OhC2 != null) {
            abstractC50930OhC2.A0B(this);
        }
        C52361Plz c52361PlzA06 = abstractC50929OhB.A06();
        if (c52361PlzA06 != null) {
            C127705zx c127705zxA02 = AbstractC50930OhC.A02(c52361PlzA06.A00);
            this.A01 = c127705zxA02;
            c127705zxA02.A0B(this);
            abstractC50929OhB.A0A(this.A01);
        }
        QJw qJwA07 = abstractC50929OhB.A07();
        if (qJwA07 != null) {
            this.A03 = new R1B(this, abstractC50929OhB, qJwA07);
        }
    }

    public void A7t(C50936OhI c50936OhI, Object obj) {
        R1B r1b;
        AbstractC50930OhC abstractC50930OhC;
        R1B r1b2;
        R1B r1b3;
        R1B r1b4;
        R1B r1b5;
        AbstractC50929OhB abstractC50929OhB;
        AbstractC50930OhC abstractC50930OhC2;
        if (obj == InterfaceC127285z9.A0c) {
            abstractC50930OhC = this.A0D;
        } else {
            if (obj != InterfaceC127285z9.A0P) {
                if (obj == InterfaceC127285z9.A01) {
                    AbstractC50930OhC abstractC50930OhC3 = this.A02;
                    if (abstractC50930OhC3 != null) {
                        this.A0G.A0K.remove(abstractC50930OhC3);
                    }
                    if (c50936OhI == null) {
                        this.A02 = null;
                        return;
                    }
                    AnonymousClass600 anonymousClass600 = new AnonymousClass600(c50936OhI, null);
                    this.A02 = anonymousClass600;
                    anonymousClass600.A0B(this);
                    abstractC50929OhB = this.A0G;
                    abstractC50930OhC2 = this.A02;
                } else if (obj == InterfaceC127285z9.A0B) {
                    abstractC50930OhC = this.A01;
                    if (abstractC50930OhC == null) {
                        AnonymousClass600 anonymousClass6002 = new AnonymousClass600(c50936OhI, null);
                        this.A01 = anonymousClass6002;
                        anonymousClass6002.A0B(this);
                        abstractC50929OhB = this.A0G;
                        abstractC50930OhC2 = this.A01;
                    }
                } else if (obj == InterfaceC127285z9.A0b && (r1b5 = this.A03) != null) {
                    abstractC50930OhC = r1b5.A01;
                } else {
                    if (obj == InterfaceC127285z9.A0F && (r1b4 = this.A03) != null) {
                        r1b4.A01(c50936OhI);
                        return;
                    }
                    if (obj == InterfaceC127285z9.A0D && (r1b3 = this.A03) != null) {
                        abstractC50930OhC = r1b3.A02;
                    } else if (obj == InterfaceC127285z9.A0E && (r1b2 = this.A03) != null) {
                        abstractC50930OhC = r1b2.A03;
                    } else if (obj != InterfaceC127285z9.A0G || (r1b = this.A03) == null) {
                        return;
                    } else {
                        abstractC50930OhC = r1b.A04;
                    }
                }
                abstractC50929OhB.A0A(abstractC50930OhC2);
                return;
            }
            abstractC50930OhC = this.A0E;
        }
        abstractC50930OhC.A0C(c50936OhI);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x01c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void APP(Canvas canvas, Matrix matrix, int i) {
        float f;
        float fMin;
        BlurMaskFilter blurMaskFilter;
        float[] fArr = (float[]) AbstractC111935Mk.A00.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        if (fArr[0] == fArr[2] || fArr[1] == fArr[3]) {
            return;
        }
        AnonymousClass602 anonymousClass602 = (AnonymousClass602) this.A0D;
        Paint paint = this.A04;
        int i2 = 0;
        PointF pointF = C5NB.A00;
        paint.setAlpha(AbstractC50864Ofz.A04(255, (int) ((((i / 255.0f) * AnonymousClass602.A00(anonymousClass602, anonymousClass602.A06.Ahg(), anonymousClass602.A04())) / 100.0f) * 255.0f), 0));
        paint.setStrokeWidth(((C127705zx) this.A0E).A0D() * AbstractC111935Mk.A01(matrix));
        if (paint.getStrokeWidth() <= 0.0f) {
            return;
        }
        List list = this.A09;
        if (!list.isEmpty()) {
            float fA01 = AbstractC111935Mk.A01(matrix);
            for (int i3 = 0; i3 < list.size(); i3++) {
                float[] fArr2 = this.A0A;
                float fA012 = AbstractC50930OhC.A01((AbstractC50930OhC) list.get(i3));
                fArr2[i3] = fA012;
                float f2 = i3 % 2 == 0 ? 1.0f : 0.1f;
                if (fA012 < f2) {
                    fArr2[i3] = f2;
                }
                fArr2[i3] = fArr2[i3] * fA01;
            }
            AbstractC50930OhC abstractC50930OhC = this.A08;
            paint.setPathEffect(new DashPathEffect(this.A0A, abstractC50930OhC == null ? 0.0f : fA01 * AbstractC50930OhC.A01(abstractC50930OhC)));
        }
        AbstractC50864Ofz.A1L(paint, this.A02);
        AbstractC50930OhC abstractC50930OhC2 = this.A01;
        if (abstractC50930OhC2 != null) {
            float fA013 = AbstractC50930OhC.A01(abstractC50930OhC2);
            if (fA013 == 0.0f) {
                blurMaskFilter = null;
            } else {
                if (fA013 != this.A00) {
                    AbstractC50929OhB abstractC50929OhB = this.A0G;
                    if (abstractC50929OhB.A00 == fA013) {
                        blurMaskFilter = abstractC50929OhB.A01;
                    } else {
                        blurMaskFilter = new BlurMaskFilter(fA013 / 2.0f, BlurMaskFilter.Blur.NORMAL);
                        abstractC50929OhB.A01 = blurMaskFilter;
                        abstractC50929OhB.A00 = fA013;
                    }
                }
                this.A00 = fA013;
            }
            paint.setMaskFilter(blurMaskFilter);
            this.A00 = fA013;
        }
        R1B r1b = this.A03;
        if (r1b != null) {
            r1b.A00(paint);
        }
        while (true) {
            List list2 = this.A0F;
            if (i2 >= list2.size()) {
                return;
            }
            C52432PnD c52432PnD = (C52432PnD) list2.get(i2);
            if (c52432PnD.A00 != null) {
                C60D c60d = c52432PnD.A00;
                if (c60d != null) {
                    Path path = this.A05;
                    path.reset();
                    List list3 = c52432PnD.A01;
                    int size = list3.size();
                    while (true) {
                        size--;
                        if (size < 0) {
                            break;
                        } else {
                            InterfaceC56115RwF.A00(matrix, path, list3, size);
                        }
                    }
                    float fA014 = AbstractC50930OhC.A01(c60d.A02) / 100.0f;
                    float fA015 = AbstractC50930OhC.A01(c60d.A00) / 100.0f;
                    float fA016 = AbstractC50930OhC.A01(c60d.A01) / 360.0f;
                    if (fA014 >= 0.01f || fA015 <= 0.99f) {
                        PathMeasure pathMeasure = this.A07;
                        pathMeasure.setPath(path, false);
                        float length = pathMeasure.getLength();
                        while (pathMeasure.nextContour()) {
                            length += pathMeasure.getLength();
                        }
                        float f3 = fA016 * length;
                        float f4 = (fA014 * length) + f3;
                        float fMin2 = Math.min((fA015 * length) + f3, (f4 + length) - 1.0f);
                        float f5 = 0.0f;
                        for (int iA05 = AnonymousClass001.A05(list3); iA05 >= 0; iA05--) {
                            Path path2 = this.A06;
                            path2.set(((InterfaceC56115RwF) list3.get(iA05)).B4p());
                            path2.transform(matrix);
                            pathMeasure.setPath(path2, false);
                            float length2 = pathMeasure.getLength();
                            if (fMin2 > length) {
                                float f6 = fMin2 - length;
                                if (f6 < f5 + length2 && f5 < f6) {
                                    f = f4 > length ? (f4 - length) / length2 : 0.0f;
                                    fMin = Math.min(f6 / length2, 1.0f);
                                } else if (f5 + length2 >= f4 && f5 <= fMin2) {
                                    if (f5 + length2 > fMin2 || f4 >= f5) {
                                        f = f4 < f5 ? 0.0f : (f4 - f5) / length2;
                                        fMin = fMin2 > f5 + length2 ? 1.0f : (fMin2 - f5) / length2;
                                    }
                                    canvas.drawPath(path2, paint);
                                }
                                AbstractC111935Mk.A03(path2, f, fMin, 0.0f);
                                canvas.drawPath(path2, paint);
                            }
                            f5 += length2;
                        }
                    } else {
                        canvas.drawPath(path, paint);
                    }
                }
            } else {
                Path path3 = this.A05;
                path3.reset();
                int size2 = c52432PnD.A01.size();
                while (true) {
                    size2--;
                    if (size2 < 0) {
                        break;
                    } else {
                        InterfaceC56115RwF.A00(matrix, path3, c52432PnD.A01, size2);
                    }
                }
                canvas.drawPath(path3, paint);
            }
            i2++;
        }
    }

    @Override // p000X.InterfaceC165237nb
    public void AcQ(Matrix matrix, RectF rectF, boolean z) {
        Path path = this.A05;
        path.reset();
        int i = 0;
        while (true) {
            List list = this.A0F;
            if (i >= list.size()) {
                RectF rectF2 = this.A0B;
                path.computeBounds(rectF2, false);
                float fA0D = ((C127705zx) this.A0E).A0D() / 2.0f;
                rectF2.set(rectF2.left - fA0D, rectF2.top - fA0D, rectF2.right + fA0D, rectF2.bottom + fA0D);
                rectF.set(rectF2);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            }
            C52432PnD c52432PnD = (C52432PnD) list.get(i);
            for (int i2 = 0; i2 < c52432PnD.A01.size(); i2++) {
                InterfaceC56115RwF.A00(matrix, path, c52432PnD.A01, i2);
            }
            i++;
        }
    }

    @Override // p000X.InterfaceC55614Rlb
    public void CdE() {
        this.A0C.invalidateSelf();
    }

    @Override // p000X.InterfaceC163447kT
    public void CsI(C127275z8 c127275z8, C127275z8 c127275z82, List list, int i) {
        C5NB.A02(this, c127275z8, c127275z82, list, i);
    }

    @Override // p000X.InterfaceC163437kS
    public void Cxo(List list, List list2) {
        C52432PnD c52432PnD = null;
        C60D c60d = null;
        for (int iA05 = AnonymousClass001.A05(list); iA05 >= 0; iA05--) {
            InterfaceC163437kS interfaceC163437kS = (InterfaceC163437kS) list.get(iA05);
            if ((interfaceC163437kS instanceof C60D) && ((C60D) interfaceC163437kS).A03 == C0RG.A01) {
                c60d = (C60D) interfaceC163437kS;
            }
        }
        if (c60d != null) {
            c60d.A04.add(this);
        }
        for (int iA052 = AnonymousClass001.A05(list2); iA052 >= 0; iA052--) {
            InterfaceC163437kS interfaceC163437kS2 = (InterfaceC163437kS) list2.get(iA052);
            if ((interfaceC163437kS2 instanceof C60D) && ((C60D) interfaceC163437kS2).A03 == C0RG.A01) {
                if (c52432PnD != null) {
                    this.A0F.add(c52432PnD);
                }
                C60D c60d2 = (C60D) interfaceC163437kS2;
                c52432PnD = new C52432PnD();
                c52432PnD.A01 = AnonymousClass001.A0t();
                c52432PnD.A00 = c60d2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c60d2.A04.add(this);
            } else if (interfaceC163437kS2 instanceof InterfaceC56115RwF) {
                if (c52432PnD == null) {
                    c52432PnD = new C52432PnD();
                    c52432PnD.A01 = AnonymousClass001.A0t();
                    c52432PnD.A00 = c60d;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                c52432PnD.A01.add(interfaceC163437kS2);
            }
        }
        if (c52432PnD != null) {
            this.A0F.add(c52432PnD);
        }
    }
}
