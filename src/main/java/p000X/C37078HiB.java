package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.HiB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37078HiB extends Drawable {
    public Context A00;
    public Paint A01;
    public Paint A02;
    public Path A03;
    public Drawable A04;
    public J96 A05;
    public Rect A06;

    public static C03R A00(Object obj, Object obj2, Object obj3, Object obj4) {
        return new C03R(new C03R(obj, obj2), new C03R(obj3, obj4));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Paint paint = this.A02;
        if (paint != null) {
            canvas.drawPath(this.A03, paint);
        }
        Drawable drawable = this.A04;
        if (drawable != null) {
            Path path = this.A03;
            int iSave = canvas.save();
            canvas.clipPath(path);
            try {
                drawable.draw(canvas);
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
        Paint paint2 = this.A01;
        if (paint2 != null) {
            canvas.drawPath(this.A03, paint2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int getOpacity() {
        boolean z;
        boolean z2;
        JAV jav = this.A05.A00;
        if (jav.A00 != 0.0f) {
            z = jav.A02 != 0;
        }
        if (z) {
            z2 = Color.alpha(jav.A02) == 255;
        }
        Drawable drawable = jav.A03;
        return (z2 && (drawable != null && drawable.getOpacity() == -1)) ? -1 : -3;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0246  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onBoundsChange(Rect rect) {
        Object obj;
        Path pathA0W;
        float f;
        RectF rectF;
        Matrix matrixA0T;
        RectF rectF2;
        RectF rectF3;
        EnumC39895Iwe enumC39895Iwe;
        EnumC39895Iwe enumC39895Iwe2;
        boolean z;
        int iOrdinal;
        RectF rectF4;
        C03R c03r;
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        if (C24750yX.areEqual(this.A06, rect)) {
            return;
        }
        this.A06 = rect;
        J96 j96 = this.A05;
        Path path = this.A03;
        JAV jav = j96.A00;
        float f2 = jav.A01;
        CZA cza = j96.A01;
        RectF rectF5 = cza.A01;
        EnumC39880IwP enumC39880IwP = cza.A04;
        EnumC39895Iwe enumC39895Iwe3 = cza.A03;
        int iA04 = AbstractC93754aD.A04(rectF5, enumC39880IwP, 1);
        C24750yX.A0G(enumC39895Iwe3, 3);
        Path pathA0W2 = AbstractC36435HSq.A0W();
        EnumC39880IwP enumC39880IwP2 = EnumC39880IwP.A05;
        EnumC39895Iwe enumC39895Iwe4 = EnumC39895Iwe.A03;
        C03R c03rA17 = C18N.A17(C18N.A17(enumC39880IwP2, enumC39895Iwe4), C18N.A17(6, 7));
        EnumC39895Iwe enumC39895Iwe5 = EnumC39895Iwe.A04;
        C03R c03rA172 = C18N.A17(C18N.A17(enumC39880IwP2, enumC39895Iwe5), C18N.A17(4, 5));
        EnumC39880IwP enumC39880IwP3 = EnumC39880IwP.A04;
        EnumC39895Iwe enumC39895Iwe6 = EnumC39895Iwe.A05;
        C03R c03rA00 = A00(enumC39880IwP3, enumC39895Iwe6, 0, 1);
        Integer numValueOf = Integer.valueOf(iA04);
        EnumC39895Iwe enumC39895Iwe7 = EnumC39895Iwe.A02;
        C03R c03rA002 = A00(enumC39880IwP3, enumC39895Iwe7, 6, 7);
        EnumC39880IwP enumC39880IwP4 = EnumC39880IwP.A02;
        C03R c03rA003 = A00(enumC39880IwP4, enumC39895Iwe4, 0, 1);
        C03R c03rA004 = A00(enumC39880IwP4, enumC39895Iwe5, numValueOf, 3);
        EnumC39880IwP enumC39880IwP5 = EnumC39880IwP.A03;
        HashMap mapA03 = C05A.A03(c03rA17, c03rA172, c03rA00, c03rA002, c03rA003, c03rA004, A00(enumC39880IwP5, enumC39895Iwe6, numValueOf, 3), A00(enumC39880IwP5, enumC39895Iwe7, 4, 5));
        float[] fArr = new float[8];
        AbstractC22353AkE.A1W(fArr, f2, 0, 1, iA04);
        AbstractC22353AkE.A1W(fArr, f2, 3, 4, 5);
        fArr[6] = f2;
        fArr[7] = f2;
        int iOrdinal2 = enumC39895Iwe3.ordinal();
        if (iOrdinal2 != iA04 && iOrdinal2 != 3 && (c03r = (C03R) mapA03.get(C18N.A17(enumC39880IwP, enumC39895Iwe3))) != null) {
            int iA042 = AbstractC22357AkI.A04(c03r);
            int iA043 = AbstractC22356AkH.A04(c03r);
            fArr[iA042] = 0.0f;
            fArr[iA043] = 0.0f;
        }
        pathA0W2.addRoundRect(rectF5, fArr, Path.Direction.CCW);
        path.set(pathA0W2);
        Context context = this.A00;
        RectF rectF6 = cza.A00;
        Integer num = jav.A05;
        C24750yX.A0G(context, 0);
        C24750yX.A0G(rectF6, 1);
        int iA0E = AbstractC36436HSr.A0E(num, iA04);
        if (iA0E != iA04) {
            if (iA0E == 0) {
                C37639HuE c37639HuE = new C37639HuE();
                c37639HuE.A00 = context;
                c37639HuE.A01 = rectF6;
                c37639HuE.A02 = enumC39880IwP;
                obj = c37639HuE;
            } else {
                if (iA0E != 1) {
                    throw C18N.A16();
                }
                C37640HuF c37640HuF = new C37640HuF();
                c37640HuF.A00 = context;
                c37640HuF.A01 = rectF6;
                c37640HuF.A02 = enumC39895Iwe3;
                c37640HuF.A03 = enumC39880IwP;
                obj = c37640HuF;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (obj instanceof C37640HuF) {
                C37640HuF c37640HuF2 = (C37640HuF) obj;
                int iOrdinal3 = c37640HuF2.A02.ordinal();
                if (iOrdinal3 == 2 || iOrdinal3 == 3) {
                    Context context2 = c37640HuF2.A00;
                    pathA0W = AbstractC36435HSq.A0W();
                    rectF = c37640HuF2.A01;
                    pathA0W.moveTo(rectF.width(), 0.0f);
                    C24750yX.A0G(context2, 0);
                    pathA0W.cubicTo(AbstractC41124JcZ.A00(context2, 21.761919f), 0.0f, AbstractC41124JcZ.A00(context2, 18.630764f), AbstractC41124JcZ.A00(context2, 1.6331122f), AbstractC41124JcZ.A00(context2, 16.773552f), AbstractC41124JcZ.A00(context2, 3.5583832f));
                    pathA0W.lineTo(AbstractC41124JcZ.A00(context2, 7.152771f), AbstractC41124JcZ.A00(context2, 10.580891f));
                    pathA0W.cubicTo(AbstractC41124JcZ.A00(context2, 4.703637f), AbstractC41124JcZ.A00(context2, 13.121575f), AbstractC41124JcZ.A00(context2, 1.3732294f), AbstractC41124JcZ.A00(context2, 12.225778f), AbstractC41124JcZ.A00(context2, 1.3732294f), AbstractC41124JcZ.A00(context2, 8.094296f));
                    pathA0W.lineTo(AbstractC41124JcZ.A00(context2, 1.3732294f), AbstractC41124JcZ.A00(context2, 2.085233f));
                    pathA0W.cubicTo(AbstractC41124JcZ.A00(context2, 1.3732294f), AbstractC41124JcZ.A00(context2, 1.190552f), AbstractC41124JcZ.A00(context2, 0.8458463f), AbstractC41124JcZ.A00(context2, 0.4218712f), 0.0f, 0.0f);
                    pathA0W.close();
                    enumC39895Iwe = c37640HuF2.A02;
                    enumC39895Iwe2 = EnumC39895Iwe.A07;
                } else {
                    Context context3 = c37640HuF2.A00;
                    pathA0W = AbstractC36435HSq.A0W();
                    rectF = c37640HuF2.A01;
                    pathA0W.moveTo(rectF.width(), 0.0f);
                    C24750yX.A0G(context3, 0);
                    pathA0W.cubicTo(AbstractC41124JcZ.A00(context3, 18.456438f), AbstractC41124JcZ.A00(context3, 0.54372776f), AbstractC41124JcZ.A00(context3, 16.406551f), AbstractC41124JcZ.A00(context3, 2.0341153f), AbstractC41124JcZ.A00(context3, 14.50377f), AbstractC41124JcZ.A00(context3, 3.5232713f));
                    pathA0W.lineTo(AbstractC41124JcZ.A00(context3, 5.4012136f), AbstractC41124JcZ.A00(context3, 10.9402685f));
                    pathA0W.cubicTo(AbstractC41124JcZ.A00(context3, 3.374924f), AbstractC41124JcZ.A00(context3, 13.231268f), AbstractC41124JcZ.A00(context3, -0.033112157f), AbstractC41124JcZ.A00(context3, 11.560268f), 0.0f, AbstractC41124JcZ.A00(context3, 8.29227f));
                    pathA0W.lineTo(0.0f, 0.0f);
                    pathA0W.lineTo(rectF.width(), 0.0f);
                    pathA0W.close();
                    enumC39895Iwe = c37640HuF2.A02;
                    if (enumC39895Iwe != enumC39895Iwe5) {
                        enumC39895Iwe2 = EnumC39895Iwe.A02;
                    }
                    iOrdinal = c37640HuF2.A03.ordinal();
                    if (iOrdinal == 0) {
                        f = 0.0f;
                        if (iOrdinal == 3) {
                            matrixA0T = AbstractC36435HSq.A0T();
                            if (z) {
                                JBU.A00(matrixA0T, c37640HuF2.A01, -1.0f, 1.0f);
                            }
                            matrixA0T.postRotate(90.0f, 0.0f, 0.0f);
                            rectF2 = c37640HuF2.A01;
                            matrixA0T.postTranslate(rectF2.height(), f);
                            matrixA0T.postTranslate(rectF.left, rectF.top);
                            pathA0W.transform(matrixA0T);
                            path.op(pathA0W, Path.Op.UNION);
                        } else if (iOrdinal == 1) {
                            matrixA0T = AbstractC36435HSq.A0T();
                            rectF4 = c37640HuF2.A01;
                            JBU.A00(matrixA0T, rectF4, 1.0f, -1.0f);
                            if (z) {
                                JBU.A00(matrixA0T, rectF4, -1.0f, 1.0f);
                            }
                            matrixA0T.postTranslate(rectF.left, rectF.top);
                            pathA0W.transform(matrixA0T);
                            path.op(pathA0W, Path.Op.UNION);
                        } else {
                            if (iOrdinal != 2) {
                                throw C18N.A16();
                            }
                            matrixA0T = AbstractC36435HSq.A0T();
                            if (!z) {
                                JBU.A00(matrixA0T, c37640HuF2.A01, -1.0f, 1.0f);
                            }
                            matrixA0T.postRotate(-90.0f, 0.0f, 0.0f);
                            rectF3 = c37640HuF2.A01;
                            matrixA0T.postTranslate(f, rectF3.width());
                            matrixA0T.postTranslate(rectF.left, rectF.top);
                            pathA0W.transform(matrixA0T);
                            path.op(pathA0W, Path.Op.UNION);
                        }
                    } else {
                        matrixA0T = AbstractC36435HSq.A0T();
                        if (z) {
                            rectF4 = c37640HuF2.A01;
                            JBU.A00(matrixA0T, rectF4, -1.0f, 1.0f);
                        }
                        matrixA0T.postTranslate(rectF.left, rectF.top);
                        pathA0W.transform(matrixA0T);
                        path.op(pathA0W, Path.Op.UNION);
                    }
                }
                z = enumC39895Iwe == enumC39895Iwe2;
                iOrdinal = c37640HuF2.A03.ordinal();
                if (iOrdinal == 0) {
                }
            } else {
                C37639HuE c37639HuE2 = (C37639HuE) obj;
                Context context4 = c37639HuE2.A00;
                pathA0W = AbstractC36435HSq.A0W();
                f = 0.0f;
                pathA0W.moveTo(0.0f, 0.0f);
                C24750yX.A0G(context4, 0);
                float fA00 = AbstractC41124JcZ.A00(context4, 4.0f);
                float fA002 = AbstractC41124JcZ.A00(context4, 0.0f);
                float fA003 = AbstractC41124JcZ.A00(context4, 7.819f);
                rectF = c37639HuE2.A01;
                pathA0W.cubicTo(fA00, fA002, fA003, rectF.height(), AbstractC41124JcZ.A00(context4, 10.5f), rectF.height());
                pathA0W.cubicTo(AbstractC41124JcZ.A00(context4, 13.1815f), rectF.height(), AbstractC41124JcZ.A00(context4, 17.0005f), 0.0f, rectF.width(), 0.0f);
                pathA0W.lineTo(0.0f, 0.0f);
                pathA0W.close();
                int iOrdinal4 = c37639HuE2.A02.ordinal();
                if (iOrdinal4 == 0) {
                    matrixA0T = AbstractC36435HSq.A0T();
                } else if (iOrdinal4 == 3) {
                    matrixA0T = AbstractC36435HSq.A0T();
                    matrixA0T.postRotate(90.0f, 0.0f, 0.0f);
                    rectF2 = c37639HuE2.A01;
                    matrixA0T.postTranslate(rectF2.height(), f);
                } else if (iOrdinal4 == 1) {
                    matrixA0T = AbstractC36435HSq.A0T();
                    RectF rectF7 = c37639HuE2.A01;
                    matrixA0T.postScale(1.0f, -1.0f, rectF7.width() / 2.0f, rectF7.height() / 2.0f);
                } else {
                    if (iOrdinal4 != 2) {
                        throw C18N.A16();
                    }
                    matrixA0T = AbstractC36435HSq.A0T();
                    matrixA0T.postRotate(-90.0f, 0.0f, 0.0f);
                    rectF3 = c37639HuE2.A01;
                    matrixA0T.postTranslate(f, rectF3.width());
                }
                matrixA0T.postTranslate(rectF.left, rectF.top);
                pathA0W.transform(matrixA0T);
                path.op(pathA0W, Path.Op.UNION);
            }
        }
        RectF rectFA0a = AbstractC36435HSq.A0a();
        path.computeBounds(rectFA0a, false);
        Rect rectA0Y = AbstractC36435HSq.A0Y();
        rectFA0a.round(rectA0Y);
        Drawable drawable = jav.A03;
        if (drawable != null) {
            drawable.setBounds(rectA0Y);
        } else {
            drawable = null;
        }
        this.A04 = drawable;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
