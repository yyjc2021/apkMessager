package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.bugreporter.imageannotation.BugReportImageAnnotationFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.S3a */
/* loaded from: classes11.dex */
public final class C56357S3a extends View {
    public int A00;
    public int A01;
    public Matrix A02;
    public Matrix A03;
    public T9t A04;
    public SHW A05;
    public Object A06;
    public List A07;
    public boolean A08;

    private final void A00() {
        int i;
        int i2;
        if (!this.A08 || (i = this.A01) <= 0 || (i2 = this.A00) <= 0) {
            return;
        }
        RectF rectF = new RectF(0.0f, 0.0f, i, i2);
        RectF rectF2 = new RectF(0.0f, 0.0f, AbstractC36435HSq.A04(this), AbstractC36435HSq.A05(this));
        Matrix matrix = this.A03;
        matrix.reset();
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        matrix.invert(this.A02);
        this.A08 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A01(Canvas canvas, C56357S3a c56357S3a, Integer num) {
        Bitmap bitmap;
        EnumC41571rt enumC41571rt;
        C56486S9y c56486S9y;
        synchronized (c56357S3a.A06) {
            c56357S3a.A00();
            for (AbstractC57107Sdy abstractC57107Sdy : c56357S3a.A07) {
                if (abstractC57107Sdy instanceof C56486S9y) {
                    C56486S9y c56486S9y2 = (C56486S9y) abstractC57107Sdy;
                    C24750yX.A0G(num, 1);
                    Canvas canvas2 = c56486S9y2.A02;
                    canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                    for (C40148J2m c40148J2m : c56486S9y2.A05) {
                        if (num == C0RG.A00 || c40148J2m.A01) {
                            RectF rectF = new RectF(c40148J2m.A00);
                            float f = -c56486S9y2.A00;
                            rectF.inset(f, f);
                            Paint paint = c56486S9y2.A03;
                            if (c40148J2m.A01) {
                                paint.setStyle(Paint.Style.FILL);
                                enumC41571rt = c56486S9y2.A04.A04;
                            } else {
                                paint.setPathEffect(new DashPathEffect(new float[]{10.0f, 10.0f}, 0.0f));
                                AbstractC36435HSq.A1Q(paint);
                                SHW shw = c56486S9y2.A04;
                                paint.setStrokeWidth(AbstractC81593qX.A00(shw.A01));
                                enumC41571rt = shw.A03;
                            }
                            paint.setColor(enumC41571rt.lightModeFallBackColorInt);
                            canvas2.drawRect(rectF, paint);
                            AbstractC36435HSq.A1Q(paint);
                        }
                    }
                    bitmap = c56486S9y2.A01;
                    c56486S9y = c56486S9y2;
                } else if (abstractC57107Sdy instanceof C56485S9x) {
                    C56485S9x c56485S9x = (C56485S9x) abstractC57107Sdy;
                    C24750yX.A0G(num, 1);
                    Canvas canvas3 = c56485S9x.A01;
                    canvas3.drawColor(0, PorterDuff.Mode.CLEAR);
                    Paint paint2 = c56485S9x.A02;
                    paint2.setPathEffect(null);
                    AbstractC36435HSq.A1Q(paint2);
                    paint2.setStrokeWidth(AbstractC81593qX.A00(c56485S9x.A03.A00));
                    Iterator it = c56485S9x.A04.iterator();
                    while (it.hasNext()) {
                        canvas3.drawPath((Path) it.next(), paint2);
                    }
                    canvas.drawBitmap(c56485S9x.A00, ((AbstractC57107Sdy) c56485S9x).A00.A03, null);
                } else {
                    C56484S9w c56484S9w = (C56484S9w) abstractC57107Sdy;
                    bitmap = c56484S9w.A00;
                    c56486S9y = c56484S9w;
                }
                canvas.drawBitmap(bitmap, ((AbstractC57107Sdy) c56486S9y).A00.A03, null);
            }
        }
    }

    public final void A02(AbstractC57107Sdy abstractC57107Sdy) {
        synchronized (this.A06) {
            this.A07.add(abstractC57107Sdy);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        A01(canvas, this, C0RG.A00);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-1047562035);
        super.onSizeChanged(i, i2, i3, i4);
        synchronized (this.A06) {
            try {
                this.A08 = true;
                A00();
                Iterator it = this.A07.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } catch (Throwable th) {
                C0DX.A0C(823980422, iA06);
                throw th;
            }
        }
        C0DX.A0C(-380682923, iA06);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(-96690580);
        C24750yX.A0G(motionEvent, 0);
        motionEvent.transform(this.A02);
        T9t t9t = this.A04;
        if (t9t != null) {
            BugReportImageAnnotationFragment bugReportImageAnnotationFragment = t9t.A00;
            C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
            C57207Sip c57207Sip = bugReportImageAnnotationFragment.A00;
            if (c57207Sip != null) {
                SUD sud = c57207Sip.A04;
                SUD sud2 = SUD.A03;
                if (sud == sud2) {
                    if (motionEvent.getActionMasked() == 0) {
                        Iterator it = c57207Sip.A08.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (C18P.A1R(((C40148J2m) next).A00, motionEvent)) {
                                if (next != null) {
                                    sud = SUD.A04;
                                }
                            }
                        }
                        sud = SUD.A02;
                        c57207Sip.A04 = sud;
                    } else {
                        sud = SUD.A02;
                        c57207Sip.A04 = sud;
                    }
                }
                int iOrdinal = sud.ordinal();
                if (iOrdinal == 1) {
                    c57207Sip.A02 = AbstractC36438HSt.A0P(motionEvent);
                    int actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 0) {
                        List list = c57207Sip.A07;
                        Path path = c57207Sip.A01;
                        path.moveTo(motionEvent.getX(), motionEvent.getY());
                        list.add(path);
                    } else if (actionMasked == 1) {
                        c57207Sip.A01 = AbstractC36435HSq.A0W();
                        c57207Sip.A04 = sud2;
                    } else if (actionMasked == 2) {
                        PointF pointF = new PointF((c57207Sip.A02.x + motionEvent.getX()) / 2.0f, (c57207Sip.A02.y + motionEvent.getY()) / 2.0f);
                        c57207Sip.A01.quadTo(pointF.x, pointF.y, motionEvent.getX(), motionEvent.getY());
                    }
                } else if (iOrdinal == 2) {
                    c57207Sip.A03.onTouchEvent(motionEvent);
                }
            }
        }
        postInvalidate();
        C0DX.A0B(-1165602899, iA05);
        return true;
    }
}
