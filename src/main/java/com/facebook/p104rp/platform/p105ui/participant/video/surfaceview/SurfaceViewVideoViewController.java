package com.facebook.p104rp.platform.p105ui.participant.video.surfaceview;

import android.view.View;
import com.facebook.rsys.media.gen.StreamInfo;
import com.facebook.rsys.videorender.gen.VideoRenderApi;
import com.facebook.rsys.videorender.gen.VideoRenderItem;
import com.facebook.rsys.videorender.gen.VideoRenderSurface;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.webrtc.EglBase$Context;
import p000X.AWo;
import p000X.AbstractC165627oS;
import p000X.AbstractC42681u7;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.BTN;
import p000X.BTS;
import p000X.C03R;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0Js;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C206109q5;
import p000X.C210419zs;
import p000X.C22416AlG;
import p000X.C24750yX;
import p000X.C28995Dkl;
import p000X.C4D0;
import p000X.C53832Qgx;
import p000X.C9US;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC09530Lf;
import p000X.InterfaceC880948m;
import p000X.QIE;
import p000X.SurfaceHolderCallbackC51379Os4;
import p000X.SurfaceHolderCallbackC54154QxH;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class SurfaceViewVideoViewController {
    public View.OnLayoutChangeListener A00;
    public C0Js A01;
    public BTN A02;
    public C206109q5 A03;
    public VideoRenderApi A04;
    public Integer A05;
    public String A06;
    public C0K4 A07;
    public Function1 A08;
    public SurfaceHolderCallbackC51379Os4 A09;
    public boolean A0A;
    public volatile long A0B;
    public volatile C03R A0C;
    public volatile Function0 A0D;
    public volatile InterfaceC880948m A0E;
    public volatile InterfaceC880948m A0F;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(SurfaceViewVideoViewController surfaceViewVideoViewController, InterfaceC09350Kg interfaceC09350Kg, InterfaceC09530Lf interfaceC09530Lf) throws Throwable {
        C28995Dkl c28995Dkl;
        if (C28995Dkl.A00(49, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(surfaceViewVideoViewController, interfaceC09350Kg, 49);
            }
        }
        Object objA00 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            AWo aWo = new AWo(3, null);
            c28995Dkl.A01 = surfaceViewVideoViewController;
            c28995Dkl.A00 = 1;
            objA00 = AbstractC42681u7.A00(c28995Dkl, interfaceC09530Lf, aWo);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            surfaceViewVideoViewController = (SurfaceViewVideoViewController) c28995Dkl.A01;
            C0AX.A01(objA00);
        }
        surfaceViewVideoViewController.A02().A01((EglBase$Context) objA00);
        A01(surfaceViewVideoViewController);
        surfaceViewVideoViewController.A02().addOnLayoutChangeListener(surfaceViewVideoViewController.A00);
        return C0Es.A00;
    }

    public static final void A01(SurfaceViewVideoViewController surfaceViewVideoViewController) {
        VideoRenderSurface videoRenderSurface = (VideoRenderSurface) surfaceViewVideoViewController.A07.getValue();
        StreamInfo streamInfo = new StreamInfo(1, null);
        String str = surfaceViewVideoViewController.A06;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        WeakReference weakReferenceA1C = AbstractC93734aB.A1C(surfaceViewVideoViewController);
        C0Js c0Js = surfaceViewVideoViewController.A01;
        BTN btn = surfaceViewVideoViewController.A02;
        AbstractC165627oS.A1R(c0Js, btn, 3);
        C9US c9us = new C9US();
        c9us.A02 = weakReferenceA1C;
        c9us.A00 = c0Js;
        c9us.A01 = btn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        videoRenderSurface.addRenderItem(new VideoRenderItem(streamInfo, c9us, str, 3));
        if (btn.A01) {
            SurfaceHolderCallbackC51379Os4 surfaceHolderCallbackC51379Os4A02 = surfaceViewVideoViewController.A02();
            final C210419zs c210419zs = new Object() { // from class: X.9zs
            };
            final QIE qie = surfaceHolderCallbackC51379Os4A02.A04.A0P;
            SurfaceHolderCallbackC54154QxH.A00(new Runnable() { // from class: X.ATL
                public static final String __redex_internal_original_name = "EglRenderer$ListenerManager$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    QIE qie2 = qie;
                    qie2.A00.add(c210419zs);
                }
            }, qie.A01);
        }
    }

    public final SurfaceHolderCallbackC51379Os4 A02() {
        SurfaceHolderCallbackC51379Os4 surfaceHolderCallbackC51379Os4 = this.A09;
        if (surfaceHolderCallbackC51379Os4 != null) {
            return surfaceHolderCallbackC51379Os4;
        }
        C24750yX.A0O("surfaceViewRenderer");
        throw C0RU.createAndThrow();
    }

    public void A03() {
        if (this.A0A) {
            this.A0A = false;
            BTS bts = (BTS) this.A02.A00;
            if (bts != null) {
                this.A0F = AbstractC42681u7.A02(null, null, new C22416AlG(bts, this, null, 21), (C4D0) bts.A01, 3);
                return;
            }
            A02().removeOnLayoutChangeListener(this.A00);
            A02().A00();
            C53832Qgx.A01();
            VideoRenderSurface videoRenderSurface = (VideoRenderSurface) this.A07.getValue();
            String str = this.A06;
            if (str == null) {
                throw AnonymousClass001.A0O();
            }
            videoRenderSurface.removeRenderItem(str, new StreamInfo(1, null));
        }
    }
}
