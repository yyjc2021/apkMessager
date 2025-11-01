package p000X;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.account.recovery.common.protocol.AccountRecoverySendConfirmationCodeMethod$Params;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.auth.reauth.ReauthActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.base.activity.FbPreferenceActivity;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.browser.lite.RecentTabsActivity;
import com.facebook.browser.lite.chrome.container.ChromeUrlBar;
import com.facebook.browser.lite.chrome.container.defaultchrome.DefaultBrowserLiteChrome;
import com.facebook.browser.lite.util.clickid.ClickIDAppender;
import com.facebook.bugreporter.activity.bugreport.BugReportFragment;
import com.facebook.bugreporter.activity.categorylist.CategoryListFragment;
import com.facebook.bugreporter.core.model.BugReportExtraData;
import com.facebook.bugreporter.core.model.BugReportExtraDataInternal;
import com.facebook.bugreporter.imagepicker.BugReporterImagePickerFragment;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbui.widget.contentview.CheckedContentView;
import com.facebook.fxcrop.SimpleCropView;
import com.facebook.fxcropapp.CropActivity;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.iabadscontext.IABAdsContext;
import com.facebook.iabadscontext.ShopsExtensionData;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.about.MessengerAboutLicenseActivity;
import com.facebook.messaging.accountrecovery.MessengerAccountRecoveryActivity;
import com.facebook.messaging.aibot.plugins.core.threadsettings.activitychatreset.ThreadSettingsAiGroupActivityChatResetRow;
import com.facebook.messaging.business.informationidentify.activity.PIIActivity;
import com.facebook.messaging.communitymessaging.plugins.channellist.channellistondemandpromotionbanner.ChannelListOnDemandPromotionBannerImplementation;
import com.facebook.messaging.communitymessaging.plugins.channellist.channellistserverqpbanner.ChannelListServerPromotionBannerImplementation;
import com.facebook.messaging.connectivity.plugins.threadview.banner.ThreadViewConnectionStatusBanner;
import com.facebook.messaging.cutover.plugins.secretconversations.legacyopenthreadbanner.SecretConversationLegacyOpenThreadBannerImplementation;
import com.facebook.messaging.cutover.plugins.threadsettingsviewpreviouschat.ThreadSettingsViewPreviousChatRow;
import com.facebook.messaging.dma.p041ui.MsplitContactExportWebviewLauncher;
import com.facebook.messaging.graph.plugins.sharecontact.entrypoints.threadsettingsrow.ThreadSettingsShareContactRow;
import com.facebook.messaging.marketplace.plugins.marketplacefolder.threadlistqp.MarketplaceThreadlistPromotionalBannerImplementation;
import com.facebook.messaging.media.mediapicker.dialog.PickMediaDialogFragment;
import com.facebook.messaging.media.mediapicker.dialog.params.CropImageParams;
import com.facebook.messaging.media.mediapicker.dialog.params.PickMediaDialogParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.neue.nux.NeueNuxLearnMoreViewModel;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.messaging.neue.nux.messenger.NeueNuxContactImportFragment;
import com.facebook.messaging.neue.nux.messenger.NuxAccountSwitchCompleteFragment;
import com.facebook.messaging.neue.nux.phoneconfirmation.RequestCodeFragment;
import com.facebook.messaging.neue.nux.profilepic.PartialNuxCameraFragment;
import com.facebook.messaging.phoneconfirmation.protocol.PhoneNumberParam;
import com.facebook.messaging.phoneconfirmation.protocol.RequestConfirmationCodeParams;
import com.facebook.messaging.threadsubscriptions.plugin.plugins.threadsettings.follow.ThreadSettingsFollowingRow;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.zombification.PhoneReconfirmationForkFragment;
import com.facebook.messaging.zombification.PhoneReconfirmationLoginFragment;
import com.facebook.messaging.zombification.PhoneReconfirmationReactivatingAccountFragment;
import com.facebook.messaging.zombification.PhoneReconfirmationRequestCodeFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.browser.clickidconfig.ClickIDHelper;
import com.facebook.p116ui.search.SearchEditText;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quickpromotion.debug.QuickPromotionSettingsActivity;
import com.facebook.resources.p103ui.FbEditText;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.screencast.p107ui.ScreencastActivity;
import com.facebook.secure.securewebview.SecureWebView;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.collect.SingletonImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.style.layers.Property;
import com.meta.flytrap.attachment.model.BugReportAttachment;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Random;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.NbV */
/* loaded from: classes9.dex */
public final class ViewOnClickListenerC48818NbV implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2837$t;
    public final Object A00;

    public ViewOnClickListenerC48818NbV(Object obj, int i) {
        this.f2837$t = i;
        this.A00 = obj;
    }

    public static ViewOnClickListenerC48818NbV A00(Object obj, int i) {
        return new ViewOnClickListenerC48818NbV(obj, i);
    }

    public static void A01(View view, Object obj, int i) {
        view.setOnClickListener(new ViewOnClickListenerC48818NbV(obj, i));
    }

    public static void A02(Toolbar toolbar, Object obj, int i) {
        toolbar.A0P(new ViewOnClickListenerC48818NbV(obj, i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:1597:0x1e11, code lost:
    
        if (r2 == null) goto L1609;
     */
    /* JADX WARN: Removed duplicated region for block: B:1136:0x0e5a  */
    /* JADX WARN: Removed duplicated region for block: B:1232:0x1115  */
    /* JADX WARN: Removed duplicated region for block: B:1248:0x1159  */
    /* JADX WARN: Removed duplicated region for block: B:1250:0x1169  */
    /* JADX WARN: Removed duplicated region for block: B:1526:0x1c82  */
    /* JADX WARN: Removed duplicated region for block: B:1533:0x1c9e  */
    /* JADX WARN: Removed duplicated region for block: B:1535:0x1ca5  */
    /* JADX WARN: Removed duplicated region for block: B:840:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:850:0x00cb  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) throws Resources.NotFoundException, AbstractC79203mA {
        int i;
        Uri uriA0D;
        ShopsExtensionData shopsExtensionData;
        String str;
        String stringExtra;
        String[] strArr;
        int length;
        String queryParameter;
        String strLinkshim;
        IllegalStateException illegalStateExceptionA0P;
        int i2;
        int iA05;
        int i3;
        String strA01;
        String host;
        boolean zEquals;
        IllegalStateException illegalStateExceptionA0P2;
        int i4;
        String strA0j;
        String str2;
        String str3;
        String str4;
        Integer num;
        String str5;
        Integer num2;
        LayoutInflater layoutInflater;
        View viewA06;
        int i5;
        View.OnClickListener onClickListener;
        View.OnClickListener onClickListener2;
        C208749vw c208749vw;
        C208749vw c208749vw2;
        C208749vw c208749vw3;
        ThreadKey threadKey;
        Bundle bundleA0G;
        Class cls;
        switch (this.f2837$t) {
            case 0:
                iA05 = C0DX.A05(357335642);
                ((ReauthActivity) this.A00).onBackPressed();
                i3 = 2027717607;
                C0DX.A0B(i3, iA05);
                return;
            case 1:
                iA05 = C0DX.A05(-154189174);
                LT6 lt6 = (LT6) this.A00;
                InterfaceC12750aj interfaceC12750aj = lt6.A03;
                Preconditions.checkNotNull(interfaceC12750aj);
                Intent intent = (Intent) interfaceC12750aj.get();
                if (intent == null) {
                    InterfaceC12750aj interfaceC12750aj2 = lt6.A04;
                    Preconditions.checkNotNull(interfaceC12750aj2);
                    intent = (Intent) interfaceC12750aj2.get();
                    if (intent != null) {
                        AbstractC10200Or.A0B(lt6.getContext(), intent);
                    }
                }
                AbstractC44810L6p.A15(intent, lt6);
                i3 = 1059577352;
                C0DX.A0B(i3, iA05);
                return;
            case 2:
                iA05 = C0DX.A05(-1984138709);
                LDW ldw = (LDW) this.A00;
                FrameLayout frameLayout = ldw.A01;
                if (frameLayout == null) {
                    i3 = 1698492579;
                } else {
                    frameLayout.removeAllViews();
                    LD4 ld4 = ldw.A03;
                    if (ld4 == null) {
                        str3 = "bloksSurfaceController";
                        break;
                    } else {
                        LDE lde = ld4.A00;
                        if (lde != null) {
                            lde.A01.ATL(1);
                        }
                        i3 = 783265960;
                    }
                }
                C0DX.A0B(i3, iA05);
                return;
            case 3:
                iA05 = C0DX.A05(2056917490);
                RecentTabsActivity.A1C((RecentTabsActivity) this.A00);
                i3 = -474252578;
                C0DX.A0B(i3, iA05);
                return;
            case 4:
                iA05 = C0DX.A05(1200347525);
                RecentTabsActivity recentTabsActivity = (RecentTabsActivity) this.A00;
                NGS ngs = recentTabsActivity.A06;
                int iA00 = InterfaceC50569OZe.A00();
                String strA1B = RecentTabsActivity.A1B(recentTabsActivity, null);
                C24750yX.A0G(strA1B, 1);
                NGS.A00(new C46099LqA(null, null, null, null, null, "", strA1B, null, null, iA00), ngs, "ACTION_CLICK_TABS_MORE_OPTIONS_ICON", "CALL_EXTENSION_BROWSER_TABS_MORE_OPTIONS_CLICK", true);
                NOT.A00().A05(C18N.A0G(), ZonePolicy.A03, "BROWSER_TABS_OPEN_MORE_INFO_BOTTOM_SHEEET", ECI.A15("session_id", RecentTabsActivity.A1B(recentTabsActivity, null)));
                i3 = 1759531811;
                C0DX.A0B(i3, iA05);
                return;
            case 5:
                iA05 = C0DX.A05(1022276416);
                ((C476427v) C272118f.A01(67668)).A03(new C49302Nlh());
                C49091NgN c49091NgN = (C49091NgN) this.A00;
                C273418w.A0G(c49091NgN.A02);
                FbUserSession fbUserSession = c49091NgN.A00;
                C45041LLj c45041LLj = c49091NgN.A01;
                C24750yX.A0I(fbUserSession, c45041LLj);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "iab_unified_interaction");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("sub_event", "agentic_entrypoint_clicked");
                    c62112rgA0A.A7f("iab_session_id", c45041LLj.A00);
                    c62112rgA0A.A7f("analytics_page", "iab_main_page");
                    c62112rgA0A.A7f(AbstractC93724aA.A00(291), "action_bar");
                    c62112rgA0A.A7f("analytics_component", "agentic_entrypoint");
                    c62112rgA0A.A7f("analytics_experience", null);
                    c62112rgA0A.A7f("extra_info", null);
                    c62112rgA0A.Beo();
                }
                i3 = 2082905511;
                C0DX.A0B(i3, iA05);
                return;
            case 6:
                iA05 = C0DX.A05(-1915726210);
                C49089NgL c49089NgL = (C49089NgL) this.A00;
                OZQ.A00(c49089NgL.A03, c49089NgL.A06.contains(C49089NgL.A00(c49089NgL)) ^ true ? MJR.A0N : MJR.A0O);
                String strA00 = C49089NgL.A00(c49089NgL);
                NOT not = c49089NgL.A02;
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("action", c49089NgL.A06.contains(strA00) ^ true ? "SAVE_LINK" : "UNSAVE_LINK");
                mapA0w.put("url", strA00);
                not.A07(c49089NgL.A00, mapA0w);
                C49089NgL.A01(c49089NgL, strA00, !c49089NgL.A06.contains(C49089NgL.A00(c49089NgL)));
                i3 = 410554546;
                C0DX.A0B(i3, iA05);
                return;
            case 7:
                iA05 = C0DX.A05(68756983);
                Ng6 ng6 = (Ng6) this.A00;
                OZQ.A00(ng6.A00, MJR.A1p);
                FragmentActivity activity = ((Fragment) ng6.A01).getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
                i3 = 1009719641;
                C0DX.A0B(i3, iA05);
                return;
            case 8:
                iA05 = C0DX.A05(1107217058);
                C49076Ng7 c49076Ng7 = (C49076Ng7) this.A00;
                OZQ.A00(c49076Ng7.A01, MJR.A0S);
                c49076Ng7.A02.AGK(1, null);
                i3 = 2034465261;
                C0DX.A0B(i3, iA05);
                return;
            case 9:
                iA05 = C0DX.A05(-747161718);
                C49077Ng8 c49077Ng8 = (C49077Ng8) this.A00;
                OZQ.A00(c49077Ng8.A00, MJR.A1q);
                c49077Ng8.A01.C6j();
                i3 = 416426597;
                C0DX.A0B(i3, iA05);
                return;
            case 10:
                iA05 = C0DX.A05(-1512524950);
                i3 = -280747907;
                C0DX.A0B(i3, iA05);
                return;
            case 11:
                iA05 = C0DX.A05(-586589228);
                C49072Ng2 c49072Ng2 = (C49072Ng2) this.A00;
                OZQ.A00(c49072Ng2.A00, MJR.A29);
                LVK lvkBKL = c49072Ng2.A01.BKL();
                if (lvkBKL != null) {
                    lvkBKL.A08();
                }
                i3 = 1953140874;
                C0DX.A0B(i3, iA05);
                return;
            case 12:
                iA05 = C0DX.A05(-221710259);
                C49078Ng9 c49078Ng9 = (C49078Ng9) this.A00;
                OZQ.A00(c49078Ng9.A02, MJR.A2C);
                NOT not2 = c49078Ng9.A01;
                HashMap mapA0w2 = AnonymousClass001.A0w();
                mapA0w2.put("action", "OPEN_BROWSER_SETTINGS");
                not2.A07(c49078Ng9.A00, mapA0w2);
                i3 = 925332967;
                C0DX.A0B(i3, iA05);
                return;
            case 13:
                iA05 = C0DX.A05(820058825);
                HashMap mapA0w3 = AnonymousClass001.A0w();
                C49073Ng3 c49073Ng3 = (C49073Ng3) this.A00;
                mapA0w3.put("session_id", c49073Ng3.A00);
                mapA0w3.put("should_hide_report_website", Boolean.valueOf(c49073Ng3.A01));
                NOT.A00().A05(null, null, "SHOW_BWP_MORE_INFO_BOTTOM_SHEET", mapA0w3);
                i3 = 971327757;
                C0DX.A0B(i3, iA05);
                return;
            case 14:
                iA05 = C0DX.A05(-1338407634);
                C49084NgF c49084NgF = (C49084NgF) this.A00;
                OZQ.A00(c49084NgF.A02, MJR.A0s);
                String strA012 = ((LLK) c49084NgF.A03).A0l;
                if (C18N.A1X(C1CO.A08(), 36323169782616043L)) {
                    ClickIDHelper clickIDHelper = (ClickIDHelper) C273418w.A0D(c49084NgF.A04);
                    if (strA012 == null) {
                        IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                        C0DX.A0B(-101181918, iA05);
                        throw illegalStateExceptionA0O;
                    }
                    strA012 = clickIDHelper.A01(new L7T(c49084NgF, 2), strA012, "tdcp");
                }
                if (strA012 != null && AbstractC93744aC.A0r(strA012).length() > 0) {
                    NOT not3 = c49084NgF.A01;
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    linkedHashMapA10.put("action", "COPY_LINK");
                    String str6 = c49084NgF.A06;
                    if (str6 != null) {
                        linkedHashMapA10.put("BrowserLiteIntent.EXTRA_IAB_CLICKID_STATUS", str6);
                    }
                    InterfaceC50550OYb interfaceC50550OYb = c49084NgF.A03;
                    String strA013 = ((LLK) interfaceC50550OYb).A0l;
                    if (C1CO.A0C(36323169782616043L)) {
                        ClickIDHelper clickIDHelper2 = (ClickIDHelper) C273418w.A0D(c49084NgF.A04);
                        if (strA013 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        strA013 = clickIDHelper2.A01(new L7T(c49084NgF, 1), strA013, "tdcp");
                    }
                    if (strA013 != null) {
                        linkedHashMapA10.put("url", strA013);
                    }
                    String str7 = c49084NgF.A05;
                    if (str7 != null) {
                        linkedHashMapA10.put("click_id", str7);
                    }
                    if (c49084NgF.A07) {
                        linkedHashMapA10.put("BrowserLiteIntent.EXTRA_SHOULD_ATTACH_CLICKID", "YES");
                    }
                    if (!interfaceC50550OYb.BYL()) {
                        linkedHashMapA10.put("BrowserLiteIntent.InstagramExtras.EXTRA_PAGE_TYPE", "BrowserLiteIntent.InstagramExtras.EXTRA_FOLLOWING_PAGE");
                    }
                    not3.A07(null, linkedHashMapA10);
                }
                i3 = -1024481397;
                C0DX.A0B(i3, iA05);
                return;
            case 15:
                iA05 = C0DX.A05(1530694223);
                C49074Ng4 c49074Ng4 = (C49074Ng4) this.A00;
                OZQ.A00(c49074Ng4.A00, MJR.A0t);
                LVK lvkBKL2 = c49074Ng4.A01.BKL();
                if (lvkBKL2 != null) {
                    lvkBKL2.A0C("chrome://crash");
                }
                i3 = 470671831;
                C0DX.A0B(i3, iA05);
                return;
            case 16:
                iA05 = C0DX.A05(-658680446);
                C49083NgE c49083NgE = (C49083NgE) this.A00;
                c49083NgE.A03.A00(c49083NgE.A06 ? C0RG.A15 : C0RG.A1G);
                String str8 = ((LLK) c49083NgE.A04).A0l;
                if (str8 != null) {
                    int length2 = str8.length() - 1;
                    int i6 = 0;
                    boolean z = false;
                    while (i6 <= length2) {
                        int i7 = length2;
                        if (!z) {
                            i7 = i6;
                        }
                        boolean zA1K = AbstractC93764aE.A1K(str8, i7);
                        if (z) {
                            if (zA1K) {
                                length2--;
                            } else if (AbstractC93754aD.A0o(length2, i6, str8).length() == 0) {
                                NOT not4 = c49083NgE.A02;
                                HashMap mapA0w4 = AnonymousClass001.A0w();
                                mapA0w4.put("action", "OPEN_HISTORY");
                                mapA0w4.put("session_id", c49083NgE.A05);
                                String str9 = ((LLK) c49083NgE.A04).A0l;
                                if (str9 != null) {
                                    int iA03 = AbstractC44810L6p.A03(str9, 1);
                                    int i8 = 0;
                                    boolean z2 = false;
                                    while (i8 <= iA03) {
                                        int i9 = iA03;
                                        if (!z2) {
                                            i9 = i8;
                                        }
                                        boolean zA1K2 = AbstractC93764aE.A1K(str9, i9);
                                        if (z2) {
                                            if (zA1K2) {
                                                iA03--;
                                            } else if (AbstractC93754aD.A0o(iA03, i8, str9).length() > 0) {
                                                mapA0w4.put("url", str9);
                                            }
                                        } else if (zA1K2) {
                                            i8++;
                                        } else {
                                            z2 = true;
                                        }
                                    }
                                    if (AbstractC93754aD.A0o(iA03, i8, str9).length() > 0) {
                                    }
                                }
                                not4.A07(c49083NgE.A01, mapA0w4);
                                i3 = 1393333411;
                            } else {
                                i3 = -851423202;
                            }
                        } else if (zA1K) {
                            i6++;
                        } else {
                            z = true;
                        }
                    }
                    if (AbstractC93754aD.A0o(length2, i6, str8).length() == 0) {
                    }
                }
                C0DX.A0B(i3, iA05);
                return;
            case 17:
                int iA052 = C0DX.A05(-896982959);
                NgI ngI = (NgI) this.A00;
                OZQ.A00(ngI.A04, MJR.A1n);
                InterfaceC50550OYb interfaceC50550OYb2 = ngI.A06;
                String str10 = ngI.A0B;
                boolean z3 = ngI.A0D;
                String strA0H = ngI.A08;
                String str11 = ngI.A0A;
                LVK lvkBKL3 = interfaceC50550OYb2.BKL();
                C48706NLt c48706NLt = C48706NLt.A08;
                if (lvkBKL3 == null) {
                    i = -1502522618;
                } else {
                    if (c48706NLt == null || !c48706NLt.A03()) {
                        if (strA0H == null) {
                            strA0H = lvkBKL3.A0H();
                        }
                        boolean zEquals2 = "BrowserLiteIntent.BrowserAppSurfaceExtras.FB4A".equals(str11);
                        if (!"BrowserLiteIntent.BrowserAppSurfaceExtras.IG4A".equals(str11)) {
                            boolean z4 = interfaceC50550OYb2.BYL() ? false : true;
                            if (!z3 || (!zEquals2 && !z4)) {
                                if (C18N.A1X(C1CO.A08(), 36323169782484969L)) {
                                    strA0H = ((ClickIDHelper) C273418w.A0D(ngI.A07)).A01(new L7T(ngI, 3), strA0H, "omex");
                                }
                                Intent intent2 = ngI.A05.getIntent();
                                if (intent2 != null && (stringExtra = intent2.getStringExtra("BrowserLiteIntent.EXTRA_ORIGINAL_URL")) != null) {
                                    ClickIDHelper clickIDHelper3 = (ClickIDHelper) C273418w.A0D(ngI.A07);
                                    if (C18N.A1X(C1CO.A08(), 36323169783074801L) && strA0H != null) {
                                        Uri uriA04 = C0C4.A04(strA0H);
                                        Uri uriA042 = C0C4.A04(stringExtra);
                                        if (!C0CU.A06(uriA04)) {
                                            if (C0CU.A06(uriA042)) {
                                                queryParameter = uriA042.getQueryParameter("h");
                                            } else {
                                                C105794y5 c105794y5 = (C105794y5) clickIDHelper3.A01.A02.get();
                                                if (c105794y5 != null && (length = (strArr = c105794y5.A03).length) > 0) {
                                                    queryParameter = strArr[new Random().nextInt(length)];
                                                }
                                            }
                                            if (queryParameter != null && ClickIDHelper.A00(clickIDHelper3) != null && (strLinkshim = ClickIDAppender.linkshim(strA0H, false)) != null) {
                                                strA0H = AbstractC22356AkH.A0A(AbstractC44811L6q.A03(strLinkshim), "h", queryParameter).toString();
                                            }
                                        }
                                    }
                                }
                                IabCommonTrait iabCommonTrait = ngI.A02;
                                if (iabCommonTrait != null && (iabCommonTrait instanceof IABAdsContext) && (shopsExtensionData = ((IABAdsContext) iabCommonTrait).A0B) != null && (str = shopsExtensionData.A04) != null && zEquals2) {
                                    strA0H = str;
                                } else if (c48706NLt != null && ((c48706NLt.A02.A01 || C18N.A1X(C1CO.A08(), 36322040206477845L)) && zEquals2)) {
                                    if (strA0H != null) {
                                        strA0H = AbstractC47078Mbw.A00((NDP) c48706NLt.A02.A00, strA0H, C18N.A0v(C1CO.A08(), 36884990159685194L), C18N.A1X(C1CO.A08(), 36322040206412308L));
                                        break;
                                    }
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                uriA0D = AbstractC44812L6r.A0D(strA0H);
                            } else {
                                if (str10 != null && (strA0H = AbstractC22356AkH.A0A(AbstractC93734aB.A0F(strA0H).buildUpon(), "fbclid", str10).toString()) == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                uriA0D = AbstractC44812L6r.A0D(strA0H);
                            }
                            if (uriA0D != null) {
                                String str12 = ngI.A0C;
                                IabCommonTrait iabCommonTrait2 = ngI.A02;
                                Intent intentA0D = AbstractC93734aB.A0D(uriA0D);
                                intentA0D.putExtra("click_id", str10);
                                intentA0D.putExtra("BrowserLiteIntent.EXTRA_IAB_CLICKID_STATUS", str12);
                                intentA0D.putExtra("BrowserLiteIntent.EXTRA_SHOULD_ATTACH_CLICKID", z3);
                                if (iabCommonTrait2 != null) {
                                    intentA0D.putExtra("EXTRA_IAB_CONTEXT", iabCommonTrait2);
                                }
                                InterfaceC50561OYr interfaceC50561OYr = ngI.A05;
                                FragmentActivity activity2 = interfaceC50561OYr.getActivity();
                                if (activity2 != null) {
                                    AbstractC48714NMp.A02(activity2, intentA0D);
                                    FragmentActivity activity3 = interfaceC50561OYr.getActivity();
                                    if (activity3 != null) {
                                        String strA0f = C18O.A0f(activity3, ngI.A09, R.string._name_removed__res_0x7f1400b8);
                                        C24750yX.A0C(strA0f);
                                        String strA014 = AbstractC22352AkD.A0y(" ").A01(C24750yX.A04(strA0f), "_");
                                        NOT not5 = ngI.A03;
                                        LLK llk = (LLK) interfaceC50561OYr;
                                        C48408N3o c48408N3o = llk.A0f;
                                        if (c48408N3o != null) {
                                            not5.A04(ngI.A00, c48408N3o.A05(strA014, uriA0D.toString()), llk.A0g);
                                            i = -1800295735;
                                        } else {
                                            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                            i2 = 404586254;
                                        }
                                    } else {
                                        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                        i2 = -1433686078;
                                    }
                                } else {
                                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                    i2 = 467203129;
                                }
                                C0DX.A0B(i2, iA052);
                                throw illegalStateExceptionA0P;
                            }
                        }
                    } else {
                        strA0H = c48706NLt.A03.A02;
                    }
                    if (strA0H != null) {
                        boolean zEquals22 = "BrowserLiteIntent.BrowserAppSurfaceExtras.FB4A".equals(str11);
                        if (!"BrowserLiteIntent.BrowserAppSurfaceExtras.IG4A".equals(str11)) {
                        }
                    }
                }
                C0DX.A0B(i, iA052);
                return;
            case 18:
                iA05 = C0DX.A05(-735934813);
                C49081NgC c49081NgC = (C49081NgC) this.A00;
                OZQ.A00(c49081NgC.A02, MJR.A2l);
                c49081NgC.A01.A07(c49081NgC.A00, c49081NgC.A03);
                i3 = -833721384;
                C0DX.A0B(i3, iA05);
                return;
            case 19:
                iA05 = C0DX.A05(-1594943746);
                C49085NgG c49085NgG = (C49085NgG) this.A00;
                OZQ.A00(c49085NgG.A05, MJR.A2D);
                C48706NLt c48706NLt2 = C48706NLt.A08;
                if (c48706NLt2 == null || !c48706NLt2.A03()) {
                    strA01 = ((LLK) c49085NgG.A06).A0l;
                } else {
                    strA01 = c48706NLt2.A03.A02;
                    if (strA01 == null) {
                        strA01 = "";
                    }
                }
                FbUserSession fbUserSession2 = c49085NgG.A02;
                if (C18N.A1X(C1CO.A08(), 36323169783205875L)) {
                    ClickIDHelper clickIDHelper4 = (ClickIDHelper) C273418w.A0D(c49085NgG.A07);
                    if (strA01 == null) {
                        IllegalStateException illegalStateExceptionA0O2 = AnonymousClass001.A0O();
                        C0DX.A0B(1713329172, iA05);
                        throw illegalStateExceptionA0O2;
                    }
                    strA01 = clickIDHelper4.A01(new L7T(c49085NgG, 4), strA01, "tdsh");
                }
                if (strA01 != null && AbstractC93744aC.A0r(strA01).length() > 0) {
                    IabCommonTrait iabCommonTrait3 = c49085NgG.A03;
                    if (iabCommonTrait3 instanceof IABAdsContext) {
                        InterfaceC50550OYb interfaceC50550OYb3 = c49085NgG.A06;
                        boolean zAc5 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac5(36314614208864870L, false);
                        boolean zAc52 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac5(36314614208930407L, false);
                        C24750yX.A0G(interfaceC50550OYb3, 3);
                        if (zAc5) {
                            zEquals = interfaceC50550OYb3.BYL();
                        } else if (zAc52) {
                            Uri uri = ((LLK) interfaceC50550OYb3).A09;
                            if (uri != null && (host = uri.getHost()) != null) {
                                Uri uri2 = Uri.parse(strA01);
                                zEquals = host.equals(uri2 != null ? uri2.getHost() : null);
                            }
                        }
                        if (zEquals) {
                            IABAdsContext iABAdsContext = (IABAdsContext) iabCommonTrait3;
                            C24750yX.A0H(c49085NgG.A00, 1, fbUserSession2);
                            C24750yX.A0G(iABAdsContext, 3);
                            Ft6 ft6 = (Ft6) AbstractC272018e.A05(101265);
                            AbstractC38141kx abstractC38141kxA0F = C37991kY.A00().A0F(iABAdsContext.A0N);
                            C24750yX.A0C(abstractC38141kxA0F);
                            String strA0X = AnonymousClass001.A0X(c49085NgG);
                            Object obj = null;
                            NMA nma = new NMA(new C47645Mlo(ft6), null, abstractC38141kxA0F, strA0X);
                            nma.A05(abstractC38141kxA0F);
                            NMA nmaA00 = AbstractC47004MaQ.A00(nma, 231, -2);
                            C47645Mlo c47645Mlo = null;
                            if (nmaA00 != null) {
                                obj = nmaA00.A00;
                                c47645Mlo = nmaA00.A03;
                            }
                            NMA nma2 = new NMA(c47645Mlo, nmaA00, obj, strA0X);
                            AbstractC47004MaQ.A00(nma2, 17, -2);
                            C48331MzR c48331MzR = (C48331MzR) C272118f.A01(132757);
                            String strA002 = C18M.A00(100);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            nma2.A06("ALv1.1");
                            if (nma2.A03 != null && nma2.A00 != null) {
                                String strA003 = C55872ea.A00();
                                synchronized (c48331MzR.A00.get()) {
                                }
                                nma2.A06("ALv1.2");
                                NMA.A00(nma2, null, strA002, null, "fbobj", strA003);
                                ((NFQ) c48331MzR.A01.get()).A01(nma2, C1BN.A01(), Long.valueOf(AnonymousClass001.A06()));
                            }
                            final C55872ea c55872ea = (C55872ea) C272118f.A01(16816);
                            String strA02 = ((C2TX) C272118f.A01(16795)).A02();
                            synchronized (c55872ea) {
                                if (c55872ea.A00 != null) {
                                    if (C55872ea.A09(c55872ea)) {
                                        HandlerC55882eb handlerC55882eb = c55872ea.A04;
                                        handlerC55882eb.removeCallbacks(c55872ea.A0C);
                                        C55872ea.A04(c55872ea);
                                        handlerC55882eb.removeCallbacks(c55872ea.A0E);
                                        c55872ea.A00.A0D = C55872ea.A00();
                                        AbstractC93764aE.A0i();
                                        C55872ea.A03(c55872ea);
                                        C672332t c672332t = c55872ea.A00;
                                        if (c672332t != null) {
                                            InterfaceC12540aG interfaceC12540aGA0J = AbstractC93734aB.A0J(c55872ea.A09);
                                            C24750yX.A0G(interfaceC12540aGA0J, 1);
                                            C62112rg c62112rgA0K = AbstractC93734aB.A0K(C1OD.A03, interfaceC12540aGA0J, "media_metrics_navigation");
                                            if (c62112rgA0K.isSampled()) {
                                                C3LS c3ls = C3LS.A01;
                                                if (c3ls == null) {
                                                    c3ls = new C3LS();
                                                    C3LS.A01 = c3ls;
                                                }
                                                List listA02 = c3ls.A02(c672332t.A00);
                                                c62112rgA0K.A7f("dest_module", "fb_share_sheet");
                                                c62112rgA0K.A7f("source_module", strA02);
                                                if (listA02 == null) {
                                                    listA02 = C17700kr.A00;
                                                }
                                                c62112rgA0K.A7u("tracking", listA02);
                                                c62112rgA0K.A7u("tracking_nodes", C17700kr.A00);
                                                c62112rgA0K.A7f("event_trace_id", c672332t.A0D);
                                                c62112rgA0K.Beo();
                                            }
                                            final C672332t c672332t2 = c55872ea.A00;
                                            ((C4C8) c55872ea.A0B.get()).Chn(new Runnable() { // from class: X.O9y
                                                public static final String __redex_internal_original_name = "AutomatedLoggingStateLogger$$ExternalSyntheticLambda0";

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    Iterator it = c55872ea.A0F.iterator();
                                                    while (it.hasNext()) {
                                                        it.next();
                                                    }
                                                }
                                            });
                                        }
                                        c55872ea.A00 = null;
                                        c55872ea.A01 = null;
                                        c55872ea.A02 = null;
                                    } else {
                                        C55872ea.A0A(c55872ea);
                                    }
                                }
                            }
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac5(36314614209127016L, false)) {
                                C1OB c1obA0M = AbstractC22353AkE.A0M(fbUserSession2);
                                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                graphQlQueryParamSetA0U.A05("timestamp", Long.valueOf(AnonymousClass001.A06()));
                                c1obA0M.A06(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C45587LgR.class, "FBNFAdsShareSheetClickMutation", null, null, "fbandroid", -997001745, 0, 1248779937L, 1248779937L, false, true)));
                            }
                        }
                    }
                    NOT not6 = c49085NgG.A04;
                    LinkedHashMap linkedHashMapA0w = AbstractC165637oT.A0w("session_id", c49085NgG.A08, C18N.A17("action", "SHARE_TIMELINE"));
                    linkedHashMapA0w.put("url", strA01);
                    not6.A07(c49085NgG.A01, linkedHashMapA0w);
                }
                i3 = -1828615531;
                C0DX.A0B(i3, iA05);
                return;
            case 20:
                iA05 = C0DX.A05(-447365830);
                C49090NgM c49090NgM = (C49090NgM) this.A00;
                OZQ.A00(c49090NgM.A02, MJR.A2T);
                AbstractC47072Mbq.A00().DMK();
                String str13 = C49090NgM.A02(c49090NgM) ? "TABS_NUX" : C49090NgM.A01(c49090NgM) ? "NEW_OCOE_TAB" : null;
                Bundle bundle = c49090NgM.A00;
                if (str13 != null) {
                    bundle.putString("TABS_ICON_BADGE_REASON", str13);
                } else if (bundle.containsKey("TABS_ICON_BADGE_REASON")) {
                    bundle.remove("TABS_ICON_BADGE_REASON");
                }
                boolean zA1X = C18N.A1X(AbstractC93744aC.A0L(AbstractC47559MkP.A01), 36320962172961824L);
                if (C49090NgM.A03(c49090NgM) || (C49090NgM.A01(c49090NgM) && zA1X)) {
                    bundle.putString("RECENT_TABS_INITIAL_DATA_FILTER", "SHOPPING");
                }
                c49090NgM.A01.A07(c49090NgM.A00, C05A.A07(C18N.A17("action", "ACTION_LAUNCH_TAB_SWITCHER"), C18N.A17("session_id", c49090NgM.A05), C18N.A17("tab_count", String.valueOf(AnonymousClass001.A01(c49090NgM.A07.call())))));
                i3 = 343837711;
                C0DX.A0B(i3, iA05);
                return;
            case 21:
                iA05 = C0DX.A05(8125502);
                C49075Ng5 c49075Ng5 = (C49075Ng5) this.A00;
                OZQ.A00(c49075Ng5.A00, MJR.A1X);
                LVK lvkBKL4 = c49075Ng5.A01.BKL();
                if (lvkBKL4 == null) {
                    i3 = -1523258087;
                } else {
                    lvkBKL4.A0C("data:text/html,<style>body{font-size: 50pt}</style><script>document.write(navigator.userAgent);</script>");
                    i3 = -1235848712;
                }
                C0DX.A0B(i3, iA05);
                return;
            case 22:
                iA05 = C0DX.A05(-863690892);
                HashMap mapA0w5 = AnonymousClass001.A0w();
                mapA0w5.put("session_id", ((C49079NgA) this.A00).A01);
                NOT.A00().A05(null, null, "TOGGLE_WEB_PAGE_TRANSLATION", mapA0w5);
                i3 = 898829507;
                C0DX.A0B(i3, iA05);
                return;
            case 23:
                iA05 = C0DX.A05(-661727964);
                C49080NgB c49080NgB = (C49080NgB) this.A00;
                OZQ.A00(c49080NgB.A00, MJR.A2R);
                AbstractC40368JBl.A00(c49080NgB.A02, C17700kr.A00).A0x(c49080NgB.A01.getParentFragmentManager(), C37795Hxc.__redex_internal_original_name);
                i3 = 2057831795;
                C0DX.A0B(i3, iA05);
                return;
            case 24:
                iA05 = C0DX.A05(-1975440289);
                AbstractC40368JBl.A00(C0RG.A01, C17700kr.A00).A0x((C0X0) this.A00, C37795Hxc.__redex_internal_original_name);
                i3 = -908981267;
                C0DX.A0B(i3, iA05);
                return;
            case 25:
                iA05 = C0DX.A05(-977778852);
                ChromeUrlBar chromeUrlBar = (ChromeUrlBar) this.A00;
                int iIntValue = ChromeUrlBar.A01(chromeUrlBar).intValue();
                if (iIntValue == 5) {
                    str4 = chromeUrlBar.A0E;
                    num = C0RG.A0u;
                } else {
                    if (iIntValue != 3) {
                        if (iIntValue == 1) {
                            str4 = chromeUrlBar.A0E;
                            num = C0RG.A0C;
                        }
                        i3 = 1356479577;
                        C0DX.A0B(i3, iA05);
                        return;
                    }
                    str4 = chromeUrlBar.A0E;
                    num = C0RG.A0Y;
                }
                chromeUrlBar.A03(str4, num);
                i3 = 1356479577;
                C0DX.A0B(i3, iA05);
                return;
            case 26:
                iA05 = C0DX.A05(-924061953);
                ChromeUrlBar chromeUrlBar2 = (ChromeUrlBar) this.A00;
                int iIntValue2 = ChromeUrlBar.A01(chromeUrlBar2).intValue();
                if (iIntValue2 == 6) {
                    str5 = chromeUrlBar2.A0E;
                    num2 = C0RG.A0j;
                } else {
                    if (iIntValue2 != 2) {
                        if (iIntValue2 == 4) {
                            str5 = chromeUrlBar2.A0E;
                            num2 = C0RG.A0N;
                        }
                        i3 = 403473865;
                        C0DX.A0B(i3, iA05);
                        return;
                    }
                    str5 = chromeUrlBar2.A0E;
                    num2 = C0RG.A01;
                }
                chromeUrlBar2.A03(str5, num2);
                i3 = 403473865;
                C0DX.A0B(i3, iA05);
                return;
            case 27:
                iA05 = C0DX.A05(-1206922813);
                InterfaceC50561OYr interfaceC50561OYr2 = ((DefaultBrowserLiteChrome) this.A00).A0E;
                if (interfaceC50561OYr2 != null) {
                    interfaceC50561OYr2.AGK(1, null);
                }
                i3 = -1005662993;
                C0DX.A0B(i3, iA05);
                return;
            case 28:
                iA05 = C0DX.A05(222992848);
                C45178LUw c45178LUw = (C45178LUw) this.A00;
                NestedScrollView nestedScrollView = c45178LUw.A01;
                if (nestedScrollView != null) {
                    nestedScrollView.scrollTo(0, 0);
                    DialogC37022HhH dialogC37022HhH = c45178LUw.A02;
                    if (dialogC37022HhH != null) {
                        dialogC37022HhH.show();
                        i3 = -1258435451;
                        C0DX.A0B(i3, iA05);
                        return;
                    }
                    illegalStateExceptionA0P2 = AnonymousClass001.A0P("Required value was null.");
                    i4 = -1867364231;
                } else {
                    illegalStateExceptionA0P2 = AnonymousClass001.A0P("Required value was null.");
                    i4 = 668772966;
                }
                C0DX.A0B(i4, iA05);
                throw illegalStateExceptionA0P2;
            case 29:
                iA05 = C0DX.A05(-1923937014);
                C45156LTw c45156LTw = (C45156LTw) this.A00;
                String str14 = c45156LTw.A06;
                if (str14 == null) {
                    C18960nH.A0G("MoreInfoStaticAction", "onClick, targetEmail is null!");
                    i3 = 235261639;
                } else {
                    try {
                        Intent intentA00 = AbstractC23600vQ.A00(AbstractC10760Rg.A0Z(AbstractC93724aA.A00(392), str14));
                        Context context = c45156LTw.getContext();
                        if (context != null) {
                            AbstractC10200Or.A01(context, intentA00);
                        }
                        OZQ ozq = c45156LTw.A05;
                        if (ozq != null) {
                            OZQ.A00(ozq, MJR.A1h);
                        }
                        i3 = 1123699168;
                    } catch (URISyntaxException e) {
                        e.printStackTrace();
                        i3 = -1127081444;
                    }
                }
                C0DX.A0B(i3, iA05);
                return;
            case 30:
                iA05 = C0DX.A05(-158949421);
                C45156LTw c45156LTw2 = (C45156LTw) this.A00;
                double d = c45156LTw2.A00;
                if ((d == 0.0d && c45156LTw2.A01 == 0.0d) || c45156LTw2.A08 == null) {
                    C18960nH.A0G(C45156LTw.__redex_internal_original_name, "onClick, both latitude and longitude are zero!");
                    i3 = -619514618;
                } else if (c45156LTw2.A04 == null) {
                    C18960nH.A0G(C45156LTw.__redex_internal_original_name, "onClick, mCallbacker is null!");
                    i3 = -1084831487;
                } else {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("geo:");
                    sbA0k.append(d);
                    sbA0k.append(',');
                    sbA0k.append(c45156LTw2.A01);
                    sbA0k.append("?q=");
                    Intent intentA0D2 = AbstractC93734aB.A0D(AbstractC93734aB.A0F(AnonymousClass001.A0e(Uri.encode(c45156LTw2.A08), sbA0k)));
                    Context context2 = c45156LTw2.getContext();
                    if (context2 != null) {
                        AbstractC10200Or.A01(context2, intentA0D2);
                    }
                    OZQ ozq2 = c45156LTw2.A05;
                    if (ozq2 != null) {
                        OZQ.A00(ozq2, MJR.A1j);
                    }
                    i3 = 1064262827;
                }
                C0DX.A0B(i3, iA05);
                return;
            case 31:
                iA05 = C0DX.A05(-91399504);
                C45156LTw c45156LTw3 = (C45156LTw) this.A00;
                String str15 = c45156LTw3.A09;
                if (str15 == null) {
                    C18960nH.A0G("MoreInfoStaticAction", "onClick, targetEmail is null!");
                    i3 = -349434581;
                } else {
                    NOT not7 = c45156LTw3.A04;
                    if (not7 != null) {
                        NOT.A01(new LUM(not7, C0RG.A00, str15), not7);
                    }
                    OZQ ozq3 = c45156LTw3.A05;
                    if (ozq3 != null) {
                        OZQ.A00(ozq3, MJR.A1i);
                    }
                    i3 = 1394105591;
                }
                C0DX.A0B(i3, iA05);
                return;
            case 32:
                iA05 = C0DX.A05(1487540352);
                C45156LTw c45156LTw4 = (C45156LTw) this.A00;
                String str16 = c45156LTw4.A0A;
                if (str16 == null) {
                    C18960nH.A0G(C45156LTw.__redex_internal_original_name, "onClick, pageId is null!");
                    i3 = 1508877589;
                } else {
                    NOT not8 = c45156LTw4.A04;
                    if (not8 == null) {
                        C18960nH.A0G(C45156LTw.__redex_internal_original_name, "onClick, mCallbacker is null!");
                        i3 = -1810443468;
                    } else {
                        NOT.A01(new LUM(not8, C0RG.A01, str16), not8);
                        OZQ ozq4 = c45156LTw4.A05;
                        if (ozq4 != null) {
                            OZQ.A00(ozq4, MJR.A1k);
                        }
                        i3 = -945166088;
                    }
                }
                C0DX.A0B(i3, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                iA05 = C0DX.A05(-618735781);
                C45156LTw c45156LTw5 = (C45156LTw) this.A00;
                String str17 = c45156LTw5.A07;
                if (str17 == null) {
                    C18960nH.A0G("MoreInfoStaticAction", "onClick, targetPhoneNumber is null!");
                    i3 = 1073524156;
                } else {
                    try {
                        Intent intentA002 = AbstractC23600vQ.A00(AbstractC10760Rg.A0Z("tel:", str17));
                        Context context3 = c45156LTw5.getContext();
                        if (context3 != null) {
                            AbstractC10200Or.A01(context3, intentA002);
                        }
                        OZQ ozq5 = c45156LTw5.A05;
                        if (ozq5 != null) {
                            OZQ.A00(ozq5, MJR.A1b);
                        }
                        i3 = 1213600252;
                    } catch (URISyntaxException e2) {
                        e2.printStackTrace();
                        i3 = -779457402;
                    }
                }
                C0DX.A0B(i3, iA05);
                return;
            case 34:
                iA05 = C0DX.A05(386464672);
                OZQ ozq6 = ((C45156LTw) this.A00).A05;
                if (ozq6 != null) {
                    OZQ.A00(ozq6, MJR.A1g);
                }
                i3 = 1476655073;
                C0DX.A0B(i3, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                iA05 = C0DX.A05(973823386);
                C49086NgH c49086NgH = (C49086NgH) this.A00;
                OZQ ozq7 = c49086NgH.A04;
                Bundle bundle2 = c49086NgH.A00;
                NOT not9 = c49086NgH.A03;
                N14 n14 = c49086NgH.A07;
                if (n14.A00()) {
                    boolean z5 = n14.A0A ? false : true;
                    Bundle bundle3 = c49086NgH.A01;
                    Bundle bundleA0G2 = C18N.A0G();
                    C45156LTw c45156LTw6 = new C45156LTw();
                    c45156LTw6.A05 = ozq7;
                    c45156LTw6.A02 = bundle2;
                    c45156LTw6.A03 = bundle3;
                    c45156LTw6.A04 = not9;
                    c45156LTw6.A0B = z5;
                    C45156LTw.A05(c45156LTw6);
                    c45156LTw6.setArguments(bundleA0G2);
                    c49086NgH.A05 = c45156LTw6;
                    C0X0 parentFragmentManager = c49086NgH.A08.getParentFragmentManager();
                    C45156LTw c45156LTw7 = c49086NgH.A05;
                    if (c45156LTw7 != null) {
                        c45156LTw7.A0x(parentFragmentManager, C45156LTw.__redex_internal_original_name);
                    }
                    OZQ.A00(ozq7, MJR.A1f);
                    i3 = 66519705;
                }
                C0DX.A0B(i3, iA05);
                return;
            case 36:
                iA05 = C0DX.A05(249485073);
                Fragment fragment = (Fragment) this.A00;
                FragmentActivity activity4 = fragment.getActivity();
                if (activity4 != null && (layoutInflater = activity4.getLayoutInflater()) != null && (viewA06 = AbstractC44810L6p.A06(layoutInflater, C01932._name_removed__res_0x7f1e06e9)) != null) {
                    AlertDialog alertDialogCreate = new AlertDialog.Builder(fragment.requireContext()).setView(viewA06).create();
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        AbstractC44811L6q.A0w(window, 0);
                    }
                    View viewFindViewById = viewA06.findViewById(R.id._name_removed__res_0x7f0b06a3);
                    if (viewFindViewById != null) {
                        ViewOnClickListenerC48816NbT.A00(viewFindViewById, alertDialogCreate, fragment, 10);
                    }
                    View viewFindViewById2 = viewA06.findViewById(R.id._name_removed__res_0x7f0b06a1);
                    if (viewFindViewById2 != null) {
                        ViewOnClickListenerC48816NbT.A00(viewFindViewById2, alertDialogCreate, fragment, 11);
                    }
                    alertDialogCreate.show();
                }
                i3 = 2080125645;
                C0DX.A0B(i3, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                iA05 = C0DX.A05(2100546140);
                N0Q n0q = ((LLH) this.A00).A00;
                if (n0q == null) {
                    str3 = "warningListener";
                    break;
                } else {
                    n0q.A01();
                    i3 = 297333347;
                    C0DX.A0B(i3, iA05);
                    return;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                iA05 = C0DX.A05(1645720750);
                InterfaceC50550OYb interfaceC50550OYb4 = ((NH4) this.A00).mWebViewController;
                if (interfaceC50550OYb4 != null) {
                    NOT.A02(NOT.A00(), ((LLK) interfaceC50550OYb4).A0l, 1);
                }
                i3 = 1898390973;
                C0DX.A0B(i3, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                iA05 = C0DX.A05(-1950708643);
                BugReportFragment bugReportFragment = (BugReportFragment) this.A00;
                CheckedContentView checkedContentView = bugReportFragment.A07;
                if (checkedContentView.isChecked()) {
                    checkedContentView.setChecked(false);
                } else {
                    checkedContentView.setChecked(true);
                    bugReportFragment.A07.A0I(C01903.fbui_checkbox_light);
                }
                C47904MqE c47904MqE = (C47904MqE) bugReportFragment.A0M.get();
                boolean zIsChecked = bugReportFragment.A07.isChecked();
                BugReportExtraDataInternal bugReportExtraDataInternal = c47904MqE.A00.A00;
                BugReportExtraData bugReportExtraData = new BugReportExtraData(Boolean.valueOf(zIsChecked), bugReportExtraDataInternal != null ? bugReportExtraDataInternal.A01 : null, bugReportExtraDataInternal != null ? bugReportExtraDataInternal.A00 : null, bugReportExtraDataInternal != null ? bugReportExtraDataInternal.A03 : null);
                Iterator it = c47904MqE.A01.iterator();
                while (it.hasNext()) {
                    ((OTM) it.next()).DHt(bugReportExtraData);
                }
                c47904MqE.A00 = bugReportExtraData;
                i3 = 1139593582;
                C0DX.A0B(i3, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                iA05 = C0DX.A05(1357709902);
                FragmentActivity activity5 = ((Fragment) this.A00).getActivity();
                if (activity5 != null) {
                    activity5.onBackPressed();
                }
                i3 = 1420550990;
                C0DX.A0B(i3, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                iA05 = C0DX.A05(2033522548);
                InterfaceC50504OVv interfaceC50504OVv = ((CategoryListFragment) this.A00).A00;
                if (interfaceC50504OVv != null) {
                    interfaceC50504OVv.COa();
                }
                i3 = 2074490879;
                C0DX.A0B(i3, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                iA05 = C0DX.A05(-76646749);
                BugReportFragment bugReportFragment2 = ((BugReporterImagePickerFragment) this.A00).A02;
                if (bugReportFragment2 != null) {
                    long j = bugReportFragment2.A03.A06;
                    AbstractC44810L6p.A0B(bugReportFragment2.A0J).A00(j, "bug_report_form_tapped_record_video");
                    C47091Mc9 c47091Mc9 = (C47091Mc9) bugReportFragment2.A0P.get();
                    AnonymousClass066.A00(bugReportFragment2.A01);
                    FragmentActivity activity6 = bugReportFragment2.getActivity();
                    AnonymousClass066.A00(activity6);
                    C48677NGu c48677NGu = bugReportFragment2.A03;
                    String str18 = c48677NGu.A0X;
                    if (str18 == null) {
                        str18 = "";
                    }
                    String str19 = c48677NGu.A0R;
                    if (str19 == null) {
                        str19 = "";
                    }
                    FN1 fn1 = c48677NGu.A0B;
                    if (fn1 == null) {
                        fn1 = FN1.A08;
                    }
                    ImmutableList immutableListA01 = c48677NGu.A01();
                    ImmutableList immutableListA02 = bugReportFragment2.A03.A02();
                    C48677NGu c48677NGu2 = bugReportFragment2.A03;
                    String str20 = c48677NGu2.A0T;
                    Boolean bool = c48677NGu2.A0K;
                    BugReportAttachment bugReportAttachment = c48677NGu2.A0J;
                    activity6.finish();
                    N3P n3p = new N3P();
                    n3p.A00(activity6);
                    n3p.A0H = str18;
                    n3p.A08 = Optional.m407of(C18O.A0c(str19));
                    n3p.A01(fn1);
                    n3p.A0W = true;
                    n3p.A0Q = immutableListA01;
                    n3p.A0S = immutableListA02;
                    n3p.A0E = Long.valueOf(j);
                    n3p.A0G = str20;
                    n3p.A04 = null;
                    n3p.A02(false);
                    n3p.A0C = bool;
                    if (bugReportAttachment != null) {
                        n3p.A0B = bugReportAttachment;
                    }
                    N08 n08 = new N08(n3p, c47091Mc9, str20, j);
                    String string = activity6.getResources().getString(2132019440);
                    String string2 = activity6.getResources().getString(2132019482);
                    C24750yX.A0J(string, string2);
                    NOJ noj = (NOJ) C272118f.A01(132741);
                    NKT.A00 = (WindowManager) AbstractC22360AkL.A0o(activity6);
                    noj.A04 = new Mv6(activity6, AbstractC93764aE.A08(activity6), n08, noj, string, string2);
                    AbstractC10200Or.A09(activity6, C18N.A0E(activity6, ScreencastActivity.class));
                }
                i3 = 884268857;
                C0DX.A0B(i3, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                iA05 = C0DX.A05(-1885511219);
                BugReportFragment bugReportFragment3 = ((BugReporterImagePickerFragment) this.A00).A02;
                if (bugReportFragment3 != null) {
                    bugReportFragment3.A0F.get();
                    AnonymousClass066.A00(bugReportFragment3.A01);
                    FragmentActivity activity7 = bugReportFragment3.getActivity();
                    AnonymousClass066.A00(activity7);
                    ImmutableMap immutableMapA0u = AbstractC44812L6r.A0u(AbstractC47095McD.A00().A03);
                    activity7.finish();
                    activity7.getApplicationContext();
                    immutableMapA0u.get("effectId");
                    immutableMapA0u.get(AbstractC165597oP.A00(435));
                }
                i3 = 880721541;
                C0DX.A0B(i3, iA05);
                return;
            case 44:
                iA05 = C0DX.A05(956553185);
                FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) this.A00;
                C24750yX.A0F(view);
                float f = CropActivity.A02;
                AbstractC48586NBb.A01("ON_CANCEL_CROPPING");
                fbFragmentActivity.finish();
                i3 = 651436108;
                C0DX.A0B(i3, iA05);
                return;
            case 45:
                iA05 = C0DX.A05(-603116888);
                CropActivity cropActivity = (CropActivity) this.A00;
                C24750yX.A0F(view);
                float f2 = CropActivity.A02;
                if (cropActivity.A00 != null) {
                    AbstractC48586NBb.A01("ON_SAVE_CROPPING");
                    SimpleCropView simpleCropView = cropActivity.A00;
                    C24750yX.A0F(simpleCropView);
                    Uri uri3 = simpleCropView.A09;
                    if (uri3 != null) {
                        NLT.A06.A01(simpleCropView.getContext(), uri3, new C49355Nmf(simpleCropView), "LOAD_FULL_SIZE_BITMAP_FOR_SAVING", false, false);
                    }
                }
                cropActivity.finish();
                i3 = 1243333922;
                C0DX.A0B(i3, iA05);
                return;
            case 46:
                iA05 = C0DX.A05(-614804784);
                CropActivity cropActivity2 = (CropActivity) this.A00;
                C24750yX.A0F(view);
                float f3 = CropActivity.A02;
                if (cropActivity2.A00 != null) {
                    AbstractC48586NBb.A01("ON_ROTATE_PHOTO");
                    SimpleCropView simpleCropView2 = cropActivity2.A00;
                    C24750yX.A0F(simpleCropView2);
                    simpleCropView2.A02 = (simpleCropView2.A02 + 90) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
                    float f4 = simpleCropView2.A04 / simpleCropView2.A03;
                    RectF rectF = simpleCropView2.A0B;
                    float f5 = (r3 - 1) - (rectF.top * f4);
                    float f6 = rectF.left * f4;
                    rectF.set((f5 - (rectF.width() * f4)) + 1.0f, f6, f5, ((rectF.height() * f4) + f6) - 1.0f);
                    Bitmap bitmap = simpleCropView2.A05;
                    if (bitmap != null) {
                        SimpleCropView.A01(AbstractC47150MdD.A00(bitmap, 90), simpleCropView2);
                    }
                }
                i3 = 719267882;
                C0DX.A0B(i3, iA05);
                return;
            case 47:
                iA05 = C0DX.A05(-1705337133);
                MessengerAboutLicenseActivity.A1A((MessengerAboutLicenseActivity) this.A00);
                i3 = 1281214743;
                C0DX.A0B(i3, iA05);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                iA05 = C0DX.A05(2095566785);
                ((FbFragmentActivity) this.A00).onBackPressed();
                i3 = -145173704;
                C0DX.A0B(i3, iA05);
                return;
            case 49:
                iA05 = C0DX.A05(758434327);
                ((FbFragmentActivity) this.A00).finish();
                i3 = 1174107034;
                C0DX.A0B(i3, iA05);
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                iA05 = C0DX.A05(459666581);
                Context context4 = (Context) this.A00;
                AbstractC10200Or.A09(context4, AbstractC47203MeC.A00(context4, "com.facebook.messaging.internalprefs.MessengerInternalSessionlessSettingsActivity"));
                i3 = 681841185;
                C0DX.A0B(i3, iA05);
                return;
            case 51:
                iA05 = C0DX.A05(-617123919);
                LJP ljp = (LJP) this.A00;
                C89744Gn c89744Gn = ljp.A00;
                if (c89744Gn != null) {
                    C4b5 c4b5 = new C4b5();
                    c4b5.A00 = ljp;
                    c89744Gn.A00(c4b5);
                }
                i3 = -170489173;
                C0DX.A0B(i3, iA05);
                return;
            case 52:
                iA05 = C0DX.A05(-2140735541);
                C45239LaT c45239LaT = (C45239LaT) this.A00;
                c45239LaT.A05 = !c45239LaT.A05;
                C45239LaT.A01(c45239LaT);
                C45239LaT.A00(c45239LaT);
                C47923MqY c47923MqY = c45239LaT.A04;
                if (c47923MqY != null) {
                    c47923MqY.A01 = c45239LaT.A05;
                }
                LJQ ljq = c45239LaT.A03;
                if (ljq != null) {
                    int selectionStart = ljq.getSelectionStart();
                    c45239LaT.A03.setInputType((c45239LaT.A05 ? 144 : 128) | 1);
                    c45239LaT.A03.setSelection(selectionStart);
                    LJQ ljq2 = c45239LaT.A03;
                    Typeface typeface = ljq2.A00;
                    if (typeface != null) {
                        ljq2.setTypeface(typeface);
                    }
                }
                i3 = -2099866924;
                C0DX.A0B(i3, iA05);
                return;
            case 53:
                iA05 = C0DX.A05(-1494954682);
                Object obj2 = ((LT7) this.A00).A05;
                if (obj2 != null) {
                    ((FbFragmentActivity) obj2).finish();
                }
                i3 = -1984913232;
                C0DX.A0B(i3, iA05);
                return;
            case 54:
                iA05 = C0DX.A05(1488936826);
                LTO lto = (LTO) this.A00;
                LTO.A02(lto, true);
                Preconditions.checkNotNull(lto.A01);
                boolean z6 = lto.A08;
                AccountCandidateModel accountCandidateModel = lto.A01;
                ImmutableList immutableListA012 = z6 ? accountCandidateModel.A01() : AbstractC44813L6s.A0S(accountCandidateModel.A04);
                Bundle bundleA0G3 = C18N.A0G();
                bundleA0G3.putParcelable("accountRecoverySendCodeParamsKey", new AccountRecoverySendConfirmationCodeMethod$Params(lto.A01.f3498id, immutableListA012, lto.A07 ? "messenger_account_switch" : "messenger_account_recovery"));
                AbstractC36439HSu.A0b(lto.A0E).A04(new C45218La2(lto, 1), C1ER.A00(C1EO.A01(bundleA0G3, lto.A02, CallerContext.A06(LTO.class), lto.A03, "account_recovery_send_code", 0, -391336174), true), "resend_confirmation_code");
                i3 = -1687108256;
                C0DX.A0B(i3, iA05);
                return;
            case 55:
                iA05 = C0DX.A05(2115650111);
                LTR ltr = (LTR) this.A00;
                if (ltr.A1V()) {
                    ltr.A07.A04();
                    SearchEditText.A01(ltr.A07, false);
                    AbstractC44813L6s.A13(ltr, 8, 0);
                }
                i3 = 1430811628;
                C0DX.A0B(i3, iA05);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                iA05 = C0DX.A05(-1591041080);
                LTR ltr2 = (LTR) this.A00;
                String strA0p = AbstractC22356AkH.A0p(ltr2.A07);
                if (!AbstractC29281Ij.A09(strA0p)) {
                    LTR.A03(ltr2, strA0p);
                }
                i3 = 72548245;
                C0DX.A0B(i3, iA05);
                return;
            case 57:
                iA05 = C0DX.A05(-1566397704);
                Intent intent3 = (Intent) AbstractC272018e.A05(101243);
                LSo lSo = (LSo) this.A00;
                AbstractC36435HSq.A10(lSo.A05).A03().A0B(lSo.requireContext(), intent3);
                i3 = 277361538;
                C0DX.A0B(i3, iA05);
                return;
            case 58:
                iA05 = C0DX.A05(-1534686832);
                LTQ.A03((LTQ) this.A00, true);
                i3 = -2000415552;
                C0DX.A0B(i3, iA05);
                return;
            case 59:
                iA05 = C0DX.A05(-1460088761);
                LTQ.A03((LTQ) this.A00, false);
                i3 = -212490647;
                C0DX.A0B(i3, iA05);
                return;
            case 60:
                iA05 = C0DX.A05(1103461270);
                LTQ ltq = (LTQ) this.A00;
                ltq.A09 = ltq.A04.A02.isChecked();
                ltq.A00.setVisibility(0);
                ltq.A04.setVisibility(8);
                ltq.A05.setVisibility(8);
                ltq.A01.setVisibility(8);
                Preconditions.checkNotNull(ltq.A02);
                boolean z7 = ltq.A09;
                AccountCandidateModel accountCandidateModel2 = ltq.A02;
                ImmutableList immutableListA013 = z7 ? accountCandidateModel2.A01() : AbstractC44813L6s.A0S(accountCandidateModel2.A04);
                Bundle bundleA0G4 = C18N.A0G();
                bundleA0G4.putParcelable("accountRecoverySendCodeParamsKey", new AccountRecoverySendConfirmationCodeMethod$Params(ltq.A02.f3498id, immutableListA013, ltq.A08 ? "messenger_account_switch" : "messenger_account_recovery"));
                ltq.A07.A04(new C45218La2(ltq, 3), AbstractC44810L6p.A0E(C1EO.A01(bundleA0G4, ECJ.A09(ltq), CallerContext.A06(LTO.class), ltq.A03, "account_recovery_send_code", 0, -886750248)), "messenger_send_code_method_tag");
                i3 = -1374538372;
                C0DX.A0B(i3, iA05);
                return;
            case 61:
                iA05 = C0DX.A05(299727109);
                LTP.A01((LTP) this.A00);
                i3 = -1231204482;
                C0DX.A0B(i3, iA05);
                return;
            case 62:
                iA05 = C0DX.A05(796964833);
                LSj lSj = (LSj) this.A00;
                if (lSj.A01.isChecked()) {
                    i3 = -416706115;
                } else {
                    lSj.A01.setChecked(true);
                    lSj.A02.setChecked(false);
                    i3 = 173218441;
                }
                C0DX.A0B(i3, iA05);
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                iA05 = C0DX.A05(-1252059893);
                LSj lSj2 = (LSj) this.A00;
                if (lSj2.A02.isChecked()) {
                    i3 = 1251762172;
                } else {
                    lSj2.A01.setChecked(false);
                    lSj2.A02.setChecked(true);
                    i3 = 418225363;
                }
                C0DX.A0B(i3, iA05);
                return;
            case 64:
                iA05 = C0DX.A05(-1398415274);
                LSj lSj3 = (LSj) this.A00;
                boolean zIsChecked2 = lSj3.A02.isChecked();
                InterfaceC50414ORp interfaceC50414ORp = lSj3.A00;
                if (interfaceC50414ORp == null) {
                    i3 = -2053584667;
                } else {
                    MessengerAccountRecoveryActivity messengerAccountRecoveryActivity = (MessengerAccountRecoveryActivity) interfaceC50414ORp;
                    LTP ltp = (LTP) messengerAccountRecoveryActivity.BH4().A0X(R.id._name_removed__res_0x7f0b0e48);
                    if (ltp != null) {
                        String str21 = messengerAccountRecoveryActivity.A00;
                        String str22 = messengerAccountRecoveryActivity.A01;
                        ltp.A03 = str21;
                        ltp.A04 = str22;
                        ltp.A05 = zIsChecked2;
                    } else {
                        LTP ltp2 = new LTP();
                        Bundle bundleA0G5 = C18N.A0G();
                        bundleA0G5.putString("candidate_id", messengerAccountRecoveryActivity.A00);
                        bundleA0G5.putString("confirmation_code", messengerAccountRecoveryActivity.A01);
                        bundleA0G5.putBoolean("logout_other_devices", zIsChecked2);
                        ltp2.setArguments(bundleA0G5);
                        ltp2.A01 = messengerAccountRecoveryActivity;
                        AbstractC44812L6r.A1M(AbstractC22357AkI.A0F(messengerAccountRecoveryActivity), ltp2, R.id._name_removed__res_0x7f0b0042);
                    }
                    i3 = 1059493046;
                }
                C0DX.A0B(i3, iA05);
                return;
            case 65:
                iA05 = C0DX.A05(1484257867);
                Context context5 = (Context) this.A00;
                Uri uri4 = C8E0.A00;
                Uri.Builder builderAppendQueryParameter = AbstractC44811L6q.A03("market://details").appendQueryParameter("id", "com.facebook.orca");
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (!arrayListA0t.isEmpty() && (strA0j = C18O.A0j("&", arrayListA0t, null)) != null) {
                    builderAppendQueryParameter.appendQueryParameter("referrer", strA0j);
                }
                Uri uriA06 = ECG.A06(builderAppendQueryParameter);
                Intent intentA08 = AnonymousClass001.A08("android.intent.action.VIEW");
                intentA08.setFlags(268435456);
                intentA08.setData(uriA06);
                if (!C41832JqC.A00(context5, intentA08)) {
                    Uri uriA0A = AbstractC22356AkH.A0A(C8E0.A00.buildUpon(), "id", "com.facebook.orca");
                    C24750yX.A0C(uriA0A);
                    C41832JqC.A00(context5, new Intent("android.intent.action.VIEW", uriA0A));
                }
                i3 = 1839545183;
                C0DX.A0B(i3, iA05);
                return;
            case 66:
                iA05 = C0DX.A05(631476069);
                ThreadSettingsAiGroupActivityChatResetRow threadSettingsAiGroupActivityChatResetRow = (ThreadSettingsAiGroupActivityChatResetRow) this.A00;
                ThreadSummary threadSummary = threadSettingsAiGroupActivityChatResetRow.A03;
                if (threadSummary != null) {
                    GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                    GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, C18O.A0g(threadSummary.A0i), "thread_fbid"), graphQlQueryParamSetA0U2, "input");
                    C273418w.A0J(threadSettingsAiGroupActivityChatResetRow.A02, new C28516Dc6(1), AbstractC93744aC.A0T(threadSettingsAiGroupActivityChatResetRow.A01, C99824lL.A02(graphQlQueryParamSetA0U2, new C84803wu(C23434B8d.class, AbstractC22351AkC.A00(325), null, null, "fbandroid", -883907526, 0, 3007074259L, 3007074259L, false, true))));
                }
                i3 = -2129465366;
                C0DX.A0B(i3, iA05);
                return;
            case 67:
                iA05 = C0DX.A05(-611857241);
                ((InterfaceC30127E9n) this.A00).Cfy(1029);
                i3 = 168124314;
                C0DX.A0B(i3, iA05);
                return;
            case 68:
                iA05 = C0DX.A05(-1714518519);
                ((PIIActivity) this.A00).A3H();
                i3 = -1004085006;
                C0DX.A0B(i3, iA05);
                return;
            case 69:
                iA05 = C0DX.A05(-1279383059);
                ((PIIActivity) this.A00).A3G();
                i3 = -879066143;
                C0DX.A0B(i3, iA05);
                return;
            case 70:
                iA05 = C0DX.A05(-1227771156);
                ((FbFragmentActivity) this.A00).finish();
                i3 = -1223326569;
                C0DX.A0B(i3, iA05);
                return;
            case 71:
                iA05 = C0DX.A05(1344918050);
                ((ChannelListOnDemandPromotionBannerImplementation) this.A00).A02.Br8("cm_channel_list_on_demand_banner");
                i3 = 489978394;
                C0DX.A0B(i3, iA05);
                return;
            case 72:
                iA05 = C0DX.A05(1936424658);
                ((ChannelListServerPromotionBannerImplementation) this.A00).A06.Br8("cm_channel_list_server_banner");
                i3 = -264954422;
                C0DX.A0B(i3, iA05);
                return;
            case 73:
                iA05 = C0DX.A05(1785661122);
                ThreadViewConnectionStatusBanner threadViewConnectionStatusBanner = (ThreadViewConnectionStatusBanner) this.A00;
                ((C472025r) C273418w.A0D(threadViewConnectionStatusBanner.A02)).A09(threadViewConnectionStatusBanner.A01, view.getContext());
                i3 = 1446834415;
                C0DX.A0B(i3, iA05);
                return;
            case 74:
                iA05 = C0DX.A05(2009438779);
                SecretConversationLegacyOpenThreadBannerImplementation.A00((SecretConversationLegacyOpenThreadBannerImplementation) this.A00);
                i3 = -307607078;
                C0DX.A0B(i3, iA05);
                return;
            case 75:
                iA05 = C0DX.A05(88107653);
                SecretConversationLegacyOpenThreadBannerImplementation.A00((SecretConversationLegacyOpenThreadBannerImplementation) this.A00);
                i3 = 1760141378;
                C0DX.A0B(i3, iA05);
                return;
            case 76:
                iA05 = C0DX.A05(868327004);
                SecretConversationLegacyOpenThreadBannerImplementation secretConversationLegacyOpenThreadBannerImplementation = (SecretConversationLegacyOpenThreadBannerImplementation) this.A00;
                LC1 lc1 = secretConversationLegacyOpenThreadBannerImplementation.A00;
                if (lc1 != null) {
                    lc1.A00();
                }
                secretConversationLegacyOpenThreadBannerImplementation.A06.A0C();
                i3 = 1927216388;
                C0DX.A0B(i3, iA05);
                return;
            case 77:
                iA05 = C0DX.A05(1546839168);
                ThreadSettingsViewPreviousChatRow threadSettingsViewPreviousChatRow = (ThreadSettingsViewPreviousChatRow) this.A00;
                Context context6 = threadSettingsViewPreviousChatRow.A00;
                User user = threadSettingsViewPreviousChatRow.A04;
                AbstractC27820D5w.A02(context6, user, "SECRET_CONVERSATION_E2EE_THREAD_SETTINGS");
                C139736gO c139736gO = (C139736gO) C273418w.A0D(threadSettingsViewPreviousChatRow.A02);
                ThreadKey threadKey2 = threadSettingsViewPreviousChatRow.A03;
                String str23 = user.A17;
                C24750yX.A0C(str23);
                String strA004 = AbstractC139746gP.A00(threadKey2);
                if (strA004 != null) {
                    C56332fO c56332fOA04 = C56332fO.A04(C139736gO.A00(c139736gO));
                    if (C0JZ.A00(c56332fOA04)) {
                        c56332fOA04.A0C("event_type", "secret_conversation_post_cutover_thread_detail_entry_point_click_event");
                        c56332fOA04.A0C("thread_id", str23);
                        c56332fOA04.A0C(TraceFieldType.TransportType, strA004);
                        c56332fOA04.A0E(true);
                        c56332fOA04.A0C("thread_type", threadKey2.A06.toString());
                        c56332fOA04.Beo();
                    }
                }
                i3 = 120905960;
                C0DX.A0B(i3, iA05);
                return;
            case 78:
                iA05 = C0DX.A05(334578750);
                MsplitContactExportWebviewLauncher msplitContactExportWebviewLauncher = (MsplitContactExportWebviewLauncher) this.A00;
                SecureWebView secureWebView = msplitContactExportWebviewLauncher.A03;
                if (secureWebView != null) {
                    secureWebView.setVisibility(8);
                    C273418w.A0C(msplitContactExportWebviewLauncher.A08).markerAnnotate(479607691, "cancel_reason", "web_view_dismissed");
                    C273418w.A0C(msplitContactExportWebviewLauncher.A08).markerEnd(479607691, (short) 4);
                    msplitContactExportWebviewLauncher.finish();
                    i3 = 1075268547;
                    C0DX.A0B(i3, iA05);
                    return;
                }
                str3 = "secureWebView";
                break;
            case 79:
                iA05 = C0DX.A05(-409734127);
                ThreadSettingsShareContactRow threadSettingsShareContactRow = (ThreadSettingsShareContactRow) this.A00;
                ((GK1) C273418w.A0D(threadSettingsShareContactRow.A02)).A01(threadSettingsShareContactRow.A00, threadSettingsShareContactRow.A01, threadSettingsShareContactRow.A03, null);
                i3 = -390541419;
                C0DX.A0B(i3, iA05);
                return;
            case 80:
                iA05 = C0DX.A05(774275250);
                ((FbPreferenceActivity) this.A00).finish();
                i3 = 76116998;
                C0DX.A0B(i3, iA05);
                return;
            case 81:
                iA05 = C0DX.A05(-1034985057);
                ((MarketplaceThreadlistPromotionalBannerImplementation) this.A00).A05.Br8("MARKETPLACE_THREAD_LIST_PROMOTIONAL_BANNER");
                i3 = 762299683;
                C0DX.A0B(i3, iA05);
                return;
            case 82:
                iA05 = C0DX.A05(563921361);
                Function0 function0 = ((M27) this.A00).A03;
                if (function0 != null) {
                    function0.invoke();
                }
                i3 = -1466012586;
                C0DX.A0B(i3, iA05);
                return;
            case 83:
                iA05 = C0DX.A05(-1138280531);
                Function0 function02 = ((M29) this.A00).A02;
                if (function02 != null) {
                    function02.invoke();
                }
                i3 = -22496092;
                C0DX.A0B(i3, iA05);
                return;
            case 84:
                iA05 = C0DX.A05(-2138146472);
                NeueNuxContactImportFragment neueNuxContactImportFragment = (NeueNuxContactImportFragment) this.A00;
                NeueNuxContactImportFragment.A04(neueNuxContactImportFragment, "learn_more_click");
                N3U n3u = neueNuxContactImportFragment.A05;
                AbstractC44811L6q.A11(neueNuxContactImportFragment, n3u);
                N3U.A00(n3u, "contact_import_learn_more", RegularImmutableMap.A03);
                ((NuxFragment) neueNuxContactImportFragment).A02.A04("contact_import", "contact_importer_learn_more_clicked");
                NeueNuxContactImportFragment.A03(neueNuxContactImportFragment, 5);
                AbstractC44811L6q.A11(neueNuxContactImportFragment, neueNuxContactImportFragment.A05);
                AbstractC44813L6s.A19(AbstractC93754aD.A0K(), "friend_finder_legal_learn_more", AbstractC47219MeS.A00(neueNuxContactImportFragment.A08));
                Bundle bundleA0G6 = C18N.A0G();
                String string3 = neueNuxContactImportFragment.getString(2132029391);
                String strA0q = AbstractC22356AkH.A0q(neueNuxContactImportFragment, AbstractC22360AkL.A0q(neueNuxContactImportFragment.requireContext()), 2132029390);
                Preconditions.checkNotNull(neueNuxContactImportFragment.A00);
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                if (mobileConfigUnsafeContext.Ac4(36319325787405503L)) {
                    string3 = mobileConfigUnsafeContext.BGD(36882275742188896L);
                    strA0q = mobileConfigUnsafeContext.BGD(36882275742123359L);
                }
                Integer num3 = C0RG.A00;
                String string4 = neueNuxContactImportFragment.getString(2132029389);
                NeueNuxLearnMoreViewModel neueNuxLearnMoreViewModel = new NeueNuxLearnMoreViewModel();
                neueNuxLearnMoreViewModel.A03 = string3;
                neueNuxLearnMoreViewModel.A02 = strA0q;
                neueNuxLearnMoreViewModel.A04 = true;
                neueNuxLearnMoreViewModel.A00 = num3;
                neueNuxLearnMoreViewModel.A01 = string4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                bundleA0G6.putParcelable(AbstractC22351AkC.A00(107), neueNuxLearnMoreViewModel);
                neueNuxContactImportFragment.A1d(bundleA0G6, "open_learn_more", "nux_learn_more_screen");
                i3 = 965501905;
                C0DX.A0B(i3, iA05);
                return;
            case 85:
                iA05 = C0DX.A05(-1935042216);
                Integer num4 = C0RG.A00;
                NeueNuxContactImportFragment neueNuxContactImportFragment2 = (NeueNuxContactImportFragment) this.A00;
                RequestPermissionsConfig requestPermissionsConfig = NeueNuxContactImportFragment.A0N;
                if (num4.equals(neueNuxContactImportFragment2.A08)) {
                    AbstractC272018e.A05(68401);
                    MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(neueNuxContactImportFragment2.requireContext(), 66203);
                    Context contextRequireContext = neueNuxContactImportFragment2.requireContext();
                    C24750yX.A0I(contextRequireContext, migColorScheme);
                    C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorScheme);
                    c23061AwO.A0M(2132029395);
                    MSV msv = neueNuxContactImportFragment2.A06;
                    Preconditions.checkNotNull(msv);
                    Context context7 = msv.A00;
                    Resources resources = context7.getResources();
                    C24750yX.A0C(resources);
                    C0DK c0dk = new C0DK(resources);
                    c0dk.A03(AbstractC93744aC.A0l(context7.getResources(), context7.getResources().getString(2132018603), 2132029393));
                    c0dk.A03("\n");
                    c0dk.A02(2132029394);
                    c23061AwO.A0J(c0dk.A00());
                    c23061AwO.A07(DialogInterfaceOnClickListenerC48749NQv.A01(neueNuxContactImportFragment2, 27));
                    DialogInterfaceOnClickListenerC48749NQv.A02(c23061AwO, neueNuxContactImportFragment2, 26, 2132029486);
                    AbstractC22355AkG.A17(c23061AwO);
                } else {
                    N3U n3u2 = neueNuxContactImportFragment2.A05;
                    AbstractC44811L6q.A11(neueNuxContactImportFragment2, n3u2);
                    N3U.A00(n3u2, "contact_import_not_now", RegularImmutableMap.A03);
                    ((NuxFragment) neueNuxContactImportFragment2).A02.A04("contact_import", "contact_importer_not_now_clicked");
                    NeueNuxContactImportFragment.A01(neueNuxContactImportFragment2);
                }
                NeueNuxContactImportFragment.A04(neueNuxContactImportFragment2, "secondary_click");
                NeueNuxContactImportFragment.A03(neueNuxContactImportFragment2, 4);
                i3 = 931695722;
                C0DX.A0B(i3, iA05);
                return;
            case 86:
                iA05 = C0DX.A05(298374215);
                NeueNuxContactImportFragment neueNuxContactImportFragment3 = (NeueNuxContactImportFragment) this.A00;
                NeueNuxContactImportFragment.A03(neueNuxContactImportFragment3, 3);
                C48033MsT c48033MsT = (C48033MsT) neueNuxContactImportFragment3.A0H.get();
                FbUserSession fbUserSession3 = neueNuxContactImportFragment3.A00;
                Preconditions.checkNotNull(fbUserSession3);
                Context contextRequireContext2 = neueNuxContactImportFragment3.requireContext();
                C47768Mns c47768Mns = neueNuxContactImportFragment3.A0J;
                CallerContext callerContextA06 = CallerContext.A06(NeueNuxContactImportFragment.class);
                LL8 ll8A08 = AbstractC44811L6q.A08(neueNuxContactImportFragment3, "contact_sync_tag");
                c48033MsT.A00 = ll8A08;
                ll8A08.A00 = new C45213LZx(c48033MsT, c47768Mns, 1);
                c48033MsT.A00.A1S(c48033MsT.A02.A01(contextRequireContext2, 2132030696));
                c48033MsT.A00.A1Q(C18N.A0G(), fbUserSession3, callerContextA06, C18M.A00(336), false);
                i3 = -1191939916;
                C0DX.A0B(i3, iA05);
                return;
            case 87:
                iA05 = C0DX.A05(-1067716537);
                NeueNuxContactImportFragment neueNuxContactImportFragment4 = (NeueNuxContactImportFragment) this.A00;
                NeueNuxContactImportFragment.A04(neueNuxContactImportFragment4, "primary_click");
                NeueNuxContactImportFragment.A03(neueNuxContactImportFragment4, 2);
                N3U n3u3 = neueNuxContactImportFragment4.A05;
                AbstractC44811L6q.A11(neueNuxContactImportFragment4, n3u3);
                N3U.A00(n3u3, "contact_import_sync_contacts_clicked", RegularImmutableMap.A03);
                ((NuxFragment) neueNuxContactImportFragment4).A02.A04("contact_import", "contact_importer_turn_on_clicked");
                C51p c51p = neueNuxContactImportFragment4.A07;
                Preconditions.checkNotNull(c51p);
                c51p.A01(neueNuxContactImportFragment4).AHe(NeueNuxContactImportFragment.A0N, new M0l(neueNuxContactImportFragment4, 3), NeueNuxContactImportFragment.A0O);
                i3 = -153720152;
                C0DX.A0B(i3, iA05);
                return;
            case 88:
                iA05 = C0DX.A05(-878460760);
                NuxAccountSwitchCompleteFragment nuxAccountSwitchCompleteFragment = (NuxAccountSwitchCompleteFragment) this.A00;
                CallerContext callerContext = NuxAccountSwitchCompleteFragment.A08;
                C48099Mtg c48099Mtg = nuxAccountSwitchCompleteFragment.A02;
                AnonymousClass066.A00(c48099Mtg);
                AnonymousClass066.A00(nuxAccountSwitchCompleteFragment.A00);
                N3U n3u4 = c48099Mtg.A03;
                C0M4 c0m4 = c48099Mtg.A01;
                FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
                C28051Cd c28051Cd = C30721Ph.A02;
                N3U.A00(n3u4, "account_switch_complete_continue", ImmutableMap.m424of((Object) Property.SYMBOL_Z_ORDER_SOURCE, (Object) fbSharedPreferencesA0Q.BGI(c28051Cd, "")));
                C48c c48cA0V = C18P.A0V(c0m4);
                C0M4 c0m42 = c48099Mtg.A02;
                c48cA0V.Co4(((C30721Ph) c0m42.get()).A01());
                c48cA0V.Co4(((C30721Ph) c0m42.get()).A00());
                c48cA0V.Co4(c28051Cd);
                c48cA0V.commit();
                C48c c48cA0V2 = C18P.A0V(c0m4);
                c48cA0V2.Co4(C34317GHx.A02);
                c48cA0V2.commit();
                nuxAccountSwitchCompleteFragment.A1e(null, null);
                C37931kS c37931kS = (C37931kS) nuxAccountSwitchCompleteFragment.A05.get();
                AnonymousClass066.A00(nuxAccountSwitchCompleteFragment.A00);
                c37931kS.A07(EnumC46611MHt.A1O);
                i3 = -1991479651;
                C0DX.A0B(i3, iA05);
                return;
            case 89:
                iA05 = C0DX.A05(-346980737);
                MW0 mw0 = ((RequestCodeFragment) this.A00).A02;
                MXK mxk = mw0.A07;
                N3U.A00(mxk.A01, "request_code_not_now", RegularImmutableMap.A03);
                mxk.A02.A04("request_code", "phone_confirmation_request_code_not_now_click");
                mw0.A08.A00.A1e("RequestCodeFragment.action_skip", "nux_phone_confirmation_skip");
                i3 = -1697400426;
                C0DX.A0B(i3, iA05);
                return;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                iA05 = C0DX.A05(32240629);
                RequestCodeFragment requestCodeFragment = (RequestCodeFragment) this.A00;
                C48c c48cEdit = C273418w.A0B(((C48395N2m) requestCodeFragment.A09.get()).A00).edit();
                c48cEdit.Co4(C1DM.A7W);
                c48cEdit.commit();
                MW0 mw02 = requestCodeFragment.A02;
                String str24 = requestCodeFragment.A0A.A00;
                String str25 = requestCodeFragment.A0B.A00;
                String str26 = requestCodeFragment.A06;
                String str27 = requestCodeFragment.A05;
                RequestConfirmationCodeParams requestConfirmationCodeParamsA01 = requestCodeFragment.A04;
                C106444zJ c106444zJ = mw02.A0A;
                FbUserSession fbUserSession4 = mw02.A02;
                C30841Pv c30841Pv = c106444zJ.A00;
                C1QL c1ql = C1QL.A2e;
                String strA04 = c30841Pv.A04(c1ql) != null ? c106444zJ.A00.A04(c1ql) : "";
                GD0 gd0 = mw02.A09;
                LL8 ll8 = gd0.A01;
                if (ll8 != null && ll8.A1T()) {
                    if (requestConfirmationCodeParamsA01 == null) {
                        i5 = 0;
                    }
                    mw02.A07.A00(Integer.toString(i5));
                    requestCodeFragment.A04 = requestConfirmationCodeParamsA01;
                    i3 = -241454465;
                    C0DX.A0B(i3, iA05);
                    return;
                }
                requestConfirmationCodeParamsA01 = RequestConfirmationCodeParams.A01(str24, str25, strA04, str26, str27, requestConfirmationCodeParamsA01 == null ? 1 : requestConfirmationCodeParamsA01.A00 + 1);
                mw02.A0B.A01 = null;
                gd0.A02(fbUserSession4, requestConfirmationCodeParamsA01);
                i5 = requestConfirmationCodeParamsA01.A00;
                mw02.A07.A00(Integer.toString(i5));
                requestCodeFragment.A04 = requestConfirmationCodeParamsA01;
                i3 = -241454465;
                C0DX.A0B(i3, iA05);
                return;
            case 91:
                iA05 = C0DX.A05(-1568789423);
                PartialNuxCameraFragment partialNuxCameraFragment = (PartialNuxCameraFragment) this.A00;
                N3U n3u5 = partialNuxCameraFragment.A0K;
                AnonymousClass066.A00(n3u5);
                AnonymousClass066.A00(partialNuxCameraFragment.A0B);
                N3U.A00(n3u5, "camera_continue_click", null);
                partialNuxCameraFragment.A0Z.A04("take_profile_picture", "partial_camera_continue_click");
                AnonymousClass066.A00(partialNuxCameraFragment.A0O);
                AnonymousClass066.A00(partialNuxCameraFragment.A01);
                AnonymousClass066.A00(partialNuxCameraFragment.A00);
                QPG qpg = partialNuxCameraFragment.A0D;
                AnonymousClass066.A00(qpg);
                Bitmap bitmap2 = partialNuxCameraFragment.A01;
                Bitmap bitmap3 = partialNuxCameraFragment.A00;
                AnonymousClass066.A00(partialNuxCameraFragment.A0E);
                NON non = partialNuxCameraFragment.A0C;
                AnonymousClass066.A00(non);
                Preconditions.checkState(non.A0D);
                qpg.A01(bitmap2, bitmap3);
                ListenableFuture listenableFutureA00 = LAp.A00((AnonymousClass469) partialNuxCameraFragment.A0V.get(), partialNuxCameraFragment, 14);
                LFk lFkA00 = LFk.A00(partialNuxCameraFragment, 21);
                AnonymousClass469 anonymousClass469 = partialNuxCameraFragment.A0O;
                AnonymousClass066.A00(anonymousClass469);
                C1E6.A0E(lFkA00, listenableFutureA00, anonymousClass469);
                i3 = -2022798343;
                C0DX.A0B(i3, iA05);
                return;
            case 92:
                iA05 = C0DX.A05(431551978);
                PartialNuxCameraFragment partialNuxCameraFragment2 = (PartialNuxCameraFragment) this.A00;
                N3U n3u6 = partialNuxCameraFragment2.A0K;
                AnonymousClass066.A00(n3u6);
                AnonymousClass066.A00(partialNuxCameraFragment2.A0B);
                N3U.A00(n3u6, "camera_retake_click", null);
                partialNuxCameraFragment2.A0Z.A04("take_profile_picture", "partial_camera_retake_click");
                partialNuxCameraFragment2.A03.setVisibility(0);
                partialNuxCameraFragment2.A0J.setVisibility(4);
                C113475Ty c113475Ty = partialNuxCameraFragment2.A0M;
                if (c113475Ty != null) {
                    c113475Ty.A04();
                }
                PartialNuxCameraFragment.A01(partialNuxCameraFragment2);
                i3 = -2087024001;
                C0DX.A0B(i3, iA05);
                return;
            case 93:
                iA05 = C0DX.A05(-243027150);
                PartialNuxCameraFragment partialNuxCameraFragment3 = (PartialNuxCameraFragment) this.A00;
                N3U n3u7 = partialNuxCameraFragment3.A0K;
                AnonymousClass066.A00(n3u7);
                AnonymousClass066.A00(partialNuxCameraFragment3.A0B);
                N3U.A00(n3u7, "camera_gallery_click", null);
                partialNuxCameraFragment3.A0Z.A04("take_profile_picture", "partial_camera_show_gallery_click");
                FKM fkm = FKM.A03;
                CropImageParams cropImageParams = new CropImageParams();
                C5VO c5vo = C5VO.A0G;
                new SingletonImmutableSet(c5vo);
                PickMediaDialogFragment.A06(new PickMediaDialogParams(cropImageParams, fkm, C18M.A00(1994), new SingletonImmutableSet(c5vo), false)).A0x(partialNuxCameraFragment3.getChildFragmentManager(), "profile_picture_pick_media_fragment");
                i3 = 1064320566;
                C0DX.A0B(i3, iA05);
                return;
            case 94:
                iA05 = C0DX.A05(1933818711);
                PartialNuxCameraFragment partialNuxCameraFragment4 = (PartialNuxCameraFragment) this.A00;
                N3U n3u8 = partialNuxCameraFragment4.A0K;
                AnonymousClass066.A00(n3u8);
                AnonymousClass066.A00(partialNuxCameraFragment4.A0B);
                N3U.A00(n3u8, "camera_take_photo_click", null);
                partialNuxCameraFragment4.A0Z.A04("take_profile_picture", "partial_camera_take_photo_click");
                InterfaceC165107nL interfaceC165107nL = partialNuxCameraFragment4.A0L;
                AnonymousClass066.A00(interfaceC165107nL);
                if (interfaceC165107nL.BRh("android.permission.CAMERA")) {
                    C46886MUs c46886MUs = partialNuxCameraFragment4.A0E;
                    AnonymousClass066.A00(c46886MUs);
                    C48017MsA c48017MsA = c46886MUs.A03;
                    View view2 = partialNuxCameraFragment4.A07;
                    Animation animation = partialNuxCameraFragment4.A0A;
                    AnonymousClass066.A00(animation);
                    view2.startAnimation(animation);
                    PartialNuxCameraFragment.A04(partialNuxCameraFragment4, c48017MsA.A01.getWidth(), c48017MsA.A01.getHeight());
                    Bitmap bitmap4 = partialNuxCameraFragment4.A01;
                    AnonymousClass066.A00(bitmap4);
                    c48017MsA.A01.getBitmap(bitmap4);
                    NON non2 = partialNuxCameraFragment4.A0C;
                    AnonymousClass066.A00(non2);
                    non2.A06();
                    C113475Ty c113475Ty2 = partialNuxCameraFragment4.A0M;
                    if (c113475Ty2 != null) {
                        c113475Ty2.A07(0.0d);
                    }
                    PartialNuxCameraFragment.A03(partialNuxCameraFragment4, C01872._name_removed__res_0x7f180025);
                    PartialNuxCameraFragment.A02(partialNuxCameraFragment4);
                } else {
                    PartialNuxCameraFragment.A01(partialNuxCameraFragment4);
                }
                i3 = 1446084503;
                C0DX.A0B(i3, iA05);
                return;
            case 95:
                iA05 = C0DX.A05(1740136573);
                PartialNuxCameraFragment partialNuxCameraFragment5 = (PartialNuxCameraFragment) this.A00;
                N3U n3u9 = partialNuxCameraFragment5.A0K;
                AnonymousClass066.A00(n3u9);
                AnonymousClass066.A00(partialNuxCameraFragment5.A0B);
                N3U.A00(n3u9, "camera_flip_click", null);
                partialNuxCameraFragment5.A0Z.A04("take_profile_picture", "partial_camera_camera_flip_click");
                NON non3 = partialNuxCameraFragment5.A0C;
                AnonymousClass066.A00(non3);
                Preconditions.checkState(non3.A0D);
                NON.A01(ECI.A0F(non3.A04), non3, C0RG.A0C);
                i3 = 630379637;
                C0DX.A0B(i3, iA05);
                return;
            case 96:
                iA05 = C0DX.A05(-1788411920);
                LT0.A02((LT0) this.A00);
                i3 = 2105840944;
                C0DX.A0B(i3, iA05);
                return;
            case 97:
                iA05 = C0DX.A05(935392728);
                LT0.A03((LT0) this.A00);
                i3 = -708148061;
                C0DX.A0B(i3, iA05);
                return;
            case 98:
                iA05 = C0DX.A05(591058548);
                LT0.A02((LT0) this.A00);
                i3 = 2062610684;
                C0DX.A0B(i3, iA05);
                return;
            case 99:
                iA05 = C0DX.A05(-693825905);
                LT0.A03((LT0) this.A00);
                i3 = -1378788688;
                C0DX.A0B(i3, iA05);
                return;
            case 100:
                iA05 = C0DX.A05(2044515477);
                C46422Lzs c46422Lzs = (C46422Lzs) this.A00;
                CallerContext callerContext2 = C46422Lzs.A0C;
                AbstractC44811L6q.A0t(C18N.A0E(c46422Lzs.getContext(), QuickPromotionSettingsActivity.class), c46422Lzs, AbstractC93754aD.A0c(c46422Lzs.A09));
                i3 = -2009169546;
                C0DX.A0B(i3, iA05);
                return;
            case 101:
                iA05 = C0DX.A05(-2026329115);
                ((LC1) this.A00).A00();
                i3 = -1628667831;
                C0DX.A0B(i3, iA05);
                return;
            case 102:
                iA05 = C0DX.A05(-530077219);
                MVj mVj = (MVj) this.A00;
                NM5 nm5 = mVj.A01;
                if (nm5 != null) {
                    nm5.A04(null);
                    if (AbstractC33474FqD.A00(nm5.A0B.primaryAction) && (onClickListener = mVj.A00) != null) {
                        onClickListener.onClick(view);
                    }
                }
                i3 = 628724356;
                C0DX.A0B(i3, iA05);
                return;
            case 103:
                iA05 = C0DX.A05(-482223597);
                MVj mVj2 = (MVj) this.A00;
                NM5 nm52 = mVj2.A01;
                if (nm52 != null) {
                    nm52.A05(null);
                    if (AbstractC33474FqD.A00(nm52.A0B.secondaryAction) && (onClickListener2 = mVj2.A00) != null) {
                        onClickListener2.onClick(view);
                    }
                }
                i3 = 2052924269;
                C0DX.A0B(i3, iA05);
                return;
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                iA05 = C0DX.A05(1974088678);
                LT2 lt2 = (LT2) this.A00;
                InterfaceC22204Ahd interfaceC22204Ahd = lt2.A08;
                if (interfaceC22204Ahd != null) {
                    interfaceC22204Ahd.CYu(lt2.getContext(), null, null, null, lt2.A00);
                }
                C47776Mo0 c47776Mo0 = lt2.A05;
                if (c47776Mo0 != null && (c208749vw = c47776Mo0.A00.A02) != null) {
                    c208749vw.A00();
                }
                if (lt2.A07 != null) {
                    InputMethodManager inputMethodManager = (InputMethodManager) C273418w.A0D(lt2.A0D);
                    FbEditText fbEditText = lt2.A07;
                    inputMethodManager.hideSoftInputFromWindow(fbEditText != null ? fbEditText.getWindowToken() : null, 0);
                }
                i3 = -1851516649;
                C0DX.A0B(i3, iA05);
                return;
            case 105:
                iA05 = C0DX.A05(117803736);
                LT2 lt22 = (LT2) this.A00;
                FbEditText fbEditText2 = lt22.A07;
                if (fbEditText2 != null) {
                    lt22.A0B = String.valueOf(fbEditText2.getText());
                    InputMethodManager inputMethodManager2 = (InputMethodManager) C273418w.A0D(lt22.A0D);
                    FbEditText fbEditText3 = lt22.A07;
                    inputMethodManager2.hideSoftInputFromWindow(fbEditText3 != null ? fbEditText3.getWindowToken() : null, 0);
                }
                InterfaceC22204Ahd interfaceC22204Ahd2 = lt22.A08;
                if (interfaceC22204Ahd2 != null) {
                    interfaceC22204Ahd2.CYu(lt22.getContext(), lt22.A0A, lt22.A09, lt22.A0B, lt22.A00);
                }
                ViewGroup viewGroup = (ViewGroup) lt22.A04;
                if (viewGroup != null) {
                    viewGroup.removeAllViews();
                    LayoutInflater layoutInflater2 = lt22.A01;
                    if (layoutInflater2 == null) {
                        str3 = "layoutInflater";
                        break;
                    } else {
                        View viewInflate = layoutInflater2.inflate(C01932._name_removed__res_0x7f1e01d7, (ViewGroup) null);
                        C24750yX.A0C(viewInflate);
                        TextView textViewA0B = AbstractC165607oQ.A0B(viewInflate, R.id._name_removed__res_0x7f0b16bc);
                        MigColorScheme migColorScheme2 = lt22.A06;
                        str3 = "migColorScheme";
                        if (migColorScheme2 != null) {
                            AbstractC22355AkG.A16(textViewA0B, migColorScheme2);
                            String strA0f2 = C18O.A0f(lt22.requireContext(), AbstractC22360AkL.A0q(lt22.requireContext()), 2132020793);
                            C24750yX.A0C(strA0f2);
                            TextView textViewA0C = ECI.A0C(viewInflate, R.id._name_removed__res_0x7f0b16bb);
                            textViewA0C.setText(strA0f2);
                            MigColorScheme migColorScheme3 = lt22.A06;
                            if (migColorScheme3 != null) {
                                AbstractC22355AkG.A16(textViewA0C, migColorScheme3);
                                TextView textViewA0C2 = ECI.A0C(viewInflate, R.id._name_removed__res_0x7f0b0351);
                                MigColorScheme migColorScheme4 = lt22.A06;
                                if (migColorScheme4 != null) {
                                    AbstractC22355AkG.A16(textViewA0C2, migColorScheme4);
                                    A01(textViewA0C2, lt22, 106);
                                    viewGroup.addView(viewInflate);
                                    C47776Mo0 c47776Mo02 = lt22.A05;
                                    if (c47776Mo02 != null && (c208749vw2 = c47776Mo02.A00.A02) != null) {
                                        C8G2.A04(c208749vw2.A00);
                                    }
                                }
                            }
                        }
                    }
                }
                i3 = 1465508802;
                C0DX.A0B(i3, iA05);
                return;
            case 106:
                iA05 = C0DX.A05(-285748879);
                C47776Mo0 c47776Mo03 = ((LT2) this.A00).A05;
                if (c47776Mo03 != null && (c208749vw3 = c47776Mo03.A00.A02) != null) {
                    c208749vw3.A00();
                }
                i3 = 463575736;
                C0DX.A0B(i3, iA05);
                return;
            case 107:
                iA05 = C0DX.A05(1739499518);
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                if (interfaceC875145mA00.Baj()) {
                    long j2 = ThreadSettingsFollowingRow.A03;
                    ThreadSummary threadSummary2 = ((ThreadSettingsFollowingRow) this.A00).A02;
                    long j3 = (threadSummary2 == null || (threadKey = threadSummary2.A0i) == null) ? -1L : threadKey.A04;
                    Bundle bundleA0G7 = C18N.A0G();
                    bundleA0G7.putLong("thread_key", j3);
                    C25721C6s c25721C6s = new C25721C6s();
                    c25721C6s.setArguments(bundleA0G7);
                    interfaceC875145mA00.DA6(c25721C6s, C0RG.A0u, AbstractC22351AkC.A00(762));
                }
                i3 = -873411003;
                C0DX.A0B(i3, iA05);
                return;
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                iA05 = C0DX.A05(729893333);
                PhoneReconfirmationForkFragment phoneReconfirmationForkFragment = (PhoneReconfirmationForkFragment) this.A00;
                phoneReconfirmationForkFragment.A0A = true;
                phoneReconfirmationForkFragment.A09.setChecked(true);
                phoneReconfirmationForkFragment.A08.setChecked(false);
                phoneReconfirmationForkFragment.A02.setEnabled(true);
                i3 = -39319406;
                C0DX.A0B(i3, iA05);
                return;
            case 109:
                iA05 = C0DX.A05(-1895385794);
                PhoneReconfirmationForkFragment phoneReconfirmationForkFragment2 = (PhoneReconfirmationForkFragment) this.A00;
                phoneReconfirmationForkFragment2.A0A = false;
                phoneReconfirmationForkFragment2.A09.setChecked(false);
                phoneReconfirmationForkFragment2.A08.setChecked(true);
                phoneReconfirmationForkFragment2.A02.setEnabled(true);
                i3 = -1622645927;
                C0DX.A0B(i3, iA05);
                return;
            case 110:
                iA05 = C0DX.A05(608838093);
                PhoneReconfirmationForkFragment phoneReconfirmationForkFragment3 = (PhoneReconfirmationForkFragment) this.A00;
                if (phoneReconfirmationForkFragment3.A0A) {
                    C0M4 c0m43 = phoneReconfirmationForkFragment3.A0C;
                    GDV gdv = (GDV) c0m43.get();
                    AnonymousClass066.A00(phoneReconfirmationForkFragment3.A05);
                    if (gdv.A00() != null) {
                        GDV gdv2 = (GDV) c0m43.get();
                        AnonymousClass066.A00(phoneReconfirmationForkFragment3.A05);
                        User userA00 = gdv2.A00();
                        bundleA0G = C18N.A0G();
                        bundleA0G.putParcelable("matched_facebook_user", userA00);
                        bundleA0G.putBoolean("should_allow_account_reactivation_key", false);
                        cls = PhoneReconfirmationLoginFragment.class;
                    } else {
                        String strA005 = phoneReconfirmationForkFragment3.A06.A00(null);
                        String strA015 = phoneReconfirmationForkFragment3.A06.A01(null);
                        if (TextUtils.isEmpty(strA005) || TextUtils.isEmpty(strA015)) {
                            phoneReconfirmationForkFragment3.A0A = false;
                        }
                        boolean z8 = phoneReconfirmationForkFragment3.A0A;
                        if (z8) {
                            if (strA015 != null) {
                                boolean z9 = strA005 != null;
                                C0CO.A04(z9);
                            }
                        }
                        bundleA0G = C18N.A0G();
                        bundleA0G.putBoolean("use_same_phone_number", z8);
                        if (strA005 != null) {
                            bundleA0G.putString("iso_country_code", strA005);
                        }
                        if (strA015 != null) {
                            bundleA0G.putString("phone_number", strA015);
                        }
                        NGg.A00(AbstractC44815L6u.A0A("phone_reconfirmation_fork_continue_button_click_event"), phoneReconfirmationForkFragment3.A07, "phone_reconfirmation_fork_screen", ImmutableMap.m424of((Object) "using_new_number", (Object) Boolean.toString(phoneReconfirmationForkFragment3.A08.isChecked())));
                        cls = PhoneReconfirmationRequestCodeFragment.class;
                    }
                    NEZ.A00(bundleA0G, phoneReconfirmationForkFragment3, cls);
                    i3 = -1496659377;
                }
                C0DX.A0B(i3, iA05);
                return;
            case 111:
                iA05 = C0DX.A05(2144424600);
                PhoneReconfirmationLoginFragment phoneReconfirmationLoginFragment = (PhoneReconfirmationLoginFragment) this.A00;
                if (phoneReconfirmationLoginFragment.A07 != null) {
                    C18960nH.A0G("PhoneReconfirmationLoginFragment", "Authentication is already in progress");
                } else {
                    FbUserSession fbUserSessionA09 = ECJ.A09(phoneReconfirmationLoginFragment);
                    phoneReconfirmationLoginFragment.A09.A03("phone_reconfirmation_fb_login_screen", "phone_reconfirmation_fb_auth_submit");
                    Bundle bundleA0G8 = C18N.A0G();
                    if (phoneReconfirmationLoginFragment.A0D) {
                        PhoneNumberParam phoneNumberParam = phoneReconfirmationLoginFragment.A08;
                        C0CO.A02(phoneNumberParam);
                        str2 = phoneNumberParam.A02;
                    } else {
                        str2 = phoneReconfirmationLoginFragment.A0B.A17;
                    }
                    bundleA0G8.putParcelable("passwordCredentials", new PasswordCredentials(str2, C0RG.A01, AbstractC22356AkH.A0p(phoneReconfirmationLoginFragment.A02)));
                    LL8 ll8A082 = AbstractC44811L6q.A08(phoneReconfirmationLoginFragment, "loginOperationFragment");
                    phoneReconfirmationLoginFragment.A07 = ll8A082;
                    N1H.A00(ll8A082, phoneReconfirmationLoginFragment, 8);
                    ll8A082.A1S(new C34820Gfu(phoneReconfirmationLoginFragment.getContext(), 2132024909));
                    phoneReconfirmationLoginFragment.A07.A1R(bundleA0G8, fbUserSessionA09, C18M.A00(163));
                }
                i3 = 1638443761;
                C0DX.A0B(i3, iA05);
                return;
            case 112:
                iA05 = C0DX.A05(-161959902);
                PhoneReconfirmationLoginFragment.A01((PhoneReconfirmationLoginFragment) this.A00);
                i3 = 1560501211;
                C0DX.A0B(i3, iA05);
                return;
            case 113:
                iA05 = C0DX.A05(-1351239639);
                PhoneReconfirmationLoginFragment phoneReconfirmationLoginFragment2 = (PhoneReconfirmationLoginFragment) this.A00;
                PhoneNumberParam phoneNumberParam2 = phoneReconfirmationLoginFragment2.A08;
                String str28 = phoneReconfirmationLoginFragment2.A0C;
                C0CO.A02(phoneNumberParam2);
                C0CO.A02(str28);
                Bundle bundleA0G9 = C18N.A0G();
                bundleA0G9.putParcelable("phoneNumber", phoneNumberParam2);
                bundleA0G9.putString("confirmationCode", str28);
                NEZ.A00(bundleA0G9, phoneReconfirmationLoginFragment2, PhoneReconfirmationReactivatingAccountFragment.class);
                i3 = -1270264164;
                C0DX.A0B(i3, iA05);
                return;
            default:
                iA05 = C0DX.A05(843941170);
                PhoneReconfirmationRequestCodeFragment.A01((PhoneReconfirmationRequestCodeFragment) this.A00);
                i3 = -235635146;
                C0DX.A0B(i3, iA05);
                return;
        }
        C24750yX.A0O(str3);
        throw C0RU.createAndThrow();
    }
}
