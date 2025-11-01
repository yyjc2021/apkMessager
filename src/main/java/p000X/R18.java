package p000X;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;

/* loaded from: classes10.dex */
public final class R18 implements InterfaceC56115RwF, InterfaceC55614Rlb, InterfaceC165247nc {
    public Path A00;
    public C5MC A01;
    public AnonymousClass607 A02;
    public AbstractC50930OhC A03;
    public AbstractC50930OhC A04;
    public R1E A05;
    public String A06;
    public boolean A07;

    @Override // p000X.InterfaceC163447kT
    public void A7t(C50936OhI c50936OhI, Object obj) {
        AbstractC50930OhC abstractC50930OhC;
        if (obj == InterfaceC127285z9.A03) {
            abstractC50930OhC = this.A04;
        } else if (obj != InterfaceC127285z9.A04) {
            return;
        } else {
            abstractC50930OhC = this.A03;
        }
        abstractC50930OhC.A0C(c50936OhI);
    }

    @Override // p000X.InterfaceC56115RwF
    public Path B4p() {
        Path path;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z = this.A07;
        Path path2 = this.A00;
        if (!z) {
            path2.reset();
            R1E r1e = this.A05;
            if (!r1e.A03) {
                PointF pointF = (PointF) this.A04.A06();
                float f6 = pointF.x / 2.0f;
                float f7 = pointF.y / 2.0f;
                float f8 = f6 * 0.55228f;
                float f9 = 0.55228f * f7;
                path2.reset();
                float f10 = -f7;
                if (r1e.A04) {
                    path2.moveTo(0.0f, f10);
                    float f11 = 0.0f - f8;
                    float f12 = -f6;
                    float f13 = 0.0f - f9;
                    path2.cubicTo(f11, f10, f12, f13, f12, 0.0f);
                    float f14 = f9 + 0.0f;
                    path = path2;
                    f5 = 0.0f;
                    path.cubicTo(f12, f14, f11, f7, 0.0f, f7);
                    float f15 = f8 + 0.0f;
                    path2.cubicTo(f15, f7, f6, f14, f6, 0.0f);
                    f = f6;
                    f2 = f13;
                    f3 = f15;
                    f4 = f10;
                } else {
                    path2.moveTo(0.0f, f10);
                    float f16 = f8 + 0.0f;
                    float f17 = 0.0f - f9;
                    path2.cubicTo(f16, f10, f6, f17, f6, 0.0f);
                    float f18 = f9 + 0.0f;
                    path = path2;
                    path.cubicTo(f6, f18, f16, f7, 0.0f, f7);
                    float f19 = 0.0f - f8;
                    float f20 = -f6;
                    path2.cubicTo(f19, f7, f20, f18, f20, 0.0f);
                    f = f20;
                    f2 = f17;
                    f3 = f19;
                    f4 = f10;
                    f5 = 0.0f;
                }
                path.cubicTo(f, f2, f3, f4, f5, f10);
                PointF pointF2 = (PointF) this.A03.A06();
                path2.offset(pointF2.x, pointF2.y);
                path2.close();
                this.A02.A00(path2);
            }
            this.A07 = true;
        }
        return path2;
    }

    @Override // p000X.InterfaceC55614Rlb
    public void CdE() {
        this.A07 = false;
        this.A01.invalidateSelf();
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
                this.A02.A00.add(c60d);
                c60d.A04.add(this);
            }
        }
    }

    @Override // p000X.InterfaceC163437kS
    public String getName() {
        return this.A06;
    }
}
