package p000X;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.http.common.BootstrapRequestName;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpResponseException;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.message.BasicHeader;
import org.apache.http.util.EntityUtils;

/* renamed from: X.1UK */
/* loaded from: classes2.dex */
public final class C1UK implements CallerContextable {
    public static final String __redex_internal_original_name = "SingleMethodRunnerImpl";
    public ViewerContext A00;
    public boolean A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final C0M4 A0D;
    public final C0M4 A0E;

    public C1UK(int i) {
    }

    private C863740i A00(C863740i c863740i, C864740u c864740u) {
        if (c863740i == null) {
            c863740i = new C863740i();
        }
        if (BootstrapRequestName.A00.contains(c864740u.A0H) && ((Boolean) AbstractC272018e.A05(147537)).booleanValue()) {
            ((C5JM) this.A0E.get()).A00(c863740i);
        }
        return c863740i;
    }

    private boolean A01(C864740u c864740u) {
        if (c864740u.A05) {
            return true;
        }
        String str = c864740u.A0H;
        if ("accountRecoveryFrrNonce".equals(str)) {
            return true;
        }
        String str2 = c864740u.A0M;
        if ("aldrin_logged_out_status".equalsIgnoreCase(str2) || "getLanguagePackInfo".equals(str) || "getQTLanguagePack".equals(str) || "method/logging.clientevent".equalsIgnoreCase(str2) || "logging_client_events".equalsIgnoreCase(str2) || "secured_action_asset_uri_fetch".equals(str) || "app/locale_suggestions".equals(str2) || "app/users".equals(str2) || "app/prefill_or_autocomplete_contactpoint".equals(str2) || "app/validate_registration_data".equals(str2) || "auth/login".equals(str2) || "dbl_remove_nonce".equals(str) || "dbl_remove_identity".equals(str) || "dbl_change_nonce".equals(str) || "dbl_check_nonce".equals(str) || "dbl_check_password".equals(str) || "check_if_users_are_eligible_for_res".equals(str) || "pwdKeyFetch".equals(str) || "determine_user_type".equals(str) || "ig_authenticate".equals(str) || "dbl_password_set_nonce".equals(str) || "messenger_invites".equals(str) || "recover_accounts".equalsIgnoreCase(str2) || "accountRecoverySendConfirmationCode".equals(str) || "accountRecoveryValidateCode".equals(str) || "AutoConfLoggedOutStoreVerifier".equals(str) || "accountRecoveryValidateFlashCall".equals(str) || "openidConnectAccountRecovery".equals(str) || "accountRecoveryShortUrlHandler".equals(str) || "accountRecoveryloginHelpNotif".equals(str) || "accountRecoveryNewEmails".equals(str) || "accountRecoveryLaraEndpoint".equals(str) || "authenticityDisclaimerText".equals(str) || "authenticitySubmissionStatuses".equals(str) || "authenticityUploads".equals(str) || "authenticityModelDownloads".equals(str) || "at_work_self_invite".equals(str) || "at_work_accounts_send_notification".equals(str) || "at_work_accounts_info".equals(str) || "at_work_accounts_claim_info".equals(str) || "at_work_contact_point_verification".equals(str) || "checkApprovedMachine".equals(str) || "login_approval_resend_code".equals(str) || "talk_first_party_sso_context_method".equals(str) || "at_work_pre_login_info".equals(str) || "at_work_invite_check".equals(str) || "at_work_invite_company_info".equals(str) || "at_work_claim_account".equals(str) || "at_work_company_creation_with_invite".equals(str) || "at_work_company_creation".equals(str) || "at_work_company_creation_info".equals(str) || "at_work_accounts_self_invite".equals(str) || "at_work_accounts_claim".equals(str) || "at_work_access_code_info".equals(str) || "at_work_frontline_handshake_code_info".equals(str) || "at_work_frontline_handshake_account_claim".equals(str) || "at_work_username_check".equals(str) || "moments_folder".equalsIgnoreCase(str2) || "moments_phone_confirmation_code".equalsIgnoreCase(str2) || "check_moments_phone_confirmation_code".equalsIgnoreCase(str2) || "register_moments_only_user".equalsIgnoreCase(str2) || "check_phone_has_moments_account".equalsIgnoreCase(str2) || "moments_aldrin_wechat_login".equalsIgnoreCase(str2) || "moments_account_recovery_verify_confirmation_code".equalsIgnoreCase(str2) || "moments_account_recovery_confirmation_code".equalsIgnoreCase(str2) || "moments_account_recovery_reset_password".equalsIgnoreCase(str2) || "moments_account_recovery_determine_eligibility".equalsIgnoreCase(str2) || "moments_login_device".equalsIgnoreCase(str2) || "logged_out_push".equals(str) || "logged_out_badge".equals(str) || "logged_out_value_props".equals(str)) {
            return true;
        }
        return ("UserSemClickTrackingMutation".equals(str) && !((C4BJ) this.A05.get()).BYw()) || "get_linked_fb_user_from_ig_session".equals(str) || "RainbowFeedQuery".equals(str) || "register_messenger_only_user".equals(str2) || "login_softmatched_messenger_only_user".equals(str2) || "sale_group_threads".equals(str) || "fetchZeroHeaderRequest".equals(str) || "talk_validate_parent_request".equals(str) || "FB4ANonceLoginInterestialContentsQuery".equals(str) || "headersConfigurationParams".equals(str) || "headersConfigurationParamsV2".equals(str) || "browser_to_native_sso_token_fetch".equals(str) || "auth_credential_check".equals(str) || "auth_identify_user".equals(str) || "fetch_room_info_query".equals(str) || "FeO2SampleChallengeRequestMethod".equals(str) || "FeO2SampleAppRegisterRequestMethod".equals(str) || "FeO2SampleServerStartRequestMethod".equals(str) || "FeO2SampleAppAuthenticateMethod".equals(str) || "msgr_device_sharing_filter".equals(str) || "mwa_login_mobile_pre_login_request".equals(str) || "mwa_login_mobile_login_request".equalsIgnoreCase(str) || "mwa_login_mobile_instances_info_request".equalsIgnoreCase(str) || "ota_resource".equals(str);
    }

    private boolean A02(C864740u c864740u) {
        String str = c864740u.A0H;
        if ("at_work_claim_account".equals(str) || "at_work_company_creation_with_invite".equals(str) || "at_work_company_creation".equals(str) || "at_work_company_creation_info".equals(str) || "at_work_accounts_self_invite".equals(str) || "at_work_accounts_claim".equals(str) || "at_work_fetch_account_details".equals(str) || "FetchEmailQuery".equals(str) || "logout".equals(str) || "FetchFirstPartyUserData".equals(str) || "sendMessage".equals(str) || "set_cover_photo".equals(str) || "ComposerPrivacyOptionsQuery".equals(str) || "upload-photo".equals(str)) {
            return true;
        }
        if (((C4BJ) this.A05.get()).BYw() && ((Boolean) AbstractC272018e.A05(98344)).booleanValue() && ("authenticate".equals(str) || "setDownloadedStickerPacks".equals(str) || "getPhotoQuality".equals(str) || "switchAccountsGetUnseenCounts".equals(str))) {
            return true;
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A00(), null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return ((C469524r) this.A0B.get()).A04(C1BN.A06(interfaceC90234Iy)) && "authenticate".equals(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:651:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:658:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:664:0x030f A[PHI: r1
      0x030f: PHI (r1v66 java.lang.String) = (r1v65 java.lang.String), (r1v65 java.lang.String), (r1v70 java.lang.String) binds: [B:659:0x02e7, B:661:0x02eb, B:663:0x030d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:674:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:708:0x03bd A[PHI: r1
      0x03bd: PHI (r1v45 java.lang.String) = (r1v44 java.lang.String), (r1v62 java.lang.String) binds: [B:705:0x03b5, B:707:0x03bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:711:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:718:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:724:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:727:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:734:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:737:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:742:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:745:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:766:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:768:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:798:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:812:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:850:0x06c4 A[PHI: r1
      0x06c4: PHI (r1v20 java.lang.String) = (r1v15 java.lang.String), (r1v21 java.lang.String) binds: [B:874:0x0756, B:849:0x06c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:853:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:859:0x06ef  */
    /* JADX WARN: Removed duplicated region for block: B:871:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:873:0x0736  */
    /* JADX WARN: Removed duplicated region for block: B:877:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:878:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:899:0x07a3  */
    /* JADX WARN: Removed duplicated region for block: B:924:0x0812  */
    /* JADX WARN: Type inference failed for: r10v1, types: [X.40x] */
    /* JADX WARN: Type inference failed for: r10v2, types: [org.apache.http.HttpEntity] */
    /* JADX WARN: Type inference failed for: r10v3, types: [X.43f] */
    /* JADX WARN: Type inference failed for: r9v0, types: [org.apache.http.client.methods.HttpPost] */
    /* JADX WARN: Type inference failed for: r9v3, types: [org.apache.http.client.methods.HttpUriRequest] */
    /* JADX WARN: Type inference failed for: r9v5, types: [org.apache.http.client.methods.HttpUriRequest] */
    /* JADX WARN: Type inference failed for: r9v6, types: [org.apache.http.client.methods.HttpGet] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C100594mu A03(CallerContext callerContext, final InterfaceC93664a3 interfaceC93664a3, C863740i c863740i, final C864740u c864740u, AbstractC864840v abstractC864840v, final Object obj) throws Exception {
        String str;
        CallerContext callerContextA09;
        C0M4 c0m4;
        Object objA05;
        boolean z;
        String strA0Z;
        Uri.Builder builderBuildUpon;
        boolean z2;
        boolean z3;
        Integer num;
        HttpUriRequest httpPost;
        String strSubstring;
        Integer num2;
        ?? c865040x;
        final InterfaceC93314Yr interfaceC93314Yr;
        boolean zStartsWith;
        String strAZL;
        ImmutableList immutableList;
        ImmutableList immutableList2;
        EnumC57652i8 enumC57652i8A06;
        C30261Mx c30261Mx;
        RequestPriority requestPriority;
        RequestPriority requestPriority2;
        C65532xw c65532xw;
        C4YK c4yk;
        ViewerContext viewerContext;
        String str2;
        String strA06;
        if (callerContext != null) {
            str = c864740u.A0H;
            callerContextA09 = CallerContext.A03(callerContext, str);
        } else {
            Class<?> cls = interfaceC93664a3.getClass();
            str = c864740u.A0H;
            callerContextA09 = CallerContext.A09(cls, str);
        }
        C863740i c863740iA00 = A00(c863740i, c864740u);
        int iIntValue = c863740iA00.A06.intValue();
        try {
            try {
                if (iIntValue == 1) {
                    c0m4 = this.A0A;
                } else {
                    if (iIntValue != 2 || ((Boolean) AbstractC272018e.A05(98452)).booleanValue()) {
                        objA05 = AbstractC272018e.A05(98451);
                        InterfaceC76523fT interfaceC76523fT = (InterfaceC76523fT) objA05;
                        String str3 = c864740u.A0M;
                        z = c864740u.A0U;
                        if (!z) {
                            builderBuildUpon = !c864740u.A0Q ? interfaceC76523fT.AqY() : interfaceC76523fT.AqX();
                        } else if (c864740u.A0X || c864740u.A0W) {
                            strA0Z = c864740u.A0K;
                            builderBuildUpon = C0C4.A04(strA0Z).buildUpon();
                        } else if (c864740u.A0R) {
                            builderBuildUpon = interfaceC76523fT.BCY();
                        } else if (c864740u.A0S) {
                            builderBuildUpon = interfaceC76523fT.BCX();
                        } else if (c864740u.A0V) {
                            builderBuildUpon = interfaceC76523fT.Aqn();
                        } else if (c864740u.A04) {
                            builderBuildUpon = interfaceC76523fT.B0i();
                        } else if (!c864740u.A03) {
                            if (str3.startsWith("method")) {
                                builderBuildUpon = interfaceC76523fT.AZK();
                            } else {
                                if (!c864740u.A02) {
                                    String str4 = (interfaceC76523fT.AkH() == null || interfaceC76523fT.AkH().length <= 0) ? null : interfaceC76523fT.AkH()[0];
                                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322358034713426L) && str4 != null && str4.contains("oculus")) {
                                        strA0Z = AbstractC10760Rg.A0Z("https://realitylabs-graph.", str4);
                                    }
                                }
                                builderBuildUpon = C0C4.A04(strA0Z).buildUpon();
                            }
                        }
                        builderBuildUpon.appendEncodedPath(str3);
                        z2 = c864740u.A0V;
                        z3 = z2 && c864740u.A0P && (c864740u.A00 || c864740u.A05 || "method/auth.login".equalsIgnoreCase(str3) || "auth/login".equalsIgnoreCase(str3) || "method/user.confirmContactpointPreconfirmation".equalsIgnoreCase(str3) || "method/user.initiatePreconfirmation".equalsIgnoreCase(str3) || "registerAccount".equalsIgnoreCase(str) || "contactPointSuggestions".equalsIgnoreCase(str) || "method/user.resetPasswordPreconfirmation".equalsIgnoreCase(str3) || "validateRegistrationData".equalsIgnoreCase(str) || "method/user.sendMessengerOnlyPhoneConfirmationCode".equalsIgnoreCase(str3) || "method/user.confirmMessengerOnlyPhone".equalsIgnoreCase(str3) || "method/user.createMessengerOnlyAccount".equalsIgnoreCase(str3) || "method/user.bypassLoginWithConfirmedMessengerCredentials".equalsIgnoreCase(str3) || "register_messenger_only_user".equalsIgnoreCase(str3) || "login_softmatched_messenger_only_user".equalsIgnoreCase(str3) || "suggestedLanguages".equalsIgnoreCase(str) || "accountRecoverySendConfirmationCode".equals(str) || "accountRecoveryValidateCode".equals(str) || "accountRecoveryNewEmails".equals(str) || "authenticityDisclaimerText".equalsIgnoreCase(str) || "authenticitySubmissionStatuses".equalsIgnoreCase(str) || "authenticityUploads".equalsIgnoreCase(str) || "authenticityModelDownloads".equalsIgnoreCase(str));
                        if (!z3 && ((Boolean) AbstractC272018e.A05(65735)).booleanValue()) {
                            builderBuildUpon.appendQueryParameter(AbstractC76793hO.A00(382), ConstantsKt.CAMERA_ID_BACK);
                        }
                        num = c864740u.A0E;
                        Integer num3 = num;
                        if (num == C0RG.A00) {
                            num3 = (c864740u.A00() == null || c864740u.A00().size() <= 0) ? C0RG.A0C : C0RG.A01;
                        }
                        if (!z2 && "GET".equals(c864740u.A0L)) {
                            builderBuildUpon.encodedQuery(C870643f.A00(((C864940w) this.A02.get()).A00(c864740u)));
                            httpPost = new HttpGet(builderBuildUpon.build().toString());
                        } else if (c864740u.A0X) {
                            String str5 = c864740u.A0L;
                            boolean zEquals = "GET".equals(str5);
                            if (!zEquals && !"POST".equals(str5) && !"DELETE".equals(str5)) {
                                throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z("Unsupported method: ", str5));
                            }
                            httpPost = new HttpPost(builderBuildUpon.build().toString());
                            C06T c06tA00 = ((C864940w) this.A02.get()).A00(c864740u);
                            if (str3.startsWith("method/")) {
                                strSubstring = str3.substring(7);
                            } else {
                                strSubstring = "DELETE";
                                if (!"DELETE".equals(str5)) {
                                    strSubstring = "GET";
                                    if (zEquals) {
                                    }
                                    C06T.A00(c06tA00, str, "fb_api_req_friendly_name");
                                    C06T.A00(c06tA00, callerContextA09.A0G(), "fb_api_caller_class");
                                    if (z3) {
                                        String strAZH = c864740u.A0I;
                                        if (strAZH == null) {
                                            strAZH = ((C0L4) this.A0D.get()).AZH();
                                        }
                                        String strAZU = c864740u.A0J;
                                        if (strAZU == null) {
                                            strAZU = ((C0L4) this.A0D.get()).AZU();
                                        }
                                        C06T.A00(c06tA00, strAZH, "api_key");
                                        int i = c06tA00.A00;
                                        int[] iArr = new int[i];
                                        Pair[] pairArr = new Pair[i];
                                        for (int i2 = 0; i2 < i; i2++) {
                                            pairArr[i2] = Pair.create(c06tA00.A0G(i2), Integer.valueOf(i2));
                                        }
                                        Arrays.sort(pairArr, new C62812sp(2));
                                        for (int i3 = 0; i3 < i; i3++) {
                                            iArr[i3] = AnonymousClass001.A01(pairArr[i3].second);
                                        }
                                        StringWriter stringWriter = new StringWriter();
                                        for (int i4 : iArr) {
                                            try {
                                                stringWriter.write(c06tA00.A0G(i4));
                                                stringWriter.write(61);
                                                Object objA0E = c06tA00.A0E(i4);
                                                if (objA0E != null) {
                                                    if ((objA0E instanceof String) || (objA0E instanceof Number) || (objA0E instanceof Boolean)) {
                                                        stringWriter.write(objA0E.toString());
                                                    } else {
                                                        if (!(objA0E instanceof C0n4)) {
                                                            StringBuilder sbA0k = AnonymousClass001.A0k();
                                                            AnonymousClass001.A1D(objA0E, AbstractC93724aA.A00(902), sbA0k);
                                                            throw C18O.A0R(sbA0k);
                                                        }
                                                        ((C0n4) objA0E).A0B(stringWriter);
                                                    }
                                                }
                                            } catch (IOException unused) {
                                                throw AnonymousClass001.A0T("StringWriter cannot throw IOException");
                                            }
                                        }
                                        stringWriter.append((CharSequence) strAZU);
                                        C06T.A00(c06tA00, C0DI.A00(stringWriter.toString()), "sig");
                                    }
                                    if (A02(c864740u) || (strA06 = c863740iA00.A07) == null) {
                                        if (A01(c864740u)) {
                                            C0M4 c0m42 = this.A0D;
                                            String strA062 = AbstractC29281Ij.A06("|", ((C0L4) c0m42.get()).AZO(), ((C0L4) c0m42.get()).AZU());
                                            if (strA062 != null) {
                                                C06T.A00(c06tA00, strA062, "access_token");
                                            }
                                        }
                                        num2 = C0RG.A0C;
                                        final InterfaceC75683dS interfaceC75683dS = c863740iA00.A02;
                                        if (num3 == num2) {
                                            c865040x = new C865040x();
                                            c865040x.A00(c06tA00);
                                            List<C864240o> listA00 = c864740u.A00();
                                            if (listA00 != null && !listA00.isEmpty()) {
                                                for (C864240o c864240o : listA00) {
                                                    c865040x.A02(c864240o.A01, c864240o.A02);
                                                }
                                            }
                                            if (interfaceC75683dS != null) {
                                                final long contentLength = c865040x.getContentLength();
                                                if (contentLength > 0) {
                                                    c865040x.A01(new InterfaceC93314Yr() { // from class: X.3Q9
                                                        @Override // p000X.InterfaceC93314Yr
                                                        public void CMs(long j) {
                                                            interfaceC75683dS.CMt(j, contentLength);
                                                        }
                                                    });
                                                }
                                            }
                                        } else {
                                            if (c864740u.A00() != null) {
                                                throw AnonymousClass001.A0L("Cannot add attachment to string entities");
                                            }
                                            c865040x = new C870643f(c06tA00);
                                            if (interfaceC75683dS != null) {
                                                c865040x.A01(new InterfaceC93314Yr() { // from class: X.3Q8
                                                    @Override // p000X.InterfaceC93314Yr
                                                    public void CMs(long j) {
                                                        interfaceC75683dS.CMt(j, j);
                                                    }
                                                });
                                            }
                                        }
                                        httpPost.setEntity(C41B.A01(c865040x));
                                    }
                                }
                            }
                            C06T.A00(c06tA00, strSubstring, "method");
                            C06T.A00(c06tA00, str, "fb_api_req_friendly_name");
                            C06T.A00(c06tA00, callerContextA09.A0G(), "fb_api_caller_class");
                            if (z3) {
                            }
                            if (A02(c864740u)) {
                                if (A01(c864740u)) {
                                }
                                num2 = C0RG.A0C;
                                final InterfaceC75683dS interfaceC75683dS2 = c863740iA00.A02;
                                if (num3 == num2) {
                                }
                                httpPost.setEntity(C41B.A01(c865040x));
                            }
                        } else {
                            Uri uriBuild = builderBuildUpon.build();
                            final InterfaceC75683dS interfaceC75683dS3 = c863740iA00.A02;
                            String str6 = c864740u.A0L;
                            if ("GET".equals(str6)) {
                                httpPost = new HttpGet(uriBuild.toString());
                            } else {
                                if (!"POST".equals(str6)) {
                                    throw AbstractC10760Rg.A04("Unsupported method: ", str6);
                                }
                                HttpPost httpPost2 = new HttpPost(uriBuild.toString());
                                httpPost = httpPost2;
                                if (num == C0RG.A0N) {
                                    C92224Sv c92224Sv = c864740u.A09;
                                    int i5 = c92224Sv.A00;
                                    final int i6 = c92224Sv.A01;
                                    final InputStream inputStream = c92224Sv.A03;
                                    long length = inputStream == null ? c92224Sv.A02.length() : i5;
                                    if (interfaceC75683dS3 != null) {
                                        final long j = length;
                                        interfaceC93314Yr = new InterfaceC93314Yr() { // from class: X.2y2
                                            @Override // p000X.InterfaceC93314Yr
                                            public void CMs(long j2) {
                                                interfaceC75683dS3.CMt(i6 + j2, j);
                                            }
                                        };
                                    } else {
                                        interfaceC93314Yr = null;
                                    }
                                    File file = c92224Sv.A02;
                                    httpPost2.setEntity(((file instanceof C38F) && ((C38F) file).mIsTailing) ? new C42P((C38F) c92224Sv.A02, interfaceC93314Yr, i6) : inputStream != null ? new HttpEntity(interfaceC93314Yr, inputStream) { // from class: X.4YF
                                        public InterfaceC93314Yr A00;
                                        public final InputStream A01;

                                        {
                                            this.A01 = inputStream;
                                            this.A00 = interfaceC93314Yr;
                                        }

                                        @Override // org.apache.http.HttpEntity
                                        public void consumeContent() {
                                        }

                                        @Override // org.apache.http.HttpEntity
                                        public InputStream getContent() {
                                            throw AnonymousClass001.A0q("Unsupported");
                                        }

                                        @Override // org.apache.http.HttpEntity
                                        public Header getContentEncoding() {
                                            return null;
                                        }

                                        @Override // org.apache.http.HttpEntity
                                        public long getContentLength() {
                                            return -1L;
                                        }

                                        @Override // org.apache.http.HttpEntity
                                        public Header getContentType() {
                                            return new BasicHeader("Content-Type", "application/octet-stream");
                                        }

                                        @Override // org.apache.http.HttpEntity
                                        public boolean isChunked() {
                                            return false;
                                        }

                                        @Override // org.apache.http.HttpEntity
                                        public boolean isRepeatable() {
                                            return false;
                                        }

                                        @Override // org.apache.http.HttpEntity
                                        public boolean isStreaming() {
                                            return true;
                                        }

                                        @Override // org.apache.http.HttpEntity
                                        public void writeTo(OutputStream outputStream) throws IOException {
                                            try {
                                                try {
                                                    byte[] bArr = new byte[4096];
                                                    while (true) {
                                                        InputStream inputStream2 = this.A01;
                                                        int i7 = inputStream2.read(bArr, 0, 4096);
                                                        if (i7 == -1) {
                                                            outputStream.flush();
                                                            inputStream2.close();
                                                            return;
                                                        } else {
                                                            outputStream.write(bArr, 0, i7);
                                                            InterfaceC93314Yr interfaceC93314Yr2 = this.A00;
                                                            if (interfaceC93314Yr2 != null) {
                                                                interfaceC93314Yr2.CMs(0L);
                                                            }
                                                        }
                                                    }
                                                } catch (FileNotFoundException e) {
                                                    throw new IOException("Cannot find source file", e);
                                                }
                                            } catch (Throwable th) {
                                                this.A01.close();
                                                throw th;
                                            }
                                        }
                                    } : new C42O(interfaceC93314Yr, c92224Sv.A02, i6, i5));
                                    httpPost = httpPost2;
                                }
                            }
                            ImmutableList immutableListM410of = c864740u.A0C;
                            if (immutableListM410of == null) {
                                immutableListM410of = ImmutableList.m410of();
                            }
                            C4GG it = immutableListM410of.iterator();
                            while (it.hasNext()) {
                                NameValuePair nameValuePair = (NameValuePair) it.next();
                                httpPost.addHeader(nameValuePair.getName(), nameValuePair.getValue());
                            }
                        }
                        zStartsWith = str.startsWith("upload-video-chunk-user-auth");
                        if (zStartsWith) {
                            ImmutableList immutableListM410of2 = c864740u.A0C;
                            if (immutableListM410of2 == null) {
                                immutableListM410of2 = ImmutableList.m410of();
                            }
                            C4GG it2 = immutableListM410of2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                NameValuePair nameValuePair2 = (NameValuePair) it2.next();
                                if (nameValuePair2.getName().equals("Authorization")) {
                                    httpPost.addHeader(nameValuePair2.getName(), nameValuePair2.getValue());
                                    break;
                                }
                            }
                        }
                        if (!z2 && !c864740u.A00 && !"method/auth.login".equalsIgnoreCase(str3) && !"method/auth.getSessionForApp".equalsIgnoreCase(str3) && !"method/user.confirmContactpointPreconfirmation".equalsIgnoreCase(str3) && !"method/user.initiatePreconfirmation".equalsIgnoreCase(str3) && !"registerAccount".equalsIgnoreCase(str) && !"contactPointSuggestions".equalsIgnoreCase(str) && !"method/user.resetPasswordPreconfirmation".equalsIgnoreCase(str3) && !"validateRegistrationData".equalsIgnoreCase(str) && !"getSsoUserMethod".equals(str) && !"method/auth.extendSSOAccessToken".equalsIgnoreCase(str3) && !"method/user.sendMessengerOnlyPhoneConfirmationCode".equalsIgnoreCase(str3) && !"method/user.confirmMessengerOnlyPhone".equalsIgnoreCase(str3) && !"method/user.createMessengerOnlyAccount".equalsIgnoreCase(str3) && !"method/user.bypassLoginWithConfirmedMessengerCredentials".equalsIgnoreCase(str3) && !"register_messenger_only_user".equalsIgnoreCase(str3) && !"login_softmatched_messenger_only_user".equalsIgnoreCase(str3) && !"suggestedLanguages".equalsIgnoreCase(str) && !"350685531728/nonuserpushtokens".equalsIgnoreCase(str3) && !"256002347743983/nonuserpushtokens".equalsIgnoreCase(str3) && !"181425161904154/nonuserpushtokens".equalsIgnoreCase(str3) && !"moments_folder".equalsIgnoreCase(str3) && !"moments_phone_confirmation_code".equalsIgnoreCase(str3) && !"check_moments_phone_confirmation_code".equalsIgnoreCase(str3) && !"register_moments_only_user".equalsIgnoreCase(str3) && !"check_phone_has_moments_account".equalsIgnoreCase(str3) && !"moments_aldrin_wechat_login".equalsIgnoreCase(str3) && !"moments_account_recovery_verify_confirmation_code".equalsIgnoreCase(str3) && !"moments_account_recovery_confirmation_code".equalsIgnoreCase(str3) && !"moments_account_recovery_reset_password".equalsIgnoreCase(str3) && !"moments_account_recovery_determine_eligibility".equalsIgnoreCase(str3) && !"moments_login_device".equalsIgnoreCase(str3) && !"mwa_token_exchange".equalsIgnoreCase(str) && !str3.toLowerCase(Locale.ROOT).startsWith("avatar_editor") && !"orca_first_party_sso_context".equalsIgnoreCase(str)) {
                            if (A02(c864740u) || (strA06 = c863740iA00.A07) == null) {
                                str2 = ((this.A01 || (viewerContext = this.A00) == null) && (viewerContext = (ViewerContext) AbstractC272018e.A08(FbInjector.A00(), null, 66264)) == null) ? null : viewerContext.mAuthToken;
                                strA06 = str2;
                                if (str2 == null) {
                                    if (A01(c864740u) && c864740u.A03) {
                                        C0M4 c0m43 = this.A0D;
                                        strA06 = AbstractC29281Ij.A06("|", ((C0L4) c0m43.get()).AZO(), ((C0L4) c0m43.get()).AZU());
                                        if (strA06 == null) {
                                        }
                                    } else if (!A01(c864740u) && !A02(c864740u)) {
                                        throw new C46688MLs("auth token is null, user logged out?");
                                    }
                                }
                            }
                            if (!zStartsWith && (!((C4BJ) this.A09.get()).BZ1() || (!"recover_accounts".equalsIgnoreCase(str3) && !"accountRecoverySendConfirmationCode".equals(str) && !"accountRecoveryValidateCode".equals(str) && !"accountRecoveryValidateFlashCall".equals(str) && !"openidConnectAccountRecovery".equals(str) && !"accountRecoveryNewEmails".equals(str) && !"accountRecoveryLaraEndpoint".equals(str) && !"authenticityDisclaimerText".equals(str) && !"authenticitySubmissionStatuses".equals(str) && !"authenticityUploads".equals(str) && !"authenticityModelDownloads".equals(str) && !"logged_out_badge".equals(str) && !"get_linked_fb_user_from_ig_session".equals(str) && !"fetchZeroHeaderRequest".equals(str)))) {
                                httpPost.addHeader("Authorization", AbstractC10760Rg.A0Z("OAuth ", strA06));
                            }
                        }
                        strAZL = c864740u.A0N;
                        if (strAZL == null || (strAZL = interfaceC76523fT.AZL()) != null) {
                            httpPost.addHeader("User-Agent", strAZL);
                        }
                        immutableList = c864740u.A0B;
                        if (immutableList != null) {
                            C4GG it3 = immutableList.iterator();
                            while (it3.hasNext()) {
                                httpPost.addHeader((Header) it3.next());
                            }
                        }
                        immutableList2 = c863740iA00.A05;
                        if (immutableList2 != null) {
                            C4GG it4 = immutableList2.iterator();
                            while (it4.hasNext()) {
                                httpPost.addHeader((Header) it4.next());
                            }
                        }
                        enumC57652i8A06 = ((FbDataConnectionManager) this.A07.get()).A06();
                        if (enumC57652i8A06 != null) {
                            httpPost.addHeader("X-FB-Connection-Quality", enumC57652i8A06.name());
                        }
                        if (c863740iA00.A00 != FbTraceNode.A03) {
                            httpPost.addHeader("X-FBTrace-Sampled", "true");
                            httpPost.addHeader("X-FBTrace-Meta", c863740iA00.A00.A00());
                        }
                        if (z && c864740u.A0T) {
                            httpPost.addHeader("X-FB-Video-Upload-Method", "chunked");
                            httpPost.addHeader("X_FB_VIDEO_WATERFALL_ID", c864740u.A0O);
                        }
                        httpPost.addHeader("X-FB-Friendly-Name", str);
                        final C30631Ou c30631Ou = (C30631Ou) this.A03.get();
                        final C38441lR c38441lR = (C38441lR) this.A04.get();
                        final C47P c47p = (C47P) this.A0C.get();
                        ResponseHandler responseHandler = new ResponseHandler(interfaceC93664a3, c864740u, c30631Ou, c38441lR, c47p, obj) { // from class: X.41C
                            public final InterfaceC93664a3 A00;
                            public final C864740u A01;
                            public final C30631Ou A02;
                            public final C38441lR A03;
                            public final C47P A04;
                            public final Object A05;

                            {
                                this.A01 = c864740u;
                                this.A05 = obj;
                                this.A00 = interfaceC93664a3;
                                if (c30631Ou != null) {
                                    this.A02 = c30631Ou;
                                    if (c38441lR != null) {
                                        this.A03 = c38441lR;
                                        if (c47p != null) {
                                            this.A04 = c47p;
                                            return;
                                        }
                                        Preconditions.checkNotNull(c47p);
                                    } else {
                                        Preconditions.checkNotNull(c38441lR);
                                    }
                                } else {
                                    Preconditions.checkNotNull(c30631Ou);
                                }
                                throw C0RU.createAndThrow();
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:29:0x00e2  */
                            @Override // org.apache.http.client.ResponseHandler
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public /* bridge */ /* synthetic */ Object handleResponse(HttpResponse httpResponse) {
                                C864740u c864740u2;
                                C867842a c867842a;
                                C30631Ou c30631Ou2;
                                InputStream content;
                                C867842a c867842a2 = null;
                                try {
                                    try {
                                        Integer num4 = httpResponse.getFirstHeader("x-flatbuffer-fallback-json") != null ? C0RG.A0C : this.A01.A0D;
                                        httpResponse.getFirstHeader("Content-Type");
                                        if (num4 == C0RG.A0C) {
                                            c30631Ou2 = this.A02;
                                            c30631Ou2.A09(httpResponse);
                                            AbstractC78133k5 abstractC78133k5A0I = this.A03.A0I(httpResponse.getEntity().getContent());
                                            abstractC78133k5A0I.A1t(this.A04);
                                            content = abstractC78133k5A0I;
                                        } else {
                                            if (num4 != C0RG.A0N) {
                                                if (num4 == C0RG.A01) {
                                                    long jUptimeMillis = SystemClock.uptimeMillis();
                                                    C47P c47p2 = this.A04;
                                                    C30631Ou c30631Ou3 = this.A02;
                                                    c30631Ou3.A09(httpResponse);
                                                    InputStream content2 = httpResponse.getEntity().getContent();
                                                    if (content2 == null) {
                                                        C47P.A06("in", content2);
                                                        throw C0RU.createAndThrow();
                                                    }
                                                    AbstractC38141kx abstractC38141kxA02 = C47P.A02(c47p2._jsonFactory.A0I(content2), c47p2);
                                                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                                                    c864740u2 = this.A01;
                                                    c867842a = new C867842a(c864740u2, c30631Ou3, abstractC38141kxA02, ImmutableList.m410of(), httpResponse.getStatusLine().getStatusCode(), jUptimeMillis, jUptimeMillis2);
                                                } else {
                                                    if (num4 != C0RG.A00) {
                                                        throw AnonymousClass001.A0L("Unknown api response type");
                                                    }
                                                    long jUptimeMillis3 = SystemClock.uptimeMillis();
                                                    C30631Ou c30631Ou4 = this.A02;
                                                    c30631Ou4.A09(httpResponse);
                                                    HttpEntity entity = httpResponse.getEntity();
                                                    String string = entity != null ? EntityUtils.toString(entity) : null;
                                                    long jUptimeMillis4 = SystemClock.uptimeMillis();
                                                    c864740u2 = this.A01;
                                                    c867842a = new C867842a(c864740u2, c30631Ou4, string, Arrays.asList(httpResponse.getAllHeaders()), httpResponse.getStatusLine().getStatusCode(), jUptimeMillis3, jUptimeMillis4);
                                                }
                                                C100594mu c100594mu = new C100594mu(c867842a, this.A00.BAm(c867842a, this.A05));
                                                if (c864740u2.A01) {
                                                    Object obj2 = c867842a.A03;
                                                    if ((obj2 instanceof AbstractC78133k5) || (obj2 instanceof InputStream)) {
                                                        C100604mv.A00((Closeable) obj2);
                                                    }
                                                }
                                                return c100594mu;
                                            }
                                            c30631Ou2 = this.A02;
                                            c30631Ou2.A09(httpResponse);
                                            content = httpResponse.getEntity().getContent();
                                        }
                                        c864740u2 = this.A01;
                                        c867842a = new C867842a(c864740u2, c30631Ou2, content, Arrays.asList(httpResponse.getAllHeaders()), httpResponse.getStatusLine().getStatusCode());
                                        C100594mu c100594mu2 = new C100594mu(c867842a, this.A00.BAm(c867842a, this.A05));
                                        if (c864740u2.A01) {
                                        }
                                        return c100594mu2;
                                    } catch (Exception e) {
                                        e = e;
                                        boolean z4 = e instanceof C79183m8;
                                        if (z4 || (e instanceof HttpResponseException)) {
                                            StatusLine statusLine = httpResponse.getStatusLine();
                                            int statusCode = statusLine != null ? statusLine.getStatusCode() : 0;
                                            HashMap mapA0w = AnonymousClass001.A0w();
                                            Header[] allHeaders = httpResponse.getAllHeaders();
                                            if (allHeaders != null) {
                                                for (Header header : allHeaders) {
                                                    mapA0w.put(header.getName(), header.getValue());
                                                }
                                            }
                                            if (z4) {
                                                C79183m8 c79183m8 = (C79183m8) e;
                                                c79183m8.statusCode = statusCode;
                                                c79183m8.responseHeaders = mapA0w;
                                            } else if (e instanceof HttpResponseException) {
                                                e = new C4YW(e.getMessage(), e, mapA0w, statusCode);
                                            }
                                        }
                                        Throwables.throwIfInstanceOf(e, IOException.class);
                                        C113845Vs c113845Vs = new C113845Vs();
                                        c113845Vs.initCause(e);
                                        throw c113845Vs;
                                    }
                                } catch (Throwable th) {
                                    if (0 != 0 && this.A01.A01) {
                                        Object obj3 = c867842a2.A03;
                                        if ((obj3 instanceof AbstractC78133k5) || (obj3 instanceof InputStream)) {
                                            C100604mv.A00((Closeable) obj3);
                                        }
                                    }
                                    throw th;
                                }
                            }
                        };
                        c30261Mx = c864740u.A08;
                        C1GT.A00(c30261Mx.A00, null, C41D.A00());
                        requestPriority = c863740iA00.A01;
                        if (requestPriority != null) {
                            c30261Mx.A01 = requestPriority;
                        }
                        if (c30261Mx.A01 != null) {
                            requestPriority2 = (RequestPriority) c30261Mx.A00.get();
                            if (requestPriority2 == null) {
                                requestPriority2 = RequestPriority.INTERACTIVE;
                            }
                        } else {
                            requestPriority2 = c30261Mx.A01;
                        }
                        C61402qR c61402qRA00 = C41B.A00(callerContextA09, requestPriority2, c863740iA00, c864740u.A0A, c864740u.A0F, str, responseHandler, httpPost, c864740u.A06);
                        HttpUriRequest httpUriRequestA02 = c61402qRA00.A02();
                        c65532xw = A00(c863740i, c864740u).A03;
                        if (c65532xw != null) {
                            c65532xw.A00(httpUriRequestA02);
                            synchronized (c65532xw) {
                                c65532xw.A00 = c61402qRA00;
                            }
                        }
                        C100594mu c100594mu = (C100594mu) ((C60192oE) this.A08.get()).A01(c61402qRA00);
                        C41B.A02(httpUriRequestA02);
                        if (c65532xw != null) {
                            c65532xw.A00(null);
                        }
                        return c100594mu;
                    }
                    c0m4 = this.A06;
                }
                C100594mu c100594mu2 = (C100594mu) ((C60192oE) this.A08.get()).A01(c61402qRA00);
                C41B.A02(httpUriRequestA02);
                if (c65532xw != null) {
                }
                return c100594mu2;
            } finally {
            }
        } catch (Exception e) {
            e = e;
            if (e instanceof C113845Vs) {
                e = (Exception) ((C113845Vs) e).getCause();
            }
            if (abstractC864840v == null) {
                throw e;
            }
            if (e instanceof C79183m8) {
                C79183m8 c79183m8 = (C79183m8) e;
                c4yk = new C4YK(StringFormatUtil.formatStrLocaleSafe("%s API Error: %s", abstractC864840v, c79183m8.getMessage()), c79183m8);
                c4yk.mApiMethod = abstractC864840v;
            } else {
                c4yk = null;
            }
            throw ((Exception) MoreObjects.firstNonNull(c4yk, e));
        }
        objA05 = c0m4.get();
        InterfaceC76523fT interfaceC76523fT2 = (InterfaceC76523fT) objA05;
        String str32 = c864740u.A0M;
        z = c864740u.A0U;
        if (!z) {
        }
        builderBuildUpon.appendEncodedPath(str32);
        z2 = c864740u.A0V;
        if (z2) {
        }
        if (!z3) {
            builderBuildUpon.appendQueryParameter(AbstractC76793hO.A00(382), ConstantsKt.CAMERA_ID_BACK);
        }
        num = c864740u.A0E;
        Integer num32 = num;
        if (num == C0RG.A00) {
        }
        if (!z2) {
            if (c864740u.A0X) {
            }
        }
        zStartsWith = str.startsWith("upload-video-chunk-user-auth");
        if (zStartsWith) {
        }
        if (!z2) {
            if (A02(c864740u)) {
                if (this.A01) {
                    strA06 = str2;
                    if (str2 == null) {
                    }
                    if (!zStartsWith) {
                        httpPost.addHeader("Authorization", AbstractC10760Rg.A0Z("OAuth ", strA06));
                    }
                } else {
                    strA06 = str2;
                    if (str2 == null) {
                    }
                    if (!zStartsWith) {
                    }
                }
            }
        }
        strAZL = c864740u.A0N;
        if (strAZL == null) {
            httpPost.addHeader("User-Agent", strAZL);
        }
        immutableList = c864740u.A0B;
        if (immutableList != null) {
        }
        immutableList2 = c863740iA00.A05;
        if (immutableList2 != null) {
        }
        enumC57652i8A06 = ((FbDataConnectionManager) this.A07.get()).A06();
        if (enumC57652i8A06 != null) {
        }
        if (c863740iA00.A00 != FbTraceNode.A03) {
        }
        if (z) {
            httpPost.addHeader("X-FB-Video-Upload-Method", "chunked");
            httpPost.addHeader("X_FB_VIDEO_WATERFALL_ID", c864740u.A0O);
        }
        httpPost.addHeader("X-FB-Friendly-Name", str);
        final C30631Ou c30631Ou2 = (C30631Ou) this.A03.get();
        final C38441lR c38441lR2 = (C38441lR) this.A04.get();
        final C47P c47p2 = (C47P) this.A0C.get();
        ResponseHandler responseHandler2 = new ResponseHandler(interfaceC93664a3, c864740u, c30631Ou2, c38441lR2, c47p2, obj) { // from class: X.41C
            public final InterfaceC93664a3 A00;
            public final C864740u A01;
            public final C30631Ou A02;
            public final C38441lR A03;
            public final C47P A04;
            public final Object A05;

            {
                this.A01 = c864740u;
                this.A05 = obj;
                this.A00 = interfaceC93664a3;
                if (c30631Ou2 != null) {
                    this.A02 = c30631Ou2;
                    if (c38441lR2 != null) {
                        this.A03 = c38441lR2;
                        if (c47p2 != null) {
                            this.A04 = c47p2;
                            return;
                        }
                        Preconditions.checkNotNull(c47p2);
                    } else {
                        Preconditions.checkNotNull(c38441lR2);
                    }
                } else {
                    Preconditions.checkNotNull(c30631Ou2);
                }
                throw C0RU.createAndThrow();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:29:0x00e2  */
            @Override // org.apache.http.client.ResponseHandler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ Object handleResponse(HttpResponse httpResponse) {
                C864740u c864740u2;
                C867842a c867842a;
                C30631Ou c30631Ou22;
                InputStream content;
                C867842a c867842a2 = null;
                try {
                    try {
                        Integer num4 = httpResponse.getFirstHeader("x-flatbuffer-fallback-json") != null ? C0RG.A0C : this.A01.A0D;
                        httpResponse.getFirstHeader("Content-Type");
                        if (num4 == C0RG.A0C) {
                            c30631Ou22 = this.A02;
                            c30631Ou22.A09(httpResponse);
                            AbstractC78133k5 abstractC78133k5A0I = this.A03.A0I(httpResponse.getEntity().getContent());
                            abstractC78133k5A0I.A1t(this.A04);
                            content = abstractC78133k5A0I;
                        } else {
                            if (num4 != C0RG.A0N) {
                                if (num4 == C0RG.A01) {
                                    long jUptimeMillis = SystemClock.uptimeMillis();
                                    C47P c47p22 = this.A04;
                                    C30631Ou c30631Ou3 = this.A02;
                                    c30631Ou3.A09(httpResponse);
                                    InputStream content2 = httpResponse.getEntity().getContent();
                                    if (content2 == null) {
                                        C47P.A06("in", content2);
                                        throw C0RU.createAndThrow();
                                    }
                                    AbstractC38141kx abstractC38141kxA02 = C47P.A02(c47p22._jsonFactory.A0I(content2), c47p22);
                                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                                    c864740u2 = this.A01;
                                    c867842a = new C867842a(c864740u2, c30631Ou3, abstractC38141kxA02, ImmutableList.m410of(), httpResponse.getStatusLine().getStatusCode(), jUptimeMillis, jUptimeMillis2);
                                } else {
                                    if (num4 != C0RG.A00) {
                                        throw AnonymousClass001.A0L("Unknown api response type");
                                    }
                                    long jUptimeMillis3 = SystemClock.uptimeMillis();
                                    C30631Ou c30631Ou4 = this.A02;
                                    c30631Ou4.A09(httpResponse);
                                    HttpEntity entity = httpResponse.getEntity();
                                    String string = entity != null ? EntityUtils.toString(entity) : null;
                                    long jUptimeMillis4 = SystemClock.uptimeMillis();
                                    c864740u2 = this.A01;
                                    c867842a = new C867842a(c864740u2, c30631Ou4, string, Arrays.asList(httpResponse.getAllHeaders()), httpResponse.getStatusLine().getStatusCode(), jUptimeMillis3, jUptimeMillis4);
                                }
                                C100594mu c100594mu22 = new C100594mu(c867842a, this.A00.BAm(c867842a, this.A05));
                                if (c864740u2.A01) {
                                    Object obj2 = c867842a.A03;
                                    if ((obj2 instanceof AbstractC78133k5) || (obj2 instanceof InputStream)) {
                                        C100604mv.A00((Closeable) obj2);
                                    }
                                }
                                return c100594mu22;
                            }
                            c30631Ou22 = this.A02;
                            c30631Ou22.A09(httpResponse);
                            content = httpResponse.getEntity().getContent();
                        }
                        c864740u2 = this.A01;
                        c867842a = new C867842a(c864740u2, c30631Ou22, content, Arrays.asList(httpResponse.getAllHeaders()), httpResponse.getStatusLine().getStatusCode());
                        C100594mu c100594mu222 = new C100594mu(c867842a, this.A00.BAm(c867842a, this.A05));
                        if (c864740u2.A01) {
                        }
                        return c100594mu222;
                    } catch (Exception e2) {
                        e = e2;
                        boolean z4 = e instanceof C79183m8;
                        if (z4 || (e instanceof HttpResponseException)) {
                            StatusLine statusLine = httpResponse.getStatusLine();
                            int statusCode = statusLine != null ? statusLine.getStatusCode() : 0;
                            HashMap mapA0w = AnonymousClass001.A0w();
                            Header[] allHeaders = httpResponse.getAllHeaders();
                            if (allHeaders != null) {
                                for (Header header : allHeaders) {
                                    mapA0w.put(header.getName(), header.getValue());
                                }
                            }
                            if (z4) {
                                C79183m8 c79183m82 = (C79183m8) e;
                                c79183m82.statusCode = statusCode;
                                c79183m82.responseHeaders = mapA0w;
                            } else if (e instanceof HttpResponseException) {
                                e = new C4YW(e.getMessage(), e, mapA0w, statusCode);
                            }
                        }
                        Throwables.throwIfInstanceOf(e, IOException.class);
                        C113845Vs c113845Vs = new C113845Vs();
                        c113845Vs.initCause(e);
                        throw c113845Vs;
                    }
                } catch (Throwable th) {
                    if (0 != 0 && this.A01.A01) {
                        Object obj3 = c867842a2.A03;
                        if ((obj3 instanceof AbstractC78133k5) || (obj3 instanceof InputStream)) {
                            C100604mv.A00((Closeable) obj3);
                        }
                    }
                    throw th;
                }
            }
        };
        c30261Mx = c864740u.A08;
        C1GT.A00(c30261Mx.A00, null, C41D.A00());
        requestPriority = c863740iA00.A01;
        if (requestPriority != null) {
        }
        if (c30261Mx.A01 != null) {
        }
        C61402qR c61402qRA002 = C41B.A00(callerContextA09, requestPriority2, c863740iA00, c864740u.A0A, c864740u.A0F, str, responseHandler2, httpPost, c864740u.A06);
        HttpUriRequest httpUriRequestA022 = c61402qRA002.A02();
        c65532xw = A00(c863740i, c864740u).A03;
        if (c65532xw != null) {
        }
    }

    public final Object A04(CallerContext callerContext, InterfaceC93664a3 interfaceC93664a3, C863740i c863740i, Object obj) {
        return A05(callerContext, interfaceC93664a3, c863740i, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A05(CallerContext callerContext, InterfaceC93664a3 interfaceC93664a3, C863740i c863740i, Object obj) throws Exception {
        C100594mu c100594muA03;
        InterfaceC864040m interfaceC864040m;
        C864740u c864740uB5G;
        C864740u c864740uBAG;
        CallerContext callerContext2 = callerContext;
        if (callerContext == null) {
            callerContext2 = (CallerContext) C1NJ.A00.get();
        }
        if (!(interfaceC93664a3 instanceof InterfaceC864040m) || (c864740uB5G = (interfaceC864040m = (InterfaceC864040m) interfaceC93664a3).B5G(obj)) == null) {
            c100594muA03 = A03(callerContext2, interfaceC93664a3, c863740i, interfaceC93664a3.BAG(obj), interfaceC93664a3 instanceof AbstractC864840v ? (AbstractC864840v) interfaceC93664a3 : null, obj);
        } else {
            try {
                c100594muA03 = A03(callerContext2, interfaceC864040m, c863740i, c864740uB5G, interfaceC864040m instanceof AbstractC864840v ? (AbstractC864840v) interfaceC864040m : null, obj);
            } catch (C3mB e) {
                C18960nH.A0S(__redex_internal_original_name, e, "Invalid persisted graphql query id");
                c864740uBAG = interfaceC864040m.BAG(obj);
                c100594muA03 = A03(callerContext2, interfaceC864040m, c863740i, c864740uBAG, !(interfaceC864040m instanceof AbstractC864840v) ? (AbstractC864840v) interfaceC864040m : null, obj);
                return c100594muA03.A00;
            } catch (C79213mC unused) {
                c864740uBAG = interfaceC864040m.BAG(obj);
                c100594muA03 = A03(callerContext2, interfaceC864040m, c863740i, c864740uBAG, !(interfaceC864040m instanceof AbstractC864840v) ? (AbstractC864840v) interfaceC864040m : null, obj);
                return c100594muA03.A00;
            }
        }
        return c100594muA03.A00;
    }

    @NeverInline
    public final Object A06(CallerContext callerContext, InterfaceC93664a3 interfaceC93664a3, Object obj) {
        return A05(callerContext, interfaceC93664a3, null, obj);
    }

    public final Object A07(InterfaceC93664a3 interfaceC93664a3, C863740i c863740i, Object obj) {
        return A05(null, interfaceC93664a3, c863740i, obj);
    }

    @NeverInline
    public final Object A08(InterfaceC93664a3 interfaceC93664a3, Object obj) {
        return A05(null, interfaceC93664a3, null, obj);
    }

    public C1UK() {
        this.A0D = new C271918d(131144);
        this.A04 = new C271918d(98423);
        this.A0C = new C271818c(98421);
        this.A03 = new C271818c(16590);
        this.A02 = new C271818c(32912);
        this.A0E = new C271818c(49271);
        this.A07 = new C271818c(16831);
        this.A05 = new C271818c(66262);
        this.A09 = new C271818c(65648);
        this.A0B = new C271818c(68228);
        this.A0A = new C271918d(101312);
        this.A06 = new C271918d(98453);
        this.A08 = new C271818c(16900);
        this.A01 = false;
    }
}
