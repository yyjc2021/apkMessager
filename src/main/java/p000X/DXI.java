package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.composer.stax.theme.model.MigComposerColorTheme;
import com.facebook.messaging.media.mediapicker.standalone.composer.renderer.StandaloneMediaPickerComposerRenderer;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.initparams.model.ComposerShouldFocusOnLoadMetadata;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DXI implements InterfaceC164487mG {
    public final Context A00;
    public final Fragment A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final LithoView A0I;
    public final LithoView A0J;
    public final LithoView A0K;
    public final InterfaceC30041E6e A0L;
    public final C26920Clj A0M;
    public final ThreadKey A0N;
    public final EBH A0O;
    public final C125575vc A0P;
    public final C125535vX A0Q;
    public final C125585vd A0R;
    public final C149666y5 A0S;
    public final C71B A0U;
    public final C146356sR A0V;
    public final EB8 A0W;
    public final EB8 A0X;
    public final C142506lZ A0Y;
    public final HeterogeneousMap A0Z;
    public final InterfaceC90084Ig A0a;
    public final C0K4 A0c;
    public final C0K4 A0d;
    public final C0K4 A0e;
    public final C0K4 A0f;
    public final C0K4 A0g;
    public final C0K4 A0h;
    public final Bundle A0i;
    public final C273418w A0j;
    public final C273418w A0k;
    public final C273418w A0l;
    public final InterfaceC164227ln A0m;
    public final C142436lS A0n;
    public final C148696wS A0o;
    public final Capabilities A0p;
    public final C148686wR A0q;
    public final InterfaceC163917lH A0r;
    public final DYf A0s;
    public final ComposerShouldFocusOnLoadMetadata A0t;
    public final InterfaceC12750aj A0u;
    public final C0K4 A0v;
    public final Function0 A0w;
    public final Function0 A0x;
    public final Function1 A0y;
    public final boolean A0z;
    public final boolean A10;
    public final C273418w A04 = C273518x.A00(16709);
    public final InterfaceC12750aj A0b = new C28921Diw(this, 1);
    public final InterfaceC30106E8s A0T = (InterfaceC30106E8s) AbstractC272018e.A05(68714);

    /* JADX WARN: Removed duplicated region for block: B:47:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DXI(Context context, Bundle bundle, Fragment fragment, FbUserSession fbUserSession, LithoView lithoView, LithoView lithoView2, LithoView lithoView3, InterfaceC30041E6e interfaceC30041E6e, C26920Clj c26920Clj, ThreadKey threadKey, Capabilities capabilities, EBH ebh, C149666y5 c149666y5, DYf dYf, Function0 function0, Function0 function02, Function1 function1) {
        boolean z;
        boolean z2;
        boolean z3;
        this.A02 = fbUserSession;
        this.A0N = threadKey;
        this.A00 = context;
        this.A01 = fragment;
        this.A0J = lithoView;
        this.A0K = lithoView2;
        this.A0I = lithoView3;
        this.A0O = ebh;
        this.A0i = bundle;
        this.A0w = function0;
        this.A0y = function1;
        this.A0x = function02;
        this.A0p = capabilities;
        this.A0s = dYf;
        this.A0S = c149666y5;
        this.A0M = c26920Clj;
        this.A0L = interfaceC30041E6e;
        this.A08 = C273318u.A01(context, 83154);
        this.A0H = C273318u.A01(context, 66089);
        this.A06 = C273318u.A01(context, 81960);
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        HeterogeneousMap heterogeneousMapA02 = C35811gf.A02();
        this.A0Z = heterogeneousMapA02;
        Integer num = C0RG.A0C;
        this.A0g = C29680DwZ.A01(num, this, 0);
        this.A0e = C21742AZd.A00(num, this, 48);
        this.A0F = C273518x.A00(16397);
        ContentResolver contentResolver = context.getContentResolver();
        C24750yX.A0C(contentResolver);
        boolean z4 = false;
        this.A0Y = new C142506lZ(contentResolver, (AnonymousClass469) C273418w.A0D(this.A0F), false);
        C142546ld c142546ld = C142546ld.A00;
        this.A0X = c142546ld;
        this.A0W = c142546ld;
        this.A0Q = new C125535vX(new Function1[0]);
        this.A0P = new C125575vc(C5va.A00);
        this.A0R = new C125585vd((Function1[]) Arrays.copyOf(new Function1[0], 0));
        this.A0a = new C28495Dbl(this, 1);
        C273418w c273418wA00 = C273518x.A00(69506);
        this.A09 = c273418wA00;
        C273418w.A0G(c273418wA00);
        boolean zA15 = threadKey.A15();
        if (!zA15) {
            z = threadKey.A1S();
        }
        C273418w.A0G(this.A09);
        if (!zA15) {
            z2 = threadKey.A1S();
        }
        this.A0U = new C71B(z, z2, ((C131626Ho) C273418w.A0D(this.A09)).A03(threadKey), ((C131626Ho) C273418w.A0D(this.A09)).A02(fbUserSession, threadKey), C18N.A1X(AbstractC165617oR.A0Q(this.A09), 72342019657441431L));
        this.A0G = C273518x.A00(69337);
        this.A0u = new C28921Diw(this, 2);
        C273418w c273418wA002 = C273318u.A00(82808);
        this.A0C = c273418wA002;
        this.A0n = new C142436lS(((C125525vW) C273418w.A0D(c273418wA002)).A05(threadKey, null), C55250Re0.A00);
        this.A0h = C29680DwZ.A01(num, this, 2);
        this.A0E = C273318u.A00(69467);
        this.A0A = C273318u.A00(65905);
        this.A05 = C273318u.A01(context, 82801);
        this.A0f = C21742AZd.A00(num, this, 49);
        this.A0B = C273318u.A00(101085);
        this.A0q = new C148686wR(new InterfaceC163907lG[0]);
        this.A0o = new C148696wS();
        this.A0D = C273318u.A00(82002);
        this.A0V = new C146356sR(AbstractC22352AkD.A0O(lithoView));
        this.A0d = C21742AZd.A00(num, this, 47);
        this.A0c = C21742AZd.A00(num, this, 46);
        this.A0k = C273318u.A00(49243);
        this.A0v = C29680DwZ.A01(num, this, 1);
        this.A0l = C273518x.A00(65777);
        ComposerShouldFocusOnLoadMetadata composerShouldFocusOnLoadMetadata = (ComposerShouldFocusOnLoadMetadata) heterogeneousMapA02.A00(ComposerShouldFocusOnLoadMetadata.A01);
        this.A0t = composerShouldFocusOnLoadMetadata;
        if (composerShouldFocusOnLoadMetadata != null && composerShouldFocusOnLoadMetadata.A00 != null) {
            z4 = true;
        }
        this.A0z = z4;
        this.A10 = ((C145176q9) C271918d.A00(82908).get()).A01(context, heterogeneousMapA02);
        this.A0j = AbstractC93734aB.A0b();
        this.A03 = AbstractC22354AkF.A0G();
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 68022);
        C28161DOl c28161DOl = new C28161DOl();
        c28161DOl.A00 = fragment;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0m = c28161DOl;
        LithoView lithoView4 = this.A0J;
        LithoView lithoView5 = this.A0K;
        LithoView lithoView6 = this.A0I;
        FbUserSession fbUserSession2 = this.A02;
        Fragment fragment2 = this.A01;
        InterfaceC12750aj interfaceC12750aj = this.A0b;
        C24750yX.A0G(interfaceC12750aj, 0);
        C146416sX c146416sX = new C146416sX();
        C142506lZ c142506lZ = this.A0Y;
        C24750yX.A0G(c142506lZ, 0);
        C149666y5 c149666y52 = this.A0S;
        EB8 eb8 = this.A0X;
        C24750yX.A0G(eb8, 0);
        EB8 eb82 = this.A0W;
        C24750yX.A0G(eb82, 0);
        C125535vX c125535vX = this.A0Q;
        C24750yX.A0G(c125535vX, 0);
        C125575vc c125575vc = this.A0P;
        C24750yX.A0G(c125575vc, 0);
        C125585vd c125585vd = this.A0R;
        C24750yX.A0G(c125585vd, 0);
        C71F c71f = new C71F(AbstractC16250gj.A1H(new C125595ve(), new C71C(this.A0a)));
        E05 e05 = E05.A00;
        C71B c71b = this.A0U;
        C24750yX.A0G(c71b, 0);
        C0X0 parentFragmentManager = fragment2.getParentFragmentManager();
        C26920Clj c26920Clj2 = this.A0M;
        C146356sR c146356sR = this.A0V;
        C24750yX.A0G(c146356sR, 0);
        C71G c71g = (C71G) C273418w.A0D(this.A08);
        C24750yX.A0G(c71g, 0);
        InterfaceC30106E8s interfaceC30106E8s = this.A0T;
        E99 e99 = (E99) C273418w.A0D(this.A0H);
        C24750yX.A0G(e99, 0);
        C1296568q c1296568q = (C1296568q) C273418w.A0D(this.A0G);
        ThreadKey threadKey2 = this.A0N;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (AbstractC93754aD.A1Y(c1296568q.A00) || !C1296568q.A00(threadKey2)) {
            z3 = false;
        } else {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
            if (mobileConfigUnsafeContext.Ac4(36323023753662182L)) {
                z3 = true;
                if (!mobileConfigUnsafeContext.Ac4(36323023757135625L)) {
                }
            }
        }
        boolean z5 = false;
        C194979Hm c194979Hm = new C194979Hm(false, z3, 11);
        InterfaceC30041E6e interfaceC30041E6e2 = this.A0L;
        A0Z();
        if (C34781ei.A0W(this.A00, threadKey2) && !C18N.A1X(C273418w.A09(this.A07), 36326163375479771L)) {
            z5 = true;
        }
        boolean zA1X = C18N.A1X(C273418w.A09(this.A07), 36326163375807455L);
        boolean zA1X2 = C18N.A1X(C273418w.A09(this.A07), 36326163375152089L);
        StandaloneMediaPickerComposerRenderer standaloneMediaPickerComposerRenderer = new StandaloneMediaPickerComposerRenderer();
        standaloneMediaPickerComposerRenderer.gridView = lithoView4;
        if (lithoView5 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        standaloneMediaPickerComposerRenderer.headerView = lithoView5;
        if (lithoView6 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        standaloneMediaPickerComposerRenderer.footerView = lithoView6;
        standaloneMediaPickerComposerRenderer.fbUserSession = fbUserSession2;
        standaloneMediaPickerComposerRenderer.textInputTriggerProxy = c146356sR;
        standaloneMediaPickerComposerRenderer.appName = interfaceC12750aj;
        standaloneMediaPickerComposerRenderer.backPressDelegate = c149666y52;
        standaloneMediaPickerComposerRenderer.colorStrategy = c146416sX;
        standaloneMediaPickerComposerRenderer.multipickerGalleryService = c142506lZ;
        standaloneMediaPickerComposerRenderer.mediaItemEditRule = c125535vX;
        standaloneMediaPickerComposerRenderer.mediaItemAddToRule = c125575vc;
        standaloneMediaPickerComposerRenderer.mediaItemSendRule = c125585vd;
        standaloneMediaPickerComposerRenderer.eligibilityDecider = c71f;
        standaloneMediaPickerComposerRenderer.fragmentManager = parentFragmentManager;
        standaloneMediaPickerComposerRenderer.lifecycleOwner = fragment2;
        standaloneMediaPickerComposerRenderer.externalMediaFolderFactory = interfaceC30106E8s;
        standaloneMediaPickerComposerRenderer.expandableGalleryHdConfig = c71b;
        standaloneMediaPickerComposerRenderer.hdMediaNuxHelper = c71g;
        standaloneMediaPickerComposerRenderer.viewOnceGalleryConfig = c194979Hm;
        standaloneMediaPickerComposerRenderer.defaultCursorParams = eb8;
        standaloneMediaPickerComposerRenderer.albumCursorParams = eb82;
        standaloneMediaPickerComposerRenderer.viewOnceMessageNuxHelper = e99;
        standaloneMediaPickerComposerRenderer.hdStickyToggleCallback = e05;
        standaloneMediaPickerComposerRenderer.standaloneMediaPickerViewDelegate = c26920Clj2;
        standaloneMediaPickerComposerRenderer.standaloneMediaPickerComponentListener = interfaceC30041E6e2;
        standaloneMediaPickerComposerRenderer.isAIImagineEnabled = z5;
        standaloneMediaPickerComposerRenderer.enableCamera = zA1X;
        standaloneMediaPickerComposerRenderer.enableCameraPreview = zA1X2;
        C57162hE c57162hEA0Q = AbstractC22352AkD.A0Q();
        standaloneMediaPickerComposerRenderer.multiPickerHandle = c57162hEA0Q;
        C57162hE c57162hEA0Q2 = AbstractC22352AkD.A0Q();
        standaloneMediaPickerComposerRenderer.albumHeaderHandle = c57162hEA0Q2;
        standaloneMediaPickerComposerRenderer.buttonContainerHandle = AbstractC22352AkD.A0Q();
        C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(lithoView5);
        standaloneMediaPickerComposerRenderer.albumHeaderBackPressHideListTriggerProxy = new C142486lX(c41681s6A0O);
        standaloneMediaPickerComposerRenderer.albumListVisibilityTriggerProxy = new C142456lU(c41681s6A0O);
        standaloneMediaPickerComposerRenderer.albumSelectionTriggerProxy = new C142446lT(c41681s6A0O);
        C41681s6 c41681s6A0O2 = AbstractC22352AkD.A0O(lithoView4);
        C26089CRh c26089CRh = new C26089CRh();
        c26089CRh.A00 = C1GB.newEventTrigger(c41681s6A0O2, "MultipickerGalleryPluginComponentSpec_Key", -2126671081);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        standaloneMediaPickerComposerRenderer.sendMediaAttachmentTriggerProxy = c26089CRh;
        standaloneMediaPickerComposerRenderer.hdToggleSelectionChangedProxy = new C142476lW(c41681s6A0O2, c57162hEA0Q2, c57162hEA0Q);
        CT3 ct3 = new CT3();
        ct3.A00 = c41681s6A0O2;
        ct3.A01 = c57162hEA0Q;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        standaloneMediaPickerComposerRenderer.viewOnceToggleSelectionProxy = ct3;
        standaloneMediaPickerComposerRenderer.galleryServiceUpdateProxy = new C142496lY(c41681s6A0O2, c57162hEA0Q);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0r = standaloneMediaPickerComposerRenderer;
    }

    public static final /* synthetic */ C45661za A04(DXI dxi) {
        return (C45661za) C273418w.A0D(dxi.A04);
    }

    public static final /* synthetic */ C146756t5 A05(DXI dxi) {
        return (C146756t5) C273418w.A0D(dxi.A06);
    }

    public static final /* synthetic */ MigComposerColorTheme A06(DXI dxi) {
        return (MigComposerColorTheme) dxi.A0g.getValue();
    }

    public static final /* synthetic */ C148716wU A08(DXI dxi) {
        return (C148716wU) C273418w.A0D(dxi.A0D);
    }

    public static final /* synthetic */ C113775Vj A0A(DXI dxi) {
        return (C113775Vj) C273418w.A0D(dxi.A0A);
    }

    public static final /* synthetic */ C147226ts A0B(DXI dxi) {
        return (C147226ts) C273418w.A0D(dxi.A0E);
    }

    public static final /* synthetic */ InterfaceC164337lz A0D(DXI dxi) {
        return (InterfaceC164337lz) dxi.A0f.getValue();
    }

    public static final /* synthetic */ C148316vo A0E(DXI dxi) {
        return (C148316vo) C273418w.A0D(dxi.A05);
    }

    public static final /* synthetic */ C148566wF A0G(DXI dxi, ThreadKey threadKey) {
        HTL htlA0H = AbstractC22355AkG.A0H(212);
        C17700kr c17700kr = C17700kr.A00;
        C147226ts c147226ts = (C147226ts) C273418w.A0D(dxi.A0E);
        FbUserSession fbUserSession = dxi.A02;
        HeterogeneousMap heterogeneousMap = dxi.A0Z;
        C113775Vj c113775VjA00 = C147226ts.A00(c147226ts);
        C148346vr c148346vr = new C148346vr(dxi.A0O);
        AbstractC272018e.A05(68977);
        C0M4 c0m4 = dxi.A0B.A00;
        C148386vv c148386vv = (C148386vv) c0m4.get();
        Context context = dxi.A00;
        C0K4 c0k4 = dxi.A0h;
        C148396vw c148396vw = new C148396vw(context, fbUserSession, c113775VjA00, null, c148386vv, c148346vr, (InterfaceC36410HRk) C18N.A0q(c0k4), heterogeneousMap, c17700kr);
        AbstractC272018e.A05(68988);
        C148456w2 c148456w2 = new C148456w2(context, fbUserSession, c113775VjA00, (C148386vv) c0m4.get(), (InterfaceC36410HRk) C18N.A0q(c0k4), heterogeneousMap);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 16585);
        AbstractC272018e.A05(68969);
        return htlA0H.A1X(context, fbUserSession, c273418wA02, threadKey, C1C4.A02(AbstractC93734aB.A0x(), AbstractC22359AkK.A13(new InterfaceC164347m0[]{new C148526w9(context, fbUserSession, threadKey, c113775VjA00, null, c148346vr, (InterfaceC36410HRk) C18N.A0q(c0k4), heterogeneousMap, c17700kr), c148396vw, c148456w2})));
    }

    public static final /* synthetic */ InterfaceC162987ji A0H(DXI dxi) {
        return (InterfaceC162987ji) C18N.A0q(dxi.A0d);
    }

    public static final /* synthetic */ InterfaceC164507mI A0K(DXI dxi) {
        C147966v7 c147966v7 = (C147966v7) AbstractC272018e.A05(81946);
        Context context = dxi.A00;
        Fragment fragment = dxi.A01;
        C125525vW c125525vW = (C125525vW) C273418w.A0D(dxi.A0C);
        ThreadKey threadKey = dxi.A0N;
        return AbstractC147976v8.A00(context, c125525vW.A03(context, threadKey, null), fragment, threadKey, c147966v7);
    }

    public static final /* synthetic */ InterfaceC36410HRk A0L(DXI dxi) {
        return (InterfaceC36410HRk) C18N.A0q(dxi.A0h);
    }

    public static final /* synthetic */ C147186tn A0N(DXI dxi) {
        return (C147186tn) dxi.A0e.getValue();
    }

    public final InterfaceC90164Io A0V() {
        return AbstractC93744aC.A0L(this.A0j);
    }

    public final InterfaceC165107nL A0W() {
        return (InterfaceC165107nL) this.A0v.getValue();
    }

    public final C51p A0X() {
        return (C51p) C273418w.A0D(this.A0k);
    }

    public final L77 A0Y() {
        return (L77) C273418w.A0D(this.A0l);
    }

    public final void A0Z() {
        AbstractC22357AkI.A0P(this.A03);
    }

    public final boolean A0a() {
        return this.A0z;
    }

    @Override // p000X.InterfaceC164487mG
    public void A6C(InterfaceC1518978u interfaceC1518978u) {
        C24750yX.A0G(interfaceC1518978u, 0);
        InterfaceC21900AcK interfaceC21900AcK = (InterfaceC21900AcK) this.A0e.getValue();
        C1510871g c1510871g = new C1510871g();
        c1510871g.A00("");
        c1510871g.A03 = false;
        c1510871g.A05 = false;
        interfaceC1518978u.Cw5(interfaceC21900AcK, new AnonymousClass705(c1510871g), new C70B(AnonymousClass707.A00(this.A00), false, false, false), new C70F(ImmutableList.m410of(), ImmutableList.m410of(), AnonymousClass001.A0x(), true), new BWI(C18N.A10()), new AnonymousClass714(null, false), this.A0s);
    }

    @Override // p000X.InterfaceC164487mG
    public void A7H(C146856tG c146856tG) {
        C24750yX.A0G(c146856tG, 0);
        C147226ts c147226ts = (C147226ts) C273418w.A0D(this.A0E);
        FbUserSession fbUserSession = this.A02;
        ThreadKey threadKey = this.A0N;
        InterfaceC164527mK interfaceC164527mK = (InterfaceC164527mK) C22383Akj.A0B(C147226ts.A00(c147226ts), this, 36).invoke(new C147236tu());
        C148296vm c148296vm = new C148296vm();
        c148296vm.A00 = null;
        InterfaceC164527mK interfaceC164527mKA0c = AbstractC22363AkO.A0c(new C149636y2(), new C22554AnZ(this, 23));
        InterfaceC164527mK interfaceC164527mK2 = (InterfaceC164527mK) new C22554AnZ(this, 24).invoke(new C148306vn());
        InterfaceC164527mK interfaceC164527mK3 = (InterfaceC164527mK) new C22554AnZ(this, 25).invoke(new Cr6());
        C147996vA c147996vAA00 = ((C147856uv) this.A0c.getValue()).A00();
        InterfaceC164527mK interfaceC164527mK4 = (InterfaceC164527mK) new C22554AnZ(this, 26).invoke(new C148006vB());
        C150756zr c150756zr = new C150756zr();
        Fragment fragment = this.A01;
        c150756zr.A01 = fragment;
        c150756zr.A04 = this.A0S;
        C149446xj c149446xj = null;
        c150756zr.A03 = null;
        c150756zr.A02 = threadKey;
        c150756zr.A00(0);
        C150766zs c150766zs = new C150766zs(c150756zr);
        C147306u1 c147306u1 = new C147306u1();
        c147306u1.A00 = fragment;
        C147326u3 c147326u3 = new C147326u3(c147306u1);
        InterfaceC164527mK interfaceC164527mKA0c2 = AbstractC22363AkO.A0c(new C149706y9(), new C22554AnZ(this, 27));
        if (AbstractC22357AkI.A0P(this.A03).A0y(this.A00, threadKey)) {
            InterfaceC164227ln interfaceC164227ln = this.A0m;
            C22554AnZ c22554AnZ = new C22554AnZ(this, 28);
            C146356sR c146356sR = this.A0V;
            if (c146356sR == null) {
                Preconditions.checkNotNull(c146356sR);
                throw C0RU.createAndThrow();
            }
            c149446xj = new C149446xj(fragment, fbUserSession, threadKey, interfaceC164227ln, c146356sR, c22554AnZ);
        }
        c146856tG.A00(interfaceC164527mK, c148296vm, interfaceC164527mKA0c, interfaceC164527mK2, interfaceC164527mK3, c147996vAA00, interfaceC164527mK4, c150766zs, c147326u3, interfaceC164527mKA0c2, c149446xj);
    }

    @Override // p000X.InterfaceC164487mG
    public Capabilities Ae2() {
        return this.A0p;
    }

    @Override // p000X.InterfaceC164487mG
    public InterfaceC163917lH B9i() {
        return this.A0r;
    }
}
