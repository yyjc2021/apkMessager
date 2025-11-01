package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.media.MediaPlayer;
import android.text.StaticLayout;
import android.util.Base64;
import android.util.SparseArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.RzH */
/* loaded from: classes11.dex */
public abstract class AbstractC56265RzH {
    public Path A02;
    public RectF A03;
    public AbstractC56263RzF A04;
    public AbstractC56265RzH A05;
    public AbstractC56265RzH A06;
    public List A07;
    public AbstractC56265RzH[] A08;
    public final C6QR A0B;
    public final C6QV A0C;
    public final Matrix A09 = new Matrix();
    public final RectF A0A = new RectF();
    public int A01 = 255;
    public float A00 = 0.0f;

    /* JADX WARN: Removed duplicated region for block: B:81:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC56265RzH(AbstractC56263RzF abstractC56263RzF, C6QR c6qr) {
        String[] strArr;
        this.A0B = c6qr;
        this.A04 = abstractC56263RzF;
        this.A0C = new C6QV(abstractC56263RzF, c6qr);
        AbstractC56263RzF abstractC56263RzF2 = this.A04;
        AbstractC56263RzF abstractC56263RzF3 = abstractC56263RzF2.A0W;
        if (abstractC56263RzF3 != null) {
            if (abstractC56263RzF2.A0N < 0) {
                this.A06 = A03(abstractC56263RzF3, c6qr);
            } else {
                AbstractC56263RzF[] abstractC56263RzFArr = abstractC56263RzF2.A0x;
                int length = abstractC56263RzF3 != null ? 1 : abstractC56263RzFArr != null ? abstractC56263RzFArr.length : 0;
                AbstractC56265RzH[] abstractC56265RzHArr = new AbstractC56265RzH[abstractC56263RzF2.A0N >= 0 ? length + 1 : length];
                this.A08 = abstractC56265RzHArr;
                if (abstractC56263RzF3 != null) {
                    abstractC56265RzHArr[0] = A03(abstractC56263RzF3, c6qr);
                    if (abstractC56263RzF3.A0u) {
                        int i = abstractC56263RzF3.A0M;
                        AbstractC56265RzH abstractC56265RzH = this.A08[0];
                        SparseArray sparseArray = c6qr.A02;
                        if (sparseArray == null) {
                            sparseArray = new SparseArray();
                            c6qr.A02 = sparseArray;
                        }
                        sparseArray.put(i, abstractC56265RzH);
                    }
                } else if (abstractC56263RzFArr != null) {
                    for (int i2 = 0; i2 < abstractC56263RzFArr.length; i2++) {
                        this.A08[i2] = A03(abstractC56263RzFArr[i2], c6qr);
                        if (abstractC56263RzFArr[i2].A0u) {
                            if (i2 <= 0 || abstractC56263RzFArr[i2 - 1].A02 == 0 || abstractC56263RzFArr[i2 - 1].A0O != -1) {
                                int i3 = abstractC56263RzFArr[i2].A0M;
                                AbstractC56265RzH abstractC56265RzH2 = this.A08[i2];
                                SparseArray sparseArray2 = c6qr.A02;
                                if (sparseArray2 == null) {
                                    sparseArray2 = new SparseArray();
                                    c6qr.A02 = sparseArray2;
                                }
                                sparseArray2.put(i3, abstractC56265RzH2);
                            } else {
                                AbstractC56265RzH[] abstractC56265RzHArr2 = this.A08;
                                abstractC56265RzHArr2[i2 - 1].A05 = abstractC56265RzHArr2[i2];
                            }
                        }
                    }
                }
            }
        } else if (abstractC56263RzF2.A0x != null) {
        }
        Map map = this.A0B.A0F;
        if (map == null || (strArr = this.A04.A0z) == null) {
            return;
        }
        for (String str : strArr) {
            List listA0t = (List) map.get(str);
            if (listA0t == null) {
                listA0t = AnonymousClass001.A0t();
                map.put(str, listA0t);
            }
            listA0t.add(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.6QX, X.RzH] */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.RzH] */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.6QW, X.RzH] */
    public static AbstractC56265RzH A03(AbstractC56263RzF abstractC56263RzF, C6QR c6qr) throws IllegalStateException, C79373mT, IOException, SecurityException, IllegalArgumentException {
        ?? c6qx;
        Se1[] se1Arr;
        C158697cP c158697cP = abstractC56263RzF.A0f;
        if (!(c158697cP == null && abstractC56263RzF.A0a == null) && (abstractC56263RzF.A0H > 0.0f || abstractC56263RzF.A0F > 0.0f || abstractC56263RzF.A0G > 0.0f || abstractC56263RzF.A0o != null || abstractC56263RzF.A0m != null || abstractC56263RzF.A0n != null)) {
            SHO sho = new SHO(abstractC56263RzF, c6qr);
            boolean z = false;
            sho.A07 = false;
            sho.A00 = 0.0f;
            AbstractC56263RzF abstractC56263RzF2 = ((AbstractC56265RzH) sho).A04;
            if (abstractC56263RzF2.A0o == null && abstractC56263RzF2.A0m == null && abstractC56263RzF2.A0n == null && abstractC56263RzF2.A0a == null) {
                z = true;
            }
            sho.A08 = z;
            return sho;
        }
        if (c158697cP != null || abstractC56263RzF.A0a != null) {
            c6qx = new C6QX(abstractC56263RzF, c6qr);
            c6qx.A00 = 0.0f;
            c6qx.A07 = false;
            AbstractC56263RzF abstractC56263RzF3 = c6qx.A04;
            C7Se c7Se = abstractC56263RzF3.A0V;
            if (c7Se != null && (c7Se.A05 != null || c7Se.A04 != null || c7Se.A02 != null || c7Se.A03 != null)) {
                AbstractC57168Sha abstractC57168Sha = c6qr.A0E;
                int iA01 = ((int) (abstractC57168Sha.A00 * abstractC57168Sha.A01 * AbstractC165607oQ.A01(abstractC56263RzF3.A0E, abstractC56263RzF3.A04))) + 1;
                c6qx.A08 = c7Se.A00 == 0 ? new LinearGradient[iA01] : new RadialGradient[iA01];
            }
            int i = abstractC56263RzF3.A0L;
            if (i >= 0) {
                try {
                    C58364TBq c58364TBqA02 = c6qx.A0B.A02(i);
                    c6qx.A06 = c58364TBqA02;
                    int width = c58364TBqA02.A00.getWidth();
                    int height = c6qx.A06.A00.getHeight();
                    if (width == 0 || height == 0) {
                        throw new C79373mT(String.format("Bitmap width is %d px and height is %d px. Neither width nor height should be 0.", Integer.valueOf(width), Integer.valueOf(height)));
                    }
                    Matrix matrixA0T = AbstractC36435HSq.A0T();
                    c6qx.A01 = matrixA0T;
                    Sf3 sf3 = c6qx.A06.A01;
                    matrixA0T.preScale(sf3.A01 / width, sf3.A00 / height);
                    c6qx.A02 = AbstractC36435HSq.A0V(1);
                    return c6qx;
                } catch (C79373mT unused) {
                }
            }
        } else {
            if (abstractC56263RzF.A0L >= 0) {
                return new S2F(abstractC56263RzF, c6qr);
            }
            String str = abstractC56263RzF.A0s;
            if (str != null && str.length() != 0) {
                return new SHQ(abstractC56263RzF, c6qr);
            }
            if (abstractC56263RzF.A0K >= 0) {
                C7JF c7jf = new C7JF(abstractC56263RzF, c6qr);
                int i2 = abstractC56263RzF.A0K;
                C58363TBp c58363TBp = c6qr.A0D.A01;
                if (c58363TBp == null || (se1Arr = c58363TBp.A01) == null) {
                    throw new C79373mT("no assets/audio in the document");
                }
                if (i2 < 0 || i2 >= se1Arr.length) {
                    throw new C79373mT(AbstractC93724aA.A00(1216));
                }
                Se1 se1 = se1Arr[i2];
                Set setA0x = c6qr.A05;
                if (setA0x == null) {
                    setA0x = AnonymousClass001.A0x();
                    c6qr.A05 = setA0x;
                }
                setA0x.add(c7jf);
                c7jf.A00 = new MediaPlayer();
                try {
                    c7jf.A00.setDataSource(AbstractC10760Rg.A0Z("data:audio;base64,", Base64.encodeToString(se1.A00, 0)));
                    c7jf.A00.setOnCompletionListener(new DDO(c7jf, 0));
                    c7jf.A00.setOnErrorListener(new DDP(c7jf, 0));
                    c7jf.A00.prepare();
                    return c7jf;
                } catch (IOException unused2) {
                    c7jf.A00 = null;
                    return c7jf;
                }
            }
            if (abstractC56263RzF.A0Q != null) {
                return new SHP(abstractC56263RzF, c6qr);
            }
            c6qx = new C6QW(abstractC56263RzF, c6qr);
            c6qx.A07 = new ArrayList();
            if (c6qx.A04.A0N >= 0) {
                c6qx.A0D(c6qr);
                return c6qx;
            }
        }
        return c6qx;
    }

    private void A04(Canvas canvas, RectF rectF) {
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.A0B.A01(PorterDuff.Mode.CLEAR));
    }

    public static void A05(C158697cP c158697cP, float[] fArr, float f, float f2, int i) {
        int i2;
        byte[] bArr = c158697cP.A02;
        int length = bArr.length;
        int iMin = Math.min(i, length - 1);
        if (iMin < 0 || iMin >= length) {
            i2 = -1;
        } else {
            i2 = 0;
            for (int i3 = 0; i3 < iMin; i3++) {
                byte b = bArr[i3];
                if (b == 0 || b == 1) {
                    i2 += 2;
                } else if (b == 2) {
                    i2 += 4;
                } else if (b == 3) {
                    i2 += 6;
                }
            }
        }
        float[] fArr2 = c158697cP.A03;
        fArr[0] = fArr2[i2] * f;
        fArr[1] = fArr2[i2 + 1] * f2;
    }

    public RectF A06() {
        if (this.A07 != null) {
            for (int i = 0; i < this.A07.size(); i++) {
                this.A0A.union(((AbstractC56265RzH) this.A07.get(i)).A06());
            }
        }
        if (this.A02 != null) {
            RectF rectF = this.A0A;
            if (!rectF.isEmpty()) {
                Path path = this.A02;
                RectF[] rectFArr = this.A0B.A0G;
                path.computeBounds(rectFArr[0], false);
                this.A09.mapRect(rectFArr[0]);
                if (!rectF.intersect(rectFArr[0]) || rectF.width() < 1.0f || rectF.height() < 1.0f) {
                    rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                }
            }
        }
        AbstractC56265RzH abstractC56265RzH = this.A05;
        if (abstractC56265RzH != null) {
            RectF rectFA06 = abstractC56265RzH.A06();
            if (this.A04.A02 != 2) {
                RectF rectF2 = this.A0A;
                if (!rectF2.intersect(rectFA06) || rectF2.width() < 1.0f || rectF2.height() < 1.0f) {
                    rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                }
            }
        }
        return this.A0A;
    }

    public void A07() {
        Path path = this.A0C.A00;
        if (path != null) {
            path.rewind();
        }
        AbstractC56265RzH abstractC56265RzH = this.A06;
        if (abstractC56265RzH != null) {
            abstractC56265RzH.A07();
        } else {
            AbstractC56265RzH[] abstractC56265RzHArr = this.A08;
            if (abstractC56265RzHArr != null) {
                for (AbstractC56265RzH abstractC56265RzH2 : abstractC56265RzHArr) {
                    abstractC56265RzH2.A07();
                }
            }
        }
        Path path2 = this.A02;
        if (path2 != null) {
            path2.rewind();
        }
        AbstractC56265RzH abstractC56265RzH3 = this.A05;
        if (abstractC56265RzH3 != null) {
            abstractC56265RzH3.A07();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A08(float f) {
        String str;
        Paint paint;
        SHQ shq;
        if (!(this instanceof S2F)) {
            if (!(this instanceof SHO)) {
                if (this instanceof SHQ) {
                    SHQ shq2 = (SHQ) this;
                    StaticLayout staticLayout = shq2.A02;
                    if (staticLayout == null) {
                        str = "textLayout";
                    } else {
                        paint = staticLayout.getPaint();
                        shq = shq2;
                    }
                } else {
                    SHP shp = (SHP) this;
                    shp.A04.setAlpha(((AbstractC56265RzH) shp).A01);
                    float f2 = shp.A0B.A0E.A00 * (f - ((AbstractC56265RzH) shp).A04.A07);
                    C58926Tf8 c58926Tf8 = shp.A05;
                    int i = (int) (c58926Tf8.A00 * f2);
                    shp.A00 = i;
                    int[] iArr = c58926Tf8.A01;
                    if (iArr != null) {
                        int length = iArr.length - 1;
                        if (i > length) {
                            i = length;
                        }
                        shp.A00 = i;
                        if (i < 0) {
                            i = 0;
                        }
                        shp.A00 = i;
                        return;
                    }
                    str = "bitmapIndices";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            SHO sho = (SHO) this;
            AbstractC56263RzF abstractC56263RzF = ((AbstractC56265RzH) sho).A04;
            C158697cP c158697cP = abstractC56263RzF.A0f;
            C7JD c7jd = abstractC56263RzF.A0a;
            C6QR c6qr = sho.A0B;
            C6QS c6qs = c6qr.A03;
            C158697cP c158697cPA00 = c6qs.A00();
            Path path = sho.A02;
            AbstractC57168Sha abstractC57168Sha = c6qr.A0E;
            float f3 = abstractC57168Sha.A00;
            float f4 = c6qr.A00;
            Path pathA03 = AbstractC133766Qb.A03(path, c7jd, c158697cP, c158697cPA00, f, f3, f4, f4);
            sho.A02 = pathA03;
            if (pathA03 != null) {
                Path pathA0W = sho.A05;
                if (!sho.A08 || pathA0W == null || pathA0W.isEmpty()) {
                    float f5 = abstractC56263RzF.A0H;
                    C7JE c7je = abstractC56263RzF.A0o;
                    float f6 = abstractC57168Sha.A00;
                    float fA00 = C6QZ.A00(c7je, f5, f, f6) / 100.0f;
                    float fA002 = C6QZ.A00(abstractC56263RzF.A0m, abstractC56263RzF.A0F, f, f6) / 100.0f;
                    float fA003 = C6QZ.A00(abstractC56263RzF.A0n, abstractC56263RzF.A0G, f, f6) / 360.0f;
                    PathMeasure pathMeasure = sho.A06;
                    if (pathMeasure == null) {
                        sho.A06 = new PathMeasure(pathA03, false);
                    } else {
                        pathMeasure.setPath(pathA03, false);
                    }
                    float length2 = sho.A06.getLength();
                    if (length2 < 1.0f) {
                        pathA0W = null;
                    } else {
                        if (pathA0W == null) {
                            pathA0W = AbstractC36435HSq.A0W();
                        } else if (!pathA0W.isEmpty()) {
                            pathA0W.reset();
                        }
                        if (AbstractC165607oQ.A01(fA002, fA00) >= 0.0015d) {
                            if ((fA00 == 0.0f && fA002 == 1.0f) || (fA00 == 1.0f && fA002 == 0.0f)) {
                                pathA0W.set(pathA03);
                            } else {
                                float f7 = fA00 * length2;
                                float f8 = fA002 * length2;
                                if (f7 > f8) {
                                    f8 = f7;
                                    f7 = f8;
                                }
                                float f9 = fA003 * length2;
                                float f10 = f7 + f9;
                                float f11 = f8 + f9;
                                if (f10 < 0.0f) {
                                    f10 = (f10 % length2) + length2;
                                }
                                if (f11 < 0.0f) {
                                    f11 = (f11 % length2) + length2;
                                }
                                if (f10 > length2 || f11 > length2) {
                                    f10 %= length2;
                                    f11 %= length2;
                                }
                                if (f10 > f11) {
                                    Path pathA0W2 = sho.A03;
                                    if (pathA0W2 == null) {
                                        pathA0W2 = AbstractC36435HSq.A0W();
                                    } else if (!pathA0W2.isEmpty()) {
                                        pathA0W2.reset();
                                    }
                                    sho.A03 = pathA0W2;
                                    Path pathA0W3 = sho.A04;
                                    if (pathA0W3 == null) {
                                        pathA0W3 = AbstractC36435HSq.A0W();
                                    } else if (!pathA0W3.isEmpty()) {
                                        pathA0W3.reset();
                                    }
                                    sho.A04 = pathA0W3;
                                    sho.A06.getSegment(0.0f, f11, sho.A03, true);
                                    sho.A06.getSegment(f10, length2, sho.A04, true);
                                    pathA0W.addPath(sho.A03);
                                    pathA0W.addPath(sho.A04);
                                } else {
                                    sho.A06.getSegment(f10, f11, pathA0W, true);
                                }
                            }
                        }
                    }
                }
                sho.A05 = pathA0W;
                if (pathA0W != null) {
                    if (abstractC56263RzF.A0T == null && abstractC56263RzF.A0d == null && abstractC56263RzF.A09 == 0.0f && abstractC56263RzF.A0l == null) {
                        return;
                    }
                    sho.A07 = false;
                    float fA004 = C6QZ.A00(abstractC56263RzF.A0l, abstractC56263RzF.A09, f, abstractC57168Sha.A00) * c6qr.A00;
                    sho.A00 = fA004;
                    if (fA004 == 0.0f) {
                        sho.A07 = true;
                        return;
                    }
                    if (sho.A01 == null) {
                        Paint paintA0V = AbstractC36435HSq.A0V(1);
                        sho.A01 = paintA0V;
                        AbstractC36435HSq.A1Q(paintA0V);
                        sho.A01.setStrokeCap(Paint.Cap.values()[abstractC56263RzF.A00]);
                        sho.A01.setStrokeJoin(Paint.Join.values()[abstractC56263RzF.A01]);
                    }
                    sho.A01.setStrokeWidth(sho.A00);
                    C58929TfC c58929TfC = abstractC56263RzF.A0T;
                    C7JD c7jd2 = abstractC56263RzF.A0d;
                    float f12 = abstractC57168Sha.A00;
                    C58929TfC c58929TfC2 = c6qs.A04;
                    if (c58929TfC2 == null) {
                        c58929TfC2 = new C58929TfC();
                        c6qs.A04 = c58929TfC2;
                    }
                    C58929TfC c58929TfC3 = (C58929TfC) AbstractC133756Qa.A00(c58929TfC, c58929TfC2, c7jd2, f, f12);
                    if (c58929TfC3 != null) {
                        sho.A01.setARGB((c58929TfC3.A00 * ((AbstractC56265RzH) sho).A01) / 255, c58929TfC3.A03, c58929TfC3.A02, c58929TfC3.A01);
                    }
                    float fA005 = C6QZ.A00(abstractC56263RzF.A0i, abstractC56263RzF.A05, f, abstractC57168Sha.A00) * c6qr.A00;
                    if (fA005 >= 0.0f) {
                        sho.A01.setStrokeMiter(fA005);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        S2F s2f = (S2F) this;
        paint = s2f.A03;
        shq = s2f;
        paint.setAlpha(((AbstractC56265RzH) shq).A01);
    }

    public void A09(Canvas canvas) {
        Bitmap bitmapA00;
        Matrix matrix;
        Paint paint;
        Paint paint2;
        if (this instanceof S2F) {
            S2F s2f = (S2F) this;
            try {
                bitmapA00 = s2f.A0B.A02(s2f.A04.A0L).A00;
                if (bitmapA00 == null || bitmapA00.isRecycled()) {
                    return;
                }
                matrix = s2f.A02;
                paint = s2f.A03;
            } catch (C79373mT unused) {
                return;
            }
        } else {
            if (this instanceof SHO) {
                SHO sho = (SHO) this;
                Path path = sho.A05;
                if (path == null || (paint2 = sho.A01) == null || sho.A07) {
                    return;
                }
                canvas.drawPath(path, paint2);
                return;
            }
            if (this instanceof SHQ) {
                SHQ shq = (SHQ) this;
                canvas.save();
                canvas.translate(shq.A00, shq.A01);
                StaticLayout staticLayout = shq.A02;
                if (staticLayout == null) {
                    C24750yX.A0O("textLayout");
                    throw C0RU.createAndThrow();
                }
                staticLayout.draw(canvas);
                canvas.restore();
                return;
            }
            SHP shp = (SHP) this;
            bitmapA00 = SHP.A00(shp);
            if (bitmapA00 == null) {
                return;
            }
            matrix = shp.A03;
            paint = shp.A04;
        }
        canvas.drawBitmap(bitmapA00, matrix, paint);
    }

    public void A0A(Canvas canvas, float f) {
        Paint paintA01;
        PorterDuff.Mode mode;
        float f2 = this.A00;
        if (f2 != 0.0f) {
            f = Math.max(0.0f, Math.min(f - f2, 1.0f));
        }
        AbstractC56263RzF abstractC56263RzF = this.A04;
        if (f < abstractC56263RzF.A04 || f > abstractC56263RzF.A0E) {
            return;
        }
        RectF rectF = this.A0A;
        if (rectF.isEmpty()) {
            return;
        }
        C6QR c6qr = this.A0B;
        if (!c6qr.A06) {
            if (rectF.right < 0.0f || rectF.bottom < 0.0f) {
                return;
            }
            float f3 = rectF.left;
            RectF rectF2 = c6qr.A0C;
            if (f3 > rectF2.width() || rectF.top > rectF2.height()) {
                return;
            }
        }
        int iSave = canvas.save();
        if (this.A02 == null && this.A05 == null) {
            Matrix matrix = this.A09;
            canvas.concat(matrix);
            A09(canvas);
            Matrix matrix2 = c6qr.A0B;
            matrix.invert(matrix2);
            canvas.concat(matrix2);
            if (this.A07 != null) {
                for (int i = 0; i < this.A07.size(); i++) {
                    ((AbstractC56265RzH) this.A07.get(i)).A0A(canvas, f);
                }
            }
        } else {
            RectF rectF3 = this.A03;
            if (rectF3 == null) {
                rectF3 = new RectF();
                this.A03 = rectF3;
            }
            rectF3.set(0.0f, 0.0f, rectF.width(), rectF.height());
            canvas.translate(rectF.left, rectF.top);
            int iSaveLayer = canvas.saveLayer(this.A03, null);
            A04(canvas, this.A03);
            canvas.translate(-rectF.left, -rectF.top);
            Matrix matrix3 = this.A09;
            canvas.concat(matrix3);
            A09(canvas);
            Matrix matrix4 = c6qr.A0B;
            matrix3.invert(matrix4);
            canvas.concat(matrix4);
            if (this.A07 != null) {
                for (int i2 = 0; i2 < this.A07.size(); i2++) {
                    ((AbstractC56265RzH) this.A07.get(i2)).A0A(canvas, f);
                }
            }
            Path path = this.A02;
            if (path != null) {
                RectF rectF4 = this.A03;
                float f4 = rectF.left;
                float f5 = rectF.top;
                canvas.translate(f4, f5);
                canvas.saveLayer(rectF4, c6qr.A01(PorterDuff.Mode.DST_IN));
                A04(canvas, rectF4);
                float f6 = -f4;
                float f7 = -f5;
                canvas.translate(f6, f7);
                canvas.concat(matrix3);
                canvas.drawPath(path, c6qr.A01(null));
                canvas.restore();
                canvas.translate(f6, f7);
            }
            AbstractC56265RzH abstractC56265RzH = this.A05;
            if (abstractC56265RzH != null) {
                RectF rectF5 = this.A03;
                float f8 = rectF.left;
                float f9 = rectF.top;
                byte b = abstractC56263RzF.A02;
                if (b == 1) {
                    mode = PorterDuff.Mode.DST_IN;
                } else if (b == 2) {
                    mode = PorterDuff.Mode.DST_OUT;
                } else {
                    paintA01 = null;
                    canvas.translate(f8, f9);
                    canvas.saveLayer(rectF5, paintA01);
                    A04(canvas, rectF5);
                    canvas.translate(-f8, -f9);
                    abstractC56265RzH.A0A(canvas, f);
                    canvas.restore();
                }
                paintA01 = c6qr.A01(mode);
                canvas.translate(f8, f9);
                canvas.saveLayer(rectF5, paintA01);
                A04(canvas, rectF5);
                canvas.translate(-f8, -f9);
                abstractC56265RzH.A0A(canvas, f);
                canvas.restore();
            }
            canvas.restoreToCount(iSaveLayer);
        }
        canvas.restoreToCount(iSave);
    }

    public void A0B(Matrix matrix, float f, float f2) {
        float f3 = f2;
        float fMax = f;
        RectF rectF = this.A0A;
        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        float f4 = this.A00;
        if (f4 != 0.0f) {
            fMax = Math.max(0.0f, Math.min(f - f4, 1.0f));
        }
        C6QV c6qv = this.A0C;
        Matrix matrix2 = this.A09;
        matrix2.reset();
        if (matrix != null) {
            matrix2.preConcat(matrix);
        }
        AbstractC56263RzF abstractC56263RzF = c6qv.A03;
        float f5 = abstractC56263RzF.A0I;
        C7JE c7je = abstractC56263RzF.A0p;
        C6QR c6qr = c6qv.A04;
        AbstractC57168Sha abstractC57168Sha = c6qr.A0E;
        matrix2.preTranslate(C6QZ.A00(c7je, f5, fMax, abstractC57168Sha.A00) * c6qr.A00, 0.0f);
        matrix2.preTranslate(0.0f, C6QZ.A00(abstractC56263RzF.A0q, abstractC56263RzF.A0J, fMax, abstractC57168Sha.A00) * c6qr.A00);
        C7JD c7jd = abstractC56263RzF.A0b;
        if (c7jd != null) {
            Path path = c6qv.A00;
            PathMeasure pathMeasure = c6qv.A01;
            float[] fArr = c6qv.A02;
            C158697cP c158697cP = ((C158697cP[]) c7jd.A00)[0];
            if (path.isEmpty()) {
                float f6 = c6qr.A00;
                int iA01 = 0;
                for (int i = 0; i < c158697cP.A02.length; i++) {
                    iA01 = AbstractC133766Qb.A01(path, c158697cP, f6, f6, i, iA01);
                    pathMeasure.setPath(path, false);
                    fArr[i] = pathMeasure.getLength();
                }
            }
            float f7 = abstractC57168Sha.A00;
            float f8 = c6qr.A00;
            C6QS c6qs = c6qr.A03;
            float[] fArr2 = c6qs.A08;
            if (fArr2 == null) {
                fArr2 = new float[2];
                c6qs.A08 = fArr2;
            }
            float[] fArr3 = ((C7Pn) c7jd).A00;
            int length = fArr3.length;
            int iA02 = AbstractC133766Qb.A02(fArr3, fMax, length);
            C158697cP c158697cP2 = ((C158697cP[]) c7jd.A00)[0];
            if (iA02 >= 0 || (iA02 = -(iA02 + 1)) == 0 || iA02 == length) {
                A05(c158697cP2, fArr2, f8, f8, iA02);
                matrix2.preTranslate(fArr2[0], fArr2[1]);
            } else {
                float f9 = fArr[iA02];
                if (f9 == 0.0f) {
                    iA02--;
                    A05(c158697cP2, fArr2, f8, f8, iA02);
                    matrix2.preTranslate(fArr2[0], fArr2[1]);
                } else {
                    C7QW[] c7qwArr = c7jd.A01;
                    int i2 = iA02 - 1;
                    float fA00 = AbstractC133766Qb.A00(c7qwArr[i2], fArr3[i2], fArr3[iA02], fMax, f7);
                    if (fA00 == 0.0f) {
                        A05(c158697cP2, fArr2, f8, f8, i2);
                    } else {
                        float f10 = fArr[i2];
                        pathMeasure.getPosTan(f10 + ((f9 - f10) * fA00), fArr2, null);
                    }
                    matrix2.preTranslate(fArr2[0], fArr2[1]);
                }
            }
        }
        matrix2.preRotate((float) Math.toDegrees(C6QZ.A00(abstractC56263RzF.A0k, abstractC56263RzF.A08, fMax, abstractC57168Sha.A00)));
        C158687cO c158687cO = abstractC56263RzF.A0h;
        C7JD c7jd2 = abstractC56263RzF.A0c;
        float f11 = abstractC57168Sha.A00;
        C6QS c6qs2 = c6qr.A03;
        C158687cO c158687cO2 = c6qs2.A06;
        if (c158687cO2 == null) {
            c158687cO2 = new C158687cO();
            c6qs2.A06 = c158687cO2;
        }
        C158687cO c158687cO3 = (C158687cO) AbstractC133756Qa.A00(c158687cO, c158687cO2, c7jd2, fMax, f11);
        if (c158687cO3 != null) {
            matrix2.preScale(c158687cO3.A00, c158687cO3.A01);
        }
        C158687cO c158687cO4 = abstractC56263RzF.A0g;
        C7JD c7jd3 = abstractC56263RzF.A0X;
        float f12 = abstractC57168Sha.A00;
        C158687cO c158687cO5 = c6qs2.A06;
        if (c158687cO5 == null) {
            c158687cO5 = new C158687cO();
            c6qs2.A06 = c158687cO5;
        }
        C158687cO c158687cO6 = (C158687cO) AbstractC133756Qa.A00(c158687cO4, c158687cO5, c7jd3, fMax, f12);
        if (c158687cO6 != null) {
            float f13 = -c158687cO6.A00;
            float f14 = c6qr.A00;
            matrix2.preTranslate(f13 * f14, (-c158687cO6.A01) * f14);
        }
        AbstractC56263RzF abstractC56263RzF2 = this.A04;
        float f15 = abstractC56263RzF2.A06;
        C7JE c7je2 = abstractC56263RzF2.A0j;
        C6QR c6qr2 = this.A0B;
        AbstractC57168Sha abstractC57168Sha2 = c6qr2.A0E;
        this.A01 = (int) (((int) (C6QZ.A00(c7je2, f15, fMax, abstractC57168Sha2.A00) * 255.0f)) * (f2 / 255.0f));
        if (fMax >= abstractC56263RzF2.A04 && fMax <= abstractC56263RzF2.A0E) {
            A08(fMax);
        }
        A0C(rectF);
        if (!rectF.isEmpty()) {
            matrix2.mapRect(rectF);
        }
        C6QT c6qt = c6qr2.A04;
        if (c6qt.A08) {
            c6qt.A09.add(Integer.valueOf(abstractC56263RzF2.A0M));
        }
        AbstractC56265RzH abstractC56265RzH = this.A06;
        if (abstractC56265RzH != null) {
            if (this instanceof C6QW) {
                f3 = this.A01;
            }
            abstractC56265RzH.A0B(matrix2, fMax, f3);
        } else {
            AbstractC56265RzH[] abstractC56265RzHArr = this.A08;
            if (abstractC56265RzHArr != null) {
                for (AbstractC56265RzH abstractC56265RzH2 : abstractC56265RzHArr) {
                    abstractC56265RzH2.A0B(matrix2, fMax, this instanceof C6QW ? this.A01 : f3);
                }
            }
        }
        C158697cP c158697cP3 = abstractC56263RzF2.A0e;
        C7JD c7jd4 = abstractC56263RzF2.A0Y;
        C158697cP c158697cPA00 = c6qr2.A03.A00();
        Path path2 = this.A02;
        float f16 = abstractC57168Sha2.A00;
        float f17 = c6qr2.A00;
        this.A02 = AbstractC133766Qb.A03(path2, c7jd4, c158697cP3, c158697cPA00, fMax, f16, f17, f17);
    }

    public void A0C(RectF rectF) {
        float width;
        float height;
        float f;
        float height2;
        if (this instanceof S2F) {
            S2F s2f = (S2F) this;
            try {
                C6QR c6qr = s2f.A0B;
                Bitmap bitmap = c6qr.A02(s2f.A04.A0L).A00;
                if (bitmap == null || bitmap.isRecycled()) {
                    return;
                }
                width = bitmap.getWidth() * c6qr.A00 * s2f.A00;
                height = bitmap.getHeight() * c6qr.A00;
                f = s2f.A01;
            } catch (C79373mT unused) {
                return;
            }
        } else {
            if (this instanceof SHO) {
                SHO sho = (SHO) this;
                Path path = sho.A05;
                if (path != null) {
                    path.computeBounds(rectF, false);
                    float f2 = rectF.left;
                    float f3 = sho.A00 / 2.0f;
                    rectF.set((f2 - f3) - 1.0f, (rectF.top - f3) - 1.0f, rectF.right + f3 + 1.0f, rectF.bottom + f3 + 1.0f);
                    return;
                }
                return;
            }
            if (this instanceof SHQ) {
                SHQ shq = (SHQ) this;
                C24750yX.A0G(rectF, 0);
                StaticLayout staticLayout = shq.A02;
                if (staticLayout != null) {
                    width = staticLayout.getWidth();
                    StaticLayout staticLayout2 = shq.A02;
                    if (staticLayout2 != null) {
                        height2 = staticLayout2.getHeight();
                        rectF.set(0.0f, 0.0f, width, height2);
                    }
                }
                C24750yX.A0O("textLayout");
                throw C0RU.createAndThrow();
            }
            SHP shp = (SHP) this;
            C24750yX.A0G(rectF, 0);
            Bitmap bitmapA00 = SHP.A00(shp);
            if (bitmapA00 == null) {
                return;
            }
            float width2 = bitmapA00.getWidth();
            C6QR c6qr2 = shp.A0B;
            width = width2 * c6qr2.A00 * shp.A01;
            height = bitmapA00.getHeight() * c6qr2.A00;
            f = shp.A02;
        }
        height2 = height * f;
        rectF.set(0.0f, 0.0f, width, height2);
    }
}
