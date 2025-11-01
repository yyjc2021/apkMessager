package p000X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.database.SQLException;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.Pair;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.common.bitmaps.BitmapExtKt;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.composer.magicmod.fragment.MontageMagicModBackdropFragment;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.rapidreporting.model.DialogStateData;
import com.facebook.stickers.model.Sticker;
import com.facebook.user.model.UserKey;
import com.facebook.user.tiles.UserTileView;
import com.facebook.widget.RoundedCornersFrameLayout;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes8.dex */
public final class HXI implements C4LW {

    /* renamed from: $t */
    public final int f2147$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public HXI(Context context, FbUserSession fbUserSession, C42024Ju1 c42024Ju1, int i) {
        this.f2147$t = i;
        this.A00 = c42024Ju1;
        if (12 - i != 0) {
            this.A01 = context;
            this.A02 = fbUserSession;
        } else {
            this.A02 = fbUserSession;
            this.A01 = context;
        }
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f2147$t) {
            case 0:
                C39214IjK.A00((FbUserSession) this.A01, (C39214IjK) this.A02, C0RG.A00);
                C18960nH.A0E("GuidedActionController", "undo-negative-feedback-action-failure");
                break;
            case 1:
                C18960nH.A0H("SuggestedReplyConfigFetcher", "Failed to fetch suggested reply config", th);
                break;
            case 2:
                C24750yX.A0G(th, 0);
                break;
            case 3:
                C42349K4c c42349K4c = (C42349K4c) this.A00;
                C42349K4c.A0H(c42349K4c, 2132027207);
                c42349K4c.A1h = false;
                break;
            case 4:
                C42349K4c.A0H((C42349K4c) this.A00, 2132027206);
                break;
            case 5:
                C39199Iix c39199Iix = (C39199Iix) this.A01;
                C37523HsI c37523HsI = (C37523HsI) this.A00;
                c39199Iix.A07.setVisibility(AbstractC165627oS.A01(((C41690Jlr) c37523HsI.A04.get()).A01(c37523HsI.A01, (EffectItem) ((BaseItem) this.A02)) ? 1 : 0));
                break;
            case 6:
                ((C39199Iix) this.A01).A0V(EnumC39817IvO.A06);
                break;
            case 7:
                C40965JZu c40965JZu = (C40965JZu) this.A02;
                c40965JZu.A01();
                ((C41708JmD) c40965JZu.A05.get()).A01();
                break;
            case 8:
            case 9:
            default:
                ((C41800Jnn) this.A02).A07(C0RG.A00);
                break;
            case 10:
                C24750yX.A0G(th, 0);
                C273418w.A06(((HVS) this.A02).A00).softReport(HVS.A05, "Failed to read the client autoplay setting from the server.", th);
                break;
            case 11:
                C18960nH.A04(JUR.class, "Could not render Bloks Controller");
                break;
            case 12:
                JWM jwm = (JWM) ((C42024Ju1) this.A00).A0H.get();
                AbstractC93744aC.A0O(jwm.A01).flowEndFail(jwm.A00, "nt_fetch_failed", "");
                jwm.A00 = 0L;
                break;
            case 13:
                C18960nH.A0D(C42024Ju1.class, "Failed to show free to paid interstitial: %s", th.getMessage());
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:401:0x0410, code lost:
    
        if (r4 != false) goto L402;
     */
    /* JADX WARN: Removed duplicated region for block: B:330:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x04de  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Dialog dialog;
        Bitmap bitmapA0D;
        int i;
        int width;
        int height;
        float f;
        float f2;
        int i2;
        int i3;
        C78303kQ c78303kQA01;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        HT4 ht4;
        HVR hvr;
        String str;
        String str2;
        HT4 ht4A0J;
        C36798HdS c36798HdS;
        C36799HdT c36799HdTA0w;
        C36800HdU c36800HdUA0w;
        C36801HdV c36801HdVA0w;
        C36802HdW c36802HdWA0w;
        String strA0t;
        Object obj6;
        switch (this.f2147$t) {
            case 0:
                ((C39214IjK) this.A02).A0F((FbUserSession) this.A01);
                return;
            case 1:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null || (obj5 = abstractC1519679d.A03) == null) {
                    return;
                }
                C38107I7w c38107I7w = (C38107I7w) obj5;
                if (c38107I7w.A0w() == null || c38107I7w.A0w().A0L(-1615725874, I53.class, -1801123421) == null) {
                    return;
                }
                ((InterfaceC44266Ktn) this.A02).C5R(AbstractC22355AkG.A04(c38107I7w.A0w().A0L(-1615725874, I53.class, -1801123421).getIntValue(-683774460)), c38107I7w.A0w().A0L(-1615725874, I53.class, -1801123421).getBooleanValue(-109284052));
                return;
            case 2:
                Pair pair = (Pair) obj;
                C24750yX.A0G(pair, 0);
                TextView textView = (TextView) this.A00;
                textView.post(new KUZ(pair, textView));
                UserKey userKeyA00 = UserKey.A00((Long) pair.first);
                UserTileView userTileView = (UserTileView) this.A01;
                C51282Os c51282Os = ((C37757Hwx) this.A02).A03;
                if (c51282Os == null) {
                    C24750yX.A0O("userTileViewParamsFactory");
                    throw C0RU.createAndThrow();
                }
                userTileView.A03(c51282Os.A01(userKeyA00));
                return;
            case 3:
                C2D2 c2d2A01 = (C2D2) obj;
                if (c2d2A01 != null && c2d2A01.A0A() && (bitmapA0D = AbstractC22353AkE.A0D(c2d2A01)) != null) {
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A02);
                    boolean zAc4 = mobileConfigUnsafeContext.Ac4(36324170510062942L);
                    if (mobileConfigUnsafeContext.Ac4(36324170510325088L)) {
                        i = 1440;
                        if (zAc4) {
                        }
                        int i4 = BitmapExtKt.A00;
                        width = bitmapA0D.getWidth();
                        height = bitmapA0D.getHeight();
                        f = i;
                        f2 = width;
                        if (f > f2 || f <= height) {
                            if (width <= height) {
                                i2 = (int) f;
                                i3 = (int) ((height * f) / f2);
                            } else {
                                i2 = (int) ((f2 * f) / height);
                                i3 = (int) f;
                            }
                            c78303kQA01 = C8AF.A01(i2, i3);
                            if (c78303kQA01 != null) {
                                int i5 = c78303kQA01.A03;
                                int i6 = c78303kQA01.A02;
                                AbstractC11090Sv.A00(bitmapA0D);
                                bitmapA0D = Bitmap.createScaledBitmap(bitmapA0D, i5, i6, true);
                                C24750yX.A0C(bitmapA0D);
                            }
                        }
                        C42349K4c c42349K4c = (C42349K4c) this.A00;
                        CallerContext callerContext = C42349K4c.A1j;
                        BitmapUtil bitmapUtil = (BitmapUtil) c42349K4c.A0B.get();
                        C24750yX.A0G(bitmapA0D, 0);
                        c2d2A01 = C4KU.A01(bitmapA0D, BitmapUtil.A02(bitmapUtil));
                    }
                    i = 512;
                    int i42 = BitmapExtKt.A00;
                    width = bitmapA0D.getWidth();
                    height = bitmapA0D.getHeight();
                    f = i;
                    f2 = width;
                    if (f > f2) {
                        if (width <= height) {
                        }
                        c78303kQA01 = C8AF.A01(i2, i3);
                        if (c78303kQA01 != null) {
                        }
                        C42349K4c c42349K4c2 = (C42349K4c) this.A00;
                        CallerContext callerContext2 = C42349K4c.A1j;
                        BitmapUtil bitmapUtil2 = (BitmapUtil) c42349K4c2.A0B.get();
                        C24750yX.A0G(bitmapA0D, 0);
                        c2d2A01 = C4KU.A01(bitmapA0D, BitmapUtil.A02(bitmapUtil2));
                    }
                }
                C42349K4c c42349K4c3 = (C42349K4c) this.A00;
                C42349K4c.A04(((MediaResource) this.A01).A0G, c2d2A01, c42349K4c3);
                MontageComposerFragment montageComposerFragment = c42349K4c3.A1D;
                if (montageComposerFragment.isAdded()) {
                    C0X0 childFragmentManager = montageComposerFragment.getChildFragmentManager();
                    MontageMagicModBackdropFragment montageMagicModBackdropFragment = (MontageMagicModBackdropFragment) childFragmentManager.A0a("MontageMagicModBackdropFragment");
                    c42349K4c3.A1N = montageMagicModBackdropFragment;
                    if (montageMagicModBackdropFragment == null) {
                        C43228KbF c43228KbF = new C43228KbF(this, 3);
                        montageMagicModBackdropFragment = new MontageMagicModBackdropFragment();
                        montageMagicModBackdropFragment.A06 = c43228KbF;
                        c42349K4c3.A1N = montageMagicModBackdropFragment;
                    }
                    KDA kda = c42349K4c3.A1L;
                    C24750yX.A0G(kda, 0);
                    montageMagicModBackdropFragment.A02 = kda;
                    MontageMagicModBackdropFragment montageMagicModBackdropFragment2 = c42349K4c3.A1N;
                    montageMagicModBackdropFragment2.A00 = r8.A04 / r8.A00;
                    Integer num = C0RG.A01;
                    C24750yX.A0G(num, 0);
                    montageMagicModBackdropFragment2.A05 = num;
                    MontageMagicModBackdropFragment montageMagicModBackdropFragment3 = c42349K4c3.A1N;
                    if (!montageMagicModBackdropFragment3.isAdded() && ((dialog = montageMagicModBackdropFragment3.mDialog) == null || !dialog.isShowing())) {
                        c42349K4c3.A1N.A0x(childFragmentManager, "MontageMagicModBackdropFragment");
                        if (!montageComposerFragment.A0B.A0W) {
                            c42349K4c3.A07.A02();
                        }
                    }
                } else {
                    C42349K4c.A0H(c42349K4c3, 2132027207);
                }
                c42349K4c3.A1h = false;
                return;
            case 4:
                C2D2 c2d2 = (C2D2) obj;
                if (c2d2 == null || !c2d2.A0A()) {
                    return;
                }
                C42349K4c c42349K4c4 = (C42349K4c) this.A00;
                CallerContext callerContext3 = C42349K4c.A1j;
                Uri uriA02 = NKH.A00.A02(AbstractC22353AkE.A0D(c42349K4c4.A11.A0R(c2d2, true)));
                if (uriA02 != null) {
                    C0M4 c0m4 = c42349K4c4.A0r;
                    c0m4.get();
                    FbUserSession fbUserSession = c42349K4c4.A06;
                    String strA00 = NKH.A00(c42349K4c4.A01, uriA02);
                    if (strA00 != null) {
                        c0m4.get();
                        C24750yX.A0G(fbUserSession, 0);
                        final Sticker stickerA02 = ((C139266fc) C1C7.A05(fbUserSession, 66663)).A02(strA00);
                        if (stickerA02 == null) {
                            stickerA02 = A4k.A00(uriA02, strA00, true);
                            ((Handler) C2IO.A00.getValue()).post(new Runnable() { // from class: X.KUh
                                public static final String __redex_internal_original_name = "MontageComposerController$8$$ExternalSyntheticLambda0";

                                @Override // java.lang.Runnable
                                public final void run() throws SQLException {
                                    HXI hxi = this.A00;
                                    Sticker sticker = stickerA02;
                                    C42349K4c c42349K4c5 = (C42349K4c) hxi.A00;
                                    CallerContext callerContext4 = C42349K4c.A1j;
                                    A4k.A01(c42349K4c5.A06, sticker);
                                }
                            });
                        }
                        ((InterfaceC44280Ku1) this.A02).ADM((Activity) this.A01, stickerA02);
                        C42349K4c.A09(c42349K4c4);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                C39199Iix c39199Iix = (C39199Iix) this.A01;
                C37523HsI c37523HsI = (C37523HsI) this.A00;
                FbUserSession fbUserSession2 = c37523HsI.A01;
                c39199Iix.A0V((EnumC39817IvO) obj);
                c39199Iix.A07.setVisibility(AbstractC165627oS.A01(((C41690Jlr) c37523HsI.A04.get()).A01(fbUserSession2, (EffectItem) ((BaseItem) this.A02)) ? 1 : 0));
                return;
            case 6:
                EnumC39817IvO enumC39817IvO = (EnumC39817IvO) obj;
                if (enumC39817IvO != null) {
                    ((C39199Iix) this.A01).A0V(enumC39817IvO);
                    return;
                }
                return;
            case 7:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 == null || (ht4 = (HT4) abstractC1519679d2.A03) == null || ht4.A0L(1288224875, C38075I6q.class, -29489948) == null) {
                    return;
                }
                C40965JZu c40965JZu = (C40965JZu) this.A02;
                FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                AbstractC40275J7u abstractC40275J7u = (AbstractC40275J7u) this.A01;
                HT4 ht4A0J2 = C18N.A0J(ht4, C38075I6q.class, 1288224875, -29489948);
                C36798HdS c36798HdS2 = ht4A0J2 != null ? (C36798HdS) AbstractC165607oQ.A0H(ht4A0J2, C36798HdS.class, -2001937414, 1015453512) : null;
                C37342HoG c37342HoG = c40965JZu.A0C;
                if (abstractC40275J7u != null && c36798HdS2 != null) {
                    RoundedCornersFrameLayout roundedCornersFrameLayout = c37342HoG.A03;
                    ViewGroup.LayoutParams layoutParams = roundedCornersFrameLayout != null ? roundedCornersFrameLayout.getLayoutParams() : null;
                    C24750yX.A0K(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                    LithoView lithoView = c37342HoG.A01;
                    if (lithoView == null || lithoView.A0A == null) {
                        if (roundedCornersFrameLayout != null) {
                            roundedCornersFrameLayout.setCornerRadius(40.0f);
                        }
                        layoutParams2.addRule(12);
                        if (roundedCornersFrameLayout != null) {
                            roundedCornersFrameLayout.setLayoutParams(layoutParams2);
                        }
                    } else {
                        HXW hxwA00 = abstractC40275J7u.A00(fbUserSession3, c36798HdS2);
                        if (hxwA00 != null) {
                            lithoView.A10(hxwA00);
                            if (roundedCornersFrameLayout != null) {
                            }
                            layoutParams2.addRule(12);
                            if (roundedCornersFrameLayout != null) {
                            }
                        }
                    }
                }
                c40965JZu.A03 = true;
                ((C41708JmD) c40965JZu.A05.get()).A02();
                return;
            case 8:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                if (abstractC1519679d3 != null && (obj2 = abstractC1519679d3.A03) != null) {
                    ((DialogStateData) this.A01).A03 = (I87) obj2;
                    break;
                } else {
                    C41800Jnn c41800Jnn = (C41800Jnn) this.A02;
                    Integer num2 = C0RG.A01;
                    new J04("Server returned empty or invalid response");
                    c41800Jnn.A07(num2);
                    return;
                }
            case 9:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) obj;
                if (abstractC1519679d4 != null && (obj3 = abstractC1519679d4.A03) != null) {
                    ((DialogStateData) this.A01).A01 = (C58462jc) obj3;
                    break;
                } else {
                    C41800Jnn c41800Jnn2 = (C41800Jnn) this.A02;
                    Integer num3 = C0RG.A01;
                    new J04("Server returned empty or invalid response");
                    c41800Jnn2.A07(num3);
                    return;
                }
                break;
            case 10:
                HT4 ht42 = (HT4) obj;
                if (ht42 != null) {
                    HVS hvs = (HVS) this.A02;
                    AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
                    FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A01;
                    ImmutableList immutableListA0a = ht42.A0a(-1578754704, C58462jc.class);
                    if (immutableListA0a.size() == 1) {
                        HT4 ht4A0G = AbstractC165607oQ.A0G(immutableListA0a, 0);
                        String strA0v = ht4A0G.A0v(GraphQLStringDefUtil.A00(), "GraphQLAutoplaySettingEffective", 573217652);
                        boolean booleanValue = ht4A0G.getBooleanValue(-1249853396);
                        boolean zAsBoolean = HVV.A00(fbSharedPreferences).asBoolean(false);
                        HVR hvrA00 = HXK.A00(strA0v);
                        HVR hvr2 = hvs.A04;
                        if (!zAsBoolean) {
                            if (hvr2 != hvrA00 && booleanValue) {
                                HVV.A03(fbSharedPreferences, hvs.A04);
                            }
                            hvs.A04 = hvrA00;
                            HVV.A02(fbSharedPreferences, (HVT) C273418w.A0D(hvs.A03), hvs.A04);
                            boolean z = !booleanValue;
                            synchronized (HVV.class) {
                                C18N.A1I(fbSharedPreferences.edit(), HVU.A08, z);
                            }
                            return;
                        }
                        if (hvr2 == hvrA00) {
                            return;
                        }
                        hvr = hvs.A04;
                        str = "SETTING_CHANGE";
                    } else {
                        if (!immutableListA0a.isEmpty()) {
                            return;
                        }
                        hvr = hvs.A04;
                        str = "MIGRATION";
                    }
                    C24750yX.A0G(hvr, 2);
                    if (HVV.A00(fbSharedPreferences).asBoolean(false)) {
                        int iOrdinal = hvr.ordinal();
                        str2 = iOrdinal != 0 ? iOrdinal != 2 ? "OFF" : "WIFI_ONLY" : "ON";
                    } else {
                        str2 = "DEFAULT_AUTOPLAY";
                    }
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, ((HXG) C273418w.A0D(hvs.A02)).A00.A03(), "device_identifier");
                    C06T.A00(c06tA0Q, str, "update_type");
                    C06T.A00(c06tA0Q, str2, "autoplay_setting");
                    HXS hxs = new HXS();
                    GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) hxs).A00, "input");
                    C1OB c1ob = (C1OB) C1C7.A05(anonymousClass473, 16586);
                    C99824lL c99824lL = new C99824lL(hxs);
                    AbstractC93734aB.A1N(c99824lL, 900907473652242L);
                    ListenableFuture listenableFutureA04 = c1ob.A04(c99824lL);
                    HXT hxt = HXT.A00;
                    C1E5 c1e5 = C1E5.A01;
                    C1E6.A0E(new KJP(6, hvr, anonymousClass473, fbSharedPreferences, hvs), C2AA.A02(hxt, listenableFutureA04, c1e5), c1e5);
                    return;
                }
                return;
            case 11:
                AbstractC1519679d abstractC1519679d5 = (AbstractC1519679d) obj;
                if (abstractC1519679d5 == null) {
                    JUR jur = (JUR) this.A02;
                    L0J l0j = jur.A00;
                    if (l0j != null) {
                        l0j.BxF(jur.A02);
                        return;
                    }
                    return;
                }
                HT4 ht43 = (HT4) abstractC1519679d5.A03;
                if (ht43 == null || (ht4A0J = C18N.A0J(ht43, I7I.class, 1725291827, 1398225507)) == null || (c36798HdS = (C36798HdS) AbstractC165607oQ.A0H(ht4A0J, C36798HdS.class, -2001937414, 1015453512)) == null || (c36799HdTA0w = c36798HdS.A0w()) == null || (c36800HdUA0w = c36799HdTA0w.A0w()) == null || (c36801HdVA0w = c36800HdUA0w.A0w()) == null || (c36802HdWA0w = c36801HdVA0w.A0w()) == null || (strA0t = c36802HdWA0w.A0t(1502950793)) == null) {
                    return;
                }
                LithoView lithoViewA03 = LithoView.A03(new HXW(null, (FbUserSession) this.A01, null, strA0t, null), (C41681s6) this.A00);
                DialogC39078Ifp dialogC39078Ifp = ((JUR) this.A02).A01;
                if (dialogC39078Ifp != null) {
                    dialogC39078Ifp.setContentView(lithoViewA03);
                    return;
                }
                return;
            case 12:
                GraphQLResult graphQLResult = (GraphQLResult) obj;
                if (graphQLResult == null || (obj4 = ((AbstractC1519679d) graphQLResult).A03) == null || ((HT4) obj4).A0L(1572945964, I7L.class, -1508355961) == null) {
                    JWM jwm = (JWM) ((C42024Ju1) this.A00).A0H.get();
                    AbstractC93744aC.A0O(jwm.A01).flowEndFail(jwm.A00, "nt_fetch_null", "");
                    jwm.A00 = 0L;
                    C18960nH.A04(C42024Ju1.class, "Unexpected null GraphQL result");
                    return;
                }
                C42024Ju1 c42024Ju1 = (C42024Ju1) this.A00;
                JWM jwm2 = (JWM) c42024Ju1.A0H.get();
                AbstractC93744aC.A0O(jwm2.A01).flowMarkPoint(jwm2.A00, "nt_fetch_success");
                C18N.A14(c42024Ju1.A0I).execute(new KVU(graphQLResult, this));
                return;
            default:
                AbstractC1519679d abstractC1519679d6 = (AbstractC1519679d) obj;
                if (abstractC1519679d6 == null || (obj6 = abstractC1519679d6.A03) == null) {
                    return;
                }
                HT4 ht44 = (HT4) obj6;
                if (ht44.A0L(-1851377534, I7V.class, -361417500) != null) {
                    C30769Ebg c30769Ebg = (C30769Ebg) AbstractC165607oQ.A0H(C18N.A0J(ht44, I7V.class, -1851377534, -361417500), C30769Ebg.class, 1325328393, -1018368739);
                    if (c30769Ebg != null) {
                        Context context = (Context) this.A01;
                        J7H j7h = (J7H) C28231Dh.A01(context, 115202);
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putBoolean("hide_dialtone_toggle", true);
                        bundleA0G.putBoolean("disable_hardware_back_button", true);
                        j7h.A00(context, (FbUserSession) this.A02, c30769Ebg);
                        return;
                    }
                    C18960nH.A04(C42024Ju1.class, "Unexpected null GraphQL result");
                    return;
                }
                return;
        }
        ((C41800Jnn) this.A02).A02();
    }

    public HXI(int i, Object obj, Object obj2, Object obj3) {
        this.f2147$t = i;
        this.A00 = obj3;
        this.A02 = obj2;
        this.A01 = obj;
    }
}
