package com.facebook.messaging.reactions;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.endtoend.EndToEnd;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import p000X.AbstractC165647oU;
import p000X.AbstractC49292Ff;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass066;
import p000X.AnonymousClass177;
import p000X.AnonymousClass469;
import p000X.C02P;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C113245Sz;
import p000X.C113465Tw;
import p000X.C113475Ty;
import p000X.C114775aW;
import p000X.C135306Wa;
import p000X.C159187dE;
import p000X.C17700kr;
import p000X.C177538Vm;
import p000X.C184108lM;
import p000X.C18N;
import p000X.C191138zB;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1E6;
import p000X.C200509el;
import p000X.C205899pk;
import p000X.C205929pn;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C273418w;
import p000X.C27503CwI;
import p000X.C2TH;
import p000X.C55J;
import p000X.C6T7;
import p000X.C865641e;
import p000X.C8Uv;
import p000X.C9Uo;
import p000X.C9Up;
import p000X.CallableC43212Kau;
import p000X.Ff2;
import p000X.HTL;
import p000X.HU3;
import p000X.InterfaceC22346Ak7;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public class FastMessageReactionsPanelView extends View {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public Paint A0C;
    public Drawable A0D;
    public Drawable A0E;
    public StaticLayout A0F;
    public TextPaint A0G;
    public FbUserSession A0H;
    public HTL A0I;
    public C0M4 A0J;
    public C0M4 A0K;
    public C6T7 A0L;
    public ThreadKey A0M;
    public ThreadSummary A0N;
    public C8Uv A0O;
    public C27503CwI A0P;
    public C205899pk A0Q;
    public Ff2 A0R;
    public C9Uo A0S;
    public C205929pn A0T;
    public ReactionsSet A0U;
    public C200509el A0V;
    public C184108lM A0W;
    public C135306Wa A0X;
    public C159187dE A0Y;
    public C113465Tw A0Z;
    public Capabilities A0a;
    public String A0b;
    public Executor A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public float[] A0j;
    public C9Uo[] A0k;
    public final C0M4 A0l;
    public final C0M4 A0m;
    public final C9Up A0n;
    public final C114775aW A0o;
    public final C0M4 A0p;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.9Up] */
    public FastMessageReactionsPanelView(Context context) {
        super(context);
        this.A0k = new C9Uo[0];
        this.A0n = new HU3() { // from class: X.9Up
            @Override // p000X.HU3, p000X.InterfaceC164477mF
            public void CVa(C113475Ty c113475Ty) {
                this.A00.invalidate();
            }
        };
        this.A0o = AbstractC165647oU.A0S(this);
        this.A0l = C271818c.A00(83013);
        this.A0m = C271818c.A00(67835);
        this.A0p = C271818c.A00(67853);
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(FbUserSession fbUserSession, FastMessageReactionsPanelView fastMessageReactionsPanelView, Reaction[] reactionArr) {
        boolean z;
        boolean z2;
        C200509el c200509el;
        boolean z3;
        ListenableFuture listenableFutureSubmit;
        Map map;
        int length = reactionArr.length;
        fastMessageReactionsPanelView.A0k = new C9Uo[length];
        Ff2 ff2 = fastMessageReactionsPanelView.A0R;
        AnonymousClass066.A00(ff2);
        if (!EndToEnd.isRunningEndToEndTest()) {
            z = C273418w.A0D(ff2.A03) != C02P.A0X;
        }
        C200509el c200509el2 = fastMessageReactionsPanelView.A0V;
        synchronized (c200509el2) {
            z2 = c200509el2.A04;
        }
        for (int i = 0; i < length; i++) {
            String str = reactionArr[i].A01;
            C9Uo[] c9UoArr = fastMessageReactionsPanelView.A0k;
            Context context = fastMessageReactionsPanelView.getContext();
            C0M4 c0m4 = fastMessageReactionsPanelView.A0J;
            AnonymousClass066.A00(c0m4);
            InterfaceC22346Ak7 interfaceC22346Ak7 = (InterfaceC22346Ak7) c0m4.get();
            C205929pn c205929pn = fastMessageReactionsPanelView.A0T;
            C113465Tw c113465Tw = fastMessageReactionsPanelView.A0Z;
            C9Up c9Up = fastMessageReactionsPanelView.A0n;
            int i2 = fastMessageReactionsPanelView.A06;
            AbstractC93764aE.A0j(1, fbUserSession, context, interfaceC22346Ak7);
            AbstractC93764aE.A14(c205929pn, c113465Tw, c9Up);
            C24750yX.A0G(str, 10);
            C9Uo c9Uo = new C9Uo();
            c9Uo.A08 = fbUserSession;
            c9Uo.A05 = context;
            c9Uo.A0C = interfaceC22346Ak7;
            c9Uo.A07 = fastMessageReactionsPanelView;
            c9Uo.A0A = c205929pn;
            c9Uo.A02 = i2;
            c9Uo.A0D = str;
            Drawable drawable = null;
            Drawable drawableB8a = interfaceC22346Ak7.B8a(context, new Reaction(str, C0RG.A00));
            if (drawableB8a != null) {
                drawableB8a.setCallback(c9Uo.A07);
                drawableB8a.setBounds(0, 0, i2, i2);
                drawable = drawableB8a;
            }
            c9Uo.A06 = drawable;
            C113475Ty c113475Ty = new C113475Ty(c113465Tw);
            c113475Ty.A09(C865641e.A02(10.0d, 3.0d));
            c113475Ty.A0A(c9Up);
            c113475Ty.A03();
            c113475Ty.A02();
            c9Uo.A0B = c113475Ty;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c9UoArr[i] = c9Uo;
            C159187dE c159187dE = fastMessageReactionsPanelView.A0Y;
            C9Uo c9Uo2 = fastMessageReactionsPanelView.A0k[i];
            C113475Ty c113475Ty2 = new C113475Ty(c159187dE.A04);
            c113475Ty2.A0A(c159187dE);
            c113475Ty2.A09(c159187dE.A02);
            c159187dE.A06.add(c113475Ty2);
            c159187dE.A05.add(c9Uo2);
            if (z && z2) {
                C200509el c200509el3 = fastMessageReactionsPanelView.A0V;
                synchronized (c200509el3) {
                    map = c200509el3.A03;
                }
                if (map != null && map.get(str) != null) {
                    fastMessageReactionsPanelView.A0k[i].A00((C55J) map.get(str));
                }
            }
        }
        if (z && !z2 && (c200509el = fastMessageReactionsPanelView.A0V) != null) {
            synchronized (c200509el) {
                z3 = c200509el.A04;
            }
            if (!z3) {
                C200509el c200509el4 = fastMessageReactionsPanelView.A0V;
                synchronized (c200509el4) {
                    C24750yX.A0G(fbUserSession, 0);
                    InterfaceC22346Ak7 interfaceC22346Ak72 = (InterfaceC22346Ak7) C1C7.A05(fbUserSession, 66588);
                    C17700kr c17700kr = C17700kr.A00;
                    ArrayList arrayListA1R = AnonymousClass177.A1R(c17700kr);
                    Iterator it = c17700kr.iterator();
                    while (it.hasNext()) {
                        arrayListA1R.add(((Reaction) it.next()).A01);
                    }
                    String[] strArrA1b = C18N.A1b(arrayListA1R, 0);
                    listenableFutureSubmit = c200509el4.A02;
                    if (listenableFutureSubmit == null) {
                        listenableFutureSubmit = ((AnonymousClass469) C273418w.A0D(c200509el4.A00)).submit(new CallableC43212Kau(fbUserSession, c200509el4, interfaceC22346Ak72, strArrA1b));
                        c200509el4.A02 = listenableFutureSubmit;
                        C24750yX.A0C(listenableFutureSubmit);
                    }
                }
                C1E6.A0E(new C191138zB(fastMessageReactionsPanelView, 5), listenableFutureSubmit, fastMessageReactionsPanelView.A0c);
            }
        }
        C9Uo[] c9UoArr2 = fastMessageReactionsPanelView.A0k;
        c9UoArr2[c9UoArr2.length - 1].A0F = true;
    }

    public static void A01(FastMessageReactionsPanelView fastMessageReactionsPanelView) {
        for (C9Uo c9Uo : fastMessageReactionsPanelView.A0k) {
            c9Uo.A0B.A07(c9Uo.equals(fastMessageReactionsPanelView.A0S) ? 1.5d : 1.0d);
        }
    }

    public static void A02(FastMessageReactionsPanelView fastMessageReactionsPanelView) {
        C159187dE c159187dE = fastMessageReactionsPanelView.A0Y;
        c159187dE.A00 = 0;
        CopyOnWriteArrayList copyOnWriteArrayList = c159187dE.A06;
        if (copyOnWriteArrayList.get(0) != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((C113475Ty) it.next()).A09(c159187dE.A02);
            }
            ((C113475Ty) c159187dE.A06.get(c159187dE.A00)).A09(c159187dE.A03);
        }
        Iterator it2 = fastMessageReactionsPanelView.A0Y.A06.iterator();
        while (it2.hasNext()) {
            ((C113475Ty) it2.next()).A05 = false;
        }
        C159187dE c159187dE2 = fastMessageReactionsPanelView.A0Y;
        ((C113475Ty) c159187dE2.A06.get(c159187dE2.A00)).A04();
    }

    public static boolean A03(FbUserSession fbUserSession, FastMessageReactionsPanelView fastMessageReactionsPanelView) {
        if (fastMessageReactionsPanelView.A0P != null) {
            return !C177538Vm.A00((C177538Vm) fastMessageReactionsPanelView.A0m.get(), fastMessageReactionsPanelView.A0N, fastMessageReactionsPanelView.A0a) || A04(fbUserSession, fastMessageReactionsPanelView) || A05(fastMessageReactionsPanelView);
        }
        return false;
    }

    public static boolean A04(FbUserSession fbUserSession, FastMessageReactionsPanelView fastMessageReactionsPanelView) {
        fastMessageReactionsPanelView.A0m.get();
        ThreadSummary threadSummary = fastMessageReactionsPanelView.A0N;
        C24750yX.A0G(fbUserSession, 0);
        return (threadSummary == null || !ThreadKey.A0i(threadSummary.A0i)) ? C2TH.A04(threadSummary) : C18N.A1X(C1CO.A08(), 36319935672303447L);
    }

    public static boolean A05(FastMessageReactionsPanelView fastMessageReactionsPanelView) {
        if (fastMessageReactionsPanelView.A0N == null) {
            return false;
        }
        fastMessageReactionsPanelView.A0p.get();
        ThreadKey threadKey = fastMessageReactionsPanelView.A0M;
        Capabilities capabilities = fastMessageReactionsPanelView.A0a;
        ThreadSummary threadSummary = fastMessageReactionsPanelView.A0N;
        return C113245Sz.A00(threadSummary.A0U, threadKey, capabilities, Boolean.valueOf(threadSummary.A2W));
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (getVisibility() == 0 && verifyDrawable(drawable)) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(461218780);
        super.onAttachedToWindow();
        C6T7 c6t7 = this.A0L;
        if (c6t7 != null) {
            c6t7.A00();
        }
        for (int i = 0; i < this.A0k.length; i++) {
        }
        C0DX.A0C(-2046174876, iA06);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-822787760);
        super.onDetachedFromWindow();
        this.A0L.A01();
        for (int i = 0; i < this.A0k.length; i++) {
        }
        C0DX.A0C(262246023, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        int i2;
        Drawable drawable;
        Drawable drawable2;
        super.onDraw(canvas);
        this.A0D.draw(canvas);
        boolean zA00 = AbstractC49292Ff.A00(getContext());
        Rect bounds = this.A0D.getBounds();
        if (zA00) {
            i = (bounds.right - this.A08) - this.A06;
            i2 = -1;
        } else {
            i = bounds.left + this.A08;
            i2 = 1;
        }
        float f = (this.A0D.getBounds().bottom - this.A09) - this.A06;
        int i3 = this.A0D.getBounds().top + this.A02;
        if (!this.A0h && this.A0F != null) {
            canvas.save();
            canvas.translate(i, i3);
            this.A0F.draw(canvas);
            canvas.restore();
        }
        int i4 = 0;
        while (true) {
            C9Uo[] c9UoArr = this.A0k;
            if (i4 >= c9UoArr.length) {
                break;
            }
            C9Uo c9Uo = c9UoArr[i4];
            float f2 = c9Uo.A00;
            float f3 = c9Uo.A01;
            float f4 = (float) c9Uo.A0B.A09.A00;
            float f5 = f4 * f2;
            float f6 = this.A06;
            float f7 = (1.0f - f5) * f6 * 0.5f;
            float f8 = f3 + ((-((f4 - 1.0f) * f6)) * 0.5f);
            float fRound = Math.round((i4 * r0 * i2) + i + (this.A0A * i4 * i2) + f7);
            float fRound2 = Math.round(f8);
            canvas.save();
            canvas.translate((-f7) + fRound, f);
            if (this.A0U.A01(c9Uo.A0D) && f == fRound2) {
                Preconditions.checkNotNull(this.A0C);
                if (f5 > 0.8f && f5 < 1.2f) {
                    Path path = new Path();
                    int i5 = this.A04;
                    float f9 = -i5;
                    float f10 = this.A06 + i5;
                    RectF rectF = new RectF(f9, f9, f10, f10);
                    float[] fArr = new float[8];
                    Arrays.fill(fArr, this.A03);
                    path.addRoundRect(rectF, fArr, Path.Direction.CW);
                    canvas.drawPath(path, this.A0C);
                }
            }
            canvas.restore();
            canvas.save();
            canvas.translate(fRound, fRound2);
            int iRound = Math.round(f5 * c9Uo.A02);
            Object obj = c9Uo.A09;
            if ((obj instanceof Drawable) && (drawable2 = (Drawable) obj) != null) {
                drawable2.setBounds(0, 0, iRound, iRound);
            }
            Drawable drawable3 = c9Uo.A06;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, iRound, iRound);
            }
            Object obj2 = c9Uo.A09;
            if (obj2 != null) {
                drawable = (Drawable) obj2;
            } else {
                drawable = c9Uo.A06;
                if (drawable != null) {
                }
                canvas.restore();
                i4++;
            }
            drawable.draw(canvas);
            canvas.restore();
            i4++;
        }
        FbUserSession fbUserSession = this.A0H;
        AnonymousClass066.A00(fbUserSession);
        if (!A03(fbUserSession, this) || this.A0k.length <= 0) {
            return;
        }
        canvas.save();
        int length = this.A0k.length;
        canvas.translate(i + (this.A06 * length * i2) + (length * this.A0A * i2), f);
        Drawable drawable4 = this.A0E;
        int i6 = this.A06;
        drawable4.setBounds(0, 0, i6, i6);
        this.A0E.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        for (int i = 0; i < this.A0k.length; i++) {
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int height;
        TextPaint textPaint;
        String str;
        super.onMeasure(i, i2);
        FbUserSession fbUserSession = this.A0H;
        AnonymousClass066.A00(fbUserSession);
        C0M4 c0m4 = this.A0J;
        AnonymousClass066.A00(c0m4);
        int size = ((InterfaceC22346Ak7) c0m4.get()).AjH().size();
        if (A03(fbUserSession, this)) {
            size++;
        }
        int i3 = (this.A06 * size) + (this.A0A * (size - 1));
        int i4 = this.A08 * 2;
        int i5 = i3 + i4;
        if (this.A0h || (textPaint = this.A0G) == null || (str = this.A0b) == null) {
            height = 0;
        } else {
            StaticLayout staticLayout = new StaticLayout(str, textPaint, i5 - i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true);
            this.A0F = staticLayout;
            height = staticLayout.getHeight() + this.A00;
        }
        this.A01 = height;
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(i5, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(this.A07 + this.A01, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(540794853);
        super.onSizeChanged(i, i2, i3, i4);
        this.A0D.setBounds(0, this.A05, i, i2);
        int i5 = (this.A0D.getBounds().bottom - this.A09) - this.A06;
        int dimensionPixelSize = getResources().getDimensionPixelSize(2132344901) + i5;
        int i6 = i5 - dimensionPixelSize;
        for (C9Uo c9Uo : this.A0k) {
            if (c9Uo != null) {
                c9Uo.A03 = dimensionPixelSize;
                c9Uo.A04 = i6;
            }
        }
        invalidate();
        C0DX.A0C(564696004, iA06);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        for (int i = 0; i < this.A0k.length; i++) {
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        for (C9Uo c9Uo : this.A0k) {
            if (c9Uo != null) {
                C24750yX.A0G(drawable, 0);
                if (drawable == c9Uo.A09 || drawable == c9Uo.A06) {
                    return true;
                }
            }
        }
        return super.verifyDrawable(drawable);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.9Up] */
    public FastMessageReactionsPanelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A0k = new C9Uo[0];
        this.A0n = new HU3() { // from class: X.9Up
            @Override // p000X.HU3, p000X.InterfaceC164477mF
            public void CVa(C113475Ty c113475Ty) {
                this.A00.invalidate();
            }
        };
        this.A0o = AbstractC165647oU.A0S(this);
        this.A0l = C271818c.A00(83013);
        this.A0m = C271818c.A00(67835);
        this.A0p = C271818c.A00(67853);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.9Up] */
    public FastMessageReactionsPanelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A0k = new C9Uo[0];
        this.A0n = new HU3() { // from class: X.9Up
            @Override // p000X.HU3, p000X.InterfaceC164477mF
            public void CVa(C113475Ty c113475Ty) {
                this.A00.invalidate();
            }
        };
        this.A0o = AbstractC165647oU.A0S(this);
        this.A0l = C271818c.A00(83013);
        this.A0m = C271818c.A00(67835);
        this.A0p = C271818c.A00(67853);
    }
}
