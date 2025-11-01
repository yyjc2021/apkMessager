package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.p070ui.text.MultilineEllipsizeTextView;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.widget.CustomFrameLayout;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.SMg, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56628SMg extends CustomFrameLayout {
    public static final C865641e A0L = C865641e.A01();
    public Handler A00;
    public GestureDetector A01;
    public View.OnClickListener A02;
    public View.OnLayoutChangeListener A03;
    public C58329TAd A04;
    public ThreadKey A05;
    public C113465Tw A06;
    public SettableFuture A07;
    public SettableFuture A08;
    public Integer A09;
    public boolean A0A;
    public final FrameLayout A0B;
    public final FrameLayout A0C;
    public final C37077HiA A0D;
    public final C37077HiA A0E;
    public final C0NH A0F;
    public final MultilineEllipsizeTextView A0G;
    public final MultilineEllipsizeTextView A0H;
    public final C113475Ty A0I;
    public final C113475Ty A0J;
    public final Runnable A0K;

    public C56628SMg(Context context) {
        super(context, null, 0);
        this.A0F = C18O.A0D();
        this.A0K = new Tt6(this);
        this.A00 = (Handler) AbstractC272018e.A05(16396);
        this.A06 = (C113465Tw) AbstractC272018e.A05(49282);
        A0T(C01932._name_removed__res_0x7f1e0559);
        FrameLayout frameLayout = (FrameLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0c77);
        this.A0B = frameLayout;
        this.A0G = (MultilineEllipsizeTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0c78);
        FrameLayout frameLayout2 = (FrameLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b132f);
        this.A0C = frameLayout2;
        this.A0H = (MultilineEllipsizeTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1330);
        A0W(C0RG.A01);
        Resources resources = getResources();
        C37077HiA c37077HiA = new C37077HiA(resources, C01892.orca_chat_notification_bubble_mask_right);
        this.A0D = c37077HiA;
        C37077HiA c37077HiA2 = new C37077HiA(resources, C01892.orca_chat_notification_bubble_mask);
        this.A0E = c37077HiA2;
        frameLayout.setBackground(c37077HiA);
        frameLayout2.setBackground(c37077HiA2);
        super.setOnClickListener(new K0A(context, this, 8));
        this.A01 = new GestureDetector(context, new S3N(AbstractC93754aD.A0N(context), this));
        C113475Ty c113475Ty = new C113475Ty(this.A06);
        C865641e c865641e = A0L;
        c113475Ty.A09(c865641e);
        c113475Ty.A00 = 0.0010000000474974513d;
        c113475Ty.A02 = 0.0010000000474974513d;
        c113475Ty.A0A(new SLg(this));
        this.A0J = c113475Ty;
        C113475Ty c113475Ty2 = new C113475Ty(this.A06);
        c113475Ty2.A09(c865641e);
        c113475Ty2.A00 = 0.0010000000474974513d;
        c113475Ty2.A02 = 0.0010000000474974513d;
        c113475Ty2.A0A(new SLa(this));
        this.A0I = c113475Ty2;
    }

    public static ListenableFuture A00(C56628SMg c56628SMg, double d) {
        C113475Ty c113475Ty = c56628SMg.A0J;
        double d2 = c113475Ty.A01;
        SettableFuture settableFuture = c56628SMg.A08;
        if (d2 == d) {
            return settableFuture == null ? C1FJ.A01 : settableFuture;
        }
        if (settableFuture != null) {
            settableFuture.cancel(false);
        }
        c56628SMg.A08 = C18N.A0f();
        c113475Ty.A05 = d != 0.0d;
        c113475Ty.A07(d);
        return c56628SMg.A08;
    }

    public static void A01(C56628SMg c56628SMg) {
        float f = (float) c56628SMg.A0J.A09.A00;
        float f2 = (float) c56628SMg.A0I.A09.A00;
        FrameLayout frameLayout = c56628SMg.A0B;
        float f3 = (f2 * (-0.09f)) + f;
        frameLayout.setScaleX(f3);
        frameLayout.setScaleY(f3);
        float fMax = Math.max(0.0f, Math.min(f, 1.0f));
        frameLayout.setAlpha(fMax);
        FrameLayout frameLayout2 = c56628SMg.A0C;
        float f4 = (f2 * (-0.09f)) + f;
        frameLayout2.setScaleX(f4);
        frameLayout2.setScaleY(f4);
        frameLayout2.setAlpha(fMax);
    }

    public static void A02(C56628SMg c56628SMg, double d) {
        C113475Ty c113475Ty = c56628SMg.A0I;
        if (d != c113475Ty.A01) {
            c56628SMg.A07 = C18N.A0f();
            c113475Ty.A05 = AnonymousClass001.A1N((d > 0.0d ? 1 : (d == 0.0d ? 0 : -1)));
            c113475Ty.A07(d);
        }
    }

    public ListenableFuture A0U() {
        View.OnLayoutChangeListener onLayoutChangeListener = this.A03;
        if (onLayoutChangeListener != null) {
            removeOnLayoutChangeListener(onLayoutChangeListener);
        }
        this.A05 = null;
        this.A00.removeCallbacks(this.A0K);
        AbstractC36439HSu.A1A(this);
        return A00(this, 0.0d);
    }

    public ListenableFuture A0V() {
        View.OnLayoutChangeListener onLayoutChangeListener = this.A03;
        if (onLayoutChangeListener != null) {
            addOnLayoutChangeListener(onLayoutChangeListener);
        }
        Handler handler = this.A00;
        Runnable runnable = this.A0K;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
        return A00(this, 1.0d);
    }

    public void A0W(Integer num) {
        if (this.A09 != num) {
            this.A09 = num;
            Integer num2 = C0RG.A01;
            FrameLayout frameLayout = this.A0B;
            if (num == num2) {
                frameLayout.setVisibility(0);
                this.A0C.setVisibility(8);
            } else {
                frameLayout.setVisibility(8);
                this.A0C.setVisibility(0);
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(805601189);
        super.onSizeChanged(i, i2, i3, i4);
        FrameLayout frameLayout = this.A0B;
        frameLayout.setPivotX(0.0f);
        float f = i2 / 2;
        frameLayout.setPivotY(f);
        FrameLayout frameLayout2 = this.A0C;
        frameLayout2.setPivotX(i);
        frameLayout2.setPivotY(f);
        C0DX.A0C(29816752, iA06);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int iA05 = C0DX.A05(1822506675);
        C113475Ty c113475Ty = this.A0J;
        if (AnonymousClass001.A1O((c113475Ty.A01 > 0.0d ? 1 : (c113475Ty.A01 == 0.0d ? 0 : -1)))) {
            i = -1969267294;
        } else {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                boolean z = this.A0A;
                this.A0A = false;
                if (z && c113475Ty.A01 <= 0.6d) {
                    A0U();
                    C0DX.A0B(-3377703, iA05);
                    return true;
                }
                AbstractC36439HSu.A1A(this);
                A0V();
                Handler handler = this.A00;
                Runnable runnable = this.A0K;
                handler.removeCallbacks(runnable);
                handler.postDelayed(runnable, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
            }
            z = this.A01.onTouchEvent(motionEvent) || super.onTouchEvent(motionEvent);
            i = -1005742948;
        }
        C0DX.A0B(i, iA05);
        return z;
    }

    public void setMaxLines(int i) {
        this.A0G.setMaxLines(i);
        this.A0H.setMaxLines(i);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.A02 = onClickListener;
    }
}
