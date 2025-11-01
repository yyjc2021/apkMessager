package p000X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.facebook.account.common.logging.AccountSwitchPerfLogger;
import com.facebook.account.login.encryption.protocol.PasswordEncryptionKeyFetchMethod$Params;
import com.facebook.account.login.encryption.protocol.PasswordEncryptionKeyFetchResult;
import com.facebook.account.switcher.storage.DeviceBasedLoginSessionPersister;
import com.facebook.auth.component.AccountSwitchingAuthenticationResult;
import com.facebook.auth.component.ReauthResult;
import com.facebook.auth.component.listener.interfaces.AuthenticationResult;
import com.facebook.auth.credentials.BrowserToNativeSSOCredentials;
import com.facebook.auth.credentials.CloudBasedLoginCredentials;
import com.facebook.auth.credentials.DeviceBasedLoginCredentials;
import com.facebook.auth.credentials.FacebookCredentials;
import com.facebook.auth.credentials.NonceCredentials;
import com.facebook.auth.credentials.OpenIDLoginCredentials;
import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.auth.credentials.WorkUserSwitchCredentials;
import com.facebook.auth.protocol.AuthCredentialCheckResult;
import com.facebook.auth.protocol.AuthIdentifyUserResult;
import com.facebook.auth.protocol.AuthenticationResultImpl;
import com.facebook.auth.protocol.CreateMessengerAccountCredentials;
import com.facebook.auth.protocol.InstagramPasswordCredentials;
import com.facebook.auth.protocol.InstagramUserInfo;
import com.facebook.auth.protocol.MsgrDeviceSharingFilterResult;
import com.facebook.auth.protocol.UserTypeResult;
import com.facebook.auth.protocol.messengeraccountlogin.ConfirmedMessengerCredentials;
import com.facebook.auth.protocol.messengeronlyaccountlogin.ConfirmedMessengerOnlyUserCredentials;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.util.TriState;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.http.internal.tigonengine.TigonHttpClientAdapterImpl;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.inject.FbInjector;
import com.facebook.mediasendstate.MediaSendStateNotifier;
import com.facebook.messaging.media.mediasendmonitor.plugins.lifecycle.MediaSendMonitorMsysLifecyclePluginImpl;
import com.facebook.messaging.messengerprefs.notif.NotifSettingsUpdateHandler;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.familycenter.scheduledbreaks.ScheduledBreaksMailboxLifecycleListener;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.familycenter.supervision.SupervisionEdgeMailboxLifecycleListener;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.notifications.MsysNotificationHandlerPluginImplementation;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.pageadminnotifications.MsysPageAdminNotificationHandlerPluginImplementation;
import com.facebook.messaging.msys.pushnotifications.plugins.notifications.lifecycle.MsysPushNotificationHandlerPluginImplementation;
import com.facebook.messaging.privacyframework.cmcd.messenger.plugins.cmcddbsource.cmcdperiodicdataloading.CMCDPeriodicDataUpdateImplementation;
import com.facebook.messenger.msys.filemanager.implementations.FileEncryptionProviderImpl;
import com.facebook.messenger.msys.provider.MessengerMsysMailbox;
import com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox;
import com.facebook.messenger.tal.applifetime.AppLifetime;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.System;
import com.facebook.msys.mci.DatabaseFileManager;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.mci.SessionedNotificationCenter;
import com.facebook.msys.mci.TraceLogger;
import com.facebook.openidconnect.model.OpenIDCredential;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.facebook.workshared.auth.community.WorkCommunity;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NjO implements CallerContextable {
    public static final String A0z = ORJ.class.getSimpleName();
    public static final String __redex_internal_original_name = "AuthOperations";
    public final AtomicReference A0y = new AtomicReference(null);
    public final AtomicReference A0x = new AtomicReference(null);
    public final AtomicInteger A0w = AbstractC36437HSs.A16();
    public final AnonymousClass497 A05 = (AnonymousClass497) C272118f.A01(65648);
    public final C0M4 A0f = C271818c.A00(67732);
    public final C0M4 A0g = AbstractC93744aC.A0F();
    public final C49452NoY A0H = (C49452NoY) AbstractC272018e.A05(131642);
    public final C49508Nph A0C = (C49508Nph) AbstractC272018e.A05(131629);
    public final C49507Npg A0D = (C49507Npg) AbstractC272018e.A05(131636);
    public final C0M4 A0a = C271918d.A00(131635);
    public final C0M4 A0Z = C271918d.A00(131634);
    public final C0M4 A0Y = C271918d.A00(131633);
    public final C0M4 A0X = C271918d.A00(131632);
    public final C0M4 A0T = C271918d.A00(131627);
    public final C0M4 A0p = C271918d.A00(131643);
    public final C49501Npa A0A = (C49501Npa) AbstractC272018e.A05(131623);
    public final C49502Npb A09 = (C49502Npb) AbstractC272018e.A05(131622);
    public final NpG A0F = (NpG) AbstractC272018e.A05(131638);
    public final NpI A0G = (NpI) AbstractC272018e.A05(131640);
    public final C49481Np1 A0B = (C49481Np1) AbstractC272018e.A05(131620);
    public final C0M4 A0Q = C271918d.A00(131624);
    public final C0M4 A0l = C271918d.A00(131641);
    public final C0M4 A0b = AbstractC93744aC.A0H();
    public final C02P A0M = (C02P) AbstractC93734aB.A11();
    public final C0M4 A0R = C271918d.A00(131625);
    public final NCA A07 = (NCA) C272118f.A01(98710);
    public final C0M4 A0s = C271818c.A00(82020);
    public final MXi A08 = (MXi) AbstractC272018e.A05(131555);
    public final NpF A0E = (NpF) AbstractC272018e.A05(131637);
    public final C0M4 A02 = C271918d.A00(131473);
    public final C0M4 A0P = C271818c.A00(65782);
    public final C49442NoL A0K = (C49442NoL) AbstractC272018e.A05(131583);
    public final C49445NoO A0L = (C49445NoO) AbstractC272018e.A05(131584);
    public final C47650Mlv A0J = (C47650Mlv) AbstractC272018e.A05(131645);
    public final NpW A0I = (NpW) AbstractC272018e.A05(131644);
    public final C0M4 A0e = AbstractC93744aC.A0G();
    public final C46960MYe A06 = (C46960MYe) C272118f.A01(101240);
    public final C0M4 A0W = C271918d.A00(131631);
    public final C0M4 A0V = C271918d.A00(131630);
    public final C0M4 A0U = C271918d.A00(131628);
    public final C0M4 A0o = AbstractC36436HSr.A0X();
    public final C0M4 A0S = C271918d.A00(131626);
    public final C0M4 A0u = AbstractC44811L6q.A0E();
    public Context A00 = FbInjector.A00();
    public final C0M4 A0n = C271918d.A00(131799);
    public final C0M4 A0h = C271918d.A00(131639);
    public final C0M4 A0i = AbstractC44811L6q.A0C();
    public final C0M4 A0m = C271918d.A00(131544);
    public final C0M4 A0k = C271818c.A00(101382);
    public final C0M4 A0j = C271818c.A00(132848);
    public final C0M4 A0r = C271918d.A00(16441);
    public final C0M4 A0q = C271818c.A00(68228);
    public final Context A04 = FbInjector.A00();
    public final C48411N3u A01 = (C48411N3u) AbstractC272018e.A05(131492);
    public final C0M4 A03 = C271818c.A00(67424);
    public final C0M4 A0t = C271918d.A00(66216);
    public final C0M4 A0c = C271918d.A00(131471);
    public final C0M4 A0d = C271818c.A00(16684);
    public final C39511nr A0v = (C39511nr) C272118f.A01(67322);
    public final C0M4 A0O = C271818c.A00(131476);
    public final C0M4 A0N = C271918d.A00(101383);

    public static /* synthetic */ AccountSwitchingAuthenticationResult A00(AuthenticationResult authenticationResult, NjO njO, C48087MtP c48087MtP, FbUserSession fbUserSession, String str) {
        return njO.A03(authenticationResult, c48087MtP, fbUserSession, str, true, false);
    }

    public static AccountSwitchingAuthenticationResult A01(AuthenticationResult authenticationResult, NjO njO, FbUserSession fbUserSession, String str, String str2) {
        return njO.A03(authenticationResult, new C48087MtP(str), fbUserSession, str2, true, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x01c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private AccountSwitchingAuthenticationResult A02(AuthenticationResult authenticationResult, C48087MtP c48087MtP, FbUserSession fbUserSession, String str, String str2, boolean z, boolean z2) {
        boolean z3;
        String str3;
        boolean z4;
        AnonymousClass497 anonymousClass497 = this.A05;
        ViewerContext viewerContextB4H = anonymousClass497.B4H();
        if (viewerContextB4H == null) {
            viewerContextB4H = anonymousClass497.Ax1();
        }
        ViewerContext viewerContext = ViewerContext.A01;
        String str4 = viewerContextB4H != viewerContext ? viewerContextB4H.mUserId : null;
        String str5 = viewerContextB4H != viewerContext ? viewerContextB4H.mAuthToken : null;
        boolean z5 = false;
        if (anonymousClass497.BLl() == null || viewerContextB4H == viewerContext || viewerContextB4H.mIsPageContext) {
            z3 = false;
        } else {
            z3 = true;
            if (anonymousClass497.BLl().equals(viewerContextB4H.mUserId)) {
            }
        }
        String str6 = c48087MtP.A00;
        boolean zEquals = "auth_messenger_soap_account_switch".equals(str6);
        boolean zEquals2 = "auth_messenger_page_account_switch".equals(str6);
        if (!z3 && viewerContextB4H != viewerContext && !viewerContextB4H.mIsPageContext && anonymousClass497.BLl() == null && zEquals) {
            AnonymousClass194 anonymousClass194 = (AnonymousClass194) anonymousClass497;
            synchronized (anonymousClass194.A0C) {
                ViewerContext viewerContextAx1 = anonymousClass194.Ax1();
                if (!C24750yX.areEqual(viewerContextAx1, viewerContext)) {
                    if (anonymousClass194.BLl() != null) {
                        throw AnonymousClass001.A0q("Cannot clone account data as underlying if it will overwrite existing data");
                    }
                    if (viewerContextAx1.mIsPageContext) {
                        throw AnonymousClass001.A0q("Cannot clone page context account data as underlying.");
                    }
                    C27811Bc c27811Bc = anonymousClass194.A0H;
                    anonymousClass194.A0H = new C27811Bc(c27811Bc.A00, viewerContextAx1, c27811Bc.A01, c27811Bc.A03, c27811Bc.A04);
                    anonymousClass194.A01.A02(viewerContextAx1, viewerContextAx1.mUserId, viewerContextAx1.A00);
                }
            }
        }
        boolean zA1W = C18O.A1W(anonymousClass497.Aa9(), C0RG.A01);
        boolean zA1W2 = C18O.A1W(anonymousClass497.Aa9(), C0RG.A0C);
        if (str == null || str5 == null || z3 || zA1W || zA1W2) {
            str3 = null;
        } else {
            if (A1Q()) {
                final C48411N3u c48411N3u = (C48411N3u) AbstractC272018e.A05(131492);
                Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: X.OA3
                    public static final String __redex_internal_original_name = "AuthOperations$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.A00.A2M(c48411N3u);
                    }
                });
                z4 = true;
            } else {
                z4 = false;
            }
            String strA11 = AbstractC44812L6r.A11(this.A0f);
            String strBGI = C18N.A0Q(this.A0g).BGI(C1YC.A0A, null);
            A16();
            if (str4 == null || !this.A0v.A00.Ac4(18311940958936107L)) {
                C1UK c1ukA0W = AbstractC44812L6r.A0W();
                C49507Npg c49507Npg = this.A0D;
                C48156Muq c48156Muq = new C48156Muq();
                c48156Muq.A04 = str5;
                c48156Muq.A02 = strA11;
                c48156Muq.A00 = strBGI;
                c48156Muq.A03 = str;
                c48156Muq.A05 = false;
                c48156Muq.A01 = "unread_count_loader";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                FacebookCredentials facebookCredentials = ((AuthenticationResultImpl) ((AuthenticationResult) AbstractC44813L6s.A0X(c49507Npg, null, c1ukA0W, this, c48156Muq))).A00;
                str3 = facebookCredentials.A06;
                A13();
                z5 = z4;
            } else {
                C0M4 c0m4 = this.A0d;
                if (((DeviceBasedLoginSessionPersister) c0m4.get()).A07(str4)) {
                    AuthenticationResultImpl authenticationResultImplA02 = ((DeviceBasedLoginSessionPersister) c0m4.get()).A02(str4);
                    if (authenticationResultImplA02 == null || (facebookCredentials = authenticationResultImplA02.A00) == null) {
                        str3 = null;
                    }
                    A13();
                    z5 = z4;
                }
                str3 = facebookCredentials.A06;
                A13();
                z5 = z4;
            }
        }
        C0M4 c0m42 = this.A0g;
        C48c c48cA0V = C18P.A0V(c0m42);
        C28051Cd c28051Cd = C1YC.A00;
        AbstractC22359AkK.A1Q(c48cA0V, c28051Cd);
        Integer num = (zEquals || zEquals2) ? C0RG.A0j : null;
        boolean zA1X = A1X(str4);
        if (z5 || z2) {
            A1I(c48087MtP, num, null, null, z, zA1X, false);
        } else {
            A1J(c48087MtP, num, z, zA1X);
        }
        this.A06.A01();
        AuthenticationResult authenticationResultA0H = A0H(new C49009New(authenticationResult, this, fbUserSession, str2), c48087MtP);
        AbstractC93754aD.A1G(C18N.A0Q(c0m42), c28051Cd);
        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m42);
        C28051Cd c28051Cd2 = C1YC.A0g;
        if (fbSharedPreferencesA0Q.BRj(c28051Cd2)) {
            AbstractC93754aD.A1G(C18N.A0Q(c0m42), c28051Cd2);
        }
        long jA0D = C18P.A0D(this.A0b);
        C48c c48cA0V2 = C18P.A0V(c0m42);
        c48cA0V2.CkB(C1YC.A0b, jA0D);
        c48cA0V2.commit();
        C2R7 c2r7A0H = ECF.A0H(C18M.A00(933));
        c2r7A0H.A0D("switch_account_param_timestamp", jA0D);
        C35291fi c35291fiA09 = AbstractC44810L6p.A09(this.A0u);
        if (LNF.A00 == null) {
            synchronized (LNF.class) {
                if (LNF.A00 == null) {
                    LNF.A00 = new LNF(c35291fiA09);
                }
            }
        }
        LNF.A00.A03(c2r7A0H);
        AccountSwitchingAuthenticationResult accountSwitchingAuthenticationResult = new AccountSwitchingAuthenticationResult();
        accountSwitchingAuthenticationResult.A01 = str4;
        accountSwitchingAuthenticationResult.A02 = str3;
        accountSwitchingAuthenticationResult.A00 = authenticationResultA0H;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return accountSwitchingAuthenticationResult;
    }

    private AccountSwitchingAuthenticationResult A03(AuthenticationResult authenticationResult, C48087MtP c48087MtP, FbUserSession fbUserSession, String str, boolean z, boolean z2) {
        return A02(authenticationResult, c48087MtP, fbUserSession, str, "", z, z2);
    }

    private AuthenticationResult A04() {
        return (AuthenticationResult) this.A0y.getAndSet(null);
    }

    private AuthenticationResult A05(AuthenticationResult authenticationResult, C48087MtP c48087MtP, String str, boolean z) throws Exception {
        String str2;
        try {
            AuthenticationResultImpl authenticationResultImpl = (AuthenticationResultImpl) authenticationResult;
            String str3 = authenticationResultImpl.A04;
            if (str3 != null) {
                ((C59362mL) this.A0f.get()).A03(str3, __redex_internal_original_name, null, null);
            }
            String str4 = authenticationResultImpl.A03;
            if (!AbstractC29281Ij.A09(str4)) {
                C0M4 c0m4 = this.A0g;
                FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
                C28051Cd c28051Cd = C1YC.A0A;
                if (AbstractC29281Ij.A09(fbSharedPreferencesA0Q.BGI(c28051Cd, null))) {
                    C48c c48cA0V = C18P.A0V(c0m4);
                    c48cA0V.CkF(c28051Cd, str4);
                    c48cA0V.commit();
                }
            }
            C48c c48cA0V2 = C18P.A0V(this.A0g);
            c48cA0V2.Co4(C1YC.A0b);
            c48cA0V2.commit();
            boolean z2 = false;
            if (c48087MtP != null) {
                String str5 = c48087MtP.A00;
                boolean zA1N = AnonymousClass001.A1N("auth_messenger_soap_account_switch".equals(str5) ? 1 : 0);
                boolean zA1N2 = AnonymousClass001.A1N("auth_messenger_page_account_switch".equals(str5) ? 1 : 0);
                if (zA1N || zA1N2) {
                    z2 = true;
                }
            }
            C18N.A1I(C18P.A0V(this.A07.A00), C1YC.A0e, false);
            AnonymousClass497 anonymousClass497 = this.A05;
            anonymousClass497.Ctf(authenticationResultImpl.A00, !z2);
            Integer numA0y = A0y(c48087MtP);
            C24750yX.A0G(numA0y, 0);
            C48c c48cA0A = C273418w.A0A(((AnonymousClass194) anonymousClass497).A04);
            C28051Cd c28051Cd2 = C1YC.A07;
            switch (numA0y.intValue()) {
                case 0:
                    str2 = "FACEBOOK";
                    break;
                case 1:
                    str2 = "HORIZON";
                    break;
                default:
                    str2 = "INSTAGRAM";
                    break;
            }
            c48cA0A.CkF(c28051Cd2, str2);
            c48cA0A.commit();
            anonymousClass497.D13();
            FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
            if (z) {
                A1B();
                return A06(authenticationResult, fbUserSessionA06, str);
            }
            A1D(authenticationResult, c48087MtP, fbUserSessionA06);
            return authenticationResult;
        } catch (Exception e) {
            C18960nH.A0Q(A0z, e, "completeAuthentication error");
            N1A n1aA0O = A0O(this);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            arrayListA0t.add(new LPZ(n1aA0O, AbstractC44811L6q.A0Q(n1aA0O.A03), e));
            arrayListA0t.add(new C45108LPa(n1aA0O, AbstractC44811L6q.A0Q(n1aA0O.A0h), e));
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                try {
                    AbstractC44810L6p.A0g(it).run();
                } catch (Exception e2) {
                    ((NFx) this.A0N.get()).A01(null, e2, C0RG.A15);
                }
            }
            throw e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private AuthenticationResult A06(AuthenticationResult authenticationResult, FbUserSession fbUserSession, String str) throws C46694MLy {
        ImmutableList immutableListBuild;
        WorkCommunity workCommunity;
        FbInjector.A00();
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        try {
            C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C45865LlU.class, null, "WorkCommunityPeekQuery", null, "fbandroid", null, -838422335, 0, 4230452226L, 4230452226L, false, true));
            c84793wtA0F.A00 = C1CL.A02(fbUserSession);
            AbstractC93734aB.A1N(c84793wtA0F, 338399944209237L);
            C45865LlU c45865LlU = (C45865LlU) ((AbstractC1519679d) ((GraphQLResult) c1obA02.A03(c84793wtA0F).get())).A03;
            C47650Mlv c47650Mlv = this.A0J;
            boolean booleanValue = c45865LlU.A0w().getBooleanValue(-220546204);
            if (booleanValue) {
                if (c45865LlU.A0w() != null && c45865LlU.A0w().A0w() != null && ((C45514LfC) c45865LlU.A0w().A0w().A0L(1282260843, C45514LfC.class, 716356992)) != null) {
                    ((C45514LfC) c45865LlU.A0w().A0w().A0L(1282260843, C45514LfC.class, 716356992)).A0t(116076);
                }
                if (c45865LlU.A0w() != null && c45865LlU.A0w().A0w() != null) {
                    c45865LlU.A0w().A0w().A0t(3373707);
                    c45865LlU.A0w().A0w().A0t(3355);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                immutableListBuild = null;
            } else {
                ImmutableList.Builder builder = ImmutableList.builder();
                C4GG c4ggA0h = AbstractC93754aD.A0h(c45865LlU.A0w(), C45863LlS.class, -552376486, -189377375);
                while (c4ggA0h.hasNext()) {
                    C45863LlS c45863LlS = (C45863LlS) c4ggA0h.next();
                    if (c45863LlS.A0w() != null) {
                        String strA0n = ((C45516LfE) c45863LlS.A0w().A0L(3327403, C45516LfE.class, -1428939582)) != null ? ((C45516LfE) c45863LlS.A0w().A0L(3327403, C45516LfE.class, -1428939582)).A0n() : null;
                        String strA0l = c45863LlS.A0w().A0l();
                        String strA0t = c45863LlS.A0w().A0t(40011583);
                        String strA0t2 = c45863LlS.A0t(96619420);
                        WorkCommunity workCommunity2 = new WorkCommunity();
                        workCommunity2.A03 = strA0l;
                        workCommunity2.A00 = strA0t;
                        workCommunity2.A02 = strA0n;
                        workCommunity2.A01 = strA0t2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builder.add((Object) workCommunity2);
                    }
                }
                immutableListBuild = builder.build();
            }
            ((InterfaceC17960lN) c47650Mlv.A00.get()).now();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (booleanValue) {
                A1D(authenticationResult, null, fbUserSession);
                return authenticationResult;
            }
            if (immutableListBuild == null || immutableListBuild.isEmpty()) {
                A2P("SwitchToWorkAccountFailed", false);
                EnumC37701k2 enumC37701k2 = EnumC37701k2.WORK_AUTH_FAILED;
                C46694MLy c46694MLy = new C46694MLy();
                c46694MLy.mErrorCode = enumC37701k2;
                c46694MLy.mBundle = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                throw c46694MLy;
            }
            if (str != null) {
                C4GG it = immutableListBuild.iterator();
                while (it.hasNext()) {
                    workCommunity = (WorkCommunity) it.next();
                    if (str.equalsIgnoreCase(workCommunity.A01)) {
                    }
                }
                A2P("SwitchToWorkAccountFailed", false);
                EnumC37701k2 enumC37701k22 = EnumC37701k2.WORK_AUTH_FAILED;
                C46694MLy c46694MLy2 = new C46694MLy();
                c46694MLy2.mErrorCode = enumC37701k22;
                c46694MLy2.mBundle = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                throw c46694MLy2;
            }
            if (immutableListBuild.size() != 1) {
                A2P("SwitchToWorkAccountFailed", false);
                Bundle bundleA0G = C18N.A0G();
                FacebookCredentials facebookCredentials = ((AuthenticationResultImpl) authenticationResult).A00;
                bundleA0G.putString("username", facebookCredentials.A08);
                bundleA0G.putString("token", facebookCredentials.A06);
                bundleA0G.putParcelableArrayList("work_communities_param", AnonymousClass001.A0v(immutableListBuild));
                EnumC37701k2 enumC37701k23 = EnumC37701k2.WORK_AUTH_COMMUNITY_ID_REQUIRED;
                C46694MLy c46694MLy3 = new C46694MLy();
                c46694MLy3.mErrorCode = enumC37701k23;
                c46694MLy3.mBundle = bundleA0G;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                throw c46694MLy3;
            }
            workCommunity = (WorkCommunity) immutableListBuild.get(0);
            String str2 = workCommunity.A03;
            String str3 = workCommunity.A00;
            String str4 = ((AuthenticationResultImpl) authenticationResult).A00.A06;
            WorkUserSwitchCredentials workUserSwitchCredentials = new WorkUserSwitchCredentials();
            workUserSwitchCredentials.A02 = str2;
            workUserSwitchCredentials.A01 = str3;
            workUserSwitchCredentials.A00 = str4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return A0B(workUserSwitchCredentials);
        } catch (Exception e) {
            C18960nH.A0Q(A0z, e, "workCommunityPeekResult error");
            EnumC37701k2 enumC37701k24 = EnumC37701k2.CONNECTION_FAILURE;
            C46694MLy c46694MLy4 = new C46694MLy();
            c46694MLy4.mErrorCode = enumC37701k24;
            c46694MLy4.mBundle = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            throw c46694MLy4;
        }
    }

    private AuthenticationResult A07(CloudBasedLoginCredentials cloudBasedLoginCredentials, String str, String str2) {
        if (str == null) {
            str = "logged_in_account_switcher";
        }
        return new Nf3(cloudBasedLoginCredentials, this, str, str2).call();
    }

    private AuthenticationResult A08(CloudBasedLoginCredentials cloudBasedLoginCredentials, String str, String str2) {
        A18();
        AuthenticationResult authenticationResultA07 = A07(cloudBasedLoginCredentials, str, str2);
        A1L(C18N.A0g());
        return authenticationResultA07;
    }

    private AuthenticationResult A09(DeviceBasedLoginCredentials deviceBasedLoginCredentials, FbUserSession fbUserSession, String str, String str2) {
        AuthenticationResult authenticationResultA0A;
        A18();
        C0M4 c0m4 = this.A0d;
        DeviceBasedLoginSessionPersister deviceBasedLoginSessionPersister = (DeviceBasedLoginSessionPersister) c0m4.get();
        String str3 = deviceBasedLoginCredentials.A01;
        boolean z = false;
        if (!deviceBasedLoginSessionPersister.A06(str3) || (authenticationResultA0A = ((DeviceBasedLoginSessionPersister) c0m4.get()).A02(str3)) == null) {
            authenticationResultA0A = A0A(deviceBasedLoginCredentials, str, str2);
        } else {
            z = true;
        }
        A1L(Boolean.valueOf(z));
        if (z) {
            NFx nFx = (NFx) this.A0N.get();
            C24750yX.A0G(fbUserSession, 0);
            NFx.A00(fbUserSession, nFx, C0RG.A03, str3, null);
        }
        return authenticationResultA0A;
    }

    private AuthenticationResult A0A(DeviceBasedLoginCredentials deviceBasedLoginCredentials, String str, String str2) {
        if (str == null) {
            str = "logged_in_account_switcher";
        }
        return new C49016Nf4(deviceBasedLoginCredentials, this, str, str2).call();
    }

    private AuthenticationResult A0B(WorkUserSwitchCredentials workUserSwitchCredentials) {
        return A0D(new C48999Nem(workUserSwitchCredentials, this));
    }

    private AuthenticationResult A0C(InterfaceCallableC50861Ofk interfaceCallableC50861Ofk) {
        return A0I(interfaceCallableC50861Ofk, null, false);
    }

    private AuthenticationResult A0D(InterfaceCallableC50861Ofk interfaceCallableC50861Ofk) {
        return A0K(interfaceCallableC50861Ofk, null);
    }

    public static /* synthetic */ AuthenticationResult A0E(InterfaceCallableC50861Ofk interfaceCallableC50861Ofk, NjO njO) {
        return njO.A0C(interfaceCallableC50861Ofk);
    }

    public static /* synthetic */ AuthenticationResult A0F(InterfaceCallableC50861Ofk interfaceCallableC50861Ofk, NjO njO) {
        return njO.A0I(interfaceCallableC50861Ofk, null, true);
    }

    public static /* synthetic */ AuthenticationResult A0G(InterfaceCallableC50861Ofk interfaceCallableC50861Ofk, NjO njO, String str) {
        return njO.A0J(interfaceCallableC50861Ofk, str);
    }

    private AuthenticationResult A0H(InterfaceCallableC50861Ofk interfaceCallableC50861Ofk, C48087MtP c48087MtP) {
        return A0I(interfaceCallableC50861Ofk, c48087MtP, false);
    }

    private AuthenticationResult A0I(InterfaceCallableC50861Ofk interfaceCallableC50861Ofk, C48087MtP c48087MtP, boolean z) {
        if (this.A05.Ax1() != ViewerContext.A01 && !z && !C1XO.A00() && !A1T()) {
            A1G(new C48087MtP("auth_logout"));
            C18N.A0I(this.A0e).DBI("LogoutDidNotComplete", "Trying to login, but logout did not complete.");
        }
        N1A n1aA0O = A0O(this);
        Iterator itA0x = AbstractC44810L6p.A0x(new LPW(n1aA0O, AbstractC44811L6q.A0Q(n1aA0O.A03)), AnonymousClass001.A0t());
        while (itA0x.hasNext()) {
            try {
                AbstractC44810L6p.A0g(itA0x).run();
            } catch (Exception unused) {
            }
        }
        AuthenticationResult authenticationResult = (AuthenticationResult) interfaceCallableC50861Ofk.call();
        return !z ? A05(authenticationResult, c48087MtP, null, false) : authenticationResult;
    }

    private AuthenticationResult A0J(InterfaceCallableC50861Ofk interfaceCallableC50861Ofk, String str) {
        return A0K(interfaceCallableC50861Ofk, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private AuthenticationResult A0K(InterfaceCallableC50861Ofk interfaceCallableC50861Ofk, String str) {
        boolean z;
        if (C18N.A1X(C1CO.A08(), 2342158392220460757L)) {
            z = this.A05.Ax1() != ViewerContext.A01;
        }
        if (this.A05.Ax1() != ViewerContext.A01 && !z && !C1XO.A00() && !A1T()) {
            A1G(new C48087MtP("auth_logout"));
            C18N.A0I(this.A0e).DBI("LogoutDidNotComplete", "Trying to login, but logout did not complete.");
        }
        N1A n1aA0O = A0O(this);
        Iterator itA0x = AbstractC44810L6p.A0x(new LPW(n1aA0O, AbstractC44811L6q.A0Q(n1aA0O.A03)), AnonymousClass001.A0t());
        while (itA0x.hasNext()) {
            try {
                AbstractC44810L6p.A0g(itA0x).run();
            } catch (Exception unused) {
            }
        }
        AuthenticationResult authenticationResult = (AuthenticationResult) interfaceCallableC50861Ofk.call();
        if (z) {
            A1O(false, C0RG.A04);
        }
        return A05(authenticationResult, null, str, true);
    }

    /* renamed from: A0M */
    public AuthenticationResult A2A(String str) {
        return new C49015Nf2(this, str, "sso_switch_account").call();
    }

    public AuthenticationResult A0N(String str) {
        ListenableFuture listenableFutureA0w = A0w(str);
        boolean zIsDone = listenableFutureA0w.isDone();
        AuthenticationResult authenticationResult = (AuthenticationResult) listenableFutureA0w.get();
        if (!zIsDone) {
            A15();
        }
        return authenticationResult;
    }

    public static N1A A0O(NjO njO) {
        return (N1A) njO.A02.get();
    }

    public static final NjO A0Q() {
        return new NjO();
    }

    private ListenableFuture A0w(String str) {
        A19();
        ListenableFuture listenableFuture = (ListenableFuture) this.A0x.get();
        AuthenticationResult authenticationResultA04 = A04();
        if (authenticationResultA04 != null) {
            A15();
            return new C1FJ(authenticationResultA04);
        }
        if (listenableFuture != null) {
            return listenableFuture;
        }
        OHQ ohq = new OHQ(str, this, 2);
        C1E5 c1e5 = C1E5.A01;
        RunnableFutureC475227d runnableFutureC475227d = new RunnableFutureC475227d(ohq);
        c1e5.execute(runnableFutureC475227d);
        return runnableFutureC475227d;
    }

    private ListenableFuture A0x(String str, String str2, String str3, String str4, boolean z) {
        return ((AnonymousClass469) this.A0i.get()).submit(new OHF(this, CallerContext.A09(getClass(), str), str2, str3, str4, z));
    }

    public static Integer A0y(C48087MtP c48087MtP) {
        if (c48087MtP != null) {
            String strA00 = C18M.A00(161);
            String str = c48087MtP.A00;
            if (strA00.equals(str)) {
                return C0RG.A01;
            }
            if (C18M.A00(162).equals(str)) {
                return C0RG.A0C;
            }
        }
        return C0RG.A00;
    }

    private Integer A0z(String str) {
        if (str == null) {
            return null;
        }
        try {
            if (str.equals("FACEWEB_NONSPECIFIC")) {
                return C0RG.A00;
            }
            if (str.equals("ACCOUNT_REMOVED")) {
                return C0RG.A01;
            }
            if (str.equals("USER_INITIATED")) {
                return C0RG.A0C;
            }
            if (str.equals("USER_INITIATED_LIAS")) {
                return C0RG.A0N;
            }
            if (str.equals("PTU_SWITCH_LIAS")) {
                return C0RG.A0Y;
            }
            if (str.equals("USER_INITIATED_PROFILE_SWITCHING")) {
                return C0RG.A0j;
            }
            if (str.equals("USER_INITIATED_PROFILE_SWITCHING_SKIP_DATA_CLEANING")) {
                return C0RG.A0u;
            }
            if (str.equals("FORCED_ERROR_INVALID_SESSION")) {
                return C0RG.A15;
            }
            if (str.equals("FORCED_FACEWEB_AUTHENTICATION_FAILED")) {
                return C0RG.A1G;
            }
            if (str.equals("FORCED_FACEWEB_COMPONENTS_STORE_ERROR")) {
                return C0RG.A1O;
            }
            if (str.equals("FORCED_SYNC_ADAPTER_SERVICE_SESSION_ERROR")) {
                return C0RG.A02;
            }
            if (str.equals("WORK_DBL_MULTI_ACCOUNT_SWITCH")) {
                return C0RG.A03;
            }
            if (str.equals("BEFORE_AUTH_COMPLETE")) {
                return C0RG.A04;
            }
            throw AnonymousClass001.A0L(str);
        } catch (IllegalArgumentException unused) {
            C18N.A0I(this.A0e).DBI("LogoutReasonNotRecognised", AbstractC10760Rg.A0Z("Logout reason not recognised:", str));
            return null;
        }
    }

    private void A13() {
        N1A n1aA0O = A0O(this);
        Iterator itA0x = AbstractC44810L6p.A0x(new LPK(n1aA0O, AbstractC44811L6q.A0Q(n1aA0O.A03)), AnonymousClass001.A0t());
        while (itA0x.hasNext()) {
            try {
                AbstractC44810L6p.A0g(itA0x).run();
            } catch (Exception unused) {
            }
        }
    }

    private void A14() {
        N1A n1aA0O = A0O(this);
        Iterator itA0x = AbstractC44810L6p.A0x(new LPS(n1aA0O, AbstractC44811L6q.A0Q(n1aA0O.A03)), AnonymousClass001.A0t());
        while (itA0x.hasNext()) {
            try {
                AbstractC44810L6p.A0g(itA0x).run();
            } catch (Exception unused) {
            }
        }
    }

    private void A15() {
        N1A n1aA0O = A0O(this);
        Iterator itA0x = AbstractC44810L6p.A0x(new LPI(n1aA0O, AbstractC44811L6q.A0Q(n1aA0O.A03)), AnonymousClass001.A0t());
        while (itA0x.hasNext()) {
            try {
                AbstractC44810L6p.A0g(itA0x).run();
            } catch (Exception unused) {
            }
        }
    }

    private void A16() {
        N1A n1aA0O = A0O(this);
        Iterator itA0x = AbstractC44810L6p.A0x(new LPJ(n1aA0O, AbstractC44811L6q.A0Q(n1aA0O.A03)), AnonymousClass001.A0t());
        while (itA0x.hasNext()) {
            try {
                AbstractC44810L6p.A0g(itA0x).run();
            } catch (Exception unused) {
            }
        }
    }

    private void A17() {
        N1A n1aA0O = A0O(this);
        Iterator itA0x = AbstractC44810L6p.A0x(new LPL(n1aA0O, AbstractC44811L6q.A0Q(n1aA0O.A03)), AnonymousClass001.A0t());
        while (itA0x.hasNext()) {
            try {
                AbstractC44810L6p.A0g(itA0x).run();
            } catch (Exception unused) {
            }
        }
    }

    private void A18() {
        N1A n1aA0O = A0O(this);
        Iterator itA0x = AbstractC44810L6p.A0x(new LPD(n1aA0O, AbstractC44811L6q.A0Q(n1aA0O.A03)), AnonymousClass001.A0t());
        while (itA0x.hasNext()) {
            try {
                AbstractC44810L6p.A0g(itA0x).run();
            } catch (Exception unused) {
            }
        }
    }

    private void A19() {
        N1A n1aA0O = A0O(this);
        Iterator itA0x = AbstractC44810L6p.A0x(new LPE(n1aA0O, AbstractC44811L6q.A0Q(n1aA0O.A03)), AnonymousClass001.A0t());
        while (itA0x.hasNext()) {
            try {
                AbstractC44810L6p.A0g(itA0x).run();
            } catch (Exception unused) {
            }
        }
    }

    private void A1A() {
        if (A1P()) {
            AbstractC272018e.A05(66263);
            AbstractC44810L6p.A1K((InterfaceC88924Cq) ECI.A0u(131091), 36323938588447711L);
        }
    }

    public static void A1B() {
        C1C7.A08();
    }

    public static /* synthetic */ void A1C(C48241Mxi c48241Mxi, C48411N3u c48411N3u) {
        c48411N3u.A01();
        c48241Mxi.A00("clear_privacy_data_done");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A1D(AuthenticationResult authenticationResult, C48087MtP c48087MtP, FbUserSession fbUserSession) {
        boolean z;
        if (this.A0v.A00.Ac4(18311940958936107L)) {
            A1E(authenticationResult, c48087MtP, fbUserSession);
        }
        ArrayList arrayListA01 = A0O(this).A01(authenticationResult, c48087MtP);
        if (c48087MtP != null) {
            z = c48087MtP.A03;
        }
        Iterator it = arrayListA01.iterator();
        while (it.hasNext()) {
            Runnable runnableA0g = AbstractC44810L6p.A0g(it);
            if (z) {
                try {
                    c48087MtP.A01.add(((ExecutorService) this.A0r.get()).submit(runnableA0g));
                } catch (Exception e) {
                    ((NFx) this.A0N.get()).A01(null, e, C0RG.A1O);
                }
            } else {
                runnableA0g.run();
            }
        }
        if (!z) {
            ((C467123s) this.A0P.get()).A00("login_complete");
            return;
        }
        final List list = c48087MtP.A01;
        final ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayListA0t.add(QA0.A00((Future) it2.next()));
        }
        C1E6.A04(arrayListA0t).A00(new Runnable() { // from class: X.OCv
            public static final String __redex_internal_original_name = "AuthOperations$$ExternalSyntheticLambda3";

            @Override // java.lang.Runnable
            public final void run() {
                this.A00.A2Q(list, arrayListA0t);
            }
        }, C18N.A14(this.A0r));
    }

    private void A1E(AuthenticationResult authenticationResult, C48087MtP c48087MtP, FbUserSession fbUserSession) {
        if (A1V(c48087MtP)) {
            AuthenticationResultImpl authenticationResultImpl = (AuthenticationResultImpl) authenticationResult;
            ((C48367N0k) this.A0c.get()).A00(fbUserSession, authenticationResultImpl.A05, authenticationResultImpl.A04, "account_switch_dbl_local_auth_opt_in", true);
        }
    }

    private void A1G(C48087MtP c48087MtP) {
        A2N(c48087MtP, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A1H(final C48087MtP c48087MtP, Integer num, String str, String str2, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        String str3;
        QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(this.A0o);
        A1A();
        final boolean zA1X = AbstractC93744aC.A1X(C0RG.A04, num);
        C62982t8.A05 = true;
        quickPerformanceLoggerA0W.markerStart(9699329);
        try {
            final C48411N3u c48411N3u = (C48411N3u) AbstractC272018e.A05(131492);
            if (C0RG.A0j != num) {
                z4 = C0RG.A0u == num;
            }
            AnonymousClass497 anonymousClass497 = this.A05;
            ((AnonymousClass194) anonymousClass497).A0I = true;
            boolean z6 = z4;
            InterfaceC76673fl interfaceC76673fl = c48411N3u.A0C;
            C28961Hb c28961HbA00 = C28961Hb.A00(AbstractC272018e.A0C(interfaceC76673fl, 303), C272118f.A02(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH));
            C0M4 c0m4 = c48411N3u.A07;
            ((C48241Mxi) c0m4.get()).A00("before_logout_start");
            C0M4 c0m42 = c48411N3u.A09;
            C18N.A0V(c0m42).markerStart(9699330);
            try {
                final N1A n1a = (N1A) c48411N3u.A03.get();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                final AtomicInteger atomicInteger = new AtomicInteger(1);
                Class clsA0Q = AbstractC44811L6q.A0Q(n1a.A03);
                C0M4 c0m43 = n1a.A0u;
                arrayListA0t.add(new C45138LQe(n1a, c48087MtP, C18N.A0W(c0m43), clsA0Q, atomicInteger, z6));
                arrayListA0t.add(new C45109LPb(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A02), atomicInteger));
                arrayListA0t.add(new C45110LPc(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0F), atomicInteger));
                arrayListA0t.add(new C45111LPd(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0W), atomicInteger));
                arrayListA0t.add(new C45112LPe(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0X), atomicInteger));
                arrayListA0t.add(new EUP(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0A), atomicInteger));
                arrayListA0t.add(new C45113LPf(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0B), atomicInteger));
                arrayListA0t.add(new C45114LPg(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0z), atomicInteger));
                arrayListA0t.add(new C45115LPh(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0e), atomicInteger));
                arrayListA0t.add(new C45116LPi(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0j), atomicInteger));
                arrayListA0t.add(new C45117LPj(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0C), atomicInteger));
                arrayListA0t.add(new C45118LPk(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0D), atomicInteger));
                arrayListA0t.add(new C45119LPl(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0g), atomicInteger));
                arrayListA0t.add(new C45120LPm(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0h), atomicInteger));
                arrayListA0t.add(new C45121LPn(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0o), atomicInteger));
                final Class clsA0Q2 = AbstractC44811L6q.A0Q(n1a.A0f);
                final QuickPerformanceLogger quickPerformanceLoggerA0W2 = C18N.A0W(c0m43);
                arrayListA0t.add(new OGL(quickPerformanceLoggerA0W2, clsA0Q2, atomicInteger) { // from class: X.30R
                    public static final String __redex_internal_original_name = "CollectiveAuthOperationListenerImpl$61";

                    /* JADX WARN: Removed duplicated region for block: B:100:0x0236 A[Catch: all -> 0x07fc, TRY_LEAVE, TryCatch #16 {all -> 0x07fc, blocks: (B:93:0x01f8, B:95:0x01fe, B:97:0x022d, B:209:0x05dd, B:210:0x05e0, B:98:0x0230, B:100:0x0236, B:102:0x0253, B:103:0x0256, B:105:0x025c, B:109:0x02f7, B:110:0x02fa, B:112:0x0300, B:114:0x0340, B:115:0x0343, B:117:0x0349, B:119:0x037d, B:120:0x0380, B:122:0x0386, B:124:0x03af, B:125:0x03b2, B:127:0x03b8, B:129:0x03c9, B:130:0x03cc, B:132:0x03d2, B:134:0x03f8, B:135:0x03fb, B:137:0x0401, B:143:0x042f, B:144:0x0432, B:146:0x0438, B:151:0x046f, B:152:0x0472, B:154:0x0478, B:156:0x048f, B:157:0x0492, B:159:0x0498, B:161:0x04af, B:162:0x04b2, B:164:0x04b8, B:166:0x04fd, B:167:0x0500, B:169:0x0506, B:171:0x0524, B:172:0x0527, B:174:0x052d, B:178:0x0560, B:179:0x0563, B:181:0x0569, B:199:0x05cb, B:96:0x0206, B:207:0x05db, B:101:0x023e, B:106:0x0264, B:108:0x02ea, B:113:0x0308, B:118:0x0351, B:123:0x038e, B:128:0x03c0, B:133:0x03da, B:138:0x0409, B:142:0x0429, B:204:0x05d3, B:205:0x05d9, B:147:0x0440, B:149:0x045f, B:150:0x046c, B:155:0x0480, B:160:0x04a0, B:165:0x04c0, B:170:0x050e, B:175:0x0535, B:177:0x0543, B:182:0x0571, B:183:0x0573, B:198:0x05ca), top: B:327:0x01f8, outer: #1, inners: #15 }] */
                    /* JADX WARN: Removed duplicated region for block: B:105:0x025c A[Catch: all -> 0x07fc, TRY_LEAVE, TryCatch #16 {all -> 0x07fc, blocks: (B:93:0x01f8, B:95:0x01fe, B:97:0x022d, B:209:0x05dd, B:210:0x05e0, B:98:0x0230, B:100:0x0236, B:102:0x0253, B:103:0x0256, B:105:0x025c, B:109:0x02f7, B:110:0x02fa, B:112:0x0300, B:114:0x0340, B:115:0x0343, B:117:0x0349, B:119:0x037d, B:120:0x0380, B:122:0x0386, B:124:0x03af, B:125:0x03b2, B:127:0x03b8, B:129:0x03c9, B:130:0x03cc, B:132:0x03d2, B:134:0x03f8, B:135:0x03fb, B:137:0x0401, B:143:0x042f, B:144:0x0432, B:146:0x0438, B:151:0x046f, B:152:0x0472, B:154:0x0478, B:156:0x048f, B:157:0x0492, B:159:0x0498, B:161:0x04af, B:162:0x04b2, B:164:0x04b8, B:166:0x04fd, B:167:0x0500, B:169:0x0506, B:171:0x0524, B:172:0x0527, B:174:0x052d, B:178:0x0560, B:179:0x0563, B:181:0x0569, B:199:0x05cb, B:96:0x0206, B:207:0x05db, B:101:0x023e, B:106:0x0264, B:108:0x02ea, B:113:0x0308, B:118:0x0351, B:123:0x038e, B:128:0x03c0, B:133:0x03da, B:138:0x0409, B:142:0x0429, B:204:0x05d3, B:205:0x05d9, B:147:0x0440, B:149:0x045f, B:150:0x046c, B:155:0x0480, B:160:0x04a0, B:165:0x04c0, B:170:0x050e, B:175:0x0535, B:177:0x0543, B:182:0x0571, B:183:0x0573, B:198:0x05ca), top: B:327:0x01f8, outer: #1, inners: #15 }] */
                    /* JADX WARN: Removed duplicated region for block: B:112:0x0300 A[Catch: all -> 0x07fc, TRY_LEAVE, TryCatch #16 {all -> 0x07fc, blocks: (B:93:0x01f8, B:95:0x01fe, B:97:0x022d, B:209:0x05dd, B:210:0x05e0, B:98:0x0230, B:100:0x0236, B:102:0x0253, B:103:0x0256, B:105:0x025c, B:109:0x02f7, B:110:0x02fa, B:112:0x0300, B:114:0x0340, B:115:0x0343, B:117:0x0349, B:119:0x037d, B:120:0x0380, B:122:0x0386, B:124:0x03af, B:125:0x03b2, B:127:0x03b8, B:129:0x03c9, B:130:0x03cc, B:132:0x03d2, B:134:0x03f8, B:135:0x03fb, B:137:0x0401, B:143:0x042f, B:144:0x0432, B:146:0x0438, B:151:0x046f, B:152:0x0472, B:154:0x0478, B:156:0x048f, B:157:0x0492, B:159:0x0498, B:161:0x04af, B:162:0x04b2, B:164:0x04b8, B:166:0x04fd, B:167:0x0500, B:169:0x0506, B:171:0x0524, B:172:0x0527, B:174:0x052d, B:178:0x0560, B:179:0x0563, B:181:0x0569, B:199:0x05cb, B:96:0x0206, B:207:0x05db, B:101:0x023e, B:106:0x0264, B:108:0x02ea, B:113:0x0308, B:118:0x0351, B:123:0x038e, B:128:0x03c0, B:133:0x03da, B:138:0x0409, B:142:0x0429, B:204:0x05d3, B:205:0x05d9, B:147:0x0440, B:149:0x045f, B:150:0x046c, B:155:0x0480, B:160:0x04a0, B:165:0x04c0, B:170:0x050e, B:175:0x0535, B:177:0x0543, B:182:0x0571, B:183:0x0573, B:198:0x05ca), top: B:327:0x01f8, outer: #1, inners: #15 }] */
                    /* JADX WARN: Removed duplicated region for block: B:117:0x0349 A[Catch: all -> 0x07fc, TRY_LEAVE, TryCatch #16 {all -> 0x07fc, blocks: (B:93:0x01f8, B:95:0x01fe, B:97:0x022d, B:209:0x05dd, B:210:0x05e0, B:98:0x0230, B:100:0x0236, B:102:0x0253, B:103:0x0256, B:105:0x025c, B:109:0x02f7, B:110:0x02fa, B:112:0x0300, B:114:0x0340, B:115:0x0343, B:117:0x0349, B:119:0x037d, B:120:0x0380, B:122:0x0386, B:124:0x03af, B:125:0x03b2, B:127:0x03b8, B:129:0x03c9, B:130:0x03cc, B:132:0x03d2, B:134:0x03f8, B:135:0x03fb, B:137:0x0401, B:143:0x042f, B:144:0x0432, B:146:0x0438, B:151:0x046f, B:152:0x0472, B:154:0x0478, B:156:0x048f, B:157:0x0492, B:159:0x0498, B:161:0x04af, B:162:0x04b2, B:164:0x04b8, B:166:0x04fd, B:167:0x0500, B:169:0x0506, B:171:0x0524, B:172:0x0527, B:174:0x052d, B:178:0x0560, B:179:0x0563, B:181:0x0569, B:199:0x05cb, B:96:0x0206, B:207:0x05db, B:101:0x023e, B:106:0x0264, B:108:0x02ea, B:113:0x0308, B:118:0x0351, B:123:0x038e, B:128:0x03c0, B:133:0x03da, B:138:0x0409, B:142:0x0429, B:204:0x05d3, B:205:0x05d9, B:147:0x0440, B:149:0x045f, B:150:0x046c, B:155:0x0480, B:160:0x04a0, B:165:0x04c0, B:170:0x050e, B:175:0x0535, B:177:0x0543, B:182:0x0571, B:183:0x0573, B:198:0x05ca), top: B:327:0x01f8, outer: #1, inners: #15 }] */
                    /* JADX WARN: Removed duplicated region for block: B:122:0x0386 A[Catch: all -> 0x07fc, TRY_LEAVE, TryCatch #16 {all -> 0x07fc, blocks: (B:93:0x01f8, B:95:0x01fe, B:97:0x022d, B:209:0x05dd, B:210:0x05e0, B:98:0x0230, B:100:0x0236, B:102:0x0253, B:103:0x0256, B:105:0x025c, B:109:0x02f7, B:110:0x02fa, B:112:0x0300, B:114:0x0340, B:115:0x0343, B:117:0x0349, B:119:0x037d, B:120:0x0380, B:122:0x0386, B:124:0x03af, B:125:0x03b2, B:127:0x03b8, B:129:0x03c9, B:130:0x03cc, B:132:0x03d2, B:134:0x03f8, B:135:0x03fb, B:137:0x0401, B:143:0x042f, B:144:0x0432, B:146:0x0438, B:151:0x046f, B:152:0x0472, B:154:0x0478, B:156:0x048f, B:157:0x0492, B:159:0x0498, B:161:0x04af, B:162:0x04b2, B:164:0x04b8, B:166:0x04fd, B:167:0x0500, B:169:0x0506, B:171:0x0524, B:172:0x0527, B:174:0x052d, B:178:0x0560, B:179:0x0563, B:181:0x0569, B:199:0x05cb, B:96:0x0206, B:207:0x05db, B:101:0x023e, B:106:0x0264, B:108:0x02ea, B:113:0x0308, B:118:0x0351, B:123:0x038e, B:128:0x03c0, B:133:0x03da, B:138:0x0409, B:142:0x0429, B:204:0x05d3, B:205:0x05d9, B:147:0x0440, B:149:0x045f, B:150:0x046c, B:155:0x0480, B:160:0x04a0, B:165:0x04c0, B:170:0x050e, B:175:0x0535, B:177:0x0543, B:182:0x0571, B:183:0x0573, B:198:0x05ca), top: B:327:0x01f8, outer: #1, inners: #15 }] */
                    /* JADX WARN: Removed duplicated region for block: B:127:0x03b8 A[Catch: all -> 0x07fc, TRY_LEAVE, TryCatch #16 {all -> 0x07fc, blocks: (B:93:0x01f8, B:95:0x01fe, B:97:0x022d, B:209:0x05dd, B:210:0x05e0, B:98:0x0230, B:100:0x0236, B:102:0x0253, B:103:0x0256, B:105:0x025c, B:109:0x02f7, B:110:0x02fa, B:112:0x0300, B:114:0x0340, B:115:0x0343, B:117:0x0349, B:119:0x037d, B:120:0x0380, B:122:0x0386, B:124:0x03af, B:125:0x03b2, B:127:0x03b8, B:129:0x03c9, B:130:0x03cc, B:132:0x03d2, B:134:0x03f8, B:135:0x03fb, B:137:0x0401, B:143:0x042f, B:144:0x0432, B:146:0x0438, B:151:0x046f, B:152:0x0472, B:154:0x0478, B:156:0x048f, B:157:0x0492, B:159:0x0498, B:161:0x04af, B:162:0x04b2, B:164:0x04b8, B:166:0x04fd, B:167:0x0500, B:169:0x0506, B:171:0x0524, B:172:0x0527, B:174:0x052d, B:178:0x0560, B:179:0x0563, B:181:0x0569, B:199:0x05cb, B:96:0x0206, B:207:0x05db, B:101:0x023e, B:106:0x0264, B:108:0x02ea, B:113:0x0308, B:118:0x0351, B:123:0x038e, B:128:0x03c0, B:133:0x03da, B:138:0x0409, B:142:0x0429, B:204:0x05d3, B:205:0x05d9, B:147:0x0440, B:149:0x045f, B:150:0x046c, B:155:0x0480, B:160:0x04a0, B:165:0x04c0, B:170:0x050e, B:175:0x0535, B:177:0x0543, B:182:0x0571, B:183:0x0573, B:198:0x05ca), top: B:327:0x01f8, outer: #1, inners: #15 }] */
                    /* JADX WARN: Removed duplicated region for block: B:132:0x03d2 A[Catch: all -> 0x07fc, TRY_LEAVE, TryCatch #16 {all -> 0x07fc, blocks: (B:93:0x01f8, B:95:0x01fe, B:97:0x022d, B:209:0x05dd, B:210:0x05e0, B:98:0x0230, B:100:0x0236, B:102:0x0253, B:103:0x0256, B:105:0x025c, B:109:0x02f7, B:110:0x02fa, B:112:0x0300, B:114:0x0340, B:115:0x0343, B:117:0x0349, B:119:0x037d, B:120:0x0380, B:122:0x0386, B:124:0x03af, B:125:0x03b2, B:127:0x03b8, B:129:0x03c9, B:130:0x03cc, B:132:0x03d2, B:134:0x03f8, B:135:0x03fb, B:137:0x0401, B:143:0x042f, B:144:0x0432, B:146:0x0438, B:151:0x046f, B:152:0x0472, B:154:0x0478, B:156:0x048f, B:157:0x0492, B:159:0x0498, B:161:0x04af, B:162:0x04b2, B:164:0x04b8, B:166:0x04fd, B:167:0x0500, B:169:0x0506, B:171:0x0524, B:172:0x0527, B:174:0x052d, B:178:0x0560, B:179:0x0563, B:181:0x0569, B:199:0x05cb, B:96:0x0206, B:207:0x05db, B:101:0x023e, B:106:0x0264, B:108:0x02ea, B:113:0x0308, B:118:0x0351, B:123:0x038e, B:128:0x03c0, B:133:0x03da, B:138:0x0409, B:142:0x0429, B:204:0x05d3, B:205:0x05d9, B:147:0x0440, B:149:0x045f, B:150:0x046c, B:155:0x0480, B:160:0x04a0, B:165:0x04c0, B:170:0x050e, B:175:0x0535, B:177:0x0543, B:182:0x0571, B:183:0x0573, B:198:0x05ca), top: B:327:0x01f8, outer: #1, inners: #15 }] */
                    /* JADX WARN: Removed duplicated region for block: B:137:0x0401 A[Catch: all -> 0x07fc, TRY_LEAVE, TryCatch #16 {all -> 0x07fc, blocks: (B:93:0x01f8, B:95:0x01fe, B:97:0x022d, B:209:0x05dd, B:210:0x05e0, B:98:0x0230, B:100:0x0236, B:102:0x0253, B:103:0x0256, B:105:0x025c, B:109:0x02f7, B:110:0x02fa, B:112:0x0300, B:114:0x0340, B:115:0x0343, B:117:0x0349, B:119:0x037d, B:120:0x0380, B:122:0x0386, B:124:0x03af, B:125:0x03b2, B:127:0x03b8, B:129:0x03c9, B:130:0x03cc, B:132:0x03d2, B:134:0x03f8, B:135:0x03fb, B:137:0x0401, B:143:0x042f, B:144:0x0432, B:146:0x0438, B:151:0x046f, B:152:0x0472, B:154:0x0478, B:156:0x048f, B:157:0x0492, B:159:0x0498, B:161:0x04af, B:162:0x04b2, B:164:0x04b8, B:166:0x04fd, B:167:0x0500, B:169:0x0506, B:171:0x0524, B:172:0x0527, B:174:0x052d, B:178:0x0560, B:179:0x0563, B:181:0x0569, B:199:0x05cb, B:96:0x0206, B:207:0x05db, B:101:0x023e, B:106:0x0264, B:108:0x02ea, B:113:0x0308, B:118:0x0351, B:123:0x038e, B:128:0x03c0, B:133:0x03da, B:138:0x0409, B:142:0x0429, B:204:0x05d3, B:205:0x05d9, B:147:0x0440, B:149:0x045f, B:150:0x046c, B:155:0x0480, B:160:0x04a0, B:165:0x04c0, B:170:0x050e, B:175:0x0535, B:177:0x0543, B:182:0x0571, B:183:0x0573, B:198:0x05ca), top: B:327:0x01f8, outer: #1, inners: #15 }] */
                    /* JADX WARN: Removed duplicated region for block: B:146:0x0438 A[Catch: all -> 0x07fc, TRY_LEAVE, TryCatch #16 {all -> 0x07fc, blocks: (B:93:0x01f8, B:95:0x01fe, B:97:0x022d, B:209:0x05dd, B:210:0x05e0, B:98:0x0230, B:100:0x0236, B:102:0x0253, B:103:0x0256, B:105:0x025c, B:109:0x02f7, B:110:0x02fa, B:112:0x0300, B:114:0x0340, B:115:0x0343, B:117:0x0349, B:119:0x037d, B:120:0x0380, B:122:0x0386, B:124:0x03af, B:125:0x03b2, B:127:0x03b8, B:129:0x03c9, B:130:0x03cc, B:132:0x03d2, B:134:0x03f8, B:135:0x03fb, B:137:0x0401, B:143:0x042f, B:144:0x0432, B:146:0x0438, B:151:0x046f, B:152:0x0472, B:154:0x0478, B:156:0x048f, B:157:0x0492, B:159:0x0498, B:161:0x04af, B:162:0x04b2, B:164:0x04b8, B:166:0x04fd, B:167:0x0500, B:169:0x0506, B:171:0x0524, B:172:0x0527, B:174:0x052d, B:178:0x0560, B:179:0x0563, B:181:0x0569, B:199:0x05cb, B:96:0x0206, B:207:0x05db, B:101:0x023e, B:106:0x0264, B:108:0x02ea, B:113:0x0308, B:118:0x0351, B:123:0x038e, B:128:0x03c0, B:133:0x03da, B:138:0x0409, B:142:0x0429, B:204:0x05d3, B:205:0x05d9, B:147:0x0440, B:149:0x045f, B:150:0x046c, B:155:0x0480, B:160:0x04a0, B:165:0x04c0, B:170:0x050e, B:175:0x0535, B:177:0x0543, B:182:0x0571, B:183:0x0573, B:198:0x05ca), top: B:327:0x01f8, outer: #1, inners: #15 }] */
                    /* JADX WARN: Removed duplicated region for block: B:154:0x0478 A[Catch: all -> 0x07fc, TRY_LEAVE, TryCatch #16 {all -> 0x07fc, blocks: (B:93:0x01f8, B:95:0x01fe, B:97:0x022d, B:209:0x05dd, B:210:0x05e0, B:98:0x0230, B:100:0x0236, B:102:0x0253, B:103:0x0256, B:105:0x025c, B:109:0x02f7, B:110:0x02fa, B:112:0x0300, B:114:0x0340, B:115:0x0343, B:117:0x0349, B:119:0x037d, B:120:0x0380, B:122:0x0386, B:124:0x03af, B:125:0x03b2, B:127:0x03b8, B:129:0x03c9, B:130:0x03cc, B:132:0x03d2, B:134:0x03f8, B:135:0x03fb, B:137:0x0401, B:143:0x042f, B:144:0x0432, B:146:0x0438, B:151:0x046f, B:152:0x0472, B:154:0x0478, B:156:0x048f, B:157:0x0492, B:159:0x0498, B:161:0x04af, B:162:0x04b2, B:164:0x04b8, B:166:0x04fd, B:167:0x0500, B:169:0x0506, B:171:0x0524, B:172:0x0527, B:174:0x052d, B:178:0x0560, B:179:0x0563, B:181:0x0569, B:199:0x05cb, B:96:0x0206, B:207:0x05db, B:101:0x023e, B:106:0x0264, B:108:0x02ea, B:113:0x0308, B:118:0x0351, B:123:0x038e, B:128:0x03c0, B:133:0x03da, B:138:0x0409, B:142:0x0429, B:204:0x05d3, B:205:0x05d9, B:147:0x0440, B:149:0x045f, B:150:0x046c, B:155:0x0480, B:160:0x04a0, B:165:0x04c0, B:170:0x050e, B:175:0x0535, B:177:0x0543, B:182:0x0571, B:183:0x0573, B:198:0x05ca), top: B:327:0x01f8, outer: #1, inners: #15 }] */
                    /* JADX WARN: Removed duplicated region for block: B:159:0x0498 A[Catch: all -> 0x07fc, TRY_LEAVE, TryCatch #16 {all -> 0x07fc, blocks: (B:93:0x01f8, B:95:0x01fe, B:97:0x022d, B:209:0x05dd, B:210:0x05e0, B:98:0x0230, B:100:0x0236, B:102:0x0253, B:103:0x0256, B:105:0x025c, B:109:0x02f7, B:110:0x02fa, B:112:0x0300, B:114:0x0340, B:115:0x0343, B:117:0x0349, B:119:0x037d, B:120:0x0380, B:122:0x0386, B:124:0x03af, B:125:0x03b2, B:127:0x03b8, B:129:0x03c9, B:130:0x03cc, B:132:0x03d2, B:134:0x03f8, B:135:0x03fb, B:137:0x0401, B:143:0x042f, B:144:0x0432, B:146:0x0438, B:151:0x046f, B:152:0x0472, B:154:0x0478, B:156:0x048f, B:157:0x0492, B:159:0x0498, B:161:0x04af, B:162:0x04b2, B:164:0x04b8, B:166:0x04fd, B:167:0x0500, B:169:0x0506, B:171:0x0524, B:172:0x0527, B:174:0x052d, B:178:0x0560, B:179:0x0563, B:181:0x0569, B:199:0x05cb, B:96:0x0206, B:207:0x05db, B:101:0x023e, B:106:0x0264, B:108:0x02ea, B:113:0x0308, B:118:0x0351, B:123:0x038e, B:128:0x03c0, B:133:0x03da, B:138:0x0409, B:142:0x0429, B:204:0x05d3, B:205:0x05d9, B:147:0x0440, B:149:0x045f, B:150:0x046c, B:155:0x0480, B:160:0x04a0, B:165:0x04c0, B:170:0x050e, B:175:0x0535, B:177:0x0543, B:182:0x0571, B:183:0x0573, B:198:0x05ca), top: B:327:0x01f8, outer: #1, inners: #15 }] */
                    /* JADX WARN: Removed duplicated region for block: B:164:0x04b8 A[Catch: all -> 0x07fc, TRY_LEAVE, TryCatch #16 {all -> 0x07fc, blocks: (B:93:0x01f8, B:95:0x01fe, B:97:0x022d, B:209:0x05dd, B:210:0x05e0, B:98:0x0230, B:100:0x0236, B:102:0x0253, B:103:0x0256, B:105:0x025c, B:109:0x02f7, B:110:0x02fa, B:112:0x0300, B:114:0x0340, B:115:0x0343, B:117:0x0349, B:119:0x037d, B:120:0x0380, B:122:0x0386, B:124:0x03af, B:125:0x03b2, B:127:0x03b8, B:129:0x03c9, B:130:0x03cc, B:132:0x03d2, B:134:0x03f8, B:135:0x03fb, B:137:0x0401, B:143:0x042f, B:144:0x0432, B:146:0x0438, B:151:0x046f, B:152:0x0472, B:154:0x0478, B:156:0x048f, B:157:0x0492, B:159:0x0498, B:161:0x04af, B:162:0x04b2, B:164:0x04b8, B:166:0x04fd, B:167:0x0500, B:169:0x0506, B:171:0x0524, B:172:0x0527, B:174:0x052d, B:178:0x0560, B:179:0x0563, B:181:0x0569, B:199:0x05cb, B:96:0x0206, B:207:0x05db, B:101:0x023e, B:106:0x0264, B:108:0x02ea, B:113:0x0308, B:118:0x0351, B:123:0x038e, B:128:0x03c0, B:133:0x03da, B:138:0x0409, B:142:0x0429, B:204:0x05d3, B:205:0x05d9, B:147:0x0440, B:149:0x045f, B:150:0x046c, B:155:0x0480, B:160:0x04a0, B:165:0x04c0, B:170:0x050e, B:175:0x0535, B:177:0x0543, B:182:0x0571, B:183:0x0573, B:198:0x05ca), top: B:327:0x01f8, outer: #1, inners: #15 }] */
                    /* JADX WARN: Removed duplicated region for block: B:169:0x0506 A[Catch: all -> 0x07fc, TRY_LEAVE, TryCatch #16 {all -> 0x07fc, blocks: (B:93:0x01f8, B:95:0x01fe, B:97:0x022d, B:209:0x05dd, B:210:0x05e0, B:98:0x0230, B:100:0x0236, B:102:0x0253, B:103:0x0256, B:105:0x025c, B:109:0x02f7, B:110:0x02fa, B:112:0x0300, B:114:0x0340, B:115:0x0343, B:117:0x0349, B:119:0x037d, B:120:0x0380, B:122:0x0386, B:124:0x03af, B:125:0x03b2, B:127:0x03b8, B:129:0x03c9, B:130:0x03cc, B:132:0x03d2, B:134:0x03f8, B:135:0x03fb, B:137:0x0401, B:143:0x042f, B:144:0x0432, B:146:0x0438, B:151:0x046f, B:152:0x0472, B:154:0x0478, B:156:0x048f, B:157:0x0492, B:159:0x0498, B:161:0x04af, B:162:0x04b2, B:164:0x04b8, B:166:0x04fd, B:167:0x0500, B:169:0x0506, B:171:0x0524, B:172:0x0527, B:174:0x052d, B:178:0x0560, B:179:0x0563, B:181:0x0569, B:199:0x05cb, B:96:0x0206, B:207:0x05db, B:101:0x023e, B:106:0x0264, B:108:0x02ea, B:113:0x0308, B:118:0x0351, B:123:0x038e, B:128:0x03c0, B:133:0x03da, B:138:0x0409, B:142:0x0429, B:204:0x05d3, B:205:0x05d9, B:147:0x0440, B:149:0x045f, B:150:0x046c, B:155:0x0480, B:160:0x04a0, B:165:0x04c0, B:170:0x050e, B:175:0x0535, B:177:0x0543, B:182:0x0571, B:183:0x0573, B:198:0x05ca), top: B:327:0x01f8, outer: #1, inners: #15 }] */
                    /* JADX WARN: Removed duplicated region for block: B:174:0x052d A[Catch: all -> 0x07fc, TRY_LEAVE, TryCatch #16 {all -> 0x07fc, blocks: (B:93:0x01f8, B:95:0x01fe, B:97:0x022d, B:209:0x05dd, B:210:0x05e0, B:98:0x0230, B:100:0x0236, B:102:0x0253, B:103:0x0256, B:105:0x025c, B:109:0x02f7, B:110:0x02fa, B:112:0x0300, B:114:0x0340, B:115:0x0343, B:117:0x0349, B:119:0x037d, B:120:0x0380, B:122:0x0386, B:124:0x03af, B:125:0x03b2, B:127:0x03b8, B:129:0x03c9, B:130:0x03cc, B:132:0x03d2, B:134:0x03f8, B:135:0x03fb, B:137:0x0401, B:143:0x042f, B:144:0x0432, B:146:0x0438, B:151:0x046f, B:152:0x0472, B:154:0x0478, B:156:0x048f, B:157:0x0492, B:159:0x0498, B:161:0x04af, B:162:0x04b2, B:164:0x04b8, B:166:0x04fd, B:167:0x0500, B:169:0x0506, B:171:0x0524, B:172:0x0527, B:174:0x052d, B:178:0x0560, B:179:0x0563, B:181:0x0569, B:199:0x05cb, B:96:0x0206, B:207:0x05db, B:101:0x023e, B:106:0x0264, B:108:0x02ea, B:113:0x0308, B:118:0x0351, B:123:0x038e, B:128:0x03c0, B:133:0x03da, B:138:0x0409, B:142:0x0429, B:204:0x05d3, B:205:0x05d9, B:147:0x0440, B:149:0x045f, B:150:0x046c, B:155:0x0480, B:160:0x04a0, B:165:0x04c0, B:170:0x050e, B:175:0x0535, B:177:0x0543, B:182:0x0571, B:183:0x0573, B:198:0x05ca), top: B:327:0x01f8, outer: #1, inners: #15 }] */
                    /* JADX WARN: Removed duplicated region for block: B:181:0x0569 A[Catch: all -> 0x07fc, TRY_LEAVE, TryCatch #16 {all -> 0x07fc, blocks: (B:93:0x01f8, B:95:0x01fe, B:97:0x022d, B:209:0x05dd, B:210:0x05e0, B:98:0x0230, B:100:0x0236, B:102:0x0253, B:103:0x0256, B:105:0x025c, B:109:0x02f7, B:110:0x02fa, B:112:0x0300, B:114:0x0340, B:115:0x0343, B:117:0x0349, B:119:0x037d, B:120:0x0380, B:122:0x0386, B:124:0x03af, B:125:0x03b2, B:127:0x03b8, B:129:0x03c9, B:130:0x03cc, B:132:0x03d2, B:134:0x03f8, B:135:0x03fb, B:137:0x0401, B:143:0x042f, B:144:0x0432, B:146:0x0438, B:151:0x046f, B:152:0x0472, B:154:0x0478, B:156:0x048f, B:157:0x0492, B:159:0x0498, B:161:0x04af, B:162:0x04b2, B:164:0x04b8, B:166:0x04fd, B:167:0x0500, B:169:0x0506, B:171:0x0524, B:172:0x0527, B:174:0x052d, B:178:0x0560, B:179:0x0563, B:181:0x0569, B:199:0x05cb, B:96:0x0206, B:207:0x05db, B:101:0x023e, B:106:0x0264, B:108:0x02ea, B:113:0x0308, B:118:0x0351, B:123:0x038e, B:128:0x03c0, B:133:0x03da, B:138:0x0409, B:142:0x0429, B:204:0x05d3, B:205:0x05d9, B:147:0x0440, B:149:0x045f, B:150:0x046c, B:155:0x0480, B:160:0x04a0, B:165:0x04c0, B:170:0x050e, B:175:0x0535, B:177:0x0543, B:182:0x0571, B:183:0x0573, B:198:0x05ca), top: B:327:0x01f8, outer: #1, inners: #15 }] */
                    /* JADX WARN: Removed duplicated region for block: B:213:0x0607 A[Catch: all -> 0x0806, TryCatch #1 {, blocks: (B:84:0x019c, B:86:0x01a1, B:87:0x01a9, B:89:0x01ad, B:92:0x01b6, B:211:0x05e1, B:213:0x0607, B:214:0x060a, B:216:0x0633, B:217:0x0647, B:219:0x0654, B:221:0x0667, B:222:0x066f, B:279:0x0785, B:280:0x0786, B:284:0x07c9, B:295:0x0805, B:263:0x0741, B:264:0x0749, B:224:0x0672, B:225:0x0680, B:227:0x0686, B:229:0x06a7, B:232:0x06c9, B:233:0x06cd, B:235:0x06d5, B:237:0x06e1, B:239:0x06e7, B:291:0x07f5, B:242:0x06f5, B:293:0x07fd, B:294:0x0801, B:93:0x01f8, B:95:0x01fe, B:97:0x022d, B:209:0x05dd, B:210:0x05e0, B:98:0x0230, B:100:0x0236, B:102:0x0253, B:103:0x0256, B:105:0x025c, B:109:0x02f7, B:110:0x02fa, B:112:0x0300, B:114:0x0340, B:115:0x0343, B:117:0x0349, B:119:0x037d, B:120:0x0380, B:122:0x0386, B:124:0x03af, B:125:0x03b2, B:127:0x03b8, B:129:0x03c9, B:130:0x03cc, B:132:0x03d2, B:134:0x03f8, B:135:0x03fb, B:137:0x0401, B:143:0x042f, B:144:0x0432, B:146:0x0438, B:151:0x046f, B:152:0x0472, B:154:0x0478, B:156:0x048f, B:157:0x0492, B:159:0x0498, B:161:0x04af, B:162:0x04b2, B:164:0x04b8, B:166:0x04fd, B:167:0x0500, B:169:0x0506, B:171:0x0524, B:172:0x0527, B:174:0x052d, B:178:0x0560, B:179:0x0563, B:181:0x0569, B:199:0x05cb), top: B:303:0x019c, inners: #2, #11, #16 }] */
                    /* JADX WARN: Removed duplicated region for block: B:216:0x0633 A[Catch: all -> 0x0806, TryCatch #1 {, blocks: (B:84:0x019c, B:86:0x01a1, B:87:0x01a9, B:89:0x01ad, B:92:0x01b6, B:211:0x05e1, B:213:0x0607, B:214:0x060a, B:216:0x0633, B:217:0x0647, B:219:0x0654, B:221:0x0667, B:222:0x066f, B:279:0x0785, B:280:0x0786, B:284:0x07c9, B:295:0x0805, B:263:0x0741, B:264:0x0749, B:224:0x0672, B:225:0x0680, B:227:0x0686, B:229:0x06a7, B:232:0x06c9, B:233:0x06cd, B:235:0x06d5, B:237:0x06e1, B:239:0x06e7, B:291:0x07f5, B:242:0x06f5, B:293:0x07fd, B:294:0x0801, B:93:0x01f8, B:95:0x01fe, B:97:0x022d, B:209:0x05dd, B:210:0x05e0, B:98:0x0230, B:100:0x0236, B:102:0x0253, B:103:0x0256, B:105:0x025c, B:109:0x02f7, B:110:0x02fa, B:112:0x0300, B:114:0x0340, B:115:0x0343, B:117:0x0349, B:119:0x037d, B:120:0x0380, B:122:0x0386, B:124:0x03af, B:125:0x03b2, B:127:0x03b8, B:129:0x03c9, B:130:0x03cc, B:132:0x03d2, B:134:0x03f8, B:135:0x03fb, B:137:0x0401, B:143:0x042f, B:144:0x0432, B:146:0x0438, B:151:0x046f, B:152:0x0472, B:154:0x0478, B:156:0x048f, B:157:0x0492, B:159:0x0498, B:161:0x04af, B:162:0x04b2, B:164:0x04b8, B:166:0x04fd, B:167:0x0500, B:169:0x0506, B:171:0x0524, B:172:0x0527, B:174:0x052d, B:178:0x0560, B:179:0x0563, B:181:0x0569, B:199:0x05cb), top: B:303:0x019c, inners: #2, #11, #16 }] */
                    /* JADX WARN: Removed duplicated region for block: B:224:0x0672 A[Catch: all -> 0x0806, TryCatch #1 {, blocks: (B:84:0x019c, B:86:0x01a1, B:87:0x01a9, B:89:0x01ad, B:92:0x01b6, B:211:0x05e1, B:213:0x0607, B:214:0x060a, B:216:0x0633, B:217:0x0647, B:219:0x0654, B:221:0x0667, B:222:0x066f, B:279:0x0785, B:280:0x0786, B:284:0x07c9, B:295:0x0805, B:263:0x0741, B:264:0x0749, B:224:0x0672, B:225:0x0680, B:227:0x0686, B:229:0x06a7, B:232:0x06c9, B:233:0x06cd, B:235:0x06d5, B:237:0x06e1, B:239:0x06e7, B:291:0x07f5, B:242:0x06f5, B:293:0x07fd, B:294:0x0801, B:93:0x01f8, B:95:0x01fe, B:97:0x022d, B:209:0x05dd, B:210:0x05e0, B:98:0x0230, B:100:0x0236, B:102:0x0253, B:103:0x0256, B:105:0x025c, B:109:0x02f7, B:110:0x02fa, B:112:0x0300, B:114:0x0340, B:115:0x0343, B:117:0x0349, B:119:0x037d, B:120:0x0380, B:122:0x0386, B:124:0x03af, B:125:0x03b2, B:127:0x03b8, B:129:0x03c9, B:130:0x03cc, B:132:0x03d2, B:134:0x03f8, B:135:0x03fb, B:137:0x0401, B:143:0x042f, B:144:0x0432, B:146:0x0438, B:151:0x046f, B:152:0x0472, B:154:0x0478, B:156:0x048f, B:157:0x0492, B:159:0x0498, B:161:0x04af, B:162:0x04b2, B:164:0x04b8, B:166:0x04fd, B:167:0x0500, B:169:0x0506, B:171:0x0524, B:172:0x0527, B:174:0x052d, B:178:0x0560, B:179:0x0563, B:181:0x0569, B:199:0x05cb), top: B:303:0x019c, inners: #2, #11, #16 }] */
                    /* JADX WARN: Removed duplicated region for block: B:22:0x0072 A[Catch: all -> 0x0170, TryCatch #8 {, blocks: (B:15:0x0046, B:17:0x004c, B:19:0x0057, B:21:0x0069, B:22:0x0072, B:24:0x0081, B:26:0x0085, B:27:0x0088, B:30:0x0094, B:32:0x00a8, B:34:0x00ae, B:35:0x00b4, B:36:0x00d6, B:38:0x00de, B:39:0x00e0, B:49:0x011c, B:53:0x0120, B:56:0x0127, B:58:0x0140, B:59:0x0148, B:64:0x0152, B:63:0x0151, B:65:0x0153, B:41:0x00e2, B:43:0x00e8, B:44:0x00ee, B:55:0x0122, B:60:0x0149), top: B:315:0x0046, inners: #0, #7 }] */
                    /* JADX WARN: Removed duplicated region for block: B:263:0x0741 A[Catch: all -> 0x0806, TRY_ENTER, TryCatch #1 {, blocks: (B:84:0x019c, B:86:0x01a1, B:87:0x01a9, B:89:0x01ad, B:92:0x01b6, B:211:0x05e1, B:213:0x0607, B:214:0x060a, B:216:0x0633, B:217:0x0647, B:219:0x0654, B:221:0x0667, B:222:0x066f, B:279:0x0785, B:280:0x0786, B:284:0x07c9, B:295:0x0805, B:263:0x0741, B:264:0x0749, B:224:0x0672, B:225:0x0680, B:227:0x0686, B:229:0x06a7, B:232:0x06c9, B:233:0x06cd, B:235:0x06d5, B:237:0x06e1, B:239:0x06e7, B:291:0x07f5, B:242:0x06f5, B:293:0x07fd, B:294:0x0801, B:93:0x01f8, B:95:0x01fe, B:97:0x022d, B:209:0x05dd, B:210:0x05e0, B:98:0x0230, B:100:0x0236, B:102:0x0253, B:103:0x0256, B:105:0x025c, B:109:0x02f7, B:110:0x02fa, B:112:0x0300, B:114:0x0340, B:115:0x0343, B:117:0x0349, B:119:0x037d, B:120:0x0380, B:122:0x0386, B:124:0x03af, B:125:0x03b2, B:127:0x03b8, B:129:0x03c9, B:130:0x03cc, B:132:0x03d2, B:134:0x03f8, B:135:0x03fb, B:137:0x0401, B:143:0x042f, B:144:0x0432, B:146:0x0438, B:151:0x046f, B:152:0x0472, B:154:0x0478, B:156:0x048f, B:157:0x0492, B:159:0x0498, B:161:0x04af, B:162:0x04b2, B:164:0x04b8, B:166:0x04fd, B:167:0x0500, B:169:0x0506, B:171:0x0524, B:172:0x0527, B:174:0x052d, B:178:0x0560, B:179:0x0563, B:181:0x0569, B:199:0x05cb), top: B:303:0x019c, inners: #2, #11, #16 }] */
                    /* JADX WARN: Removed duplicated region for block: B:316:0x074a A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:95:0x01fe A[Catch: all -> 0x07fc, TRY_LEAVE, TryCatch #16 {all -> 0x07fc, blocks: (B:93:0x01f8, B:95:0x01fe, B:97:0x022d, B:209:0x05dd, B:210:0x05e0, B:98:0x0230, B:100:0x0236, B:102:0x0253, B:103:0x0256, B:105:0x025c, B:109:0x02f7, B:110:0x02fa, B:112:0x0300, B:114:0x0340, B:115:0x0343, B:117:0x0349, B:119:0x037d, B:120:0x0380, B:122:0x0386, B:124:0x03af, B:125:0x03b2, B:127:0x03b8, B:129:0x03c9, B:130:0x03cc, B:132:0x03d2, B:134:0x03f8, B:135:0x03fb, B:137:0x0401, B:143:0x042f, B:144:0x0432, B:146:0x0438, B:151:0x046f, B:152:0x0472, B:154:0x0478, B:156:0x048f, B:157:0x0492, B:159:0x0498, B:161:0x04af, B:162:0x04b2, B:164:0x04b8, B:166:0x04fd, B:167:0x0500, B:169:0x0506, B:171:0x0524, B:172:0x0527, B:174:0x052d, B:178:0x0560, B:179:0x0563, B:181:0x0569, B:199:0x05cb, B:96:0x0206, B:207:0x05db, B:101:0x023e, B:106:0x0264, B:108:0x02ea, B:113:0x0308, B:118:0x0351, B:123:0x038e, B:128:0x03c0, B:133:0x03da, B:138:0x0409, B:142:0x0429, B:204:0x05d3, B:205:0x05d9, B:147:0x0440, B:149:0x045f, B:150:0x046c, B:155:0x0480, B:160:0x04a0, B:165:0x04c0, B:170:0x050e, B:175:0x0535, B:177:0x0543, B:182:0x0571, B:183:0x0573, B:198:0x05ca), top: B:327:0x01f8, outer: #1, inners: #15 }] */
                    /* JADX WARN: Removed duplicated region for block: B:98:0x0230 A[Catch: all -> 0x07fc, TryCatch #16 {all -> 0x07fc, blocks: (B:93:0x01f8, B:95:0x01fe, B:97:0x022d, B:209:0x05dd, B:210:0x05e0, B:98:0x0230, B:100:0x0236, B:102:0x0253, B:103:0x0256, B:105:0x025c, B:109:0x02f7, B:110:0x02fa, B:112:0x0300, B:114:0x0340, B:115:0x0343, B:117:0x0349, B:119:0x037d, B:120:0x0380, B:122:0x0386, B:124:0x03af, B:125:0x03b2, B:127:0x03b8, B:129:0x03c9, B:130:0x03cc, B:132:0x03d2, B:134:0x03f8, B:135:0x03fb, B:137:0x0401, B:143:0x042f, B:144:0x0432, B:146:0x0438, B:151:0x046f, B:152:0x0472, B:154:0x0478, B:156:0x048f, B:157:0x0492, B:159:0x0498, B:161:0x04af, B:162:0x04b2, B:164:0x04b8, B:166:0x04fd, B:167:0x0500, B:169:0x0506, B:171:0x0524, B:172:0x0527, B:174:0x052d, B:178:0x0560, B:179:0x0563, B:181:0x0569, B:199:0x05cb, B:96:0x0206, B:207:0x05db, B:101:0x023e, B:106:0x0264, B:108:0x02ea, B:113:0x0308, B:118:0x0351, B:123:0x038e, B:128:0x03c0, B:133:0x03da, B:138:0x0409, B:142:0x0429, B:204:0x05d3, B:205:0x05d9, B:147:0x0440, B:149:0x045f, B:150:0x046c, B:155:0x0480, B:160:0x04a0, B:165:0x04c0, B:170:0x050e, B:175:0x0535, B:177:0x0543, B:182:0x0571, B:183:0x0573, B:198:0x05ca), top: B:327:0x01f8, outer: #1, inners: #15 }] */
                    @Override // p000X.OGL
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void A01() {
                        C2VR c2vr;
                        C0M4 c0m44;
                        FbSharedPreferences fbSharedPreferencesA0Q;
                        C28051Cd c28051Cd;
                        C48c c48cA0V;
                        String str4;
                        String str5;
                        final MessengerMsysMailbox messengerMsysMailbox;
                        C31381Sn c31381Sn;
                        C31381Sn c31381Sn2;
                        C4EB c4eb;
                        SessionedNotificationCenter sessionedNotificationCenter;
                        C3I3 c3i3 = (C3I3) n1a.A0f.get();
                        C30341Nf c30341Nf = (C30341Nf) AbstractC272018e.A05(67523);
                        FbUserSession fbUserSession = c3i3.A00;
                        C2XD c2xd = (C2XD) AbstractC29061Hl.A06(fbUserSession, 16800);
                        synchronized (c2xd) {
                            C4BH c4bh = c2xd.A00;
                            if (c4bh != null && (sessionedNotificationCenter = c2xd.A01) != null) {
                                sessionedNotificationCenter.removeObserver(c4bh, "MCIDatabaseCommitNotificationV1", null);
                                c2xd.A00 = null;
                                c2xd.A01 = null;
                            }
                        }
                        if (c30341Nf.A0F(fbUserSession)) {
                            C1X1 c1x1 = (C1X1) AbstractC29061Hl.A06(fbUserSession, 66711);
                            synchronized (c1x1) {
                                if (!C18P.A1P(98344)) {
                                    C273418w.A0G(c1x1.A06);
                                    if (C30341Nf.A04()) {
                                        if (((AnonymousClass255) C273418w.A0D(c1x1.A04)).A01(c1x1.A00, C0RG.A0C)) {
                                            C18960nH.A0F("TincanWaMsysInitializerImpl", "PeriodicDeprecation: Skipping reset() because client is deprecated.");
                                        } else {
                                            c1x1.A0A = false;
                                            C2R4 c2r4 = (C2R4) C273418w.A0D(c1x1.A08);
                                            if (c2r4.A03 != null && (c4eb = c2r4.A03) != null) {
                                                c4eb.DGl();
                                            }
                                            C1XT c1xt = (C1XT) C273418w.A0D(c1x1.A05);
                                            if (c1xt != null) {
                                                try {
                                                    C1BN.A0A();
                                                    if (C18N.A1X(C1CO.A08(), 36325197007050948L)) {
                                                        C32781af c32781af = c1xt.A00;
                                                        C39971oj c39971oj = c32781af.A01;
                                                        if (c39971oj != null) {
                                                            c39971oj.A00();
                                                            c32781af.A01 = null;
                                                        }
                                                        SettableFuture settableFutureA0f = C18N.A0f();
                                                        C1XD c1xd = c32781af.A06;
                                                        C187678sK c187678sK = new C187678sK(c32781af, settableFutureA0f, 1);
                                                        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c1xd);
                                                        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, c187678sK);
                                                        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0I, new C187678sK(c1xd, mailboxFutureImplA06, 3), false);
                                                        settableFutureA0f.get(2L, TimeUnit.SECONDS);
                                                    } else {
                                                        C32781af c32781af2 = c1xt.A00;
                                                        C39971oj c39971oj2 = c32781af2.A01;
                                                        if (c39971oj2 != null) {
                                                            c39971oj2.A00();
                                                            c32781af2.A01 = null;
                                                        }
                                                        SettableFuture settableFutureA0f2 = C18N.A0f();
                                                        C1XD c1xd2 = c32781af2.A06;
                                                        C187678sK c187678sK2 = new C187678sK(c32781af2, settableFutureA0f2, 0);
                                                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c1xd2.mMailboxApiHandleMetaProvider.ARm(2);
                                                        MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c187678sK2);
                                                        C18P.A1A(mailboxFutureImplA062, interfaceExecutorC879147rARm, new C187678sK(c1xd2, mailboxFutureImplA062, 2), false);
                                                        settableFutureA0f2.get(2L, TimeUnit.SECONDS);
                                                    }
                                                    if (!C30341Nf.A0C(c1xt.A04)) {
                                                        C1XQ c1xq = c1xt.A0D;
                                                        synchronized (c1xq) {
                                                            C39971oj c39971oj3 = c1xq.A00;
                                                            if (c39971oj3 != null) {
                                                                c39971oj3.A00();
                                                            }
                                                            c1xq.A00 = null;
                                                        }
                                                    }
                                                } catch (InterruptedException | ExecutionException | TimeoutException e) {
                                                    C18960nH.A0H("SecureMessageOverWAMailboxImpl", "Error on logout ACT: ", e);
                                                }
                                                c1xt.A0G.A09(new C187208rO(c1xt, 31));
                                                C56342fP c56342fP = (C56342fP) C1C7.A04(c1xt.A04, 68256);
                                                if (c56342fP != null) {
                                                    C56362fT c56362fT = (C56362fT) C273418w.A0D(c56342fP.A02);
                                                    synchronized (c56362fT) {
                                                        c56362fT.A02.remove(c56342fP);
                                                    }
                                                }
                                                SessionedNotificationCenter sessionedNotificationCenter2 = c1xt.A0H.getSessionedNotificationCenter();
                                                sessionedNotificationCenter2.removeObserver(c1xt.A0I, "MSMMigratedTincanThreadNotification", null);
                                                sessionedNotificationCenter2.removeObserver(c1xt.A0K, "MEMOfflineHandlingCompletionNotification", null);
                                                sessionedNotificationCenter2.removeObserver(c1xt.A0J, "MEMOnScreenDisplayNotification", null);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (C30341Nf.A0C(fbUserSession)) {
                            C1XQ c1xq2 = (C1XQ) AbstractC29061Hl.A06(fbUserSession, 68050);
                            synchronized (c1xq2) {
                                C39971oj c39971oj4 = c1xq2.A00;
                                if (c39971oj4 != null) {
                                    c39971oj4.A00();
                                }
                                c1xq2.A00 = null;
                            }
                        }
                        final C1GI c1gi = (C1GI) C273418w.A0D(c3i3.A02);
                        synchronized (c1gi) {
                            if (c1gi.A0F != null) {
                                c1gi.A0F.cancel(false);
                                c1gi.A0F = null;
                            }
                            if (c1gi.A0G != null) {
                                try {
                                    c1gi.A0G.get();
                                    final FbUserSession fbUserSessionA01 = C1BN.A01();
                                    C0M4 c0m45 = c1gi.A08;
                                    C30571On.A00((C30571On) c0m45.get()).markerStart(52823776);
                                    C0M4 c0m46 = c1gi.A01;
                                    C29131Ht.A00((C29131Ht) c0m46.get(), "msys_logout_start");
                                    c2vr = ((C2VS) C1C7.A04(fbUserSessionA01, 65721)).A00.A00;
                                    AtomicInteger atomicIntegerA15 = C18N.A15();
                                    C1YE c1ye = c2vr.A0d;
                                    c1ye.A05("messaging.msys.lifecycle.lifecycle.MsysLifecyclePluginInterfaceSpec", "onLogout");
                                    try {
                                        try {
                                            if (C2VR.A0J(c2vr)) {
                                                if (C2VR.A0H(c2vr)) {
                                                }
                                                if (C2VR.A0C(c2vr)) {
                                                }
                                                if (C2VR.A0G(c2vr)) {
                                                }
                                                if (C2VR.A07(c2vr)) {
                                                }
                                                if (C2VR.A05(c2vr)) {
                                                }
                                                if (C2VR.A0I(c2vr)) {
                                                }
                                                if (C2VR.A06(c2vr)) {
                                                }
                                                if (C2VR.A02(c2vr)) {
                                                }
                                                if (C2VR.A09(c2vr)) {
                                                }
                                                if (C2VR.A08(c2vr)) {
                                                }
                                                if (C2VR.A0D(c2vr)) {
                                                }
                                                if (C2VR.A0A(c2vr)) {
                                                }
                                                if (C2VR.A01(c2vr)) {
                                                }
                                                if (C2VR.A04(c2vr)) {
                                                }
                                                if (C2VR.A03(c2vr)) {
                                                }
                                                c1ye.A00();
                                                C2N7 c2n7 = (C2N7) C1C7.A04(fbUserSessionA01, 66053);
                                                ((C23K) C273418w.A0D(c2n7.A01)).A01(c2n7.A03);
                                                c2n7.A04.clear();
                                                System system = System.getInstance();
                                                if (AppLifetime.isStarted) {
                                                }
                                                final SettableFuture settableFutureA0f3 = C18N.A0f();
                                                c1gi.A0G = settableFutureA0f3;
                                                C30571On.A00((C30571On) c0m45.get()).markerStart(52833304);
                                                final Runnable runnable = new Runnable() { // from class: X.3YF
                                                    public static final String __redex_internal_original_name = "MessengerMsysBootstrap$$ExternalSyntheticLambda0";

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        C1GI c1gi2 = c1gi;
                                                        SettableFuture settableFuture = settableFutureA0f3;
                                                        synchronized (((FileEncryptionProviderImpl) c1gi2.A05.get())) {
                                                            if (!((FbSharedPreferences) C272118f.A01(65663)).Ac7(C1YC.A0g, false)) {
                                                                C48c c48cEdit = ((FbSharedPreferences) C272118f.A01(65663)).edit();
                                                                c48cEdit.Cph(C30721Ph.A07);
                                                                c48cEdit.commit();
                                                            }
                                                            FileEncryptionProviderImpl.sInitialized = false;
                                                            FileEncryptionProviderImpl.isFileEncryptionProviderInitialized.A00.set(false);
                                                        }
                                                        settableFuture.set(AnonymousClass001.A0K());
                                                        C30571On.A00((C30571On) c1gi2.A08.get()).markerEnd(52833304, (short) 2);
                                                    }
                                                };
                                                c0m44 = c1gi.A04;
                                                fbSharedPreferencesA0Q = C18N.A0Q(c0m44);
                                                c28051Cd = C1YC.A0g;
                                                if (fbSharedPreferencesA0Q.Ac7(c28051Cd, false)) {
                                                }
                                                c48cA0V.commit();
                                                if (C18N.A0Q(c0m44).Ac7(c28051Cd, false)) {
                                                    messengerMsysMailbox = (MessengerMsysMailbox) c1gi.A07.get();
                                                    synchronized (messengerMsysMailbox) {
                                                    }
                                                }
                                            } else {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.tincan.tincanoverwamsys.clearnotification.msysnotificationinboxlifecycle.MsysNotificationInboxLifecycleImplementation", "onLogout");
                                                try {
                                                    C0M4 c0m47 = c2vr.A0I.A01.A00;
                                                    ((C52582Vs) c0m47.get()).A02(EnumC52592Vt.A02);
                                                    ((C52582Vs) c0m47.get()).A02(EnumC52592Vt.A04);
                                                    ((C52582Vs) c0m47.get()).A02(EnumC52592Vt.A03);
                                                    C18P.A18(c1ye);
                                                    if (C2VR.A0H(c2vr)) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.msys.pushnotifications.notifications.lifecycle.MsysPushNotificationHandlerPluginImplementation", "onLogout");
                                                        MsysPushNotificationHandlerPluginImplementation msysPushNotificationHandlerPluginImplementation = c2vr.A0G;
                                                        ((C23K) C273418w.A0D(msysPushNotificationHandlerPluginImplementation.A01)).A01((C2W7) C273418w.A0D(msysPushNotificationHandlerPluginImplementation.A02));
                                                        C18P.A18(c1ye);
                                                    }
                                                    if (C2VR.A0C(c2vr)) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.msys.lifecycle.lifecycle.notifications.MsysNotificationHandlerPluginImplementation", "onLogout");
                                                        MsysNotificationHandlerPluginImplementation msysNotificationHandlerPluginImplementation = c2vr.A0B;
                                                        FbUserSession fbUserSession2 = msysNotificationHandlerPluginImplementation.A00;
                                                        MsysNotificationHandlerPluginImplementation.A01(msysNotificationHandlerPluginImplementation, ((C2W9) AbstractC29061Hl.A06(fbUserSession2, 68008)).A07);
                                                        MsysNotificationHandlerPluginImplementation.A01(msysNotificationHandlerPluginImplementation, ((C2WD) AbstractC29061Hl.A06(fbUserSession2, 68044)).A04);
                                                        MsysNotificationHandlerPluginImplementation.A01(msysNotificationHandlerPluginImplementation, ((C2WE) C273418w.A0D(msysNotificationHandlerPluginImplementation.A01)).A0B);
                                                        C51482Pr c51482Pr = (C51482Pr) AbstractC29061Hl.A06(fbUserSession2, 16788);
                                                        c51482Pr.A02();
                                                        InterfaceC76223ei interfaceC76223ei = c51482Pr.A04;
                                                        C24750yX.A0C(interfaceC76223ei);
                                                        MsysNotificationHandlerPluginImplementation.A01(msysNotificationHandlerPluginImplementation, interfaceC76223ei);
                                                        C0M4 c0m48 = msysNotificationHandlerPluginImplementation.A03.A00;
                                                        c0m48.get();
                                                        MsysNotificationHandlerPluginImplementation.A01(msysNotificationHandlerPluginImplementation, ((C2WG) c0m48.get()).A01);
                                                        MsysNotificationHandlerPluginImplementation.A01(msysNotificationHandlerPluginImplementation, new C63712uX(fbUserSession2, (NotifSettingsUpdateHandler) C273418w.A0D(msysNotificationHandlerPluginImplementation.A04)));
                                                        MsysNotificationHandlerPluginImplementation.A01(msysNotificationHandlerPluginImplementation, ((C2WJ) C273418w.A0D(((C2WI) AbstractC272018e.A05(65882)).A00)).A05);
                                                        if (!((C21G) C273418w.A0D(msysNotificationHandlerPluginImplementation.A06)).A02()) {
                                                            MsysNotificationHandlerPluginImplementation.A01(msysNotificationHandlerPluginImplementation, ((C2OI) C273418w.A0D(msysNotificationHandlerPluginImplementation.A05)).A05);
                                                        }
                                                        C18P.A18(c1ye);
                                                    }
                                                    if (C2VR.A0G(c2vr)) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.msys.lifecycle.lifecycle.userprefs.UserPrefsMsysLifecyclePluginImplementation", "onLogout");
                                                        C2Vc c2Vc = c2vr.A0F.A00;
                                                        ((C23K) C273418w.A0D(c2Vc.A03)).A01(c2Vc.A04);
                                                        ((C52642Wd) C273418w.A0D(c2Vc.A01)).A03.clear();
                                                        ((C52662Wf) C273418w.A0D(c2Vc.A00)).A02.clear();
                                                        ((C52682Wi) C273418w.A0D(c2Vc.A02)).A02.clear();
                                                        C18P.A18(c1ye);
                                                    }
                                                    if (C2VR.A07(c2vr)) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.msys.lifecycle.lifecycle.errorhandling.ErrorHandlingImplementation", "onLogout");
                                                        FbUserSession fbUserSession3 = c2vr.A06.A00;
                                                        C4GJ c4gj = (C4GJ) AbstractC29061Hl.A06(fbUserSession3, 16585);
                                                        InterfaceC76223ei interfaceC76223ei2 = ((C37761kA) AbstractC29061Hl.A06(fbUserSession3, 16681)).A02;
                                                        C24750yX.A0C(interfaceC76223ei2);
                                                        AbstractC45281yp.A01(interfaceC76223ei2, c4gj);
                                                        InterfaceC76223ei interfaceC76223ei3 = ((C52702Wk) AbstractC29061Hl.A06(fbUserSession3, 16799)).A02;
                                                        C24750yX.A0C(interfaceC76223ei3);
                                                        AbstractC45281yp.A01(interfaceC76223ei3, c4gj);
                                                        C18P.A18(c1ye);
                                                    }
                                                    if (C2VR.A05(c2vr)) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.msys.lifecycle.lifecycle.communitymessaging.communitycapabilities.CommunityCapabilitiesCheckerPluginImplementation", "onLogout");
                                                        C52722Wo c52722Wo = (C52722Wo) C273418w.A0D(((C52712Wn) C273418w.A0D(c2vr.A04.A00)).A02);
                                                        AbstractC45281yp.A01(c52722Wo.A05, (C4GJ) C273418w.A0D(c52722Wo.A03));
                                                        c52722Wo.A00 = null;
                                                        C18P.A18(c1ye);
                                                    }
                                                    if (C2VR.A0I(c2vr)) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.privacyframework.cmcd.messenger.cmcddbsource.cmcdperiodicdataloading.CMCDPeriodicDataUpdateImplementation", "onLogout");
                                                        CMCDPeriodicDataUpdateImplementation cMCDPeriodicDataUpdateImplementation = c2vr.A0H;
                                                        cMCDPeriodicDataUpdateImplementation.A00.removeCallbacks(cMCDPeriodicDataUpdateImplementation.A03);
                                                        C18P.A18(c1ye);
                                                    }
                                                    if (C2VR.A06(c2vr)) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.msys.lifecycle.lifecycle.encryptedbackups.EncryptedBackupsTraceConfigPluginImplementation", "onLogout");
                                                        C0M4 c0m49 = c2vr.A05.A00.A00;
                                                        c0m49.get();
                                                        TraceLogger.removeConfig(72);
                                                        c0m49.get();
                                                        TraceLogger.removeConfig(81);
                                                        c0m49.get();
                                                        TraceLogger.removeConfig(82);
                                                    }
                                                    if (C2VR.A02(c2vr)) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.communitymessaging.mobileconfig.mcinfra.lifecycleinit.GroupMobileConfigLifecycleInit", "onLogout");
                                                        C2X2 c2x2 = (C2X2) AbstractC29061Hl.A06(c2vr.A01.A00, 67357);
                                                        C02M.A05("GroupMCInitObserver.tearDown", -1567088957);
                                                        try {
                                                            if (c2x2.A09.getAndSet(false)) {
                                                                c2x2.A02();
                                                            }
                                                            C02M.A00(1251423095);
                                                        } catch (Throwable th) {
                                                            C02M.A00(-763237352);
                                                            throw th;
                                                        }
                                                    }
                                                    if (C2VR.A09(c2vr)) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.msys.lifecycle.lifecycle.familycenter.screentime.ScreenTimeMailboxLifecycleListener", "onLogout");
                                                        FbUserSession fbUserSession4 = c2vr.A08.A00;
                                                        C4d4 c4d4 = (C4d4) AbstractC29061Hl.A06(fbUserSession4, 69227);
                                                        C95234d6 c95234d6 = (C95234d6) AbstractC29061Hl.A06(fbUserSession4, 69226);
                                                        if (c4d4.A06.compareAndSet(true, false)) {
                                                            ((Handler) C273418w.A0D(c4d4.A05)).removeCallbacks(c4d4.A03);
                                                        }
                                                        C95234d6.A00(c95234d6, true);
                                                    }
                                                    if (C2VR.A08(c2vr)) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.msys.lifecycle.lifecycle.familycenter.scheduledbreaks.ScheduledBreaksMailboxLifecycleListener", "onLogout");
                                                        ScheduledBreaksMailboxLifecycleListener scheduledBreaksMailboxLifecycleListener = c2vr.A07;
                                                        ((C23K) C273418w.A0D(scheduledBreaksMailboxLifecycleListener.A02)).A01(scheduledBreaksMailboxLifecycleListener.A03);
                                                    }
                                                    if (C2VR.A0D(c2vr)) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.msys.lifecycle.lifecycle.pageadminnotifications.MsysPageAdminNotificationHandlerPluginImplementation", "onLogout");
                                                        MsysPageAdminNotificationHandlerPluginImplementation msysPageAdminNotificationHandlerPluginImplementation = c2vr.A0C;
                                                        ((C23K) C273418w.A0D(msysPageAdminNotificationHandlerPluginImplementation.A01)).A01(msysPageAdminNotificationHandlerPluginImplementation.A02);
                                                    }
                                                    if (C2VR.A0A(c2vr)) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.msys.lifecycle.lifecycle.familycenter.supervision.SupervisionEdgeMailboxLifecycleListener", "onLogout");
                                                        SupervisionEdgeMailboxLifecycleListener supervisionEdgeMailboxLifecycleListener = c2vr.A09;
                                                        ((C23K) C273418w.A0D(supervisionEdgeMailboxLifecycleListener.A01)).A01(supervisionEdgeMailboxLifecycleListener.A02);
                                                        SharedPreferences sharedPreferences = supervisionEdgeMailboxLifecycleListener.A00.getSharedPreferences(ECE.A00(88), 0);
                                                        sharedPreferences.edit().remove(ECE.A00(209)).apply();
                                                        sharedPreferences.edit().remove(ECE.A00(210)).apply();
                                                    }
                                                    if (C2VR.A01(c2vr)) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("mediaplatform.lifecycle.messenger.MessengerMediaPlatformLifecycleListener", "onLogout");
                                                        AnonymousClass001.A09().post(new C3WJ((C2X6) C273418w.A0D(c2vr.A00.A00)));
                                                    }
                                                    if (C2VR.A04(c2vr)) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.media.upload.act.lifecycle.MediaUploadProgressMsysLifecyclePluginImpl", "onLogout");
                                                        C2X9 c2x9 = (C2X9) C273418w.A0D(c2vr.A03.A00);
                                                        SessionedNotificationCenter sessionedNotificationCenter3 = c2x9.A00;
                                                        if (sessionedNotificationCenter3 != null) {
                                                            c2x9.A00 = null;
                                                            C4BH c4bh2 = c2x9.A01;
                                                            sessionedNotificationCenter3.removeObserver(c4bh2, "MCAMailboxTransportAttachmentTranscodeStartNotification", null);
                                                            sessionedNotificationCenter3.removeObserver(c4bh2, "MCAMailboxTransportAttachmentUploadStartNotification", null);
                                                            sessionedNotificationCenter3.removeObserver(c4bh2, "MCAMailboxTransportAttachmentUploadProgressNotification", null);
                                                            sessionedNotificationCenter3.removeObserver(c4bh2, "MCAMailboxTransportAttachmentUploadCompleteNotification", null);
                                                            c2x9.A02.BUX();
                                                        }
                                                    }
                                                    if (C2VR.A03(c2vr)) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.media.mediasendmonitor.lifecycle.MediaSendMonitorMsysLifecyclePluginImpl", "onLogout");
                                                        MediaSendMonitorMsysLifecyclePluginImpl mediaSendMonitorMsysLifecyclePluginImpl = c2vr.A02;
                                                        synchronized (mediaSendMonitorMsysLifecyclePluginImpl) {
                                                            try {
                                                                if (C18N.A1X(C273418w.A09(mediaSendMonitorMsysLifecyclePluginImpl.A03), 36326223504497659L)) {
                                                                    final Mailbox mailbox = mediaSendMonitorMsysLifecyclePluginImpl.A00;
                                                                    NLS nls = (NLS) C273418w.A0D(mediaSendMonitorMsysLifecyclePluginImpl.A04);
                                                                    Context context = mediaSendMonitorMsysLifecyclePluginImpl.A01;
                                                                    synchronized (nls) {
                                                                        if (GSm.A02.get() == 0) {
                                                                            NLS.A01(context, nls, "", "", 2, 0, 0L);
                                                                            nls.A04.A01("default", -1, -1);
                                                                            nls.A00 = 0;
                                                                            nls.A01 = 0;
                                                                            nls.A02 = 0;
                                                                        }
                                                                    }
                                                                    Execution.executeOnMainContext(new AbstractRunnableC50869Og6() { // from class: X.9TO
                                                                        public static final String __redex_internal_original_name = "MediaSendMonitorMsysLifecyclePluginImpl$onLogout$1";

                                                                        {
                                                                            super("MediaSendNotifierCleanup");
                                                                        }

                                                                        @Override // java.lang.Runnable
                                                                        public void run() {
                                                                            Mailbox mailbox2 = mailbox;
                                                                            if (mailbox2 != null) {
                                                                                MediaSendStateNotifier.mediaSendStateNotifierCleanup(mailbox2);
                                                                            }
                                                                        }
                                                                    }, 0, 0L, true);
                                                                }
                                                                mediaSendMonitorMsysLifecyclePluginImpl.A00 = null;
                                                            } finally {
                                                            }
                                                        }
                                                        C18P.A18(c1ye);
                                                    }
                                                    c1ye.A00();
                                                    C2N7 c2n72 = (C2N7) C1C7.A04(fbUserSessionA01, 66053);
                                                    ((C23K) C273418w.A0D(c2n72.A01)).A01(c2n72.A03);
                                                    c2n72.A04.clear();
                                                    System system2 = System.getInstance();
                                                    if (AppLifetime.isStarted) {
                                                        AppLifetime.mailboxDeleteNative(system2);
                                                    }
                                                    final SettableFuture settableFutureA0f32 = C18N.A0f();
                                                    c1gi.A0G = settableFutureA0f32;
                                                    C30571On.A00((C30571On) c0m45.get()).markerStart(52833304);
                                                    final Runnable runnable2 = new Runnable() { // from class: X.3YF
                                                        public static final String __redex_internal_original_name = "MessengerMsysBootstrap$$ExternalSyntheticLambda0";

                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            C1GI c1gi2 = c1gi;
                                                            SettableFuture settableFuture = settableFutureA0f32;
                                                            synchronized (((FileEncryptionProviderImpl) c1gi2.A05.get())) {
                                                                if (!((FbSharedPreferences) C272118f.A01(65663)).Ac7(C1YC.A0g, false)) {
                                                                    C48c c48cEdit = ((FbSharedPreferences) C272118f.A01(65663)).edit();
                                                                    c48cEdit.Cph(C30721Ph.A07);
                                                                    c48cEdit.commit();
                                                                }
                                                                FileEncryptionProviderImpl.sInitialized = false;
                                                                FileEncryptionProviderImpl.isFileEncryptionProviderInitialized.A00.set(false);
                                                            }
                                                            settableFuture.set(AnonymousClass001.A0K());
                                                            C30571On.A00((C30571On) c1gi2.A08.get()).markerEnd(52833304, (short) 2);
                                                        }
                                                    };
                                                    c0m44 = c1gi.A04;
                                                    fbSharedPreferencesA0Q = C18N.A0Q(c0m44);
                                                    c28051Cd = C1YC.A0g;
                                                    if (fbSharedPreferencesA0Q.Ac7(c28051Cd, false)) {
                                                        FbSharedPreferences fbSharedPreferencesA0Q2 = C18N.A0Q(c0m44);
                                                        C28051Cd c28051Cd2 = C30721Ph.A09;
                                                        Iterator it = fbSharedPreferencesA0Q2.AvC(c28051Cd2).iterator();
                                                        while (it.hasNext()) {
                                                            String strSubstring = ((C4JC) it.next()).A01().substring(c28051Cd2.A01().length());
                                                            if (!strSubstring.equals(((FbUserSessionImpl) fbUserSessionA01).A00)) {
                                                                C1SV c1sv = ((C30761Pn) ((MessengerPerUserMsysMailbox) C1C7.A04(fbUserSessionA01, 16585)).A06.get()).A02().A00;
                                                                String facebookUserID = c1sv.A03.getFacebookUserID();
                                                                if (facebookUserID == null) {
                                                                    str4 = "getDatabasePathForUserID";
                                                                    str5 = "Cannot get database path because current user ID is null.";
                                                                } else {
                                                                    String str6 = c1sv.A04;
                                                                    if (!str6.contains(facebookUserID)) {
                                                                        throw AnonymousClass001.A0T("Current database name does not contain user ID.");
                                                                    }
                                                                    String strReplace = c1sv.A0A.replace(str6, str6.replace(facebookUserID, strSubstring));
                                                                    if (strReplace != null && AnonymousClass001.A1V(strReplace) && !DatabaseFileManager.encryptAndDeleteDatabaseNative(Long.parseLong(strSubstring), strReplace)) {
                                                                        str4 = "MessengerMsysBootstrap";
                                                                        str5 = "Failed to encrypt and delete database";
                                                                    }
                                                                }
                                                                C18960nH.A0E(str4, str5);
                                                            }
                                                        }
                                                        c48cA0V = C18P.A0V(c0m44);
                                                        c48cA0V.Cph(c28051Cd2);
                                                    } else {
                                                        c48cA0V = C18P.A0V(c0m44).putBoolean(C18O.A0K(C30721Ph.A09, ((FbUserSessionImpl) fbUserSessionA01).A00), true);
                                                    }
                                                    c48cA0V.commit();
                                                    if (C18N.A0Q(c0m44).Ac7(c28051Cd, false) && ((C37981kX) c1gi.A02.get()).A01(((FbUserSessionImpl) fbUserSessionA01).A00) == null) {
                                                        messengerMsysMailbox = (MessengerMsysMailbox) c1gi.A07.get();
                                                        synchronized (messengerMsysMailbox) {
                                                            try {
                                                                if (messengerMsysMailbox.A00 == null) {
                                                                    C18960nH.A0E("com.facebook.messenger.msys.provider.MessengerMsysMailbox", "encryptAndPersistUserData called without mailbox initiated");
                                                                } else {
                                                                    MessengerPerUserMsysMailbox messengerPerUserMsysMailbox = messengerMsysMailbox.A00;
                                                                    Runnable runnable3 = new Runnable() { // from class: X.3ZE
                                                                        public static final String __redex_internal_original_name = "MessengerMsysMailbox$1";

                                                                        @Override // java.lang.Runnable
                                                                        public void run() {
                                                                            MessengerMsysMailbox.A00(fbUserSessionA01, messengerMsysMailbox, runnable2);
                                                                        }
                                                                    };
                                                                    if (messengerPerUserMsysMailbox.A0C) {
                                                                        MessengerPerUserMsysMailbox.A01("encryptAndPersistUserData");
                                                                    } else {
                                                                        synchronized (messengerPerUserMsysMailbox) {
                                                                            messengerPerUserMsysMailbox.A0E = true;
                                                                            c31381Sn2 = messengerPerUserMsysMailbox.A0D;
                                                                            messengerPerUserMsysMailbox.A0D = null;
                                                                            if (c31381Sn2 != null) {
                                                                                messengerPerUserMsysMailbox.mOldNotificationCenter = C1VM.A00();
                                                                            }
                                                                        }
                                                                        if (c31381Sn2 != null) {
                                                                            c31381Sn2.A0A(new C187678sK(messengerPerUserMsysMailbox, runnable3, 19), 4);
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Throwable th2) {
                                                                throw th2;
                                                            }
                                                        }
                                                    } else {
                                                        messengerMsysMailbox = (MessengerMsysMailbox) c1gi.A07.get();
                                                        synchronized (messengerMsysMailbox) {
                                                            try {
                                                                if (messengerMsysMailbox.A00 == null) {
                                                                    C18960nH.A0E("com.facebook.messenger.msys.provider.MessengerMsysMailbox", "shutdownMailbox called without mailbox initiated");
                                                                } else {
                                                                    MessengerPerUserMsysMailbox messengerPerUserMsysMailbox2 = messengerMsysMailbox.A00;
                                                                    Runnable runnable4 = new Runnable() { // from class: X.3ZF
                                                                        public static final String __redex_internal_original_name = "MessengerMsysMailbox$2";

                                                                        @Override // java.lang.Runnable
                                                                        public void run() {
                                                                            MessengerMsysMailbox.A00(fbUserSessionA01, messengerMsysMailbox, runnable2);
                                                                        }
                                                                    };
                                                                    if (messengerPerUserMsysMailbox2.A0C) {
                                                                        MessengerPerUserMsysMailbox.A01("shutdownMailbox");
                                                                    } else {
                                                                        synchronized (messengerPerUserMsysMailbox2) {
                                                                            messengerPerUserMsysMailbox2.A0E = true;
                                                                            c31381Sn = messengerPerUserMsysMailbox2.A0D;
                                                                            messengerPerUserMsysMailbox2.A0D = null;
                                                                            if (c31381Sn != null) {
                                                                                messengerPerUserMsysMailbox2.mOldNotificationCenter = C1VM.A00();
                                                                            }
                                                                        }
                                                                        if (c31381Sn != null) {
                                                                            c31381Sn.A0A(new C187678sK(messengerPerUserMsysMailbox2, runnable4, 20), 2);
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Throwable th3) {
                                                                throw th3;
                                                            }
                                                        }
                                                    }
                                                    try {
                                                        c1gi.A03.get();
                                                        Boolean bool = (Boolean) settableFutureA0f32.get(C18N.A0B(C1CO.A0B(fbUserSessionA01, 0), 36597360503033653L), TimeUnit.SECONDS);
                                                        AnonymousClass066.A00(bool);
                                                        AnonymousClass066.A04(bool.booleanValue());
                                                        C30571On.A00((C30571On) c0m45.get()).markerEnd(52823776, (short) 2);
                                                        C29131Ht.A00((C29131Ht) c0m46.get(), "msys_logout_success");
                                                    } catch (InterruptedException | ExecutionException | TimeoutException e2) {
                                                        C18960nH.A0H("MessengerMsysBootstrap", "Error logout", e2);
                                                        C30571On.A00((C30571On) c0m45.get()).markerStart(52823776, 3);
                                                        C29131Ht.A00((C29131Ht) c0m46.get(), "msys_logout_fail");
                                                        throw AnonymousClass001.A0T("Error logout");
                                                    }
                                                } catch (Exception e3) {
                                                    throw e3;
                                                }
                                            }
                                        } finally {
                                            C18P.A18(c1ye);
                                        }
                                    } catch (Throwable th4) {
                                        c1ye.A00();
                                        throw th4;
                                    }
                                } catch (InterruptedException | ExecutionException e4) {
                                    throw AnonymousClass001.A0U(e4);
                                }
                            } else {
                                final FbUserSession fbUserSessionA012 = C1BN.A01();
                                C0M4 c0m452 = c1gi.A08;
                                C30571On.A00((C30571On) c0m452.get()).markerStart(52823776);
                                C0M4 c0m462 = c1gi.A01;
                                C29131Ht.A00((C29131Ht) c0m462.get(), "msys_logout_start");
                                c2vr = ((C2VS) C1C7.A04(fbUserSessionA012, 65721)).A00.A00;
                                AtomicInteger atomicIntegerA152 = C18N.A15();
                                C1YE c1ye2 = c2vr.A0d;
                                c1ye2.A05("messaging.msys.lifecycle.lifecycle.MsysLifecyclePluginInterfaceSpec", "onLogout");
                                if (C2VR.A0J(c2vr)) {
                                }
                            }
                        }
                    }
                });
                arrayListA0t.add(new C45139LQf(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0i), atomicInteger, z6));
                arrayListA0t.add(new C45122LPo(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0p), atomicInteger));
                final Class clsA0Q3 = AbstractC44811L6q.A0Q(n1a.A0I);
                final QuickPerformanceLogger quickPerformanceLoggerA0W3 = C18N.A0W(c0m43);
                arrayListA0t.add(new OGL(quickPerformanceLoggerA0W3, clsA0Q3, atomicInteger) { // from class: X.30S
                    public static final String __redex_internal_original_name = "CollectiveAuthOperationListenerImpl$64";

                    @Override // p000X.OGL
                    public void A01() {
                        DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) n1a.A0I.get();
                        ((C27594CyF) C273418w.A0D(defaultPresenceManager.A0d)).A00();
                        DefaultPresenceManager.A05(defaultPresenceManager).A05(defaultPresenceManager.A0g);
                    }
                });
                arrayListA0t.add(new C45123LPp(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0K), atomicInteger));
                arrayListA0t.add(new C45124LPq(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A04), atomicInteger));
                final Class clsA0Q4 = AbstractC44811L6q.A0Q(n1a.A0Y);
                final QuickPerformanceLogger quickPerformanceLoggerA0W4 = C18N.A0W(c0m43);
                arrayListA0t.add(new OGL(quickPerformanceLoggerA0W4, clsA0Q4, atomicInteger) { // from class: X.30T
                    public static final String __redex_internal_original_name = "CollectiveAuthOperationListenerImpl$67";

                    {
                        String strA00 = AbstractC44809L6o.A00(45);
                    }

                    @Override // p000X.OGL
                    public void A01() {
                        C1SJ c1sj = (C1SJ) ((C29S) n1a.A0Y.get()).A02.get();
                        synchronized (AbstractC55552e2.A00) {
                            ((C94834cI) c1sj.A0M.get()).A00 = true;
                        }
                        C63082tI c63082tIA3w = C55992em.A00((C35291fi) c1sj.A0O.get()).A00.A3w("log_out");
                        if (c63082tIA3w.A0F()) {
                            c63082tIA3w.A09();
                        }
                    }
                });
                arrayListA0t.add(new C45125LPr(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A14), atomicInteger));
                arrayListA0t.add(new C45126LPs(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0Z), atomicInteger));
                arrayListA0t.add(new C45127LPt(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A09), atomicInteger));
                arrayListA0t.add(new C45128LPu(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0d), atomicInteger));
                arrayListA0t.add(new EUQ(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0v), atomicInteger));
                arrayListA0t.add(new EUR(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0x), atomicInteger));
                arrayListA0t.add(new C45129LPv(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0m), atomicInteger));
                arrayListA0t.add(new EUS(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0E), atomicInteger));
                arrayListA0t.add(new C45130LPw(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0k), atomicInteger));
                arrayListA0t.add(new C45131LPx(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0P), atomicInteger));
                arrayListA0t.add(new C45132LPy(n1a, c48087MtP, C18N.A0W(c0m43), AbstractC44811L6q.A0Q(n1a.A0S), atomicInteger));
                FbUserSession fbUserSessionA0F = ECI.A0F(interfaceC76673fl);
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    c48087MtP.A02.add(((ExecutorService) c48411N3u.A0A.get()).submit(AbstractC44810L6p.A0g(it)));
                }
                List list = c48087MtP.A02;
                C48005Mrw c48005Mrw = new C48005Mrw(c48411N3u, c48087MtP, fbUserSessionA0F);
                ExecutorService executorService = (ExecutorService) AbstractC272018e.A09(c48411N3u.A0C, 16441);
                AtomicInteger atomicInteger2 = new AtomicInteger(1);
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Iterator<T> it2 = c28961HbA00.iterator();
                while (it2.hasNext()) {
                    arrayListA0t2.add(executorService.submit(new OHE(0, c48411N3u, (InterfaceC50549OYa) it2.next(), c48005Mrw, atomicInteger2)));
                }
                list.addAll(arrayListA0t2);
            } catch (InterruptedException e) {
                C18N.A0V(c0m42).markerAnnotate(9699330, "logout_error", e.getMessage());
                AbstractC44813L6s.A12(c0m42, 9699330);
            }
            ((C48241Mxi) c0m4.get()).A00("before_logout_done");
            if (z3 && !z4) {
                Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: X.OA4
                    public static final String __redex_internal_original_name = "AuthOperations$$ExternalSyntheticLambda2";

                    @Override // java.lang.Runnable
                    public final void run() {
                        c48411N3u.A06(zA1X);
                    }
                });
            }
            if (zA1X) {
                this.A08.A00();
                this.A03.get();
                z5 = true;
            } else {
                z5 = false;
            }
            if (z && !z4) {
                if (num != null) {
                    switch (num.intValue()) {
                        case 1:
                            str3 = "ACCOUNT_REMOVED";
                            break;
                        case 2:
                            str3 = "USER_INITIATED";
                            break;
                        case 3:
                            str3 = "USER_INITIATED_LIAS";
                            break;
                        case 4:
                            str3 = "PTU_SWITCH_LIAS";
                            break;
                        case 5:
                            str3 = "USER_INITIATED_PROFILE_SWITCHING";
                            break;
                        case 6:
                            str3 = "USER_INITIATED_PROFILE_SWITCHING_SKIP_DATA_CLEANING";
                            break;
                        case 7:
                            str3 = "FORCED_ERROR_INVALID_SESSION";
                            break;
                        case 8:
                            str3 = "FORCED_FACEWEB_AUTHENTICATION_FAILED";
                            break;
                        case 9:
                            str3 = "FORCED_FACEWEB_COMPONENTS_STORE_ERROR";
                            break;
                        case 10:
                            str3 = "FORCED_SYNC_ADAPTER_SERVICE_SESSION_ERROR";
                            break;
                        case 11:
                            str3 = "WORK_DBL_MULTI_ACCOUNT_SWITCH";
                            break;
                        case 12:
                            str3 = "BEFORE_AUTH_COMPLETE";
                            break;
                        default:
                            str3 = "FACEWEB_NONSPECIFIC";
                            break;
                    }
                } else {
                    str3 = null;
                }
                A1N(str, str2, str3, z2, zA1X);
            }
            A1K(c48087MtP, z5, z4);
            AtomicBoolean atomicBooleanA1K = AbstractC36435HSq.A1K(false);
            C0M4 c0m44 = c48411N3u.A09;
            C18N.A0V(c0m44).markerStart(9699336);
            C0M4 c0m45 = c48411N3u.A03;
            N1A n1a2 = (N1A) c0m45.get();
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            AtomicInteger atomicInteger3 = new AtomicInteger(1);
            Class clsA0Q5 = AbstractC44811L6q.A0Q(n1a2.A03);
            C0M4 c0m46 = n1a2.A0u;
            boolean z7 = z4;
            arrayListA0t3.add(new C45133LPz(n1a2, C18N.A0W(c0m46), clsA0Q5, atomicInteger3, z7));
            arrayListA0t3.add(new LQ0(n1a2, C18N.A0W(c0m46), AbstractC44811L6q.A0Q(n1a2.A0R), atomicInteger3, z7));
            arrayListA0t3.add(new LPM(n1a2, C18N.A0W(c0m46), AbstractC44811L6q.A0Q(n1a2.A0s), atomicInteger3));
            arrayListA0t3.add(new LPN(n1a2, C18N.A0W(c0m46), AbstractC44811L6q.A0Q(n1a2.A13), atomicInteger3));
            arrayListA0t3.add(new LQ1(n1a2, C18N.A0W(c0m46), AbstractC44811L6q.A0Q(n1a2.A0O), atomicInteger3, z7));
            arrayListA0t3.add(new LPO(n1a2, C18N.A0W(c0m46), AbstractC44811L6q.A0Q(n1a2.A0G), atomicInteger3));
            arrayListA0t3.add(new LPP(n1a2, C18N.A0W(c0m46), AbstractC44811L6q.A0Q(n1a2.A09), atomicInteger3));
            arrayListA0t3.add(new LPQ(n1a2, C18N.A0W(c0m46), AbstractC44811L6q.A0Q(n1a2.A0c), atomicInteger3));
            arrayListA0t3.add(new LPR(n1a2, C18N.A0W(c0m46), AbstractC44811L6q.A0Q(n1a2.A0T), atomicInteger3));
            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
            Iterator it3 = arrayListA0t3.iterator();
            while (it3.hasNext()) {
                OEQ oeq = new OEQ(c48411N3u, AbstractC44810L6p.A0g(it3), atomicBooleanA1K, 9699336);
                if (z4) {
                    arrayListA0t4.add(((AnonymousClass469) c48411N3u.A05.get()).submit(oeq));
                } else {
                    oeq.run();
                }
            }
            C18N.A0V(c0m44).markerEnd(9699336, atomicBooleanA1K.get() ? (short) 3 : (short) 2);
            ((C48241Mxi) c48411N3u.A07.get()).A00("after_logout_done");
            C18N.A0V(c0m44).markerStart(9699338);
            final AtomicBoolean atomicBooleanA1K2 = AbstractC36435HSq.A1K(false);
            final N1A n1a3 = (N1A) c0m45.get();
            ArrayList arrayListA0t5 = AnonymousClass001.A0t();
            final AtomicInteger atomicInteger4 = new AtomicInteger(1);
            Class clsA0Q6 = AbstractC44811L6q.A0Q(n1a3.A03);
            C0M4 c0m47 = n1a3.A0u;
            arrayListA0t5.add(new LQ2(n1a3, C18N.A0W(c0m47), clsA0Q6, atomicInteger4, z7));
            arrayListA0t5.add(new LQ3(n1a3, C18N.A0W(c0m47), AbstractC44811L6q.A0Q(n1a3.A05), atomicInteger4, z7));
            arrayListA0t5.add(new EUO(n1a3, C18N.A0W(c0m47), AbstractC44811L6q.A0Q(n1a3.A0w), atomicInteger4));
            arrayListA0t5.add(new LPT(n1a3, C18N.A0W(c0m47), AbstractC44811L6q.A0Q(n1a3.A0h), atomicInteger4));
            arrayListA0t5.add(new LQ4(n1a3, C18N.A0W(c0m47), AbstractC44811L6q.A0Q(n1a3.A0r), atomicInteger4, z7));
            final Class clsA0Q7 = AbstractC44811L6q.A0Q(n1a3.A07);
            final QuickPerformanceLogger quickPerformanceLoggerA0W5 = C18N.A0W(c0m47);
            arrayListA0t5.add(new OGL(quickPerformanceLoggerA0W5, clsA0Q7, atomicInteger4) { // from class: X.30Q
                public static final String __redex_internal_original_name = "CollectiveAuthOperationListenerImpl$93";

                {
                    String strA00 = AbstractC44809L6o.A00(90);
                    String strA002 = AbstractC44809L6o.A00(132);
                }

                @Override // p000X.OGL
                public void A01() {
                    C4L1 c4l1 = (C4L1) n1a3.A07.get();
                    synchronized (c4l1) {
                        c4l1.A02.A02();
                    }
                }
            });
            arrayListA0t5.add(new LPU(n1a3, C18N.A0W(c0m47), AbstractC44811L6q.A0Q(n1a3.A0V), atomicInteger4));
            arrayListA0t5.add(new LPV(n1a3, C18N.A0W(c0m47), AbstractC44811L6q.A0Q(n1a3.A0d), atomicInteger4));
            Iterator itA0x = AbstractC44810L6p.A0x(new LQ5(n1a3, C18N.A0W(c0m47), AbstractC44811L6q.A0Q(n1a3.A0S), atomicInteger4, z7), arrayListA0t5);
            while (itA0x.hasNext()) {
                OEQ oeq2 = new OEQ(c48411N3u, AbstractC44810L6p.A0g(itA0x), atomicBooleanA1K2, 9699338);
                if (z4) {
                    arrayListA0t4.add(((AnonymousClass469) c48411N3u.A05.get()).submit(oeq2));
                } else {
                    oeq2.run();
                }
            }
            if (arrayListA0t4.isEmpty()) {
                C48411N3u.A00(c48411N3u, atomicBooleanA1K2);
            } else {
                C1E6.A04(arrayListA0t4).A00(new Runnable() { // from class: X.OA6
                    public static final String __redex_internal_original_name = "AuthLogoutCommonHelper$$ExternalSyntheticLambda3";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C48411N3u.A00(c48411N3u, atomicBooleanA1K2);
                    }
                }, C18N.A14(c48411N3u.A0A));
            }
            C62982t8.A05 = false;
            anonymousClass497.ARM();
            quickPerformanceLoggerA0W.markerEnd(9699329, (short) 2);
        } catch (Throwable th) {
            this.A05.ARM();
            quickPerformanceLoggerA0W.markerEnd(9699329, (short) 2);
            throw th;
        }
    }

    private void A1I(C48087MtP c48087MtP, Integer num, String str, String str2, boolean z, boolean z2, boolean z3) {
        A1H(c48087MtP, num, str, str2, z, z2, z3);
    }

    private void A1J(C48087MtP c48087MtP, Integer num, boolean z, boolean z2) {
        A1I(c48087MtP, num, null, null, z, z2, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A1K(C48087MtP c48087MtP, boolean z, boolean z2) {
        boolean z3;
        QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(this.A0o);
        quickPerformanceLoggerA0V.markerStart(9699335);
        MXi mXi = this.A08;
        if (!z) {
            z3 = this.A0v.A00.Ac4(18311940959001644L);
        }
        C18O.A12(mXi.A00);
        C48411N3u c48411N3u = (C48411N3u) AbstractC272018e.A09(mXi.A04, 131492);
        if (!z3) {
            try {
                mXi.A00();
                try {
                    ((TigonHttpClientAdapterImpl) ((C60192oE) mXi.A03.get()).A03.get()).abortOutstandingRequests();
                    GPX gpxA00 = GPX.A00();
                    synchronized (gpxA00) {
                        try {
                            for (C32985Fgi c32985Fgi : gpxA00.A00) {
                                c32985Fgi.A05.set(true);
                                if (c32985Fgi.A06.get()) {
                                    c32985Fgi.A01();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    C1Ei c1Ei = (C1Ei) mXi.A02.get();
                    synchronized (c1Ei) {
                        try {
                            C1BN.A0G(AbstractC272018e.A05(65552));
                            C0M4 c0m4 = c1Ei.A02;
                            C29131Ht c29131Ht = (C29131Ht) c0m4.get();
                            if (c29131Ht.A00 != 0) {
                                ECF.A0y(c29131Ht.A03).flowMarkPoint(c29131Ht.A00, "blue_service_queue_drain_started");
                                C29131Ht.A01(c29131Ht, "blue_service_queue_drain_started");
                            }
                            Preconditions.checkState(c1Ei.A00);
                            while (true) {
                                Set<C1El> set = c1Ei.A04;
                                if (set.isEmpty()) {
                                    break;
                                }
                                set.size();
                                try {
                                    C29131Ht c29131Ht2 = (C29131Ht) c0m4.get();
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    for (C1El c1El : set) {
                                        StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                        sbA0k2.append(c1El.A0E);
                                        sbA0k2.append(" ,");
                                        AnonymousClass001.A1H(sbA0k, sbA0k2);
                                    }
                                    String string = sbA0k.toString();
                                    if (c29131Ht2.A00 != 0) {
                                        ECF.A0y(c29131Ht2.A03).flowAnnotateWithCrucialData(c29131Ht2.A00, "last_blue_service_queue_blocked_on", string);
                                    }
                                    c1Ei.wait();
                                } catch (InterruptedException unused) {
                                }
                            }
                            C29131Ht c29131Ht3 = (C29131Ht) c0m4.get();
                            if (c29131Ht3.A00 != 0) {
                                C0M4 c0m42 = c29131Ht3.A03;
                                ECF.A0y(c0m42).flowMarkPoint(c29131Ht3.A00, "blue_service_queue_drain_complete");
                                C29131Ht.A01(c29131Ht3, "blue_service_queue_drain_complete");
                                if (c29131Ht3.A00 != 0) {
                                    ECF.A0y(c0m42).flowAnnotateWithCrucialData(c29131Ht3.A00, "last_blue_service_queue_blocked_on", "");
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    OKV okv = new OKV((C46696MMb) C28231Dh.A01(ECF.A0A(mXi.A04), 66973));
                    okv.start();
                    try {
                        okv.join();
                    } catch (InterruptedException unused2) {
                    }
                } finally {
                    ((C60192oE) mXi.A03.get()).exitLameDuckMode();
                }
            } catch (Throwable th3) {
                c48411N3u.A02();
                throw th3;
            }
        }
        A2N(c48087MtP, z2);
        C0M4 c0m43 = mXi.A01;
        Preconditions.checkState(!AbstractC93754aD.A1W(c0m43));
        Preconditions.checkState(((C4BJ) c0m43.get()).Ax1() == ViewerContext.A01);
        C1C7.A08();
        c48411N3u.A02();
        quickPerformanceLoggerA0V.markerEnd(9699335, (short) 2);
    }

    private void A1L(Boolean bool) {
        N1A n1aA0O = A0O(this);
        Iterator itA0x = AbstractC44810L6p.A0x(new LPY(n1aA0O, bool, AbstractC44811L6q.A0Q(n1aA0O.A03)), AnonymousClass001.A0t());
        while (itA0x.hasNext()) {
            try {
                AbstractC44810L6p.A0g(itA0x).run();
            } catch (Exception unused) {
            }
        }
    }

    private void A1M(String str, String str2) {
        A1I(null, null, str, str2, true, false, true);
    }

    private void A1N(String str, String str2, String str3, boolean z, boolean z2) {
        if (A1S()) {
            return;
        }
        this.A0s.get();
        QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(this.A0o);
        quickPerformanceLoggerA0W.markerStart(9699334);
        ListenableFuture listenableFutureA0x = A0x(z2 ? "MAGIC_LOGOUT_TAG" : "AUTH_OPERATION", str, str2, str3, z);
        if (z2) {
            C48411N3u c48411N3u = this.A01;
            C1E6.A0C(c48411N3u.A04, LFk.A00(c48411N3u, 1), listenableFutureA0x);
            return;
        }
        boolean zA1U = AnonymousClass001.A1U(listenableFutureA0x.get());
        if (!zA1U) {
            quickPerformanceLoggerA0W.markerAnnotate(9699334, "logout_error", "Expire Session Sync failed.");
        }
        AccountSwitchPerfLogger.A01(AbstractC44810L6p.A08(this.A0O), "ExpireSession_end");
        quickPerformanceLoggerA0W.markerEnd(9699334, zA1U ? (short) 2 : (short) 3);
    }

    private void A1O(boolean z, Integer num) {
        A1I(new C48087MtP("auth_logout"), num, null, null, true, z, true);
    }

    private boolean A1P() {
        return this.A0M == C02P.A0D;
    }

    private boolean A1Q() {
        return this.A0M == C02P.A0Q;
    }

    private boolean A1R() {
        return this.A05.Aa9() != C0RG.A00;
    }

    private boolean A1S() {
        return this.A05.Aa9() != C0RG.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A1T() {
        String str = Build.FINGERPRINT;
        C24750yX.A0D(str);
        if (!C24750yX.A0W("generic", 1, str) && !C24750yX.A0W(XplatRemoteAsset.UNKNOWN, 1, str)) {
            String str2 = Build.MODEL;
            C24750yX.A0D(str2);
            if (!AbstractC18130li.A0V(str2, "google_sdk", false) && !AbstractC18130li.A0V(str2, "portal_emulator", false) && !AbstractC18130li.A0V(str2, "portal_tv_emulator", false) && !AbstractC18130li.A0V(str2, "Emulator", false) && !AbstractC18130li.A0V(str2, AnonymousClass000.A00(93), false)) {
                String str3 = Build.MANUFACTURER;
                C24750yX.A0D(str3);
                if (!AbstractC18130li.A0V(str3, "Genymotion", false)) {
                    String str4 = Build.BRAND;
                    C24750yX.A0D(str4);
                    if (C24750yX.A0W("generic", 1, str4)) {
                        String str5 = Build.DEVICE;
                        C24750yX.A0D(str5);
                        if (!C24750yX.A0W("generic", 1, str5)) {
                            if (!"google_sdk".equals(Build.PRODUCT)) {
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    private boolean A1U(PasswordCredentials passwordCredentials) {
        return !C1CO.A06().Ac4(18309759118955866L) && A1W(passwordCredentials.A01);
    }

    public static boolean A1V(C48087MtP c48087MtP) {
        return c48087MtP != null && "auth_switch_accounts_dbl".equals(c48087MtP.A00);
    }

    public static boolean A1W(Integer num) {
        return num == C0RG.A01 || num == C0RG.A0N;
    }

    private boolean A1X(String str) {
        return str != null && ((DeviceBasedLoginSessionPersister) this.A0d.get()).A07(str);
    }

    private void A2N(final C48087MtP c48087MtP, final boolean z) {
        final C48241Mxi c48241Mxi = (C48241Mxi) C28231Dh.A01(FbInjector.A00(), 131479);
        final C48411N3u c48411N3u = (C48411N3u) AbstractC272018e.A05(131492);
        QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(this.A0o);
        c48241Mxi.A00("clear_data_start");
        final FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
        C1Ed c1Ed = this.A0v.A00;
        if (c1Ed.Ac4(18310527914629143L)) {
            Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: X.OCw
                public static final String __redex_internal_original_name = "AuthOperations$$ExternalSyntheticLambda5";

                @Override // java.lang.Runnable
                public final void run() {
                    NjO.A1C(c48241Mxi, c48411N3u);
                }
            });
        } else {
            c48411N3u.A01();
            c48241Mxi.A00("clear_privacy_data_done");
        }
        if (!A1R()) {
            A17();
            if (c1Ed.Ac4(18310386180708232L)) {
                Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: X.OFe
                    public static final String __redex_internal_original_name = "AuthOperations$$ExternalSyntheticLambda6";

                    @Override // java.lang.Runnable
                    public final void run() {
                        NjO njO = this;
                        C48411N3u c48411N3u2 = c48411N3u;
                        FbUserSession fbUserSession = fbUserSessionA06;
                        njO.A2L(c48241Mxi, c48411N3u2, c48087MtP, fbUserSession, z);
                    }
                });
            } else {
                c48411N3u.A04(c48087MtP, fbUserSessionA06, z);
                c48411N3u.A03(c48087MtP);
                c48241Mxi.A00("clear_user_data_done");
                A14();
            }
        }
        quickPerformanceLoggerA0W.markerStart(9699344);
        AnonymousClass194 anonymousClass194 = (AnonymousClass194) this.A05;
        synchronized (anonymousClass194.A0C) {
            ViewerContext viewerContext = ViewerContext.A01;
            C24750yX.A0F(viewerContext);
            ViewerContext viewerContext2 = z ? anonymousClass194.A0H.A02 : viewerContext;
            C24750yX.A0F(viewerContext2);
            anonymousClass194.A0H = new C27811Bc(viewerContext, viewerContext2, null, null, true);
        }
        AnonymousClass198 anonymousClass198 = anonymousClass194.A01;
        C06F c06fAQD = anonymousClass198.A01.AQD();
        c06fAQD.A07("uid");
        c06fAQD.A07(C18M.A00(1965));
        c06fAQD.A07(C18M.A00(1964));
        c06fAQD.A07("access_token");
        c06fAQD.A07(AnonymousClass000.A00(325));
        c06fAQD.A07("secret");
        c06fAQD.A07("session_key");
        c06fAQD.A07("username");
        c06fAQD.A07("analytics_claim");
        c06fAQD.A0D();
        if (!z) {
            C06F c06fAQD2 = AnonymousClass198.A00(anonymousClass198).A00.AQD();
            c06fAQD2.A06();
            c06fAQD2.A0D();
        }
        C48c c48cA0A = C273418w.A0A(anonymousClass194.A04);
        c48cA0A.Co4(C1YC.A07);
        c48cA0A.commit();
        if (!z) {
            anonymousClass194.A0D.clear();
        }
        C19p c19p = anonymousClass194.A02;
        c19p.A08(((FbUserSessionImpl) c19p.A05).A02, new C50366OOc(c19p, 36));
        C0M4 c0m4 = anonymousClass194.A06.A00;
        ((C65652yB) c0m4.get()).A00();
        ((C65652yB) c0m4.get()).A00();
        ((C65652yB) c0m4.get()).A00();
        quickPerformanceLoggerA0W.markerEnd(9699344, (short) 2);
        c48241Mxi.A00("clear_auth_data_done");
    }

    public PasswordEncryptionKeyFetchResult A1Y(PasswordEncryptionKeyFetchMethod$Params passwordEncryptionKeyFetchMethod$Params) {
        return (PasswordEncryptionKeyFetchResult) AbstractC44813L6s.A0Y(AbstractC44810L6p.A0F(this.A0n), AbstractC44812L6r.A0W(), this, passwordEncryptionKeyFetchMethod$Params);
    }

    public AccountSwitchingAuthenticationResult A1Z(AuthenticationResult authenticationResult, FbUserSession fbUserSession) {
        return A03(authenticationResult, new C48087MtP("auth_switch_accounts"), fbUserSession, null, true, false);
    }

    public AccountSwitchingAuthenticationResult A1a(BrowserToNativeSSOCredentials browserToNativeSSOCredentials, FbUserSession fbUserSession, String str) {
        return A01(new C49013Nf0(browserToNativeSSOCredentials, this, "browser_to_native_app_sso_account_switch").call(), this, fbUserSession, "auth_switch_accounts", str);
    }

    public AccountSwitchingAuthenticationResult A1b(CloudBasedLoginCredentials cloudBasedLoginCredentials, FbUserSession fbUserSession, String str, String str2, String str3) {
        return A01(A08(cloudBasedLoginCredentials, str2, str3), this, fbUserSession, "auth_switch_accounts_cbl", str);
    }

    public AccountSwitchingAuthenticationResult A1c(DeviceBasedLoginCredentials deviceBasedLoginCredentials, FbUserSession fbUserSession, String str, String str2, String str3) {
        return A01(A09(deviceBasedLoginCredentials, fbUserSession, str2, str3), this, fbUserSession, "auth_switch_accounts_dbl", str);
    }

    public AccountSwitchingAuthenticationResult A1d(OpenIDLoginCredentials openIDLoginCredentials, FbUserSession fbUserSession, String str, List list) {
        return A01(new C49017Nf5(openIDLoginCredentials, this, C0RG.A0u, "account_switcher_oauth", list).call(), this, fbUserSession, "open_id_auth_switch_accounts", str);
    }

    public AccountSwitchingAuthenticationResult A1e(OpenIDLoginCredentials openIDLoginCredentials, FbUserSession fbUserSession, String str, List list) {
        return A01(new C49017Nf5(openIDLoginCredentials, this, C0RG.A0u, "account_switcher_auto_login_oauth", list).call(), this, fbUserSession, "open_id_auth_switch_accounts_auto_login", str);
    }

    public AccountSwitchingAuthenticationResult A1f(PasswordCredentials passwordCredentials, FbUserSession fbUserSession, String str, boolean z) throws C79183m8 {
        String str2 = passwordCredentials.A04;
        if (AbstractC29281Ij.A0A(str2)) {
            str2 = z ? "logged_in_messenger_only_account_switcher" : "logged_in_account_switcher";
        }
        if (!A1U(passwordCredentials)) {
            return A01(new C49019Nf7(passwordCredentials, this, str2).call(), this, fbUserSession, "auth_switch_accounts", str);
        }
        NFL nfl = (NFL) this.A0m.get();
        boolean zA1U = A1U(passwordCredentials);
        String str3 = passwordCredentials.A03;
        String strA00 = str3;
        if (zA1U) {
            strA00 = nfl.A02(str3);
        }
        int iA00 = 0;
        AccountSwitchingAuthenticationResult accountSwitchingAuthenticationResultA00 = null;
        int i = 0;
        do {
            try {
                C0M4 c0m4 = nfl.A01;
                L8B.A03(c0m4, i);
                accountSwitchingAuthenticationResultA00 = A00(new C49019Nf7(new PasswordCredentials(passwordCredentials.A01, passwordCredentials.A02, strA00, str2, passwordCredentials.A00), this, str2).call(), this, new C48087MtP("auth_switch_accounts"), fbUserSession, str);
                L8B.A04(c0m4, i);
                return accountSwitchingAuthenticationResultA00;
            } catch (C79183m8 e) {
                ApiErrorResult apiErrorResult = e.result;
                if (apiErrorResult != null) {
                    if (apiErrorResult.A00() == 418) {
                        NFL.A01(nfl, 418, i);
                        if (i == 0) {
                            strA00 = NFL.A00(nfl, e, str3);
                        } else {
                            if (i != 1) {
                                throw e;
                            }
                            strA00 = str3;
                        }
                        i++;
                    } else {
                        iA00 = apiErrorResult.A00();
                    }
                }
                NFL.A01(nfl, iA00, i);
                throw e;
            }
        } while (i < 3);
        return accountSwitchingAuthenticationResultA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AccountSwitchingAuthenticationResult A1g(FbUserSession fbUserSession, String str) {
        boolean z;
        boolean z2;
        boolean z3;
        ViewerContext viewerContext = (ViewerContext) AbstractC272018e.A05(98345);
        if (viewerContext != null) {
            AuthenticationResult authenticationResultCall = new C49014Nf1(this, viewerContext, str).call();
            boolean z4 = ((C34101G5h) this.A0k.get()).A02;
            C48087MtP c48087MtP = new C48087MtP("auth_messenger_page_to_admin_account_switch");
            c48087MtP.A03 = z4;
            return A03(authenticationResultCall, c48087MtP, fbUserSession, null, false, true);
        }
        AnonymousClass497 anonymousClass497 = this.A05;
        ViewerContext viewerContextAx1 = anonymousClass497.Ax1();
        ViewerContext viewerContextB4H = anonymousClass497.B4H();
        ViewerContext viewerContextBLm = anonymousClass497.BLm();
        boolean zA1X = AbstractC93744aC.A1X(viewerContextAx1, ViewerContext.A01);
        boolean zA1S = AnonymousClass001.A1S(viewerContextB4H);
        boolean zA1S2 = AnonymousClass001.A1S(viewerContextBLm);
        if (zA1X) {
            z = ConstantsKt.CAMERA_ID_FRONT.equals(viewerContextAx1.mUserId) ? false : true;
        }
        if (!zA1S || TextUtils.isEmpty(viewerContextB4H.mUserId)) {
            z2 = false;
        } else {
            z2 = true;
            if (ConstantsKt.CAMERA_ID_FRONT.equals(viewerContextB4H.mUserId)) {
            }
        }
        if (!zA1S2 || TextUtils.isEmpty(viewerContextBLm.mUserId)) {
            z3 = false;
        } else {
            z3 = true;
            if (ConstantsKt.CAMERA_ID_FRONT.equals(viewerContextBLm.mUserId)) {
            }
        }
        boolean z5 = z && z2 && viewerContextAx1.mUserId.equals(viewerContextB4H.mUserId);
        InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) this.A0t.get()).ACl("messenger_page_to_admin_switch_null_context_error", 817895563);
        interfaceC09250JqACl.A8d(ECE.A00(530), zA1X);
        interfaceC09250JqACl.A8d("hasPageAdminVC", zA1S);
        interfaceC09250JqACl.A8d(ECE.A00(532), zA1S2);
        interfaceC09250JqACl.A8d(ECE.A00(529), z);
        interfaceC09250JqACl.A8d("hasPageAdminId", z2);
        interfaceC09250JqACl.A8d(ECE.A00(531), z3);
        interfaceC09250JqACl.A8d("sameLoggedInUserAndPageAdminId", z5);
        interfaceC09250JqACl.report();
        throw AnonymousClass001.A0T("Logged in account should be a page for AUTH_MESSENGER_PAGE_TO_ADMIN_ACCOUNT_SWITCH operation");
    }

    public AccountSwitchingAuthenticationResult A1h(FbUserSession fbUserSession, String str, String str2) {
        if (AbstractC29281Ij.A0A(str) || AbstractC29281Ij.A0A(str2)) {
            throw AnonymousClass001.A0L("AccessToken and EIMU are required for IG account switch");
        }
        return A03(new AuthenticationResultImpl(new FacebookCredentials(str, str2, null, null, null, null, null, null, "", false), TriState.UNSET, str, null, null, null), new C48087MtP(C18M.A00(162)), fbUserSession, null, false, true);
    }

    public AccountSwitchingAuthenticationResult A1i(FbUserSession fbUserSession, String str, String str2) {
        ViewerContext viewerContextAx1 = this.A05.Ax1();
        if (viewerContextAx1 != ViewerContext.A01) {
            return A03(new AuthenticationResultImpl(new FacebookCredentials(str, str2, viewerContextAx1.mUserId, viewerContextAx1.mAuthToken, null, null, null, null, viewerContextAx1.A00, false), TriState.UNSET, str, null, null, null), new C48087MtP(C18M.A00(160)), fbUserSession, null, false, true);
        }
        throw AnonymousClass001.A0P("Viewer context should not be null when account switching");
    }

    public AccountSwitchingAuthenticationResult A1j(FbUserSession fbUserSession, String str, String str2) {
        A19();
        AuthenticationResult authenticationResultCall = new C49015Nf2(this, str, "sso_switch_account").call();
        A15();
        return A01(authenticationResultCall, this, fbUserSession, "auth_switch_accounts_sso", str2);
    }

    public AccountSwitchingAuthenticationResult A1k(FbUserSession fbUserSession, String str, String str2) {
        return A02(null, new C48087MtP("auth_switch_accounts_sso"), fbUserSession, str2, str, true, false);
    }

    public AccountSwitchingAuthenticationResult A1l(FbUserSession fbUserSession, String str, String str2) {
        return A01((AuthenticationResult) A0w(str).get(), this, fbUserSession, "auth_switch_accounts_sso", str2);
    }

    public AccountSwitchingAuthenticationResult A1m(FbUserSession fbUserSession, String str, String str2, String str3) {
        if (AbstractC29281Ij.A0A(str) || AbstractC29281Ij.A0A(str2)) {
            throw AnonymousClass001.A0L("Both Access Token and UserId are required for Horizon Account switch");
        }
        return A03(new AuthenticationResultImpl(new FacebookCredentials(str, str2, null, null, str3, null, null, null, null, false), null, str, null, null, null), new C48087MtP(C18M.A00(161)), fbUserSession, null, false, true);
    }

    public AccountSwitchingAuthenticationResult A1n(FbUserSession fbUserSession, String str, String str2, String str3) {
        AuthenticationResult authenticationResultCall;
        ViewerContext viewerContextAx1 = this.A05.Ax1();
        if (viewerContextAx1 != ViewerContext.A01 && viewerContextAx1.mIsPageContext) {
            viewerContextAx1 = (ViewerContext) AbstractC272018e.A05(98345);
        }
        C0M4 c0m4 = this.A0k;
        if (((C34101G5h) c0m4.get()).A03) {
            C49003Neq c49003Neq = new C49003Neq(this, str);
            authenticationResultCall = (AuthenticationResult) AbstractC44813L6s.A0Y(AbstractC44810L6p.A0F(c49003Neq.A01.A0Y), AbstractC44812L6r.A0W(), c49003Neq, c49003Neq.A00);
        } else {
            authenticationResultCall = new C49018Nf6(this, viewerContextAx1, str, str2, str3).call();
        }
        boolean z = ((C34101G5h) c0m4.get()).A02;
        C48087MtP c48087MtP = new C48087MtP("auth_messenger_page_account_switch");
        c48087MtP.A03 = z;
        return A03(authenticationResultCall, c48087MtP, fbUserSession, null, false, true);
    }

    public AccountSwitchingAuthenticationResult A1o(FbUserSession fbUserSession, String str, String str2, String str3) {
        return A03(new AuthenticationResultImpl(new FacebookCredentials(str, str2, null, null, str3, null, null, null, null, false), null, str, null, null, null), new C48087MtP("auth_messenger_soap_account_switch"), fbUserSession, null, false, true);
    }

    public ReauthResult A1p(String str) {
        return (ReauthResult) AbstractC44813L6s.A0Y(this.A0H, AbstractC44812L6r.A0W(), this, str);
    }

    public AuthenticationResult A1q(BrowserToNativeSSOCredentials browserToNativeSSOCredentials) {
        return A0C(new C49013Nf0(browserToNativeSSOCredentials, this, "browser_to_native_app_sso"));
    }

    public AuthenticationResult A1r(DeviceBasedLoginCredentials deviceBasedLoginCredentials) {
        String strA11 = AbstractC44812L6r.A11(this.A0f);
        AbstractC93764aE.A0i();
        return A0J(new C49016Nf4(deviceBasedLoginCredentials, this, null, strA11), null);
    }

    public AuthenticationResult A1s(NonceCredentials nonceCredentials) {
        return A0C(new C49004Ner(nonceCredentials, this));
    }

    public AuthenticationResult A1t(OpenIDLoginCredentials openIDLoginCredentials, Integer num, List list) {
        return A0C(new C49017Nf5(openIDLoginCredentials, this, num, "login_oauth", list));
    }

    public AuthenticationResult A1u(PasswordCredentials passwordCredentials) {
        AuthenticationResult authenticationResultCall = new C49019Nf7(passwordCredentials, this, null).call();
        FacebookCredentials facebookCredentials = ((AuthenticationResultImpl) authenticationResultCall).A00;
        String str = facebookCredentials.A07;
        String str2 = facebookCredentials.A06;
        C0M4 c0m4 = this.A0g;
        C48c c48cA0V = C18P.A0V(c0m4);
        C28051Cd c28051Cd = C1YC.A00;
        AbstractC22359AkK.A1Q(c48cA0V, c28051Cd);
        C1BN.A0B();
        A1M(str, str2);
        this.A06.A01();
        AuthenticationResult authenticationResultA0C = A0C(new C49002Nep(authenticationResultCall, this));
        AbstractC93754aD.A1G(C18N.A0Q(c0m4), c28051Cd);
        return authenticationResultA0C;
    }

    public AuthenticationResult A1v(PasswordCredentials passwordCredentials) {
        return A0C(new C49005Nes(passwordCredentials, this));
    }

    public AuthenticationResult A1w(PasswordCredentials passwordCredentials) throws C79183m8 {
        if (!A1U(passwordCredentials)) {
            return A0C(new C49019Nf7(passwordCredentials, this, null));
        }
        NFL nfl = (NFL) this.A0m.get();
        boolean zA1U = A1U(passwordCredentials);
        Preconditions.checkNotNull(passwordCredentials);
        String str = passwordCredentials.A03;
        String strA00 = str;
        if (zA1U) {
            strA00 = nfl.A02(str);
        }
        int iA00 = 0;
        AuthenticationResult authenticationResultA0E = null;
        int i = 0;
        do {
            try {
                C0M4 c0m4 = nfl.A01;
                L8B.A03(c0m4, i);
                authenticationResultA0E = A0E(new C49019Nf7(new PasswordCredentials(passwordCredentials.A01, passwordCredentials.A02, strA00, passwordCredentials.A04, passwordCredentials.A00), this, null), this);
                L8B.A04(c0m4, i);
                return authenticationResultA0E;
            } catch (C79183m8 e) {
                ApiErrorResult apiErrorResult = e.result;
                if (apiErrorResult != null) {
                    if (apiErrorResult.A00() == 418) {
                        NFL.A01(nfl, 418, i);
                        if (i == 0) {
                            strA00 = NFL.A00(nfl, e, str);
                        } else {
                            if (i != 1) {
                                throw e;
                            }
                            strA00 = str;
                        }
                        i++;
                    } else {
                        iA00 = apiErrorResult.A00();
                    }
                }
                NFL.A01(nfl, iA00, i);
                throw e;
            }
        } while (i < 3);
        return authenticationResultA0E;
    }

    public AuthenticationResult A1x(PasswordCredentials passwordCredentials) throws C79183m8 {
        if (!A1U(passwordCredentials)) {
            return A0I(new C49019Nf7(passwordCredentials, this, null), null, true);
        }
        C1BN.A0B();
        NFL nfl = (NFL) this.A0m.get();
        boolean zA1U = A1U(passwordCredentials);
        Preconditions.checkNotNull(passwordCredentials);
        String str = passwordCredentials.A03;
        String strA00 = str;
        if (zA1U) {
            strA00 = nfl.A02(str);
        }
        int iA00 = 0;
        AuthenticationResult authenticationResultA0F = null;
        int i = 0;
        do {
            try {
                C0M4 c0m4 = nfl.A01;
                L8B.A03(c0m4, i);
                authenticationResultA0F = A0F(new C49019Nf7(new PasswordCredentials(passwordCredentials.A01, passwordCredentials.A02, strA00, passwordCredentials.A04, passwordCredentials.A00), this, null), this);
                L8B.A04(c0m4, i);
                return authenticationResultA0F;
            } catch (C79183m8 e) {
                ApiErrorResult apiErrorResult = e.result;
                if (apiErrorResult != null) {
                    if (apiErrorResult.A00() == 418) {
                        NFL.A01(nfl, 418, i);
                        if (i == 0) {
                            strA00 = NFL.A00(nfl, e, str);
                        } else {
                            if (i != 1) {
                                throw e;
                            }
                            strA00 = str;
                        }
                        i++;
                    } else {
                        iA00 = apiErrorResult.A00();
                    }
                }
                NFL.A01(nfl, iA00, i);
                throw e;
            }
        } while (i < 3);
        return authenticationResultA0F;
    }

    public AuthenticationResult A1y(PasswordCredentials passwordCredentials) throws C79183m8 {
        if (!A1U(passwordCredentials)) {
            return A0C(new C49019Nf7(passwordCredentials, this, "messenger_registration_softmatch_result"));
        }
        NFL nfl = (NFL) this.A0m.get();
        boolean zA1U = A1U(passwordCredentials);
        Preconditions.checkNotNull(passwordCredentials);
        String str = passwordCredentials.A03;
        String strA00 = str;
        if (zA1U) {
            strA00 = nfl.A02(str);
        }
        int iA00 = 0;
        AuthenticationResult authenticationResultA0E = null;
        int i = 0;
        do {
            try {
                C0M4 c0m4 = nfl.A01;
                L8B.A03(c0m4, i);
                authenticationResultA0E = A0E(new C49019Nf7(new PasswordCredentials(passwordCredentials.A02, passwordCredentials.A01, strA00), this, "messenger_registration_softmatch_result"), this);
                L8B.A04(c0m4, i);
                return authenticationResultA0E;
            } catch (C79183m8 e) {
                ApiErrorResult apiErrorResult = e.result;
                if (apiErrorResult != null) {
                    if (apiErrorResult.A00() == 418) {
                        NFL.A01(nfl, 418, i);
                        if (i == 0) {
                            strA00 = NFL.A00(nfl, e, str);
                        } else {
                            if (i != 1) {
                                throw e;
                            }
                            strA00 = str;
                        }
                        i++;
                    } else {
                        iA00 = apiErrorResult.A00();
                    }
                }
                NFL.A01(nfl, iA00, i);
                throw e;
            }
        } while (i < 3);
        return authenticationResultA0E;
    }

    public AuthenticationResult A1z(PasswordCredentials passwordCredentials, String str, String str2) {
        return (AuthenticationResult) new C49011Ney(passwordCredentials, this, str, str2, null, null, null).call();
    }

    public AuthenticationResult A20(PasswordCredentials passwordCredentials, String str, String str2, String str3, String str4, String str5) {
        return A0C(new C49011Ney(passwordCredentials, this, str, str2, str3, str4, str5));
    }

    public AuthenticationResult A21(PasswordCredentials passwordCredentials, String str, String str2, String str3, String str4, String str5) throws C79183m8 {
        boolean zA1U = A1U(passwordCredentials);
        AbstractC93764aE.A0i();
        if (!zA1U) {
            return A0J(new C49019Nf7(passwordCredentials, this, str2, null, str3, str4, str5), str);
        }
        NFL nfl = (NFL) this.A0m.get();
        Preconditions.checkNotNull(passwordCredentials);
        Preconditions.checkNotNull(passwordCredentials);
        String str6 = passwordCredentials.A03;
        String strA02 = nfl.A02(str6);
        int iA00 = 0;
        AuthenticationResult authenticationResultA0G = null;
        int i = 0;
        do {
            try {
                C0M4 c0m4 = nfl.A01;
                L8B.A03(c0m4, i);
                authenticationResultA0G = A0G(new C49019Nf7(new PasswordCredentials(passwordCredentials.A02, passwordCredentials.A01, strA02), this, str2, null, str3, str4, null), this, str);
                L8B.A04(c0m4, i);
                return authenticationResultA0G;
            } catch (C79183m8 e) {
                ApiErrorResult apiErrorResult = e.result;
                if (apiErrorResult != null) {
                    if (apiErrorResult.A00() == 418) {
                        NFL.A01(nfl, 418, i);
                        if (i == 0) {
                            strA02 = NFL.A00(nfl, e, str6);
                        } else {
                            if (i != 1) {
                                throw e;
                            }
                            strA02 = str6;
                        }
                        i++;
                    } else {
                        iA00 = apiErrorResult.A00();
                    }
                }
                NFL.A01(nfl, iA00, i);
                throw e;
            }
        } while (i < 3);
        return authenticationResultA0G;
    }

    public AuthenticationResult A22(WorkUserSwitchCredentials workUserSwitchCredentials) {
        return A0B(workUserSwitchCredentials);
    }

    public AuthenticationResult A23(CreateMessengerAccountCredentials createMessengerAccountCredentials, InstagramUserInfo instagramUserInfo, String str, boolean z) {
        return A0C(new C49010Nex(this, createMessengerAccountCredentials, instagramUserInfo, str, z));
    }

    public AuthenticationResult A24(ConfirmedMessengerCredentials confirmedMessengerCredentials) {
        return A0C(new C49000Nen(this, confirmedMessengerCredentials));
    }

    public AuthenticationResult A25(ConfirmedMessengerOnlyUserCredentials confirmedMessengerOnlyUserCredentials) {
        return A0C(new C49001Neo(this, confirmedMessengerOnlyUserCredentials));
    }

    public AuthenticationResult A26(String str) {
        return A0C(new C49006Net(this, str));
    }

    public AuthenticationResult A27(String str) {
        return A0C(new C49015Nf2(this, str, "sso_login"));
    }

    public AuthenticationResult A28(String str) {
        return A0I(new C49015Nf2(this, str, "sso_login"), null, true);
    }

    public AuthenticationResult A29(String str) {
        return A0C(new C49015Nf2(this, str, "sso_auto_login"));
    }

    public AuthenticationResult A2B(String str, String str2) {
        return A0C(new C49007Neu(this, str, str2));
    }

    public AuthenticationResult A2C(String str, String str2) {
        AbstractC93764aE.A0i();
        return A0J(new C49015Nf2(this, str, "work_sso_login"), str2);
    }

    public AuthenticationResult A2D(String str, String str2, String str3) {
        return A0I(new C49008Nev(this, str, str2, str3), null, false);
    }

    public AuthenticationResult A2E(String str, String str2, String str3, String str4, String str5, String str6) {
        return A0C(new C49012Nez(this, str, str2, str3, str4, str5, str6));
    }

    public AuthCredentialCheckResult A2F(PasswordCredentials passwordCredentials, OpenIDCredential openIDCredential) throws C79183m8 {
        C1BN.A0B();
        NFL nfl = (NFL) this.A0m.get();
        Preconditions.checkNotNull(passwordCredentials);
        Preconditions.checkNotNull(passwordCredentials);
        String str = passwordCredentials.A03;
        String strA02 = nfl.A02(str);
        int iA00 = 0;
        AuthCredentialCheckResult authCredentialCheckResult = null;
        int i = 0;
        do {
            try {
                C0M4 c0m4 = nfl.A01;
                L8B.A03(c0m4, i);
                C1UK c1ukA0W = AbstractC44812L6r.A0W();
                InterfaceC93664a3 interfaceC93664a3A0F = AbstractC44810L6p.A0F(this.A0T);
                PasswordCredentials passwordCredentials2 = new PasswordCredentials(passwordCredentials.A02, C0RG.A01, strA02);
                C46792MPy c46792MPy = new C46792MPy();
                c46792MPy.A00 = passwordCredentials2;
                c46792MPy.A01 = openIDCredential;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                authCredentialCheckResult = (AuthCredentialCheckResult) AbstractC44810L6p.A0c(CallerContext.A09(NjO.class, __redex_internal_original_name), interfaceC93664a3A0F, c1ukA0W, c46792MPy);
                L8B.A04(c0m4, i);
                return authCredentialCheckResult;
            } catch (C79183m8 e) {
                ApiErrorResult apiErrorResult = e.result;
                if (apiErrorResult != null) {
                    if (apiErrorResult.A00() == 418) {
                        NFL.A01(nfl, 418, i);
                        if (i == 0) {
                            strA02 = NFL.A00(nfl, e, str);
                        } else {
                            if (i != 1) {
                                throw e;
                            }
                            strA02 = str;
                        }
                        i++;
                    } else {
                        iA00 = apiErrorResult.A00();
                    }
                }
                NFL.A01(nfl, iA00, i);
                throw e;
            }
        } while (i < 3);
        return authCredentialCheckResult;
    }

    public AuthIdentifyUserResult A2G(PasswordCredentials passwordCredentials, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) throws C79183m8 {
        NFL nfl = (NFL) this.A0m.get();
        Preconditions.checkNotNull(passwordCredentials);
        Preconditions.checkNotNull(passwordCredentials);
        String str2 = passwordCredentials.A03;
        String strA02 = nfl.A02(str2);
        int iA00 = 0;
        AuthIdentifyUserResult authIdentifyUserResult = null;
        int i = 0;
        do {
            try {
                C0M4 c0m4 = nfl.A01;
                L8B.A03(c0m4, i);
                C1UK c1ukA0W = AbstractC44812L6r.A0W();
                InterfaceC93664a3 interfaceC93664a3A0F = AbstractC44810L6p.A0F(this.A0Q);
                PasswordCredentials passwordCredentials2 = new PasswordCredentials(passwordCredentials.A02, C0RG.A01, strA02);
                MUB mub = new MUB();
                mub.A00 = passwordCredentials2;
                mub.A01 = str;
                mub.A04 = arrayList;
                mub.A02 = arrayList2;
                mub.A03 = arrayList3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                authIdentifyUserResult = (AuthIdentifyUserResult) AbstractC44810L6p.A0c(CallerContext.A09(NjO.class, __redex_internal_original_name), interfaceC93664a3A0F, c1ukA0W, mub);
                L8B.A04(c0m4, i);
                return authIdentifyUserResult;
            } catch (C79183m8 e) {
                ApiErrorResult apiErrorResult = e.result;
                if (apiErrorResult != null) {
                    if (apiErrorResult.A00() == 418) {
                        NFL.A01(nfl, 418, i);
                        if (i == 0) {
                            strA02 = NFL.A00(nfl, e, str2);
                        } else {
                            if (i != 1) {
                                throw e;
                            }
                            strA02 = str2;
                        }
                        i++;
                    } else {
                        iA00 = apiErrorResult.A00();
                    }
                }
                NFL.A01(nfl, iA00, i);
                throw e;
            }
        } while (i < 3);
        return authIdentifyUserResult;
    }

    public MsgrDeviceSharingFilterResult A2H(C46825MRp c46825MRp) {
        return (MsgrDeviceSharingFilterResult) AbstractC44813L6s.A0Y(AbstractC44810L6p.A0F(this.A0l), AbstractC44812L6r.A0W(), this, c46825MRp);
    }

    public UserTypeResult A2I(InstagramPasswordCredentials instagramPasswordCredentials) {
        OHR ohr = new OHR(this, instagramPasswordCredentials);
        InstagramPasswordCredentials instagramPasswordCredentials2 = ohr.A00;
        MOL mol = new MOL();
        mol.A00 = instagramPasswordCredentials2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return (UserTypeResult) AbstractC44813L6s.A0Y(ohr.A01.A0G, AbstractC44812L6r.A0W(), ohr, mol);
    }

    public UserTypeResult A2J(String str, String str2) {
        return new OHS(this, str, str2).call();
    }

    public ArrayList A2K(MUE mue) {
        return (ArrayList) AbstractC44813L6s.A0Y(AbstractC44810L6p.A0F(this.A0h), AbstractC44812L6r.A0W(), this, mue);
    }

    public /* synthetic */ void A2L(C48241Mxi c48241Mxi, C48411N3u c48411N3u, C48087MtP c48087MtP, FbUserSession fbUserSession, boolean z) {
        c48411N3u.A04(c48087MtP, fbUserSession, z);
        c48411N3u.A03(c48087MtP);
        c48241Mxi.A00("clear_user_data_done");
        A14();
    }

    public /* synthetic */ void A2M(C48411N3u c48411N3u) {
        try {
            c48411N3u.A06(A1P());
        } catch (Exception unused) {
        }
    }

    public void A2O(String str) {
        this.A0y.set(null);
        ListenableFuture listenableFutureSubmit = ((AnonymousClass469) this.A0i.get()).submit(new C49015Nf2(this, str, "sso_switch_account"));
        this.A0x.set(listenableFutureSubmit);
        C1E6.A0D(L9u.A00(listenableFutureSubmit, this, 1), listenableFutureSubmit);
    }

    public void A2P(String str, boolean z) {
        C1BN.A0B();
        A1O(z, A0z(str));
    }

    public /* synthetic */ void A2Q(List list, List list2) {
        list.clear();
        list2.clear();
        ((C467123s) this.A0P.get()).A00("login_complete");
    }
}
