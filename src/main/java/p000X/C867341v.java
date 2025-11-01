package p000X;

import android.view.animation.OvershootInterpolator;
import android.view.animation.RotateAnimation;
import com.facebook.messaging.composer.ComposerActionButton;
import com.facebook.messaging.composer.ComposerBarLeftPrimaryButtonsView;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.41v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C867341v {
    public int A00;
    public int A01;
    public Integer A02;
    public String A03;
    public boolean A04;
    public ComposerBarLeftPrimaryButtonsView A05;
    public final C0M4 A07 = new C271918d(32889);
    public final C0M4 A06 = new C271818c(16518);

    public C867341v(ComposerBarLeftPrimaryButtonsView composerBarLeftPrimaryButtonsView, C867241u c867241u) {
        Integer num = C0RG.A00;
        this.A02 = num;
        this.A04 = false;
        this.A03 = "text";
        this.A05 = composerBarLeftPrimaryButtonsView;
        composerBarLeftPrimaryButtonsView.getLayoutParams();
        this.A05.getLayoutParams();
        this.A05.setOnClickListener(new ViewOnClickListenerC92674Vk(this, c867241u, 1));
        A02(num);
    }

    @NeverInline
    public static void A00(C867341v c867341v, Integer num) {
        if ((c867341v.A04 && num == C0RG.A00) || num == C0RG.A0Y) {
            c867341v.A05.setVisibility(8);
        } else {
            c867341v.A05.setVisibility(0);
        }
    }

    public void A01(Boolean bool) {
        ComposerBarLeftPrimaryButtonsView composerBarLeftPrimaryButtonsView = this.A05;
        float f = 45.0f;
        float f2 = 0.0f;
        if (!bool.booleanValue()) {
            f2 = 45.0f;
            f = 0.0f;
        }
        RotateAnimation rotateAnimation = new RotateAnimation(f2, f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(500L);
        rotateAnimation.setInterpolator(new OvershootInterpolator(1.0f));
        rotateAnimation.setFillAfter(true);
        composerBarLeftPrimaryButtonsView.A03.startAnimation(rotateAnimation);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(Integer num) {
        ComposerActionButton composerActionButton;
        ComposerBarLeftPrimaryButtonsView composerBarLeftPrimaryButtonsView = this.A05;
        composerBarLeftPrimaryButtonsView.clearAnimation();
        int iIntValue = num.intValue();
        Integer num2 = iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? iIntValue != 4 ? C0RG.A00 : C0RG.A0Y : C0RG.A0N : C0RG.A01 : C0RG.A0C;
        composerBarLeftPrimaryButtonsView.A04 = num2;
        composerBarLeftPrimaryButtonsView.clearAnimation();
        composerBarLeftPrimaryButtonsView.A03.setVisibility(8);
        composerBarLeftPrimaryButtonsView.A01.setVisibility(8);
        composerBarLeftPrimaryButtonsView.A00.setVisibility(8);
        composerBarLeftPrimaryButtonsView.A02.setVisibility(8);
        int iIntValue2 = num2.intValue();
        if (iIntValue2 == 0) {
            composerActionButton = composerBarLeftPrimaryButtonsView.A03;
        } else if (iIntValue2 == 1) {
            composerActionButton = composerBarLeftPrimaryButtonsView.A01;
        } else {
            if (iIntValue2 != 2) {
                if (iIntValue2 == 3) {
                    composerActionButton = composerBarLeftPrimaryButtonsView.A02;
                }
                if (num == this.A02) {
                    A00(this, num);
                    this.A02 = num;
                    return;
                }
                return;
            }
            composerActionButton = composerBarLeftPrimaryButtonsView.A00;
        }
        composerActionButton.setVisibility(0);
        if (num == this.A02) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(String str) {
        boolean z;
        this.A03 = str;
        this.A07.get();
        boolean zEquals = "more_drawer".equals(str);
        if (!zEquals) {
            z = "text".equals(str);
        }
        ComposerBarLeftPrimaryButtonsView composerBarLeftPrimaryButtonsView = this.A05;
        composerBarLeftPrimaryButtonsView.setSelected(zEquals);
        int i = z ? this.A01 : this.A00;
        int i2 = this.A01;
        composerBarLeftPrimaryButtonsView.A03.A00(i, i2);
        composerBarLeftPrimaryButtonsView.A01.A00(i2, i2);
        composerBarLeftPrimaryButtonsView.A00.A00(i2, i2);
        composerBarLeftPrimaryButtonsView.A02.A00(i2, -50637);
    }

    public void A04(boolean z) {
        ComposerBarLeftPrimaryButtonsView composerBarLeftPrimaryButtonsView = this.A05;
        composerBarLeftPrimaryButtonsView.setSelected(z);
        if (composerBarLeftPrimaryButtonsView.A04.intValue() == 3) {
            ComposerActionButton composerActionButton = composerBarLeftPrimaryButtonsView.A02;
            boolean zIsSelected = composerBarLeftPrimaryButtonsView.isSelected();
            C24750yX.A0G(composerActionButton, 0);
            composerActionButton.clearAnimation();
            (zIsSelected ? composerActionButton.animate().rotation(-15.0f).scaleX(1.6f).scaleY(1.6f).translationY(-50.0f) : composerActionButton.animate().rotation(0.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f)).setDuration(150L).start();
        }
    }
}
