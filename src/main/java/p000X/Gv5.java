package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.TwoStatePreference;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.about.MessengerAboutLicenseActivity;
import com.facebook.messaging.about.deactivate.DeactivateMessengerActivity;
import com.facebook.messaging.accountpassword.AccountPasswordSetupActivity;
import com.facebook.messaging.archivedchats.plugins.archivedchats.archivedchatsitem.ArchivedChatsSetting;
import com.facebook.messaging.authapplock.setting.SendToSettingsDialogFragment;
import com.facebook.messaging.business.bizrtc.pagertcsettings.PageRTCDisableCallingWarningBottomSheet;
import com.facebook.messaging.business.plugins.automations.mesettings.BusinessAutomationSettings;
import com.facebook.messaging.business.plugins.leadoutcomes.leadformsettings.LeadFormSettings;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.communitylistmanagement.dialogs.UnmuteAndUnhideCommunityDialogFragment;
import com.facebook.messaging.communitymessaging.communitynotificationsettings.fragment.MuteCommunityNotificationDialogFragment;
import com.facebook.messaging.communitymessaging.plugins.communitynavigation.threadsettingsrow.CommunityNavigationThreadSettingsRow;
import com.facebook.messaging.emoji.MessengerEmojiColorPickerFragment;
import com.facebook.messaging.facebookentrypoint.plugins.fbentrypoint.entrypoint.FacebookEntrypointImplementation;
import com.facebook.messaging.familycenter.plugins.settings.impl.FamilyCenterSetting;
import com.facebook.messaging.graph.plugins.usercontrols.hidecontact.privacycontrols.HideContactPrivacyControlSettingsRow;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.internalsetting.plugins.mesettings.internalsetting.InternalSettingImplementation;
import com.facebook.messaging.location.addresspicker.AddressPickerLocationDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.audience.picker.MontageAudiencePickerActivity;
import com.facebook.messaging.montage.blocking.MontageHiddenUsersActivity;
import com.facebook.messaging.nativepagereply.plugins.datapermissions.mesettings.BusinessInboxDataPermissionsSetting;
import com.facebook.messaging.notify.plugins.settings.mesetting.NotificationsAndSoundsSetting;
import com.facebook.messaging.omnipicker.datamodel.M4OmnipickerParam;
import com.facebook.messaging.photos.setting.MessengerMediaDownloadControlActivity;
import com.facebook.messaging.professionalmode.businesstools.plugins.enablementexperience.mesettings.ProModeBusinessToolsSetting;
import com.facebook.messaging.professionalmode.businesstools.settings.ProModeBusinessToolsSettingsActivity;
import com.facebook.messaging.qrcode.fragments.fullscreenfragment.QrCodeFragment;
import com.facebook.messaging.qrcode.plugins.mesettings.QrCodeSetting;
import com.facebook.messaging.questhub.plugins.entrypoint.questsetting.nonowner.QuestHubNonOwnerSetting;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.contentdiscovery.bottomsheet.LifeEventsBottomSheetDialogFragment;
import com.facebook.messaging.sharing.contentdiscovery.model.LifeEvent;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.wellbeing.selfremediation.globalblock.redesign.BlockPeopleActivityV2;
import com.facebook.messaging.wellbeing.selfremediation.restrict.plugins.privacysettings.RestrictedListPrivacySettings;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.user.model.User;
import com.facebook.widget.tokenizedtypeahead.TokenizedAutoCompleteTextView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.C0424R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gv5 implements UBW {

    /* renamed from: $t */
    public final int f1928$t;
    public final Object A00;

    public Gv5(Object obj, int i) {
        this.f1928$t = i;
        this.A00 = obj;
    }

    public static C40311pR A00(F4M f4m, Object obj) {
        C24750yX.A0F(obj);
        C40311pR c40311pR = f4m.A01;
        C24750yX.A0F(c40311pR);
        return c40311pR;
    }

    public static C30607EVz A01(Gv5 gv5) {
        C30607EVz c30607EVz = ((C34959GiC) gv5.A00).A00;
        NavigationTrigger navigationTrigger = C30607EVz.A1A;
        return c30607EVz;
    }

    public static GLA A02(GRY gry, Object obj, int i) {
        gry.A02 = new Gv5(obj, i);
        return new GLA(gry);
    }

    public static Gv5 A03(Object obj, int i) {
        return new Gv5(obj, i);
    }

    public static void A04(DBB dbb, CharSequence charSequence, Object obj, int i) {
        dbb.A0G(new Gv5(obj, i), charSequence);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1008:0x15b8  */
    /* JADX WARN: Removed duplicated region for block: B:1023:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:542:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x014b  */
    @Override // p000X.UBW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) throws Resources.NotFoundException, NumberFormatException, IOException {
        String str;
        C40311pR c40311pR;
        C28051Cd c28051Cd;
        boolean z;
        Preference preferenceA0O;
        boolean z2;
        Preference preferenceA0Q;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P;
        MailboxFutureImpl mailboxFutureImplA06;
        int i;
        C40311pR c40311pRA0i;
        TwoStatePreference twoStatePreference;
        C28051Cd c28051CdA03;
        boolean z3;
        C40311pR c40311pRA00;
        F4M f4m;
        ListenableFuture listenableFutureA0p;
        C4LW h8p;
        C273418w c273418w;
        F4M f4m2;
        F4M f4m3;
        F4M f4m4;
        F4M f4m5;
        F4M f4m6;
        String str2;
        C34430GRj c34430GRj;
        boolean z4;
        F4M f4m7;
        Preference preferenceA03;
        F4M f4m8;
        C62112rg c62112rgA0A;
        C2BJ c2bj;
        C34008Fzy c34008Fzy;
        String str3;
        C34008Fzy c34008Fzy2;
        Context context;
        Class cls;
        Preference preferenceA0N;
        Preference.OnPreferenceClickListener onPreferenceClickListener;
        Uri uriA0G;
        String strA00;
        InterfaceC875145m interfaceC875145mA00;
        Fragment f4p;
        String str4;
        Preference preferenceA0q;
        C34305GHj c34305GHj;
        String str5;
        Intent intentA0E;
        Context context2;
        C2BJ c2bj2;
        Integer num;
        Context context3;
        int i2;
        Intent intentA0E2;
        try {
            switch (this.f1928$t) {
                case 0:
                    C31889EvG c31889EvG = (C31889EvG) this.A00;
                    c34008Fzy = c31889EvG.A01;
                    C24750yX.A0G(c31889EvG.A00, 0);
                    str3 = "https://m.facebook.com/terms.php";
                    C34008Fzy.A00(c34008Fzy, str3);
                    return;
                case 1:
                    C31889EvG c31889EvG2 = (C31889EvG) this.A00;
                    c34008Fzy = c31889EvG2.A01;
                    C24750yX.A0G(c31889EvG2.A00, 0);
                    str3 = "https://m.facebook.com/privacy/policy?entry_point=messenger_android_settings";
                    C34008Fzy.A00(c34008Fzy, str3);
                    return;
                case 2:
                    C31889EvG c31889EvG3 = (C31889EvG) this.A00;
                    c34008Fzy = c31889EvG3.A01;
                    C24750yX.A0G(c31889EvG3.A00, 0);
                    str3 = "https://m.facebook.com/about/privacy/";
                    C34008Fzy.A00(c34008Fzy, str3);
                    return;
                case 3:
                    C31889EvG c31889EvG4 = (C31889EvG) this.A00;
                    c34008Fzy = c31889EvG4.A01;
                    C24750yX.A0G(c31889EvG4.A00, 0);
                    str3 = "https://m.facebook.com/policies/cookies/";
                    C34008Fzy.A00(c34008Fzy, str3);
                    return;
                case 4:
                    c34008Fzy2 = ((C31889EvG) this.A00).A01;
                    context = c34008Fzy2.A00;
                    cls = MessengerAboutLicenseActivity.class;
                    AbstractC22362AkN.A15(context, C18N.A0E(context, cls), c34008Fzy2.A01);
                    return;
                case 5:
                    c34008Fzy2 = ((C31889EvG) this.A00).A01;
                    context = c34008Fzy2.A00;
                    cls = DeactivateMessengerActivity.class;
                    AbstractC22362AkN.A15(context, C18N.A0E(context, cls), c34008Fzy2.A01);
                    return;
                case 6:
                    F4O f4o = ((C33703Fu8) this.A00).A00;
                    CallerContext callerContext = F4O.A14;
                    Context context4 = f4o.getContext();
                    if (context4 != null) {
                        HXU.A00(context4);
                        LFO lfo = new LFO(null, null, null, null, null, false);
                        C08540Fu c08540FuA0E = C05A.A0E();
                        C24750yX.A0G(c08540FuA0E, 1);
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        if (AbstractC165637oT.A09(linkedHashMapA10, c08540FuA0E) < 0) {
                            throw AbstractC165607oQ.A0z();
                        }
                        LinkedHashMap linkedHashMapA102 = C18N.A10();
                        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                        while (itA10.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC34574Gbl.A00);
                        }
                        new C48944Ndo(true, "com.bloks.www.messenger.fb_additional_profiles_upsell", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, true).A01(context4, lfo, AbstractC40364JBh.A00(context4, null, false));
                        return;
                    }
                    return;
                case 7:
                    C24750yX.A0G(view, 0);
                    GC1 gc1 = (GC1) AbstractC272018e.A05(100085);
                    ArchivedChatsSetting archivedChatsSetting = (ArchivedChatsSetting) this.A00;
                    gc1.A00(archivedChatsSetting.A01, "ArchiveChats");
                    C273418w.A0G(archivedChatsSetting.A03);
                    Context context5 = archivedChatsSetting.A00;
                    InterfaceC875145m interfaceC875145mA002 = AbstractC44921yC.A00(view);
                    C24750yX.A0H(context5, 1, interfaceC875145mA002);
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    C34491e2.A07(interfaceC875145mA002, new C70203Jt(EnumC28011By.A09, null, null, null, context5.getString(2132018711), AbstractC93764aE.A0e("folderName", hashSetA0x, hashSetA0x), true, false));
                    return;
                case 8:
                    F4H f4h = (F4H) this.A00;
                    if (!F4H.A01(f4h).A01()) {
                        C273418w.A0G(f4h.A07);
                        if (C78243kI.A03(f4h.requireContext()).A04(255) != 0) {
                            new SendToSettingsDialogFragment().A0x(f4h.mFragmentManager, null);
                            return;
                        }
                        C78273kL c78273kL = (C78273kL) C273418w.A0D(f4h.A06);
                        C34593Gc4 c34593Gc4 = new C34593Gc4(f4h);
                        Context contextRequireContext = f4h.requireContext();
                        C78273kL.A00(contextRequireContext, new EOY(AbstractC93764aE.A08(contextRequireContext), c34593Gc4, c78273kL), f4h, null, c78273kL);
                        return;
                    }
                    ((GDC) C273418w.A0D(f4h.A03)).A01(null, null, null, F4H.A01(f4h).A01());
                    F4H.A01(f4h).A00(false);
                    C1UO c1uoA01 = F4H.A01(f4h);
                    if (f4h.A00 != null) {
                        C48c c48cA0A = C273418w.A0A(c1uoA01.A03);
                        c48cA0A.Ck8(C1UP.A04, 60);
                        c48cA0A.commit();
                        C0M4 c0m4 = f4h.A04.A00;
                        ((C461120t) c0m4.get()).A07.set(!r1.get());
                        FragmentActivity activity = f4h.getActivity();
                        if (activity != null) {
                            ((C461120t) c0m4.get()).A04(activity);
                            return;
                        }
                        return;
                    }
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                case 9:
                    AbstractC33121bL.A0H((Context) this.A00, C32152Ezv.A00);
                    return;
                case 10:
                    F4L f4l = (F4L) this.A00;
                    C271918d c271918dA00 = C271918d.A00(66261);
                    Uri uriA04 = C0C4.A04("https://www.facebook.com/business/help/3500340920185088");
                    if (uriA04 != null && f4l.A00 != null) {
                        C187228rQ c187228rQ = (C187228rQ) c271918dA00.get();
                        FbUserSession fbUserSession = f4l.A00;
                        Context context6 = f4l.getContext();
                        context6.getClass();
                        c187228rQ.A04(context6, uriA04, fbUserSession, EnumC93794aH.A1U);
                        return;
                    }
                    return;
                case 11:
                    F4L f4l2 = (F4L) this.A00;
                    C28061Ce c28061CeA06 = C1DM.A7G;
                    C28061Ce c28061CeA062 = C1DM.A7H;
                    C28061Ce c28061CeA063 = C1DM.A7I;
                    if (((User) AbstractC272018e.A05(66265)).A17 != null) {
                        c28061CeA062 = c28061CeA062.A06(((User) AbstractC272018e.A05(66265)).A17);
                        c28061CeA06 = c28061CeA06.A06(((User) AbstractC272018e.A05(66265)).A17);
                        c28061CeA063 = c28061CeA063.A06(((User) AbstractC272018e.A05(66265)).A17);
                    }
                    C0M4 c0m42 = f4l2.A0C;
                    C18N.A1I(C18P.A0V(c0m42), c28061CeA062, false);
                    C18N.A1I(C18P.A0V(c0m42), c28061CeA06, false);
                    C18N.A1I(C18P.A0V(c0m42), c28061CeA063, false);
                    AbstractC165607oQ.A1G(view.getContext(), "BizRTC Nux counter has been reset", 0);
                    return;
                case 12:
                    F4L f4l3 = (F4L) this.A00;
                    A2P a2p = (A2P) f4l3.A0G.get();
                    String strA0y = ECI.A0y(f4l3);
                    if (A2P.A00(a2p)) {
                        C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93734aB.A0J(a2p.A00), C18M.A00(1979));
                        if (c62112rgA0A2.isSampled()) {
                            AbstractC165617oR.A12(c62112rgA0A2, strA0y);
                        }
                    }
                    if (!f4l3.A04) {
                        F4L.A02(f4l3);
                        return;
                    }
                    if (f4l3.A03) {
                        new PageRTCDisableCallingWarningBottomSheet().A0t(f4l3.mFragmentManager, "page_rtc_disable_calling_warning_bottom_sheet_tag");
                        return;
                    }
                    if (f4l3.getContext() == null || f4l3.A01.booleanValue()) {
                        return;
                    }
                    C23061AwO c23061AwOA04 = f4l3.A0Q.A04(f4l3.getContext());
                    c23061AwOA04.A0M(2132030707);
                    c23061AwOA04.A0J(AbstractC93744aC.A0l(AbstractC93744aC.A05(f4l3), ECH.A0h().A0a.displayName, 2132030706));
                    GUS.A02(c23061AwOA04, f4l3, 8, 2132030708);
                    c23061AwOA04.A0B(GUS.A00(f4l3, 9), 2132030705);
                    c23061AwOA04.A06(new GTI(f4l3, 1));
                    AbstractC22355AkG.A17(c23061AwOA04);
                    f4l3.A01 = true;
                    return;
                case 13:
                    F4L f4l4 = (F4L) this.A00;
                    String strA0y2 = ECI.A0y(f4l4);
                    f4l4.A05 = !f4l4.A05;
                    f4l4.A1d();
                    F4L.A04(f4l4, f4l4.A04, f4l4.A07, f4l4.A05, f4l4.A06);
                    A2P a2p2 = (A2P) f4l4.A0G.get();
                    boolean z5 = f4l4.A05;
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("toggle_state", z5 ? "on" : "off");
                    c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(a2p2.A00), C18M.A00(2090));
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("page_id", strA0y2);
                        c62112rgA0A.A6Z("extra_info", mapA0w);
                        c62112rgA0A.Beo();
                        return;
                    }
                    return;
                case 14:
                    F4L f4l5 = (F4L) this.A00;
                    Context context7 = view.getContext();
                    Resources resources = view.getResources();
                    f4l5.A06 = !f4l5.A06;
                    f4l5.A1d();
                    F4L.A04(f4l5, f4l5.A04, f4l5.A07, f4l5.A05, f4l5.A06);
                    AbstractC165607oQ.A1G(context7, f4l5.A06 ? AbstractC93744aC.A0l(resources, f4l5.A02, 2132030710) : resources.getString(2132030709), 0);
                    return;
                case 15:
                    F4L f4l6 = (F4L) this.A00;
                    C271918d c271918dA002 = C271918d.A00(66261);
                    Uri uriA042 = C0C4.A04("https://www.facebook.com/business/help/3500340920185088");
                    if (uriA042 != null && f4l6.A00 != null) {
                        C187228rQ c187228rQ2 = (C187228rQ) c271918dA002.get();
                        FbUserSession fbUserSession2 = f4l6.A00;
                        Context context8 = f4l6.getContext();
                        context8.getClass();
                        c187228rQ2.A04(context8, uriA042, fbUserSession2, EnumC93794aH.A1U);
                        return;
                    }
                    return;
                case 16:
                    BusinessAutomationSettings businessAutomationSettings = (BusinessAutomationSettings) this.A00;
                    Context context9 = businessAutomationSettings.A00;
                    C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                    String str6 = ((FbUserSessionImpl) businessAutomationSettings.A01).A00;
                    N3I n3iA0D = AbstractC165607oQ.A0D(AbstractC76793hO.A00(404));
                    n3iA0D.A02("page_id", str6);
                    n3iA0D.A02(AbstractC165597oP.A00(12), "messenger_automations_settings");
                    AbstractC165607oQ.A1F(context9, c44827L7jA06, n3iA0D);
                    return;
                case 17:
                    LeadFormSettings leadFormSettings = (LeadFormSettings) this.A00;
                    Context context10 = leadFormSettings.A00;
                    C44827L7j c44827L7jA062 = AbstractC76803hP.A06();
                    String str7 = ((FbUserSessionImpl) leadFormSettings.A01).A00;
                    N3I n3iA0D2 = AbstractC165607oQ.A0D(AbstractC165597oP.A00(463));
                    n3iA0D2.A02("page_id", str7);
                    n3iA0D2.A02(AbstractC165597oP.A00(12), "settings_menu_entrypoint");
                    AbstractC165607oQ.A1F(context10, c44827L7jA062, n3iA0D2);
                    return;
                case 18:
                    return;
                case 19:
                    EVl eVl = ((C33726Fub) this.A00).A00;
                    if (!eVl.A02.A01) {
                        ThreadKey threadKey = eVl.A03;
                        if (threadKey == null || eVl.A05 == null) {
                            return;
                        }
                        MuteCommunityNotificationDialogFragment.A0A.A00(AbstractC22355AkG.A0C(eVl), new C35040GjX(eVl), threadKey, EVl.A01(eVl));
                        return;
                    }
                    if (eVl.A06) {
                        C0X0 c0x0A0C = AbstractC22355AkG.A0C(eVl);
                        long jA01 = EVl.A01(eVl);
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putLong(AbstractC22351AkC.A00(36), jA01);
                        UnmuteAndUnhideCommunityDialogFragment unmuteAndUnhideCommunityDialogFragment = new UnmuteAndUnhideCommunityDialogFragment();
                        unmuteAndUnhideCommunityDialogFragment.setArguments(bundleA0G);
                        unmuteAndUnhideCommunityDialogFragment.A0x(c0x0A0C, "UnmuteAndUnhideCommunityDialogFragment");
                        return;
                    }
                    C33727Fuc c33727Fuc = (C33727Fuc) C273418w.A0D(eVl.A0G);
                    ThreadKey threadKey2 = eVl.A03;
                    AbstractC22357AkI.A0S(c33727Fuc.A00).A03(new CommunityMessagingLoggerModel(null, null, threadKey2 != null ? C18O.A0g(threadKey2) : null, eVl.A05, null, null, "community_notif_setting", "messenger", "community_level_unmute_all_notif", null, null, null));
                    GDW gdw = (GDW) C273418w.A0D(eVl.A0H);
                    FbUserSession fbUserSession3 = eVl.A00;
                    if (fbUserSession3 != null) {
                        gdw.A02(eVl.requireContext(), fbUserSession3, new C31747Erm(null, false), new C29673DwS(eVl, 43), EVl.A01(eVl));
                        return;
                    }
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                case 20:
                    CommunityNavigationThreadSettingsRow communityNavigationThreadSettingsRow = (CommunityNavigationThreadSettingsRow) this.A00;
                    CommunityNavigationThreadSettingsRow.A00(communityNavigationThreadSettingsRow.A01, communityNavigationThreadSettingsRow);
                    return;
                case 21:
                    C32965Fg9 c32965Fg9 = (C32965Fg9) AbstractC165617oR.A0o(this.A00);
                    if (c32965Fg9.A01 != null) {
                        c32965Fg9.A00();
                    }
                    c32965Fg9.A01 = C18O.A0e();
                    c62112rgA0A = C18O.A0A(C273418w.A03(c32965Fg9.A00), C18M.A00(1372));
                    if (c62112rgA0A.isSampled()) {
                        AbstractC93734aB.A1L(c62112rgA0A, String.valueOf(c32965Fg9.A01));
                        c62112rgA0A.Beo();
                        return;
                    }
                    return;
                case 22:
                    preferenceA0N = (Preference) this.A00;
                    onPreferenceClickListener = preferenceA0N.getOnPreferenceClickListener();
                    if (onPreferenceClickListener == null) {
                        throw AnonymousClass001.A0O();
                    }
                    onPreferenceClickListener.onPreferenceClick(preferenceA0N);
                    return;
                case 23:
                    context3 = ((C479229a) this.A00).A06.A0C;
                    FKW fkw = FKW.A03;
                    intentA0E2 = C18N.A0E(context3, BlockPeopleActivityV2.class);
                    intentA0E2.putExtra("block_people_type", fkw);
                    AbstractC10200Or.A09(context3, intentA0E2);
                    return;
                case 24:
                    FacebookEntrypointImplementation facebookEntrypointImplementation = (FacebookEntrypointImplementation) this.A00;
                    FbUserSession fbUserSession4 = facebookEntrypointImplementation.A01;
                    C45631zX c45631zX = (C45631zX) C273418w.A0D(facebookEntrypointImplementation.A03);
                    if (((C57602i2) C273418w.A0D(c45631zX.A01)).A03()) {
                        C48c c48cA0A2 = C273418w.A0A(c45631zX.A02);
                        c48cA0A2.CkB(C45631zX.A06, 0L);
                        c48cA0A2.commit();
                    }
                    C1BN.A0A();
                    boolean zA1X = C18N.A1X(C1CO.A08(), 36318337944401648L);
                    C45611zV c45611zV = facebookEntrypointImplementation.A04;
                    Integer num2 = C0RG.A0j;
                    Context context11 = facebookEntrypointImplementation.A00;
                    if (zA1X) {
                        uriA0G = AbstractC93734aB.A0G(C33651cP.A0n);
                        strA00 = C18M.A00(1382);
                    } else {
                        uriA0G = AbstractC93734aB.A0G(C33651cP.A0F);
                        strA00 = "https://m.facebook.com/";
                    }
                    c45611zV.A0C(context11, uriA0G, Uri.parse(strA00), fbUserSession4, num2);
                    return;
                case 25:
                    FamilyCenterSetting familyCenterSetting = (FamilyCenterSetting) this.A00;
                    AbstractC40547JIo.A00(familyCenterSetting.A00, familyCenterSetting.A01, EnumC32499FMr.A04, null, HJK.A00, HKW.A00);
                    return;
                case 26:
                    C24750yX.A0G(view, 0);
                    C27486Cvv c27486Cvv = (C27486Cvv) C273418w.A0D(((HideContactPrivacyControlSettingsRow) this.A00).A04);
                    String str8 = c27486Cvv.A01;
                    if (str8 != null) {
                        C62112rg c62112rgA0A3 = C18O.A0A(C273418w.A03(c27486Cvv.A00), "msg_setting_privacy_event");
                        if (c62112rgA0A3.isSampled()) {
                            c62112rgA0A3.A7f("msg_setting_privacy_session_id", str8);
                            AbstractC22352AkD.A1D(c62112rgA0A3, "item_click");
                            c62112rgA0A3.A6X("position", 2L);
                            c62112rgA0A3.A5q(EnumC56824SXm.HIDDEN_CONTACTS, "item");
                            c62112rgA0A3.Beo();
                        }
                    }
                    interfaceC875145mA00 = AbstractC44921yC.A00(view);
                    C24750yX.A0G(interfaceC875145mA00, 0);
                    f4p = new F4P();
                    str4 = F4P.__redex_internal_original_name;
                    interfaceC875145mA00.DA6(f4p, C0RG.A01, str4);
                    return;
                case 27:
                    preferenceA0N = (Preference) this.A00;
                    onPreferenceClickListener = preferenceA0N.getOnPreferenceClickListener();
                    if (onPreferenceClickListener == null) {
                        throw AnonymousClass001.A0O();
                    }
                    onPreferenceClickListener.onPreferenceClick(preferenceA0N);
                    return;
                case 28:
                    C24750yX.A0G(view, 0);
                    InternalSettingImplementation internalSettingImplementation = (InternalSettingImplementation) this.A00;
                    Context contextA0B = AbstractC93734aB.A0B(view);
                    AbstractC41578Jju abstractC41578Jju = (AbstractC41578Jju) C273418w.A0D(internalSettingImplementation.A02);
                    Intent className = AbstractC76803hP.A03().setClassName(abstractC41578Jju.A00, "com.facebook.messaging.internalprefs.MessengerInternalPreferenceActivity");
                    C24750yX.A0C(className);
                    AbstractC22359AkK.A16(contextA0B, AbstractC41578Jju.A00(className, abstractC41578Jju));
                    return;
                case 29:
                    C24750yX.A0G(view, 0);
                    Fx2 fx2 = (Fx2) this.A00;
                    AddressPickerLocationDialogFragment addressPickerLocationDialogFragment = new AddressPickerLocationDialogFragment();
                    addressPickerLocationDialogFragment.A01 = new Fx1(fx2);
                    addressPickerLocationDialogFragment.A1G(ECF.A0F(fx2.A00.mFragmentManager), "edit_event_reminder_location", true);
                    return;
                case 30:
                    preferenceA0N = ECF.A0i((F4M) this.A00).A0N();
                    onPreferenceClickListener = preferenceA0N.getOnPreferenceClickListener();
                    onPreferenceClickListener.onPreferenceClick(preferenceA0N);
                    return;
                case 31:
                    F4M f4m9 = (F4M) this.A00;
                    c40311pR = f4m9.A01;
                    C40311pR c40311pRA002 = A00(f4m9, c40311pR);
                    c28051Cd = C1DM.A2z;
                    z = !ECG.A1Y(c40311pRA002, c28051Cd, false);
                    preferenceA0O = c40311pR.A0O();
                    f4m6 = f4m9;
                    C40311pR.A0A(preferenceA0O, c40311pR, c28051Cd, z);
                    f4m7 = f4m6;
                    f4m7.A1d();
                    return;
                case 32:
                    preferenceA0N = ECF.A0i((F4M) this.A00).A0P();
                    onPreferenceClickListener = preferenceA0N.getOnPreferenceClickListener();
                    onPreferenceClickListener.onPreferenceClick(preferenceA0N);
                    return;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    F4M f4m10 = (F4M) this.A00;
                    C40311pR c40311pR2 = f4m10.A01;
                    C32904FeR c32904FeR = (C32904FeR) AbstractC29061Hl.A06(A00(f4m10, c40311pR2).A09, 101359);
                    z2 = !ECG.A1Z(C273418w.A0B(c32904FeR.A01), c32904FeR.A03);
                    C32904FeR c32904FeR2 = (C32904FeR) AbstractC29061Hl.A06(c40311pR2.A09, 101359);
                    C18N.A1I(C273418w.A0A(c32904FeR2.A01), c32904FeR2.A03, z2);
                    ((C5Y4) C273418w.A0D(c32904FeR2.A02)).A00(GyB.A00, z2);
                    preferenceA0Q = c40311pR2.A0Q();
                    f4m3 = f4m10;
                    C40311pR.A0C(preferenceA0Q, z2);
                    f4m7 = f4m3;
                    f4m7.A1d();
                    return;
                case 34:
                    F4M f4m11 = (F4M) this.A00;
                    C40311pR c40311pR3 = f4m11.A01;
                    FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(((C34372GKi) C273418w.A0D(A00(f4m11, c40311pR3).A0E)).A01);
                    C28051Cd c28051Cd2 = C1DM.A30;
                    boolean z6 = !fbSharedPreferencesA0B.Ac7(c28051Cd2, true);
                    C34372GKi c34372GKi = (C34372GKi) C273418w.A0D(c40311pR3.A0E);
                    FbUserSession fbUserSession5 = c40311pR3.A09;
                    C18N.A1I(C273418w.A0A(c34372GKi.A01), c28051Cd2, z6);
                    MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A02(null, fbUserSession5, 81924);
                    GyC gyC = GyC.A00;
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(mailboxFeature, 0);
                    MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rA0P2, gyC);
                    C18P.A1A(mailboxFutureImplA062, interfaceExecutorC879147rA0P2, new C35639Gwo(2, mailboxFutureImplA062, mailboxFeature, z6), false);
                    C40311pR.A0C(c40311pR3.A0R(), z6);
                    C22369AkV.A08(null, C18O.A0x("is_on", String.valueOf(C273418w.A0B(((C34372GKi) C273418w.A0D(ECF.A0i(f4m11).A0E)).A01).Ac7(c28051Cd2, true))), 350, 66, 3);
                    f4m7 = f4m11;
                    f4m7.A1d();
                    return;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    F4M f4m12 = (F4M) this.A00;
                    C40311pR c40311pRA0i2 = ECF.A0i(f4m12);
                    FbSharedPreferences fbSharedPreferencesA00 = C34372GKi.A00(f4m12);
                    C28051Cd c28051Cd3 = C1DM.A35;
                    z2 = !ECG.A1Z(fbSharedPreferencesA00, c28051Cd3);
                    C34372GKi c34372GKi2 = (C34372GKi) C273418w.A0D(c40311pRA0i2.A0E);
                    FbUserSession fbUserSession6 = c40311pRA0i2.A09;
                    C18P.A14(c34372GKi2.A01.A00, c28051Cd3, z2);
                    MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession6, 81924);
                    if (ECJ.A1L()) {
                        GyD gyD = GyD.A00;
                        interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
                        mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, gyD);
                        i = 6;
                    } else {
                        GyE gyE = GyE.A00;
                        interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
                        mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, gyE);
                        i = 4;
                    }
                    C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new C35639Gwo(i, mailboxFutureImplA06, mailboxFeatureA0Z, z2), false);
                    preferenceA0Q = c40311pRA0i2.A0S();
                    f4m3 = f4m12;
                    C40311pR.A0C(preferenceA0Q, z2);
                    f4m7 = f4m3;
                    f4m7.A1d();
                    return;
                case 36:
                    F4M f4m13 = (F4M) this.A00;
                    c40311pRA0i = ECF.A0i(f4m13);
                    Preference preferenceA0T = c40311pRA0i.A0T();
                    C24750yX.A0K(preferenceA0T, "null cannot be cast to non-null type com.facebook.widget.prefs.CheckBoxOrSwitchPreference");
                    twoStatePreference = (TwoStatePreference) preferenceA0T;
                    c28051CdA03 = C24N.A09;
                    z3 = false;
                    f4m4 = f4m13;
                    twoStatePreference.setChecked(!ECG.A1Y(c40311pRA0i, c28051CdA03, z3));
                    twoStatePreference.getOnPreferenceClickListener().onPreferenceClick(twoStatePreference);
                    f4m7 = f4m4;
                    f4m7.A1d();
                    return;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    F4M f4m14 = (F4M) this.A00;
                    C40311pR c40311pRA0i3 = ECF.A0i(f4m14);
                    z2 = !ECG.A1Z(C34372GKi.A00(f4m14), C1DM.A38);
                    ((C34372GKi) C273418w.A0D(c40311pRA0i3.A0E)).A01(c40311pRA0i3.A09, z2);
                    preferenceA0Q = c40311pRA0i3.A0U();
                    f4m3 = f4m14;
                    C40311pR.A0C(preferenceA0Q, z2);
                    f4m7 = f4m3;
                    f4m7.A1d();
                    return;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    F4M f4m15 = (F4M) this.A00;
                    c40311pR = f4m15.A01;
                    C40311pR c40311pRA003 = A00(f4m15, c40311pR);
                    c28051Cd = C1DM.A39;
                    z = !ECG.A1Y(c40311pRA003, c28051Cd, false);
                    preferenceA0O = c40311pR.A0V();
                    f4m6 = f4m15;
                    C40311pR.A0A(preferenceA0O, c40311pR, c28051Cd, z);
                    f4m7 = f4m6;
                    f4m7.A1d();
                    return;
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    F4M f4m16 = (F4M) this.A00;
                    C40311pR c40311pR4 = f4m16.A01;
                    if (!C40311pR.A0K(A00(f4m16, c40311pR4))) {
                        C40311pR.A0H(c40311pR4, false);
                        f4m7 = f4m16;
                    } else {
                        ((HRV) AbstractC272018e.A05(98526)).DJD(c40311pR4.A09, 0L);
                        f4m7 = f4m16;
                    }
                    f4m7.A1d();
                    return;
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    F4M f4m17 = (F4M) this.A00;
                    c40311pR = f4m17.A01;
                    c40311pRA00 = A00(f4m17, c40311pR);
                    c28051Cd = C1DM.A3D;
                    f4m = f4m17;
                    z = !ECG.A1Y(c40311pRA00, c28051Cd, true);
                    preferenceA0O = c40311pR.A0W();
                    f4m6 = f4m;
                    C40311pR.A0A(preferenceA0O, c40311pR, c28051Cd, z);
                    f4m7 = f4m6;
                    f4m7.A1d();
                    return;
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    F4M f4m18 = (F4M) this.A00;
                    c40311pR = f4m18.A01;
                    C40311pR c40311pRA004 = A00(f4m18, c40311pR);
                    c28051Cd = C1DM.A3E;
                    z = !ECG.A1Y(c40311pRA004, c28051Cd, true);
                    preferenceA0O = c40311pR.A0X();
                    f4m6 = f4m18;
                    C40311pR.A0A(preferenceA0O, c40311pR, c28051Cd, z);
                    f4m7 = f4m6;
                    f4m7.A1d();
                    return;
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    ((F4M) this.A00).A01.A0w(!A00(r0, r1).A0z());
                    return;
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    F4M f4m19 = (F4M) this.A00;
                    c40311pR = f4m19.A01;
                    c40311pRA00 = A00(f4m19, c40311pR);
                    c28051Cd = C1DM.A3F;
                    f4m = f4m19;
                    z = !ECG.A1Y(c40311pRA00, c28051Cd, true);
                    preferenceA0O = c40311pR.A0W();
                    f4m6 = f4m;
                    C40311pR.A0A(preferenceA0O, c40311pR, c28051Cd, z);
                    f4m7 = f4m6;
                    f4m7.A1d();
                    return;
                case 44:
                    F4M f4m20 = (F4M) this.A00;
                    f4m20.A01.A0v(!C40361pW.A00(A00(f4m20, r2).A09));
                    f4m7 = f4m20;
                    f4m7.A1d();
                    return;
                case 45:
                    F4M f4m21 = (F4M) this.A00;
                    C40311pR c40311pRA0i4 = ECF.A0i(f4m21);
                    FbSharedPreferences fbSharedPreferencesA002 = C34372GKi.A00(f4m21);
                    C28051Cd c28051Cd4 = C1DM.A3J;
                    z2 = !ECG.A1Z(fbSharedPreferencesA002, c28051Cd4);
                    C34372GKi c34372GKi3 = (C34372GKi) C273418w.A0D(c40311pRA0i4.A0E);
                    FbUserSession fbUserSession7 = c40311pRA0i4.A09;
                    C18P.A14(c34372GKi3.A01.A00, c28051Cd4, z2);
                    MailboxFeature mailboxFeatureA0Z2 = AbstractC22355AkG.A0Z(fbUserSession7, 81924);
                    GyG gyG = GyG.A00;
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P3 = C18N.A0P(mailboxFeatureA0Z2, 0);
                    MailboxFutureImpl mailboxFutureImplA063 = AbstractC62092re.A06(interfaceExecutorC879147rA0P3, gyG);
                    C18P.A1A(mailboxFutureImplA063, interfaceExecutorC879147rA0P3, new C35639Gwo(5, mailboxFutureImplA063, mailboxFeatureA0Z2, z2), false);
                    preferenceA0Q = c40311pRA0i4.A0b();
                    f4m3 = f4m21;
                    C40311pR.A0C(preferenceA0Q, z2);
                    f4m7 = f4m3;
                    f4m7.A1d();
                    return;
                case 46:
                    F4M f4m22 = (F4M) this.A00;
                    C40311pR c40311pR5 = f4m22.A01;
                    FbSharedPreferences fbSharedPreferencesA0B2 = C273418w.A0B(((C33811Fw7) C273418w.A0D(A00(f4m22, c40311pR5).A0R)).A00);
                    C28051Cd c28051Cd5 = C1DM.A3L;
                    z2 = !fbSharedPreferencesA0B2.Ac7(c28051Cd5, true);
                    C33811Fw7 c33811Fw7 = (C33811Fw7) C273418w.A0D(c40311pR5.A0R);
                    FbUserSession fbUserSession8 = c40311pR5.A09;
                    C18N.A1I(C273418w.A0A(c33811Fw7.A00), c28051Cd5, z2);
                    MailboxFeature mailboxFeatureA0Z3 = AbstractC22355AkG.A0Z(fbUserSession8, 81924);
                    GyH gyH = GyH.A00;
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P4 = C18N.A0P(mailboxFeatureA0Z3, 0);
                    MailboxFutureImpl mailboxFutureImplA064 = AbstractC62092re.A06(interfaceExecutorC879147rA0P4, gyH);
                    C18P.A1A(mailboxFutureImplA064, interfaceExecutorC879147rA0P4, new C35639Gwo(7, mailboxFutureImplA064, mailboxFeatureA0Z3, z2), false);
                    preferenceA0Q = c40311pR5.A0g();
                    f4m3 = f4m22;
                    C40311pR.A0C(preferenceA0Q, z2);
                    f4m7 = f4m3;
                    f4m7.A1d();
                    return;
                case 47:
                    F4M f4m23 = (F4M) this.A00;
                    C40311pR c40311pR6 = f4m23.A01;
                    z2 = !ECG.A1Z(C273418w.A0B(((C32888Fe2) AbstractC29061Hl.A06(A00(f4m23, c40311pR6).A09, 99076)).A00), C1DM.A3M);
                    ((C32888Fe2) AbstractC29061Hl.A06(c40311pR6.A09, 99076)).A00(z2);
                    preferenceA0Q = c40311pR6.A0c();
                    f4m3 = f4m23;
                    C40311pR.A0C(preferenceA0Q, z2);
                    f4m7 = f4m3;
                    f4m7.A1d();
                    return;
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    F4M f4m24 = (F4M) this.A00;
                    C40311pR c40311pR7 = f4m24.A01;
                    C40311pR c40311pRA005 = A00(f4m24, c40311pR7);
                    C28051Cd c28051Cd6 = C1DM.A3A;
                    if (!ECG.A1Y(c40311pRA005, c28051Cd6, true)) {
                        C40311pR.A0A(c40311pR7.A0d(), c40311pR7, c28051Cd6, true);
                        C40311pR.A0F(c40311pR7);
                        return;
                    }
                    FZV fzv = (FZV) C273418w.A0D(c40311pR7.A0T);
                    FbUserSession fbUserSession9 = c40311pR7.A09;
                    Context context12 = c40311pR7.A07;
                    C33810Fw6 c33810Fw6 = new C33810Fw6(c40311pR7);
                    User user = (User) AbstractC272018e.A09(fzv.A03, 66265);
                    C23061AwO c23061AwOA0Y = ECI.A0Y(context12, fzv.A01);
                    c23061AwOA0Y.A0P(AbstractC93744aC.A0l(context12.getResources(), AbstractC22353AkE.A0z(user), 2132030024));
                    AbstractC22354AkF.A13(context12.getResources(), c23061AwOA0Y, 2132030023);
                    c23061AwOA0Y.A0D(new GTc(3, fzv, c33810Fw6, fbUserSession9, user), 2132021597);
                    c23061AwOA0Y.A07(GUS.A00(fzv, 64));
                    AbstractC22355AkG.A17(c23061AwOA0Y);
                    return;
                case 49:
                    preferenceA0N = ECF.A0i((F4M) this.A00).A0e();
                    onPreferenceClickListener = preferenceA0N.getOnPreferenceClickListener();
                    onPreferenceClickListener.onPreferenceClick(preferenceA0N);
                    return;
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    F4M f4m25 = (F4M) this.A00;
                    C32928FfJ c32928FfJ = (C32928FfJ) C273418w.A0D(f4m25.A0A);
                    FbUserSession fbUserSession10 = f4m25.A00;
                    if (fbUserSession10 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C40311pR c40311pR8 = f4m25.A01;
                    if (c40311pR8 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C28051Cd c28051Cd7 = C1DM.A3K;
                    boolean zA1Y = ECG.A1Y(c40311pR8, c28051Cd7, true);
                    boolean z7 = !ECG.A1Y(c40311pR8, c28051Cd7, true);
                    C40311pR.A0A(c40311pR8.A0f(), c40311pR8, c28051Cd7, z7);
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U.A04("input", Boolean.valueOf(z7));
                    listenableFutureA0p = ECI.A0p(C1O9.A02(fbUserSession10), C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C31097Eh0.class, "NewFriendBumpNotificationSettingMutation", null, null, "fbandroid", 1214431447, 0, 2904971089L, 2904971089L, false, true)), 301578351120862L);
                    h8p = new H8P(1, fbUserSession10, c32928FfJ, c40311pR8, zA1Y);
                    c273418w = c32928FfJ.A05;
                    f4m2 = f4m25;
                    C273418w.A0J(c273418w, h8p, listenableFutureA0p);
                    f4m7 = f4m2;
                    f4m7.A1d();
                    return;
                case 51:
                    F4M f4m26 = (F4M) this.A00;
                    C40311pR c40311pR9 = f4m26.A01;
                    z2 = !A00(f4m26, c40311pR9).A11();
                    G2I g2i = (G2I) C273418w.A0D(c40311pR9.A0W);
                    FbUserSession fbUserSession11 = c40311pR9.A09;
                    C18N.A1I(C273418w.A0A(g2i.A00), C1DM.A3T, z2);
                    if (((C40351pV) C273418w.A0D(g2i.A01)).A07(fbUserSession11)) {
                        MailboxFeature mailboxFeatureA0Z4 = AbstractC22355AkG.A0Z(fbUserSession11, 81924);
                        GyI gyI = GyI.A00;
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P5 = C18N.A0P(mailboxFeatureA0Z4, 0);
                        MailboxFutureImpl mailboxFutureImplA065 = AbstractC62092re.A06(interfaceExecutorC879147rA0P5, gyI);
                        C18P.A1A(mailboxFutureImplA065, interfaceExecutorC879147rA0P5, new C35639Gwo(9, mailboxFutureImplA065, mailboxFeatureA0Z4, z2), false);
                    }
                    GQR gqr = (GQR) C273418w.A0D(g2i.A02);
                    if (GQR.A01(fbUserSession11, gqr)) {
                        C62112rg c62112rgA00 = GQR.A00(gqr);
                        if (c62112rgA00.isSampled()) {
                            AbstractC22352AkD.A1D(c62112rgA00, "show_previews_toggle_updated");
                            c62112rgA00.A5N("toggle_enabled", Boolean.valueOf(z2));
                            c62112rgA00.Beo();
                        }
                    }
                    preferenceA0Q = c40311pR9.A0h();
                    f4m3 = f4m26;
                    C40311pR.A0C(preferenceA0Q, z2);
                    f4m7 = f4m3;
                    f4m7.A1d();
                    return;
                case 52:
                    F4M f4m27 = (F4M) this.A00;
                    C32796Fc3 c32796Fc3 = (C32796Fc3) C273418w.A0D(f4m27.A09);
                    FbUserSession fbUserSession12 = f4m27.A00;
                    if (fbUserSession12 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C40311pR c40311pR10 = f4m27.A01;
                    if (c40311pR10 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C28051Cd c28051Cd8 = C1DM.A3H;
                    boolean zA1Y2 = ECG.A1Y(c40311pR10, c28051Cd8, true);
                    C40311pR.A0A(c40311pR10.A0Z(), c40311pR10, c28051Cd8, !zA1Y2);
                    GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U2.A04("input", Boolean.valueOf(zA1Y2));
                    listenableFutureA0p = ECI.A0p(C1O9.A02(fbUserSession12), C99824lL.A02(graphQlQueryParamSetA0U2, new C84803wu(C31094Egx.class, "MessageReminderNotificationSettingMutation", null, null, "fbandroid", 1075055062, 0, 545653170L, 545653170L, false, true)), 301578351120862L);
                    h8p = ED8.A00(c32796Fc3, c40311pR10, 32);
                    c273418w = c32796Fc3.A06;
                    f4m2 = f4m27;
                    C273418w.A0J(c273418w, h8p, listenableFutureA0p);
                    f4m7 = f4m2;
                    f4m7.A1d();
                    return;
                case 53:
                    preferenceA0q = ECF.A0i((F4M) this.A00).A0q();
                    preferenceA0q.onClick();
                    return;
                case 54:
                    F4M f4m28 = (F4M) this.A00;
                    c40311pR = f4m28.A01;
                    C40311pR c40311pRA006 = A00(f4m28, c40311pR);
                    c28051Cd = C1DM.A3c;
                    z = !ECG.A1Y(c40311pRA006, c28051Cd, true);
                    preferenceA0O = c40311pR.A0n();
                    f4m6 = f4m28;
                    C40311pR.A0A(preferenceA0O, c40311pR, c28051Cd, z);
                    f4m7 = f4m6;
                    f4m7.A1d();
                    return;
                case 55:
                    F4M f4m29 = (F4M) this.A00;
                    f4m29.A01.A0y(!A00(f4m29, r1).A12());
                    c34305GHj = (C34305GHj) C273418w.A0D(ECF.A0i(f4m29).A0V);
                    str5 = "do_not_disturb_call_toggle";
                    C34305GHj.A00(null, c34305GHj, str5);
                    return;
                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                    F4M f4m30 = (F4M) this.A00;
                    f4m30.A01.A0w(!A00(f4m30, r1).A0z());
                    c34305GHj = (C34305GHj) C273418w.A0D(ECF.A0i(f4m30).A0V);
                    str5 = "do_not_disturb_message_toggle";
                    C34305GHj.A00(null, c34305GHj, str5);
                    return;
                case 57:
                    F4M f4m31 = (F4M) this.A00;
                    C40311pR c40311pR11 = f4m31.A01;
                    FbSharedPreferences fbSharedPreferencesA0B3 = C273418w.A0B(((FXE) AbstractC29061Hl.A06(A00(f4m31, c40311pR11).A09, 101367)).A01);
                    C28051Cd c28051Cd9 = C1DM.A3V;
                    z2 = !ECG.A1Z(fbSharedPreferencesA0B3, c28051Cd9);
                    C18P.A14(((FXE) AbstractC29061Hl.A06(c40311pR11.A09, 101367)).A01.A00, c28051Cd9, z2);
                    preferenceA0Q = c40311pR11.A0l();
                    f4m3 = f4m31;
                    C40311pR.A0C(preferenceA0Q, z2);
                    f4m7 = f4m3;
                    f4m7.A1d();
                    return;
                case 58:
                    F4M f4m32 = (F4M) this.A00;
                    c40311pRA0i = ECF.A0i(f4m32);
                    Preference preferenceA0m = c40311pRA0i.A0m();
                    C24750yX.A0K(preferenceA0m, "null cannot be cast to non-null type com.facebook.widget.prefs.CheckBoxOrSwitchPreference");
                    twoStatePreference = (TwoStatePreference) preferenceA0m;
                    c28051CdA03 = C40311pR.A03(c40311pRA0i);
                    f4m5 = f4m32;
                    z3 = true;
                    f4m4 = f4m5;
                    twoStatePreference.setChecked(!ECG.A1Y(c40311pRA0i, c28051CdA03, z3));
                    twoStatePreference.getOnPreferenceClickListener().onPreferenceClick(twoStatePreference);
                    f4m7 = f4m4;
                    f4m7.A1d();
                    return;
                case 59:
                    F4M f4m33 = (F4M) this.A00;
                    c40311pRA0i = ECF.A0i(f4m33);
                    Preference preferenceA0o = c40311pRA0i.A0o();
                    C24750yX.A0K(preferenceA0o, "null cannot be cast to non-null type com.facebook.widget.prefs.CheckBoxOrSwitchPreference");
                    twoStatePreference = (TwoStatePreference) preferenceA0o;
                    c28051CdA03 = C40311pR.A04(c40311pRA0i);
                    f4m5 = f4m33;
                    z3 = true;
                    f4m4 = f4m5;
                    twoStatePreference.setChecked(!ECG.A1Y(c40311pRA0i, c28051CdA03, z3));
                    twoStatePreference.getOnPreferenceClickListener().onPreferenceClick(twoStatePreference);
                    f4m7 = f4m4;
                    f4m7.A1d();
                    return;
                case 60:
                    preferenceA0q = ECF.A0i((F4M) this.A00).A0r();
                    preferenceA0q.onClick();
                    return;
                case 61:
                    F4M f4m34 = (F4M) this.A00;
                    c40311pR = f4m34.A01;
                    C40311pR c40311pRA007 = A00(f4m34, c40311pR);
                    c28051Cd = AbstractC103204s7.A0G;
                    z = !ECG.A1Y(c40311pRA007, c28051Cd, true);
                    preferenceA0O = c40311pR.A0p();
                    f4m6 = f4m34;
                    C40311pR.A0A(preferenceA0O, c40311pR, c28051Cd, z);
                    f4m7 = f4m6;
                    f4m7.A1d();
                    return;
                case 62:
                    C24750yX.A0G(view, 0);
                    ((UBW) this.A00).onClick(view);
                    return;
                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                    F4I f4i = ((G2N) this.A00).A02;
                    Context context13 = f4i.getContext();
                    if (context13 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    FKO fko = FKO.A03;
                    intentA0E = C18N.A0E(context13, MontageAudiencePickerActivity.class);
                    intentA0E.putExtra("mode", fko);
                    context2 = f4i.getContext();
                    if (context2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    AbstractC10200Or.A09(context2, intentA0E);
                    return;
                case 64:
                    F4I f4i2 = ((G2N) this.A00).A02;
                    intentA0E = C18N.A0E(f4i2.getContext(), MontageHiddenUsersActivity.class);
                    context2 = f4i2.getContext();
                    if (context2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    AbstractC10200Or.A09(context2, intentA0E);
                    return;
                case 65:
                    BusinessInboxDataPermissionsSetting businessInboxDataPermissionsSetting = (BusinessInboxDataPermissionsSetting) this.A00;
                    C273418w.A0G(businessInboxDataPermissionsSetting.A02);
                    FbUserSession fbUserSession13 = businessInboxDataPermissionsSetting.A01;
                    Context context14 = businessInboxDataPermissionsSetting.A00;
                    C24750yX.A0I(fbUserSession13, context14);
                    C44827L7j c44827L7jA063 = AbstractC76803hP.A06();
                    String str9 = ((FbUserSessionImpl) fbUserSession13).A00;
                    N3I n3iA0D3 = AbstractC165607oQ.A0D("com.bloks.www.biim.aeo.settings");
                    n3iA0D3.A02("page_id", str9);
                    AbstractC165607oQ.A1F(context14, c44827L7jA063, n3iA0D3);
                    return;
                case 66:
                    NotificationsAndSoundsSetting notificationsAndSoundsSetting = (NotificationsAndSoundsSetting) this.A00;
                    GQR gqr2 = (GQR) C273418w.A0D(notificationsAndSoundsSetting.A03);
                    FbUserSession fbUserSession14 = notificationsAndSoundsSetting.A01;
                    C24750yX.A0G(fbUserSession14, 0);
                    if (GQR.A01(fbUserSession14, gqr2)) {
                        c62112rgA0A = GQR.A00(gqr2);
                        if (c62112rgA0A.isSampled()) {
                            AbstractC22352AkD.A1D(c62112rgA0A, "entry_point_tap");
                            AbstractC93734aB.A1M(c62112rgA0A, "messenger_settings");
                            c62112rgA0A.Beo();
                            return;
                        }
                        return;
                    }
                    return;
                case 67:
                    F2m f2m = (F2m) this.A00;
                    if (f2m.A0e) {
                        JD8.A00(f2m.A0E, "omnipicker_search_bar_tag");
                    }
                    GLM glm = new GLM();
                    glm.A03(f2m.A0J);
                    glm.A0S = true;
                    glm.A0Y = true;
                    glm.A02(2132029516);
                    glm.A01(f2m.A0L.A00());
                    glm.A0R = true;
                    glm.A0L = f2m.A0L.A0Q;
                    glm.A0U = f2m.A0g;
                    EVP evpA01 = EVP.A01(new M4OmnipickerParam(glm), ImmutableList.copyOf((Collection) f2m.A1A), F2m.A06(f2m));
                    C0A7 c0a7A0L = AbstractC22358AkJ.A0L(f2m);
                    c0a7A0L.A0S(evpA01, C18M.A00(446), R.id._name_removed__res_0x7f0b0fca);
                    c0a7A0L.A06();
                    c2bj = f2m.A0F;
                    F2m.A06(f2m);
                    c2bj.A03.get();
                    return;
                case 68:
                    C30607EVz c30607EVz = ((C34959GiC) this.A00).A00;
                    C30607EVz.A0F(c30607EVz, C30607EVz.A01(c30607EVz));
                    c30607EVz.A0G.A0E(C0RG.A00);
                    ECG.A1H((D8Q) c30607EVz.A0r.get(), 37);
                    C0M4 c0m43 = c30607EVz.A08;
                    if (c0m43 == null || c0m43.get() == null) {
                        return;
                    }
                    ((C78643l3) c30607EVz.A08.get()).A06(FOW.A0K, FO5.OMNIPICKER_SHEET, FNk.START_GROUP_CREATION, null, null, null);
                    return;
                case 69:
                    C30607EVz c30607EVzA01 = A01(this);
                    AbstractC272018e.A05(83226);
                    D15.A00(c30607EVzA01, null, null, EnumC81683qh.QP, null, new C36152HGq(c30607EVzA01, 3), new C43227KbE(1), false);
                    return;
                case 70:
                    C30607EVz c30607EVzA012 = A01(this);
                    C272118f.A01(99981);
                    C81463qK c81463qK = (C81463qK) AbstractC272018e.A05(83179);
                    C6HV c6hv = C6HV.A0Z;
                    ((C27499CwC) C272118f.A01(81958)).A00(c30607EVzA012.requireContext(), c30607EVzA012.A07, AbstractC147896v0.A02(c30607EVzA012.requireContext(), c81463qK, C34301GHf.A00(c6hv), c6hv), NavigationTrigger.A03("messenger_montage_omnipicker"));
                    return;
                case 71:
                    C30607EVz c30607EVzA013 = A01(this);
                    Object objA05 = AbstractC272018e.A05(101396);
                    FbUserSession fbUserSession15 = c30607EVzA013.A07;
                    Context contextRequireContext2 = c30607EVzA013.requireContext();
                    C24750yX.A0G(fbUserSession15, 0);
                    CLQ clq = CLQ.A0F;
                    ((AnonymousClass251) C1C7.A05(fbUserSession15, 67908)).A02(new C22419AlJ(25, objA05, contextRequireContext2, EnumC25889CIj.A02, clq, fbUserSession15));
                    ((C34369GKf) AbstractC272018e.A05(99869)).A01(clq);
                    return;
                case 72:
                    C30607EVz c30607EVzA014 = A01(this);
                    TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView = c30607EVzA014.A0K.A0N;
                    if (tokenizedAutoCompleteTextView != null) {
                        tokenizedAutoCompleteTextView.clearFocus();
                    }
                    View viewRequireView = c30607EVzA014.requireView();
                    c30607EVzA014.A05 = AbstractC49542Gf.A00(viewRequireView);
                    AbstractC49542Gf.A04(viewRequireView, 4);
                    Cv7 cv7A00 = Cv7.A00(c30607EVzA014.requireContext(), c30607EVzA014.A07, AbstractC22356AkH.A0J(c30607EVzA014), null);
                    ((C22724AqU) AbstractC272018e.A05(83048)).A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, AbstractC22351AkC.A00(138), "omnipicker", AbstractC76793hO.A00(214), "messenger", null, null));
                    cv7A00.A01(AbstractC22351AkC.A00(487), new C43228KbF(c30607EVzA014, 4));
                    c2bj2 = c30607EVzA014.A0G;
                    num = C0RG.A01;
                    c2bj2.A0E(num);
                    return;
                case 73:
                    C30607EVz c30607EVzA015 = A01(this);
                    TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView2 = c30607EVzA015.A0K.A0N;
                    if (tokenizedAutoCompleteTextView2 != null) {
                        tokenizedAutoCompleteTextView2.clearFocus();
                    }
                    FbUserSession fbUserSession16 = c30607EVzA015.A07;
                    C26728Cib c26728Cib = (C26728Cib) C1Y5.A00(C18M.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS), "All", new Object[]{fbUserSession16, ECG.A05(c30607EVzA015, fbUserSession16), AbstractC22356AkH.A0J(c30607EVzA015), true, CJW.A03});
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC26478CeD.A00(c26728Cib);
                    ECG.A1H((D8Q) c30607EVzA015.A0r.get(), 37);
                    c2bj2 = c30607EVzA015.A0G;
                    num = C0RG.A0N;
                    c2bj2.A0E(num);
                    return;
                case 74:
                    C30607EVz c30607EVzA016 = A01(this);
                    UserFlowLogger userFlowLogger = (UserFlowLogger) C272118f.A01(65687);
                    long jGenerateNewFlowId = userFlowLogger.generateNewFlowId(209520455);
                    C18O.A1I(userFlowLogger, "create_new_message_3p_1_to_1_chat_click", jGenerateNewFlowId, false);
                    AbstractC26359CcB.A00(AbstractC22356AkH.A0J(c30607EVzA016), null, jGenerateNewFlowId, false);
                    return;
                case 75:
                    C30607EVz c30607EVzA017 = A01(this);
                    UserFlowLogger userFlowLogger2 = (UserFlowLogger) C272118f.A01(65687);
                    long jGenerateNewFlowId2 = userFlowLogger2.generateNewFlowId(586033211);
                    C18O.A1I(userFlowLogger2, "interop_combined_group_thread_creation", jGenerateNewFlowId2, false);
                    userFlowLogger2.flowMarkPoint(jGenerateNewFlowId2, "group_thread_creation_button_click");
                    AbstractC26359CcB.A00(AbstractC22356AkH.A0J(c30607EVzA017), null, jGenerateNewFlowId2, true);
                    return;
                case 76:
                    C30607EVz c30607EVzA018 = A01(this);
                    c30607EVzA018.A0G.A0E(C0RG.A0j);
                    C30607EVz.A0L(c30607EVzA018, c30607EVzA018.A0V);
                    InterfaceC875145m interfaceC875145mA0J = AbstractC22356AkH.A0J(c30607EVzA018);
                    C22367AkT c22367AkTA0G = C18O.A0G();
                    if (c22367AkTA0G != null) {
                        C34781ei c34781ei = (C34781ei) C272118f.A01(67762);
                        FbUserSession fbUserSession17 = c30607EVzA018.A07;
                        Preconditions.checkNotNull(fbUserSession17);
                        C24750yX.A0G(fbUserSession17, 0);
                        C34781ei.A02(c34781ei);
                        if (C18N.A1X(C1CO.A03(), 72340890082089077L)) {
                            c22367AkTA0G.A0H(c30607EVzA018.getContext(), C2ON.A0J);
                            return;
                        } else {
                            c22367AkTA0G.A08(c30607EVzA018.getContext(), c30607EVzA018.mFragmentManager, C2ON.A0J, interfaceC875145mA0J, false, false);
                            return;
                        }
                    }
                    return;
                case 77:
                    C30607EVz c30607EVzA019 = A01(this);
                    AbstractC272018e.A05(99862);
                    GLM glmA02 = GRU.A02(FLD.A0D);
                    glmA02.A02(2132029500);
                    glmA02.A01(2132029496);
                    glmA02.A0L = true;
                    glmA02.A06 = 1;
                    GLM.A00(glmA02, "pickedUserCountForGroupCreateOnly");
                    glmA02.A0W = true;
                    glmA02.A0Y = false;
                    C30607EVz.A0F(c30607EVzA019, new M4OmnipickerParam(glmA02));
                    return;
                case 78:
                    C30607EVz c30607EVz2 = ((C34959GiC) this.A00).A00;
                    c30607EVz2.A0a = true;
                    String str10 = c30607EVz2.A0V;
                    ImmutableList immutableList = c30607EVz2.A0S;
                    ThreadKey threadKey3 = c30607EVz2.A0I;
                    String str11 = c30607EVz2.A0X;
                    F2n f2n = new F2n();
                    Bundle bundleA0G2 = C18N.A0G();
                    bundleA0G2.putString("search_text", str10);
                    bundleA0G2.putParcelableArrayList("picked_users_key", AnonymousClass001.A0v(immutableList));
                    bundleA0G2.putParcelable("selected_thread_key", threadKey3);
                    bundleA0G2.putString("session_id", str11);
                    f2n.setArguments(bundleA0G2);
                    C0A7 c0a7A0F = ECF.A0F(c30607EVz2.mFragmentManager);
                    c0a7A0F.A0T(f2n, "omnipicker_global_search_fragment", R.id._name_removed__res_0x7f0b0fc9);
                    c0a7A0F.A06();
                    if (c30607EVz2.A0G.A0H()) {
                        c2bj = c30607EVz2.A0G;
                        c2bj.A03.get();
                        return;
                    }
                    return;
                case 79:
                    Context context15 = (Context) this.A00;
                    Intent intentA0E3 = C18N.A0E(context15, AccountPasswordSetupActivity.class);
                    intentA0E3.putExtra("funnel_start_action", "started_feature_from_settings");
                    AbstractC22359AkK.A16(context15, intentA0E3);
                    return;
                case 80:
                    F49 f49 = ((C31948EwE) this.A00).A01.A00;
                    C34430GRj c34430GRj2 = f49.A01;
                    str2 = "controller";
                    if (c34430GRj2 != null) {
                        String string = c34430GRj2.A04().getTitle().toString();
                        M0l m0l = new M0l(f49, 6);
                        C24750yX.A0G(string, 0);
                        C6F3 c6f3 = new C6F3();
                        c6f3.A03 = string;
                        c6f3.A00 = AbstractC22354AkF.A0s();
                        c34430GRj2.A0H.AHe(new RequestPermissionsConfig(c6f3), m0l, AbstractC105624xc.A00(c34430GRj2.A08, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}));
                        return;
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                case 81:
                    F49 f492 = ((C31948EwE) this.A00).A01.A00;
                    c34430GRj = f492.A01;
                    str = "controller";
                    if (c34430GRj != null) {
                        FbSharedPreferences fbSharedPreferencesA0B4 = C273418w.A0B(c34430GRj.A0B);
                        C28051Cd c28051Cd10 = C1DM.A1X;
                        z4 = !fbSharedPreferencesA0B4.Ac7(c28051Cd10, false);
                        C18P.A14(c34430GRj.A0B.A00, c28051Cd10, z4);
                        Preference preference = c34430GRj.A05;
                        f4m8 = f492;
                        preferenceA03 = preference;
                        if (preference == null) {
                            C46455M2k c46455M2k = new C46455M2k(c34430GRj.A08);
                            c46455M2k.A01(c28051Cd10);
                            c46455M2k.setTitle(2132030726);
                            c46455M2k.setDefaultValue(false);
                            c34430GRj.A05 = c46455M2k;
                            f4m8 = f492;
                            preferenceA03 = c46455M2k;
                        }
                        C34430GRj.A02(c34430GRj, Boolean.valueOf(z4), preferenceA03.getTitle().toString());
                        ((GC7) AbstractC29061Hl.A06(c34430GRj.A09, 101048)).A00(preferenceA03, z4);
                        f4m7 = f4m8;
                        f4m7.A1d();
                        return;
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                case 82:
                    F49 f493 = ((C31948EwE) this.A00).A01.A00;
                    c34430GRj = f493.A01;
                    str = "controller";
                    if (c34430GRj != null) {
                        z4 = !((G9G) C273418w.A0D(c34430GRj.A0D)).A00();
                        C48c c48cA0A3 = C273418w.A0A(((G9G) C273418w.A0D(c34430GRj.A0D)).A00);
                        User userA0Y = C18P.A0Y();
                        C28081Cg c28081Cg = C28061Ce.A01;
                        C28051Cd c28051Cd11 = C1DM.A1Y;
                        C24750yX.A0G(c28051Cd11, 0);
                        C18N.A1I(c48cA0A3, c28081Cg.A03(C28081Cg.A00(c28051Cd11, c28081Cg), ECH.A0y(userA0Y)), z4);
                        C62112rg c62112rgA0A4 = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1599));
                        if (c62112rgA0A4.isSampled()) {
                            c62112rgA0A4.A5N("should_open_in_external_browser", Boolean.valueOf(z4));
                            c62112rgA0A4.Beo();
                        }
                        f4m8 = f493;
                        preferenceA03 = c34430GRj.A03();
                        C34430GRj.A02(c34430GRj, Boolean.valueOf(z4), preferenceA03.getTitle().toString());
                        ((GC7) AbstractC29061Hl.A06(c34430GRj.A09, 101048)).A00(preferenceA03, z4);
                        f4m7 = f4m8;
                        f4m7.A1d();
                        return;
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                case 83:
                    C0X0 c0x0 = ((C31948EwE) this.A00).A01.A00.mFragmentManager;
                    C24750yX.A0C(c0x0);
                    new MessengerEmojiColorPickerFragment().A0x(c0x0, "emoji_color_picker_tag");
                    return;
                case 84:
                    context3 = ((C31948EwE) this.A00).A01.A00.getContext();
                    i2 = 2132030676;
                    if (context3 == null) {
                        String strA0v = ECG.A0v(context3, i2);
                        intentA0E2 = C18N.A0E(context3, MessengerMediaDownloadControlActivity.class);
                        intentA0E2.putExtra("media_download_title_extra", strA0v);
                        intentA0E2.putExtra("media_download_title_res_extra", i2);
                        AbstractC10200Or.A09(context3, intentA0E2);
                        return;
                    }
                    return;
                case 85:
                    context3 = ((C31948EwE) this.A00).A01.A00.getContext();
                    i2 = 2132030677;
                    if (context3 == null) {
                    }
                    break;
                case 86:
                    context3 = ((C31948EwE) this.A00).A01.A00.getContext();
                    i2 = 2132030674;
                    if (context3 == null) {
                    }
                    break;
                case 87:
                    context3 = ((C31948EwE) this.A00).A01.A00.getContext();
                    i2 = 2132030675;
                    if (context3 == null) {
                    }
                    break;
                case 88:
                    context3 = ((ProModeBusinessToolsSetting) this.A00).A00;
                    intentA0E2 = C18N.A0E(context3, ProModeBusinessToolsSettingsActivity.class);
                    AbstractC10200Or.A09(context3, intentA0E2);
                    return;
                case 89:
                    ((C89744Gn) this.A00).A00(new C4b5());
                    return;
                case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                    QrCodeFragment.A0D.A00(((QrCodeSetting) this.A00).A02, null, AbstractC22351AkC.A00(736));
                    return;
                case 91:
                    C24750yX.A0G(view, 0);
                    QuestHubNonOwnerSetting questHubNonOwnerSetting = (QuestHubNonOwnerSetting) this.A00;
                    ((GTB) C273418w.A0D(questHubNonOwnerSetting.A02)).A0B(view.getContext(), AbstractC22356AkH.A0A(ECI.A0B().authority("oculus.com").path("/referrals/").appendQueryParameter("utm_source", "messenger"), "utm_medium", "me-setting"), questHubNonOwnerSetting.A01);
                    return;
                case 92:
                    C24750yX.A0G(view, 0);
                    QuestHubNonOwnerSetting questHubNonOwnerSetting2 = (QuestHubNonOwnerSetting) this.A00;
                    ((GTB) C273418w.A0D(questHubNonOwnerSetting2.A02)).A0B(view.getContext(), AbstractC22356AkH.A0A(ECI.A0B().authority("meta.com").path("/quest/quest-3/").appendQueryParameter("utm_source", "messenger").appendQueryParameter("utm_medium", "me-setting").appendQueryParameter("utm_campaign", "stinson").appendQueryParameter("utm_term", "P4").appendQueryParameter("utm_content", "C2"), "utm_funnel", "ENGM"), questHubNonOwnerSetting2.A01);
                    return;
                case 93:
                    C24750yX.A0G(view, 0);
                    QuestHubNonOwnerSetting questHubNonOwnerSetting3 = (QuestHubNonOwnerSetting) this.A00;
                    ((GTB) C273418w.A0D(questHubNonOwnerSetting3.A02)).A0B(view.getContext(), AbstractC22356AkH.A0A(ECI.A0B().authority("oculus.com").appendQueryParameter("utm_source", "messenger"), "utm_medium", "me-setting"), questHubNonOwnerSetting3.A01);
                    return;
                case 94:
                    HRI hri = ((C35347GqU) this.A00).A0C;
                    if (hri != null) {
                        hri.CSb();
                        return;
                    }
                    return;
                case 95:
                    C35347GqU c35347GqU = ((C35397GrM) this.A00).A02;
                    HRI hri2 = c35347GqU.A0C;
                    if (hri2 != null) {
                        hri2.CFE(c35347GqU.A09);
                        return;
                    }
                    return;
                case 96:
                    HRI hri3 = ((C35397GrM) this.A00).A02.A0C;
                    if (hri3 != null) {
                        hri3.C86();
                        return;
                    }
                    return;
                case 97:
                    LifeEventsBottomSheetDialogFragment lifeEventsBottomSheetDialogFragment = (LifeEventsBottomSheetDialogFragment) this.A00;
                    lifeEventsBottomSheetDialogFragment.A0z();
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    InterfaceC36384HQj interfaceC36384HQj = lifeEventsBottomSheetDialogFragment.A01;
                    if (interfaceC36384HQj != null) {
                        ThreadKey threadKey4 = lifeEventsBottomSheetDialogFragment.A00;
                        if (threadKey4 == null) {
                            str = "threadKey";
                        } else {
                            FL5 fl5 = lifeEventsBottomSheetDialogFragment.A02;
                            if (fl5 != null) {
                                LifeEvent lifeEvent = lifeEventsBottomSheetDialogFragment.A03;
                                str = "lifeEvent";
                                if (lifeEvent != null) {
                                    int i3 = lifeEvent.A01;
                                    int i4 = lifeEvent.A00;
                                    String str12 = lifeEvent.A0B;
                                    C24750yX.A0C(str12);
                                    LifeEvent lifeEvent2 = lifeEventsBottomSheetDialogFragment.A03;
                                    if (lifeEvent2 != null) {
                                        String str13 = lifeEvent2.A0F;
                                        C24750yX.A0C(str13);
                                        LifeEvent lifeEvent3 = lifeEventsBottomSheetDialogFragment.A03;
                                        if (lifeEvent3 != null) {
                                            interfaceC36384HQj.AG4(threadKey4, fl5, str12, str13, lifeEvent3.A0D, i3, i4);
                                            return;
                                        }
                                    }
                                }
                            } else {
                                str = "surface";
                            }
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    return;
                case 98:
                    LifeEventsBottomSheetDialogFragment lifeEventsBottomSheetDialogFragment2 = (LifeEventsBottomSheetDialogFragment) this.A00;
                    lifeEventsBottomSheetDialogFragment2.A0z();
                    CHG chg2 = MigBottomSheetDialogFragment.A00;
                    InterfaceC36384HQj interfaceC36384HQj2 = lifeEventsBottomSheetDialogFragment2.A01;
                    if (interfaceC36384HQj2 != null) {
                        FL5 fl52 = lifeEventsBottomSheetDialogFragment2.A02;
                        if (fl52 != null) {
                            LifeEvent lifeEvent4 = lifeEventsBottomSheetDialogFragment2.A03;
                            str = "lifeEvent";
                            if (lifeEvent4 != null) {
                                int i5 = lifeEvent4.A01;
                                int i6 = lifeEvent4.A00;
                                String str14 = lifeEvent4.A0B;
                                C24750yX.A0C(str14);
                                LifeEvent lifeEvent5 = lifeEventsBottomSheetDialogFragment2.A03;
                                if (lifeEvent5 != null) {
                                    String str15 = lifeEvent5.A0F;
                                    C24750yX.A0C(str15);
                                    LifeEvent lifeEvent6 = lifeEventsBottomSheetDialogFragment2.A03;
                                    if (lifeEvent6 != null) {
                                        interfaceC36384HQj2.AG3(fl52, str14, str15, lifeEvent6.A0D, i5, i6);
                                        return;
                                    }
                                }
                            }
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    return;
                case 99:
                    LifeEventsBottomSheetDialogFragment lifeEventsBottomSheetDialogFragment3 = (LifeEventsBottomSheetDialogFragment) this.A00;
                    lifeEventsBottomSheetDialogFragment3.A0z();
                    CHG chg3 = MigBottomSheetDialogFragment.A00;
                    InterfaceC36384HQj interfaceC36384HQj3 = lifeEventsBottomSheetDialogFragment3.A01;
                    if (interfaceC36384HQj3 != null) {
                        ThreadKey threadKey5 = lifeEventsBottomSheetDialogFragment3.A00;
                        if (threadKey5 == null) {
                            str2 = "threadKey";
                        } else {
                            C24750yX.A0C(lifeEventsBottomSheetDialogFragment3.requireActivity().BH4());
                            FL5 fl53 = lifeEventsBottomSheetDialogFragment3.A02;
                            if (fl53 == null) {
                                str2 = "surface";
                            } else {
                                LifeEvent lifeEvent7 = lifeEventsBottomSheetDialogFragment3.A03;
                                str2 = "lifeEvent";
                                if (lifeEvent7 != null) {
                                    int i7 = lifeEvent7.A01;
                                    int i8 = lifeEvent7.A00;
                                    String str16 = lifeEvent7.A0B;
                                    C24750yX.A0C(str16);
                                    LifeEvent lifeEvent8 = lifeEventsBottomSheetDialogFragment3.A03;
                                    if (lifeEvent8 != null) {
                                        String str17 = lifeEvent8.A0F;
                                        C24750yX.A0C(str17);
                                        LifeEvent lifeEvent9 = lifeEventsBottomSheetDialogFragment3.A03;
                                        if (lifeEvent9 != null) {
                                            String str18 = lifeEvent9.A0D;
                                            MigColorScheme migColorScheme = lifeEventsBottomSheetDialogFragment3.A04;
                                            if (migColorScheme != null) {
                                                interfaceC36384HQj3.AG5(threadKey5, fl53, migColorScheme, str16, str17, str18, i7, i8);
                                                return;
                                            }
                                            str2 = "colorscheme";
                                        }
                                    }
                                }
                            }
                        }
                        C24750yX.A0O(str2);
                        throw C0RU.createAndThrow();
                    }
                    return;
                case 100:
                    F4G f4g = (F4G) this.A00;
                    if (!f4g.A04) {
                        C34417GQj c34417GQj = f4g.A02;
                        if (c34417GQj == null) {
                            str = "scamDetectionLogger";
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                        FbUserSession fbUserSession18 = c34417GQj.A00;
                        C62112rg c62112rgA0A5 = C18O.A0A(AbstractC187008qz.A00(), "msgr_odml_scam_safety_check_client_events");
                        if (c62112rgA0A5.isSampled()) {
                            c62112rgA0A5.A5q(FOA.TOGGLE_ON, TraceFieldType.AdhocEventName);
                            c62112rgA0A5.A5q(C2KN.A0L, "trigger");
                            AbstractC34393GLu.A02(FOB.SCAM_DETECTION_SETTINGS_PAGE, c62112rgA0A5, fbUserSession18);
                            ECJ.A0z(c62112rgA0A5);
                        }
                        F4G.A01(f4g, true);
                        return;
                    }
                    f4g.A1e(FOB.TURN_OFF_SCAM_DETECTION_DIALOG);
                    Context context16 = f4g.getContext();
                    if (context16 != null) {
                        String strA0t = C18N.A0t(context16, 2132032609);
                        String strA0t2 = C18N.A0t(context16, 2132032606);
                        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context16);
                        if (migColorSchemeA0Y != null) {
                            C273418w.A0G(f4g.A06);
                            C23061AwO c23061AwO = new C23061AwO(context16, migColorSchemeA0Y);
                            c23061AwO.A0M(2132032608);
                            c23061AwO.A05(2132032607);
                            GUS.A01(c23061AwO, strA0t, f4g, 86);
                            c23061AwO.A0E(GUS.A00(f4g, 87), strA0t2);
                            c23061AwO.A03();
                            return;
                        }
                        return;
                    }
                    return;
                case 101:
                    C35508GtX c35508GtX = (C35508GtX) this.A00;
                    C1722582r c1722582r = c35508GtX.A0C;
                    ThreadSummary threadSummary = c35508GtX.A09;
                    FbUserSession fbUserSession19 = c35508GtX.A02;
                    C24750yX.A0I(threadSummary, fbUserSession19);
                    C8AR c8ar = (C8AR) C273418w.A0D(c1722582r.A08);
                    String strA0n = AbstractC93744aC.A0n(threadSummary.A0i);
                    ArrayList arrayListA00 = C1722582r.A00(fbUserSession19, threadSummary);
                    HashSet hashSetA0x2 = AnonymousClass001.A0x();
                    Iterator it = arrayListA00.iterator();
                    while (it.hasNext()) {
                        hashSetA0x2.add(ECG.A14(it));
                    }
                    C8AR.A00(c8ar, strA0n, hashSetA0x2);
                    C35508GtX c35508GtX2 = c1722582r.A03;
                    C24750yX.A0F(c35508GtX2);
                    c35508GtX2.A0A.A01();
                    C35508GtX c35508GtX3 = c1722582r.A03;
                    C24750yX.A0F(c35508GtX3);
                    c35508GtX3.dismiss();
                    GLQ glq = c1722582r.A02;
                    C24750yX.A0F(glq);
                    glq.A04();
                    C24750yX.A0F(c1722582r.A02);
                    if (c1722582r.A00 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    GLQ.A01(threadSummary);
                    return;
                case 102:
                    C1722582r c1722582r2 = ((C35508GtX) this.A00).A0C;
                    C35508GtX c35508GtX4 = c1722582r2.A03;
                    C24750yX.A0F(c35508GtX4);
                    C34678GdW c34678GdW = (C34678GdW) C273318u.A05(c35508GtX4.A00, 100157);
                    FbUserSession fbUserSession20 = c35508GtX4.A02;
                    C0X0 c0x02 = c35508GtX4.A01;
                    ThreadSummary threadSummary2 = c35508GtX4.A09;
                    AbstractC93764aE.A13(fbUserSession20, c0x02, threadSummary2);
                    c34678GdW.A02(c0x02, fbUserSession20, null, threadSummary2, null);
                    C35508GtX c35508GtX5 = c1722582r2.A03;
                    C24750yX.A0F(c35508GtX5);
                    c35508GtX5.dismiss();
                    GLQ glq2 = c1722582r2.A02;
                    C24750yX.A0F(glq2);
                    glq2.A05();
                    return;
                case 103:
                    C35508GtX c35508GtX6 = (C35508GtX) this.A00;
                    C4HN c4hn = (C4HN) C273418w.A0D(c35508GtX6.A06);
                    FbUserSession fbUserSession21 = c35508GtX6.A02;
                    ThreadSummary threadSummary3 = c35508GtX6.A09;
                    c4hn.Bkv(fbUserSession21, threadSummary3.A0c, AbstractC22352AkD.A0b(threadSummary3), FL9.A02, EnumC32452FKu.A03, C0RG.A0j);
                    c35508GtX6.dismiss();
                    return;
                case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                    ((C35508GtX) this.A00).dismiss();
                    return;
                case 105:
                    ((GD5) this.A00).A00();
                    return;
                case 106:
                case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                default:
                    ((GD5) this.A00).A01();
                    return;
                case 107:
                    FeedbackReportFragment feedbackReportFragment = ((GD5) this.A00).A04;
                    if (feedbackReportFragment == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C34356GJr c34356GJr = (C34356GJr) AbstractC272018e.A05(100598);
                    User user2 = feedbackReportFragment.A0Q;
                    boolean zA1Y3 = AbstractC93754aD.A1Y(feedbackReportFragment.A0l);
                    if (user2 != null) {
                        if (!zA1Y3) {
                            zA1Y3 = false;
                            if (user2.A05) {
                                zA1Y3 = true;
                            }
                        }
                    }
                    FbUserSession fbUserSession22 = feedbackReportFragment.A00;
                    if (zA1Y3) {
                        if (fbUserSession22 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        ECH.A0K(c34356GJr.A01).A0M(feedbackReportFragment.requireContext(), C34356GJr.A00(c34356GJr, "/help/messenger-app/863157058843539/ref=learn_more"), fbUserSession22, "BlockUtils.openLearnMoreLinkForBlockInMSplitThread");
                        return;
                    } else {
                        if (fbUserSession22 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c34356GJr.A01(fbUserSession22, feedbackReportFragment.requireContext());
                        return;
                    }
                case 109:
                    C24750yX.A0G(view, 0);
                    ((View.OnClickListener) this.A00).onClick(view);
                    return;
                case 110:
                    C24750yX.A0G(view, 0);
                    C273418w.A0G(((RestrictedListPrivacySettings) this.A00).A01);
                    interfaceC875145mA00 = AbstractC44921yC.A00(view);
                    f4p = new EVW();
                    str4 = "restricted_list_fragment";
                    interfaceC875145mA00.DA6(f4p, C0RG.A01, str4);
                    return;
                case 111:
                    if (((C33978FzG) this.A00).A00.A03 == null) {
                        AbstractC165607oQ.A1C();
                        throw C0RU.createAndThrow();
                    }
                    return;
                case 112:
                    C34141G8s c34141G8s = ((FTX) this.A00).A00;
                    if (c34141G8s != null) {
                        c34141G8s.A00();
                        return;
                    }
                    return;
                case 113:
                    C34141G8s c34141G8s2 = ((FTX) this.A00).A00;
                    if (c34141G8s2 != null) {
                        EWZ ewz = c34141G8s2.A00;
                        Fragment fragment = ewz.A01;
                        C24750yX.A0I(fragment, ewz.A03);
                        View view2 = fragment.mView;
                        if (view2 != null) {
                            AbstractC44921yC.A00(view2).CqG(new B4F(), AbstractC22351AkC.A00(402));
                            return;
                        }
                        return;
                    }
                    return;
            }
        } catch (NullPointerException | SecurityException | UnsupportedOperationException unused) {
        }
    }
}
