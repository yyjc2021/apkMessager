package com.facebook.messaging.media.mediapicker.standalone.composer.renderer;

import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165627oS;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22362AkN;
import p000X.AbstractC26038CPh;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.BWI;
import p000X.C0K8;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C137236bs;
import p000X.C142446lT;
import p000X.C142456lU;
import p000X.C142476lW;
import p000X.C142486lX;
import p000X.C142496lY;
import p000X.C142506lZ;
import p000X.C146356sR;
import p000X.C147186tn;
import p000X.C149666y5;
import p000X.C18O;
import p000X.C194979Hm;
import p000X.C22423AlN;
import p000X.C22554AnZ;
import p000X.C24080wt;
import p000X.C24750yX;
import p000X.C24835BmC;
import p000X.C24862Bmd;
import p000X.C25131Bqy;
import p000X.C26089CRh;
import p000X.C26437CdS;
import p000X.C26920Clj;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C57162hE;
import p000X.C71B;
import p000X.C71G;
import p000X.C80I;
import p000X.CT3;
import p000X.DYf;
import p000X.E99;
import p000X.EB8;
import p000X.EnumC25899CIx;
import p000X.InterfaceC12750aj;
import p000X.InterfaceC1518978u;
import p000X.InterfaceC163917lH;
import p000X.InterfaceC30041E6e;
import p000X.InterfaceC30106E8s;
import p000X.InterfaceC30108E8u;
import p000X.InterfaceC30156EAq;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class StandaloneMediaPickerComposerRenderer implements InterfaceC163917lH {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C24080wt(StandaloneMediaPickerComposerRenderer.class, "migColorScheme", "<v#0>", 0)};
    public static final C26437CdS Companion = new C26437CdS();
    public EB8 albumCursorParams;
    public C142486lX albumHeaderBackPressHideListTriggerProxy;
    public C57162hE albumHeaderHandle;
    public C142456lU albumListVisibilityTriggerProxy;
    public C142446lT albumSelectionTriggerProxy;
    public InterfaceC12750aj appName;
    public C149666y5 backPressDelegate;
    public C57162hE buttonContainerHandle;
    public InterfaceC30156EAq colorStrategy;
    public EB8 defaultCursorParams;
    public InterfaceC30108E8u eligibilityDecider;
    public boolean enableCamera;
    public boolean enableCameraPreview;
    public C71B expandableGalleryHdConfig;
    public InterfaceC30106E8s externalMediaFolderFactory;
    public FbUserSession fbUserSession;
    public LithoView footerView;
    public C0X0 fragmentManager;
    public C142496lY galleryServiceUpdateProxy;
    public LithoView gridView;
    public C71G hdMediaNuxHelper;
    public Function1 hdStickyToggleCallback;
    public C142476lW hdToggleSelectionChangedProxy;
    public LithoView headerView;
    public boolean isAIImagineEnabled;
    public LifecycleOwner lifecycleOwner;
    public C22423AlN mediaItemAddToRule;
    public C22423AlN mediaItemEditRule;
    public C22423AlN mediaItemSendRule;
    public C57162hE multiPickerHandle;
    public C142506lZ multipickerGalleryService;
    public C26089CRh sendMediaAttachmentTriggerProxy;
    public InterfaceC30041E6e standaloneMediaPickerComponentListener;
    public C26920Clj standaloneMediaPickerViewDelegate;
    public C146356sR textInputTriggerProxy;
    public C194979Hm viewOnceGalleryConfig;
    public E99 viewOnceMessageNuxHelper;
    public CT3 viewOnceToggleSelectionProxy;

    public StandaloneMediaPickerComposerRenderer(AbstractC26038CPh abstractC26038CPh) {
        throw AnonymousClass001.A0O();
    }

    private final boolean hasFullMediaPermissions(DYf dYf) {
        ImmutableList immutableList = dYf.A02;
        C24750yX.A0C(immutableList);
        if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                if (!C24750yX.areEqual(it.next(), "android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
                    return false;
                }
            }
        }
        return true;
    }

    private final boolean hasFullOrPartialMediaPermissions(DYf dYf) {
        return hasFullMediaPermissions(dYf) || dYf.A01.contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
    }

    private final boolean hasOnlyPartialMediaPermission(DYf dYf) {
        return dYf.A01.contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED") && !hasFullMediaPermissions(dYf);
    }

    private final boolean hasPartialMediaPermissions(DYf dYf) {
        return dYf.A01.contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
    }

    private final void maybeShowHdVideosNuxOnGalleryOpen(FbUserSession fbUserSession, C0X0 c0x0) {
        C71G c71g = this.hdMediaNuxHelper;
        if (c71g != null) {
            c71g.A00(c0x0, this.lifecycleOwner, EnumC25899CIx.A02, new C22554AnZ(this, 30));
        }
    }

    public final C57162hE getAlbumHeaderHandle() {
        return this.albumHeaderHandle;
    }

    public final C57162hE getButtonContainerHandle() {
        return this.buttonContainerHandle;
    }

    public final C57162hE getMultiPickerHandle() {
        return this.multiPickerHandle;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0220  */
    @Override // p000X.InterfaceC163917lH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void render(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        boolean zA0V = C24750yX.A0V(c137236bs, interfaceC1518978u);
        C24750yX.A0G(capabilities, 2);
        BWI bwi = (BWI) interfaceC1518978u.AW9(BWI.class);
        DYf dYf = (DYf) interfaceC1518978u.AW9(DYf.class);
        this.colorStrategy.DI3(interfaceC1518978u);
        C25131Bqy c25131Bqy = null;
        C147186tn c147186tn = (C147186tn) interfaceC1518978u.AWb(C147186tn.class);
        int iBJu = c147186tn != null ? c147186tn.A00 : this.colorStrategy.BJu();
        C147186tn c147186tn2 = (C147186tn) interfaceC1518978u.AWb(C147186tn.class);
        int i = c147186tn2 != null ? c147186tn2.A02 : -6841697;
        boolean zHasFullOrPartialMediaPermissions = hasFullOrPartialMediaPermissions(dYf);
        boolean zHasOnlyPartialMediaPermission = hasOnlyPartialMediaPermission(dYf);
        C273418w c273418wA01 = C273318u.A01(c137236bs.A00, 66203);
        C149666y5 c149666y5 = this.backPressDelegate;
        FbUserSession fbUserSession = this.fbUserSession;
        C24750yX.A0G(fbUserSession, 0);
        c149666y5.A00 = fbUserSession;
        C149666y5 c149666y52 = this.backPressDelegate;
        C142506lZ c142506lZ = this.multipickerGalleryService;
        C24750yX.A0G(c142506lZ, 0);
        c149666y52.A04 = c142506lZ;
        C149666y5 c149666y53 = this.backPressDelegate;
        C142496lY c142496lY = this.galleryServiceUpdateProxy;
        C24750yX.A0G(c142496lY, 0);
        c149666y53.A02 = c142496lY;
        C149666y5 c149666y54 = this.backPressDelegate;
        C142486lX c142486lX = this.albumHeaderBackPressHideListTriggerProxy;
        C24750yX.A0G(c142486lX, 0);
        c149666y54.A01 = c142486lX;
        LithoView lithoView = this.headerView;
        FbUserSession fbUserSession2 = this.fbUserSession;
        InterfaceC30156EAq interfaceC30156EAq = this.colorStrategy;
        C0X0 c0x0 = this.fragmentManager;
        C142486lX c142486lX2 = this.albumHeaderBackPressHideListTriggerProxy;
        C142456lU c142456lU = this.albumListVisibilityTriggerProxy;
        C142446lT c142446lT = this.albumSelectionTriggerProxy;
        InterfaceC30106E8s interfaceC30106E8s = this.externalMediaFolderFactory;
        C142476lW c142476lW = this.hdToggleSelectionChangedProxy;
        C57162hE c57162hE = this.albumHeaderHandle;
        C18O.A1L(fbUserSession2, 2, interfaceC30156EAq);
        AbstractC93764aE.A14(c142486lX2, c142456lU, c142446lT);
        AbstractC22357AkI.A1Q(c142476lW, 12, c57162hE);
        C24835BmC c24835BmC = new C24835BmC();
        c24835BmC.A05 = c137236bs;
        c24835BmC.A03 = fbUserSession2;
        c24835BmC.A06 = interfaceC30156EAq;
        c24835BmC.A02 = c0x0;
        c24835BmC.A09 = c142486lX2;
        c24835BmC.A0A = c142456lU;
        c24835BmC.A08 = c142446lT;
        c24835BmC.A07 = interfaceC30106E8s;
        c24835BmC.A01 = iBJu;
        c24835BmC.A00 = i;
        c24835BmC.A0C = zHasFullOrPartialMediaPermissions;
        c24835BmC.A0B = c142476lW;
        c24835BmC.A04 = c57162hE;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A11(c24835BmC);
        LithoView lithoView2 = this.gridView;
        FbUserSession fbUserSession3 = this.fbUserSession;
        InterfaceC30156EAq interfaceC30156EAq2 = this.colorStrategy;
        C0X0 c0x02 = this.fragmentManager;
        EB8 eb8 = this.defaultCursorParams;
        EB8 eb82 = this.albumCursorParams;
        C142506lZ c142506lZ2 = this.multipickerGalleryService;
        C22423AlN c22423AlN = this.mediaItemEditRule;
        C22423AlN c22423AlN2 = this.mediaItemAddToRule;
        C22423AlN c22423AlN3 = this.mediaItemSendRule;
        InterfaceC30108E8u interfaceC30108E8u = this.eligibilityDecider;
        Function1 function1 = this.hdStickyToggleCallback;
        C71B c71b = this.expandableGalleryHdConfig;
        InterfaceC12750aj interfaceC12750aj = this.appName;
        C26920Clj c26920Clj = this.standaloneMediaPickerViewDelegate;
        C142456lU c142456lU2 = this.albumListVisibilityTriggerProxy;
        C142446lT c142446lT2 = this.albumSelectionTriggerProxy;
        C26089CRh c26089CRh = this.sendMediaAttachmentTriggerProxy;
        C142476lW c142476lW2 = this.hdToggleSelectionChangedProxy;
        C142496lY c142496lY2 = this.galleryServiceUpdateProxy;
        C57162hE c57162hE2 = this.multiPickerHandle;
        C57162hE c57162hE3 = this.albumHeaderHandle;
        C57162hE c57162hE4 = this.buttonContainerHandle;
        C146356sR c146356sR = this.textInputTriggerProxy;
        boolean z = this.isAIImagineEnabled;
        boolean z2 = this.enableCamera;
        boolean z3 = this.enableCameraPreview;
        C18O.A1L(fbUserSession3, 2, interfaceC30156EAq2);
        AbstractC22361AkM.A0z(6, eb8, eb82, c142506lZ2);
        C24750yX.A0G(interfaceC30108E8u, 12);
        AbstractC93764aE.A0l(15, c71b, dYf, interfaceC12750aj);
        C24750yX.A0G(c142456lU2, 20);
        AbstractC22357AkI.A1S(c142446lT2, 21, c26089CRh);
        AbstractC22360AkL.A1S(c142476lW2, c142496lY2);
        C24750yX.A0G(c57162hE2, 25);
        C24750yX.A0G(c57162hE3, 26);
        C24750yX.A0G(c57162hE4, 27);
        C24750yX.A0G(c146356sR, 28);
        C24862Bmd c24862Bmd = new C24862Bmd();
        c24862Bmd.A08 = c137236bs;
        c24862Bmd.A02 = fbUserSession3;
        c24862Bmd.A09 = interfaceC30156EAq2;
        c24862Bmd.A01 = c0x02;
        c24862Bmd.A00 = iBJu;
        c24862Bmd.A0N = eb8;
        c24862Bmd.A0M = eb82;
        c24862Bmd.A0O = c142506lZ2;
        c24862Bmd.A0B = c22423AlN;
        c24862Bmd.A0A = c22423AlN2;
        c24862Bmd.A0C = c22423AlN3;
        c24862Bmd.A0J = interfaceC30108E8u;
        c24862Bmd.A0V = zHasOnlyPartialMediaPermission;
        c24862Bmd.A0Q = function1;
        c24862Bmd.A0D = c71b;
        c24862Bmd.A0K = dYf;
        c24862Bmd.A0P = interfaceC12750aj;
        c24862Bmd.A0T = zHasFullOrPartialMediaPermissions;
        c24862Bmd.A06 = c26920Clj;
        c24862Bmd.A0F = c142456lU2;
        c24862Bmd.A0E = c142446lT2;
        c24862Bmd.A0H = c26089CRh;
        c24862Bmd.A0G = c142476lW2;
        c24862Bmd.A0I = c142496lY2;
        c24862Bmd.A05 = c57162hE2;
        c24862Bmd.A03 = c57162hE3;
        c24862Bmd.A04 = c57162hE4;
        c24862Bmd.A0L = c146356sR;
        c24862Bmd.A0U = z;
        c24862Bmd.A07 = capabilities;
        c24862Bmd.A0R = z2;
        c24862Bmd.A0S = z3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView2.A11(c24862Bmd);
        LithoView lithoView3 = this.footerView;
        C147186tn c147186tn3 = (C147186tn) interfaceC1518978u.AWb(C147186tn.class);
        if (c147186tn3 != null) {
            FbUserSession fbUserSession4 = this.fbUserSession;
            C0X0 c0x03 = this.fragmentManager;
            C142506lZ c142506lZ3 = this.multipickerGalleryService;
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c273418wA01);
            C26089CRh c26089CRh2 = this.sendMediaAttachmentTriggerProxy;
            C146356sR c146356sR2 = this.textInputTriggerProxy;
            C194979Hm c194979Hm = this.viewOnceGalleryConfig;
            if (c194979Hm != null) {
                boolean z4 = c194979Hm.A00 == zA0V;
                CT3 ct3 = this.viewOnceToggleSelectionProxy;
                E99 e99 = this.viewOnceMessageNuxHelper;
                InterfaceC30041E6e interfaceC30041E6e = this.standaloneMediaPickerComponentListener;
                C18O.A1M(bwi, 2, fbUserSession4);
                C24750yX.A0G(c142506lZ3, 6);
                AbstractC22362AkN.A1U(migColorSchemeA0o, c26089CRh2, c146356sR2);
                C24750yX.A0G(ct3, 11);
                c25131Bqy = new C25131Bqy();
                c25131Bqy.A05 = c137236bs;
                c25131Bqy.A03 = bwi;
                c25131Bqy.A09 = c147186tn3;
                c25131Bqy.A01 = fbUserSession4;
                c25131Bqy.A00 = c0x03;
                c25131Bqy.A0A = c142506lZ3;
                c25131Bqy.A04 = migColorSchemeA0o;
                c25131Bqy.A06 = c26089CRh2;
                c25131Bqy.A08 = c146356sR2;
                c25131Bqy.A0C = z4;
                c25131Bqy.A07 = ct3;
                c25131Bqy.A0B = e99;
                c25131Bqy.A02 = interfaceC30041E6e;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        lithoView3.A11(c25131Bqy);
        C0X0 c0x04 = this.fragmentManager;
        if (c0x04 == null || !this.expandableGalleryHdConfig.A01) {
            return;
        }
        maybeShowHdVideosNuxOnGalleryOpen(this.fbUserSession, c0x04);
    }

    @Override // p000X.InterfaceC163917lH
    public /* synthetic */ void renderSync(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        C80I.A00(capabilities, interfaceC1518978u, c137236bs, this);
    }

    public /* synthetic */ StandaloneMediaPickerComposerRenderer(AbstractC26038CPh abstractC26038CPh, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC26038CPh);
        throw C0RU.createAndThrow();
    }
}
