package p000X;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Ogp, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50909Ogp implements InterfaceC56121RwM {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Bitmap.Config A05;
    public Matrix A06;
    public Paint A07;
    public Path A08;
    public InterfaceC55951Rt7 A09;
    public InterfaceC55966RtO A0A;
    public InterfaceC55931Rsh A0B;
    public C52640Pqm A0C;
    public C152267Aj A0D;
    public C47716Mn1 A0E;
    public C7n7 A0F;
    public C27803D5d A0G;
    public C53V A0H;
    public C4KU A0I;
    public C2A3 A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public float[] A0O;
    public Rect A0P;

    private final void A00(Bitmap bitmap, Canvas canvas, int i) {
        Rect rect = this.A0P;
        if (rect == null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.A07);
            return;
        }
        float fWidth = rect.width();
        float fHeight = rect.height();
        boolean z = this.A0M;
        if (!z && this.A0O == null) {
            canvas.drawBitmap(bitmap, (Rect) null, rect, this.A07);
            return;
        }
        if (i != this.A03) {
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
            RectF rectF = new RectF(0.0f, 0.0f, this.A01, this.A00);
            RectF rectF2 = new RectF(0.0f, 0.0f, fWidth, fHeight);
            Matrix matrix = this.A06;
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            bitmapShader.setLocalMatrix(matrix);
            Paint paint = this.A07;
            paint.setShader(bitmapShader);
            paint.setAntiAlias(this.A0L);
            Path path = this.A08;
            path.reset();
            if (z) {
                float f = fWidth / 2.0f;
                float f2 = fHeight / 2.0f;
                path.addCircle(f, f2, Math.min(f, f2), Path.Direction.CW);
            } else {
                RectF rectF3 = new RectF(0.0f, 0.0f, fWidth, fHeight);
                float[] fArr = this.A0O;
                if (fArr == null) {
                    fArr = new float[0];
                }
                path.addRoundRect(rectF3, fArr, Path.Direction.CW);
            }
            this.A03 = i;
        }
        canvas.drawPath(this.A08, this.A07);
    }

    public static final void A01(C50909Ogp c50909Ogp) {
        C152267Aj c152267Aj = c50909Ogp.A0D;
        int width = c152267Aj.A01.A06.getWidth();
        c50909Ogp.A01 = width;
        if (width == -1) {
            Rect rect = c50909Ogp.A0P;
            c50909Ogp.A01 = rect != null ? rect.width() : -1;
        }
        int height = c152267Aj.A01.A06.getHeight();
        c50909Ogp.A00 = height;
        if (height == -1) {
            Rect rect2 = c50909Ogp.A0P;
            c50909Ogp.A00 = rect2 != null ? rect2.height() : -1;
        }
    }

    private final boolean A02(Canvas canvas, int i, int i2) throws Throwable {
        C2D2 c2d2Ad9;
        C2D2 c2d2AbX;
        C2D2 c2d2 = null;
        try {
            boolean zA03 = false;
            int i3 = 1;
            if (this.A0N) {
                InterfaceC55931Rsh interfaceC55931Rsh = this.A0B;
                if (interfaceC55931Rsh != null) {
                    c2d2AbX = interfaceC55931Rsh.AbX(i, canvas.getWidth(), canvas.getHeight());
                    if (c2d2AbX != null) {
                        try {
                            if (c2d2AbX.A0A()) {
                                A00((Bitmap) c2d2AbX.A09(), canvas, i);
                                c2d2AbX.close();
                                return true;
                            }
                        } catch (Throwable th) {
                            th = th;
                            c2d2 = c2d2AbX;
                            C2D2.A04(c2d2);
                            throw th;
                        }
                    }
                    interfaceC55931Rsh.Cin(null, canvas.getWidth(), canvas.getHeight());
                } else {
                    c2d2AbX = null;
                }
                C2D2.A04(c2d2AbX);
            } else {
                if (i2 == 0) {
                    c2d2Ad9 = this.A0A.Ad9(i);
                    zA03 = A03(canvas, c2d2Ad9, i, 0);
                } else if (i2 == 1) {
                    c2d2Ad9 = this.A0A.Abc();
                    if (c2d2Ad9 != null && c2d2Ad9.A0A()) {
                        if (!this.A0D.A00(AbstractC22357AkI.A0C(c2d2Ad9), i)) {
                            c2d2Ad9.close();
                        } else if (A03(canvas, c2d2Ad9, i, 1)) {
                            zA03 = true;
                        }
                    }
                    i3 = 2;
                } else if (i2 != 2) {
                    c2d2Ad9 = this.A0A.Ant();
                    zA03 = A03(canvas, c2d2Ad9, i, 3);
                    i3 = -1;
                } else {
                    try {
                        c2d2Ad9 = this.A0I.A04(this.A05, this.A01, this.A00);
                        if (c2d2Ad9.A0A()) {
                            if (!this.A0D.A00(AbstractC22357AkI.A0C(c2d2Ad9), i)) {
                                c2d2Ad9.close();
                            } else if (A03(canvas, c2d2Ad9, i, 2)) {
                                zA03 = true;
                            }
                        }
                        i3 = 3;
                    } catch (RuntimeException e) {
                        AbstractC17300kB.A02(C50909Ogp.class, "Failed to create frame bitmap", e);
                        return false;
                    }
                }
                C2D2.A04(c2d2Ad9);
                if (!zA03 && i3 != -1) {
                    return A02(canvas, i, i3);
                }
            }
            return zA03;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final boolean A03(Canvas canvas, C2D2 c2d2, int i, int i2) {
        if (c2d2 == null || !C2D2.A06(c2d2)) {
            return false;
        }
        A00(AbstractC22357AkI.A0C(c2d2), canvas, i);
        if (i2 == 3 || this.A0N) {
            return true;
        }
        this.A0A.C70(c2d2, i);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC56121RwM
    public boolean APh(Canvas canvas, Drawable drawable, int i) throws Throwable {
        C52640Pqm c52640Pqm;
        InterfaceC55931Rsh interfaceC55931Rsh;
        C7n7 c7n7;
        C7n7 c7n72;
        C27803D5d c27803D5d = this.A0G;
        if (c27803D5d != null && c27803D5d.A00() && (c7n7 = this.A0F) != null && c7n7.BRS() && this.A0K && (c7n72 = this.A0F) != 0 && c7n72.BRS()) {
            try {
                ((Drawable) c7n72).draw(canvas);
                return true;
            } catch (Exception e) {
                AbstractC17300kB.A02(C50909Ogp.class, "Failed to draw thumbnail drawable", e);
            }
        }
        boolean zA02 = A02(canvas, i, 0);
        C27803D5d c27803D5d2 = this.A0G;
        if (c27803D5d2 != null && c27803D5d2.A00()) {
            int loopCount = getLoopCount();
            int frameCount = this.A09.getFrameCount();
            if (loopCount != 0) {
                if (i < this.A02) {
                    this.A04 += frameCount;
                }
                this.A02 = i;
                if (this.A04 / frameCount >= loopCount - 1 && i == frameCount - 1) {
                    this.A0K = true;
                }
            }
        }
        if (!zA02) {
            String string = this.A09.toString();
            long jCurrentTimeMillis = System.currentTimeMillis();
            C2A3 c2a3 = this.A0J;
            if (c2a3 != null) {
                C24750yX.A0G(string, 0);
                if (AnonymousClass001.A1U(c2a3.A00.get())) {
                    int iHashCode = AbstractC10760Rg.A0h(string, "_frame_", i).hashCode();
                    QuickPerformanceLogger quickPerformanceLogger = c2a3.A01;
                    if (quickPerformanceLogger != null) {
                        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                        quickPerformanceLogger.markerStart(117390101, iHashCode, jCurrentTimeMillis, timeUnit);
                        quickPerformanceLogger.markerAnnotate(117390101, iHashCode, "image_id", string);
                        quickPerformanceLogger.markerAnnotate(117390101, iHashCode, "frame_number", i);
                        quickPerformanceLogger.markerEnd(117390101, iHashCode, (short) 2, jCurrentTimeMillis, timeUnit);
                    }
                }
            }
        }
        if (!this.A0N && (c52640Pqm = this.A0C) != null && (interfaceC55931Rsh = this.A0B) != null) {
            interfaceC55931Rsh.Cio(this, this.A0A, c52640Pqm, null, i);
        }
        return zA02;
    }

    @Override // p000X.InterfaceC55951Rt7
    public int Apt(int i) {
        return this.A09.Apt(i);
    }

    @Override // p000X.InterfaceC56121RwM
    public int AuK() {
        return this.A00;
    }

    @Override // p000X.InterfaceC56121RwM
    public int AuN() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55951Rt7
    public int AxV() {
        return this.A09.AxV();
    }

    @Override // p000X.InterfaceC55951Rt7
    public int BSB() {
        return this.A09.BSB();
    }

    @Override // p000X.InterfaceC56121RwM
    public void CiO() {
        C52640Pqm c52640Pqm;
        if (!this.A0N && (c52640Pqm = this.A0C) != null) {
            InterfaceC55931Rsh interfaceC55931Rsh = this.A0B;
            if (interfaceC55931Rsh != null) {
                interfaceC55931Rsh.Cio(this, this.A0A, c52640Pqm, new C50366OOc(this, 28), 0);
                return;
            }
            return;
        }
        InterfaceC55931Rsh interfaceC55931Rsh2 = this.A0B;
        if (interfaceC55931Rsh2 != null) {
            InterfaceC55951Rt7 interfaceC55951Rt7 = this.A09;
            interfaceC55931Rsh2.Cin(new C50366OOc(this, 29), interfaceC55951Rt7.DLn(), interfaceC55951Rt7.BSB());
        }
    }

    @Override // p000X.InterfaceC56121RwM
    public void Cw8(int i) {
        this.A07.setAlpha(i);
    }

    @Override // p000X.InterfaceC56121RwM
    public void CwB(C47716Mn1 c47716Mn1) {
        this.A0E = c47716Mn1;
    }

    @Override // p000X.InterfaceC56121RwM
    public void Cwj(Rect rect) {
        this.A0P = rect;
        C152267Aj c152267Aj = this.A0D;
        AnonymousClass667 anonymousClass667 = c152267Aj.A01;
        if (!AnonymousClass667.A01(rect, anonymousClass667.A06).equals(anonymousClass667.A05)) {
            anonymousClass667 = new AnonymousClass667(rect, anonymousClass667.A07, anonymousClass667.A08, anonymousClass667.A09);
        }
        if (anonymousClass667 != c152267Aj.A01) {
            c152267Aj.A01 = anonymousClass667;
            c152267Aj.A03 = new C66B(anonymousClass667, c152267Aj.A02, c152267Aj.A04);
        }
        A01(this);
        Object obj = this.A0F;
        if (obj != null) {
            if (rect == null) {
                rect = new Rect(0, 0, this.A09.DLn(), this.A09.BSB());
            }
            ((Drawable) obj).setBounds(rect);
        }
    }

    @Override // p000X.InterfaceC55951Rt7
    public int DLn() {
        return this.A09.DLn();
    }

    @Override // p000X.InterfaceC56121RwM
    public void clear() {
        if (!this.A0N) {
            this.A0A.clear();
            return;
        }
        InterfaceC55931Rsh interfaceC55931Rsh = this.A0B;
        if (interfaceC55931Rsh != null) {
            interfaceC55931Rsh.AFX();
        }
    }

    @Override // p000X.InterfaceC55951Rt7
    public int getFrameCount() {
        return this.A09.getFrameCount();
    }

    @Override // p000X.InterfaceC55951Rt7
    public int getLoopCount() {
        C27803D5d c27803D5d = this.A0G;
        if (c27803D5d == null) {
            return this.A09.getLoopCount();
        }
        int i = c27803D5d.A00;
        if (i == 0) {
            return 0;
        }
        return i;
    }

    @Override // p000X.InterfaceC56121RwM
    public void setColorFilter(ColorFilter colorFilter) {
        this.A07.setColorFilter(colorFilter);
    }
}
