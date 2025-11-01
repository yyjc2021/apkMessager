package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Parcelable;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;
import com.facebook.messaging.reactions.plugins.reactionsactionsdrawer.themed.ThemedReactionsActionDrawerPresenter;
import com.facebook.messaging.sharedalbum.bottomsheet.SharedAlbumBottomSheetFragment;
import com.facebook.messaging.sharedalbum.model.MediaResourceList;
import com.facebook.messaging.sharedalbum.repository.RepositoryHelperKt;
import com.facebook.messaging.sharedalbum.viewstate.SharedAlbumViewState;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.primitive.textinput.TextInputView;
import com.facebook.wearable.common.comms.rtc.hera.video.util.RawVideoFrameDistributor;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Alp */
/* loaded from: classes6.dex */
public final class C22449Alp extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f921$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22449Alp(int i, Object obj, Object obj2) {
        super(2);
        this.f921$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static Object A00(Object obj, Object obj2, C22449Alp c22449Alp) {
        MenuDialogParams menuDialogParams = (MenuDialogParams) obj2;
        boolean zA1a = AbstractC22360AkL.A1a(obj, menuDialogParams);
        ThemedReactionsActionDrawerPresenter themedReactionsActionDrawerPresenter = (ThemedReactionsActionDrawerPresenter) c22449Alp.A01;
        FbUserSession fbUserSession = (FbUserSession) c22449Alp.A00;
        C4GG c4ggA0e = C18N.A0e(menuDialogParams.A01);
        while (true) {
            if (!c4ggA0e.hasNext()) {
                break;
            }
            if (((MenuDialogItem) c4ggA0e.next()).A02 == FN2.A0K.f1747id) {
                Context context = themedReactionsActionDrawerPresenter.A00;
                ThreadSummary threadSummary = themedReactionsActionDrawerPresenter.A04;
                if (threadSummary != null) {
                    AbstractC165627oS.A0a().A02(new CommunityMessagingLoggerModel(null, null, AbstractC22362AkN.A10(threadSummary), AbstractC22353AkE.A0y(threadSummary), C18O.A0g(threadSummary.A0i), null, null, zA1a ? "remove_message_popup" : "remove_message_bottom_sheet", "remove_message_bottom_sheet_rendered", "thread_view", null, AbstractC26305CbE.A00(context, fbUserSession, threadSummary)));
                }
            }
        }
        return C0Es.A00;
    }

    public static Object A01(Object obj, Object obj2, C22449Alp c22449Alp) {
        String str = (String) obj2;
        String str2 = (String) obj;
        C24750yX.A0I(str, str2);
        MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment = (MsgrQuicksnapViewerFragment) c22449Alp.A01;
        C23083Awo c23083Awo = (C23083Awo) msgrQuicksnapViewerFragment.A0P.getValue();
        c23083Awo.A0A.add(str2);
        AbstractC42681u7.A02(null, null, new C29022Dlk(c23083Awo, str2, str, (InterfaceC09350Kg) null, 7), ViewModelKt.getViewModelScope(c23083Awo), 3);
        ViewPager2 viewPager2 = (ViewPager2) c22449Alp.A00;
        C23179AyX c23179AyX = msgrQuicksnapViewerFragment.A04;
        if (c23179AyX == null) {
            C24750yX.A0O("adapter");
            throw C0RU.createAndThrow();
        }
        List list = ((AbstractC56454S8e) c23179AyX).A00.A02;
        C24750yX.A0C(list);
        int i = viewPager2.A00;
        if (i < list.size()) {
            C23934BRl c23934BRl = (C23934BRl) list.get(i);
            MsgrQuicksnapViewerFragment.A0B(msgrQuicksnapViewerFragment, c23934BRl);
            MsgrQuicksnapViewerFragment.A0A(msgrQuicksnapViewerFragment, c23934BRl);
        }
        return C0Es.A00;
    }

    public static Object A02(Object obj, Object obj2, C22449Alp c22449Alp, int i) {
        C1GB c1gbA2N;
        ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU;
        int i2;
        Function0 c22464Am4;
        String scheme;
        C112715Pz c112715Pz;
        Function1 c29727DxK;
        int iA01;
        C49D c49d;
        int i3;
        C53292Zf c53292Zf;
        int iA05;
        switch (i) {
            case 7:
                boolean zA1a = AbstractC22358AkJ.A1a((Boolean) obj);
                C0BN c0bn = (C0BN) c22449Alp.A00;
                if (zA1a != c0bn.element) {
                    c0bn.element = zA1a;
                    C197349Rh.A00((C197349Rh) c22449Alp.A01);
                }
                return C0Es.A00;
            case 8:
                JY9 jy9 = (JY9) obj;
                C24750yX.A0G(jy9, 1);
                C31983Ewn c31983Ewn = (C31983Ewn) c22449Alp.A01;
                List list = (List) c22449Alp.A00;
                C24750yX.A0G(list, 1);
                FVR fvr = new FVR();
                fvr.A01 = list;
                fvr.A00 = jy9;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c31983Ewn.A07 = fvr;
                return C0Es.A00;
            case 9:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case 47:
            default:
                int iA012 = AnonymousClass001.A01(obj2);
                iA01 = AnonymousClass001.A01(obj);
                c49d = (C49D) c22449Alp.A00;
                if (iA012 > AbstractC22360AkL.A05(c49d, 140.0d)) {
                    i3 = (iA012 / 2) + iA01;
                    c53292Zf = AbstractC53282Ze.A00;
                    iA05 = (i3 - (AbstractC22360AkL.A05(c49d, c53292Zf.A06) / 2)) - iA01;
                    return Float.valueOf(iA05);
                }
                iA05 = AbstractC22360AkL.A05(c49d, 20.0d);
                return Float.valueOf(iA05);
            case 10:
                String str = (String) obj;
                C18O.A1K(obj2, 0, str);
                C0CN c0cn = (C0CN) c22449Alp.A00;
                int i4 = c0cn.element;
                C25234Bsl c25234Bsl = (C25234Bsl) c22449Alp.A01;
                C22795Arn c22795Arn = new C22795Arn(null, null, null, "", str, "", null, null, AbstractC22352AkD.A0v(c25234Bsl, 56), AbstractC22352AkD.A0v(c25234Bsl, 57), i4, 0);
                c0cn.element++;
                C29T c29t = C25234Bsl.A06;
                FbUserSession fbUserSession = c25234Bsl.A00;
                MigColorScheme migColorScheme = c25234Bsl.A03;
                return new Bs7(fbUserSession, null, null, c22795Arn, AbstractC26505Cee.A00(C29T.A09, false), migColorScheme, null, null, migColorScheme.BCk(), 0, migColorScheme.BCk(), 0, 7856);
            case 11:
                RecyclerView recyclerView = (RecyclerView) obj;
                C24750yX.A0G(recyclerView, 1);
                FbUserSession fbUserSession2 = (FbUserSession) c22449Alp.A00;
                C25255BtB c25255BtB = (C25255BtB) c22449Alp.A01;
                MigColorScheme migColorScheme2 = c25255BtB.A03;
                C27377Ctq c27377CtqA00 = AbstractC26505Cee.A00(C29T.A02, true);
                C18P.A1I(fbUserSession2, migColorScheme2);
                C22543AnN c22543AnN = new C22543AnN();
                c22543AnN.A00 = fbUserSession2;
                c22543AnN.A02 = migColorScheme2;
                c22543AnN.A01 = c27377CtqA00;
                c22543AnN.A03 = AnonymousClass001.A0t();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                recyclerView.A19(c22543AnN);
                List list2 = c25255BtB.A02.A00;
                C22543AnN c22543AnN2 = ((C22542AnM) recyclerView).A01;
                if (c22543AnN2 != null) {
                    List list3 = c22543AnN2.A03;
                    C24750yX.A0G(list3, 1);
                    C23176AyS c23176AyS = new C23176AyS();
                    c23176AyS.A01 = list3;
                    c23176AyS.A00 = list2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C2QH c2qhA00 = C2QF.A00(c23176AyS, true);
                    list3.clear();
                    list3.addAll(list2);
                    c2qhA00.A02(c22543AnN2);
                }
                c22464Am4 = new C187098rB(recyclerView, 45);
                return new C2K7(c22464Am4);
            case 12:
                C120955my c120955my = (C120955my) obj2;
                C0BU c0bu = (C0BU) obj;
                C18O.A1K(c120955my, 0, c0bu);
                C24823Bm0 c24823Bm0 = (C24823Bm0) c22449Alp.A01;
                CJ5 cj5 = c24823Bm0.A03;
                CJ5 cj52 = CJ5.A02;
                if (cj5 == cj52) {
                    ((C27571Cxp) C273418w.A0D(c24823Bm0.A01)).A01(C2KS.A12, c24823Bm0.A04);
                }
                String strValueOf = String.valueOf((char) ((C23951BSo) c0bu.A01).A01.codePointAt(0));
                C03G c03g = (C03G) c22449Alp.A00;
                C41681s6 c41681s6 = c120955my.A00;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                if ((C24750yX.areEqual(c03g.element, "") || !C24750yX.areEqual(strValueOf, c03g.element)) && cj5 == cj52) {
                    c03g.element = strValueOf;
                    FbUserSession fbUserSession3 = c24823Bm0.A00;
                    MigColorScheme migColorScheme3 = c24823Bm0.A05;
                    C29T c29t2 = C29T.A09;
                    C18Q.A0W(fbUserSession3, migColorScheme3, strValueOf);
                    C24421BfW c24421BfW = new C24421BfW();
                    c24421BfW.A00 = fbUserSession3;
                    c24421BfW.A02 = migColorScheme3;
                    c24421BfW.A03 = strValueOf;
                    c24421BfW.A01 = c29t2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V.A00(c24421BfW);
                }
                MigColorScheme migColorScheme4 = c24823Bm0.A05;
                Function1 function1 = c24823Bm0.A0A;
                Function1 function12 = c24823Bm0.A09;
                FbUserSession fbUserSession4 = c24823Bm0.A00;
                C22538AnI c22538AnI = new C22538AnI(30, c2h4A0V, c24823Bm0);
                AbstractC22363AkO.A1V(migColorScheme4, function1, function12, cj5, fbUserSession4);
                C24741Bkg c24741Bkg = new C24741Bkg();
                c24741Bkg.A04 = c0bu;
                c24741Bkg.A03 = migColorScheme4;
                c24741Bkg.A07 = function1;
                c24741Bkg.A05 = function12;
                c24741Bkg.A02 = cj5;
                c24741Bkg.A00 = fbUserSession4;
                c24741Bkg.A06 = c22538AnI;
                c24741Bkg.A01 = AbstractC165607oQ.A0M();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return AbstractC165617oR.A0H(c24741Bkg, c41681s6, c2h4A0V);
            case 13:
                SharedAlbumViewState sharedAlbumViewState = (SharedAlbumViewState) obj2;
                int iA013 = AnonymousClass001.A01(obj);
                C24750yX.A0G(sharedAlbumViewState, 0);
                C24548BhZ c24548BhZ = (C24548BhZ) c22449Alp.A01;
                long j = sharedAlbumViewState.A02;
                C2JG c2jg = (C2JG) c22449Alp.A00;
                if (!((Set) c2jg.A00()).contains(Long.valueOf(j))) {
                    SharedAlbumBottomSheetFragment sharedAlbumBottomSheetFragment = c24548BhZ.A02.A00;
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    ThreadKey threadKey = sharedAlbumBottomSheetFragment.A01;
                    if (threadKey != null) {
                        C22470AmA c22470AmAA0Y = AbstractC22357AkI.A0Y(sharedAlbumBottomSheetFragment.A09);
                        String str2 = sharedAlbumBottomSheetFragment.A07;
                        if (str2 == null) {
                            C24750yX.A0O("entryPoint");
                            throw C0RU.createAndThrow();
                        }
                        C22470AmA.A02(EnumC26024CNy.BOTTOM_SHEET_ADD_TO, EnumC26018CNs.valueOf(str2), threadKey, c22470AmAA0Y, "click", "button_add", null, null, iA013, 0, j);
                        boolean z = sharedAlbumBottomSheetFragment.A00 instanceof MediaResourceList;
                        C27647CzI c27647CzI = (C27647CzI) C273418w.A0D(sharedAlbumBottomSheetFragment.A0B);
                        FbUserSession fbUserSession5 = sharedAlbumBottomSheetFragment.fbUserSession;
                        if (z) {
                            Parcelable parcelable = sharedAlbumBottomSheetFragment.A00;
                            C24750yX.A0K(parcelable, "null cannot be cast to non-null type com.facebook.messaging.sharedalbum.model.MediaResourceList");
                            c27647CzI.A04(fbUserSession5, threadKey, (MediaResourceList) parcelable, C22605AoO.A01(sharedAlbumBottomSheetFragment, 12), j);
                        } else {
                            Parcelable parcelable2 = sharedAlbumBottomSheetFragment.A00;
                            C29472DtB c29472DtB = C29472DtB.A00;
                            C18O.A1N(fbUserSession5, 0, c29472DtB);
                            if (parcelable2 != null) {
                                C27358CtM c27358CtM = (C27358CtM) AbstractC93754aD.A0m(c27647CzI.A00, fbUserSession5, 83177);
                                if (threadKey.A15()) {
                                    c112715Pz = (C112715Pz) C273418w.A0D(c27358CtM.A04);
                                    c29727DxK = new C29715Dx8(0, j, parcelable2, c27358CtM);
                                } else {
                                    Map mapA01 = AbstractC210049yz.A01(parcelable2);
                                    if (mapA01 != null) {
                                        c112715Pz = (C112715Pz) C273418w.A0D(c27358CtM.A04);
                                        c29727DxK = new C29727DxK(1, j, c27358CtM, mapA01, c29472DtB);
                                    }
                                }
                                RepositoryHelperKt.A07(threadKey, c112715Pz, c29727DxK);
                            }
                        }
                    }
                    c2jg.A05(new C29698Dwr(j, 2));
                }
                return C0Es.A00;
            case 14:
                SharedAlbumViewState sharedAlbumViewState2 = (SharedAlbumViewState) obj;
                C24750yX.A0G(sharedAlbumViewState2, 1);
                C24423BfY c24423BfY = (C24423BfY) c22449Alp.A01;
                int iIndexOf = c24423BfY.A02.A01.indexOf(sharedAlbumViewState2);
                FbUserSession fbUserSession6 = c24423BfY.A00;
                MigColorScheme migColorScheme5 = c24423BfY.A03;
                Function2 function2 = (Function2) c22449Alp.A00;
                C29Y c29y = C29X.A02;
                return new C25070Bpz(fbUserSession6, null, AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(C0RG.A0D, "view-album-button")), sharedAlbumViewState2, migColorScheme5, function2, iIndexOf, false);
            case 15:
                C0BU c0bu2 = (C0BU) obj;
                C24750yX.A0G(c0bu2, 1);
                BQT bqt = (BQT) c0bu2.A01;
                MigColorScheme migColorScheme6 = ((C24281BdG) c22449Alp.A01).A02;
                BQ4 bq4 = (BQ4) c22449Alp.A00;
                float f = bq4.A00;
                float f2 = bq4.A01;
                C18P.A1I(migColorScheme6, bqt);
                C24975BoS c24975BoS = new C24975BoS();
                c24975BoS.A03 = migColorScheme6;
                c24975BoS.A02 = bqt;
                c24975BoS.A00 = f;
                c24975BoS.A01 = f2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c24975BoS;
            case 16:
                C120955my c120955my2 = (C120955my) obj2;
                BQY bqy = (BQY) obj;
                boolean zA0Q = C24750yX.A0Q(0, c120955my2, bqy);
                Object obj3 = c22449Alp.A01;
                MigColorScheme migColorScheme7 = (MigColorScheme) c22449Alp.A00;
                long j2 = C24934Bnn.A05;
                C29Y c29y2 = C29X.A02;
                C29X c29xA00 = C61682qx.A00(null, C0RG.A1G, 0, C24934Bnn.A04);
                Integer num = C0RG.A01;
                C29X c29xA002 = C61672qw.A00(c29xA00, num, 1.0f, zA0Q ? 1 : 0);
                EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
                C28u c28u = C28u.CENTER;
                C41681s6 c41681s62 = c120955my2.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                C41681s6 c41681s63 = c2h4A0V2.A00;
                C57392hg c57392hgA05 = C56852gf.A05(c41681s63);
                c57392hgA05.A2Q(AbstractC53282Ze.A06);
                c57392hgA05.A2R(migColorScheme7);
                c57392hgA05.A0t(12.0f);
                c57392hgA05.A1o(c28u);
                c57392hgA05.A0Z(1.0f);
                String str3 = bqy.A07;
                if (str3 == null) {
                    str3 = "";
                }
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(str3);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                c57392hgA05.A2P(uriA04);
                c2h4A0V2.A00(c57392hgA05.A2N());
                C29X c29xA003 = C61672qw.A00(null, num, 1.0f, zA0Q ? 1 : 0);
                long j3 = C24934Bnn.A06;
                C29X c29xA004 = C61682qx.A00(c29xA003, C0RG.A1O, 0, j3);
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                C28u c28u2 = C28u.STRETCH;
                C41681s6 c41681s64 = c2h4A0V3.A00;
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
                EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.CENTER;
                C29X c29xA0g = AbstractC22362AkN.A0g(AbstractC165637oT.A0P(AbstractC165637oT.A0K(null, AbstractC165607oQ.A0q(num, 1.0f, zA0Q ? 1 : 0), 0, j3), C0RG.A00, 0), C0RG.A0u, zA0Q);
                C41681s6 c41681s65 = c2h4A0V4.A00;
                C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
                String str4 = bqy.A0A;
                if (str4 == null) {
                    str4 = " ";
                }
                long j4 = C24934Bnn.A05;
                int iB7S = migColorScheme7.B7S();
                Typeface typeface = Typeface.DEFAULT;
                long jA04 = AbstractC165617oR.A04();
                C41681s6 c41681s66 = c2h4A0V5.A00;
                C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s66, str4, 0, iB7S);
                AbstractC165637oT.A1D(c2h4A0V5, c2imA0Y, 0, j4);
                AbstractC165647oU.A0r(typeface, c2h4A0V5, c2imA0Y, jA04);
                c2imA0Y.A30(null);
                AbstractC22364AkP.A14(c2imA0Y, zA0Q);
                AbstractC165637oT.A1E(c2h4A0V5, c2imA0Y, jA04);
                AbstractC165637oT.A1J(c2imA0Y, zA0Q, false);
                AbstractC165627oS.A1K(c2h4A0V5, c2imA0Y);
                String str5 = bqy.A09;
                if (str5 == null) {
                    str5 = " ";
                }
                long j5 = C24934Bnn.A03;
                C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s66, str5, 0, migColorScheme7.BCT());
                AbstractC165637oT.A1D(c2h4A0V5, c2imA0Y2, 0, j5);
                AbstractC165647oU.A0r(typeface, c2h4A0V5, c2imA0Y2, jA04);
                c2imA0Y2.A30(null);
                AbstractC22364AkP.A14(c2imA0Y2, zA0Q);
                AbstractC165637oT.A1E(c2h4A0V5, c2imA0Y2, jA04);
                AbstractC165637oT.A1J(c2imA0Y2, zA0Q, false);
                AbstractC165627oS.A1K(c2h4A0V5, c2imA0Y2);
                c2h4A0V4.A00(C2H5.A0L(c41681s65, c2h4A0V5, c29xA0g, c28u2, enumC49622Gn2));
                C22934Au6 c22934Au6A05 = C22933Au5.A05(c41681s65);
                c22934Au6A05.A2R(migColorScheme7);
                c22934Au6A05.A2T("Unfollow");
                c22934Au6A05.A2Q(DFI.A01(bqy, obj3, 61));
                c22934Au6A05.A0t(12.0f);
                c2h4A0V4.A00(c22934Au6A05.A2N());
                c2h4A0V3.A00(C2H5.A0m(c41681s64, c2h4A0V4, null, c28u2, enumC49622Gn));
                AbstractC165627oS.A1I(new C22721AqR(null, migColorScheme7, 0), c41681s63, c2h4A0V3, c2h4A0V2, c29xA004);
                return C2H5.A0k(c41681s62, c2h4A0V2, c29xA002, c28u, c28u, enumC49622Gn);
            case 17:
                Iterable iterable = (Iterable) obj;
                C24750yX.A0I(obj2, iterable);
                ArrayList arrayListA0e = AbstractC12100Xa.A0e(iterable, (Collection) c22449Alp.A01);
                Function2 function22 = (Function2) ((C06E) c22449Alp.A00).A0T();
                if (function22 != null) {
                    function22.invoke(obj2, arrayListA0e);
                }
                return C0Es.A00;
            case 18:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj;
                C24750yX.A0G(lottieAnimationView, 1);
                C25253Bt8 c25253Bt8 = (C25253Bt8) c22449Alp.A01;
                lottieAnimationView.setImageDrawable(c25253Bt8.A01);
                Uri uri = c25253Bt8.A02;
                if (uri == null || (scheme = uri.getScheme()) == null || !C24750yX.A0W("file", 1, scheme)) {
                    lottieAnimationView.A09(String.valueOf(uri));
                } else {
                    try {
                        LottieAnimationView.A02(lottieAnimationView, AbstractC54061QnR.A04(new BufferedInputStream(new FileInputStream(uri.getPath())), uri.getPath()));
                    } catch (FileNotFoundException unused2) {
                    }
                }
                lottieAnimationView.A07(1);
                RunnableC28651Dea runnableC28651Dea = new RunnableC28651Dea(lottieAnimationView);
                Object obj4 = c22449Alp.A00;
                lottieAnimationView.A08.A0U.addListener(new Hh5(5, obj4, c25253Bt8, runnableC28651Dea));
                lottieAnimationView.A05();
                lottieAnimationView.A01 = DH6.A00;
                return new C2K7(C22472AmC.A09(runnableC28651Dea, obj4, lottieAnimationView, 35));
            case 19:
                int iA014 = AnonymousClass001.A01(obj2);
                iA01 = AnonymousClass001.A01(obj);
                C25235Bsm c25235Bsm = (C25235Bsm) c22449Alp.A01;
                c49d = (C49D) c22449Alp.A00;
                if (iA014 > AbstractC22360AkL.A05(c49d, 140.0d)) {
                    i3 = (iA014 / 2) + iA01;
                    c53292Zf = c25235Bsm.A07 ? AbstractC53282Ze.A0B : AbstractC53282Ze.A00;
                    C24750yX.A0E(c53292Zf);
                    iA05 = (i3 - (AbstractC22360AkL.A05(c49d, c53292Zf.A06) / 2)) - iA01;
                    return Float.valueOf(iA05);
                }
                iA05 = AbstractC22360AkL.A05(c49d, 20.0d);
                return Float.valueOf(iA05);
            case 20:
                C120955my c120955my3 = (C120955my) obj2;
                int iA015 = AnonymousClass001.A01(obj);
                C24750yX.A0G(c120955my3, 0);
                C24649BjC c24649BjC = (C24649BjC) c22449Alp.A01;
                BT1 bt1 = (BT1) AbstractC22352AkD.A0o(AbstractC22352AkD.A0n(c22449Alp.A00), iA015);
                FbUserSession fbUserSession7 = c24649BjC.A00;
                Object objA06 = AbstractC29061Hl.A06(fbUserSession7, 83211);
                InterfaceC77103i2 interfaceC77103i2A0x = AbstractC165627oS.A0x();
                SpannableString spannableStringValueOf = SpannableString.valueOf(bt1.A01);
                interfaceC77103i2A0x.A7c(spannableStringValueOf, AbstractC165617oR.A02(c120955my3, AbstractC165637oT.A0A(C2IH.A06.textSizeSp)));
                C29Y c29y3 = C29X.A02;
                C29X c29xA0V = AbstractC22360AkL.A0V(AbstractC22362AkN.A0g(AbstractC93754aD.A0S(C0RG.A01, 100.0f, 0), C0RG.A0C, false), new C22563Ani(iA015, 18, c24649BjC, objA06));
                C41681s6 c41681s67 = c120955my3.A00;
                C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s67);
                C114035Wo c114035WoA06 = C114025Wn.A06(c2h4A0V6.A00);
                c114035WoA06.A2Q(fbUserSession7);
                c114035WoA06.A2T(spannableStringValueOf);
                c114035WoA06.A2L(AbstractC480029j.A09(c2h4A0V6, spannableStringValueOf, 2132027237));
                c114035WoA06.A2R(c24649BjC.A01);
                AbstractC165617oR.A1H(c114035WoA06, EnumC45451zD.A05);
                AbstractC165617oR.A1L(c114035WoA06, new C22829AsN(iA015, 9, objA06, c24649BjC, bt1));
                c114035WoA06.A1g(AbstractC165607oQ.A0b(new C22829AsN(iA015, 10, objA06, c24649BjC, bt1)));
                return AbstractC22355AkG.A0I(c114035WoA06.A2N(), c41681s67, c2h4A0V6, c29xA0V);
            case 21:
                int iA016 = AnonymousClass001.A01(obj2);
                int iA017 = AnonymousClass001.A01(obj);
                return Float.valueOf(iA016 <= AbstractC22360AkL.A05((C49D) c22449Alp.A00, 140.0d) ? AbstractC22360AkL.A05(r3, 20.0d) : ((((iA016 / 2) + iA017) - (AbstractC22360AkL.A05(r3, 100.0d) / 2)) - iA017) - AbstractC22356AkH.A02(r3, AbstractC165627oS.A0H()));
            case 31:
                int iA018 = AnonymousClass001.A01(obj2);
                int iA019 = AnonymousClass001.A01(obj);
                EditText editText = (EditText) c22449Alp.A01;
                int maxLines = editText.getMaxLines();
                if (maxLines == -1 || iA019 <= maxLines || iA018 < maxLines) {
                    AbstractC22352AkD.A1V(c22449Alp.A00, editText.getText().subSequence(0, editText.getText().length()));
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU2 = (ViewOnAttachStateChangeListenerC54165QxU) c22449Alp.A00;
                boolean z2 = ((IF8) c22449Alp.A01).A0D;
                R97 r97 = viewOnAttachStateChangeListenerC54165QxU2.A02;
                if (r97 != null) {
                    r97.A02.D16(z2);
                }
                c22464Am4 = C29562Duf.A00;
                return new C2K7(c22464Am4);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                viewOnAttachStateChangeListenerC54165QxU = (ViewOnAttachStateChangeListenerC54165QxU) c22449Alp.A00;
                viewOnAttachStateChangeListenerC54165QxU.A00 = ((IF8) c22449Alp.A01).A04;
                i2 = 28;
                c22464Am4 = new C22464Am4(viewOnAttachStateChangeListenerC54165QxU, i2);
                return new C2K7(c22464Am4);
            case 44:
                viewOnAttachStateChangeListenerC54165QxU = (ViewOnAttachStateChangeListenerC54165QxU) c22449Alp.A00;
                Function1 function13 = ((IF8) c22449Alp.A01).A0C;
                viewOnAttachStateChangeListenerC54165QxU.A06 = function13;
                if (function13 != null) {
                    R97 r972 = viewOnAttachStateChangeListenerC54165QxU.A02;
                    if (r972 != null && r972.A02.isPlaying()) {
                        C52777PtD c52777PtD = viewOnAttachStateChangeListenerC54165QxU.A0L;
                        if (!c52777PtD.A04) {
                            c52777PtD.A04 = true;
                            c52777PtD.A01.post(c52777PtD.A02);
                        }
                    }
                } else {
                    viewOnAttachStateChangeListenerC54165QxU.A0L.A00();
                }
                i2 = 29;
                c22464Am4 = new C22464Am4(viewOnAttachStateChangeListenerC54165QxU, i2);
                return new C2K7(c22464Am4);
            case 45:
                viewOnAttachStateChangeListenerC54165QxU = (ViewOnAttachStateChangeListenerC54165QxU) c22449Alp.A00;
                viewOnAttachStateChangeListenerC54165QxU.A05 = ((IF8) c22449Alp.A01).A0B;
                i2 = 30;
                c22464Am4 = new C22464Am4(viewOnAttachStateChangeListenerC54165QxU, i2);
                return new C2K7(c22464Am4);
            case 46:
                Number number = (Number) obj2;
                if (number != null && number.intValue() == 25) {
                    C78333kU.A00.A04("AndroidVolumeChangeObserver", "Volume down click", null);
                    C23012AvR c23012AvR = (C23012AvR) c22449Alp.A00;
                    C22416AlG.A0D(c23012AvR.A02, c23012AvR, c23012AvR.A01, 19);
                    C27350CtC c27350CtC = (C27350CtC) c22449Alp.A01;
                    C22689App.A01(c27350CtC, c27350CtC.A05, 33);
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C120955my c120955my4 = (C120955my) obj2;
                BTE bte = (BTE) obj;
                boolean zA0Q2 = C24750yX.A0Q(0, c120955my4, bte);
                C24566Bhr c24566Bhr = (C24566Bhr) c22449Alp.A01;
                C36571hz c36571hz = (C36571hz) c22449Alp.A00;
                C41681s6 c41681s68 = c120955my4.A00;
                C2GO c2goA00 = C2GL.A00(c41681s68);
                C29Y c29y4 = C29X.A02;
                EnumC45451zD enumC45451zD = EnumC45451zD.A04;
                C29X c29xA0K = AbstractC22362AkN.A0K(null, AbstractC165607oQ.A02(enumC45451zD), 0);
                C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s68);
                C41681s6 c41681s69 = c2h4A0V7.A00;
                C2H4 c2h4A0V8 = AbstractC165627oS.A0V(c41681s69);
                ThreadSummary threadSummary = (ThreadSummary) bte.A00;
                C41681s6 c41681s610 = c2h4A0V8.A00;
                if (threadSummary != null) {
                    C53332Zj c53332ZjA05 = C53322Zi.A05(c41681s610);
                    c53332ZjA05.A2P(c24566Bhr.A00);
                    c53332ZjA05.A2Q(AbstractC53282Ze.A06);
                    c53332ZjA05.A2R(c24566Bhr.A01);
                    c53332ZjA05.A2S(c36571hz.A0P(threadSummary));
                    c1gbA2N = c53332ZjA05.A2N();
                } else {
                    C53402Zq c53402ZqA05 = C53382Zo.A05(c41681s610);
                    c53402ZqA05.A2P(c24566Bhr.A00);
                    c53402ZqA05.A2S(C18N.A0a((String) AbstractC12100Xa.A0U((List) bte.A01)));
                    c53402ZqA05.A2Q(AbstractC53282Ze.A06);
                    c53402ZqA05.A2R(c24566Bhr.A01);
                    c1gbA2N = c53402ZqA05.A2N();
                }
                c2h4A0V8.A00(c1gbA2N);
                String str6 = bte.A03;
                C2HE c2heA05 = C2H9.A05(c41681s610, 0);
                AbstractC22358AkJ.A1U(c2heA05, str6);
                AbstractC165617oR.A1I(c2heA05, enumC45451zD);
                c2heA05.A2p(c24566Bhr.A01);
                c2heA05.A2g(zA0Q2 ? 1 : 0);
                AbstractC93744aC.A1H(c2h4A0V8, c2heA05);
                c2h4A0V7.A00(C2H5.A0V(c41681s69, c2h4A0V8));
                EnumC49622Gn enumC49622Gn3 = EnumC49622Gn.FLEX_END;
                C2H4 c2h4A0V9 = AbstractC165627oS.A0V(c41681s69);
                boolean z3 = bte.A04;
                String str7 = bte.A02;
                BZV bzvA05 = C25398Bvy.A05(c2h4A0V9.A00);
                bzvA05.A2P(c24566Bhr.A00);
                bzvA05.A01.A05 = z3;
                AbstractC165617oR.A1L(bzvA05, new C22481AmL(str7, c24566Bhr, 36));
                bzvA05.A2Q(c24566Bhr.A01);
                C25398Bvy c25398BvyA2N = bzvA05.A2N();
                C24750yX.A0C(c25398BvyA2N);
                c2h4A0V9.A00(c25398BvyA2N);
                c2h4A0V7.A00(C2H5.A0n(c41681s69, c2h4A0V9, null, enumC49622Gn3));
                c2goA00.A2P(C2H5.A0X(c41681s68, c2h4A0V7, c29xA0K));
                AbstractC165617oR.A1L(c2goA00, new C22477AmH(30, c24566Bhr, bte));
                return c2goA00.A2N();
            case 49:
                RawVideoFrameDistributor rawVideoFrameDistributor = (RawVideoFrameDistributor) c22449Alp.A01;
                Object obj5 = rawVideoFrameDistributor.A04;
                Object obj6 = c22449Alp.A00;
                synchronized (obj5) {
                    rawVideoFrameDistributor.A05.put(obj6, C18N.A17(obj2, obj));
                    RawVideoFrameDistributor.A02(rawVideoFrameDistributor);
                }
                return C0Es.A00;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Function0 function0;
        int iIntValue;
        Function0 c22464Am4;
        int iIntValue2;
        int iIntValue3;
        int i;
        Drawable drawableA06;
        Drawable.ConstantState constantState;
        float fFloatValue;
        int i2 = this.f921$t;
        switch (i2) {
            case 0:
                BRJ brj = (BRJ) obj;
                Fragment fragment = (Fragment) obj2;
                C24750yX.A0I(brj, fragment);
                C4CP c4cp = (C4CP) this.A00;
                if (c4cp != null) {
                    c4cp.Cfa(fragment, brj, this.A01 == CKX.A0G ? EnumC680738j.MENU_TAB : EnumC680738j.LEFT_NAV);
                }
                return C0Es.A00;
            case 1:
                C0BU c0bu = (C0BU) obj2;
                C24750yX.A0G(c0bu, 1);
                int i3 = c0bu.A00;
                InterfaceC30048E6l interfaceC30048E6l = (InterfaceC30048E6l) c0bu.A01;
                C24822Blz c24822Blz = (C24822Blz) this.A01;
                FbUserSession fbUserSession = c24822Blz.A00;
                MigColorScheme migColorScheme = c24822Blz.A07;
                DAH dah = c24822Blz.A06;
                C23953BSq c23953BSq = c24822Blz.A01;
                CLL cll = (CLL) c23953BSq.A00;
                return new C25189Bru(fbUserSession, (C1075453g) this.A00, dah, interfaceC30048E6l, cll, migColorScheme, interfaceC30048E6l instanceof BVv ? ((BVv) interfaceC30048E6l).A01.hashCode() : interfaceC30048E6l instanceof C23976BVw ? ((C23976BVw) interfaceC30048E6l).A02.hashCode() + cll.f1142id : interfaceC30048E6l.hashCode(), i3, ((BSb) c23953BSq.A01).A04.size());
            case 2:
                BQR bqr = (BQR) obj2;
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                C24629Bis c24629Bis = (C24629Bis) this.A01;
                MigColorScheme migColorScheme2 = c24629Bis.A04;
                boolean z = ((BSl) c24629Bis.A01.A01).A00 <= C273418w.A00(D4E.A00);
                C24750yX.A0F(bqr);
                return new C25170Brb(fbUserSession2, c24629Bis.A03, migColorScheme2, bqr, z, c24629Bis.A05);
            case 3:
                boolean zA1a = AbstractC22360AkL.A1a(obj2, obj);
                C25133Br0 c25133Br0 = (C25133Br0) this.A01;
                long j = C25133Br0.A0D;
                C0WC c0wc = c25133Br0.A05.A08;
                Set setA0w = AbstractC12100Xa.A0w((Iterable) c0wc.getValue());
                if (zA1a) {
                    setA0w.add(obj);
                } else {
                    setA0w.remove(obj);
                }
                AbstractC22356AkH.A1U(c0wc, setA0w);
                ((C2JG) this.A00).A05(C22690Apq.A01(c25133Br0, 9));
                return C0Es.A00;
            case 4:
                return A01(obj2, obj, this);
            case 5:
                CEN cen = (CEN) obj2;
                C24750yX.A0G(cen, 1);
                C1GB c1gb = ((C25274Btb) this.A01).A01;
                if (c1gb != null) {
                    ComponentTree componentTree = (ComponentTree) this.A00;
                    componentTree.A0L(c1gb);
                    LithoView lithoView = cen.A01;
                    if (lithoView != null) {
                        cen.removeView(lithoView);
                        lithoView.A12(null);
                    }
                    cen.A01 = null;
                    LithoView lithoView2 = new LithoView(cen.getContext(), (AttributeSet) null);
                    lithoView2.A12(componentTree);
                    cen.A01 = lithoView2;
                    cen.addView(lithoView2);
                } else {
                    LithoView lithoView3 = cen.A01;
                    if (lithoView3 != null) {
                        cen.removeView(lithoView3);
                        lithoView3.A12(null);
                    }
                    cen.A01 = null;
                }
                c22464Am4 = new C22603AoM(cen, 22);
                return new C2K7(c22464Am4);
            case 6:
                return A00(obj2, obj, this);
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 31:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
            case 45:
            case 46:
            default:
                return A02(obj2, obj, this, i2);
            case 9:
                if (C24750yX.areEqual(obj2, true)) {
                    ((C8GH) this.A01).A03 = true;
                    Function0 function02 = (Function0) ((C03G) this.A00).element;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
                return C0Es.A00;
            case 24:
                TextView textView = (TextView) obj2;
                C24750yX.A0G(textView, 1);
                Float f = ((C22893AtQ) this.A01).A0C;
                if (f != null) {
                    fFloatValue = f.floatValue();
                } else {
                    C22899AtX c22899AtX = ((C36894Hf4) this.A00).A03;
                    if (c22899AtX == null) {
                        throw AnonymousClass001.A0O();
                    }
                    fFloatValue = c22899AtX.A00;
                }
                AbstractC22896AtU.A01(textView, fFloatValue);
                function0 = C22917Atp.A00;
                return new C2K7(function0);
            case 25:
                TextView textView2 = (TextView) obj2;
                C24750yX.A0G(textView2, 1);
                C22899AtX c22899AtX2 = ((C36894Hf4) this.A00).A03;
                if (c22899AtX2 == null) {
                    throw AnonymousClass001.A0O();
                }
                C22893AtQ c22893AtQ = (C22893AtQ) this.A01;
                Float f2 = c22893AtQ.A0B;
                Float f3 = c22893AtQ.A0A;
                float f4 = c22899AtX2.A01;
                float fFloatValue2 = c22899AtX2.A02;
                if (f2 != null) {
                    float fFloatValue3 = f2.floatValue();
                    float fontMetrics = textView2.getPaint().getFontMetrics(null);
                    f4 = fFloatValue3 == fontMetrics ? 0.0f : fFloatValue3 - fontMetrics;
                }
                if (f3 != null) {
                    fFloatValue2 = f3.floatValue();
                }
                textView2.setLineSpacing(f4, fFloatValue2);
                function0 = C22916Ato.A00;
                return new C2K7(function0);
            case 26:
                TextView textView3 = (TextView) obj2;
                C24750yX.A0G(textView3, 1);
                if (C22895AtT.A01()) {
                    C22899AtX c22899AtX3 = ((C36894Hf4) this.A00).A03;
                    if (c22899AtX3 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    Drawable drawableNewDrawable = c22899AtX3.A0E;
                    Integer num = ((C22893AtQ) this.A01).A0E;
                    if (num != null && drawableNewDrawable != null && (constantState = drawableNewDrawable.getConstantState()) != null) {
                        drawableNewDrawable = constantState.newDrawable();
                        C24750yX.A0C(drawableNewDrawable);
                        drawableNewDrawable.setColorFilter(new PorterDuffColorFilter(num.intValue(), PorterDuff.Mode.SRC_OVER));
                    }
                    AbstractC22904Atc.A00(drawableNewDrawable, textView3);
                }
                function0 = C22915Atn.A00;
                return new C2K7(function0);
            case 27:
                View view = (View) obj2;
                C24750yX.A0G(view, 1);
                Integer num2 = ((C22893AtQ) this.A01).A0D;
                if (num2 != null) {
                    drawableA06 = AbstractC22352AkD.A06(num2.intValue());
                } else {
                    C22899AtX c22899AtX4 = ((C36894Hf4) this.A00).A03;
                    if (c22899AtX4 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    drawableA06 = c22899AtX4.A0D;
                }
                view.setBackgroundDrawable(drawableA06);
                c22464Am4 = C22914Atm.A00;
                return new C2K7(c22464Am4);
            case 28:
                TextView textView4 = (TextView) obj2;
                C24750yX.A0G(textView4, 1);
                EnumC22924Atw enumC22924Atw = ((C22893AtQ) this.A01).A06;
                if (enumC22924Atw != null) {
                    int iOrdinal = enumC22924Atw.ordinal();
                    i = 6;
                    if (iOrdinal != 0) {
                        i = 2;
                        if (iOrdinal != 1) {
                            i = 5;
                            if (iOrdinal != 2) {
                                if (iOrdinal == 3) {
                                    i = 3;
                                } else {
                                    if (iOrdinal != 4) {
                                        throw C18N.A16();
                                    }
                                    i = 4;
                                }
                            }
                        }
                    }
                } else {
                    C22899AtX c22899AtX5 = ((C36894Hf4) this.A00).A03;
                    if (c22899AtX5 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    i = c22899AtX5.A06;
                }
                textView4.setImeOptions(i);
                c22464Am4 = C22913Atl.A00;
                return new C2K7(c22464Am4);
            case 29:
                TextInputView textInputView = (TextInputView) obj2;
                C24750yX.A0G(textInputView, 1);
                C36894Hf4 c36894Hf4 = (C36894Hf4) this.A00;
                c36894Hf4.A03 = AbstractC26564Cfn.A00(textInputView);
                c36894Hf4.A02 = textInputView;
                CharSequence charSequence = c36894Hf4.A05;
                if (charSequence == null) {
                    charSequence = ((C22893AtQ) this.A01).A09;
                }
                textInputView.setText(charSequence);
                ViewOnFocusChangeListenerC22900AtY viewOnFocusChangeListenerC22900AtY = new ViewOnFocusChangeListenerC22900AtY();
                DFK dfk = new DFK(c36894Hf4, 1);
                viewOnFocusChangeListenerC22900AtY.A00.add(dfk);
                textInputView.setOnFocusChangeListener(viewOnFocusChangeListenerC22900AtY);
                textInputView.addTextChangedListener(c36894Hf4.A01);
                c22464Am4 = new C22687Apn(16, dfk, textInputView, c36894Hf4, viewOnFocusChangeListenerC22900AtY);
                return new C2K7(c22464Am4);
            case 30:
                TextView textView5 = (TextView) obj2;
                C24750yX.A0G(textView5, 1);
                Integer num3 = ((C22893AtQ) this.A01).A0I;
                if (num3 != null) {
                    iIntValue3 = num3.intValue();
                } else {
                    C22899AtX c22899AtX6 = ((C36894Hf4) this.A00).A03;
                    if (c22899AtX6 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    iIntValue3 = c22899AtX6.A08;
                }
                textView5.setMaxLines(iIntValue3);
                c22464Am4 = C22920Ats.A00;
                return new C2K7(c22464Am4);
            case 32:
                EditText editText = (EditText) obj2;
                C24750yX.A0G(editText, 1);
                C03G c03g = new C03G();
                String str = ((C22893AtQ) this.A01).A0N;
                if (str != null && str.length() != 0) {
                    DEb dEb = new DEb(editText, str);
                    c03g.element = dEb;
                    ((C36894Hf4) this.A00).A01.A02.add(dEb);
                }
                c22464Am4 = new C22688Apo(9, this.A00, c03g);
                return new C2K7(c22464Am4);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                Function0 function03 = ((C22893AtQ) this.A01).A0Q;
                if (function03 != null) {
                    ((C36894Hf4) this.A00).A01.A00 = new DEV(function03, 10);
                }
                c22464Am4 = new C22464Am4(this.A00, 25);
                return new C2K7(c22464Am4);
            case 34:
                View view2 = (View) obj2;
                C24750yX.A0G(view2, 1);
                String str2 = ((C22893AtQ) this.A01).A0M;
                if (str2 != null) {
                    Context context = (Context) this.A00;
                    C24750yX.A0G(context, 0);
                    C22926Aty.A00.A04(context, view2, str2);
                }
                function0 = C22919Atr.A00;
                return new C2K7(function0);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                TextView textView6 = (TextView) obj2;
                C24750yX.A0G(textView6, 1);
                CharSequence charSequence2 = ((C22893AtQ) this.A01).A08;
                if (charSequence2 == null) {
                    C22899AtX c22899AtX7 = ((C36894Hf4) this.A00).A03;
                    if (c22899AtX7 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    charSequence2 = c22899AtX7.A0J;
                }
                textView6.setHint(charSequence2);
                c22464Am4 = C22909Ath.A00;
                return new C2K7(c22464Am4);
            case 36:
                TextView textView7 = (TextView) obj2;
                C24750yX.A0G(textView7, 1);
                Integer num4 = ((C22893AtQ) this.A01).A0H;
                if (num4 != null) {
                    textView7.setHintTextColor(num4.intValue());
                } else {
                    C22899AtX c22899AtX8 = ((C36894Hf4) this.A00).A03;
                    if (c22899AtX8 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    textView7.setHintTextColor(c22899AtX8.A09);
                }
                function0 = C22908Atg.A00;
                return new C2K7(function0);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                TextView textView8 = (TextView) obj2;
                C24750yX.A0G(textView8, 1);
                Integer num5 = ((C22893AtQ) this.A01).A0G;
                if (num5 != null) {
                    iIntValue2 = num5.intValue();
                } else {
                    C22899AtX c22899AtX9 = ((C36894Hf4) this.A00).A03;
                    if (c22899AtX9 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    iIntValue2 = c22899AtX9.A05;
                }
                textView8.setHighlightColor(iIntValue2);
                function0 = C22907Atf.A00;
                return new C2K7(function0);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                TextView textView9 = (TextView) obj2;
                C24750yX.A0G(textView9, 1);
                Integer num6 = ((C22893AtQ) this.A01).A0F;
                if (num6 != null) {
                    iIntValue = num6.intValue();
                } else {
                    C22899AtX c22899AtX10 = ((C36894Hf4) this.A00).A03;
                    if (c22899AtX10 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    iIntValue = c22899AtX10.A04;
                }
                textView9.setGravity(iIntValue);
                c22464Am4 = C22906Ate.A00;
                return new C2K7(c22464Am4);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                View view3 = (View) obj2;
                C24750yX.A0G(view3, 1);
                Rect rect = ((C22893AtQ) this.A01).A00;
                if (rect == null) {
                    C22899AtX c22899AtX11 = ((C36894Hf4) this.A00).A03;
                    if (c22899AtX11 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    rect = c22899AtX11.A0B;
                }
                view3.setPadding(rect.left, rect.top, rect.right, rect.bottom);
                function0 = C22905Atd.A00;
                return new C2K7(function0);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                EditText editText2 = (EditText) obj2;
                C24750yX.A0G(editText2, 1);
                C22893AtQ c22893AtQ2 = (C22893AtQ) this.A01;
                C22891AtO c22891AtO = c22893AtQ2.A03;
                if (c22891AtO != null) {
                    editText2.setTextSize(c22891AtO.A01, c22891AtO.A00);
                    if (c22893AtQ2.A0U) {
                        C09Q c09qA05 = C09O.A05(C28940DjG.A00, AbstractC12100Xa.A0H(((C36894Hf4) this.A00).A01.A02));
                        C24750yX.A0K(c09qA05, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
                        C09R c09r = new C09R(c09qA05);
                        while (c09r.hasNext()) {
                            ((C42151JyW) c09r.next()).afterTextChanged(editText2.getText());
                        }
                    }
                } else {
                    C22899AtX c22899AtX12 = ((C36894Hf4) this.A00).A03;
                    if (c22899AtX12 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    editText2.setTextSize(0, c22899AtX12.A03);
                }
                function0 = C22912Atk.A00;
                return new C2K7(function0);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                TextView textView10 = (TextView) obj2;
                C24750yX.A0G(textView10, 1);
                Integer num7 = ((C22893AtQ) this.A01).A0J;
                if (num7 != null) {
                    textView10.setTextColor(num7.intValue());
                } else {
                    C22899AtX c22899AtX13 = ((C36894Hf4) this.A00).A03;
                    if (c22899AtX13 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    ColorStateList colorStateList = c22899AtX13.A0A;
                    if (colorStateList != null) {
                        textView10.setTextColor(colorStateList);
                    }
                }
                function0 = C22911Atj.A00;
                return new C2K7(function0);
            case 47:
                int iIntValue4 = ((Number) obj).intValue();
                Function1 function1 = (Function1) obj2;
                C24750yX.A0G(function1, 1);
                return new HV9(new C185188nN((C80003nb) this.A00, function1, iIntValue4), 17).invoke(this.A01);
        }
    }
}
