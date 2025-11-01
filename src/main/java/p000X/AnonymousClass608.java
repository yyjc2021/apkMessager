package p000X;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.608, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass608 implements InterfaceC55614Rlb, InterfaceC165237nb, InterfaceC165247nc {
    public float A00;
    public AbstractC50930OhC A01;
    public AbstractC50930OhC A02;
    public R1B A03;
    public final Paint A04;
    public final Path A05;
    public final C5MC A06;
    public final AbstractC50930OhC A07;
    public final AbstractC50930OhC A08;
    public final AbstractC50929OhB A09;
    public final String A0A;
    public final List A0B;
    public final boolean A0C;

    public AnonymousClass608(C5MC c5mc, C5NO c5no, AbstractC50929OhB abstractC50929OhB) {
        C112075My c112075My;
        Path path = new Path();
        this.A05 = path;
        C127655zs c127655zs = new C127655zs(1);
        this.A04 = c127655zs;
        this.A0B = new ArrayList();
        this.A09 = abstractC50929OhB;
        this.A0A = c5no.A03;
        this.A0C = c5no.A05;
        this.A06 = c5mc;
        C52361Plz c52361PlzA06 = abstractC50929OhB.A06();
        if (c52361PlzA06 != null) {
            C127705zx c127705zx = new C127705zx(c52361PlzA06.A00.A00);
            this.A01 = c127705zx;
            c127705zx.A0B(this);
            abstractC50929OhB.A0A(this.A01);
        }
        QJw qJwA07 = abstractC50929OhB.A07();
        if (qJwA07 != null) {
            this.A03 = new R1B(this, abstractC50929OhB, qJwA07);
        }
        C5NN c5nn = c5no.A01;
        if (c5nn == null || (c112075My = c5no.A02) == null) {
            this.A07 = null;
            this.A08 = null;
            return;
        }
        int iIntValue = abstractC50929OhB.A0J.A0G.intValue();
        AnonymousClass609.A00(c127655zs, iIntValue != 2 ? iIntValue != 3 ? iIntValue != 4 ? iIntValue != 5 ? iIntValue != 16 ? null : C0RG.A04 : C0RG.A09 : C0RG.A08 : C0RG.A07 : C0RG.A06);
        path.setFillType(c5no.A00);
        C60B c60b = new C60B(c5nn.A00);
        this.A07 = c60b;
        c60b.A0B(this);
        abstractC50929OhB.A0A(c60b);
        AnonymousClass602 anonymousClass602 = new AnonymousClass602(c112075My.A00);
        this.A08 = anonymousClass602;
        anonymousClass602.A0B(this);
        abstractC50929OhB.A0A(anonymousClass602);
    }

    @Override // p000X.InterfaceC163447kT
    public void A7t(C50936OhI c50936OhI, Object obj) {
        R1B r1b;
        AbstractC50930OhC abstractC50930OhC;
        R1B r1b2;
        R1B r1b3;
        R1B r1b4;
        R1B r1b5;
        AbstractC50929OhB abstractC50929OhB;
        AbstractC50930OhC abstractC50930OhC2;
        if (obj == InterfaceC127285z9.A0a) {
            abstractC50930OhC = this.A07;
        } else {
            if (obj != InterfaceC127285z9.A0c) {
                if (obj == InterfaceC127285z9.A01) {
                    AbstractC50930OhC abstractC50930OhC3 = this.A02;
                    if (abstractC50930OhC3 != null) {
                        this.A09.A0K.remove(abstractC50930OhC3);
                    }
                    if (c50936OhI == null) {
                        this.A02 = null;
                        return;
                    }
                    AnonymousClass600 anonymousClass600 = new AnonymousClass600(c50936OhI, null);
                    this.A02 = anonymousClass600;
                    anonymousClass600.A0B(this);
                    abstractC50929OhB = this.A09;
                    abstractC50930OhC2 = this.A02;
                } else if (obj == InterfaceC127285z9.A0B) {
                    abstractC50930OhC = this.A01;
                    if (abstractC50930OhC == null) {
                        AnonymousClass600 anonymousClass6002 = new AnonymousClass600(c50936OhI, null);
                        this.A01 = anonymousClass6002;
                        anonymousClass6002.A0B(this);
                        abstractC50929OhB = this.A09;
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
            abstractC50930OhC = this.A08;
        }
        abstractC50930OhC.A0C(c50936OhI);
    }

    @Override // p000X.InterfaceC165237nb
    public void APP(Canvas canvas, Matrix matrix, int i) {
        BlurMaskFilter blurMaskFilter;
        if (this.A0C) {
            return;
        }
        C60B c60b = (C60B) this.A07;
        int iA00 = C60B.A00(c60b, c60b.A06.Ahg(), c60b.A04());
        Paint paint = this.A04;
        int i2 = 0;
        PointF pointF = C5NB.A00;
        paint.setColor((Math.max(0, Math.min(255, (int) ((((i / 255.0f) * ((Number) this.A08.A06()).intValue()) / 100.0f) * 255.0f))) << 24) | (iA00 & 16777215));
        AbstractC50930OhC abstractC50930OhC = this.A02;
        if (abstractC50930OhC != null) {
            paint.setColorFilter((ColorFilter) abstractC50930OhC.A06());
        }
        AbstractC50930OhC abstractC50930OhC2 = this.A01;
        if (abstractC50930OhC2 != null) {
            float fA00 = C18N.A00(abstractC50930OhC2.A06());
            if (fA00 == 0.0f) {
                blurMaskFilter = null;
            } else {
                if (fA00 != this.A00) {
                    AbstractC50929OhB abstractC50929OhB = this.A09;
                    if (abstractC50929OhB.A00 == fA00) {
                        blurMaskFilter = abstractC50929OhB.A01;
                    } else {
                        blurMaskFilter = new BlurMaskFilter(fA00 / 2.0f, BlurMaskFilter.Blur.NORMAL);
                        abstractC50929OhB.A01 = blurMaskFilter;
                        abstractC50929OhB.A00 = fA00;
                    }
                }
                this.A00 = fA00;
            }
            paint.setMaskFilter(blurMaskFilter);
            this.A00 = fA00;
        }
        R1B r1b = this.A03;
        if (r1b != null) {
            r1b.A00(paint);
        }
        Path path = this.A05;
        path.reset();
        while (true) {
            List list = this.A0B;
            if (i2 >= list.size()) {
                canvas.drawPath(path, paint);
                return;
            } else {
                path.addPath(((InterfaceC56115RwF) list.get(i2)).B4p(), matrix);
                i2++;
            }
        }
    }

    @Override // p000X.InterfaceC165237nb
    public void AcQ(Matrix matrix, RectF rectF, boolean z) {
        Path path = this.A05;
        path.reset();
        int i = 0;
        while (true) {
            List list = this.A0B;
            if (i >= list.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((InterfaceC56115RwF) list.get(i)).B4p(), matrix);
                i++;
            }
        }
    }

    @Override // p000X.InterfaceC55614Rlb
    public void CdE() {
        this.A06.invalidateSelf();
    }

    @Override // p000X.InterfaceC163447kT
    public void CsI(C127275z8 c127275z8, C127275z8 c127275z82, List list, int i) {
        C5NB.A02(this, c127275z8, c127275z82, list, i);
    }

    @Override // p000X.InterfaceC163437kS
    public void Cxo(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            Object obj = list2.get(i);
            if (obj instanceof InterfaceC56115RwF) {
                this.A0B.add(obj);
            }
        }
    }

    @Override // p000X.InterfaceC163437kS
    public String getName() {
        return this.A0A;
    }
}
