package com.facebook.messaging.montage.composer.canvas;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.media.editing.MultimediaEditorScrimOverlayView;
import com.facebook.messaging.media.editing.photo.image.MultimediaEditorPhotoImageViewer;
import com.facebook.messaging.media.editing.photo.virtualvideoplayer.view.MultimediaEditorVirtualVideoPlayerPhotoViewer;
import com.facebook.messaging.media.editing.video.player.VVPMultimediaEditorVideoPlayer;
import com.facebook.messaging.media.editing.virtualvideoplayer.view.MultimediaEditorVirtualVideoPlayerView;
import com.facebook.messaging.montage.composer.guidelines.GuidelinesOverlayView;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.widget.FbImageView;
import com.facebook.widget.RoundedCornersFrameLayout;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36439HSu;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.BSN;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C131586Hi;
import p000X.C146646su;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C22660ApM;
import p000X.C22891AtO;
import p000X.C24750yX;
import p000X.C24944Bnx;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C27326Csj;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29674DwT;
import p000X.C38285IEu;
import p000X.C38797IaC;
import p000X.C38798IaD;
import p000X.C38799IaE;
import p000X.C40621JLp;
import p000X.C40649JMr;
import p000X.C40849JVb;
import p000X.C40903JXg;
import p000X.C41890JrB;
import p000X.C42349K4c;
import p000X.C42549KBv;
import p000X.C43961wV;
import p000X.C45801zo;
import p000X.C6HV;
import p000X.C6HW;
import p000X.C6HZ;
import p000X.C81463qK;
import p000X.ECK;
import p000X.EnumC52188Pet;
import p000X.InterfaceC44616Kza;
import p000X.InterfaceC44619Kzd;
import p000X.J6F;
import p000X.JAX;
import p000X.JNJ;
import p000X.JVN;
import p000X.JWW;
import p000X.K0H;
import p000X.K99;
import p000X.KHW;
import p000X.RunnableC43121KYr;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class CanvasEditorView extends RoundedCornersFrameLayout {
    public C40621JLp A00;
    public JAX A01;
    public InterfaceC44619Kzd A02;
    public InterfaceC44619Kzd A03;
    public InterfaceC44616Kza A04;
    public InterfaceC44616Kza A05;
    public C38285IEu A06;
    public C40649JMr A07;
    public C40903JXg A08;
    public C27326Csj A09;
    public JNJ A0A;
    public C40849JVb A0B;
    public C81463qK A0C;
    public C6HV A0D;
    public C131586Hi A0E;
    public VideoPlayerParams A0F;
    public String A0G;
    public String A0H;
    public boolean A0I;
    public boolean A0J;
    public final Rect A0K;
    public final View A0L;
    public final ViewGroup A0M;
    public final ImageView A0N;
    public final C0M4 A0O;
    public final C273418w A0P;
    public final C273418w A0Q;
    public final C273418w A0R;
    public final C273418w A0S;
    public final MultimediaEditorScrimOverlayView A0T;
    public final GuidelinesOverlayView A0U;
    public final FbImageView A0V;
    public final C43961wV A0W;
    public final C43961wV A0X;
    public final C43961wV A0Y;
    public final C43961wV A0Z;
    public final C43961wV A0a;
    public final C43961wV A0b;
    public final C43961wV A0c;
    public final C43961wV A0d;
    public final C0K4 A0e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CanvasEditorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0K = AbstractC36435HSq.A0Y();
        this.A0O = new K99(this, 2);
        this.A0C = (C81463qK) AbstractC272018e.A05(83179);
        this.A0E = (C131586Hi) AbstractC272018e.A05(68202);
        this.A0Q = C273318u.A00(68401);
        this.A0R = C273318u.A01(context, 66204);
        this.A0e = C29674DwT.A00(C0RG.A00, this, 9);
        this.A0P = C273518x.A00(68199);
        this.A0S = C273318u.A00(83179);
        A0T(C01932._name_removed__res_0x7f1e04a1);
        View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b06db);
        C24750yX.A0K(viewA02, "null cannot be cast to non-null type android.view.ViewStub");
        this.A0X = C43961wV.A00((ViewStub) viewA02);
        this.A0M = AbstractC36436HSr.A0O(this, R.id._name_removed__res_0x7f0b0c57);
        this.A0c = AbstractC36439HSu.A0e(this, R.id._name_removed__res_0x7f0b16a6);
        this.A0W = AbstractC36439HSu.A0e(this, R.id._name_removed__res_0x7f0b049f);
        this.A0a = AbstractC36439HSu.A0e(this, R.id._name_removed__res_0x7f0b0dd8);
        this.A0d = AbstractC36439HSu.A0e(this, R.id._name_removed__res_0x7f0b16ba);
        this.A0Z = AbstractC36439HSu.A0e(this, R.id._name_removed__res_0x7f0b0bcf);
        this.A0Y = AbstractC36439HSu.A0e(this, R.id._name_removed__res_0x7f0b04a0);
        FbImageView fbImageView = (FbImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0687);
        this.A0V = fbImageView;
        fbImageView.setImageDrawable(((C45801zo) C272118f.A01(67699)).A01(C01892.messenger_icons_trash_32, -1));
        this.A0U = (GuidelinesOverlayView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b09ad);
        this.A0T = (MultimediaEditorScrimOverlayView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b13ad);
        this.A0L = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b03e1);
        this.A0N = AbstractC36436HSr.A0P(this, R.id._name_removed__res_0x7f0b184d);
        this.A0b = AbstractC36439HSu.A0e(this, R.id._name_removed__res_0x7f0b13bb);
    }

    private final void A00() {
        if (this.A03 == null) {
            C43961wV c43961wV = (C43961wV) C18N.A0q(this.A0e);
            String strA0e = this.A0H;
            if (strA0e == null) {
                strA0e = C18O.A0e();
                this.A0H = strA0e;
            }
            C24750yX.A0C(strA0e);
            C24750yX.A0G(c43961wV, 1);
            MultimediaEditorVirtualVideoPlayerPhotoViewer multimediaEditorVirtualVideoPlayerPhotoViewer = new MultimediaEditorVirtualVideoPlayerPhotoViewer();
            multimediaEditorVirtualVideoPlayerPhotoViewer.A03 = c43961wV;
            multimediaEditorVirtualVideoPlayerPhotoViewer.A04 = strA0e;
            multimediaEditorVirtualVideoPlayerPhotoViewer.A01 = new C41890JrB(0, 0, 0, 0);
            c43961wV.A02 = new KHW(multimediaEditorVirtualVideoPlayerPhotoViewer, 3);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A03 = multimediaEditorVirtualVideoPlayerPhotoViewer;
            A0Y();
            if (C6HW.A03(this.A0D) && multimediaEditorVirtualVideoPlayerPhotoViewer.A02 == null) {
                multimediaEditorVirtualVideoPlayerPhotoViewer.A02 = new C38798IaD(multimediaEditorVirtualVideoPlayerPhotoViewer, (MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(multimediaEditorVirtualVideoPlayerPhotoViewer.A03));
            }
        }
    }

    private final void A01(FbUserSession fbUserSession) {
        MultimediaEditorPhotoImageViewer multimediaEditorPhotoImageViewer;
        if (this.A02 == null) {
            View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0719);
            C24750yX.A0K(viewA02, "null cannot be cast to non-null type android.view.ViewStub");
            C43961wV c43961wVA00 = C43961wV.A00((ViewStub) viewA02);
            MultimediaEditorPhotoImageViewer multimediaEditorPhotoImageViewer2 = new MultimediaEditorPhotoImageViewer();
            multimediaEditorPhotoImageViewer2.A07 = c43961wVA00;
            multimediaEditorPhotoImageViewer2.A00 = -1;
            multimediaEditorPhotoImageViewer2.A02 = C273518x.A00(100976);
            c43961wVA00.A02 = new KHW(multimediaEditorPhotoImageViewer2, 2);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A02 = multimediaEditorPhotoImageViewer2;
            if (C6HW.A04(this.A0D)) {
                int dimensionPixelSize = AbstractC36437HSs.A0S(this).getDimensionPixelSize(C01882._name_removed__res_0x7f19000e) * 2;
                C43961wV c43961wVA0e = AbstractC36439HSu.A0e(this, R.id._name_removed__res_0x7f0b062f);
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A0R);
                boolean zA1X = C18N.A1X(C146646su.A00((C146646su) C273418w.A0D(this.A0P)), 36324170511308134L);
                C24750yX.A0G(migColorSchemeA0o, 1);
                C27326Csj c27326Csj = new C27326Csj();
                c27326Csj.A03 = migColorSchemeA0o;
                c27326Csj.A04 = c43961wVA0e;
                c27326Csj.A00 = dimensionPixelSize;
                c27326Csj.A05 = zA1X;
                c27326Csj.A01 = new BSN();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A09 = c27326Csj;
                C24750yX.A0G(fbUserSession, 0);
                C43961wV c43961wV = c27326Csj.A04;
                c43961wV.A04();
                c43961wV.A04();
                List listA00 = C27326Csj.A00(c27326Csj);
                ((LithoView) c43961wV.A01()).A11(new C24944Bnx(fbUserSession, c27326Csj.A03, listA00, new C22660ApM(2, listA00, c27326Csj)));
            }
            A0Y();
            InterfaceC44619Kzd interfaceC44619Kzd = this.A02;
            if (!(interfaceC44619Kzd instanceof MultimediaEditorPhotoImageViewer) || (multimediaEditorPhotoImageViewer = (MultimediaEditorPhotoImageViewer) interfaceC44619Kzd) == null) {
                return;
            }
            C6HV c6hv = this.A0D;
            if (C6HW.A03(c6hv)) {
                if (multimediaEditorPhotoImageViewer.A06 == null) {
                    multimediaEditorPhotoImageViewer.A06 = new C38797IaC(AbstractC93744aC.A09(multimediaEditorPhotoImageViewer.A07), multimediaEditorPhotoImageViewer);
                }
            } else if (C6HW.A04(c6hv)) {
                multimediaEditorPhotoImageViewer.A09 = true;
                multimediaEditorPhotoImageViewer.A08 = true;
                multimediaEditorPhotoImageViewer.A00 = C01882._name_removed__res_0x7f19000e;
            }
        }
    }

    public static final void A03(FbUserSession fbUserSession, CanvasEditorView canvasEditorView) {
        VVPMultimediaEditorVideoPlayer vVPMultimediaEditorVideoPlayer;
        if (!canvasEditorView.A0I) {
            if (canvasEditorView.A04 == null) {
                C43961wV c43961wVA0d = AbstractC36439HSu.A0d(canvasEditorView, R.id._name_removed__res_0x7f0b1322);
                C42549KBv c42549KBv = new C42549KBv();
                c42549KBv.A01 = C271818c.A00(100976);
                c42549KBv.A03 = c43961wVA0d;
                c43961wVA0d.A02 = new KHW(c42549KBv, 1);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                canvasEditorView.A04 = c42549KBv;
                canvasEditorView.A0Z();
                return;
            }
            return;
        }
        if (canvasEditorView.A05 == null) {
            C43961wV c43961wV = (C43961wV) C18N.A0q(canvasEditorView.A0e);
            String strA0e = canvasEditorView.A0H;
            if (strA0e == null) {
                strA0e = C18O.A0e();
                canvasEditorView.A0H = strA0e;
            }
            C24750yX.A0C(strA0e);
            C24750yX.A0G(c43961wV, 1);
            VVPMultimediaEditorVideoPlayer vVPMultimediaEditorVideoPlayer2 = new VVPMultimediaEditorVideoPlayer();
            vVPMultimediaEditorVideoPlayer2.A04 = c43961wV;
            vVPMultimediaEditorVideoPlayer2.A05 = strA0e;
            vVPMultimediaEditorVideoPlayer2.A03 = EnumC52188Pet.A0A;
            vVPMultimediaEditorVideoPlayer2.A01 = -1;
            vVPMultimediaEditorVideoPlayer2.A00 = -1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            canvasEditorView.A05 = vVPMultimediaEditorVideoPlayer2;
            canvasEditorView.A0Z();
            if (C6HW.A03(canvasEditorView.A0D)) {
                C273418w.A0G(canvasEditorView.A0S);
                if (C18N.A1X(C1CO.A05(fbUserSession), 72341328168360727L)) {
                    InterfaceC44616Kza interfaceC44616Kza = canvasEditorView.A05;
                    if ((interfaceC44616Kza instanceof VVPMultimediaEditorVideoPlayer) && (vVPMultimediaEditorVideoPlayer = (VVPMultimediaEditorVideoPlayer) interfaceC44616Kza) != null && vVPMultimediaEditorVideoPlayer.A02 == null) {
                        vVPMultimediaEditorVideoPlayer.A02 = new C38799IaE(vVPMultimediaEditorVideoPlayer, (MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(vVPMultimediaEditorVideoPlayer.A04));
                    }
                }
            }
        }
    }

    public static void A04(CanvasEditorView canvasEditorView) {
        C40903JXg c40903JXg;
        InterfaceC44619Kzd interfaceC44619KzdA0V = canvasEditorView.A0V();
        if (interfaceC44619KzdA0V != null) {
            interfaceC44619KzdA0V.D79();
            AbstractC36439HSu.A1A(canvasEditorView);
            C6HV c6hv = canvasEditorView.A0D;
            if (C6HW.A07(c6hv) || C6HV.A0K.equals(c6hv) || C6HV.A0u.equals(c6hv) || C6HV.A05.equals(c6hv) || C6HV.A0x.equals(c6hv) || ((c40903JXg = canvasEditorView.A08) != null && (c40903JXg.A00() == C6HZ.A04 || canvasEditorView.A08.A00() == C6HZ.A02))) {
                interfaceC44619KzdA0V.ABq();
            } else {
                interfaceC44619KzdA0V.DGR();
            }
        }
    }

    public static void A05(CanvasEditorView canvasEditorView, int i) {
        MultimediaEditorScrimOverlayView multimediaEditorScrimOverlayView = canvasEditorView.A0T;
        if (multimediaEditorScrimOverlayView != null) {
            if (C6HW.A04(canvasEditorView.A0D)) {
                multimediaEditorScrimOverlayView.A01 = Integer.valueOf(C01882._name_removed__res_0x7f190015);
                multimediaEditorScrimOverlayView.invalidate();
            }
            multimediaEditorScrimOverlayView.setVisibility(i);
        }
    }

    public static void A06(CanvasEditorView canvasEditorView, boolean z) {
        if (z != (canvasEditorView.A0V() instanceof MultimediaEditorVirtualVideoPlayerPhotoViewer)) {
            canvasEditorView.A0J = z;
            FbUserSession fbUserSessionA0H = AbstractC36439HSu.A0H(canvasEditorView);
            if (z) {
                canvasEditorView.A00();
            } else {
                canvasEditorView.A01(fbUserSessionA0H);
            }
        }
    }

    private void A0Y() {
        InterfaceC44619Kzd interfaceC44619KzdA0V = A0V();
        if (interfaceC44619KzdA0V != null) {
            if (interfaceC44619KzdA0V instanceof MultimediaEditorVirtualVideoPlayerPhotoViewer) {
                interfaceC44619KzdA0V.D1H((JVN) this.A0O.get());
            } else {
                interfaceC44619KzdA0V.D2A(new K0H(this));
            }
            JNJ jnj = this.A0A;
            if (jnj != null) {
                interfaceC44619KzdA0V.D29(jnj);
            }
        }
    }

    public InterfaceC44619Kzd A0V() {
        FbUserSession fbUserSessionA0H = AbstractC36439HSu.A0H(this);
        if (this.A0J) {
            if (this.A03 == null) {
                A00();
            }
        } else if (this.A02 == null) {
            A01(fbUserSessionA0H);
        }
        return this.A0J ? this.A03 : this.A02;
    }

    public InterfaceC44616Kza A0W() {
        A03(AbstractC36439HSu.A0H(this), this);
        return this.A0I ? this.A05 : this.A04;
    }

    public void A0X() {
        InterfaceC44619Kzd interfaceC44619KzdA0V = A0V();
        if (interfaceC44619KzdA0V != null) {
            interfaceC44619KzdA0V.BSR();
        }
        if (A0W() != null) {
            AbstractC36439HSu.A1A(this);
            A0W().DDD();
        }
        if (A0W() != null) {
            A0W().DGX();
        }
        if (A0W() != null) {
            A0W().BSe();
        }
        A05(this, 8);
        this.A06 = null;
    }

    public void A0Z() {
        K0H k0h = new K0H(this);
        InterfaceC44616Kza interfaceC44616KzaA0W = A0W();
        if (interfaceC44616KzaA0W != null) {
            AbstractC36439HSu.A1A(this);
            interfaceC44616KzaA0W.D2E(k0h);
            interfaceC44616KzaA0W.D1H((JVN) this.A0O.get());
        }
    }

    public void A0a(Uri uri, J6F j6f) {
        if (uri != null) {
            A06(this, j6f.A06);
            InterfaceC44619Kzd interfaceC44619KzdA0V = A0V();
            C27326Csj c27326Csj = this.A09;
            if (interfaceC44619KzdA0V != null) {
                DisplayMetrics displayMetricsA08 = C18O.A08(getContext());
                A04(this);
                interfaceC44619KzdA0V.DA8(uri, j6f);
                if (c27326Csj != null) {
                    int i = displayMetricsA08.widthPixels;
                    View viewA09 = AbstractC93744aC.A09(c27326Csj.A04);
                    ViewGroup.LayoutParams layoutParams = viewA09.getLayoutParams();
                    if (layoutParams == null) {
                        throw AnonymousClass001.A0R("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.topMargin = c27326Csj.A00 + (i / 2);
                    viewA09.setLayoutParams(marginLayoutParams);
                    c27326Csj.A02 = new JWW(interfaceC44619KzdA0V, j6f, this);
                }
                A05(this, AbstractC36437HSs.A04(j6f.A05 ? 1 : 0));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0b(FbUserSession fbUserSession, C22891AtO c22891AtO, MontageBackgroundColor montageBackgroundColor, boolean z, boolean z2) {
        boolean z3;
        if (A0W() == null || this.A0F == null) {
            return;
        }
        C40903JXg c40903JXg = this.A08;
        int i = 0;
        if (c40903JXg != null) {
            C42349K4c c42349K4c = c40903JXg.A00;
            CallerContext callerContext = C42349K4c.A1j;
            z3 = c42349K4c.A16.A01.A0F;
        }
        A0W().DBl(fbUserSession, c22891AtO, this.A0D, montageBackgroundColor, this.A0F, z, z2, z3);
        A0W().DAm();
        if (C6HW.A03(this.A0D) && C81463qK.A01(fbUserSession)) {
            i = 8;
        }
        A05(this, i);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        InterfaceC44619Kzd interfaceC44619Kzd = this.A02;
        if (interfaceC44619Kzd != null) {
            interfaceC44619Kzd.Bx8();
        }
        InterfaceC44619Kzd interfaceC44619Kzd2 = this.A03;
        if (interfaceC44619Kzd2 != null) {
            interfaceC44619Kzd2.Bx8();
        }
        AbstractC36439HSu.A19(this);
        InterfaceC44616Kza interfaceC44616Kza = this.A04;
        if (interfaceC44616Kza != null) {
            interfaceC44616Kza.BxC();
        }
        InterfaceC44616Kza interfaceC44616Kza2 = this.A05;
        if (interfaceC44616Kza2 != null) {
            interfaceC44616Kza2.BxC();
        }
    }

    @Override // com.facebook.widget.RoundedCornersFrameLayout, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-903776240);
        super.onSizeChanged(i, i2, i3, i4);
        post(new RunnableC43121KYr(this, i, i2, i3, i4));
        C0DX.A0C(-545291677, iA06);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CanvasEditorView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ CanvasEditorView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CanvasEditorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
