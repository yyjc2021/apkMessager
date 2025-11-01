package p000X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.5MC */
/* loaded from: classes4.dex */
public final class C5MC extends Drawable implements Animatable, Drawable.Callback {
    public static final List A0Z = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");
    public static final Executor A0a = new ThreadPoolExecutor(0, 2, 35, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new C5MD());
    public float A00;
    public int A01;
    public Bitmap A02;
    public Canvas A03;
    public Matrix A04;
    public Matrix A05;
    public Paint A06;
    public Rect A07;
    public Rect A08;
    public Rect A09;
    public RectF A0A;
    public RectF A0B;
    public RectF A0C;
    public C111875Me A0D;
    public QJL A0E;
    public C127645zr A0F;
    public Integer A0G;
    public Integer A0H;
    public Integer A0I;
    public String A0J;
    public String A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public C7RT A0S;
    public final Matrix A0T;
    public final C5ME A0U;
    public final ArrayList A0V;
    public final Semaphore A0W;
    public final ValueAnimator.AnimatorUpdateListener A0X;
    public final Runnable A0Y;

    public C5MC() {
        C5ME c5me = new C5ME();
        this.A0U = c5me;
        this.A0Q = true;
        this.A0O = false;
        Integer num = C0RG.A00;
        this.A0H = num;
        this.A0V = new ArrayList();
        this.A0M = true;
        this.A01 = 255;
        this.A0L = false;
        this.A0I = num;
        this.A0R = false;
        this.A0T = new Matrix();
        this.A0P = false;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: X.5MF
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C5MC c5mc = this.A00;
                Integer num2 = c5mc.A0G;
                if (num2 == null) {
                    num2 = C60F.A00;
                }
                if (num2 == C0RG.A01) {
                    c5mc.invalidateSelf();
                    return;
                }
                C127645zr c127645zr = c5mc.A0F;
                if (c127645zr != null) {
                    c127645zr.A08(c5mc.A0U.A02());
                }
            }
        };
        this.A0X = animatorUpdateListener;
        this.A0W = new Semaphore(1);
        this.A0Y = new Runnable() { // from class: X.5MG
            public static final String __redex_internal_original_name = "LottieDrawable$$ExternalSyntheticLambda6";

            @Override // java.lang.Runnable
            public final void run() {
                C5MC c5mc = this.A00;
                C127645zr c127645zr = c5mc.A0F;
                if (c127645zr == null) {
                    return;
                }
                try {
                    c5mc.A0W.acquire();
                    c127645zr.A08(c5mc.A0U.A02());
                } catch (InterruptedException unused) {
                } catch (Throwable th) {
                    c5mc.A0W.release();
                    throw th;
                }
                c5mc.A0W.release();
            }
        };
        this.A00 = -3.4028235E38f;
        c5me.addUpdateListener(animatorUpdateListener);
    }

    public static C7RT A00(C5MC c5mc) {
        AssetManager assets;
        if (c5mc.getCallback() == null) {
            return null;
        }
        C7RT c7rt = c5mc.A0S;
        if (c7rt != null) {
            return c7rt;
        }
        Drawable.Callback callback = c5mc.getCallback();
        C7RT c7rt2 = new C7RT();
        c7rt2.A01 = new C53589QQc();
        c7rt2.A04 = AnonymousClass001.A0w();
        c7rt2.A03 = AnonymousClass001.A0w();
        c7rt2.A02 = ".ttf";
        if (callback instanceof View) {
            assets = ((View) callback).getContext().getAssets();
        } else {
            QSc.A00("LottieDrawable must be inside of a view for images to work.");
            assets = null;
        }
        c7rt2.A00 = assets;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c5mc.A0S = c7rt2;
        String str = c5mc.A0J;
        if (str == null) {
            return c7rt2;
        }
        c7rt2.A02 = str;
        return c7rt2;
    }

    @NeverInline
    public static void A01(Rect rect, RectF rectF) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public static void A02(C5MC c5mc) {
        C111875Me c111875Me = c5mc.A0D;
        if (c111875Me != null) {
            C111905Mh c111905Mh = AbstractC111995Mq.A00;
            Rect rect = c111875Me.A05;
            List listEmptyList = Collections.emptyList();
            Integer num = C0RG.A00;
            C127645zr c127645zr = new C127645zr(c111875Me, c5mc, new C5NA(c111875Me, null, null, null, new C5N9(), null, null, num, num, num, "__container", null, listEmptyList, Collections.emptyList(), Collections.emptyList(), 0.0f, 0.0f, rect.width(), rect.height(), 0, 0, 0, -1L, -1L, false), c111875Me.A08);
            c5mc.A0F = c127645zr;
            c127645zr.A01 = c5mc.A0M;
        }
    }

    public static void A03(C5MC c5mc) {
        C111875Me c111875Me = c5mc.A0D;
        if (c111875Me != null) {
            Integer num = c5mc.A0I;
            int i = c111875Me.A04;
            int iIntValue = num.intValue();
            c5mc.A0R = iIntValue != 1 && (iIntValue == 2 || i > 4);
        }
    }

    public static void A04(C5MC c5mc, int i) {
        if (c5mc.A0D == null) {
            c5mc.A0V.add(new K3A(c5mc, i, 0));
        } else {
            c5mc.A0U.A07(i);
        }
    }

    public void A05() {
        C5ME c5me = this.A0U;
        if (c5me.A08) {
            c5me.cancel();
            if (!isVisible()) {
                this.A0H = C0RG.A00;
            }
        }
        this.A0D = null;
        this.A0F = null;
        this.A0E = null;
        this.A00 = -3.4028235E38f;
        c5me.A07 = null;
        c5me.A03 = -2.1474836E9f;
        c5me.A02 = 2.1474836E9f;
        invalidateSelf();
    }

    public void A06() {
        this.A0V.clear();
        C5ME c5me = this.A0U;
        Choreographer.getInstance().removeFrameCallback(c5me);
        c5me.A08 = false;
        Iterator it = c5me.A0C.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorPauseListener) it.next()).onAnimationPause(c5me);
        }
        if (isVisible()) {
            return;
        }
        this.A0H = C0RG.A00;
    }

    public void A07() {
        Integer num;
        float fA04;
        if (this.A0F == null) {
            this.A0V.add(new HW1(this, 1));
            return;
        }
        A03(this);
        if (this.A0Q || this.A0O || this.A0U.getRepeatCount() == 0) {
            if (isVisible()) {
                C5ME c5me = this.A0U;
                c5me.A08 = true;
                boolean z = c5me.A04 < 0.0f;
                Iterator it = c5me.A0B.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationStart(c5me, z);
                }
                float fA03 = (int) (c5me.A04 < 0.0f ? c5me.A03() : c5me.A04());
                if (c5me.A01 != fA03) {
                    c5me.A07(fA03);
                }
                c5me.A06 = 0L;
                c5me.A05 = 0;
                C5ME.A00(c5me);
                num = C0RG.A00;
            } else {
                num = C0RG.A01;
            }
            this.A0H = num;
        }
        if (this.A0Q || this.A0O) {
            return;
        }
        Iterator it2 = A0Z.iterator();
        C157047Xt c157047Xt = null;
        while (it2.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it2);
            C111875Me c111875Me = this.A0D;
            int size = c111875Me.A09.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    c157047Xt = null;
                    break;
                }
                c157047Xt = (C157047Xt) c111875Me.A09.get(i);
                String str = c157047Xt.A01;
                if (str.equalsIgnoreCase(strA0h) || (str.endsWith("\r") && str.substring(0, str.length() - 1).equalsIgnoreCase(strA0h))) {
                    break;
                } else {
                    i++;
                }
            }
            if (c157047Xt != null) {
                break;
            }
        }
        if (c157047Xt != null) {
            fA04 = c157047Xt.A00;
        } else {
            C5ME c5me2 = this.A0U;
            fA04 = c5me2.A04 < 0.0f ? c5me2.A04() : c5me2.A03();
        }
        A04(this, (int) fA04);
        this.A0U.A05();
        if (isVisible()) {
            return;
        }
        this.A0H = C0RG.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0059 A[LOOP:0: B:67:0x0053->B:69:0x0059, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A08() {
        Integer num;
        float fA04;
        Iterator it;
        if (this.A0F == null) {
            this.A0V.add(new HW1(this, 0));
            return;
        }
        A03(this);
        if (this.A0Q || this.A0O || this.A0U.getRepeatCount() == 0) {
            if (isVisible()) {
                C5ME c5me = this.A0U;
                c5me.A08 = true;
                C5ME.A00(c5me);
                c5me.A06 = 0L;
                float f = c5me.A04;
                float f2 = c5me.A00;
                if (f < 0.0f) {
                    if (f2 == c5me.A04()) {
                        fA04 = c5me.A03();
                        c5me.A07(fA04);
                    }
                    it = c5me.A0C.iterator();
                    while (it.hasNext()) {
                        ((Animator.AnimatorPauseListener) it.next()).onAnimationResume(c5me);
                    }
                    num = C0RG.A00;
                } else {
                    if (f2 == c5me.A03()) {
                        fA04 = c5me.A04();
                        c5me.A07(fA04);
                    }
                    it = c5me.A0C.iterator();
                    while (it.hasNext()) {
                    }
                    num = C0RG.A00;
                }
            } else {
                num = C0RG.A0C;
            }
            this.A0H = num;
        }
        if (this.A0Q || this.A0O) {
            return;
        }
        C5ME c5me2 = this.A0U;
        A04(this, (int) (c5me2.A04 < 0.0f ? c5me2.A04() : c5me2.A03()));
        c5me2.A05();
        if (isVisible()) {
            return;
        }
        this.A0H = C0RG.A00;
    }

    @NeverInline
    public void A09(final float f) {
        C111875Me c111875Me = this.A0D;
        if (c111875Me == null) {
            this.A0V.add(new InterfaceC161907hs() { // from class: X.5MI
                @Override // p000X.InterfaceC161907hs
                public final void Ct8() {
                    this.A01.A09(f);
                }
            });
            return;
        }
        C5ME c5me = this.A0U;
        float f2 = c111875Me.A03;
        float f3 = c111875Me.A00;
        PointF pointF = C5NB.A00;
        float f4 = f2 + (f * (f3 - f2));
        if (c5me.A01 != f4) {
            c5me.A07(f4);
        }
    }

    public void A0A(int i) {
        if (this.A0D == null) {
            this.A0V.add(new K3A(this, i, 1));
            return;
        }
        C5ME c5me = this.A0U;
        C5ME.A01(c5me, c5me.A03, i + 0.99f);
    }

    public void A0B(final C127275z8 c127275z8, final C50936OhI c50936OhI, final Object obj) {
        C127645zr c127645zr = this.A0F;
        if (c127645zr == null) {
            this.A0V.add(new InterfaceC161907hs() { // from class: X.5zC
                @Override // p000X.InterfaceC161907hs
                public final void Ct8() {
                    this.A00.A0B(c127275z8, c50936OhI, obj);
                }
            });
            return;
        }
        if (c127275z8 == C127275z8.A02) {
            c127645zr.A7t(c50936OhI, obj);
        } else {
            InterfaceC163447kT interfaceC163447kT = c127275z8.A00;
            if (interfaceC163447kT != null) {
                interfaceC163447kT.A7t(c50936OhI, obj);
            } else {
                ArrayList arrayList = new ArrayList();
                c127645zr.CsI(c127275z8, new C127275z8(new String[0]), arrayList, 0);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((C127275z8) arrayList.get(i)).A00.A7t(c50936OhI, obj);
                }
                if (!(!arrayList.isEmpty())) {
                    return;
                }
            }
        }
        invalidateSelf();
        if (obj == InterfaceC127285z9.A0S) {
            A09(this.A0U.A02());
        }
    }

    public boolean A0C(C111875Me c111875Me) {
        float fMax;
        float fMin;
        if (this.A0D == c111875Me) {
            return false;
        }
        this.A0P = true;
        A05();
        this.A0D = c111875Me;
        A02(this);
        C5ME c5me = this.A0U;
        boolean z = c5me.A07 == null;
        c5me.A07 = c111875Me;
        if (z) {
            fMax = Math.max(c5me.A03, c111875Me.A03);
            fMin = Math.min(c5me.A02, c111875Me.A00);
        } else {
            fMax = (int) c111875Me.A03;
            fMin = (int) c111875Me.A00;
        }
        C5ME.A01(c5me, fMax, fMin);
        float f = c5me.A00;
        c5me.A00 = 0.0f;
        c5me.A01 = 0.0f;
        float f2 = (int) f;
        if (0.0f != f2) {
            c5me.A07(f2);
        }
        c5me.A06();
        A09(c5me.getAnimatedFraction());
        ArrayList arrayList = this.A0V;
        Iterator it = new ArrayList(arrayList).iterator();
        while (it.hasNext()) {
            InterfaceC161907hs interfaceC161907hs = (InterfaceC161907hs) it.next();
            if (interfaceC161907hs != null) {
                interfaceC161907hs.Ct8();
            }
            it.remove();
        }
        arrayList.clear();
        A03(this);
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof ImageView)) {
            return true;
        }
        ImageView imageView = (ImageView) callback;
        imageView.setImageDrawable(null);
        imageView.setImageDrawable(this);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0119 A[Catch: all -> 0x021f, InterruptedException -> 0x023b, TryCatch #2 {InterruptedException -> 0x023b, all -> 0x021f, blocks: (B:94:0x0012, B:96:0x001b, B:98:0x0036, B:99:0x0039, B:101:0x003d, B:103:0x0041, B:105:0x0045, B:106:0x008b, B:108:0x00bd, B:109:0x00cb, B:111:0x0105, B:113:0x010f, B:116:0x012c, B:129:0x0193, B:131:0x0198, B:133:0x019e, B:135:0x01a6, B:137:0x01ae, B:141:0x01c8, B:143:0x01cc, B:144:0x0204, B:139:0x01b6, B:140:0x01bf, B:146:0x0218, B:115:0x0119, B:119:0x0147, B:145:0x0214, B:122:0x014f, B:125:0x0157, B:127:0x0166, B:128:0x018c), top: B:160:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01cc A[Catch: all -> 0x021f, InterruptedException -> 0x023b, TryCatch #2 {InterruptedException -> 0x023b, all -> 0x021f, blocks: (B:94:0x0012, B:96:0x001b, B:98:0x0036, B:99:0x0039, B:101:0x003d, B:103:0x0041, B:105:0x0045, B:106:0x008b, B:108:0x00bd, B:109:0x00cb, B:111:0x0105, B:113:0x010f, B:116:0x012c, B:129:0x0193, B:131:0x0198, B:133:0x019e, B:135:0x01a6, B:137:0x01ae, B:141:0x01c8, B:143:0x01cc, B:144:0x0204, B:139:0x01b6, B:140:0x01bf, B:146:0x0218, B:115:0x0119, B:119:0x0147, B:145:0x0214, B:122:0x014f, B:125:0x0157, B:127:0x0166, B:128:0x018c), top: B:160:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:165:? A[RETURN, SYNTHETIC] */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(Canvas canvas) {
        Bitmap bitmapCreateBitmap;
        C127645zr c127645zr = this.A0F;
        if (c127645zr == null) {
            return;
        }
        Integer num = this.A0G;
        if (num == null) {
            num = C60F.A00;
        }
        boolean z = num == C0RG.A01;
        if (z) {
            try {
                this.A0W.acquire();
                C111875Me c111875Me = this.A0D;
                if (c111875Me != null) {
                    float f = this.A00;
                    float fA02 = this.A0U.A02();
                    this.A00 = fA02;
                    if (Math.abs(fA02 - f) * c111875Me.A00() >= 50.0f) {
                        A09(fA02);
                    }
                }
            } catch (InterruptedException unused) {
                if (!z) {
                    return;
                }
            } catch (Throwable th) {
                if (z) {
                    this.A0W.release();
                    if (c127645zr.A00 != this.A0U.A02()) {
                        A0a.execute(this.A0Y);
                    }
                }
                throw th;
            }
        }
        if (!this.A0R) {
            C127645zr c127645zr2 = this.A0F;
            C111875Me c111875Me2 = this.A0D;
            if (c127645zr2 != null && c111875Me2 != null) {
                Matrix matrix = this.A0T;
                matrix.reset();
                if (!getBounds().isEmpty()) {
                    matrix.preScale(r5.width() / c111875Me2.A05.width(), r5.height() / c111875Me2.A05.height());
                    matrix.preTranslate(r5.left, r5.top);
                }
                c127645zr2.APP(canvas, matrix, this.A01);
            }
        } else if (this.A0D != null) {
            if (this.A03 == null) {
                this.A03 = new Canvas();
                this.A0C = new RectF();
                this.A04 = new Matrix();
                this.A05 = new Matrix();
                this.A07 = new Rect();
                this.A0A = new RectF();
                this.A06 = new C127655zs();
                this.A09 = new Rect();
                this.A08 = new Rect();
                this.A0B = new RectF();
            }
            canvas.getMatrix(this.A04);
            canvas.getClipBounds(this.A07);
            Rect rect = this.A07;
            this.A0A.set(rect.left, rect.top, rect.right, rect.bottom);
            this.A04.mapRect(this.A0A);
            A01(this.A07, this.A0A);
            boolean z2 = this.A0M;
            RectF rectF = this.A0C;
            if (z2) {
                rectF.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
            } else {
                c127645zr.AcQ(null, rectF, false);
            }
            this.A04.mapRect(this.A0C);
            Rect bounds = getBounds();
            float fWidth = bounds.width() / getIntrinsicWidth();
            float fHeight = bounds.height() / getIntrinsicHeight();
            RectF rectF2 = this.A0C;
            rectF2.set(rectF2.left * fWidth, rectF2.top * fHeight, rectF2.right * fWidth, rectF2.bottom * fHeight);
            Drawable.Callback callback = getCallback();
            if (callback instanceof View) {
                if (!(((View) callback).getParent() instanceof ViewGroup) || !(!((ViewGroup) r1).getClipChildren())) {
                    RectF rectF3 = this.A0C;
                    Rect rect2 = this.A07;
                    rectF3.intersect(rect2.left, rect2.top, rect2.right, rect2.bottom);
                }
                int iCeil = (int) Math.ceil(this.A0C.width());
                int iCeil2 = (int) Math.ceil(this.A0C.height());
                if (iCeil > 0 && iCeil2 > 0) {
                    Bitmap bitmap = this.A02;
                    if (bitmap == null || bitmap.getWidth() < iCeil || this.A02.getHeight() < iCeil2) {
                        bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
                    } else {
                        if (this.A02.getWidth() > iCeil || this.A02.getHeight() > iCeil2) {
                            Bitmap bitmap2 = this.A02;
                            AbstractC11090Sv.A00(bitmap2);
                            bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, 0, 0, iCeil, iCeil2);
                        }
                        if (this.A0P) {
                            Matrix matrix2 = this.A0T;
                            matrix2.set(this.A04);
                            matrix2.preScale(fWidth, fHeight);
                            RectF rectF4 = this.A0C;
                            matrix2.postTranslate(-rectF4.left, -rectF4.top);
                            this.A02.eraseColor(0);
                            c127645zr.APP(this.A03, matrix2, this.A01);
                            this.A04.invert(this.A05);
                            this.A05.mapRect(this.A0B, this.A0C);
                            A01(this.A08, this.A0B);
                        }
                        this.A09.set(0, 0, iCeil, iCeil2);
                        canvas.drawBitmap(this.A02, this.A09, this.A08, this.A06);
                    }
                    this.A02 = bitmapCreateBitmap;
                    this.A03.setBitmap(bitmapCreateBitmap);
                    this.A0P = true;
                    if (this.A0P) {
                    }
                    this.A09.set(0, 0, iCeil, iCeil2);
                    canvas.drawBitmap(this.A02, this.A09, this.A08, this.A06);
                }
            }
            this.A0W.release();
            if (c127645zr.A00 == this.A0U.A02()) {
                A0a.execute(this.A0Y);
                return;
            }
            return;
        }
        this.A0P = false;
        if (!z) {
            return;
        }
        this.A0W.release();
        if (c127645zr.A00 == this.A0U.A02()) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.A01;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        C111875Me c111875Me = this.A0D;
        if (c111875Me == null) {
            return -1;
        }
        return c111875Me.A05.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        C111875Me c111875Me = this.A0D;
        if (c111875Me == null) {
            return -1;
        }
        return c111875Me.A05.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.A0P) {
            return;
        }
        this.A0P = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        C5ME c5me = this.A0U;
        if (c5me == null) {
            return false;
        }
        return c5me.A08;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A01 = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        QSc.A00("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Integer num;
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z, z2);
        if (!z) {
            if (this.A0U.A08) {
                A06();
                num = C0RG.A0C;
            } else if (zIsVisible) {
                num = C0RG.A00;
            }
            this.A0H = num;
            return visible;
        }
        Integer num2 = this.A0H;
        if (num2 == C0RG.A01) {
            A07();
        } else if (num2 == C0RG.A0C) {
            A08();
            return visible;
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        A07();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.A0V.clear();
        this.A0U.A05();
        if (isVisible()) {
            return;
        }
        this.A0H = C0RG.A00;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }
}
