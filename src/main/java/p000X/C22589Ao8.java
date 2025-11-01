package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbavatar.artifacto.AvatarArtifactRepository;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.data.addyours.participation.repository.AddYoursPromptEditSettingsRepositoryImpl;
import com.facebook.messaging.montage.p055ui.music.fragment.MusicStickerViewerPopupBottomSheetFragment;
import com.facebook.messaging.montage.p055ui.music.uistate.MusicStickerViewerPopupUiState;
import com.facebook.messaging.msys.thread.aibot.repository.MetaAiRepository;
import com.facebook.messaging.msys.thread.debug.MessageDebugMenuFragment;
import com.facebook.messaging.msys.thread.marketplace.metaai.datasource.MarketplaceMetaAIDataSourceUtil;
import com.facebook.messaging.msys.thread.writewithai.fragment.WriteWithAiDialogFragment;
import com.facebook.messaging.notify.backgroundaccount.manager.BackgroundAccountNotificationManager;
import com.facebook.messaging.notify.permissions.plugins.inbox.inboxlifecycle.InboxLifecycleNotificationsPermissionImplementation;
import com.facebook.messaging.privacy.plugins.core.mesetting.PrivacyShortcutsSetting;
import com.facebook.messaging.privacycheckup.plugins.privacysection.impl.PrivacyCheckupSettingRow;
import com.facebook.messaging.privacycheckup.privacycheckupsetting.viewmodel.PrivacyCheckupSummaryViewModel;
import com.facebook.messaging.qrcode.fragments.bottomsheetfragment.QrCodeBottomSheetFragment;
import com.facebook.messaging.qrcode.fragments.fullscreenfragment.QrCodeFragment;
import com.facebook.messaging.quickpromotion.interstitial.p059ui.bottomsheet.MessengerQpBottomSheetFragment;
import com.facebook.messaging.quicksnap.consumption.archive.MsgrQuicksnapArchiveGridFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.voicecard.conversationstarters.impl.data.MetaAiConversationStartersRepository;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Ao8 */
/* loaded from: classes6.dex */
public final class C22589Ao8 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f978$t;
    public int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22589Ao8(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f978$t = i;
        this.A01 = obj;
    }

    public static Object A00(Object obj, C22589Ao8 c22589Ao8) {
        C0AX.A01(obj);
        return c22589Ao8.A01;
    }

    public static Object A01(Object obj, C22589Ao8 c22589Ao8) {
        AnonymousClass794 anonymousClass794;
        C74F c74f;
        Object objA00 = obj;
        C0AY c0ay = C0AY.A02;
        int i = c22589Ao8.A00;
        if (i == 0) {
            Object objA002 = A00(objA00, c22589Ao8);
            c22589Ao8.A00 = 1;
            objA00 = AbstractC42831uN.A00(c22589Ao8, new C22380Akg(objA002, null, 30));
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        JGU jgu = (JGU) objA00;
        if (jgu instanceof C25860CHg) {
            C03R c03r = (C03R) ((C25860CHg) jgu).A00;
            C74F c74f2 = (C74F) c03r.first;
            CSf cSf = (CSf) c03r.second;
            int iA00 = AbstractC26590CgF.A00(null, cSf.A01);
            anonymousClass794 = (AnonymousClass794) c22589Ao8.A01;
            List list = cSf.A01;
            C24750yX.A0G(list, 0);
            Long lA0l = AbstractC22352AkD.A0l(list.isEmpty() ? -1L : AnonymousClass001.A07(AbstractC12100Xa.A0W(list)));
            Long lA0l2 = AbstractC22352AkD.A0l(cSf.A00);
            Boolean bool = c74f2.A02;
            String str = c74f2.A0D;
            String str2 = c74f2.A0C;
            String str3 = c74f2.A0E;
            String str4 = c74f2.A0F;
            Boolean bool2 = c74f2.A03;
            Boolean bool3 = c74f2.A05;
            Boolean bool4 = c74f2.A04;
            Boolean bool5 = c74f2.A07;
            Boolean bool6 = c74f2.A06;
            Boolean bool7 = c74f2.A08;
            Boolean bool8 = c74f2.A01;
            Integer num = c74f2.A09;
            List list2 = c74f2.A0G;
            C24750yX.A0G(list2, 16);
            c74f = new C74F(bool, bool2, bool3, bool4, bool5, bool6, bool7, bool8, num, lA0l, lA0l2, str, str2, str3, str4, list2, iA00);
        } else {
            if (!(jgu instanceof C39433Iox)) {
                throw C18N.A16();
            }
            anonymousClass794 = (AnonymousClass794) c22589Ao8.A01;
            c74f = new C74F(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, C17700kr.A00, 0);
        }
        anonymousClass794.A09(c74f);
        return C0Es.A00;
    }

    public static Object A02(Object obj, C22589Ao8 c22589Ao8) {
        InterfaceC30112E8y c71p;
        String str;
        C0AY c0ay = C0AY.A02;
        int i = c22589Ao8.A00;
        if (i != 0) {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            return obj;
        }
        C25691C4m c25691C4m = (C25691C4m) A00(obj, c22589Ao8);
        ThreadKey threadKey = c25691C4m.A03;
        if (threadKey == null) {
            str = "threadKey";
        } else {
            c22589Ao8.A00 = 1;
            C273418w.A0G(C273318u.A00(164095));
            Context contextRequireContext = c25691C4m.requireContext();
            FbUserSession fbUserSession = c25691C4m.A01;
            if (fbUserSession != null) {
                if (threadKey.A1T()) {
                    c71p = ((HTL) AbstractC272018e.A07(contextRequireContext, 152)).A1Y(contextRequireContext, fbUserSession, null, null, "MESSENGER_INTERFACE", null, "birthday", contextRequireContext.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190014), false, true);
                    C24750yX.A0F(c71p);
                } else {
                    c71p = new C71P(fbUserSession, contextRequireContext);
                }
                Object objA00 = AbstractC46997MZt.A00(c71p.DCL("birthday"), c22589Ao8);
                return objA00 == c0ay ? c0ay : objA00;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static Object A03(Object obj, C22589Ao8 c22589Ao8) {
        String str;
        C0AY c0ay = C0AY.A02;
        int i = c22589Ao8.A00;
        if (i != 0) {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            return obj;
        }
        C25691C4m c25691C4m = (C25691C4m) A00(obj, c22589Ao8);
        ThreadKey threadKey = c25691C4m.A03;
        if (threadKey == null) {
            str = "threadKey";
        } else {
            c22589Ao8.A00 = 1;
            C273418w.A0G(C273318u.A00(164096));
            Context contextRequireContext = c25691C4m.requireContext();
            FbUserSession fbUserSession = c25691C4m.A01;
            if (fbUserSession != null) {
                C71L c71l = new C71L(contextRequireContext, fbUserSession, null, null, null, null, null, 1, 74L, false, true, false);
                C195009Hp c195009Hp = new C195009Hp(threadKey, (ImmutableList) null, (Boolean) false, "birthday");
                Object objA00 = AbstractC46997MZt.A00(C71L.A03((ThreadKey) c195009Hp.A02, c71l, (ImmutableList) c195009Hp.A01, c195009Hp.A03, AbstractC22358AkJ.A1a((Boolean) c195009Hp.A00)), c22589Ao8);
                return objA00 == c0ay ? c0ay : objA00;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static Object A04(Object obj, C22589Ao8 c22589Ao8) {
        C0AY c0ay = C0AY.A02;
        int i = c22589Ao8.A00;
        if (i == 0) {
            MusicStickerViewerPopupBottomSheetFragment musicStickerViewerPopupBottomSheetFragment = (MusicStickerViewerPopupBottomSheetFragment) A00(obj, c22589Ao8);
            C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
            C0K4 c0k4 = musicStickerViewerPopupBottomSheetFragment.A02;
            C0WC c0wc = ((C23095Ax1) c0k4.getValue()).A03;
            MusicStickerViewerPopupUiState musicStickerViewerPopupUiState = (MusicStickerViewerPopupUiState) c0wc.getValue();
            String str = musicStickerViewerPopupUiState.A02;
            String str2 = musicStickerViewerPopupUiState.A01;
            String str3 = musicStickerViewerPopupUiState.A00;
            C24750yX.A0G(str, 0);
            C24750yX.A0H(str2, 1, str3);
            AbstractC22356AkH.A1U(c0wc, new MusicStickerViewerPopupUiState(str, str2, str3, true));
            InterfaceC12090Wz interfaceC12090Wz = ((C23095Ax1) c0k4.getValue()).A04;
            ECU ecu = new ECU(musicStickerViewerPopupBottomSheetFragment, 0);
            c22589Ao8.A00 = 1;
            if (interfaceC12090Wz.collect(ecu, c22589Ao8) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        throw AbstractC22352AkD.A0t();
    }

    public static Object A05(Object obj, C22589Ao8 c22589Ao8) {
        boolean z;
        Object obj2;
        Object obj3;
        C0AY c0ay = C0AY.A02;
        int i = c22589Ao8.A00;
        if (i == 0) {
            CVS cvs = ((C23097Ax3) A00(obj, c22589Ao8)).A07;
            c22589Ao8.A00 = 1;
            AbstractC26039CPi abstractC26039CPi = cvs.A00;
            if (!(abstractC26039CPi instanceof C4U) || (obj2 = ((BTQ) ((C4U) abstractC26039CPi).A00).A01) == null || (obj3 = cvs.A03) == null) {
                z = false;
            } else {
                InterfaceC17500kW interfaceC17500kWA00 = cvs.A02.A00(obj3, obj2);
                C0WC c0wc = cvs.A05;
                ArrayList arrayListA0r = AbstractC22352AkD.A0r(c0wc.getValue());
                arrayListA0r.add(interfaceC17500kWA00);
                AbstractC22356AkH.A1U(c0wc, arrayListA0r);
                z = true;
            }
            if (Boolean.valueOf(z) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }

    public static Object A06(Object obj, C22589Ao8 c22589Ao8) {
        C0AY c0ay = C0AY.A02;
        int i = c22589Ao8.A00;
        if (i == 0) {
            InboxLifecycleNotificationsPermissionImplementation inboxLifecycleNotificationsPermissionImplementation = (InboxLifecycleNotificationsPermissionImplementation) A00(obj, c22589Ao8);
            BackgroundAccountNotificationManager backgroundAccountNotificationManager = (BackgroundAccountNotificationManager) C273418w.A0D(inboxLifecycleNotificationsPermissionImplementation.A07);
            Context context = inboxLifecycleNotificationsPermissionImplementation.A01;
            c22589Ao8.A00 = 1;
            obj = backgroundAccountNotificationManager.A01(context, c22589Ao8);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        boolean zA1U = AnonymousClass001.A1U(obj);
        InboxLifecycleNotificationsPermissionImplementation inboxLifecycleNotificationsPermissionImplementation2 = (InboxLifecycleNotificationsPermissionImplementation) c22589Ao8.A01;
        if (zA1U) {
            inboxLifecycleNotificationsPermissionImplementation2.A02.postDelayed(inboxLifecycleNotificationsPermissionImplementation2.A0A, 2000L);
        } else {
            ((BackgroundAccountNotificationManager) C273418w.A0D(inboxLifecycleNotificationsPermissionImplementation2.A07)).A02();
        }
        return C0Es.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:243:0x024f, code lost:
    
        if (r2.collect(r0, r20) == r5) goto L244;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x016b  */
    /* JADX WARN: Type inference failed for: r5v16, types: [X.0AY] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A07(Object obj, C22589Ao8 c22589Ao8, int i) throws Throwable {
        Object objA0t;
        HT4 ht4;
        HT4 ht4A0J;
        C0AY c0ay;
        int i2;
        MessengerQpBottomSheetFragment messengerQpBottomSheetFragment;
        C23Q c23q;
        Long l;
        String strA00;
        Context context;
        InterstitialTrigger interstitialTrigger;
        UserKey userKey;
        String strA0z;
        Object objA00 = obj;
        switch (i) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C0AY c0ay2 = C0AY.A02;
                int i3 = c22589Ao8.A00;
                if (i3 == 0) {
                    Object objA002 = A00(objA00, c22589Ao8);
                    c22589Ao8.A00 = 1;
                    objA00 = AbstractC42681u7.A00(c22589Ao8, AbstractC22353AkE.A14(), new C22589Ao8(objA002, null, 45));
                    if (objA00 == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                }
                String str = (String) objA00;
                C23102Ax9 c23102Ax9 = (C23102Ax9) c22589Ao8.A01;
                String strA02 = ((C27825D8f) C273418w.A0D(c23102Ax9.A07)).A02(str, "qr");
                Bitmap bitmapA00 = C23102Ax9.A00(c23102Ax9, strA02);
                MutableLiveData mutableLiveData = c23102Ax9.A02;
                BSf bSf = (BSf) mutableLiveData.getValue();
                if (bSf == null) {
                    bSf = new BSf(null, null, null, null, null, null, null, null, null, true, true, true, false);
                }
                AbstractC22357AkI.A0G(c23102Ax9.A04).A00(mutableLiveData, BSf.A00(bitmapA00, bSf, strA02, str));
                return C0Es.A00;
            case 44:
                if (c22589Ao8.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                User userA0Y = C18P.A0Y();
                if (userA0Y != null) {
                    userKey = userA0Y.A0n;
                    strA0z = AbstractC22353AkE.A0z(userA0Y);
                    if (strA0z == null || strA0z.length() == 0) {
                    }
                    C23102Ax9 c23102Ax92 = (C23102Ax9) c22589Ao8.A01;
                    String strA0k = AbstractC93744aC.A0k(c23102Ax92.A00.getApplicationContext().getResources(), 2132031247);
                    String str2 = userA0Y == null ? userA0Y.A1S : null;
                    C22G c22gA0G = AbstractC22357AkI.A0G(c23102Ax92.A04);
                    MutableLiveData mutableLiveData2 = c23102Ax92.A02;
                    String strA002 = (str2 == null && str2.length() != 0 && C18N.A1X(AbstractC93744aC.A0L(AbstractC22998Av9.A00), 36324136150914271L)) ? AbstractC22999AvA.A00(str2) : null;
                    Integer num = C0RG.A00;
                    c22gA0G.A00(mutableLiveData2, new BSf(null, userKey, null, num, null, null, strA0z, strA002, strA0k, true, true, true, false));
                    A09(c23102Ax92, AbstractC43031uk.A06(num), 43);
                    return C0Es.A00;
                }
                userKey = null;
                strA0z = null;
                C23102Ax9 c23102Ax922 = (C23102Ax9) c22589Ao8.A01;
                String strA0k2 = AbstractC93744aC.A0k(c23102Ax922.A00.getApplicationContext().getResources(), 2132031247);
                if (userA0Y == null) {
                }
                C22G c22gA0G2 = AbstractC22357AkI.A0G(c23102Ax922.A04);
                MutableLiveData mutableLiveData22 = c23102Ax922.A02;
                if (str2 == null) {
                    Integer num2 = C0RG.A00;
                    c22gA0G2.A00(mutableLiveData22, new BSf(null, userKey, null, num2, null, null, strA0z, strA002, strA0k2, true, true, true, false));
                    A09(c23102Ax922, AbstractC43031uk.A06(num2), 43);
                }
                return C0Es.A00;
            case 45:
                if (c22589Ao8.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C23102Ax9 c23102Ax93 = (C23102Ax9) A00(objA00, c22589Ao8);
                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c23102Ax93.A06);
                C28051Cd c28051Cd = C1DM.A42;
                if (!fbSharedPreferencesA0B.Ac7(c28051Cd, false)) {
                    C62112rg.A0A(GLO.A00((GLO) C273418w.A0D(c23102Ax93.A05)), C18M.A00(2071));
                    AbstractC22359AkK.A1Q(C273418w.A0A(c23102Ax93.A06), c28051Cd);
                }
                try {
                    FbUserSession fbUserSession = c23102Ax93.A03;
                    c23102Ax93.A00.getApplicationContext();
                    AbstractC1519679d abstractC1519679d = (AbstractC1519679d) C1O9.A02(fbUserSession).A06(C99824lL.A02(AbstractC93734aB.A0U(), new C84803wu(BIY.class, "FetchOrCreateQRLinkMutation", null, null, "fbandroid", -600648844, 0, 3470753823L, 3470753823L, false, true))).get(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
                    objA0t = (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, BIX.class, -529928904, 998678964)) == null) ? 0 : ht4A0J.A0t(-1624656333);
                    if (objA0t != 0) {
                        AbstractC22363AkO.A1X(GLO.A00((GLO) C273418w.A0D(c23102Ax93.A05)), C18M.A00(2032), objA0t);
                        return objA0t;
                    }
                    return objA0t;
                } catch (InterruptedException e) {
                    C18960nH.A0Q("QrCodeViewModel", e, "Error generating QR hash");
                    return null;
                } catch (ExecutionException e2) {
                    C18960nH.A0Q("QrCodeViewModel", e2, "Error generating QR hash");
                    return null;
                } catch (TimeoutException e3) {
                    C18960nH.A0Q("QrCodeViewModel", e3, "Error generating QR hash");
                    return null;
                }
            case 46:
                c0ay = C0AY.A02;
                int i4 = c22589Ao8.A00;
                i2 = 1;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    if (((Boolean) objA00).booleanValue()) {
                        AbstractC22352AkD.A1Q(c22589Ao8.A01);
                    }
                    return C0Es.A00;
                }
                messengerQpBottomSheetFragment = (MessengerQpBottomSheetFragment) A00(objA00, c22589Ao8);
                CHG chg = MigBottomSheetDialogFragment.A00;
                c23q = messengerQpBottomSheetFragment.A01;
                if (c23q != null) {
                    l = messengerQpBottomSheetFragment.A1g().A03;
                    InterstitialTrigger interstitialTrigger2 = messengerQpBottomSheetFragment.A00;
                    if (interstitialTrigger2 != null) {
                        InterstitialTriggerContext interstitialTriggerContext = interstitialTrigger2.A01;
                        strA00 = interstitialTriggerContext != null ? interstitialTriggerContext.A00("client_context_id") : null;
                        context = messengerQpBottomSheetFragment.getContext();
                        if (context == null) {
                            throw AnonymousClass001.A0O();
                        }
                        interstitialTrigger = messengerQpBottomSheetFragment.A00;
                        if (interstitialTrigger != null) {
                            C4H6 c4h6A01 = c23q.A01(context, interstitialTrigger.A01, l, strA00);
                            c22589Ao8.A00 = i2;
                            objA00 = C5L7.A00(c4h6A01, c22589Ao8);
                            if (objA00 == c0ay) {
                                return c0ay;
                            }
                            if (((Boolean) objA00).booleanValue()) {
                            }
                            return C0Es.A00;
                        }
                    }
                    C24750yX.A0O("trigger");
                    throw C0RU.createAndThrow();
                }
                C24750yX.A0O("quickPromotionMsysManager");
                throw C0RU.createAndThrow();
            case 47:
                c0ay = C0AY.A02;
                int i5 = c22589Ao8.A00;
                i2 = 1;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    if (((Boolean) objA00).booleanValue()) {
                    }
                    return C0Es.A00;
                }
                messengerQpBottomSheetFragment = (MessengerQpBottomSheetFragment) A00(objA00, c22589Ao8);
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                c23q = messengerQpBottomSheetFragment.A01;
                if (c23q != null) {
                    l = messengerQpBottomSheetFragment.A1g().A04;
                    InterstitialTrigger interstitialTrigger3 = messengerQpBottomSheetFragment.A00;
                    if (interstitialTrigger3 != null) {
                        InterstitialTriggerContext interstitialTriggerContext2 = interstitialTrigger3.A01;
                        strA00 = interstitialTriggerContext2 != null ? interstitialTriggerContext2.A00("client_context_id") : null;
                        context = messengerQpBottomSheetFragment.getContext();
                        if (context == null) {
                            throw AnonymousClass001.A0O();
                        }
                        interstitialTrigger = messengerQpBottomSheetFragment.A00;
                        if (interstitialTrigger != null) {
                        }
                    }
                    C24750yX.A0O("trigger");
                    throw C0RU.createAndThrow();
                }
                C24750yX.A0O("quickPromotionMsysManager");
                throw C0RU.createAndThrow();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                if (c22589Ao8.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C23079Awk c23079Awk = (C23079Awk) A00(objA00, c22589Ao8);
                C273418w.A0G(c23079Awk.A04);
                FbUserSession fbUserSession2 = c23079Awk.A00;
                C24750yX.A0G(fbUserSession2, 1);
                C27340Csz c27340Csz = (C27340Csz) AbstractC22359AkK.A0y(fbUserSession2, 82736);
                InterfaceC880948m interfaceC880948m = c27340Csz.A05;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
                c27340Csz.A05 = AbstractC42681u7.A02(null, null, new C22411AlB(c27340Csz, null, 12), AbstractC93754aD.A10(), 3);
                return C0Es.A00;
            default:
                objA0t = C0AY.A02;
                int i6 = c22589Ao8.A00;
                if (i6 == 0) {
                    MsgrQuicksnapArchiveGridFragment msgrQuicksnapArchiveGridFragment = (MsgrQuicksnapArchiveGridFragment) A00(objA00, c22589Ao8);
                    C0WF c0wf = ((C23082Awn) msgrQuicksnapArchiveGridFragment.A0A.getValue()).A09;
                    C22418AlI c22418AlI = new C22418AlI(msgrQuicksnapArchiveGridFragment, 3);
                    c22589Ao8.A00 = 1;
                    break;
                } else {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                }
                throw AbstractC22352AkD.A0t();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:195:0x019e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A08(Object obj, C22589Ao8 c22589Ao8, int i) {
        C0AY c0ay;
        Object objRepeatOnLifecycle;
        switch (i) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C0AY c0ay2 = C0AY.A02;
                int i2 = c22589Ao8.A00;
                if (i2 == 0) {
                    C0AX.A01(obj);
                    c22589Ao8.A00 = 1;
                    if (AbstractC43451vZ.A01(c22589Ao8, 2000L) == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                ((C2JG) c22589Ao8.A01).A02();
                return C0Es.A00;
            case 34:
                C0AY c0ay3 = C0AY.A02;
                int i3 = c22589Ao8.A00;
                if (i3 == 0) {
                    PrivacyShortcutsSetting privacyShortcutsSetting = (PrivacyShortcutsSetting) A00(obj, c22589Ao8);
                    C0WF c0wf = privacyShortcutsSetting.A05.A08;
                    ECU ecu = new ECU(privacyShortcutsSetting, 2);
                    c22589Ao8.A00 = 1;
                    if (c0wf.collect(ecu, c22589Ao8) == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C0AY c0ay4 = C0AY.A02;
                int i4 = c22589Ao8.A00;
                if (i4 == 0) {
                    PrivacyCheckupSettingRow privacyCheckupSettingRow = (PrivacyCheckupSettingRow) A00(obj, c22589Ao8);
                    C0WF c0wf2 = privacyCheckupSettingRow.A05.A08;
                    C22412AlC c22412AlCA00 = C22412AlC.A00(privacyCheckupSettingRow, 130);
                    c22589Ao8.A00 = 1;
                    if (c0wf2.collect(c22412AlCA00, c22589Ao8) == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case 36:
                C0AY c0ay5 = C0AY.A02;
                int i5 = c22589Ao8.A00;
                if (i5 == 0) {
                    C25711C6i c25711C6i = (C25711C6i) A00(obj, c22589Ao8);
                    C0WF c0wf3 = ((PrivacyCheckupSummaryViewModel) c25711C6i.A06.getValue()).A06;
                    C22412AlC c22412AlCA002 = C22412AlC.A00(c25711C6i, 131);
                    c22589Ao8.A00 = 1;
                    if (c0wf3.collect(c22412AlCA002, c22589Ao8) == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C0AY c0ay6 = C0AY.A02;
                int i6 = c22589Ao8.A00;
                if (i6 == 0) {
                    C25711C6i c25711C6i2 = (C25711C6i) A00(obj, c22589Ao8);
                    InterfaceC12090Wz interfaceC12090Wz = ((PrivacyCheckupSummaryViewModel) c25711C6i2.A06.getValue()).A04;
                    C22412AlC c22412AlCA003 = C22412AlC.A00(c25711C6i2, 132);
                    c22589Ao8.A00 = 1;
                    if (interfaceC12090Wz.collect(c22412AlCA003, c22589Ao8) == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C0AY c0ay7 = C0AY.A02;
                int i7 = c22589Ao8.A00;
                if (i7 == 0) {
                    C25711C6i c25711C6i3 = (C25711C6i) A00(obj, c22589Ao8);
                    InterfaceC12090Wz interfaceC12090Wz2 = ((PrivacyCheckupSummaryViewModel) c25711C6i3.A06.getValue()).A05;
                    C22418AlI c22418AlI = new C22418AlI(c25711C6i3, 0);
                    c22589Ao8.A00 = 1;
                    if (interfaceC12090Wz2.collect(c22418AlI, c22589Ao8) == c0ay7) {
                        return c0ay7;
                    }
                } else {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c0ay = C0AY.A02;
                int i8 = c22589Ao8.A00;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment = (Fragment) A00(obj, c22589Ao8);
                Lifecycle.State state = Lifecycle.State.STARTED;
                C22380Akg c22380Akg = new C22380Akg(fragment, null, 44);
                c22589Ao8.A00 = 1;
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c22380Akg, c22589Ao8);
                if (objRepeatOnLifecycle == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C0AY c0ay8 = C0AY.A02;
                int i9 = c22589Ao8.A00;
                if (i9 == 0) {
                    PrivacyCheckupSummaryViewModel privacyCheckupSummaryViewModel = (PrivacyCheckupSummaryViewModel) A00(obj, c22589Ao8);
                    C27637Cz4 c27637Cz4 = privacyCheckupSummaryViewModel.A01;
                    c27637Cz4.A01();
                    C0WF c0wf4 = c27637Cz4.A08;
                    C22418AlI c22418AlI2 = new C22418AlI(privacyCheckupSummaryViewModel, 1);
                    c22589Ao8.A00 = 1;
                    if (c0wf4.collect(c22418AlI2, c22589Ao8) == c0ay8) {
                        return c0ay8;
                    }
                } else {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c0ay = C0AY.A02;
                int i10 = c22589Ao8.A00;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                QrCodeBottomSheetFragment qrCodeBottomSheetFragment = (QrCodeBottomSheetFragment) A00(obj, c22589Ao8);
                CHG chg = MigBottomSheetDialogFragment.A00;
                boolean zA1S = AnonymousClass001.A1S(qrCodeBottomSheetFragment.A03);
                c22589Ao8.A00 = 1;
                objRepeatOnLifecycle = qrCodeBottomSheetFragment.A1e(c22589Ao8, zA1S);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c0ay = C0AY.A02;
                int i11 = c22589Ao8.A00;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                QrCodeFragment qrCodeFragment = (QrCodeFragment) A00(obj, c22589Ao8);
                c22589Ao8.A00 = 1;
                objRepeatOnLifecycle = QrCodeFragment.A01(qrCodeFragment, c22589Ao8);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            default:
                return A07(obj, c22589Ao8, i);
        }
    }

    @NeverInline
    public static void A09(Object obj, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C22589Ao8(obj, null, i), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i;
        int i2 = this.f978$t;
        Object obj2 = this.A01;
        switch (i2) {
            case 0:
                i = 0;
                break;
            case 1:
                i = 1;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            case 5:
                i = 5;
                break;
            case 6:
                i = 6;
                break;
            case 7:
                i = 7;
                break;
            case 8:
                i = 8;
                break;
            case 9:
                i = 9;
                break;
            case 10:
                i = 10;
                break;
            case 11:
                i = 11;
                break;
            case 12:
                i = 12;
                break;
            case 13:
                i = 13;
                break;
            case 14:
                i = 14;
                break;
            case 15:
                i = 15;
                break;
            case 16:
                i = 16;
                break;
            case 17:
                i = 17;
                break;
            case 18:
                i = 18;
                break;
            case 19:
                i = 19;
                break;
            case 20:
                i = 20;
                break;
            case 21:
                i = 21;
                break;
            case 22:
                i = 22;
                break;
            case 23:
                i = 23;
                break;
            case 24:
                i = 24;
                break;
            case 25:
                i = 25;
                break;
            case 26:
                i = 26;
                break;
            case 27:
                i = 27;
                break;
            case 28:
                i = 28;
                break;
            case 29:
                i = 29;
                break;
            case 30:
                i = 30;
                break;
            case 31:
                i = 31;
                break;
            case 32:
                i = 32;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                i = 33;
                break;
            case 34:
                i = 34;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                i = 35;
                break;
            case 36:
                i = 36;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                i = 37;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                i = 38;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                i = 39;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                i = 40;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                i = 41;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                i = 42;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                i = 43;
                break;
            case 44:
                i = 44;
                break;
            case 45:
                i = 45;
                break;
            case 46:
                i = 46;
                break;
            case 47:
                i = 47;
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                i = 48;
                break;
            default:
                i = 49;
                break;
        }
        return new C22589Ao8(obj2, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22589Ao8) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:324:0x0238, code lost:
    
        if (p000X.AbstractC42681u7.A00(r12, r3, r0) == r6) goto L325;
     */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0216 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x023a A[PHI: r6
      0x023a: PHI (r6v6 java.lang.Object) = (r6v3 java.lang.Object), (r6v7 java.lang.Object) binds: [B:324:0x0238, B:317:0x0214] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:444:0x04e4 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C0AY c0ay;
        Object objCollect;
        Object objA00;
        C0AY c0ay2;
        int i = this.f978$t;
        switch (i) {
            case 0:
                c0ay = C0AY.A02;
                int i2 = this.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C23097Ax3 c23097Ax3 = (C23097Ax3) A00(obj, this);
                InterfaceC17500kW interfaceC17500kW = c23097Ax3.A07.A04;
                C22412AlC c22412AlCA00 = C22412AlC.A00(c23097Ax3, 114);
                this.A00 = 1;
                objCollect = interfaceC17500kW.collect(c22412AlCA00, this);
                if (objCollect == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 1:
                return A05(obj, this);
            case 2:
                c0ay = C0AY.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C23097Ax3 c23097Ax32 = (C23097Ax3) A00(obj, this);
                InterfaceC17500kW interfaceC17500kW2 = ((AddYoursPromptEditSettingsRepositoryImpl) C273418w.A0D(c23097Ax32.A06)).A02;
                C22412AlC c22412AlCA002 = C22412AlC.A00(c23097Ax32, 115);
                this.A00 = 1;
                objCollect = interfaceC17500kW2.collect(c22412AlCA002, this);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 3:
                return A04(obj, this);
            case 4:
                return A02(obj, this);
            case 5:
                return A03(obj, this);
            case 6:
                c0ay = C0AY.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                C30318EHz c30318EHz = (C30318EHz) this.A01;
                InterfaceC17500kW interfaceC17500kW3 = ((AvatarConfigRepository) c30318EHz.A06.A00.get()).A05;
                C22412AlC c22412AlC = new C22412AlC(c30318EHz, 118);
                this.A00 = 1;
                objCollect = interfaceC17500kW3.collect(c22412AlC, this);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 7:
                c0ay = C0AY.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                C30318EHz c30318EHz2 = (C30318EHz) this.A01;
                InterfaceC17500kW interfaceC17500kW4 = ((AvatarConfigRepository) c30318EHz2.A06.A00.get()).A06;
                C22412AlC c22412AlC2 = new C22412AlC(c30318EHz2, 119);
                this.A00 = 1;
                objCollect = interfaceC17500kW4.collect(c22412AlC2, this);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 8:
                c0ay = C0AY.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                C22627Aop c22627Aop = (C22627Aop) ((C30318EHz) this.A01).A07.A00.get();
                this.A00 = 1;
                if (c22627Aop.A06.getAndSet(true) || (objCollect = ((AvatarArtifactRepository) c22627Aop.A02.A00.get()).A03(C22626Aoo.A00, ((FbUserSessionImpl) c22627Aop.A00).A00, null, this, new String[0])) != c0ay) {
                    objCollect = C0Es.A00;
                }
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 9:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                C30318EHz c30318EHz3 = (C30318EHz) this.A01;
                InterfaceC17500kW interfaceC17500kW5 = ((C22627Aop) c30318EHz3.A07.A00.get()).A09;
                C22412AlC c22412AlC3 = new C22412AlC(c30318EHz3, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                this.A00 = 1;
                objCollect = interfaceC17500kW5.collect(c22412AlC3, this);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 10:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                InterfaceC30115E9b interfaceC30115E9b = ((C30318EHz) this.A01).A00;
                if (interfaceC30115E9b == null) {
                    return null;
                }
                interfaceC30115E9b.CO4();
                return C0Es.A00;
            case 11:
                c0ay = C0AY.A02;
                int i8 = this.A00;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                Object obj2 = this.A01;
                this.A00 = 1;
                objCollect = AbstractC42681u7.A00(this, AbstractC43031uk.A00(), new C22589Ao8(obj2, null, 10));
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 12:
                C0AY c0ay3 = C0AY.A02;
                int i9 = this.A00;
                if (i9 == 0) {
                    C72 c72 = (C72) A00(obj, this);
                    C0WF c0wf = ((C23147Axz) c72.A07.getValue()).A09;
                    C22412AlC c22412AlCA003 = C22412AlC.A00(c72, 121);
                    this.A00 = 1;
                    if (c0wf.collect(c22412AlCA003, this) == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case 13:
                c0ay = C0AY.A02;
                int i10 = this.A00;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment = (Fragment) A00(obj, this);
                Lifecycle.State state = Lifecycle.State.STARTED;
                C22380Akg c22380Akg = new C22380Akg(fragment, null, 25);
                this.A00 = 1;
                objCollect = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c22380Akg, this);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 14:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C23147Axz c23147Axz = (C23147Axz) A00(obj, this);
                c23147Axz.A00.observeForever(c23147Axz.A01);
                return C0Es.A00;
            case 15:
                C0AY c0ay4 = C0AY.A02;
                int i11 = this.A00;
                if (i11 == 0) {
                    C27793D4m c27793D4m = (C27793D4m) A00(obj, this);
                    MetaAiRepository metaAiRepository = (MetaAiRepository) C273418w.A0D(c27793D4m.A09);
                    MailboxThreadSourceKey mailboxThreadSourceKey = c27793D4m.A0B;
                    Context context = c27793D4m.A04;
                    this.A00 = 1;
                    obj = metaAiRepository.A02(context, mailboxThreadSourceKey, this);
                    if (obj == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                int i12 = ((ThreadThemeInfo) obj).A0O;
                C23052Aw7 c23052Aw7 = ((C27793D4m) this.A01).A01;
                if (c23052Aw7 != null) {
                    AbstractC165617oR.A11(c23052Aw7, i12);
                }
                return C0Es.A00;
            case 16:
                objA00 = C0AY.A02;
                int i13 = this.A00;
                if (i13 != 0) {
                    if (i13 == 1) {
                        C0AX.A01(obj);
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                MetaAiConversationStartersRepository metaAiConversationStartersRepository = (MetaAiConversationStartersRepository) ((C25694C4p) A00(obj, this)).A0I.getValue();
                CJF cjf = CJF.A03;
                this.A00 = 1;
                obj = metaAiConversationStartersRepository.A00(cjf, this);
                if (obj == objA00) {
                    return objA00;
                }
                AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
                C22380Akg c22380Akg2 = new C22380Akg(obj, this.A01, (InterfaceC09350Kg) null, 26);
                this.A00 = 2;
                break;
            case 17:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C25694C4p.A01((C25694C4p) A00(obj, this));
                return C0Es.A00;
            case 18:
                C0AY c0ay5 = C0AY.A02;
                int i14 = this.A00;
                if (i14 == 0) {
                    AbstractC142366lK abstractC142366lK = (AbstractC142366lK) A00(obj, this);
                    MetaAiRepository metaAiRepository2 = (MetaAiRepository) C273418w.A0D(abstractC142366lK.A04);
                    MailboxThreadSourceKey mailboxThreadSourceKey2 = abstractC142366lK.A07;
                    Context context2 = abstractC142366lK.A00;
                    this.A00 = 1;
                    obj = metaAiRepository2.A02(context2, mailboxThreadSourceKey2, this);
                    if (obj == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) obj;
                AbstractC142366lK abstractC142366lK2 = (AbstractC142366lK) this.A01;
                abstractC142366lK2.A01 = threadThemeInfo.A0W;
                abstractC142366lK2.A08 = AbstractC22352AkD.A0k(threadThemeInfo.A0O);
                abstractC142366lK2.A05();
                return C0Es.A00;
            case 19:
                C0AY c0ay6 = C0AY.A02;
                int i15 = this.A00;
                if (i15 == 0) {
                    C0AX.A01(obj);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, 400L) == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                C23065AwW.A00((C23065AwW) this.A01);
                return C0Es.A00;
            case 20:
                C0AY c0ay7 = C0AY.A02;
                int i16 = this.A00;
                if (i16 == 0) {
                    MessageDebugMenuFragment messageDebugMenuFragment = (MessageDebugMenuFragment) A00(obj, this);
                    C0WF c0wf2 = ((C23153Ay5) messageDebugMenuFragment.A05.getValue()).A06;
                    C22412AlC c22412AlCA004 = C22412AlC.A00(messageDebugMenuFragment, 122);
                    this.A00 = 1;
                    if (c0wf2.collect(c22412AlCA004, this) == c0ay7) {
                        return c0ay7;
                    }
                } else {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case 21:
                c0ay = C0AY.A02;
                int i17 = this.A00;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment2 = (Fragment) A00(obj, this);
                Lifecycle.State state2 = Lifecycle.State.STARTED;
                C22589Ao8 c22589Ao8 = new C22589Ao8(fragment2, null, 20);
                this.A00 = 1;
                objCollect = RepeatOnLifecycleKt.repeatOnLifecycle(fragment2, state2, c22589Ao8, this);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 22:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                ((CYC) A00(obj, this)).A01();
                return C0Es.A00;
            case 23:
                c0ay2 = C0AY.A02;
                int i18 = this.A00;
                if (i18 != 0) {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                MarketplaceMetaAIDataSourceUtil marketplaceMetaAIDataSourceUtil = MarketplaceMetaAIDataSourceUtil.A00;
                C25856CGy c25856CGy = (C25856CGy) this.A01;
                Context context3 = c25856CGy.A00;
                ThreadKey threadKey = c25856CGy.A03;
                C4JT c4jt = c25856CGy.A02;
                boolean zA1X = C18N.A1X(C1CO.A03(), 72343591615211577L);
                boolean zA1X2 = C18N.A1X(C1CO.A08(), 36326549921750164L);
                this.A00 = 1;
                objA00 = marketplaceMetaAIDataSourceUtil.A00(context3, c4jt, threadKey, this, zA1X, zA1X2);
                return objA00 != c0ay2 ? c0ay2 : objA00;
            case 24:
                c0ay2 = C0AY.A02;
                int i19 = this.A00;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                MarketplaceMetaAIDataSourceUtil marketplaceMetaAIDataSourceUtil2 = MarketplaceMetaAIDataSourceUtil.A00;
                C25856CGy c25856CGy2 = (C25856CGy) this.A01;
                FbUserSession fbUserSession = c25856CGy2.A01;
                Long lA0l = AbstractC22352AkD.A0l(c25856CGy2.A03.A0x());
                this.A00 = 1;
                objA00 = marketplaceMetaAIDataSourceUtil2.A01(fbUserSession, lA0l, this, 50);
                if (objA00 != c0ay2) {
                }
                break;
            case 25:
                return A01(obj, this);
            case 26:
                c0ay = C0AY.A02;
                int i20 = this.A00;
                if (i20 != 0) {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                CH0 ch0 = (CH0) A00(obj, this);
                InterfaceC17500kW interfaceC17500kWB5j = ch0.A03.B5j(ch0.A01);
                if (interfaceC17500kWB5j != null) {
                    InterfaceC17500kW interfaceC17500kWA01 = AbstractC07440Ax.A01(new C22479AmJ(AbstractC22359AkK.A15(interfaceC17500kWB5j), 15));
                    C43246KbY c43246KbY = new C43246KbY(ch0, 1);
                    this.A00 = 1;
                    objCollect = interfaceC17500kWA01.collect(c43246KbY, this);
                    if (objCollect == c0ay) {
                    }
                }
                return C0Es.A00;
            case 27:
                c0ay = C0AY.A02;
                int i21 = this.A00;
                if (i21 != 0) {
                    if (i21 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                WriteWithAiDialogFragment writeWithAiDialogFragment = (WriteWithAiDialogFragment) A00(obj, this);
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                C18A c18a = new C18A((InterfaceC17500kW) ((C23149Ay1) writeWithAiDialogFragment.A09.getValue()).A0I, 4);
                C22412AlC c22412AlCA005 = C22412AlC.A00(writeWithAiDialogFragment, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
                this.A00 = 1;
                objCollect = c18a.collect(c22412AlCA005, this);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 28:
                c0ay = C0AY.A02;
                int i22 = this.A00;
                if (i22 != 0) {
                    if (i22 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                WriteWithAiDialogFragment writeWithAiDialogFragment2 = (WriteWithAiDialogFragment) A00(obj, this);
                C33331bj c33331bj2 = BaseMigBottomSheetDialogFragment.A00;
                C18A c18a2 = new C18A((InterfaceC17500kW) ((C23149Ay1) writeWithAiDialogFragment2.A09.getValue()).A0H, 4);
                C22412AlC c22412AlCA006 = C22412AlC.A00(writeWithAiDialogFragment2, 126);
                this.A00 = 1;
                objCollect = c18a2.collect(c22412AlCA006, this);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 29:
                c0ay = C0AY.A02;
                int i23 = this.A00;
                if (i23 != 0) {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment3 = (Fragment) A00(obj, this);
                Lifecycle.State state3 = Lifecycle.State.CREATED;
                C22380Akg c22380Akg3 = new C22380Akg(fragment3, null, 32);
                this.A00 = 1;
                objCollect = RepeatOnLifecycleKt.repeatOnLifecycle(fragment3, state3, c22380Akg3, this);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 30:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                Da0 da0 = (Da0) A00(obj, this);
                ((C34663GdH) C273418w.A0D(da0.A01)).A00(da0.A00);
                return C0Es.A00;
            case 31:
                return A06(obj, this);
            case 32:
                c0ay = C0AY.A02;
                int i24 = this.A00;
                if (i24 != 0) {
                    if (i24 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C5L c5l = (C5L) A00(obj, this);
                C0WF c0wf3 = ((C27559CxY) C273418w.A0D(c5l.A0A)).A07;
                C22380Akg c22380Akg4 = new C22380Akg(c5l, null, 41);
                this.A00 = 1;
                objCollect = C0B1.A00(this, c22380Akg4, c0wf3);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            default:
                return A08(obj, this, i);
        }
    }
}
