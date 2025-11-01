package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.accessibility.plugins.setting.mesetting.AccessibilitySetting;
import com.facebook.messaging.accounttheme.deeplink.MessengerAccountThemePickerLauncherActivity;
import com.facebook.messaging.accounttheme.plugins.settings.mesetting.BrandedChatThemesSetting;
import com.facebook.messaging.aibot.appsettingsui.MetaAiLookupSettingsActivity;
import com.facebook.messaging.aibot.plugins.settings.mesetting.MetaAiLookupSetting;
import com.facebook.messaging.appupdatesetting.plugins.appupdateitem.appupdatesetting.AppUpdateSetting;
import com.facebook.messaging.avatar.plugins.setting.mesetting.AvatarMidPreferenceSectionSetting;
import com.facebook.messaging.avatar.plugins.setting.preference.AvatarTopPreferencesSectionSetting;
import com.facebook.messaging.bubbles.plugins.core.mesetting.BubblesSetting;
import com.facebook.messaging.business.bizrtc.pagertcsettings.PageAudioAndVideoCallsSettingActivity;
import com.facebook.messaging.business.bizrtc.plugins.settings.mesetting.PageRtcMeSetting;
import com.facebook.messaging.composer.keyboardsettings.MessengerKeyboardPreferenceActivity;
import com.facebook.messaging.composer.plugins.keyboardsettings.keyboardsettingsrow.KeyboardSettingRowImplementation;
import com.facebook.messaging.contacts.plugins.settings.mesetting.ContactsSetting;
import com.facebook.messaging.contacts.settings.mesettings.NeueContactsPreferenceActivity;
import com.facebook.messaging.invites.plugins.mesettings.InviteFriendSetting;
import com.facebook.messaging.mac.plugins.mesettings.messagingaudiencecontrolssettings.MessagingAudienceControlsSettingsImplementation;
import com.facebook.messaging.memories.appsettingsui.MemoriesAppSettingsActivity;
import com.facebook.messaging.memories.plugins.settings.mesetting.MemoriesSetting;
import com.facebook.messaging.messengerprefs.OrcaNotificationPreferenceActivity;
import com.facebook.messaging.notify.plugins.settings.mesetting.NotificationsAndSoundsSetting;
import com.facebook.messaging.photos.setting.PhotosAndMediaPreferenceActivity;
import com.facebook.messaging.privacy.plugins.core.mesetting.PrivacyShortcutsSetting;
import com.facebook.messaging.professionalmode.businesstools.plugins.enablementexperience.mesettings.ProModeBusinessToolsSetting;
import com.facebook.messaging.reels.plugins.settings.mesettings.UnreadReelsSetting;
import com.facebook.messaging.reels.unreadsettings.UnreadReelsSettingsActivity;
import com.facebook.messaging.storagemanagement.plugins.mesettings.StorageManagementSetting;
import com.facebook.messaging.storagemanagement.plugins.mesettings.StorageManagementSettingKillswitch;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.oxygen.preloads.integration.appupdates.orca.AppUpdatePreferenceActivity;
import com.facebook.payments.p2p.messenger.core.prefs.PaymentsPreferenceActivity;
import com.facebook.payments.p2p.messenger.plugins.settings.mesettings.PaymentsMeSetting;
import com.facebook.systrace.Systrace;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.zero.messenger.free.FreeMessengerOptinPreferenceActivity;
import com.facebook.zero.messenger.optin.p120ui.ZeroMessengerOptInPreferenceActivity;
import com.facebook.zero.messenger.plugins.messenger.mesetting.FreeMessengerSetting;
import com.facebook.zero.messenger.semi.activity.SemiFreeMessengerOptinPreferenceActivity;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gec, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34745Gec implements HQR {
    public Context A00;
    public C0X0 A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public InterfaceC875145m A05;
    public AccessibilitySetting A06;
    public BrandedChatThemesSetting A07;
    public MetaAiLookupSetting A08;
    public AvatarMidPreferenceSectionSetting A09;
    public PageRtcMeSetting A0A;
    public KeyboardSettingRowImplementation A0B;
    public ContactsSetting A0C;
    public InviteFriendSetting A0D;
    public MessagingAudienceControlsSettingsImplementation A0E;
    public MemoriesSetting A0F;
    public NotificationsAndSoundsSetting A0G;
    public C1YE A0H;
    public ProModeBusinessToolsSetting A0I;
    public UnreadReelsSetting A0J;
    public InterfaceC36308HNj A0K;
    public PaymentsMeSetting A0L;
    public FreeMessengerSetting A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public Object A0S;
    public Object A0T;
    public Object A0U;
    public Object A0V;
    public Object A0W;
    public Object A0X;
    public Object A0Y;
    public Object A0Z;
    public Object A0a;
    public Object A0b;
    public Object A0c;
    public Object A0d;
    public Object A0e;
    public AppUpdateSetting A0f;
    public AvatarTopPreferencesSectionSetting A0g;
    public PrivacyShortcutsSetting A0h;
    public StorageManagementSetting A0i;
    public Object A0j;
    public Object A0k;
    public Object A0l;
    public Object A0m;

    private boolean A00() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0j == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0H;
            c1ye.A02("messaging.appupdatesetting.appupdateitem.appupdatesetting.AppUpdateSetting");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.appupdatesetting.plugins.appupdateitem.AppupdatesettingAppupdateitemKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC32601FQz.A00;
                        if (i2 != i || (bool = AbstractC32601FQz.A01) == null) {
                            if (AbstractC32601FQz.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.appupdatesetting.appupdateitem.AppupdatesettingAppupdateitemKillSwitch");
                                try {
                                    try {
                                        AbstractC32601FQz.A01 = true;
                                        AbstractC32601FQz.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC32601FQz.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Context context = this.A00;
                        FbUserSession fbUserSession = this.A03;
                        C24750yX.A0H(context, 1, fbUserSession);
                        AppUpdateSetting appUpdateSetting = new AppUpdateSetting();
                        appUpdateSetting.A00 = context;
                        appUpdateSetting.A01 = fbUserSession;
                        appUpdateSetting.A04 = ECF.A0X();
                        appUpdateSetting.A05 = AbstractC165607oQ.A0J();
                        appUpdateSetting.A02 = AbstractC165607oQ.A0O();
                        appUpdateSetting.A03 = C273318u.A00(99786);
                        appUpdateSetting.A07 = C18N.A0g();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0f = appUpdateSetting;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0j = obj;
                } catch (Exception e2) {
                    this.A0j = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0j != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0071 A[Catch: Exception -> 0x0076, all -> 0x007c, TryCatch #0 {Exception -> 0x0076, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:17:0x0036, B:19:0x004c, B:21:0x0073, B:20:0x0071, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:33:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0k == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0H;
            c1ye.A02("messaging.avatar.setting.preference.AvatarTopPreferencesSectionSetting");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.avatar.plugins.setting.AvatarSettingKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33566Frk.A00 != i || (bool = AbstractC33566Frk.A01) == null) ? AbstractC33566Frk.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A03;
                        Context context = this.A00;
                        C24750yX.A0G(fbUserSession, 0);
                        AbstractC272018e.A05(98577);
                        if (GES.A00() == C0RG.A0C) {
                            InterfaceC36308HNj interfaceC36308HNj = this.A0K;
                            C18O.A1L(context, 1, interfaceC36308HNj);
                            AvatarTopPreferencesSectionSetting avatarTopPreferencesSectionSetting = new AvatarTopPreferencesSectionSetting();
                            avatarTopPreferencesSectionSetting.A00 = context;
                            avatarTopPreferencesSectionSetting.A01 = fbUserSession;
                            avatarTopPreferencesSectionSetting.A02 = interfaceC36308HNj;
                            avatarTopPreferencesSectionSetting.A03 = AnonymousClass016.A01(new C22445All(avatarTopPreferencesSectionSetting, 16));
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0g = avatarTopPreferencesSectionSetting;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0k = obj;
                    }
                } catch (Exception e) {
                    this.A0k = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0k != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0078 A[Catch: Exception -> 0x00ee, all -> 0x00f4, TryCatch #0 {Exception -> 0x00ee, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:23:0x0051, B:29:0x007b, B:31:0x008a, B:32:0x00e4, B:28:0x0078, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030, B:21:0x0049, B:18:0x0036, B:20:0x0046, B:36:0x00ea, B:37:0x00ed), top: B:49:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0l == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0H;
            c1ye.A02("messaging.privacy.core.mesetting.PrivacyShortcutsSetting");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.privacy.plugins.core.PrivacyCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC32614FRm.A00;
                        if (i2 != i || (bool = AbstractC32614FRm.A01) == null) {
                            if (AbstractC32614FRm.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.privacy.core.PrivacyCoreKillSwitch");
                                try {
                                    try {
                                        AbstractC32614FRm.A01 = true;
                                        AbstractC32614FRm.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC32614FRm.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Context context = this.A00;
                        FbUserSession fbUserSession = this.A03;
                        C24750yX.A0G(fbUserSession, 1);
                        boolean zA1U = AnonymousClass001.A1U(C272118f.A01(131142));
                        C34331dm c34331dmA0L = ECI.A0L();
                        boolean zA1O = C18P.A1O();
                        if (!c34331dmA0L.A03(fbUserSession, 10) || zA1U || (zA1O && !C18N.A1X(C1CO.A08(), 36325248546658526L))) {
                            obj = C1Y5.A03;
                        } else {
                            InterfaceC875145m interfaceC875145m = this.A05;
                            LifecycleOwner lifecycleOwner = this.A02;
                            InterfaceC36308HNj interfaceC36308HNj = this.A0K;
                            C18Q.A0J(1, context, interfaceC875145m, lifecycleOwner, interfaceC36308HNj);
                            PrivacyShortcutsSetting privacyShortcutsSetting = new PrivacyShortcutsSetting();
                            privacyShortcutsSetting.A00 = context;
                            privacyShortcutsSetting.A03 = interfaceC875145m;
                            privacyShortcutsSetting.A01 = lifecycleOwner;
                            privacyShortcutsSetting.A07 = interfaceC36308HNj;
                            privacyShortcutsSetting.A02 = fbUserSession;
                            Class<?> cls = privacyShortcutsSetting.getClass();
                            Map map = C08O.A03;
                            C24750yX.A0G(cls, 1);
                            AbstractC069208n.A01(cls);
                            privacyShortcutsSetting.A08 = new DRS(privacyShortcutsSetting, 138);
                            C35429Grt c35429Grt = new C35429Grt(privacyShortcutsSetting, 2);
                            privacyShortcutsSetting.A09 = c35429Grt;
                            privacyShortcutsSetting.A0A = AbstractC93724aA.A00(1582);
                            privacyShortcutsSetting.A06 = C124255t9.A00(context, fbUserSession, c35429Grt);
                            privacyShortcutsSetting.A04 = C273318u.A00(82447);
                            privacyShortcutsSetting.A05 = new C27637Cz4(fbUserSession, context);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0h = privacyShortcutsSetting;
                            obj = C1Y5.A02;
                        }
                        this.A0l = obj;
                    }
                } catch (Exception e2) {
                    this.A0l = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0l != C1Y5.A03;
    }

    private boolean A03() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0m == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0H;
            c1ye.A02("messaging.storagemanagement.mesettings.StorageManagementSetting");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.storagemanagement.plugins.mesettings.StorageManagementSettingKillswitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC32627FRz.A00;
                        if (i2 != i || (bool = AbstractC32627FRz.A01) == null) {
                            if (AbstractC32627FRz.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.storagemanagement.mesettings.StorageManagementSettingKillswitch");
                                try {
                                    try {
                                        AbstractC32627FRz.A01 = Boolean.valueOf(StorageManagementSettingKillswitch.A00());
                                        AbstractC32627FRz.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC32627FRz.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A03;
                        InterfaceC36308HNj interfaceC36308HNj = this.A0K;
                        Context context = this.A00;
                        AbstractC93764aE.A0j(1, fbUserSession, interfaceC36308HNj, context);
                        StorageManagementSetting storageManagementSetting = new StorageManagementSetting();
                        storageManagementSetting.A02 = fbUserSession;
                        storageManagementSetting.A04 = interfaceC36308HNj;
                        storageManagementSetting.A00 = context;
                        storageManagementSetting.A03 = C273518x.A00(67915);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0i = storageManagementSetting;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0m = obj;
                } catch (Exception e2) {
                    this.A0m = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0m != C1Y5.A03;
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x01f4, code lost:
    
        if (((p000X.C27798D4t) p000X.C273418w.A0D(r7.A04)).A01(((com.facebook.auth.usersession.manager.FbUserSessionImpl) r6).A00) == false) goto L83;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:853:0x1045 A[Catch: Exception -> 0x1056, all -> 0x105c, TRY_ENTER, TryCatch #55 {Exception -> 0x1056, blocks: (B:831:0x0fde, B:833:0x0fe2, B:835:0x0fe8, B:849:0x101d, B:851:0x1032, B:854:0x1048, B:855:0x104c, B:853:0x1045, B:836:0x0fed, B:838:0x0ff3, B:840:0x0ff7, B:841:0x0ffc, B:847:0x1015, B:844:0x1002, B:846:0x1012, B:859:0x1052, B:860:0x1055), top: B:930:0x0fde, outer: #30 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0216  */
    /* JADX WARN: Type inference failed for: r1v133, types: [X.1dm] */
    /* JADX WARN: Type inference failed for: r1v60, types: [X.1dm] */
    /* JADX WARN: Type inference failed for: r8v101 */
    /* JADX WARN: Type inference failed for: r8v106 */
    /* JADX WARN: Type inference failed for: r8v126 */
    /* JADX WARN: Type inference failed for: r8v127 */
    /* JADX WARN: Type inference failed for: r8v128 */
    /* JADX WARN: Type inference failed for: r8v135 */
    /* JADX WARN: Type inference failed for: r8v136 */
    /* JADX WARN: Type inference failed for: r8v137 */
    /* JADX WARN: Type inference failed for: r8v146 */
    /* JADX WARN: Type inference failed for: r8v147 */
    /* JADX WARN: Type inference failed for: r8v148 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v26, types: [X.4A5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v27, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v34, types: [X.4Io, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v35, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v41, types: [com.facebook.auth.usersession.FbUserSession, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v47, types: [X.1DO] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v51, types: [com.facebook.auth.usersession.FbUserSession, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v53 */
    /* JADX WARN: Type inference failed for: r8v59 */
    /* JADX WARN: Type inference failed for: r8v63 */
    /* JADX WARN: Type inference failed for: r8v64 */
    /* JADX WARN: Type inference failed for: r8v65 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v70, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v71, types: [int] */
    /* JADX WARN: Type inference failed for: r8v74, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v79 */
    /* JADX WARN: Type inference failed for: r8v93 */
    /* JADX WARN: Type inference failed for: r8v94 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v103 */
    /* JADX WARN: Type inference failed for: r9v116 */
    /* JADX WARN: Type inference failed for: r9v117 */
    /* JADX WARN: Type inference failed for: r9v118 */
    /* JADX WARN: Type inference failed for: r9v123 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v26, types: [X.4Io, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v36, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v37, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference failed for: r9v45 */
    /* JADX WARN: Type inference failed for: r9v46 */
    /* JADX WARN: Type inference failed for: r9v48, types: [com.facebook.auth.usersession.FbUserSession, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v53 */
    /* JADX WARN: Type inference failed for: r9v54 */
    /* JADX WARN: Type inference failed for: r9v56, types: [X.4Io, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v62, types: [int] */
    /* JADX WARN: Type inference failed for: r9v64 */
    /* JADX WARN: Type inference failed for: r9v66, types: [X.4A5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v68, types: [X.4A5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v79 */
    /* JADX WARN: Type inference failed for: r9v80 */
    /* JADX WARN: Type inference failed for: r9v81 */
    /* JADX WARN: Type inference failed for: r9v90 */
    /* JADX WARN: Type inference failed for: r9v91 */
    /* JADX WARN: Type inference failed for: r9v92 */
    @Override // p000X.HQR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public GLA ALq(MigColorScheme migColorScheme, String str) {
        long j;
        boolean zA0F;
        int i;
        GLA glaA0S;
        long j2;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        boolean z;
        boolean zBooleanValue2;
        Boolean bool2;
        Object obj2;
        Boolean boolBZU2;
        boolean zBooleanValue3;
        Boolean bool3;
        Object obj3;
        Boolean boolBZU3;
        boolean zBooleanValue4;
        Boolean bool4;
        ?? A03;
        Object obj4;
        C1YE c1ye;
        Boolean boolBZU4;
        boolean zBooleanValue5;
        Boolean bool5;
        ?? A08;
        Object obj5;
        C1YE c1ye2;
        Boolean boolBZU5;
        boolean zBooleanValue6;
        Boolean bool6;
        ?? r8;
        Object obj6;
        C1YE c1ye3;
        Boolean boolBZU6;
        boolean zBooleanValue7;
        Boolean bool7;
        ?? A082;
        Object obj7;
        C1YE c1ye4;
        Boolean boolBZU7;
        boolean zA00;
        Boolean bool8;
        Object obj8;
        Boolean boolBZU8;
        boolean zBooleanValue8;
        Boolean bool9;
        C1YE c1ye5;
        Object obj9;
        C1YE c1ye6;
        Boolean boolBZU9;
        UBW c35580Guh;
        boolean zBooleanValue9;
        Object obj10;
        C1YE c1ye7;
        Boolean boolBZU10;
        boolean zBooleanValue10;
        Boolean bool10;
        Object obj11;
        Boolean boolBZU11;
        boolean zBooleanValue11;
        Boolean bool11;
        Object obj12;
        Boolean boolBZU12;
        boolean zBooleanValue12;
        Boolean bool12;
        ?? r9;
        Object obj13;
        C1YE c1ye8;
        Boolean boolBZU13;
        boolean zA002;
        Boolean bool13;
        Object obj14;
        Boolean boolBZU14;
        boolean zBooleanValue13;
        Boolean bool14;
        ?? A083;
        Object obj15;
        C1YE c1ye9;
        Boolean boolBZU15;
        C1YE c1ye10;
        boolean zBooleanValue14;
        Boolean bool15;
        C1YE c1ye11;
        Object obj16;
        C1YE c1ye12;
        Boolean boolBZU16;
        InterfaceC162277iT interfaceC162277iTA01;
        C1YE c1ye13;
        ?? A032;
        boolean zBooleanValue15;
        Boolean bool16;
        Object obj17;
        Boolean boolBZU17;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye14 = this.A0H;
        String strA1F = ECF.A1F(c1ye14);
        try {
            try {
                try {
                    if (str.equals("InviteFriend")) {
                        if (this.A0W == null) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye13 = this.A0H;
                            c1ye13.A02("messaging.invites.mesettings.InviteFriendSetting");
                            try {
                                try {
                                    C4H2 c4h2 = this.A04;
                                    if (c4h2 == null || (boolBZU17 = c4h2.BZU("com.facebook.messaging.invites.plugins.InvitesKillSwitch")) == null) {
                                        A032 = C1Y5.A00;
                                        int i2 = FRS.A00;
                                        if (i2 != A032 || (bool16 = FRS.A01) == null) {
                                            if (FRS.A01 == null || i2 != A032) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye13.A03("messaging.invites.InvitesKillSwitch");
                                                try {
                                                    try {
                                                        FRS.A01 = true;
                                                        FRS.A00 = A032;
                                                    } catch (Exception e) {
                                                        throw e;
                                                    }
                                                } finally {
                                                }
                                            }
                                            zBooleanValue15 = FRS.A01.booleanValue();
                                        } else {
                                            zBooleanValue15 = bool16.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue15 = boolBZU17.booleanValue();
                                    }
                                    if (zBooleanValue15) {
                                        FbUserSession fbUserSession = this.A03;
                                        ?? A05 = C1CO.A05(fbUserSession);
                                        boolean zA1X = C18N.A1X(A05, 72342470628746032L);
                                        C1YE c1ye15 = A05;
                                        if (!zA1X) {
                                            A032 = C1CO.A03();
                                            boolean zA1X2 = C18N.A1X(A032, 72342470628811569L);
                                            c1ye15 = A032;
                                            if (zA1X2) {
                                            }
                                            this.A0W = obj17;
                                            C18P.A17(c1ye13);
                                        }
                                        Context context = this.A00;
                                        C24750yX.A0G(context, 1);
                                        InviteFriendSetting inviteFriendSetting = new InviteFriendSetting();
                                        inviteFriendSetting.A00 = context;
                                        inviteFriendSetting.A01 = fbUserSession;
                                        inviteFriendSetting.A02 = C273318u.A00(100085);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        this.A0D = inviteFriendSetting;
                                        obj17 = C1Y5.A02;
                                        c1ye10 = c1ye15;
                                        this.A0W = obj17;
                                        C18P.A17(c1ye13);
                                    }
                                    obj17 = C1Y5.A03;
                                    c1ye10 = A032;
                                    this.A0W = obj17;
                                    C18P.A17(c1ye13);
                                } catch (Exception e2) {
                                    this.A0W = C1Y5.A03;
                                    throw e2;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye13.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        if (this.A0W != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye14.A04("messaging.invites.mesettings.InviteFriendSetting", strA1F);
                            InviteFriendSetting inviteFriendSetting2 = this.A0D;
                            GRY gryA00 = GRY.A00();
                            GRY.A01(inviteFriendSetting2.A00, gryA00, 2132024419);
                            gryA00.A00 = EnumC34131dQ.A3i;
                            glaA0S = GLA.A00(gryA00, new DRS(inviteFriendSetting2, 113));
                            j2 = c1ye14.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return glaA0S;
                    }
                    if (str.equals("AvatarSettingPreferences") && A01()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye14.A04("messaging.avatar.setting.preference.AvatarTopPreferencesSectionSetting", strA1F);
                        AvatarTopPreferencesSectionSetting avatarTopPreferencesSectionSetting = this.A0g;
                        glaA0S = ((C27560CxZ) avatarTopPreferencesSectionSetting.A03.getValue()).A01(avatarTopPreferencesSectionSetting.A00);
                        j2 = c1ye14.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else {
                        if (!str.equals("PrivacyShortcutsSetting") || !A02()) {
                            C1YE c1ye16 = c1ye13;
                            C1YE c1ye17 = c1ye10;
                            if (str.equals("AccessibilitySetting")) {
                                C1YE c1ye18 = c1ye13;
                                C1YE c1ye19 = c1ye10;
                                if (this.A0N == null) {
                                    try {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye10 = this.A0H;
                                        c1ye10.A02("messaging.accessibility.setting.mesetting.AccessibilitySetting");
                                        try {
                                            C4H2 c4h22 = this.A04;
                                            if (c4h22 == null || (boolBZU16 = c4h22.BZU("com.facebook.messaging.accessibility.plugins.setting.AccessibilitySettingKillSwitch")) == null) {
                                                int i3 = C1Y5.A00;
                                                ?? r82 = AbstractC32595FQt.A00;
                                                if (r82 != i3 || (bool15 = AbstractC32595FQt.A01) == null) {
                                                    if (AbstractC32595FQt.A01 == null || r82 != i3) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye10.A03("messaging.accessibility.setting.AccessibilitySettingKillSwitch");
                                                        try {
                                                            try {
                                                                AbstractC32595FQt.A01 = true;
                                                                AbstractC32595FQt.A00 = i3;
                                                            } finally {
                                                            }
                                                        } catch (Exception e3) {
                                                            throw e3;
                                                        }
                                                    }
                                                    zBooleanValue14 = AbstractC32595FQt.A01.booleanValue();
                                                    c1ye11 = r82;
                                                } else {
                                                    zBooleanValue14 = bool15.booleanValue();
                                                    c1ye11 = r82;
                                                }
                                            } else {
                                                zBooleanValue14 = boolBZU16.booleanValue();
                                                c1ye11 = "com.facebook.messaging.accessibility.plugins.setting.AccessibilitySettingKillSwitch";
                                            }
                                            if (zBooleanValue14) {
                                                ?? r83 = this.A00;
                                                FbUserSession fbUserSession2 = this.A03;
                                                C24750yX.A0H(r83, 1, fbUserSession2);
                                                AccessibilitySetting accessibilitySetting = new AccessibilitySetting();
                                                accessibilitySetting.A00 = r83;
                                                accessibilitySetting.A01 = fbUserSession2;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                this.A06 = accessibilitySetting;
                                                obj16 = C1Y5.A02;
                                                c1ye12 = r83;
                                            } else {
                                                obj16 = C1Y5.A03;
                                                c1ye12 = c1ye11;
                                            }
                                            this.A0N = obj16;
                                            C18P.A17(c1ye10);
                                            c1ye18 = c1ye12;
                                            c1ye19 = c1ye10;
                                        } catch (Exception e4) {
                                            this.A0N = C1Y5.A03;
                                            throw e4;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j = c1ye10.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                }
                                c1ye16 = c1ye18;
                                c1ye17 = c1ye19;
                                if (this.A0N != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye14.A04("messaging.accessibility.setting.mesetting.AccessibilitySetting", strA1F);
                                    AccessibilitySetting accessibilitySetting2 = this.A06;
                                    GRY gryA002 = GRY.A00();
                                    GRY.A01(accessibilitySetting2.A00, gryA002, 2132017791);
                                    gryA002.A00 = EnumC34131dQ.A01;
                                    glaA0S = GLA.A00(gryA002, new Gv3(FbInjector.A00(), accessibilitySetting2.A01, C273318u.A00(100085), 0));
                                    j2 = c1ye14.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                            }
                            C1YE c1ye20 = c1ye16;
                            C1YE c1ye21 = c1ye17;
                            if (str.equals("Keyboard")) {
                                C1YE c1ye22 = c1ye16;
                                C1YE c1ye23 = c1ye17;
                                if (this.A0U == null) {
                                    try {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye16 = this.A0H;
                                        c1ye16.A02("messaging.composer.keyboardsettings.keyboardsettingsrow.KeyboardSettingRowImplementation");
                                        try {
                                            C4H2 c4h23 = this.A04;
                                            if (c4h23 == null || (boolBZU15 = c4h23.BZU("com.facebook.messaging.composer.plugins.keyboardsettings.ComposerKeyboardsettingsKillSwitch")) == null) {
                                                int i4 = C1Y5.A00;
                                                int i5 = FRG.A00;
                                                if (i5 != i4 || (bool14 = FRG.A01) == null) {
                                                    if (FRG.A01 == null || i5 != i4) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye16.A03("messaging.composer.keyboardsettings.ComposerKeyboardsettingsKillSwitch");
                                                        try {
                                                            try {
                                                                FRG.A01 = true;
                                                                FRG.A00 = i4;
                                                            } finally {
                                                            }
                                                        } catch (Exception e5) {
                                                            throw e5;
                                                        }
                                                    }
                                                    zBooleanValue13 = FRG.A01.booleanValue();
                                                    A083 = i5;
                                                } else {
                                                    zBooleanValue13 = bool14.booleanValue();
                                                    A083 = i5;
                                                }
                                            } else {
                                                zBooleanValue13 = boolBZU15.booleanValue();
                                                A083 = "com.facebook.messaging.composer.plugins.keyboardsettings.ComposerKeyboardsettingsKillSwitch";
                                            }
                                            if (zBooleanValue13) {
                                                Context context2 = this.A00;
                                                FbUserSession fbUserSession3 = this.A03;
                                                C24750yX.A0G(fbUserSession3, 1);
                                                AbstractC272018e.A05(68497);
                                                A083 = C1CO.A08();
                                                if (C18N.A1X(A083, 36321816867784876L)) {
                                                    C24750yX.A0G(context2, 2);
                                                    KeyboardSettingRowImplementation keyboardSettingRowImplementation = new KeyboardSettingRowImplementation();
                                                    keyboardSettingRowImplementation.A01 = fbUserSession3;
                                                    keyboardSettingRowImplementation.A00 = context2;
                                                    keyboardSettingRowImplementation.A02 = C273318u.A00(99786);
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    this.A0B = keyboardSettingRowImplementation;
                                                    obj15 = C1Y5.A02;
                                                    c1ye9 = A083;
                                                }
                                                this.A0U = obj15;
                                                C18P.A17(c1ye16);
                                                c1ye22 = c1ye16;
                                                c1ye23 = c1ye9;
                                            }
                                            obj15 = C1Y5.A03;
                                            c1ye9 = A083;
                                            this.A0U = obj15;
                                            C18P.A17(c1ye16);
                                            c1ye22 = c1ye16;
                                            c1ye23 = c1ye9;
                                        } catch (Exception e6) {
                                            this.A0U = C1Y5.A03;
                                            throw e6;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        j = c1ye16.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                }
                                c1ye20 = c1ye22;
                                c1ye21 = c1ye23;
                                if (this.A0U != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye14.A04("messaging.composer.keyboardsettings.keyboardsettingsrow.KeyboardSettingRowImplementation", strA1F);
                                    KeyboardSettingRowImplementation keyboardSettingRowImplementation2 = this.A0B;
                                    C273418w.A0G(keyboardSettingRowImplementation2.A02);
                                    Context context3 = keyboardSettingRowImplementation2.A00;
                                    glaA0S = ECH.A0S(context3, EnumC34131dQ.A4Z, C18N.A0t(context3, 2132024569), MessengerKeyboardPreferenceActivity.class);
                                    j2 = c1ye14.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                            }
                            C1YE c1ye24 = c1ye20;
                            C1YE c1ye25 = c1ye21;
                            if (str.equals("AvatarSetting")) {
                                ?? r84 = 1;
                                ?? r85 = 1;
                                C1YE c1ye26 = c1ye21;
                                if (this.A0Q == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye27 = this.A0H;
                                    c1ye27.A02("messaging.avatar.setting.mesetting.AvatarMidPreferenceSectionSetting");
                                    try {
                                        try {
                                            C4H2 c4h24 = this.A04;
                                            if (c4h24 == null || (boolBZU14 = c4h24.BZU("com.facebook.messaging.avatar.plugins.setting.AvatarSettingKillSwitch")) == null) {
                                                int i6 = C1Y5.A00;
                                                zA002 = (AbstractC33566Frk.A00 != i6 || (bool13 = AbstractC33566Frk.A01) == null) ? AbstractC33566Frk.A00(c1ye27, atomicIntegerA15, i6) : bool13.booleanValue();
                                            } else {
                                                zA002 = boolBZU14.booleanValue();
                                            }
                                            if (zA002) {
                                                Context context4 = this.A00;
                                                FbUserSession fbUserSession4 = this.A03;
                                                C24750yX.A0G(fbUserSession4, 1);
                                                AbstractC272018e.A05(98577);
                                                if (GES.A00() == C0RG.A00) {
                                                    InterfaceC36308HNj interfaceC36308HNj = this.A0K;
                                                    C18O.A1L(context4, 1, interfaceC36308HNj);
                                                    AvatarMidPreferenceSectionSetting avatarMidPreferenceSectionSetting = new AvatarMidPreferenceSectionSetting();
                                                    avatarMidPreferenceSectionSetting.A00 = context4;
                                                    avatarMidPreferenceSectionSetting.A01 = fbUserSession4;
                                                    avatarMidPreferenceSectionSetting.A02 = interfaceC36308HNj;
                                                    avatarMidPreferenceSectionSetting.A03 = AnonymousClass016.A01(new C22445All(avatarMidPreferenceSectionSetting, 15));
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    this.A09 = avatarMidPreferenceSectionSetting;
                                                    obj14 = C1Y5.A02;
                                                    r85 = avatarMidPreferenceSectionSetting;
                                                }
                                                this.A0Q = obj14;
                                                C18P.A17(c1ye27);
                                                r84 = r85;
                                                c1ye26 = c1ye27;
                                            }
                                            obj14 = C1Y5.A03;
                                            this.A0Q = obj14;
                                            C18P.A17(c1ye27);
                                            r84 = r85;
                                            c1ye26 = c1ye27;
                                        } catch (Exception e7) {
                                            this.A0Q = C1Y5.A03;
                                            throw e7;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        j = c1ye27.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                }
                                c1ye24 = r84;
                                c1ye25 = c1ye26;
                                if (this.A0Q != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye14.A04("messaging.avatar.setting.mesetting.AvatarMidPreferenceSectionSetting", strA1F);
                                    AvatarMidPreferenceSectionSetting avatarMidPreferenceSectionSetting2 = this.A09;
                                    glaA0S = ((C27560CxZ) avatarMidPreferenceSectionSetting2.A03.getValue()).A01(avatarMidPreferenceSectionSetting2.A00);
                                    j2 = c1ye14.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                            }
                            C1YE c1ye28 = c1ye24;
                            C1YE c1ye29 = c1ye25;
                            if (str.equals("NotificationsAndSoundsSetting")) {
                                C1YE c1ye30 = c1ye24;
                                C1YE c1ye31 = c1ye25;
                                if (this.A0Z == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye32 = this.A0H;
                                    c1ye32.A02("messaging.notify.settings.mesetting.NotificationsAndSoundsSetting");
                                    try {
                                        try {
                                            C4H2 c4h25 = this.A04;
                                            if (c4h25 == null || (boolBZU13 = c4h25.BZU("com.facebook.messaging.notify.plugins.settings.NotifySettingsKillSwitch")) == null) {
                                                int i7 = C1Y5.A00;
                                                int i8 = AbstractC32609FRh.A00;
                                                if (i8 != i7 || (bool12 = AbstractC32609FRh.A01) == null) {
                                                    if (AbstractC32609FRh.A01 == null || i8 != i7) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye32.A03("messaging.notify.settings.NotifySettingsKillSwitch");
                                                        try {
                                                            try {
                                                                AbstractC32609FRh.A01 = true;
                                                                AbstractC32609FRh.A00 = i7;
                                                            } finally {
                                                            }
                                                        } catch (Exception e8) {
                                                            throw e8;
                                                        }
                                                    }
                                                    zBooleanValue12 = AbstractC32609FRh.A01.booleanValue();
                                                    r9 = i7;
                                                } else {
                                                    zBooleanValue12 = bool12.booleanValue();
                                                    r9 = i7;
                                                }
                                            } else {
                                                zBooleanValue12 = boolBZU13.booleanValue();
                                                r9 = c1ye25;
                                            }
                                            if (zBooleanValue12) {
                                                r9 = this.A03;
                                                if (ECJ.A0F(r9).A03(r9, 8)) {
                                                    Context context5 = this.A00;
                                                    C24750yX.A0G(context5, 1);
                                                    NotificationsAndSoundsSetting notificationsAndSoundsSetting = new NotificationsAndSoundsSetting();
                                                    notificationsAndSoundsSetting.A00 = context5;
                                                    notificationsAndSoundsSetting.A01 = r9;
                                                    notificationsAndSoundsSetting.A03 = C273318u.A00(101368);
                                                    notificationsAndSoundsSetting.A02 = C273518x.A00(101358);
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    this.A0G = notificationsAndSoundsSetting;
                                                    obj13 = C1Y5.A02;
                                                    c1ye8 = r9;
                                                }
                                                this.A0Z = obj13;
                                                C18P.A17(c1ye32);
                                                c1ye30 = c1ye32;
                                                c1ye31 = c1ye8;
                                            }
                                            obj13 = C1Y5.A03;
                                            c1ye8 = r9;
                                            this.A0Z = obj13;
                                            C18P.A17(c1ye32);
                                            c1ye30 = c1ye32;
                                            c1ye31 = c1ye8;
                                        } catch (Exception e9) {
                                            this.A0Z = C1Y5.A03;
                                            throw e9;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        j = c1ye32.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                }
                                c1ye28 = c1ye30;
                                c1ye29 = c1ye31;
                                if (this.A0Z != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye14.A04("messaging.notify.settings.mesetting.NotificationsAndSoundsSetting", strA1F);
                                    NotificationsAndSoundsSetting notificationsAndSoundsSetting2 = this.A0G;
                                    C24750yX.A0G(migColorScheme, 0);
                                    AbstractC272018e.A05(99786);
                                    Context context6 = notificationsAndSoundsSetting2.A00;
                                    C40331pT c40331pT = (C40331pT) C273318u.A05(context6, 67053);
                                    GRY gry = new GRY(GPK.A00(C18N.A0E(context6, OrcaNotificationPreferenceActivity.class), EnumC34131dQ.A14, Gv5.A03(notificationsAndSoundsSetting2, 66), C18N.A0t(context6, 2132030735)));
                                    if (!c40331pT.A03() && !((C126505xV) C273418w.A0D(notificationsAndSoundsSetting2.A02)).A01(context6, notificationsAndSoundsSetting2.A01, null)) {
                                        gry.A03 = AbstractC157487a7.A00(null, migColorScheme, "", null, "!");
                                    }
                                    glaA0S = new GLA(gry);
                                    j2 = c1ye14.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                            }
                            ?? r86 = c1ye28;
                            C1YE c1ye33 = c1ye29;
                            if (str.equals("MessagingAudienceControls")) {
                                r86 = 1;
                                C1YE c1ye34 = c1ye29;
                                if (this.A0X == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye35 = this.A0H;
                                    c1ye35.A02("messaging.mac.mesettings.messagingaudiencecontrolssettings.MessagingAudienceControlsSettingsImplementation");
                                    try {
                                        try {
                                            C4H2 c4h26 = this.A04;
                                            if (c4h26 == null || (boolBZU12 = c4h26.BZU("com.facebook.messaging.mac.plugins.mesettings.MacMesettingsKillSwitch")) == null) {
                                                int i9 = C1Y5.A00;
                                                int i10 = FRT.A00;
                                                if (i10 != i9 || (bool11 = FRT.A01) == null) {
                                                    if (FRT.A01 == null || i10 != i9) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye35.A03("messaging.mac.mesettings.MacMesettingsKillSwitch");
                                                        try {
                                                            try {
                                                                FRT.A01 = true;
                                                                FRT.A00 = i9;
                                                            } catch (Exception e10) {
                                                                throw e10;
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                    zBooleanValue11 = FRT.A01.booleanValue();
                                                } else {
                                                    zBooleanValue11 = bool11.booleanValue();
                                                }
                                            } else {
                                                zBooleanValue11 = boolBZU12.booleanValue();
                                            }
                                            if (zBooleanValue11) {
                                                C24750yX.A0G(this.A03, 0);
                                                if (C18P.A1O() && C18N.A1X(C1CO.A08(), 36326622936521909L)) {
                                                    Context context7 = this.A00;
                                                    C24750yX.A0G(context7, 1);
                                                    MessagingAudienceControlsSettingsImplementation messagingAudienceControlsSettingsImplementation = new MessagingAudienceControlsSettingsImplementation();
                                                    messagingAudienceControlsSettingsImplementation.A00 = context7;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    this.A0E = messagingAudienceControlsSettingsImplementation;
                                                    obj12 = C1Y5.A02;
                                                }
                                                this.A0X = obj12;
                                                C18P.A17(c1ye35);
                                                c1ye34 = c1ye35;
                                            }
                                            obj12 = C1Y5.A03;
                                            this.A0X = obj12;
                                            C18P.A17(c1ye35);
                                            c1ye34 = c1ye35;
                                        } catch (Exception e11) {
                                            this.A0X = C1Y5.A03;
                                            throw e11;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        j = c1ye35.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                }
                                c1ye33 = c1ye34;
                                if (this.A0X != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye14.A04("messaging.mac.mesettings.messagingaudiencecontrolssettings.MessagingAudienceControlsSettingsImplementation", strA1F);
                                    MessagingAudienceControlsSettingsImplementation messagingAudienceControlsSettingsImplementation2 = this.A0E;
                                    GRY gryA003 = GRY.A00();
                                    GRY.A01(messagingAudienceControlsSettingsImplementation2.A00, gryA003, 2132024979);
                                    gryA003.A00 = EnumC34131dQ.A47;
                                    glaA0S = GLA.A00(gryA003, new AEJ(messagingAudienceControlsSettingsImplementation2, 1));
                                    j2 = c1ye14.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                            }
                            C1YE c1ye36 = r86;
                            ?? r92 = c1ye33;
                            if (str.equals("BrandedChatThemes")) {
                                r92 = 1;
                                C1YE c1ye37 = r86;
                                if (this.A0O == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye38 = this.A0H;
                                    c1ye38.A02("messaging.accounttheme.settings.mesetting.BrandedChatThemesSetting");
                                    try {
                                        try {
                                            C4H2 c4h27 = this.A04;
                                            if (c4h27 == null || (boolBZU11 = c4h27.BZU("com.facebook.messaging.accounttheme.plugins.settings.AccountthemeSettingsKillSwitch")) == null) {
                                                int i11 = C1Y5.A00;
                                                int i12 = AbstractC32597FQv.A00;
                                                if (i12 != i11 || (bool10 = AbstractC32597FQv.A01) == null) {
                                                    if (AbstractC32597FQv.A01 == null || i12 != i11) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye38.A03("messaging.accounttheme.settings.AccountthemeSettingsKillSwitch");
                                                        try {
                                                            try {
                                                                AbstractC32597FQv.A01 = true;
                                                                AbstractC32597FQv.A00 = i11;
                                                            } catch (Exception e12) {
                                                                throw e12;
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                    zBooleanValue10 = AbstractC32597FQv.A01.booleanValue();
                                                } else {
                                                    zBooleanValue10 = bool10.booleanValue();
                                                }
                                            } else {
                                                zBooleanValue10 = boolBZU11.booleanValue();
                                            }
                                            if (zBooleanValue10) {
                                                FbUserSession fbUserSession5 = this.A03;
                                                C24750yX.A0G(fbUserSession5, 0);
                                                AbstractC272018e.A05(82592);
                                                if (C18N.A1X(C1CO.A08(), 36319793939758763L)) {
                                                    AbstractC272018e.A05(69529);
                                                    Map mapA0x = C18O.A0x("is_bloks", ConstantsKt.CAMERA_ID_FRONT);
                                                    String strA00 = C18M.A00(218);
                                                    D0J.A00(fbUserSession5, strA00, "impression", "button", strA00, mapA0x);
                                                    Context context8 = this.A00;
                                                    C24750yX.A0G(context8, 1);
                                                    BrandedChatThemesSetting brandedChatThemesSetting = new BrandedChatThemesSetting();
                                                    brandedChatThemesSetting.A00 = context8;
                                                    brandedChatThemesSetting.A01 = fbUserSession5;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    this.A07 = brandedChatThemesSetting;
                                                    obj11 = C1Y5.A02;
                                                }
                                                this.A0O = obj11;
                                                C18P.A17(c1ye38);
                                                c1ye37 = c1ye38;
                                            }
                                            obj11 = C1Y5.A03;
                                            this.A0O = obj11;
                                            C18P.A17(c1ye38);
                                            c1ye37 = c1ye38;
                                        } catch (Exception e13) {
                                            this.A0O = C1Y5.A03;
                                            throw e13;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        j = c1ye38.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                }
                                c1ye36 = c1ye37;
                                if (this.A0O != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye14.A04("messaging.accounttheme.settings.mesetting.BrandedChatThemesSetting", strA1F);
                                    BrandedChatThemesSetting brandedChatThemesSetting2 = this.A07;
                                    AbstractC272018e.A05(99786);
                                    C273418w c273418wA00 = C273318u.A00(69529);
                                    Context context9 = brandedChatThemesSetting2.A00;
                                    String strA0t = C18N.A0t(context9, 2132019391);
                                    EnumC34131dQ enumC34131dQ = EnumC34131dQ.A5Q;
                                    Intent intentA0E = C18N.A0E(context9, MessengerAccountThemePickerLauncherActivity.class);
                                    intentA0E.putExtra(AbstractC22351AkC.A00(58), "MSGR_SETTINGS");
                                    glaA0S = GPK.A00(intentA0E, enumC34131dQ, new Gv2(c273418wA00, brandedChatThemesSetting2, 4), strA0t);
                                    j2 = c1ye14.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                            }
                            ?? r87 = c1ye36;
                            C1YE c1ye39 = r92;
                            if (str.equals("ChatHeadMeSetting")) {
                                r87 = 1;
                                C1YE c1ye40 = r92;
                                if (this.A0T == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye41 = this.A0H;
                                    String strA002 = C18M.A00(165);
                                    c1ye41.A02("messaging.chatheads.core.mesetting.ChatHeadsMeSetting");
                                    try {
                                        try {
                                            C4H2 c4h28 = this.A04;
                                            if (c4h28 == null || (boolBZU10 = c4h28.BZU(strA002)) == null) {
                                                int i13 = C1Y5.A00;
                                                Boolean boolA00 = AbstractC48172Ag.A00(i13);
                                                zBooleanValue9 = boolA00 != null ? boolA00.booleanValue() : AbstractC48172Ag.A01(c1ye41, atomicIntegerA15, i13);
                                            } else {
                                                zBooleanValue9 = boolBZU10.booleanValue();
                                            }
                                            if (zBooleanValue9) {
                                                r92 = this.A00;
                                                AbstractC93754aD.A1N(r92, this.A03, 1);
                                                boolean zA1U = AnonymousClass001.A1U(AbstractC272018e.A07(r92, 66210));
                                                C271918d c271918dA0J = AbstractC22352AkD.A0J(r92, 67037);
                                                if (zA1U && !((C48202Ak) c271918dA0J.get()).A01()) {
                                                    boolean zAc7 = C18P.A0W().Ac7(C24N.A09, true);
                                                    boolean z2 = zAc7;
                                                    if (!ECI.A1W()) {
                                                        z2 = false;
                                                    }
                                                    boolean zA1W = ECI.A1W();
                                                    C272118f.A01(131976);
                                                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                    ECI.A1U("ch_toggle_on", jSONObjectA15, z2);
                                                    ECI.A1U("ch_feature_enabled", jSONObjectA15, zAc7);
                                                    ECI.A1U("overlay_permission_granted", jSONObjectA15, zA1W);
                                                    TTn.A02("settings_impression", "navigation", jSONObjectA15);
                                                    obj10 = C1Y5.A02;
                                                    c1ye7 = "navigation";
                                                }
                                                this.A0T = obj10;
                                                C18P.A17(c1ye41);
                                                c1ye40 = c1ye7;
                                            }
                                            obj10 = C1Y5.A03;
                                            c1ye7 = r92;
                                            this.A0T = obj10;
                                            C18P.A17(c1ye41);
                                            c1ye40 = c1ye7;
                                        } catch (Exception e14) {
                                            this.A0T = C1Y5.A03;
                                            throw e14;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        j = c1ye41.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                }
                                c1ye39 = c1ye40;
                                if (this.A0T != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye14.A04("messaging.chatheads.core.mesetting.ChatHeadsMeSetting", strA1F);
                                    try {
                                        try {
                                            Context context10 = this.A00;
                                            InterfaceC36308HNj interfaceC36308HNj2 = this.A0K;
                                            C0X0 c0x0 = this.A01;
                                            FbUserSession fbUserSession6 = this.A03;
                                            C24750yX.A0G(context10, 0);
                                            AbstractC93764aE.A0j(1, interfaceC36308HNj2, c0x0, fbUserSession6);
                                            boolean zAc72 = C18P.A0W().Ac7(C24N.A09, true);
                                            boolean z3 = zAc72;
                                            if (!ECI.A1W()) {
                                                z3 = false;
                                            }
                                            GRY gryA004 = GRY.A00();
                                            GRY.A01(context10, gryA004, 2132030794);
                                            gryA004.A00 = EnumC34131dQ.A1j;
                                            gryA004.A06 = context10.getString(z3 ? 2132030793 : 2132030792);
                                            if (ECI.A1W()) {
                                                gryA004.A05 = Boolean.valueOf(z3);
                                                c35580Guh = new C35585Gum(0, context10, fbUserSession6, interfaceC36308HNj2, zAc72);
                                            } else {
                                                C48192Aj c48192Aj = (C48192Aj) C272118f.A01(67856);
                                                gryA004.A05 = Boolean.valueOf(z3);
                                                c35580Guh = new C35580Guh(context10, c0x0, fbUserSession6, c48192Aj, zAc72);
                                            }
                                            glaA0S = GLA.A00(gryA004, c35580Guh);
                                            j2 = c1ye14.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        } catch (Exception e15) {
                                            throw e15;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        j = c1ye14.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = 820237276;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                }
                            }
                            C1YE c1ye42 = r87;
                            C1YE c1ye43 = c1ye39;
                            if (str.equals("ProfessionalModeBusinessTools")) {
                                C1YE c1ye44 = r87;
                                C1YE c1ye45 = c1ye39;
                                if (this.A0b == null) {
                                    try {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye39 = this.A0H;
                                        c1ye39.A02("messaging.professionalmode.businesstools.enablementexperience.mesettings.ProModeBusinessToolsSetting");
                                        try {
                                            C4H2 c4h29 = this.A04;
                                            if (c4h29 == null || (boolBZU9 = c4h29.BZU("com.facebook.messaging.professionalmode.businesstools.plugins.enablementexperience.ProModeBusinessToolsSettingsKillSwitch")) == null) {
                                                int i14 = C1Y5.A00;
                                                int i15 = AbstractC32616FRo.A00;
                                                if (i15 != i14 || (bool9 = AbstractC32616FRo.A01) == null) {
                                                    C1YE c1ye46 = r87;
                                                    if (AbstractC32616FRo.A01 == null || i15 != i14) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye39.A03("messaging.professionalmode.businesstools.enablementexperience.ProModeBusinessToolsSettingsKillSwitch");
                                                        try {
                                                            try {
                                                                FbUserSession fbUserSessionA02 = C1BN.A02();
                                                                AbstractC272018e.A05(147759);
                                                                InterfaceC90164Io interfaceC90164IoA0A = C1CO.A0A(fbUserSessionA02);
                                                                ?? r88 = C1DO.A0A;
                                                                AbstractC32616FRo.A01 = Boolean.valueOf(C18N.A1V(r88, interfaceC90164IoA0A, 36321597824452319L));
                                                                AbstractC32616FRo.A00 = i14;
                                                            } finally {
                                                            }
                                                        } catch (Exception e16) {
                                                            throw e16;
                                                        }
                                                    }
                                                    zBooleanValue8 = AbstractC32616FRo.A01.booleanValue();
                                                    c1ye5 = c1ye46;
                                                } else {
                                                    zBooleanValue8 = bool9.booleanValue();
                                                    c1ye5 = r87;
                                                }
                                            } else {
                                                zBooleanValue8 = boolBZU9.booleanValue();
                                                c1ye5 = r87;
                                            }
                                            if (zBooleanValue8) {
                                                ?? r89 = this.A03;
                                                Context context11 = this.A00;
                                                C24750yX.A0H(r89, 1, context11);
                                                ProModeBusinessToolsSetting proModeBusinessToolsSetting = new ProModeBusinessToolsSetting();
                                                proModeBusinessToolsSetting.A01 = r89;
                                                proModeBusinessToolsSetting.A00 = context11;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                this.A0I = proModeBusinessToolsSetting;
                                                obj9 = C1Y5.A02;
                                                c1ye6 = r89;
                                            } else {
                                                obj9 = C1Y5.A03;
                                                c1ye6 = c1ye5;
                                            }
                                            this.A0b = obj9;
                                            C18P.A17(c1ye39);
                                            c1ye44 = c1ye6;
                                            c1ye45 = c1ye39;
                                        } catch (Exception e17) {
                                            this.A0b = C1Y5.A03;
                                            throw e17;
                                        }
                                    } catch (Throwable th10) {
                                        th = th10;
                                        j = c1ye39.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                }
                                c1ye42 = c1ye44;
                                c1ye43 = c1ye45;
                                if (this.A0b != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye14.A04("messaging.professionalmode.businesstools.enablementexperience.mesettings.ProModeBusinessToolsSetting", strA1F);
                                    ProModeBusinessToolsSetting proModeBusinessToolsSetting2 = this.A0I;
                                    GRY gryA005 = GRY.A00();
                                    GRY.A01(proModeBusinessToolsSetting2.A00, gryA005, 2132031038);
                                    gryA005.A00 = EnumC34131dQ.A1I;
                                    glaA0S = Gv5.A02(gryA005, proModeBusinessToolsSetting2, 88);
                                    j2 = c1ye14.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                            }
                            C1YE c1ye47 = c1ye42;
                            if (str.equals("BubblesMeSetting")) {
                                C1YE c1ye48 = c1ye42;
                                if (this.A0R == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye49 = this.A0H;
                                    String strA003 = AbstractC165597oP.A00(79);
                                    c1ye49.A02("messaging.bubbles.core.mesetting.BubblesSetting");
                                    try {
                                        try {
                                            C4H2 c4h210 = this.A04;
                                            if (c4h210 == null || (boolBZU8 = c4h210.BZU(strA003)) == null) {
                                                int i16 = C1Y5.A00;
                                                zA00 = (AbstractC33567Frl.A00 != i16 || (bool8 = AbstractC33567Frl.A01) == null) ? AbstractC33567Frl.A00(c1ye49, atomicIntegerA15, i16) : bool8.booleanValue();
                                            } else {
                                                zA00 = boolBZU8.booleanValue();
                                            }
                                            if (zA00) {
                                                Context context12 = this.A00;
                                                C24750yX.A0G(context12, 0);
                                                if (((C48202Ak) AbstractC272018e.A07(context12, 67037)).A01()) {
                                                    obj8 = C1Y5.A02;
                                                }
                                                this.A0R = obj8;
                                                C18P.A17(c1ye49);
                                                c1ye48 = c1ye49;
                                            }
                                            obj8 = C1Y5.A03;
                                            this.A0R = obj8;
                                            C18P.A17(c1ye49);
                                            c1ye48 = c1ye49;
                                        } catch (Throwable th11) {
                                            th = th11;
                                            j = c1ye49.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    } catch (Exception e18) {
                                        this.A0R = C1Y5.A03;
                                        throw e18;
                                    }
                                }
                                c1ye47 = c1ye48;
                                if (this.A0R != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye14.A04("messaging.bubbles.core.mesetting.BubblesSetting", strA1F);
                                    glaA0S = BubblesSetting.A00(this.A00, this.A01);
                                    j2 = c1ye14.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                            }
                            C1YE c1ye50 = c1ye47;
                            C1YE c1ye51 = c1ye43;
                            if (str.equals("ContactsSetting")) {
                                C1YE c1ye52 = c1ye47;
                                C1YE c1ye53 = c1ye43;
                                if (this.A0V == null) {
                                    try {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye47 = this.A0H;
                                        c1ye47.A02("messaging.contacts.settings.mesetting.ContactsSetting");
                                        try {
                                            C4H2 c4h211 = this.A04;
                                            if (c4h211 == null || (boolBZU7 = c4h211.BZU("com.facebook.messaging.contacts.plugins.settings.ContactsSettingsKillSwitch")) == null) {
                                                int i17 = C1Y5.A00;
                                                int i18 = FRH.A00;
                                                if (i18 != i17 || (bool7 = FRH.A01) == null) {
                                                    if (FRH.A01 == null || i18 != i17) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye47.A03("messaging.contacts.settings.ContactsSettingsKillSwitch");
                                                        try {
                                                            try {
                                                                FRH.A01 = true;
                                                                FRH.A00 = i17;
                                                            } finally {
                                                            }
                                                        } catch (Exception e19) {
                                                            throw e19;
                                                        }
                                                    }
                                                    zBooleanValue7 = FRH.A01.booleanValue();
                                                    A082 = i17;
                                                } else {
                                                    zBooleanValue7 = bool7.booleanValue();
                                                    A082 = i17;
                                                }
                                            } else {
                                                zBooleanValue7 = boolBZU7.booleanValue();
                                                A082 = c1ye43;
                                            }
                                            if (zBooleanValue7) {
                                                FbUserSession fbUserSession7 = this.A03;
                                                if (ECJ.A0F(fbUserSession7).A03(fbUserSession7, 26)) {
                                                    A082 = C1CO.A08();
                                                    if (ECG.A1a(A082, 36317049454276611L)) {
                                                        Context context13 = this.A00;
                                                        C24750yX.A0G(context13, 1);
                                                        ContactsSetting contactsSetting = new ContactsSetting();
                                                        contactsSetting.A00 = context13;
                                                        contactsSetting.A01 = fbUserSession7;
                                                        contactsSetting.A02 = C273318u.A00(99786);
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        this.A0C = contactsSetting;
                                                        obj7 = C1Y5.A02;
                                                        c1ye4 = A082;
                                                    }
                                                    this.A0V = obj7;
                                                    C18P.A17(c1ye47);
                                                    c1ye52 = c1ye47;
                                                    c1ye53 = c1ye4;
                                                }
                                            }
                                            obj7 = C1Y5.A03;
                                            c1ye4 = A082;
                                            this.A0V = obj7;
                                            C18P.A17(c1ye47);
                                            c1ye52 = c1ye47;
                                            c1ye53 = c1ye4;
                                        } catch (Exception e20) {
                                            this.A0V = C1Y5.A03;
                                            throw e20;
                                        }
                                    } catch (Throwable th12) {
                                        th = th12;
                                        j = c1ye47.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                }
                                c1ye50 = c1ye52;
                                c1ye51 = c1ye53;
                                if (this.A0V != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye14.A04("messaging.contacts.settings.mesetting.ContactsSetting", strA1F);
                                    ContactsSetting contactsSetting2 = this.A0C;
                                    Context context14 = this.A00;
                                    C24750yX.A0G(context14, 0);
                                    C273418w.A0G(contactsSetting2.A02);
                                    glaA0S = GPK.A00(C18N.A0E(context14, NeueContactsPreferenceActivity.class), EnumC34131dQ.A3d, Gv5.A03(AbstractC29061Hl.A02(contactsSetting2.A01, 99070), 21), C18N.A0t(context14, 2132032957));
                                    j2 = c1ye14.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                            }
                            C1YE c1ye54 = c1ye50;
                            ?? r93 = c1ye51;
                            if (str.equals("PhotoAndMediaSetting")) {
                                r93 = 1;
                                C1YE c1ye55 = c1ye50;
                                if (this.A0a == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye56 = this.A0H;
                                    c1ye56.A02("messaging.photos.photosandmedia.mesetting.PhotosAndMediaSetting");
                                    try {
                                        try {
                                            C4H2 c4h212 = this.A04;
                                            if (c4h212 == null || (boolBZU6 = c4h212.BZU("com.facebook.messaging.photos.plugins.photosandmedia.PhotosPhotosandmediaKillSwitch")) == null) {
                                                int i19 = C1Y5.A00;
                                                int i20 = AbstractC32613FRl.A00;
                                                if (i20 != i19 || (bool6 = AbstractC32613FRl.A01) == null) {
                                                    if (AbstractC32613FRl.A01 == null || i20 != i19) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye56.A03("messaging.photos.photosandmedia.PhotosPhotosandmediaKillSwitch");
                                                        try {
                                                            try {
                                                                AbstractC32613FRl.A01 = true;
                                                                AbstractC32613FRl.A00 = i19;
                                                            } catch (Exception e21) {
                                                                throw e21;
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                    zBooleanValue6 = AbstractC32613FRl.A01.booleanValue();
                                                    r8 = i19;
                                                } else {
                                                    zBooleanValue6 = bool6.booleanValue();
                                                    r8 = i19;
                                                }
                                            } else {
                                                zBooleanValue6 = boolBZU6.booleanValue();
                                                r8 = c1ye50;
                                            }
                                            if (zBooleanValue6) {
                                                r8 = this.A03;
                                                if (ECJ.A0F(r8).A03(r8, 14)) {
                                                    obj6 = C1Y5.A02;
                                                    c1ye3 = r8;
                                                }
                                                this.A0a = obj6;
                                                C18P.A17(c1ye56);
                                                c1ye55 = c1ye3;
                                            }
                                            obj6 = C1Y5.A03;
                                            c1ye3 = r8;
                                            this.A0a = obj6;
                                            C18P.A17(c1ye56);
                                            c1ye55 = c1ye3;
                                        } catch (Exception e22) {
                                            this.A0a = C1Y5.A03;
                                            throw e22;
                                        }
                                    } catch (Throwable th13) {
                                        th = th13;
                                        j = c1ye56.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                }
                                c1ye54 = c1ye55;
                                if (this.A0a != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye14.A04("messaging.photos.photosandmedia.mesetting.PhotosAndMediaSetting", strA1F);
                                    Context context15 = this.A00;
                                    C24750yX.A0G(context15, 1);
                                    AbstractC272018e.A05(99786);
                                    glaA0S = new GLA(new GRY(ECH.A0S(context15, EnumC34131dQ.A5e, C18N.A0t(context15, 2132030736), PhotosAndMediaPreferenceActivity.class)));
                                    j2 = c1ye14.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                            }
                            C1YE c1ye57 = c1ye54;
                            C1YE c1ye58 = r93;
                            if (str.equals("Memories")) {
                                C1YE c1ye59 = c1ye54;
                                C1YE c1ye60 = r93;
                                if (this.A0Y == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye61 = this.A0H;
                                    c1ye61.A02("messaging.memories.settings.mesetting.MemoriesSetting");
                                    try {
                                        try {
                                            C4H2 c4h213 = this.A04;
                                            if (c4h213 == null || (boolBZU5 = c4h213.BZU("com.facebook.messaging.memories.plugins.settings.MemoriesSettingsKillSwitch")) == null) {
                                                int i21 = C1Y5.A00;
                                                int i22 = FRU.A00;
                                                if (i22 != i21 || (bool5 = FRU.A01) == null) {
                                                    if (FRU.A01 == null || i22 != i21) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye61.A03("messaging.memories.settings.MemoriesSettingsKillSwitch");
                                                        try {
                                                            try {
                                                                FRU.A01 = true;
                                                                FRU.A00 = i21;
                                                            } finally {
                                                            }
                                                        } catch (Exception e23) {
                                                            throw e23;
                                                        }
                                                    }
                                                    zBooleanValue5 = FRU.A01.booleanValue();
                                                    A08 = i21;
                                                } else {
                                                    zBooleanValue5 = bool5.booleanValue();
                                                    A08 = i21;
                                                }
                                            } else {
                                                zBooleanValue5 = boolBZU5.booleanValue();
                                                A08 = c1ye54;
                                            }
                                            if (zBooleanValue5) {
                                                FbUserSession fbUserSession8 = this.A03;
                                                C24750yX.A0G(fbUserSession8, 0);
                                                AbstractC272018e.A05(67996);
                                                A08 = C1CO.A08();
                                                if (C18N.A1X(A08, 36322525537913896L)) {
                                                    ?? r810 = this.A00;
                                                    C24750yX.A0G(r810, 2);
                                                    MemoriesSetting memoriesSetting = new MemoriesSetting();
                                                    memoriesSetting.A01 = fbUserSession8;
                                                    memoriesSetting.A00 = r810;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    this.A0F = memoriesSetting;
                                                    obj5 = C1Y5.A02;
                                                    c1ye2 = r810;
                                                }
                                                this.A0Y = obj5;
                                                C18P.A17(c1ye61);
                                                c1ye59 = c1ye2;
                                                c1ye60 = c1ye61;
                                            }
                                            obj5 = C1Y5.A03;
                                            c1ye2 = A08;
                                            this.A0Y = obj5;
                                            C18P.A17(c1ye61);
                                            c1ye59 = c1ye2;
                                            c1ye60 = c1ye61;
                                        } catch (Exception e24) {
                                            this.A0Y = C1Y5.A03;
                                            throw e24;
                                        }
                                    } catch (Throwable th14) {
                                        th = th14;
                                        j = c1ye61.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                }
                                c1ye57 = c1ye59;
                                c1ye58 = c1ye60;
                                if (this.A0Y != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye14.A04("messaging.memories.settings.mesetting.MemoriesSetting", strA1F);
                                    MemoriesSetting memoriesSetting2 = this.A0F;
                                    AbstractC272018e.A05(99786);
                                    Context context16 = memoriesSetting2.A00;
                                    glaA0S = ECH.A0S(context16, EnumC34131dQ.A4y, C18N.A0t(context16, 2132025497), MemoriesAppSettingsActivity.class);
                                    j2 = c1ye14.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                            }
                            C1YE c1ye62 = c1ye57;
                            if (str.equals("UnreadReels")) {
                                C1YE c1ye63 = c1ye57;
                                if (this.A0c == null) {
                                    try {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye58 = this.A0H;
                                        c1ye58.A02("messaging.reels.settings.mesettings.UnreadReelsSetting");
                                        try {
                                            C4H2 c4h214 = this.A04;
                                            if (c4h214 == null || (boolBZU4 = c4h214.BZU("com.facebook.messaging.reels.plugins.settings.ReelsSettingsKillSwitch")) == null) {
                                                int i23 = C1Y5.A00;
                                                int i24 = AbstractC32622FRu.A00;
                                                if (i24 != i23 || (bool4 = AbstractC32622FRu.A01) == null) {
                                                    if (AbstractC32622FRu.A01 == null || i24 != i23) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye58.A03("messaging.reels.settings.ReelsSettingsKillSwitch");
                                                        try {
                                                            try {
                                                                AbstractC32622FRu.A01 = true;
                                                                AbstractC32622FRu.A00 = i23;
                                                            } finally {
                                                            }
                                                        } catch (Exception e25) {
                                                            throw e25;
                                                        }
                                                    }
                                                    zBooleanValue4 = AbstractC32622FRu.A01.booleanValue();
                                                    A03 = i23;
                                                } else {
                                                    zBooleanValue4 = bool4.booleanValue();
                                                    A03 = i23;
                                                }
                                            } else {
                                                zBooleanValue4 = boolBZU4.booleanValue();
                                                A03 = c1ye57;
                                            }
                                            if (zBooleanValue4) {
                                                FbUserSession fbUserSession9 = this.A03;
                                                C24750yX.A0G(fbUserSession9, 0);
                                                C1C7.A02(null, fbUserSession9, 67461);
                                                A03 = C1CO.A03();
                                                if (C18N.A1X(A03, 72341792023912138L)) {
                                                    ?? r811 = this.A00;
                                                    C24750yX.A0G(r811, 2);
                                                    UnreadReelsSetting unreadReelsSetting = new UnreadReelsSetting();
                                                    unreadReelsSetting.A01 = fbUserSession9;
                                                    unreadReelsSetting.A00 = r811;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    this.A0J = unreadReelsSetting;
                                                    obj4 = C1Y5.A02;
                                                    c1ye = r811;
                                                }
                                                this.A0c = obj4;
                                                C18P.A17(c1ye58);
                                                c1ye63 = c1ye;
                                            }
                                            obj4 = C1Y5.A03;
                                            c1ye = A03;
                                            this.A0c = obj4;
                                            C18P.A17(c1ye58);
                                            c1ye63 = c1ye;
                                        } catch (Exception e26) {
                                            this.A0c = C1Y5.A03;
                                            throw e26;
                                        }
                                    } catch (Throwable th15) {
                                        th = th15;
                                        j = c1ye58.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                }
                                c1ye62 = c1ye63;
                                if (this.A0c != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye14.A04("messaging.reels.settings.mesettings.UnreadReelsSetting", strA1F);
                                    UnreadReelsSetting unreadReelsSetting2 = this.A0J;
                                    AbstractC272018e.A05(99786);
                                    Context context17 = unreadReelsSetting2.A00;
                                    glaA0S = ECH.A0S(context17, EnumC34131dQ.A0P, C18N.A0t(context17, 2132034922), UnreadReelsSettingsActivity.class);
                                    j2 = c1ye14.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                            }
                            C1YE c1ye64 = c1ye62;
                            if (str.equals("Payments")) {
                                C1YE c1ye65 = c1ye62;
                                if (this.A0d == null) {
                                    try {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye62 = this.A0H;
                                        c1ye62.A02("payments.p2p.messenger.settings.mesettings.PaymentsMeSetting");
                                        try {
                                            C4H2 c4h215 = this.A04;
                                            if (c4h215 == null || (boolBZU3 = c4h215.BZU("com.facebook.payments.p2p.messenger.plugins.settings.PaymentsKillSwitch")) == null) {
                                                int i25 = C1Y5.A00;
                                                int i26 = FS9.A00;
                                                if (i26 != i25 || (bool3 = FS9.A01) == null) {
                                                    if (FS9.A01 == null || i26 != i25) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye62.A03("payments.p2p.messenger.settings.PaymentsKillSwitch");
                                                        try {
                                                            try {
                                                                FS9.A01 = true;
                                                                FS9.A00 = i25;
                                                            } catch (Exception e27) {
                                                                throw e27;
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                    zBooleanValue3 = FS9.A01.booleanValue();
                                                } else {
                                                    zBooleanValue3 = bool3.booleanValue();
                                                }
                                            } else {
                                                zBooleanValue3 = boolBZU3.booleanValue();
                                            }
                                            if (zBooleanValue3) {
                                                FbUserSession fbUserSession10 = this.A03;
                                                PaymentsMeSetting paymentsMeSetting = PaymentsMeSetting.$redex_init_class;
                                                if (ECJ.A0F(fbUserSession10).A03(fbUserSession10, 11)) {
                                                    PaymentsMeSetting paymentsMeSetting2 = new PaymentsMeSetting();
                                                    paymentsMeSetting2.A00 = fbUserSession10;
                                                    paymentsMeSetting2.A02 = C273318u.A00(132039);
                                                    paymentsMeSetting2.A01 = C273318u.A00(99786);
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    this.A0L = paymentsMeSetting2;
                                                    obj3 = C1Y5.A02;
                                                }
                                                this.A0d = obj3;
                                                C18P.A17(c1ye62);
                                                c1ye65 = c1ye62;
                                            }
                                            obj3 = C1Y5.A03;
                                            this.A0d = obj3;
                                            C18P.A17(c1ye62);
                                            c1ye65 = c1ye62;
                                        } catch (Exception e28) {
                                            this.A0d = C1Y5.A03;
                                            throw e28;
                                        }
                                    } catch (Throwable th16) {
                                        th = th16;
                                        j = c1ye62.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                }
                                c1ye64 = c1ye65;
                                if (this.A0d != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye14.A04("payments.p2p.messenger.settings.mesettings.PaymentsMeSetting", strA1F);
                                    PaymentsMeSetting paymentsMeSetting3 = this.A0L;
                                    Context context18 = this.A00;
                                    C24750yX.A0G(context18, 0);
                                    C273418w.A0G(paymentsMeSetting3.A01);
                                    C273418w.A0G(paymentsMeSetting3.A02);
                                    String strA0v = AbstractC22353AkE.A0v(context18, NOr.A01() ? 2132030719 : 2132030868);
                                    EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A32;
                                    Intent intentA0E2 = C18N.A0E(context18, PaymentsPreferenceActivity.class);
                                    C24750yX.A0G(strA0v, 0);
                                    glaA0S = GPK.A00(intentA0E2, enumC34131dQ2, null, strA0v);
                                    j2 = c1ye14.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                            }
                            if (str.equals("PageRtcSetting")) {
                                if (this.A0S == null) {
                                    try {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye64 = this.A0H;
                                        c1ye64.A02("messaging.business.bizrtc.settings.mesetting.PageRtcMeSetting");
                                        try {
                                            C4H2 c4h216 = this.A04;
                                            if (c4h216 == null || (boolBZU2 = c4h216.BZU("com.facebook.messaging.business.bizrtc.plugins.settings.PageRtcSettingKillSwitch")) == null) {
                                                int i27 = C1Y5.A00;
                                                int i28 = FR4.A00;
                                                if (i28 != i27 || (bool2 = FR4.A01) == null) {
                                                    if (FR4.A01 == null || i28 != i27) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye64.A03("messaging.business.bizrtc.settings.PageRtcSettingKillSwitch");
                                                        try {
                                                            try {
                                                                C271918d c271918dA00 = C271918d.A00(67833);
                                                                if (C18P.A1O()) {
                                                                    c271918dA00.get();
                                                                    C1BN.A0A();
                                                                    z = true;
                                                                    if (!C18N.A1X(C1CO.A08(), 36313570530696542L)) {
                                                                    }
                                                                    FR4.A01 = Boolean.valueOf(z);
                                                                    FR4.A00 = i27;
                                                                }
                                                                z = false;
                                                                FR4.A01 = Boolean.valueOf(z);
                                                                FR4.A00 = i27;
                                                            } finally {
                                                            }
                                                        } catch (Exception e29) {
                                                            throw e29;
                                                        }
                                                    }
                                                    zBooleanValue2 = FR4.A01.booleanValue();
                                                } else {
                                                    zBooleanValue2 = bool2.booleanValue();
                                                }
                                            } else {
                                                zBooleanValue2 = boolBZU2.booleanValue();
                                            }
                                            if (zBooleanValue2) {
                                                FbUserSession fbUserSession11 = this.A03;
                                                Context context19 = this.A00;
                                                C24750yX.A0H(fbUserSession11, 1, context19);
                                                PageRtcMeSetting pageRtcMeSetting = new PageRtcMeSetting();
                                                pageRtcMeSetting.A00 = fbUserSession11;
                                                pageRtcMeSetting.A02 = C273318u.A01(context19, 69059);
                                                pageRtcMeSetting.A01 = C273318u.A00(99786);
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                this.A0A = pageRtcMeSetting;
                                                obj2 = C1Y5.A02;
                                            } else {
                                                obj2 = C1Y5.A03;
                                            }
                                            this.A0S = obj2;
                                            C18P.A17(c1ye64);
                                        } catch (Exception e30) {
                                            this.A0S = C1Y5.A03;
                                            throw e30;
                                        }
                                    } catch (Throwable th17) {
                                        th = th17;
                                        j = c1ye64.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                }
                                if (this.A0S != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye14.A04("messaging.business.bizrtc.settings.mesetting.PageRtcMeSetting", strA1F);
                                    PageRtcMeSetting pageRtcMeSetting2 = this.A0A;
                                    Context context20 = this.A00;
                                    FbUserSession fbUserSession12 = this.A03;
                                    boolean zA1X3 = AbstractC165627oS.A1X(1, context20, fbUserSession12);
                                    String str2 = ((FbUserSessionImpl) fbUserSession12).A00;
                                    C273418w.A0G(pageRtcMeSetting2.A01);
                                    String strA0t2 = C18N.A0t(context20, 2132030845);
                                    EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A1U;
                                    Intent intentA0E3 = C18N.A0E(context20, PageAudioAndVideoCallsSettingActivity.class);
                                    intentA0E3.putExtra("rtc_settings_entrypoint", EnumC32456FKy.A06);
                                    glaA0S = GPK.A00(intentA0E3, enumC34131dQ3, new C35576Gud(str2, pageRtcMeSetting2, zA1X3 ? 1 : 0), strA0t2);
                                    j2 = c1ye14.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                            }
                            if (str.equals("MetaAILookup")) {
                                if (this.A0P == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye66 = this.A0H;
                                    c1ye66.A02("messaging.aibot.settings.mesetting.MetaAiLookupSetting");
                                    try {
                                        try {
                                            C4H2 c4h217 = this.A04;
                                            if (c4h217 == null || (boolBZU = c4h217.BZU("com.facebook.messaging.aibot.plugins.settings.AibotSettingsKillSwitch")) == null) {
                                                int i29 = C1Y5.A00;
                                                int i30 = AbstractC32599FQx.A00;
                                                if (i30 != i29 || (bool = AbstractC32599FQx.A01) == null) {
                                                    if (AbstractC32599FQx.A01 == null || i30 != i29) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye66.A03("messaging.aibot.settings.AibotSettingsKillSwitch");
                                                        try {
                                                            try {
                                                                AbstractC32599FQx.A01 = true;
                                                                AbstractC32599FQx.A00 = i29;
                                                            } catch (Exception e31) {
                                                                throw e31;
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                    zBooleanValue = AbstractC32599FQx.A01.booleanValue();
                                                } else {
                                                    zBooleanValue = bool.booleanValue();
                                                }
                                            } else {
                                                zBooleanValue = boolBZU.booleanValue();
                                            }
                                            if (zBooleanValue) {
                                                FbUserSession fbUserSession13 = this.A03;
                                                C24750yX.A0G(fbUserSession13, 0);
                                                if (((C6CC) C272118f.A01(67919)).A02(fbUserSession13)) {
                                                    Context context21 = this.A00;
                                                    C24750yX.A0G(context21, 2);
                                                    MetaAiLookupSetting metaAiLookupSetting = new MetaAiLookupSetting();
                                                    metaAiLookupSetting.A01 = fbUserSession13;
                                                    metaAiLookupSetting.A00 = context21;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    this.A08 = metaAiLookupSetting;
                                                    obj = C1Y5.A02;
                                                } else {
                                                    obj = C1Y5.A03;
                                                }
                                                this.A0P = obj;
                                                C18P.A17(c1ye66);
                                            }
                                        } catch (Exception e32) {
                                            this.A0P = C1Y5.A03;
                                            throw e32;
                                        }
                                    } finally {
                                        th = th;
                                        j = c1ye66.A00;
                                        if (!Systrace.A0F(j)) {
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                }
                                if (this.A0P != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye14.A04("messaging.aibot.settings.mesetting.MetaAiLookupSetting", strA1F);
                                    MetaAiLookupSetting metaAiLookupSetting2 = this.A08;
                                    AbstractC272018e.A05(99786);
                                    Context context22 = metaAiLookupSetting2.A00;
                                    glaA0S = ECH.A0S(context22, EnumC34131dQ.A7Y, C18N.A0t(context22, 2132026590), MetaAiLookupSettingsActivity.class);
                                    j2 = c1ye14.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                            }
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye14.A04("messaging.privacy.core.mesetting.PrivacyShortcutsSetting", strA1F);
                        PrivacyShortcutsSetting privacyShortcutsSetting = this.A0h;
                        Context context23 = privacyShortcutsSetting.A00;
                        MigColorScheme migColorScheme2 = (MigColorScheme) C273318u.A05(context23, 66203);
                        String strA0t3 = C18N.A0t(context23, 2132030874);
                        GRY gryA006 = GRY.A00();
                        gryA006.A02(strA0t3);
                        gryA006.A06 = strA0t3;
                        gryA006.A00 = EnumC34131dQ.A4P;
                        gryA006.A02 = privacyShortcutsSetting.A08;
                        int iA02 = privacyShortcutsSetting.A06.A02(privacyShortcutsSetting.A0A);
                        if (iA02 > 0) {
                            interfaceC162277iTA01 = AbstractC157487a7.A01(migColorScheme2, "", iA02);
                        } else {
                            FbUserSession fbUserSession14 = privacyShortcutsSetting.A02;
                            if (C18N.A1X(C1CO.A08(), 36324428207969839L)) {
                                if (C18N.A1X(C1CO.A08(), 36324428208821816L)) {
                                    C27637Cz4 c27637Cz4 = privacyShortcutsSetting.A05;
                                    if (C18O.A06(C273418w.A0B(((C27798D4t) C273418w.A0D(c27637Cz4.A02)).A00), C28061Ce.A01.A03(C27798D4t.A03, ((FbUserSessionImpl) c27637Cz4.A00).A00)) > C273418w.A00(((C27524Cwg) C273418w.A0D(c27637Cz4.A06)).A00) - C065606s.A04(AbstractC065506r.A02(C06q.A02, c27637Cz4.A02() ? 365 : 90))) {
                                    }
                                    C109295Ay c109295Ay = new C109295Ay();
                                    c109295Ay.A00 = migColorScheme2;
                                    c109295Ay.A01 = 8;
                                    c109295Ay.A02 = "";
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    interfaceC162277iTA01 = c109295Ay;
                                }
                            }
                            glaA0S = new GLA(gryA006);
                            j2 = c1ye14.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        gryA006.A03 = (InterfaceC165347no) interfaceC162277iTA01;
                        glaA0S = new GLA(gryA006);
                        j2 = c1ye14.A00;
                        if (Systrace.A0F(j2)) {
                        }
                    }
                    return glaA0S;
                } catch (Exception e33) {
                    throw e33;
                }
            } finally {
                th = th;
                if (!zA0F) {
                }
                i = 820237276;
                C0CT.A00(j, i);
                throw th;
            }
        } finally {
            c1ye14.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x02a4 A[Catch: Exception -> 0x02da, all -> 0x02dc, TryCatch #6 {all -> 0x02dc, blocks: (B:8:0x0024, B:10:0x002c, B:11:0x004b, B:12:0x004f, B:128:0x02db, B:51:0x00f7, B:72:0x0186, B:73:0x018a, B:56:0x013c, B:58:0x0143, B:64:0x016a, B:67:0x0173, B:94:0x01db, B:95:0x01e1, B:63:0x0166, B:74:0x018f, B:80:0x01ac, B:82:0x01b4, B:84:0x01c2, B:86:0x01c9, B:97:0x01e3, B:99:0x01eb, B:101:0x01f1, B:103:0x0202, B:105:0x020f, B:107:0x021c, B:112:0x024e, B:117:0x02b8, B:118:0x02bc, B:110:0x022d, B:116:0x02a4, B:115:0x0297, B:113:0x0291), top: B:143:0x0014, outer: #0, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8 A[Catch: Exception -> 0x00d2, all -> 0x00d8, TRY_ENTER, TryCatch #7 {Exception -> 0x00d2, blocks: (B:21:0x007a, B:23:0x007e, B:25:0x0084, B:33:0x009e, B:35:0x00ac, B:38:0x00cb, B:39:0x00cf, B:37:0x00c8, B:26:0x0089, B:28:0x008f, B:30:0x0093, B:31:0x0098), top: B:146:0x007a, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0196 A[Catch: all -> 0x02f0, TRY_ENTER, TryCatch #0 {all -> 0x02f0, blocks: (B:3:0x000e, B:5:0x0016, B:7:0x001c, B:13:0x0054, B:124:0x02d0, B:130:0x02dd, B:133:0x02e8, B:134:0x02eb, B:16:0x005e, B:18:0x0066, B:20:0x006a, B:36:0x00c4, B:47:0x00e6, B:44:0x00d9, B:48:0x00e9, B:50:0x00ef, B:122:0x02c8, B:75:0x0196, B:77:0x019e, B:79:0x01a4, B:119:0x02bf, B:21:0x007a, B:23:0x007e, B:25:0x0084, B:33:0x009e, B:35:0x00ac, B:38:0x00cb, B:39:0x00cf, B:37:0x00c8, B:26:0x0089, B:28:0x008f, B:30:0x0093, B:31:0x0098, B:41:0x00d3, B:42:0x00d7, B:8:0x0024, B:10:0x002c, B:11:0x004b, B:12:0x004f, B:128:0x02db, B:51:0x00f7, B:72:0x0186, B:73:0x018a, B:56:0x013c, B:58:0x0143, B:64:0x016a, B:67:0x0173, B:94:0x01db, B:95:0x01e1, B:63:0x0166, B:74:0x018f, B:80:0x01ac, B:82:0x01b4, B:84:0x01c2, B:86:0x01c9, B:97:0x01e3, B:99:0x01eb, B:101:0x01f1, B:103:0x0202, B:105:0x020f, B:107:0x021c, B:112:0x024e, B:117:0x02b8, B:118:0x02bc, B:110:0x022d, B:116:0x02a4, B:115:0x0297, B:113:0x0291), top: B:140:0x000e, inners: #4, #6 }] */
    @Override // p000X.HQR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList ALr(MigColorScheme migColorScheme, String str) {
        long j;
        int i;
        ImmutableList immutableListM410of;
        long j2;
        Context applicationContext;
        PackageManager packageManager;
        String str2;
        String str3;
        GLA glaA00;
        boolean zA1V;
        int i2;
        String string;
        Class cls;
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0H;
        c1ye.A05("messaging.settings.mesettings.settingsitem.MeSettingsItemInterfaceSpec", "createSettingsRowItems");
        try {
            try {
                try {
                    if (str.equals("DeviceStorage") && A03()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.storagemanagement.mesettings.StorageManagementSetting", "createSettingsRowItems");
                        StorageManagementSetting storageManagementSetting = this.A0i;
                        if (StorageManagementSettingKillswitch.A00()) {
                            AbstractC272018e.A05(99786);
                            Context context = storageManagementSetting.A00;
                            immutableListM410of = ImmutableList.m411of((Object) GPK.A00(AbstractC26517Ceq.A00(context, C0RG.A00), EnumC34131dQ.A2V, null, C18N.A0t(context, 2132033540)));
                        } else {
                            immutableListM410of = ImmutableList.m410of();
                        }
                        C24750yX.A0C(immutableListM410of);
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else if (str.equals("FreeMessengerSetting")) {
                        if (this.A0e == null) {
                            atomicIntegerA15.getAndIncrement();
                            C1YE c1ye2 = this.A0H;
                            String strA00 = AbstractC165597oP.A00(487);
                            c1ye2.A02("zero.messenger.messenger.mesetting.FreeMessengerSetting");
                            try {
                                try {
                                    C4H2 c4h2 = this.A04;
                                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                                        int i3 = C1Y5.A00;
                                        zA00 = (AbstractC181178fl.A00 != i3 || (bool = AbstractC181178fl.A01) == null) ? AbstractC181178fl.A00(c1ye2, atomicIntegerA15, i3) : bool.booleanValue();
                                    } else {
                                        zA00 = boolBZU.booleanValue();
                                    }
                                    if (zA00) {
                                        FbUserSession fbUserSession = this.A03;
                                        if (ECJ.A0F(fbUserSession).A03(fbUserSession, 10)) {
                                            FreeMessengerSetting freeMessengerSetting = new FreeMessengerSetting();
                                            freeMessengerSetting.A00 = fbUserSession;
                                            freeMessengerSetting.A02 = C273518x.A00(16674);
                                            freeMessengerSetting.A01 = C273318u.A00(99786);
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A0M = freeMessengerSetting;
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0e = obj;
                                        C18P.A17(c1ye2);
                                    }
                                } catch (Exception e) {
                                    this.A0e = C1Y5.A03;
                                    throw e;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye2.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        if (this.A0e != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("zero.messenger.messenger.mesetting.FreeMessengerSetting", "createSettingsRowItems");
                            FreeMessengerSetting freeMessengerSetting2 = this.A0M;
                            Context context2 = this.A00;
                            C24750yX.A0G(context2, 0);
                            boolean zA06 = ((C40691qE) C273418w.A0D(freeMessengerSetting2.A02)).A06(C18M.A00(243));
                            boolean zA062 = ((C40691qE) C273418w.A0D(freeMessengerSetting2.A02)).A06(C18M.A00(91));
                            boolean zA063 = ((C40691qE) C273418w.A0D(freeMessengerSetting2.A02)).A06(C18M.A00(215));
                            if (zA06 || zA062 || zA063) {
                                C273418w.A0G(freeMessengerSetting2.A01);
                                if (zA063) {
                                    string = context2.getString(2132032961, AbstractC41985JtG.A00((C36881iW) C273418w.A0D(FreeMessengerSetting.A03)));
                                } else {
                                    if (zA06) {
                                        i2 = 2132032810;
                                    } else {
                                        if (!zA062) {
                                            throw AnonymousClass001.A0L("Call to getTitle while free messenger feature disabled");
                                        }
                                        i2 = 2132022862;
                                    }
                                    string = context2.getString(i2);
                                }
                                C24750yX.A0C(string);
                                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A3c;
                                if (zA063) {
                                    cls = ZeroMessengerOptInPreferenceActivity.class;
                                } else if (zA06) {
                                    cls = SemiFreeMessengerOptinPreferenceActivity.class;
                                } else {
                                    if (!zA062) {
                                        throw AnonymousClass001.A0L("Call to getIntent while free messenger feature disabled");
                                    }
                                    cls = FreeMessengerOptinPreferenceActivity.class;
                                }
                                immutableListM410of = ImmutableList.m411of((Object) ECH.A0S(context2, enumC34131dQ, string, cls));
                            } else {
                                immutableListM410of = ImmutableList.m410of();
                            }
                            C24750yX.A0F(immutableListM410of);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                    } else {
                        if (!str.equals("AppUpdate") || !A00()) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.appupdatesetting.appupdateitem.appupdatesetting.AppUpdateSetting", "createSettingsRowItems");
                        AppUpdateSetting appUpdateSetting = this.A0f;
                        Context context3 = appUpdateSetting.A00;
                        Boolean boolValueOf = appUpdateSetting.A07;
                        if (boolValueOf == null) {
                            NFG nfgA00 = NFG.A00(context3);
                            C60002nv c60002nv = nfgA00.A04;
                            if (c60002nv.A00().A05 && c60002nv.A01(1)) {
                                synchronized (nfgA00) {
                                    try {
                                        zA1V = AbstractC165627oS.A1V(nfgA00.A03.getComponentEnabledSetting(nfgA00.A00));
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            } else {
                                zA1V = false;
                            }
                            boolValueOf = Boolean.valueOf(zA1V);
                            appUpdateSetting.A07 = boolValueOf;
                        }
                        if (boolValueOf == null || !boolValueOf.booleanValue()) {
                            immutableListM410of = ImmutableList.m410of();
                        } else {
                            FbUserSession fbUserSession2 = appUpdateSetting.A01;
                            if (C18N.A1X(C1CO.A08(), 36323938587923417L)) {
                                try {
                                    Context context4 = appUpdateSetting.A00;
                                    applicationContext = context4.getApplicationContext();
                                    packageManager = context4.getPackageManager();
                                } catch (Exception e2) {
                                    C273418w.A06(appUpdateSetting.A02).softReport("IS_APP_SUPPORTED", "isAppUpdateSettingsSupported query failed", e2);
                                }
                                if (packageManager == null || !new C60002nv(applicationContext, packageManager).A01(18)) {
                                    C273418w.A0G(appUpdateSetting.A03);
                                    glaA00 = ECH.A0S(context3, EnumC34131dQ.A2q, C18N.A0t(context3, 2132018605), AppUpdatePreferenceActivity.class);
                                    immutableListM410of = ImmutableList.m411of((Object) glaA00);
                                } else {
                                    try {
                                        str2 = "com.facebook.appmanager";
                                        str3 = "com.facebook.oxygen.appmanager.appinfo.AppInfoRedirectActivity";
                                    } catch (Exception unused) {
                                        Intent intentA08 = AnonymousClass001.A08(AbstractC33543FrN.A00);
                                        str2 = "com.facebook.appmanager";
                                        str3 = "com.facebook.oxygen.appmanager.appinfo.AppInfoRedirectActivity";
                                        intentA08.setComponent(new ComponentName("com.facebook.appmanager", "com.facebook.oxygen.appmanager.appinfo.AppInfoRedirectActivity"));
                                        intentA08.putExtra("package_name", applicationContext.getPackageName());
                                        if (intentA08.resolveActivityInfo(packageManager, 0) != null) {
                                        }
                                    }
                                    if (packageManager.getComponentEnabledSetting(new ComponentName("com.facebook.appmanager", "com.facebook.oxygen.appmanager.appinfo.AppInfoRedirectActivity")) == 1) {
                                        C273418w.A0G(appUpdateSetting.A03);
                                        String strA0t = C18N.A0t(context3, 2132018605);
                                        EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A2q;
                                        Intent intentA082 = AnonymousClass001.A08(AbstractC33543FrN.A00);
                                        intentA082.setComponent(new ComponentName(str2, str3));
                                        intentA082.putExtra("package_name", context3.getPackageName());
                                        C24750yX.A0G(fbUserSession2, 0);
                                        Integer num = C0RG.A0N;
                                        GRY gryA00 = GRY.A00();
                                        gryA00.A02(strA0t);
                                        gryA00.A00 = enumC34131dQ2;
                                        gryA00.A03 = null;
                                        gryA00.A09 = null;
                                        glaA00 = GLA.A00(gryA00, new Gv3(14, (Object) null, intentA082, num));
                                        immutableListM410of = ImmutableList.m411of((Object) glaA00);
                                    }
                                    C273418w.A0G(appUpdateSetting.A03);
                                    glaA00 = ECH.A0S(context3, EnumC34131dQ.A2q, C18N.A0t(context3, 2132018605), AppUpdatePreferenceActivity.class);
                                    immutableListM410of = ImmutableList.m411of((Object) glaA00);
                                }
                            }
                        }
                        C24750yX.A0C(immutableListM410of);
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    }
                    return immutableListM410of;
                } catch (Throwable th3) {
                    th = th3;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i = 820237276;
                }
            } catch (Exception e3) {
                throw e3;
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.HQR
    public void dispose() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0H;
        c1ye.A05("messaging.settings.mesettings.settingsitem.MeSettingsItemInterfaceSpec", "dispose");
        try {
            try {
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.avatar.setting.preference.AvatarTopPreferencesSectionSetting", "dispose");
                    try {
                        C27560CxZ c27560CxZ = (C27560CxZ) this.A0g.A03.getValue();
                        InterfaceC880948m interfaceC880948m = c27560CxZ.A0D;
                        if (interfaceC880948m != null) {
                            interfaceC880948m.ADv(null);
                        }
                        InterfaceC880948m interfaceC880948m2 = c27560CxZ.A0C;
                        if (interfaceC880948m2 != null) {
                            interfaceC880948m2.ADv(null);
                        }
                        D3B d3b = (D3B) C273418w.A0D(c27560CxZ.A06);
                        C26762Cj9 c26762Cj9 = c27560CxZ.A07;
                        C24750yX.A0G(c26762Cj9, 0);
                        d3b.A01.remove(c26762Cj9);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.privacy.core.mesetting.PrivacyShortcutsSetting", "dispose");
                    PrivacyShortcutsSetting privacyShortcutsSetting = this.A0h;
                    privacyShortcutsSetting.A06.A04(privacyShortcutsSetting.A0A);
                    if (C18N.A1X(C1CO.A08(), 36324428208821816L)) {
                        privacyShortcutsSetting.A05.A00();
                    }
                    C18P.A18(c1ye);
                }
                if (A03()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.storagemanagement.mesettings.StorageManagementSetting", "dispose");
                    StorageManagementSetting storageManagementSetting = this.A0i;
                    InterfaceC90874Lz interfaceC90874Lz = storageManagementSetting.A01;
                    if (interfaceC90874Lz != null) {
                        ((C462121l) C273418w.A0D(storageManagementSetting.A03)).A02.remove(interfaceC90874Lz);
                    }
                }
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.appupdatesetting.appupdateitem.appupdatesetting.AppUpdateSetting", "dispose");
                    AppUpdateSetting appUpdateSetting = this.A0f;
                    ListenableFuture listenableFuture = appUpdateSetting.A06;
                    if (listenableFuture != null && !listenableFuture.isDone()) {
                        ListenableFuture listenableFuture2 = appUpdateSetting.A06;
                        if (listenableFuture2 != null) {
                            listenableFuture2.cancel(true);
                        }
                        appUpdateSetting.A06 = null;
                    }
                    C18P.A18(c1ye);
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.HQR
    public void init() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0H;
        c1ye.A05("messaging.settings.mesettings.settingsitem.MeSettingsItemInterfaceSpec", "init");
        try {
            try {
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.avatar.setting.preference.AvatarTopPreferencesSectionSetting", "init");
                    try {
                        C27560CxZ c27560CxZ = (C27560CxZ) this.A0g.A03.getValue();
                        C273418w.A0G(c27560CxZ.A04);
                        if (C18N.A1X(C1CO.A0B(c27560CxZ.A00, 0), 36314738761736970L)) {
                            if (C18N.A1X(C273418w.A09(c27560CxZ.A04), 36314738761933579L)) {
                                c27560CxZ.A0C = AbstractC42681u7.A02(null, null, new C29046Dm8(c27560CxZ, null, 16), AbstractC93754aD.A10(), 3);
                            } else {
                                D3B d3b = (D3B) C273418w.A0D(c27560CxZ.A06);
                                C26762Cj9 c26762Cj9 = c27560CxZ.A07;
                                C24750yX.A0G(c26762Cj9, 0);
                                d3b.A01.put(c26762Cj9, c26762Cj9);
                            }
                        }
                        c27560CxZ.A0D = AbstractC42681u7.A02(null, null, new C22429AlT(c27560CxZ, null, 40), AbstractC93754aD.A10(), 3);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.privacy.core.mesetting.PrivacyShortcutsSetting", "init");
                    PrivacyShortcutsSetting privacyShortcutsSetting = this.A0h;
                    privacyShortcutsSetting.A06.A03(privacyShortcutsSetting.A0A);
                    if (C18N.A1X(C1CO.A08(), 36324428208821816L)) {
                        AbstractC42681u7.A02(null, null, new C22589Ao8(privacyShortcutsSetting, null, 34), AbstractC43061un.A00(privacyShortcutsSetting.A01, AbstractC43031uk.A00()), 3);
                        privacyShortcutsSetting.A05.A01();
                    }
                    C18P.A18(c1ye);
                }
                if (A03()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.storagemanagement.mesettings.StorageManagementSetting", "init");
                    StorageManagementSetting storageManagementSetting = this.A0i;
                    if (storageManagementSetting.A01 == null) {
                        C34581Gbs c34581Gbs = new C34581Gbs(storageManagementSetting);
                        storageManagementSetting.A01 = c34581Gbs;
                        ((C462121l) C273418w.A0D(storageManagementSetting.A03)).A02.add(c34581Gbs);
                    }
                }
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.appupdatesetting.appupdateitem.appupdatesetting.AppUpdateSetting", "init");
                    AppUpdateSetting appUpdateSetting = this.A0f;
                    ListenableFuture listenableFutureSubmit = ECH.A0p(appUpdateSetting.A04).submit(new LAp(NFG.A00(appUpdateSetting.A00), 12));
                    appUpdateSetting.A06 = listenableFutureSubmit;
                    if (listenableFutureSubmit == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C273418w.A0J(appUpdateSetting.A05, EDM.A00(appUpdateSetting, 9), listenableFutureSubmit);
                    C18P.A18(c1ye);
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }
}
