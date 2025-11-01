package com.facebook.threadview;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.FacebookProgressCircleView;
import com.google.common.base.Preconditions;
import p000X.AbstractC07540Bh;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C138516eB;
import p000X.C138536eE;
import p000X.C18O;
import p000X.C1917791u;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C2KC;
import p000X.C43961wV;
import p000X.C45761zk;
import p000X.EnumC34131dQ;
import p000X.EnumC45771zl;

/* loaded from: classes4.dex */
public class ThreadViewVideoStateButton extends CustomFrameLayout {
    public long A00;
    public View A01;
    public ImageView A02;
    public ImageView A03;
    public FbTextView A04;
    public FacebookProgressCircleView A05;
    public C43961wV A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public final C138516eB A0A;
    public final MigColorScheme A0B;

    public ThreadViewVideoStateButton(Context context) {
        super(context);
        this.A0B = LightColorScheme.A00();
        this.A0A = (C138516eB) C272118f.A01(68703);
        A00();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A00() {
        this.A08 = new C271818c(16710);
        this.A07 = new C271818c(68841);
        this.A09 = new C271918d(68328);
        A0T(C01932._name_removed__res_0x7f1e05c7);
        this.A05 = (FacebookProgressCircleView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1024);
        this.A03 = (ImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1025);
        ImageView imageView = (ImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1026);
        this.A02 = imageView;
        C2KC.A01(imageView, C0RG.A01);
        C43961wV c43961wVA00 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0645));
        this.A06 = c43961wVA00;
        c43961wVA00.A02 = new C1917791u(this, 3);
        C0M4 c0m4 = this.A09;
        if (c0m4 != null) {
            C138536eE c138536eE = (C138536eE) c0m4.get();
            if (c138536eE.A01() != 0) {
                boolean z = c138536eE.A00() != 0;
                c0m4 = this.A07;
                if (c0m4 != null) {
                    if (!z) {
                        c0m4.get();
                        return;
                    }
                    c0m4.get();
                    ViewGroup.LayoutParams layoutParams = this.A02.getLayoutParams();
                    Resources resources = getResources();
                    layoutParams.width = (int) resources.getDimension(C01882._name_removed__res_0x7f190002);
                    layoutParams.height = (int) resources.getDimension(C01882._name_removed__res_0x7f190002);
                    ViewGroup.LayoutParams layoutParams2 = this.A05.getLayoutParams();
                    layoutParams2.width = (int) resources.getDimension(C01882._name_removed__res_0x7f190002);
                    layoutParams2.height = (int) resources.getDimension(C01882._name_removed__res_0x7f190002);
                    this.A05.setSize((int) resources.getDimension(C01882._name_removed__res_0x7f190002));
                    return;
                }
            }
        }
        Preconditions.checkNotNull(c0m4);
        throw C0RU.createAndThrow();
    }

    public static void A01(ThreadViewVideoStateButton threadViewVideoStateButton, int i) {
        threadViewVideoStateButton.A02.setVisibility(0);
        threadViewVideoStateButton.A03.setVisibility(0);
        threadViewVideoStateButton.A06.A03();
        View view = threadViewVideoStateButton.A01;
        if (view != null) {
            view.setVisibility(8);
        }
        threadViewVideoStateButton.A02.setContentDescription(threadViewVideoStateButton.getResources().getString(i));
    }

    public void A0U() {
        String strA01;
        this.A05.setProgress(0L);
        this.A03.setVisibility(8);
        this.A02.setVisibility(8);
        View view = this.A01;
        if (view != null) {
            view.setVisibility(8);
        }
        this.A06.A04();
        FbTextView fbTextView = this.A04;
        if (fbTextView != null) {
            C138516eB c138516eB = this.A0A;
            Context context = getContext();
            long j = this.A00;
            C24750yX.A0G(context, 0);
            if (j != 0) {
                strA01 = c138516eB.A00.A01((int) j);
                C24750yX.A0C(strA01);
            } else {
                strA01 = "";
            }
            String strA0f = C18O.A0f(context, strA01, 2132021330);
            C24750yX.A0C(strA0f);
            int length = strA0f.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                int i2 = length;
                if (!z) {
                    i2 = i;
                }
                boolean zA1K = AbstractC93764aE.A1K(strA0f, i2);
                if (z) {
                    if (!zA1K) {
                        break;
                    } else {
                        length--;
                    }
                } else if (zA1K) {
                    i++;
                } else {
                    z = true;
                }
            }
            fbTextView.setText(AbstractC93754aD.A0o(length, i, strA0f));
        }
        this.A02.setContentDescription(getResources().getString(2132035201));
    }

    public void A0V() {
        this.A05.setProgress(100L);
        C0M4 c0m4 = this.A08;
        if (c0m4 == null) {
            Preconditions.checkNotNull(c0m4);
            throw C0RU.createAndThrow();
        }
        this.A03.setImageDrawable(((C45761zk) c0m4.get()).A0B(EnumC34131dQ.A5m, EnumC45771zl.SIZE_32, -1));
        A01(this, 2132035211);
    }

    public ThreadViewVideoStateButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A0B = LightColorScheme.A00();
        this.A0A = (C138516eB) C272118f.A01(68703);
        A00();
    }

    public ThreadViewVideoStateButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A0B = LightColorScheme.A00();
        this.A0A = (C138516eB) C272118f.A01(68703);
        A00();
    }
}
