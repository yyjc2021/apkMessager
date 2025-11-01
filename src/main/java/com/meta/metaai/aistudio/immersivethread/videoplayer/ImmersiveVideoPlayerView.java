package com.meta.metaai.aistudio.immersivethread.videoplayer;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.util.AttributeSet;
import android.view.View;
import com.meta.metaai.aistudio.immersivethread.prefetch.ImmersiveMediaPrefetcher;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165647oU;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36441HSw;
import p000X.AbstractC42501to;
import p000X.AbstractC42631u1;
import p000X.AbstractC42681u7;
import p000X.AbstractC42831uN;
import p000X.AbstractC43441vY;
import p000X.AbstractC51382Os7;
import p000X.AbstractC63382tr;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C0AQ;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.C36497HVq;
import p000X.C39459IpN;
import p000X.C40139J2d;
import p000X.C42112Jvf;
import p000X.C42114Jvh;
import p000X.C42115Jvi;
import p000X.C42451tj;
import p000X.C43311Kcy;
import p000X.C43558KhP;
import p000X.C43559KhQ;
import p000X.C4D0;
import p000X.C54129Qps;
import p000X.C55199RcL;
import p000X.C8RU;
import p000X.EnumC39746IuF;
import p000X.EnumC39810IvH;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44564Kyk;
import p000X.JP8;
import p000X.Pb5;
import p000X.QAW;
import p000X.QGX;
import p000X.RunnableC42993KTt;
import p000X.RunnableC42994KTu;
import p000X.TextureViewSurfaceTextureListenerC54159QxO;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ImmersiveVideoPlayerView extends AbstractC51382Os7 {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public EnumC39810IvH A06;
    public InterfaceC44564Kyk A07;
    public Integer A08;
    public Integer A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public final Runnable A0F;
    public final Runnable A0G;
    public final C0K4 A0H;
    public final C0K4 A0I;
    public final C4D0 A0J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImmersiveVideoPlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
        super.A06 = AbstractC93734aB.A1C(this);
        Object systemService = context.getSystemService("activity");
        C24750yX.A0K(systemService, AnonymousClass000.A00(140));
        AbstractC51382Os7.A08 = ((ActivityManager) systemService).getDeviceConfigurationInfo().reqGlEsVersion;
        setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC54159QxO(this));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Integer num = C0RG.A0C;
        this.A0H = AnonymousClass016.A00(num, C43558KhP.A00);
        Integer num2 = C0RG.A00;
        this.A09 = num2;
        this.A0A = true;
        this.A01 = 1.7777778f;
        this.A0I = AnonymousClass016.A00(num, C43559KhQ.A00);
        this.A00 = -1.0f;
        this.A08 = num2;
        this.A06 = EnumC39810IvH.A05;
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        this.A0J = AbstractC42831uN.A02(C0AQ.A02(AbstractC42631u1.A00, new C42451tj(null)));
        this.A0G = new RunnableC42994KTu(this);
        this.A0F = new RunnableC42993KTt(this);
        if (super.A05 != null) {
            throw AnonymousClass001.A0P("setRenderer has already been called for this instance.");
        }
        super.A00 = 2;
        Pb5 pb5 = new Pb5(this, 8);
        if (super.A05 != null) {
            throw AnonymousClass001.A0P("setRenderer has already been called for this instance.");
        }
        super.A02 = pb5;
        AbstractC36437HSs.A0V(this).setScreenOnWhilePlaying(true);
        AbstractC36437HSs.A0V(this).setLooping(false);
        AbstractC36437HSs.A0V(this).setOnCompletionListener(new C42112Jvf(this, 3));
        if (attributeSet != null) {
            Context contextA0B = AbstractC93734aB.A0B(this);
            int[] iArr = AbstractC43441vY.A1b;
            C24750yX.A0D(iArr);
            TypedArray typedArrayObtainStyledAttributes = contextA0B.obtainStyledAttributes(attributeSet, iArr, 0, 0);
            this.A00 = typedArrayObtainStyledAttributes.getFloat(0, -1.0f);
            this.A02 = typedArrayObtainStyledAttributes.getColor(1, 0);
            typedArrayObtainStyledAttributes.getBoolean(2, false);
            this.A0D = typedArrayObtainStyledAttributes.getBoolean(6, false);
            this.A05 = typedArrayObtainStyledAttributes.getInteger(5, -1);
            long integer = typedArrayObtainStyledAttributes.getInteger(3, -1);
            this.A04 = integer;
            if (this.A05 >= 0 || integer >= 0) {
                AbstractC36437HSs.A0V(this).setLooping(false);
            }
            this.A03 = typedArrayObtainStyledAttributes.getInteger(4, 2);
            Integer num3 = typedArrayObtainStyledAttributes.getInt(8, 0) == 0 ? num2 : C0RG.A01;
            C24750yX.A0G(num3, 0);
            this.A08 = num3;
            ((C54129Qps) this.A0I.getValue()).A06 = num3;
            int i = typedArrayObtainStyledAttributes.getInt(7, 0);
            if (i == 1) {
                num = C0RG.A01;
            } else if (i != 2) {
                num = num2;
            }
            C24750yX.A0G(num, 0);
            ((C54129Qps) this.A0I.getValue()).A05 = num;
            typedArrayObtainStyledAttributes.recycle();
            A02();
        }
        ((C54129Qps) this.A0I.getValue()).A04 = new JP8(this);
        C54129Qps c54129Qps = (C54129Qps) this.A0I.getValue();
        if (super.A05 != null) {
            throw AnonymousClass001.A0P("setRenderer has already been called for this instance.");
        }
        if (super.A02 == null) {
            super.A02 = new C39459IpN(this);
        }
        if (super.A03 == null) {
            super.A03 = new QGX(this);
        }
        if (super.A04 == null) {
            super.A04 = new QAW();
        }
        super.A01 = c54129Qps;
        C55199RcL c55199RcL = new C55199RcL(super.A06);
        c55199RcL.start();
        super.A05 = c55199RcL;
        bringToFront();
        setOpaque(false);
    }

    private final void A00() {
        try {
            Integer num = this.A09;
            if (num == C0RG.A0C || num == C0RG.A0N || num == C0RG.A0Y) {
                this.A06 = EnumC39810IvH.A05;
                AbstractC36437HSs.A0V(this).reset();
                A04(this, C0RG.A00);
            }
        } catch (IllegalStateException e) {
            C18960nH.A0H("ImmersiveVideoPlayerView", "Reset failed", e);
        }
    }

    private final void A01() {
        this.A0D = false;
        C0K4 c0k4 = this.A0I;
        ((C54129Qps) c0k4.getValue()).A09 = false;
        A02();
        C54129Qps c54129Qps = (C54129Qps) c0k4.getValue();
        synchronized (c54129Qps) {
            c54129Qps.A0A = true;
        }
    }

    private final void A02() {
        C0K4 c0k4 = this.A0I;
        ((C54129Qps) c0k4.getValue()).A09 = this.A0D;
        int i = this.A02;
        if (i != 0) {
            c0k4.getValue();
            Color.red(i);
            Color.green(i);
            Color.blue(i);
        }
        if (this.A00 != -1.0f) {
            c0k4.getValue();
        }
    }

    public static final void A03(MediaPlayer.OnPreparedListener onPreparedListener, ImmersiveVideoPlayerView immersiveVideoPlayerView) throws IllegalStateException {
        Integer num = immersiveVideoPlayerView.A09;
        if (num == C0RG.A00 || num == C0RG.A0Y) {
            C0K4 c0k4 = immersiveVideoPlayerView.A0H;
            ((MediaPlayer) c0k4.getValue()).setOnPreparedListener(new C42115Jvi(onPreparedListener, immersiveVideoPlayerView, 2));
            try {
                ((MediaPlayer) c0k4.getValue()).prepareAsync();
            } catch (IllegalStateException e) {
                C18960nH.A0H("ImmersiveVideoPlayerView", "prepareAsync error", e);
            }
        }
    }

    public static final void A04(ImmersiveVideoPlayerView immersiveVideoPlayerView, Integer num) {
        immersiveVideoPlayerView.A09 = num;
        Integer num2 = C0RG.A0C;
        Object value = immersiveVideoPlayerView.A0I.getValue();
        C54129Qps c54129Qps = (C54129Qps) value;
        synchronized (value) {
            if (num == num2) {
                c54129Qps.A07 = true;
            } else {
                c54129Qps.A07 = false;
                synchronized (value) {
                    if (c54129Qps.A08) {
                        c54129Qps.A08 = false;
                    }
                }
            }
        }
    }

    public static final void A05(ImmersiveVideoPlayerView immersiveVideoPlayerView, String str) {
        EnumC39810IvH enumC39810IvH;
        immersiveVideoPlayerView.A00();
        if (str == null) {
            enumC39810IvH = EnumC39810IvH.A03;
        } else {
            immersiveVideoPlayerView.A01();
            C40139J2d c40139J2dA01 = ImmersiveMediaPrefetcher.A01(AbstractC93734aB.A0B(immersiveVideoPlayerView), EnumC39746IuF.A03, str);
            if (c40139J2dA01 != null) {
                immersiveVideoPlayerView.A00();
                immersiveVideoPlayerView.A01();
                C0498xfca182f2 c0498xfca182f2 = new C0498xfca182f2(CoroutineExceptionHandler.Key, c40139J2dA01);
                C4D0 c4d0 = immersiveVideoPlayerView.A0J;
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                AbstractC42681u7.A02(null, c0498xfca182f2.plus(C8RU.A01), new C36497HVq(c40139J2dA01, immersiveVideoPlayerView, (InterfaceC09350Kg) null, 35), c4d0, 2);
                enumC39810IvH = EnumC39810IvH.A02;
            } else {
                C0499xc80f96e6 c0499xc80f96e6 = new C0499xc80f96e6(CoroutineExceptionHandler.Key);
                C4D0 c4d02 = immersiveVideoPlayerView.A0J;
                AbstractC63382tr abstractC63382tr2 = AbstractC42501to.A00;
                AbstractC42681u7.A02(null, c0499xc80f96e6.plus(C8RU.A01), new C43311Kcy(immersiveVideoPlayerView, str, null, 1), c4d02, 2);
                enumC39810IvH = EnumC39810IvH.A04;
            }
        }
        immersiveVideoPlayerView.A06 = enumC39810IvH;
    }

    public final void A06() {
        AbstractC36437HSs.A0V(this).release();
        A04(this, C0RG.A0j);
    }

    public final void A07() throws IllegalStateException {
        int iIntValue = this.A09.intValue();
        if (iIntValue == 1) {
            AbstractC36441HSw.A0i(this);
            InterfaceC44564Kyk interfaceC44564Kyk = this.A07;
            if (interfaceC44564Kyk != null) {
                interfaceC44564Kyk.Cdv();
                return;
            }
            return;
        }
        if (iIntValue == 3) {
            AbstractC36441HSw.A0i(this);
        } else if (iIntValue == 4) {
            A03(new C42114Jvh(this, 2), this);
        }
    }

    public final void A08(boolean z) {
        boolean z2;
        if (this.A0C != (!z)) {
            try {
                if (z) {
                    AbstractC36437HSs.A0V(this).setVolume(1.0f, 1.0f);
                    z2 = false;
                } else {
                    AbstractC36437HSs.A0V(this).setVolume(0.0f, 0.0f);
                    z2 = true;
                }
                this.A0C = z2;
            } catch (IllegalStateException e) {
                C18960nH.A0H("ImmersiveVideoPlayerView", AbstractC10760Rg.A1D("Toggle audio failed for audioEnabled: ", z), e);
            }
        }
    }

    @Override // p000X.AbstractC51382Os7, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(2144620140);
        super.onDetachedFromWindow();
        A06();
        AbstractC42831uN.A04(null, this.A0J);
        C0DX.A0C(777426353, iA06);
    }

    @Override // p000X.AbstractC51382Os7, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        float size = View.MeasureSpec.getSize(i);
        float size2 = View.MeasureSpec.getSize(i2);
        float f = size2 != 0.0f ? size / size2 : 0.0f;
        if (this.A08 == C0RG.A00) {
            float f2 = this.A01;
            if (f < f2) {
                size2 = size / f2;
            } else {
                float f3 = f2 * size2;
                setTranslationX(AbstractC36436HSr.A00(f3, size) * (-1.0f));
                size = f3;
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) size, mode), View.MeasureSpec.makeMeasureSpec((int) size2, mode2));
    }

    public /* synthetic */ ImmersiveVideoPlayerView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i));
    }
}
