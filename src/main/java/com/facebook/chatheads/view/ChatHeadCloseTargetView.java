package com.facebook.chatheads.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import p000X.AbstractC07540Bh;
import p000X.AbstractC93744aC;
import p000X.C113465Tw;
import p000X.C113475Ty;
import p000X.C18N;
import p000X.C1CO;
import p000X.C1FJ;
import p000X.C272118f;
import p000X.C58331TAf;
import p000X.C865641e;
import p000X.ECG;
import p000X.SLZ;

/* loaded from: classes11.dex */
public class ChatHeadCloseTargetView extends CustomFrameLayout {
    public float A00;
    public float A01;
    public C58331TAf A02;
    public SettableFuture A03;
    public boolean A04;
    public boolean A05;
    public C113465Tw A06;
    public boolean A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final PointF A0B;
    public final View A0C;
    public final View A0D;
    public final C113475Ty A0E;
    public final C113475Ty A0F;
    public final C113475Ty A0G;
    public final C113475Ty A0H;
    public final int A0I;
    public final int A0J;
    public final int A0K;
    public final int A0L;
    public final View A0M;
    public static final C865641e A0O = C865641e.A01();
    public static final C865641e A0N = C865641e.A03(150.0d, 9.0d);

    public ChatHeadCloseTargetView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A0B = new PointF();
        this.A07 = ECG.A1a(C1CO.A08(), 36315146783565359L);
        this.A06 = (C113465Tw) C272118f.A01(67306);
        A0T(C01932._name_removed__res_0x7f1e0557);
        this.A0M = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b01e2);
        this.A0D = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b047d);
        this.A0C = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b047e);
        SLZ slz = new SLZ(this);
        C113475Ty c113475Ty = new C113475Ty(this.A06);
        C865641e c865641e = A0O;
        c113475Ty.A09(c865641e);
        c113475Ty.A0A(slz);
        this.A0G = c113475Ty;
        C113475Ty c113475Ty2 = new C113475Ty(this.A06);
        c113475Ty2.A09(c865641e);
        c113475Ty2.A0A(slz);
        this.A0H = c113475Ty2;
        C113475Ty c113475Ty3 = new C113475Ty(this.A06);
        c113475Ty3.A09(A0N);
        c113475Ty3.A0A(slz);
        c113475Ty3.A06(0.7d);
        c113475Ty3.A07(0.7d);
        c113475Ty3.A00 = 0.004999999888241291d;
        c113475Ty3.A00 = 0.004999999888241291d;
        this.A0F = c113475Ty3;
        C113475Ty c113475Ty4 = new C113475Ty(this.A06);
        c113475Ty4.A09(c865641e);
        c113475Ty4.A0A(slz);
        c113475Ty4.A06(0.0d);
        c113475Ty4.A07(0.0d);
        c113475Ty4.A05 = true;
        c113475Ty4.A00 = 0.004999999888241291d;
        c113475Ty4.A00 = 0.004999999888241291d;
        this.A0E = c113475Ty4;
        Resources resources = getResources();
        this.A0A = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190066);
        this.A0L = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190084);
        this.A0J = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190071);
        this.A0I = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190083);
        this.A08 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002d);
        this.A09 = resources.getDimensionPixelOffset(2132344901);
        this.A0K = resources.getDimensionPixelOffset(2132344938);
        AbstractC93744aC.A17(context);
        A0U();
        C113475Ty c113475Ty5 = this.A0G;
        c113475Ty5.A06(c113475Ty5.A01);
        C113475Ty c113475Ty6 = this.A0H;
        c113475Ty6.A06(c113475Ty6.A01);
        C113475Ty c113475Ty7 = this.A0F;
        c113475Ty7.A06(c113475Ty7.A01);
        C113475Ty c113475Ty8 = this.A0E;
        c113475Ty8.A06(c113475Ty8.A01);
        A00(this);
    }

    public static void A00(ChatHeadCloseTargetView chatHeadCloseTargetView) {
        SettableFuture settableFuture = chatHeadCloseTargetView.A03;
        if (settableFuture != null) {
            settableFuture.cancel(false);
            chatHeadCloseTargetView.A03 = null;
        }
    }

    public static void A01(ChatHeadCloseTargetView chatHeadCloseTargetView) {
        if (chatHeadCloseTargetView.A07) {
            chatHeadCloseTargetView.A0M.setAlpha((float) chatHeadCloseTargetView.A0E.A09.A00);
            return;
        }
        double d = 1.0d - chatHeadCloseTargetView.A0E.A09.A00;
        chatHeadCloseTargetView.A0M.setTranslationY((int) (d * r2.getHeight()));
    }

    public static void A02(ChatHeadCloseTargetView chatHeadCloseTargetView, float f, float f2) {
        A00(chatHeadCloseTargetView);
        chatHeadCloseTargetView.A05 = false;
        chatHeadCloseTargetView.A04 = true;
        float width = f - (chatHeadCloseTargetView.getWidth() / 2);
        float fMax = Math.max(-chatHeadCloseTargetView.A0K, (f2 - ((chatHeadCloseTargetView.getHeight() + chatHeadCloseTargetView.A0A) - (chatHeadCloseTargetView.A0D.getHeight() / 2))) * 0.1f);
        C113475Ty c113475Ty = chatHeadCloseTargetView.A0G;
        c113475Ty.A07(width * 0.1f);
        c113475Ty.A05 = false;
        C113475Ty c113475Ty2 = chatHeadCloseTargetView.A0H;
        c113475Ty2.A07(fMax);
        c113475Ty2.A05 = false;
        double d = chatHeadCloseTargetView.A0W(f, f2) ? 1.0d : 0.7d;
        boolean z = chatHeadCloseTargetView.A07;
        C113475Ty c113475Ty3 = chatHeadCloseTargetView.A0F;
        if (z) {
            c113475Ty3.A05 = false;
            c113475Ty3.A07(d);
            chatHeadCloseTargetView.A0E.A05 = false;
        } else {
            c113475Ty3.A06(d);
            c113475Ty3.A02();
        }
        chatHeadCloseTargetView.A0E.A04();
    }

    public static boolean A03(ChatHeadCloseTargetView chatHeadCloseTargetView) {
        return chatHeadCloseTargetView.A0G.A0C() && chatHeadCloseTargetView.A0H.A0C() && chatHeadCloseTargetView.A0F.A0C() && chatHeadCloseTargetView.A0E.A0C();
    }

    public ListenableFuture A0U() {
        if (this.A05) {
            SettableFuture settableFuture = this.A03;
            return settableFuture == null ? C1FJ.A01 : settableFuture;
        }
        A00(this);
        this.A04 = false;
        this.A05 = true;
        this.A03 = C18N.A0f();
        C113475Ty c113475Ty = this.A0G;
        c113475Ty.A07(0.0d);
        c113475Ty.A05 = true;
        C113475Ty c113475Ty2 = this.A0H;
        c113475Ty2.A07(this.A0L);
        c113475Ty2.A05 = true;
        if (this.A07) {
            C113475Ty c113475Ty3 = this.A0F;
            c113475Ty3.A05 = true;
            c113475Ty3.A07(0.7d);
        }
        C113475Ty c113475Ty4 = this.A0E;
        c113475Ty4.A05 = true;
        c113475Ty4.A07(0.0d);
        if (A03(this)) {
            this.A03.set(null);
        }
        return this.A03;
    }

    public void A0V(PointF pointF) {
        Preconditions.checkNotNull(pointF);
        View view = this.A0D;
        pointF.set(view.getLeft() + (view.getWidth() / 2), view.getTop() + (view.getHeight() / 2));
        pointF.offset(view.getTranslationX(), view.getTranslationY());
    }

    public boolean A0W(float f, float f2) {
        int width = getWidth() / 2;
        return width != 0 && Math.abs(f - ((float) width)) < ((float) (this.A0J / 2)) && f2 - ((float) (getHeight() - this.A0I)) >= 0.0f;
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            A01(this);
        }
    }

    public ChatHeadCloseTargetView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ChatHeadCloseTargetView(Context context) {
        this(context, null);
    }
}
