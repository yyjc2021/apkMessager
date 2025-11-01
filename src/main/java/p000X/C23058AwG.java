package p000X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rsys.media.gen.StreamInfo;
import com.facebook.rsys.videorender.gen.VideoRenderSurface;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.meta.metaai.aistudio.immersivethread.embodiment.render.AlphaMaskTextureViewRenderer;
import com.meta.metaai.aistudio.immersivethread.view.NetworkImageView;
import com.meta.metaai.aistudio.immersivethread.view.StackedMediaView;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.functions.Function0;
import org.webrtc.ThreadUtils;
import org.webrtc.VideoFrame;

/* renamed from: X.AwG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23058AwG extends FrameLayout implements InterfaceC30153EAn {
    public CountDownTimer A00;
    public ImageView A01;
    public LinearLayout A02;
    public LinearLayout A03;
    public TextView A04;
    public TextView A05;
    public Cxg A06;
    public C26749Ciw A07;
    public D8V A08;
    public AlphaMaskTextureViewRenderer A09;
    public C27623Cyo A0A;
    public StackedMediaView A0B;
    public List A0C;
    public boolean A0D;
    public boolean A0E;
    public Integer A0F;

    public static final void A00(C23058AwG c23058AwG, Integer num) {
        C27623Cyo c27623Cyo = c23058AwG.A0A;
        if (c27623Cyo == null || !c27623Cyo.A00 || num == null) {
            return;
        }
        int iIntValue = num.intValue();
        if (iIntValue >= 5) {
            C26749Ciw c26749Ciw = c23058AwG.A07;
            if (c26749Ciw != null) {
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("game_mode", "WIN");
                c26749Ciw.A00.getParentFragmentManager().A1P("game_result", bundleA0G);
            }
            if (iIntValue > 5) {
                return;
            }
        }
        boolean zAreEqual = C24750yX.areEqual(c23058AwG.A0F, num);
        int i = 0;
        int iA03 = C18P.A03(c23058AwG.A0F);
        c23058AwG.A0F = num;
        int i2 = 0;
        for (Object obj : c23058AwG.A0C) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            ImageView imageView = (ImageView) obj;
            int i4 = C01903.lock_outlined;
            if (i2 < iIntValue) {
                i4 = C01903.lock_unlocked_gold;
            }
            imageView.setImageResource(i4);
            i2 = i3;
        }
        LinearLayout linearLayout = c23058AwG.A02;
        if (iIntValue <= 0 && iIntValue != 0) {
            i = 8;
        }
        linearLayout.setVisibility(i);
        if (zAreEqual || iIntValue <= iA03) {
            return;
        }
        for (int i5 = iA03; i5 < iIntValue; i5++) {
            ImageView imageView2 = (ImageView) c23058AwG.A0C.get(i5);
            imageView2.clearAnimation();
            imageView2.setImageResource(C01903.lock_outlined);
            imageView2.setScaleX(1.0f);
            imageView2.setScaleY(1.0f);
            imageView2.setAlpha(1.0f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView2, "scaleX", 1.0f, 2.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView2, "scaleY", 1.0f, 2.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView2, "alpha", 1.0f, 0.1f);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView2, "scaleX", 2.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(imageView2, "scaleY", 2.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(imageView2, "alpha", 0.1f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            animatorSet.setDuration(200L);
            animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
            animatorSet2.setDuration(300L);
            animatorSet2.setInterpolator(new BounceInterpolator());
            animatorSet.addListener(new C23006AvK(imageView2, 3));
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(animatorSet, animatorSet2);
            animatorSet3.setStartDelay((i5 - iA03) * 100);
            C0ID.A00(animatorSet3);
        }
        LinearLayout linearLayout2 = c23058AwG.A02;
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(linearLayout2, "scaleX", 1.0f, 1.02f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(linearLayout2, "scaleY", 1.0f, 1.02f, 1.0f);
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.playTogether(objectAnimatorOfFloat7, objectAnimatorOfFloat8);
        animatorSet4.setDuration(500L);
        animatorSet4.setInterpolator(new AccelerateDecelerateInterpolator());
        C0ID.A00(animatorSet4);
    }

    @Override // p000X.InterfaceC30153EAn
    public void AAZ(Function0 function0) {
        AlphaMaskTextureViewRenderer alphaMaskTextureViewRenderer = this.A09;
        alphaMaskTextureViewRenderer.setVisibility(0);
        alphaMaskTextureViewRenderer.setAlpha(0.0f);
        alphaMaskTextureViewRenderer.A01();
        alphaMaskTextureViewRenderer.A02();
        alphaMaskTextureViewRenderer.A01 = new C43751KkZ(17, function0, this);
        Cxg cxg = this.A06;
        if (cxg != null) {
            cxg.A01(alphaMaskTextureViewRenderer, ConstantsKt.CAMERA_ID_FRONT);
        }
    }

    @Override // p000X.InterfaceC30153EAn
    public void AO6() throws InterruptedException {
        VideoRenderSurface videoRenderSurface;
        if (this.A0D) {
            this.A0D = false;
            DB2.A06(this.A0B, this.A09, C29633Dvo.A00);
        }
        Cxg cxg = this.A06;
        if (cxg != null) {
            C24750yX.A0G(this.A09, 1);
            MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = ((C23143Axu) cxg.A00.A0J.getValue()).A0A.A04;
            if (metaAiRsysSdkRealTimeSession != null && (videoRenderSurface = metaAiRsysSdkRealTimeSession.A04.A03) != null) {
                videoRenderSurface.removeRenderItem(ConstantsKt.CAMERA_ID_FRONT, new StreamInfo(1, null));
            }
        }
        AlphaMaskTextureViewRenderer alphaMaskTextureViewRenderer = this.A09;
        if (alphaMaskTextureViewRenderer.A02) {
            TextureViewSurfaceTextureListenerC54163QxS textureViewSurfaceTextureListenerC54163QxS = alphaMaskTextureViewRenderer.A05;
            TextureViewSurfaceTextureListenerC54163QxS.A01(textureViewSurfaceTextureListenerC54163QxS, "Releasing.");
            CountDownLatch countDownLatch = new CountDownLatch(1);
            synchronized (textureViewSurfaceTextureListenerC54163QxS.A0J) {
                QO7 qo7 = textureViewSurfaceTextureListenerC54163QxS.A0R;
                if (qo7 == null) {
                    TextureViewSurfaceTextureListenerC54163QxS.A01(textureViewSurfaceTextureListenerC54163QxS, "Already released");
                } else {
                    qo7.A03.removeCallbacks(textureViewSurfaceTextureListenerC54163QxS.A0L);
                    Runnable runnable = textureViewSurfaceTextureListenerC54163QxS.A0K;
                    HandlerC51349OrS handlerC51349OrS = qo7.A03;
                    synchronized (handlerC51349OrS.A00) {
                        handlerC51349OrS.A01.remove(runnable);
                    }
                    qo7.A03.postAtFrontOfQueue(new RSO(textureViewSurfaceTextureListenerC54163QxS, countDownLatch));
                    HandlerC51349OrS handlerC51349OrS2 = qo7.A03;
                    InterfaceC56222RyQ interfaceC56222RyQ = qo7.A02;
                    interfaceC56222RyQ.getClass();
                    handlerC51349OrS2.post(new RP1(interfaceC56222RyQ));
                    handlerC51349OrS2.getLooper().quitSafely();
                    textureViewSurfaceTextureListenerC54163QxS.A0R = null;
                    ThreadUtils.awaitUninterruptibly(countDownLatch);
                    synchronized (textureViewSurfaceTextureListenerC54163QxS.A0G) {
                        VideoFrame videoFrame = textureViewSurfaceTextureListenerC54163QxS.A0V;
                        if (videoFrame != null) {
                            videoFrame.release();
                            textureViewSurfaceTextureListenerC54163QxS.A0V = null;
                        }
                    }
                    TextureViewSurfaceTextureListenerC54163QxS.A01(textureViewSurfaceTextureListenerC54163QxS, "Releasing done.");
                }
            }
            alphaMaskTextureViewRenderer.A02 = false;
        }
    }

    @Override // p000X.InterfaceC30153EAn
    public void Cbw() {
        D8V d8v = this.A08;
        StackedMediaView stackedMediaView = d8v.A05;
        NetworkImageView networkImageView = stackedMediaView.A02;
        C29641Dvw c29641Dvw = C29641Dvw.A00;
        DB2.A02(networkImageView, c29641Dvw);
        DB2.A02(stackedMediaView.A01, c29641Dvw);
        DB2.A02(d8v.A00, c29641Dvw);
        CountDownTimer countDownTimer = this.A00;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.A00 = null;
        this.A0E = false;
    }

    @Override // p000X.InterfaceC30153EAn
    public void Chp(Runnable runnable) {
        super.post(runnable);
    }

    @Override // p000X.InterfaceC30153EAn
    public void DHs(D5Z d5z) {
        int iIntValue;
        int iIntValue2;
        D8V d8v = this.A08;
        ConcurrentLinkedQueue concurrentLinkedQueue = d8v.A06;
        concurrentLinkedQueue.add(d5z);
        if (!d8v.A08 && !concurrentLinkedQueue.isEmpty()) {
            D8V.A00(d8v);
        }
        boolean z = d5z.A09;
        if (this.A0D != z) {
            this.A0D = z;
            if (z) {
                AlphaMaskTextureViewRenderer alphaMaskTextureViewRenderer = this.A09;
                alphaMaskTextureViewRenderer.setVisibility(0);
                alphaMaskTextureViewRenderer.setAlpha(1.0f);
            } else {
                DB2.A06(this.A0B, this.A09, C29633Dvo.A00);
            }
        }
        Integer num = d5z.A04;
        Integer num2 = d5z.A06;
        if (num == null || (iIntValue = num.intValue()) < 0 || num2 == null || (iIntValue2 = num2.intValue()) < 1) {
            AbstractC22354AkF.A16(this.A04.animate().alpha(0.0f), new RunnableC28676Dez(this));
        } else {
            int i = iIntValue + 1;
            if (i > iIntValue2) {
                i = iIntValue2;
            }
            TextView textView = this.A04;
            textView.animate().alpha(1.0f).start();
            textView.setText(AbstractC165617oR.A0s(getContext(), Integer.valueOf(i), num2, 2132019946));
        }
        A00(this, d5z.A05);
    }
}
