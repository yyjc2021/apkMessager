package p000X;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.bottomsheet.SharedAlbumBottomSheetFragment;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.messaging.sharedalbum.nux.SharedAlbumNuxFragment;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptolinks.tabcontent.AdvancedCryptoSharedLinksTabContentImplementation;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptomedia.tabcontent.AdvancedCryptoSharedMediaTabContentImplementation;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.mapbox.mapboxsdk.C0424R;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AoO */
/* loaded from: classes6.dex */
public final class C22605AoO extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f986$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22605AoO(Object obj, int i) {
        super(0);
        this.f986$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C22605AoO(obj, i));
    }

    public static C22605AoO A01(Object obj, int i) {
        return new C22605AoO(obj, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x008d  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        Parcelable parcelable;
        Object objA08;
        long j;
        InterfaceC90164Io interfaceC90164IoA08;
        long j2;
        Function1 function1;
        CJ6 cj6;
        Executor executorA0E;
        Runnable runnableC28640DeP;
        String str;
        C0X0 c0x0BH4;
        C08B c08bB3B;
        switch (this.f986$t) {
            case 0:
                C35315Gpx c35315Gpx = (C35315Gpx) this.A00;
                return AbstractC29061Hl.A04(c35315Gpx.A00, c35315Gpx.A01, 99222);
            case 1:
                C35320Gq2 c35320Gq2 = (C35320Gq2) this.A00;
                return AbstractC29061Hl.A04(c35320Gq2.A00, c35320Gq2.A01, 99223);
            case 2:
                return Float.valueOf(AbstractC165637oT.A05((C479229a) this.A00, 24.0d));
            case 3:
                return Float.valueOf(AbstractC165637oT.A05((C479229a) this.A00, 26.0d));
            case 4:
            case 10:
                FragmentActivity activity = ((Fragment) this.A00).getActivity();
                if (activity != null && (c08bB3B = activity.B3B()) != null) {
                    c08bB3B.A03();
                }
                return C0Es.A00;
            case 5:
                B3l b3l = (B3l) this.A00;
                FragmentActivity activity2 = b3l.getActivity();
                if (activity2 != null && (c0x0BH4 = activity2.BH4()) != null) {
                    CJ5 cj5 = CJ5.A02;
                    String str2 = b3l.A02;
                    if (str2 != null) {
                        CJZ cjz = b3l.A01;
                        if (cjz == null) {
                            str = "inviteLinkEntryPoint";
                        } else {
                            C23323B3s c23323B3sA00 = AbstractC26506Cef.A00(cj5, cjz, str2);
                            C0A7 c0a7 = new C0A7(c0x0BH4);
                            c0a7.A0P(c23323B3sA00, R.id.content);
                            c0a7.A06();
                        }
                    } else {
                        str = "inviteLink";
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 6:
                B3l b3l2 = (B3l) this.A00;
                AbstractC272018e.A05(163910);
                String str3 = b3l2.A02;
                if (str3 != null) {
                    FbUserSession fbUserSession = b3l2.A00;
                    if (fbUserSession != null) {
                        String strA01 = C27825D8f.A01(fbUserSession, str3);
                        Intent intentA06 = AbstractC22362AkN.A06();
                        intentA06.putExtra("android.intent.extra.TEXT", AbstractC93744aC.A0l(AbstractC93744aC.A05(b3l2), strA01, 2132024475));
                        C09a.A00().A09().A0B(b3l2.getContext(), Intent.createChooser(intentA06, AbstractC93744aC.A05(b3l2).getString(2132033027)));
                        return C0Es.A00;
                    }
                    str = "fbUserSession";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 7:
                return this.A00;
            case 8:
                return AbstractC22353AkE.A0t(this.A00);
            case 9:
                return AbstractC22360AkL.A0I(this.A00);
            case 11:
                C5qJ c5qJ = (C5qJ) this.A00;
                if (C18N.A1X(AbstractC165617oR.A0Q(c5qJ.A02), 72341444132936609L)) {
                    ((C122815qK) C273418w.A0D(c5qJ.A04)).A00();
                }
                return C0Es.A00;
            case 12:
            case 13:
                SharedAlbumBottomSheetFragment sharedAlbumBottomSheetFragment = (SharedAlbumBottomSheetFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                executorA0E = C273418w.A0E(sharedAlbumBottomSheetFragment.A0C);
                runnableC28640DeP = new RunnableC28641DeQ(sharedAlbumBottomSheetFragment);
                executorA0E.execute(runnableC28640DeP);
                return C0Es.A00;
            case 14:
                SharedAlbumBottomSheetFragment sharedAlbumBottomSheetFragment2 = (SharedAlbumBottomSheetFragment) this.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                String str4 = sharedAlbumBottomSheetFragment2.A06;
                if (str4 != null) {
                    return AbstractC22356AkH.A0q(sharedAlbumBottomSheetFragment2, str4, 2132021113);
                }
                str = "creatorName";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 15:
                SharedAlbumBottomSheetFragment sharedAlbumBottomSheetFragment3 = (SharedAlbumBottomSheetFragment) this.A00;
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                executorA0E = C273418w.A0E(sharedAlbumBottomSheetFragment3.A0C);
                runnableC28640DeP = new RunnableC28640DeP(sharedAlbumBottomSheetFragment3);
                executorA0E.execute(runnableC28640DeP);
                return C0Es.A00;
            case 16:
                SharedAlbumBottomSheetFragment sharedAlbumBottomSheetFragment4 = ((C24773BlC) this.A00).A03.A00;
                C271918d c271918dA0J = AbstractC22352AkD.A0J(sharedAlbumBottomSheetFragment4.requireContext(), 66735);
                CHG chg4 = MigBottomSheetDialogFragment.A00;
                ThreadKey threadKey = sharedAlbumBottomSheetFragment4.A01;
                if (threadKey != null) {
                    c271918dA0J.get();
                    C0X0 childFragmentManager = sharedAlbumBottomSheetFragment4.getChildFragmentManager();
                    C28051Cd c28051Cd = A28.A07;
                    if (childFragmentManager != null) {
                        SharedAlbumNuxFragment.A03.A00(childFragmentManager, threadKey, false);
                    }
                }
                return C0Es.A00;
            case 17:
                return AbstractC480029j.A08((C479229a) this.A00, 2132033034);
            case 18:
                return AbstractC480029j.A08((C479229a) this.A00, 2132033033);
            case 19:
                ((C24696Bjx) this.A00).A03.BvC();
                return C0Es.A00;
            case 20:
                ((C24696Bjx) this.A00).A03.BvI();
                return C0Es.A00;
            case 21:
                AbstractC1072652a.A01((View) this.A00);
                return C0Es.A00;
            case 22:
                return new C28145DNv((C24697Bjy) this.A00);
            case 23:
                C78 c78 = (C78) ((C24698Bjz) this.A00).A02;
                C22470AmA c22470AmAA0Y = AbstractC22357AkI.A0Y(c78.A04);
                SharedAlbumArgs sharedAlbumArgs = c78.A07;
                ThreadKey threadKey2 = sharedAlbumArgs.A01;
                long j3 = sharedAlbumArgs.A00;
                C24750yX.A0G(threadKey2, 1);
                C22470AmA.A00(EnumC26024CNy.ALBUM_VIEWER_GRID, EnumC26018CNs.ALBUM_VIEWER, threadKey2, c22470AmAA0Y, "click", 0, j3);
                C26117CSo c26117CSo = c78.A08;
                C0X0 c0x0 = c78.A01;
                C24750yX.A0G(c0x0, 0);
                AbstractC26508Ceh.A00(c26117CSo.A00, c0x0, sharedAlbumArgs, true, false);
                return C0Es.A00;
            case 24:
                return AbstractC22354AkF.A0y(AbstractC22358AkJ.A0O(), C0RG.A06, ((BQT) C18N.A0p((List) ((BTS) this.A00).A00)).A02);
            case 25:
                return AbstractC93754aD.A0M((Context) this.A00);
            case 26:
                AdvancedCryptoSharedLinksTabContentImplementation advancedCryptoSharedLinksTabContentImplementation = (AdvancedCryptoSharedLinksTabContentImplementation) this.A00;
                advancedCryptoSharedLinksTabContentImplementation.A0C.A0A(AdvancedCryptoSharedLinksTabContentImplementation.A0L, C0RG.A0N);
                AdvancedCryptoSharedLinksTabContentImplementation.A01(advancedCryptoSharedLinksTabContentImplementation);
                return C0Es.A00;
            case 27:
                AdvancedCryptoSharedLinksTabContentImplementation advancedCryptoSharedLinksTabContentImplementation2 = (AdvancedCryptoSharedLinksTabContentImplementation) this.A00;
                C27859DAp c27859DAp = advancedCryptoSharedLinksTabContentImplementation2.A09;
                boolean z = advancedCryptoSharedLinksTabContentImplementation2.A0J;
                if (!c27859DAp.A0L) {
                    if (z) {
                        c27859DAp.A0E(null, new C22395Akv(c27859DAp, 23));
                    } else {
                        C27859DAp.A02(c27859DAp, -1L);
                    }
                }
                return C0Es.A00;
            case 28:
                ((AdvancedCryptoSharedMediaTabContentImplementation) this.A00).A05();
                return C0Es.A00;
            case 29:
                interfaceC90164IoA08 = C1CO.A08();
                j2 = 36602222397954208L;
                return AbstractC22359AkK.A0v(interfaceC90164IoA08, j2);
            case 30:
                interfaceC90164IoA08 = C1CO.A08();
                j2 = 36602222397888671L;
                return AbstractC22359AkK.A0v(interfaceC90164IoA08, j2);
            case 31:
                objA08 = C1CO.A08();
                j = 36320747421385496L;
                return C18P.A0b(objA08, j);
            case 32:
                interfaceC90164IoA08 = C1CO.A08();
                j2 = 36602222397692060L;
                return AbstractC22359AkK.A0v(interfaceC90164IoA08, j2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                interfaceC90164IoA08 = C1CO.A08();
                j2 = 36602222397823134L;
                return AbstractC22359AkK.A0v(interfaceC90164IoA08, j2);
            case 34:
                interfaceC90164IoA08 = C1CO.A08();
                j2 = 36602222397626523L;
                return AbstractC22359AkK.A0v(interfaceC90164IoA08, j2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                objA08 = C1CO.A08();
                j = 36320811845698408L;
                return C18P.A0b(objA08, j);
            case 36:
                objA08 = (C4A5) C273418w.A0D(((AdvancedCryptoSharedMediaTabContentImplementation) this.A00).A04);
                j = 72341624520252758L;
                return C18P.A0b(objA08, j);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            default:
                AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation = (AdvancedCryptoSharedMediaTabContentImplementation) this.A00;
                advancedCryptoSharedMediaTabContentImplementation.A0C.A0A(AbstractC93754aD.A09(advancedCryptoSharedMediaTabContentImplementation.A0P), C18P.A1Z(advancedCryptoSharedMediaTabContentImplementation.A0b));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                objA08 = (C4A5) C273418w.A0D(((AdvancedCryptoSharedMediaTabContentImplementation) this.A00).A04);
                j = 72341624520318295L;
                return C18P.A0b(objA08, j);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C25063Bps c25063Bps = (C25063Bps) this.A00;
                long j4 = C25063Bps.A0A;
                c25063Bps.A03.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C25063Bps c25063Bps2 = (C25063Bps) this.A00;
                long j5 = C25063Bps.A0A;
                function1 = c25063Bps2.A04;
                cj6 = CJ6.A02;
                function1.invoke(cj6);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C25063Bps c25063Bps3 = (C25063Bps) this.A00;
                long j6 = C25063Bps.A0A;
                function1 = c25063Bps3.A04;
                cj6 = CJ6.A03;
                function1.invoke(cj6);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return ((C24639Bj2) this.A00).A04;
            case 44:
                C25221BsY c25221BsY = (C25221BsY) this.A00;
                CallerContext callerContext = C25221BsY.A0B;
                return Boolean.valueOf(c25221BsY.A01);
            case 45:
                C24979BoW c24979BoW = (C24979BoW) this.A00;
                long j7 = C24979BoW.A07;
                return Float.valueOf(100.0f / c24979BoW.A03.size());
            case 46:
                Parcelable parcelableExtra = ((FbFragmentActivity) this.A00).getIntent().getParcelableExtra("thread_key");
                if (parcelableExtra == null) {
                    throw AnonymousClass001.A0O();
                }
                return parcelableExtra;
            case 47:
                Bundle bundle = ((Fragment) this.A00).mArguments;
                if (bundle == null || (parcelable = bundle.getParcelable("thread_key")) == null) {
                    throw C18N.A0j();
                }
                return parcelable;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                final C114685aL c114685aL = (C114685aL) this.A00;
                Future future = c114685aL.A00;
                if (future == null || future.isDone()) {
                    c114685aL.A00 = ((ExecutorService) C273418w.A0D(c114685aL.A03)).submit(new Runnable() { // from class: X.5aN
                        public static final String __redex_internal_original_name = "MessengerSystemStreamVolCache$mayFetchSystemStreamVolumeAsync$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C114685aL c114685aL2 = c114685aL;
                            c114685aL2.A05.set(((AudioManager) c114685aL2.A02.A00.get()).getStreamVolume(1));
                        }
                    });
                }
                return C0Es.A00;
            case 49:
                AbstractC22352AkD.A1Q(this.A00);
                return C0Es.A00;
        }
    }
}
