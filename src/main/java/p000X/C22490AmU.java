package p000X;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.nativepagereply.plugins.richmedia.keyboard.BusinessInboxSendFileKeyboardView;
import com.facebook.messaging.navigation.home.drawer.model.AiCreationDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.CommunityDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.PublicChannelsInvitesDrawerFolderKey;
import com.facebook.messaging.presence.plugins.typingindicator.composertextwatcher.TypingIndicatorComposerTextWatcherImplementation;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.AmU */
/* loaded from: classes6.dex */
public final class C22490AmU extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f947$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22490AmU(C2JG c2jg, C2JG c2jg2, int i) {
        super(0);
        this.f947$t = i;
        switch (i) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                this.A01 = c2jg;
                this.A00 = c2jg2;
                break;
            default:
                this.A00 = c2jg;
                this.A01 = c2jg2;
                break;
        }
    }

    private final void A00() {
        BusinessInboxSendFileKeyboardView businessInboxSendFileKeyboardView = (BusinessInboxSendFileKeyboardView) this.A01;
        FbUserSession fbUserSession = (FbUserSession) this.A00;
        C0X0 c0x0 = businessInboxSendFileKeyboardView.A00;
        if (c0x0 == null) {
            C24750yX.A0O("fragmentManager");
            throw C0RU.createAndThrow();
        }
        Fragment fragment = (Fragment) C07L.A00(c0x0).next();
        C24750yX.A0F(fragment);
        C18P.A1I(fbUserSession, fragment);
        AJc aJc = new AJc();
        aJc.A01 = fbUserSession;
        aJc.A00 = fragment;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C273418w.A0G(businessInboxSendFileKeyboardView.A01);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_business_biim_file_sharing_document_picker_impression");
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, AbstractC93724aA.A00(StringTreeSet.OFFSET_BASE_ENCODING));
            AbstractC22356AkH.A19(new B0P(), c62112rgA0A, "entrypoint", "composer");
            c62112rgA0A.A6X("page_id", C27704D0o.A00(fbUserSession));
            c62112rgA0A.Beo();
        }
        aJc.BdM(businessInboxSendFileKeyboardView.A06);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:196:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x00e2 A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        C2JG c2jg;
        Function1 function1;
        C26173CVz c26173CVz;
        String str;
        EnumC25922CJu enumC25922CJu;
        C22614AoY c22614AoYA00;
        C21D c21d;
        C1CQ c1cq;
        List list;
        Class cls;
        List list2;
        Object obj;
        boolean zContains;
        Iterator it;
        Object objInvoke;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory2;
        switch (this.f947$t) {
            case 0:
                AbstractC22355AkG.A1P((C2JG) this.A00, ((C31972Ewc) this.A01).A06);
                return null;
            case 1:
                A00();
                return C0Es.A00;
            case 2:
                ((C2JG) this.A00).A03(((C34422GQo) this.A01).A03());
                return C0Es.A00;
            case 3:
                list2 = (List) this.A00;
                obj = C124085sn.A0G;
                zContains = list2.contains(obj);
                return Boolean.valueOf(zContains);
            case 4:
                list2 = (List) this.A00;
                obj = C124085sn.A0D;
                zContains = list2.contains(obj);
                return Boolean.valueOf(zContains);
            case 5:
                list = (List) this.A00;
                cls = CommunityDrawerFolderKey.class;
                FolderNameDrawerFolderKey folderNameDrawerFolderKey = C124085sn.A0G;
                zContains = false;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (cls.isInstance(it.next())) {
                                zContains = true;
                            }
                        }
                    }
                }
                return Boolean.valueOf(zContains);
            case 6:
                list2 = (List) this.A00;
                obj = C124085sn.A0E;
                zContains = list2.contains(obj);
                return Boolean.valueOf(zContains);
            case 7:
                list2 = (List) this.A00;
                obj = C124085sn.A0I;
                zContains = list2.contains(obj);
                return Boolean.valueOf(zContains);
            case 8:
                list2 = (List) this.A00;
                obj = C124085sn.A0H;
                zContains = list2.contains(obj);
                return Boolean.valueOf(zContains);
            case 9:
                list2 = (List) this.A00;
                obj = C124085sn.A0F;
                zContains = list2.contains(obj);
                return Boolean.valueOf(zContains);
            case 10:
                list = (List) this.A00;
                cls = PublicChannelsInvitesDrawerFolderKey.class;
                FolderNameDrawerFolderKey folderNameDrawerFolderKey2 = C124085sn.A0G;
                zContains = false;
                if (!(list instanceof Collection)) {
                    it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                        }
                    }
                    break;
                }
                return Boolean.valueOf(zContains);
            case 11:
                list = (List) this.A00;
                cls = AiCreationDrawerFolderKey.class;
                FolderNameDrawerFolderKey folderNameDrawerFolderKey22 = C124085sn.A0G;
                zContains = false;
                if (!(list instanceof Collection)) {
                }
                return Boolean.valueOf(zContains);
            case 12:
                C22994Av5 c22994Av5 = (C22994Av5) this.A01;
                C22994Av5 c22994Av52 = C22994Av5.$redex_init_class;
                C26961CmP c26961CmP = c22994Av5.A05;
                if (c26961CmP != null) {
                    EnumC25955CLb enumC25955CLb = (EnumC25955CLb) this.A00;
                    C24750yX.A0G(enumC25955CLb, 0);
                    C22560Anf c22560Anf = c26961CmP.A00;
                    boolean z = !enumC25955CLb.canScrollUp;
                    FolderNameDrawerFolderKey folderNameDrawerFolderKey3 = AbstractC140106h3.A0U;
                    c22560Anf.A05 = z;
                    c22560Anf.A04 = !enumC25955CLb.canScrollDown;
                    C33931d2 c33931d2 = c22560Anf.A01;
                    if (c33931d2 != null) {
                        c33931d2.A00();
                    }
                }
                return AbstractC165627oS.A0S(22);
            case 13:
                AbstractC165607oQ.A1O(((C479229a) this.A01).A06);
                return new C23203Ayv(new C187458rp(this.A00, 47));
            case 14:
                C109505Bt c109505Bt = ((C23001AvD) this.A01).A00;
                return new C23003AvF((C23002AvE) C1Y5.A00("com_facebook_messaging_navigation_home_drawer_components_plugins_interfaces_folderaccessorycomponents_FolderAccessoryComponentsInterfaceSpec", c109505Bt.A04.A00(DPC.A01) != null ? "CMAudioChannel" : ServerW3CShippingAddressConstants.DEFAULT, new Object[]{AbstractC480329m.A00((C479229a) this.A00), c109505Bt.A03, c109505Bt.A02, c109505Bt.A01, c109505Bt.A00}));
            case 15:
                Runnable runnableA10 = AbstractC22359AkK.A10(this.A00);
                if (runnableA10 != null) {
                    ((C24793BlW) this.A01).A01.removeCallbacks(runnableA10);
                }
                return C0Es.A00;
            case 16:
                return new AMF((FbUserSession) this.A00, (ThreadKey) this.A01);
            case 17:
                EnumC171507zT enumC171507zT = EnumC171507zT.A04;
                C29402Ds3 c29402Ds3 = C29402Ds3.A00;
                Integer num = C0RG.A01;
                return C05A.A0D(C18N.A17(enumC171507zT, AnonymousClass016.A00(num, c29402Ds3)), C18N.A17(EnumC171507zT.A02, AnonymousClass016.A00(num, C29403Ds4.A00)), C18N.A17(EnumC171507zT.A0A, AnonymousClass016.A00(num, C29404Ds5.A00)), C18N.A17(EnumC171507zT.A09, AnonymousClass016.A00(num, C29405Ds6.A00)), C18N.A17(EnumC171507zT.A03, AnonymousClass016.A00(num, C29406Ds7.A00)), C18N.A17(EnumC171507zT.A05, AnonymousClass016.A00(num, new C22490AmU(16, this.A01, this.A00))), C18N.A17(EnumC171507zT.A06, AnonymousClass016.A00(num, C29407Ds8.A00)));
            case 18:
                c26173CVz = (C26173CVz) this.A01;
                str = ((BVu) this.A00).A03;
                enumC25922CJu = EnumC25922CJu.A04;
                C24750yX.A0G(str, 0);
                c22614AoYA00 = ((C21D) C273418w.A0D(c26173CVz.A05)).A00(str);
                if (c22614AoYA00 != null) {
                    int iOrdinal = enumC25922CJu.ordinal();
                    if (iOrdinal == 2) {
                        c21d = (C21D) C273418w.A0D(c26173CVz.A05);
                        c1cq = C1CQ.CAN_REQUEST;
                    } else if (iOrdinal == 1) {
                        c21d = (C21D) C273418w.A0D(c26173CVz.A05);
                        c1cq = C1CQ.OUTGOING_REQUEST;
                    } else if (iOrdinal == 3) {
                        ((C21D) C273418w.A0D(c26173CVz.A05)).A07(c22614AoYA00, true);
                    }
                    c21d.A06(c22614AoYA00, C22614AoY.A00(c22614AoYA00, c1cq, null, 959));
                }
                return C0Es.A00;
            case 19:
                c26173CVz = (C26173CVz) this.A01;
                str = ((BVu) this.A00).A03;
                enumC25922CJu = EnumC25922CJu.A02;
                C24750yX.A0G(str, 0);
                c22614AoYA00 = ((C21D) C273418w.A0D(c26173CVz.A05)).A00(str);
                if (c22614AoYA00 != null) {
                }
                return C0Es.A00;
            case 20:
                c26173CVz = (C26173CVz) this.A01;
                str = ((BVu) this.A00).A03;
                enumC25922CJu = EnumC25922CJu.A05;
                C24750yX.A0G(str, 0);
                c22614AoYA00 = ((C21D) C273418w.A0D(c26173CVz.A05)).A00(str);
                if (c22614AoYA00 != null) {
                }
                return C0Es.A00;
            case 21:
            case 29:
            case 30:
            case 31:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            default:
                Function0 function0 = (Function0) this.A00;
                if (function0 == null || (objInvoke = function0.invoke()) == null) {
                    ViewModelStoreOwner viewModelStoreOwnerA0E = AbstractC22356AkH.A0E(this.A01);
                    return (!(viewModelStoreOwnerA0E instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory2 = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E) == null) ? C33771ck.A00 : hasDefaultViewModelProviderFactory2.getDefaultViewModelCreationExtras();
                }
                return objInvoke;
            case 22:
                C23106AxD c23106AxD = (C23106AxD) this.A01;
                C273418w.A0G(c23106AxD.A01);
                if (C18N.A1X(AbstractC93734aB.A0o(c23106AxD.A00, 0), 72342595184436138L) && C18N.A1X(C1CO.A03(), 72342595183584165L) && this.A00 == CLL.A02) {
                    D96 d96A00 = c23106AxD.A03.A00(CLL.A03);
                    C29414DsF c29414DsF = C29414DsF.A00;
                    C24750yX.A0G(c29414DsF, 0);
                    d96A00.A06 = false;
                    d96A00.A04(c29414DsF);
                }
                return C0Es.A00;
            case 23:
                C479229a c479229a = (C479229a) this.A01;
                String strA08 = AbstractC480029j.A08(c479229a, 2132018027);
                String strA09 = AbstractC480029j.A09(c479229a, "\u1f440", 2132018033);
                String displayName = Calendar.getInstance().getDisplayName(7, 2, ((C1D3) AbstractC165617oR.A0o(this.A00)).A04());
                C24750yX.A0C(displayName);
                return AbstractC16250gj.A1H(strA08, strA09, AbstractC480029j.A09(c479229a, displayName, 2132018026), AbstractC480029j.A08(c479229a, 2132018028), AbstractC480029j.A08(c479229a, 2132018029), AbstractC480029j.A08(c479229a, 2132018032), "\u1f60b\u1f37d\ufe0f");
            case 24:
                return new DEY(((C479229a) this.A00).A06, ((C24258Bct) this.A01).A00);
            case 25:
                C9KN c9kn = (C9KN) this.A01;
                String str2 = c9kn.A02;
                if (str2 == null) {
                    return null;
                }
                C28456Db4 c28456Db4 = (C28456Db4) this.A00;
                C8ZJ c8zj = (C8ZJ) C272118f.A01(68570);
                c8zj.A00(c28456Db4, str2);
                return AbstractC22352AkD.A0K(C22472AmC.A09(c28456Db4, c9kn, c8zj, 13));
            case 26:
                return new CG8((C6X7) AbstractC165617oR.A0o(this.A00), ((C9KN) this.A01).A01.A02);
            case 27:
                return new CGB((C6X7) AbstractC165617oR.A0o(this.A00), ((C9KN) this.A01).A01.A02);
            case 28:
                return AbstractC22358AkJ.A0u(((TypingIndicatorComposerTextWatcherImplementation) this.A01).A00, 67945);
            case 32:
                ViewModelStoreOwner viewModelStoreOwnerA0E2 = AbstractC22356AkH.A0E(this.A00);
                if (!(viewModelStoreOwnerA0E2 instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E2) == null || (objInvoke = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) {
                    return ((Fragment) this.A01).getDefaultViewModelProviderFactory();
                }
                return objInvoke;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                JDE.A00(AbstractC22359AkK.A09(this.A00), null, (PaginableList) ((BTJ) ((C24629Bis) this.A01).A01.A00).A01, null, null, 10);
                return C0Es.A00;
            case 34:
                return DFI.A01(this.A00, this.A01, 51);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A01;
                Uri uri = (Uri) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                AbstractC22359AkK.A0W().A0D(baseMigBottomSheetDialogFragment.requireContext(), uri, baseMigBottomSheetDialogFragment.fbUserSession, EnumC93794aH.A16);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ((C2JG) this.A01).A05(C29903E0w.A00);
                c2jg = (C2JG) this.A00;
                function1 = C29904E0x.A00;
                c2jg.A05(function1);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                ((C2JG) this.A00).A05(C29905E0y.A00);
                c2jg = (C2JG) this.A01;
                function1 = C29906E0z.A00;
                c2jg.A05(function1);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                Function0 function02 = (Function0) this.A00;
                if (function02 == null || (objInvoke = function02.invoke()) == null) {
                    return AbstractC22359AkK.A0H(this.A01);
                }
                return objInvoke;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                ((C2JG) this.A01).A05(E11.A00);
                c2jg = (C2JG) this.A00;
                function1 = E12.A00;
                c2jg.A05(function1);
                return C0Es.A00;
            case 44:
                ((C2JG) this.A00).A05(E13.A00);
                c2jg = (C2JG) this.A01;
                function1 = E14.A00;
                c2jg.A05(function1);
                return C0Es.A00;
            case 45:
                C29Y c29y = C29X.A02;
                Integer num2 = C0RG.A00;
                C29X c29xA0S = AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(num2, 100.0f, 0), 100.0f, 0);
                C28u c28u = C28u.CENTER;
                C29X c29xA0T = AbstractC165637oT.A0T(C61692qy.A01(c29xA0S, num2, c28u, 1), num2, AbstractC22352AkD.A06(-16777216));
                C2GD c2gd = C2GD.ABSOLUTE;
                Integer num3 = C0RG.A0Y;
                C29X c29xA01 = C61692qy.A01(c29xA0T, num3, c2gd, 1);
                C479229a c479229a2 = (C479229a) this.A00;
                C24739Bke c24739Bke = (C24739Bke) this.A01;
                C41681s6 c41681s6 = c479229a2.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                int iB7V = c24739Bke.A03.B7V();
                C41681s6 c41681s62 = c2h4A0V.A00;
                C23014AvT c23014AvT = new C23014AvT(iB7V);
                C26u c26uA01 = C26D.A01(c41681s62, null, 0);
                c26uA01.A0q(100.0f);
                c26uA01.A0b(100.0f);
                c26uA01.A1o(c28u);
                c26uA01.A1R(c23014AvT);
                c26uA01.A15(-16777216);
                c2h4A0V.A00(c26uA01.A00);
                C29X c29xA0N = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0t(num3, c2gd, 1), num2, c28u, 1);
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                D50 d50A01 = D50.A04.A01(0);
                EnumC25909CJh enumC25909CJh = EnumC25909CJh.A05;
                I1H i1h = HTO.A00;
                long j = c24739Bke.A00;
                AbstractC165627oS.A1I(new C38590IRg(i1h.A0T(j).A0U(j), d50A01, enumC25909CJh, 0), c41681s62, c2h4A0V2, c2h4A0V, c29xA0N);
                return C2H5.A08(c41681s6, c2h4A0V, c29xA01);
            case 46:
                ((C2JG) this.A00).A05(E17.A00);
                ((QP3) AbstractC272018e.A05(82756)).A00(AbstractC165617oR.A09(this.A01));
                return C0Es.A00;
            case 47:
                C26990Cms c26990Cms = ((C24845BmM) this.A01).A09;
                Object obj2 = this.A00;
                C24750yX.A0G(obj2, 0);
                c26990Cms.A00.remove(obj2);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C24845BmM c24845BmM = (C24845BmM) this.A01;
                C26990Cms c26990Cms2 = c24845BmM.A09;
                Object obj3 = this.A00;
                C24750yX.A0G(obj3, 0);
                c26990Cms2.A00.add(obj3);
                return AbstractC22352AkD.A0K(new C22490AmU(47, c24845BmM, obj3));
            case 49:
                C0X0 c0x0 = ((D3G) this.A01).A00;
                if (c0x0.A0a("MsgrQuicksnapViewerFragment") == null && !c0x0.A0B && !c0x0.A1S()) {
                    C0A7 c0a7 = new C0A7(c0x0);
                    c0a7.A0R((Fragment) this.A00, "MsgrQuicksnapViewerFragment");
                    c0a7.A07();
                }
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22490AmU(int i, Object obj, Object obj2) {
        super(0);
        this.f947$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }
}
