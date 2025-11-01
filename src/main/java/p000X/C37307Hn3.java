package p000X;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.orca.R$layout.C01932;
import com.meta.metaai.aistudio.immersivethread.prefetch.ImmersiveMediaPrefetcher;
import com.meta.metaai.aistudio.immersivethread.videoplayer.C0496x48d67eb;
import com.meta.metaai.aistudio.immersivethread.videoplayer.C0497x4dae33c8;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;
import com.meta.metaai.aistudio.immersivethread.view.StackedImageView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hn3, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37307Hn3 extends FrameLayout {
    public Handler A00;
    public FrameLayout A01;
    public InterfaceC44390Kvt A02;
    public C41768JnD A03;
    public C41897JrI A04;
    public ImmersiveVideoPlayerView A05;
    public StackedImageView A06;
    public Runnable A07;
    public Function0 A08;
    public Function0 A09;
    public Function1 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public Runnable A0D;

    private final void A00() {
        C41897JrI c41897JrI = this.A04;
        if (c41897JrI != null) {
            try {
                c41897JrI.A03();
                C41897JrI.A00(c41897JrI).release();
            } catch (IllegalStateException e) {
                C18960nH.A0H("ImmersiveAudioPlayer", "releaseMediaPlayer", e);
            }
        }
        this.A04 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C41769JnE c41769JnE, C37307Hn3 c37307Hn3, boolean z) {
        boolean z2;
        EnumC39810IvH enumC39810IvH;
        C41897JrI c41897JrI = c37307Hn3.A04;
        if (c41897JrI == null) {
            if (z) {
                ImmersiveVideoPlayerView immersiveVideoPlayerView = c37307Hn3.A05;
                if (immersiveVideoPlayerView != null) {
                    immersiveVideoPlayerView.A06();
                }
                c37307Hn3.A01.removeAllViews();
                c37307Hn3.A05 = null;
            }
            Context contextA0B = AbstractC93734aB.A0B(c37307Hn3);
            c41897JrI = new C41897JrI();
            c41897JrI.A00 = contextA0B;
            AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
            c41897JrI.A06 = AbstractC42831uN.A02(C0AQ.A02(AbstractC42631u1.A00, new C42451tj(null)));
            C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, C43554KhL.A00);
            c41897JrI.A02 = c0k4A00;
            c41897JrI.A04 = C43556KhN.A00;
            c41897JrI.A05 = C43879Kmp.A00;
            c41897JrI.A03 = C43555KhM.A00;
            c41897JrI.A01 = EnumC39810IvH.A05;
            ((MediaPlayer) c0k4A00.getValue()).setScreenOnWhilePlaying(true);
            C41897JrI.A00(c41897JrI).setLooping(false);
            C41897JrI.A00(c41897JrI).setOnCompletionListener(new C42112Jvf(c41897JrI, 2));
            C41897JrI.A00(c41897JrI).setOnErrorListener(new DDP(c41897JrI, 4));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c37307Hn3.A04 = c41897JrI;
        }
        if (c41897JrI.A08) {
            return;
        }
        if (c41897JrI.A09) {
            Runnable runnable = c37307Hn3.A07;
            if (runnable != null) {
                c37307Hn3.A00.removeCallbacks(runnable);
            }
            RunnableC42990KTq runnableC42990KTq = new RunnableC42990KTq(c37307Hn3);
            c37307Hn3.A00.post(runnableC42990KTq);
            c37307Hn3.A07 = runnableC42990KTq;
            return;
        }
        try {
            String str = c41769JnE.A00;
            if (str != null) {
                C41897JrI.A01(c41897JrI);
                Context context = c41897JrI.A00;
                C24750yX.A0G(context, 0);
                C40139J2d c40139J2dA01 = ImmersiveMediaPrefetcher.A01(context, EnumC39746IuF.A02, str);
                if (c40139J2dA01 != null) {
                    C0497x4dae33c8 c0497x4dae33c8 = new C0497x4dae33c8(CoroutineExceptionHandler.Key, c40139J2dA01);
                    C4D0 c4d0 = c41897JrI.A06;
                    AbstractC63382tr abstractC63382tr2 = AbstractC42501to.A00;
                    AbstractC42681u7.A02(null, c0497x4dae33c8.plus(C8RU.A01), new C36497HVq(c40139J2dA01, c41897JrI, (InterfaceC09350Kg) null, 33), c4d0, 2);
                    enumC39810IvH = EnumC39810IvH.A02;
                } else {
                    C0496x48d67eb c0496x48d67eb = new C0496x48d67eb(CoroutineExceptionHandler.Key);
                    C4D0 c4d02 = c41897JrI.A06;
                    AbstractC63382tr abstractC63382tr3 = AbstractC42501to.A00;
                    AbstractC42681u7.A02(null, c0496x48d67eb.plus(C8RU.A01), new C43311Kcy(c41897JrI, str, null, 0), c4d02, 2);
                    enumC39810IvH = EnumC39810IvH.A04;
                }
                c41897JrI.A01 = enumC39810IvH;
            }
            if (!c41769JnE.A06) {
                C41768JnD c41768JnD = c37307Hn3.A03;
                InterfaceC44390Kvt kll = c37307Hn3.A02;
                if (kll == null) {
                    kll = new KLL(c37307Hn3);
                    c37307Hn3.A02 = kll;
                }
                c41768JnD.A02(kll);
                z2 = C41768JnD.A01(c37307Hn3.A03);
            }
            c41897JrI.A04(z2);
            c41897JrI.A04 = C43751KkZ.A00(c41769JnE, c37307Hn3, 20);
            Function1 function1 = c37307Hn3.A0A;
            C24750yX.A0G(function1, 0);
            c41897JrI.A05 = function1;
        } catch (Exception e) {
            String strA0Z = AbstractC10760Rg.A0Z("Failed to initialize audio player for intro audio with url: ", c41769JnE.A00);
            C18960nH.A0H("threadPreviewView", strA0Z, e);
            Function1 function12 = c37307Hn3.A0C;
            String message = e.getMessage();
            if (message != null) {
                strA0Z = message;
            }
            function12.invoke(strA0Z);
        }
    }

    public static final void A02(C41769JnE c41769JnE, C37307Hn3 c37307Hn3, boolean z) {
        ImmersiveVideoPlayerView immersiveVideoPlayerView = c37307Hn3.A05;
        if (immersiveVideoPlayerView == null) {
            if (z) {
                c37307Hn3.A00();
            }
            LayoutInflater layoutInflaterA06 = ECH.A06(c37307Hn3);
            FrameLayout frameLayout = c37307Hn3.A01;
            View viewA0C = ECF.A0C(layoutInflaterA06, frameLayout, C01932._name_removed__res_0x7f1e029d);
            C24750yX.A0K(viewA0C, "null cannot be cast to non-null type com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView");
            immersiveVideoPlayerView = (ImmersiveVideoPlayerView) viewA0C;
            frameLayout.addView(immersiveVideoPlayerView);
            c37307Hn3.A05 = immersiveVideoPlayerView;
        }
        Integer num = immersiveVideoPlayerView.A09;
        if (num != C0RG.A0C) {
            if (num == C0RG.A01) {
                A03(c37307Hn3);
                return;
            }
            FrameLayout frameLayout2 = c37307Hn3.A01;
            boolean z2 = false;
            frameLayout2.setVisibility(0);
            frameLayout2.setAlpha(0.0f);
            try {
                String str = c41769JnE.A03;
                if (str != null) {
                    ImmersiveVideoPlayerView.A05(immersiveVideoPlayerView, str);
                }
                if (!c41769JnE.A06) {
                    C41768JnD c41768JnD = c37307Hn3.A03;
                    InterfaceC44390Kvt kll = c37307Hn3.A02;
                    if (kll == null) {
                        kll = new KLL(c37307Hn3);
                        c37307Hn3.A02 = kll;
                    }
                    c41768JnD.A02(kll);
                    if (C41768JnD.A01(c37307Hn3.A03) && z) {
                        z2 = true;
                    }
                }
                immersiveVideoPlayerView.A08(z2);
                immersiveVideoPlayerView.A07 = new KLN(c41769JnE, c37307Hn3);
            } catch (Exception e) {
                String strA0Z = AbstractC10760Rg.A0Z("Failed to initialize video player for intro video with url: ", c41769JnE.A03);
                C18960nH.A0H("threadPreviewView", strA0Z, e);
                Function1 function1 = c37307Hn3.A0C;
                String message = e.getMessage();
                if (message != null) {
                    strA0Z = message;
                }
                function1.invoke(strA0Z);
            }
        }
    }

    public static final void A03(C37307Hn3 c37307Hn3) {
        ImmersiveVideoPlayerView immersiveVideoPlayerView = c37307Hn3.A05;
        if (immersiveVideoPlayerView != null) {
            AbstractC36437HSs.A0V(immersiveVideoPlayerView).seekTo(1);
        }
        Runnable runnable = c37307Hn3.A0D;
        if (runnable != null) {
            c37307Hn3.A00.removeCallbacks(runnable);
        }
        RunnableC42991KTr runnableC42991KTr = new RunnableC42991KTr(c37307Hn3);
        c37307Hn3.A00.postDelayed(runnableC42991KTr, 500L);
        c37307Hn3.A0D = runnableC42991KTr;
    }

    public static final void A04(C37307Hn3 c37307Hn3) throws IllegalStateException {
        Runnable runnable = c37307Hn3.A07;
        if (runnable != null) {
            c37307Hn3.A00.removeCallbacks(runnable);
        }
        c37307Hn3.A07 = null;
        Runnable runnable2 = c37307Hn3.A0D;
        if (runnable2 != null) {
            c37307Hn3.A00.removeCallbacks(runnable2);
        }
        c37307Hn3.A0D = null;
        InterfaceC44390Kvt interfaceC44390Kvt = c37307Hn3.A02;
        if (interfaceC44390Kvt != null) {
            c37307Hn3.A03.A03(interfaceC44390Kvt);
            c37307Hn3.A02 = null;
        }
        ImmersiveVideoPlayerView immersiveVideoPlayerView = c37307Hn3.A05;
        if (immersiveVideoPlayerView != null) {
            Integer num = immersiveVideoPlayerView.A09;
            if (num == C0RG.A0C || num == C0RG.A0N) {
                AbstractC36437HSs.A0V(immersiveVideoPlayerView).stop();
            }
            ImmersiveVideoPlayerView.A04(immersiveVideoPlayerView, C0RG.A0Y);
        }
        ImmersiveVideoPlayerView immersiveVideoPlayerView2 = c37307Hn3.A05;
        if (immersiveVideoPlayerView2 != null) {
            immersiveVideoPlayerView2.A0A = false;
            immersiveVideoPlayerView2.A07 = null;
        }
        FrameLayout frameLayout = c37307Hn3.A01;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        C41897JrI c41897JrI = c37307Hn3.A04;
        if (c41897JrI != null) {
            c41897JrI.A03();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() throws IllegalStateException {
        int iA06 = C0DX.A06(1644845054);
        super.onDetachedFromWindow();
        A04(this);
        ImmersiveVideoPlayerView immersiveVideoPlayerView = this.A05;
        if (immersiveVideoPlayerView != null) {
            immersiveVideoPlayerView.A06();
        }
        this.A01.removeAllViews();
        this.A05 = null;
        A00();
        C0DX.A0C(-932827675, iA06);
    }
}
