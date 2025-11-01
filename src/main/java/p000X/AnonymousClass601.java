package p000X;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.601 */
/* loaded from: classes4.dex */
public final class AnonymousClass601 extends AbstractC50930OhC {
    public Path A00;
    public Path A01;
    public List A02;
    public final Path A03;
    public final C5NH A04;

    public AnonymousClass601(List list) {
        super(list);
        this.A04 = new C5NH();
        this.A03 = new Path();
    }

    public static int A00(int i, int i2) {
        int i3 = i / i2;
        return ((i ^ i2) >= 0 || i2 * i3 == i) ? i3 : i3 - 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x003a  */
    @Override // p000X.AbstractC50930OhC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object A07(C112065Mx c112065Mx, float f) {
        boolean z;
        PointF pointF;
        PointF pointF2;
        C5NG c5ng;
        float f2;
        float f3;
        PointF pointF3;
        PointF pointF4;
        C5NH c5nh = (C5NH) c112065Mx.A0E;
        C5NH c5nh2 = (C5NH) c112065Mx.A07;
        C5NH c5nh3 = this.A04;
        C5NH c5nh4 = c5nh2;
        if (c5nh2 == null) {
            c5nh4 = c5nh;
        }
        if (c5nh3.A00 == null) {
            c5nh3.A00 = new PointF();
        }
        if (!c5nh.A01) {
            z = c5nh4.A01;
        }
        c5nh3.A01 = z;
        List list = c5nh.A02;
        int size = list.size();
        List list2 = c5nh4.A02;
        if (size != list2.size()) {
            QSc.A00(AbstractC10760Rg.A0C(list.size(), list2.size(), "Curves must have the same number of control points. Shape 1: ", "\tShape 2: "));
        }
        int iMin = Math.min(list.size(), list2.size());
        List list3 = c5nh3.A02;
        int size2 = list3.size();
        int size3 = list3.size();
        if (size2 < iMin) {
            while (size3 < iMin) {
                list3.add(new C5NG());
                size3++;
            }
        } else if (size3 > iMin) {
            for (int size4 = list3.size() - 1; size4 >= iMin; size4--) {
                list3.remove(list3.size() - 1);
            }
        }
        PointF pointF5 = c5nh.A00;
        PointF pointF6 = c5nh4.A00;
        float f4 = pointF5.x;
        float f5 = pointF6.x;
        PointF pointF7 = C5NB.A00;
        float f6 = f4 + (f * (f5 - f4));
        float f7 = pointF5.y;
        float f8 = f7 + (f * (pointF6.y - f7));
        PointF pointF8 = c5nh3.A00;
        if (pointF8 == null) {
            pointF8 = new PointF();
            c5nh3.A00 = pointF8;
        }
        pointF8.set(f6, f8);
        for (int size5 = list3.size() - 1; size5 >= 0; size5--) {
            C5NG c5ng2 = (C5NG) list.get(size5);
            C5NG c5ng3 = (C5NG) list2.get(size5);
            PointF pointF9 = c5ng2.A00;
            PointF pointF10 = c5ng2.A01;
            PointF pointF11 = c5ng2.A02;
            PointF pointF12 = c5ng3.A00;
            PointF pointF13 = c5ng3.A01;
            PointF pointF14 = c5ng3.A02;
            C5NG c5ng4 = (C5NG) list3.get(size5);
            float f9 = pointF9.x;
            float f10 = f9 + (f * (pointF12.x - f9));
            float f11 = pointF9.y;
            c5ng4.A00.set(f10, f11 + (f * (pointF12.y - f11)));
            C5NG c5ng5 = (C5NG) list3.get(size5);
            float f12 = pointF10.x;
            float f13 = f12 + (f * (pointF13.x - f12));
            float f14 = pointF10.y;
            c5ng5.A01.set(f13, f14 + (f * (pointF13.y - f14)));
            C5NG c5ng6 = (C5NG) list3.get(size5);
            float f15 = pointF11.x;
            float f16 = f15 + (f * (pointF14.x - f15));
            float f17 = pointF11.y;
            c5ng6.A02.set(f16, f17 + (f * (pointF14.y - f17)));
        }
        List list4 = this.A02;
        if (list4 != null) {
            int size6 = list4.size();
            while (true) {
                size6--;
                if (size6 < 0) {
                    break;
                }
                C60E c60e = (C60E) this.A02.get(size6);
                List list5 = c5nh3.A02;
                if (list5.size() > 2) {
                    float fA00 = C18N.A00(c60e.A01.A06());
                    if (fA00 != 0.0f) {
                        boolean z2 = c5nh3.A01;
                        int size7 = list5.size() - 1;
                        int i = 0;
                        int i2 = 0;
                        while (size7 >= 0) {
                            C5NG c5ng7 = (C5NG) list5.get(size7);
                            int i3 = size7 - 1;
                            int size8 = list5.size();
                            C5NG c5ng8 = (C5NG) list5.get(i3 - (A00(i3, size8) * size8));
                            if (size7 != 0 || z2) {
                                pointF3 = c5ng8.A02;
                                pointF4 = pointF3;
                                if (size7 != 0 || z2) {
                                    pointF3 = c5ng8.A01;
                                }
                            } else {
                                pointF3 = c5nh3.A00;
                                pointF4 = pointF3;
                            }
                            i2 = (pointF3.equals(pointF4) && c5ng7.A00.equals(pointF4) && !(!c5nh3.A01 && (size7 == 0 || size7 == list5.size() - 1))) ? i2 + 2 : i2 + 1;
                            size7--;
                        }
                        C5NH c5nh5 = c60e.A02;
                        if (c5nh5 == null || c5nh5.A02.size() != i2) {
                            ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
                            for (int i4 = 0; i4 < i2; i4++) {
                                arrayListA0u.add(new C5NG());
                            }
                            c60e.A02 = new C5NH(new PointF(0.0f, 0.0f), arrayListA0u, false);
                        }
                        C5NH c5nh6 = c60e.A02;
                        c5nh6.A01 = z2;
                        PointF pointF15 = c5nh3.A00;
                        float f18 = pointF15.x;
                        float f19 = pointF15.y;
                        PointF pointF16 = c5nh6.A00;
                        if (pointF16 == null) {
                            pointF16 = new PointF();
                            c5nh6.A00 = pointF16;
                        }
                        pointF16.set(f18, f19);
                        List list6 = c5nh6.A02;
                        boolean z3 = c5nh3.A01;
                        int i5 = 0;
                        while (i < list5.size()) {
                            C5NG c5ng9 = (C5NG) list5.get(i);
                            int i6 = i - 1;
                            int size9 = list5.size();
                            C5NG c5ng10 = (C5NG) list5.get(i6 - (A00(i6, size9) * size9));
                            int i7 = i - 2;
                            int size10 = list5.size();
                            C5NG c5ng11 = (C5NG) list5.get(i7 - (A00(i7, size10) * size10));
                            if (i != 0 || z3) {
                                pointF = c5ng10.A02;
                                pointF2 = pointF;
                                if (i != 0 || z3) {
                                    pointF = c5ng10.A01;
                                }
                            } else {
                                pointF = c5nh3.A00;
                                pointF2 = pointF;
                            }
                            PointF pointF17 = c5ng9.A00;
                            PointF pointF18 = c5ng11.A02;
                            PointF pointF19 = c5ng9.A02;
                            boolean z4 = !c5nh3.A01 && (i == 0 || i == AnonymousClass001.A05(list5));
                            if (pointF.equals(pointF2) && pointF17.equals(pointF2) && !z4) {
                                float f20 = pointF2.x;
                                float f21 = pointF18.x;
                                float f22 = pointF2.y;
                                float f23 = pointF18.y;
                                float f24 = pointF19.x - f20;
                                float f25 = pointF19.y - f22;
                                float fHypot = (float) Math.hypot(f20 - f21, f22 - f23);
                                float fHypot2 = (float) Math.hypot(f24, f25);
                                float fMin = Math.min(fA00 / fHypot, 0.5f);
                                float fMin2 = Math.min(fA00 / fHypot2, 0.5f);
                                float f26 = f20 + ((f21 - f20) * fMin);
                                float f27 = ((f23 - f22) * fMin) + f22;
                                f2 = f20 + (f24 * fMin2);
                                f3 = f22 + (f25 * fMin2);
                                float f28 = f26 - ((f26 - f20) * 0.5519f);
                                float f29 = f27 - ((f27 - f22) * 0.5519f);
                                float f30 = f2 - ((f2 - f20) * 0.5519f);
                                float f31 = f3 - ((f3 - f22) * 0.5519f);
                                int i8 = i5 - 1;
                                int size11 = list6.size();
                                C5NG c5ng12 = (C5NG) list6.get(i8 - (A00(i8, size11) * size11));
                                C5NG c5ng13 = (C5NG) list6.get(i5);
                                c5ng12.A01.set(f26, f27);
                                c5ng12.A02.set(f26, f27);
                                if (i == 0) {
                                    PointF pointF20 = c5nh6.A00;
                                    if (pointF20 == null) {
                                        pointF20 = new PointF();
                                        c5nh6.A00 = pointF20;
                                    }
                                    pointF20.set(f26, f27);
                                }
                                c5ng13.A00.set(f28, f29);
                                i5++;
                                c5ng = (C5NG) list6.get(i5);
                                c5ng13.A01.set(f30, f31);
                                c5ng13.A02.set(f2, f3);
                            } else {
                                int i9 = i5 - 1;
                                int size12 = list6.size();
                                C5NG c5ng14 = (C5NG) list6.get(i9 - (A00(i9, size12) * size12));
                                c5ng = (C5NG) list6.get(i5);
                                PointF pointF21 = c5ng10.A01;
                                c5ng14.A01.set(pointF21.x, pointF21.y);
                                PointF pointF22 = c5ng10.A02;
                                c5ng14.A02.set(pointF22.x, pointF22.y);
                                PointF pointF23 = c5ng9.A00;
                                f2 = pointF23.x;
                                f3 = pointF23.y;
                            }
                            c5ng.A00.set(f2, f3);
                            i5++;
                            i++;
                        }
                        c5nh3 = c5nh6;
                    }
                }
            }
        }
        Path path = this.A03;
        C5NB.A01(path, c5nh3);
        if (super.A02 == null) {
            return path;
        }
        if (this.A01 == null) {
            this.A01 = new Path();
            this.A00 = new Path();
        }
        C5NB.A01(this.A01, c5nh);
        if (c5nh2 != null) {
            C5NB.A01(this.A00, c5nh2);
        }
        C50936OhI c50936OhI = super.A02;
        float f32 = c112065Mx.A0A;
        float fFloatValue = c112065Mx.A06.floatValue();
        Path path2 = this.A01;
        return c50936OhI.A01(path2, c5nh2 == null ? path2 : this.A00, f32, fFloatValue, f, A05(), super.A01);
    }
}
