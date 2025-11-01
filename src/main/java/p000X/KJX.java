package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.text.util.Linkify;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bloks.components.bkcomponentsvideo.subtitle.BKBloksSubtitlePlugin;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.bugreporter.imageannotation.BugReportImageAnnotationFragment;
import com.facebook.bugreporter.imagepicker.BugReporterImagePickerDoodleFragment;
import com.facebook.bugreporter.imagepicker.BugReporterImagePickerFragment;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.model.GraphQLPage;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.LithoView;
import com.facebook.messaging.font.FontAsset;
import com.facebook.messaging.montage.composer.CanvasOverlayWritingPrompt;
import com.facebook.messaging.photos.editing.LayerEditText;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.messaging.photos.editing.layer.TextLayer;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.payments.checkout.errors.dialog.PaymentsErrorActionDialog;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.facebook.payments.p2m.buyershipping.AddShippingAddressActivity;
import com.facebook.payments.p2m.buyershipping.p090ui.BuyerShippingSelectorView;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.quicksilver.QuicksilverActivity;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.rsys.videoinput.api.gen.VideoInputStream;
import com.facebook.stickers.keyboardls.stickergrid.StickerGridView;
import com.facebook.widget.RoundedCornersFrameLayout;
import com.facebook.widget.tiles.BlurThreadTileView;
import com.facebook.zero.optin.activity.NativeOptinInterstitialActivity;
import com.facebook.zero.optin.activity.NativeTermsAndConditionsActivity;
import com.facebook.zero.protocol.results.FetchZeroInterstitialContentResult;
import com.facebook.zero.protocol.results.FetchZeroOptinContentRequestResult;
import com.facebook.zero.protocol.results.ZeroOptinResult;
import com.facebook.zero.protocol.results.ZeroOptoutResult;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.flytrap.attachment.model.BugReportAttachment;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KJX implements C4LW {

    /* renamed from: $t */
    public final int f2448$t;
    public final Object A00;

    public KJX(K4S k4s, int i) {
        this.f2448$t = i;
        this.A00 = k4s;
    }

    public static final int A00(String str) {
        if (str == null || str.length() == 0) {
            return -1;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('#');
        sbA0k.append(AbstractC93734aB.A18(str, 6));
        return Color.parseColor(AnonymousClass001.A0e(C24750yX.A05(str, 0, 6), sbA0k));
    }

    public static KJX A01(Object obj, int i) {
        return new KJX(obj, i);
    }

    public static Object A02(KJX kjx, Object obj) {
        C24750yX.A0G(obj, 0);
        return kjx.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:212:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onFailure(Throwable th) throws Resources.NotFoundException {
        Class cls;
        String strA00;
        String str;
        String strA002;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        C40869JVv c40869JVv;
        C40294J8p c40294J8p;
        C40161J3a c40161J3a;
        switch (this.f2448$t) {
            case 0:
                C24750yX.A0G(th, 0);
                if (th instanceof CancellationException) {
                    return;
                }
                ((BKBloksSubtitlePlugin) this.A00).A0p(null);
                return;
            case 1:
                BugReportImageAnnotationFragment bugReportImageAnnotationFragment = (BugReportImageAnnotationFragment) this.A00;
                ECH.A1T((C133746Pz) C28231Dh.A01(bugReportImageAnnotationFragment.requireContext(), 49494), 2132019471);
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                D29.A00(bugReportImageAnnotationFragment.A04, "msgr_rageshake", "user_event", "save_failure");
                return;
            case 2:
                BugReporterImagePickerDoodleFragment bugReporterImagePickerDoodleFragment = (BugReporterImagePickerDoodleFragment) A02(this, th);
                bugReporterImagePickerDoodleFragment.A10();
                AbstractC165617oR.A1T(ECH.A0e(bugReporterImagePickerDoodleFragment.A09), 2132023194);
                cls = BugReporterImagePickerDoodleFragment.class;
                strA00 = "Saving the bitmap failed, could not generate Uri.";
                C18960nH.A05(cls, strA00, th);
                return;
            case 3:
                ECH.A1T((C133746Pz) ((BugReporterImagePickerFragment) this.A00).A07.get(), 2132019455);
                str = "BugReporterImagePickerFragment";
                strA002 = "Parent didn't return a valid source uri.";
                C18960nH.A0H(str, strA002, th);
                return;
            case 4:
            case 10:
            case 25:
            case 26:
            case 29:
            case 30:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            default:
                return;
            case 5:
                ((LTR) this.A00).A04.A06(new KRK(this));
                return;
            case 6:
                C18960nH.A0K("EphemeralMediaViewerPhotoController", "Failed to get FbDraweeControllerBuilder from ImagePipelineWrapper. attachment fbid = ", th, ((RunnableC43093KXp) this.A00).A03.A02());
                return;
            case 7:
                ((InterfaceC44440Kwi) A02(this, th)).onFailure(th);
                return;
            case 8:
                C24750yX.A0G(th, 0);
                C18960nH.A05(C41631Jkm.class, "Failed to add meta data to media preview", th);
                C41631Jkm.A00((C41631Jkm) this.A00);
                return;
            case 9:
                str2 = "com.facebook.messaging.montage.composer.CanvasOverlayWritingPrompt";
                C18960nH.A0E(str2, AbstractC93724aA.A00(684));
                return;
            case 11:
                C24750yX.A0G(th, 0);
                str = C122295pL.A03;
                strA002 = C18M.A00(712);
                C18960nH.A0H(str, strA002, th);
                return;
            case 12:
                EI3 ei3 = (EI3) this.A00;
                CallerContext callerContext = EI3.A0B;
                ei3.A04.Cxe(-1);
                return;
            case 13:
                str2 = "TextLayerPresenter";
                C18960nH.A0E(str2, AbstractC93724aA.A00(684));
                return;
            case 14:
                C41965Jsa c41965Jsa = (C41965Jsa) this.A00;
                Set set = C41965Jsa.A0I;
                c41965Jsa.A0G.remove("");
                str3 = "NTTypeaheadSource";
                str4 = "Bootstrap search query failed";
                C18960nH.A0I(str3, str4, th);
                return;
            case 15:
                PaymentsErrorActionDialog paymentsErrorActionDialog = (PaymentsErrorActionDialog) this.A00;
                paymentsErrorActionDialog.A05.A07(paymentsErrorActionDialog.A06, paymentsErrorActionDialog.A03.A08, "error_flow_step");
                paymentsErrorActionDialog.A05.A05(PaymentsFlowStep.A0R, paymentsErrorActionDialog.A06, th);
                PaymentsErrorActionDialog.A09(paymentsErrorActionDialog, C0RG.A0N, null);
                return;
            case 16:
                ((InterfaceC44579Kyz) this.A00).Ccc();
                return;
            case 17:
                JQQ jqq = (JQQ) this.A00;
                C37768Hx8.A01(jqq.A00, jqq.A01);
                return;
            case 18:
                JQP jqp = (JQP) this.A00;
                jqp.A01.setEnabled(true);
                AddShippingAddressActivity addShippingAddressActivity = jqp.A00;
                DialogC37896Hzm dialogC37896Hzm = addShippingAddressActivity.A00;
                if (dialogC37896Hzm != null) {
                    dialogC37896Hzm.hide();
                }
                AddShippingAddressActivity.A1A(addShippingAddressActivity);
                return;
            case 19:
                C40965JZu c40965JZu = (C40965JZu) this.A00;
                c40965JZu.A01();
                ((C41708JmD) c40965JZu.A05.get()).A01();
                return;
            case 20:
                C40794JSq c40794JSq = (C40794JSq) A02(this, th);
                C41911Jra c41911Jra = c40794JSq.A02;
                FbUserSession fbUserSession = c40794JSq.A01;
                C41911Jra.A00(c40794JSq.A00, c41911Jra, "check_cutover_status_failure", "Failed to check armadillo cutover status", th);
                C41911Jra.A01(fbUserSession, c41911Jra, c40794JSq.A03);
                return;
            case 21:
                JSp jSp = (JSp) A02(this, th);
                C41911Jra.A00(jSp.A00, jSp.A02, "message_send_failure", "Failure in making graphQL call for e2ee send.", th);
                return;
            case 22:
                C40795JSr c40795JSr = (C40795JSr) A02(this, th);
                c40795JSr.A02.onFailure(th);
                c40294J8p = c40795JSr.A03;
                ((C41708JmD) c40294J8p.A03.get()).A01();
                c40161J3a = (C40161J3a) c40294J8p.A05.get();
                if (C273418w.A0C(c40161J3a.A01).isMarkerOn(57542984)) {
                    return;
                }
                C273418w.A0C(c40161J3a.A01).markerEnd(57542984, (short) 3);
                return;
            case 23:
                C40779JRy c40779JRy = (C40779JRy) A02(this, th);
                c40779JRy.A01.onFailure(th);
                c40294J8p = c40779JRy.A02;
                ((C41708JmD) c40294J8p.A03.get()).A01();
                c40161J3a = (C40161J3a) c40294J8p.A05.get();
                if (C273418w.A0C(c40161J3a.A01).isMarkerOn(57542984)) {
                }
                break;
            case 24:
                C41724JmU c41724JmU = (C41724JmU) A02(this, th);
                C273418w.A06(c41724JmU.A06).softReport("instant_games_arcade_toast", "Error received from GQL Subscription", th);
                ((C40864JVq) C273418w.A0D(c41724JmU.A0A)).A00("instant_games_arcade_toast", "Error received from GQL Subscription", null);
                return;
            case 27:
                C24750yX.A0G(th, 0);
                str5 = "FavoriteStickerGridPageViews";
                str6 = "Fetching favorites failed";
                C18960nH.A0R(str5, th, str6);
                return;
            case 28:
                C24750yX.A0G(th, 0);
                str5 = "GeneratedStickerGridPageViews";
                str6 = "Fetching user generated stickers failed";
                C18960nH.A0R(str5, th, str6);
                return;
            case 31:
                cls = C40983JaD.class;
                strA00 = AbstractC93724aA.A00(662);
                C18960nH.A05(cls, strA00, th);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                str3 = "BlurThreadTileView";
                str4 = "Problem when blurring background image";
                C18960nH.A0I(str3, str4, th);
                return;
            case 34:
                C24750yX.A0G(th, 0);
                J6T j6t = (J6T) this.A00;
                synchronized (j6t) {
                    c40869JVv = j6t.A05;
                }
                if (c40869JVv != null) {
                    C44101wk c44101wk = c40869JVv.A00;
                    EnumC46569MFw enumC46569MFw = EnumC46569MFw.DOWNLOAD_ERROR;
                    if (c44101wk.A0V() != null) {
                        c44101wk.A0S(AbstractC22352AkD.A0U(new Object[]{enumC46569MFw, null, th}, 0), "updateState:AlbumDataServiceSection.updateState");
                    }
                    AbstractC90174Ip.A0L(c44101wk, C0RG.A0N, th, true);
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                L6X l6x = ((KIU) this.A00).A02;
                l6x.ATB(l6x.Ajv(), th.getMessage());
                return;
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                ((FbFragmentActivity) this.A00).finish();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                Iterator it = new HashSet(((J7R) this.A00).A03).iterator();
                while (it.hasNext()) {
                    ((InterfaceC44476KxI) it.next()).C5V();
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C41889JrA c41889JrA = (C41889JrA) this.A00;
                C41889JrA c41889JrA2 = C41889JrA.A0C;
                synchronized (c41889JrA.A08) {
                    VideoInputStream videoInputStream = c41889JrA.A01;
                    if (videoInputStream != null) {
                        videoInputStream.enable(false);
                    }
                    c41889JrA.A01 = null;
                }
                c41889JrA.A01();
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1001:0x0705 A[Catch: JSONException -> 0x070d, TRY_LEAVE, TryCatch #2 {JSONException -> 0x070d, blocks: (B:983:0x06ca, B:986:0x06de, B:988:0x06e4, B:993:0x06ef, B:995:0x06f5, B:999:0x06ff, B:1001:0x0705), top: B:1307:0x06ca }] */
    /* JADX WARN: Removed duplicated region for block: B:1204:0x0c9f  */
    /* JADX WARN: Removed duplicated region for block: B:1299:0x0e60  */
    /* JADX WARN: Removed duplicated region for block: B:1331:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:720:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:881:0x04c7  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws JSONException, Resources.NotFoundException {
        String str;
        String strA00;
        HT4 ht4;
        TreeJNI treeJNIA0L;
        int i;
        FbTextView fbTextView;
        ImmutableList immutableList;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        ImmutableList immutableListA0c;
        Object obj2;
        HT4 ht42;
        HT4 ht43;
        HT4 ht44;
        HT4 ht4A0J3;
        HT4 ht4A0J4;
        AbstractCollection abstractCollectionA0t;
        HT4 ht45;
        C41911Jra c41911Jra;
        FbUserSession fbUserSession;
        J6Y j6y;
        Object obj3;
        Object obj4;
        HT4 ht4A0J5;
        HT4 ht4A0J6;
        String strOptString;
        String strOptString2;
        String str2;
        String str3;
        String str4;
        HT4 ht4A0J7;
        HT4 ht4A0J8;
        J5d j5d;
        HT4 ht4A0J9;
        StickerGridView stickerGridView;
        Runnable kx1;
        String str5;
        C35261ff c35261ff;
        String str6;
        String str7;
        GraphQLPage graphQLPage;
        C56521SCc c56521SCcA0W;
        C38074I6p c38074I6pA0w;
        C38074I6p c38074I6pA0w2;
        HT4 ht4A0J10;
        C40294J8p c40294J8p;
        boolean z;
        HT4 ht4A0J11;
        C40161J3a c40161J3a;
        C38082I6x c38082I6xA0w;
        C38082I6x c38082I6xA0w2;
        HT4 ht4A0J12;
        C124755u4 c124755u4;
        C124755u4 c124755u42;
        HT4 ht4A0J13;
        HT4 ht4A0J14;
        HT4 ht4A0J15;
        C40869JVv c40869JVv;
        Object obj5;
        String str8;
        String str9;
        boolean z2;
        switch (this.f2448$t) {
            case 0:
                C40798JSx c40798JSx = (C40798JSx) obj;
                if (c40798JSx != null) {
                    BKBloksSubtitlePlugin bKBloksSubtitlePlugin = (BKBloksSubtitlePlugin) this.A00;
                    if (((AbstractC36482HUz) bKBloksSubtitlePlugin).A09 == null) {
                        L6R l6r = ((AbstractC36482HUz) bKBloksSubtitlePlugin).A07;
                        if (l6r == null || !C24750yX.areEqual(c40798JSx.A02, l6r.BNI())) {
                            return;
                        }
                    } else {
                        C6J9 c6j9 = ((AbstractC36482HUz) bKBloksSubtitlePlugin).A05;
                        if (c6j9 != null && !C24750yX.areEqual(c40798JSx.A02, c6j9.A03())) {
                            str = "BKBloksSubtitlePlugin";
                            strA00 = AbstractC93724aA.A00(855);
                            C18960nH.A0F(str, strA00);
                            return;
                        }
                    }
                    bKBloksSubtitlePlugin.A0p(c40798JSx);
                    return;
                }
                return;
            case 1:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    BugReportImageAnnotationFragment bugReportImageAnnotationFragment = (BugReportImageAnnotationFragment) this.A00;
                    C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                    JRJ jrj = bugReportImageAnnotationFragment.A02;
                    if (jrj != null) {
                        K0A k0a = jrj.A01;
                        BugReportAttachment bugReportAttachment = jrj.A02;
                        View view = jrj.A00;
                        BugReporterImagePickerFragment bugReporterImagePickerFragment = (BugReporterImagePickerFragment) k0a.A00;
                        BugReporterImagePickerFragment.A02(uri, bugReporterImagePickerFragment, true);
                        BugReporterImagePickerFragment.A03(view, bugReporterImagePickerFragment, bugReportAttachment);
                    }
                }
                BugReportImageAnnotationFragment bugReportImageAnnotationFragment2 = (BugReportImageAnnotationFragment) this.A00;
                C33331bj c33331bj2 = BaseMigBottomSheetDialogFragment.A00;
                D29.A00(bugReportImageAnnotationFragment2.A04, "msgr_rageshake", "user_event", "save_success");
                bugReportImageAnnotationFragment2.A0z();
                return;
            case 2:
                Uri uri2 = (Uri) obj;
                if (uri2 != null) {
                    BugReporterImagePickerDoodleFragment bugReporterImagePickerDoodleFragment = (BugReporterImagePickerDoodleFragment) this.A00;
                    CallerContext callerContext = BugReporterImagePickerDoodleFragment.A0C;
                    JRI jri = bugReporterImagePickerDoodleFragment.A01;
                    if (jri != null) {
                        K0A k0a2 = jri.A01;
                        BugReportAttachment bugReportAttachment2 = jri.A02;
                        View view2 = jri.A00;
                        BugReporterImagePickerFragment bugReporterImagePickerFragment2 = (BugReporterImagePickerFragment) k0a2.A00;
                        BugReporterImagePickerFragment.A02(uri2, bugReporterImagePickerFragment2, true);
                        BugReporterImagePickerFragment.A03(view2, bugReporterImagePickerFragment2, bugReportAttachment2);
                    }
                }
                ((C09Z) this.A00).A10();
                return;
            case 3:
                BugReportAttachment bugReportAttachment3 = (BugReportAttachment) obj;
                if (bugReportAttachment3 == null) {
                    str = "BugReporterImagePickerFragment";
                    strA00 = "Parent didn't return a uri.";
                    C18960nH.A0F(str, strA00);
                    return;
                }
                BugReporterImagePickerFragment bugReporterImagePickerFragment3 = (BugReporterImagePickerFragment) this.A00;
                N0R n0r = bugReporterImagePickerFragment3.A04;
                Uri uriA00 = bugReportAttachment3.A00();
                Context context = bugReporterImagePickerFragment3.getContext();
                AnonymousClass066.A00(context);
                if (n0r.A00(context, uriA00)) {
                    BugReporterImagePickerFragment.A06(bugReporterImagePickerFragment3, bugReportAttachment3);
                    return;
                } else {
                    BugReporterImagePickerFragment.A05(bugReporterImagePickerFragment3, bugReportAttachment3);
                    return;
                }
            case 4:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (treeJNIA0L = ht4.A0L(656357140, C37965I2k.class, 1142336986)) == null) {
                    return;
                }
                JX9 jx9 = (JX9) this.A00;
                jx9.A00 = (treeJNIA0L.getBooleanValue(-887121799) && treeJNIA0L.hasFieldValue(-1957588118)) ? treeJNIA0L.getIntValue(-1957588118) : jx9.A00;
                return;
            case 5:
                ((LTR) this.A00).A04.A06(new KUQ((C65592y4) obj, this));
                return;
            case 6:
                C37855Hyu c37855Hyu = (C37855Hyu) obj;
                if (c37855Hyu != null) {
                    ((RunnableC43093KXp) this.A00).A02.A04.A05(c37855Hyu.A04());
                    return;
                }
                return;
            case 7:
                EFY efy = (EFY) obj;
                if (efy != null) {
                    ((InterfaceC44440Kwi) this.A00).CY2(efy);
                    return;
                }
                return;
            case 8:
                MediaResource mediaResource = (MediaResource) obj;
                if (mediaResource != null) {
                    C41631Jkm c41631Jkm = (C41631Jkm) this.A00;
                    int i2 = mediaResource.A00;
                    if (i2 > 0 && (i = mediaResource.A04) > 0) {
                        c41631Jkm.A00 = C0RE.A00(mediaResource.A0H) % 180 == 90 ? new C78303kQ(i2, i, 2048.0f, 0.6666667f) : new C78303kQ(i, i2, 2048.0f, 0.6666667f);
                    }
                    C41631Jkm.A00(c41631Jkm);
                    return;
                }
                return;
            case 9:
                Typeface typeface = (Typeface) obj;
                if (typeface == null || (fbTextView = ((CanvasOverlayWritingPrompt) this.A00).A03) == null) {
                    return;
                }
                fbTextView.setTypeface(typeface);
                return;
            case 10:
                BTR btr = (BTR) obj;
                if (btr == null || (immutableList = (ImmutableList) btr.A00) == null || immutableList.isEmpty()) {
                    return;
                }
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                builderA0x.addAll(immutableList);
                C37491Hrm c37491Hrm = (C37491Hrm) C273418w.A0D(((C37627Hu0) this.A00).A09);
                c37491Hrm.A02 = C1C4.A01(builderA0x);
                C37491Hrm.A00(c37491Hrm);
                return;
            case 11:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 != null) {
                    Object obj6 = abstractC1519679d2.A03;
                    HT4 ht46 = (HT4) obj6;
                    if (ht46 == null || (ht4A0J = C18N.A0J(ht46, C58462jc.class, 1971377287, 389269243)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, C58462jc.class, -687893452, 1849361483)) == null) {
                        return;
                    }
                    C24750yX.A0K(obj6, C18M.A00(1922));
                    ImmutableList.Builder builder = ImmutableList.builder();
                    C4GG c4ggA0e = C18N.A0e(ht4A0J2.A0a(-1562879574, C58462jc.class));
                    while (c4ggA0e.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                        HT4 ht4A0J16 = C18N.A0J(ht4A0V, C58462jc.class, 3148879, -780036501);
                        if (ht4A0J16 != null) {
                            ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                            HT4 ht4A0J17 = C18N.A0J(ht4A0V, C58462jc.class, 1324760124, 71410095);
                            if (ht4A0J17 != null) {
                                C4GG c4ggA0e2 = C18N.A0e(ht4A0J17.A0a(-643497652, C58462jc.class));
                                while (c4ggA0e2.hasNext()) {
                                    HT4 ht4A0V2 = AbstractC93734aB.A0V(c4ggA0e2);
                                    int iA00 = A00(ht4A0V2.A0t(-2115337775));
                                    int iA002 = A00(ht4A0V2.A0t(558557925));
                                    int iA003 = A00(ht4A0V2.A0t(968583430));
                                    HT4 ht4A0J18 = C18N.A0J(ht4A0V2, C58462jc.class, -857290975, -2115274360);
                                    if (ht4A0J18 != null) {
                                        ht4A0J18.getDoubleValue(-1519987610);
                                        ht4A0J18.getDoubleValue(-1576859635);
                                        immutableListA0c = ht4A0J18.A0Z(-1354842768);
                                        if (immutableListA0c == null) {
                                            immutableListA0c = C18N.A0c();
                                        }
                                    }
                                    int[] iArr = new int[immutableListA0c.size()];
                                    int size = immutableListA0c.size();
                                    for (int i3 = 0; i3 < size; i3++) {
                                        iArr[i3] = A00(C18N.A0w(immutableListA0c, i3));
                                    }
                                    C40784JSd c40784JSd = new C40784JSd();
                                    c40784JSd.A01 = iA00;
                                    c40784JSd.A02 = iA002;
                                    c40784JSd.A00 = iA003;
                                    c40784JSd.A03 = iArr;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    builderA0x2.add((Object) c40784JSd);
                                }
                            }
                            String strA0l = ht4A0J16.A0l();
                            if (strA0l == null) {
                                strA0l = "";
                            }
                            String strA0t = ht4A0J16.A0t(351608024);
                            if (strA0t == null) {
                                strA0t = "";
                            }
                            String strA0o = ht4A0J16.A0o();
                            if (strA0o == null) {
                                strA0o = "";
                            }
                            FontAsset fontAsset = new FontAsset(strA0l, strA0t, strA0o);
                            String strA0l2 = ht4A0V.A0l();
                            if (strA0l2 == null) {
                                strA0l2 = "";
                            }
                            float doubleValue = (float) ht4A0V.getDoubleValue(50359046);
                            float doubleValue2 = (float) ht4A0V.getDoubleValue(-368079479);
                            float doubleValue3 = (float) ht4A0V.getDoubleValue(-1155807573);
                            String strA0v = ht4A0V.A0v(GraphQLStringDefUtil.A00(), "GraphQLMontageTextStyleJustification", 1864993522);
                            int i4 = 1;
                            if (strA0v != null) {
                                if (strA0v.equals("LEFT")) {
                                    i4 = 3;
                                } else if (strA0v.equals("RIGHT")) {
                                    i4 = 5;
                                }
                            }
                            ImmutableList immutableListA01 = C1C4.A01(builderA0x2);
                            J60 j60 = new J60();
                            j60.A06 = strA0l2;
                            j60.A04 = fontAsset;
                            j60.A00 = doubleValue;
                            j60.A02 = doubleValue2;
                            j60.A01 = doubleValue3;
                            j60.A03 = i4;
                            j60.A05 = immutableListA01;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder.add((Object) j60);
                        }
                    }
                    ((InterfaceC44285Ku6) this.A00).C6e(C1C4.A01(builder));
                    return;
                }
                return;
            case 12:
                HZS hzs = (HZS) obj;
                EI3 ei3 = (EI3) this.A00;
                CallerContext callerContext2 = EI3.A0B;
                if (hzs != null) {
                    HZT hzt = HZT.A06;
                    Map map = hzs.A04;
                    C41791Jne c41791Jne = (C41791Jne) map.get(hzt);
                    if (c41791Jne == null && (c41791Jne = (C41791Jne) map.get(HZT.A08)) == null && (c41791Jne = (C41791Jne) map.get(HZT.A04)) == null) {
                        int i5 = 0;
                        for (C41791Jne c41791Jne2 : Collections.unmodifiableList(hzs.A02)) {
                            int i6 = c41791Jne2.A04;
                            if (i6 > i5) {
                                i5 = i6;
                                c41791Jne = c41791Jne2;
                            }
                        }
                        if (c41791Jne == null) {
                            return;
                        }
                    }
                    ei3.A04.Cxe(AbstractC43351vP.A06(AbstractC43351vP.A05(AbstractC43351vP.A06(c41791Jne.A05, 130), -1), 255));
                    return;
                }
                return;
            case 13:
                Typeface typeface2 = (Typeface) obj;
                if (typeface2 != null) {
                    C38806IaL c38806IaL = (C38806IaL) this.A00;
                    LayerEditText layerEditText = c38806IaL.A07;
                    layerEditText.setTypeface(typeface2);
                    C40660JNc c40660JNc = c38806IaL.A0A;
                    if (c40660JNc != null) {
                        TextLayer textLayer = c38806IaL.A0B;
                        C42348K4b c42348K4b = c40660JNc.A00;
                        C40823JTz c40823JTz = c42348K4b.A0G() >= c42348K4b.A0H() ? ((Layer) textLayer).A09 : ((Layer) textLayer).A08;
                        if (c40823JTz != null) {
                            layerEditText.measure(AbstractC36436HSr.A06(c42348K4b.A0H()), View.MeasureSpec.makeMeasureSpec(0, 0));
                            C42348K4b.A0A(layerEditText, textLayer, (int) (c40823JTz.A03 * c42348K4b.A0H()), (int) (c40823JTz.A00 * c42348K4b.A0G()));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 14:
                C41965Jsa c41965Jsa = (C41965Jsa) this.A00;
                c41965Jsa.A0F.putAll(C41965Jsa.A02((GraphQLResult) obj, c41965Jsa));
                return;
            case 15:
                HT4 ht47 = (HT4) obj;
                PaymentsErrorActionDialog paymentsErrorActionDialog = (PaymentsErrorActionDialog) this.A00;
                paymentsErrorActionDialog.A05.A07(paymentsErrorActionDialog.A06, paymentsErrorActionDialog.A03.A08, "error_flow_step");
                paymentsErrorActionDialog.A05.A04(PaymentsFlowStep.A0R, paymentsErrorActionDialog.A06, AbstractC44809L6o.A00(65));
                PaymentsErrorActionDialog.A09(paymentsErrorActionDialog, C0RG.A0Y, (ht47.A0L(2000230468, C38047I5o.class, -163100942) == null || C18N.A0J(ht47, C38047I5o.class, 2000230468, -163100942).A0L(916454326, C38046I5n.class, -1309526787) == null) ? null : C18N.A0J(C18N.A0J(ht47, C38047I5o.class, 2000230468, -163100942), C38046I5n.class, 916454326, -1309526787).A0j());
                return;
            case 16:
                ((InterfaceC44579Kyz) this.A00).Ccj();
                return;
            case 17:
                JQQ jqq = (JQQ) this.A00;
                C37768Hx8 c37768Hx8 = jqq.A01;
                C37768Hx8.A01(jqq.A00, c37768Hx8);
                obj2 = c37768Hx8.A02;
                if (obj2 == null) {
                    return;
                }
                ((FbFragmentActivity) obj2).finish();
                return;
            case 18:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                if (abstractC1519679d3 == null || (ht42 = (HT4) abstractC1519679d3.A03) == null || (ht43 = (HT4) ht42.A0V(I62.class, 1676902743)) == null || ht43.A0L(-1788489720, I61.class, 2088505004) == null || (ht44 = (HT4) ht42.A0V(I62.class, 1676902743)) == null || (ht4A0J3 = C18N.A0J(ht44, I61.class, -1788489720, 2088505004)) == null || AbstractC165607oQ.A0x(ht4A0J3, I60.class, -309651796, 1036797153).isEmpty()) {
                    JQP jqp = (JQP) this.A00;
                    jqp.A01.setEnabled(true);
                    AddShippingAddressActivity addShippingAddressActivity = jqp.A00;
                    DialogC37896Hzm dialogC37896Hzm = addShippingAddressActivity.A00;
                    if (dialogC37896Hzm != null) {
                        dialogC37896Hzm.hide();
                    }
                    AddShippingAddressActivity.A1A(addShippingAddressActivity);
                    return;
                }
                HT4 ht48 = (HT4) ht42.A0V(I62.class, 1676902743);
                if (ht48 == null || (ht4A0J4 = C18N.A0J(ht48, I61.class, -1788489720, 2088505004)) == null) {
                    throw AnonymousClass001.A0O();
                }
                ImmutableList immutableListA0x = AbstractC165607oQ.A0x(AbstractC165607oQ.A0G(AbstractC165607oQ.A0x(ht4A0J4, I60.class, -309651796, 1036797153), 0), C38058I5z.class, -1728449410, -542525190);
                JQP jqp2 = (JQP) this.A00;
                boolean zIsEmpty = immutableListA0x.isEmpty();
                AddShippingAddressActivity addShippingAddressActivity2 = jqp2.A00;
                if (zIsEmpty) {
                    AddShippingAddressActivity.A1A(addShippingAddressActivity2);
                } else {
                    AddShippingAddressActivity.A1B(addShippingAddressActivity2);
                    TreeMap treeMap = new TreeMap();
                    C4GG c4ggA0e3 = C18N.A0e(immutableListA0x);
                    while (c4ggA0e3.hasNext()) {
                        HT4 ht4A0V3 = AbstractC93734aB.A0V(c4ggA0e3);
                        String strA0t2 = ht4A0V3.A0t(-987485392);
                        String strA0t3 = ht4A0V3.A0t(288961422);
                        String strA0t4 = ht4A0V3.A0t(470724269);
                        AbstractMap treeMap2 = (AbstractMap) treeMap.get(strA0t2);
                        if (treeMap2 != null) {
                            abstractCollectionA0t = (AbstractCollection) treeMap2.get(strA0t3);
                            if (abstractCollectionA0t == null) {
                            }
                            treeMap.put(strA0t2, treeMap2);
                            treeMap2.put(strA0t3, abstractCollectionA0t);
                            abstractCollectionA0t.add(strA0t4);
                        } else {
                            treeMap2 = new TreeMap();
                        }
                        abstractCollectionA0t = AnonymousClass001.A0t();
                        treeMap.put(strA0t2, treeMap2);
                        treeMap2.put(strA0t3, abstractCollectionA0t);
                        abstractCollectionA0t.add(strA0t4);
                    }
                    addShippingAddressActivity2.A02 = treeMap;
                    BuyerShippingSelectorView buyerShippingSelectorView = (BuyerShippingSelectorView) addShippingAddressActivity2.findViewById(R.id._name_removed__res_0x7f0b124a);
                    BuyerShippingSelectorView buyerShippingSelectorView2 = (BuyerShippingSelectorView) addShippingAddressActivity2.findViewById(R.id._name_removed__res_0x7f0b06e3);
                    BuyerShippingSelectorView buyerShippingSelectorView3 = (BuyerShippingSelectorView) addShippingAddressActivity2.findViewById(R.id._name_removed__res_0x7f0b15b5);
                    FbTextView fbTextView2 = (FbTextView) addShippingAddressActivity2.findViewById(R.id._name_removed__res_0x7f0b1249);
                    FbTextView fbTextView3 = (FbTextView) addShippingAddressActivity2.findViewById(R.id._name_removed__res_0x7f0b06e2);
                    View viewFindViewById = addShippingAddressActivity2.findViewById(R.id._name_removed__res_0x7f0b15b4);
                    Set setA0x = AnonymousClass001.A0x();
                    TreeMap treeMap3 = addShippingAddressActivity2.A02;
                    if (treeMap3 != null && !treeMap3.isEmpty() && buyerShippingSelectorView != null && buyerShippingSelectorView2 != null && buyerShippingSelectorView3 != null) {
                        TreeMap treeMap4 = addShippingAddressActivity2.A02;
                        if (treeMap4 != null) {
                            setA0x = treeMap4.keySet();
                        }
                        String[] strArr = (String[]) setA0x.toArray(new String[0]);
                        ((PaymentFormEditTextView) buyerShippingSelectorView).A02.addTextChangedListener(new C42130JyB(addShippingAddressActivity2, buyerShippingSelectorView, buyerShippingSelectorView2, buyerShippingSelectorView3, fbTextView2, 0));
                        ((PaymentFormEditTextView) buyerShippingSelectorView2).A02.addTextChangedListener(new C42130JyB(addShippingAddressActivity2, buyerShippingSelectorView2, buyerShippingSelectorView3, buyerShippingSelectorView, fbTextView3, 1));
                        ((PaymentFormEditTextView) buyerShippingSelectorView3).A02.addTextChangedListener(new C48777Nap(1, addShippingAddressActivity2, viewFindViewById, buyerShippingSelectorView3));
                        buyerShippingSelectorView.A0p(addShippingAddressActivity2.A2g(), strArr);
                        FbUserSession fbUserSessionA2g = addShippingAddressActivity2.A2g();
                        C24750yX.A0G(fbUserSessionA2g, 0);
                        buyerShippingSelectorView.A01 = true;
                        buyerShippingSelectorView.setEnabled(true);
                        buyerShippingSelectorView.A0o();
                        BuyerShippingSelectorView.A04(buyerShippingSelectorView);
                        BuyerShippingSelectorView.A03(fbUserSessionA2g, buyerShippingSelectorView);
                    }
                }
                jqp2.A01.setEnabled(true);
                DialogC37896Hzm dialogC37896Hzm2 = addShippingAddressActivity2.A00;
                if (dialogC37896Hzm2 != null) {
                    dialogC37896Hzm2.hide();
                    return;
                }
                return;
            case 19:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) obj;
                if (abstractC1519679d4 == null || (ht45 = (HT4) abstractC1519679d4.A03) == null || ht45.A0L(1451624813, C38077I6s.class, -1718285936) == null) {
                    return;
                }
                C40965JZu c40965JZu = (C40965JZu) this.A00;
                HT4 ht4A0J19 = C18N.A0J(ht45, C38077I6s.class, 1451624813, -1718285936);
                C124755u4 c124755u4A0g = ht4A0J19 != null ? AbstractC36438HSt.A0g(ht4A0J19) : null;
                C37342HoG c37342HoG = c40965JZu.A0C;
                RoundedCornersFrameLayout roundedCornersFrameLayout = c37342HoG.A03;
                ViewGroup.LayoutParams layoutParamsA0U = AbstractC36438HSt.A0U(roundedCornersFrameLayout);
                C24750yX.A0K(layoutParamsA0U, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) layoutParamsA0U;
                LithoView lithoView = c37342HoG.A01;
                if (lithoView != null) {
                    lithoView.A10(C38393IJq.A06(lithoView.A0A, c124755u4A0g));
                }
                if (roundedCornersFrameLayout != null) {
                    roundedCornersFrameLayout.setCornerRadius(40.0f);
                }
                layoutParams.addRule(12);
                if (roundedCornersFrameLayout != null) {
                    roundedCornersFrameLayout.setLayoutParams(layoutParams);
                }
                c40965JZu.A03 = true;
                ((C41708JmD) c40965JZu.A05.get()).A02();
                return;
            case 20:
                AbstractC1519679d abstractC1519679d5 = (AbstractC1519679d) obj;
                if (abstractC1519679d5 == null || (obj3 = abstractC1519679d5.A03) == null) {
                    C40794JSq c40794JSq = (C40794JSq) this.A00;
                    Throwable th = new Throwable("Empty cutover result");
                    c41911Jra = c40794JSq.A02;
                    fbUserSession = c40794JSq.A01;
                    C41911Jra.A00(c40794JSq.A00, c41911Jra, "check_cutover_status_failure", "Failed to check armadillo cutover status", th);
                    j6y = c40794JSq.A03;
                } else {
                    C40794JSq c40794JSq2 = (C40794JSq) this.A00;
                    HT4 ht49 = (HT4) obj3;
                    if (ht49 == null) {
                        return;
                    }
                    TreeJNI treeJNIA0L2 = ht49.A0L(-1752379996, C38071I6m.class, -393907046);
                    if (treeJNIA0L2 != null && treeJNIA0L2.hasFieldValue(1981087894) && treeJNIA0L2.getBooleanValue(1981087894)) {
                        C41911Jra c41911Jra2 = c40794JSq2.A02;
                        FbUserSession fbUserSession2 = c40794JSq2.A01;
                        J6Y j6y2 = c40794JSq2.A03;
                        C56332fO c56332fO = c40794JSq2.A00;
                        C41721JmR c41721JmR = (C41721JmR) c41911Jra2.A02.get();
                        JSp jSp = new JSp(c56332fO, fbUserSession2, c41911Jra2, j6y2);
                        C24750yX.A0G(fbUserSession2, 0);
                        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                        String str10 = j6y2.A08;
                        String str11 = (str10 == null || str10.length() == 0) ? j6y2.A0B : str10;
                        String string = j6y2.A04;
                        if (string != null) {
                            try {
                                JSONObject jSONObjectA18 = C18N.A18(string);
                                if (str10 != null) {
                                    JSONObject jSONObjectOptJSONObject = jSONObjectA18.optJSONObject("notification_localizations");
                                    if (jSONObjectOptJSONObject != null) {
                                        jSONObjectA18.put("text_localizations", jSONObjectOptJSONObject);
                                    } else {
                                        jSONObjectA18.remove("text_localizations");
                                    }
                                }
                                jSONObjectA18.remove("cta_localizations");
                                jSONObjectA18.remove("notification_localizations");
                                string = jSONObjectA18.toString();
                            } catch (JSONException unused) {
                                C18960nH.A0G("QuicksilverGameGQLMutations", "Failed to sanitized extra data, bad JSON format");
                            }
                        }
                        if (str11 == null) {
                            throw AnonymousClass001.A0P("Custom update text is empty");
                        }
                        C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, j6y2.A01, "context_token_id");
                        C06T.A00(c06tA0Q, j6y2.A03, "data");
                        C06T.A00(c06tA0Q, string, "extra");
                        C06T.A00(c06tA0Q, j6y2.A0A, "session_id");
                        C06T.A00(c06tA0Q, j6y2.A09, "play_style");
                        String str12 = j6y2.A05;
                        if (str12 != null) {
                            C06T.A00(c06tA0Q, str12, "game_id");
                        }
                        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str11, "text");
                        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                        C1OB c1obA0f = AbstractC36438HSt.A0f(fbUserSession2);
                        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C38065I6g.class, "InstantGameArmadilloCustomUpdateMutation", null, "input", "fbandroid", 410365656, 192, 3417872682L, 3417872682L, false, true));
                        AbstractC36438HSt.A1N(c99824lLA02);
                        c41721JmR.A01.A04(new RunnableC43071KWt(jSp, c41721JmR, c1obA0f.A06(c99824lLA02)));
                        return;
                    }
                    c41911Jra = c40794JSq2.A02;
                    fbUserSession = c40794JSq2.A01;
                    j6y = c40794JSq2.A03;
                }
                C41911Jra.A01(fbUserSession, c41911Jra, j6y);
                return;
            case 21:
                AbstractC1519679d abstractC1519679d6 = (AbstractC1519679d) obj;
                if (abstractC1519679d6 == null || (obj4 = abstractC1519679d6.A03) == null) {
                    JSp jSp2 = (JSp) this.A00;
                    C41911Jra.A00(jSp2.A00, jSp2.A02, "message_send_failure", "Failure in making graphQL call for e2ee send.", new Throwable(AbstractC44809L6o.A00(85)));
                    return;
                }
                JSp jSp3 = (JSp) this.A00;
                HT4 ht410 = (HT4) obj4;
                if (ht410 == null || (ht4A0J5 = C18N.A0J(ht410, C38064I6f.class, 32756942, 1662482966)) == null || (ht4A0J6 = C18N.A0J(ht4A0J5, C38063I6e.class, 1571757181, -992014009)) == null) {
                    return;
                }
                String strA0t5 = ht4A0J6.A0t(-1135561322);
                String strA0t6 = ht4A0J6.A0t(1082060480);
                String strA0t7 = ht4A0J6.A0t(-1097462182);
                EnumC39969Ixq enumC39969Ixq = (EnumC39969Ixq) ht4A0J6.A0h(EnumC39969Ixq.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1931046991);
                J6Y j6y3 = jSp3.A03;
                String str13 = j6y3.A0B;
                String strA0t8 = j6y3.A02;
                String str14 = j6y3.A04;
                if (str14 != null) {
                    try {
                        JSONObject jSONObjectA182 = C18N.A18(str14);
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectA182.optJSONObject("text_localizations");
                        JSONObject jSONObjectOptJSONObject3 = jSONObjectA182.optJSONObject("cta_localizations");
                        if (jSONObjectOptJSONObject2 != null && strA0t7 != null && (strOptString2 = jSONObjectOptJSONObject2.optString(strA0t7)) != null && !TextUtils.isEmpty(strOptString2)) {
                            str13 = strOptString2;
                        }
                        if (jSONObjectOptJSONObject3 != null && strA0t7 != null && (strOptString = jSONObjectOptJSONObject3.optString(strA0t7)) != null && !TextUtils.isEmpty(strOptString)) {
                            strA0t8 = strOptString;
                        } else if (strA0t8 == null) {
                            strA0t8 = ht4A0J6.A0t(-918152646);
                        }
                        if (TextUtils.isEmpty(strA0t8)) {
                        }
                    } catch (JSONException unused2) {
                        ((NP2) jSp3.A02.A04.get()).A0J("armadillo_custom_update_error", "Could not parse extra data provided by developer");
                    }
                }
                try {
                    C41911Jra c41911Jra3 = jSp3.A02;
                    NH0 nh0 = c41911Jra3.A05;
                    C48215Mw4 c48215Mw4 = nh0.A09;
                    if (c48215Mw4 == null) {
                        str2 = null;
                        str3 = null;
                    } else {
                        str2 = c48215Mw4.A0g;
                        str3 = c48215Mw4.A0i;
                    }
                    if (strA0t5 == null || strA0t6 == null || enumC39969Ixq == null || strA0t8 == null || str13 == null || (str4 = j6y3.A06) == null) {
                        C41911Jra.A00(jSp3.A00, c41911Jra3, "message_send_failure", "Could not retrieve info to send armadillo custom update", new J03("Could not retrieve info to send armadillo custom update"));
                        return;
                    }
                    ((C32893FeD) c41911Jra3.A01.get()).A00(enumC39969Ixq, jSp3.A01, Integer.valueOf(ht4A0J6.getIntValue(2011608879)), str13, str4, strA0t6, strA0t8, str2, str3, ht4A0J6.A0t(1253576048), null, AbstractC165607oQ.A0x(ht4A0J6, C38062I6d.class, 1242493877, 1576926964), Long.parseLong(strA0t5));
                    String strA0m = ht4A0J6.A0m();
                    Long lA0c = strA0m != null ? C18O.A0c(strA0m) : null;
                    C56332fO c56332fO2 = jSp3.A00;
                    if (C0JZ.A00(c56332fO2)) {
                        Boolean boolA0K = AnonymousClass001.A0K();
                        c56332fO2.A0A("client_enable_e2ee", boolA0K);
                        c56332fO2.A0C("custom_update_event", AbstractC76793hO.A00(14));
                        c56332fO2.A0C("game_id", c48215Mw4 != null ? c48215Mw4.A0f : null);
                        c56332fO2.A0A("is_e2ee", boolA0K);
                        c56332fO2.A0C("media_type", "IMAGE");
                        c56332fO2.A0C("session_id", nh0.A0K);
                        c56332fO2.A0B(AbstractC76793hO.A00(27), lA0c);
                        c56332fO2.A08(EnumC40051IzR.CUSTOM_UPDATE, "update_trigger");
                        c56332fO2.Beo();
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    C41911Jra.A00(jSp3.A00, jSp3.A02, "message_send_failure", "Schedule armadillo custom update sending failed.", th2);
                    return;
                }
            case 22:
                AbstractC1519679d abstractC1519679d7 = (AbstractC1519679d) obj;
                C40795JSr c40795JSr = (C40795JSr) A02(this, abstractC1519679d7);
                I84 i84 = (I84) abstractC1519679d7.A03;
                if (i84 == null || (c38074I6pA0w = i84.A0w()) == null || c38074I6pA0w.A0L(3029410, C38073I6o.class, -175401406) == null || (c38074I6pA0w2 = i84.A0w()) == null || (ht4A0J10 = C18N.A0J(c38074I6pA0w2, C38073I6o.class, 3029410, -175401406)) == null) {
                    c40795JSr.A02.onFailure(null);
                    return;
                }
                ht4A0J10.A0M(-2001937414, C36798HdS.class, 1015453512);
                c40294J8p = c40795JSr.A03;
                FbUserSession fbUserSession3 = c40795JSr.A00;
                AbstractC40275J7u abstractC40275J7u = c40795JSr.A01;
                C38074I6p c38074I6pA0w3 = i84.A0w();
                C36798HdS c36798HdS = (c38074I6pA0w3 == null || (ht4A0J11 = C18N.A0J(c38074I6pA0w3, C38073I6o.class, 3029410, -175401406)) == null) ? null : (C36798HdS) AbstractC165607oQ.A0H(ht4A0J11, C36798HdS.class, -2001937414, 1015453512);
                C38074I6p c38074I6pA0w4 = i84.A0w();
                boolean zEquals = "fullscreen_dialog".equals(c38074I6pA0w4 != null ? c38074I6pA0w4.A0t(-924862550) : null);
                z = true;
                C37343HoH c37343HoH = c40294J8p.A07;
                LithoView lithoView2 = c37343HoH.A02;
                if (lithoView2 != null && c37343HoH.A05 != null && c36798HdS != null) {
                    C24750yX.A0C(lithoView2.A0A);
                    HXW hxwA00 = abstractC40275J7u.A00(fbUserSession3, c36798HdS);
                    if (hxwA00 != null) {
                        ViewGroup.LayoutParams layoutParamsA0U2 = AbstractC36438HSt.A0U(c37343HoH.A05);
                        C24750yX.A0K(layoutParamsA0U2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParamsA0U2;
                        LithoView lithoView3 = c37343HoH.A02;
                        if (zEquals) {
                            if (lithoView3 != null) {
                                lithoView3.A10(hxwA00);
                            }
                            RoundedCornersFrameLayout roundedCornersFrameLayout2 = c37343HoH.A05;
                            if (roundedCornersFrameLayout2 != null) {
                                roundedCornersFrameLayout2.A0U(40.0f, 40.0f, 0.0f, 0.0f);
                            }
                            layoutParams2.removeRule(13);
                        } else {
                            if (lithoView3 != null) {
                                lithoView3.A10(hxwA00);
                            }
                            RoundedCornersFrameLayout roundedCornersFrameLayout3 = c37343HoH.A05;
                            if (roundedCornersFrameLayout3 != null) {
                                roundedCornersFrameLayout3.setCornerRadius(40.0f);
                            }
                            layoutParams2.addRule(13);
                        }
                        RoundedCornersFrameLayout roundedCornersFrameLayout4 = c37343HoH.A05;
                        if (roundedCornersFrameLayout4 != null) {
                            roundedCornersFrameLayout4.setLayoutParams(layoutParams2);
                        }
                    }
                }
                c40294J8p.A0A = z;
                ((C41708JmD) c40294J8p.A03.get()).A02();
                c40161J3a = (C40161J3a) c40294J8p.A05.get();
                if (C273418w.A0C(c40161J3a.A01).isMarkerOn(57542984)) {
                    return;
                }
                C273418w.A0C(c40161J3a.A01).markerEnd(57542984, (short) 2);
                return;
            case 23:
                AbstractC1519679d abstractC1519679d8 = (AbstractC1519679d) obj;
                C40779JRy c40779JRy = (C40779JRy) A02(this, abstractC1519679d8);
                C124755u4 c124755u43 = null;
                I85 i85 = (I85) abstractC1519679d8.A03;
                if (i85 == null || (c38082I6xA0w = i85.A0w()) == null || c38082I6xA0w.A0L(3029410, C38079I6u.class, -1917929129) == null || (c38082I6xA0w2 = i85.A0w()) == null || (ht4A0J12 = C18N.A0J(c38082I6xA0w2, C38079I6u.class, 3029410, -1917929129)) == null) {
                    c40779JRy.A01.onFailure(null);
                    return;
                }
                C24750yX.A0C(ht4A0J12.A0I());
                c40294J8p = c40779JRy.A02;
                FbUserSession fbUserSession4 = c40779JRy.A00;
                C38082I6x c38082I6xA0w3 = i85.A0w();
                if (c38082I6xA0w3 == null || (ht4A0J15 = C18N.A0J(c38082I6xA0w3, C38079I6u.class, 3029410, -1917929129)) == null) {
                    c124755u4 = null;
                } else {
                    TreeJNI treeJNIA0I = ht4A0J15.A0I();
                    C24750yX.A0C(treeJNIA0I);
                    c124755u4 = (C124755u4) treeJNIA0I;
                }
                C38082I6x c38082I6xA0w4 = i85.A0w();
                boolean zEquals2 = "fullscreen_dialog".equals(c38082I6xA0w4 != null ? c38082I6xA0w4.A0t(-924862550) : null);
                C38082I6x c38082I6xA0w5 = i85.A0w();
                if (c38082I6xA0w5 == null || (ht4A0J14 = C18N.A0J(c38082I6xA0w5, C38081I6w.class, -1221270899, 30820020)) == null) {
                    c124755u42 = null;
                } else {
                    TreeJNI treeJNIA0I2 = ht4A0J14.A0I();
                    C24750yX.A0C(treeJNIA0I2);
                    c124755u42 = (C124755u4) treeJNIA0I2;
                }
                C38082I6x c38082I6xA0w6 = i85.A0w();
                if (c38082I6xA0w6 != null && (ht4A0J13 = C18N.A0J(c38082I6xA0w6, C38080I6v.class, -1268861541, -1665017545)) != null) {
                    TreeJNI treeJNIA0I3 = ht4A0J13.A0I();
                    C24750yX.A0C(treeJNIA0I3);
                    c124755u43 = (C124755u4) treeJNIA0I3;
                }
                c40294J8p.A07.A02(fbUserSession4, c124755u4, c124755u42, c124755u43, (C36705Hbs) ECG.A0s(c40294J8p.A02), zEquals2);
                z = true;
                c40294J8p.A0A = z;
                ((C41708JmD) c40294J8p.A03.get()).A02();
                c40161J3a = (C40161J3a) c40294J8p.A05.get();
                if (C273418w.A0C(c40161J3a.A01).isMarkerOn(57542984)) {
                }
                break;
            case 24:
                HT4 ht411 = (HT4) obj;
                if (ht411 != null) {
                    HT4 ht4A0J20 = C18N.A0J(ht411, C38060I6b.class, 531325955, 2115575693);
                    HT4 ht4A0J21 = (ht4A0J20 == null || (ht4A0J9 = C18N.A0J(ht4A0J20, C38059I6a.class, -434758211, 517692717)) == null) ? null : C18N.A0J(ht4A0J9, I6Z.class, 3619493, -724703269);
                    C41724JmU c41724JmU = (C41724JmU) this.A00;
                    C40778JRx c40778JRx = c41724JmU.A0E;
                    if (c40778JRx != null && ht4A0J21 != null) {
                        HT4 ht4A0J22 = C18N.A0J(ht4A0J20, C38059I6a.class, -434758211, 517692717);
                        String strA0t9 = ht4A0J22 != null ? ht4A0J22.A0t(-434802094) : null;
                        final C124755u4 c124755u4A0g2 = AbstractC36438HSt.A0g(ht4A0J21);
                        final int intValue = ht4A0J20.getIntValue(1519016867);
                        String strA0t10 = ht4A0J20.A0t(1065802260);
                        final QuicksilverActivity quicksilverActivity = c40778JRx.A01;
                        final Boolean bool = c40778JRx.A02;
                        final FbUserSession fbUserSession5 = c40778JRx.A00;
                        if (quicksilverActivity.A00 != 11) {
                            if (strA0t9.equals("refresh_tournament_menu")) {
                                QuicksilverActivity.A1O(quicksilverActivity, bool, strA0t10);
                            } else {
                                QuicksilverActivity.A1P(quicksilverActivity, new Runnable() { // from class: X.OFV
                                    public static final String __redex_internal_original_name = "QuicksilverActivity$$ExternalSyntheticLambda6";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        QuicksilverActivity quicksilverActivity2 = quicksilverActivity;
                                        FbUserSession fbUserSession6 = fbUserSession5;
                                        Boolean bool2 = bool;
                                        C124755u4 c124755u44 = c124755u4A0g2;
                                        int i7 = intValue;
                                        LithoView lithoView4 = quicksilverActivity2.A0A;
                                        C27831D8n c27831D8n = quicksilverActivity2.A0D;
                                        C41681s6 c41681s6 = quicksilverActivity2.A09;
                                        boolean zA1P = AnonymousClass001.A1P(quicksilverActivity2.A00, 11);
                                        boolean zA1S = QuicksilverActivity.A1S(quicksilverActivity2);
                                        boolean zBooleanValue = bool2.booleanValue();
                                        lithoView4.A10(c27831D8n.A02(fbUserSession6, c124755u44, QuicksilverActivity.A1A(quicksilverActivity2), c41681s6, quicksilverActivity2.A0Y, i7, zA1P, zA1S, zBooleanValue, QuicksilverActivity.A1T(quicksilverActivity2), C0RG.A01.equals(quicksilverActivity2.A0E.A0E), false, false));
                                        AbstractC93734aB.A0I(quicksilverActivity2.A08).postDelayed(new RunnableC50137ODx(fbUserSession6, quicksilverActivity2, zBooleanValue), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                                    }
                                });
                            }
                        }
                    }
                    HT4 ht4A0J23 = C18N.A0J(ht411, C38060I6b.class, 531325955, 2115575693);
                    if (ht4A0J23 == null || (ht4A0J7 = C18N.A0J(ht4A0J23, I6Y.class, -444060360, 1261080355)) == null || (ht4A0J8 = C18N.A0J(ht4A0J7, I6X.class, 3619493, -1320996015)) == null || (j5d = c41724JmU.A0G) == null) {
                        return;
                    }
                    C124755u4 c124755u4A0g3 = AbstractC36438HSt.A0g(ht4A0J8);
                    C24750yX.A0G(c124755u4A0g3, 0);
                    j5d.A01 = c124755u4A0g3;
                    return;
                }
                return;
            case 25:
                BTP btp = (BTP) obj;
                ((C40226J5p) A02(this, btp)).A04 = btp;
                return;
            case 26:
                ((C143486nD) this.A00).A00 = (ImmutableList) obj;
                return;
            case 27:
                List list = (List) obj;
                C39061IfX c39061IfX = (C39061IfX) this.A00;
                stickerGridView = c39061IfX.A03;
                if (stickerGridView == null || list == null) {
                    return;
                }
                kx1 = new KX1(c39061IfX, stickerGridView, list);
                stickerGridView.post(kx1);
                return;
            case 28:
                BTP btp2 = (BTP) obj;
                C39058IfU c39058IfU = (C39058IfU) this.A00;
                stickerGridView = c39058IfU.A09;
                if (stickerGridView != null) {
                    kx1 = new KX2(btp2, c39058IfU, stickerGridView);
                    stickerGridView.post(kx1);
                    return;
                }
                return;
            case 29:
                OperationResult operationResult = (OperationResult) obj;
                str5 = "Survey Remix: ";
                if (operationResult == null) {
                    str7 = "Failed to get a valid response when sending answers";
                    C18960nH.A0G(str5, str7);
                    return;
                } else {
                    if (operationResult.success || operationResult.errorCode != EnumC37701k2.API_ERROR) {
                        return;
                    }
                    c35261ff = ((K4S) this.A00).A01;
                    str6 = "remix_net_simon_post_answers_bad_request";
                    c35261ff.A00(str6);
                    return;
                }
            case 30:
                OperationResult operationResult2 = (OperationResult) obj;
                if (operationResult2 == null) {
                    str5 = "Survey Remix: ";
                    str7 = "Failed to get a valid response when sending event";
                    C18960nH.A0G(str5, str7);
                    return;
                } else {
                    if (operationResult2.success || operationResult2.errorCode != EnumC37701k2.API_ERROR) {
                        return;
                    }
                    c35261ff = ((K4S) this.A00).A01;
                    str6 = "remix_net_tessa_event_bad_request";
                    c35261ff.A00(str6);
                    return;
                }
            case 31:
                C1076553s c1076553sA03 = C1075053c.A03();
                C40983JaD c40983JaD = (C40983JaD) this.A00;
                C40983JaD.A00(c1076553sA03.A03(c40983JaD.A05.getResources(), null, c40983JaD.A0A, null, c40983JaD.A0D, C5LL.A01((Uri) obj, null), c40983JaD.A09, false), c40983JaD, true);
                return;
            case 32:
                AbstractC1519679d abstractC1519679d9 = (AbstractC1519679d) obj;
                if (abstractC1519679d9 == null || (graphQLPage = (GraphQLPage) abstractC1519679d9.A03) == null || (c56521SCcA0W = graphQLPage.A0W()) == null || !c56521SCcA0W.A0V(1876747116)) {
                    return;
                }
                C41681s6 c41681s6 = (C41681s6) this.A00;
                if (c41681s6.A02 != null) {
                    c41681s6.A0T(AbstractC165627oS.A0W(false, 0), "updateState:SottoPaywallPluginComponent.updateShouldShowPaywall");
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C2D2 c2d2 = (C2D2) obj;
                if (c2d2 != null) {
                    BlurThreadTileView blurThreadTileView = (BlurThreadTileView) this.A00;
                    blurThreadTileView.A04 = c2d2;
                    blurThreadTileView.A03.setImageDrawable(new BitmapDrawable(blurThreadTileView.getResources(), AbstractC22353AkE.A0D(c2d2)));
                    return;
                }
                return;
            case 34:
                ImmutableList immutableList2 = (ImmutableList) obj;
                J6T j6t = (J6T) this.A00;
                synchronized (j6t) {
                    c40869JVv = j6t.A05;
                }
                if (c40869JVv != null && immutableList2 != null) {
                    c40869JVv.A00(immutableList2);
                }
                synchronized (j6t) {
                    j6t.A07 = immutableList2;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                AbstractC1519679d abstractC1519679d10 = (AbstractC1519679d) obj;
                KIU kiu = (KIU) this.A00;
                L6X l6x = kiu.A02;
                l6x.BiQ("dialog_nt_fetch_success");
                if (abstractC1519679d10 != null && (obj5 = abstractC1519679d10.A03) != null) {
                    C42024Ju1 c42024Ju1 = kiu.A03;
                    HT4 ht412 = (HT4) obj5;
                    Context context2 = kiu.A00;
                    if (ht412 != null && ht412.A0L(-1246481200, I7P.class, 2141876609) != null) {
                        C38393IJq c38393IJqA05 = C38677IUs.A05(AbstractC22352AkD.A0L(context2));
                        c38393IJqA05.A2P(AbstractC36438HSt.A0g(C18N.A0J(ht412, I7P.class, -1246481200, 2141876609)));
                        C42024Ju1.A00(context2, null, c38393IJqA05.A2N(), c42024Ju1, false);
                        l6x.ARE(l6x.AuE());
                        return;
                    }
                }
                ((KIL) l6x).ATB("dialog_nt_fetch_empty", null);
                return;
            case 36:
                FetchZeroOptinContentRequestResult fetchZeroOptinContentRequestResult = (FetchZeroOptinContentRequestResult) obj;
                NativeOptinInterstitialActivity nativeOptinInterstitialActivity = (NativeOptinInterstitialActivity) this.A00;
                nativeOptinInterstitialActivity.A0G = fetchZeroOptinContentRequestResult;
                if (fetchZeroOptinContentRequestResult == null) {
                    nativeOptinInterstitialActivity.finish();
                }
                nativeOptinInterstitialActivity.A02.setVisibility(8);
                nativeOptinInterstitialActivity.A0A.setText(nativeOptinInterstitialActivity.A0G.mOptinDeclineButtonText);
                nativeOptinInterstitialActivity.A0A.setContentDescription(nativeOptinInterstitialActivity.A0G.mOptinDeclineButtonText);
                nativeOptinInterstitialActivity.A0B.setText(nativeOptinInterstitialActivity.A0G.mOptinConfirmButtonText);
                nativeOptinInterstitialActivity.A0B.setContentDescription(nativeOptinInterstitialActivity.A0G.mOptinConfirmButtonText);
                nativeOptinInterstitialActivity.A0F.setText(nativeOptinInterstitialActivity.A0G.mTitle);
                nativeOptinInterstitialActivity.A0F.setContentDescription(nativeOptinInterstitialActivity.A0G.mTitle);
                nativeOptinInterstitialActivity.A0E.setText(nativeOptinInterstitialActivity.A0G.mDescriptionText);
                nativeOptinInterstitialActivity.A0E.setContentDescription(nativeOptinInterstitialActivity.A0G.mDescriptionText);
                if (!AbstractC29281Ij.A0A(nativeOptinInterstitialActivity.A0G.mLogoUrl.toString())) {
                    Uri uri3 = nativeOptinInterstitialActivity.A0G.mLogoUrl;
                    C53G c53gA0Q = AbstractC165627oS.A0Q();
                    c53gA0Q.A04(C01892.zero_optin_celltower);
                    AbstractC1286864n.A01(uri3, nativeOptinInterstitialActivity.A00, AbstractC22352AkD.A0G(c53gA0Q), NativeOptinInterstitialActivity.A0I);
                }
                nativeOptinInterstitialActivity.A0D.setVisibility(8);
                if (!AbstractC29281Ij.A0A(nativeOptinInterstitialActivity.A0G.mFriendsText)) {
                    nativeOptinInterstitialActivity.A0D.setText(nativeOptinInterstitialActivity.A0G.mFriendsText);
                    nativeOptinInterstitialActivity.A0D.setContentDescription(nativeOptinInterstitialActivity.A0G.mFriendsText);
                    nativeOptinInterstitialActivity.A0D.setVisibility(0);
                }
                nativeOptinInterstitialActivity.A06.setVisibility(8);
                if (!nativeOptinInterstitialActivity.A0G.mProfilePictureUrls.isEmpty()) {
                    nativeOptinInterstitialActivity.A06.A06(nativeOptinInterstitialActivity.A0G.mProfilePictureUrls);
                    nativeOptinInterstitialActivity.A06.setVisibility(0);
                }
                nativeOptinInterstitialActivity.A0C.setText(nativeOptinInterstitialActivity.A0G.mLegalDisclaimerText);
                nativeOptinInterstitialActivity.A0C.setContentDescription(nativeOptinInterstitialActivity.A0G.mLegalDisclaimerText);
                try {
                    Linkify.addLinks(nativeOptinInterstitialActivity.A0C, Pattern.compile(Pattern.quote(nativeOptinInterstitialActivity.A0G.mLearnMoreText)), (String) null, (Linkify.MatchFilter) null, new C42168Jyn(nativeOptinInterstitialActivity));
                } catch (RuntimeException e) {
                    e.getMessage();
                }
                nativeOptinInterstitialActivity.A01.setVisibility(0);
                nativeOptinInterstitialActivity.A03.setVisibility(0);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                str8 = ((ZeroOptinResult) obj).mStatus;
                str9 = "optin";
                if (str8.equals(str9)) {
                    NativeOptinInterstitialActivity nativeOptinInterstitialActivity2 = (NativeOptinInterstitialActivity) this.A00;
                    CallerContext callerContext3 = NativeOptinInterstitialActivity.A0I;
                    ((ScheduledExecutorService) ECG.A0t(nativeOptinInterstitialActivity2.A08)).schedule(new KTZ(nativeOptinInterstitialActivity2), 15000L, TimeUnit.MILLISECONDS);
                }
                obj2 = this.A00;
                ((FbFragmentActivity) obj2).finish();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                str8 = ((ZeroOptoutResult) obj).mStatus;
                str9 = "optout";
                if (str8.equals(str9)) {
                }
                obj2 = this.A00;
                ((FbFragmentActivity) obj2).finish();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                JU3 ju3 = (JU3) obj;
                NativeTermsAndConditionsActivity nativeTermsAndConditionsActivity = (NativeTermsAndConditionsActivity) this.A00;
                if (ju3 == null) {
                    nativeTermsAndConditionsActivity.finish();
                }
                nativeTermsAndConditionsActivity.runOnUiThread(new KVV(nativeTermsAndConditionsActivity, ju3));
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                FetchZeroInterstitialContentResult fetchZeroInterstitialContentResult = (FetchZeroInterstitialContentResult) obj;
                Iterator it = new HashSet(((J7R) this.A00).A03).iterator();
                while (it.hasNext()) {
                    ((InterfaceC44476KxI) it.next()).C5W(fetchZeroInterstitialContentResult);
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                DialogC39083Ifu dialogC39083Ifu = (DialogC39083Ifu) this.A00;
                ((C41771sF) dialogC39083Ifu.A01.get()).A0K(dialogC39083Ifu.A00, "new_res_expiration_ack_action");
                return;
            default:
                VideoInputStream videoInputStream = (VideoInputStream) obj;
                C41889JrA c41889JrA = (C41889JrA) this.A00;
                C41889JrA c41889JrA2 = C41889JrA.A0C;
                synchronized (c41889JrA.A08) {
                    EnumC39747IuG enumC39747IuG = (EnumC39747IuG) c41889JrA.A0A.getValue();
                    if (enumC39747IuG != EnumC39747IuG.A02) {
                        c41889JrA.A01 = videoInputStream;
                        z2 = true;
                        if (videoInputStream != null) {
                            videoInputStream.enable(true);
                        }
                        if (enumC39747IuG != EnumC39747IuG.A03) {
                            z2 = false;
                        }
                    }
                }
                if (z2) {
                    Handler handler = c41889JrA.A07;
                    Runnable runnable = c41889JrA.A09;
                    handler.removeCallbacks(runnable);
                    handler.postDelayed(runnable, 0L);
                    return;
                }
                return;
        }
    }

    public KJX(Object obj, int i) {
        this.f2448$t = i;
        this.A00 = obj;
    }
}
