package com.meta.metaai.aistudio.immersivethread.embodiment.render;

import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.TextureView;
import com.facebook.rsys.rtc.RSVideoFrame;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.webrtc.EglBase$Context;
import org.webrtc.ThreadUtils;
import org.webrtc.VideoFrame;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC50865Og0;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C52782PtI;
import p000X.C53986QkR;
import p000X.C55143Raz;
import p000X.C55147Rb6;
import p000X.C55308Rf7;
import p000X.C55309Rf8;
import p000X.HandlerC51349OrS;
import p000X.InterfaceC55703Rn4;
import p000X.InterfaceC55848Rqw;
import p000X.InterfaceC56097Rvm;
import p000X.QB4;
import p000X.QB8;
import p000X.QI3;
import p000X.QNT;
import p000X.QO7;
import p000X.RSN;
import p000X.RSQ;
import p000X.RunnableC54818ROk;
import p000X.RunnableC54819ROl;
import p000X.TextureViewSurfaceTextureListenerC54163QxS;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class AlphaMaskTextureViewRenderer extends TextureView implements InterfaceC55848Rqw, InterfaceC55703Rn4 {
    public static final EglBase$Context A08;
    public Integer A00;
    public Function0 A01;
    public boolean A02;
    public int A03;
    public int A04;
    public final TextureViewSurfaceTextureListenerC54163QxS A05;
    public final C0K4 A06;
    public final QNT A07;

    static {
        int[] iArr = InterfaceC56097Rvm.A06;
        QB4 qb4 = QB4.$redex_init_class;
        A08 = new C55143Raz(null, iArr).AlJ();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AlphaMaskTextureViewRenderer(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public static final void A00(AlphaMaskTextureViewRenderer alphaMaskTextureViewRenderer) {
        Integer num = alphaMaskTextureViewRenderer.A00;
        if (num != null) {
            QNT qnt = alphaMaskTextureViewRenderer.A07;
            qnt.A00 = QB8.A00(num);
            qnt.A01 = QB8.A00(num);
        }
        alphaMaskTextureViewRenderer.requestLayout();
    }

    public final void A01() {
        if (this.A02) {
            return;
        }
        ThreadUtils.checkIsOnMainThread();
        this.A04 = 0;
        this.A03 = 0;
        TextureViewSurfaceTextureListenerC54163QxS textureViewSurfaceTextureListenerC54163QxS = this.A05;
        EglBase$Context eglBase$Context = A08;
        int[] iArr = InterfaceC56097Rvm.A06;
        C55147Rb6 c55147Rb6 = (C55147Rb6) this.A06.getValue();
        ThreadUtils.checkIsOnMainThread();
        textureViewSurfaceTextureListenerC54163QxS.A0U = this;
        synchronized (textureViewSurfaceTextureListenerC54163QxS.A0H) {
            textureViewSurfaceTextureListenerC54163QxS.A0Y = false;
            textureViewSurfaceTextureListenerC54163QxS.A06 = 0;
            textureViewSurfaceTextureListenerC54163QxS.A05 = 0;
            textureViewSurfaceTextureListenerC54163QxS.A01 = 0;
        }
        QO7 qo7A00 = QO7.A00(eglBase$Context, iArr);
        C24750yX.A0F(qo7A00);
        synchronized (textureViewSurfaceTextureListenerC54163QxS.A0J) {
            if (textureViewSurfaceTextureListenerC54163QxS.A0R != null) {
                throw C18O.A0W(textureViewSurfaceTextureListenerC54163QxS.A0M, "Already initialized");
            }
            TextureViewSurfaceTextureListenerC54163QxS.A01(textureViewSurfaceTextureListenerC54163QxS, "Initializing EglRenderer");
            textureViewSurfaceTextureListenerC54163QxS.A0R = qo7A00;
            textureViewSurfaceTextureListenerC54163QxS.A0T = c55147Rb6;
            Runnable runnable = textureViewSurfaceTextureListenerC54163QxS.A0K;
            HandlerC51349OrS handlerC51349OrS = qo7A00.A03;
            synchronized (handlerC51349OrS.A00) {
                try {
                    handlerC51349OrS.A01.add(runnable);
                } catch (Throwable th) {
                    throw th;
                }
            }
            textureViewSurfaceTextureListenerC54163QxS.A0Q = qo7A00.A01();
            HandlerC51349OrS handlerC51349OrS2 = qo7A00.A03;
            handlerC51349OrS2.post(textureViewSurfaceTextureListenerC54163QxS.A0B);
            TextureViewSurfaceTextureListenerC54163QxS.A00(textureViewSurfaceTextureListenerC54163QxS, System.nanoTime());
            AbstractC50865Og0.A1M(handlerC51349OrS2, textureViewSurfaceTextureListenerC54163QxS.A0L);
        }
        this.A02 = true;
    }

    public final void A02() {
        Integer num = C0RG.A01;
        if (this.A00 != num) {
            this.A00 = num;
            A00(this);
            ((C55147Rb6) this.A06.getValue()).A00 = num;
        }
        A00(this);
    }

    public final void A03(boolean z, boolean z2) {
        this.A05.A0X = z;
        C0K4 c0k4 = this.A06;
        ((C55147Rb6) c0k4.getValue()).A03 = z;
        ((C55147Rb6) c0k4.getValue()).A04 = z2;
    }

    @Override // p000X.InterfaceC55848Rqw
    public void C67() {
        this.A01.invoke();
    }

    @Override // p000X.InterfaceC55703Rn4
    public void C6r(RSVideoFrame rSVideoFrame) {
        C24750yX.A0G(rSVideoFrame, 0);
        rSVideoFrame.onFrameReadyToRender();
        TextureViewSurfaceTextureListenerC54163QxS textureViewSurfaceTextureListenerC54163QxS = this.A05;
        VideoFrame videoFrame = rSVideoFrame.getVideoFrame();
        C24750yX.A0C(videoFrame);
        textureViewSurfaceTextureListenerC54163QxS.onFrame(videoFrame);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002d A[PHI: r2
      0x002d: PHI (r2v1 int) = (r2v0 int), (r2v4 int) binds: [B:7:0x0008, B:8:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0007  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000a A[PHI: r2
      0x000a: PHI (r2v4 int) = (r2v0 int), (r2v5 int) binds: [B:7:0x0008, B:5:0x0005] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC55848Rqw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C72(int i, int i2, int i3) {
        int i4;
        boolean z;
        if (i3 != 0) {
            i4 = i2;
            if (i3 == 180) {
                i4 = i;
                if (i3 != 0) {
                    if (i3 == 180) {
                        i = i2;
                    }
                }
            }
        }
        if (this.A04 == i4) {
            z = this.A03 != i;
        }
        this.A04 = i4;
        this.A03 = i;
        RSQ rsq = new RSQ(this, z);
        if (Thread.currentThread() == AbstractC36437HSs.A15()) {
            rsq.run();
        } else {
            post(rsq);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ThreadUtils.checkIsOnMainThread();
        TextureViewSurfaceTextureListenerC54163QxS textureViewSurfaceTextureListenerC54163QxS = this.A05;
        float f = (i3 - i) / (i4 - i2);
        Integer num = this.A00;
        synchronized (textureViewSurfaceTextureListenerC54163QxS.A0E) {
            textureViewSurfaceTextureListenerC54163QxS.A00 = f;
            textureViewSurfaceTextureListenerC54163QxS.A0D = num;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        ThreadUtils.checkIsOnMainThread();
        Point pointA00 = this.A07.A00(i, i2, this.A04, this.A03);
        setMeasuredDimension(pointA00.x, pointA00.y);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlphaMaskTextureViewRenderer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        UUID uuid = TextureViewSurfaceTextureListenerC54163QxS.A0Z;
        C53986QkR c53986QkR = new C53986QkR();
        TextureViewSurfaceTextureListenerC54163QxS textureViewSurfaceTextureListenerC54163QxS = new TextureViewSurfaceTextureListenerC54163QxS();
        textureViewSurfaceTextureListenerC54163QxS.A0M = "TextureViewRenderer";
        textureViewSurfaceTextureListenerC54163QxS.A0W = c53986QkR;
        textureViewSurfaceTextureListenerC54163QxS.A0P = TextureViewSurfaceTextureListenerC54163QxS.A0Z;
        textureViewSurfaceTextureListenerC54163QxS.A0J = AnonymousClass001.A0S();
        textureViewSurfaceTextureListenerC54163QxS.A0K = new RunnableC54818ROk(textureViewSurfaceTextureListenerC54163QxS);
        textureViewSurfaceTextureListenerC54163QxS.A0N = AnonymousClass001.A0t();
        textureViewSurfaceTextureListenerC54163QxS.A0O = AnonymousClass001.A0t();
        textureViewSurfaceTextureListenerC54163QxS.A0C = new QI3(textureViewSurfaceTextureListenerC54163QxS);
        textureViewSurfaceTextureListenerC54163QxS.A0F = AnonymousClass001.A0S();
        textureViewSurfaceTextureListenerC54163QxS.A0A = AbstractC36435HSq.A0T();
        textureViewSurfaceTextureListenerC54163QxS.A0G = AnonymousClass001.A0S();
        textureViewSurfaceTextureListenerC54163QxS.A0E = AnonymousClass001.A0S();
        textureViewSurfaceTextureListenerC54163QxS.A0I = AnonymousClass001.A0S();
        C52782PtI c52782PtI = new C52782PtI();
        c52782PtI.A02 = 6408;
        c52782PtI.A04 = 0;
        c52782PtI.A01 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        textureViewSurfaceTextureListenerC54163QxS.A0S = c52782PtI;
        textureViewSurfaceTextureListenerC54163QxS.A0L = new RunnableC54819ROl(textureViewSurfaceTextureListenerC54163QxS);
        textureViewSurfaceTextureListenerC54163QxS.A0B = new RSN(textureViewSurfaceTextureListenerC54163QxS);
        textureViewSurfaceTextureListenerC54163QxS.A0H = AnonymousClass001.A0S();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = textureViewSurfaceTextureListenerC54163QxS;
        this.A07 = new QNT();
        this.A06 = AnonymousClass016.A00(C0RG.A0C, C55308Rf7.A00);
        this.A01 = C55309Rf8.A00;
        setOpaque(false);
        setSurfaceTextureListener(textureViewSurfaceTextureListenerC54163QxS);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AlphaMaskTextureViewRenderer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ AlphaMaskTextureViewRenderer(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
