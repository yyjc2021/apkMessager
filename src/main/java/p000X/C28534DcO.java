package p000X;

import android.content.Context;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Handler;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityTopic;
import com.facebook.messaging.communitymessaging.invitelink.joinv2.graphqlfetcher.C0130x90520c17;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.plugins.insights.insightsdashboardentrypointitemsupplier.InsightsDashboardEntryPointItemSupplierImplementation;
import com.facebook.messaging.communitymessaging.plugins.takedowns.bottomsheet.ChatTakedownBottomSheetDialogFragment;
import com.facebook.messaging.communitymessaging.plugins.takedowns.bottomsheet.ChatTakedownBottomSheetModel;
import com.facebook.messaging.friending.immersiveprofile.fragment.ImmersiveProfileBottomSheetFragment;
import com.facebook.messaging.friending.jewel.bottomsheet.JewelFriendRequestActionsBottomSheetFragment;
import com.facebook.messaging.media.download.params.response.DownloadedMedia;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.media.viewer.gridview.MediaGridViewFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.customization.theme.creation.CustomThemeCreationFragment;
import com.facebook.messaging.profile.bottomsheet.dialog.UnfriendBottomSheetDialogFragment;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.presence.api.model.ColorFilterGlobalSetting;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.lang.ref.Reference;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.DcO */
/* loaded from: classes6.dex */
public final class C28534DcO implements C4LW {

    /* renamed from: $t */
    public final int f1395$t;
    public final Object A00;

    public C28534DcO(Object obj, int i) {
        this.f1395$t = i;
        this.A00 = obj;
    }

    public static C28534DcO A00(Object obj, int i) {
        return new C28534DcO(obj, i);
    }

    public static Object A01(C28534DcO c28534DcO, Object obj) {
        C24750yX.A0G(obj, 0);
        return c28534DcO.A00;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        String str;
        String str2;
        String str3;
        String str4;
        C22G c22gA0G;
        MutableLiveData mutableLiveData;
        Object obj;
        Function1 function1;
        boolean z;
        String str5;
        C2JG c2jg;
        Function1 function12;
        switch (this.f1395$t) {
            case 0:
                C18P.A0O().softReport("GamingLoginNativeToSSubmitHelper", "Submit ToS failure on Native ToS", th);
                ((E77) this.A00).CPd(false, th != null ? AbstractC22810u3.A00(th) : null);
                return;
            case 1:
            case 5:
            case 15:
            case 16:
            case 21:
            case 30:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case 66:
            case 67:
            case 71:
            case 74:
            case 75:
            default:
                return;
            case 2:
                ((AbstractC62992t9) this.A00).set(null);
                return;
            case 3:
                C24750yX.A0G(th, 0);
                str = "AdvancedCryptoSessionRepository";
                str2 = "Failed to fetch peer devices";
                C18960nH.A0H(str, str2, th);
                return;
            case 4:
                C24750yX.A0G(th, 0);
                str = "AdvancedCryptoSessionRepository";
                str2 = "Failed to remove peer device";
                C18960nH.A0H(str, str2, th);
                return;
            case 6:
                C23126Axd c23126Axd = ((C27219Cqo) this.A00).A02;
                C27100Cor c27100Cor = (C27100Cor) c23126Axd.A05.getValue();
                C0M4 c0m4 = c27100Cor.A01.A00;
                QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c0m4);
                int i = c27100Cor.A00;
                quickPerformanceLoggerA0W.markerAnnotate(744820896, i, "fail_reason", "upload");
                C18N.A0W(c0m4).markerEnd(744820896, i, (short) 3);
                c22gA0G = (C22G) c23126Axd.A03.getValue();
                mutableLiveData = c23126Axd.A00;
                obj = CK5.A02;
                c22gA0G.A00(mutableLiveData, obj);
                return;
            case 7:
                C6T c6t = (C6T) this.A00;
                c6t.A02 = null;
                c6t.A05 = true;
                return;
            case 8:
                C27221Cqq.A00((C27221Cqq) this.A00, C18N.A0g());
                return;
            case 9:
                C119775kl.A00((C119775kl) this.A00, false);
                return;
            case 10:
                C27514CwW.A00((C27514CwW) this.A00, C18N.A0g());
                return;
            case 11:
                C27515CwX.A00((C27515CwX) this.A00, C18N.A0g());
                return;
            case 12:
                Iterator it = ((C26180CWl) this.A00).A02.iterator();
                if (it.hasNext()) {
                    it.next();
                    throw AnonymousClass001.A0R("onUserAcknowledgedBYOSBannerResult");
                }
                return;
            case 13:
                C21345AIb c21345AIb = (C21345AIb) this.A00;
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(c21345AIb.A00);
                ThreadKey threadKey = c21345AIb.A02;
                interfaceC875145mA00.DA5(AbstractC26292Cb1.A00(AbstractC93734aB.A15(threadKey), "The page", threadKey.A0w(), true), "b2p_call_consent_content_tag");
                return;
            case 14:
                AbstractC165607oQ.A1D(((CUT) this.A00).A00, 2132019711, 0);
                return;
            case 17:
                function1 = (Function1) this.A00;
                z = false;
                AbstractC165617oR.A1Z(function1, z);
                return;
            case 18:
                C23347B4s c23347B4s = ((C26800Cjl) this.A00).A00;
                LithoView lithoView = c23347B4s.A01;
                str5 = "lithoView";
                if (lithoView != null) {
                    lithoView.A10(C23347B4s.A01(AbstractC22352AkD.A0O(lithoView), c23347B4s));
                    if (c23347B4s.A04 == null) {
                        str5 = "alertDialogBuilderFactory";
                    } else {
                        C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(c23347B4s.requireContext(), c23347B4s.A07);
                        c23061AwOA0U.A0M(2132022355);
                        c23061AwOA0U.A05(2132031078);
                        c23061AwOA0U.A0D(DCE.A00, 2132031072);
                        c23061AwOA0U.A03();
                        D4P d4p = c23347B4s.A03;
                        if (d4p != null) {
                            C0K4 c0k4 = c23347B4s.A09;
                            D4P.A00(d4p, th != null ? th.getMessage() : null, null, 18, AbstractC165627oS.A00(c23347B4s.A05 ? 1 : 0), AbstractC22357AkI.A0B((Community) c0k4.getValue()), AbstractC22358AkJ.A09((Community) c0k4.getValue()), AbstractC22362AkN.A05(c23347B4s.A06));
                            return;
                        }
                        str5 = "communityProfileLogger";
                    }
                }
                C24750yX.A0O(str5);
                throw C0RU.createAndThrow();
            case 19:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                ((Function1) this.A00).invoke(null);
                return;
            case 20:
                C24750yX.A0G(th, 0);
                C18960nH.A0I("CommunityMessagingJoinFlowHandler", "Failed to fetch friends and chats information", th);
                ((AbstractC62992t9) this.A00).set(null);
                return;
            case 22:
                ChatTakedownBottomSheetDialogFragment chatTakedownBottomSheetDialogFragment = (ChatTakedownBottomSheetDialogFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                C24750yX.A0C(chatTakedownBottomSheetDialogFragment.A1d().A0A);
                chatTakedownBottomSheetDialogFragment.A1d().A11(ChatTakedownBottomSheetDialogFragment.A06(chatTakedownBottomSheetDialogFragment, false));
                return;
            case 23:
                C78353kW c78353kW = C78343kV.A03;
                if (th == null) {
                    throw AnonymousClass001.A0O();
                }
                c78353kW.A02("CoplaySetArmadilloDisclaimerOptOutStatsuMutationHandler", "Armadillo status mutation failed with an exception.", th, C18N.A1Z());
                return;
            case 24:
            case 25:
            case 26:
            case 28:
                C24750yX.A0G(th, 0);
                return;
            case 27:
            case 29:
                z = false;
                C24750yX.A0G(th, 0);
                function1 = (Function1) this.A00;
                AbstractC165617oR.A1Z(function1, z);
                return;
            case 31:
                C27376Ctp c27376Ctp = (C27376Ctp) A01(this, th);
                DMR dmrA0T = AbstractC22356AkH.A0T(c27376Ctp.A0B);
                FbUserSession fbUserSession = c27376Ctp.A02;
                dmrA0T.A08("PIN_RESET_SEND_NOTIFICATION_FAILURE");
                AbstractC22356AkH.A0T(c27376Ctp.A0B).A03(fbUserSession, "PIN_RESET_SEND_NOTIFICATION_ERROR_MESSAGE", String.valueOf(th.getMessage()));
                AbstractC22356AkH.A0T(c27376Ctp.A0B).A03(fbUserSession, "PIN_RESET_SEND_NOTIFICATION_ERROR_CAUSE", String.valueOf(th.getCause()));
                C27376Ctp.A00(c27376Ctp);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c2jg = (C2JG) this.A00;
                function12 = C29860Dzf.A00;
                c2jg.A05(function12);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                ((InterfaceC09350Kg) A01(this, th)).resumeWith(AbstractC22352AkD.A0u(th));
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C24750yX.A0G(th, 0);
                str = "BirthdaySparkComposerMessageSender";
                str2 = "Send message failure";
                C18960nH.A0H(str, str2, th);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C25705C6c c25705C6c = (C25705C6c) this.A00;
                c25705C6c.A03 = false;
                c25705C6c.Bqr();
                C34123G7z c34123G7z = c25705C6c.A01;
                if (c34123G7z != null) {
                    c34123G7z.A00();
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
                ((OWE) this.A00).DDQ();
                return;
            case 45:
                MediaViewFragment mediaViewFragment = (MediaViewFragment) A01(this, th);
                C273418w.A06(mediaViewFragment.A16).softReport("MediaViewFragment", "Could not save video to storage for sharing", th);
                AbstractC22363AkO.A1P(mediaViewFragment);
                return;
            case 46:
                MediaGridViewFragment mediaGridViewFragment = (MediaGridViewFragment) this.A00;
                if (mediaGridViewFragment.A01 != null) {
                    AbstractC165617oR.A1T(AbstractC22359AkK.A0s(mediaGridViewFragment.requireContext()), 2132022332);
                    return;
                } else {
                    str5 = "fbUserSession";
                    C24750yX.A0O(str5);
                    throw C0RU.createAndThrow();
                }
            case 47:
                str3 = "MemoriesHiddenThreadsFetcher";
                str4 = "Failed to hide thread";
                C18960nH.A0G(str3, str4);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                str3 = "MemoriesHiddenThreadsFetcher";
                str4 = "Failed to unhide thread";
                C18960nH.A0G(str3, str4);
                return;
            case 49:
                C24750yX.A0G(th, 0);
                str = "SecurityAlertsViewModel";
                str2 = "Failed to fetch unread security alerts on init";
                C18960nH.A0H(str, str2, th);
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                C24750yX.A0G(th, 0);
                str = "SecurityAlertsViewModel";
                str2 = "Failed to fetch peer devices";
                C18960nH.A0H(str, str2, th);
                return;
            case 51:
                C24750yX.A0G(th, 0);
                str = "SecurityAlertsViewModel";
                str2 = "Failed to get total security alerts count";
                C18960nH.A0H(str, str2, th);
                return;
            case 52:
                C24750yX.A0G(th, 0);
                str = "SecurityAlertsViewModel";
                str2 = "Failed to fetch unread security alerts";
                C18960nH.A0H(str, str2, th);
                return;
            case 53:
                C18960nH.A0E(C76.__redex_internal_original_name, "Failed to set message expiration setting");
                return;
            case 54:
            case 55:
                D4h d4h = (D4h) this.A00;
                d4h.A08.invoke();
                C27522Cwe c27522Cwe = (C27522Cwe) C273418w.A0D(d4h.A05);
                Fragment fragment = d4h.A01;
                c27522Cwe.A00(fragment.mView, AbstractC165627oS.A0o(d4h.A04));
                FragmentActivity activity = fragment.getActivity();
                if (activity != null) {
                    AbstractC27672Czh.A01(activity);
                    return;
                }
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                CustomThemeCreationFragment customThemeCreationFragment = (CustomThemeCreationFragment) A01(this, th);
                boolean zIsAdded = customThemeCreationFragment.isAdded();
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                if (zIsAdded) {
                    C27309CsP c27309CsP = customThemeCreationFragment.A00;
                    if (c27309CsP != null) {
                        ((EEN) C273418w.A0D(c27309CsP.A04.A00)).A00(c27309CsP.A00, 2132021250);
                    }
                    customThemeCreationFragment.A10();
                    return;
                }
                return;
            case 57:
                ((AnonymousClass794) this.A00).A09(new BTR((List) null, 3));
                return;
            case 58:
                ((AbstractC62992t9) A01(this, th)).setException(th);
                return;
            case 59:
                ((DWt) this.A00).A03.A00(false);
                return;
            case 60:
                InterfaceC30122E9i interfaceC30122E9i = ((UnfriendBottomSheetDialogFragment) this.A00).A03;
                if (interfaceC30122E9i != null) {
                    interfaceC30122E9i.C7A(C1CQ.ARE_FRIENDS);
                    return;
                }
                return;
            case 61:
                C23134Axl.A00((C23134Axl) this.A00, false);
                return;
            case 62:
                C24750yX.A0G(th, 0);
                str = "protect_ip_address_setting_fragment";
                str2 = "Failed to fetch IP address protection setting";
                C18960nH.A0H(str, str2, th);
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                AbstractC22356AkH.A1U(((C27846D9n) this.A00).A02, C18N.A0g());
                return;
            case 64:
                C24750yX.A0G(th, 0);
                th.getMessage();
                ((Function3) this.A00).invoke(false, null, null);
                return;
            case 65:
                ((D9E) this.A00).A0H = false;
                return;
            case 68:
                CXp cXp = (CXp) this.A00;
                c22gA0G = AbstractC22357AkI.A0G(cXp.A08);
                mutableLiveData = cXp.A04;
                obj = CJY.A02;
                c22gA0G.A00(mutableLiveData, obj);
                return;
            case 69:
                C26197CYd c26197CYd = (C26197CYd) this.A00;
                c22gA0G = AbstractC22357AkI.A0G(c26197CYd.A03);
                mutableLiveData = c26197CYd.A01;
                obj = EnumC25924CJw.A03;
                c22gA0G.A00(mutableLiveData, obj);
                return;
            case 70:
                AbstractC165607oQ.A1D(((C41681s6) this.A00).A0C, 2132023194, 0);
                return;
            case 72:
                C24750yX.A0G(th, 0);
                C18960nH.A0Q("MsysGlobalColorFilterSettingManager", th, "globalColorFilterSettingManager.fetchGlobalSetting() failed");
                return;
            case 73:
                c2jg = ((C27189CqK) this.A00).A01;
                function12 = E20.A00;
                c2jg.A05(function12);
                return;
            case 76:
                C27857DAn c27857DAn = (C27857DAn) this.A00;
                AbstractC22356AkH.A1W(c27857DAn.A0J);
                c27857DAn.A0J = null;
                C27857DAn.A03(c27857DAn, C17700kr.A00, false, true);
                return;
            case 77:
                C27857DAn c27857DAn2 = (C27857DAn) this.A00;
                AbstractC22356AkH.A1W(c27857DAn2.A0I);
                c27857DAn2.A0I = null;
                C27857DAn.A02(c27857DAn2, C17700kr.A00, false);
                return;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:1004:0x00c6, code lost:
    
        if (r0 != false) goto L1005;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1055:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:1078:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:1080:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:1082:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:1106:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:1361:0x08e4  */
    /* JADX WARN: Removed duplicated region for block: B:1427:0x0b6c  */
    /* JADX WARN: Removed duplicated region for block: B:1469:0x0c3d  */
    /* JADX WARN: Removed duplicated region for block: B:1663:0x1036  */
    /* JADX WARN: Removed duplicated region for block: B:1738:0x1172  */
    /* JADX WARN: Removed duplicated region for block: B:1893:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1897:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:995:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:998:0x00a6  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws NumberFormatException {
        String strA0t;
        String str;
        HT4 ht4;
        HT4 ht4A0J;
        E77 e77;
        boolean z;
        HT4 ht42;
        TreeJNI treeJNIA0L;
        String strA0t2;
        HT4 ht43;
        HT4 ht4A0J2;
        HT4 ht44;
        TreeJNI treeJNIA0L2;
        HT4 ht45;
        TreeJNI treeJNIA0L3;
        HT4 ht46;
        TreeJNI treeJNIA0L4;
        HT4 ht47;
        TreeJNI treeJNIA0L5;
        List list;
        HT4 ht48;
        HT4 ht4A0J3;
        EnumC34131dQ enumC34131dQ;
        HT4 ht49;
        HT4 ht4A0J4;
        HT4 ht4A0K;
        HT4 ht4A0J5;
        TreeJNI treeJNIA0L6;
        C2JG c2jg;
        Function1 function1A00;
        String str2;
        String str3;
        HT4 ht410;
        TreeJNI treeJNIA0L7;
        HT4 ht411;
        TreeJNI treeJNIA0L8;
        Long lValueOf;
        ThreadThemeInfo threadThemeInfo;
        ThreadThemeInfo threadThemeInfo2;
        String strA0t3;
        HT4 ht4A0J6;
        HT4 ht412;
        HT4 ht4A0J7;
        HT4 ht413;
        TreeJNI treeJNIA0L9;
        Function1 function1;
        HT4 ht414;
        HT4 ht4A0F;
        HT4 ht4A0J8;
        String strA0t4;
        HT4 ht415;
        TreeJNI treeJNIA0L10;
        C119785km c119785km;
        MutableLiveData mutableLiveData;
        HT4 ht416;
        HT4 ht4A0J9;
        HT4 ht4A0J10;
        HT4 ht417;
        String strA0n;
        String str4;
        String str5;
        FbUserSession fbUserSession;
        HT4 ht4A0F2;
        HT4 ht4A0J11;
        HT4 ht418;
        HT4 ht4A0J12;
        HT4 ht419;
        HT4 ht4A0J13;
        HT4 ht4A0J14;
        HT4 ht420;
        TreeJNI treeJNIA0L11;
        HT4 ht421;
        TreeJNI treeJNIA0L12;
        HT4 ht422;
        TreeJNI treeJNIA0L13;
        LithoView lithoViewA1d;
        C1GB c1gbA01;
        HT4 ht423;
        HT4 ht4A0J15;
        MutableLiveData mutableLiveData2;
        ThreadKey threadKey;
        C1289265n c1289265n;
        EnumC28021Bz enumC28021Bz;
        MessageDeepLinkInfo messageDeepLinkInfo;
        String str6;
        C26901ClQ c26901ClQ;
        BQH bqh;
        Object obj2;
        C0K4 c0k4;
        HT4 ht424;
        TreeJNI treeJNIA0O;
        ImmutableList immutableListA0q;
        Summary summary;
        boolean z2;
        HT4 ht425;
        HT4 ht4A0F3;
        HT4 ht4A0J16;
        HT4 ht426;
        HT4 ht4A0N;
        HT4 ht427;
        HT4 ht4A0O;
        HT4 ht4A0J17;
        HT4 ht4A0K2;
        BKO bko;
        C23923BRa c23923BRaA00;
        HT4 ht428;
        HT4 ht4A0F4;
        HT4 ht4A0J18;
        ArrayList arrayListA0t;
        HT4 ht429;
        String strA0n2;
        HT4 ht430;
        HT4 ht4A0J19;
        C27194CqP c27194CqP;
        HT4 ht431;
        String strA0n3;
        HT4 ht432;
        HT4 ht4A0J20;
        Object obj3;
        C22G c22g;
        String str7;
        D4P d4p;
        Number number;
        C22G c22g2;
        Object obj4 = obj;
        Object obj5 = obj4;
        switch (this.f1395$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj4;
                if (abstractC1519679d == null || (ht42 = (HT4) abstractC1519679d.A03) == null || (treeJNIA0L = ht42.A0L(2070258467, C23418B7n.class, -1004026441)) == null) {
                    e77 = (E77) this.A00;
                    z = false;
                } else {
                    z = true;
                    if (AbstractC22353AkE.A1X(treeJNIA0L)) {
                        e77 = (E77) this.A00;
                    }
                }
                e77.CPd(z, null);
                return;
            case 1:
            case 9:
            case 32:
            case 60:
            default:
                return;
            case 2:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj4;
                strA0t2 = (abstractC1519679d2 == null || (ht43 = (HT4) abstractC1519679d2.A03) == null || (ht4A0J2 = C18N.A0J(ht43, B85.class, 708611722, 626271217)) == null) ? null : ht4A0J2.A0t(1803565173);
                ((AbstractC62992t9) this.A00).set(strA0t2);
                return;
            case 3:
            case 4:
                if (obj == null || (mutableLiveData = (c119785km = (C119785km) this.A00).A00) == null) {
                    return;
                }
                AbstractC22360AkL.A13(mutableLiveData, c119785km.A02, obj4);
                return;
            case 5:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj4;
                if (abstractC1519679d3 == null || (ht416 = (HT4) abstractC1519679d3.A03) == null || (ht4A0J9 = C18N.A0J(ht416, BA1.class, 1710227519, -1124312698)) == null || (ht4A0J10 = C18N.A0J(ht4A0J9, BA0.class, 100551375, -1452937800)) == null || (ht417 = (HT4) ht4A0J10.A0R(C23482B9z.class, -1420408680)) == null || (strA0n = ht417.A0n()) == null) {
                    return;
                }
                C27560CxZ c27560CxZ = ((C26763CjA) this.A00).A00;
                c27560CxZ.A0A = strA0n;
                c27560CxZ.A08.DJE();
                return;
            case 6:
                C30333EIp c30333EIp = (C30333EIp) obj4;
                Throwable th = null;
                if (c30333EIp != null) {
                    MediaUploadResult mediaUploadResult = c30333EIp.A00;
                    if (mediaUploadResult != null && (str4 = mediaUploadResult.A08) != null) {
                        C27219Cqo c27219Cqo = (C27219Cqo) this.A00;
                        C23126Axd c23126Axd = c27219Cqo.A02;
                        C27100Cor c27100Cor = (C27100Cor) c23126Axd.A05.getValue();
                        C273418w.A0C(c27100Cor.A01).markerPoint(744820896, c27100Cor.A00, "UPLOADED");
                        FbUserSession fbUserSession2 = c27219Cqo.A01;
                        C273418w c273418wA0L = AbstractC165647oU.A0L(c23126Axd.A02, 82840);
                        CTC ctc = (CTC) c23126Axd.A04.getValue();
                        CwV cwV = new CwV(fbUserSession2, c273418wA0L, c23126Axd);
                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                        graphQlQueryParamSetA0U.A06("client_mutation_id", "");
                        String str8 = ((FbUserSessionImpl) fbUserSession2).A00;
                        graphQlQueryParamSetA0U.A06("actor_id", str8);
                        graphQlQueryParamSetA0U.A06("existing_photo_id", str4);
                        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BA5.class, "ProfilePictureWithUploadedMutation", null, null, "fbandroid", 166665251, 0, 3849110728L, 3849110728L, false, true));
                        ((C95214d3) C273418w.A0D(ctc.A02)).A0C();
                        ((C95214d3) C273418w.A0D(ctc.A02)).A09(fbUserSession2, new C28014DIl(cwV, 11), new C28018DIp(cwV, 11), c99824lLA02, "ProfilePictureWithUploadedMutation", C273418w.A0E(ctc.A01));
                        if (AbstractC22359AkK.A1U(c23126Axd.A01)) {
                            RectF rectF = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
                            CSD csd = (CSD) c23126Axd.A07.getValue();
                            EZI ezi = new EZI(54);
                            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, Double.valueOf(rectF.left), "x");
                            C06T.A00(c06tA0Q, Double.valueOf(rectF.top), "y");
                            C06T.A00(c06tA0Q, Double.valueOf(rectF.height()), Property.ICON_TEXT_FIT_HEIGHT);
                            C06T.A00(c06tA0Q, Double.valueOf(rectF.width()), Property.ICON_TEXT_FIT_WIDTH);
                            AbstractC22354AkF.A1B(c06tA0Q, ezi, "scaled_crop_rect");
                            ezi.A0A("profile_pic_method", "UPLOAD");
                            ezi.A0A("existing_photo_id", str4);
                            ezi.A0A("profile_id", str8);
                            ezi.A0A("profile_pic_source", "MESSENGER");
                            ezi.A07("suppress_stories", false);
                            ezi.A07("has_umg", false);
                            GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                            graphQlQueryParamSetA0U2.A01(ezi, "input");
                            C84803wu c84803wu = new C84803wu(BA3.class, "FBProfilePictureSetMutation", null, "input", "fbandroid", -540588904, 96, 2030260271L, 2030260271L, false, true);
                            AbstractC22362AkN.A1K(graphQlQueryParamSetA0U2, c84803wu);
                            C273418w.A0J(csd.A01, new C28516Dc6(2), AbstractC22359AkK.A0t(fbUserSession2, new C99824lL(c84803wu)));
                            return;
                        }
                        return;
                    }
                    th = c30333EIp.A06;
                }
                onFailure(th);
                return;
            case 7:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) obj4;
                C6T c6t = (C6T) this.A00;
                C2CD c2cdA01 = null;
                c6t.A02 = null;
                if (abstractC1519679d4 != null) {
                    HT4 ht433 = (HT4) abstractC1519679d4.A03;
                    if (ht433 != null && (ht4A0F2 = AbstractC165607oQ.A0F(ht433, BAA.class, -1901114163)) != null && (ht4A0J11 = C18N.A0J(ht4A0F2, BA9.class, 92645877, -1378727517)) != null && (ht418 = (HT4) ht4A0J11.A0N(BA8.class, -1550527863)) != null) {
                        if (ht418.A0L(-664008627, BA7.class, -638863880) != null) {
                            HT4 ht4A0F5 = AbstractC165607oQ.A0F(ht433, BAA.class, -1901114163);
                            if (ht4A0F5 == null || (ht4A0J12 = C18N.A0J(ht4A0F5, BA9.class, 92645877, -1378727517)) == null || (ht419 = (HT4) ht4A0J12.A0N(BA8.class, -1550527863)) == null || (ht4A0J13 = C18N.A0J(ht419, BA7.class, -664008627, -638863880)) == null || (ht4A0J14 = C18N.A0J(ht4A0J13, BA6.class, -935700189, -160144866)) == null) {
                                c6t.A05 = true;
                            } else {
                                String strA0n4 = ht4A0J14.A0n();
                                if (strA0n4 != null && strA0n4.length() != 0) {
                                    c2cdA01 = C2CD.A01(strA0n4);
                                }
                                c6t.A02 = c2cdA01;
                                c6t.A05 = c2cdA01 == null;
                                c6t.A04 = true;
                                CVE cve = c6t.A03;
                                if (cve != null) {
                                    AbstractC22357AkI.A1V(cve.A03);
                                }
                                c6t.A03 = null;
                            }
                        }
                        c6t.A1d();
                        return;
                    }
                    c6t.A04 = false;
                    Context context = c6t.getContext();
                    if (context != null) {
                        c6t.A07.getValue();
                        if (C18N.A1X(C1CO.A08(), 36320498312823228L)) {
                            Context contextRequireContext = c6t.requireContext();
                            FbUserSession fbUserSession3 = c6t.A00;
                            if (fbUserSession3 != null) {
                                C22445All c22445All = new C22445All(c6t, 20);
                                CVE cve2 = new CVE();
                                cve2.A00 = contextRequireContext;
                                cve2.A01 = fbUserSession3;
                                cve2.A02 = c22445All;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c6t.A03 = cve2;
                                C273418w c273418wA00 = AbstractC29061Hl.A00(contextRequireContext, fbUserSession3, 67685);
                                InterfaceC880948m interfaceC880948m = cve2.A03;
                                if (interfaceC880948m != null) {
                                    interfaceC880948m.ADv(null);
                                }
                                cve2.A03 = AbstractC42681u7.A02(null, null, new C29046Dm8(c273418wA00, cve2, null, 17), AbstractC93754aD.A10(), 3);
                                fbUserSession = c6t.A00;
                                if (fbUserSession != null) {
                                    c6t.A02 = C2F8.A00(((J74) C1C7.A02(context, fbUserSession, 115067)).A00()).A04();
                                }
                            }
                            str = "fbUserSession";
                        } else {
                            fbUserSession = c6t.A00;
                            if (fbUserSession != null) {
                            }
                            str = "fbUserSession";
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    c6t.A1d();
                    return;
                }
                return;
            case 8:
                AbstractC1519679d abstractC1519679d5 = (AbstractC1519679d) obj4;
                C27221Cqq.A00((C27221Cqq) this.A00, (abstractC1519679d5 == null || (ht44 = (HT4) abstractC1519679d5.A03) == null || (treeJNIA0L2 = ht44.A0L(-1112910605, BAE.class, 376818495)) == null) ? null : AbstractC22355AkG.A0n(treeJNIA0L2, -1867169789));
                return;
            case 10:
                AbstractC1519679d abstractC1519679d6 = (AbstractC1519679d) obj4;
                C27514CwW.A00((C27514CwW) this.A00, (abstractC1519679d6 == null || (ht45 = (HT4) abstractC1519679d6.A03) == null || (treeJNIA0L3 = ht45.A0L(-258368781, BAL.class, -558424478)) == null) ? null : AbstractC22355AkG.A0n(treeJNIA0L3, -1867169789));
                return;
            case 11:
                AbstractC1519679d abstractC1519679d7 = (AbstractC1519679d) obj4;
                C27515CwX.A00((C27515CwX) this.A00, (abstractC1519679d7 == null || (ht46 = (HT4) abstractC1519679d7.A03) == null || (treeJNIA0L4 = ht46.A0L(-150902662, BAN.class, -1121628817)) == null) ? null : AbstractC22355AkG.A0n(treeJNIA0L4, -1867169789));
                return;
            case 12:
                AbstractC1519679d abstractC1519679d8 = (AbstractC1519679d) obj4;
                if (abstractC1519679d8 != null && (ht420 = (HT4) abstractC1519679d8.A03) != null && (treeJNIA0L11 = ht420.A0L(-642408571, BAP.class, 2018490506)) != null) {
                    treeJNIA0L11.getBooleanValue(-1867169789);
                }
                Iterator it = ((C26180CWl) this.A00).A02.iterator();
                if (it.hasNext()) {
                    it.next();
                    throw AnonymousClass001.A0R("onUserAcknowledgedBYOSBannerResult");
                }
                return;
            case 13:
                AbstractC1519679d abstractC1519679d9 = (AbstractC1519679d) obj4;
                boolean zA1Y = AbstractC22359AkK.A1Y((abstractC1519679d9 == null || (ht47 = (HT4) abstractC1519679d9.A03) == null || (treeJNIA0L5 = ht47.A0L(-2102962305, C45614Lgv.class, 1082263579)) == null) ? null : AbstractC22355AkG.A0n(treeJNIA0L5, -892481550));
                C21345AIb c21345AIb = (C21345AIb) this.A00;
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(c21345AIb.A00);
                ThreadKey threadKey2 = c21345AIb.A02;
                interfaceC875145mA00.DA5(AbstractC26292Cb1.A00(AbstractC93734aB.A15(threadKey2), "The page", threadKey2.A0w(), zA1Y), "b2p_call_consent_content_tag");
                return;
            case 14:
                AbstractC1519679d abstractC1519679d10 = (AbstractC1519679d) obj4;
                boolean zA1Y2 = AbstractC22359AkK.A1Y((abstractC1519679d10 == null || (ht421 = (HT4) abstractC1519679d10.A03) == null || (treeJNIA0L12 = ht421.A0L(1405358826, C23489BAg.class, 797367321)) == null) ? null : AbstractC22355AkG.A0n(treeJNIA0L12, -1867169789));
                CUT cut = (CUT) this.A00;
                if (!zA1Y2) {
                    AbstractC165607oQ.A1D(cut.A00, 2132019711, 0);
                    return;
                }
                InterfaceC875145m interfaceC875145m = cut.A02;
                C24750yX.A0G(interfaceC875145m, 0);
                if (interfaceC875145m.Baj()) {
                    interfaceC875145m.DA5(new B3T(), B3T.__redex_internal_original_name);
                    return;
                }
                return;
            case 15:
                AbstractC1519679d abstractC1519679d11 = (AbstractC1519679d) obj4;
                if (abstractC1519679d11 == null || (ht422 = (HT4) abstractC1519679d11.A03) == null || (treeJNIA0L13 = ht422.A0L(501436368, BAS.class, -2144919271)) == null) {
                    return;
                }
                boolean booleanValue = treeJNIA0L13.getBooleanValue(-568563537);
                if (Boolean.valueOf(booleanValue) != null) {
                    C23334B4e c23334B4e = (C23334B4e) this.A00;
                    Boolean boolA0q = AbstractC22353AkE.A0q(booleanValue);
                    c23334B4e.A06 = boolA0q;
                    c23334B4e.A05 = boolA0q;
                    C23334B4e.A01(c23334B4e.A00, c23334B4e);
                    return;
                }
                return;
            case 16:
                AbstractC1519679d abstractC1519679d12 = (AbstractC1519679d) obj4;
                ImmutableList immutableListA0x = (abstractC1519679d12 == null || (ht423 = (HT4) abstractC1519679d12.A03) == null || (ht4A0J15 = C18N.A0J(ht423, C23495BAm.class, 624270080, 1443307230)) == null) ? null : AbstractC165607oQ.A0x(ht4A0J15, C23494BAl.class, -868034268, 927033912);
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                if (immutableListA0x != null) {
                    Iterator<E> it2 = immutableListA0x.iterator();
                    while (it2.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                        if (ht4A0V.A0t(-834248630) != null && ht4A0V.A0t(-834267587) != null) {
                            String strA0t5 = ht4A0V.A0t(-834248630);
                            C24750yX.A0K(strA0t5, "null cannot be cast to non-null type kotlin.String");
                            String strA0t6 = ht4A0V.A0t(-834267587);
                            C24750yX.A0K(strA0t6, "null cannot be cast to non-null type kotlin.String");
                            C18P.A1I(strA0t5, strA0t6);
                            CommunityTopic communityTopic = new CommunityTopic();
                            communityTopic.A01 = strA0t5;
                            communityTopic.A00 = strA0t6;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0t2.add(communityTopic);
                        }
                    }
                }
                C23372B5s c23372B5s = (C23372B5s) this.A00;
                c23372B5s.A05 = arrayListA0t2;
                lithoViewA1d = c23372B5s.A02;
                if (lithoViewA1d != null) {
                    c1gbA01 = C23372B5s.A01(c23372B5s);
                    lithoViewA1d.A10(c1gbA01);
                    return;
                }
                return;
            case 17:
                GraphQLResult graphQLResult = (GraphQLResult) obj4;
                boolean z3 = false;
                if (graphQLResult != null && (list = graphQLResult.A04) != null && AbstractC165607oQ.A1b(list)) {
                    z3 = true;
                }
                AbstractC165617oR.A1Z((Function1) this.A00, !z3);
                return;
            case 18:
                C30333EIp c30333EIp2 = (C30333EIp) obj4;
                Throwable th2 = null;
                if (c30333EIp2 != null) {
                    MediaUploadResult mediaUploadResult2 = c30333EIp2.A00;
                    if (mediaUploadResult2 != null && (str7 = mediaUploadResult2.A08) != null) {
                        C23347B4s c23347B4s = ((C26800Cjl) this.A00).A00;
                        boolean z4 = c23347B4s.A05;
                        str5 = "profileCache";
                        C27580Cxy c27580Cxy = c23347B4s.A02;
                        if (z4) {
                            if (c27580Cxy != null) {
                                c27580Cxy.A01(C18O.A0c(str7), c23347B4s.A0A.getValue().toString());
                                if (c23347B4s.getContext() != null) {
                                    AbstractC165627oS.A0N().A04(new RunnableC28703DfQ(c23347B4s, true));
                                }
                                d4p = c23347B4s.A03;
                                if (d4p == null) {
                                    C0K4 c0k42 = c23347B4s.A09;
                                    D4P.A00(d4p, null, str7, 17, AbstractC165627oS.A00(c23347B4s.A05 ? 1 : 0), AbstractC22357AkI.A0B((Community) c0k42.getValue()), AbstractC22358AkJ.A09((Community) c0k42.getValue()), AbstractC22362AkN.A05(c23347B4s.A06));
                                    return;
                                }
                                str5 = "communityProfileLogger";
                            }
                        } else if (c27580Cxy != null) {
                            c27580Cxy.A00(C18O.A0c(str7), c23347B4s.A0A.getValue().toString());
                            if (c23347B4s.getContext() != null) {
                            }
                            d4p = c23347B4s.A03;
                            if (d4p == null) {
                            }
                        }
                        C24750yX.A0O(str5);
                        throw C0RU.createAndThrow();
                    }
                    th2 = c30333EIp2.A06;
                }
                onFailure(th2);
                return;
            case 19:
                AbstractC1519679d abstractC1519679d13 = (AbstractC1519679d) obj4;
                BTH bth = null;
                if (abstractC1519679d13 != null && (ht48 = (HT4) abstractC1519679d13.A03) != null && (ht4A0J3 = C18N.A0J(ht48, BB2.class, -358042190, 1625836651)) != null) {
                    HT4 ht4A0J21 = C18N.A0J(ht4A0J3, BB0.class, 310962565, 237116605);
                    String strA0o = ht4A0J21 != null ? ht4A0J21.A0o() : null;
                    String strA0t7 = ht4A0J3.A0t(-713941269);
                    String strA0q = ht4A0J3.A0q();
                    if (strA0o != null && strA0t7 != null && strA0q != null) {
                        BT1 bt1 = new BT1(strA0o, strA0t7, 5);
                        String strA0i = ht4A0J3.A0i();
                        String strA0t8 = ht4A0J3.A0t(-2044186263);
                        ImmutableList immutableListA0c = ht4A0J3.A0c(-2070343296, BB1.class, 1088955347);
                        ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
                        Iterator<E> it3 = immutableListA0c.iterator();
                        while (it3.hasNext()) {
                            HT4 ht4A0V2 = AbstractC93734aB.A0V(it3);
                            String strA0t9 = ht4A0V2.A0t(3226745);
                            if (strA0t9 == null) {
                                enumC34131dQ = null;
                            } else {
                                int iHashCode = strA0t9.hashCode();
                                if (iHashCode != -616462331) {
                                    if (iHashCode != -353353162) {
                                        if (iHashCode == 1902036351 && strA0t9.equals("friend-man-add")) {
                                            enumC34131dQ = EnumC34131dQ.A3l;
                                        }
                                    } else if (strA0t9.equals("shield-star")) {
                                        enumC34131dQ = EnumC34131dQ.A6q;
                                    }
                                } else if (strA0t9.equals("globe-americas")) {
                                    enumC34131dQ = EnumC34131dQ.A44;
                                }
                            }
                            String strA0q2 = ht4A0V2.A0q();
                            String strA0i2 = ht4A0V2.A0i();
                            if (enumC34131dQ != null && strA0q2 != null && strA0i2 != null) {
                                arrayListA0y.add(new BTM(enumC34131dQ, strA0q2, strA0i2, ht4A0V2.A0t(98832)));
                            }
                        }
                        bth = new BTH(bt1, strA0q, strA0i, strA0t8, arrayListA0y);
                    }
                }
                AbstractC22352AkD.A1V(this.A00, bth);
                return;
            case 20:
                AbstractC1519679d abstractC1519679d14 = (AbstractC1519679d) obj4;
                strA0t2 = null;
                strA0t2 = null;
                strA0t2 = null;
                strA0t2 = null;
                strA0t2 = null;
                if (abstractC1519679d14 != null && (ht49 = (HT4) abstractC1519679d14.A03) != null && (ht4A0J4 = C18N.A0J(ht49, C194239Ep.class, -1001679007, -2142093439)) != null && (ht4A0J5 = C18N.A0J((ht4A0K = AbstractC165647oU.A0K(ht4A0J4, C194229Eo.class, -2047482802, 690628418)), C194219En.class, -1503905936, 1319421505)) != null && (treeJNIA0L6 = ht4A0J5.A0L(3076010, C194209Em.class, 361671146)) != null) {
                    int intValue = treeJNIA0L6.getIntValue(98662759);
                    String strA0t10 = ht4A0K.A0t(-2054087246);
                    int intValue2 = ht4A0K.getIntValue(-452488116);
                    int intValue3 = ht4A0K.getIntValue(1335550076);
                    C0130x90520c17 c0130x90520c17 = new C0130x90520c17();
                    c0130x90520c17.A02 = intValue;
                    c0130x90520c17.A03 = strA0t10;
                    c0130x90520c17.A00 = intValue2;
                    c0130x90520c17.A01 = intValue3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    strA0t2 = c0130x90520c17;
                }
                ((AbstractC62992t9) this.A00).set(strA0t2);
                return;
            case 21:
                Integer num = (Integer) obj4;
                if (num != null) {
                    InsightsDashboardEntryPointItemSupplierImplementation insightsDashboardEntryPointItemSupplierImplementation = (InsightsDashboardEntryPointItemSupplierImplementation) this.A00;
                    ((Handler) C273418w.A0D(insightsDashboardEntryPointItemSupplierImplementation.A06)).post(new RunnableC28710DfX(insightsDashboardEntryPointItemSupplierImplementation, num));
                    return;
                }
                return;
            case 22:
                AbstractC1519679d abstractC1519679d15 = (AbstractC1519679d) obj4;
                String strA0t11 = null;
                HT4 ht4A0J22 = (abstractC1519679d15 == null || (ht4 = (HT4) abstractC1519679d15.A03) == null || (ht4A0J = C18N.A0J(ht4, BBK.class, 89162367, -1655553382)) == null) ? null : C18N.A0J(ht4A0J, BBJ.class, 564210568, 1138469575);
                ChatTakedownBottomSheetDialogFragment chatTakedownBottomSheetDialogFragment = (ChatTakedownBottomSheetDialogFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                ChatTakedownBottomSheetModel chatTakedownBottomSheetModel = chatTakedownBottomSheetDialogFragment.A00;
                if (chatTakedownBottomSheetModel == null) {
                    str = "model";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                String str9 = chatTakedownBottomSheetModel.A00;
                String str10 = chatTakedownBottomSheetModel.A02;
                boolean z5 = chatTakedownBottomSheetModel.A05;
                String str11 = chatTakedownBottomSheetModel.A03;
                if (ht4A0J22 != null) {
                    strA0t = ht4A0J22.A0t(1801139170);
                    strA0t11 = ht4A0J22.A0t(1610637825);
                } else {
                    strA0t = null;
                }
                ChatTakedownBottomSheetModel chatTakedownBottomSheetModel2 = new ChatTakedownBottomSheetModel();
                chatTakedownBottomSheetModel2.A00 = str9;
                chatTakedownBottomSheetModel2.A01 = strA0t11;
                chatTakedownBottomSheetModel2.A02 = str10;
                chatTakedownBottomSheetModel2.A05 = z5;
                C2N6.A07(str11, "threadId");
                chatTakedownBottomSheetModel2.A03 = str11;
                chatTakedownBottomSheetModel2.A04 = strA0t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                chatTakedownBottomSheetDialogFragment.A00 = chatTakedownBottomSheetModel2;
                C24750yX.A0C(chatTakedownBottomSheetDialogFragment.A1d().A0A);
                chatTakedownBottomSheetDialogFragment.A1d().A11(ChatTakedownBottomSheetDialogFragment.A06(chatTakedownBottomSheetDialogFragment, false));
                return;
            case 23:
                AbstractC1519679d abstractC1519679d16 = (AbstractC1519679d) obj4;
                if (abstractC1519679d16 != null && (ht415 = (HT4) abstractC1519679d16.A03) != null && (treeJNIA0L10 = ht415.A0L(125725132, C23529BBu.class, 544556624)) != null) {
                    boolean zA1X = AbstractC22353AkE.A1X(treeJNIA0L10);
                    if (Boolean.valueOf(zA1X) != null && zA1X) {
                        return;
                    }
                }
                C78343kV.A03.A08("CoplaySetArmadilloDisclaimerOptOutStatsuMutationHandler", "Armadillo status mutation with invalid result", C18N.A1Z());
                return;
            case 24:
                int iA03 = C18P.A03((Number) obj4);
                C27859DAp c27859DAp = (C27859DAp) this.A00;
                int i = c27859DAp.A00 + iA03;
                c27859DAp.A00 = i;
                if (i >= c27859DAp.A03 || c27859DAp.A01 >= c27859DAp.A02) {
                    c27859DAp.A08();
                    return;
                } else {
                    c27859DAp.A07().A02(c27859DAp.A0G.A01);
                    c27859DAp.A01++;
                    return;
                }
            case 25:
                if (obj != null) {
                    C27859DAp c27859DAp2 = (C27859DAp) this.A00;
                    C22G c22gA0G = AbstractC22357AkI.A0G(c27859DAp2.A0A);
                    mutableLiveData2 = c27859DAp2.A07;
                    c22g2 = c22gA0G;
                    c22g2.A00(mutableLiveData2, obj4);
                    return;
                }
                return;
            case 26:
                if (obj != null) {
                    C27859DAp c27859DAp3 = (C27859DAp) this.A00;
                    C22G c22gA0G2 = AbstractC22357AkI.A0G(c27859DAp3.A0A);
                    mutableLiveData2 = c27859DAp3.A08;
                    c22g2 = c22gA0G2;
                    c22g2.A00(mutableLiveData2, obj4);
                    return;
                }
                return;
            case 27:
                AbstractC165617oR.A1Z((Function1) this.A00, AbstractC22358AkJ.A1a((Boolean) obj4));
                return;
            case 28:
            case 29:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                AbstractC22352AkD.A1V(this.A00, obj4);
                return;
            case 30:
                ImmutableCollection immutableCollection = (ImmutableCollection) obj4;
                if (immutableCollection != null) {
                    C4GG c4ggA0e = C18N.A0e(immutableCollection);
                    while (c4ggA0e.hasNext()) {
                        Message message = (Message) c4ggA0e.next();
                        InterfaceC165037nE interfaceC165037nE = ((C6YW) this.A00).A05;
                        C24750yX.A0F(message);
                        interfaceC165037nE.CvC(C5QV.A0e, message);
                    }
                    return;
                }
                return;
            case 31:
                C27376Ctp c27376Ctp = (C27376Ctp) this.A00;
                AbstractC22356AkH.A0T(c27376Ctp.A0B).A08("PIN_RESET_NOTIFICATION_SENT_SUCCESSFUL_TOAST");
                C27376Ctp.A00(c27376Ctp);
                if (!C18N.A1V(AbstractC62132rj.A03(), AbstractC22357AkI.A0V(c27376Ctp.A08).A06(), 36315726621780056L) || c27376Ctp.A0D) {
                    return;
                }
                GraphQlQueryParamSet graphQlQueryParamSetA0U3 = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U3.A06("actorID", ((FbUserSessionImpl) c27376Ctp.A02).A00);
                c27376Ctp.A07 = ((LAK) C273418w.A0D(c27376Ctp.A0A)).A00(C18O.A0F(graphQlQueryParamSetA0U3, new C85253y2(BCB.class, "EncryptedBackupsPinResetEventSubscription", "xfb_eb_pin_reset_event_subscribe", -1596457826, 409586542L, 409586542L)), null, A00(c27376Ctp, 32));
                c27376Ctp.A0D = true;
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                threadKey = (ThreadKey) obj4;
                if (threadKey != null) {
                    c1289265n = (C1289265n) AbstractC165627oS.A12((Context) this.A00, 68269);
                    enumC28021Bz = EnumC28021Bz.A12;
                    messageDeepLinkInfo = null;
                    str6 = "FC Chat with guardian from Daily Time Limits blocking screen";
                    c1289265n.A05(threadKey, messageDeepLinkInfo, enumC28021Bz, str6);
                    return;
                }
                return;
            case 34:
                threadKey = (ThreadKey) obj4;
                if (threadKey != null) {
                    c1289265n = (C1289265n) AbstractC165627oS.A12((Context) this.A00, 68269);
                    enumC28021Bz = EnumC28021Bz.A12;
                    messageDeepLinkInfo = null;
                    str6 = "FC Chat with guardian from Scheduled Breaks blocking screen";
                    c1289265n.A05(threadKey, messageDeepLinkInfo, enumC28021Bz, str6);
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C23906BQj c23906BQj = (C23906BQj) obj4;
                ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = (ImmersiveProfileBottomSheetFragment) this.A00;
                if (immersiveProfileBottomSheetFragment.isAdded()) {
                    CHG chg2 = MigBottomSheetDialogFragment.A00;
                    immersiveProfileBottomSheetFragment.A1d();
                    if (immersiveProfileBottomSheetFragment.A1d().A0A != null) {
                        LithoView lithoViewA1d2 = immersiveProfileBottomSheetFragment.A1d();
                        ThreadKey threadKeyA0N = immersiveProfileBottomSheetFragment.A01;
                        String str12 = "user";
                        str5 = "threadKey";
                        if (threadKeyA0N == null || threadKeyA0N.A1C()) {
                            User user = immersiveProfileBottomSheetFragment.A03;
                            if (user != null) {
                                threadKeyA0N = ThreadKey.A0N(AbstractC22358AkJ.A0B(user), AbstractC76803hP.A01(immersiveProfileBottomSheetFragment.fbUserSession));
                            }
                            C24750yX.A0O(str12);
                            throw C0RU.createAndThrow();
                        }
                        C24750yX.A0F(threadKeyA0N);
                        C34678GdW c34678GdW = (C34678GdW) AbstractC165617oR.A0l(immersiveProfileBottomSheetFragment, 100157);
                        immersiveProfileBottomSheetFragment.A1Z(true);
                        C27648CzJ c27648CzJ = new C27648CzJ(immersiveProfileBottomSheetFragment, c34678GdW, threadKeyA0N);
                        MigColorScheme migColorScheme = immersiveProfileBottomSheetFragment.A02;
                        if (migColorScheme != null) {
                            User user2 = immersiveProfileBottomSheetFragment.A03;
                            if (user2 != null) {
                                Context contextRequireContext2 = immersiveProfileBottomSheetFragment.requireContext();
                                ThreadKey threadKey3 = immersiveProfileBottomSheetFragment.A01;
                                if (threadKey3 != null) {
                                    FbUserSession fbUserSession4 = immersiveProfileBottomSheetFragment.fbUserSession;
                                    EnumC131656Hr enumC131656Hr = immersiveProfileBottomSheetFragment.A00;
                                    if (enumC131656Hr != null) {
                                        String strA0z = threadKey3.A0z();
                                        C24750yX.A0G(fbUserSession4, 7);
                                        C25198Bs3 c25198Bs3 = new C25198Bs3();
                                        c25198Bs3.A09 = migColorScheme;
                                        c25198Bs3.A0A = user2;
                                        c25198Bs3.A08 = c23906BQj;
                                        c25198Bs3.A06 = c27648CzJ;
                                        c25198Bs3.A00 = contextRequireContext2;
                                        c25198Bs3.A07 = threadKey3;
                                        c25198Bs3.A02 = fbUserSession4;
                                        c25198Bs3.A01 = enumC131656Hr;
                                        c25198Bs3.A0B = strA0z;
                                        c25198Bs3.A05 = C27791Ba.A00(contextRequireContext2, 100125);
                                        c25198Bs3.A03 = C273518x.A00(66944);
                                        c25198Bs3.A04 = C273518x.A00(67605);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        lithoViewA1d2.A10(c25198Bs3);
                                        return;
                                    }
                                    str12 = "entryPoint";
                                }
                            }
                            C24750yX.A0O(str12);
                            throw C0RU.createAndThrow();
                        }
                        str5 = "colorScheme";
                        C24750yX.A0O(str5);
                        throw C0RU.createAndThrow();
                    }
                    return;
                }
                return;
            case 36:
                C186328po c186328po = (C186328po) obj4;
                int iIntValue = (c186328po == null || (number = (Number) c186328po.A00) == null) ? 1 : number.intValue();
                JewelFriendRequestActionsBottomSheetFragment jewelFriendRequestActionsBottomSheetFragment = (JewelFriendRequestActionsBottomSheetFragment) this.A00;
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                jewelFriendRequestActionsBottomSheetFragment.A00 = iIntValue;
                lithoViewA1d = jewelFriendRequestActionsBottomSheetFragment.A1d();
                c1gbA01 = jewelFriendRequestActionsBottomSheetFragment.A1e(AbstractC22352AkD.A0O(jewelFriendRequestActionsBottomSheetFragment.A1d()));
                lithoViewA1d.A10(c1gbA01);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c2jg = (C2JG) this.A00;
                function1A00 = E3Z.A00(obj4, 45);
                c2jg.A05(function1A00);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                AbstractC1519679d abstractC1519679d17 = (AbstractC1519679d) obj4;
                if (abstractC1519679d17 != null) {
                    HT4 ht434 = (HT4) abstractC1519679d17.A03;
                    List listA0j = null;
                    if (ht434 != null) {
                        ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x(ht434, BCS.class, -1119370594, -266472570);
                        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA0x2);
                        Iterator<E> it4 = immutableListA0x2.iterator();
                        while (it4.hasNext()) {
                            HT4 ht4A0K3 = AbstractC165647oU.A0K(AbstractC93734aB.A0V(it4), BCR.class, -2100130119, 4222736);
                            if (ht4A0K3.A0l() == null || ht4A0K3.A0t(-877823861) == null || ht4A0K3.A0t(-10792875) == null || ht4A0K3.A0t(-277443211) == null) {
                                bqh = null;
                            } else {
                                String strA0l = ht4A0K3.A0l();
                                if (strA0l == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                String strA0t12 = ht4A0K3.A0t(-877823861);
                                if (strA0t12 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                String strA0t13 = ht4A0K3.A0t(-10792875);
                                if (strA0t13 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                int intValue4 = ht4A0K3.getIntValue(102974396);
                                int intValue5 = ht4A0K3.getIntValue(95782197);
                                String strA0t14 = ht4A0K3.A0t(-277443211);
                                if (strA0t14 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                String strA0t15 = ht4A0K3.A0t(-1684920152);
                                bqh = new BQH();
                                bqh.A06 = strA0l;
                                bqh.A05 = strA0t12;
                                bqh.A04 = strA0t13;
                                bqh.A00 = intValue4;
                                bqh.A01 = intValue5;
                                bqh.A03 = strA0t14;
                                bqh.A02 = strA0t15;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                            arrayListA1R.add(bqh);
                        }
                        listA0j = AbstractC12100Xa.A0j(arrayListA1R);
                    }
                    CTv cTv = ((C26900ClP) this.A00).A00;
                    cTv.A03.set(listA0j);
                    if (listA0j == null || (c26901ClQ = cTv.A02) == null) {
                        return;
                    }
                    CVP cvp = c26901ClQ.A00;
                    C4H c4h = new C4H();
                    c4h.A00 = listA0j;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC22357AkI.A0G(cvp.A04).A00(cvp.A02, c4h);
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                Object obj6 = this.A00;
                if (obj != null) {
                    ((InterfaceC09350Kg) obj6).resumeWith(obj4);
                    return;
                } else {
                    ((InterfaceC89104Dm) obj6).ADx(null);
                    return;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C28370DWp c28370DWp = (C28370DWp) this.A00;
                Context context2 = c28370DWp.A00;
                MigColorScheme migColorScheme2 = (MigColorScheme) C273318u.A05(context2, 66203);
                try {
                    View view = c28370DWp.A01;
                    if (view != null) {
                        AbstractC22363AkO.A0v(context2, view, migColorScheme2);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    C18960nH.A0H("BirthdaySparkComposerMessageSender", "Cannot show the send message toast", e);
                    return;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                AbstractC1519679d abstractC1519679d18 = (AbstractC1519679d) obj4;
                C25705C6c c25705C6c = (C25705C6c) this.A00;
                c25705C6c.Bqr();
                HT4 ht4A0J23 = (abstractC1519679d18 == null || (obj2 = abstractC1519679d18.A03) == null) ? null : C18N.A0J((HT4) obj2, C23616BFd.class, 436004778, -1897508559);
                if (c25705C6c.A01 != null && ht4A0J23 != null && ht4A0J23.A0h(CMZ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -934426595) == CMZ.SUCCESS) {
                    c25705C6c.A01.A00.A1e(true);
                    return;
                }
                c25705C6c.Bqr();
                C34123G7z c34123G7z = c25705C6c.A01;
                if (c34123G7z != null) {
                    c34123G7z.A00();
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
                ((OWE) this.A00).DDQ();
                return;
            case 45:
                DownloadedMedia downloadedMedia = (DownloadedMedia) obj4;
                C24750yX.A0G(downloadedMedia, 0);
                Integer num2 = downloadedMedia.A01;
                if (num2 == C0RG.A0C) {
                    MediaViewFragment mediaViewFragment = (MediaViewFragment) this.A00;
                    C273418w.A06(mediaViewFragment.A16).DBI("MediaViewFragment", "Could not save video to storage for sharing");
                    AbstractC22363AkO.A1P(mediaViewFragment);
                    return;
                }
                if (num2 != C0RG.A0N) {
                    MediaViewFragment mediaViewFragment2 = (MediaViewFragment) this.A00;
                    str5 = "fbUserSession";
                    if (mediaViewFragment2.A0A != null) {
                        Context context3 = mediaViewFragment2.A06;
                        str = "themeWrappedContext";
                        if (context3 != null) {
                            Uri uriA01 = DAd.A01(context3, downloadedMedia);
                            if (mediaViewFragment2.A0A != null) {
                                Context context4 = mediaViewFragment2.A06;
                                if (context4 != null) {
                                    DAd.A02(context4, uriA01, "video/*");
                                    return;
                                }
                            }
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    C24750yX.A0O(str5);
                    throw C0RU.createAndThrow();
                }
                return;
            case 46:
                List list2 = (List) obj4;
                str = "fbUserSession";
                if (list2 == null) {
                    MediaGridViewFragment mediaGridViewFragment = (MediaGridViewFragment) this.A00;
                    if (mediaGridViewFragment.A01 != null) {
                        AbstractC165617oR.A1T(AbstractC22359AkK.A0s(mediaGridViewFragment.requireContext()), 2132022332);
                        return;
                    }
                } else {
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    for (Object obj7 : list2) {
                        Integer num3 = ((DownloadedMedia) obj7).A01;
                        if (num3 == C0RG.A00 || num3 == C0RG.A01) {
                            arrayListA0t3.add(obj7);
                        }
                    }
                    MediaGridViewFragment mediaGridViewFragment2 = (MediaGridViewFragment) this.A00;
                    ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                    Iterator it5 = arrayListA0t3.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            DownloadedMedia downloadedMedia2 = (DownloadedMedia) it5.next();
                            if (mediaGridViewFragment2.A01 != null) {
                                Uri uriA012 = DAd.A01(mediaGridViewFragment2.requireContext(), downloadedMedia2);
                                if (uriA012 != null) {
                                    arrayListA0t4.add(uriA012);
                                }
                            }
                        } else if (mediaGridViewFragment2.A01 != null) {
                            DAd.A03(mediaGridViewFragment2.requireContext(), "image/jpeg", arrayListA0t4);
                            return;
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 47:
                AbstractC1519679d abstractC1519679d19 = (AbstractC1519679d) obj4;
                if (abstractC1519679d19 == null || (ht410 = (HT4) abstractC1519679d19.A03) == null || (treeJNIA0L7 = ht410.A0L(300917538, BG9.class, 866638951)) == null || !AbstractC22353AkE.A1X(treeJNIA0L7)) {
                    str2 = "MemoriesHiddenThreadsFetcher";
                    str3 = "Failed to hide thread";
                    C18960nH.A0G(str2, str3);
                    return;
                }
                AbstractC22352AkD.A1R(this.A00);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                AbstractC1519679d abstractC1519679d20 = (AbstractC1519679d) obj4;
                if (abstractC1519679d20 == null || (ht411 = (HT4) abstractC1519679d20.A03) == null || (treeJNIA0L8 = ht411.A0L(-1535964037, BGB.class, -958536418)) == null || !AbstractC22353AkE.A1X(treeJNIA0L8)) {
                    str2 = "MemoriesHiddenThreadsFetcher";
                    str3 = "Failed to unhide thread";
                    C18960nH.A0G(str2, str3);
                    return;
                }
                AbstractC22352AkD.A1R(this.A00);
                return;
            case 49:
                AbstractCollection abstractCollection = (AbstractCollection) obj4;
                if (abstractCollection != null) {
                    boolean zIsEmpty = abstractCollection.isEmpty();
                    obj5 = abstractCollection;
                    break;
                }
                C23150Ay2 c23150Ay2 = (C23150Ay2) this.A00;
                C23150Ay2.A01(c23150Ay2);
                c23150Ay2.A0A = true;
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                if (obj != null) {
                    C23150Ay2 c23150Ay22 = (C23150Ay2) this.A00;
                    C22G c22gA0G3 = AbstractC22357AkI.A0G(c23150Ay22.A03);
                    c0k4 = c23150Ay22.A07;
                    c22g = c22gA0G3;
                    obj3 = obj4;
                    c22g.A00((MutableLiveData) c0k4.getValue(), obj3);
                    return;
                }
                return;
            case 51:
                if (obj != null) {
                    C23150Ay2 c23150Ay23 = (C23150Ay2) this.A00;
                    C22G c22gA0G4 = AbstractC22357AkI.A0G(c23150Ay23.A03);
                    mutableLiveData2 = (MutableLiveData) c23150Ay23.A09.getValue();
                    c22g2 = c22gA0G4;
                    c22g2.A00(mutableLiveData2, obj4);
                    return;
                }
                return;
            case 52:
                if (obj == null) {
                    return;
                }
                C23150Ay2 c23150Ay24 = (C23150Ay2) this.A00;
                C22G c22gA0G5 = AbstractC22357AkI.A0G(c23150Ay24.A03);
                c0k4 = c23150Ay24.A08;
                c22g = c22gA0G5;
                obj3 = obj5;
                c22g.A00((MutableLiveData) c0k4.getValue(), obj3);
                return;
            case 53:
                C76 c76 = (C76) this.A00;
                c76.A00 = c76.A01;
                c76.A06 = c76.A05;
                return;
            case 54:
                String str13 = (String) obj4;
                ((D4h) this.A00).A01(null, ImmutableList.m410of(), str13 != null ? AbstractC18180ln.A0g(str13) : null);
                return;
            case 55:
                BTS bts = (BTS) obj4;
                D4h d4h = (D4h) this.A00;
                ImmutableList immutableList = null;
                if (bts == null || (threadThemeInfo2 = (ThreadThemeInfo) bts.A00) == null) {
                    lValueOf = null;
                    if (bts == null) {
                        threadThemeInfo = null;
                    }
                    d4h.A01(threadThemeInfo, immutableList, lValueOf);
                    return;
                }
                lValueOf = Long.valueOf(threadThemeInfo2.A0S);
                threadThemeInfo = (ThreadThemeInfo) bts.A00;
                immutableList = (ImmutableList) bts.A01;
                d4h.A01(threadThemeInfo, immutableList, lValueOf);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                ThreadThemeInfo threadThemeInfo3 = (ThreadThemeInfo) obj4;
                CustomThemeCreationFragment customThemeCreationFragment = (CustomThemeCreationFragment) A01(this, threadThemeInfo3);
                boolean zIsAdded = customThemeCreationFragment.isAdded();
                CHG chg4 = MigBottomSheetDialogFragment.A00;
                if (zIsAdded) {
                    C27309CsP c27309CsP = customThemeCreationFragment.A00;
                    if (c27309CsP != null) {
                        c27309CsP.A03.A00(c27309CsP.A01, c27309CsP.A02, threadThemeInfo3);
                    }
                    customThemeCreationFragment.A10();
                    return;
                }
                return;
            case 57:
                User user3 = (User) obj4;
                C24750yX.A0G(user3, 0);
                if (!user3.A0D()) {
                    ((AnonymousClass794) this.A00).A09(new BTR((List) null, 3));
                    return;
                }
                String str14 = user3.A17;
                if (str14 != null) {
                    long j = Long.parseLong(str14);
                    C25857CGz c25857CGz = (C25857CGz) this.A00;
                    C27305CsL c27305CsL = (C27305CsL) AbstractC29061Hl.A06(c25857CGz.A01, 82682);
                    Context context5 = c25857CGz.A00;
                    C187458rp c187458rp = new C187458rp(c25857CGz, 11);
                    C24750yX.A0G(context5, 0);
                    HXU.A00(context5);
                    C42701u9 c42701u9A02 = AbstractC42681u7.A02(null, null, new C29033Dlv(context5, c27305CsL, null, c187458rp, j), AbstractC93754aD.A10(), 3);
                    c42701u9A02.BUu(C29963E3e.A00(c27305CsL, 12));
                    c27305CsL.A04 = c42701u9A02;
                    c25857CGz.A03 = c27305CsL;
                    return;
                }
                return;
            case 58:
                ((AbstractC62992t9) A01(this, obj4)).set(obj4);
                return;
            case 59:
                ((DWt) this.A00).A03.A00(true);
                return;
            case 61:
                ImmutableCollection immutableCollection2 = (ImmutableCollection) obj4;
                C24750yX.A0G(immutableCollection2, 0);
                AbstractC22356AkH.A1U(((C23134Axl) this.A00).A03, new BTN(TSj.A00(immutableCollection2), 14, false));
                return;
            case 62:
                AbstractC1519679d abstractC1519679d21 = (AbstractC1519679d) obj4;
                boolean booleanValue2 = (abstractC1519679d21 == null || (ht424 = (HT4) abstractC1519679d21.A03) == null || (treeJNIA0O = ht424.A0O(BIV.class, 346904875)) == null) ? false : treeJNIA0O.getBooleanValue(629572553);
                C6R c6r = (C6R) this.A00;
                if (c6r.A02 != booleanValue2) {
                    c6r.A02 = booleanValue2;
                    c6r.A1d();
                    return;
                }
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                AbstractC1519679d abstractC1519679d22 = (AbstractC1519679d) obj4;
                TreeJNI treeJNIA0S = null;
                if (abstractC1519679d22 == null || (ht428 = (HT4) abstractC1519679d22.A03) == null || (ht4A0F4 = AbstractC165607oQ.A0F(ht428, BK1.class, 1539096676)) == null || (ht4A0J18 = C18N.A0J(ht4A0F4, BK0.class, -1618272542, 195780841)) == null) {
                    immutableListA0q = null;
                    if (abstractC1519679d22 == null) {
                        summary = null;
                    }
                    if (summary == null) {
                        z2 = summary.isFinal;
                    }
                    if (immutableListA0q != null) {
                        C27846D9n c27846D9n = (C27846D9n) this.A00;
                        Iterator<E> it6 = immutableListA0q.iterator();
                        while (it6.hasNext()) {
                            HT4 ht4A0V3 = AbstractC93734aB.A0V(it6);
                            C24750yX.A0F(ht4A0V3);
                            C24750yX.A0G(ht4A0V3, 0);
                            HT4 ht435 = (HT4) ht4A0V3.A0K(1386809595, BKA.class, -291132495);
                            if (ht435 != null && (ht4A0N = AbstractC22353AkE.A0N(ht435, BK9.class, 1443352363)) != null && (ht427 = (HT4) ht4A0N.A0K(360998430, BKD.class, 778037207)) != null && (ht4A0O = AbstractC22353AkE.A0O(ht427, BK5.class, 1970812032, 1985217012, -241721765)) != null && (ht4A0J17 = C18N.A0J(ht4A0O, BK4.class, -1643741307, -1408217919)) != null && (ht4A0K2 = AbstractC165647oU.A0K(ht4A0J17, BK3.class, -1345531704, -1102339762)) != null && (bko = (BKO) ht4A0K2.A0W(BKO.class, 174456963, 80218325, -371200809)) != null && (c23923BRaA00 = AbstractC27710D0v.A00(bko)) != null) {
                                C0WC c0wc = c27846D9n.A04;
                                c0wc.D60(AbstractC12100Xa.A0e(C24750yX.A07(c23923BRaA00), (Collection) c0wc.getValue()));
                            }
                        }
                    }
                    if (z2) {
                        return;
                    }
                    C27846D9n c27846D9n2 = (C27846D9n) this.A00;
                    C0WC c0wc2 = c27846D9n2.A03;
                    if (abstractC1519679d22 != null && (ht425 = (HT4) abstractC1519679d22.A03) != null && (ht4A0F3 = AbstractC165607oQ.A0F(ht425, BK1.class, 1539096676)) != null && (ht4A0J16 = C18N.A0J(ht4A0F3, BK0.class, -1618272542, 195780841)) != null && ht4A0J16.getBooleanValue(-693488062) && (ht426 = (HT4) ht4A0J16.A0K(1397333496, BKC.class, -1800502757)) != null) {
                        treeJNIA0S = ht426.A0S(BKB.class, -2127142621);
                    }
                    c0wc2.D60(treeJNIA0S);
                    AbstractC22356AkH.A1U(c27846D9n2.A02, false);
                    return;
                }
                immutableListA0q = AbstractC22354AkF.A0q(ht4A0J18, C23742BJz.class, 513316982);
                summary = abstractC1519679d22.A02;
                if (summary == null) {
                }
                if (immutableListA0q != null) {
                }
                if (z2) {
                }
                break;
            case 64:
                AbstractC1519679d abstractC1519679d23 = (AbstractC1519679d) obj4;
                boolean booleanValue3 = (abstractC1519679d23 == null || (ht413 = (HT4) abstractC1519679d23.A03) == null || (treeJNIA0L9 = ht413.A0L(165542329, C23758BKp.class, 1008183573)) == null) ? false : treeJNIA0L9.getBooleanValue(1541089112);
                String strA0t16 = null;
                if (abstractC1519679d23 == null || (ht412 = (HT4) abstractC1519679d23.A03) == null || (ht4A0J7 = C18N.A0J(ht412, C23758BKp.class, 165542329, 1008183573)) == null) {
                    strA0t3 = null;
                    if (abstractC1519679d23 != null) {
                    }
                    ((Function3) this.A00).invoke(Boolean.valueOf(booleanValue3), strA0t3, strA0t16);
                    return;
                }
                strA0t3 = ht4A0J7.A0t(1021968421);
                HT4 ht436 = (HT4) abstractC1519679d23.A03;
                if (ht436 != null && (ht4A0J6 = C18N.A0J(ht436, C23758BKp.class, 165542329, 1008183573)) != null) {
                    strA0t16 = ht4A0J6.A0t(1318643598);
                }
                ((Function3) this.A00).invoke(Boolean.valueOf(booleanValue3), strA0t3, strA0t16);
                return;
            case 65:
                List list3 = (List) obj4;
                C24750yX.A0G(list3, 0);
                D9E d9e = (D9E) this.A00;
                ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                for (Object obj8 : list3) {
                    if (!d9e.A0F.contains(obj8)) {
                        arrayListA0t5.add(obj8);
                    }
                }
                MutableLiveData mutableLiveData3 = d9e.A03;
                Collection collection = (Collection) mutableLiveData3.getValue();
                if (collection == null) {
                    collection = C17700kr.A00;
                }
                AbstractC22357AkI.A0G(d9e.A07).A00(mutableLiveData3, AbstractC12100Xa.A0e(arrayListA0t5, collection));
                d9e.A00 += 100;
                if (list3.isEmpty()) {
                    d9e.A0G = true;
                }
                d9e.A0H = false;
                return;
            case 66:
                CXp cXp = (CXp) A01(this, obj4);
                C22G c22gA0G6 = AbstractC22357AkI.A0G(cXp.A08);
                mutableLiveData2 = cXp.A01;
                c22g2 = c22gA0G6;
                c22g2.A00(mutableLiveData2, obj4);
                return;
            case 67:
                long jA0A = AbstractC93754aD.A0A(C18N.A0m(AbstractC93724aA.A00(167), AbstractC22355AkG.A0y(obj4)));
                CXp cXp2 = (CXp) this.A00;
                cXp2.A00 = jA0A;
                AbstractC22357AkI.A0G(cXp2.A08).A00(cXp2.A02, Long.valueOf(jA0A - 3));
                return;
            case 68:
                CXp cXp3 = (CXp) A01(this, obj4);
                AbstractC22357AkI.A0G(cXp3.A08).A00(cXp3.A04, CJY.A03);
                C22G c22gA0G7 = AbstractC22357AkI.A0G(cXp3.A08);
                mutableLiveData2 = cXp3.A03;
                c22g2 = c22gA0G7;
                c22g2.A00(mutableLiveData2, obj4);
                return;
            case 69:
                List listA0x = AbstractC22355AkG.A0x(obj4);
                boolean zIsEmpty2 = listA0x.isEmpty();
                C26197CYd c26197CYd = (C26197CYd) this.A00;
                AbstractC22357AkI.A0G(c26197CYd.A03).A00(c26197CYd.A01, zIsEmpty2 ? EnumC25924CJw.A02 : EnumC25924CJw.A04);
                AbstractC22357AkI.A0G(c26197CYd.A03).A00(c26197CYd.A00, listA0x);
                return;
            case 70:
                Boolean bool = (Boolean) obj4;
                C24750yX.A0F(bool);
                if (bool.booleanValue()) {
                    return;
                }
                AbstractC165607oQ.A1D(((C41681s6) this.A00).A0C, 2132023194, 0);
                return;
            case 71:
                C23117AxT c23117AxT = ((C27360CtO) A01(this, obj4)).A04;
                if (c23117AxT != null) {
                    c23117AxT.A00.A01(c23117AxT.A01, obj4);
                    return;
                } else {
                    str = "contextualSuggestionViewModel";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
            case 72:
                ColorFilterGlobalSetting colorFilterGlobalSetting = (ColorFilterGlobalSetting) obj4;
                if (colorFilterGlobalSetting != null) {
                    C96934gO c96934gO = (C96934gO) this.A00;
                    ReentrantReadWriteLock.ReadLock lock = c96934gO.A04.readLock();
                    lock.lock();
                    try {
                        Iterator it7 = c96934gO.A03.iterator();
                        while (it7.hasNext()) {
                            C26178CWh c26178CWh = (C26178CWh) AbstractC29061Hl.A06(((C96924gN) it7.next()).A00.A01, 83207);
                            int i2 = colorFilterGlobalSetting.A00;
                            String strA00 = i2 != 1 ? i2 != 2 ? i2 != 3 ? "UNFILTERED" : C18M.A00(285) : C18M.A00(301) : C18M.A00(271);
                            String strBGH = C273418w.A0B(c26178CWh.A00).BGH(C28061Ce.A01.A03(AbstractC33181bR.A01, c26178CWh.A01));
                            if (strBGH == null) {
                                strBGH = "UNFILTERED";
                            }
                            if (!strA00.equals(strBGH)) {
                                c26178CWh.A00(strA00);
                            }
                        }
                        return;
                    } finally {
                        lock.unlock();
                    }
                }
                return;
            case 73:
                AbstractC1519679d abstractC1519679d24 = (AbstractC1519679d) obj4;
                C27189CqK c27189CqK = (C27189CqK) this.A00;
                if (abstractC1519679d24 == null || (ht414 = (HT4) abstractC1519679d24.A03) == null || (ht4A0F = AbstractC165607oQ.A0F(ht414, B77.class, -13727841)) == null || (ht4A0J8 = C18N.A0J(ht4A0F, B76.class, -1535465586, 1290894985)) == null || (strA0t4 = ht4A0J8.A0t(-9092075)) == null) {
                    c2jg = c27189CqK.A01;
                    function1 = C29932E1z.A00;
                    function1A00 = function1;
                } else {
                    if (!AbstractC18130li.A0Q(strA0t4)) {
                        C2JG c2jg2 = c27189CqK.A00;
                        if (c2jg2.A00() == null) {
                            c2jg2.A05(new C22373AkZ(strA0t4, 25));
                        }
                        c2jg = c27189CqK.A01;
                        function1 = C29931E1y.A00;
                    } else if (!AbstractC18130li.A0Q(strA0t4)) {
                        c2jg = c27189CqK.A01;
                        function1 = E20.A00;
                    }
                    function1A00 = function1;
                }
                c2jg.A05(function1A00);
                return;
            case 74:
                AbstractC1519679d abstractC1519679d25 = (AbstractC1519679d) obj4;
                List listA0x2 = (abstractC1519679d25 == null || (ht430 = (HT4) abstractC1519679d25.A03) == null || (ht4A0J19 = C18N.A0J(ht430, C23806BMl.class, 772935196, 1666323231)) == null) ? C17700kr.A00 : AbstractC165607oQ.A0x(ht4A0J19, C23805BMk.class, -877249117, -630130317);
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                for (Object obj9 : listA0x2) {
                    ((List) AbstractC22361AkM.A0n(((HT4) obj9).A0m(), linkedHashMapA10)).add(obj9);
                }
                arrayListA0t = AnonymousClass001.A0t();
                Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                while (itA10.hasNext()) {
                    HT4 ht437 = (HT4) AbstractC12100Xa.A0U((List) C18P.A0g(itA10));
                    if (ht437 != null && (ht429 = (HT4) ht437.A0R(C23804BMj.class, -573828460)) != null && (strA0n2 = ht429.A0n()) != null) {
                        arrayListA0t.add(strA0n2);
                    }
                }
                c27194CqP = (C27194CqP) ((Reference) this.A00).get();
                if (c27194CqP == null) {
                    c27194CqP.A00.A03(arrayListA0t);
                    if (arrayListA0t.isEmpty()) {
                        return;
                    }
                    c27194CqP.A01.A03.invoke();
                    return;
                }
                return;
            case 75:
                AbstractC1519679d abstractC1519679d26 = (AbstractC1519679d) obj4;
                List listA0x3 = (abstractC1519679d26 == null || (ht432 = (HT4) abstractC1519679d26.A03) == null || (ht4A0J20 = C18N.A0J(ht432, C23802BMh.class, 1267957008, -1833315031)) == null) ? C17700kr.A00 : AbstractC165607oQ.A0x(ht4A0J20, C23801BMg.class, -877249117, -1198227748);
                LinkedHashMap linkedHashMapA102 = C18N.A10();
                for (Object obj10 : listA0x3) {
                    ((List) AbstractC22361AkM.A0n(((HT4) obj10).A0m(), linkedHashMapA102)).add(obj10);
                }
                arrayListA0t = AnonymousClass001.A0t();
                Iterator itA102 = AnonymousClass001.A10(linkedHashMapA102);
                while (itA102.hasNext()) {
                    HT4 ht438 = (HT4) AbstractC12100Xa.A0U((List) C18P.A0g(itA102));
                    if (ht438 != null && (ht431 = (HT4) ht438.A0R(C23800BMf.class, 1738798815)) != null && (strA0n3 = ht431.A0n()) != null) {
                        arrayListA0t.add(strA0n3);
                    }
                }
                c27194CqP = (C27194CqP) ((Reference) this.A00).get();
                if (c27194CqP == null) {
                }
                break;
            case 76:
                C27201CqW c27201CqW = (C27201CqW) obj4;
                C27857DAn c27857DAn = (C27857DAn) this.A00;
                AbstractC22356AkH.A1W(c27857DAn.A0J);
                c27857DAn.A0J = null;
                C27857DAn.A03(c27857DAn, c27201CqW != null ? c27201CqW.A00 : null, false, false);
                return;
            case 77:
                C27201CqW c27201CqW2 = (C27201CqW) obj4;
                C27857DAn c27857DAn2 = (C27857DAn) this.A00;
                AbstractC22356AkH.A1W(c27857DAn2.A0I);
                c27857DAn2.A0I = null;
                C27857DAn.A02(c27857DAn2, c27201CqW2 != null ? c27201CqW2.A00 : null, false);
                return;
            case 78:
                AbstractC22352AkD.A1R(this.A00);
                return;
        }
    }
}
