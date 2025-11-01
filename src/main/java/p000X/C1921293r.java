package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.rtc.incall.impl.countdown.RtcGroupCountdownOverlay;
import com.facebook.messaging.rtc.incall.impl.widgets.gradientbackground.GradientCallBackgroundView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.rtc.views.common.CountdownView;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.93r */
/* loaded from: classes5.dex */
public final class C1921293r extends C62082rd implements InterfaceC21975AdY {
    public static final String __redex_internal_original_name = "CountdownFragment";
    public FbUserSession A00;
    public RtcGroupCountdownOverlay A01;
    public final C0K4 A02 = C187138rF.A01(this, 7);

    @NeverInline
    public C1921293r() {
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
        C186958qt c186958qt = (C186958qt) AbstractC29061Hl.A06(AbstractC175878It.A02(this, __redex_internal_original_name), 66841);
        C8oM.A02(c186958qt).Bir("CountdownFragment_create");
        C8oM.A02(c186958qt).Bip("CountdownFragment_create", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x026e  */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) throws Resources.NotFoundException {
        RtcGroupCountdownOverlay rtcGroupCountdownOverlay;
        int i;
        RtcGroupCountdownOverlay rtcGroupCountdownOverlay2;
        RtcGroupCountdownOverlay rtcGroupCountdownOverlay3;
        RtcGroupCountdownOverlay rtcGroupCountdownOverlay4;
        boolean z;
        RtcGroupCountdownOverlay rtcGroupCountdownOverlay5;
        LithoView lithoView;
        C1GB c1gbA2N;
        CountdownView countdownView;
        CountdownView countdownView2;
        GradientCallBackgroundView gradientCallBackgroundView;
        C1921593v c1921593v = (C1921593v) interfaceC21880Abz;
        C24750yX.A0G(c1921593v, 0);
        final RtcGroupCountdownOverlay rtcGroupCountdownOverlay6 = this.A01;
        if (rtcGroupCountdownOverlay6 == null) {
            rtcGroupCountdownOverlay = this.A01;
            if (rtcGroupCountdownOverlay != null) {
                boolean zA1T = C18O.A1T((AbstractC93744aC.A05(this).getConfiguration().fontScale > 1.3f ? 1 : (AbstractC93744aC.A05(this).getConfiguration().fontScale == 1.3f ? 0 : -1)));
                if (rtcGroupCountdownOverlay.A0D && (countdownView2 = rtcGroupCountdownOverlay.A0B) != null) {
                    countdownView2.A05 = zA1T;
                }
            }
            i = c1921593v.A01;
            if (i > 0) {
                RtcGroupCountdownOverlay rtcGroupCountdownOverlay7 = this.A01;
                if (rtcGroupCountdownOverlay7 != null && rtcGroupCountdownOverlay7.A0D && (countdownView = rtcGroupCountdownOverlay7.A0B) != null) {
                    countdownView.A00 = i;
                    ValueAnimator valueAnimator = countdownView.A01;
                    if (valueAnimator == null) {
                        C24750yX.A0F(valueAnimator);
                    }
                    valueAnimator.setDuration(countdownView.A00 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                }
                RtcGroupCountdownOverlay rtcGroupCountdownOverlay8 = this.A01;
                if (rtcGroupCountdownOverlay8 != null && rtcGroupCountdownOverlay8.A0D) {
                    ((C8p4) AbstractC165607oQ.A13(C18P.A0H(), 67089)).A03(((C191188zH) ((InterfaceC22288Aj8) rtcGroupCountdownOverlay8.A03.get())).A01, "COUNTDOWN_RING_STARTED");
                    CountdownView countdownView3 = rtcGroupCountdownOverlay8.A0B;
                    if (countdownView3 != null) {
                        countdownView3.A06 = true;
                        ValueAnimator valueAnimator2 = countdownView3.A01;
                        if (valueAnimator2 == null) {
                            C24750yX.A0F(valueAnimator2);
                        }
                        C0ID.A00(valueAnimator2);
                    }
                    CountDownTimer countDownTimer = rtcGroupCountdownOverlay8.A00;
                    if (countDownTimer != null) {
                        countDownTimer.start();
                    }
                }
            }
            rtcGroupCountdownOverlay2 = this.A01;
            if (rtcGroupCountdownOverlay2 != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC07540Bh.A02(rtcGroupCountdownOverlay2, R.id._name_removed__res_0x7f0b05ce);
                C4Np c4Np = new C4Np();
                c4Np.A0A(constraintLayout);
                C4Np.A04(c4Np, R.id._name_removed__res_0x7f0b05d1).A03.A05 = 0.33f;
                c4Np.A08(constraintLayout);
                LithoView lithoView2 = rtcGroupCountdownOverlay2.A05;
                if (lithoView2 != null) {
                    lithoView2.setVisibility(0);
                }
                FbTextView fbTextView = rtcGroupCountdownOverlay2.A0A;
                if (fbTextView != null) {
                    fbTextView.setVisibility(0);
                }
            }
            InterfaceC78183kB interfaceC78183kB = c1921593v.A02;
            rtcGroupCountdownOverlay3 = this.A01;
            if (rtcGroupCountdownOverlay3 != null) {
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession != null) {
                    if (interfaceC78183kB.Bbr()) {
                        lithoView = rtcGroupCountdownOverlay3.A05;
                        if (lithoView != null) {
                            C53332Zj c53332ZjA05 = C53322Zi.A05(rtcGroupCountdownOverlay3.A04);
                            c53332ZjA05.A2P(fbUserSession);
                            c53332ZjA05.A2R((MigColorScheme) rtcGroupCountdownOverlay3.A02.get());
                            c53332ZjA05.A2Q(AbstractC53282Ze.A00);
                            c53332ZjA05.A2S(interfaceC78183kB);
                            c1gbA2N = c53332ZjA05.A2N();
                            lithoView.A10(c1gbA2N);
                        }
                    } else {
                        interfaceC78183kB.B2h();
                        int dimensionPixelSize = rtcGroupCountdownOverlay3.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190039);
                        lithoView = rtcGroupCountdownOverlay3.A05;
                        if (lithoView != null) {
                            C56842ge c56842geA00 = AbstractC186978qw.A00(fbUserSession, rtcGroupCountdownOverlay3.A04, interfaceC78183kB, dimensionPixelSize);
                            c56842geA00.A2U((MigColorScheme) rtcGroupCountdownOverlay3.A02.get());
                            c1gbA2N = c56842geA00.A2N();
                            lithoView.A10(c1gbA2N);
                        }
                    }
                }
            }
            rtcGroupCountdownOverlay4 = this.A01;
            if (rtcGroupCountdownOverlay4 != null) {
                CharSequence charSequence = c1921593v.A03;
                FbTextView fbTextView2 = rtcGroupCountdownOverlay4.A0A;
                if (fbTextView2 != null) {
                    fbTextView2.setText(charSequence);
                }
                FbTextView fbTextView3 = rtcGroupCountdownOverlay4.A0A;
                if (fbTextView3 != null) {
                    fbTextView3.setContentDescription(charSequence);
                }
            }
            if (c1921593v.A04 && (rtcGroupCountdownOverlay5 = this.A01) != null && !rtcGroupCountdownOverlay5.A0C) {
                rtcGroupCountdownOverlay5.A0C = true;
                AbstractC93754aD.A17(rtcGroupCountdownOverlay5.A0B);
            }
            z = c1921593v.A07;
            RtcGroupCountdownOverlay rtcGroupCountdownOverlay9 = this.A01;
            if (z) {
                if (rtcGroupCountdownOverlay9 != null) {
                    rtcGroupCountdownOverlay9.setVisibility(0);
                    return;
                }
                return;
            } else {
                if (rtcGroupCountdownOverlay9 != null) {
                    rtcGroupCountdownOverlay9.setVisibility(8);
                    return;
                }
                return;
            }
        }
        if (this.A00 != null) {
            final boolean z2 = c1921593v.A06;
            int i2 = c1921593v.A01;
            if (!rtcGroupCountdownOverlay6.A0D) {
                rtcGroupCountdownOverlay6.A0D = true;
                Context context = rtcGroupCountdownOverlay6.getContext();
                LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e06e2, rtcGroupCountdownOverlay6);
                Resources resources = rtcGroupCountdownOverlay6.getResources();
                resources.getConfiguration();
                rtcGroupCountdownOverlay6.A04 = new C41681s6(context);
                rtcGroupCountdownOverlay6.A01 = (ImageButton) rtcGroupCountdownOverlay6.requireViewById(R.id._name_removed__res_0x7f0b0983);
                rtcGroupCountdownOverlay6.A08 = (FbTextView) rtcGroupCountdownOverlay6.requireViewById(R.id._name_removed__res_0x7f0b0984);
                rtcGroupCountdownOverlay6.A09 = (FbTextView) rtcGroupCountdownOverlay6.requireViewById(R.id._name_removed__res_0x7f0b0985);
                rtcGroupCountdownOverlay6.A0B = (CountdownView) rtcGroupCountdownOverlay6.requireViewById(R.id._name_removed__res_0x7f0b0986);
                rtcGroupCountdownOverlay6.A05 = (LithoView) rtcGroupCountdownOverlay6.requireViewById(R.id._name_removed__res_0x7f0b05d1);
                rtcGroupCountdownOverlay6.A0A = (FbTextView) rtcGroupCountdownOverlay6.requireViewById(R.id._name_removed__res_0x7f0b05d0);
                rtcGroupCountdownOverlay6.A07 = (GradientCallBackgroundView) rtcGroupCountdownOverlay6.requireViewById(R.id._name_removed__res_0x7f0b0375);
                C0M4 c0m4 = rtcGroupCountdownOverlay6.A0E.A00;
                if (((C8G1) c0m4.get()).A00() && (gradientCallBackgroundView = rtcGroupCountdownOverlay6.A07) != null) {
                    gradientCallBackgroundView.setVisibility(0);
                }
                ImageButton imageButton = rtcGroupCountdownOverlay6.A01;
                if (imageButton != null) {
                    A8B.A01(imageButton, rtcGroupCountdownOverlay6, 36);
                }
                CountdownView countdownView4 = rtcGroupCountdownOverlay6.A0B;
                if (countdownView4 != null) {
                    countdownView4.A03 = new C1921793z(rtcGroupCountdownOverlay6);
                }
                C0M4 c0m42 = rtcGroupCountdownOverlay6.A02;
                int iB7S = ((MigColorScheme) c0m42.get()).B7S();
                FbTextView fbTextView4 = rtcGroupCountdownOverlay6.A08;
                if (fbTextView4 != null) {
                    fbTextView4.setTextColor(iB7S);
                }
                FbTextView fbTextView5 = rtcGroupCountdownOverlay6.A09;
                if (fbTextView5 != null) {
                    fbTextView5.setTextColor(iB7S);
                }
                CountdownView countdownView5 = rtcGroupCountdownOverlay6.A0B;
                if (countdownView5 != null) {
                    countdownView5.setColor(iB7S);
                }
                if (!((C8G1) c0m4.get()).A00()) {
                    rtcGroupCountdownOverlay6.setBackgroundColor(context.getColor(C01872._name_removed__res_0x7f180007));
                }
                FbTextView fbTextView6 = rtcGroupCountdownOverlay6.A09;
                if (fbTextView6 != null) {
                    fbTextView6.setText(z2 ? 2132035518 : 2132035413);
                }
                ImageButton imageButton2 = rtcGroupCountdownOverlay6.A01;
                if (imageButton2 != null) {
                    AbstractC165607oQ.A1E(context, imageButton2, 2132035429);
                }
                C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                ImageButton imageButton3 = rtcGroupCountdownOverlay6.A01;
                if (imageButton3 != null) {
                    imageButton3.setImageDrawable(c45761zkA0O.A08(EnumC34141dR.A16, C2JK.SIZE_32, ((MigColorScheme) c0m42.get()).AYk()));
                }
                float dimension = resources.getDimension(C01882._name_removed__res_0x7f190020);
                ImageButton imageButton4 = rtcGroupCountdownOverlay6.A01;
                if (imageButton4 != null) {
                    imageButton4.setBackground(AbstractC50172Iv.A03(dimension, ((MigColorScheme) c0m42.get()).Ajk(), ((MigColorScheme) c0m42.get()).B7N()));
                }
                final long j = i2 * 1000;
                rtcGroupCountdownOverlay6.A00 = new CountDownTimer(j) { // from class: X.93y
                    @Override // android.os.CountDownTimer
                    public void onFinish() {
                    }

                    @Override // android.os.CountDownTimer
                    public void onTick(long j2) {
                        FbTextView fbTextView7;
                        int iA07 = (int) (AbstractC93734aB.A07(j2) + 1);
                        RtcGroupCountdownOverlay rtcGroupCountdownOverlay10 = rtcGroupCountdownOverlay6;
                        if (!rtcGroupCountdownOverlay10.A0C || (fbTextView7 = rtcGroupCountdownOverlay10.A09) == null) {
                            return;
                        }
                        fbTextView7.setText(rtcGroupCountdownOverlay10.getResources().getString(z2 ? 2132035168 : 2132018770, AnonymousClass001.A1Z(iA07)));
                    }
                };
            }
            rtcGroupCountdownOverlay = this.A01;
            if (rtcGroupCountdownOverlay != null) {
            }
            i = c1921593v.A01;
            if (i > 0) {
            }
            rtcGroupCountdownOverlay2 = this.A01;
            if (rtcGroupCountdownOverlay2 != null) {
            }
            InterfaceC78183kB interfaceC78183kB2 = c1921593v.A02;
            rtcGroupCountdownOverlay3 = this.A01;
            if (rtcGroupCountdownOverlay3 != null) {
            }
            rtcGroupCountdownOverlay4 = this.A01;
            if (rtcGroupCountdownOverlay4 != null) {
            }
            if (c1921593v.A04) {
                rtcGroupCountdownOverlay5.A0C = true;
                AbstractC93754aD.A17(rtcGroupCountdownOverlay5.A0B);
            }
            z = c1921593v.A07;
            RtcGroupCountdownOverlay rtcGroupCountdownOverlay92 = this.A01;
            if (z) {
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(190645356);
        C24750yX.A0G(layoutInflater, 0);
        C186958qt c186958qt = (C186958qt) AbstractC29061Hl.A06(AbstractC175878It.A02(this, __redex_internal_original_name), 66841);
        C8oM.A02(c186958qt).Bir("CountdownFragment_onCreateView");
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0161, viewGroup, false);
        C8oM.A02(c186958qt).Bip("CountdownFragment_onCreateView", null);
        C0DX.A08(1382930985, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1733425693);
        C8r3.A0R(this.A02);
        super.onDestroyView();
        C0DX.A08(940458601, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        CountdownView countdownView;
        int iA02 = C0DX.A02(-1116544695);
        RtcGroupCountdownOverlay rtcGroupCountdownOverlay = this.A01;
        if (rtcGroupCountdownOverlay == null || !rtcGroupCountdownOverlay.A0D || (countdownView = rtcGroupCountdownOverlay.A0B) == null || !countdownView.A06) {
            C1921193q c1921193q = (C1921193q) this.A02.getValue();
            AbstractC165617oR.A0M(c1921193q.A06).A01();
            C1921193q.A00(c1921193q);
        }
        super.onStart();
        C0DX.A08(-436673368, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        CountdownView countdownView;
        int iA02 = C0DX.A02(1589174438);
        RtcGroupCountdownOverlay rtcGroupCountdownOverlay = this.A01;
        if (rtcGroupCountdownOverlay != null && rtcGroupCountdownOverlay.A0D && (countdownView = rtcGroupCountdownOverlay.A0B) != null && countdownView.A06) {
            CountDownTimer countDownTimer = rtcGroupCountdownOverlay.A00;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            CountdownView countdownView2 = rtcGroupCountdownOverlay.A0B;
            if (countdownView2 != null) {
                countdownView2.A06 = false;
                ValueAnimator valueAnimator = countdownView2.A01;
                C24750yX.A0F(valueAnimator);
                int iMax = Math.max(3, (int) ((1.0f - valueAnimator.getAnimatedFraction()) * countdownView2.A00));
                ValueAnimator valueAnimator2 = countdownView2.A01;
                C24750yX.A0F(valueAnimator2);
                valueAnimator2.cancel();
                if (iMax > 0) {
                    ((C1921193q) this.A02.getValue()).A00 = iMax;
                }
            }
        }
        super.onStop();
        C0DX.A08(-1761547101, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException, NumberFormatException {
        C24750yX.A0G(view, 0);
        C186958qt c186958qt = (C186958qt) AbstractC29061Hl.A06(AbstractC175878It.A02(this, __redex_internal_original_name), 66841);
        C8oM.A02(c186958qt).Bir("CountdownFragment_onViewCreated");
        RtcGroupCountdownOverlay rtcGroupCountdownOverlay = (RtcGroupCountdownOverlay) view.requireViewById(R.id._name_removed__res_0x7f0b05cf);
        this.A01 = rtcGroupCountdownOverlay;
        if (rtcGroupCountdownOverlay != null) {
            rtcGroupCountdownOverlay.A06 = new C1921393t(this);
        }
        C8r3.A0Q(this, this.A02);
        C8oM.A02(c186958qt).Bip("CountdownFragment_onViewCreated", null);
    }
}
