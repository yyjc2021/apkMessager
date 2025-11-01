package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.litho.LithoView;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.avatar.avatarprofile.p024ui.ChangeProfilePictureBottomMenuFragment;
import com.facebook.messaging.chatheads.interstitialnux.ChatHeadsInterstitialNuxFragment;
import com.facebook.messenger.neue.settings.namojieditflow.plugins.mesettings.profilesubheading.NamojiProfileSubheadingImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.EVv */
/* loaded from: classes7.dex */
public final class C30605EVv extends C62082rd implements InterfaceC75543dE {
    public static final String __redex_internal_original_name = "MessengerMeLithoPreferenceFragment";
    public AbstractC89334Eq A01;
    public FbUserSession A02;
    public C1CI A03;
    public InterfaceC875145m A04;
    public LithoView A05;
    public C42301tT A06;
    public C30608EWa A07;
    public C26998CnA A08;
    public ExecutorService A0A;
    public G5V A0C;
    public FT9 A0D;
    public C34132G8j A0E;
    public final C0M4 A0N = C271918d.A00(101356);
    public final C0M4 A0G = C271918d.A00(164291);
    public final C0M4 A0S = C271818c.A00(100672);
    public final C0M4 A0T = AbstractC93744aC.A0F();
    public final C0M4 A0P = C271818c.A00(66918);
    public final C0M4 A0R = C271918d.A00(68349);
    public final C0M4 A0I = C271818c.A00(65687);
    public final C0M4 A0Q = C271818c.A00(68049);
    public boolean A0F = false;
    public final C0M4 A0O = C271918d.A00(66272);
    public String A09 = null;
    public long A00 = 0;
    public final InterfaceC36308HNj A0K = new DQK(this, 2);
    public final AbstractC89334Eq A0M = new C22862Asu(this, 14);
    public final C4GZ A0L = new GwR(this, 16);
    public boolean A0B = true;
    public final C0M4 A0H = C271918d.A00(101348);
    public final C0M4 A0U = C271918d.A00(101349);
    public final C4FL A0J = new C35001Git(this, 5);

    public static ImmutableList A01(C30608EWa c30608EWa, C33912Fy1 c33912Fy1, String str) {
        ImmutableList.Builder builder = ImmutableList.builder();
        C30608EWa.A02(c30608EWa, builder, c33912Fy1, str);
        return builder.build();
    }

    public static void A02(C30608EWa c30608EWa, C31877Euu c31877Euu, C33912Fy1 c33912Fy1, String[] strArr, int i) {
        ImmutableList.Builder builder = ImmutableList.builder();
        C30608EWa.A02(c30608EWa, builder, c33912Fy1, strArr);
        c31877Euu.A2O(C30608EWa.A00(c30608EWa, builder.build(), i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x068d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(C30605EVv c30605EVv) {
        boolean z;
        boolean z2;
        C26T c26t;
        String strA0z;
        ImmutableList immutableListM411of;
        ImmutableList immutableListM411of2;
        ImmutableList immutableListA00;
        LithoView lithoView;
        C31989Ewt c31989Ewt;
        if (c30605EVv.getContext() == null || c30605EVv.A05 == null || c30605EVv.A07 == null || c30605EVv.A0F || !((C30391Nn) c30605EVv.A0R.get()).A03(C0RG.A00)) {
            return;
        }
        MigColorScheme migColorSchemeA0V = ECH.A0V(c30605EVv.requireContext());
        ECF.A1L(c30605EVv.A05, migColorSchemeA0V);
        c30605EVv.A07.A0U = migColorSchemeA0V;
        if (C18N.A1X(C1CO.A0B(c30605EVv.A02, 0), 36324419617969706L)) {
            C30608EWa c30608EWa = c30605EVv.A07;
            String str = c30605EVv.A09;
            synchronized (c30608EWa) {
                c30608EWa.A0X = str;
            }
        }
        C30608EWa c30608EWa2 = c30605EVv.A07;
        ImmutableList.Builder builder = ImmutableList.builder();
        C33912Fy1 c33912Fy1 = c30608EWa2.A0R;
        C30608EWa.A01(c30608EWa2, builder, c33912Fy1, "FacebookEntrypoint");
        C30608EWa.A01(c30608EWa2, builder, c33912Fy1, "DarkModeSetting");
        ImmutableList immutableListBuild = builder.build();
        C30608EWa c30608EWa3 = c30605EVv.A07;
        ImmutableList.Builder builder2 = ImmutableList.builder();
        C33912Fy1 c33912Fy12 = c30608EWa3.A0R;
        C30608EWa.A01(c30608EWa3, builder2, c33912Fy12, "ActiveStatusSetting");
        if (!C30608EWa.A03(c30608EWa3)) {
            C30608EWa.A02(c30608EWa3, builder2, c33912Fy12, "PendingChatsSetting", "ArchiveChats", "PermanentlyHidden", "HomeScreenShortcutSetting");
        }
        ImmutableList immutableListBuild2 = builder2.build();
        C30608EWa c30608EWa4 = c30605EVv.A07;
        ImmutableList.Builder builder3 = ImmutableList.builder();
        C30608EWa.A01(c30608EWa4, builder3, c30608EWa4.A0I, "EphemeralSecurityAlert");
        ImmutableList immutableListBuild3 = builder3.build();
        C30608EWa c30608EWa5 = c30605EVv.A07;
        AnonymousClass066.A00(c30605EVv.A02);
        ImmutableList immutableListA01 = A01(c30608EWa5, c30608EWa5.A0G, "AccountSwitchSetting");
        C30608EWa c30608EWa6 = c30605EVv.A07;
        ImmutableList immutableListA002 = C30608EWa.A00(c30608EWa6, A01(c30608EWa6, c30608EWa6.A0M, "MessengerKids"), 2132030730);
        C30608EWa c30608EWa7 = c30605EVv.A07;
        AnonymousClass066.A00(c30605EVv.A02);
        ImmutableList immutableListA003 = C30608EWa.A03(c30608EWa7) ? C30608EWa.A00(c30608EWa7, A01(c30608EWa7, c30608EWa7.A0G, "AccountRows"), 2132030644) : ImmutableList.m410of();
        C30608EWa c30608EWa8 = c30605EVv.A07;
        ImmutableList immutableListA012 = A01(c30608EWa8, c30608EWa8.A0Q, "SpectraContact");
        boolean z3 = false;
        if (immutableListA002.isEmpty() && immutableListBuild2.isEmpty()) {
            z = false;
            if (!immutableListA01.isEmpty()) {
            }
        } else {
            z = true;
        }
        boolean zIsEmpty = immutableListA003.isEmpty();
        if (z) {
            z2 = zIsEmpty;
        }
        C41681s6 c41681s6 = c30605EVv.A05.A0A;
        C31989Ewt c31989Ewt2 = new C31989Ewt();
        C31877Euu c31877Euu = new C31877Euu(c31989Ewt2, c41681s6, 0, 0);
        c31877Euu.A03 = new String[]{"fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c31877Euu.A02 = bitSetA1D;
        c31877Euu.A01 = c31989Ewt2;
        c31877Euu.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = c30605EVv.A02;
        AnonymousClass066.A00(fbUserSession);
        c31877Euu.A01.A01 = fbUserSession;
        c31877Euu.A02.set(0);
        C30608EWa c30608EWa9 = c30605EVv.A07;
        EWZ ewz = c30608EWa9.A0T;
        C33907Fxw c33907Fxw = c30608EWa9.A0D;
        MigColorScheme migColorScheme = c30608EWa9.A0U;
        C24750yX.A0G(c33907Fxw, 0);
        C24750yX.A0G(migColorScheme, 1);
        String str2 = null;
        if (!C273418w.A0K(ewz.A06)) {
            ((C31951Xi) C273418w.A0D(ewz.A07)).A04(ewz.A0E);
            C4MP c4mp = (C4MP) C273418w.A0D(ewz.A09);
            FbUserSession fbUserSession2 = ewz.A03;
            Context context = ewz.A00;
            AbstractC272018e.A0F(c4mp);
            try {
                C24750yX.A0H(fbUserSession2, 1, context);
                C32765FbB c32765FbB = new C32765FbB();
                c32765FbB.A01 = fbUserSession2;
                c32765FbB.A00 = context;
                c32765FbB.A03 = C273318u.A00(100525);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                C4MP c4mp2 = (C4MP) C273418w.A0D(ewz.A08);
                C0X0 childFragmentManager = ewz.A01.getChildFragmentManager();
                AbstractC272018e.A0F(c4mp2);
                C24750yX.A0G(childFragmentManager, 1);
                FTX ftx = new FTX();
                Fragment fragmentA0a = childFragmentManager.A0a(AbstractC22351AkC.A00(132));
                if (fragmentA0a instanceof ChangeProfilePictureBottomMenuFragment) {
                    ChangeProfilePictureBottomMenuFragment changeProfilePictureBottomMenuFragment = (ChangeProfilePictureBottomMenuFragment) fragmentA0a;
                    changeProfilePictureBottomMenuFragment.A01 = Gv5.A03(ftx, 112);
                    changeProfilePictureBottomMenuFragment.A00 = Gv5.A03(ftx, 113);
                }
                AbstractC272018e.A0D();
                C34141G8s c34141G8s = ewz.A0C;
                c32765FbB.A04 = c34141G8s;
                ftx.A00 = c34141G8s;
                G5T g5t = ewz.A0A.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = g5t.A05;
                c1ye.A05("messaging.settings.mesettings.profilesubheading.MeSettingsProfileSubheadingInterfaceSpec", "createSubheading");
                try {
                    if (G5T.A00(g5t)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messenger.neue.settings.namojieditflow.mesettings.profilesubheading.NamojiProfileSubheadingImplementation", "createSubheading");
                        try {
                            try {
                                NamojiProfileSubheadingImplementation namojiProfileSubheadingImplementation = g5t.A07;
                                Context context2 = namojiProfileSubheadingImplementation.A00;
                                C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context2);
                                C26u c26uA01 = C26D.A01(c41681s6A0L, null, 0);
                                C28u c28u = C28u.CENTER;
                                c26uA01.A2Q(c28u);
                                c26uA01.A2R(c28u);
                                c26uA01.A20(AnonymousClass277.VERTICAL, AbstractC22353AkE.A00());
                                C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6A0L, migColorScheme, 0);
                                Resources resources = context2.getResources();
                                String str3 = namojiProfileSubheadingImplementation.A06;
                                if (str3 != null) {
                                    int i = str3.length() == 0 ? 2132030731 : 2132030732;
                                    c2heA0n.A2q(resources.getString(i));
                                    c2heA0n.A2b();
                                    c2heA0n.A2M(true);
                                    c2heA0n.A2g(1);
                                    c2heA0n.A1o(c28u);
                                    c2heA0n.A2n(C29V.A07);
                                    c2heA0n.A1a(new C49332Fj(new ECa(namojiProfileSubheadingImplementation, 45)));
                                    AbstractC165607oQ.A1L(c26uA01, c2heA0n);
                                    c26t = c26uA01.A00;
                                    C18P.A18(c1ye);
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A18(c1ye);
                            throw th;
                        }
                    } else {
                        c1ye.A00();
                        c26t = null;
                    }
                    User userA0Y = C18P.A0Y();
                    if (userA0Y != null) {
                        strA0z = AbstractC22353AkE.A0z(userA0Y);
                        str2 = userA0Y.A1S;
                    } else {
                        strA0z = null;
                    }
                    EnumC51172Oe enumC51172Oe = EnumC51172Oe.A0T;
                    String str4 = ewz.A0F;
                    G1Q g1q = new G1Q(ewz, c32765FbB);
                    GAP gap = new GAP(ewz, ftx, userA0Y);
                    GGx gGx = GGx.A00;
                    C24750yX.A0G(gGx, 10);
                    C5AC c5ac = new C5AC();
                    c5ac.A00 = fbUserSession2;
                    c5ac.A06 = enumC51172Oe;
                    c5ac.A05 = migColorScheme;
                    c5ac.A01 = c26t;
                    c5ac.A07 = strA0z;
                    c5ac.A08 = str2;
                    c5ac.A09 = str4;
                    c5ac.A02 = g1q;
                    c5ac.A03 = gap;
                    c5ac.A04 = gGx;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    immutableListM411of = ImmutableList.m411of((Object) c5ac);
                } finally {
                    c1ye.A00();
                }
            } catch (Throwable th2) {
                AbstractC272018e.A0D();
                throw th2;
            }
        } else {
            immutableListM411of = ImmutableList.m410of();
        }
        c31877Euu.A2O(immutableListM411of);
        c31877Euu.A2O(immutableListBuild3);
        N0F n0f = (N0F) c30605EVv.A0H.get();
        FbUserSession fbUserSession3 = c30605EVv.A02;
        Context contextRequireContext = c30605EVv.requireContext();
        C24750yX.A0G(fbUserSession3, 0);
        if (n0f.A03) {
            C33908Fxx c33908Fxx = (C33908Fxx) AbstractC272018e.A05(101346);
            QuickPromotionDefinition.Creative creative = n0f.A01;
            if (creative == null) {
                C24750yX.A0O("creative");
                throw C0RU.createAndThrow();
            }
            C35427Grr c35427Grr = new C35427Grr(contextRequireContext, fbUserSession3, c33908Fxx, creative);
            C5AI c5ai = new C5AI();
            c5ai.A01 = migColorSchemeA0V;
            c5ai.A00 = c35427Grr;
            c5ai.A02 = creative;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            immutableListM411of2 = ImmutableList.m411of((Object) c5ai);
        } else {
            immutableListM411of2 = ImmutableList.m410of();
        }
        c31877Euu.A2O(immutableListM411of2);
        if (z2) {
            c31877Euu.A2O(immutableListBuild);
        }
        c31877Euu.A2O(immutableListA01);
        c31877Euu.A2O(immutableListBuild2);
        c31877Euu.A2O(immutableListA003);
        c31877Euu.A2O(immutableListA012);
        c31877Euu.A2O(immutableListA002);
        C30608EWa c30608EWa10 = c30605EVv.A07;
        A02(c30608EWa10, c31877Euu, c30608EWa10.A0H, new String[]{"BusinessInboxCatalog", "SuggestedReply", "BusinessInboxFAQ", "MessagingAds", "ResponsivenessTracker", "BusinessInboxSavedReplies", "ToolsTab", "BusinessInboxDataPermissions", "BusinessAutomations", "lead_forms"}, 2132030682);
        C30608EWa c30608EWa11 = c30605EVv.A07;
        if (z2 || !zIsEmpty) {
            z3 = true;
        } else {
            C34831en c34831en = (C34831en) c30605EVv.A0Q.get();
            FbUserSession fbUserSession4 = c30605EVv.A02;
            AnonymousClass066.A00(fbUserSession4);
            if (c34831en.A01(fbUserSession4)) {
            }
        }
        boolean z4 = !z2;
        GraphQLStringDefUtil graphQLStringDefUtilA00 = GraphQLStringDefUtil.A00();
        C0M4 c0m4 = c30605EVv.A0T;
        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
        C28051Cd c28051Cd = AbstractC47638Mlh.A0j;
        String strAVe = graphQLStringDefUtilA00.AVe("GraphQLWorkScimCompanyUserMemberType", fbSharedPreferencesA0Q.BGI(c28051Cd, null) != null ? C18N.A0Q(c0m4).BGI(c28051Cd, null) : "");
        ImmutableList.Builder builder4 = ImmutableList.builder();
        C33912Fy1 c33912Fy13 = c30608EWa11.A0O;
        C30608EWa.A01(c30608EWa11, builder4, c33912Fy13, "AvatarSettingProfile");
        if (((C34831en) c30608EWa11.A08.get()).A01(c30608EWa11.A01)) {
            C30608EWa.A01(c30608EWa11, builder4, c33912Fy13, "ActiveStatusSetting");
        }
        if (z4 && !c30608EWa11.A0W.booleanValue()) {
            builder4.addAll(immutableListBuild);
        }
        if (C30608EWa.A03(c30608EWa11)) {
            C30608EWa.A01(c30608EWa11, builder4, c30608EWa11.A0R, "PendingChatsSetting");
        }
        ImmutableList.Builder builder5 = ImmutableList.builder();
        if ("COWORKER".equals(strAVe)) {
            C30608EWa.A02(c30608EWa11, builder5, c30608EWa11.A0O, "InviteCoworkersSettingImplementation");
        }
        C33912Fy1 c33912Fy14 = c30608EWa11.A0O;
        C30608EWa.A02(c30608EWa11, builder5, c33912Fy14, "EmojiStatusImplementation", "WorkchatDoNotDisturb");
        if (!((C34831en) c30608EWa11.A08.get()).A01(c30608EWa11.A01)) {
            C30608EWa.A02(c30608EWa11, builder5, c33912Fy14, "ActiveStatusSetting");
        }
        C30608EWa.A02(c30608EWa11, builder5, c33912Fy14, "Username", "MsplitContactsImport", "QrCodeSetting", "SavedMessages", "LimitedProfile");
        ECG.A1P(builder5, builder4);
        builder4.build();
        ImmutableList immutableListBuild4 = builder4.build();
        if (z3) {
            immutableListBuild4 = C30608EWa.A00(c30608EWa11, immutableListBuild4, 2132030876);
        }
        c31877Euu.A2O(immutableListBuild4);
        C30608EWa c30608EWa12 = c30605EVv.A07;
        A02(c30608EWa12, c31877Euu, c30608EWa12.A0J, new String[]{"FamilyCenter", "TeenSafetySettings"}, 2132030720);
        C30608EWa c30608EWa13 = c30605EVv.A07;
        ImmutableList.Builder builder6 = ImmutableList.builder();
        FbUserSession fbUserSession5 = c30608EWa13.A01;
        C1DO c1do = C1DO.A07;
        C24750yX.A0G(fbUserSession5, 0);
        if (C18N.A1V(c1do, C1CO.A0B(c1do, 1), 36316671496957237L)) {
            C30608EWa.A02(c30608EWa13, builder6, c30608EWa13.A0P, "Orders");
            C30608EWa.A02(c30608EWa13, builder6, c30608EWa13.A0N, "Payments");
            immutableListA00 = C30608EWa.A00(c30608EWa13, builder6.build(), 2132032913);
        } else {
            immutableListA00 = builder6.build();
        }
        c31877Euu.A2O(immutableListA00);
        C30608EWa c30608EWa14 = c30605EVv.A07;
        FbUserSession fbUserSession6 = c30608EWa14.A01;
        ImmutableList.Builder builder7 = ImmutableList.builder();
        C33912Fy1 c33912Fy15 = c30608EWa14.A0N;
        C30608EWa.A02(c30608EWa14, builder7, c33912Fy15, "CompactInboxImplementation", "InboxSettings");
        C30608EWa.A01(c30608EWa14, builder7, c33912Fy15, "InviteFriend");
        C30608EWa.A01(c30608EWa14, builder7, c33912Fy15, "AvatarSettingPreferences");
        c30608EWa14.A04.get();
        boolean zA1X = C18N.A1X(AbstractC93734aB.A0o(fbUserSession6, 0), 72343677514754181L);
        if (C30608EWa.A03(c30608EWa14)) {
            if (c30608EWa14.A0W.booleanValue()) {
                ImmutableList.Builder builder8 = ImmutableList.builder();
                C33912Fy1 c33912Fy16 = c30608EWa14.A0R;
                C30608EWa.A01(c30608EWa14, builder8, c33912Fy16, "FacebookEntrypoint");
                C30608EWa.A01(c30608EWa14, builder8, c33912Fy16, "DarkModeSetting");
                ECG.A1P(builder8, builder7);
            }
            C30608EWa.A01(c30608EWa14, builder7, c33912Fy15, "NotificationsAndSoundsSetting");
            C30608EWa.A01(c30608EWa14, builder7, c33912Fy15, "MessagingAudienceControls");
            if (zA1X) {
                C30608EWa.A01(c30608EWa14, builder7, c33912Fy15, "ChatHeadMeSetting");
            }
            C30608EWa.A01(c30608EWa14, builder7, c33912Fy15, "BrandedChatThemes");
            C30608EWa.A01(c30608EWa14, builder7, c30608EWa14.A0R, "ArchiveChats");
        }
        C30608EWa.A02(c30608EWa14, builder7, c33912Fy15, "AccessibilitySetting", "PrivacyShortcutsSetting", "DeviceStorage", "ProfessionalModeBusinessTools", "AvatarSetting", "Keyboard");
        if (!C30608EWa.A03(c30608EWa14)) {
            C30608EWa.A01(c30608EWa14, builder7, c33912Fy15, "NotificationsAndSoundsSetting");
            if (zA1X) {
                C30608EWa.A01(c30608EWa14, builder7, c33912Fy15, "ChatHeadMeSetting");
            }
            C30608EWa.A01(c30608EWa14, builder7, c33912Fy15, "BrandedChatThemes");
        }
        C30608EWa.A02(c30608EWa14, builder7, c33912Fy15, "DataSaverSetting", "MontageSetting", "ContactsSetting", "PhotoAndMediaSetting", "Memories", "UnreadReels", "FreeMessengerSetting", "ThirdPartyChats");
        if (!C18N.A1V(c1do, C1CO.A08(), 36316671496957237L)) {
            C30608EWa.A02(c30608EWa14, builder7, c33912Fy15, "Payments");
        }
        if (!zA1X) {
            C30608EWa.A01(c30608EWa14, builder7, c33912Fy15, "ChatHeadMeSetting");
        }
        C30608EWa.A02(c30608EWa14, builder7, c33912Fy15, "WorkchatAppLockMeSetting", "BubblesMeSetting", "AppUpdate", "InboxAdsRatingTool", "PageRtcSetting", "MetaAILookup");
        c31877Euu.A2O(C30608EWa.A00(c30608EWa14, builder7.build(), 2132030893));
        C30608EWa c30608EWa15 = c30605EVv.A07;
        FbUserSession fbUserSession7 = c30605EVv.A02;
        AnonymousClass066.A00(fbUserSession7);
        ArrayList arrayListA15 = ECG.A15("AccountSwitchSetting");
        arrayListA15.add("PasswordSetup");
        arrayListA15.add("AccountSettings");
        if (C18N.A1X(C1CO.A0B(c30608EWa15.A01, 0), 2342157885415760819L)) {
            arrayListA15.add("SupportInbox");
        }
        arrayListA15.add("BugReporterSetting");
        arrayListA15.add("HelpSetting");
        arrayListA15.add("WorkchatHelpSetting");
        arrayListA15.add("AboutMeSetting");
        arrayListA15.add("PrivacyCenter");
        arrayListA15.add("WorkChatAboutMeSetting");
        arrayListA15.add("LogoutImplementation");
        A02(c30608EWa15, c31877Euu, c30608EWa15.A0E, AnonymousClass001.A1b(arrayListA15), C18N.A1X(C1CO.A0B(fbUserSession7, 0), 36317049454276611L) ? 2132030885 : 2132030643);
        C30608EWa c30608EWa16 = c30605EVv.A07;
        AnonymousClass066.A00(c30605EVv.A02);
        A02(c30608EWa16, c31877Euu, c30608EWa16.A0F, new String[]{"QuestHubSetting"}, 2132018570);
        C30608EWa c30608EWa17 = c30605EVv.A07;
        A02(c30608EWa17, c31877Euu, c30608EWa17.A0L, new String[]{"Internal", "WhitehatSetting"}, 2132030894);
        C30608EWa c30608EWa18 = c30605EVv.A07;
        A02(c30608EWa18, c31877Euu, c30608EWa18.A0K, new String[]{"MsplitAccountSettings"}, 2132030721);
        c31877Euu.A01.A00 = c30605EVv.A0M;
        C24750yX.A0G(c30605EVv.A02, 0);
        if (C1CO.A0C(36324419617969706L)) {
            if (c30605EVv.A09 != null) {
                C0M4 c0m42 = c30605EVv.A0I;
                c30605EVv.A00 = ECF.A0y(c0m42).generateNewFlowId(264308946);
                C18O.A1I(ECF.A0y(c0m42), "me_setting_search", c30605EVv.A00, false);
                ECF.A0y(c0m42).flowMarkPoint(c30605EVv.A00, "me_setting_search_start");
                AbstractC272018e.A05(82965);
                FbUserSession fbUserSession8 = c30605EVv.A02;
                AnonymousClass066.A00(fbUserSession8);
                DAN danA00 = C27696D0f.A00(c30605EVv.requireContext(), c30605EVv.getViewLifecycleOwner(), fbUserSession8, new InterfaceC36308HNj() { // from class: X.Grx
                    @Override // p000X.InterfaceC36308HNj
                    public final void DJE() {
                    }
                }, AbstractC22351AkC.A00(687));
                danA00.A0N = c30605EVv.A09;
                FbUserSession fbUserSession9 = c30605EVv.A02;
                AnonymousClass066.A00(fbUserSession9);
                C24750yX.A0G(fbUserSession9, 0);
                ImmutableList.Builder builderA0j = ECG.A0j(c41681s6, 1);
                builderA0j.addAll(DAN.A00(fbUserSession9, c41681s6, danA00, migColorSchemeA0V));
                c31877Euu.A2O(ECI.A0k(builderA0j, danA00.A05(fbUserSession9, c41681s6, migColorSchemeA0V)));
                ECF.A0y(c0m42).flowMarkPoint(c30605EVv.A00, "me_setting_search_end");
                ECF.A0y(c0m42).flowEndSuccess(c30605EVv.A00);
            }
            C30608EWa c30608EWa19 = c30605EVv.A07;
            if (c30608EWa19 != null) {
                c31877Euu.A2O(c30608EWa19.A07(c30605EVv.A02));
            }
            c31877Euu.A0K();
            LithoView lithoView2 = c30605EVv.A05;
            if (lithoView2 == null) {
                return;
            }
            FbUserSession fbUserSession10 = c30605EVv.A02;
            AbstractC88894Cm.A05(c31877Euu.A02, c31877Euu.A03, 1);
            c31877Euu.A0D();
            C31989Ewt c31989Ewt3 = c31877Euu.A01;
            C36153HGr c36153HGr = new C36153HGr(c30605EVv, 8);
            C24750yX.A0G(fbUserSession10, 1);
            C24750yX.A0G(c31989Ewt3, 3);
            C24422BfX c24422BfX = new C24422BfX();
            c24422BfX.A00 = fbUserSession10;
            c24422BfX.A02 = migColorSchemeA0V;
            c24422BfX.A01 = c31989Ewt3;
            c24422BfX.A03 = c36153HGr;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c31989Ewt = c24422BfX;
            lithoView = lithoView2;
        } else {
            C30608EWa c30608EWa20 = c30605EVv.A07;
            FbUserSession fbUserSession11 = c30605EVv.A02;
            AnonymousClass066.A00(fbUserSession11);
            c31877Euu.A2O(c30608EWa20.A07(fbUserSession11));
            LithoView lithoView3 = c30605EVv.A05;
            AbstractC88894Cm.A05(c31877Euu.A02, c31877Euu.A03, 1);
            c31877Euu.A0D();
            c31989Ewt = c31877Euu.A01;
            lithoView = lithoView3;
        }
        lithoView.A10(c31989Ewt);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A02 = ECJ.A09(this);
        this.A03 = (C1CI) C272118f.A01(16424);
        AbstractC35081fI.A00(this, new C30444ENj(this, 3));
        C33670FtY c33670FtY = (C33670FtY) C1Y5.A00("com_facebook_messaging_settings_plugins_interfaces_mesettings_lifecycle_MeSettingsLifecycleInterfaceSpec", "All", new Object[0]);
        FT9 ft9 = new FT9();
        ft9.A00 = c33670FtY;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0D = ft9;
        GIF gif = (GIF) this.A0S.get();
        FbUserSession fbUserSession = this.A02;
        if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36318243456693896L)) {
            gif.A00.getPackageName();
            GIF.A00(fbUserSession, gif);
        }
        C0M4 c0m4 = AbstractC22998Av9.A00.A00;
        if (C18N.A1X((InterfaceC90164Io) c0m4.get(), 36324136150193373L) || C18N.A1X((InterfaceC90164Io) c0m4.get(), 36324136150258910L)) {
            Context contextRequireContext = requireContext();
            FbUserSession fbUserSession2 = this.A02;
            InterfaceC36308HNj interfaceC36308HNj = this.A0K;
            C24750yX.A0G(fbUserSession2, 2);
            C24750yX.A0G(interfaceC36308HNj, 3);
            G5V g5v = new G5V();
            g5v.A00 = contextRequireContext;
            g5v.A01 = fbUserSession2;
            g5v.A07 = interfaceC36308HNj;
            g5v.A04 = AbstractC29061Hl.A02(fbUserSession2, 66145);
            g5v.A03 = C273518x.A00(65648);
            g5v.A02 = AbstractC29061Hl.A02(fbUserSession2, 100319);
            g5v.A06 = C273318u.A01(contextRequireContext, 67092);
            g5v.A05 = C273518x.A00(98432);
            g5v.A08 = new C30260EFn(g5v, 14);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0C = g5v;
        }
        if (C18N.A1X((InterfaceC90164Io) c0m4.get(), 36324136151110880L)) {
            this.A0E = new C34132G8j();
        }
    }

    @Override // p000X.InterfaceC75543dE
    public void CDK() {
        this.A0F = true;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        super.onAttachFragment(fragment);
        if (fragment instanceof ChatHeadsInterstitialNuxFragment) {
            ((ChatHeadsInterstitialNuxFragment) fragment).A01 = new C33911Fy0(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1954825409);
        ((N0F) this.A0H.get()).A00(requireContext(), this.A02, AbstractC464322m.A07);
        C0M4 c0m4 = this.A0U;
        ((C33909Fxy) c0m4.get()).A00 = true;
        C33909Fxy c33909Fxy = (C33909Fxy) c0m4.get();
        FbUserSession fbUserSession = this.A02;
        Context contextRequireContext = requireContext();
        C24750yX.A0G(fbUserSession, 0);
        AnonymousClass001.A09().postDelayed(new HED(contextRequireContext, fbUserSession, c33909Fxy), 1000L);
        AbstractC272018e.A05(67717);
        if (C57602i2.A01()) {
            this.A06 = (C42301tT) C1C7.A04(this.A02, 68111);
        }
        LithoView lithoViewA0E = ECH.A0E(this);
        this.A05 = lithoViewA0E;
        AnonymousClass209 anonymousClass209 = new AnonymousClass209(lithoViewA0E.A0A);
        anonymousClass209.A05 = new C1071551n(this);
        anonymousClass209.A02 = this;
        this.A05.A12(anonymousClass209.A00());
        LithoView lithoView = this.A05;
        C0DX.A08(-966094657, iA02);
        return lithoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1830984996);
        super.onDestroy();
        ((C84163ve) this.A0N.get()).A00();
        C0DX.A08(-2111969712, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        C4EB c4eb;
        int iA02 = C0DX.A02(521288533);
        super.onDestroyView();
        this.A05 = null;
        C30608EWa c30608EWa = this.A07;
        if (c30608EWa != null) {
            c30608EWa.A04();
        }
        G5V g5v = this.A0C;
        if (g5v != null) {
            ECH.A0k(g5v.A04).A01(g5v.A08);
        }
        C34132G8j c34132G8j = this.A0E;
        if (c34132G8j != null) {
            synchronized (c34132G8j) {
                c4eb = c34132G8j.A00;
                c34132G8j.A00 = null;
            }
            if (c4eb != null) {
                c4eb.DGl();
            }
        }
        C0DX.A08(842620388, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1781987648);
        super.onPause();
        ((C33909Fxy) this.A0U.get()).A00 = false;
        C0DX.A08(1877947776, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        boolean z;
        int iA02 = C0DX.A02(1072028375);
        super.onResume();
        A03(this);
        Context contextRequireContext = requireContext();
        C27740D2b c27740D2b = (C27740D2b) AbstractC272018e.A05(82909);
        C0M4 c0m4 = c27740D2b.A00.A00;
        if (C18N.A0B((InterfaceC90164Io) c0m4.get(), 36604550270557422L) > 0) {
            InterfaceC90164Io interfaceC90164Io = (InterfaceC90164Io) c0m4.get();
            C1DO c1do = C1DO.A0A;
            if (C18N.A0A(c1do, interfaceC90164Io, 36604550270557422L) != 1) {
                z = C18N.A0A(c1do, (InterfaceC90164Io) c0m4.get(), 36604550270557422L) == 2;
            }
            LG4 lg4A01 = L7U.A01(LG4.A0Y, LG4.A0a, LG4.A0b, EnumC44982LFw.A08, C0RG.A0C);
            Map mapA0D = C05A.A0D(C18N.A17("caller_name", null), C18N.A17("entrypoint", AbstractC165597oP.A00(48)));
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            linkedHashMapA10.putAll(mapA0D);
            BitSet bitSetA1D = AbstractC93734aB.A1D(0);
            long jA00 = C27740D2b.A00(c27740D2b);
            if (bitSetA1D.nextClearBit(0) < 0) {
                throw AbstractC165607oQ.A0z();
            }
            LinkedHashMap linkedHashMapA102 = C18N.A10();
            Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC34576Gbn.A00);
            }
            new C48944Ndo(true, AbstractC22351AkC.A00(473), null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, jA00, true).A02(lg4A01, AbstractC40364JBh.A00(contextRequireContext, null, true), null, z);
        }
        C0DX.A08(1795700815, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-248787799);
        super.onStart();
        FTt fTt = this.A0D.A00.A00;
        C18N.A19();
        C1YE c1ye = fTt.A01;
        c1ye.A05("messaging.settings.mesettings.lifecycle.MeSettingsLifecycleInterfaceSpec", "onStart");
        c1ye.A00();
        C0DX.A08(1852194666, iA02);
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.A04 = AbstractC44921yC.A00(view);
        this.A0G.get();
        Context context = getContext();
        C0X0 c0x0 = this.mFragmentManager;
        FbUserSession fbUserSession = this.A02;
        InterfaceC875145m interfaceC875145m = this.A04;
        InterfaceC36308HNj interfaceC36308HNj = this.A0K;
        MigColorScheme migColorSchemeA0V = ECH.A0V(requireContext());
        C30608EWa c30608EWa = new C30608EWa();
        c30608EWa.A09 = C271818c.A00(66068);
        c30608EWa.A08 = C271818c.A00(68049);
        c30608EWa.A0B = (FiB) AbstractC272018e.A05(131734);
        c30608EWa.A0C = (C113345Tk) C272118f.A01(67132);
        c30608EWa.A0W = (Boolean) AbstractC272018e.A05(98344);
        c30608EWa.A0A = C271918d.A00(100689);
        c30608EWa.A05 = C271918d.A00(101356);
        c30608EWa.A02 = C271818c.A00(68496);
        c30608EWa.A0X = null;
        c30608EWa.A03 = C271818c.A00(131187);
        c30608EWa.A06 = C271918d.A00(100085);
        c30608EWa.A0D = new C33907Fxw(c30608EWa);
        c30608EWa.A0S = new C35432Grw(c30608EWa);
        C271918d c271918dA00 = C271918d.A00(101352);
        c30608EWa.A07 = C271918d.A00(101310);
        c30608EWa.A01 = fbUserSession;
        c30608EWa.A00 = context;
        c30608EWa.A0U = migColorSchemeA0V;
        c30608EWa.A04 = AbstractC22352AkD.A0J(context, 98777);
        C33983FzM c33983FzM = (C33983FzM) c271918dA00.get();
        C18Q.A0W(context, fbUserSession, interfaceC36308HNj);
        View viewRequireView = requireView();
        HTL htl = c33983FzM.A00;
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(viewRequireView);
        AbstractC272018e.A0F(htl);
        try {
            C24750yX.A0G(interfaceC875145mA00, 4);
            EWZ ewz = new EWZ();
            ewz.A01 = this;
            ewz.A00 = context;
            ewz.A03 = fbUserSession;
            ewz.A04 = interfaceC875145mA00;
            ewz.A0B = interfaceC36308HNj;
            ewz.A06 = C273518x.A00(131142);
            ewz.A09 = C273318u.A00(768);
            ewz.A08 = C273318u.A00(769);
            ewz.A07 = C273518x.A00(83206);
            ewz.A05 = C273518x.A00(66950);
            C33671FtZ c33671FtZ = (C33671FtZ) C1Y5.A00("com_facebook_messaging_settings_plugins_interfaces_mesettings_profilesubheading_MeSettingsProfileSubheadingInterfaceSpec", "All", new Object[]{context, fbUserSession, interfaceC36308HNj, interfaceC875145mA00, getChildFragmentManager()});
            FTA fta = new FTA();
            fta.A00 = c33671FtZ;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ewz.A0A = fta;
            C34570Gbh c34570Gbh = new C34570Gbh(ewz, 11);
            ewz.A02 = c34570Gbh;
            ewz.A0C = new C34141G8s(ewz);
            ewz.A0E = new C35695Gyt(ewz, 6);
            G5T g5t = c33671FtZ.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = g5t.A05;
            c1ye.A05("messaging.settings.mesettings.profilesubheading.MeSettingsProfileSubheadingInterfaceSpec", "init");
            try {
                if (G5T.A00(g5t)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messenger.neue.settings.namojieditflow.mesettings.profilesubheading.NamojiProfileSubheadingImplementation", "init");
                    try {
                        try {
                            NamojiProfileSubheadingImplementation namojiProfileSubheadingImplementation = g5t.A07;
                            G5O g5o = (G5O) C273418w.A0D(namojiProfileSubheadingImplementation.A04);
                            G5O.A00(g5o);
                            g5o.A01.observeForever(namojiProfileSubheadingImplementation.A02);
                            C18P.A18(c1ye);
                        } catch (Exception e) {
                            throw e;
                        }
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                }
                c1ye.A00();
                if (C18N.A1X(ECF.A0w(68890), 72341525736004598L)) {
                    G5O g5o2 = (G5O) AbstractC272018e.A07(context, 101343);
                    ewz.A0D = g5o2;
                    C24750yX.A0F(g5o2);
                    ((F81) C273418w.A0D(g5o2.A05)).A00(ECr.A00(g5o2, MinidumpReader.MODULE_FULL_SIZE), g5o2.A00);
                    G5O g5o3 = ewz.A0D;
                    C24750yX.A0F(g5o3);
                    G5O.A00(g5o3);
                    g5o3.A01.observeForever(c34570Gbh);
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                c30608EWa.A0T = ewz;
                C33912Fy1 c33912Fy1A00 = C33912Fy1.A00(context, c0x0, getViewLifecycleOwner(), fbUserSession, interfaceC875145m, interfaceC36308HNj, "EphemeralSection");
                c30608EWa.A0I = c33912Fy1A00;
                C33912Fy1 c33912Fy1A002 = C33912Fy1.A00(context, c0x0, getViewLifecycleOwner(), fbUserSession, interfaceC875145m, interfaceC36308HNj, "BumpedAccountsSection");
                c30608EWa.A0G = c33912Fy1A002;
                C33912Fy1 c33912Fy1A003 = C33912Fy1.A00(context, c0x0, getViewLifecycleOwner(), fbUserSession, interfaceC875145m, interfaceC36308HNj, "TopSection");
                c30608EWa.A0R = c33912Fy1A003;
                C33912Fy1 c33912Fy1A004 = C33912Fy1.A00(context, c0x0, getViewLifecycleOwner(), fbUserSession, interfaceC875145m, interfaceC36308HNj, "ForFamiliesSection");
                c30608EWa.A0J = c33912Fy1A004;
                C33912Fy1 c33912Fy1A005 = C33912Fy1.A00(context, c0x0, getViewLifecycleOwner(), fbUserSession, interfaceC875145m, interfaceC36308HNj, "MessengerKidsSection");
                c30608EWa.A0M = c33912Fy1A005;
                C33912Fy1 c33912Fy1A006 = C33912Fy1.A00(context, c0x0, getViewLifecycleOwner(), fbUserSession, interfaceC875145m, interfaceC36308HNj, "BusinessToolsSection");
                c30608EWa.A0H = c33912Fy1A006;
                C33912Fy1 c33912Fy1A007 = C33912Fy1.A00(context, c0x0, getViewLifecycleOwner(), fbUserSession, interfaceC875145m, interfaceC36308HNj, "ProfileSection");
                c30608EWa.A0O = c33912Fy1A007;
                C33912Fy1 c33912Fy1A008 = C33912Fy1.A00(context, c0x0, getViewLifecycleOwner(), fbUserSession, interfaceC875145m, interfaceC36308HNj, "ServicesSection");
                c30608EWa.A0P = c33912Fy1A008;
                C33912Fy1 c33912Fy1A009 = C33912Fy1.A00(context, c0x0, getViewLifecycleOwner(), fbUserSession, interfaceC875145m, interfaceC36308HNj, "PreferenceSection");
                c30608EWa.A0N = c33912Fy1A009;
                C33912Fy1 c33912Fy1A0010 = C33912Fy1.A00(context, c0x0, getViewLifecycleOwner(), fbUserSession, interfaceC875145m, interfaceC36308HNj, "AccountSection");
                c30608EWa.A0E = c33912Fy1A0010;
                C33912Fy1 c33912Fy1A0011 = C33912Fy1.A00(context, c0x0, getViewLifecycleOwner(), fbUserSession, interfaceC875145m, interfaceC36308HNj, "AlsoFromFacebookSection");
                c30608EWa.A0F = c33912Fy1A0011;
                C33912Fy1 c33912Fy1A0012 = C33912Fy1.A00(context, c0x0, getViewLifecycleOwner(), fbUserSession, interfaceC875145m, interfaceC36308HNj, "InternalSection");
                c30608EWa.A0L = c33912Fy1A0012;
                C33912Fy1 c33912Fy1A0013 = C33912Fy1.A00(context, c0x0, getViewLifecycleOwner(), fbUserSession, interfaceC875145m, interfaceC36308HNj, "ForMsplitSettingsSection");
                c30608EWa.A0K = c33912Fy1A0013;
                C33912Fy1 c33912Fy1A0014 = C33912Fy1.A00(context, c0x0, getViewLifecycleOwner(), fbUserSession, interfaceC875145m, interfaceC36308HNj, "SpectraContactSection");
                c30608EWa.A0Q = c33912Fy1A0014;
                ImmutableList immutableListM422of = ImmutableList.m422of(c33912Fy1A00, c33912Fy1A002, c33912Fy1A003, c33912Fy1A004, c33912Fy1A005, c33912Fy1A006, c33912Fy1A007, c33912Fy1A008, c33912Fy1A009, c33912Fy1A0010, c33912Fy1A0011, c33912Fy1A0012, c33912Fy1A0013, c33912Fy1A0014);
                c30608EWa.A0V = immutableListM422of;
                C4GG it = immutableListM422of.iterator();
                while (it.hasNext()) {
                    C33912Fy1 c33912Fy1 = (C33912Fy1) it.next();
                    C84163ve c84163ve = (C84163ve) c30608EWa.A05.get();
                    C24750yX.A0G(c33912Fy1, 0);
                    EWY ewy = new EWY();
                    ewy.A00 = c33912Fy1;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c84163ve.A01(ewy);
                }
                ((C84163ve) c30608EWa.A05.get()).A01(c30608EWa.A0T);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A07 = c30608EWa;
                C4GG it2 = c30608EWa.A0V.iterator();
                while (it2.hasNext()) {
                    ((C33912Fy1) it2.next()).A00.A00.init();
                }
                ((C40461pg) C272118f.A01(65982)).A01(this, this.A0L);
                MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) this.A0P.get();
                FbUserSession fbUserSession2 = this.A02;
                AnonymousClass066.A00(fbUserSession2);
                C24750yX.A0G(fbUserSession2, 0);
                MessagingPerformanceLogger.A0C(fbUserSession2, messagingPerformanceLogger, AbstractC22351AkC.A00(162));
                G5V g5v = this.A0C;
                if (g5v != null) {
                    G5V.A00(g5v);
                    ECH.A0k(g5v.A04).A00(g5v.A08);
                }
                C34132G8j c34132G8j = this.A0E;
                if (c34132G8j != null) {
                    AnonymousClass066.A00(this.A02);
                    c34132G8j.A00(requireContext(), interfaceC36308HNj, (UserKey) this.A0O.get());
                }
            } catch (Throwable th2) {
                c1ye.A00();
                throw th2;
            }
        } catch (Throwable th3) {
            AbstractC272018e.A0D();
            throw th3;
        }
    }
}
