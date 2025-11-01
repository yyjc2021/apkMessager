package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.PowerManager;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import android.preference.PreferenceScreen;
import android.webkit.CookieManager;
import com.facebook.account.common.logging.AccountSwitchPerfLogger;
import com.facebook.auth.protocol.FacebookAccountInfoResult;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bugreporter.activity.bugreport.BugReportFragment;
import com.facebook.bugreporter.m4a.thankyou.BugReporterM4aThankYouFragment;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.contacts.interfaces.model.ContactsUploadState;
import com.facebook.contacts.upload.ContactsUploadRunner;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.growth.model.DeviceOwnerData;
import com.facebook.litho.LithoView;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSplash;
import com.facebook.messaging.neue.nux.profilepic.PartialNuxCameraFragment;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messenger.bugreporter.bottomsheet.MessengerBugReporterMenuBottomSheetDialogFragment;
import com.facebook.msys.mci.DataTask;
import com.facebook.msys.mci.NetworkUtils;
import com.facebook.msys.mci.UrlRequest;
import com.facebook.native_bridge.NativeDataPromise;
import com.facebook.nativetemplates.p080fb.action.zeroopenzeroratedcheckoutv2.OpenZeroRatedCheckoutActivity;
import com.facebook.oauthaccountlinking.OAuthAccountLinkingActivityBase;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.oxygen.preloads.integration.appupdates.orca.AppUpdatePreferenceFragment;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.payments.auth.AuthenticationActivity;
import com.facebook.payments.auth.fingerprint.FingerprintNuxDialogFragment;
import com.facebook.payments.auth.pin.model.PaymentPin;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p2p.messenger.core.prefs.PaymentsPreferenceActivity;
import com.facebook.payments.p2p.messenger.core.prefs.method.verification.PaymentMethodVerificationHostActivity;
import com.facebook.quickpromotion.debug.QuickPromotionSettingsActivity;
import com.facebook.quicksilver.QuicksilverActivity;
import com.facebook.quicksilver.webviewservice.QuicksilverSandboxConsentBottomSheetActivity;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.service.models.FetchStickerPacksResult;
import com.facebook.stickers.store.StickerStoreFragment;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.widget.loadingindicator.LoadingIndicatorView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.instagram.common.notifications.push.intf.PushChannelType;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import com.mapbox.mapboxsdk.style.layers.Property;
import com.spotify.sdk.android.auth.AuthorizationRequest;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LFk implements C4LW {

    /* renamed from: $t */
    public final int f2703$t;
    public final Object A00;

    @NeverInline
    public LFk(Object obj, int i) {
        this.f2703$t = i;
        this.A00 = obj;
    }

    public static LFk A00(Object obj, int i) {
        return new LFk(obj, i);
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        ContactsUploadState contactsUploadState;
        ContactsUploadState contactsUploadState2;
        C46178Lso c46178Lso;
        AtomicBoolean atomicBoolean;
        C0NH c0nhA0I;
        String name;
        String strA00;
        C46349Lxf c46349Lxf;
        NxS nxS;
        switch (this.f2703$t) {
            case 1:
                C48411N3u c48411N3u = (C48411N3u) this.A00;
                String message = th.getMessage();
                C0M4 c0m4 = c48411N3u.A09;
                C18N.A0V(c0m4).markerAnnotate(9699334, "logout_error", message);
                AbstractC44813L6s.A12(c0m4, 9699334);
                return;
            case 2:
                C24750yX.A0G(th, 0);
                ((InterfaceC50507OVy) this.A00).onFailure(th);
                return;
            case 3:
                C24750yX.A0G(th, 0);
                ((N07) this.A00).A00(th);
                return;
            case 4:
                BugReportFragment bugReportFragment = ((MenuItemOnMenuItemClickListenerC48787Nb0) this.A00).A00;
                bugReportFragment.A0B = false;
                BugReportFragment.A04(bugReportFragment);
                BugReportFragment.A03(null, bugReportFragment);
                C0M4 c0m42 = bugReportFragment.A0L;
                C48703NLp.A01(AbstractC44810L6p.A0L(c0m42), "report_finalization_failed", "report_state");
                AbstractC44810L6p.A0L(c0m42).A04(th.toString());
                return;
            case 5:
                C2D2.A04((C2D2) this.A00);
                return;
            case 6:
                C49182Nio c49182Nio = (C49182Nio) this.A00;
                c49182Nio.A05.setException(th.getMessage());
                c49182Nio.A08 = false;
                return;
            case 7:
                LSv lSv = (LSv) this.A00;
                if (lSv.isAdded()) {
                    LoadingIndicatorView loadingIndicatorView = lSv.A02;
                    String string = lSv.getString(2132019785);
                    C49842O0u c49842O0u = new C49842O0u(lSv, 0);
                    loadingIndicatorView.A0D = string;
                    LoadingIndicatorView.A00(c49842O0u, loadingIndicatorView);
                    return;
                }
                return;
            case 8:
                C18960nH.A0H("com.facebook.contacts.upload.ContactsUploadRunner", "Contacts upload failed: ", th);
                ContactsUploadRunner contactsUploadRunner = (ContactsUploadRunner) this.A00;
                contactsUploadRunner.A08 = null;
                C35291fi c35291fi = contactsUploadRunner.A00;
                if (LNJ.A00 == null) {
                    synchronized (LNJ.class) {
                        if (LNJ.A00 == null) {
                            LNJ.A00 = new LNJ(c35291fi);
                        }
                    }
                }
                LNJ lnj = LNJ.A00;
                C2R7 c2r7A0H = ECF.A0H("contacts_upload_failed");
                c2r7A0H.A0E("pigeon_reserved_keyword_module", "contacts_upload");
                lnj.A03(c2r7A0H);
                if (th instanceof ServiceException) {
                    synchronized (contactsUploadRunner) {
                        contactsUploadState2 = contactsUploadRunner.A05;
                    }
                    contactsUploadState = new ContactsUploadState(EnumC46566MFt.FAILED, null, (ServiceException) th, contactsUploadState2.A01, contactsUploadState2.A00, contactsUploadState2.A02);
                } else {
                    contactsUploadState = new ContactsUploadState(EnumC46566MFt.FAILED, null, null, 0, 0, 0);
                }
                ContactsUploadRunner.A00(contactsUploadState, contactsUploadRunner);
                return;
            case 9:
            case 16:
            case 18:
            case 20:
            case 27:
            case 32:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            default:
                return;
            case 10:
                C24750yX.A0G(th, 0);
                C48318MzC c48318MzC = ((MXX) this.A00).A03;
                if (c48318MzC != null) {
                    c48318MzC.A00();
                    return;
                }
                return;
            case 11:
                C18960nH.A0J(LtJ.__redex_internal_original_name, "Failed to get secure family id", th);
                LtJ ltJ = (LtJ) this.A00;
                C34820Gfu c34820Gfu = ltJ.A02;
                if (c34820Gfu != null) {
                    c34820Gfu.DDQ();
                }
                LtJ.A05(ltJ, "");
                return;
            case 12:
                c46178Lso = (C46178Lso) this.A00;
                C28051Cd c28051Cd = C46178Lso.A0W;
                atomicBoolean = c46178Lso.A0L;
                atomicBoolean.set(true);
                C46178Lso.A04(c46178Lso);
                return;
            case 13:
                c46178Lso = (C46178Lso) this.A00;
                C28051Cd c28051Cd2 = C46178Lso.A0W;
                AbstractC44810L6p.A0J(c46178Lso.A07).A0A(EnumC46611MHt.A0s);
                atomicBoolean = c46178Lso.A0K;
                atomicBoolean.set(true);
                C46178Lso.A04(c46178Lso);
                return;
            case 14:
                C24750yX.A0G(th, 0);
                AbstractC93754aD.A1H((C0NX) C273418w.A0D(((NEn) this.A00).A01), "MessengerBrowserCtmHelperImpl", th, 619059562);
                return;
            case 15:
                AbstractC44812L6r.A0b(((C37971kW) this.A00).A00).A08(EnumC46611MHt.A0e);
                return;
            case 17:
                ((AnonymousClass651) this.A00).A06 = false;
                return;
            case 19:
                C02M.A05("StreamUploadDataTask.onFailure", -524533622);
                C49605NrK c49605NrK = (C49605NrK) this.A00;
                DataTask dataTask = c49605NrK.A0B;
                C5RQ c5rqA01 = C33091bI.A01(dataTask.mUrlRequest);
                String message2 = th.getMessage();
                if (c5rqA01 != null) {
                    C0M4 c0m43 = c49605NrK.A09;
                    ECF.A0y(c0m43).markPointWithEditor(ECF.A0y(c0m43).generateFlowId(c5rqA01.A01, c5rqA01.A00), "client_network_inbound_failure").addPointData("error", message2).markerEditingCompleted();
                }
                c49605NrK.A0J = EnumC46572MFz.FINISHED;
                C18960nH.A0N(C49605NrK.__redex_internal_original_name, "handleDataTask failed for handleUploadTasktype with ", th.getMessage());
                NetworkUtils.A02(dataTask, c49605NrK.A0C, NetworkUtils.A00(c49605NrK.A0D), null, new IOException(th), C49605NrK.__redex_internal_original_name, null);
                C47931Mqh c47931Mqh = c49605NrK.A0A;
                c47931Mqh.A00.A0B.remove(c47931Mqh.A01.mTaskIdentifier);
                C02M.A00(-812797190);
                return;
            case 21:
                C18960nH.A05(PartialNuxCameraFragment.class, "Error saving picture to file", th);
                c0nhA0I = C18N.A0I(((PartialNuxCameraFragment) this.A00).A0W);
                name = "partial_nux_camera_error_saving_file";
                strA00 = AbstractC36434HSp.A00(84);
                c0nhA0I.softReport(name, strA00, th);
                return;
            case 22:
            case 23:
                NOx.A02((NOx) this.A00);
                return;
            case 24:
                if (((OpenZeroRatedCheckoutActivity) this.A00).A0F == null) {
                    C24750yX.A0O("sessionId");
                    throw C0RU.createAndThrow();
                }
                return;
            case 25:
            case 26:
                C24750yX.A0G(th, 0);
                Intent intentPutExtra = AbstractC76803hP.A03().putExtra("result_type", "new_access_token").putExtra("error", th.getMessage());
                C24750yX.A0C(intentPutExtra);
                OAuthAccountLinkingActivityBase oAuthAccountLinkingActivityBase = (OAuthAccountLinkingActivityBase) this.A00;
                oAuthAccountLinkingActivityBase.setResult(0, intentPutExtra);
                OAuthAccountLinkingActivityBase.A00(oAuthAccountLinkingActivityBase, C0RG.A0Y, null, th.getMessage(), AbstractC22810u3.A00(th));
                oAuthAccountLinkingActivityBase.finish();
                return;
            case 28:
                AuthenticationActivity authenticationActivity = (AuthenticationActivity) this.A00;
                C48315Mz9 c48315Mz9 = authenticationActivity.A0F;
                Intent intentA03 = AbstractC76803hP.A03();
                intentA03.setAction("com.facebook.payments.auth.ACTION_AUTH_DATA_LOADING_SUCCESS");
                C49Y c49y = c48315Mz9.A01;
                c49y.Cur(intentA03);
                boolean z = th instanceof CancellationException;
                AnonymousClass066.A00(authenticationActivity.A01);
                if (z) {
                    c48315Mz9.A00();
                } else {
                    ServiceException serviceExceptionA00 = ServiceException.A00(th);
                    Intent intentA032 = AbstractC76803hP.A03();
                    intentA032.setAction("com.facebook.payments.auth.ACTION_AUTH_DATA_LOADING_FAIL");
                    intentA032.putExtra("auth_Exception", (Serializable) serviceExceptionA00);
                    c49y.Cur(intentA032);
                }
                authenticationActivity.finish();
                return;
            case 29:
                boolean z2 = th instanceof CancellationException;
                NEb nEb = ((NOm) this.A00).A07.A04;
                if (z2) {
                    nEb.A00();
                    return;
                }
                ServiceException.A00(th);
                c46349Lxf = nEb.A00;
                c46349Lxf.A08.A00();
                return;
            case 30:
                ServiceException serviceExceptionA002 = ServiceException.A00(th);
                C18960nH.A0H("FingerprintNuxDialogFragment", "Failed to create nonce", serviceExceptionA002);
                FingerprintNuxDialogFragment fingerprintNuxDialogFragment = (FingerprintNuxDialogFragment) this.A00;
                Context context = fingerprintNuxDialogFragment.getContext();
                if (serviceExceptionA002.errorCode != EnumC37701k2.API_ERROR && context != null) {
                    FbUserSession fbUserSession = fingerprintNuxDialogFragment.A00;
                    AnonymousClass066.A00(fbUserSession);
                    AbstractC48732NOf.A04(fbUserSession, serviceExceptionA002, context);
                }
                fingerprintNuxDialogFragment.A10();
                return;
            case 31:
                C18960nH.A02(LSp.class, "Fetch of payment pin failed.");
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c46349Lxf = (C46349Lxf) this.A00;
                c46349Lxf.A0D = false;
                c46349Lxf.A08.A01();
                c46349Lxf.A08.A00();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                nxS = (NxS) this.A00;
                nxS.A01.DDQ();
                return;
            case 36:
                nxS = (NxS) this.A00;
                Context context2 = nxS.A05;
                FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(context2);
                AbstractC93764aE.A13(fbUserSessionA0N, context2, th);
                AbstractC48732NOf.A01(context2, fbUserSessionA0N, AbstractC48732NOf.A00, th);
                nxS.A01.DDQ();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                PaymentMethodVerificationHostActivity paymentMethodVerificationHostActivity = (PaymentMethodVerificationHostActivity) this.A00;
                paymentMethodVerificationHostActivity.A01.setVisibility(8);
                paymentMethodVerificationHostActivity.A00.setAlpha(0.0f);
                C18N.A0I(paymentMethodVerificationHostActivity.A0D).DBI(AnonymousClass001.A0Y(paymentMethodVerificationHostActivity), "Failed to fetch P2P PaymentCards for the user");
                PaymentMethodVerificationHostActivity.A1G(paymentMethodVerificationHostActivity);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                ((LTE) this.A00).A01.BSX();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                try {
                    String strA002 = AbstractC93724aA.A00(20);
                    OG1 og1 = (OG1) this.A00;
                    C18960nH.A0N(strA002, "RegisterPushToken %s failed %s", og1.A06, th.getMessage());
                    FbUserSession fbUserSession2 = og1.A02;
                    InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
                    String str = og1.A07;
                    EnumC32161Yh enumC32161Yh = og1.A04;
                    PushChannelType pushChannelTypeA01 = C5JA.A01(enumC32161Yh);
                    EnumC56826SXo enumC56826SXo = EnumC56826SXo.FB;
                    String message3 = th.getMessage();
                    AbstractC93754aD.A1N(interfaceC12540aGA0K, str, 1);
                    C24750yX.A0G(pushChannelTypeA01, 2);
                    C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aGA0K, "client_registration_response_received");
                    if (c62112rgA0A.isSampled()) {
                        NHQ.A00(enumC56826SXo, c62112rgA0A, pushChannelTypeA01, str);
                        c62112rgA0A.A7f("exception_message", message3);
                        c62112rgA0A.Beo();
                    }
                    C5JA c5ja = og1.A05;
                    PendingIntent pendingIntentA00 = C5JA.A00(fbUserSession2, enumC32161Yh, c5ja);
                    if (pendingIntentA00 != null) {
                        ((C104884vo) c5ja.A01.get()).A01(pendingIntentA00);
                    }
                    if (c5ja.A07(fbUserSession2, enumC32161Yh, (C5HH) c5ja.A06.get(), strA002, th)) {
                        C0M4 c0m44 = c5ja.A09;
                        C4G1 c4g1A00 = ((C32151Yg) c0m44.get()).A00(enumC32161Yh);
                        C0M4 c0m45 = c5ja.A07;
                        long jAxM = C18N.A0Q(c0m45).AxM(c4g1A00.A0A, LocationComponentOptions.STALE_STATE_DELAY_MS);
                        C5JA.A02(fbUserSession2, enumC32161Yh, c5ja, jAxM);
                        long j = jAxM * 2;
                        if (j > 1800000) {
                            j = 1800000;
                        }
                        C4G1 c4g1A002 = ((C32151Yg) c0m44.get()).A00(enumC32161Yh);
                        C48c c48cA0V = C18P.A0V(c0m45);
                        c48cA0V.CkB(c4g1A002.A0A, j);
                        c48cA0V.commit();
                    }
                    PowerManager.WakeLock wakeLock = og1.A01;
                    if (wakeLock.isHeld()) {
                        C0HT.A01(wakeLock);
                        return;
                    }
                    return;
                } finally {
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C24750yX.A0G(th, 0);
                QuickPromotionSettingsActivity quickPromotionSettingsActivity = (QuickPromotionSettingsActivity) this.A00;
                NOi nOi = quickPromotionSettingsActivity.A07;
                NOi.A04(nOi, "QuickPromotionSettingsActivity", nOi.A00);
                String message4 = th.getMessage();
                if (message4 == null) {
                    message4 = "QuickPromotionSettingsActivity fetch failed";
                }
                NOi.A02(nOi, message4, nOi.A00);
                AbstractC165607oQ.A1G(quickPromotionSettingsActivity, AbstractC36434HSp.A00(241), 1);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ((LJV) this.A00).A00();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C24750yX.A0G(th, 0);
                ((C48320MzE) this.A00).A00();
                return;
            case 44:
                InterfaceC50474OUl interfaceC50474OUl = (InterfaceC50474OUl) this.A00;
                if (interfaceC50474OUl != null) {
                    interfaceC50474OUl.CPc(false);
                    return;
                }
                return;
            case 45:
                C24750yX.A0G(th, 0);
                ((InterfaceC50528OWz) this.A00).onFailure(th);
                return;
            case 46:
                ((QuicksilverSandboxConsentBottomSheetActivity) this.A00).finish();
                return;
            case 47:
                ((NFY) this.A00).A02(false);
                return;
            case 49:
                StickerStoreFragment stickerStoreFragment = (StickerStoreFragment) this.A00;
                C125865w9 c125865w9 = stickerStoreFragment.A0A;
                GD1 gd1 = new GD1(AbstractC93744aC.A05(stickerStoreFragment));
                gd1.A05 = AbstractC22360AkL.A0q(stickerStoreFragment.requireContext());
                gd1.A00(2132023194);
                GRP.A01(gd1, c125865w9);
                c0nhA0I = C18N.A0I(stickerStoreFragment.A0P);
                name = StickerStoreFragment.class.getName();
                strA00 = "Reordering downloaded sticker pack failed";
                c0nhA0I.softReport(name, strA00, th);
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                C18960nH.A05(StickerStoreFragment.class, "Fetching downloaded sticker packs failed", th);
                StickerStoreFragment stickerStoreFragment2 = (StickerStoreFragment) this.A00;
                C18N.A0I(stickerStoreFragment2.A0P).softReport(StickerStoreFragment.class.getName(), "Fetching downloaded sticker packs failed", th);
                StickerStoreFragment.A0B(stickerStoreFragment2, true);
                return;
            case 51:
                ((C48178MvO) this.A00).A02.A00(new C47986Mrb());
                return;
            case 52:
                ((OXB) this.A00).CN7(null, null, th);
                return;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:1240:0x0cd0, code lost:
    
        if (p000X.C0Nt.A05(r3, "com.spotify.music", false) == true) goto L1233;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:1014:0x070c. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:1015:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:1095:0x091c  */
    /* JADX WARN: Removed duplicated region for block: B:1197:0x0bda A[PHI: r10
      0x0bda: PHI (r10v8 java.lang.String) = (r10v3 java.lang.String), (r10v9 java.lang.String) binds: [B:1196:0x0bd8, B:1194:0x0bd5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1203:0x0bf3 A[PHI: r10
      0x0bf3: PHI (r10v4 java.lang.String) = (r10v3 java.lang.String), (r10v8 java.lang.String), (r10v8 java.lang.String), (r10v8 java.lang.String) binds: [B:1196:0x0bd8, B:1198:0x0be0, B:1200:0x0be6, B:1202:0x0bf1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1205:0x0bf6 A[PHI: r6 r10
      0x0bf6: PHI (r6v11 java.lang.String) = (r6v4 java.lang.String), (r6v12 java.lang.String) binds: [B:1204:0x0bf4, B:1202:0x0bf1] A[DONT_GENERATE, DONT_INLINE]
      0x0bf6: PHI (r10v7 java.lang.String) = (r10v4 java.lang.String), (r10v8 java.lang.String) binds: [B:1204:0x0bf4, B:1202:0x0bf1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1211:0x0c0f A[PHI: r6 r10
      0x0c0f: PHI (r6v5 java.lang.String) = (r6v4 java.lang.String), (r6v11 java.lang.String), (r6v11 java.lang.String), (r6v11 java.lang.String) binds: [B:1204:0x0bf4, B:1206:0x0bfc, B:1208:0x0c02, B:1210:0x0c0d] A[DONT_GENERATE, DONT_INLINE]
      0x0c0f: PHI (r10v5 java.lang.String) = (r10v4 java.lang.String), (r10v7 java.lang.String), (r10v7 java.lang.String), (r10v7 java.lang.String) binds: [B:1204:0x0bf4, B:1206:0x0bfc, B:1208:0x0c02, B:1210:0x0c0d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1344:0x1029  */
    /* JADX WARN: Removed duplicated region for block: B:1353:0x105a  */
    /* JADX WARN: Removed duplicated region for block: B:909:0x04ad  */
    /* JADX WARN: Type inference failed for: r5v7, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        boolean z;
        N07 n07;
        C17700kr c17700kr;
        Object obj2;
        ?? A1R;
        ContactsUploadState contactsUploadState;
        C46178Lso c46178Lso;
        String strA0c;
        String strA0t;
        String strA0t2;
        String strA0t3;
        AuthorizationRequest authorizationRequest;
        Object objBPO;
        Object objBPO2;
        InterfaceC50699Ocr interfaceC50699Ocr;
        Object objBPO3;
        InterfaceC50699Ocr interfaceC50699Ocr2;
        Object objBPO4;
        String str;
        C46349Lxf c46349Lxf;
        boolean z2;
        NxS nxS;
        C45884Llo c45884Llo;
        C48265MyI c48265MyI;
        C47986Mrb c47986Mrb;
        Object obj3;
        boolean z3;
        NativeDataPromise nativeDataPromise;
        Object obj4;
        HT4 ht4;
        EnumC46594MHc enumC46594MHc;
        HT4 ht42;
        HT4 ht4A0F;
        TreeJNI treeJNIA0L;
        Object obj5;
        C48c c48cEdit;
        String str2;
        HT4 ht43;
        TreeJNI treeJNIA0L2;
        String strA0t4;
        InterfaceC50699Ocr interfaceC50699Ocr3;
        Object objBPO5;
        InterfaceC50699Ocr interfaceC50699Ocr4;
        Object objBPO6;
        InterfaceC50699Ocr interfaceC50699Ocr5;
        Object objBPO7;
        C46455M2k c46455M2k;
        InterfaceC50423ORz interfaceC50423ORz;
        InterfaceC50567OZc interfaceC50567OZc;
        int i;
        switch (this.f2703$t) {
            case 0:
                Context context = (Context) this.A00;
                AbstractC165607oQ.A1G(context.getApplicationContext(), context.getResources().getString(2132024873), 0);
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                if (bool != null) {
                    z = bool.booleanValue();
                }
                C48411N3u c48411N3u = (C48411N3u) this.A00;
                if (!z) {
                    C18N.A0V(c48411N3u.A09).markerAnnotate(9699334, "logout_error", "Expire Session failed.");
                }
                AccountSwitchPerfLogger.A01(AbstractC44810L6p.A08(c48411N3u.A02), "ExpireSession_end");
                C18N.A0V(c48411N3u.A09).markerEnd(9699334, z ? (short) 2 : (short) 3);
                return;
            case 2:
                JT1 jt1 = (JT1) obj;
                C24750yX.A0G(jt1, 0);
                ((InterfaceC50507OVy) this.A00).CY7(jt1);
                return;
            case 3:
                InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj;
                if (interfaceC50532OXf == null || (obj2 = (InterfaceC50641Obv) interfaceC50532OXf.BAr()) == null) {
                    n07 = (N07) this.A00;
                    c17700kr = C17700kr.A00;
                } else {
                    Object obj6 = (InterfaceC50640Obu) ((HT4) obj2).A0L(-264961449, C45461LeJ.class, 1308806531);
                    if (obj6 != null) {
                        ImmutableList immutableListA0x = AbstractC165607oQ.A0x((HT4) obj6, C45460LeI.class, -1977000007, 1801394200);
                        A1R = AnonymousClass177.A1R(immutableListA0x);
                        Iterator<E> it = immutableListA0x.iterator();
                        while (it.hasNext()) {
                            HT4 ht44 = (HT4) ((InterfaceC50639Obt) it.next());
                            A1R.add(new BSl(ht44.getTimeValue(476403289), ht44.A0l(), 0, ht44.A0r()));
                        }
                    } else {
                        A1R = C17700kr.A00;
                    }
                    n07 = (N07) this.A00;
                    c17700kr = A1R;
                }
                BSl bSl = (BSl) AbstractC12100Xa.A0V(c17700kr);
                if (bSl == null) {
                    n07.A03.invoke("Empty PayPal token list returned");
                    C48710NLy.A01(NBY.A01, "Empty PayPal token list returned");
                    return;
                }
                Context context2 = n07.A00;
                if (C18N.A1X(((C45170LUm) n07.A01).A02, 36324617187776260L)) {
                    C49101NgX c49101NgX = C49101NgX.A01;
                    if (c49101NgX == null) {
                        c49101NgX = new C49101NgX();
                    }
                    c49101NgX.DIG();
                    C49101NgX.A01 = c49101NgX;
                    String cookie = CookieManager.getInstance().getCookie("https://paypal.com");
                    if (cookie == null || cookie.length() == 0 || (!AbstractC18130li.A0V(cookie, "-xy4jNvugy4apqcgwCA99ToihJO", false) && !AbstractC18130li.A0V(cookie, "TzMt8KFk-UazWNRdEnFygT0Iy2u", false))) {
                    }
                } else {
                    String strA00 = NP8.A00(bSl);
                    if (strA00 != null) {
                        AbstractC48728NNx.A03(context2, ECI.A15("https://paypal.com", AbstractC16250gj.A1D(strA00)), true);
                    }
                }
                n07.A02.invoke();
                return;
            case 4:
                Intent intent = (Intent) obj;
                MenuItemOnMenuItemClickListenerC48787Nb0 menuItemOnMenuItemClickListenerC48787Nb0 = (MenuItemOnMenuItemClickListenerC48787Nb0) this.A00;
                BugReportFragment bugReportFragment = menuItemOnMenuItemClickListenerC48787Nb0.A00;
                BugReportFragment.A04(bugReportFragment);
                AbstractC44810L6p.A1K(menuItemOnMenuItemClickListenerC48787Nb0.A01, 36316010071992833L);
                bugReportFragment.A0K.get();
                C47905MqF c47905MqF = new C47905MqF(intent, this);
                BugReporterM4aThankYouFragment bugReporterM4aThankYouFragment = new BugReporterM4aThankYouFragment();
                bugReporterM4aThankYouFragment.A00 = c47905MqF;
                if (bugReportFragment.A1V()) {
                    bugReporterM4aThankYouFragment.A0x(bugReportFragment.getChildFragmentManager(), "BugReportM4aThankYouFragment");
                }
                C0M4 c0m4 = bugReportFragment.A0L;
                C48703NLp.A01(AbstractC44810L6p.A0L(c0m4), "report_finalization_success", "report_state");
                C48703NLp c48703NLpA0L = AbstractC44810L6p.A0L(c0m4);
                FbUserSession fbUserSession = C19p.A07;
                AbstractC93754aD.A1E(c48703NLpA0L.A02);
                C46215Lu0 c46215Lu0 = (C46215Lu0) C273418w.A0D(c48703NLpA0L.A01);
                c46215Lu0.A01(AbstractC93744aC.A0O(c46215Lu0.A00));
                C46214Ltz c46214Ltz = (C46214Ltz) C273418w.A0D(c48703NLpA0L.A00);
                c46214Ltz.A01(AbstractC93744aC.A0O(c46214Ltz.A00));
                BugReportFragment.A03(intent, bugReportFragment);
                return;
            case 5:
                C2D2.A04((C2D2) this.A00);
                return;
            case 6:
                C49182Nio c49182Nio = (C49182Nio) this.A00;
                c49182Nio.A08 = false;
                if (obj == null || (nativeDataPromise = c49182Nio.A05) == null) {
                    return;
                }
                nativeDataPromise.setValue(obj);
                return;
            case 7:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                LSv lSv = (LSv) this.A00;
                if (lSv.isAdded()) {
                    if (abstractC1519679d != null && (obj4 = abstractC1519679d.A03) != null) {
                        HT4 ht45 = (HT4) obj4;
                        if (ht45.A0L(476223877, C45540Lfc.class, -1512737225) != null) {
                            TreeJNI treeJNIA0I = C18N.A0J(C18N.A0J(ht45, C45540Lfc.class, 476223877, -1512737225), C45539Lfb.class, -801074910, 508490348).A0I();
                            C24750yX.A0C(treeJNIA0I);
                            C41681s6 c41681s6 = lSv.A00;
                            AnonymousClass066.A00(c41681s6);
                            C38393IJq c38393IJqA05 = C38677IUs.A05(c41681s6);
                            c38393IJqA05.A2P((C124755u4) treeJNIA0I);
                            LithoView lithoView = lSv.A01;
                            C41681s6 c41681s62 = lSv.A00;
                            AnonymousClass066.A00(c41681s62);
                            ECI.A1N(c38393IJqA05.A2N(), c41681s62, lithoView);
                            LoadingIndicatorView.A01(lSv.A02, C0RG.A0C, false);
                            return;
                        }
                    }
                    LoadingIndicatorView loadingIndicatorView = lSv.A02;
                    String string = lSv.getString(2132019785);
                    C49842O0u c49842O0u = new C49842O0u(lSv, 0);
                    loadingIndicatorView.A0D = string;
                    LoadingIndicatorView.A00(c49842O0u, loadingIndicatorView);
                    C18N.A0I(lSv.A04).DBI(LSv.__redex_internal_original_name, "Native checkpoint NT GraphQL call success but empty result");
                    return;
                }
                return;
            case 8:
                OperationResult operationResult = (OperationResult) obj;
                ContactsUploadRunner contactsUploadRunner = (ContactsUploadRunner) this.A00;
                contactsUploadRunner.A08 = null;
                synchronized (contactsUploadRunner) {
                    contactsUploadState = contactsUploadRunner.A05;
                }
                ContactsUploadRunner.A00(new ContactsUploadState(EnumC46566MFt.SUCCEEDED, operationResult, null, contactsUploadState.A01, contactsUploadState.A00, contactsUploadState.A02), contactsUploadRunner);
                return;
            case 9:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 == null || (ht4 = (HT4) abstractC1519679d2.A03) == null) {
                    return;
                }
                ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x(ht4, C45585LgP.class, 1571078427, -352167359);
                C47714Mmz c47714Mmz = (C47714Mmz) this.A00;
                C4VC c4vc = new C4VC();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C4GG c4ggA0e = C18N.A0e(immutableListA0x2);
                while (c4ggA0e.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                    String strA0t5 = ht4A0V.A0t(326436347);
                    if (strA0t5 != null) {
                        List listA0w = C18O.A0w(strA0t5, " ", 0);
                        if (listA0w.size() == 4) {
                            Rect rect = new Rect(Integer.parseInt(C18N.A0w(listA0w, 0)), Integer.parseInt(C18N.A0w(listA0w, 1)), Integer.parseInt(C18N.A0w(listA0w, 2)), Integer.parseInt(C18N.A0w(listA0w, 3)));
                            String strA0t6 = ht4A0V.A0t(-599088);
                            if (strA0t6 != null) {
                                switch (strA0t6.hashCode()) {
                                    case 69461:
                                        if (strA0t6.equals("FDS")) {
                                            enumC46594MHc = EnumC46594MHc.A04;
                                            break;
                                        } else {
                                            enumC46594MHc = EnumC46594MHc.A02;
                                            break;
                                        }
                                    case 69604:
                                        if (strA0t6.equals("FIG")) {
                                            enumC46594MHc = EnumC46594MHc.A05;
                                            break;
                                        }
                                        break;
                                    case 70449:
                                        if (strA0t6.equals("GEO")) {
                                            enumC46594MHc = EnumC46594MHc.A06;
                                            break;
                                        }
                                        break;
                                    case 76188:
                                        if (strA0t6.equals("MDS")) {
                                            enumC46594MHc = EnumC46594MHc.A08;
                                            break;
                                        }
                                        break;
                                    case 2151504:
                                        if (strA0t6.equals("FBUI")) {
                                            enumC46594MHc = EnumC46594MHc.A03;
                                            break;
                                        }
                                        break;
                                    case 2245165:
                                        if (strA0t6.equals("IGDS")) {
                                            enumC46594MHc = EnumC46594MHc.A07;
                                            break;
                                        }
                                        break;
                                }
                                Map map = c4vc.A00;
                                Object c47916MqR = map.get(enumC46594MHc);
                                if (c47916MqR == null) {
                                    c47916MqR = new C47916MqR();
                                    map.put(enumC46594MHc, c47916MqR);
                                }
                                C47916MqR c47916MqR2 = (C47916MqR) c47916MqR;
                                int iMax = Math.max(0, rect.width() * rect.height());
                                c47916MqR2.A00++;
                                c47916MqR2.A01 += iMax;
                                String strName = enumC46594MHc.name();
                                String strA0t7 = ht4A0V.A0t(-1931014688);
                                arrayListA0t.add(new BTP(rect, enumC46594MHc, AbstractC10760Rg.A0b(strName, strA0t7 != null ? AbstractC18130li.A0G(strA0t7, strA0t7) : null, ':')));
                            }
                        }
                    }
                }
                BTS bts = new BTS(c4vc, AbstractC12100Xa.A0m(arrayListA0t));
                synchronized (c47714Mmz) {
                    C78193kC c78193kC = c47714Mmz.A00;
                    c78193kC.A00 = bts;
                    c78193kC.postInvalidate();
                }
                return;
            case 10:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                if (abstractC1519679d3 == null || (ht42 = (HT4) abstractC1519679d3.A03) == null || (ht4A0F = AbstractC165607oQ.A0F(ht42, C45588LgT.class, 252962943)) == null || (treeJNIA0L = ht4A0F.A0L(-2145569371, LgS.class, -342560592)) == null) {
                    C48318MzC c48318MzC = ((MXX) this.A00).A03;
                    if (c48318MzC != null) {
                        c48318MzC.A00();
                        return;
                    }
                    return;
                }
                boolean booleanValue = treeJNIA0L.getBooleanValue(2017228089);
                boolean booleanValue2 = treeJNIA0L.getBooleanValue(1667966121);
                MXX mxx = (MXX) this.A00;
                if (booleanValue) {
                    C48318MzC c48318MzC2 = mxx.A03;
                    if (c48318MzC2 != null) {
                        QuicksilverActivity.A1I(c48318MzC2.A00);
                        return;
                    }
                    return;
                }
                C48318MzC c48318MzC3 = mxx.A03;
                if (!booleanValue2) {
                    if (c48318MzC3 != null) {
                        DialogC37896Hzm dialogC37896Hzm = c48318MzC3.A00.A02;
                        if (dialogC37896Hzm != null) {
                            dialogC37896Hzm.dismiss();
                        }
                        c48318MzC3.A01.run();
                        return;
                    }
                    return;
                }
                if (c48318MzC3 != null) {
                    boolean booleanValue3 = treeJNIA0L.getBooleanValue(-161443050);
                    QuicksilverActivity quicksilverActivity = c48318MzC3.A00;
                    Runnable runnable = c48318MzC3.A01;
                    DialogC37896Hzm dialogC37896Hzm2 = quicksilverActivity.A02;
                    if (dialogC37896Hzm2 != null) {
                        dialogC37896Hzm2.dismiss();
                    }
                    quicksilverActivity.A03.A00(new C49357Nmh(quicksilverActivity, runnable), "gaming_player", booleanValue3);
                    return;
                }
                return;
            case 11:
                C65592y4 c65592y4 = (C65592y4) obj;
                LtJ ltJ = (LtJ) this.A00;
                C34820Gfu c34820Gfu = ltJ.A02;
                if (c34820Gfu != null) {
                    c34820Gfu.DDQ();
                }
                LtJ.A05(ltJ, c65592y4 != null ? c65592y4.A03 : "");
                return;
            case 12:
                DeviceOwnerData deviceOwnerData = (DeviceOwnerData) obj;
                try {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    if (deviceOwnerData != null) {
                        synchronized (deviceOwnerData) {
                            z3 = !deviceOwnerData.A02.isEmpty();
                        }
                        if (z3) {
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            for (int i2 = 0; i2 < deviceOwnerData.A00().size() && i2 < 10; i2++) {
                                arrayListA0t2.add(deviceOwnerData.A00().get(i2));
                            }
                            mapA0w.put("email", arrayListA0t2);
                            C46178Lso c46178Lso2 = (C46178Lso) this.A00;
                            C28051Cd c28051Cd = C46178Lso.A0W;
                            String strA0T = ((C47P) c46178Lso2.A0B.get()).A0T(mapA0w);
                            if (strA0T != null) {
                                ((AccountLoginSegueSplash) ((AbstractC44967LEr) c46178Lso2).A02).A06 = strA0T;
                                C1E6.A0C(c46178Lso2.A0H, new C49921O4g(strA0T, c46178Lso2, 2), ((C44965LEo) c46178Lso2.A0G.get()).A00("account_search"));
                                return;
                            }
                        }
                    }
                } catch (AbstractC79203mA e) {
                    C18960nH.A0H(C46178Lso.__redex_internal_original_name, "jsonEncode search assisted data failed", e);
                }
                c46178Lso = (C46178Lso) this.A00;
                C28051Cd c28051Cd2 = C46178Lso.A0W;
                c46178Lso.A0L.set(true);
                C46178Lso.A04(c46178Lso);
                return;
            case 13:
                C57E c57e = (C57E) obj;
                c46178Lso = (C46178Lso) this.A00;
                if (c57e != null) {
                    AccountLoginSegueSplash accountLoginSegueSplash = (AccountLoginSegueSplash) ((AbstractC44967LEr) c46178Lso).A02;
                    String str3 = c57e.A00;
                    accountLoginSegueSplash.A07 = str3;
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putString(Property.SYMBOL_Z_ORDER_SOURCE, ConstantsKt.CAMERA_ID_FRONT);
                    ArrayList<String> arrayListA0t3 = AnonymousClass001.A0t();
                    ArrayList<Integer> arrayListA0t4 = AnonymousClass001.A0t();
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    arrayListA0t3.add(str3);
                    AnonymousClass001.A1J(arrayListA0t4, 0);
                    mapA0w2.put(c57e.A01.A02, str3);
                    bundleA0G.putStringArrayList("tokens", arrayListA0t3);
                    bundleA0G.putIntegerArrayList("ig_account_status", arrayListA0t4);
                    bundleA0G.putSerializable("ig_user_id_to_access_token", mapA0w2);
                    C28051Cd c28051Cd3 = C46178Lso.A0W;
                    if (c46178Lso.A03 != null) {
                        AbstractC44812L6r.A0a(c46178Lso.A07, c46178Lso).A0I(EnumC46611MHt.A2o, "ig_sso_");
                        c46178Lso.A03.A05(bundleA0G, "ig_sso_user_info_fetch", 0);
                        return;
                    }
                } else {
                    C28051Cd c28051Cd4 = C46178Lso.A0W;
                    AbstractC44810L6p.A0J(c46178Lso.A07).A0A(EnumC46611MHt.A0s);
                }
                c46178Lso.A0K.set(true);
                C46178Lso.A04(c46178Lso);
                return;
            case 14:
            case 34:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            default:
                return;
            case 15:
                OperationResult operationResult2 = (OperationResult) obj;
                if (operationResult2 != null) {
                    try {
                        ArrayList arrayListA0D = operationResult2.A0D();
                        if (arrayListA0D.isEmpty()) {
                            return;
                        }
                        C37971kW c37971kW = (C37971kW) this.A00;
                        AbstractC44812L6r.A0b(c37971kW.A00).A08(EnumC46611MHt.A0f);
                        Iterator itA0z = C18N.A0z(arrayListA0D);
                        while (itA0z.hasNext()) {
                            FacebookAccountInfoResult facebookAccountInfoResult = (FacebookAccountInfoResult) itA0z.next();
                            String str4 = facebookAccountInfoResult.A02;
                            String str5 = facebookAccountInfoResult.A00;
                            String str6 = facebookAccountInfoResult.A01;
                            if (str4 != null && str4.length() != 0 && str5 != null && str5.length() != 0) {
                                C0M4 c0m42 = c37971kW.A01.A00;
                                C48c c48cA0U = C18P.A0U(c0m42);
                                c48cA0U.CkF(C18O.A0K(C1YC.A0k, str4), str5);
                                c48cA0U.commit();
                                if (str6 != null && str6.length() != 0) {
                                    C48c c48cA0U2 = C18P.A0U(c0m42);
                                    c48cA0U2.CkF(C18O.A0K(C1YC.A0r, str4), str6);
                                    c48cA0U2.commit();
                                }
                            }
                        }
                        return;
                    } catch (Exception e2) {
                        AbstractC19000nL.A04(AbstractC22351AkC.A00(349), "Failed to process Facebook account info result", e2);
                        AbstractC44812L6r.A0b(((C37971kW) this.A00).A00).A08(EnumC46611MHt.A0e);
                        return;
                    }
                }
                return;
            case 16:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) obj;
                NP1 np1 = (NP1) this.A00;
                np1.A05 = true;
                if (abstractC1519679d4 == null || (obj5 = (InterfaceC50651Oc5) abstractC1519679d4.A03) == null) {
                    return;
                }
                ImmutableList immutableListA0x3 = AbstractC165607oQ.A0x((HT4) obj5, LmK.class, 1324428704, 874962142);
                if (immutableListA0x3.isEmpty()) {
                    return;
                }
                HT4 ht46 = (HT4) ((InterfaceC50650Oc4) C18N.A0p(immutableListA0x3));
                String strA0t8 = ht46.A0t(-1143278198);
                if (strA0t8 != null) {
                    C48c c48cEdit2 = C273418w.A0B(np1.A02).edit();
                    c48cEdit2.CkB(NP1.A04(np1, C1DM.A66), Long.parseLong(strA0t8));
                    c48cEdit2.commitImmediately();
                }
                if (ht46.hasFieldValue(1379142281)) {
                    int intValue = ht46.getIntValue(1379142281);
                    C48c c48cEdit3 = C273418w.A0B(np1.A02).edit();
                    c48cEdit3.Ck8(NP1.A04(np1, C1DM.A65), intValue);
                    c48cEdit3.commitImmediately();
                }
                MIX mix = (MIX) ht46.A0h(MIX.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 3500751);
                if (mix != null) {
                    int iOrdinal = mix.ordinal();
                    int i3 = 1;
                    if (iOrdinal != 3) {
                        i3 = 2;
                        if (iOrdinal != 1) {
                            i3 = 0;
                        }
                    }
                    c48cEdit = C273418w.A0B(np1.A02).edit();
                    c48cEdit.Ck8(NP1.A04(np1, C1DM.A67), i3);
                    c48cEdit.commitImmediately();
                    return;
                }
                return;
            case 17:
                ((AnonymousClass651) this.A00).A06 = false;
                return;
            case 18:
                long jA0A = AbstractC93754aD.A0A((Number) obj);
                C46947MXo c46947MXo = (C46947MXo) this.A00;
                c48cEdit = C273418w.A0A(c46947MXo.A01);
                c48cEdit.CkB(AbstractC93754aD.A0a(c46947MXo.A04, C1DM.A5R), jA0A);
                c48cEdit.commitImmediately();
                return;
            case 19:
                C49605NrK c49605NrK = (C49605NrK) this.A00;
                DataTask dataTask = c49605NrK.A0B;
                UrlRequest urlRequest = dataTask.mUrlRequest;
                if (urlRequest != null) {
                    urlRequest.getHttpHeaders();
                    strA0c = AnonymousClass001.A0c("data_trace_id", urlRequest.getHttpHeaders());
                } else {
                    strA0c = null;
                }
                C5RQ c5rqA01 = C33091bI.A01(dataTask.mUrlRequest);
                C33091bI.A07(strA0c, C49605NrK.A00(dataTask.mUrlRequest), 0, 10);
                C49605NrK.A01(c5rqA01, c49605NrK, "client_network_inbound");
                C02M.A05("StreamUploadDataTask.onSuccess", 1903607367);
                c49605NrK.A0J = EnumC46572MFz.FINISHED;
                C47931Mqh c47931Mqh = c49605NrK.A0A;
                c47931Mqh.A00.A0B.remove(c47931Mqh.A01.mTaskIdentifier);
                C02M.A00(-1444519294);
                return;
            case 20:
            case 32:
                Map map2 = (Map) obj;
                if (map2 == null || map2.isEmpty()) {
                    return;
                }
                ((OTw) this.A00).DFw(AbstractC464322m.A0D, C0RG.A01, map2);
                return;
            case 21:
                Uri uri = (Uri) obj;
                Parcelable.Creator creator = MediaResource.CREATOR;
                C5VS c5vs = new C5VS();
                AnonymousClass066.A00(uri);
                c5vs.A03(uri);
                PartialNuxCameraFragment partialNuxCameraFragment = (PartialNuxCameraFragment) this.A00;
                NON non = partialNuxCameraFragment.A0C;
                AnonymousClass066.A00(non);
                Preconditions.checkState(non.A0D);
                c5vs.A0P = non.A0E ? C5VT.A0O : C5VT.A0N;
                c5vs.A07(C5VO.A08);
                ((NOx) AbstractC44810L6p.A0d(partialNuxCameraFragment.A0I)).A06(new MediaResource(c5vs), C0RG.A01);
                String strA002 = AbstractC22351AkC.A00(668);
                C93814aK c93814aK = partialNuxCameraFragment.A0F;
                if (c93814aK != null) {
                    c93814aK.A05(-1);
                }
                partialNuxCameraFragment.A1e(null, strA002);
                return;
            case 22:
                C30333EIp c30333EIp = (C30333EIp) obj;
                int iIntValue = c30333EIp.A03.intValue();
                if (iIntValue != 3) {
                    if (iIntValue != 4) {
                        throw AnonymousClass001.A0L("We should not receive intermediate states");
                    }
                    NOx.A02((NOx) this.A00);
                    return;
                }
                NOx nOx = (NOx) this.A00;
                MediaUploadResult mediaUploadResult = c30333EIp.A00;
                Parcelable.Creator creator2 = MediaResource.CREATOR;
                C5VS c5vs2 = new C5VS();
                c5vs2.A08(nOx.A06);
                c5vs2.A0U = mediaUploadResult;
                MediaResource mediaResource = new MediaResource(c5vs2);
                nOx.A06 = mediaResource;
                NDA nda = nOx.A04;
                FbUserSession fbUserSession2 = nOx.A01;
                C0CO.A02(mediaResource.A02());
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putParcelable(AbstractC165597oP.A00(726), mediaResource);
                C1EZ c1ezA00 = C1ER.A00(C1EO.A00(bundleA0G2, fbUserSession2, NDA.A02, nda.A01, C18M.A00(576), -545187907), true);
                nda.A00 = c1ezA00;
                C1E6.A0E(A00(nOx, 23), c1ezA00, nOx.A09);
                return;
            case 23:
                NOx nOx2 = (NOx) this.A00;
                NOx.A03(nOx2);
                NOx.A04(nOx2, true);
                ((C45E) nOx2.A03.get()).AFU();
                NOx.A01(nOx2);
                return;
            case 24:
                AbstractC1519679d abstractC1519679d5 = (AbstractC1519679d) obj;
                str2 = "sessionId";
                if (abstractC1519679d5 != null && (ht43 = (HT4) abstractC1519679d5.A03) != null && (treeJNIA0L2 = ht43.A0L(947074502, C45859LlO.class, -1107932159)) != null) {
                    treeJNIA0L2.getBooleanValue(-1867169789);
                }
                if (((OpenZeroRatedCheckoutActivity) this.A00).A0F != null) {
                    return;
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 25:
                InterfaceC50532OXf interfaceC50532OXf2 = (InterfaceC50532OXf) obj;
                OAuthAccountLinkingActivityBase oAuthAccountLinkingActivityBase = (OAuthAccountLinkingActivityBase) this.A00;
                OAuthAccountLinkingActivityBase.A00(oAuthAccountLinkingActivityBase, C0RG.A05, null, null, null);
                String strA0t9 = (interfaceC50532OXf2 == null || (interfaceC50699Ocr5 = (InterfaceC50699Ocr) interfaceC50532OXf2.BAr()) == null || (objBPO7 = interfaceC50699Ocr5.BPO()) == null) ? null : ((HT4) objBPO7).A0t(-1718941799);
                if (strA0t9 == null) {
                    strA0t9 = "";
                }
                if (interfaceC50532OXf2 == null || (interfaceC50699Ocr4 = (InterfaceC50699Ocr) interfaceC50532OXf2.BAr()) == null || (objBPO6 = interfaceC50699Ocr4.BPO()) == null || (strA0t4 = ((HT4) objBPO6).A0t(574097147)) == null) {
                    strA0t4 = "";
                }
                int length = strA0t9.length();
                if (length == 0 && strA0t4.length() == 0) {
                    Intent intentPutExtra = AbstractC76803hP.A03().putExtra("result_type", "new_access_token").putExtra("error", "NULL_LOGIN_URL");
                    C24750yX.A0C(intentPutExtra);
                    oAuthAccountLinkingActivityBase.setResult(0, intentPutExtra);
                    OAuthAccountLinkingActivityBase.A00(oAuthAccountLinkingActivityBase, C0RG.A0Y, null, "NULL_LOGIN_URL", null);
                    oAuthAccountLinkingActivityBase.finish();
                    return;
                }
                EnumC46621MId enumC46621MId = (interfaceC50532OXf2 == null || (interfaceC50699Ocr3 = (InterfaceC50699Ocr) interfaceC50532OXf2.BAr()) == null || (objBPO5 = interfaceC50699Ocr3.BPO()) == null) ? null : (EnumC46621MId) ((HT4) objBPO5).A0h(EnumC46621MId.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1752618481);
                Intent intent2 = oAuthAccountLinkingActivityBase.getIntent();
                if (intent2 != null && intent2.getBooleanExtra("is_3p_auth_library_enabled", false)) {
                    NEU.A00.A00(oAuthAccountLinkingActivityBase, new C49962O5z(oAuthAccountLinkingActivityBase), strA0t4, strA0t9, enumC46621MId != null ? enumC46621MId.toString() : null);
                    return;
                }
                OAuthAccountLinkingActivityBase.A00(oAuthAccountLinkingActivityBase, C0RG.A03, null, null, null);
                Intent intent3 = oAuthAccountLinkingActivityBase.getIntent();
                if ((intent3 == null || intent3.getBooleanExtra(AbstractC36434HSp.A00(328), true)) && strA0t4.length() != 0) {
                    Intent data = AbstractC93734aB.A0C().setFlags(268435456).setData(AbstractC93734aB.A0F(strA0t4));
                    C24750yX.A0C(data);
                    if (oAuthAccountLinkingActivityBase.getPackageManager() != null && data.resolveActivity(oAuthAccountLinkingActivityBase.getPackageManager()) != null) {
                        OAuthAccountLinkingActivityBase.A00(oAuthAccountLinkingActivityBase, C0RG.A07, null, null, null);
                        oAuthAccountLinkingActivityBase.startActivity(data);
                        return;
                    }
                }
                if (length == 0) {
                    Intent intentPutExtra2 = AbstractC76803hP.A03().putExtra("result_type", "new_access_token").putExtra("error", "NULL_LOGIN_URL");
                    C24750yX.A0C(intentPutExtra2);
                    oAuthAccountLinkingActivityBase.setResult(0, intentPutExtra2);
                    OAuthAccountLinkingActivityBase.A00(oAuthAccountLinkingActivityBase, C0RG.A0C, null, "NULL_LOGIN_URL", null);
                    oAuthAccountLinkingActivityBase.finish();
                    return;
                }
                if (enumC46621MId == null) {
                    OAuthAccountLinkingActivityBase.A00(oAuthAccountLinkingActivityBase, C0RG.A0B, null, null, null);
                } else {
                    int iOrdinal2 = enumC46621MId.ordinal();
                    if (iOrdinal2 == 3) {
                        OAuthAccountLinkingActivityBase.A00(oAuthAccountLinkingActivityBase, C0RG.A09, null, null, null);
                    } else if (iOrdinal2 == 1) {
                        OAuthAccountLinkingActivityBase.A00(oAuthAccountLinkingActivityBase, C0RG.A08, null, null, null);
                    } else if (iOrdinal2 == 2) {
                        OAuthAccountLinkingActivityBase.A00(oAuthAccountLinkingActivityBase, C0RG.A0A, null, null, null);
                    }
                }
                InterfaceC50856OfS interfaceC50856OfS = oAuthAccountLinkingActivityBase.A02;
                if (interfaceC50856OfS != null) {
                    interfaceC50856OfS.BdW(oAuthAccountLinkingActivityBase, enumC46621MId, strA0t9);
                    return;
                }
                return;
            case 26:
                InterfaceC50532OXf interfaceC50532OXf3 = (InterfaceC50532OXf) obj;
                OAuthAccountLinkingActivityBase oAuthAccountLinkingActivityBase2 = (OAuthAccountLinkingActivityBase) this.A00;
                OAuthAccountLinkingActivityBase.A00(oAuthAccountLinkingActivityBase2, C0RG.A05, null, null, null);
                String strA0t10 = (interfaceC50532OXf3 == null || (interfaceC50699Ocr2 = (InterfaceC50699Ocr) interfaceC50532OXf3.BAr()) == null || (objBPO4 = interfaceC50699Ocr2.BPO()) == null) ? null : ((HT4) objBPO4).A0t(-1904089585);
                if (strA0t10 == null) {
                    strA0t10 = "";
                }
                if (interfaceC50532OXf3 == null || (interfaceC50699Ocr = (InterfaceC50699Ocr) interfaceC50532OXf3.BAr()) == null || (objBPO3 = interfaceC50699Ocr.BPO()) == null || (strA0t = ((HT4) objBPO3).A0t(-1857979794)) == null) {
                    strA0t = "";
                    if (interfaceC50532OXf3 != null) {
                        InterfaceC50699Ocr interfaceC50699Ocr6 = (InterfaceC50699Ocr) interfaceC50532OXf3.BAr();
                        if (interfaceC50699Ocr6 == null || (objBPO2 = interfaceC50699Ocr6.BPO()) == null || (strA0t2 = ((HT4) objBPO2).A0t(109264468)) == null) {
                            strA0t2 = "";
                            if (interfaceC50532OXf3 != null) {
                                InterfaceC50699Ocr interfaceC50699Ocr7 = (InterfaceC50699Ocr) interfaceC50532OXf3.BAr();
                                if (interfaceC50699Ocr7 == null || (objBPO = interfaceC50699Ocr7.BPO()) == null || (strA0t3 = ((HT4) objBPO).A0t(109757585)) == null) {
                                    strA0t3 = "";
                                }
                            }
                        }
                    }
                }
                oAuthAccountLinkingActivityBase2.A04 = strA0t3;
                if (strA0t10.length() == 0 || strA0t.length() == 0) {
                    Intent intentPutExtra3 = AbstractC44812L6r.A0A("result_type", "new_access_token").putExtra("error", "NULL_LOGIN_URL");
                    C24750yX.A0C(intentPutExtra3);
                    oAuthAccountLinkingActivityBase2.setResult(0, intentPutExtra3);
                    OAuthAccountLinkingActivityBase.A00(oAuthAccountLinkingActivityBase2, C0RG.A0Y, null, "NULL_LOGIN_URL", null);
                } else {
                    if (strA0t3.length() != 0) {
                        Intent intent4 = oAuthAccountLinkingActivityBase2.getIntent();
                        boolean booleanExtra = intent4 != null ? intent4.getBooleanExtra("is_3p_auth_library_enabled", false) : false;
                        List listA0w2 = C18O.A0w(strA0t2, " ", 0);
                        if (!booleanExtra) {
                            authorizationRequest = new AuthorizationRequest(null, C0RG.A00, strA0t10, strA0t, strA0t3, "facebook_save", AnonymousClass001.A0w(), C18N.A1b(listA0w2, 0));
                            if (oAuthAccountLinkingActivityBase2.A02 != null) {
                                Context baseContext = oAuthAccountLinkingActivityBase2.getBaseContext();
                                C24750yX.A0C(baseContext);
                                Uri uri2 = C8E0.A00;
                                PackageManager packageManager = baseContext.getPackageManager();
                                if (packageManager != null) {
                                    break;
                                }
                            }
                            oAuthAccountLinkingActivityBase2.startActivity(new Intent("android.intent.action.VIEW", authorizationRequest.A00()));
                            return;
                        }
                        C24750yX.A0G(listA0w2, 3);
                        OAuthAccountLinkingActivityBase.A00(oAuthAccountLinkingActivityBase2, C0RG.A03, null, null, null);
                        Integer num = C0RG.A00;
                        HashMap mapA0w3 = AnonymousClass001.A0w();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        authorizationRequest = new AuthorizationRequest(null, num, strA0t10, strA0t, strA0t3, null, mapA0w3, C18N.A1b(listA0w2, 0));
                        Uri uri3 = C8E0.A00;
                        PackageManager packageManager2 = oAuthAccountLinkingActivityBase2.getPackageManager();
                        if (packageManager2 == null || !C0Nt.A05(packageManager2, "com.spotify.music", false)) {
                            OAuthAccountLinkingActivityBase.A00(oAuthAccountLinkingActivityBase2, C0RG.A0A, null, null, null);
                            oAuthAccountLinkingActivityBase2.startActivity(new Intent("android.intent.action.VIEW", authorizationRequest.A00()));
                            return;
                        } else {
                            OAuthAccountLinkingActivityBase.A00(oAuthAccountLinkingActivityBase2, C0RG.A07, null, null, null);
                            C48361N0b.A00(oAuthAccountLinkingActivityBase2, authorizationRequest);
                            return;
                        }
                    }
                    Intent intentPutExtra4 = AbstractC44812L6r.A0A("result_type", "new_access_token").putExtra("error", "State is null");
                    C24750yX.A0C(intentPutExtra4);
                    oAuthAccountLinkingActivityBase2.setResult(0, intentPutExtra4);
                    OAuthAccountLinkingActivityBase.A00(oAuthAccountLinkingActivityBase2, C0RG.A0Y, null, "State is null", null);
                }
                oAuthAccountLinkingActivityBase2.finish();
                return;
            case 27:
                List list = (List) obj;
                if (list == null) {
                    AppUpdatePreferenceFragment appUpdatePreferenceFragment = (AppUpdatePreferenceFragment) this.A00;
                    C28051Cd c28051Cd5 = AppUpdatePreferenceFragment.A08;
                    C18N.A0I(appUpdatePreferenceFragment.A06).DBI("omvp_app_updates", "No results returned");
                    return;
                }
                C48183MvU c48183MvU = (C48183MvU) list.get(0);
                list.get(1);
                if (c48183MvU == null) {
                    AppUpdatePreferenceFragment appUpdatePreferenceFragment2 = (AppUpdatePreferenceFragment) this.A00;
                    C28051Cd c28051Cd6 = AppUpdatePreferenceFragment.A08;
                    C18N.A0I(appUpdatePreferenceFragment2.A06).DBI("omvp_app_updates", "Failed to fetch first party settings");
                    NOl nOl = appUpdatePreferenceFragment2.A02;
                    PreferenceScreen preferenceScreen = appUpdatePreferenceFragment2.A00;
                    Preference preference = new Preference(nOl.A00);
                    preference.setLayoutResource(C01932._name_removed__res_0x7f1e065d);
                    preference.setSelectable(false);
                    preference.setShouldDisableView(true);
                    preference.setOrder(1);
                    preference.setIcon(C01892.error_cloud);
                    preferenceScreen.addPreference(preference);
                    C46455M2k c46455M2k2 = nOl.A0F;
                    if (c46455M2k2 != null) {
                        c46455M2k2.setEnabled(false);
                    }
                    C46455M2k c46455M2k3 = nOl.A0D;
                    if (c46455M2k3 != null) {
                        c46455M2k3.setEnabled(false);
                    }
                    C46455M2k c46455M2k4 = nOl.A0E;
                    if (c46455M2k4 != null) {
                        c46455M2k4.setEnabled(false);
                    }
                }
                AppUpdatePreferenceFragment appUpdatePreferenceFragment3 = (AppUpdatePreferenceFragment) this.A00;
                NOl nOl2 = appUpdatePreferenceFragment3.A02;
                FbUserSession fbUserSession3 = appUpdatePreferenceFragment3.A01;
                PreferenceScreen preferenceScreen2 = appUpdatePreferenceFragment3.A00;
                C28051Cd c28051Cd7 = AppUpdatePreferenceFragment.A0A;
                C28051Cd c28051Cd8 = AppUpdatePreferenceFragment.A09;
                C28051Cd c28051Cd9 = AppUpdatePreferenceFragment.A08;
                nOl2.A09 = c48183MvU;
                nOl2.A0A = c28051Cd7;
                nOl2.A0B = c28051Cd8;
                nOl2.A0C = c28051Cd9;
                Context context3 = nOl2.A00;
                nOl2.A0G = context3.getString(((PackageItemInfo) context3.getApplicationInfo()).labelRes);
                if (c48183MvU != null) {
                    if (nOl2.A0A != null) {
                        nOl2.A0H = C18N.A0Q(nOl2.A05).Ac7(nOl2.A0A, true);
                    }
                    C48183MvU c48183MvU2 = nOl2.A09;
                    if (c48183MvU2 != null) {
                        boolean z4 = c48183MvU2.A03;
                        boolean z5 = nOl2.A0H;
                        if (z4 != z5) {
                            c48183MvU2.A03 = z5;
                            NOl.A01(fbUserSession3, nOl2, nOl2.A0A, null, z5);
                        }
                    }
                    if (nOl2.A0B != null) {
                        nOl2.A0I = C18N.A0Q(nOl2.A05).Ac7(nOl2.A0B, true);
                    }
                    C48183MvU c48183MvU3 = nOl2.A09;
                    if (c48183MvU3 != null) {
                        boolean z6 = c48183MvU3.A06;
                        boolean z7 = nOl2.A0I;
                        if (z6 != z7) {
                            c48183MvU3.A06 = z7;
                            NOl.A01(fbUserSession3, nOl2, nOl2.A0B, null, z7);
                        }
                        if (nOl2.A0C != null) {
                            nOl2.A0J = C18N.A0Q(nOl2.A05).Ac7(nOl2.A0C, true);
                        }
                        C48183MvU c48183MvU4 = nOl2.A09;
                        boolean z8 = c48183MvU4.A07;
                        boolean z9 = nOl2.A0J;
                        if (z8 != z9) {
                            c48183MvU4.A07 = z9;
                            NOl.A01(fbUserSession3, nOl2, nOl2.A0C, null, z9);
                        }
                    }
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(nOl2.A06), "appmanager_firstparty_setting_displayed");
                    C48183MvU c48183MvU5 = nOl2.A09;
                    if (c48183MvU5 != null && c62112rgA0A.isSampled()) {
                        c62112rgA0A.A5N("auto_update_enabled", Boolean.valueOf(c48183MvU5.A03));
                        c62112rgA0A.A5N("notif_update_available", Boolean.valueOf(nOl2.A09.A06));
                        c62112rgA0A.A5N("notif_update_installed", Boolean.valueOf(nOl2.A09.A07));
                        c62112rgA0A.A7f("package_name", nOl2.A09.A00);
                        c62112rgA0A.Beo();
                    }
                }
                PreferenceCategory preferenceCategory = new PreferenceCategory(nOl2.A00);
                nOl2.A01 = preferenceCategory;
                preferenceCategory.setTitle(2132018606);
                nOl2.A01.setOrder(1);
                preferenceScreen2.addPreference(nOl2.A01);
                Context context4 = nOl2.A00;
                C46455M2k c46455M2k5 = new C46455M2k(context4);
                nOl2.A0F = c46455M2k5;
                c46455M2k5.setTitle(C18O.A0f(context4, nOl2.A0G, 2132018620));
                C28051Cd c28051Cd10 = nOl2.A0A;
                if (c28051Cd10 != null) {
                    nOl2.A0F.setKey(c28051Cd10.A01());
                }
                nOl2.A0F.setSummary(C18O.A0f(context4, nOl2.A0G, 2132018613));
                nOl2.A0F.setDefaultValue(Boolean.valueOf(nOl2.A0H));
                nOl2.A0F.setOrder(2);
                nOl2.A0F.setOnPreferenceChangeListener(new C48763NaY(nOl2, fbUserSession3, 8));
                PreferenceCategory preferenceCategory2 = nOl2.A01;
                if (preferenceCategory2 != null) {
                    preferenceCategory2.addPreference(nOl2.A0F);
                }
                Preference preference2 = new Preference(nOl2.A00);
                preference2.setLayoutResource(C01932._name_removed__res_0x7f1e01ae);
                preference2.setSelectable(false);
                preference2.setOrder(5);
                preferenceScreen2.addPreference(preference2);
                NOl.A04(nOl2);
                PreferenceCategory preferenceCategory3 = new PreferenceCategory(nOl2.A00);
                nOl2.A02 = preferenceCategory3;
                preferenceCategory3.setOrder(6);
                preferenceScreen2.addPreference(nOl2.A02);
                if (!nOl2.A0K) {
                    Context context5 = nOl2.A00;
                    C46455M2k c46455M2k6 = new C46455M2k(context5);
                    nOl2.A0E = c46455M2k6;
                    C28051Cd c28051Cd11 = nOl2.A0C;
                    if (c28051Cd11 != null) {
                        c46455M2k6.setKey(c28051Cd11.A01());
                    }
                    nOl2.A0E.setTitle(C18O.A0f(context5, nOl2.A0G, 2132018610));
                    nOl2.A0E.setSummary(C18O.A0f(context5, nOl2.A0G, 2132018609));
                    nOl2.A0E.setDefaultValue(Boolean.valueOf(nOl2.A0J));
                    nOl2.A0E.setOnPreferenceChangeListener(new C48763NaY(nOl2, fbUserSession3, 10));
                    PreferenceCategory preferenceCategory4 = nOl2.A02;
                    if (preferenceCategory4 != null && (c46455M2k = nOl2.A0E) != null) {
                        preferenceCategory4.addPreference(c46455M2k);
                    }
                    nOl2.A02.setTitle(2132018611);
                }
                C48183MvU c48183MvU6 = nOl2.A09;
                if (c48183MvU6 == null || c48183MvU6.A03) {
                    return;
                }
                NOl.A00(fbUserSession3, nOl2);
                return;
            case 28:
                MQ1 mq1 = (MQ1) obj;
                AuthenticationActivity authenticationActivity = (AuthenticationActivity) this.A00;
                C48315Mz9 c48315Mz9 = authenticationActivity.A0F;
                Intent intentA03 = AbstractC76803hP.A03();
                intentA03.setAction("com.facebook.payments.auth.ACTION_AUTH_DATA_LOADING_SUCCESS");
                C49Y c49y = c48315Mz9.A01;
                c49y.Cur(intentA03);
                if (mq1 != null) {
                    String str7 = mq1.A01;
                    MGQ mgq = MGQ.PASSWORD;
                    Preconditions.checkNotNull(str7);
                    c49y.Cur(AbstractC44813L6s.A04(str7, mgq));
                } else {
                    AnonymousClass066.A00(authenticationActivity.A01);
                    c48315Mz9.A00();
                }
                authenticationActivity.finish();
                return;
            case 29:
                MQ1 mq12 = (MQ1) obj;
                NEb nEb = ((NOm) this.A00).A07.A04;
                if (mq12 == null) {
                    nEb.A00();
                    return;
                }
                String str8 = mq12.A01;
                MGQ mgq2 = MGQ.PASSWORD;
                Preconditions.checkNotNull(str8);
                C46349Lxf c46349Lxf2 = nEb.A00;
                c46349Lxf2.A06.A00(mgq2, str8);
                c46349Lxf2.A0A.set(MG4.SUCCESS);
                return;
            case 30:
                OperationResult operationResult3 = (OperationResult) obj;
                if (!operationResult3.success) {
                    onFailure(operationResult3.errorThrowable);
                    return;
                }
                if (!AbstractC29281Ij.A0A(operationResult3.resultDataString)) {
                    N2O n2o = ((FingerprintNuxDialogFragment) this.A00).A03;
                    AnonymousClass066.A00(n2o);
                    n2o.A00(operationResult3.resultDataString);
                }
                FingerprintNuxDialogFragment fingerprintNuxDialogFragment = (FingerprintNuxDialogFragment) this.A00;
                N2D n2d = fingerprintNuxDialogFragment.A02;
                AnonymousClass066.A00(n2d);
                FbUserSession fbUserSession4 = fingerprintNuxDialogFragment.A00;
                AnonymousClass066.A00(fbUserSession4);
                n2d.A00(fbUserSession4, true);
                fingerprintNuxDialogFragment.A10();
                C46932MWw c46932MWw = fingerprintNuxDialogFragment.A01;
                AnonymousClass066.A00(c46932MWw);
                AnonymousClass066.A00(fingerprintNuxDialogFragment.A00);
                Context context6 = c46932MWw.A00;
                c46932MWw.A00(context6.getString(2132022779), context6.getString(2132022778));
                return;
            case 31:
                if (AbstractC44811L6q.A1X((PaymentPin) obj) || (interfaceC50423ORz = ((LSp) this.A00).A03) == null) {
                    return;
                }
                C49685Ntu c49685Ntu = (C49685Ntu) interfaceC50423ORz;
                if (c49685Ntu.f2939$t != 0) {
                    interfaceC50567OZc = (InterfaceC50567OZc) c49685Ntu.A01;
                    i = -1;
                } else {
                    C46334Lwu c46334Lwu = (C46334Lwu) c49685Ntu.A00;
                    NNb nNb = c46334Lwu.A02;
                    PaymentsLoggingSessionData paymentsLoggingSessionData = c46334Lwu.A00;
                    PaymentItemType paymentItemType = c46334Lwu.A01;
                    PaymentsFlowStep paymentsFlowStep = PaymentsFlowStep.A0H;
                    if (paymentsLoggingSessionData != null) {
                        NNb.A02(nNb, paymentsLoggingSessionData, paymentItemType);
                        nNb.A01.A04(paymentsFlowStep, paymentsLoggingSessionData, "payflows_cancel");
                    }
                    interfaceC50567OZc = (InterfaceC50567OZc) c49685Ntu.A01;
                    i = 0;
                }
                interfaceC50567OZc.AGE(i, null);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                List list2 = (List) obj;
                if (list2 != null) {
                    str = (String) C18N.A0p(list2);
                    c46349Lxf = (C46349Lxf) this.A00;
                    z2 = true;
                    c46349Lxf.A0D = true;
                    if (str == null) {
                    }
                    c46349Lxf.A0E = z2;
                    c46349Lxf.A0B = str;
                    c46349Lxf.A08.A01();
                    return;
                }
                c46349Lxf = (C46349Lxf) this.A00;
                str = null;
                c46349Lxf.A0D = true;
                z2 = false;
                c46349Lxf.A0E = z2;
                c46349Lxf.A0B = str;
                c46349Lxf.A08.A01();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                MSh mSh = (MSh) obj;
                if (mSh == null) {
                    nxS = (NxS) this.A00;
                    C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(nxS.A05);
                    c37893HzjA0T.A03(2132023193);
                    c37893HzjA0T.A02(2132031441);
                    c37893HzjA0T.A0D(null, 2132021612);
                    AbstractC44810L6p.A1E(c37893HzjA0T);
                } else {
                    MG4 mg4 = mSh.A00;
                    MG4 mg42 = MG4.SUCCESS;
                    nxS = (NxS) this.A00;
                    if (mg4 == mg42) {
                        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(nxS.A05);
                        C48053Msn c48053Msn = nxS.A0D;
                        c48053Msn.A02.A08(new C45184LWe(nxS.A0G, c48053Msn, 11), "task_key_pay_request", new OHB(8, fbUserSessionA0N, mSh, this));
                        return;
                    }
                }
                nxS.A01.DDQ();
                return;
            case 36:
                nxS = (NxS) this.A00;
                AbstractC48678NGv.A01(nxS.A04);
                nxS.A01.DDQ();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C46452M2b c46452M2b = (C46452M2b) ((C48772Nah) this.A00).A00;
                ImmutableMap immutableMap = C46452M2b.A06;
                NjN njN = c46452M2b.A05;
                AnonymousClass066.A00(c46452M2b.A01);
                C18N.A1I(C18P.A0V(njN.A0C), NjN.A0H, true);
                AbstractC165607oQ.A1G(c46452M2b.getContext(), "Successfully updated. You should also refresh GKs & mobile configs now!", 1);
                PaymentsPreferenceActivity.A05(c46452M2b.A02.A00);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                PaymentMethodVerificationHostActivity paymentMethodVerificationHostActivity = (PaymentMethodVerificationHostActivity) this.A00;
                paymentMethodVerificationHostActivity.A01.setVisibility(8);
                paymentMethodVerificationHostActivity.A00.setAlpha(0.0f);
                paymentMethodVerificationHostActivity.A08 = (ImmutableList) obj;
                PaymentMethodVerificationHostActivity.A1G(paymentMethodVerificationHostActivity);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                ((LTE) this.A00).A01.BSX();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                OperationResult operationResult4 = (OperationResult) obj;
                try {
                    OG1 og1 = (OG1) this.A00;
                    FbUserSession fbUserSession5 = og1.A02;
                    InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
                    String str9 = og1.A07;
                    EnumC32161Yh enumC32161Yh = og1.A04;
                    PushChannelType pushChannelTypeA01 = C5JA.A01(enumC32161Yh);
                    EnumC56826SXo enumC56826SXo = EnumC56826SXo.FB;
                    AbstractC93764aE.A13(interfaceC12540aGA0K, str9, pushChannelTypeA01);
                    C62112rg c62112rgA0A2 = C18O.A0A(interfaceC12540aGA0K, "client_registration_response_received");
                    if (c62112rgA0A2.isSampled()) {
                        NHQ.A00(enumC56826SXo, c62112rgA0A2, pushChannelTypeA01, str9);
                        c62112rgA0A2.Beo();
                    }
                    C5JA c5ja = og1.A05;
                    InterfaceC50466OUd interfaceC50466OUd = og1.A03;
                    PendingIntent pendingIntentA00 = C5JA.A00(fbUserSession5, enumC32161Yh, c5ja);
                    if (pendingIntentA00 != null) {
                        ((C104884vo) c5ja.A01.get()).A01(pendingIntentA00);
                    }
                    C5HH c5hh = (C5HH) c5ja.A06.get();
                    C0CO.A02(operationResult4);
                    AbstractC44847L8h.A04(fbUserSession5, operationResult4, interfaceC50466OUd, enumC32161Yh, c5hh, AbstractC93724aA.A00(20));
                    PowerManager.WakeLock wakeLock = og1.A01;
                    if (wakeLock.isHeld()) {
                        C0HT.A01(wakeLock);
                        return;
                    }
                    return;
                } finally {
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                QuickPromotionSettingsActivity quickPromotionSettingsActivity = (QuickPromotionSettingsActivity) this.A00;
                FbUserSession fbUserSession6 = quickPromotionSettingsActivity.A00;
                if (fbUserSession6 == null) {
                    str2 = "fbUserSession";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                QuickPromotionSettingsActivity.A05(fbUserSession6, quickPromotionSettingsActivity);
                NOi nOi = quickPromotionSettingsActivity.A07;
                NOi.A04(nOi, "QuickPromotionSettingsActivity", nOi.A00);
                NOi.A00(nOi, nOi.A00);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C47980MrV c47980MrV = ((LJV) this.A00).A02;
                QuicksilverWebviewService quicksilverWebviewService = c47980MrV.A00;
                String str10 = c47980MrV.A01;
                NQ6 nq6 = quicksilverWebviewService.A0F;
                quicksilverWebviewService.CsM(str10, nq6 != null ? nq6.A0E() : null);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C48320MzE c48320MzE = (C48320MzE) this.A00;
                if (obj == null) {
                    AbstractC44810L6p.A1P("Player state mutation was unable to complete");
                    c48320MzE.A00();
                    return;
                }
                NQ6 nq62 = c48320MzE.A00;
                nq62.A0U = false;
                if (c48320MzE.A01 != null) {
                    ECF.A0M(nq62.A01).A06(new RunnableC50015O8j(c48320MzE));
                    return;
                }
                return;
            case 44:
                InterfaceC50474OUl interfaceC50474OUl = (InterfaceC50474OUl) this.A00;
                if (interfaceC50474OUl != null) {
                    interfaceC50474OUl.CPc(true);
                    return;
                }
                return;
            case 45:
                AbstractC1519679d abstractC1519679d6 = (AbstractC1519679d) obj;
                if (abstractC1519679d6 == null || (c45884Llo = (C45884Llo) abstractC1519679d6.A03) == null) {
                    ((InterfaceC50528OWz) this.A00).onFailure(ECF.A1I("Empty share link result"));
                    return;
                } else {
                    ((InterfaceC50528OWz) this.A00).CXy(c45884Llo);
                    return;
                }
            case 46:
                QuicksilverSandboxConsentBottomSheetActivity quicksilverSandboxConsentBottomSheetActivity = (QuicksilverSandboxConsentBottomSheetActivity) this.A00;
                if (quicksilverSandboxConsentBottomSheetActivity.A03 != null) {
                    quicksilverSandboxConsentBottomSheetActivity.A03.Cur(AnonymousClass001.A08("SANDBOX_ENROLLMENT_COMPLETE"));
                }
                quicksilverSandboxConsentBottomSheetActivity.finish();
                return;
            case 47:
                NFY nfy = (NFY) this.A00;
                ((C49Y) C273418w.A0D(nfy.A08)).Cur(AnonymousClass001.A08("SANDBOX_ENROLLMENT_COMPLETE"));
                nfy.A02(false);
                return;
            case 49:
                StickerStoreFragment stickerStoreFragment = (StickerStoreFragment) this.A00;
                AbstractC44813L6s.A0w(AbstractC44813L6s.A0A("sticker_store"), stickerStoreFragment.A0R, stickerStoreFragment, "action", "sticker_packs_reordered");
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                OperationResult operationResult5 = (OperationResult) obj;
                AnonymousClass066.A00(operationResult5);
                ImmutableCollection immutableCollection = (ImmutableCollection) ((FetchStickerPacksResult) operationResult5.A09()).A01.get();
                StickerStoreFragment stickerStoreFragment2 = (StickerStoreFragment) this.A00;
                stickerStoreFragment2.A0G.clear();
                stickerStoreFragment2.A0H.clear();
                C4GG it2 = immutableCollection.iterator();
                while (it2.hasNext()) {
                    StickerPack stickerPack = (StickerPack) it2.next();
                    (AbstractC44813L6s.A1N(stickerPack, stickerStoreFragment2) ? stickerStoreFragment2.A0G : stickerStoreFragment2.A0H).put(stickerPack.A0B, stickerPack);
                }
                stickerStoreFragment2.A0I = true;
                StickerStoreFragment.A0B(stickerStoreFragment2, true);
                return;
            case 51:
                AbstractC1519679d abstractC1519679d7 = (AbstractC1519679d) obj;
                if (abstractC1519679d7 == null || (obj3 = abstractC1519679d7.A03) == null) {
                    c48265MyI = ((C48178MvO) this.A00).A02;
                    c47986Mrb = new C47986Mrb();
                } else {
                    HT4 ht47 = (HT4) obj3;
                    if (ht47.A0L(-1748369539, Ll5.class, -909956614) != null) {
                        if (AbstractC22353AkE.A1X(ht47.A0L(-1748369539, Ll5.class, -909956614))) {
                            C48178MvO c48178MvO = (C48178MvO) this.A00;
                            C48265MyI c48265MyI2 = c48178MvO.A02;
                            String str11 = c48178MvO.A03.A03;
                            Context context7 = c48265MyI2.A00;
                            C23061AwO c23061AwOA04 = ((C93784aG) MessengerBugReporterMenuBottomSheetDialogFragment.A0I.get()).A04(context7);
                            c23061AwOA04.A0P("UIQR upload success");
                            c23061AwOA04.A0J("Would you like to copy the submission ID to the clipboard?");
                            c23061AwOA04.A0G(new NQa(str11, context7, 1), "Copy");
                            c23061AwOA04.A0F(null, "Cancel");
                            c23061AwOA04.A03();
                            return;
                        }
                        HT4 ht4A0J = C18N.A0J(C18N.A0J(ht47, Ll5.class, -1748369539, -909956614), C45842Ll4.class, 96784904, 1684651140);
                        C48178MvO c48178MvO2 = (C48178MvO) this.A00;
                        if (ht4A0J == null) {
                            Context context8 = c48178MvO2.A02.A00;
                            CallerContext callerContext = MessengerBugReporterMenuBottomSheetDialogFragment.A0K;
                            AbstractC165607oQ.A1G(context8, "UIQR submission skipped", 1);
                            return;
                        }
                        c48265MyI = c48178MvO2.A02;
                        ht4A0J.A0g(MIQ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                        String strA0q = ht4A0J.A0q();
                        String strA0j = ht4A0J.A0j();
                        c47986Mrb = new C47986Mrb();
                        c47986Mrb.A01 = strA0q;
                        c47986Mrb.A00 = strA0j;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                }
                c48265MyI.A00(c47986Mrb);
                return;
            case 52:
                String str12 = (String) obj;
                OXB oxb = (OXB) this.A00;
                C06D.A02(str12);
                oxb.CN9(str12);
                return;
        }
    }
}
