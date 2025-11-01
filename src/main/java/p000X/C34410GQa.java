package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.util.launchtimeline.LaunchTimelineHelper$ProfileParam;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.oxygen.preloads.integration.install.profile.ProfileData;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaFederatedAnalyticsWorker;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.base.Preconditions;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.GQa */
/* loaded from: classes7.dex */
public final class C34410GQa {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C79Y A09;

    public static Uri A00(C34410GQa c34410GQa, String str) {
        return AbstractC93734aB.A0H(AbstractC10760Rg.A0x("https://", ((C3JO) C273418w.A0D(((C33956Fyp) c34410GQa.A03.get()).A00)).A00(), "/", str)).buildUpon().build();
    }

    public static G9P A01(C34410GQa c34410GQa) {
        return (G9P) c34410GQa.A06.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(FbUserSession fbUserSession, LaunchTimelineHelper$ProfileParam launchTimelineHelper$ProfileParam, C34410GQa c34410GQa, long j) throws NumberFormatException {
        boolean zA00;
        boolean z;
        boolean zA1Q;
        String strLocaleSafe;
        ListenableFuture listenableFutureA0C;
        A01(c34410GQa).A00("LaunchTimelineHelper", "Start openNonInAppProfile");
        C138826ep c138826ep = C138816eo.A05;
        if (!c138826ep.A01(c34410GQa.A00, fbUserSession) || !C18N.A1X(C1CO.A03(), 72342556528092028L)) {
            C0M4 c0m4 = c34410GQa.A02;
            c0m4.get();
            if (C45611zV.A08(c34410GQa.A00, j)) {
                if (C18N.A1V(C1DO.A0A, C1CO.A09(c34410GQa.A08), 36312814616713010L) && !((C45611zV) c0m4.get()).A0I()) {
                    A01(c34410GQa).A00("LaunchTimelineHelper", "Start redirectToInstallFbliteApp");
                    String str = ((FbUserSessionImpl) fbUserSession).A00;
                    C0M4 c0m42 = c34410GQa.A08;
                    GSW gsw = (GSW) c0m42.get();
                    Context context = gsw.A00;
                    AbstractC93744aC.A17(context);
                    if (!GLz.A02(context) || GSW.A03(gsw)) {
                        z = false;
                    } else {
                        z = true;
                        if (!GSW.A01(gsw)) {
                        }
                    }
                    if (z) {
                        GQA gqa = (GQA) c34410GQa.A05.get();
                        long j2 = Long.parseLong(str);
                        A22 a22 = A22.A01;
                        Integer num = C0RG.A00;
                        gqa.A02(a22.A01(num), "messenger_launch_timeline", "com.facebook.lite", AnonymousClass001.A15(), new String[]{"com.facebook.katana", "com.facebook.lite"}, j2);
                        Context context2 = c34410GQa.A00;
                        C34403GPs c34403GPs = new C34403GPs();
                        c34403GPs.A00 = context2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c34403GPs.A05 = "com.facebook.lite";
                        c34403GPs.A02 = true;
                        c34403GPs.A06 = "messenger_launch_timeline";
                        c34403GPs.A03 = 268435456;
                        c34403GPs.A0D = a22.A01(num);
                        c0m42.get();
                        C34403GPs.A01(c34403GPs);
                    } else {
                        C0M4 c0m43 = c34410GQa.A02;
                        C45611zV c45611zV = (C45611zV) c0m43.get();
                        Context context3 = c34410GQa.A00;
                        boolean z2 = true;
                        C24750yX.A0G(context3, 1);
                        if (C45611zV.A09(context3, c45611zV, "com.facebook.lite")) {
                            GQA gqa2 = (GQA) c34410GQa.A05.get();
                            long j3 = Long.parseLong(str);
                            String strA01 = A22.A01.A01(C0RG.A00);
                            JSONObject jSONObjectA15 = AnonymousClass001.A15();
                            GQA.A01(gqa2, "com.facebook.lite", jSONObjectA15, new String[]{"com.facebook.katana", "com.facebook.lite"});
                            C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(gqa2.A01), "oxygen_appmanager_redirect_to_google_play");
                            if (c62112rgA0A.isSampled()) {
                                ECJ.A11(c62112rgA0A, Long.valueOf(j3), jSONObjectA15, strA01, "messenger_launch_timeline");
                                Context context4 = gqa2.A00;
                                GLz.A00(context4, c62112rgA0A);
                                try {
                                    ApplicationInfo applicationInfo = context4.getPackageManager().getPackageInfo("com.facebook.lite", 0).applicationInfo;
                                    Preconditions.checkNotNull(applicationInfo);
                                    z2 = applicationInfo.enabled;
                                } catch (PackageManager.NameNotFoundException unused) {
                                }
                                c62112rgA0A.A5N("is_app_enabled_in_oxygen", Boolean.valueOf(z2));
                                c62112rgA0A.Beo();
                            }
                        } else {
                            c0m43.get();
                            C45611zV.A06(context3);
                        }
                    }
                    GSW gsw2 = (GSW) c0m42.get();
                    C48c c48cA0V = C18P.A0V(gsw2.A02);
                    c48cA0V.CkB(GSW.A03, C18P.A0D(gsw2.A01));
                    c48cA0V.commitImmediately();
                    return;
                }
            }
            if (GSW.A02((GSW) c34410GQa.A08.get()) && C18N.A1X(C1CO.A08(), 36323938588054490L)) {
                String str2 = ((FbUserSessionImpl) fbUserSession).A00;
                C0M4 c0m44 = c34410GQa.A08;
                if (GSW.A02((GSW) c0m44.get()) && C1CO.A0C(36323938588054490L)) {
                    GQA gqa3 = (GQA) c34410GQa.A05.get();
                    long j4 = Long.parseLong(str2);
                    A22 a222 = A22.A01;
                    Integer num2 = C0RG.A00;
                    gqa3.A02(a222.A01(num2), "messenger_launch_timeline", "com.facebook.lite", AnonymousClass001.A15(), new String[]{"com.facebook.katana", "com.facebook.lite"}, j4);
                    Context context5 = c34410GQa.A00;
                    C34403GPs c34403GPs2 = new C34403GPs();
                    c34403GPs2.A00 = context5;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c34403GPs2.A05 = "com.facebook.katana";
                    c34403GPs2.A02 = true;
                    c34403GPs2.A06 = "messenger_launch_timeline";
                    c34403GPs2.A03 = 268435456;
                    c34403GPs2.A0D = a222.A01(num2);
                    c0m44.get();
                    C34403GPs.A01(c34403GPs2);
                    GSW gsw3 = (GSW) c0m44.get();
                    C48c c48cA0V2 = C18P.A0V(gsw3.A02);
                    c48cA0V2.CkB(GSW.A03, C18P.A0D(gsw3.A01));
                    c48cA0V2.commitImmediately();
                    zA00 = true;
                } else {
                    zA00 = false;
                }
                A01(c34410GQa).A00("LaunchTimelineHelper", AbstractC10760Rg.A1D("Start maybeRedirectToFb4aInstallationAndDoNotLaunchProfile redirected: ", zA00));
            }
            String str3 = ((FbUserSessionImpl) fbUserSession).A00;
            zA1Q = C18P.A1Q(98344);
            G9P g9pA01 = A01(c34410GQa);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Start launchProfile isLoggedInUserPage: ");
            sbA0k.append(zA1Q);
            sbA0k.append(", isPage: ");
            boolean z3 = launchTimelineHelper$ProfileParam.A07;
            sbA0k.append(z3);
            sbA0k.append(", targetTab: ");
            g9pA01.A00("LaunchTimelineHelper", AnonymousClass001.A0b(launchTimelineHelper$ProfileParam.A01, sbA0k));
            String strA0v = C18N.A0v(C1CO.A08(), 36875803226800760L);
            String str4 = launchTimelineHelper$ProfileParam.A06;
            if (launchTimelineHelper$ProfileParam.A07) {
                FL7 fl7 = launchTimelineHelper$ProfileParam.A01;
                if (fl7 != null) {
                    String str5 = C33651cP.A0w;
                    String strName = fl7.name();
                    FLE fle = launchTimelineHelper$ProfileParam.A00;
                    strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str5, str4, strName, fle != null ? fle.name() : XplatRemoteAsset.UNKNOWN);
                } else {
                    strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(C33651cP.A0x, str4);
                }
            } else {
                strLocaleSafe = C24750yX.A03(new G1X(str4, "messenger").A00.build());
            }
            Uri uriA0H = AbstractC93734aB.A0H(strLocaleSafe);
            Uri uriA00 = A00(c34410GQa, launchTimelineHelper$ProfileParam.A06);
            Integer num3 = !Boolean.valueOf(z3).booleanValue() ? C0RG.A0D : C0RG.A0B;
            C45611zV c45611zV2 = (C45611zV) c34410GQa.A02.get();
            Context context6 = c34410GQa.A00;
            if (zA1Q) {
                listenableFutureA0C = c45611zV2.A0C(context6, uriA0H, uriA00, fbUserSession, num3);
            } else {
                C18Q.A0W(num3, context6, uriA0H);
                C24750yX.A0G(strA0v, 5);
                listenableFutureA0C = C45611zV.A05(context6, AbstractC93734aB.A0D(uriA0H), uriA0H, uriA00, fbUserSession, c45611zV2, num3, strA0v);
            }
            C1E6.A0C(c34410GQa.A01, new EJ7(c34410GQa, fbUserSession, str3, 10), listenableFutureA0C);
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("profile_data", new OpaqueParcelable(new ProfileData(launchTimelineHelper$ProfileParam.A02, launchTimelineHelper$ProfileParam.A06, launchTimelineHelper$ProfileParam.A05, "")));
        Context context7 = c34410GQa.A00;
        C24750yX.A0G(fbUserSession, 1);
        GvF gvF = new GvF();
        gvF.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        zA00 = c138826ep.A00(context7, bundleA0G, fbUserSession, gvF).A00(fbUserSession, new C34415GQg(MessengerPapayaFederatedAnalyticsWorker.POPULATION_NAME, launchTimelineHelper$ProfileParam.A04, "profile_view", launchTimelineHelper$ProfileParam.A03, "appmanager_unknown", "m4a_profile_view", "", ""));
        if (zA00) {
            return;
        }
        String str32 = ((FbUserSessionImpl) fbUserSession).A00;
        zA1Q = C18P.A1Q(98344);
        G9P g9pA012 = A01(c34410GQa);
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("Start launchProfile isLoggedInUserPage: ");
        sbA0k2.append(zA1Q);
        sbA0k2.append(", isPage: ");
        boolean z32 = launchTimelineHelper$ProfileParam.A07;
        sbA0k2.append(z32);
        sbA0k2.append(", targetTab: ");
        g9pA012.A00("LaunchTimelineHelper", AnonymousClass001.A0b(launchTimelineHelper$ProfileParam.A01, sbA0k2));
        String strA0v2 = C18N.A0v(C1CO.A08(), 36875803226800760L);
        String str42 = launchTimelineHelper$ProfileParam.A06;
        if (launchTimelineHelper$ProfileParam.A07) {
        }
        Uri uriA0H2 = AbstractC93734aB.A0H(strLocaleSafe);
        Uri uriA002 = A00(c34410GQa, launchTimelineHelper$ProfileParam.A06);
        if (!Boolean.valueOf(z32).booleanValue()) {
        }
        C45611zV c45611zV22 = (C45611zV) c34410GQa.A02.get();
        Context context62 = c34410GQa.A00;
        if (zA1Q) {
        }
        C1E6.A0C(c34410GQa.A01, new EJ7(c34410GQa, fbUserSession, str32, 10), listenableFutureA0C);
    }

    public void A03(C0X0 c0x0, FbUserSession fbUserSession, User user) throws NumberFormatException {
        A04(c0x0, fbUserSession, user, new ContextualProfileLoggingData(null, RegularImmutableMap.A03, "", "", false));
    }

    public void A04(C0X0 c0x0, FbUserSession fbUserSession, User user, ContextualProfileLoggingData contextualProfileLoggingData) throws NumberFormatException {
        LaunchTimelineHelper$ProfileParam launchTimelineHelper$ProfileParamA00;
        A01(this).A00("LaunchTimelineHelper", AbstractC165597oP.A00(384));
        Preconditions.checkNotNull(user);
        UserKey userKey = user.A0n;
        Preconditions.checkNotNull(userKey);
        Preconditions.checkArgument(C18O.A1W(userKey.type, EnumC27841Bf.FACEBOOK));
        if (user.A0B()) {
            A01(this).A00("LaunchTimelineHelper", "Start gotoBotProfile");
            if (AbstractC30195ECn.A00().A00.A00.AYQ() != null) {
                String str = user.A17;
                C59829TyL c59829TyL = new C59829TyL(3, contextualProfileLoggingData, user, fbUserSession, this, c0x0);
                C24750yX.A0G(str, 2);
                MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(AbstractC165627oS.A0L().A02(), 66655);
                Executor executorA18 = ECI.A18();
                long j = Long.parseLong(str);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, C35681Gye.A00(mailboxFeature, mailboxFutureImplA04, 3, j), false);
                mailboxFutureImplA04.addResultCallback(executorA18, new ECr((Function1) c59829TyL, 12));
                return;
            }
            return;
        }
        if (user.A0D()) {
            String str2 = userKey.f3830id;
            PicSquare picSquareA04 = user.A04();
            String strA0z = AbstractC22353AkE.A0z(user);
            launchTimelineHelper$ProfileParamA00 = new LaunchTimelineHelper$ProfileParam();
            launchTimelineHelper$ProfileParamA00.A06 = str2;
            launchTimelineHelper$ProfileParamA00.A07 = true;
            launchTimelineHelper$ProfileParamA00.A01 = null;
            launchTimelineHelper$ProfileParamA00.A00 = null;
            launchTimelineHelper$ProfileParamA00.A03 = contextualProfileLoggingData.A02;
            launchTimelineHelper$ProfileParamA00.A04 = contextualProfileLoggingData.A03;
            launchTimelineHelper$ProfileParamA00.A02 = picSquareA04;
            launchTimelineHelper$ProfileParamA00.A05 = strA0z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            launchTimelineHelper$ProfileParamA00 = LaunchTimelineHelper$ProfileParam.A00(user.A04(), contextualProfileLoggingData, userKey.f3830id, AbstractC22353AkE.A0z(user));
        }
        this.A09.A0A(c0x0, launchTimelineHelper$ProfileParamA00, C18M.A00(37));
    }
}
