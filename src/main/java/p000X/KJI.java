package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.ContextThemeWrapper;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.fbavatar.sticker.fetch.MsgrAvatarStickerDataSource;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.composer.ColorAdjustmentGLSurfaceView;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.messaging.photos.editing.layer.TextLayer;
import com.facebook.messaging.photos.editing.photolayer.PhotoLayer;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.externalmedia.ExternalMediaGraphQLResult;
import com.facebook.stickers.generatedstickers.search.GeneratedStickerSearchFragment;
import com.facebook.stickers.keyboardls.stickergrid.StickerGridView;
import com.facebook.stickers.model.Sticker;
import com.facebook.user.model.User;
import com.facebook.widget.FbSwipeRefreshLayout;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KJI implements C4LW {

    /* renamed from: $t */
    public final int f2442$t;
    public final Object A00;
    public final Object A01;

    public KJI(Object obj, Object obj2, int i) {
        this.f2442$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) throws Resources.NotFoundException {
        String str;
        String str2;
        AbstractC62992t9 abstractC62992t9;
        int iA0U;
        StickerGridView stickerGridView;
        switch (this.f2442$t) {
            case 0:
                str = "BugReporterMediaAttachmentHelpers";
                str2 = "Unexpected exception when adding image";
                C18960nH.A0Q(str, th, str2);
                break;
            case 1:
                str = "BugReporterMediaAttachmentHelpers";
                str2 = "Unexpected exception when adding video";
                C18960nH.A0Q(str, th, str2);
                break;
            case 3:
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(th.getMessage());
                C18960nH.A0E("ContactpointConsentsPrefetchConditionalWorker", AnonymousClass001.A0b(th.getStackTrace(), sbA0k));
                ((C35261ff) ((K55) this.A00).A03.get()).A00(StringLocaleUtil.A00("%s.FAILURE", "tnc_sim_api_enforcement_v3.graphql"));
                break;
            case 4:
                C40810JTl c40810JTl = (C40810JTl) this.A00;
                MediaResource mediaResource = (MediaResource) this.A01;
                KD4.A01(c40810JTl.A01, c40810JTl.A02, c40810JTl.A04, mediaResource, c40810JTl.A00, c40810JTl.A05);
                break;
            case 6:
                str = C42349K4c.__redex_internal_original_name;
                str2 = "Unable to save file";
                C18960nH.A0Q(str, th, str2);
                break;
            case 7:
                C18960nH.A0H(C42349K4c.__redex_internal_original_name, "Failed to retrieve bitmap from uri", th);
                C42349K4c.A0H(((C41975Jt3) this.A00).A00, 2132027182);
                break;
            case 8:
                C42579KCz c42579KCz = (C42579KCz) this.A01;
                FbUserSession fbUserSession = c42579KCz.A02;
                EffectItem effectItem = (EffectItem) this.A00;
                C42579KCz.A00(c42579KCz).setVisibility(0);
                ((IYt) AbstractC29061Hl.A04(c42579KCz.A00, fbUserSession, 114903)).A07(null, new KCY(c42579KCz, 0), effectItem, false);
                break;
            case 9:
                KD9.A06((KD9) this.A01);
                C2D2.A04((C2D2) this.A00);
                break;
            case 10:
                KD9.A06((KD9) this.A01);
                break;
            case 11:
                C18960nH.A06(C40446JEp.class, "Native Templates fetch failed", th);
                C37779HxK c37779HxK = (C37779HxK) this.A00;
                FbSwipeRefreshLayout fbSwipeRefreshLayout = c37779HxK.A09;
                if (fbSwipeRefreshLayout != null) {
                    fbSwipeRefreshLayout.A08(false);
                }
                AbstractC93754aD.A17(c37779HxK.A04);
                AbstractC36438HSt.A1A(c37779HxK.A01);
                C0M4 c0m4 = c37779HxK.A0G;
                ((C40905JXi) c0m4.get()).A00(c37779HxK.A0A, "NETWORK_END");
                ((C40905JXi) c0m4.get()).A01(c37779HxK.A0A, (short) 97);
                break;
            case 12:
                abstractC62992t9 = ((C38959Id3) this.A00).A00;
                abstractC62992t9.setException(th);
                break;
            case 14:
                C18960nH.A0N("frx", "fetchNTFRXUniversalFeedback Failure: %s", th.getMessage());
                break;
            case 15:
                abstractC62992t9 = (AbstractC62992t9) this.A01;
                abstractC62992t9.setException(th);
                break;
            case 16:
                C24750yX.A0G(th, 0);
                C18960nH.A0R("GeneratedStickerSearchFragment", th, "Fetching user generated animated sticker failed");
                GeneratedStickerSearchFragment generatedStickerSearchFragment = (GeneratedStickerSearchFragment) this.A01;
                StickerGridView stickerGridView2 = generatedStickerSearchFragment.A0B;
                if (stickerGridView2 != null && (iA0U = stickerGridView2.A0U(((Sticker) this.A00).A0D)) >= 0 && (stickerGridView = generatedStickerSearchFragment.A0B) != null) {
                    stickerGridView.A0Z(iA0U, false);
                    break;
                }
                break;
            case 18:
                ((J8U) this.A01).A00();
                break;
            case 19:
                JS5 js5 = (JS5) this.A01;
                C42018Jtu c42018Jtu = js5.A00;
                c42018Jtu.A0N = AbstractC93734aB.A1C(null);
                C42018Jtu.A04(c42018Jtu, js5.A02);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws Resources.NotFoundException {
        List listA0t;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        String strA0m;
        String strA0m2;
        HT4 ht4A0J3;
        String strA0m3;
        String strA0n;
        String strA0n2;
        Uri uriFromFile;
        Object obj2;
        HT4 ht4A0J4;
        C124755u4 c124755u4A0r;
        C35261ff c35261ff;
        Object[] objArr;
        String str;
        Object obj3;
        C1CI c1ci;
        Runnable runnable;
        HT4 ht4A0J5;
        HT4 ht4A0J6;
        switch (this.f2442$t) {
            case 0:
                if (obj == null) {
                    C18960nH.A0E("BugReporterMediaAttachmentHelpers", "Received null attachment in getAddImageFuture");
                    return;
                }
                C48677NGu c48677NGu = (C48677NGu) this.A01;
                listA0t = c48677NGu.A0w;
                if (listA0t == null) {
                    listA0t = AnonymousClass001.A0t();
                    c48677NGu.A0w = listA0t;
                    break;
                }
                break;
            case 1:
                if (obj == null) {
                    return;
                }
                C48677NGu c48677NGu2 = (C48677NGu) this.A01;
                listA0t = c48677NGu2.A0z;
                if (listA0t == null) {
                    listA0t = AnonymousClass001.A0t();
                    c48677NGu2.A0z = listA0t;
                    break;
                }
                break;
            case 2:
                HT4 ht4 = (HT4) obj;
                C26734Cih c26734Cih = (C26734Cih) C273418w.A0D(((MsgrAvatarStickerDataSource) this.A01).A01);
                if (ht4 == null || (ht4A0J = C18N.A0J(ht4, C30693EaS.class, 761673657, -725787477)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, C30692EaR.class, -1718548393, 1851227767)) == null) {
                    return;
                }
                C273418w.A0G(c26734Cih.A00);
                C58462jc c58462jc = (C58462jc) AbstractC165607oQ.A0H(ht4A0J2, C58462jc.class, -1771191971, -993756025);
                if (c58462jc == null || (strA0m = c58462jc.A0m()) == null) {
                    return;
                }
                C58462jc c58462jcA14 = c58462jc.A14();
                boolean booleanValue = c58462jc.getBooleanValue(-1509651435);
                HT4 ht4A0J7 = C18N.A0J(c58462jc, C58462jc.class, 1520220565, 1818314854);
                String strA0m4 = ht4A0J7 != null ? ht4A0J7.A0m() : null;
                int intValue = c58462jc.getIntValue(-1485301112);
                C22641Ap3 c22641Ap3 = null;
                if (c58462jcA14 != null && (strA0m2 = c58462jcA14.A0m()) != null && (ht4A0J3 = C18N.A0J(c58462jcA14, C58462jc.class, -1599248542, -322879063)) != null && (strA0m3 = ht4A0J3.A0m()) != null) {
                    String strA0l = ht4A0J3.A0l();
                    if (strA0l == null) {
                        strA0l = "";
                    }
                    HT4 ht4A0J8 = C18N.A0J(c58462jcA14, C58462jc.class, 2074606664, 517378);
                    Uri uriA00 = (ht4A0J8 == null || (strA0n2 = ht4A0J8.A0n()) == null) ? null : AbstractC22676Apc.A00(strA0n2);
                    HT4 ht4A0J9 = C18N.A0J(c58462jcA14, C58462jc.class, -1421463617, 1021618906);
                    Uri uriA002 = (ht4A0J9 == null || (strA0n = ht4A0J9.A0n()) == null) ? null : AbstractC22676Apc.A00(strA0n);
                    List listA0Z = ht4A0J3.A0Z(-2031017509);
                    if (listA0Z == null) {
                        listA0Z = C17700kr.A00;
                    }
                    String strA0t = ht4A0J3.A0t(1746464963);
                    String str2 = strA0t != null ? strA0t : "";
                    if (uriA00 != null) {
                        C46118Lqn c46118Lqn = new C46118Lqn(strA0m3, strA0l, str2, listA0Z);
                        JKm jKm = new JKm();
                        jKm.A00 = null;
                        c22641Ap3 = new C22641Ap3(uriA00, uriA002, null, jKm, c46118Lqn, strA0m2, strA0m4, intValue, booleanValue);
                    } else if (uriA002 != null) {
                        uriA00 = uriA002;
                        C46118Lqn c46118Lqn2 = new C46118Lqn(strA0m3, strA0l, str2, listA0Z);
                        JKm jKm2 = new JKm();
                        jKm2.A00 = null;
                        c22641Ap3 = new C22641Ap3(uriA00, uriA002, null, jKm2, c46118Lqn2, strA0m2, strA0m4, intValue, booleanValue);
                    }
                }
                C36550HYd c36550HYd = new C36550HYd(c22641Ap3, strA0m);
                C22641Ap3 c22641Ap32 = (C22641Ap3) c36550HYd.A01;
                if (c22641Ap32 != null) {
                    String str3 = c36550HYd.A02;
                    TreeJNI treeJNIA0L = ht4.A0L(761673657, C30693EaS.class, -725787477);
                    int intValue2 = treeJNIA0L != null ? treeJNIA0L.getIntValue(748182150) : 0;
                    C24750yX.A0G(str3, 1);
                    J46 j46 = new J46();
                    j46.A02 = str3;
                    j46.A01 = c22641Ap32;
                    j46.A00 = intValue2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    JTG jtg = (JTG) C273418w.A0D(((C40598JKp) this.A00).A00.A06);
                    HashSet hashSet = jtg.A04;
                    synchronized (hashSet) {
                        if (!jtg.A01) {
                            jtg.A01 = true;
                            jtg.A02.postDelayed(jtg.A03, 400L);
                        }
                        hashSet.add(j46);
                    }
                    return;
                }
                return;
            case 3:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null || (obj3 = abstractC1519679d.A03) == null) {
                    c35261ff = (C35261ff) ((K55) this.A00).A03.get();
                    objArr = new Object[]{"tnc_sim_api_enforcement_v3.graphql"};
                    str = "%s.NULL";
                } else {
                    K55 k55 = (K55) this.A00;
                    C0M4 c0m4 = k55.A01;
                    C48c c48cA0A = C273418w.A0A(((C48656NEv) c0m4.get()).A01);
                    C28051Cd c28051Cd = C48656NEv.A02;
                    c48cA0A.Cph(c28051Cd);
                    c48cA0A.commit();
                    Iterator it = ((List) obj3).iterator();
                    while (it.hasNext()) {
                        C58462jc c58462jcA0S = ECF.A0S(it);
                        String strA0t2 = c58462jcA0S.A0t(-1034364087);
                        if (strA0t2 != null) {
                            C4GG it2 = c58462jcA0S.A1K(-568245351, 1996806902).iterator();
                            while (it2.hasNext()) {
                                HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                                C48656NEv c48656NEv = (C48656NEv) c0m4.get();
                                String strValueOf = String.valueOf(ht4A0V.A0v(GraphQLStringDefUtil.A00(), "GraphQLContactpointPurpose", -220463842));
                                boolean booleanValue2 = ht4A0V.getBooleanValue(-435737031);
                                C24750yX.A0G(strA0t2, 0);
                                C24750yX.A0G(strValueOf, 1);
                                C28051Cd c28051CdA0K = C18O.A0K(c28051Cd.A06(AbstractC10760Rg.A0M(String.valueOf(strA0t2.hashCode()), '/')), strValueOf);
                                C18P.A14(c48656NEv.A01.A00, c28051CdA0K, booleanValue2);
                                StringLocaleUtil.A00("%s: %s", AbstractC36436HSr.A1b(c28051CdA0K, booleanValue2));
                            }
                        }
                    }
                    c35261ff = (C35261ff) k55.A03.get();
                    objArr = new Object[]{"tnc_sim_api_enforcement_v3.graphql"};
                    str = "%s.SUCCESS";
                }
                c35261ff.A00(StringLocaleUtil.A00(str, objArr));
                return;
            case 4:
                MediaResource mediaResource = (MediaResource) obj;
                C40810JTl c40810JTl = (C40810JTl) this.A00;
                if (mediaResource == null) {
                    throw AnonymousClass001.A0O();
                }
                KD4.A01(c40810JTl.A01, c40810JTl.A02, c40810JTl.A04, mediaResource, c40810JTl.A00, c40810JTl.A05);
                return;
            case 5:
                C42041JuR c42041JuR = (C42041JuR) this.A00;
                C4GG it3 = ((ImmutableCollection) this.A01).iterator();
                while (it3.hasNext()) {
                    Layer layerA0w = AbstractC36435HSq.A0w(it3);
                    layerA0w.A0F = true;
                    if (layerA0w instanceof TextLayer) {
                        C42041JuR.A0F(c42041JuR, (TextLayer) layerA0w);
                    } else if (layerA0w instanceof PhotoLayer) {
                        PhotoLayer photoLayer = (PhotoLayer) layerA0w;
                        c42041JuR.A09 = photoLayer.A07;
                        c42041JuR.A08 = photoLayer.A04;
                        c42041JuR.A04 = ((Layer) photoLayer).A02;
                        c42041JuR.A02 = photoLayer.A02;
                        c42041JuR.A03 = photoLayer.A03;
                        c42041JuR.A01 = photoLayer.A01;
                        c42041JuR.A00 = photoLayer.A00;
                        c42041JuR.A07 = photoLayer.A05;
                        photoLayer.A03(true);
                        c42041JuR.A0n.A05(photoLayer);
                    }
                }
                c42041JuR.A10 = true;
                return;
            case 6:
                File file = (File) obj;
                if (file == null || (uriFromFile = Uri.fromFile(file)) == null) {
                    return;
                }
                C42349K4c c42349K4c = (C42349K4c) this.A00;
                CallerContext callerContext = C42349K4c.A1j;
                c42349K4c.A1L.D2o(uriFromFile, null, EnumC131556Ha.A04, C5VV.A04, C0RG.A01, ((MediaResource) this.A01).A0w, C6HJ.IMAGINE.toString(), 6);
                return;
            case 7:
                C2D2 c2d2 = (C2D2) obj;
                if (c2d2 != null) {
                    final Bitmap bitmapA0D = AbstractC22353AkE.A0D(c2d2);
                    C42349K4c c42349K4c2 = ((C41975Jt3) this.A00).A00;
                    CallerContext callerContext2 = C42349K4c.A1j;
                    c1ci = (C1CI) c42349K4c2.A0A.get();
                    final Uri uri = (Uri) this.A01;
                    runnable = new Runnable() { // from class: X.KWY
                        public static final String __redex_internal_original_name = "MontageComposerController$CanvasControllerDelegate$2$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            KJI kji = this;
                            Uri uri2 = uri;
                            Bitmap bitmap = bitmapA0D;
                            C41975Jt3 c41975Jt3 = (C41975Jt3) kji.A00;
                            C42349K4c c42349K4c3 = c41975Jt3.A00;
                            CallerContext callerContext3 = C42349K4c.A1j;
                            J7F j7f = c42349K4c3.A15;
                            if (j7f != null) {
                                C43961wV c43961wV = j7f.A02;
                                if (c43961wV != null) {
                                    c43961wV.A04();
                                }
                                ColorAdjustmentGLSurfaceView colorAdjustmentGLSurfaceView = j7f.A01;
                                if (colorAdjustmentGLSurfaceView != null) {
                                    C42117Jvk c42117Jvk = colorAdjustmentGLSurfaceView.A00;
                                    c42117Jvk.A0F = true;
                                    c42117Jvk.A0A = bitmap;
                                    c42117Jvk.A0I = true;
                                    colorAdjustmentGLSurfaceView.requestRender();
                                    j7f.A00 = uri2;
                                }
                                c41975Jt3.A04();
                                c41975Jt3.A03();
                            }
                        }
                    };
                } else {
                    C42349K4c c42349K4c3 = ((C41975Jt3) this.A00).A00;
                    CallerContext callerContext3 = C42349K4c.A1j;
                    c1ci = (C1CI) c42349K4c3.A0A.get();
                    runnable = new Runnable() { // from class: X.KRl
                        public static final String __redex_internal_original_name = "MontageComposerController$CanvasControllerDelegate$2$$ExternalSyntheticLambda1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C42349K4c c42349K4c4 = ((C41975Jt3) this.A00.A00).A00;
                            CallerContext callerContext4 = C42349K4c.A1j;
                            c42349K4c4.A11.A0h();
                            AbstractC165607oQ.A1D(c42349K4c4.A01, 2132027182, 0);
                            J7F j7f = c42349K4c4.A15;
                            if (j7f != null) {
                                j7f.A00();
                            }
                        }
                    };
                }
                c1ci.A04(runnable);
                return;
            case 8:
                C42579KCz c42579KCz = (C42579KCz) this.A01;
                FbUserSession fbUserSession = c42579KCz.A02;
                EffectItem effectItem = (EffectItem) this.A00;
                if (AbstractC22359AkK.A1Y(obj)) {
                    C42579KCz.A01(c42579KCz, effectItem);
                    return;
                } else {
                    C42579KCz.A00(c42579KCz).setVisibility(0);
                    ((IYt) AbstractC29061Hl.A04(c42579KCz.A00, fbUserSession, 114903)).A07(null, new KCY(c42579KCz, 0), effectItem, false);
                    return;
                }
            case 9:
                JSW jsw = (JSW) obj;
                KD9 kd9 = (KD9) this.A01;
                if (jsw != null) {
                    int[] iArr = {jsw.A03, jsw.A00};
                    kd9.A0a = iArr;
                    KD9.A07(kd9, iArr);
                    int[] iArr2 = kd9.A0a;
                    if (iArr2 != null) {
                        MontageBackgroundColor montageBackgroundColor = new MontageBackgroundColor();
                        montageBackgroundColor.A01 = iArr2;
                        kd9.A0O = montageBackgroundColor;
                    }
                } else {
                    KD9.A06(kd9);
                }
                C2D2.A04((C2D2) this.A00);
                return;
            case 10:
                KD9.A05((FbUserSession) this.A00, (C2D2) obj, null, (KD9) this.A01);
                return;
            case 11:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                try {
                    C37779HxK c37779HxK = (C37779HxK) this.A00;
                    C38020I4n c38020I4n = (C38020I4n) ((C58462jc) abstractC1519679d2.A03).A0L(-1133645669, C38020I4n.class, -1473048845);
                    ((C40905JXi) c37779HxK.A0G.get()).A00(c37779HxK.A0A, "NETWORK_END");
                    FbSwipeRefreshLayout fbSwipeRefreshLayout = c37779HxK.A09;
                    if (fbSwipeRefreshLayout != null) {
                        fbSwipeRefreshLayout.A08(false);
                    }
                    String strA0t3 = c38020I4n.A0t(-355635908);
                    String strA0t4 = c38020I4n.A0t(-135387835);
                    Map mapA04 = strA0t3 != null ? C42033JuD.A04(strA0t3) : null;
                    if (strA0t4 != null) {
                        HashMap mapA0w = AnonymousClass001.A0w();
                        if (mapA04 != null) {
                            mapA0w.putAll(mapA04);
                        }
                        mapA0w.put(AnonymousClass000.A00(227), C03T.A00(c37779HxK.getClass()));
                        C0M4 c0m42 = c37779HxK.A0F;
                        c0m42.get();
                        mapA0w.put(C18M.A00(397), C18O.A0Y(c37779HxK));
                        ((C1SJ) c0m42.get()).A0G(strA0t4, mapA0w, true);
                    }
                    if (c37779HxK.mView == null) {
                        c37779HxK.A05 = c38020I4n;
                        return;
                    }
                    boolean booleanValue3 = c38020I4n.getBooleanValue(1078875422);
                    FragmentActivity activity = c37779HxK.getActivity();
                    if (activity != null) {
                        activity.setRequestedOrientation(booleanValue3 ? 5 : -1);
                    } else {
                        ((KER) c37779HxK.A0E.get()).BQM(AnonymousClass001.A0P("Unable to alter disable-rotation state- activity was null."), C37779HxK.__redex_internal_original_name);
                    }
                    ImmutableList immutableListA0c = c38020I4n.A0c(3552126, C58462jc.class, -1765679730);
                    if (immutableListA0c.isEmpty()) {
                        if (C18N.A0K(c38020I4n, 1463800466, 1432255612) != null) {
                            C37779HxK.A02(c37779HxK.A03, c37779HxK);
                            c37779HxK.A06.A1X(c38020I4n);
                            return;
                        } else {
                            C37779HxK.A02(c37779HxK.A00, c37779HxK);
                            c37779HxK.A07.A1X(c38020I4n);
                            return;
                        }
                    }
                    C37779HxK.A02(c37779HxK.A02, c37779HxK);
                    C37766Hx6 c37766Hx6 = c37779HxK.A08;
                    int intValue3 = c38020I4n.getIntValue(706288721);
                    int iA0I = c37766Hx6.A00.A0I();
                    C37440Hqh c37440Hqh = c37766Hx6.A03;
                    for (int i = 0; i < c37440Hqh.A02.size(); i++) {
                        Reference reference = (Reference) c37440Hqh.A00.get(i);
                        if (reference != null && reference.get() != null) {
                            ((C37777HxI) reference.get()).A1X(((C58462jc) immutableListA0c.get(i)).A1A());
                        }
                    }
                    c37440Hqh.A02 = immutableListA0c;
                    c37440Hqh.A06();
                    c37766Hx6.A02.A05();
                    c37766Hx6.A05 = immutableListA0c;
                    if (c37766Hx6.A06) {
                        intValue3 = iA0I;
                    } else {
                        c37766Hx6.A06 = true;
                    }
                    c37766Hx6.A00.A0M(intValue3);
                    C37766Hx6.A01(c37766Hx6, immutableListA0c);
                    return;
                } catch (Exception e) {
                    ((InterfaceC44309KuU) this.A01).BQM(e, "NativeTemplatesShellDataFetcher");
                    return;
                }
            case 12:
                C38959Id3 c38959Id3 = (C38959Id3) this.A00;
                Boolean boolValueOf = Boolean.valueOf(((User) C18N.A0p((ImmutableList) obj)).A1n);
                c38959Id3.A01 = boolValueOf;
                C38959Id3.A00(c38959Id3, boolValueOf);
                return;
            case 13:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                C24750yX.A0G(abstractC1519679d3, 0);
                HT4 ht42 = (HT4) abstractC1519679d3.A03;
                C124755u4 c124755u4A0g = null;
                if (ht42 != null) {
                    HT4 ht4A0J10 = C18N.A0J(ht42, I70.class, 205183215, 982237369);
                    C124755u4 c124755u4A0g2 = (ht4A0J10 == null || (ht4A0J6 = C18N.A0J(ht4A0J10, C38083I6y.class, -1332085432, 880682162)) == null) ? null : AbstractC36438HSt.A0g(ht4A0J6);
                    if (ht42.A0L(205183215, I70.class, 982237369) != null) {
                        C40340JAj c40340JAj = (C40340JAj) this.A01;
                        HT4 ht4A0J11 = C18N.A0J(ht42, I70.class, 205183215, 982237369);
                        if (ht4A0J11 != null && (ht4A0J5 = C18N.A0J(ht4A0J11, C38084I6z.class, 3226745, 416411958)) != null) {
                            c124755u4A0g = AbstractC36438HSt.A0g(ht4A0J5);
                        }
                        c40340JAj.A02 = c124755u4A0g;
                        if (c124755u4A0g2 != null) {
                            c40340JAj.A01 = c124755u4A0g2;
                        }
                    }
                }
                ((InterfaceC44330Kuq) this.A00).BwW();
                return;
            case 14:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) obj;
                if (abstractC1519679d4 == null || (obj2 = abstractC1519679d4.A03) == null || (ht4A0J4 = C18N.A0J((HT4) obj2, C58462jc.class, -809489093, -681362557)) == null || (c124755u4A0r = AbstractC36435HSq.A0r(ht4A0J4, -2041474690)) == null) {
                    return;
                }
                C40826JUd c40826JUd = (C40826JUd) this.A01;
                boolean booleanValue4 = ht4A0J4.getBooleanValue(1180545345);
                C41804Jnv c41804Jnv = new C41804Jnv(c40826JUd.A00);
                C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(c40826JUd.A00);
                LithoView lithoViewA0h = AbstractC36438HSt.A0h(C38393IJq.A06(c41681s6A0L, c124755u4A0r), c41681s6A0L);
                AbstractC36437HSs.A1J(lithoViewA0h, -1, -2);
                c41804Jnv.A0C(booleanValue4);
                c41804Jnv.A09(lithoViewA0h);
                c40826JUd.A03 = c41804Jnv.A00();
                ((AbstractC62972t5) c40826JUd.A0C.get()).A03(c40826JUd.A02, c40826JUd.A0B);
                Context contextA0R = c40826JUd.A00;
                if (!(contextA0R instanceof Activity)) {
                    if (!(contextA0R instanceof ContextThemeWrapper) || !(AbstractC36435HSq.A0R(contextA0R) instanceof Activity)) {
                        return;
                    } else {
                        contextA0R = AbstractC36435HSq.A0R(c40826JUd.A00);
                    }
                }
                Activity activity2 = (Activity) contextA0R;
                if (activity2 == null || activity2.isFinishing()) {
                    return;
                }
                c40826JUd.A03.show();
                return;
            case 15:
                ((AbstractC62992t9) this.A01).set(obj);
                return;
            case 16:
                BTP btp = (BTP) obj;
                if (btp != null) {
                    ImmutableList immutableList = (ImmutableList) btp.A01;
                    if (immutableList.size() > 0) {
                        GeneratedStickerSearchFragment generatedStickerSearchFragment = (GeneratedStickerSearchFragment) this.A01;
                        StickerGridView stickerGridView = generatedStickerSearchFragment.A0B;
                        if (stickerGridView == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        int iA0U = stickerGridView.A0U(((Sticker) this.A00).A0D);
                        if (iA0U >= 0) {
                            StickerGridView stickerGridView2 = generatedStickerSearchFragment.A0B;
                            if (stickerGridView2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            stickerGridView2.A0f((Sticker) immutableList.get(0), iA0U);
                            StickerGridView stickerGridView3 = generatedStickerSearchFragment.A0B;
                            if (stickerGridView3 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            stickerGridView3.A0Z(iA0U, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                ((StickerGridView) this.A01).A0h((ImmutableList) ((BTP) obj).A01, C0RG.A01);
                return;
            case 18:
                ((J8U) this.A01).A01(new JS7(JFR.A00((ImmutableList) ((BTP) obj).A01), ImmutableList.m410of(), null));
                return;
            default:
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C4GG it4 = ((C27201CqW) obj).A00.iterator();
                while (it4.hasNext()) {
                    InterfaceC30059E6w interfaceC30059E6w = (InterfaceC30059E6w) it4.next();
                    if (interfaceC30059E6w instanceof MessengerExternalMediaResource) {
                        MessengerExternalMediaResource messengerExternalMediaResource = (MessengerExternalMediaResource) interfaceC30059E6w;
                        arrayListA0t.add(new ExternalMediaGraphQLResult(null, messengerExternalMediaResource.A02, EnumC39774Iuh.A03, messengerExternalMediaResource.A03, messengerExternalMediaResource.A04, messengerExternalMediaResource.A06));
                    }
                }
                JS7 js7 = new JS7(ImmutableList.copyOf((Collection) arrayListA0t), ImmutableList.m410of(), null);
                JS5 js5 = (JS5) this.A01;
                C42018Jtu c42018Jtu = js5.A00;
                c42018Jtu.A0N = AbstractC93734aB.A1C(AbstractC36435HSq.A0e(js5.A01, js7));
                C42018Jtu.A03(c42018Jtu, js7, js5.A02, false);
                return;
        }
        listA0t.add(obj);
    }
}
