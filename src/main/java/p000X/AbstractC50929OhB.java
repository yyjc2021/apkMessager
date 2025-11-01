package p000X;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.OhB */
/* loaded from: classes10.dex */
public abstract class AbstractC50929OhB implements InterfaceC55614Rlb, InterfaceC163447kT, InterfaceC165237nb {
    public float A00;
    public BlurMaskFilter A01;
    public C127705zx A02;
    public QIV A03;
    public AbstractC50929OhB A04;
    public AbstractC50929OhB A05;
    public boolean A06;
    public List A07;
    public final Matrix A08;
    public final Paint A0A;
    public final Paint A0B;
    public final RectF A0D;
    public final RectF A0E;
    public final RectF A0F;
    public final RectF A0G;
    public final C5MC A0H;
    public final C127665zt A0I;
    public final C5NA A0J;
    public final List A0K;
    public final Paint A0N;
    public final Paint A0O;
    public final RectF A0P;
    public final Path A0C = AbstractC36435HSq.A0W();
    public final Matrix A0M = AbstractC36435HSq.A0T();
    public final Matrix A0L = AbstractC36435HSq.A0T();
    public final Paint A09 = new C127655zs(1);

    public AbstractC50929OhB(C5MC c5mc, C5NA c5na) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        C127655zs c127655zs = new C127655zs(1);
        AbstractC36437HSs.A1E(c127655zs, mode);
        this.A0A = c127655zs;
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        C127655zs c127655zs2 = new C127655zs(1);
        AbstractC36437HSs.A1E(c127655zs2, mode2);
        this.A0B = c127655zs2;
        C127655zs c127655zs3 = new C127655zs(1);
        this.A0O = c127655zs3;
        PorterDuff.Mode mode3 = PorterDuff.Mode.CLEAR;
        C127655zs c127655zs4 = new C127655zs();
        AbstractC36437HSs.A1E(c127655zs4, mode3);
        this.A0N = c127655zs4;
        this.A0F = AbstractC36435HSq.A0a();
        this.A0P = AbstractC36435HSq.A0a();
        this.A0D = AbstractC36435HSq.A0a();
        this.A0E = AbstractC36435HSq.A0a();
        this.A0G = AbstractC36435HSq.A0a();
        this.A08 = AbstractC36435HSq.A0T();
        this.A0K = AnonymousClass001.A0t();
        this.A06 = true;
        this.A00 = 0.0f;
        this.A0H = c5mc;
        this.A0J = c5na;
        AbstractC36437HSs.A1E(c127655zs3, c5na.A0I == C0RG.A0C ? PorterDuff.Mode.DST_OUT : PorterDuff.Mode.DST_IN);
        C127665zt c127665zt = new C127665zt(c5na.A0D);
        this.A0I = c127665zt;
        c127665zt.A02(this);
        List list = c5na.A0M;
        if (list != null && !list.isEmpty()) {
            QIV qiv = new QIV(list);
            this.A03 = qiv;
            Iterator it = qiv.A00.iterator();
            while (it.hasNext()) {
                ((AbstractC50930OhC) it.next()).A0B(this);
            }
            for (AbstractC50930OhC abstractC50930OhC : this.A03.A02) {
                A0A(abstractC50930OhC);
                abstractC50930OhC.A0B(this);
            }
        }
        List list2 = this.A0J.A0L;
        if (list2.isEmpty()) {
            if (true != this.A06) {
                this.A06 = true;
                this.A0H.invalidateSelf();
                return;
            }
            return;
        }
        C127705zx c127705zx = new C127705zx(list2);
        this.A02 = c127705zx;
        c127705zx.A03 = true;
        c127705zx.A0B(new InterfaceC55614Rlb() { // from class: X.604
            @Override // p000X.InterfaceC55614Rlb
            public final void CdE() {
                AbstractC50929OhB abstractC50929OhB = this.A00;
                boolean zA1O = AnonymousClass001.A1O((abstractC50929OhB.A02.A0D() > 1.0f ? 1 : (abstractC50929OhB.A02.A0D() == 1.0f ? 0 : -1)));
                if (zA1O != abstractC50929OhB.A06) {
                    abstractC50929OhB.A06 = zA1O;
                    abstractC50929OhB.A0H.invalidateSelf();
                }
            }
        });
        boolean z = AbstractC50930OhC.A01(this.A02) == 1.0f;
        if (z != this.A06) {
            this.A06 = z;
            this.A0H.invalidateSelf();
        }
        A0A(this.A02);
    }

    @NeverInline
    public static Path A00(Matrix matrix, AbstractC50930OhC abstractC50930OhC, AbstractC50929OhB abstractC50929OhB) {
        Path path = (Path) abstractC50930OhC.A06();
        Path path2 = abstractC50929OhB.A0C;
        path2.set(path);
        path2.transform(matrix);
        return path2;
    }

    private void A01() {
        if (this.A07 == null) {
            AbstractC50929OhB abstractC50929OhB = this.A05;
            if (abstractC50929OhB == null) {
                this.A07 = Collections.emptyList();
                return;
            }
            this.A07 = AnonymousClass001.A0t();
            do {
                this.A07.add(abstractC50929OhB);
                abstractC50929OhB = abstractC50929OhB.A05;
            } while (abstractC50929OhB != null);
        }
    }

    @NeverInline
    private void A02(Canvas canvas) {
        RectF rectF = this.A0F;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.A0N);
    }

    @NeverInline
    public static void A03(Paint paint, AbstractC50930OhC abstractC50930OhC) {
        paint.setAlpha((int) (((Number) abstractC50930OhC.A06()).intValue() * 2.55f));
    }

    public C52361Plz A06() {
        return this.A0J.A0E;
    }

    public QJw A07() {
        return this.A0J.A0F;
    }

    public void A08(float f) {
        C127665zt c127665zt = this.A0I;
        AbstractC50930OhC abstractC50930OhC = c127665zt.A02;
        if (abstractC50930OhC != null) {
            abstractC50930OhC.A0A(f);
        }
        AbstractC50930OhC abstractC50930OhC2 = c127665zt.A06;
        if (abstractC50930OhC2 != null) {
            abstractC50930OhC2.A0A(f);
        }
        AbstractC50930OhC abstractC50930OhC3 = c127665zt.A01;
        if (abstractC50930OhC3 != null) {
            abstractC50930OhC3.A0A(f);
        }
        AbstractC50930OhC abstractC50930OhC4 = c127665zt.A00;
        if (abstractC50930OhC4 != null) {
            abstractC50930OhC4.A0A(f);
        }
        AbstractC50930OhC abstractC50930OhC5 = c127665zt.A03;
        if (abstractC50930OhC5 != null) {
            abstractC50930OhC5.A0A(f);
        }
        AbstractC50930OhC abstractC50930OhC6 = c127665zt.A05;
        if (abstractC50930OhC6 != null) {
            abstractC50930OhC6.A0A(f);
        }
        AbstractC50930OhC abstractC50930OhC7 = c127665zt.A04;
        if (abstractC50930OhC7 != null) {
            abstractC50930OhC7.A0A(f);
        }
        C127705zx c127705zx = c127665zt.A07;
        if (c127705zx != null) {
            c127705zx.A0A(f);
        }
        C127705zx c127705zx2 = c127665zt.A08;
        if (c127705zx2 != null) {
            c127705zx2.A0A(f);
        }
        QIV qiv = this.A03;
        if (qiv != null) {
            int i = 0;
            while (true) {
                List list = qiv.A00;
                if (i >= list.size()) {
                    break;
                }
                ((AbstractC50930OhC) list.get(i)).A0A(f);
                i++;
            }
        }
        C127705zx c127705zx3 = this.A02;
        if (c127705zx3 != null) {
            c127705zx3.A0A(f);
        }
        AbstractC50929OhB abstractC50929OhB = this.A04;
        if (abstractC50929OhB != null) {
            abstractC50929OhB.A08(f);
        }
        List list2 = this.A0K;
        list2.size();
        for (int i2 = 0; i2 < list2.size(); i2++) {
            ((AbstractC50930OhC) list2.get(i2)).A0A(f);
        }
        list2.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:370:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x0427 A[PHI: r11
      0x0427: PHI (r11v12 android.graphics.Typeface) = (r11v1 android.graphics.Typeface), (r11v18 android.graphics.Typeface) binds: [B:542:0x05e8, B:468:0x0425] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:545:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0145 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:583:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:584:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A09(Canvas canvas, Matrix matrix, int i) {
        Paint paint;
        int iA01;
        Paint paint2;
        int iA012;
        int iA1N;
        String string;
        Paint paint3;
        ArrayList arrayListA0y;
        Paint paint4;
        Paint paint5;
        Number number;
        C7Z2 c7z2;
        Bitmap bitmapA02;
        String str;
        String str2;
        Bitmap bitmapDecodeStream;
        if (this instanceof C51573Ovf) {
            C51573Ovf c51573Ovf = (C51573Ovf) this;
            AbstractC50930OhC abstractC50930OhC = c51573Ovf.A01;
            if (abstractC50930OhC == null || (bitmapA02 = (Bitmap) abstractC50930OhC.A06()) == null) {
                String str3 = c51573Ovf.A0J.A0K;
                C5MC c5mc = c51573Ovf.A0H;
                QJL qjl = c5mc.A0E;
                if (qjl != null) {
                    Drawable.Callback callback = c5mc.getCallback();
                    Context applicationContext = null;
                    if (callback != null && (callback instanceof View)) {
                        applicationContext = ((View) callback).getContext();
                    }
                    Context context = qjl.A00;
                    if (context instanceof Application) {
                        applicationContext = applicationContext.getApplicationContext();
                    }
                    if (applicationContext != context) {
                        c5mc.A0E = null;
                    }
                }
                QJL qjl2 = c5mc.A0E;
                if (qjl2 == null) {
                    Drawable.Callback callback2 = c5mc.getCallback();
                    String strA0M = c5mc.A0K;
                    Map mapA01 = c5mc.A0D.A01();
                    qjl2 = new QJL();
                    if (!TextUtils.isEmpty(strA0M) && strA0M.charAt(strA0M.length() - 1) != '/') {
                        strA0M = AbstractC10760Rg.A0M(strA0M, '/');
                    }
                    qjl2.A01 = strA0M;
                    qjl2.A02 = mapA01;
                    qjl2.A00 = !(callback2 instanceof View) ? null : ((View) callback2).getContext().getApplicationContext();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c5mc.A0E = qjl2;
                }
                C7Z2 c7z22 = (C7Z2) qjl2.A02.get(str3);
                if (c7z22 == null) {
                    c7z2 = c51573Ovf.A05;
                    if (c7z2 != null) {
                        return;
                    }
                    bitmapA02 = c7z2.A02;
                    if (bitmapA02 == null) {
                        return;
                    }
                } else {
                    bitmapA02 = c7z22.A02;
                    if (bitmapA02 != null) {
                        if (bitmapA02 == null) {
                        }
                        if (bitmapA02 == null) {
                        }
                    } else {
                        Context context2 = qjl2.A00;
                        if (context2 != null) {
                            String str4 = c7z22.A04;
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inScaled = true;
                            options.inDensity = 160;
                            if (!str4.startsWith("data:") || str4.indexOf("base64,") <= 0) {
                                try {
                                    str2 = qjl2.A01;
                                } catch (IOException e) {
                                    e = e;
                                    str = "Unable to open asset.";
                                    QSc.A01(str, e);
                                    c7z2 = c51573Ovf.A05;
                                    if (c7z2 != null) {
                                    }
                                }
                                if (TextUtils.isEmpty(str2)) {
                                    throw AnonymousClass001.A0P("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                                }
                                try {
                                    bitmapDecodeStream = BitmapFactory.decodeStream(context2.getAssets().open(AbstractC10760Rg.A0Z(str2, str4)), null, options);
                                } catch (IllegalArgumentException e2) {
                                    QSc.A01(AbstractC10760Rg.A0k("Unable to decode image `", str3, "`."), e2);
                                }
                                if (bitmapDecodeStream == null) {
                                    QSc.A00(AbstractC10760Rg.A0k("Decoded image `", str3, "` is null."));
                                } else {
                                    bitmapA02 = AbstractC111935Mk.A02(bitmapDecodeStream, c7z22.A01, c7z22.A00);
                                    synchronized (QJL.A03) {
                                        ((C7Z2) qjl2.A02.get(str3)).A02 = bitmapA02;
                                    }
                                    if (bitmapA02 == null) {
                                    }
                                    if (bitmapA02 == null) {
                                    }
                                }
                            } else {
                                try {
                                    byte[] bArrDecode = Base64.decode(AnonymousClass001.A0W(str4.indexOf(44), str4), 0);
                                    bitmapA02 = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                                    synchronized (QJL.A03) {
                                    }
                                } catch (IllegalArgumentException e3) {
                                    e = e3;
                                    str = "data URL did not have correct base64 format.";
                                    QSc.A01(str, e);
                                    c7z2 = c51573Ovf.A05;
                                    if (c7z2 != null) {
                                    }
                                }
                            }
                        }
                        c7z2 = c51573Ovf.A05;
                        if (c7z2 != null) {
                        }
                    }
                }
            }
            if (bitmapA02.isRecycled() || c51573Ovf.A05 == null) {
                return;
            }
            float fA00 = AbstractC111935Mk.A00();
            Paint paint6 = c51573Ovf.A02;
            paint6.setAlpha(i);
            AbstractC50864Ofz.A1L(paint6, c51573Ovf.A00);
            canvas.save();
            canvas.concat(matrix);
            Rect rect = c51573Ovf.A04;
            rect.set(0, 0, bitmapA02.getWidth(), bitmapA02.getHeight());
            Rect rect2 = c51573Ovf.A03;
            rect2.set(0, 0, (int) (bitmapA02.getWidth() * fA00), (int) (bitmapA02.getHeight() * fA00));
            canvas.drawBitmap(bitmapA02, rect, rect2, paint6);
        } else {
            if (this instanceof C51574Ovg) {
                C51574Ovg c51574Ovg = (C51574Ovg) this;
                C5NA c5na = c51574Ovg.A04;
                int i2 = c5na.A04;
                int iAlpha = Color.alpha(i2);
                if (iAlpha != 0) {
                    AbstractC50930OhC abstractC50930OhC2 = c51574Ovg.A00;
                    if (abstractC50930OhC2 == null || (number = (Number) abstractC50930OhC2.A06()) == null) {
                        paint5 = c51574Ovg.A02;
                        paint5.setColor(i2);
                    } else {
                        paint5 = c51574Ovg.A02;
                        paint5.setColor(number.intValue());
                    }
                    int iA013 = (int) ((i / 255.0f) * (((iAlpha / 255.0f) * (c51574Ovg.A0I.A02 == null ? 100 : AnonymousClass001.A01(r0.A06()))) / 100.0f) * 255.0f);
                    paint5.setAlpha(iA013);
                    AbstractC50864Ofz.A1L(paint5, c51574Ovg.A01);
                    if (iA013 > 0) {
                        float[] fArr = c51574Ovg.A05;
                        fArr[0] = 0.0f;
                        fArr[1] = 0.0f;
                        float f = c5na.A06;
                        fArr[2] = f;
                        fArr[3] = 0.0f;
                        fArr[4] = f;
                        float f2 = c5na.A05;
                        fArr[5] = f2;
                        fArr[6] = 0.0f;
                        fArr[7] = f2;
                        matrix.mapPoints(fArr);
                        Path path = c51574Ovg.A03;
                        path.reset();
                        path.moveTo(fArr[0], fArr[1]);
                        path.lineTo(fArr[2], fArr[3]);
                        path.lineTo(fArr[4], fArr[5]);
                        path.lineTo(fArr[6], fArr[7]);
                        AbstractC36440HSv.A0o(canvas, paint5, path, fArr[0], fArr[1]);
                        return;
                    }
                    return;
                }
                return;
            }
            C51575Ovh c51575Ovh = (C51575Ovh) this;
            C53565QOh c53565QOh = (C53565QOh) c51575Ovh.A0H.A06();
            C111875Me c111875Me = c51575Ovh.A0F;
            C52525Pos c52525Pos = (C52525Pos) c111875Me.A0A.get(c53565QOh.A0A);
            if (c52525Pos == null) {
                return;
            }
            canvas.save();
            canvas.concat(matrix);
            AbstractC50930OhC abstractC50930OhC3 = c51575Ovh.A01;
            if (abstractC50930OhC3 == null && (abstractC50930OhC3 = c51575Ovh.A00) == null) {
                paint = c51575Ovh.A0B;
                iA01 = c53565QOh.A04;
            } else {
                paint = c51575Ovh.A0B;
                iA01 = AnonymousClass001.A01(abstractC50930OhC3.A06());
            }
            paint.setColor(iA01);
            AbstractC50930OhC abstractC50930OhC4 = c51575Ovh.A03;
            if (abstractC50930OhC4 == null && (abstractC50930OhC4 = c51575Ovh.A02) == null) {
                paint2 = c51575Ovh.A0C;
                iA012 = c53565QOh.A05;
            } else {
                paint2 = c51575Ovh.A0C;
                iA012 = AnonymousClass001.A01(abstractC50930OhC4.A06());
            }
            paint2.setColor(iA012);
            AbstractC50930OhC abstractC50930OhC5 = ((AbstractC50929OhB) c51575Ovh).A0I.A02;
            int iA014 = ((((abstractC50930OhC5 == null ? 100 : AnonymousClass001.A01(abstractC50930OhC5.A06())) * 255) / 100) * i) / 255;
            paint.setAlpha(iA014);
            paint2.setAlpha(iA014);
            AbstractC50930OhC abstractC50930OhC6 = c51575Ovh.A05;
            paint2.setStrokeWidth((abstractC50930OhC6 == null && (abstractC50930OhC6 = c51575Ovh.A04) == null) ? c53565QOh.A03 * AbstractC111935Mk.A00() : AbstractC50930OhC.A01(abstractC50930OhC6));
            C5MC c5mc2 = c51575Ovh.A0G;
            if (c5mc2.A0D.A07.A00() > 0) {
                AbstractC50930OhC abstractC50930OhC7 = c51575Ovh.A06;
                float fA01 = (abstractC50930OhC7 != null ? AbstractC50930OhC.A01(abstractC50930OhC7) : c53565QOh.A02) / 100.0f;
                AbstractC111935Mk.A01(matrix);
                List listAsList = Arrays.asList(c53565QOh.A0B.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
                int size = listAsList.size();
                float fA012 = c53565QOh.A06 / 10.0f;
                AbstractC50930OhC abstractC50930OhC8 = c51575Ovh.A08;
                if (abstractC50930OhC8 != null || (abstractC50930OhC8 = c51575Ovh.A07) != null) {
                    fA012 += AbstractC50930OhC.A01(abstractC50930OhC8);
                }
                int i3 = 0;
                int i4 = -1;
                while (true) {
                    int i5 = i3;
                    if (i5 >= size) {
                        break;
                    }
                    String strA0i = AbstractC44811L6q.A0i(listAsList, i5);
                    PointF pointF = c53565QOh.A08;
                    List listA01 = C51575Ovh.A01(c52525Pos, c51575Ovh, strA0i, pointF == null ? 0.0f : pointF.x, fA01, fA012, true);
                    int i6 = 0;
                    while (true) {
                        int i7 = i6;
                        if (i7 < listA01.size()) {
                            QH8 qh8 = (QH8) listA01.get(i7);
                            i4++;
                            canvas.save();
                            if (C51575Ovh.A05(canvas, c53565QOh, c51575Ovh, qh8.A00, i4)) {
                                String str5 = qh8.A01;
                                for (int i8 = 0; i8 < str5.length(); i8++) {
                                    C7T6 c7t6 = (C7T6) AbstractC07690Bw.A00(c111875Me.A07, AbstractC93734aB.A05(c52525Pos.A02, AnonymousClass001.A04(c52525Pos.A01, str5.charAt(i8) * 31)));
                                    if (c7t6 != null) {
                                        Map map = c51575Ovh.A0K;
                                        if (map.containsKey(c7t6)) {
                                            arrayListA0y = AbstractC44810L6p.A0y(c7t6, map);
                                        } else {
                                            List list = c7t6.A04;
                                            int size2 = list.size();
                                            ArrayList arrayListA0u = AnonymousClass001.A0u(size2);
                                            for (int i9 = 0; i9 < size2; i9++) {
                                                arrayListA0u.add(new AnonymousClass605(c111875Me, c5mc2, (C5NK) list.get(i9), c51575Ovh));
                                            }
                                            map.put(c7t6, arrayListA0u);
                                            arrayListA0y = arrayListA0u;
                                        }
                                        for (int i10 = 0; i10 < arrayListA0y.size(); i10++) {
                                            Path pathB4p = ((AnonymousClass605) arrayListA0y.get(i10)).B4p();
                                            pathB4p.computeBounds(c51575Ovh.A0D, false);
                                            Matrix matrix2 = c51575Ovh.A0A;
                                            matrix2.reset();
                                            matrix2.preTranslate(0.0f, (-c53565QOh.A00) * AbstractC111935Mk.A00());
                                            matrix2.preScale(fA01, fA01);
                                            pathB4p.transform(matrix2);
                                            if (c53565QOh.A0C) {
                                                C51575Ovh.A02(canvas, paint, pathB4p);
                                                paint4 = paint2;
                                            } else {
                                                C51575Ovh.A02(canvas, paint2, pathB4p);
                                                paint4 = paint;
                                            }
                                            C51575Ovh.A02(canvas, paint4, pathB4p);
                                        }
                                        canvas.translate((((float) c7t6.A01) * fA01 * AbstractC111935Mk.A00()) + fA012, 0.0f);
                                    }
                                }
                            }
                            canvas.restore();
                            i6++;
                        }
                    }
                    i3++;
                }
            } else {
                AbstractC50930OhC abstractC50930OhC9 = c51575Ovh.A09;
                if (abstractC50930OhC9 == null || (typefaceCreate = (Typeface) abstractC50930OhC9.A06()) == null) {
                    C7RT c7rtA00 = C5MC.A00(c5mc2);
                    if (c7rtA00 != null) {
                        C53589QQc c53589QQc = c7rtA00.A01;
                        String str6 = c52525Pos.A01;
                        String str7 = c52525Pos.A02;
                        c53589QQc.A00 = str6;
                        c53589QQc.A01 = str7;
                        Map map2 = c7rtA00.A04;
                        Typeface typefaceCreate = (Typeface) map2.get(c53589QQc);
                        if (typefaceCreate == null) {
                            String str8 = c52525Pos.A01;
                            Map map3 = c7rtA00.A03;
                            typefaceCreate = (Typeface) map3.get(str8);
                            if (typefaceCreate == null && (typefaceCreate = c52525Pos.A00) == null) {
                                typefaceCreate = Typeface.createFromAsset(c7rtA00.A00, AbstractC10760Rg.A0k("fonts/", str8, c7rtA00.A02));
                                map3.put(str8, typefaceCreate);
                            }
                            boolean zContains = str7.contains("Italic");
                            boolean zContains2 = str7.contains("Bold");
                            if (zContains) {
                                iA1N = 2;
                                if (zContains2) {
                                    iA1N = 3;
                                }
                            } else {
                                iA1N = AnonymousClass001.A1N(zContains2 ? 1 : 0);
                            }
                            if (typefaceCreate.getStyle() != iA1N) {
                                typefaceCreate = Typeface.create(typefaceCreate, iA1N);
                            }
                            map2.put(c53589QQc, typefaceCreate);
                        }
                        if (typefaceCreate == null) {
                            typefaceCreate = c52525Pos.A00;
                        }
                        if (typefaceCreate != null) {
                            String str9 = c53565QOh.A0B;
                            paint.setTypeface(typefaceCreate);
                            AbstractC50930OhC abstractC50930OhC10 = c51575Ovh.A06;
                            float fA013 = abstractC50930OhC10 != null ? AbstractC50930OhC.A01(abstractC50930OhC10) : c53565QOh.A02;
                            paint.setTextSize(AbstractC111935Mk.A00() * fA013);
                            paint2.setTypeface(paint.getTypeface());
                            paint2.setTextSize(paint.getTextSize());
                            float fA014 = c53565QOh.A06 / 10.0f;
                            AbstractC50930OhC abstractC50930OhC11 = c51575Ovh.A08;
                            if (abstractC50930OhC11 != null || (abstractC50930OhC11 = c51575Ovh.A07) != null) {
                                fA014 += AbstractC50930OhC.A01(abstractC50930OhC11);
                            }
                            float fA002 = ((fA014 * AbstractC111935Mk.A00()) * fA013) / 100.0f;
                            List listAsList2 = Arrays.asList(str9.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
                            int size3 = listAsList2.size();
                            int i11 = -1;
                            for (int i12 = 0; i12 < size3; i12++) {
                                String strA0i2 = AbstractC44811L6q.A0i(listAsList2, i12);
                                PointF pointF2 = c53565QOh.A08;
                                List listA012 = C51575Ovh.A01(c52525Pos, c51575Ovh, strA0i2, pointF2 == null ? 0.0f : pointF2.x, 0.0f, fA002, false);
                                for (int i13 = 0; i13 < listA012.size(); i13++) {
                                    QH8 qh82 = (QH8) listA012.get(i13);
                                    i11++;
                                    canvas.save();
                                    if (C51575Ovh.A05(canvas, c53565QOh, c51575Ovh, qh82.A00, i11)) {
                                        String str10 = qh82.A01;
                                        int length = 0;
                                        while (true) {
                                            int length2 = str10.length();
                                            if (length < length2) {
                                                int iCharCount = length;
                                                int iCodePointAt = str10.codePointAt(length);
                                                int iCharCount2 = Character.charCount(iCodePointAt) + length;
                                                while (iCharCount2 < length2) {
                                                    int iCodePointAt2 = str10.codePointAt(iCharCount2);
                                                    if (Character.getType(iCodePointAt2) != 16 && Character.getType(iCodePointAt2) != 27 && Character.getType(iCodePointAt2) != 6 && Character.getType(iCodePointAt2) != 28 && Character.getType(iCodePointAt2) != 8 && Character.getType(iCodePointAt2) != 19) {
                                                        break;
                                                    }
                                                    iCharCount2 += Character.charCount(iCodePointAt2);
                                                    iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
                                                }
                                                AnonymousClass033 anonymousClass033 = c51575Ovh.A0E;
                                                long j = iCodePointAt;
                                                if (anonymousClass033.A02(j) >= 0) {
                                                    string = (String) anonymousClass033.A06(j);
                                                } else {
                                                    StringBuilder sb = c51575Ovh.A0I;
                                                    sb.setLength(0);
                                                    while (true) {
                                                        int i14 = iCharCount;
                                                        if (i14 >= iCharCount2) {
                                                            break;
                                                        }
                                                        int iCodePointAt3 = str10.codePointAt(i14);
                                                        sb.appendCodePoint(iCodePointAt3);
                                                        iCharCount += Character.charCount(iCodePointAt3);
                                                    }
                                                    string = sb.toString();
                                                    anonymousClass033.A0D(j, string);
                                                }
                                                length += string.length();
                                                if (c53565QOh.A0C) {
                                                    C51575Ovh.A04(canvas, paint, string);
                                                    paint3 = paint2;
                                                } else {
                                                    C51575Ovh.A04(canvas, paint2, string);
                                                    paint3 = paint;
                                                }
                                                C51575Ovh.A04(canvas, paint3, string);
                                                canvas.translate(paint.measureText(string) + fA002, 0.0f);
                                            }
                                        }
                                    }
                                    canvas.restore();
                                }
                            }
                        }
                    }
                }
            }
        }
        canvas.restore();
    }

    public void A0A(AbstractC50930OhC abstractC50930OhC) {
        if (abstractC50930OhC != null) {
            this.A0K.add(abstractC50930OhC);
        }
    }

    public void A0B(C127275z8 c127275z8, C127275z8 c127275z82, List list, int i) {
    }

    public void A7t(C50936OhI c50936OhI, Object obj) {
        this.A0I.A04(c50936OhI, obj);
    }

    @Override // p000X.InterfaceC165237nb
    public void APP(Canvas canvas, Matrix matrix, int i) {
        int i2;
        Path pathA00;
        Paint paint;
        Paint paint2;
        Path pathA002;
        Paint paint3;
        QIV qiv;
        Number number;
        if (this.A06) {
            C5NA c5na = this.A0J;
            if (c5na.A0O) {
                return;
            }
            A01();
            Matrix matrix2 = this.A0M;
            matrix2.reset();
            matrix2.set(matrix);
            int size = this.A07.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                } else {
                    matrix2.preConcat(((AbstractC50929OhB) this.A07.get(size)).A0I.A00());
                }
            }
            C127665zt c127665zt = this.A0I;
            AbstractC50930OhC abstractC50930OhC = c127665zt.A02;
            int iIntValue = (int) ((((i / 255.0f) * ((abstractC50930OhC == null || (number = (Number) abstractC50930OhC.A06()) == null) ? 100 : number.intValue())) / 100.0f) * 255.0f);
            if (this.A04 == null && ((qiv = this.A03) == null || qiv.A00.isEmpty())) {
                matrix2.preConcat(c127665zt.A00());
                A09(canvas, matrix2, iIntValue);
                return;
            }
            RectF rectF = this.A0F;
            AcQ(matrix2, rectF, false);
            if (this.A04 != null && c5na.A0I != C0RG.A0C) {
                RectF rectF2 = this.A0E;
                rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                this.A04.AcQ(matrix, rectF2, true);
                if (!rectF.intersect(rectF2)) {
                    rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                }
            }
            matrix2.preConcat(c127665zt.A00());
            RectF rectF3 = this.A0D;
            rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
            QIV qiv2 = this.A03;
            if (qiv2 != null) {
                List list = qiv2.A00;
                if (!list.isEmpty()) {
                    List list2 = qiv2.A01;
                    int size2 = list2.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            C7Qx c7Qx = (C7Qx) list2.get(i3);
                            Path path = (Path) ((AbstractC50930OhC) list.get(i3)).A06();
                            if (path != null) {
                                Path path2 = this.A0C;
                                path2.set(path);
                                path2.transform(matrix2);
                                int iIntValue2 = c7Qx.A02.intValue();
                                if (iIntValue2 == 3 || iIntValue2 == 1 || ((iIntValue2 == 2 || iIntValue2 == 0) && c7Qx.A03)) {
                                    break;
                                }
                                RectF rectF4 = this.A0G;
                                path2.computeBounds(rectF4, false);
                                if (i3 == 0) {
                                    rectF3.set(rectF4);
                                } else {
                                    rectF3.set(Math.min(rectF3.left, rectF4.left), Math.min(rectF3.top, rectF4.top), Math.max(rectF3.right, rectF4.right), Math.max(rectF3.bottom, rectF4.bottom));
                                }
                            }
                            i3++;
                        } else if (!rectF.intersect(rectF3)) {
                            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                    }
                }
            }
            RectF rectF5 = this.A0P;
            rectF5.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
            Matrix matrix3 = this.A0L;
            canvas.getMatrix(matrix3);
            if (!matrix3.isIdentity()) {
                matrix3.invert(matrix3);
                matrix3.mapRect(rectF5);
            }
            if (!rectF.intersect(rectF5)) {
                rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
            if (rectF.width() < 1.0f || rectF.height() < 1.0f) {
                return;
            }
            Paint paint4 = this.A09;
            paint4.setAlpha(255);
            canvas.saveLayer(rectF, paint4);
            A02(canvas);
            A09(canvas, matrix2, iIntValue);
            if (qiv2 != null) {
                List list3 = qiv2.A00;
                if (!list3.isEmpty()) {
                    Paint paint5 = this.A0A;
                    canvas.saveLayer(rectF, paint5);
                    int i4 = 0;
                    while (true) {
                        List list4 = qiv2.A01;
                        if (i4 >= list4.size()) {
                            break;
                        }
                        C7Qx c7Qx2 = (C7Qx) list4.get(i4);
                        AbstractC50930OhC abstractC50930OhC2 = (AbstractC50930OhC) list3.get(i4);
                        AbstractC50930OhC abstractC50930OhC3 = (AbstractC50930OhC) qiv2.A02.get(i4);
                        int iIntValue3 = c7Qx2.A02.intValue();
                        if (iIntValue3 != 3) {
                            if (iIntValue3 != 1) {
                                if (iIntValue3 != 2) {
                                    if (iIntValue3 == 0) {
                                        if (c7Qx2.A03) {
                                            canvas.saveLayer(rectF, paint4);
                                            canvas.drawRect(rectF, paint4);
                                            pathA002 = A00(matrix2, abstractC50930OhC2, this);
                                            A03(paint4, abstractC50930OhC3);
                                            paint3 = this.A0B;
                                        } else {
                                            pathA00 = A00(matrix2, abstractC50930OhC2, this);
                                            paint = paint4;
                                            A03(paint4, abstractC50930OhC3);
                                            canvas.drawPath(pathA00, paint);
                                        }
                                    }
                                } else if (c7Qx2.A03) {
                                    canvas.saveLayer(rectF, paint5);
                                    canvas.drawRect(rectF, paint4);
                                    paint2 = this.A0B;
                                    A03(paint2, abstractC50930OhC3);
                                    canvas.drawPath(A00(matrix2, abstractC50930OhC2, this), paint2);
                                    canvas.restore();
                                } else {
                                    canvas.saveLayer(rectF, paint5);
                                    pathA002 = A00(matrix2, abstractC50930OhC2, this);
                                    paint3 = paint4;
                                    A03(paint4, abstractC50930OhC3);
                                }
                                canvas.drawPath(pathA002, paint3);
                                canvas.restore();
                            } else {
                                if (i4 == 0) {
                                    paint4.setColor(-16777216);
                                    paint4.setAlpha(255);
                                    canvas.drawRect(rectF, paint4);
                                }
                                if (c7Qx2.A03) {
                                    paint2 = this.A0B;
                                    canvas.saveLayer(rectF, paint2);
                                    canvas.drawRect(rectF, paint4);
                                    A03(paint2, abstractC50930OhC3);
                                    canvas.drawPath(A00(matrix2, abstractC50930OhC2, this), paint2);
                                    canvas.restore();
                                } else {
                                    pathA00 = A00(matrix2, abstractC50930OhC2, this);
                                    paint = this.A0B;
                                    canvas.drawPath(pathA00, paint);
                                }
                            }
                        } else if (!list3.isEmpty()) {
                            while (true) {
                                if (i2 >= list4.size()) {
                                    paint4.setAlpha(255);
                                    canvas.drawRect(rectF, paint4);
                                    break;
                                }
                                i2 = ((C7Qx) list4.get(i2)).A02 == C0RG.A0N ? i2 + 1 : 0;
                            }
                        }
                        i4++;
                    }
                    canvas.restore();
                }
            }
            if (this.A04 != null) {
                canvas.saveLayer(rectF, this.A0O);
                A02(canvas);
                this.A04.APP(canvas, matrix, iIntValue);
                canvas.restore();
            }
            canvas.restore();
        }
    }

    public void AcQ(Matrix matrix, RectF rectF, boolean z) {
        this.A0F.set(0.0f, 0.0f, 0.0f, 0.0f);
        A01();
        Matrix matrix2 = this.A08;
        matrix2.set(matrix);
        if (z) {
            List list = this.A07;
            if (list != null) {
                int size = list.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    } else {
                        matrix2.preConcat(((AbstractC50929OhB) this.A07.get(size)).A0I.A00());
                    }
                }
            } else {
                AbstractC50929OhB abstractC50929OhB = this.A05;
                if (abstractC50929OhB != null) {
                    matrix2.preConcat(abstractC50929OhB.A0I.A00());
                }
            }
        }
        matrix2.preConcat(this.A0I.A00());
    }

    @Override // p000X.InterfaceC55614Rlb
    public void CdE() {
        this.A0H.invalidateSelf();
    }

    @Override // p000X.InterfaceC163447kT
    public void CsI(C127275z8 c127275z8, C127275z8 c127275z82, List list, int i) {
        AbstractC50929OhB abstractC50929OhB = this.A04;
        if (abstractC50929OhB != null) {
            String str = abstractC50929OhB.A0J.A0J;
            C127275z8 c127275z83 = new C127275z8(c127275z82);
            c127275z83.A01.add(str);
            if (c127275z8.A01(this.A04.A0J.A0J, i)) {
                AbstractC50929OhB abstractC50929OhB2 = this.A04;
                C127275z8 c127275z84 = new C127275z8(c127275z83);
                c127275z84.A00 = abstractC50929OhB2;
                list.add(c127275z84);
            }
            if (c127275z8.A03(this.A0J.A0J, i)) {
                this.A04.A0B(c127275z8, c127275z83, list, c127275z8.A00(this.A04.A0J.A0J, i) + i);
            }
        }
        String str2 = this.A0J.A0J;
        if (c127275z8.A02(str2, i)) {
            if (!"__container".equals(str2)) {
                C127275z8 c127275z85 = new C127275z8(c127275z82);
                c127275z85.A01.add(str2);
                c127275z82 = c127275z85;
                if (c127275z8.A01(str2, i)) {
                    C127275z8 c127275z86 = new C127275z8(c127275z85);
                    c127275z86.A00 = this;
                    list.add(c127275z86);
                }
            }
            if (c127275z8.A03(str2, i)) {
                A0B(c127275z8, c127275z82, list, i + c127275z8.A00(str2, i));
            }
        }
    }

    @Override // p000X.InterfaceC163437kS
    public void Cxo(List list, List list2) {
    }

    @Override // p000X.InterfaceC163437kS
    public String getName() {
        return this.A0J.A0J;
    }
}
