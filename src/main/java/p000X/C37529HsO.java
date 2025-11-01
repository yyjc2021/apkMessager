package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fresco.vito.view.ImageViewWithAspectRatio;
import com.facebook.inject.FbInjector;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01914;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.contentsearch.ContentSearchResultItemView;
import com.facebook.p116ui.media.externalmedia.ExternalMediaGraphQLResult;
import com.facebook.stickers.model.Sticker;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.video.plugins.LoadingSpinnerPlugin;
import com.facebook.video.plugins.common.VideoPlugin;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.Collections;
import java.util.List;

/* renamed from: X.HsO */
/* loaded from: classes8.dex */
public final class C37529HsO extends C4K7 implements CallerContextable {
    public static final String __redex_internal_original_name = "ContentSearchResultsAdapter";
    public int A00;
    public int A01;
    public int A02;
    public Drawable A03;
    public C0X0 A04;
    public LifecycleOwner A05;
    public C53F A06;
    public MigColorScheme A07;
    public HOP A08;
    public C40865JVr A09;
    public C40685JOc A0A;
    public EnumC39902Iwl A0B;
    public InterfaceC22548AnS A0C;
    public C6XG A0D;
    public Integer A0E;
    public List A0F;
    public final Context A0G;
    public final LayoutInflater A0H;
    public final FbUserSession A0I;
    public final C0M4 A0J;
    public final C0M4 A0K;
    public final C0M4 A0L;
    public final C0M4 A0M;
    public final C0M4 A0N;
    public final C0M4 A0O;
    public final C0M4 A0P;
    public final C0M4 A0Q;
    public final C0M4 A0R;
    public final C139276fd A0S;
    public final C40735JQe A0T;
    public final C6Hx A0U;
    public final Boolean A0V;
    public final InterfaceC12750aj A0W;
    public final InterfaceC90234Iy A0X;
    public static final CallerContext A0Y = CallerContext.A08(C37529HsO.class, "content_search_result");
    public static final CallerContext A0a = CallerContext.A0A(C37529HsO.class, "content_search_result", "content_search_trending");
    public static final CallerContext A0Z = CallerContext.A0A(C37529HsO.class, "content_search_result", "content_search_query");

    public C37529HsO() {
        Context contextA00 = FbInjector.A00();
        this.A0G = contextA00;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC76803hP.A0G(contextA00);
        this.A0X = interfaceC90234Iy;
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        this.A0I = fbUserSessionA06;
        this.A0T = new C40735JQe(fbUserSessionA06, this);
        LightColorScheme lightColorSchemeA00 = LightColorScheme.A00();
        this.A07 = lightColorSchemeA00;
        this.A0C = new C5NW(lightColorSchemeA00);
        this.A0V = (Boolean) AbstractC272018e.A05(69153);
        this.A0H = (LayoutInflater) C28231Dh.A01(contextA00, 131212);
        this.A0Q = C271918d.A00(49501);
        this.A0K = C271918d.A00(151);
        this.A0L = C271918d.A00(68588);
        this.A0M = C271818c.A00(68452);
        this.A0R = C271918d.A00(69152);
        this.A0N = C271918d.A00(69471);
        this.A0J = C271918d.A00(115587);
        this.A0O = C271918d.A00(115403);
        this.A0F = Collections.emptyList();
        this.A01 = -1;
        ImmutableList immutableList = JK5.A00;
        this.A00 = 0;
        this.A0S = (C139276fd) AbstractC272018e.A05(69266);
        this.A0U = (C6Hx) AbstractC272018e.A05(83243);
        this.A06 = C53F.A0P;
        Context contextA002 = FbInjector.A00();
        this.A0P = ECF.A0U(contextA002, 69183);
        this.A0W = new C43226KbD(contextA002, 25);
    }

    public static void A00(C37529HsO c37529HsO) {
        int i = c37529HsO.A01;
        if (i >= 0) {
            int i2 = i + 1;
            c37529HsO.A01 = i2;
            if (i2 >= c37529HsO.A0F.size()) {
                c37529HsO.A01 = -1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:260:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x04a4  */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) throws Resources.NotFoundException {
        int i2;
        float fA05;
        MediaResource mediaResourceA0r;
        Uri uri;
        CallerContext callerContext;
        MediaResource mediaResourceA0r2;
        C40683JOa c40683JOa;
        C42018Jtu c42018Jtu;
        InterfaceC44342Kv3 interfaceC44342Kv3;
        boolean zA1X;
        C4A5 c4a5A03;
        long j;
        MediaResource mediaResource;
        Sticker sticker;
        ImageView imageView;
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2;
        C5ME c5me;
        ContentSearchResultItemView contentSearchResultItemView = (ContentSearchResultItemView) c44c.A0I;
        contentSearchResultItemView.A06.A03();
        AbstractC165617oR.A11(contentSearchResultItemView.A05, this.A02);
        ExternalMediaGraphQLResult externalMediaGraphQLResult = (ExternalMediaGraphQLResult) this.A0F.get(i);
        if (externalMediaGraphQLResult.A02 == EnumC39774Iuh.A02) {
            contentSearchResultItemView.A02.setVisibility(4);
            contentSearchResultItemView.A05.setVisibility(4);
            contentSearchResultItemView.A03.setVisibility(0);
            if (contentSearchResultItemView.A01 != null) {
                contentSearchResultItemView.A0E.get();
                ImageView imageView2 = contentSearchResultItemView.A01;
                C24750yX.A0G(imageView2, 0);
                if ((imageView2 instanceof LottieAnimationView) && (lottieAnimationView2 = (LottieAnimationView) imageView2) != null && (c5me = lottieAnimationView2.A08.A0U) != null && c5me.A08) {
                    lottieAnimationView2.A04();
                }
                contentSearchResultItemView.A01.setVisibility(8);
            }
            LithoView lithoView = contentSearchResultItemView.A03;
            InterfaceC22548AnS interfaceC22548AnS = this.A0C;
            C0M4 c0m4 = this.A0M;
            InterfaceC90164Io interfaceC90164IoA00 = C146606sq.A00((C146606sq) c0m4.get());
            C28471Ev c28471Ev = JJ7.A00;
            int iA00 = C1Vd.A00(c28471Ev, interfaceC90164IoA00, 0);
            EnumC34141dR enumC34141dR = iA00 != 1 ? iA00 != 2 ? EnumC34141dR.A3P : EnumC34141dR.A1i : EnumC34141dR.A2n;
            C43232KbJ c43232KbJ = new C43232KbJ(this, 1);
            Integer num = C1Vd.A00(c28471Ev, C146606sq.A00((C146606sq) c0m4.get()), 0) == 0 ? 2132023151 : null;
            this.A0J.get();
            float f = C41576Jjs.A00() ? 93.0f : 67.0f;
            C28u c28u = C28u.CENTER;
            C24750yX.A0G(interfaceC22548AnS, 1);
            AbstractC165627oS.A1J(ComponentTree.A01(new C25187Brs(enumC34141dR, null, interfaceC22548AnS, c28u, num, null, c43232KbJ, f, 2132018330), lithoView.A0A), lithoView, false);
            A00(this);
        }
        int i3 = this.A02;
        if (i3 == 0) {
            this.A0G.getResources();
            i3 = -1118482;
        }
        ColorDrawable colorDrawableA06 = AbstractC22352AkD.A06(i3);
        Drawable drawable = this.A03;
        if (drawable == null) {
            drawable = this.A0G.getResources().getDrawable(C01914.white_spinner);
            this.A03 = drawable;
        }
        Matrix matrix = C111655Li.A03;
        Hz7 hz7 = new Hz7(drawable.getConstantState().newDrawable(), SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A01 = MapboxConstants.ANIMATION_DURATION;
        c53gA0E.A07(colorDrawableA06);
        c53gA0E.A01(InterfaceC84623wX.A05);
        c53gA0E.A0C = hz7;
        this.A06 = AbstractC22352AkD.A0G(c53gA0E);
        if (externalMediaGraphQLResult.A03.isEmpty()) {
            return;
        }
        FbUserSession fbUserSession = this.A0I;
        C0M4 c0m42 = this.A0O;
        c0m42.get();
        boolean z = false;
        EnumC39774Iuh enumC39774Iuh = externalMediaGraphQLResult.A02;
        if (enumC39774Iuh != null && enumC39774Iuh == EnumC39774Iuh.A04 && (sticker = externalMediaGraphQLResult.A00) != null) {
            C139276fd c139276fd = this.A0S;
            if (c139276fd.A06(sticker) != null) {
                this.A0R.get();
                if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36320725946680057L) && (imageView = contentSearchResultItemView.A01) != null) {
                    imageView.setVisibility(0);
                    contentSearchResultItemView.A02.setVisibility(8);
                    contentSearchResultItemView.A05.setVisibility(8);
                    contentSearchResultItemView.A03.setVisibility(8);
                    ImageView imageView3 = contentSearchResultItemView.A01;
                    if (imageView3 != null) {
                        Uri uriA06 = c139276fd.A06(sticker);
                        AbstractC272018e.A05(115587);
                        AbstractC22356AkH.A15(imageView3, AbstractC36437HSs.A0S(contentSearchResultItemView).getDimensionPixelOffset(C41576Jjs.A00() ? C01882._name_removed__res_0x7f19002a : 2132344937));
                        c0m42.get();
                        String string = uriA06.toString();
                        C24750yX.A0G(string, 1);
                        if ((imageView3 instanceof LottieAnimationView) && (lottieAnimationView = (LottieAnimationView) imageView3) != null) {
                            lottieAnimationView.A09(string);
                            lottieAnimationView.A07(-1);
                            lottieAnimationView.A01 = new K3E(string);
                            lottieAnimationView.A05();
                        }
                        contentSearchResultItemView.A04 = this.A0T;
                        contentSearchResultItemView.setTag(sticker);
                        return;
                    }
                }
            }
        }
        ImmutableList immutableList = externalMediaGraphQLResult.A03;
        if (immutableList.get(0) != 0 && AbstractC93734aB.A0r(immutableList, 0).A0R == C5VO.A0I && (mediaResource = externalMediaGraphQLResult.A01) != null && "image/gif".equals(mediaResource.A0y)) {
            z = true;
        }
        if (!(this.A00 == 1 && z) && AbstractC93734aB.A0r(externalMediaGraphQLResult.A03, 0).A0R == C5VO.A0I) {
            ImmutableList immutableList2 = externalMediaGraphQLResult.A03;
            MediaResource mediaResourceA0r3 = AbstractC93734aB.A0r(immutableList2, 0);
            contentSearchResultItemView.A02.setVisibility(4);
            AbstractC36441HSw.A0R(contentSearchResultItemView.A05, contentSearchResultItemView, 0);
            RichVideoPlayer richVideoPlayer = contentSearchResultItemView.A05;
            richVideoPlayer.A0J();
            C45V c45v = new C45V();
            Uri uri2 = mediaResourceA0r3.A0G;
            c45v.A03 = uri2;
            c45v.A04 = C4DM.A05;
            VideoDataSource videoDataSource = new VideoDataSource(c45v);
            C6J1 c6j1 = new C6J1();
            c6j1.A0Z = videoDataSource;
            c6j1.A27 = true;
            c6j1.A0v = true;
            c6j1.A1D = true;
            AbstractC36439HSu.A1T(c6j1, uri2);
            VideoPlayerParams videoPlayerParams = new VideoPlayerParams(c6j1);
            float f2 = mediaResourceA0r3.A04;
            int height = mediaResourceA0r3.A00;
            float f3 = height;
            C6J8 c6j8A0k = AbstractC36436HSr.A0k(fbUserSession, videoPlayerParams);
            c6j8A0k.A00 = f2 / f3;
            c6j8A0k.A02(A0Y);
            if (immutableList2.size() > 1 && (mediaResourceA0r = AbstractC93734aB.A0r(immutableList2, 1)) != null && (uri = mediaResourceA0r.A0G) != null) {
                c6j8A0k.A04(C2CD.A00(uri), "CoverImageParamsKey");
            }
            C6J9 c6j9A01 = c6j8A0k.A01();
            AbstractC272018e.A05(115587);
            int dimensionPixelOffset = AbstractC36437HSs.A0S(contentSearchResultItemView).getDimensionPixelOffset(C41576Jjs.A00() ? C01882._name_removed__res_0x7f19002a : 2132344937);
            float f4 = 1.0f;
            if (height != 0) {
                if (contentSearchResultItemView.getHeight() > 0) {
                    fA05 = AbstractC36435HSq.A05(contentSearchResultItemView);
                } else if (dimensionPixelOffset > 0) {
                    fA05 = dimensionPixelOffset;
                }
                f4 = fA05 / f3;
            }
            float f5 = f2 * f4;
            if (this.A00 == 1) {
                i2 = (int) f5;
            } else {
                if (contentSearchResultItemView.getHeight() != 0) {
                    i2 = (int) f5;
                    height = contentSearchResultItemView.getHeight();
                }
                richVideoPlayer.setMinimumWidth((int) f5);
                richVideoPlayer.A07 = new C39107Igf(contentSearchResultItemView, this);
                richVideoPlayer.A0P(c6j9A01);
                richVideoPlayer.A0K(C6I3.A0B);
                richVideoPlayer.ChJ(EnumC105054wK.A09);
                C5VS c5vs = new C5VS();
                c5vs.A08(mediaResourceA0r3);
                c5vs.A0S = externalMediaGraphQLResult.A01;
                MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vs);
                contentSearchResultItemView.setTag(mediaResourceA0p);
                contentSearchResultItemView.A0U(mediaResourceA0p);
            }
            contentSearchResultItemView.setLayoutParams(new RelativeLayout.LayoutParams(i2, height));
            richVideoPlayer.setMinimumWidth((int) f5);
            richVideoPlayer.A07 = new C39107Igf(contentSearchResultItemView, this);
            richVideoPlayer.A0P(c6j9A01);
            richVideoPlayer.A0K(C6I3.A0B);
            richVideoPlayer.ChJ(EnumC105054wK.A09);
            C5VS c5vs2 = new C5VS();
            c5vs2.A08(mediaResourceA0r3);
            c5vs2.A0S = externalMediaGraphQLResult.A01;
            MediaResource mediaResourceA0p2 = AbstractC93734aB.A0p(c5vs2);
            contentSearchResultItemView.setTag(mediaResourceA0p2);
            contentSearchResultItemView.A0U(mediaResourceA0p2);
        } else {
            ImmutableList immutableList3 = externalMediaGraphQLResult.A03;
            if (immutableList3.get(0) == 0 || AbstractC93734aB.A0r(immutableList3, 0).A0R != C5VO.A06 || !"video/mp4".equals(AbstractC93734aB.A0r(immutableList3, 0).A0y)) {
                contentSearchResultItemView.A02.setVisibility(0);
                AbstractC36441HSw.A0R(contentSearchResultItemView.A05, contentSearchResultItemView, 4);
                ImageViewWithAspectRatio imageViewWithAspectRatio = contentSearchResultItemView.A02;
                Integer num2 = this.A0E;
                if (num2 == null) {
                    callerContext = A0Y;
                    C37868HzG c37868HzG = new C37868HzG(contentSearchResultItemView, this);
                    mediaResourceA0r2 = !z ? externalMediaGraphQLResult.A01 : AbstractC93734aB.A0r(externalMediaGraphQLResult.A03, 0);
                    if (mediaResourceA0r2 != null) {
                        imageViewWithAspectRatio.A00(this.A0B != EnumC39902Iwl.GIF_STICKER_FROM_GIPHY ? mediaResourceA0r2.A04 / mediaResourceA0r2.A00 : 1.0f);
                        int itemViewType = getItemViewType(i);
                        if (itemViewType == 0) {
                            Sticker sticker2 = externalMediaGraphQLResult.A00;
                            if (sticker2 != null) {
                                C82W c82w = new C82W(null, null, null, 255, 0, false, false, true, false, false);
                                if (this.A0V.booleanValue()) {
                                    C2CD[] c2cdArrA08 = ((C143076mW) this.A0Q.get()).A06(fbUserSession, sticker2, c82w);
                                    if (c2cdArrA08.length <= 0) {
                                        c2cdArrA08 = ((C143076mW) this.A0Q.get()).A08(sticker2);
                                    }
                                    if (c2cdArrA08.length > 0) {
                                        AbstractC1286864n.A03(imageViewWithAspectRatio, new AnonymousClass547(c37868HzG), this.A06, C53Y.A00(c2cdArrA08), callerContext);
                                        contentSearchResultItemView.setTag(sticker2);
                                        contentSearchResultItemView.setContentDescription(((C125385vH) this.A0P.get()).A00(Integer.valueOf(i + 1), AbstractC36437HSs.A0y(this.A0F), sticker2.A0E));
                                        C40685JOc c40685JOc = this.A0A;
                                        if (c40685JOc != null && (c40683JOa = c40685JOc.A00.A04) != null && (interfaceC44342Kv3 = (c42018Jtu = (C42018Jtu) c40683JOa.A00.A00).A0B) != null) {
                                            interfaceC44342Kv3.CWr(sticker2, c42018Jtu.A0D, c42018Jtu.A0K, i);
                                        }
                                    } else {
                                        contentSearchResultItemView.A06.A04();
                                    }
                                }
                            }
                        } else {
                            if (itemViewType != 1) {
                                throw AnonymousClass001.A0P("Binding a view that is not a sticker or a media resource");
                            }
                            MediaResource mediaResourceA0p3 = externalMediaGraphQLResult.A01;
                            if (z) {
                                Preconditions.checkNotNull(mediaResourceA0p3);
                                C5VS c5vs3 = new C5VS();
                                c5vs3.A08(AbstractC93734aB.A0r(externalMediaGraphQLResult.A03, 0));
                                c5vs3.A0S = mediaResourceA0p3;
                                mediaResourceA0p3 = AbstractC93734aB.A0p(c5vs3);
                            }
                            C53G c53g = new C53G(this.A06);
                            C2CA c2ca = new C2CA();
                            c2ca.A08 = true;
                            ((HTF) c53g).A06 = new C2C8(c2ca);
                            if (C18N.A1X(C1CO.A03(), 72343097697248826L)) {
                                ((HTF) c53g).A02 = new C27803D5d(C18N.A08(C1CO.A03(), 72624572674016929L), null, false);
                            }
                            AbstractC1286864n.A03(imageViewWithAspectRatio, new AnonymousClass547(c37868HzG), AbstractC22352AkD.A0G(c53g), AbstractC36436HSr.A0T(mediaResourceA0r2.A0G), callerContext);
                            contentSearchResultItemView.setTag(mediaResourceA0p3);
                            ImmutableList immutableList4 = externalMediaGraphQLResult.A03;
                            if (AbstractC93734aB.A0r(immutableList4, 0).A0i != null) {
                                contentSearchResultItemView.setContentDescription(AbstractC93734aB.A0r(immutableList4, 0).A0i);
                            }
                            contentSearchResultItemView.A0U(mediaResourceA0p3);
                            C40685JOc c40685JOc2 = this.A0A;
                            if (c40685JOc2 != null) {
                                this.A0F.get(i);
                                C40683JOa c40683JOa2 = c40685JOc2.A00.A04;
                                if (c40683JOa2 != null) {
                                    C42018Jtu c42018Jtu2 = (C42018Jtu) c40683JOa2.A00.A00;
                                    if (i >= c42018Jtu2.A01 - 1) {
                                        String str = c42018Jtu2.A0M;
                                        if (str.equals("FB_STORIES_REPLY_INTERFACE")) {
                                            c4a5A03 = C1CO.A03();
                                            j = 72343097696855606L;
                                        } else if (str.equals("FB_COMMENT_INTERFACE")) {
                                            c4a5A03 = C1CO.A03();
                                            j = 72343097694496290L;
                                        } else {
                                            zA1X = false;
                                            if (AbstractC36437HSs.A1b(zA1X)) {
                                                C42018Jtu.A05(c42018Jtu2, false, true);
                                            }
                                        }
                                        zA1X = C18N.A1X(c4a5A03, j);
                                        if (AbstractC36437HSs.A1b(zA1X)) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    int iIntValue = num2.intValue();
                    if (iIntValue == 0) {
                        callerContext = A0Z;
                    } else if (iIntValue == 2) {
                        callerContext = A0a;
                    }
                    C37868HzG c37868HzG2 = new C37868HzG(contentSearchResultItemView, this);
                    if (!z) {
                    }
                    if (mediaResourceA0r2 != null) {
                    }
                }
            }
        }
        contentSearchResultItemView.A00.setVisibility(8);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        Resources resources;
        int i2;
        LayoutInflater layoutInflater = this.A0H;
        int i3 = this.A00;
        int i4 = C01932._name_removed__res_0x7f1e014e;
        if (i3 == 1) {
            i4 = C01932._name_removed__res_0x7f1e024f;
        }
        ContentSearchResultItemView contentSearchResultItemView = (ContentSearchResultItemView) layoutInflater.inflate(i4, viewGroup, false);
        AbstractC93744aC.A17(contentSearchResultItemView.getContext());
        RichVideoPlayer richVideoPlayer = contentSearchResultItemView.A05;
        richVideoPlayer.A0R(new VideoPlugin(richVideoPlayer.getContext()));
        RichVideoPlayer richVideoPlayer2 = contentSearchResultItemView.A05;
        richVideoPlayer2.A0R(new LoadingSpinnerPlugin(richVideoPlayer2.getContext()));
        contentSearchResultItemView.A05.D1c(EnumC105054wK.A09, true);
        contentSearchResultItemView.A05.setKeepScreenOn(false);
        contentSearchResultItemView.A05.setBackgroundResource(C01872._name_removed__res_0x7f1800de);
        contentSearchResultItemView.A05.A0O(PlayerOrigin.A0H);
        contentSearchResultItemView.A05.A0U(true);
        contentSearchResultItemView.A04 = this.A0T;
        AbstractC165617oR.A11(contentSearchResultItemView.A05, this.A02);
        contentSearchResultItemView.A07 = true;
        if (i == 0) {
            resources = this.A0G.getResources();
            i2 = 2132033432;
        } else {
            if (i != 1) {
                if (i != 3) {
                    throw AnonymousClass001.A0P("Illegal view item type, not media or sticker");
                }
                return new C37571Ht5(contentSearchResultItemView);
            }
            resources = this.A0G.getResources();
            i2 = 2132023236;
        }
        AbstractC36436HSr.A13(resources, contentSearchResultItemView, i2);
        AbstractC36435HSq.A1S(contentSearchResultItemView);
        return new C37571Ht5(contentSearchResultItemView);
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A0F.size();
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        int iOrdinal = ((ExternalMediaGraphQLResult) this.A0F.get(i)).A02.ordinal();
        int i2 = 1;
        if (iOrdinal == 0) {
            return 0;
        }
        if (iOrdinal != 1) {
            i2 = 3;
            if (iOrdinal != 2) {
                throw AnonymousClass001.A0P("Illegal view item type, not media or sticker");
            }
        }
        return i2;
    }
}
