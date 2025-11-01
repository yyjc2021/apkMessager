package p000X;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.List;

/* loaded from: classes10.dex */
public final class R19 implements InterfaceC56115RwF, InterfaceC55614Rlb, InterfaceC165247nc {
    public Path A00;
    public RectF A01;
    public C5MC A02;
    public AnonymousClass607 A03;
    public AbstractC50930OhC A04;
    public AbstractC50930OhC A05;
    public AbstractC50930OhC A06;
    public AbstractC50930OhC A07;
    public String A08;
    public boolean A09;
    public boolean A0A;

    @Override // p000X.InterfaceC163447kT
    public void A7t(C50936OhI c50936OhI, Object obj) {
        AbstractC50930OhC abstractC50930OhC;
        if (obj == InterfaceC127285z9.A05) {
            abstractC50930OhC = this.A07;
        } else if (obj == InterfaceC127285z9.A04) {
            abstractC50930OhC = this.A05;
        } else if (obj != InterfaceC127285z9.A0C) {
            return;
        } else {
            abstractC50930OhC = this.A04;
        }
        abstractC50930OhC.A0C(c50936OhI);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c6  */
    @Override // p000X.InterfaceC56115RwF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Path B4p() {
        float fA0D;
        float fMin;
        boolean z = this.A0A;
        Path path = this.A00;
        if (!z) {
            path.reset();
            if (!this.A09) {
                PointF pointF = (PointF) this.A07.A06();
                float f = pointF.x / 2.0f;
                float f2 = pointF.y / 2.0f;
                AbstractC50930OhC abstractC50930OhC = this.A04;
                if (abstractC50930OhC == null) {
                    fA0D = 0.0f;
                } else {
                    fA0D = ((C127705zx) abstractC50930OhC).A0D();
                    if (fA0D == 0.0f) {
                    }
                    fMin = Math.min(f, f2);
                    if (fA0D > fMin) {
                        fA0D = fMin;
                    }
                    PointF pointF2 = (PointF) this.A05.A06();
                    path.moveTo(pointF2.x + f, (pointF2.y - f2) + fA0D);
                    path.lineTo(pointF2.x + f, (pointF2.y + f2) - fA0D);
                    if (fA0D > 0.0f) {
                        RectF rectF = this.A01;
                        float f3 = pointF2.x + f;
                        float f4 = fA0D * 2.0f;
                        float f5 = pointF2.y + f2;
                        rectF.set(f3 - f4, f5 - f4, f3, f5);
                        path.arcTo(rectF, 0.0f, 90.0f, false);
                    }
                    path.lineTo((pointF2.x - f) + fA0D, pointF2.y + f2);
                    if (fA0D > 0.0f) {
                        RectF rectF2 = this.A01;
                        float f6 = pointF2.x - f;
                        float f7 = pointF2.y + f2;
                        float f8 = fA0D * 2.0f;
                        rectF2.set(f6, f7 - f8, f8 + f6, f7);
                        path.arcTo(rectF2, 90.0f, 90.0f, false);
                    }
                    path.lineTo(pointF2.x - f, (pointF2.y - f2) + fA0D);
                    if (fA0D > 0.0f) {
                        RectF rectF3 = this.A01;
                        float f9 = pointF2.x - f;
                        float f10 = pointF2.y - f2;
                        float f11 = fA0D * 2.0f;
                        rectF3.set(f9, f10, f9 + f11, f11 + f10);
                        path.arcTo(rectF3, 180.0f, 90.0f, false);
                    }
                    path.lineTo((pointF2.x + f) - fA0D, pointF2.y - f2);
                    if (fA0D > 0.0f) {
                        RectF rectF4 = this.A01;
                        float f12 = pointF2.x + f;
                        float f13 = fA0D * 2.0f;
                        float f14 = pointF2.y - f2;
                        rectF4.set(f12 - f13, f14, f12, f14 + f13);
                        path.arcTo(rectF4, 270.0f, 90.0f, false);
                    }
                    path.close();
                    this.A03.A00(path);
                }
                AbstractC50930OhC abstractC50930OhC2 = this.A06;
                if (abstractC50930OhC2 != null) {
                    fA0D = Math.min(AbstractC50930OhC.A01(abstractC50930OhC2), Math.min(f, f2));
                }
                fMin = Math.min(f, f2);
                if (fA0D > fMin) {
                }
                PointF pointF22 = (PointF) this.A05.A06();
                path.moveTo(pointF22.x + f, (pointF22.y - f2) + fA0D);
                path.lineTo(pointF22.x + f, (pointF22.y + f2) - fA0D);
                if (fA0D > 0.0f) {
                }
                path.lineTo((pointF22.x - f) + fA0D, pointF22.y + f2);
                if (fA0D > 0.0f) {
                }
                path.lineTo(pointF22.x - f, (pointF22.y - f2) + fA0D);
                if (fA0D > 0.0f) {
                }
                path.lineTo((pointF22.x + f) - fA0D, pointF22.y - f2);
                if (fA0D > 0.0f) {
                }
                path.close();
                this.A03.A00(path);
            }
            this.A0A = true;
        }
        return path;
    }

    @Override // p000X.InterfaceC55614Rlb
    public void CdE() {
        this.A0A = false;
        this.A02.invalidateSelf();
    }

    @Override // p000X.InterfaceC163447kT
    public void CsI(C127275z8 c127275z8, C127275z8 c127275z82, List list, int i) {
        C5NB.A02(this, c127275z8, c127275z82, list, i);
    }

    @Override // p000X.InterfaceC163437kS
    public void Cxo(List list, List list2) {
        for (int i = 0; i < list.size(); i++) {
            InterfaceC163437kS interfaceC163437kS = (InterfaceC163437kS) list.get(i);
            if ((interfaceC163437kS instanceof C60D) && ((C60D) interfaceC163437kS).A03 == C0RG.A00) {
                C60D c60d = (C60D) interfaceC163437kS;
                this.A03.A00.add(c60d);
                c60d.A04.add(this);
            } else if (interfaceC163437kS instanceof C60E) {
                this.A06 = ((C60E) interfaceC163437kS).A01;
            }
        }
    }

    @Override // p000X.InterfaceC163437kS
    public String getName() {
        return this.A08;
    }
}
