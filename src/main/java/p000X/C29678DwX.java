package p000X;

import android.graphics.Typeface;
import android.os.Handler;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.plugins.pymkinboxviewbinders.itemviewbinder.PeopleYouMayKnowItemViewBinderImplementation;
import com.facebook.messaging.friending.seemore.bottomsheet.PeopleYouMayKnowOptionsBottomSheetFragment;
import com.facebook.messaging.friending.story.MontagePYMKSeeMoreBottomSheetFragment;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.highlightstab.model.HighlightsMemberContent;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DwX */
/* loaded from: classes6.dex */
public final class C29678DwX extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1508$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29678DwX(int i, Object obj, Object obj2) {
        super(0);
        this.f1508$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    public static C29678DwX A00(C11000Sk c11000Sk, Object obj, Object obj2, int i) {
        C29678DwX c29678DwX = new C29678DwX(i, obj, obj2);
        C11000Sk.A0n(c11000Sk, c29678DwX);
        return c29678DwX;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws NumberFormatException {
        C22486AmQ c22486AmQ;
        C30209EDd c30209EDd;
        GL5 gl5;
        LiveData liveData;
        Observer dgl;
        C2JG c2jg;
        Function1 c22691Apr;
        C1CQ c1cq;
        C1CQ c1cq2;
        String str;
        Function0 function0A00;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory;
        Object objInvoke;
        switch (this.f1508$t) {
            case 2:
                B60 b60 = (B60) this.A01;
                C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(b60.A0L);
                if (b60.A02 == null) {
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                long j = Long.parseLong(((C22614AoY) this.A00).A06);
                C21D c21d = b60.A05;
                if (c21d != null) {
                    c22833AsRA0R.A09("pymk_messenger_friend_requests_left_nav", AbstractC22355AkG.A0s(c21d), j);
                    B60.A01(EnumC81693qi.A0g, b60);
                    return C0Es.A00;
                }
                str = "inboxPymkRepository";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 3:
            case 4:
            default:
                Function0 function0 = (Function0) this.A00;
                if (function0 != null && (objInvoke = function0.invoke()) != null) {
                    return objInvoke;
                }
                ViewModelStoreOwner viewModelStoreOwnerA0E = AbstractC22356AkH.A0E(this.A01);
                return (!(viewModelStoreOwnerA0E instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E) == null) ? C33771ck.A00 : hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras();
            case 5:
            case 9:
                ((InterfaceC30154EAo) this.A00).BxI((C23931BRi) this.A01);
                return C0Es.A00;
            case 6:
            case 10:
                ((InterfaceC30154EAo) this.A00).Bzk((C23931BRi) this.A01);
                return C0Es.A00;
            case 7:
            case 11:
                ((InterfaceC30154EAo) this.A00).CAJ((C23931BRi) this.A01);
                return C0Es.A00;
            case 8:
            case 12:
                ((InterfaceC30154EAo) this.A00).CRC((C23931BRi) this.A01);
                return C0Es.A00;
            case 13:
            case 18:
                ((InterfaceC30164EAy) this.A00).BoI((BQG) this.A01);
                return C0Es.A00;
            case 14:
            case 19:
                ((InterfaceC30164EAy) this.A00).Bt9((BQG) this.A01);
                return C0Es.A00;
            case 15:
            case 20:
                ((InterfaceC30164EAy) this.A00).CP4((BQG) this.A01);
                return C0Es.A00;
            case 16:
            case 21:
                ((InterfaceC30164EAy) this.A00).CAK((BQG) this.A01);
                return C0Es.A00;
            case 17:
            case 22:
                ((InterfaceC30164EAy) this.A00).CRD((BQG) this.A01);
                return C0Es.A00;
            case 23:
                C23155Ay7.A03((C23155Ay7) this.A01, EnumC25918CJq.A04, (BQG) this.A00);
                return C0Es.A00;
            case 24:
                PeopleYouMayKnowItemViewBinderImplementation peopleYouMayKnowItemViewBinderImplementation = (PeopleYouMayKnowItemViewBinderImplementation) this.A01;
                C27518Cwa c27518Cwa = peopleYouMayKnowItemViewBinderImplementation.A0A;
                FbUserSession fbUserSession = peopleYouMayKnowItemViewBinderImplementation.A02;
                C22614AoY c22614AoY = (C22614AoY) this.A00;
                C24750yX.A0I(fbUserSession, c22614AoY);
                c27518Cwa.A00.A09(c27518Cwa.A02, AbstractC22355AkG.A0s(c27518Cwa.A01), Long.parseLong(c22614AoY.A06));
                return C0Es.A00;
            case 25:
                C23352B4y c23352B4y = (C23352B4y) this.A01;
                C22614AoY c22614AoY2 = (C22614AoY) this.A00;
                C22833AsR c22833AsRA0R2 = AbstractC22356AkH.A0R(c23352B4y.A0E);
                str = "fbUserSession";
                if (c23352B4y.A01 != null) {
                    long j2 = Long.parseLong(c22614AoY2.A06);
                    C21D c21d2 = c23352B4y.A04;
                    if (c21d2 != null) {
                        c22833AsRA0R2.A09("pymk_messenger", AbstractC22355AkG.A0s(c21d2), j2);
                        if (CK9.A02 == c23352B4y.A02) {
                            C22710AqA c22710AqA = c23352B4y.A05;
                            if (c22710AqA == null) {
                                str = "highlightsLogger";
                            } else if (c23352B4y.A01 != null) {
                                c22710AqA.A0G(CO4.A0J, CO2.A0J);
                            }
                        }
                        return C0Es.A00;
                    }
                    str = "inboxPymkRepository";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 26:
                PeopleYouMayKnowOptionsBottomSheetFragment.A06((InterfaceC875145m) this.A00, (PeopleYouMayKnowOptionsBottomSheetFragment) this.A01);
                return C0Es.A00;
            case 27:
                C25692C4n c25692C4n = (C25692C4n) this.A01;
                C25692C4n.A01(c25692C4n);
                C26151CUg c26151CUg = (C26151CUg) this.A00;
                LiveData liveDataA0I = AbstractC22353AkE.A0I(c26151CUg.A04);
                Number number = (Number) AbstractC22353AkE.A0I(c26151CUg.A04).getValue();
                liveDataA0I.setValue(number != null ? Integer.valueOf(number.intValue() + 1) : null);
                C22833AsR c22833AsRA0R3 = AbstractC22356AkH.A0R(c25692C4n.A0G);
                C2KL c2kl = C2KL.SINGLE_CLICK;
                c22833AsRA0R3.A06(EnumC81693qi.A1l, c25692C4n.A02, C2KN.A0V, C2KO.A0x, C2KS.A06, c2kl, Long.valueOf(c25692C4n.A00), null, null, null, null);
                return C0Es.A00;
            case 28:
                MontagePYMKSeeMoreBottomSheetFragment montagePYMKSeeMoreBottomSheetFragment = (MontagePYMKSeeMoreBottomSheetFragment) this.A01;
                C22614AoY c22614AoY3 = (C22614AoY) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                AbstractC165627oS.A0L().A05(montagePYMKSeeMoreBottomSheetFragment);
                C22833AsR c22833AsRA0R4 = AbstractC22356AkH.A0R(montagePYMKSeeMoreBottomSheetFragment.A04);
                long j3 = Long.parseLong(c22614AoY3.A06);
                C21D c21d3 = montagePYMKSeeMoreBottomSheetFragment.A01;
                if (c21d3 != null) {
                    c22833AsRA0R4.A09("pymk_messenger", AbstractC22355AkG.A0s(c21d3), j3);
                    AbstractC22362AkN.A1S(montagePYMKSeeMoreBottomSheetFragment);
                    return C0Es.A00;
                }
                str = "inboxPymkRepository";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 29:
            case 30:
                DNJ dnj = (DNJ) this.A01;
                C22614AoY c22614AoY4 = (C22614AoY) this.A00;
                if (C18N.A1X(AbstractC93744aC.A0L(((C33823FwK) C273418w.A0D(dnj.A03)).A00), 36324840525158337L) && (c1cq = c22614AoY4.A01) == (c1cq2 = C1CQ.OUTGOING_REQUEST)) {
                    C22614AoY c22614AoYA00 = C22614AoY.A00(c22614AoY4, c1cq2, c1cq, 831);
                    dnj.A06.A06(c22614AoY4, c22614AoYA00);
                    c2jg = dnj.A05;
                    c22691Apr = new C22691Apr(dnj.A00, 8, c22614AoYA00);
                    c2jg.A05(c22691Apr);
                }
                return C0Es.A00;
            case 31:
                C26151CUg c26151CUg2 = ((C25220BsX) this.A01).A05;
                Function1 function1 = (Function1) this.A00;
                C24750yX.A0G(function1, 0);
                liveData = c26151CUg2.A01;
                dgl = new DGL(function1, 83);
                liveData.removeObserver(dgl);
                return C0Es.A00;
            case 32:
                C25136Br3 c25136Br3 = (C25136Br3) this.A01;
                int i = c25136Br3.A00;
                if (i == 0) {
                    ((C22833AsR) this.A00).A06(null, c25136Br3.A01, C2KN.A07, C2KO.A0i, C2KS.A0w, C2KL.ONE_PX_IMPRESSION, null, null, "requests", null, null);
                    return null;
                }
                if (i != 1) {
                    return null;
                }
                C25136Br3.A05(C2KL.ONE_PX_IMPRESSION, (C22833AsR) this.A00, c25136Br3);
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                ((C2QR) this.A01).A0M.Cg9(null, (ThreadViewParams) this.A00);
                return C0Es.A00;
            case 34:
                ((C196369Nf) this.A01).A02.DH1((InterfaceC75403cz) this.A00, C1DM.A5n);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ((C2JG) this.A01).A05(C29865Dzk.A00);
                c2jg = (C2JG) this.A00;
                c22691Apr = C29866Dzl.A00;
                c2jg.A05(c22691Apr);
                return C0Es.A00;
            case 36:
                ((Handler) this.A01).removeCallbacks((Runnable) this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                List list = ((C24860Bmb) this.A01).A0M;
                C479229a c479229a = (C479229a) this.A00;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayListA1R.add(AbstractC480029j.A08(c479229a, C18P.A08(it)));
                }
                return arrayListA1R;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ((Function1) this.A01).invoke(this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C25214BsR c25214BsR = (C25214BsR) this.A01;
                Typeface typeface = C25214BsR.A06;
                C22710AqA c22710AqAA00 = c25214BsR.A02.A00(AbstractC22355AkG.A08(this.A00));
                HighlightsFeedContent highlightsFeedContent = c25214BsR.A03;
                C22710AqA.A06(CO4.A08, null, c22710AqAA00, null, highlightsFeedContent);
                AbstractC27692D0b.A01(c25214BsR.A01, highlightsFeedContent, null, false);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C25214BsR c25214BsR2 = (C25214BsR) this.A01;
                Typeface typeface2 = C25214BsR.A06;
                HighlightsFeedContent highlightsFeedContent2 = c25214BsR2.A03;
                AbstractC27692D0b.A01(c25214BsR2.A01, highlightsFeedContent2, null, true);
                if (highlightsFeedContent2.A01 == CLU.A03.value) {
                    C22710AqA.A06(CO4.A09, null, c25214BsR2.A02.A00(AbstractC22355AkG.A08(this.A00)), null, highlightsFeedContent2);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C25202BsE c25202BsE = (C25202BsE) this.A01;
                long j4 = C25202BsE.A0H;
                liveData = c25202BsE.A02;
                dgl = (Observer) this.A00;
                liveData.removeObserver(dgl);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                DGJ dgj = new DGJ(this.A00, 21);
                C25202BsE c25202BsE2 = (C25202BsE) this.A01;
                long j5 = C25202BsE.A0H;
                c25202BsE2.A02.observeForever(dgj);
                function0A00 = new C29678DwX(41, c25202BsE2, dgj);
                return AbstractC22352AkD.A0K(function0A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                function0A00 = C22496Ama.A00(AnonymousClass636.A09, new DUG(this.A01, this.A00, 2), C272118f.A01(65663), 34);
                return AbstractC22352AkD.A0K(function0A00);
            case 44:
                C25202BsE c25202BsE3 = (C25202BsE) this.A01;
                long j6 = C25202BsE.A0H;
                if (AbstractC22359AkK.A1Y(c25202BsE3.A08.A00) && (c22486AmQ = c25202BsE3.A05.A00.A04) != null && (c30209EDd = c22486AmQ.A00.A03) != null && (gl5 = c30209EDd.A00.A0P) != null) {
                    GL5.A00(gl5).A00.A00.CCY(false);
                }
                return C0Es.A00;
            case 45:
                long j7 = C25202BsE.A0H;
                return C0Es.A00;
            case 46:
                long j8 = C25202BsE.A0H;
                C25202BsE c25202BsE4 = (C25202BsE) this.A01;
                FbUserSession fbUserSession2 = c25202BsE4.A04;
                C22487AmR c22487AmR = c25202BsE4.A09;
                AbstractC480329m.A00((C479229a) this.A00);
                MigColorScheme migColorScheme = c25202BsE4.A0B;
                AbstractC272018e.A05(82572);
                ImmutableList immutableList = c22487AmR.A02;
                immutableList.size();
                if (immutableList.size() != 0) {
                    return C22651ApD.A00(fbUserSession2, c22487AmR, migColorScheme, C0RG.A00, null);
                }
                Integer num = C0RG.A00;
                C24750yX.A0G(migColorScheme, 0);
                return AbstractC22358AkJ.A0r(AbstractC93734aB.A0x(), new EGI(EnumC22669ApV.A03, null, null, migColorScheme, num, "", 0, false, false, false));
            case 47:
                C24372Bej c24372Bej = (C24372Bej) this.A01;
                c24372Bej.A01.A02(c24372Bej.A02, Long.valueOf(((HighlightsMemberContent) this.A00).A00), null);
                return C0Es.A00;
        }
    }
}
