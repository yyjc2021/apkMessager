package p000X;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SAB extends AbstractC57339Sle {
    public int A00;
    public int A01;
    public Context A02;
    public Handler A03;
    public C1Ae A04;

    public static final void A00(SAB sab) {
        int height;
        View view = ((AbstractC57339Sle) sab).A01;
        if (view == null || view.getWidth() <= 0 || ((AbstractC57339Sle) sab).A01.getHeight() <= 0) {
            return;
        }
        View view2 = ((AbstractC57339Sle) sab).A01;
        Integer num = ((C56626SMb) view2).A06;
        if (num == C0RG.A01 || num == C0RG.A00) {
            sab.setX(sab.A00);
            height = sab.A01 - (((AbstractC57339Sle) sab).A01.getHeight() / 2);
        } else {
            if (num != C0RG.A0C) {
                return;
            }
            sab.setX(sab.A00 - (view2.getWidth() / 2));
            height = sab.A01;
        }
        sab.setY(height);
    }

    @Override // p000X.AbstractC57339Sle
    public void A02() {
        this.A03.removeCallbacksAndMessages(null);
        ((C56626SMb) super.A01).A02 = null;
        super.A02();
    }

    public final void A03() {
        ListenableFuture listenableFuture;
        C56626SMb c56626SMb = (C56626SMb) super.A01;
        C113475Ty c113475Ty = c56626SMb.A03;
        if (c113475Ty.A09.A00 == 0.0d) {
            listenableFuture = C1FJ.A01;
        } else {
            c56626SMb.A05 = C18N.A0f();
            c113475Ty.A07(0.0d);
            listenableFuture = c56626SMb.A05;
        }
        if (listenableFuture != null) {
            listenableFuture.addListener(new TtG(this), C1E5.A01);
        }
    }

    public final void A04() {
        C56626SMb c56626SMb = (C56626SMb) super.A01;
        C113475Ty c113475Ty = c56626SMb.A03;
        if (c113475Ty.A09.A00 != 1.0d) {
            c56626SMb.A05 = C18N.A0f();
            c113475Ty.A07(1.0d);
        }
    }

    public final void A05(int i) {
        Context context = this.A02;
        C24750yX.A0G(context, 1);
        C56626SMb c56626SMb = new C56626SMb(context);
        c56626SMb.A07 = true;
        c56626SMb.A0T(C01932._name_removed__res_0x7f1e0111);
        C113465Tw c113465Tw = (C113465Tw) AbstractC272018e.A05(49282);
        c56626SMb.A04 = c113465Tw;
        View viewA02 = AbstractC07540Bh.A02(c56626SMb, R.id._name_removed__res_0x7f0b043b);
        c56626SMb.A00 = viewA02;
        TextView textView = (TextView) AbstractC07540Bh.A02(c56626SMb, R.id._name_removed__res_0x7f0b043c);
        c56626SMb.A01 = textView;
        c56626SMb.A0U(C0RG.A01);
        textView.setText(c56626SMb.getContext().getString(i));
        viewA02.setScaleX(0.0f);
        viewA02.setScaleY(0.0f);
        viewA02.setAlpha(0.0f);
        C113475Ty c113475Ty = new C113475Ty(c113465Tw);
        c113475Ty.A09(C56626SMb.A08);
        c113475Ty.A02 = 0.004999999888241291d;
        c113475Ty.A00 = 0.004999999888241291d;
        c113475Ty.A0A(new SLc(c56626SMb));
        c113475Ty.A05 = true;
        c56626SMb.A03 = c113475Ty;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Preconditions.checkState(super.A01 == null);
        super.A01 = c56626SMb;
        c56626SMb.A02 = new TAY(this);
    }

    public final void A06(Integer num) {
        int i;
        C24750yX.A0G(num, 0);
        C56626SMb c56626SMb = (C56626SMb) super.A01;
        if (num != c56626SMb.A06) {
            c56626SMb.A0U(num);
            WindowManager.LayoutParams layoutParams = getLayoutParams();
            C24750yX.A0C(layoutParams);
            if (num == C0RG.A01) {
                i = 51;
            } else {
                if (num != C0RG.A00) {
                    if (num == C0RG.A0C) {
                        i = 83;
                    }
                    setLayoutParams(layoutParams);
                }
                i = 53;
            }
            layoutParams.gravity = i;
            setLayoutParams(layoutParams);
        }
    }
}
