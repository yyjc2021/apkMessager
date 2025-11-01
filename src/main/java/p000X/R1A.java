package p000X;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* loaded from: classes10.dex */
public final class R1A implements InterfaceC56115RwF, InterfaceC55614Rlb, InterfaceC165247nc {
    public Path A00;
    public Path A01;
    public PathMeasure A02;
    public C5MC A03;
    public AnonymousClass607 A04;
    public AbstractC50930OhC A05;
    public AbstractC50930OhC A06;
    public AbstractC50930OhC A07;
    public AbstractC50930OhC A08;
    public AbstractC50930OhC A09;
    public AbstractC50930OhC A0A;
    public AbstractC50930OhC A0B;
    public Integer A0C;
    public String A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public float[] A0H;

    @Override // p000X.InterfaceC163447kT
    public void A7t(C50936OhI c50936OhI, Object obj) {
        AbstractC50930OhC abstractC50930OhC;
        if (obj == InterfaceC127285z9.A0L) {
            abstractC50930OhC = this.A09;
        } else if (obj == InterfaceC127285z9.A0M) {
            abstractC50930OhC = this.A0B;
        } else if (obj == InterfaceC127285z9.A04) {
            abstractC50930OhC = this.A0A;
        } else if (obj != InterfaceC127285z9.A0H || (abstractC50930OhC = this.A05) == null) {
            if (obj == InterfaceC127285z9.A0J) {
                abstractC50930OhC = this.A07;
            } else if (obj != InterfaceC127285z9.A0I || (abstractC50930OhC = this.A06) == null) {
                if (obj != InterfaceC127285z9.A0K) {
                    return;
                } else {
                    abstractC50930OhC = this.A08;
                }
            }
        }
        abstractC50930OhC.A0C(c50936OhI);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x01f0  */
    @Override // p000X.InterfaceC56115RwF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Path B4p() {
        float fCos;
        float fSin;
        Path path;
        double d;
        float f;
        float f2;
        boolean z = this.A0F;
        Path path2 = this.A01;
        if (!z) {
            path2.reset();
            if (!this.A0E) {
                int iIntValue = this.A0C.intValue();
                if (iIntValue != 0) {
                    if (iIntValue == 1) {
                        int iFloor = (int) Math.floor(AbstractC50930OhC.A01(this.A09));
                        double radians = Math.toRadians((this.A0B == null ? 0.0d : AbstractC50930OhC.A01(r0)) - 90.0d);
                        double d2 = iFloor;
                        float fA01 = AbstractC50930OhC.A01(this.A08) / 100.0f;
                        float fA012 = AbstractC50930OhC.A01(this.A07);
                        double d3 = fA012;
                        float fCos2 = (float) (d3 * Math.cos(radians));
                        float fSin2 = (float) (d3 * Math.sin(radians));
                        path = this.A01;
                        path.moveTo(fCos2, fSin2);
                        double d4 = (float) (6.283185307179586d / d2);
                        double d5 = radians + d4;
                        double dCeil = Math.ceil(d2);
                        int i = 0;
                        while (i < dCeil) {
                            float fCos3 = (float) (d3 * Math.cos(d5));
                            float fSin3 = (float) (d3 * Math.sin(d5));
                            if (fA01 != 0.0f) {
                                double dAtan2 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                                float fCos4 = (float) Math.cos(dAtan2);
                                float fSin4 = (float) Math.sin(dAtan2);
                                double dAtan22 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                                float f3 = fA012 * fA01 * 0.25f;
                                float f4 = f3 * fCos4;
                                float f5 = f3 * fSin4;
                                float fCos5 = f3 * ((float) Math.cos(dAtan22));
                                float fSin5 = f3 * ((float) Math.sin(dAtan22));
                                if (i == dCeil - 1.0d) {
                                    Path path3 = this.A00;
                                    path3.reset();
                                    path3.moveTo(fCos2, fSin2);
                                    float f6 = fCos2 - f4;
                                    float f7 = fSin2 - f5;
                                    float f8 = fCos3 + fCos5;
                                    float f9 = fSin3 + fSin5;
                                    path3.cubicTo(f6, f7, f8, f9, fCos3, fSin3);
                                    PathMeasure pathMeasure = this.A02;
                                    pathMeasure.setPath(path3, false);
                                    float length = pathMeasure.getLength() * 0.9999f;
                                    float[] fArr = this.A0H;
                                    pathMeasure.getPosTan(length, fArr, null);
                                    path.cubicTo(f6, f7, f8, f9, fArr[0], fArr[1]);
                                } else {
                                    path.cubicTo(fCos2 - f4, fSin2 - f5, fCos3 + fCos5, fSin3 + fSin5, fCos3, fSin3);
                                }
                            } else if (i != dCeil - 1.0d) {
                                path.lineTo(fCos3, fSin3);
                            } else {
                                i++;
                                fSin2 = fSin3;
                                fCos2 = fCos3;
                            }
                            d5 += d4;
                            i++;
                            fSin2 = fSin3;
                            fCos2 = fCos3;
                        }
                    }
                    path2.close();
                    this.A04.A00(path2);
                } else {
                    float fA013 = AbstractC50930OhC.A01(this.A09);
                    double radians2 = Math.toRadians((this.A0B == null ? 0.0d : AbstractC50930OhC.A01(r0)) - 90.0d);
                    double d6 = fA013;
                    float f10 = (float) (6.283185307179586d / d6);
                    if (this.A0G) {
                        f10 *= -1.0f;
                    }
                    float f11 = f10 / 2.0f;
                    float f12 = fA013 - ((int) fA013);
                    if (f12 != 0.0f) {
                        radians2 += (1.0f - f12) * f11;
                    }
                    float fA014 = AbstractC50930OhC.A01(this.A07);
                    float fA015 = AbstractC50930OhC.A01(this.A05);
                    AbstractC50930OhC abstractC50930OhC = this.A06;
                    float fA016 = abstractC50930OhC != null ? AbstractC50930OhC.A01(abstractC50930OhC) / 100.0f : 0.0f;
                    AbstractC50930OhC abstractC50930OhC2 = this.A08;
                    float fA017 = abstractC50930OhC2 != null ? AbstractC50930OhC.A01(abstractC50930OhC2) / 100.0f : 0.0f;
                    if (f12 != 0.0f) {
                        f = ((fA014 - fA015) * f12) + fA015;
                        double d7 = f;
                        fCos = (float) (d7 * Math.cos(radians2));
                        fSin = (float) (d7 * Math.sin(radians2));
                        path = this.A01;
                        path.moveTo(fCos, fSin);
                        d = radians2 + ((f10 * f12) / 2.0f);
                    } else {
                        double d8 = fA014;
                        fCos = (float) (d8 * Math.cos(radians2));
                        fSin = (float) (d8 * Math.sin(radians2));
                        path = this.A01;
                        path.moveTo(fCos, fSin);
                        d = radians2 + f11;
                        f = 0.0f;
                    }
                    double dCeil2 = Math.ceil(d6) * 2.0d;
                    int i2 = 0;
                    boolean z2 = false;
                    while (i2 < dCeil2) {
                        float f13 = fA015;
                        if (z2) {
                            f13 = fA014;
                        }
                        float f14 = (f == 0.0f || ((double) i2) != dCeil2 - 2.0d) ? f11 : (f10 * f12) / 2.0f;
                        if (f != 0.0f) {
                            f2 = f;
                            if (i2 != dCeil2 - 1.0d) {
                                f2 = f13;
                            }
                        }
                        double d9 = f2;
                        float fCos6 = (float) (d9 * Math.cos(d));
                        float fSin6 = (float) (d9 * Math.sin(d));
                        if (fA016 == 0.0f && fA017 == 0.0f) {
                            path.lineTo(fCos6, fSin6);
                        } else {
                            double dAtan23 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                            float fCos7 = (float) Math.cos(dAtan23);
                            float fSin7 = (float) Math.sin(dAtan23);
                            double dAtan24 = (float) (Math.atan2(fSin6, fCos6) - 1.5707963267948966d);
                            float fCos8 = (float) Math.cos(dAtan24);
                            float fSin8 = (float) Math.sin(dAtan24);
                            float f15 = fA017;
                            float f16 = fA016;
                            float f17 = fA014;
                            float f18 = fA015;
                            if (z2) {
                                f15 = f16;
                                f16 = fA017;
                                f17 = fA015;
                                f18 = fA014;
                            }
                            float f19 = f17 * f15 * 0.47829f;
                            float f20 = f19 * fCos7;
                            float f21 = f19 * fSin7;
                            float f22 = f18 * f16 * 0.47829f;
                            float f23 = f22 * fCos8;
                            float f24 = f22 * fSin8;
                            if (f12 != 0.0f) {
                                if (i2 == 0) {
                                    f20 *= f12;
                                    f21 *= f12;
                                } else if (i2 == dCeil2 - 1.0d) {
                                    f23 *= f12;
                                    f24 *= f12;
                                }
                            }
                            path.cubicTo(fCos - f20, fSin - f21, fCos6 + f23, fSin6 + f24, fCos6, fSin6);
                        }
                        d += f14;
                        z2 = !z2;
                        i2++;
                        fCos = fCos6;
                        fSin = fSin6;
                    }
                }
                PointF pointF = (PointF) this.A0A.A06();
                path.offset(pointF.x, pointF.y);
                path.close();
                path2.close();
                this.A04.A00(path2);
            }
            this.A0F = true;
        }
        return path2;
    }

    @Override // p000X.InterfaceC55614Rlb
    public void CdE() {
        this.A0F = false;
        this.A03.invalidateSelf();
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
                this.A04.A00.add(c60d);
                c60d.A04.add(this);
            }
        }
    }

    @Override // p000X.InterfaceC163437kS
    public String getName() {
        return this.A0D;
    }
}
