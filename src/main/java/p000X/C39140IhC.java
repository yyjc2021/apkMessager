package p000X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.bloks.components.bkcomponentsvideo.subtitle.BKBloksSubtitlePlugin;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.messaging.business.inboxads.postclick.content.video.InboxAdsPostClickPlayPauseControlsPlugin;
import com.facebook.messaging.rtc.incall.impl.mediasync.seekbarview.MediaSyncSeekBarView;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.rsys.cowatch.gen.CowatchPlayerApi;
import com.facebook.rsys.cowatch.gen.CowatchPlayerModel;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.spherical.p110ui.SphericalGyroAnimationView;
import com.facebook.spherical.p110ui.SphericalPhoneAnimationView;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.plugins.LoadingSpinnerPlugin;
import com.facebook.video.plugins.Video360NuxAnimationPlugin;
import com.facebook.video.plugins.VideoControlPlugin;
import com.facebook.widget.FbImageView;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/* renamed from: X.IhC */
/* loaded from: classes8.dex */
public final class C39140IhC extends AbstractC1521779z {

    /* renamed from: $t */
    public final int f2268$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39140IhC(int i, Object obj) {
        super(false);
        this.f2268$t = i;
        this.A00 = obj;
    }

    public static C39140IhC A00(Object obj, int i) {
        return new C39140IhC(i, obj);
    }

    public static Object A02(C39140IhC c39140IhC, Object obj) {
        C24750yX.A0G(obj, 0);
        return c39140IhC.A00;
    }

    public static void A03(AbstractC36482HUz abstractC36482HUz, int i) {
        abstractC36482HUz.A0g(new C39140IhC(i, abstractC36482HUz));
    }

    @Override // p000X.HVH
    public Class A05() {
        switch (this.f2268$t) {
            case 0:
                return C138416e0.class;
            case 1:
            case 5:
            case 8:
            case 11:
            case 15:
            case 17:
            case 19:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 52:
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
            case 64:
            case 68:
            case 76:
            case 77:
            default:
                return C6IN.class;
            case 2:
                return C138386dx.class;
            case 3:
                return C138396dy.class;
            case 4:
                return AbstractC138426e1.class;
            case 6:
                return HWb.class;
            case 7:
            case 10:
            case 16:
            case 18:
            case 21:
                return C6IH.class;
            case 9:
            case 34:
            case 44:
            case 53:
                return C197789Va.class;
            case 12:
                return C6IE.class;
            case 13:
                return C39125Igx.class;
            case 14:
                return C6IJ.class;
            case 20:
                return C39121Igt.class;
            case 22:
                return C39128Ih0.class;
            case 23:
            case 30:
                return AbstractC39110Igi.class;
            case 24:
                return C39122Igu.class;
            case 25:
                return C39123Igv.class;
            case 26:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return C6IF.class;
            case 27:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return C6JU.class;
            case 28:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return C6JV.class;
            case 29:
            case 70:
                return C39126Igy.class;
            case 31:
            case 58:
                return AbstractC39118Igq.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return AbstractC39112Igk.class;
            case 36:
                return AbstractC39114Igm.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return AbstractC39116Igo.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return C6JX.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return C6JW.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return AbstractC39117Igp.class;
            case 45:
                return C197799Vb.class;
            case 46:
                return C9VU.class;
            case 47:
                return C133606Pl.class;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return C6IU.class;
            case 49:
                return C9VC.class;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
            case 65:
            case 78:
            case 79:
                return AbstractC138556eG.class;
            case 51:
                return AbstractC39113Igl.class;
            case 54:
                return C39129Ih1.class;
            case 55:
                return C9VX.class;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return C138486e7.class;
            case 57:
            case 67:
                return AbstractC39120Igs.class;
            case 59:
                return AbstractC39119Igr.class;
            case 60:
                return C39130Ih2.class;
            case 61:
                return C39131Ih3.class;
            case 62:
                return C6IK.class;
            case 66:
                return C39134Ih6.class;
            case 69:
                return C39133Ih5.class;
            case 71:
                return C6IM.class;
            case 72:
                return C6IL.class;
            case 73:
                return AbstractC131956Iy.class;
            case 74:
                return C131926Iv.class;
            case 75:
                return C131946Ix.class;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:1055:0x0304, code lost:
    
        if (r0 != false) goto L1066;
     */
    /* JADX WARN: Code restructure failed: missing block: B:884:0x001c, code lost:
    
        if (r2.A0A != p000X.C6IX.A06) goto L1513;
     */
    /* JADX WARN: Removed duplicated region for block: B:1036:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:1271:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:1320:0x075b  */
    /* JADX WARN: Removed duplicated region for block: B:1338:0x07aa  */
    /* JADX WARN: Removed duplicated region for block: B:1436:0x095a  */
    /* JADX WARN: Removed duplicated region for block: B:1682:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1733:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1738:? A[RETURN, SYNTHETIC] */
    @Override // p000X.HVH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) throws Throwable {
        C1CI c1ciA07;
        Runnable kvm;
        BKBloksSubtitlePlugin bKBloksSubtitlePlugin;
        LoadingSpinnerPlugin loadingSpinnerPlugin;
        boolean z;
        int i;
        int i2;
        C38991Ie5 c38991Ie5;
        C38991Ie5 c38991Ie52;
        Drawable indeterminateDrawable;
        ColorFilter colorFilterA00;
        CowatchPlayerApi cowatchPlayerApi;
        J5Y j5y;
        CowatchPlayerModel cowatchPlayerModelA02;
        C0WC c0wc;
        C9YG c9yg;
        C6IX c6ix;
        C39149IhP c39149IhP;
        ViewGroup viewGroup;
        AbstractC39147IhN abstractC39147IhN;
        boolean z2;
        Handler handler;
        Video360NuxAnimationPlugin video360NuxAnimationPlugin;
        SphericalGyroAnimationView sphericalGyroAnimationView;
        AnimatorSet animatorSet;
        Animator animator;
        AnimatorSet animatorSet2;
        C39229Ijy c39229Ijy;
        C39156IhY c39156IhY;
        int i3;
        C39156IhY c39156IhY2;
        int iA00;
        Integer num;
        int i4;
        L6R l6r;
        C167327sI c167327sIA05;
        String str;
        int i5;
        View view;
        switch (this.f2268$t) {
            case 0:
                bKBloksSubtitlePlugin = (BKBloksSubtitlePlugin) this.A00;
                if (bKBloksSubtitlePlugin.A06 || bKBloksSubtitlePlugin.A00 == null) {
                    return;
                }
                C273418w.A0G(((C206439qj) bKBloksSubtitlePlugin.A0A.get()).A00);
                BKBloksSubtitlePlugin.A00(bKBloksSubtitlePlugin);
                return;
            case 1:
                C6IN c6inA01 = HVH.A01(interfaceC21871Abq);
                C02M.A05("BKBloksSubtitlePlugin.handlePlayerStateChangedEvent", -606342121);
                try {
                    BKBloksSubtitlePlugin bKBloksSubtitlePlugin2 = (BKBloksSubtitlePlugin) this.A00;
                    C6IX c6ix2 = c6inA01.A01;
                    bKBloksSubtitlePlugin2.A01 = c6ix2;
                    if (c6ix2 == C6IX.A08 && ((HZL) bKBloksSubtitlePlugin2).A00 != null && bKBloksSubtitlePlugin2.A06) {
                        BKBloksSubtitlePlugin.A00(bKBloksSubtitlePlugin2);
                    }
                    if (bKBloksSubtitlePlugin2.A07) {
                        BKBloksSubtitlePlugin.A01(bKBloksSubtitlePlugin2, bKBloksSubtitlePlugin2.A01);
                    }
                    i2 = -413858351;
                    C02M.A00(i2);
                    return;
                } catch (Throwable th) {
                    th = th;
                    i = -1627606981;
                    C02M.A00(i);
                    throw th;
                }
            case 2:
                C138386dx c138386dx = (C138386dx) interfaceC21871Abq;
                C24750yX.A0G(c138386dx, 0);
                C40798JSx c40798JSx = c138386dx.A00;
                bKBloksSubtitlePlugin = (BKBloksSubtitlePlugin) this.A00;
                VideoPlayerParams videoPlayerParams = bKBloksSubtitlePlugin.A00;
                if (c40798JSx != null && (videoPlayerParams == null || C24750yX.areEqual(c40798JSx.A02, videoPlayerParams.A0u))) {
                    if (c40798JSx.A03) {
                        bKBloksSubtitlePlugin.A0o();
                        return;
                    } else {
                        bKBloksSubtitlePlugin.A0p(c40798JSx);
                        return;
                    }
                }
                bKBloksSubtitlePlugin.A0p(null);
                return;
            case 3:
                C138396dy c138396dy = (C138396dy) interfaceC21871Abq;
                bKBloksSubtitlePlugin = (BKBloksSubtitlePlugin) A02(this, c138396dy);
                boolean z3 = c138396dy.A00;
                if (A0Y.A00((A0Y) bKBloksSubtitlePlugin.A0C.get())) {
                    BKBloksSubtitlePlugin.A02(bKBloksSubtitlePlugin, z3);
                }
                if (z3) {
                    if (bKBloksSubtitlePlugin.A00 == null) {
                        return;
                    }
                    BKBloksSubtitlePlugin.A00(bKBloksSubtitlePlugin);
                    return;
                }
                bKBloksSubtitlePlugin.A0p(null);
                return;
            case 4:
                bKBloksSubtitlePlugin = (BKBloksSubtitlePlugin) this.A00;
                if (bKBloksSubtitlePlugin.A00 != null) {
                    throw AnonymousClass001.A0R("videoId");
                }
                bKBloksSubtitlePlugin.A0p(null);
                BKBloksSubtitlePlugin.A00(bKBloksSubtitlePlugin);
                return;
            case 5:
                InboxAdsPostClickPlayPauseControlsPlugin inboxAdsPostClickPlayPauseControlsPlugin = (InboxAdsPostClickPlayPauseControlsPlugin) this.A00;
                C6IX c6ix3 = ((C6IN) interfaceC21871Abq).A01;
                if (c6ix3 != null) {
                    int iOrdinal = c6ix3.ordinal();
                    i5 = 0;
                    if (iOrdinal == 4 || iOrdinal == 3) {
                        inboxAdsPostClickPlayPauseControlsPlugin.A01.setVisibility(8);
                        view = inboxAdsPostClickPlayPauseControlsPlugin.A00;
                        view.setVisibility(i5);
                        return;
                    } else {
                        if (iOrdinal == 7 || iOrdinal == 6 || iOrdinal == 9) {
                            inboxAdsPostClickPlayPauseControlsPlugin.A01.setVisibility(0);
                            inboxAdsPostClickPlayPauseControlsPlugin.A00.setVisibility(8);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 6:
                C39155IhW.A00((C39155IhW) this.A00, ((HWb) interfaceC21871Abq).A00);
                return;
            case 7:
                if (((C6IH) interfaceC21871Abq).A01) {
                    return;
                }
                C37807Hxp.A00((C37807Hxp) this.A00);
                return;
            case 8:
                C37807Hxp c37807Hxp = (C37807Hxp) this.A00;
                C37807Hxp.A03(c37807Hxp);
                C37807Hxp.A04(c37807Hxp);
                return;
            case 9:
                C197789Va c197789Va = (C197789Va) interfaceC21871Abq;
                C24750yX.A0G(c197789Va, 0);
                String str2 = (String) c197789Va.A00.get("Format");
                if (str2 != null) {
                    ((C39144IhK) this.A00).A0B = AbstractC18130li.A0V(str2, "Audio:", false) ? false : true;
                }
                C39144IhK c39144IhK = (C39144IhK) this.A00;
                C39144IhK.A06(c39144IhK, C39144IhK.A07(c39144IhK));
                return;
            case 10:
                C6IH c6ih = (C6IH) interfaceC21871Abq;
                C24750yX.A0G(c6ih, 0);
                ((AbstractC39178Ihz) this.A00).A0k(AbstractC165627oS.A01(c6ih.A01 ? 1 : 0));
                return;
            case 11:
                C6IN c6in = (C6IN) interfaceC21871Abq;
                C24750yX.A0G(c6in, 0);
                C39144IhK c39144IhK2 = (C39144IhK) this.A00;
                C6IX c6ix4 = c6in.A01;
                i5 = 0;
                C39144IhK.A05(c39144IhK2, AbstractC93754aD.A1R(c6ix4.A00() ? 1 : 0));
                c39144IhK2.A06 = c6ix4;
                if (c6ix4 == C6IX.A09 && c39144IhK2.A02 != null) {
                    CallerContext callerContext = C39100IgX.A0G;
                }
                if (c6ix4 == C6IX.A07 && c39144IhK2.A0L.A01(c39144IhK2.A0H, c39144IhK2.A03)) {
                    C54054QnB.A00().A05(new C40424JDt());
                }
                if (C18N.A1X(C1CO.A0B(c39144IhK2.A0H, 0), 36325557784566391L)) {
                    FbImageView fbImageView = c39144IhK2.A08;
                    if (fbImageView != null) {
                        fbImageView.setVisibility(c6ix4 == C6IX.A04 ? 8 : 0);
                    }
                    FbImageView fbImageView2 = c39144IhK2.A09;
                    if (fbImageView2 != null) {
                        fbImageView2.setVisibility(c6ix4 == C6IX.A04 ? 8 : 0);
                    }
                    view = c39144IhK2.A0A;
                    if (view != null) {
                        if (c6ix4 == C6IX.A04) {
                            i5 = 8;
                        }
                        view.setVisibility(i5);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                C42349K4c c42349K4c = (C42349K4c) this.A00;
                CallerContext callerContext2 = C42349K4c.A1j;
                C42041JuR c42041JuR = c42349K4c.A11;
                if (c42041JuR.A0s != EnumC39851Ivw.A0T) {
                    c42041JuR.A0f();
                    return;
                }
                return;
            case 13:
                C39125Igx c39125Igx = (C39125Igx) interfaceC21871Abq;
                C24750yX.A0G(c39125Igx, 0);
                if (c39125Igx.A00) {
                    C41637Jkt c41637Jkt = (C41637Jkt) this.A00;
                    if (((JYG) c41637Jkt.A03.get()).A07 || ((C40601pw) c41637Jkt.A04.get()).A05()) {
                        C41637Jkt.A00(c41637Jkt);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                C6IJ c6ij = (C6IJ) interfaceC21871Abq;
                C38818IaX c38818IaX = (C38818IaX) A02(this, c6ij);
                String str3 = null;
                if (!AbstractC36440HSv.A1Y(c38818IaX) && (cowatchPlayerModelA02 = C38818IaX.A02(c38818IaX)) != null) {
                    str3 = cowatchPlayerModelA02.mediaID;
                }
                C118295hQ.A01(c38818IaX.A06, (C118295hQ) C273418w.A0D(c38818IaX.A0E), "error_playing_video", c6ij.A00.value, null, str3);
                return;
            case 15:
                C6IN c6in2 = (C6IN) interfaceC21871Abq;
                C38818IaX c38818IaX2 = (C38818IaX) A02(this, c6in2);
                J6D j6d = (J6D) C273418w.A0D(c38818IaX2.A0B);
                String str4 = c6in2.A02;
                C6IX c6ix5 = c6in2.A01;
                C6IX c6ix6 = c6ix5;
                if (c6ix5 != null) {
                    switch (c6ix5.ordinal()) {
                        case 1:
                        case 9:
                            break;
                        case 2:
                        case 5:
                        case 8:
                        default:
                            c6ix6 = null;
                            break;
                        case 3:
                        case 4:
                            c6ix6 = C6IX.A08;
                            break;
                        case 6:
                        case 7:
                            c6ix6 = C6IX.A06;
                            break;
                    }
                }
                if (str4 != null && c6ix6 != null && (j5y = (J5Y) j6d.A06.get(str4)) != null && c6ix6 != j5y.A03) {
                    j5y.A03 = c6ix6;
                    int iOrdinal2 = c6ix6.ordinal();
                    if (iOrdinal2 == 4) {
                        j5y.A01 = j5y.A02.now();
                    } else if (iOrdinal2 == 9 || iOrdinal2 == 1 || iOrdinal2 == 7) {
                        j5y.A00 += j5y.A02.now() - j5y.A01;
                    }
                }
                if (c6ix5 == C6IX.A07 && (cowatchPlayerApi = (CowatchPlayerApi) C273318u.A05(c38818IaX2.A05, 66760)) != null) {
                    cowatchPlayerApi.updatePlaybackState(3, 0L);
                }
                C38818IaX.A04(c38818IaX2);
                return;
            case 16:
                C6IH c6ih2 = (C6IH) interfaceC21871Abq;
                C40785JSf c40785JSf = (C40785JSf) C273418w.A0D(((C39150IhQ) A02(this, c6ih2)).A00);
                boolean z4 = c6ih2.A01;
                if (c40785JSf.A02 != z4) {
                    c40785JSf.A02 = z4;
                    for (J0M j0m : c40785JSf.A03) {
                        if (j0m instanceof C38811IaQ) {
                            C41637Jkt c41637Jkt2 = ((C38811IaQ) j0m).A00;
                            if (((C40785JSf) C273418w.A0D(c41637Jkt2.A05)).A02) {
                                if (!((C40601pw) c41637Jkt2.A04.get()).A05() && !((JYG) c41637Jkt2.A03.get()).A07) {
                                    if (!((InterfaceC22289Aj9) c41637Jkt2.A02.get()).A9Q()) {
                                        ((C8J7) c41637Jkt2.A01.get()).A0A(C0RG.A01);
                                    }
                                }
                            }
                            Set set = c41637Jkt2.A0B;
                            if (!set.isEmpty()) {
                                Iterator it = set.iterator();
                                while (it.hasNext()) {
                                    ((InterfaceC44305KuQ) it.next()).BuN();
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            case 17:
                C6IN c6in3 = (C6IN) interfaceC21871Abq;
                C24750yX.A0G(c6in3, 0);
                int iOrdinal3 = c6in3.A01.ordinal();
                if (iOrdinal3 != 3) {
                    C38989Ie2 c38989Ie2 = (C38989Ie2) this.A00;
                    if (iOrdinal3 != 10) {
                        c38989Ie2.A00.setVisibility(8);
                        return;
                    }
                    ProgressBar progressBar = c38989Ie2.A00;
                    if (progressBar.getVisibility() != 0) {
                        progressBar.setVisibility(0);
                    }
                    indeterminateDrawable = progressBar.getIndeterminateDrawable();
                    colorFilterA00 = C7AU.A00(C0RG.A1O, -65536);
                } else {
                    ProgressBar progressBar2 = ((C38989Ie2) this.A00).A00;
                    if (progressBar2.getVisibility() != 0) {
                        progressBar2.setVisibility(0);
                    }
                    indeterminateDrawable = progressBar2.getIndeterminateDrawable();
                    colorFilterA00 = null;
                }
                indeterminateDrawable.setColorFilter(colorFilterA00);
                return;
            case 18:
                C6IH c6ih3 = (C6IH) interfaceC21871Abq;
                C24750yX.A0G(c6ih3, 0);
                C41681s6 c41681s6 = (C41681s6) this.A00;
                boolean z5 = c6ih3.A01;
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22361AkM.A0H(0, z5), "updateState:MediaSyncStopWatchingPluginComponent.onUpdateState");
                    return;
                }
                return;
            case 19:
                C6IX c6ix7 = ((C6IN) interfaceC21871Abq).A01;
                if (c6ix7 == C6IX.A06 || c6ix7 == C6IX.A0A) {
                    ((C38991Ie5) this.A00).A08.removeMessages(1);
                } else if (c6ix7 == C6IX.A04) {
                    C38991Ie5 c38991Ie53 = (C38991Ie5) this.A00;
                    c38991Ie53.A08.removeMessages(1);
                    C38991Ie5.A01(c38991Ie53);
                } else if (c6ix7 == C6IX.A03 || c6ix7 == C6IX.A08) {
                    HandlerC37147HjR handlerC37147HjR = ((C38991Ie5) this.A00).A08;
                    handlerC37147HjR.removeMessages(1);
                    handlerC37147HjR.sendEmptyMessageDelayed(1, 3000L);
                }
                C38991Ie5 c38991Ie54 = (C38991Ie5) this.A00;
                if (c6ix7 == null) {
                    c6ix7 = C6IX.A0C;
                }
                c38991Ie54.A0A = c6ix7;
                return;
            case 20:
                if (((C39121Igt) interfaceC21871Abq).A00) {
                    c38991Ie5 = (C38991Ie5) this.A00;
                    break;
                }
                handler = ((C38991Ie5) this.A00).A08;
                handler.removeMessages(1);
                return;
            case 21:
                C6IH c6ih4 = (C6IH) interfaceC21871Abq;
                if (!c6ih4.A01 || c6ih4.A00) {
                    c38991Ie52 = (C38991Ie5) this.A00;
                    FbUserSession fbUserSessionA00 = AbstractC175878It.A00(c38991Ie52.getContext(), "MediaSyncGrootVideoControlsPlugin");
                    ObjectAnimator objectAnimator = c38991Ie52.A00;
                    if (objectAnimator != null) {
                        objectAnimator.end();
                        c38991Ie52.A00 = null;
                    }
                    if (c38991Ie52.getVisibility() != 8) {
                        if (((JYG) C1C7.A04(fbUserSessionA00, 114754)).A07) {
                            c38991Ie52.setVisibility(8);
                        } else {
                            Property property = View.ALPHA;
                            float[] fArrA1Y = AbstractC36435HSq.A1Y();
                            // fill-array-data instruction
                            fArrA1Y[0] = 1.0f;
                            fArrA1Y[1] = 0.0f;
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c38991Ie52, (Property<C38991Ie5, Float>) property, fArrA1Y);
                            c38991Ie52.A00 = objectAnimatorOfFloat;
                            objectAnimatorOfFloat.setDuration(500L);
                            C36896Hf6.A00(c38991Ie52.A00, c38991Ie52, 18);
                            C0ID.A00(c38991Ie52.A00);
                        }
                    }
                } else {
                    c38991Ie52 = (C38991Ie5) this.A00;
                    C38991Ie5.A01(c38991Ie52);
                    HandlerC37147HjR handlerC37147HjR2 = c38991Ie52.A08;
                    handlerC37147HjR2.removeMessages(1);
                    handlerC37147HjR2.sendEmptyMessageDelayed(1, 3000L);
                }
                C38991Ie5.A02(c38991Ie52);
                return;
            case 22:
                c38991Ie5 = (C38991Ie5) this.A00;
                HandlerC37147HjR handlerC37147HjR3 = c38991Ie5.A08;
                handlerC37147HjR3.removeMessages(1);
                handlerC37147HjR3.sendEmptyMessageDelayed(1, 3000L);
                return;
            case 23:
            case 30:
                throw AnonymousClass001.A0R("isCasting");
            case 24:
                C39122Igu c39122Igu = (C39122Igu) interfaceC21871Abq;
                C39156IhY c39156IhY3 = (C39156IhY) A02(this, c39122Igu);
                long j = c39122Igu.A00;
                if (c39156IhY3.isAttachedToWindow()) {
                    AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) c39156IhY3).A09;
                    AbstractC36439HSu.A19(c39156IhY3);
                    if (anonymousClass899 != null && (str = ((AbstractC36482HUz) c39156IhY3).A0A) != null) {
                        C167327sI c167327sIA052 = anonymousClass899.A05(C39156IhY.A0C, str);
                        if (c167327sIA052 != null) {
                            C39156IhY.A01(c39156IhY3, j);
                            c167327sIA052.Cgd(EnumC105054wK.A1n);
                            return;
                        }
                        return;
                    }
                    if (((AbstractC36482HUz) c39156IhY3).A08 != null) {
                        C39156IhY.A01(c39156IhY3, j);
                        L6Q l6q = ((AbstractC36482HUz) c39156IhY3).A08;
                        if (l6q != null) {
                            l6q.Cgd(EnumC105054wK.A1n);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 25:
                C39123Igv c39123Igv = (C39123Igv) interfaceC21871Abq;
                C39156IhY c39156IhY4 = (C39156IhY) A02(this, c39123Igv);
                long j2 = c39123Igv.A00;
                AnonymousClass899 anonymousClass8992 = ((AbstractC36482HUz) c39156IhY4).A09;
                L6Q l6q2 = ((AbstractC36482HUz) c39156IhY4).A08;
                AbstractC36439HSu.A19(c39156IhY4);
                if (anonymousClass8992 != null && ((AbstractC36482HUz) c39156IhY4).A0A != null) {
                    C39156IhY.A01(c39156IhY4, j2);
                    String str5 = ((AbstractC36482HUz) c39156IhY4).A0A;
                    PlayerOrigin playerOrigin = C39156IhY.A0C;
                    if (anonymousClass8992.A0B(playerOrigin, str5) || anonymousClass8992.A0C(playerOrigin, ((AbstractC36482HUz) c39156IhY4).A0A) || (c167327sIA05 = anonymousClass8992.A05(playerOrigin, ((AbstractC36482HUz) c39156IhY4).A0A)) == null) {
                        return;
                    }
                    c167327sIA05.ChJ(EnumC105054wK.A1n);
                    return;
                }
                if (l6q2 == null || ((AbstractC36482HUz) c39156IhY4).A07 == null) {
                    return;
                }
                C39156IhY.A01(c39156IhY4, j2);
                if (l6q2.isPlaying() || l6q2.BaE() || (l6r = ((AbstractC36482HUz) c39156IhY4).A07) == null) {
                    return;
                }
                l6r.ChJ(EnumC105054wK.A1n);
                return;
            case 26:
                C6IF c6if = (C6IF) interfaceC21871Abq;
                c39156IhY2 = (C39156IhY) A02(this, c6if);
                if (c39156IhY2.isAttachedToWindow()) {
                    c39156IhY2.A03.A01();
                    if (c6if.A00 == EnumC105054wK.A2M || (iA00 = C39156IhY.A00(c39156IhY2)) < 0) {
                        return;
                    }
                    num = C0RG.A01;
                    long j3 = iA00;
                    if (c39156IhY2.isAttachedToWindow()) {
                        return;
                    }
                    if (num == C0RG.A00 && j3 == 0) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                        if (num == C0RG.A01) {
                            i4 = 0;
                        }
                    }
                    if (c39156IhY2.isAttachedToWindow()) {
                        ((CowatchPlayerApi) C273418w.A0D(c39156IhY2.A02)).updatePlaybackState(i4, j3);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                C6JU c6ju = (C6JU) interfaceC21871Abq;
                c39156IhY2 = (C39156IhY) A02(this, c6ju);
                if (!c39156IhY2.isAttachedToWindow()) {
                    return;
                }
                c39156IhY2.A03.A01();
                EnumC105054wK enumC105054wK = c6ju.A01;
                if (enumC105054wK == EnumC105054wK.A2M || enumC105054wK == EnumC105054wK.A1n || (iA00 = C39156IhY.A00(c39156IhY2)) < 0) {
                    return;
                }
                num = C0RG.A00;
                long j32 = iA00;
                if (c39156IhY2.isAttachedToWindow()) {
                }
                break;
            case 28:
                C6JV c6jv = (C6JV) interfaceC21871Abq;
                c39156IhY = (C39156IhY) A02(this, c6jv);
                if (c39156IhY.isAttachedToWindow()) {
                    if (((AbstractC36482HUz) c39156IhY).A08 != null || ((AbstractC36482HUz) c39156IhY).A09 != null) {
                        c39156IhY.A00 = c6jv.A00;
                        boolean z6 = c39156IhY.A0B;
                        i3 = c6jv.A02;
                        break;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
                break;
            case 29:
                C39126Igy c39126Igy = (C39126Igy) interfaceC21871Abq;
                C24750yX.A0G(c39126Igy, 0);
                c39156IhY = (C39156IhY) this.A00;
                if (c39156IhY.isAttachedToWindow()) {
                    if (((AbstractC36482HUz) c39156IhY).A08 == null && ((AbstractC36482HUz) c39156IhY).A09 == null) {
                        return;
                    }
                    Integer num2 = c39126Igy.A01;
                    if (num2 == C0RG.A00) {
                        c39156IhY.A0B = true;
                        i3 = -1;
                        c39156IhY.A01 = i3;
                        return;
                    } else {
                        if (num2 == C0RG.A0C) {
                            c39156IhY.A0B = false;
                            i3 = c39156IhY.A01;
                            if (i3 < 0) {
                                return;
                            }
                            if (c39156IhY.isAttachedToWindow()) {
                                JXC jxc = c39156IhY.A03;
                                synchronized (jxc) {
                                    JXC.A00(jxc, i3, 0L);
                                }
                                c39156IhY.A00 = -1;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 31:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
            case 65:
            case 78:
            case 79:
                C24750yX.A0G(null, 0);
                throw C0RU.createAndThrow();
            case 32:
                C38817IaW c38817IaW = (C38817IaW) C273418w.A0D(((MediaSyncSeekBarView) A02(this, interfaceC21871Abq)).A07);
                L6R l6rA05 = C38817IaW.A05(c38817IaW);
                if ((l6rA05 == null || l6rA05.B5z() == null) && C38817IaW.A06(c38817IaW) == null) {
                    return;
                }
                C38817IaW.A08(c38817IaW);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C6IN c6in4 = (C6IN) interfaceC21871Abq;
                c39229Ijy = (C39229Ijy) A02(this, c6in4);
                C6IX c6ix8 = c6in4.A01;
                C6IX c6ix9 = C6IX.A08;
                c39229Ijy.A0L = C18O.A1W(c6ix8, c6ix9);
                c39229Ijy.A0F("PlayerState", c6ix8.value);
                Object obj = c39229Ijy.A0I.get();
                String str6 = (String) c39229Ijy.A0J.get();
                if (obj == null || str6 == null || !str6.equals(c6in4.A02) || c39229Ijy.A0M || c39229Ijy.A0K || c6ix8 != c6ix9) {
                    return;
                }
                C167227rv c167227rv = c39229Ijy.A07;
                c39229Ijy.A0F("FbGrootPlayer", AbstractC18990nK.A00(c167227rv != null ? c167227rv.A04() : null));
                c39229Ijy.A0F("vid", str6);
                c39229Ijy.A0F("playerOrigin", obj.toString());
                Collections.addAll(c39229Ijy.A0G, Arrays.copyOf(new String[]{"vid", "FbGrootPlayer", "playerOrigin"}, 3));
                c39229Ijy.A0E();
                return;
            case 34:
                C197789Va c197789Va2 = (C197789Va) interfaceC21871Abq;
                c39229Ijy = (C39229Ijy) A02(this, c197789Va2);
                String str7 = (String) c39229Ijy.A0J.get();
                ImmutableMap immutableMap = c197789Va2.A00;
                C24750yX.A0G(immutableMap, 1);
                if (str7 == null || str7.length() == 0) {
                    return;
                }
                if (c39229Ijy.A0N) {
                    Iterator it2 = immutableMap.entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(it2);
                        c39229Ijy.A0F(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                    }
                } else if (c39229Ijy.A0M) {
                    Iterator it3 = immutableMap.entrySet().iterator();
                    while (it3.hasNext()) {
                        Map.Entry entryA132 = AnonymousClass001.A13(it3);
                        String strA0j = AnonymousClass001.A0j(entryA132);
                        String strA0i = AnonymousClass001.A0i(entryA132);
                        if (C39229Ijy.A00(strA0j, strA0i)) {
                            c39229Ijy.A0F(strA0j, strA0i);
                        }
                    }
                } else {
                    boolean z7 = c39229Ijy.A0K;
                    Iterator it4 = immutableMap.entrySet().iterator();
                    if (z7) {
                        while (it4.hasNext()) {
                            Map.Entry entryA133 = AnonymousClass001.A13(it4);
                            String strA0j2 = AnonymousClass001.A0j(entryA133);
                            String strA0i2 = AnonymousClass001.A0i(entryA133);
                            if (C24750yX.areEqual(strA0j2, "Stalls") || C24750yX.areEqual(strA0j2, "ABR") || C24750yX.areEqual(strA0j2, "Format") || C24750yX.areEqual(strA0j2, "BWE")) {
                                c39229Ijy.A0F(strA0j2, strA0i2);
                            }
                        }
                    } else {
                        while (it4.hasNext()) {
                            Map.Entry entryA134 = AnonymousClass001.A13(it4);
                            c39229Ijy.A0F(AnonymousClass001.A0j(entryA134), AnonymousClass001.A0i(entryA134));
                        }
                    }
                }
                c39229Ijy.A0E();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                throw AnonymousClass001.A0R("pitch");
            case 36:
                throw AnonymousClass001.A0R("repeatMode");
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C1BN.A0A();
                throw AnonymousClass001.A0R("newParams");
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C6JX c6jx = (C6JX) interfaceC21871Abq;
                C24750yX.A0G(c6jx, 0);
                C51056OjJ c51056OjJ = (C51056OjJ) this.A00;
                Integer num3 = c6jx.A02;
                EnumC105054wK enumC105054wK2 = c6jx.A01;
                String str8 = c6jx.A00;
                boolean zA0Q = C24750yX.A0Q(0, num3, enumC105054wK2);
                if (num3 == C0RG.A0C || num3 != c51056OjJ.A09.BNU()) {
                    int currentPosition = c51056OjJ.A09.getCurrentPosition();
                    c51056OjJ.A09.D6U(enumC105054wK2, num3, str8);
                    InterfaceC56173RxD interfaceC56173RxD = c51056OjJ.A09;
                    VideoPlayerParams videoPlayerParamsAi8 = interfaceC56173RxD.Ai8();
                    if (videoPlayerParamsAi8 == null || videoPlayerParamsAi8.A1a != zA0Q) {
                        interfaceC56173RxD.Cub(EnumC105054wK.A24, currentPosition);
                        return;
                    } else {
                        interfaceC56173RxD.D3x(EnumC105054wK.A24, currentPosition);
                        return;
                    }
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C6IF c6if2 = (C6IF) interfaceC21871Abq;
                ((C51056OjJ) A02(this, c6if2)).Cgd(c6if2.A00);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C6JU c6ju2 = (C6JU) interfaceC21871Abq;
                C24750yX.A0G(c6ju2, 0);
                ((C51056OjJ) this.A00).A0E(C1BN.A02(), c6ju2.A01);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C6JV c6jv2 = (C6JV) interfaceC21871Abq;
                C51056OjJ c51056OjJ2 = (C51056OjJ) A02(this, c6jv2);
                EnumC105054wK enumC105054wK3 = c6jv2.A03;
                int i6 = c6jv2.A02;
                c51056OjJ2.A09.getCurrentPosition();
                if (i6 != -1) {
                    c51056OjJ2.Cub(enumC105054wK3, i6);
                }
                int i7 = c6jv2.A01;
                if (i7 != -1) {
                    c51056OjJ2.A0G(enumC105054wK3, i7);
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                throw AnonymousClass001.A0R("triggerType");
            case 44:
                C197789Va c197789Va3 = (C197789Va) interfaceC21871Abq;
                C51056OjJ c51056OjJ3 = (C51056OjJ) A02(this, c197789Va3);
                ((N2B) C273418w.A0D(c51056OjJ3.A0g)).A00(c197789Va3.A00, c51056OjJ3.A0K);
                return;
            case 45:
                C197799Vb c197799Vb = (C197799Vb) interfaceC21871Abq;
                C24750yX.A0G(c197799Vb, 0);
                String str9 = c197799Vb.A00;
                if (str9 != null) {
                    C6I5 c6i5 = (C6I5) this.A00;
                    if (str9.equals(c6i5.A06)) {
                        LinkedList linkedList = c6i5.A0D;
                        if (linkedList.isEmpty()) {
                            return;
                        }
                        Object objClone = linkedList.clone();
                        C24750yX.A0K(objClone, "null cannot be cast to non-null type java.util.Queue<java.lang.Runnable>");
                        Queue queue = (Queue) objClone;
                        while (!queue.isEmpty()) {
                            Runnable runnable = (Runnable) queue.remove();
                            if (runnable != null) {
                                runnable.run();
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 46:
                C02M.A05("BaseCoverImagePlugin.handleFbGrootPlayerPreparedForReuseEvent", -1430399331);
                try {
                    HWW hww = (HWW) this.A00;
                    C6J9 c6j9 = hww.A04;
                    if (c6j9 != null) {
                        hww.A0j(c6j9, true);
                    }
                    i2 = -1911938258;
                    C02M.A00(i2);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    i = 1390446840;
                    C02M.A00(i);
                    throw th;
                }
            case 47:
                HWW hww2 = (HWW) this.A00;
                ImageView imageView = hww2.A00;
                if (imageView != null) {
                    HWW.A03(imageView, hww2);
                    C167227rv c167227rvA07 = ((AbstractC36482HUz) hww2).A04;
                    if (c167227rvA07 == null) {
                        C6J9 c6j92 = ((AbstractC36482HUz) hww2).A05;
                        if (c6j92 == null) {
                            return;
                        }
                        String strA03 = c6j92.A03();
                        PlayerOrigin playerOrigin2 = ((AbstractC36482HUz) hww2).A03;
                        if (playerOrigin2 == null || (c167227rvA07 = ((C131276Fw) C273418w.A0D(((AbstractC36482HUz) hww2).A0J)).A07(playerOrigin2, strA03)) == null) {
                            return;
                        }
                    }
                    if (imageView.getVisibility() == 0) {
                        C167327sI c167327sIA04 = c167227rvA07.A04();
                        C188978vO c188978vO = (C188978vO) C273418w.A0D(hww2.A0C);
                        String strA00 = AbstractC18990nK.A00(c167327sIA04);
                        String strBNI = c167227rvA07.BNI();
                        if (strBNI == null) {
                            strBNI = StrictModeDI.empty;
                        }
                        if (AbstractC131976Ja.A00()) {
                            C273418w.A0C(c188978vO.A00).markEventBuilder(1900625, "fbgroot_coverImageVisibility").annotate(AbstractC165597oP.A00(535), strA00).annotate(AbstractC165597oP.A00(219), strBNI).annotate("cover_image_visibility", true).setLevel(7).report();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 49:
            default:
                ((HWW) this.A00).A0k(true);
                return;
            case 51:
                throw AnonymousClass001.A0R("state");
            case 52:
                C6IN c6in5 = (C6IN) interfaceC21871Abq;
                C39158Ihb c39158Ihb = (C39158Ihb) A02(this, c6in5);
                if (((AbstractC36482HUz) c39158Ihb).A08 != null) {
                    C6IX c6ix10 = c6in5.A01;
                    if (c6ix10 == C6IX.A08) {
                        c1ciA07 = C273418w.A07(c39158Ihb.A03);
                        kvm = new KTG(c39158Ihb);
                        c1ciA07.A06(kvm);
                        return;
                    } else {
                        if (c6ix10 == C6IX.A06 || c6ix10 == C6IX.A07) {
                            handler = c39158Ihb.A06;
                            handler.removeMessages(1);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 53:
                C197789Va c197789Va4 = (C197789Va) interfaceC21871Abq;
                C39158Ihb c39158Ihb2 = (C39158Ihb) A02(this, c197789Va4);
                c1ciA07 = C273418w.A07(c39158Ihb2.A03);
                kvm = new KVM(c197789Va4, c39158Ihb2);
                c1ciA07.A06(kvm);
                return;
            case 54:
                loadingSpinnerPlugin = (LoadingSpinnerPlugin) this.A00;
                z = true;
                LoadingSpinnerPlugin.A01(loadingSpinnerPlugin, z);
                return;
            case 55:
                loadingSpinnerPlugin = (LoadingSpinnerPlugin) this.A00;
                z = false;
                LoadingSpinnerPlugin.A01(loadingSpinnerPlugin, z);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                C138486e7 c138486e7 = (C138486e7) interfaceC21871Abq;
                C24750yX.A0G(c138486e7, 0);
                LoadingSpinnerPlugin loadingSpinnerPlugin2 = (LoadingSpinnerPlugin) this.A00;
                loadingSpinnerPlugin2.A01 = c138486e7.A00;
                L6Q l6q3 = ((AbstractC36482HUz) loadingSpinnerPlugin2).A08;
                if (l6q3 == null || l6q3.B6L() == C6IX.A03) {
                    if (loadingSpinnerPlugin2.A07.hasMessages(0)) {
                        return;
                    }
                    AnonymousClass899 anonymousClass8993 = ((AbstractC36482HUz) loadingSpinnerPlugin2).A09;
                    PlayerOrigin playerOrigin3 = ((AbstractC36482HUz) loadingSpinnerPlugin2).A03;
                    String str10 = ((AbstractC36482HUz) loadingSpinnerPlugin2).A0A;
                    if (anonymousClass8993 == null || str10 == null || playerOrigin3 == null || anonymousClass8993.A06(playerOrigin3, str10) == C6IX.A03) {
                        return;
                    }
                }
                LoadingSpinnerPlugin.A02(loadingSpinnerPlugin2, false);
                return;
            case 57:
                if (((AbstractC36482HUz) this.A00).A0E() != null) {
                    throw AnonymousClass001.A0R("getPlayerBehaviors");
                }
                return;
            case 58:
                throw AnonymousClass001.A0R("state");
            case 59:
                AbstractC36482HUz abstractC36482HUz = (AbstractC36482HUz) this.A00;
                if (abstractC36482HUz.A08 != null || abstractC36482HUz.A09 != null) {
                    throw AnonymousClass001.A0R("videoResolution");
                }
                return;
            case 60:
                ((C39157IhZ) this.A00).A04 = C0RG.A01;
                return;
            case 61:
                video360NuxAnimationPlugin = (Video360NuxAnimationPlugin) this.A00;
                sphericalGyroAnimationView = video360NuxAnimationPlugin.A00;
                animatorSet = sphericalGyroAnimationView.A01;
                if (animatorSet != null && animatorSet.isStarted()) {
                    sphericalGyroAnimationView.A01.end();
                }
                animator = sphericalGyroAnimationView.A00;
                if (animator != null) {
                    animator.end();
                }
                SphericalPhoneAnimationView sphericalPhoneAnimationView = video360NuxAnimationPlugin.A01;
                animatorSet2 = sphericalPhoneAnimationView.A03;
                if (animatorSet2 == null && animatorSet2.isStarted()) {
                    sphericalPhoneAnimationView.A03.end();
                    return;
                }
                return;
            case 62:
                Video360NuxAnimationPlugin video360NuxAnimationPlugin2 = (Video360NuxAnimationPlugin) this.A00;
                SphericalGyroAnimationView sphericalGyroAnimationView2 = video360NuxAnimationPlugin2.A00;
                Animator animator2 = sphericalGyroAnimationView2.A00;
                if (animator2 != null && animator2.isRunning()) {
                    sphericalGyroAnimationView2.A00.end();
                }
                AnimatorSet animatorSet3 = sphericalGyroAnimationView2.A01;
                if (animatorSet3 != null) {
                    C0ID.A00(animatorSet3);
                }
                AnimatorSet animatorSet4 = video360NuxAnimationPlugin2.A01.A03;
                if (animatorSet4 != null) {
                    C0ID.A00(animatorSet4);
                    return;
                }
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                C6IN c6in6 = (C6IN) interfaceC21871Abq;
                video360NuxAnimationPlugin = (Video360NuxAnimationPlugin) A02(this, c6in6);
                if (video360NuxAnimationPlugin.A0D) {
                    return;
                }
                C6IX c6ix11 = c6in6.A01;
                if (c6ix11 != C6IX.A06) {
                    if (c6ix11 == C6IX.A08) {
                        SphericalGyroAnimationView sphericalGyroAnimationView3 = video360NuxAnimationPlugin.A00;
                        Animator animator3 = sphericalGyroAnimationView3.A00;
                        if ((animator3 != null && animator3.isPaused()) || ((animator3 = sphericalGyroAnimationView3.A01) != null && animator3.isPaused())) {
                            animator3.resume();
                        }
                        SphericalPhoneAnimationView sphericalPhoneAnimationView2 = video360NuxAnimationPlugin.A01;
                        AnimatorSet animatorSet5 = sphericalPhoneAnimationView2.A03;
                        if (animatorSet5 == null || !animatorSet5.isPaused()) {
                            return;
                        }
                        sphericalPhoneAnimationView2.A03.resume();
                        return;
                    }
                    if (c6ix11 != C6IX.A07) {
                        if (c6ix11 == C6IX.A03) {
                            SphericalGyroAnimationView sphericalGyroAnimationView4 = video360NuxAnimationPlugin.A00;
                            Animator animator4 = sphericalGyroAnimationView4.A00;
                            if ((animator4 != null && animator4.isRunning()) || ((animator4 = sphericalGyroAnimationView4.A01) != null && animator4.isRunning())) {
                                animator4.pause();
                            }
                            SphericalPhoneAnimationView sphericalPhoneAnimationView3 = video360NuxAnimationPlugin.A01;
                            AnimatorSet animatorSet6 = sphericalPhoneAnimationView3.A03;
                            if (animatorSet6 == null || !animatorSet6.isRunning()) {
                                return;
                            }
                            sphericalPhoneAnimationView3.A03.pause();
                            return;
                        }
                        return;
                    }
                }
                sphericalGyroAnimationView = video360NuxAnimationPlugin.A00;
                animatorSet = sphericalGyroAnimationView.A01;
                if (animatorSet != null) {
                    sphericalGyroAnimationView.A01.end();
                    break;
                }
                animator = sphericalGyroAnimationView.A00;
                if (animator != null) {
                }
                SphericalPhoneAnimationView sphericalPhoneAnimationView4 = video360NuxAnimationPlugin.A01;
                animatorSet2 = sphericalPhoneAnimationView4.A03;
                if (animatorSet2 == null) {
                    return;
                } else {
                    return;
                }
            case 64:
                C6IN c6in7 = (C6IN) interfaceC21871Abq;
                VideoControlPlugin videoControlPlugin = (VideoControlPlugin) A02(this, c6in7);
                C6IX c6ix12 = c6in7.A01;
                videoControlPlugin.A0j(c6in7.A00, c6ix12);
                videoControlPlugin.A00 = c6ix12;
                return;
            case 66:
                C39134Ih6 c39134Ih6 = (C39134Ih6) interfaceC21871Abq;
                C24750yX.A0G(c39134Ih6, 0);
                AbstractC39147IhN abstractC39147IhN2 = (AbstractC39147IhN) this.A00;
                EnumC39801Iv8 enumC39801Iv8 = c39134Ih6.A00;
                abstractC39147IhN2.A00 = enumC39801Iv8;
                int iOrdinal4 = enumC39801Iv8.ordinal();
                if (iOrdinal4 == 3) {
                    C6IX c6ixA00 = AbstractC39147IhN.A00(abstractC39147IhN2);
                    if (abstractC39147IhN2.A04 && c6ixA00.A00()) {
                        abstractC39147IhN2.A0B.sendEmptyMessageDelayed(2, 400L);
                        return;
                    }
                    return;
                }
                if (iOrdinal4 == 2) {
                    abstractC39147IhN2.A0B.removeMessages(1);
                    AbstractC39147IhN.A02(abstractC39147IhN2, 0L);
                    return;
                } else if (iOrdinal4 != 0) {
                    if (iOrdinal4 != 1) {
                        throw C18N.A16();
                    }
                    return;
                } else {
                    abstractC39147IhN2.A0B.removeMessages(1);
                    AbstractC39147IhN.A03(abstractC39147IhN2, 0L);
                    return;
                }
            case 67:
                C89F c89f = C89F.A04;
                throw AnonymousClass001.A0R("getPlayerBehaviors");
            case 68:
                C6IN c6in8 = (C6IN) interfaceC21871Abq;
                abstractC39147IhN = (AbstractC39147IhN) A02(this, c6in8);
                if (!abstractC39147IhN.A01 && c6in8.A01 == C6IX.A03) {
                    abstractC39147IhN.A01 = true;
                }
                C0M4 c0m4 = abstractC39147IhN.A0A.A00;
                if (!(((C41687Jlo) c0m4.get()).A00() && abstractC39147IhN.A02) && abstractC39147IhN.A00 == EnumC39801Iv8.A05) {
                    C6IX c6ix13 = c6in8.A01;
                    if (c6ix13 != C6IX.A06 && (((C41687Jlo) c0m4.get()).A00() || c6ix13 != C6IX.A0A)) {
                        if (c6ix13 == C6IX.A07) {
                            if (abstractC39147IhN.A05) {
                                abstractC39147IhN.A0k();
                                return;
                            }
                            return;
                        } else {
                            z2 = abstractC39147IhN.A01;
                            if (z2) {
                                return;
                            }
                            abstractC39147IhN.A0j();
                            return;
                        }
                    }
                    handler = abstractC39147IhN.A0B;
                    handler.removeMessages(1);
                    return;
                }
                return;
            case 69:
                abstractC39147IhN = (AbstractC39147IhN) this.A00;
                z2 = abstractC39147IhN.A04;
                if (z2) {
                }
                break;
            case 70:
                C39126Igy c39126Igy2 = (C39126Igy) interfaceC21871Abq;
                abstractC39147IhN = (AbstractC39147IhN) A02(this, c39126Igy2);
                if (((C41687Jlo) C273418w.A0D(abstractC39147IhN.A0A)).A00()) {
                    boolean zA1W = C18O.A1W(c39126Igy2.A01, C0RG.A00);
                    abstractC39147IhN.A02 = zA1W;
                    if (!zA1W) {
                        return;
                    }
                    handler = abstractC39147IhN.A0B;
                    handler.removeMessages(1);
                    return;
                }
                return;
            case 71:
                throw AnonymousClass001.A0R(AbstractC165597oP.A00(727));
            case 72:
                throw AnonymousClass001.A0R("currentState");
            case 73:
                throw AnonymousClass001.A0R("minAspectRatio");
            case 74:
                c39149IhP = (C39149IhP) this.A00;
                viewGroup = ((AbstractC36482HUz) c39149IhP).A01;
                if (viewGroup == null) {
                    HWZ.A00(viewGroup, c39149IhP.A02, c39149IhP.A00, c39149IhP.A01, false, false);
                    return;
                }
                return;
            case 75:
                C131946Ix c131946Ix = (C131946Ix) interfaceC21871Abq;
                c39149IhP = (C39149IhP) A02(this, c131946Ix);
                int i8 = c131946Ix.A01;
                int i9 = c131946Ix.A00;
                if (i8 <= 0 || i9 <= 0) {
                    return;
                }
                if (!c39149IhP.A03) {
                    c39149IhP.A00 = i8 / i9;
                }
                viewGroup = ((AbstractC36482HUz) c39149IhP).A01;
                if (viewGroup == null) {
                }
                break;
            case 76:
                C6IN c6in9 = (C6IN) interfaceC21871Abq;
                C89744Gn c89744Gn = ((JSA) A02(this, c6in9)).A00;
                if (c89744Gn == null || (c6ix = c6in9.A01) == null || c6ix == C6IX.A0C || c6ix == C6IX.A09 || c6ix == C6IX.A02 || c6ix == C6IX.A03 || c6ix == C6IX.A0A || c6ix == C6IX.A05) {
                    return;
                }
                String str11 = c6in9.A02;
                C40739JQi c40739JQi = new C40739JQi();
                c40739JQi.A00 = c6ix;
                c40739JQi.A01 = str11;
                c89744Gn.A00(c40739JQi);
                return;
            case 77:
                int iOrdinal5 = HVH.A01(interfaceC21871Abq).A01.ordinal();
                if (iOrdinal5 == 2) {
                    C200749fl c200749fl = (C200749fl) this.A00;
                    if (c200749fl.A0B.getValue() == C9YG.A02) {
                        C196219Mq.A03.A00(((AbstractC187088rA) c200749fl.A05).A08);
                        return;
                    }
                    return;
                }
                if (iOrdinal5 == 4) {
                    c0wc = ((C200749fl) this.A00).A09;
                    c9yg = C9YG.A03;
                } else {
                    if (iOrdinal5 != 7 && iOrdinal5 != 10 && iOrdinal5 != 9) {
                        return;
                    }
                    c0wc = ((C200749fl) this.A00).A09;
                    c9yg = C9YG.A04;
                }
                c0wc.D60(c9yg);
                return;
            case 80:
                boolean zA00 = HVH.A01(interfaceC21871Abq).A01.A00();
                C39143IhH c39143IhH = (C39143IhH) this.A00;
                GlyphView glyphView = c39143IhH.A03;
                if (zA00) {
                    if (glyphView != null) {
                        glyphView.setImageResource(C01892.__static_fb_ic_pause_filled_24);
                        GlyphView glyphView2 = c39143IhH.A03;
                        if (glyphView2 != null) {
                            AbstractC36436HSr.A13(c39143IhH.getResources(), glyphView2, 2132035210);
                            return;
                        }
                    }
                } else if (glyphView != null) {
                    glyphView.setImageResource(C01892.__static_fb_ic_play_filled_24);
                    GlyphView glyphView3 = c39143IhH.A03;
                    if (glyphView3 != null) {
                        AbstractC36436HSr.A13(c39143IhH.getResources(), glyphView3, 2132035213);
                        return;
                    }
                }
                C24750yX.A0O("videoStateButton");
                throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39140IhC(Object obj, int i) {
        super(false);
        this.f2268$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39140IhC(C51056OjJ c51056OjJ, int i) {
        super(false);
        this.f2268$t = i;
        this.A00 = c51056OjJ;
    }
}
