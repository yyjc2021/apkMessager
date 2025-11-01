package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.rtc.incall.impl.chiclet.ChicletParticipantsView;
import com.facebook.p104rp.platform.p105ui.participant.video.surfaceview.SurfaceViewVideoViewController;
import com.facebook.p116ui.edittext.AnimatedHintsTextLayout;
import com.facebook.rsys.videorender.gen.VideoRenderApi;
import com.facebook.widget.RoundedCornersFrameLayout;
import com.google.android.material.bottomappbar.BottomAppBar$Behavior;
import com.google.common.base.Preconditions;

/* loaded from: classes8.dex */
public final class K0K implements View.OnLayoutChangeListener {

    /* renamed from: $t */
    public final int f2321$t;
    public final Object A00;

    public K0K(Object obj, int i) {
        this.f2321$t = i;
        this.A00 = obj;
    }

    public static void A00(View view, Object obj, int i) {
        view.addOnLayoutChangeListener(new K0K(obj, i));
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        String str;
        C41976Jt4 c41976Jt4;
        switch (this.f2321$t) {
            case 0:
                ((SearchView) this.A00).adjustDropDownSizeAndPosition();
                return;
            case 1:
                SAC.A00((SAC) this.A00);
                return;
            case 2:
                C42039JuN c42039JuN = (C42039JuN) this.A00;
                if (i2 - i4 != i6 - i8) {
                    C42039JuN.A09(c42039JuN);
                    return;
                }
                return;
            case 3:
                PopupWindow popupWindow = (PopupWindow) this.A00;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                    return;
                }
                return;
            case 4:
                IY8 iy8 = (IY8) this.A00;
                CallerContext callerContext = IY8.A0c;
                Preconditions.checkNotNull(iy8.A0H);
                FrameLayout frameLayout = iy8.A03;
                int measuredHeight = iy8.A0B.getMeasuredHeight() + iy8.A00.getMeasuredHeight();
                Preconditions.checkNotNull(view);
                Preconditions.checkNotNull(frameLayout);
                if (frameLayout.getVisibility() == 0) {
                    ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                    layoutParams.width = view.getMeasuredWidth();
                    layoutParams.height = view.getMeasuredHeight() - measuredHeight;
                    frameLayout.setLayoutParams(layoutParams);
                }
                C40890JWt c40890JWt = iy8.A0I;
                Preconditions.checkNotNull(c40890JWt);
                iy8.A0B.A06(new C42521KAt(c40890JWt, 3));
                return;
            case 5:
                int i9 = i4 - i2;
                int i10 = i8 - i6;
                if (i7 - i5 == i3 - i && i10 == i9) {
                    return;
                }
                C39238IkA c39238IkA = (C39238IkA) this.A00;
                C39238IkA.A03(c39238IkA, c39238IkA.A00);
                RoundedCornersFrameLayout roundedCornersFrameLayout = c39238IkA.A0S;
                if (roundedCornersFrameLayout == null) {
                    str = "blurFrameLayout";
                    break;
                } else {
                    roundedCornersFrameLayout.setLayoutParams(C39238IkA.A00(c39238IkA));
                    return;
                }
            case 6:
                if (view == null || view.getVisibility() != 0 || (c41976Jt4 = ((C37788HxU) this.A00).A00) == null) {
                    return;
                }
                int i11 = i3 - i;
                int i12 = i4 - i2;
                C42349K4c c42349K4c = c41976Jt4.A00;
                CallerContext callerContext2 = C42349K4c.A1j;
                C42041JuR c42041JuR = c42349K4c.A11;
                c42041JuR.A0l(i11, i12);
                if (i11 == 0 || i12 == 0) {
                    return;
                }
                c42041JuR.A0u(c42349K4c.A1D.A0B.A0J, false);
                return;
            case 7:
                ChicletParticipantsView chicletParticipantsView = (ChicletParticipantsView) this.A00;
                if (!chicletParticipantsView.A05 || i == i5) {
                    return;
                }
                JYG jyg = (JYG) AbstractC29061Hl.A06((AnonymousClass473) chicletParticipantsView.A06.getValue(), 114754);
                int dimensionPixelOffset = i + chicletParticipantsView.getResources().getDimensionPixelOffset(2132344837);
                if (!jyg.A07 || jyg.A00 == dimensionPixelOffset) {
                    return;
                }
                jyg.A00 = dimensionPixelOffset;
                for (InterfaceC44304KuP interfaceC44304KuP : jyg.A06) {
                    if (interfaceC44304KuP instanceof C38808IaN) {
                        C38808IaN c38808IaN = (C38808IaN) interfaceC44304KuP;
                        if (2 - c38808IaN.f2258$t == 0) {
                            C38818IaX.A04((C38818IaX) c38808IaN.A00);
                        }
                    }
                }
                return;
            case 8:
                C42151JyW c42151JyW = (C42151JyW) this.A00;
                c42151JyW.A02.removeOnLayoutChangeListener(this);
                C42151JyW.A00(c42151JyW);
                return;
            case 9:
                int i13 = i8 - i6;
                int i14 = i3 - i;
                int i15 = i4 - i2;
                if (i7 - i5 == i14 && i13 == i15) {
                    return;
                }
                SurfaceViewVideoViewController surfaceViewVideoViewController = (SurfaceViewVideoViewController) this.A00;
                VideoRenderApi videoRenderApi = surfaceViewVideoViewController.A04;
                String str2 = surfaceViewVideoViewController.A06;
                if (str2 == null) {
                    throw AnonymousClass001.A0O();
                }
                videoRenderApi.setDisplayResolution(str2, 1, i14, i15);
                return;
            case 10:
                int i16 = i4 - i2;
                int i17 = i8 - i6;
                if (i7 - i5 == i3 - i && i17 == i16) {
                    return;
                }
                AbstractC39237Ik9 abstractC39237Ik9 = (AbstractC39237Ik9) this.A00;
                AbstractC39237Ik9.A01(abstractC39237Ik9, abstractC39237Ik9.A0O ? abstractC39237Ik9.A01 : 0);
                return;
            case 11:
                AnimatedHintsTextLayout animatedHintsTextLayout = (AnimatedHintsTextLayout) this.A00;
                TextView textView = animatedHintsTextLayout.A07;
                if (textView != null) {
                    AnimatedHintsTextLayout.A02(textView, animatedHintsTextLayout);
                    TextView textView2 = animatedHintsTextLayout.A08;
                    if (textView2 != null) {
                        AnimatedHintsTextLayout.A02(textView2, animatedHintsTextLayout);
                        AnimatedHintsTextLayout.A04(animatedHintsTextLayout);
                        animatedHintsTextLayout.invalidate();
                        animatedHintsTextLayout.requestLayout();
                        return;
                    }
                    str = "nextHintTextView";
                    break;
                } else {
                    str = "currentHintTextView";
                    break;
                }
            default:
                ((BottomAppBar$Behavior) this.A00).A00.get();
                view.removeOnLayoutChangeListener(this);
                return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
