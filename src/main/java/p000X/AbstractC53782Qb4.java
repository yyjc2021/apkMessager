package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.location.Location;
import com.facebook.android.maps.StaticMapView$StaticMapOptions;
import com.facebook.android.maps.model.CameraPosition;
import com.facebook.android.maps.model.LatLng;
import com.facebook.messaging.livelocation.xma.LiveLocationActiveXMAView;
import java.util.Comparator;

/* renamed from: X.Qb4 */
/* loaded from: classes10.dex */
public abstract class AbstractC53782Qb4 {
    public static int A0D;
    public static final Comparator A0E = new C50913Ogt(8);
    public double A00;
    public double A01;
    public float A02;
    public final float A05;
    public final int A06;
    public final Context A07;
    public final R1V A08;
    public final int A0A;
    public final C53938QjL A0B;
    public final float[] A0C = new float[2];
    public boolean A04 = true;
    public int A03 = 1;
    public final C53550QNp A09 = new C53550QNp();

    public AbstractC53782Qb4(R1V r1v) {
        int i = A0D;
        A0D = i + 1;
        this.A06 = i;
        this.A08 = r1v;
        this.A0B = r1v.A0F;
        Context context = r1v.A0E.getContext();
        this.A07 = context;
        this.A05 = AbstractC36438HSt.A05(context);
        this.A0A = r1v.A04;
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x0100, code lost:
    
        if (r13 <= (r1 + r2)) goto L129;
     */
    /* JADX WARN: Removed duplicated region for block: B:131:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x018a  */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A02(float f, float f2) {
        if (this instanceof C51616OwM) {
            C51616OwM c51616OwM = (C51616OwM) this;
            if (c51616OwM.A0Q) {
                Matrix matrix = C51616OwM.A0Y;
                matrix.setRotate(c51616OwM.A08);
                float[] fArr = c51616OwM.A0U;
                fArr[0] = c51616OwM.A02 - c51616OwM.A05;
                fArr[1] = c51616OwM.A0A - c51616OwM.A09;
                matrix.mapPoints(fArr);
                float f3 = fArr[0] + c51616OwM.A0C;
                fArr[0] = f3;
                float f4 = fArr[1] + (c51616OwM.A0D - c51616OwM.A04);
                fArr[1] = f4;
                int i = c51616OwM.A0G;
                float f5 = c51616OwM.A0F;
                float f6 = f4 - f5;
                float f7 = i / 2;
                float f8 = f3 - f7;
                float f9 = f3 + f7;
                float f10 = c51616OwM.A06;
                if (f5 <= f10) {
                    float f11 = c51616OwM.A0B;
                    f6 -= f11;
                    f4 -= f11;
                }
                if (i <= f10) {
                    float f12 = c51616OwM.A03;
                    f8 -= f12;
                    f9 += f12;
                }
                if (f < f8 || f > f9 || f2 < f6 || f2 > f4) {
                    c51616OwM.A0O = false;
                    if (!C51616OwM.A01(c51616OwM)) {
                        return 0;
                    }
                    long jNanoTime = System.nanoTime();
                    try {
                        float[] fArr2 = c51616OwM.A0U;
                        fArr2[0] = f;
                        fArr2[1] = f2;
                        float f13 = -c51616OwM.A08;
                        Matrix matrix2 = C51616OwM.A0Y;
                        matrix2.setRotate(f13, c51616OwM.A0C, c51616OwM.A0D);
                        matrix2.mapPoints(fArr2);
                        float f14 = fArr2[0];
                        float f15 = c51616OwM.A0C;
                        float f16 = f15 - c51616OwM.A05;
                        if (f14 >= f16 && f14 <= c51616OwM.A07 + f15) {
                            float f17 = fArr2[1];
                            float f18 = c51616OwM.A0D;
                            if (f17 >= f18 - c51616OwM.A09 && f17 <= f18 + c51616OwM.A01) {
                            }
                        }
                        float f19 = c51616OwM.A03;
                        if (f14 >= f16 - f19 && f14 <= f15 + c51616OwM.A07 + f19) {
                            float f20 = fArr2[1];
                            float f21 = c51616OwM.A0D;
                            float f22 = f21 - c51616OwM.A09;
                            float f23 = c51616OwM.A0B;
                            if (f20 >= f22 - f23) {
                                if (f20 <= f21 + c51616OwM.A01 + f23) {
                                    return 1;
                                }
                            }
                        }
                        return 0;
                    } finally {
                        AbstractC50864Ofz.A1N(C53996QlE.A0N, jNanoTime);
                    }
                }
                c51616OwM.A0O = true;
            }
        } else {
            if (this instanceof C51618OwO) {
                C51618OwO c51618OwO = (C51618OwO) this;
                float f24 = c51618OwO.A02;
                float f25 = c51618OwO.A03;
                float f26 = f24 - f25;
                ?? r3 = 1;
                if (f >= f26 && f <= f24) {
                    float f27 = c51618OwO.A04;
                    if (f2 >= f27 && f2 <= f27 + f25) {
                        c51618OwO.A0C = true;
                    }
                }
                float f28 = c51618OwO.A01;
                if (f < f26 - f28 || f > f24 + f28) {
                    r3 = 0;
                } else {
                    float f29 = c51618OwO.A04;
                    if (f2 < f29 - f28 || f2 > f29 + f25 + f28) {
                    }
                }
                c51618OwO.A0C = r3;
                return r3;
            }
            if (this instanceof C51614OwK) {
                C51614OwK c51614OwK = (C51614OwK) this;
                float f30 = c51614OwK.A01;
                float f31 = c51614OwK.A03;
                if (f >= f30 - f31 && f <= f30 + f31) {
                    float f32 = c51614OwK.A02;
                    if (f2 >= f32 - f31) {
                    }
                }
                float f33 = c51614OwK.A06;
                if (f < f30 - f33 || f > f30 + f33) {
                    return 0;
                }
                float f34 = c51614OwK.A02;
                return (f2 < f34 - f33 || f2 > f34 + f33) ? 0 : 1;
            }
            if (!(this instanceof C51617OwN)) {
                return 0;
            }
            C51617OwN c51617OwN = (C51617OwN) this;
            if (!c51617OwN.A04.contains(f, f2)) {
                return AnonymousClass001.A1N(c51617OwN.A05.contains(f, f2) ? 1 : 0) ? 1 : 0;
            }
        }
        return 2;
    }

    public void A03() {
        this.A08.A0E.invalidate();
    }

    public void A04() {
        float f;
        float f2;
        float height;
        float f3;
        if (this instanceof C51614OwK) {
            C51614OwK c51614OwK = (C51614OwK) this;
            float f4 = c51614OwK.A05;
            R1V r1v = ((AbstractC53782Qb4) c51614OwK).A08;
            float f5 = f4 + r1v.A06;
            float f6 = c51614OwK.A03;
            c51614OwK.A01 = f5 + f6;
            c51614OwK.A02 = f4 + r1v.A08 + f6;
            return;
        }
        if (this instanceof C51617OwN) {
            C51617OwN c51617OwN = (C51617OwN) this;
            AbstractC51389OsH abstractC51389OsH = ((AbstractC53782Qb4) c51617OwN).A08.A0E;
            Rect rect = c51617OwN.A03;
            Drawable drawable = c51617OwN.A06;
            rect.set(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            int iIntValue = c51617OwN.A08.intValue();
            if (iIntValue == 0) {
                f = c51617OwN.A01;
                f2 = r4.A06 + f;
            } else {
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        float width = abstractC51389OsH.getWidth() - rect.width();
                        f3 = c51617OwN.A01;
                        f2 = (width - f3) - r4.A07;
                    } else {
                        f3 = c51617OwN.A01;
                        f2 = f3 + r4.A06;
                    }
                    height = ((abstractC51389OsH.getHeight() - rect.height()) - f3) - r4.A05;
                    RectF rectF = c51617OwN.A04;
                    rectF.set(rect);
                    rectF.offsetTo(f2, height);
                    rect.offsetTo((int) f2, (int) height);
                    float fCenterX = rectF.centerX();
                    float fCenterY = rectF.centerY();
                    RectF rectF2 = c51617OwN.A05;
                    float f7 = c51617OwN.A00;
                    rectF2.set(fCenterX - f7, fCenterY - f7, fCenterX + f7, fCenterY + f7);
                }
                float width2 = abstractC51389OsH.getWidth() - rect.width();
                f = c51617OwN.A01;
                f2 = (width2 - f) - r4.A07;
            }
            height = f + r4.A08;
            RectF rectF3 = c51617OwN.A04;
            rectF3.set(rect);
            rectF3.offsetTo(f2, height);
            rect.offsetTo((int) f2, (int) height);
            float fCenterX2 = rectF3.centerX();
            float fCenterY2 = rectF3.centerY();
            RectF rectF22 = c51617OwN.A05;
            float f72 = c51617OwN.A00;
            rectF22.set(fCenterX2 - f72, fCenterY2 - f72, fCenterX2 + f72, fCenterY2 + f72);
        }
    }

    public void A05(boolean z) {
        this.A04 = z;
        A03();
    }

    public boolean A06() throws Resources.NotFoundException {
        R1V r1v;
        C53560QOb c53560QOb;
        R1V r1v2;
        QHX qhx;
        if (this instanceof C51616OwM) {
            C51616OwM c51616OwM = (C51616OwM) this;
            R1V r1v3 = ((AbstractC53782Qb4) c51616OwM).A08;
            r1v3.A0E.A0a.Cv4("marker_click");
            if (!c51616OwM.A0O || (r1v2 = c51616OwM.A0I) == null || (qhx = r1v2.A0S) == null) {
                R1V r1v4 = c51616OwM.A0I;
                if (r1v4 != null) {
                    QHW qhw = r1v4.A0R;
                    if (qhw != null && qhw.A01.CDl(C54416R4y.A01(c51616OwM, qhw.A00))) {
                        return true;
                    }
                    c51616OwM.A0A();
                    LatLng latLng = c51616OwM.A0J;
                    C53560QOb c53560QOb2 = new C53560QOb();
                    c53560QOb2.A08 = latLng;
                    r1v3.A07(c53560QOb2, null, 500);
                    return true;
                }
            } else {
                C40726JPv c40726JPv = qhx.A01;
                C54416R4y.A01(c51616OwM, qhx.A00);
                LiveLocationActiveXMAView.A02(c40726JPv.A01);
            }
            return true;
        }
        if (this instanceof C51618OwO) {
            r1v = this.A08;
            r1v.A0E.A0a.Cv4("my_location_button_click");
            Location location = r1v.A0L.A01;
            if (location == null) {
                return true;
            }
            LatLng latLng2 = new LatLng(location.getLatitude(), location.getLongitude());
            c53560QOb = new C53560QOb();
            c53560QOb.A08 = latLng2;
            c53560QOb.A03 = 15.0f;
        } else {
            if (!(this instanceof C51614OwK)) {
                if (!(this instanceof C51617OwN)) {
                    return false;
                }
                C51617OwN c51617OwN = (C51617OwN) this;
                R1V r1v5 = ((AbstractC53782Qb4) c51617OwN).A08;
                CameraPosition cameraPositionA02 = r1v5.A02();
                AbstractC51389OsH abstractC51389OsH = r1v5.A0E;
                C41761Jn6 c41761Jn6 = c51617OwN.A07;
                Context context = ((AbstractC53782Qb4) c51617OwN).A07;
                int width = abstractC51389OsH.getWidth();
                int height = abstractC51389OsH.getHeight();
                Resources resources = r1v5.A09.getResources();
                String str = AbstractC85703yw.A05;
                StaticMapView$StaticMapOptions staticMapView$StaticMapOptions = new StaticMapView$StaticMapOptions(abstractC51389OsH.A0U.A06);
                staticMapView$StaticMapOptions.A04 = "InfoButtonDrawable.java";
                staticMapView$StaticMapOptions.A01(cameraPositionA02.A03);
                staticMapView$StaticMapOptions.A0B = String.valueOf((int) cameraPositionA02.A02);
                c41761Jn6.A01(context, AbstractC37308Hn4.A00(resources, staticMapView$StaticMapOptions, str, width, height), r1v5.A0I.A03);
                return true;
            }
            r1v = this.A08;
            c53560QOb = new C53560QOb();
            c53560QOb.A00 = 0.0f;
        }
        r1v.A07(c53560QOb, null, 1500);
        return true;
    }

    public boolean A07(C53550QNp c53550QNp, float[] fArr) {
        C53938QjL c53938QjL = this.A0B;
        C53550QNp c53550QNp2 = this.A09;
        c53938QjL.A06(c53550QNp2);
        if (c53550QNp.A00 >= c53550QNp2.A03 && c53550QNp.A03 <= c53550QNp2.A00) {
            fArr[0] = (int) Math.ceil(c53550QNp2.A01 - c53550QNp.A02);
            float fFloor = (int) Math.floor(c53550QNp2.A02 - c53550QNp.A01);
            fArr[1] = fFloor;
            if (fArr[0] <= fFloor) {
                return true;
            }
        }
        return false;
    }

    public abstract void A08(Canvas canvas);
}
