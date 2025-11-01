package p000X;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.avatar.socialstickers.p026ui.SocialStickersDisclaimerFragment;
import com.facebook.messaging.avatar.stickersuggestions.datasource.IntentStickerFetcher;
import com.facebook.messaging.avatar.stickersuggestions.datasource.TheOneStickerFetcher;
import com.facebook.messaging.avatar.style2.p027ui.AutoMigrationBannerFragment;
import com.facebook.messaging.business.ads.orderhistory.plugins.threadorderhistory.threadsettingssecondarydata.ThreadSettingsPlacedOrdersInfoData;
import com.facebook.messaging.business.agent.plugins.biim.takeoverbottomsheet.AiAgentTakeOverBottomSheetDialogFragment;
import com.facebook.messaging.business.bmcconversionfoundations.buyerviewcatalog.plugins.entrypoint.dataload.BuyerViewCatalogEntrypointDataLoad;
import com.facebook.messaging.business.businesschatdisclosure.p030ui.BusinessChatDisclosureFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.CanvasOverlayCropViewFragment;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.user.model.Name;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Anc */
/* loaded from: classes6.dex */
public final class C22557Anc extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f966$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22557Anc(Object obj, int i) {
        super(1);
        this.f966$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj, C22557Anc c22557Anc) {
        C24750yX.A0G(obj, 0);
        return c22557Anc.A00;
    }

    public static C22557Anc A01(Object obj, int i) {
        return new C22557Anc(obj, i);
    }

    private final void A02(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        try {
            C34131G8i c34131G8i = ((ThreadSettingsPlacedOrdersInfoData) this.A00).A06;
            CRQ crq = new CRQ();
            crq.A00 = immutableList;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c34131G8i.A00(crq, null);
        } catch (IllegalArgumentException e) {
            C18960nH.A0H("ThreadSettingsPlacedOrdersInfoData", "Error calling change notifier for business order history", e);
        }
    }

    private final void A03(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        try {
            C34131G8i c34131G8i = ((ThreadSettingsPlacedOrdersInfoData) this.A00).A06;
            CRQ crq = new CRQ();
            crq.A00 = immutableList;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c34131G8i.A00(crq, null);
        } catch (IllegalArgumentException e) {
            C18960nH.A0H("ThreadSettingsPlacedOrdersInfoData", "Error calling change notifier for consumer order history", e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:608:0x093a, code lost:
    
        if (r9 < 90.0f) goto L609;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x0924  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x0933  */
    /* JADX WARN: Type inference failed for: r2v15, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v28, types: [com.facebook.messaging.avatar.socialstickers.ui.SocialStickersDisclaimerFragment] */
    /* JADX WARN: Type inference failed for: r2v29, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r2v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v31, types: [X.CL5] */
    /* JADX WARN: Type inference failed for: r2v32, types: [X.CL5] */
    /* JADX WARN: Type inference failed for: r5v26, types: [X.CL5[]] */
    /* JADX WARN: Type inference failed for: r7v11, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r7v12, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r7v14, types: [kotlin.jvm.functions.Function1] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        double dCeil;
        Function0 function0;
        C62112rg c62112rgA0A;
        String str;
        C140646i2 c140646i2;
        int iA0s;
        CharSequence string;
        Long lA0g;
        ?? A0t;
        String strA03;
        AnonymousClass794 anonymousClass794;
        int i;
        C273418w c273418w;
        AutoMigrationBannerFragment autoMigrationBannerFragment;
        boolean z2;
        ?? r7;
        ?? ValueOf;
        Long l;
        C27345Ct4 c27345Ct4;
        C6F9 c6f9;
        InterfaceC56121RwM interfaceC56121RwM;
        Uri uri;
        Window window;
        Object c140656i3 = obj;
        switch (this.f966$t) {
            case 0:
                function0 = ((C24581Bi6) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case 1:
            case 28:
            case 29:
            default:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 2:
                C24754Bkt c24754Bkt = (C24754Bkt) this.A00;
                C27433Cv1 c27433Cv1 = (C27433Cv1) C273418w.A0D(c24754Bkt.A03);
                C273418w.A0G(c24754Bkt.A02);
                boolean zA1X = C18N.A1X(C1CO.A05(c24754Bkt.A01), 72343376866977690L);
                c62112rgA0A = C18O.A0A(C273418w.A03(c27433Cv1.A00), C18M.A00(1739));
                if (c62112rgA0A.isSampled()) {
                    B16 b16 = new B16();
                    b16.A01(C2KN.A0P, "major_surface");
                    b16.A01(C2KO.A0w, "minor_surface");
                    b16.A01(EnumC131656Hr.A0P, "entry_point");
                    B17 b17 = new B17();
                    AbstractC22352AkD.A1A(C2KS.A12, b17);
                    long jA07 = AbstractC93754aD.A07(zA1X ? 1 : 0);
                    c62112rgA0A.A0B();
                    C62112rg.A01(b16, b17, c62112rgA0A);
                    c62112rgA0A.A6X("default_share_to_feed", Long.valueOf(jA07));
                    c62112rgA0A.Beo();
                }
                return C0Es.A00;
            case 3:
                function0 = ((C24754Bkt) this.A00).A06;
                function0.invoke();
                return C0Es.A00;
            case 4:
                boolean zA1U = AnonymousClass001.A1U(c140656i3);
                B50 b50 = (B50) this.A00;
                C23126Axd c23126Axd = b50.A02;
                if (c23126Axd == null) {
                    str = "viewModel";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                AbstractC22353AkE.A1C((C22G) c23126Axd.A03.getValue(), c23126Axd.A01, zA1U);
                C0K4 c0k4 = b50.A09;
                ((LithoView) c0k4.getValue()).A10(b50.A1X(AbstractC22352AkD.A0O((LithoView) c0k4.getValue())));
                return C0Es.A00;
            case 5:
                MediaResource mediaResource = (MediaResource) c140656i3;
                if (mediaResource != null && (uri = mediaResource.A0G) != null) {
                    B4F b4f = (B4F) this.A00;
                    CanvasOverlayCropViewFragment canvasOverlayCropViewFragmentA06 = (CanvasOverlayCropViewFragment) b4f.getParentFragmentManager().A0a("montage crop view");
                    b4f.A05 = canvasOverlayCropViewFragmentA06;
                    if (canvasOverlayCropViewFragmentA06 == null) {
                        canvasOverlayCropViewFragmentA06 = CanvasOverlayCropViewFragment.A06(null, uri, null, C0RG.A01);
                        b4f.A05 = canvasOverlayCropViewFragmentA06;
                    }
                    if (canvasOverlayCropViewFragmentA06 != null) {
                        Dialog dialog = canvasOverlayCropViewFragmentA06.mDialog;
                        if (dialog == null || !dialog.isShowing()) {
                            C93814aK c93814aK = b4f.A02;
                            if (c93814aK == null) {
                                str = "viewOrientationLockHelper";
                                C24750yX.A0O(str);
                                throw C0RU.createAndThrow();
                            }
                            c93814aK.A02();
                            FragmentActivity activity = b4f.getActivity();
                            if (activity != null && (window = activity.getWindow()) != null) {
                                window.setFlags(5381, 5381);
                            }
                            canvasOverlayCropViewFragmentA06.A0x(b4f.getParentFragmentManager(), "montage crop view");
                        }
                        canvasOverlayCropViewFragmentA06.A0A = b4f.A09;
                    }
                }
                C273418w.A0C(((C27742D2d) ((B4F) this.A00).A0A.getValue()).A00).markerPoint(744822533, "PHOTO_SELECTED");
                return C0Es.A00;
            case 6:
                boolean zA1U2 = AnonymousClass001.A1U(c140656i3);
                C2C0 c2c0 = (C2C0) this.A00;
                C41799Jnm c41799Jnm = (C41799Jnm) c2c0.A08.getValue();
                Context contextRequireContext = c2c0.requireContext();
                if (zA1U2) {
                    c41799Jnm.A03(contextRequireContext);
                    C2C0.A01(c2c0);
                } else {
                    c41799Jnm.A02(contextRequireContext);
                    ((C93814aK) c2c0.A0E.getValue()).A05(-1);
                }
                return C0Es.A00;
            case 7:
                EnumC39923Ix6 enumC39923Ix6 = (EnumC39923Ix6) c140656i3;
                C2C0 c2c02 = (C2C0) A00(enumC39923Ix6, this);
                EnumC39923Ix6 enumC39923Ix62 = c2c02.A01;
                if (enumC39923Ix62 == null) {
                    c2c02.A01 = enumC39923Ix6;
                    enumC39923Ix62 = enumC39923Ix6;
                }
                int i2 = enumC39923Ix6.degrees;
                if (i2 % 180 != 0) {
                    i2 -= 180;
                }
                double d = enumC39923Ix62.degrees;
                if (d % 180.0d != 0.0d) {
                    d -= 180.0d;
                }
                ((C113475Ty) c2c02.A0B.getValue()).A07(i2 - d);
                return C0Es.A00;
            case 8:
                File file = (File) c140656i3;
                C24750yX.A0G(file, 0);
                C2C0 c2c03 = (C2C0) this.A00;
                C0K4 c0k42 = c2c03.A0D;
                C273418w.A0C(((C27742D2d) c0k42.getValue()).A00).markerPoint(744822533, "PHOTO_TAKEN");
                InterfaceC875145m interfaceC875145mA0J = AbstractC22356AkH.A0J(c2c03);
                B50 b502 = new B50();
                AbstractC22362AkN.A1A(b502, "from_gallery", false, C18N.A17("photo_uri", Uri.fromFile(file)));
                interfaceC875145mA0J.CqG(b502, B50.__redex_internal_original_name);
                C273418w.A0C(((C27742D2d) c0k42.getValue()).A00).markerPoint(744822533, "PHOTO_PREVIEWED");
                return C0Es.A00;
            case 9:
                C6F9 c6f92 = (C6F9) c140656i3;
                c27345Ct4 = (C27345Ct4) A00(c6f92, this);
                c27345Ct4.A07 = c6f92;
                c6f9 = c27345Ct4.A07;
                if (c6f9 != null && (interfaceC56121RwM = c6f9.A02) != null) {
                    interfaceC56121RwM.CiO();
                }
                if (c27345Ct4.A07 != null && c27345Ct4.A06 != null) {
                    function0 = c27345Ct4.A05;
                    function0.invoke();
                }
                return C0Es.A00;
            case 10:
                C6F9 c6f93 = (C6F9) c140656i3;
                c27345Ct4 = (C27345Ct4) A00(c6f93, this);
                c27345Ct4.A06 = c6f93;
                c6f9 = c27345Ct4.A06;
                if (c6f9 != null) {
                    interfaceC56121RwM.CiO();
                    break;
                }
                if (c27345Ct4.A07 != null) {
                    function0 = c27345Ct4.A05;
                    function0.invoke();
                    break;
                }
                return C0Es.A00;
            case 11:
                C112665Pu c112665Pu = (C112665Pu) c140656i3;
                C24750yX.A0G(c112665Pu, 0);
                c112665Pu.A01().getParent().requestDisallowInterceptTouchEvent(true);
                C27336Csu c27336Csu = (C27336Csu) this.A00;
                MotionEvent motionEventA00 = c112665Pu.A00();
                Function0 function02 = c27336Csu.A04;
                if (AbstractC165627oS.A1a(function02) && motionEventA00.getAction() == 0) {
                    c27336Csu.A00 = 0.0f;
                    C27768D3d c27768D3d = c27336Csu.A03;
                    c27768D3d.A00.removeCallbacks(c27768D3d.A07);
                    C113475Ty c113475Ty = c27768D3d.A02;
                    c113475Ty.A09(c27768D3d.A06);
                    c113475Ty.A05 = c113475Ty.A0C() ? false : true;
                    C113475Ty c113475Ty2 = c27768D3d.A04;
                    c113475Ty2.A05 = true;
                    c113475Ty2.A07(0.9d);
                    C113475Ty c113475Ty3 = c27768D3d.A03;
                    c113475Ty3.A05 = true;
                    c113475Ty3.A07(0.0d);
                }
                c27336Csu.A02.onTouchEvent(motionEventA00);
                if (AbstractC165627oS.A1a(function02) && (motionEventA00.getAction() == 1 || motionEventA00.getAction() == 3)) {
                    float f = c27336Csu.A00;
                    float fAbs = Math.abs(f) / (c27336Csu.A01 * 3);
                    if (fAbs > 0.5f) {
                        fAbs = 0.5f;
                    }
                    float fSignum = fAbs * Math.signum(f);
                    C27768D3d c27768D3d2 = c27336Csu.A03;
                    C113475Ty c113475Ty4 = c27768D3d2.A04;
                    c113475Ty4.A05 = false;
                    c113475Ty4.A07(1.0d);
                    C113475Ty c113475Ty5 = c27768D3d2.A02;
                    c113475Ty5.A05 = false;
                    double d2 = c113475Ty5.A09.A00;
                    float f2 = (float) d2;
                    float fSignum2 = Math.signum(f2) * (Math.abs(f2) % 1.0f) * 180.0f;
                    if (fSignum2 != 0.0f) {
                        if (fSignum > 0.0f) {
                            dCeil = d2 % 1.0d != 0.0d ? d2 + 1.0d : Math.ceil(d2);
                            c113475Ty5.A07(dCeil);
                            c27336Csu.A05.invoke();
                        } else {
                            if (fSignum >= 0.0f) {
                                if (fSignum2 < 90.0f && (fSignum2 >= 0.0f || fSignum2 < -90.0f)) {
                                    break;
                                }
                                if (d2 % 1.0d != 0.0d) {
                                }
                                c113475Ty5.A07(dCeil);
                                c27336Csu.A05.invoke();
                            }
                            dCeil = d2 % 1.0d == 0.0d ? d2 - 1.0d : Math.floor(d2);
                            c113475Ty5.A07(dCeil);
                            c27336Csu.A05.invoke();
                        }
                        return Boolean.valueOf(z);
                    }
                }
                z = true;
                return Boolean.valueOf(z);
            case 12:
            case 13:
                AbstractC22352AkD.A1T(this.A00);
                return C0Es.A00;
            case 14:
                function0 = ((IKZ) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case 15:
            case 16:
            case 23:
                View.OnClickListener onClickListener = (View.OnClickListener) this.A00;
                if (onClickListener != null) {
                    onClickListener.onClick(null);
                }
                return C0Es.A00;
            case 17:
                InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) c140656i3;
                C170317xO c170317xO = (C170317xO) A00(interfaceC164647mX, this);
                ((C209039wd) C273418w.A0D(c170317xO.A03)).A03.clear();
                StickerPackMetadata stickerPackMetadata = (StickerPackMetadata) interfaceC164647mX.B09(C5WU.A00);
                C273418w.A0G(c170317xO.A04);
                FbUserSession fbUserSession = c170317xO.A00;
                Integer num = null;
                if (stickerPackMetadata != null) {
                    num = stickerPackMetadata.A01;
                    l = stickerPackMetadata.A02;
                } else {
                    l = null;
                }
                D1B.A00(fbUserSession, Boolean.valueOf(((AbstractC187088rA) interfaceC164647mX).A0F), num, l, true);
                C170327xP c170327xP = c170317xO.A05;
                Context context = (Context) c170327xP.A03.get();
                if (context != null && c170327xP.A00 != null) {
                    C273418w.A0G(c170327xP.A01);
                    C41961JsW c41961JsW = (C41961JsW) AbstractC272018e.A05(132830);
                    JU8 ju8 = new JU8();
                    ju8.A04 = "update_avatar_nux";
                    ju8.A07 = "mux_upsell_chat_sticker_share";
                    ju8.A03 = "editor";
                    ju8.A02 = "https://messenger.com/avatar/edit/update";
                    c41961JsW.A03(context, new JYF(ju8));
                }
                return C0Es.A00;
            case 18:
                boolean zA1U3 = AnonymousClass001.A1U(c140656i3);
                C6T c6t = (C6T) this.A00;
                c6t.A01 = zA1U3 ? TriState.YES : TriState.NO;
                FragmentActivity activity2 = c6t.getActivity();
                if (activity2 != null) {
                    activity2.runOnUiThread(new RunnableC28585DdD(c6t));
                }
                return C0Es.A00;
            case 19:
                List list = (List) c140656i3;
                C24750yX.A0G(list, 0);
                if (!list.isEmpty()) {
                    C141806kE.A00((C141806kE) this.A00, C18N.A0w(list, 0));
                }
                return C0Es.A00;
            case 20:
                C141366jS c141366jS = (C141366jS) c140656i3;
                r7 = (Function1) this.A00;
                Integer numValueOf = c141366jS != null ? Integer.valueOf(c141366jS.A00) : null;
                ?? Values = CL5.values();
                int length = Values.length;
                int i3 = 0;
                while (true) {
                    if (i3 < length) {
                        ValueOf = Values[i3];
                        int i4 = ValueOf.value;
                        if (numValueOf == null || i4 != numValueOf.intValue()) {
                            i3++;
                        }
                    } else {
                        ValueOf = CL5.A05;
                    }
                }
                r7.invoke(ValueOf);
                return C0Es.A00;
            case 21:
                C141366jS c141366jS2 = (C141366jS) c140656i3;
                if (c141366jS2 == null || !c141366jS2.A06) {
                    z2 = false;
                    r7 = (Function1) this.A00;
                    ValueOf = Boolean.valueOf(z2);
                    r7.invoke(ValueOf);
                } else {
                    z2 = true;
                    if (!c141366jS2.A05) {
                    }
                    r7 = (Function1) this.A00;
                    ValueOf = Boolean.valueOf(z2);
                    r7.invoke(ValueOf);
                }
                return C0Es.A00;
            case 22:
                ?? r2 = ((C24328Be1) this.A00).A01.A00;
                Integer num2 = C0RG.A0C;
                C26290Caz c26290Caz = SocialStickersDisclaimerFragment.A05;
                r2.A02 = num2;
                autoMigrationBannerFragment = r2;
                autoMigrationBannerFragment.A0z();
                return C0Es.A00;
            case 24:
                CL5 cl5 = (CL5) c140656i3;
                C23121AxX c23121AxX = (C23121AxX) A00(cl5, this);
                if (c23121AxX.A05 == null) {
                    c23121AxX.A05 = cl5;
                }
                c23121AxX.A03.A00(c23121AxX.A01, cl5);
                return C0Es.A00;
            case 25:
                Throwable th = (Throwable) c140656i3;
                IntentStickerFetcher intentStickerFetcher = (IntentStickerFetcher) A00(th, this);
                i = 192481029;
                C273418w.A0C(intentStickerFetcher.A04).markerAnnotate(192481029, "fail_reason", th.getMessage());
                c273418w = intentStickerFetcher.A04;
                C273418w.A0C(c273418w).markerEnd(i, (short) 3);
                return C0Es.A00;
            case 26:
                Throwable th2 = (Throwable) c140656i3;
                TheOneStickerFetcher theOneStickerFetcher = (TheOneStickerFetcher) A00(th2, this);
                i = 192490478;
                C273418w.A0C(theOneStickerFetcher.A04).markerAnnotate(192490478, "fail_reason", th2.getMessage());
                c273418w = theOneStickerFetcher.A04;
                C273418w.A0C(c273418w).markerEnd(i, (short) 3);
                return C0Es.A00;
            case 27:
                C24969BoM c24969BoM = (C24969BoM) this.A00;
                int[] iArr = C24969BoM.A04;
                autoMigrationBannerFragment = c24969BoM.A01;
                autoMigrationBannerFragment.A0z();
                return C0Es.A00;
            case 30:
                c140656i3 = (InterfaceC161587hM) c140656i3;
                AnonymousClass622 anonymousClass622 = (AnonymousClass622) this.A00;
                AnonymousClass289 anonymousClass289 = AnonymousClass622.A07;
                C273418w c273418wA0G = AbstractC22354AkF.A0G();
                ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) anonymousClass622.A03.A00(ThreadViewAiBotParamsMetadata.A10);
                anonymousClass794 = anonymousClass622;
                if (threadViewAiBotParamsMetadata != null) {
                    anonymousClass794 = anonymousClass622;
                    if (threadViewAiBotParamsMetadata.A0P) {
                        C273418w.A0G(c273418wA0G);
                        boolean zA1X2 = C18N.A1X(C1CO.A0B(anonymousClass622.A00, 0), 2342168481099635218L);
                        anonymousClass794 = anonymousClass622;
                        anonymousClass794 = anonymousClass622;
                        if (zA1X2 && c140656i3 != null) {
                            anonymousClass794 = anonymousClass622;
                            if (c140656i3 instanceof C140656i3) {
                                MigColorScheme migColorSchemeA0h = AbstractC22354AkF.A0h(C18N.A0D(), 66204);
                                DWN dwn = (DWN) c140656i3;
                                C174088Ay c174088Ay = dwn.A02;
                                C2N6.A06(c174088Ay);
                                Drawable drawable = c174088Ay.A01;
                                int i5 = c174088Ay.A00;
                                View.OnClickListener onClickListener2 = c174088Ay.A02;
                                String str2 = c174088Ay.A0I;
                                boolean z3 = c174088Ay.A0P;
                                Long l2 = c174088Ay.A0G;
                                String str3 = c174088Ay.A0J;
                                String str4 = c174088Ay.A0K;
                                Long l3 = c174088Ay.A0H;
                                String str5 = c174088Ay.A0L;
                                String str6 = c174088Ay.A0M;
                                View.OnClickListener onClickListener3 = c174088Ay.A03;
                                Integer num3 = c174088Ay.A0E;
                                HeterogeneousMap heterogeneousMap = c174088Ay.A08;
                                EnumC34131dQ enumC34131dQ = c174088Ay.A04;
                                Boolean bool = c174088Ay.A0A;
                                String str7 = c174088Ay.A0N;
                                C29V c29v = c174088Ay.A05;
                                Integer num4 = c174088Ay.A0F;
                                C29T c29t = c174088Ay.A06;
                                HashSet hashSet = new HashSet(c174088Ay.A0O);
                                C2N6.A07(migColorSchemeA0h, "colorScheme");
                                Integer numValueOf2 = Integer.valueOf(migColorSchemeA0h.BCC());
                                Float fValueOf = Float.valueOf(20.0f);
                                Boolean boolA0K = AnonymousClass001.A0K();
                                c140656i3 = new C140656i3(new C174088Ay(drawable, onClickListener2, onClickListener3, enumC34131dQ, c29v, c29t, migColorSchemeA0h, heterogeneousMap, boolA0K, bool, boolA0K, fValueOf, numValueOf2, num3, num4, l2, l3, str2, str3, str4, str5, str6, str7, hashSet, i5, z3), dwn.A03, dwn.A06, false);
                                anonymousClass794 = anonymousClass622;
                            }
                        }
                    }
                }
                anonymousClass794.A09(c140656i3);
                return C0Es.A00;
            case 31:
                AnonymousClass794 anonymousClass7942 = (AnonymousClass794) this.A00;
                AnonymousClass289 anonymousClass2892 = C5OH.A0A;
                anonymousClass794 = anonymousClass7942;
                anonymousClass794.A09(c140656i3);
                return C0Es.A00;
            case 32:
                InterfaceC161587hM interfaceC161587hM = (InterfaceC161587hM) c140656i3;
                C140376hY c140376hY = (C140376hY) this.A00;
                AnonymousClass289 anonymousClass2893 = C140376hY.A0C;
                if (c140376hY.A0A) {
                    c140376hY.A09(null);
                } else if (!c140376hY.A09) {
                    c140376hY.A05 = interfaceC161587hM;
                    C140376hY.A00(c140376hY, interfaceC161587hM);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C2C1 c2c1 = (C2C1) c140656i3;
                C5OE c5oe = (C5OE) this.A00;
                if (c2c1 != null) {
                    ImmutableList immutableList = c2c1.A02;
                    A0t = AnonymousClass001.A0t();
                    Iterator it = immutableList.iterator();
                    while (it.hasNext()) {
                        Name name = C18N.A0Z(it).A0a;
                        if (name != null && (strA03 = name.A03()) != null) {
                            A0t.add(strA03);
                        }
                    }
                } else {
                    A0t = C17700kr.A00;
                }
                c5oe.A02 = A0t;
                C5OE.A00(c5oe);
                return C0Es.A00;
            case 34:
                InterfaceC161587hM interfaceC161587hM2 = (InterfaceC161587hM) c140656i3;
                C1281961x c1281961x = (C1281961x) this.A00;
                AnonymousClass289 anonymousClass2894 = C1281961x.A08;
                if ((interfaceC161587hM2 instanceof C140646i2) && (c140646i2 = (C140646i2) interfaceC161587hM2) != null) {
                    C140646i2 c140646i22 = c1281961x.A01;
                    if (c140646i22 != null) {
                        if (C24750yX.areEqual(c140646i22.A03, c140646i2.A03)) {
                            C140646i2 c140646i23 = c1281961x.A01;
                            if (C24750yX.areEqual(c140646i23 != null ? c140646i23.A06 : null, c140646i2.A06)) {
                                C140646i2 c140646i24 = c1281961x.A01;
                                String str8 = c140646i24 != null ? c140646i24.A02.A0N : null;
                                C174088Ay c174088Ay2 = c140646i2.A02;
                                if (C24750yX.areEqual(str8, c174088Ay2.A0N)) {
                                    C140646i2 c140646i25 = c1281961x.A01;
                                    if (!C24750yX.areEqual(c140646i25 != null ? c140646i25.A02.A0A : null, c174088Ay2.A0A)) {
                                    }
                                }
                            }
                        } else {
                            c1281961x.A01 = c140646i2;
                            C174088Ay c174088Ay3 = c140646i2.A02;
                            C2N6.A06(c174088Ay3);
                            Drawable drawable2 = c174088Ay3.A01;
                            Integer num5 = c174088Ay3.A0D;
                            int i6 = c174088Ay3.A00;
                            View.OnClickListener onClickListener4 = c174088Ay3.A02;
                            String str9 = c174088Ay3.A0I;
                            MigColorScheme migColorScheme = c174088Ay3.A07;
                            Float f3 = c174088Ay3.A0C;
                            boolean z4 = c174088Ay3.A0P;
                            Long l4 = c174088Ay3.A0G;
                            String str10 = c174088Ay3.A0J;
                            String str11 = c174088Ay3.A0K;
                            Long l5 = c174088Ay3.A0H;
                            String str12 = c174088Ay3.A0L;
                            String str13 = c174088Ay3.A0M;
                            View.OnClickListener onClickListener5 = c174088Ay3.A03;
                            Integer num6 = c174088Ay3.A0E;
                            HeterogeneousMap heterogeneousMap2 = c174088Ay3.A08;
                            EnumC34131dQ enumC34131dQ2 = c174088Ay3.A04;
                            Boolean bool2 = c174088Ay3.A09;
                            Boolean bool3 = c174088Ay3.A0A;
                            Boolean bool4 = c174088Ay3.A0B;
                            String strLocaleSafe = c174088Ay3.A0N;
                            C29V c29v2 = c174088Ay3.A05;
                            C29T c29t2 = c174088Ay3.A06;
                            HashSet hashSet2 = new HashSet(c174088Ay3.A0O);
                            C24750yX.A0C(strLocaleSafe);
                            if (strLocaleSafe.length() > 0) {
                                c29t2 = C29T.A05;
                                c29v2 = C29V.A0B;
                                iA0s = 1;
                            } else {
                                iA0s = AbstractC22354AkF.A0s();
                            }
                            CharSequence charSequence = c140646i2.A03;
                            String str14 = c140646i2.A05;
                            if (C24750yX.areEqual(str14, "audio")) {
                                if (AbstractC18180ln.A0g(strLocaleSafe) != null) {
                                    int iA01 = C09670Ly.A01(r0.longValue() / 1000.0f);
                                    strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%d:%02d", Integer.valueOf(iA01 / 60), Integer.valueOf(iA01 % 60));
                                    C2N6.A07(strLocaleSafe, "text");
                                }
                            } else if (C24750yX.areEqual(str14, "gif") || C24750yX.areEqual(str14, "sticker")) {
                                AbstractC272018e.A05(68109);
                                if (!C18N.A1X(C1CO.A05(c1281961x.A00), 72341903693389728L)) {
                                    if (C24750yX.areEqual(str14, "image") || C24750yX.areEqual(str14, "video_message")) {
                                        AbstractC272018e.A05(68109);
                                        if (C18N.A1X(C1CO.A05(c1281961x.A00), 72341903693586337L)) {
                                            string = "ls://circleicon?icon=pushpin&iconColor=staticwhite&circleColor=secondary";
                                        }
                                        C174088Ay c174088Ay4 = new C174088Ay(drawable2, onClickListener4, onClickListener5, enumC34131dQ2, c29v2, c29t2, migColorScheme, heterogeneousMap2, bool2, bool3, bool4, f3, num5, num6, iA0s, l4, l5, str9, str10, str11, str12, str13, strLocaleSafe, hashSet2, i6, z4);
                                        String str15 = c140646i2.A06;
                                        if (string == null) {
                                            string = charSequence;
                                        }
                                        c1281961x.A09(new C140646i2(C29V.A09, C29T.A03, c174088Ay4, string, 1, str15, str14));
                                        C7JW c7jw = (C7JW) c174088Ay3.A00().A00(C7JW.A04);
                                        String str16 = c7jw != null ? c7jw.A01 : null;
                                        if (!c1281961x.A05.getAndSet(true)) {
                                            C27621Cym c27621Cym = (C27621Cym) AbstractC272018e.A05(83228);
                                            ThreadKey threadKey = c1281961x.A02;
                                            C24750yX.A0G(threadKey, 1);
                                            c62112rgA0A = C18O.A0A(C273418w.A03(c27621Cym.A00), "pin_banner_impression");
                                            if (c62112rgA0A.isSampled()) {
                                                B2A b2a = new B2A();
                                                b2a.A01(EnumC26007CNh.PINNED_BANNER, Property.SYMBOL_Z_ORDER_SOURCE);
                                                AbstractC22363AkO.A1D(b2a, threadKey, AbstractC22362AkN.A04(EnumC26011CNl.PIN_BANNER_IMPRESSION, b2a, threadKey));
                                                if (str16 != null) {
                                                    b2a.A07("message_id", str16);
                                                }
                                                if (str14 != null) {
                                                    b2a.A07("message_type", str14);
                                                }
                                                c62112rgA0A.A7h(b2a, "pinned_message");
                                                c62112rgA0A.Beo();
                                            }
                                        }
                                    }
                                    if (charSequence != null && AbstractC18130li.A08(charSequence, "tam-attachment://", 0, false) >= 0) {
                                        String string2 = charSequence.toString();
                                        string = null;
                                        int iA08 = AbstractC18130li.A08(string2, AbstractC165597oP.A00(497), 0, false);
                                        int iA04 = AbstractC18130li.A04(string2, '?', 0);
                                        if (iA08 >= 0 && iA04 >= 0 && (lA0g = AbstractC18180ln.A0g(C24750yX.A05(string2, 17, iA04))) != null) {
                                            string = c1281961x.A03.A01(null, AbstractC93734aB.A18(string2, iA08 + 14), null, lA0g.longValue()).toString();
                                        }
                                    }
                                    C174088Ay c174088Ay42 = new C174088Ay(drawable2, onClickListener4, onClickListener5, enumC34131dQ2, c29v2, c29t2, migColorScheme, heterogeneousMap2, bool2, bool3, bool4, f3, num5, num6, iA0s, l4, l5, str9, str10, str11, str12, str13, strLocaleSafe, hashSet2, i6, z4);
                                    String str152 = c140646i2.A06;
                                    if (string == null) {
                                    }
                                    c1281961x.A09(new C140646i2(C29V.A09, C29T.A03, c174088Ay42, string, 1, str152, str14));
                                    C7JW c7jw2 = (C7JW) c174088Ay3.A00().A00(C7JW.A04);
                                    if (c7jw2 != null) {
                                    }
                                    if (!c1281961x.A05.getAndSet(true)) {
                                    }
                                }
                            }
                            string = null;
                            C174088Ay c174088Ay422 = new C174088Ay(drawable2, onClickListener4, onClickListener5, enumC34131dQ2, c29v2, c29t2, migColorScheme, heterogeneousMap2, bool2, bool3, bool4, f3, num5, num6, iA0s, l4, l5, str9, str10, str11, str12, str13, strLocaleSafe, hashSet2, i6, z4);
                            String str1522 = c140646i2.A06;
                            if (string == null) {
                            }
                            c1281961x.A09(new C140646i2(C29V.A09, C29T.A03, c174088Ay422, string, 1, str1522, str14));
                            C7JW c7jw22 = (C7JW) c174088Ay3.A00().A00(C7JW.A04);
                            if (c7jw22 != null) {
                            }
                            if (!c1281961x.A05.getAndSet(true)) {
                            }
                        }
                    }
                } else if (c1281961x.A01 != null) {
                    c1281961x.A09(null);
                    c1281961x.A01 = null;
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                EVi eVi = (EVi) this.A00;
                ThreadKey threadKey2 = (ThreadKey) eVi.requireActivity().getIntent().getParcelableExtra("thread_key");
                if (threadKey2 != null) {
                    C112495Pa c112495Pa = (C112495Pa) C273418w.A0D(eVi.A02);
                    FbUserSession fbUserSession2 = eVi.A00;
                    if (fbUserSession2 == null) {
                        str = "fbUserSession";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    c112495Pa.A05(fbUserSession2, threadKey2, "navigate_to_app_inbox_from_bubbles_inbox");
                }
                AbstractC22359AkK.A0q().A06().A0B(eVi.getContext(), AbstractC93734aB.A0D(AbstractC93734aB.A0G("fb-messenger://threads")));
                return C0Es.A00;
            case 36:
                A02((ImmutableList) c140656i3);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                A03((ImmutableList) c140656i3);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                function0 = ((C25034BpP) this.A00).A05;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                AiAgentTakeOverBottomSheetDialogFragment.A06(((C24182Bbf) this.A00).A01.A00, "impression", null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                AbstractC22352AkD.A1V(A00(c140656i3, this), c140656i3);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                function0 = ((C24987Boe) this.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                function0 = ((C24987Boe) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                function0 = ((C24987Boe) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case 44:
                ((BuyerViewCatalogEntrypointDataLoad) this.A00).A03.A02(new C181938hI(((Boolean) c140656i3).booleanValue()));
                return C0Es.A00;
            case 45:
                function0 = ((C24474BgN) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 46:
                CNY cny = (CNY) c140656i3;
                BusinessChatDisclosureFragment businessChatDisclosureFragment = (BusinessChatDisclosureFragment) A00(cny, this);
                CHG chg = MigBottomSheetDialogFragment.A00;
                c62112rgA0A = C18O.A0A(C273418w.A03(businessChatDisclosureFragment.A01), C18M.A00(1181));
                if (c62112rgA0A.isSampled()) {
                    AbstractC22357AkI.A1A(c62112rgA0A, businessChatDisclosureFragment.A00);
                    c62112rgA0A.A5q(cny, "consumer_action");
                    c62112rgA0A.Beo();
                }
                return C0Es.A00;
            case 47:
                ViewParent parent = AbstractC22355AkG.A0M(c140656i3).A01().getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                z = false;
                return Boolean.valueOf(z);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ((C41681s6) A00(c140656i3, this)).A0G(ISV.class, "InboxAdsFooterComponent", new Object[]{C65K.A05}, -1823397085).A00(c140656i3);
                return C0Es.A00;
            case 49:
                function0 = ((C24781BlK) this.A00).A06;
                function0.invoke();
                return C0Es.A00;
        }
    }
}
