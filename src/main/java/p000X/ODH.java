package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.facebook.messaging.neue.nux.profilepic.PartialNuxCameraFragment;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class ODH implements Runnable {
    public static final String __redex_internal_original_name = "QuickCamAsync$3";
    public final /* synthetic */ NON A00;
    public final /* synthetic */ Integer A01;
    public final /* synthetic */ Object A02;

    public ODH(NON non, Integer num, Object obj) {
        this.A00 = non;
        this.A01 = num;
        this.A02 = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        int measuredHeight;
        ViewGroup.LayoutParams layoutParams;
        int measuredWidth;
        NON non = this.A00;
        Integer num = this.A01;
        Object obj = this.A02;
        non.A00.A01();
        C47773Mnx c47773Mnx = non.A05;
        if (c47773Mnx != null) {
            switch (num.intValue()) {
                case 0:
                case 2:
                    PartialNuxCameraFragment partialNuxCameraFragment = c47773Mnx.A00;
                    Context context = partialNuxCameraFragment.getContext();
                    if (context != null) {
                        int iA04 = AbstractC22358AkJ.A04(context);
                        NON non2 = partialNuxCameraFragment.A0C;
                        AnonymousClass066.A00(non2);
                        Preconditions.checkState(non2.A0D);
                        float f = non2.A08;
                        View view = partialNuxCameraFragment.A09;
                        if (iA04 == 1) {
                            measuredWidth = view.getMeasuredWidth();
                            int i = (int) (measuredWidth / f);
                            AnonymousClass066.A00(partialNuxCameraFragment.A0E);
                            ViewGroup.LayoutParams layoutParams2 = partialNuxCameraFragment.A02.getLayoutParams();
                            layoutParams2.width = measuredWidth;
                            layoutParams2.height = i;
                            float f2 = ((i - measuredWidth) / 2) + 2;
                            partialNuxCameraFragment.A02.setTranslationY(AbstractC36437HSs.A0S(partialNuxCameraFragment.A09).getDimensionPixelSize(C01882._name_removed__res_0x7f19002a) - f2);
                            partialNuxCameraFragment.A02.setLayoutParams(layoutParams2);
                            ViewGroup.LayoutParams layoutParams3 = partialNuxCameraFragment.A04.getLayoutParams();
                            layoutParams3.width = measuredWidth;
                            layoutParams3.height = measuredWidth;
                            partialNuxCameraFragment.A04.setLayoutParams(layoutParams3);
                            layoutParams = partialNuxCameraFragment.A06.getLayoutParams();
                            layoutParams.width = measuredWidth;
                            measuredHeight = (int) f2;
                        } else {
                            measuredHeight = view.getMeasuredHeight();
                            int i2 = (int) (measuredHeight * f);
                            AnonymousClass066.A00(partialNuxCameraFragment.A0E);
                            ViewGroup.LayoutParams layoutParams4 = partialNuxCameraFragment.A02.getLayoutParams();
                            layoutParams4.width = i2;
                            layoutParams4.height = measuredHeight;
                            partialNuxCameraFragment.A02.setLayoutParams(layoutParams4);
                            ViewGroup.LayoutParams layoutParams5 = partialNuxCameraFragment.A04.getLayoutParams();
                            layoutParams5.width = measuredHeight;
                            layoutParams5.height = measuredHeight;
                            partialNuxCameraFragment.A04.setLayoutParams(layoutParams5);
                            layoutParams = partialNuxCameraFragment.A06.getLayoutParams();
                            layoutParams.width = measuredWidth;
                        }
                        layoutParams.height = measuredHeight;
                        partialNuxCameraFragment.A06.setLayoutParams(layoutParams);
                        ViewGroup.LayoutParams layoutParams6 = partialNuxCameraFragment.A05.getLayoutParams();
                        layoutParams6.width = measuredWidth;
                        layoutParams6.height = measuredHeight;
                        partialNuxCameraFragment.A05.setLayoutParams(layoutParams6);
                        partialNuxCameraFragment.A04.setAlpha(0.8f);
                        break;
                    }
                    break;
                case 3:
                    MTU mtu = (MTU) obj;
                    byte[] bArr = mtu.A03;
                    int i3 = mtu.A01;
                    int i4 = mtu.A00;
                    PartialNuxCameraFragment partialNuxCameraFragment2 = c47773Mnx.A00;
                    View view2 = partialNuxCameraFragment2.A07;
                    Animation animation = partialNuxCameraFragment2.A0A;
                    AnonymousClass066.A00(animation);
                    view2.startAnimation(animation);
                    PartialNuxCameraFragment.A04(partialNuxCameraFragment2, i3, i4);
                    Bitmap bitmap = partialNuxCameraFragment2.A01;
                    AnonymousClass066.A00(bitmap);
                    AnonymousClass066.A05(AnonymousClass001.A1P(i3, bitmap.getWidth()));
                    AnonymousClass066.A05(i4 == partialNuxCameraFragment2.A01.getHeight());
                    QPG qpg = partialNuxCameraFragment2.A0D;
                    AnonymousClass066.A00(qpg);
                    qpg.A02(partialNuxCameraFragment2.A01, bArr, i3, i4);
                    QPG qpg2 = partialNuxCameraFragment2.A0D;
                    AnonymousClass066.A00(qpg2);
                    Bitmap bitmap2 = partialNuxCameraFragment2.A01;
                    Bitmap bitmap3 = partialNuxCameraFragment2.A00;
                    AnonymousClass066.A00(bitmap3);
                    AnonymousClass066.A00(partialNuxCameraFragment2.A0E);
                    qpg2.A01(bitmap2, bitmap3);
                    NON non3 = partialNuxCameraFragment2.A0C;
                    AnonymousClass066.A00(non3);
                    non3.A06();
                    C113475Ty c113475Ty = partialNuxCameraFragment2.A0M;
                    if (c113475Ty != null) {
                        c113475Ty.A07(0.0d);
                    }
                    PartialNuxCameraFragment.A03(partialNuxCameraFragment2, C01872._name_removed__res_0x7f180025);
                    PartialNuxCameraFragment.A02(partialNuxCameraFragment2);
                    break;
            }
        }
    }
}
