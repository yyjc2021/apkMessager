package com.facebook.messaging.rtc.incall.impl.mediasync.playbackview;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.litho.LithoView;
import com.facebook.messaging.rtc.incall.impl.mediasync.autoplay.MediaSyncAutoPlayView;
import com.facebook.messaging.rtc.incall.impl.mediasync.player.MediaSyncPlayerView;
import com.facebook.messaging.rtc.incall.impl.mediasync.seekbarview.MediaSyncSeekBarView;
import com.facebook.messaging.rtc.incall.impl.mediasync.titleview.MediaSyncTitleExternalView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.compat.fbrelativelayout.FbRelativeLayout;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.rsys.cowatch.gen.CowatchAutoplayModel;
import com.facebook.rsys.cowatch.gen.CowatchAutoplaySimpleModel;
import com.facebook.widget.CountdownRingContainer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC1286864n;
import p000X.AbstractC131876Iq;
import p000X.AbstractC165597oP;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC175878It;
import p000X.AbstractC18130li;
import p000X.AbstractC186988qx;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC43441vY;
import p000X.AbstractC81593qX;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass899;
import p000X.C0C4;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C118295hQ;
import p000X.C125605vf;
import p000X.C177168Rh;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C37807Hxp;
import p000X.C38815IaU;
import p000X.C38818IaX;
import p000X.C40561pr;
import p000X.C40673JNq;
import p000X.C40857JVj;
import p000X.C41614JkU;
import p000X.C41616JkW;
import p000X.C41723JmT;
import p000X.C41963JsY;
import p000X.C42589KDj;
import p000X.C42599KDt;
import p000X.C43961wV;
import p000X.C4Np;
import p000X.C53F;
import p000X.C6IC;
import p000X.C78343kV;
import p000X.C8IM;
import p000X.C8r3;
import p000X.C90W;
import p000X.ECK;
import p000X.EnumC34131dQ;
import p000X.InterfaceC21880Abz;
import p000X.J6Q;
import p000X.JYB;
import p000X.K09;
import p000X.L6C;
import p000X.RunnableC43058KWg;
import p000X.RunnableC43102KXy;
import p000X.ViewTreeObserverOnPreDrawListenerC36989Hgd;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class MediaSyncPlaybackView extends ConstraintLayout implements L6C {
    public int A00;
    public int A01;
    public LinearLayout A02;
    public MediaSyncTitleExternalView A03;
    public FbRelativeLayout A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public final View A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C41963JsY A0F;
    public final MediaSyncPlayerView A0G;
    public final C41723JmT A0H;
    public final MediaSyncSeekBarView A0I;
    public final FbTextView A0J;
    public final C43961wV A0K;
    public final C0K4 A0L;
    public final C40673JNq A0M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaSyncPlaybackView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0C = AbstractC29061Hl.A02(AbstractC175878It.A01(this, "MediaSyncPlaybackView"), 68144);
        this.A09 = C273318u.A01(context, 114961);
        this.A0B = C273318u.A00(98591);
        this.A0A = C273318u.A00(67899);
        this.A0E = AbstractC165607oQ.A0M();
        this.A0D = AbstractC22354AkF.A0U(context);
        this.A0L = AnonymousClass016.A01(new C90W(34, context, this));
        this.A0M = new C40673JNq(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A1k, 0, 0);
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        try {
            boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
            typedArrayObtainStyledAttributes.recycle();
            this.A07 = z;
            LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e03e6, this);
            this.A03 = (MediaSyncTitleExternalView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0da9);
            MediaSyncPlayerView mediaSyncPlayerView = (MediaSyncPlayerView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0da3);
            this.A0G = mediaSyncPlayerView;
            AbstractC272018e.A05(147948);
            C40561pr c40561pr = (C40561pr) AbstractC29061Hl.A06(AbstractC175878It.A01(this, "MediaSyncPlaybackView"), 68177);
            FbUserSession fbUserSessionA01 = AbstractC175878It.A01(this, "MediaSyncPlaybackView");
            C43961wV c43961wV = mediaSyncPlayerView.A04;
            boolean z2 = this.A07;
            C24750yX.A0J(fbUserSessionA01, c43961wV);
            C24750yX.A0G(c40561pr, 5);
            C41723JmT c41723JmT = new C41723JmT();
            c41723JmT.A00 = context;
            c41723JmT.A01 = fbUserSessionA01;
            c41723JmT.A03 = C273518x.A00(66885);
            c41723JmT.A02 = C273318u.A01(context, 16396);
            c41723JmT.A09 = AnonymousClass001.A0x();
            c41723JmT.A06 = new C42589KDj(c41723JmT, 3);
            c41723JmT.A08 = AnonymousClass001.A0t();
            c43961wV.A04();
            c41723JmT.A04 = (LithoView) c43961wV.A01();
            c41723JmT.A0A = z2;
            c41723JmT.A05 = c40561pr;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0H = c41723JmT;
            MediaSyncSeekBarView mediaSyncSeekBarView = (MediaSyncSeekBarView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0da5);
            this.A0I = mediaSyncSeekBarView;
            View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b05e1);
            this.A08 = viewA02;
            K09.A01(viewA02, this, 123);
            FbTextView fbTextView = (FbTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b05e3);
            this.A0J = fbTextView;
            fbTextView.setCompoundDrawablesWithIntrinsicBounds(AbstractC165617oR.A0D(this.A0E).A0A(EnumC34131dQ.A5f, AbstractC165627oS.A0o(this.A0D).BOc()), (Drawable) null, (Drawable) null, (Drawable) null);
            K09.A01(fbTextView, this, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
            fbTextView.setVisibility(AbstractC165627oS.A01(C18N.A1X(AbstractC36438HSt.A0m(this.A0A), 36313974259785721L) ? 1 : 0));
            this.A02 = (LinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0da4);
            View viewA022 = AbstractC07540Bh.A02(mediaSyncPlayerView, R.id._name_removed__res_0x7f0b0d95);
            C24750yX.A0K(viewA022, "null cannot be cast to non-null type android.view.ViewStub");
            C43961wV c43961wVA00 = C43961wV.A00((ViewStub) viewA022);
            this.A0K = c43961wVA00;
            c43961wVA00.A04();
            if (((C8IM) C273418w.A0D(this.A0C)).A00()) {
                View viewA023 = AbstractC07540Bh.A02(mediaSyncPlayerView, R.id._name_removed__res_0x7f0b0d9e);
                C24750yX.A0K(viewA023, "null cannot be cast to non-null type android.view.ViewStub");
                this.A04 = (FbRelativeLayout) C43961wV.A00((ViewStub) viewA023).A01();
            }
            MediaSyncTitleExternalView mediaSyncTitleExternalView = this.A03;
            C118295hQ c118295hQ = (C118295hQ) C273418w.A0D(this.A09);
            C24750yX.A0G(mediaSyncTitleExternalView, 2);
            C18O.A1M(mediaSyncSeekBarView, 3, c118295hQ);
            C41963JsY c41963JsY = new C41963JsY();
            c41963JsY.A07 = mediaSyncPlayerView;
            c41963JsY.A03 = mediaSyncTitleExternalView;
            c41963JsY.A02 = mediaSyncSeekBarView;
            c41963JsY.A06 = c118295hQ;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0F = c41963JsY;
            C38818IaX c38818IaX = (C38818IaX) this.A0L.getValue();
            Resources resources = getResources();
            c38818IaX.A0d(AbstractC36435HSq.A0I(resources));
            K09.A01(mediaSyncPlayerView, this, 124);
            this.A01 = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190044);
            this.A00 = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190044);
            this.A05 = C18N.A1X(AbstractC36438HSt.A0m(this.A0A), 36313974260047868L);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    private final void A00(boolean z) {
        this.A03.setVisibility(8);
        this.A02.setVisibility(8);
        MediaSyncPlayerView mediaSyncPlayerView = this.A0G;
        ViewGroup.LayoutParams layoutParams = mediaSyncPlayerView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, 0, 0, 0);
            mediaSyncPlayerView.setLayoutParams(layoutParams);
        }
        if (!z || !isAttachedToWindow()) {
            this.A0F.A04();
            return;
        }
        C41963JsY c41963JsY = this.A0F;
        C41963JsY.A03(c41963JsY);
        C41963JsY.A02(c41963JsY);
        MediaSyncPlayerView mediaSyncPlayerView2 = c41963JsY.A07;
        Property property = C41616JkW.A03;
        C24750yX.A0G(mediaSyncPlayerView2, 1);
        C41616JkW c41616JkW = new C41616JkW();
        c41616JkW.A00 = mediaSyncPlayerView2;
        c41616JkW.A02 = AnonymousClass001.A0w();
        c41616JkW.A01 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C41614JkU c41614JkU = new C41614JkU();
        c41614JkU.A00 = mediaSyncPlayerView2;
        c41614JkU.A02 = AnonymousClass001.A0w();
        c41614JkU.A01 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C41614JkU.A00(c41614JkU.A00, c41614JkU, true);
        C41616JkW.A00(c41616JkW.A00, c41616JkW, true);
        RunnableC43058KWg runnableC43058KWg = new RunnableC43058KWg(c41616JkW, c41614JkU, c41963JsY);
        ViewTreeObserver viewTreeObserver = mediaSyncPlayerView2.getViewTreeObserver();
        C24750yX.A0C(viewTreeObserver);
        ViewTreeObserverOnPreDrawListenerC36989Hgd viewTreeObserverOnPreDrawListenerC36989Hgd = new ViewTreeObserverOnPreDrawListenerC36989Hgd(2, mediaSyncPlayerView2, viewTreeObserver, runnableC43058KWg);
        viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC36989Hgd);
        c41963JsY.A04 = viewTreeObserverOnPreDrawListenerC36989Hgd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:261:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ec  */
    /* JADX WARN: Type inference failed for: r0v101, types: [com.facebook.messaging.rtc.incall.impl.mediasync.seekbarview.MediaSyncSeekBarView] */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) throws Resources.NotFoundException, NumberFormatException {
        C41723JmT c41723JmT;
        ViewGroup.LayoutParams layoutParams;
        C125605vf c125605vf;
        int id;
        String string;
        String string2;
        float dimension;
        int i;
        C4Np c4Np;
        int i2;
        int i3;
        int i4;
        int i5;
        MediaSyncSeekBarView mediaSyncSeekBarView;
        FbTextView fbTextView;
        C38815IaU c38815IaU;
        CowatchAutoplayModel cowatchAutoplayModel;
        CowatchAutoplaySimpleModel cowatchAutoplaySimpleModel;
        String str;
        boolean z;
        ViewGroup.LayoutParams layoutParams2;
        C42599KDt c42599KDt = (C42599KDt) interfaceC21880Abz;
        C24750yX.A0G(c42599KDt, 0);
        MediaSyncPlayerView mediaSyncPlayerView = this.A0G;
        ViewGroup.LayoutParams layoutParams3 = mediaSyncPlayerView.getLayoutParams();
        if (layoutParams3 instanceof C125605vf) {
            C125605vf c125605vf2 = (C125605vf) layoutParams3;
            String str2 = c42599KDt.A03;
            if (str2 == null) {
                str2 = c42599KDt.A0M ? "16:9" : "1:1";
            }
            c125605vf2.A0z = str2;
            mediaSyncPlayerView.setLayoutParams(layoutParams3);
        }
        boolean z2 = this.A06;
        boolean z3 = c42599KDt.A0E;
        if (z2 != z3 && !c42599KDt.A0D) {
            boolean z4 = c42599KDt.A0B;
            if (!z3) {
                A00(z4);
            } else if (!c42599KDt.A0M || c42599KDt.A0K) {
                z = false;
                this.A03.setVisibility(0);
                this.A02.setVisibility(0);
                layoutParams2 = mediaSyncPlayerView.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).setMargins(AbstractC81593qX.A02(16.0f), 0, AbstractC81593qX.A02(16.0f), 0);
                    mediaSyncPlayerView.setLayoutParams(layoutParams2);
                }
                if (z4 || !isAttachedToWindow()) {
                    this.A0F.A04();
                } else {
                    C41963JsY c41963JsY = this.A0F;
                    C41963JsY.A03(c41963JsY);
                    C41963JsY.A02(c41963JsY);
                    MediaSyncPlayerView mediaSyncPlayerView2 = c41963JsY.A07;
                    Property property = C41616JkW.A03;
                    C24750yX.A0G(mediaSyncPlayerView2, 1);
                    C41616JkW c41616JkW = new C41616JkW();
                    c41616JkW.A00 = mediaSyncPlayerView2;
                    c41616JkW.A02 = AnonymousClass001.A0w();
                    c41616JkW.A01 = AnonymousClass001.A0w();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C41614JkU c41614JkU = new C41614JkU();
                    c41614JkU.A00 = mediaSyncPlayerView2;
                    c41614JkU.A02 = AnonymousClass001.A0w();
                    c41614JkU.A01 = AnonymousClass001.A0w();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C41614JkU.A00(c41614JkU.A00, c41614JkU, true);
                    C41616JkW.A00(c41616JkW.A00, c41616JkW, true);
                    RunnableC43102KXy runnableC43102KXy = new RunnableC43102KXy(c41616JkW, c41614JkU, c41963JsY, z);
                    ViewTreeObserver viewTreeObserver = mediaSyncPlayerView2.getViewTreeObserver();
                    C24750yX.A0C(viewTreeObserver);
                    ViewTreeObserverOnPreDrawListenerC36989Hgd viewTreeObserverOnPreDrawListenerC36989Hgd = new ViewTreeObserverOnPreDrawListenerC36989Hgd(2, mediaSyncPlayerView2, viewTreeObserver, runnableC43102KXy);
                    viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC36989Hgd);
                    c41963JsY.A05 = viewTreeObserverOnPreDrawListenerC36989Hgd;
                }
            } else {
                z = true;
                if (c42599KDt.A0C) {
                }
                this.A03.setVisibility(0);
                this.A02.setVisibility(0);
                layoutParams2 = mediaSyncPlayerView.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                }
                if (z4) {
                    this.A0F.A04();
                }
            }
            this.A06 = z3;
        }
        boolean z5 = c42599KDt.A0D;
        if (z5) {
            this.A06 = false;
            A00(false);
            C41723JmT c41723JmT2 = this.A0H;
            c41723JmT = c41723JmT2;
            int i6 = this.A00;
            int i7 = this.A01;
            String str3 = c42599KDt.A03;
            int i8 = i6;
            int i9 = i7;
            LithoView lithoView = c41723JmT2.A04;
            if (lithoView != null) {
                FrameLayout.LayoutParams layoutParamsA0J = AbstractC165627oS.A0J(lithoView);
                if (str3 != null) {
                    try {
                        float f = Float.parseFloat(str3);
                        if (f > 1.0f) {
                            i9 = (int) (i6 * f);
                        } else {
                            i8 = (int) (i7 / f);
                        }
                    } catch (NumberFormatException e) {
                        C78343kV.A03.A02("MediaSyncVideoPlayer", "Aspect Ratio isn't a float", e, new Object[0]);
                    }
                }
                ((ViewGroup.LayoutParams) layoutParamsA0J).height = i8;
                ((ViewGroup.LayoutParams) layoutParamsA0J).width = i9;
                layoutParamsA0J.gravity = 1;
                lithoView.setLayoutParams(layoutParamsA0J);
            }
            layoutParams = mediaSyncPlayerView.getLayoutParams();
            if (layoutParams instanceof C125605vf) {
                c125605vf = (C125605vf) layoutParams;
                ((ViewGroup.LayoutParams) c125605vf).height = i6;
                ((ViewGroup.LayoutParams) c125605vf).width = i7;
                c125605vf.A02 = 0.0f;
                c125605vf.A09 = 0.0f;
                ((ViewGroup.MarginLayoutParams) c125605vf).leftMargin = c42599KDt.A00;
                ((ViewGroup.MarginLayoutParams) c125605vf).topMargin = c42599KDt.A01;
                c125605vf.A0u = 0;
                id = -1;
                c125605vf.A0t = -1;
                c125605vf.A0F = 0;
                c125605vf.A0G = id;
                mediaSyncPlayerView.setLayoutParams(layoutParams);
            }
        } else {
            C41723JmT c41723JmT3 = this.A0H;
            c41723JmT = c41723JmT3;
            LithoView lithoView2 = c41723JmT3.A04;
            if (lithoView2 != null) {
                ViewGroup.LayoutParams layoutParams4 = lithoView2.getLayoutParams();
                C24750yX.A0K(layoutParams4, AbstractC165597oP.A00(0));
                layoutParams4.height = -1;
                layoutParams4.width = -1;
                lithoView2.setLayoutParams(layoutParams4);
            }
            layoutParams = mediaSyncPlayerView.getLayoutParams();
            if (layoutParams instanceof C125605vf) {
                c125605vf = (C125605vf) layoutParams;
                ((ViewGroup.LayoutParams) c125605vf).height = 0;
                ((ViewGroup.LayoutParams) c125605vf).width = 0;
                c125605vf.A02 = 0.5f;
                c125605vf.A09 = 0.5f;
                ((ViewGroup.MarginLayoutParams) c125605vf).leftMargin = c42599KDt.A0E ? AbstractC81593qX.A02(16.0f) : 0;
                ((ViewGroup.MarginLayoutParams) c125605vf).topMargin = 0;
                c125605vf.A0u = -1;
                c125605vf.A0t = this.A03.getId();
                c125605vf.A0F = -1;
                id = this.A02.getId();
                c125605vf.A0G = id;
                mediaSyncPlayerView.setLayoutParams(layoutParams);
            }
        }
        if (((C8IM) C273418w.A0D(this.A0C)).A00()) {
            Context context = getContext();
            string = context.getResources().getString(2132025428);
            string2 = context.getResources().getString(2132025427);
        } else {
            string = c42599KDt.A07;
            string2 = c42599KDt.A06;
        }
        boolean z6 = c42599KDt.A0K;
        boolean z7 = c42599KDt.A0M;
        String str4 = c42599KDt.A05;
        boolean z8 = c42599KDt.A0C;
        boolean z9 = c42599KDt.A0I;
        boolean z10 = c42599KDt.A0H;
        C43961wV c43961wV = mediaSyncPlayerView.A04;
        if (c43961wV.A05()) {
            c43961wV.A01().setVisibility(8);
        }
        FbDraweeView fbDraweeView = mediaSyncPlayerView.A03;
        fbDraweeView.setVisibility(8);
        View view = mediaSyncPlayerView.A00;
        view.setVisibility(8);
        if (z6) {
            dimension = 0.0f;
        } else {
            Resources resourcesA0S = AbstractC36437HSs.A0S(mediaSyncPlayerView);
            int i10 = C01882._name_removed__res_0x7f19000e;
            if (z5) {
                i10 = C01882._name_removed__res_0x7f19001b;
            }
            dimension = resourcesA0S.getDimension(i10);
        }
        mediaSyncPlayerView.setCornerRadius(dimension);
        if (z10) {
            if (string != null || string2 != null) {
                view.setVisibility(0);
                mediaSyncPlayerView.A01.setText(string2);
                mediaSyncPlayerView.A02.setText(string);
            }
        } else if (!z7 || z8 || z9) {
            if (str4 != null) {
                fbDraweeView.setVisibility(0);
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(str4);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                fbDraweeView.A08(uriA04, MediaSyncPlayerView.A05);
            }
        } else if (c43961wV.A05()) {
            c43961wV.A01().setVisibility(0);
        }
        Context contextA0B = AbstractC93734aB.A0B(this);
        String strA0v = c42599KDt.A09;
        if (strA0v == null) {
            strA0v = AbstractC22353AkE.A0v(contextA0B, z7 ? 2132021105 : 2132021084);
        }
        mediaSyncPlayerView.setContentDescription(strA0v);
        C43961wV c43961wV2 = this.A0K;
        if (c43961wV2.A05()) {
            MediaSyncAutoPlayView mediaSyncAutoPlayView = (MediaSyncAutoPlayView) AbstractC93744aC.A09(c43961wV2);
            if (!z8) {
                mediaSyncAutoPlayView.setVisibility(8);
            } else if (mediaSyncAutoPlayView.getVisibility() == 8) {
                mediaSyncAutoPlayView.setVisibility(0);
                CountdownRingContainer countdownRingContainer = mediaSyncAutoPlayView.A07;
                if (countdownRingContainer.A0D) {
                    c38815IaU = mediaSyncAutoPlayView.A00;
                    C24750yX.A0F(c38815IaU);
                    cowatchAutoplayModel = (CowatchAutoplayModel) AbstractC186988qx.A04(CowatchAutoplayModel.CONVERTER, AbstractC165637oT.A0k(c38815IaU.A07));
                    if (cowatchAutoplayModel != null || (cowatchAutoplaySimpleModel = cowatchAutoplayModel.autoplay) == null || (str = cowatchAutoplaySimpleModel.mediaId) == null || AbstractC18130li.A0Q(str)) {
                        C118295hQ c118295hQ = (C118295hQ) C273418w.A0D(c38815IaU.A03);
                        FbUserSession fbUserSession = c38815IaU.A01;
                        C24750yX.A0G(fbUserSession, 0);
                        C118295hQ.A00(fbUserSession, c118295hQ, "autoplay_did_not_trigger");
                    } else {
                        C118295hQ c118295hQ2 = (C118295hQ) C273418w.A0D(c38815IaU.A03);
                        FbUserSession fbUserSession2 = c38815IaU.A01;
                        String str5 = cowatchAutoplaySimpleModel.mediaId;
                        C24750yX.A0G(fbUserSession2, 0);
                        C118295hQ.A01(fbUserSession2, c118295hQ2, "autoplay_queued", null, null, str5);
                        JYB jyb = (JYB) C273418w.A0D(c38815IaU.A04);
                        String str6 = cowatchAutoplaySimpleModel.mediaId;
                        if (str6 != null) {
                            if (jyb.A01 == null) {
                                jyb.A01 = C18O.A0e();
                            }
                            J6Q j6q = jyb.A00;
                            if (j6q == null) {
                                j6q = new J6Q();
                                j6q.A08 = str6;
                                j6q.A09 = false;
                                j6q.A06 = null;
                                j6q.A02 = -1L;
                                j6q.A01 = 0L;
                                j6q.A04 = null;
                                j6q.A07 = null;
                                j6q.A03 = null;
                                j6q.A05 = null;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                jyb.A00 = j6q;
                            }
                            if (j6q.A02 == -1) {
                                j6q.A02 = C18P.A0E(jyb.A02);
                            }
                        }
                    }
                    MediaSyncTitleExternalView mediaSyncTitleExternalView = this.A03;
                    mediaSyncTitleExternalView.setAlpha(1.0f);
                    mediaSyncTitleExternalView.setTranslationY(0.0f);
                } else if (countdownRingContainer.A04 == 0) {
                    C38815IaU c38815IaU2 = mediaSyncAutoPlayView.A00;
                    C24750yX.A0F(c38815IaU2);
                    C38815IaU.A00(c38815IaU2, "bumper_ad");
                    MediaSyncTitleExternalView mediaSyncTitleExternalView2 = this.A03;
                    mediaSyncTitleExternalView2.setAlpha(1.0f);
                    mediaSyncTitleExternalView2.setTranslationY(0.0f);
                } else {
                    countdownRingContainer.A05 = C18P.A0D(countdownRingContainer.A0A);
                    countdownRingContainer.A0D = true;
                    countdownRingContainer.A0C.sendEmptyMessageDelayed(1, 16L);
                    c38815IaU = mediaSyncAutoPlayView.A00;
                    C24750yX.A0F(c38815IaU);
                    cowatchAutoplayModel = (CowatchAutoplayModel) AbstractC186988qx.A04(CowatchAutoplayModel.CONVERTER, AbstractC165637oT.A0k(c38815IaU.A07));
                    if (cowatchAutoplayModel != null) {
                        C118295hQ c118295hQ3 = (C118295hQ) C273418w.A0D(c38815IaU.A03);
                        FbUserSession fbUserSession3 = c38815IaU.A01;
                        C24750yX.A0G(fbUserSession3, 0);
                        C118295hQ.A00(fbUserSession3, c118295hQ3, "autoplay_did_not_trigger");
                        MediaSyncTitleExternalView mediaSyncTitleExternalView22 = this.A03;
                        mediaSyncTitleExternalView22.setAlpha(1.0f);
                        mediaSyncTitleExternalView22.setTranslationY(0.0f);
                    }
                }
            }
        }
        FbRelativeLayout fbRelativeLayout = this.A04;
        if (fbRelativeLayout != null) {
            fbRelativeLayout.setVisibility(AbstractC165627oS.A01(z9 ? 1 : 0));
        }
        C0M4 c0m4 = this.A0A.A00;
        boolean z11 = C18N.A1X(C177168Rh.A00((C177168Rh) c0m4.get()), 36313974259785721L) && !c42599KDt.A0D && (c42599KDt.A0M || c42599KDt.A0C || c42599KDt.A0I);
        FbUserSession fbUserSessionA01 = AbstractC175878It.A01(this, "MediaSyncPlaybackView");
        View view2 = this.A08;
        C0M4 c0m42 = this.A0B.A00;
        if (!((C40857JVj) c0m42.get()).A00(fbUserSessionA01) || z8) {
            i = 8;
        } else {
            i = 0;
            if (z11) {
            }
        }
        view2.setVisibility(i);
        MediaSyncTitleExternalView mediaSyncTitleExternalView3 = this.A03;
        boolean z12 = c42599KDt.A0O;
        boolean z13 = c42599KDt.A0N;
        boolean z14 = c42599KDt.A0L;
        String str7 = c42599KDt.A08;
        String str8 = c42599KDt.A04;
        Integer numA00 = c42599KDt.A00();
        C24750yX.A0C(numA00);
        boolean z15 = c42599KDt.A0J;
        if (this.A05) {
            mediaSyncTitleExternalView3.isShown();
        }
        if (!z11 || numA00 == C0RG.A01 || (c4Np = mediaSyncTitleExternalView3.A00) == null) {
            c4Np = mediaSyncTitleExternalView3.A08;
        }
        c4Np.A08(mediaSyncTitleExternalView3.A07);
        mediaSyncTitleExternalView3.A02 = c41723JmT;
        GlyphButton glyphButton = mediaSyncTitleExternalView3.A0A;
        C273418w.A0G(mediaSyncTitleExternalView3.A0E);
        glyphButton.setVisibility(8);
        TextView textView = mediaSyncTitleExternalView3.A04;
        textView.setVisibility(8);
        Uri uriA042 = null;
        if (str8 != null) {
            try {
                uriA042 = C0C4.A04(str8);
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
        }
        C53F c53f = mediaSyncTitleExternalView3.A0C;
        CallerContext callerContext = MediaSyncTitleExternalView.A0G;
        ImageView imageView = mediaSyncTitleExternalView3.A03;
        AbstractC1286864n.A01(uriA042, imageView, c53f, callerContext);
        Integer num = C0RG.A01;
        if (numA00 == num) {
            textView.setText(2132025424);
            textView.setVisibility(0);
        }
        TextView textView2 = mediaSyncTitleExternalView3.A06;
        textView2.setText(strA0v);
        TextView textView3 = mediaSyncTitleExternalView3.A05;
        textView3.setText(str7);
        if (z11) {
            i2 = numA00 == num ? 3 : 17;
        }
        textView2.setGravity(i2);
        textView3.setGravity(z11 ? 17 : 3);
        if (z15 || strA0v == null) {
            i3 = 8;
        } else {
            int length = strA0v.length();
            i3 = 0;
            if (length == 0) {
            }
        }
        textView2.setVisibility(i3);
        if (z15 || str7 == null) {
            i4 = 8;
        } else {
            int length2 = str7.length();
            i4 = 0;
            if (length2 == 0) {
            }
        }
        textView3.setVisibility(i4);
        if (str8 != null) {
            i5 = str8.length() == 0 ? 8 : 0;
        }
        imageView.setVisibility(i5);
        mediaSyncTitleExternalView3.A0B.setVisibility(AbstractC165627oS.A01(z12 ? 1 : 0));
        mediaSyncTitleExternalView3.A09.setVisibility((!z13 || z11) ? 8 : 0);
        textView2.setMaxLines(z14 ? 2 : 1);
        if (mediaSyncTitleExternalView3.isShown()) {
            this.A05 = false;
        }
        if (!z7 || z8 || z15) {
            mediaSyncSeekBarView = this.A0I;
            mediaSyncSeekBarView.setVisibility(8);
            if (z8 && z11) {
                this.A02.setVisibility(0);
                mediaSyncSeekBarView.setVisibility(8);
                fbTextView = this.A0J;
            }
            if (((C40857JVj) c0m42.get()).A00(fbUserSessionA01)) {
                return;
            }
            LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) AbstractC36437HSs.A0Y(mediaSyncSeekBarView);
            ViewGroup.LayoutParams layoutParams6 = view2.getLayoutParams();
            C24750yX.A0K(layoutParams6, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams6;
            FbTextView fbTextView2 = this.A0J;
            ViewGroup.MarginLayoutParams marginLayoutParamsA0Z = AbstractC36437HSs.A0Z(fbTextView2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            if (z14) {
                ((ViewGroup.LayoutParams) layoutParams5).width = -1;
                int iA0E = AbstractC36438HSt.A0E(this);
                if (z11) {
                    marginLayoutParamsA0Z.topMargin = iA0E;
                } else {
                    marginLayoutParams.topMargin = iA0E;
                }
                this.A02.setOrientation(1);
            } else {
                ((ViewGroup.LayoutParams) layoutParams5).width = 0;
                layoutParams5.weight = 1.0f;
                if (z11) {
                    marginLayoutParamsA0Z.topMargin = z7 ? 0 : AbstractC36438HSt.A0E(this);
                } else {
                    marginLayoutParams.topMargin = z7 ? 0 : AbstractC36438HSt.A0E(this);
                }
                this.A02.setOrientation(0);
            }
            mediaSyncSeekBarView.setLayoutParams(layoutParams5);
            if (C18N.A1X(C177168Rh.A00((C177168Rh) c0m4.get()), 36318926354791142L)) {
                boolean z16 = c42599KDt.A0G;
                C37807Hxp c37807Hxp = mediaSyncSeekBarView.A08;
                if (c37807Hxp.A0J != z16) {
                    if (z16) {
                        AnonymousClass899 anonymousClass899 = mediaSyncSeekBarView.A03;
                        if (anonymousClass899 != null) {
                            String str9 = mediaSyncSeekBarView.A04;
                            if (str9 == null) {
                                str9 = "";
                            }
                            C6IC c6icA07 = anonymousClass899.A07(C41723JmT.A0E, str9);
                            if (c6icA07 != null) {
                                C6IC c6ic = c37807Hxp.A0D;
                                if (c6icA07 != c6ic) {
                                    AbstractC131876Iq.A00(c6icA07, c6ic, c37807Hxp.A0H);
                                    c37807Hxp.A0D = c6icA07;
                                }
                                c37807Hxp.A06(null, mediaSyncSeekBarView.A03);
                            }
                        }
                    } else {
                        c37807Hxp.A05();
                        AbstractC131876Iq.A00(null, c37807Hxp.A0D, c37807Hxp.A0H);
                        c37807Hxp.A0D = null;
                    }
                }
            }
            view2.setLayoutParams(marginLayoutParams);
            fbTextView2.setLayoutParams(marginLayoutParamsA0Z);
            return;
        }
        ?? r0 = this.A0I;
        mediaSyncSeekBarView = r0;
        fbTextView = r0;
        fbTextView.setVisibility(0);
        if (((C40857JVj) c0m42.get()).A00(fbUserSessionA01)) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(334658242);
        super.onAttachedToWindow();
        ((C8r3) this.A0L.getValue()).A0Z(this);
        this.A03.A01 = this.A0M;
        C0DX.A0C(-259122268, iA06);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        this.A0F.A04();
        ((C38818IaX) this.A0L.getValue()).A0d(configuration.orientation);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1600187372);
        super.onDetachedFromWindow();
        C41963JsY.A03(this.A0F);
        ((C8r3) this.A0L.getValue()).A0X();
        this.A03.A01 = null;
        this.A06 = false;
        C0DX.A0C(-600436645, iA06);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaSyncPlaybackView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ MediaSyncPlaybackView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaSyncPlaybackView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
