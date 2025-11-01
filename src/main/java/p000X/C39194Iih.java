package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.music.p079ui.musicshare.ProgressCircle;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbImageButton;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.facebook.widget.CustomFrameLayout;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Iih */
/* loaded from: classes8.dex */
public final class C39194Iih extends CustomFrameLayout {
    public int A00;
    public int A01;
    public JO2 A02;
    public Integer A03;
    public boolean A04;
    public C37263Hm4 A05;
    public final C45761zk A06;
    public final C0M4 A07;
    public final MigColorScheme A08;
    public final ProgressCircle A09;
    public final FbImageButton A0A;

    public C39194Iih(Context context) {
        super(context, null, 0);
        this.A03 = null;
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC36437HSs.A0z(this, 66203);
        this.A08 = migColorScheme;
        this.A01 = migColorScheme.B7P();
        this.A06 = (C45761zk) AbstractC22354AkF.A0u();
        this.A07 = AbstractC36436HSr.A0X();
        this.A02 = null;
        this.A04 = false;
        A0T(C01932._name_removed__res_0x7f1e008c);
        this.A0A = (FbImageButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b11c0);
        AbstractC93744aC.A17(context);
        A02(this, true);
        this.A09 = (ProgressCircle) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b122c);
        A00(this, migColorScheme.B7P());
    }

    @NeverInline
    public static void A00(C39194Iih c39194Iih, int i) {
        ProgressCircle progressCircle = c39194Iih.A09;
        Resources resources = c39194Iih.getResources();
        progressCircle.A01(i, resources.getDimension(C01882._name_removed__res_0x7f190008), resources.getDimension(C01882._name_removed__res_0x7f19000b));
        C37263Hm4 c37263Hm4 = new C37263Hm4(progressCircle);
        c39194Iih.A05 = c37263Hm4;
        c37263Hm4.setInterpolator(new LinearInterpolator());
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.Iih) */
    public static synchronized void A01(C39194Iih c39194Iih, short s) {
        synchronized (c39194Iih) {
            Integer num = c39194Iih.A03;
            if (num != null) {
                c39194Iih.A03 = null;
                C18N.A0V(c39194Iih.A07).markerEnd(385615800, num.intValue(), s);
            }
        }
    }

    public static void A02(C39194Iih c39194Iih, boolean z) {
        FbImageButton fbImageButton = c39194Iih.A0A;
        EnumC34131dQ enumC34131dQ = z ? EnumC34131dQ.A5m : !c39194Iih.A04 ? EnumC34131dQ.A5U : EnumC34131dQ.A7G;
        ShapeDrawable shapeDrawableA0G = AbstractC22358AkJ.A0G();
        Drawable drawableA0A = c39194Iih.A06.A0A(enumC34131dQ, c39194Iih.A01);
        shapeDrawableA0G.getPaint().setColor(c39194Iih.A00);
        LayerDrawable layerDrawableA0F = AbstractC22358AkJ.A0F(shapeDrawableA0G, drawableA0A);
        int iA00 = C0CS.A00(c39194Iih.getContext(), 5.0f);
        layerDrawableA0F.setLayerInset(1, iA00, iA00, iA00, iA00);
        fbImageButton.setImageDrawable(layerDrawableA0F);
    }

    @NeverInline
    public void A0U() {
        AbstractC36439HSu.A1A(this);
        A02(this, true);
        C37263Hm4 c37263Hm4 = this.A05;
        c37263Hm4.A00 = 0.0f;
        ProgressCircle progressCircle = c37263Hm4.A01;
        progressCircle.A00 = 0.0f;
        progressCircle.clearAnimation();
        progressCircle.setVisibility(8);
    }

    public void A0V(int i, int i2) {
        A02(this, true);
        if (i > 0) {
            ProgressCircle progressCircle = this.A09;
            progressCircle.A00 = (((i - i2) * HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) / i) % 360.0f;
            progressCircle.requestLayout();
        }
        C37263Hm4 c37263Hm4 = this.A05;
        ProgressCircle progressCircle2 = c37263Hm4.A01;
        c37263Hm4.A00 = progressCircle2.A00;
        progressCircle2.clearAnimation();
    }

    public void A0W(int i, int i2) {
        C37263Hm4 c37263Hm4;
        long j;
        AbstractC36439HSu.A1A(this);
        A02(this, false);
        if (i == i2) {
            c37263Hm4 = this.A05;
            j = i;
        } else {
            if (i > 0) {
                ProgressCircle progressCircle = this.A09;
                progressCircle.A00 = (((i - i2) * HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) / i) % 360.0f;
                progressCircle.requestLayout();
            }
            c37263Hm4 = this.A05;
            c37263Hm4.A00 = c37263Hm4.A01.A00;
            j = i2;
        }
        c37263Hm4.setDuration(j);
        ProgressCircle progressCircle2 = c37263Hm4.A01;
        progressCircle2.setVisibility(0);
        progressCircle2.startAnimation(c37263Hm4);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        JO2 jo2 = this.A02;
        if (jo2 != null) {
            if (i == 8 || i == 4) {
                C40896JWz c40896JWz = jo2.A00;
                c40896JWz.A04.A01(c40896JWz.A00);
            }
        }
    }
}
