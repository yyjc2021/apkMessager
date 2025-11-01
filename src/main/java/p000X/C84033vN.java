package p000X;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.expression.deeplinking.EffectDeepLinkingVideoPreviewFragment;
import com.facebook.expression.effect.profilecard.api.EffectProfileCardParams;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.accountswitch.SwitchAccountActivity;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.AdminAssistUpsellBottomSheet;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.chatcaptain.p036ui.ChatCaptainInviteBottomSheetFragment;
import com.facebook.messaging.communitymessaging.communitynickname.SetCommunityNicknameDialogFragment;
import com.facebook.messaging.communitymessaging.memberlist.extradata.RequestToJoinChatInfo;
import com.facebook.messaging.communitymessaging.memberlist.extradata.RequestToJoinVersion;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import com.facebook.messaging.communitymessaging.notify.analytics.CommunityMessagingNotificationsLoggerModel;
import com.facebook.messaging.contactacquisition.GmailAcquisitionBottomSheetDialogFragment;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.groups.create.CreateGroupFragmentDialog;
import com.facebook.messaging.groups.create.model.CreateGroupFragmentParams;
import com.facebook.messaging.inbox.jewel.data.JewelDataProvider;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.msys.thread.fragment.MsysThreadViewActivity;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.navigation.plugins.inboxfolder.navigation.InboxFolderNavigationImplementation;
import com.facebook.messaging.qrcode.fragments.fullscreenfragment.QrCodeFragment;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadViewMessagesInitParams;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.messaging.threadview.summary.bottomsheet.MetaAiThreadSummaryBottomSheet;
import com.facebook.messaging.wellbeing.ondevicenudity.userconsent.view.NudityProtectionDefaultOnNuxFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p104rp.platform.metaai.messenger.MessengerMetaAiRealTimeSessionController;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.rsys.metaaivoicestate.api.gen.PsiToolData;
import com.facebook.rtc.screenshare.casttofriends.CastToFriendsDialog;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.3vN */
/* loaded from: classes3.dex */
public final class C84033vN {
    public final C0M4 A00 = new C271918d(67683);
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A08;

    public C84033vN() {
        this.A07 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 83040);
        this.A01 = new C271918d(147910);
        this.A03 = new C271918d(477);
        this.A02 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 67053);
        this.A08 = new C271818c(82554);
        this.A04 = new C271818c(67762);
        this.A06 = new C271818c(83029);
        this.A05 = new C271818c(67758);
    }

    public static long A00(Intent intent, String str) {
        Long lA0g;
        String stringExtra = intent.getStringExtra(str);
        if (stringExtra == null || (lA0g = AbstractC18180ln.A0g(stringExtra)) == null) {
            return 0L;
        }
        return lA0g.longValue();
    }

    private void A01(Context context, Intent intent, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, EnumC28021Bz enumC28021Bz, EnumC25905CJd enumC25905CJd) {
        C22367AkT c22367AkTA0G = C18O.A0G();
        if (c22367AkTA0G != null) {
            String stringExtra = intent.getStringExtra("session_bot_id");
            if (stringExtra != null) {
                C0M4 c0m4 = this.A04;
                if (!((C34781ei) c0m4.get()).A1T(stringExtra)) {
                    ThreadKey threadKeyA0K = ThreadKey.A0K(Long.parseLong(stringExtra), Long.parseLong(((FbUserSessionImpl) fbUserSession).A02));
                    c0m4.get();
                    boolean zA0Y = C34781ei.A0Y(fbUserSession);
                    C2ON c2on = C2ON.A0l;
                    if (zA0Y) {
                        c22367AkTA0G.A0K(context, c2on, threadKeyA0K, null, null, false);
                        return;
                    } else {
                        c22367AkTA0G.A0Q(c2on, interfaceC875145m, threadKeyA0K, null, null, false);
                        return;
                    }
                }
            }
            c22367AkTA0G.A0D(context, c0x0, null, enumC25905CJd, null, enumC28021Bz.toString(), null, false);
        }
    }

    private void A02(final Context context, String str, final String str2, final String str3, final boolean z) {
        C37893Hzj c37893Hzj = new C37893Hzj(context);
        c37893Hzj.A0A(str);
        c37893Hzj.A05(new DialogInterface.OnClickListener() { // from class: X.4Ve
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                Context context2 = context;
                String str4 = str2;
                String str5 = str3;
                boolean z2 = z;
                C28051Cd c28051Cd = SwitchAccountActivity.A0G;
                AbstractC10200Or.A09(context2, C18N.A0E(context2, SwitchAccountActivity.class).putExtra("extra_account_switch_redirect_source", str5).putExtra("silent_switch_account", z2).putExtra("extra_account_switch_target_uid", str4));
            }
        }, 2132021630);
        c37893Hzj.A04(null, 2132021593);
        c37893Hzj.A01();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1225:0x0347 A[PHI: r5
      0x0347: PHI (r5v159 java.lang.String) = (r5v158 java.lang.String), (r5v168 java.lang.String) binds: [B:1211:0x02f6, B:1213:0x02fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1275:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:1278:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:1281:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:1291:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:1302:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:1306:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:1328:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:1335:0x0731  */
    /* JADX WARN: Removed duplicated region for block: B:1338:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:1352:0x07b7  */
    /* JADX WARN: Removed duplicated region for block: B:1363:0x0808  */
    /* JADX WARN: Removed duplicated region for block: B:1373:0x0866  */
    /* JADX WARN: Removed duplicated region for block: B:1392:0x0909  */
    /* JADX WARN: Removed duplicated region for block: B:1411:0x09c0  */
    /* JADX WARN: Removed duplicated region for block: B:1417:0x0a17  */
    /* JADX WARN: Removed duplicated region for block: B:1429:0x0a78  */
    /* JADX WARN: Removed duplicated region for block: B:1450:0x0b64  */
    /* JADX WARN: Removed duplicated region for block: B:1465:0x0bd7  */
    /* JADX WARN: Removed duplicated region for block: B:1470:0x0c0c  */
    /* JADX WARN: Removed duplicated region for block: B:1477:0x0c37  */
    /* JADX WARN: Removed duplicated region for block: B:1495:0x0cdf  */
    /* JADX WARN: Removed duplicated region for block: B:1510:0x0db7  */
    /* JADX WARN: Removed duplicated region for block: B:1518:0x0deb  */
    /* JADX WARN: Removed duplicated region for block: B:1521:0x0e16  */
    /* JADX WARN: Removed duplicated region for block: B:1530:0x0ec7  */
    /* JADX WARN: Removed duplicated region for block: B:1681:0x1462  */
    /* JADX WARN: Removed duplicated region for block: B:1682:0x1465  */
    /* JADX WARN: Removed duplicated region for block: B:1684:0x146d  */
    /* JADX WARN: Removed duplicated region for block: B:1711:0x14e9  */
    /* JADX WARN: Removed duplicated region for block: B:1797:0x17bb  */
    /* JADX WARN: Removed duplicated region for block: B:1808:0x182c  */
    /* JADX WARN: Removed duplicated region for block: B:2055:0x1cb6  */
    /* JADX WARN: Removed duplicated region for block: B:2099:0x1e8c  */
    /* JADX WARN: Removed duplicated region for block: B:2104:0x1ea0  */
    /* JADX WARN: Removed duplicated region for block: B:2107:0x1eaa  */
    /* JADX WARN: Removed duplicated region for block: B:2110:0x1eb7  */
    /* JADX WARN: Removed duplicated region for block: B:2115:0x1ec5  */
    /* JADX WARN: Removed duplicated region for block: B:2119:0x1ed3  */
    /* JADX WARN: Removed duplicated region for block: B:2130:0x1ef4  */
    /* JADX WARN: Removed duplicated region for block: B:2133:0x1f2a  */
    /* JADX WARN: Removed duplicated region for block: B:2137:0x1f3a A[PHI: r6 r8
      0x1f3a: PHI (r6v5 java.lang.String) = (r6v8 java.lang.String), (r6v9 java.lang.String) binds: [B:2136:0x1f38, B:2134:0x1f34] A[DONT_GENERATE, DONT_INLINE]
      0x1f3a: PHI (r8v4 java.lang.String) = (r8v7 java.lang.String), (r8v8 java.lang.String) binds: [B:2136:0x1f38, B:2134:0x1f34] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:2139:0x1f42 A[PHI: r6 r8
      0x1f42: PHI (r6v7 java.lang.String) = (r6v5 java.lang.String), (r6v8 java.lang.String) binds: [B:2138:0x1f40, B:2136:0x1f38] A[DONT_GENERATE, DONT_INLINE]
      0x1f42: PHI (r8v6 java.lang.String) = (r8v4 java.lang.String), (r8v7 java.lang.String) binds: [B:2138:0x1f40, B:2136:0x1f38] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:2142:0x1f6d  */
    /* JADX WARN: Removed duplicated region for block: B:2145:0x1f7c  */
    /* JADX WARN: Removed duplicated region for block: B:2146:0x1f7f  */
    /* JADX WARN: Removed duplicated region for block: B:2165:0x1fb4  */
    /* JADX WARN: Removed duplicated region for block: B:2172:0x1fca  */
    /* JADX WARN: Removed duplicated region for block: B:2174:0x1fcf  */
    /* JADX WARN: Removed duplicated region for block: B:2176:0x1fd6  */
    /* JADX WARN: Removed duplicated region for block: B:2230:0x1eb9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2232:0x1ee0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2252:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Class, java.lang.String, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r11v11, types: [com.facebook.privacy.zone.policy.ZonePolicy, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v21, types: [X.SXz, com.meta.metaai.imagine.model.ImagineSource, java.lang.String, java.util.Map] */
    /* JADX WARN: Type inference failed for: r18v14, types: [X.8jA] */
    /* JADX WARN: Type inference failed for: r18v17, types: [X.CO8] */
    /* JADX WARN: Type inference failed for: r18v20, types: [X.8jA] */
    /* JADX WARN: Type inference failed for: r18v21, types: [X.8jA] */
    /* JADX WARN: Type inference failed for: r19v15, types: [com.facebook.messaging.communitymessaging.model.CommunityMessagingCommunityType] */
    /* JADX WARN: Type inference failed for: r19v18, types: [X.Pj8] */
    /* JADX WARN: Type inference failed for: r19v21, types: [com.facebook.messaging.communitymessaging.model.CommunityMessagingCommunityType] */
    /* JADX WARN: Type inference failed for: r19v22, types: [com.facebook.messaging.communitymessaging.model.CommunityMessagingCommunityType] */
    /* JADX WARN: Type inference failed for: r19v32, types: [com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType] */
    /* JADX WARN: Type inference failed for: r20v22, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r20v29, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r21v12, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r21v18, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r21v19, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r21v24, types: [X.EA6] */
    /* JADX WARN: Type inference failed for: r21v25, types: [X.EA6] */
    /* JADX WARN: Type inference failed for: r22v1, types: [X.EA6] */
    /* JADX WARN: Type inference failed for: r22v12, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r22v18, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r22v19, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r22v22, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r23v10, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r23v11, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r23v6, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r29v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v284, types: [X.Cuq] */
    /* JADX WARN: Type inference failed for: r2v302, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v316, types: [android.content.DialogInterface$OnClickListener] */
    /* JADX WARN: Type inference failed for: r2v329, types: [X.119] */
    /* JADX WARN: Type inference failed for: r2v341, types: [X.119] */
    /* JADX WARN: Type inference failed for: r2v352, types: [X.4CP] */
    /* JADX WARN: Type inference failed for: r2v359 */
    /* JADX WARN: Type inference failed for: r2v360, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r2v368, types: [android.content.DialogInterface$OnClickListener] */
    /* JADX WARN: Type inference failed for: r2v533 */
    /* JADX WARN: Type inference failed for: r3v15, types: [X.3qi, X.6Hr, com.facebook.presence.api.model.Note] */
    /* JADX WARN: Type inference failed for: r4v121, types: [X.OT8] */
    /* JADX WARN: Type inference failed for: r4v152, types: [X.04y] */
    /* JADX WARN: Type inference failed for: r4v161, types: [X.Cuc] */
    /* JADX WARN: Type inference failed for: r5v183 */
    /* JADX WARN: Type inference failed for: r5v184 */
    /* JADX WARN: Type inference failed for: r5v23, types: [X.04y] */
    /* JADX WARN: Type inference failed for: r5v56, types: [X.Jnv] */
    /* JADX WARN: Type inference failed for: r6v19, types: [X.Hzj, X.Jnv] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(final Activity activity, Intent intent, final ViewGroup viewGroup, C0X0 c0x0, final FbUserSession fbUserSession, final C84083vS c84083vS) throws Exception {
        ThreadKey threadKey;
        ConcurrentLinkedQueue concurrentLinkedQueue;
        String str;
        Bundle extras;
        C84103vV c84103vV;
        boolean booleanExtra;
        CommunityMessagingJoinFlowEntrypoint communityMessagingJoinFlowEntrypoint;
        Uri data;
        String queryParameter;
        int length;
        int i;
        Pj8 pj8;
        String queryParameter2;
        int length2;
        int i2;
        Pj8 pj82;
        String stringExtra;
        String strA00;
        String string;
        String queryParameter3;
        String queryParameter4;
        C6H c6h;
        InterfaceC875145m interfaceC875145mA00;
        Integer num;
        ThreadKey threadKeyA0A;
        C09Z metaAiThreadSummaryBottomSheet;
        String str2;
        List listA0p;
        String[] strArr;
        Integer num2;
        FN1 fn1;
        String stringExtra2;
        int i3;
        ?? r5;
        ThreadKey threadKeyA00;
        CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModel;
        ThreadKey threadKeyA0Q;
        String stringExtra3;
        ThreadKey threadKey2;
        String stringExtra4;
        Uri data2;
        Integer num3;
        ThreadKey threadKey3;
        Uri data3;
        DB8 db8;
        long jA00;
        long jA002;
        String str3;
        String stringExtra5;
        boolean booleanExtra2;
        long jA003;
        int intExtra;
        CommunityMessagingJoinFlowEntrypoint communityMessagingJoinFlowEntrypoint2;
        DB8 db82;
        C4Wc c4Wc;
        long jA004;
        long jA005;
        boolean booleanExtra3;
        Uri uriA04;
        GTB gtb;
        Pj8 pj83;
        String stringExtra6;
        String stringExtra7;
        String stringExtra8;
        EffectProfileCardParams effectProfileCardParams;
        EffectItem effectItem;
        PendingIntent pendingIntent;
        NavigationTrigger navigationTriggerA03;
        EnumC28021Bz enumC28021BzA01;
        boolean z;
        Object next;
        C22367AkT c22367AkTA0G;
        C1C7.A04(C18O.A0C().A02(), 16694);
        ThreadKey threadKeyA002 = C40991qj.A00(intent);
        final int i4 = 0;
        boolean booleanExtra4 = intent.getBooleanExtra("from_notification", false);
        if (booleanExtra4 && (c22367AkTA0G = C18O.A0G()) != null) {
            c22367AkTA0G.A0P(c0x0);
        }
        String strA002 = C18M.A00(373);
        if (intent.hasExtra(strA002)) {
            String stringExtra9 = intent.getStringExtra(strA002);
            if ("text".equals(stringExtra9)) {
                AbstractC44921yC.A00(viewGroup);
                C22367AkT c22367AkTA0G2 = C18O.A0G();
                if (c22367AkTA0G2 != null) {
                    c22367AkTA0G2.A0F(activity, c0x0, EnumC28021Bz.A1b.toString());
                }
                threadKey = threadKeyA002;
            } else if ("voice".equals(stringExtra9)) {
                C272118f.A01(67774);
                threadKey = threadKeyA002;
                A01(activity, intent, c0x0, fbUserSession, AbstractC44921yC.A00(viewGroup), EnumC28021Bz.A1f, C18N.A1X(C1CO.A0B(fbUserSession, 0), 36323964354384946L) ? EnumC25905CJd.A04 : EnumC25905CJd.A03);
            } else {
                threadKey = threadKeyA002;
                if ("camera".equals(stringExtra9)) {
                    try {
                        long j = Long.parseLong(((FbUserSessionImpl) fbUserSession).A02);
                        this.A04.get();
                        ThreadKey threadKeyA0K = ThreadKey.A0K(Long.parseLong(C34781ei.A0E(fbUserSession)), j);
                        C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                        AbstractC27674Czj.A01(c0x0);
                        GJS gjs = MsysThreadViewActivity.A00;
                        C24750yX.A0G(threadKeyA0K, 1);
                        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                        Intent intentA01 = gjs.A01(activity, fbUserSession, threadKeyA0K, C35811gf.A02());
                        intentA01.putExtra("extra_open_camera", true);
                        activity.startActivity(intentA01);
                    } catch (Exception e) {
                        C18960nH.A0I("MainActivityIntentHandler", "Failed to parse user/bot id", e);
                    }
                }
            }
        } else {
            threadKey = threadKeyA002;
        }
        String stringExtra10 = intent.getStringExtra("jewel_dedup_id");
        if (stringExtra10 != null) {
            JewelDataProvider jewelDataProvider = (JewelDataProvider) C1C7.A04(fbUserSession, 82326);
            JewelDataProvider.A05(jewelDataProvider);
            if (C18N.A1X(C1CO.A0A(jewelDataProvider.A09), 36323646523920755L)) {
                Iterator it = AbstractC12100Xa.A11((Iterable) JewelDataProvider.A01(jewelDataProvider).A03.getValue()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (C24750yX.areEqual(((C5qI) ((C0BU) next).A01).A0B, stringExtra10)) {
                            break;
                        }
                    }
                }
                C0BU c0bu = (C0BU) next;
                if (c0bu != null) {
                    int i5 = c0bu.A00;
                    C5qI c5qI = (C5qI) c0bu.A01;
                    jewelDataProvider.A09(c5qI, D41.A00.A00(c5qI), i5, false);
                    if (jewelDataProvider.A0J.remove(c5qI.A0A)) {
                        JewelDataProvider.A06(jewelDataProvider);
                    }
                }
            }
        }
        if (intent.getBooleanExtra("open_jewel", false)) {
            C23378B5z c23378B5z = new C23378B5z();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putBoolean(C18M.A00(578), true);
            c23378B5z.setArguments(bundleA0G);
            C1ZS.A01(c84083vS.A01).A0D(c23378B5z, EnumC680738j.DEEPLINK);
            return;
        }
        boolean booleanExtra5 = intent.getBooleanExtra("open_inbox_drawer_folder", false);
        if (intent.getBooleanExtra("EXTRA_OPEN_MARKETPLACE_FOLDER", false)) {
            this.A01.get();
            C24750yX.A0G(fbUserSession, 1);
            c84083vS.A01(AbstractC33143Fkg.A00(activity, fbUserSession, CKX.A0I, false));
        } else if (booleanExtra5 && ((C41121qz) this.A06.get()).A05()) {
            this.A01.get();
            C4U0 c4u0 = new C4U0(c84083vS, this);
            C24750yX.A0G(fbUserSession, 1);
            C33660FtO c33660FtO = (C33660FtO) C1Y5.A00("com_facebook_messaging_navigation_plugins_interfaces_drawer_folder_navigation_HomeDrawerFolderNavigationInterfaceSpec", "AllChats", new Object[]{activity, fbUserSession, new C92394Ts(c4u0)});
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            G4x g4x = c33660FtO.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = g4x.A05;
            c1ye.A05("messaging.navigation.drawer.folder.navigation.HomeDrawerFolderNavigationInterfaceSpec", "hideDrawer");
            try {
                if (G4x.A00(g4x)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.inboxfolder.navigation.InboxFolderNavigationImplementation", "hideDrawer");
                    try {
                        try {
                            C1ZS.A01(g4x.A04.A02.A00.A00.A01).A0A();
                        } finally {
                        }
                    } catch (Exception e2) {
                        throw e2;
                    }
                }
                c1ye.A00();
                atomicIntegerA15.getAndIncrement();
                C1YE c1ye2 = g4x.A05;
                c1ye2.A05("messaging.navigation.drawer.folder.navigation.HomeDrawerFolderNavigationInterfaceSpec", "navigateToDrawerFolder");
                try {
                    if (G4x.A00(g4x)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye2.A04("messaging.navigation.inboxfolder.navigation.InboxFolderNavigationImplementation", "navigateToDrawerFolder");
                        try {
                            try {
                                InboxFolderNavigationImplementation inboxFolderNavigationImplementation = g4x.A04;
                                inboxFolderNavigationImplementation.A02.A00.A00.A01(AbstractC26426CdH.A00(inboxFolderNavigationImplementation.A00, inboxFolderNavigationImplementation.A01));
                            } catch (Exception e3) {
                                throw e3;
                            }
                        } finally {
                        }
                    }
                } finally {
                }
            } finally {
            }
        }
        if (intent.getBooleanExtra("show_campus_community_onboarding_flow", false)) {
            this.A08.get();
            if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36326021640772502L)) {
                this.A07.get();
                C24750yX.A0G(viewGroup, 3);
                InterfaceC875145m interfaceC875145mA002 = AbstractC44921yC.A00(viewGroup);
                C24750yX.A0G(interfaceC875145mA002, 1);
                interfaceC875145mA002.DA5(new B3f(), AbstractC22351AkC.A00(269));
            }
        }
        if (threadKeyA002 == null) {
            concurrentLinkedQueue = AbstractC84093vT.A00;
            if (!concurrentLinkedQueue.isEmpty() && (pendingIntent = (PendingIntent) concurrentLinkedQueue.remove()) != null) {
                pendingIntent.send();
            }
            if ("com.oculus.metacam.action.SCREENSHARE".equals(intent.getAction()) && C18N.A1X(C1CO.A08(), 36318720198522970L)) {
                AbstractC44921yC.A00(viewGroup).DA5(new CastToFriendsDialog(), "MainActivityIntentHandler");
            }
            if (intent.getBooleanExtra("EXTRA_ACCOUNT_SWITCH_WITH_NOTIFICATION_PENDING_INTENT", false)) {
                C4Di c4Di = c84083vS.A00;
                C1ZS c1zs = c84083vS.A01;
                c4Di.Cho(c1zs.A04, c1zs.A0D);
            }
            if (intent.getBooleanExtra(AbstractC165597oP.A00(312), false)) {
                EffectProfileCardParams effectProfileCardParams2 = (EffectProfileCardParams) intent.getParcelableExtra(AbstractC165597oP.A00(313));
                C4Di c4Di2 = c84083vS.A00;
                C1ZS c1zs2 = c84083vS.A01;
                c4Di2.D9R(c1zs2.A0U(), c1zs2.A0D, effectProfileCardParams2);
            }
            if (intent.getBooleanExtra("EXTRA_SHOW_QA_MANAGE_PRIVATE_REPLY", false)) {
                String stringExtra11 = intent.getStringExtra("EXTRA_IG_MERCHANT_FBID");
                String stringExtra12 = intent.getStringExtra("EXTRA_FB_PAGE_ID");
                C4Di c4Di3 = c84083vS.A00;
                C1ZS c1zs3 = c84083vS.A01;
                c4Di3.Cfv(c1zs3.A0U(), c1zs3.BH4(), stringExtra11, stringExtra12);
            }
            if (intent.getBooleanExtra("EXTRA_SHOW_AR_EFFECT_DEEP_LINKING_PREVIEW", false) && (effectProfileCardParams = (EffectProfileCardParams) intent.getParcelableExtra("EXTRA_SHOW_AR_EFFECT_DEEP_LINKING_PREVIEW_PARAMS")) != null && (effectItem = effectProfileCardParams.A00) != null) {
                InterfaceC875145m interfaceC875145mA003 = AbstractC44921yC.A00(viewGroup);
                String str4 = effectProfileCardParams.A01;
                C24750yX.A0G(interfaceC875145mA003, 1);
                EffectDeepLinkingVideoPreviewFragment effectDeepLinkingVideoPreviewFragment = new EffectDeepLinkingVideoPreviewFragment();
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putParcelable("EFFECT_ITEM_EXTRA", effectItem);
                bundleA0G2.putString("CRYPTO_HASH", str4);
                effectDeepLinkingVideoPreviewFragment.setArguments(bundleA0G2);
                interfaceC875145mA003.DA5(effectDeepLinkingVideoPreviewFragment, "DEEP_LINKING_PREVIEW_FRAGMENT");
            }
            if (intent.getBooleanExtra("community_admin_setup_general_chat", false)) {
                this.A07.get();
                C18O.A1L(fbUserSession, 0, viewGroup);
                C24750yX.A0G(c0x0, 4);
                String stringExtra13 = intent.getStringExtra("group_id");
                if (stringExtra13 != null && (stringExtra6 = intent.getStringExtra("community_id")) != null && (stringExtra7 = intent.getStringExtra("channel_creation_entry_point")) != null && (stringExtra8 = intent.getStringExtra("parent_surface")) != null) {
                    final C34820Gfu c34820GfuA01 = ((GDQ) AbstractC272018e.A07(activity, 82473)).A01(activity, 2132021125);
                    LEO leo = new LEO("com.bloks.www.bloks.communitymessaging.activation.chatcreation.createchannelaction", C05A.A0D(C18N.A17("fb_group_id", stringExtra13), C18N.A17("community_id", stringExtra6), C18N.A17(C18M.A00(344), "General chat"), C18N.A17("parent_surface", stringExtra8), C18N.A17("entry_point", stringExtra7)));
                    c34820GfuA01.ABM();
                    LEM.A00(activity, fbUserSession, new MYP() { // from class: X.4PY
                        @Override // p000X.MYP
                        public void A00() {
                            c34820GfuA01.DDQ();
                        }

                        @Override // p000X.MYP
                        public void A01(Throwable th) {
                            C24750yX.A0G(th, 0);
                            C18960nH.A0H("CommunityTabIntentHandlerDelegate", "Error while launching bloks cm create channel action", th);
                            c34820GfuA01.DDQ();
                        }
                    }, (LEM) C272118f.A01(131715), leo, C05A.A0E());
                }
            }
            if (intent.getBooleanExtra(ECE.A00(60), false)) {
                str = null;
            } else {
                String stringExtra14 = intent.getStringExtra("community_creation_entrypoint");
                C22724AqU c22724AqU = (C22724AqU) AbstractC272018e.A05(83048);
                if (stringExtra14 != null) {
                    switch (stringExtra14.hashCode()) {
                        case -1563284817:
                            if (!stringExtra14.equals("mc_global_gtm_active_senders_creators")) {
                                pj83 = Pj8.A0u;
                                break;
                            } else {
                                pj83 = Pj8.A0M;
                                break;
                            }
                        case -648634274:
                            if (stringExtra14.equals("mc_global_gtm_promode")) {
                                pj83 = Pj8.A0N;
                                break;
                            }
                            break;
                        case 658501095:
                            if (stringExtra14.equals("omnipicker")) {
                                pj83 = Pj8.A0O;
                                break;
                            }
                            break;
                        case 854465868:
                            if (stringExtra14.equals("qp_banner")) {
                                pj83 = Pj8.A0P;
                                break;
                            }
                            break;
                        case 1311213854:
                            if (stringExtra14.equals("group_chat_upgrades")) {
                                pj83 = Pj8.A0K;
                                break;
                            }
                            break;
                        case 1320116383:
                            if (stringExtra14.equals("ia_inbox")) {
                                pj83 = Pj8.A0L;
                                break;
                            }
                            break;
                        case 1322228586:
                            if (stringExtra14.equals("group_chat_settings")) {
                                pj83 = Pj8.A0J;
                                break;
                            }
                            break;
                    }
                    if (pj83 == Pj8.A0u) {
                        pj83 = Pj8.A0P;
                    }
                    c22724AqU.A03(new CommunityMessagingLoggerModel(null, pj83, null, null, null, null, "qp_banner", stringExtra14, "render_community_creation_sheet", "messenger", null, null));
                    String stringExtra15 = intent.getStringExtra("upgraded_from_group_thread_id");
                    String strA003 = AbstractC22351AkC.A00(144);
                    String stringExtra16 = intent.getStringExtra(strA003);
                    C272118f.A01(82554);
                    String strA004 = (stringExtra15 == null || !C18N.A1X(C1CO.A0B(fbUserSession, 0), 36324179099800946L)) ? stringExtra16 != null ? AbstractC22351AkC.A00(489) : "deeplink" : "group_chat_upgrades";
                    InterfaceC875145m interfaceC875145mA004 = AbstractC44921yC.A00(viewGroup);
                    Long lA0c = stringExtra15 == null ? null : C18O.A0c(stringExtra15);
                    Long lA0c2 = stringExtra16 == null ? null : C18O.A0c(stringExtra16);
                    str = null;
                    C24750yX.A0G(interfaceC875145mA004, 0);
                    Bundle bundleA0G3 = C18N.A0G();
                    bundleA0G3.putString(AbstractC22351AkC.A00(488), strA004);
                    if (lA0c != null) {
                        bundleA0G3.putLong("community_creation_nux_upgraded_from_group_thread_id", lA0c.longValue());
                    }
                    if (lA0c2 != null) {
                        bundleA0G3.putLong(strA003, lA0c2.longValue());
                    }
                    C23371B5r c23371B5r = new C23371B5r();
                    c23371B5r.setArguments(bundleA0G3);
                    interfaceC875145mA004.DA6(c23371B5r, C0RG.A01, AbstractC22351AkC.A00(285));
                    c23371B5r.A03 = null;
                    c23371B5r.A05 = null;
                }
            }
            if (intent.getBooleanExtra("open_broadcast_channel_directory", false)) {
                C23374B5v.A04(AbstractC44921yC.A00(viewGroup), EnumC28021Bz.A1r);
            }
            if (intent.getBooleanExtra("use_in_app_browser", false) && intent.getStringExtra("target_url") != null) {
                uriA04 = C0C4.A04(intent.getStringExtra("target_url"));
                gtb = (GTB) AbstractC272018e.A05(101283);
                if (gtb.A0G(uriA04, fbUserSession)) {
                    ((G9H) AbstractC272018e.A05(99785)).A00(activity, uriA04);
                } else {
                    gtb.A0D(activity, uriA04, fbUserSession, EnumC93794aH.A0R);
                }
            }
            if (intent.getBooleanExtra("member_chat_suggestion", false)) {
                String stringExtra17 = intent.getStringExtra("group_id");
                String stringExtra18 = intent.getStringExtra("community_id");
                AbstractC272018e.A05(82555);
                if (stringExtra17 != null) {
                    D03.A00(activity, AbstractC44921yC.A00(viewGroup), str, str, "qp_banner", ECE.A00(208), "qp_banner", stringExtra17, C18M.A00(128), stringExtra18 != null ? Long.parseLong(stringExtra18) : 0L).A01(fbUserSession);
                }
            }
            if (intent.getBooleanExtra("create_channel", false) && intent.getStringExtra("group_id") != null) {
                db82 = (DB8) this.A07.get();
                c4Wc = new C4Wc(c84083vS, this);
                C18O.A1L(fbUserSession, 0, viewGroup);
                C24750yX.A0G(c0x0, 4);
                jA004 = DB8.A00(intent, "group_id");
                jA005 = DB8.A00(intent, "community_id");
                booleanExtra3 = intent.getBooleanExtra("is_request_to_join_selected", false);
                if (jA004 <= 0 || jA005 > 0) {
                    DB8.A05(activity, fbUserSession, new DLH(activity, intent, viewGroup, c0x0, fbUserSession, c4Wc, db82, jA004, jA005, booleanExtra3), db82, (Executor) C272118f.A01(16398), jA004, jA005, false);
                }
            }
            if (intent.getBooleanExtra("community_chat_member_join", false) && intent.getStringExtra("group_id") != null && intent.getStringExtra("community_id") != null && intent.getStringExtra("community_chat_id") != null) {
                int intExtra2 = intent.getIntExtra("community_channel_invite_entrypoint", -1);
                CommunityMessagingJoinFlowEntrypoint communityMessagingJoinFlowEntrypoint3 = intExtra2 == -1 ? CommunityMessagingJoinFlowEntrypoint.values()[intExtra2] : null;
                String stringExtra19 = intent.getStringExtra("community_channel_invite_logging_entrypoint");
                AbstractC272018e.A05(163933);
                DAS dasA00 = D0A.A00(activity, c0x0, Pj8.A0u, fbUserSession, str, communityMessagingJoinFlowEntrypoint3, stringExtra19, new C22453Alt(c84083vS, 2));
                String stringExtra20 = intent.getStringExtra("community_id");
                String stringExtra21 = intent.getStringExtra("group_id");
                String stringExtra22 = intent.getStringExtra("community_chat_id");
                Preconditions.checkNotNull(stringExtra20);
                Preconditions.checkNotNull(stringExtra22);
                dasA00.A06(fbUserSession, stringExtra20, stringExtra22, stringExtra21, false);
            }
            if (intent.getBooleanExtra("community_messaging_join_community", false) && intent.getStringExtra("group_id") != null && intent.getStringExtra("community_id") != null) {
                intExtra = intent.getIntExtra("community_channel_invite_entrypoint", -1);
                if (intExtra == -1) {
                    Integer numValueOf = Integer.valueOf(intExtra);
                    CommunityMessagingJoinFlowEntrypoint[] communityMessagingJoinFlowEntrypointArrValues = CommunityMessagingJoinFlowEntrypoint.values();
                    int length3 = communityMessagingJoinFlowEntrypointArrValues.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 < length3) {
                            communityMessagingJoinFlowEntrypoint2 = communityMessagingJoinFlowEntrypointArrValues[i6];
                            int i7 = communityMessagingJoinFlowEntrypoint2.value;
                            if (numValueOf == null || i7 != intExtra) {
                                i6++;
                            }
                        } else {
                            communityMessagingJoinFlowEntrypoint2 = null;
                        }
                    }
                } else {
                    communityMessagingJoinFlowEntrypoint2 = null;
                }
                String stringExtra23 = intent.getStringExtra("community_channel_invite_logging_entrypoint");
                AbstractC272018e.A05(163933);
                DAS dasA002 = D0A.A00(activity, c0x0, Pj8.A0u, fbUserSession, str, communityMessagingJoinFlowEntrypoint2, stringExtra23, new C22453Alt(c84083vS, 3));
                String stringExtra24 = intent.getStringExtra("community_id");
                String stringExtra25 = intent.getStringExtra("group_id");
                Preconditions.checkNotNull(stringExtra24);
                Preconditions.checkNotNull(stringExtra25);
                dasA002.A05(fbUserSession, stringExtra24, stringExtra25);
            }
            if (intent.getBooleanExtra("extra_open_top_level_event_creation", false) && intent.getStringExtra("group_id") != null && intent.getStringExtra("community_id") != null) {
                String stringExtra26 = intent.getStringExtra("community_id");
                Preconditions.checkNotNull(stringExtra26);
                long j2 = Long.parseLong(stringExtra26);
                String stringExtra27 = intent.getStringExtra("group_id");
                Preconditions.checkNotNull(stringExtra27);
                Long.parseLong(stringExtra27);
                AbstractC272018e.A05(82562);
                D06.A00(AbstractC44921yC.A00(viewGroup), j2);
            }
            if (intent.getBooleanExtra("create_nickname", false) && intent.getStringExtra("group_id") != null) {
                this.A07.get();
                C24750yX.A0J(viewGroup, c0x0);
                jA003 = DB8.A00(intent, "community_id");
                if (jA003 > 0) {
                    SetCommunityNicknameDialogFragment.A09.A00(c0x0, jA003);
                }
            }
            if (intent.getBooleanExtra("edit_contextual_profile", false) && intent.getStringExtra("group_id") != null) {
                DB8 db83 = (DB8) this.A07.get();
                C18O.A1L(fbUserSession, 0, viewGroup);
                C24750yX.A0G(c0x0, 4);
                DB8.A05(activity, fbUserSession, new DLG(AbstractC44921yC.A00(viewGroup)), db83, (Executor) C272118f.A01(16398), DB8.A00(intent, "group_id"), DB8.A00(intent, "community_id"), false);
            }
            if (intent.getBooleanExtra("create_chat_suggestion", false) && intent.getStringExtra("group_id") != null) {
                C0M4 c0m4 = this.A07;
                ((DB8) c0m4.get()).A09(activity, intent, viewGroup, c0x0, fbUserSession, new C4Wc(c84083vS, this));
                db8 = (DB8) c0m4.get();
                C18O.A1L(fbUserSession, 0, viewGroup);
                C24750yX.A0G(c0x0, 4);
                jA00 = DB8.A00(intent, "group_id");
                jA002 = DB8.A00(intent, "community_id");
                str3 = "";
                stringExtra5 = intent.getStringExtra("channel_creation_entry_point");
                if (stringExtra5 != null && stringExtra5.length() != 0) {
                    str3 = stringExtra5;
                }
                booleanExtra2 = intent.getBooleanExtra("is_request_to_join_selected", false);
                if (jA00 <= 0 || jA002 > 0) {
                    int i8 = C23337B4h.A0i;
                    AbstractC22407Al7.A00(activity, AbstractC44921yC.A00(viewGroup), EnumC25891CIl.A02, str, Long.valueOf(jA002), str, C18M.A00(128), String.valueOf(jA00), str, str, str3, str, str, false, true, true, false, db8.A0A.A02(fbUserSession, jA00), booleanExtra2);
                }
            }
            if (intent.getBooleanExtra("set_channel_notification", false) && threadKey != null) {
                DB8 db84 = (DB8) this.A07.get();
                C24750yX.A0G(fbUserSession, 0);
                final int i9 = 1;
                C24750yX.A0G(viewGroup, 3);
                data3 = intent.getData();
                if (data3 != null) {
                    throw AnonymousClass001.A0P("incoming intent uri cannot be null");
                }
                if (C24750yX.areEqual(AbstractC76803hP.A0F(data3, "open_full_screen_channel_notification"), true)) {
                    C35537Gu0 c35537Gu0A14 = db84.A00.A14(activity, fbUserSession, new HO1(activity, i4) { // from class: X.4Wp

                        /* renamed from: $t */
                        public final int f374$t;
                        public final Object A00;

                        {
                            this.f374$t = i4;
                            this.A00 = activity;
                        }

                        @Override // p000X.HO1
                        public final void DBq(Intent intent2) {
                            if (this.f374$t == 0) {
                                intent2.putExtra(AbstractC22351AkC.A00(12), true);
                                C18O.A0M().A0B((Context) this.A00, intent2);
                            } else {
                                Activity activity2 = (Activity) this.A00;
                                intent2.putExtra(AbstractC22351AkC.A00(12), true);
                                C18O.A0M().A0A(activity2, intent2, 101);
                            }
                        }
                    });
                    C273418w.A0G(db84.A07);
                    c35537Gu0A14.DAf(ThreadKey.A05(threadKey.A0w()), 1009, true);
                } else {
                    final GHY ghy = (GHY) C273418w.A0D(db84.A06);
                    final MigColorScheme migColorScheme = db84.A0C;
                    C273418w.A0G(db84.A07);
                    final ThreadKey threadKeyA05 = ThreadKey.A05(threadKey.A0w());
                    C24750yX.A0G(migColorScheme, 1);
                    AbstractC272018e.A05(68401);
                    C23061AwO c23061AwO = new C23061AwO(activity, migColorScheme);
                    c23061AwO.A0P(activity.getString(2132019921));
                    c23061AwO.A0J(activity.getString(2132019917));
                    c23061AwO.A0G(new DialogInterface.OnClickListener(activity, viewGroup, fbUserSession, ghy, threadKeyA05, migColorScheme, i4) { // from class: X.4Vf

                        /* renamed from: $t */
                        public final int f372$t;
                        public final Object A00;
                        public final Object A01;
                        public final Object A02;
                        public final Object A03;
                        public final Object A04;
                        public final Object A05;

                        {
                            this.f372$t = i4;
                            this.A05 = ghy;
                            this.A02 = fbUserSession;
                            this.A00 = migColorScheme;
                            this.A01 = activity;
                            this.A04 = viewGroup;
                            this.A03 = threadKeyA05;
                        }

                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i10) {
                            int i11 = this.f372$t;
                            GHY ghy2 = (GHY) this.A05;
                            GHY.A00((Context) this.A01, (ViewGroup) this.A04, (FbUserSession) this.A02, ghy2, (ThreadKey) this.A03, (MigColorScheme) this.A00, i11 != 0 ? 5 : 0);
                        }
                    }, activity.getString(2132019918));
                    c23061AwO.A0E(new DialogInterface.OnClickListener(activity, viewGroup, fbUserSession, ghy, threadKeyA05, migColorScheme, i9) { // from class: X.4Vf

                        /* renamed from: $t */
                        public final int f372$t;
                        public final Object A00;
                        public final Object A01;
                        public final Object A02;
                        public final Object A03;
                        public final Object A04;
                        public final Object A05;

                        {
                            this.f372$t = i9;
                            this.A05 = ghy;
                            this.A02 = fbUserSession;
                            this.A00 = migColorScheme;
                            this.A01 = activity;
                            this.A04 = viewGroup;
                            this.A03 = threadKeyA05;
                        }

                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i10) {
                            int i11 = this.f372$t;
                            GHY ghy2 = (GHY) this.A05;
                            GHY.A00((Context) this.A01, (ViewGroup) this.A04, (FbUserSession) this.A02, ghy2, (ThreadKey) this.A03, (MigColorScheme) this.A00, i11 != 0 ? 5 : 0);
                        }
                    }, activity.getString(2132019920));
                    c23061AwO.A0F(new DialogInterface.OnClickListener() { // from class: X.4Vg
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i10) {
                            if (dialogInterface != null) {
                                dialogInterface.cancel();
                            }
                        }
                    }, activity.getString(2132019919));
                    c23061AwO.A03();
                }
            }
            if (intent.getBooleanExtra("show_channel_member_list", false) && intent.getStringExtra("group_id") != null && intent.getStringExtra("community_id") != null && threadKey != null) {
                this.A07.get();
                C24750yX.A0G(viewGroup, 2);
                long jA006 = DB8.A00(intent, "group_id");
                long jA007 = DB8.A00(intent, "community_id");
                threadKey3 = (ThreadKey) intent.getParcelableExtra("thread_key");
                if (threadKey3 != null) {
                    C27797D4s c27797D4s = new C27797D4s();
                    c27797D4s.A02(new CommunityExtraData(str, str, false, str, str, str, String.valueOf(jA006), str, jA007));
                    AbstractC44921yC.A00(viewGroup).DA5(C27775D3n.A00(EnumC28011By.A0E, threadKey3, c27797D4s.A01(), true), AbstractC22351AkC.A00(287));
                }
            }
            if (intent.getBooleanExtra("set_community_notification", false) && intent.getStringExtra("group_id") != null && intent.getStringExtra("community_id") != null) {
                this.A07.get();
                C18O.A1L(fbUserSession, 0, viewGroup);
                long jA008 = DB8.A00(intent, "group_id");
                long jA009 = DB8.A00(intent, "community_id");
                C27797D4s c27797D4s2 = new C27797D4s();
                c27797D4s2.A02(new CommunityExtraData(str, str, false, str, str, str, String.valueOf(jA008), str, jA009));
                EVl.A0O.A00(AbstractC44921yC.A00(viewGroup), ThreadKey.A09(jA009), c27797D4s2.A01());
            }
            if (intent.getBooleanExtra("open_channel_list", false) && (intent.getStringExtra("group_id") != null || intent.getStringExtra("community_id") != null)) {
                ((DB8) this.A07.get()).A09(activity, intent, viewGroup, c0x0, fbUserSession, new C4Wc(c84083vS, this));
            }
            if (intent.getStringExtra("community_id") != null && intent.getStringExtra("action") != null) {
                DB8 db85 = (DB8) this.A07.get();
                C24750yX.A0G(fbUserSession, 0);
                C24750yX.A0G(viewGroup, 3);
                data2 = intent.getData();
                if (data2 != null) {
                    throw AnonymousClass001.A0P("incoming intent uri cannot be null");
                }
                String queryParameter5 = data2.getQueryParameter("community_id");
                String queryParameter6 = data2.getQueryParameter("action");
                if (queryParameter5 != null && queryParameter6 != null) {
                    if (!queryParameter6.equals("accept_admin_invite")) {
                        num3 = queryParameter6.equals("decline_admin_invite") ? 1 : 0;
                    }
                    MutableLiveData mutableLiveDataA04 = ((C177708Wo) C1C7.A03(db85.A01.A00.A00, fbUserSession, 67866)).A04(activity, num3.intValue(), Long.parseLong(queryParameter5));
                    mutableLiveDataA04.observeForever(new DGF(activity, viewGroup, mutableLiveDataA04, db85, queryParameter6));
                }
            }
            if (intent.getStringExtra("group_id") != null && intent.getStringExtra("community_id") != null && "open_admin_assist_bottom_sheet".equals(intent.getStringExtra("admin_assist_upsell_learn_more_action"))) {
                this.A07.get();
                C24750yX.A0G(c0x0, 0);
                stringExtra4 = intent.getStringExtra("group_id");
                if (stringExtra4 != null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String stringExtra28 = intent.getStringExtra("community_id");
                if (stringExtra28 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                CHG chg = MigBottomSheetDialogFragment.A00;
                Bundle bundleA0G4 = C18N.A0G();
                bundleA0G4.putString(AbstractC22351AkC.A00(492), stringExtra28);
                bundleA0G4.putString(AbstractC22351AkC.A00(541), stringExtra4);
                AdminAssistUpsellBottomSheet adminAssistUpsellBottomSheet = new AdminAssistUpsellBottomSheet();
                adminAssistUpsellBottomSheet.setArguments(bundleA0G4);
                adminAssistUpsellBottomSheet.A0x(c0x0, "AdminAssistUpsellBottomSheet");
            }
            if (intent.getBooleanExtra("show_pinned_messages_list", false)) {
                this.A07.get();
                C24750yX.A0G(viewGroup, 0);
                ThreadKey threadKey4 = (ThreadKey) intent.getParcelableExtra("thread_key");
                if (threadKey4 != null) {
                    InterfaceC875145m interfaceC875145mA005 = AbstractC44921yC.A00(viewGroup);
                    if (interfaceC875145mA005.Baj()) {
                        B48.A05.A00(interfaceC875145mA005, threadKey4);
                    }
                }
            }
            if (intent.getBooleanExtra("open_communities_list", false)) {
                DB8 db86 = (DB8) this.A07.get();
                C4Wc c4Wc2 = new C4Wc(c84083vS, this);
                C24750yX.A0G(fbUserSession, 0);
                Uri data4 = intent.getData();
                if (data4 == null) {
                    throw AnonymousClass001.A0O();
                }
                String queryParameter7 = data4.getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE);
                if (queryParameter7 == null) {
                    queryParameter7 = "external";
                }
                ((C22724AqU) AbstractC272018e.A09(db86.A01.A00.A00, 83048)).A03(new CommunityMessagingLoggerModel(str, str, str, str, str, str, AbstractC18130li.A0Q(queryParameter7) ? "external" : AbstractC18130li.A0A(queryParameter7).toString(), "messenger", "open_drawer_link", str, str, str));
                C1ZS.A01(c4Wc2.A00.A01).A0G(C0RG.A0C, C0RG.A03);
            }
            if (intent.getBooleanExtra("open_channel_direct_invite_sheet", false) && intent.getStringExtra("group_id") != null && intent.getStringExtra("community_id") != null && threadKey != null) {
                DB8 db87 = (DB8) this.A07.get();
                C18O.A1L(fbUserSession, 0, viewGroup);
                C273418w c273418wA03 = C273318u.A03(db87.A01.A00.A00, 81953);
                threadKey2 = (ThreadKey) intent.getParcelableExtra("thread_key");
                if (threadKey2 != null) {
                    EBI ebi = (EBI) C273418w.A0D(c273418wA03);
                    String stringExtra29 = intent.getStringExtra("community_id");
                    String stringExtra30 = intent.getStringExtra("group_id");
                    InterfaceC875145m interfaceC875145mA006 = AbstractC44921yC.A00(viewGroup);
                    String stringExtra31 = intent.getStringExtra("parent_surface");
                    if (stringExtra31 == null) {
                        stringExtra31 = "direct_invite_upsell_qp";
                    }
                    C24750yX.A0G(interfaceC875145mA006, 4);
                    String strA0i = C18P.A0i();
                    C0M4 c0m42 = ((C28079DKz) ebi).A00.A00;
                    c0m42.get();
                    DAA.A01(activity, Pj8.A0u, fbUserSession, threadKey2, stringExtra29, stringExtra30, strA0i, stringExtra31, AbstractC22351AkC.A00(518), "invite_qp_deeplink", "direct_invite_sheet_rendered");
                    c0m42.get();
                    DAA.A03(fbUserSession, interfaceC875145mA006, CLR.A0A, threadKey2, stringExtra30, strA0i);
                }
            }
            if (intent.getBooleanExtra("open_pending_member_requests_screen", false) && intent.getStringExtra("community_id") != null) {
                AbstractC272018e.A05(147696);
                C24750yX.A0H(fbUserSession, 0, viewGroup);
                long jA0010 = A00(intent, "group_id");
                long jA0011 = A00(intent, "community_id");
                C27797D4s c27797D4s3 = new C27797D4s();
                c27797D4s3.A02(new CommunityExtraData(str, str, false, str, str, str, String.valueOf(jA0010), str, jA0011));
                c27797D4s3.A02(CommunityMemberListSource.A0K);
                C23338B4i.A0d.A01(AbstractC44921yC.A00(viewGroup), EnumC28011By.A0F, ThreadKey.A09(jA0011), c27797D4s3.A01());
            }
            if (intent.getBooleanExtra("open_pending_member_chat_suggestions_screen", false) && intent.getStringExtra("community_id") != null) {
                AbstractC272018e.A05(147676);
                C24750yX.A0G(viewGroup, 1);
                long jA0012 = A00(intent, "group_id");
                long jA0013 = A00(intent, "community_id");
                stringExtra3 = intent.getStringExtra(Property.SYMBOL_Z_ORDER_SOURCE);
                if (stringExtra3 == null) {
                    stringExtra3 = XplatRemoteAsset.UNKNOWN;
                }
                AbstractC26349Cc1.A00(AbstractC44921yC.A00(viewGroup), EnumC28011By.A0E, stringExtra3, jA0013, jA0012, false);
            }
            if (intent.getBooleanExtra("open_thread_member_requests_screen", false) && intent.getStringExtra("thread_key") != null) {
                AbstractC272018e.A05(147696);
                C24750yX.A0G(viewGroup, 2);
                threadKeyA0Q = ThreadKey.A0Q(intent.getStringExtra("thread_key"), true);
                if (threadKeyA0Q != null) {
                    C27797D4s c27797D4s4 = new C27797D4s();
                    c27797D4s4.A02(CommunityMemberListSource.A0L);
                    c27797D4s4.A02(new RequestToJoinChatInfo(RequestToJoinVersion.A03));
                    C23338B4i.A0d.A01(AbstractC44921yC.A00(viewGroup), EnumC28011By.A0E, threadKeyA0Q, c27797D4s4.A01());
                }
            }
            if (intent.getBooleanExtra("show_chat_host_invite_picker", false)) {
                DB8 db88 = (DB8) this.A07.get();
                C18O.A1L(fbUserSession, 0, c0x0);
                ThreadKey threadKey5 = (ThreadKey) intent.getParcelableExtra("thread_key");
                if (threadKey5 != null) {
                    String stringExtra32 = intent.getStringExtra("community_id");
                    String stringExtra33 = intent.getStringExtra("group_id");
                    C44827L7j c44827L7j = (C44827L7j) AbstractC272018e.A09(db88.A01.A00.A00, 131714);
                    N3I n3iA07 = AbstractC76803hP.A07("com.bloks.www.messenger.cm.insights.invite_chat_host_learn_more", "group_id", stringExtra33);
                    n3iA07.A02("community_id", stringExtra32);
                    n3iA07.A02("thread_id", C18O.A0g(threadKey5));
                    n3iA07.A02("entrypoint", "messenger_community_messaging:chat_host_admin_adoption_qp");
                    n3iA07.A02(AbstractC165597oP.A00(77), AbstractC22351AkC.A00(465));
                    c44827L7j.A0A(activity, c0x0, new MSGBloksBottomSheetBehavior(true, true, true), null, n3iA07.A00(), 85, 85);
                }
            }
            if (intent.getBooleanExtra("turn_off_channel_quiet_mode", false) && threadKey != null) {
                this.A07.get();
                C24750yX.A0G(fbUserSession, 0);
                LEM.A00(activity, fbUserSession, new C4PX(0), (LEM) C272118f.A01(131715), new LEO("com.bloks.www.groups.chats.turn_off_quiet_mode_thread_async_action", C18O.A0x("thread_id", C18O.A0g(threadKey))), C05A.A0E());
            }
            if (intent.getBooleanExtra("show_p2m_informational_bottom_sheet", false)) {
                String stringExtra34 = intent.getStringExtra(TraceFieldType.ContentType);
                String stringExtra35 = intent.getStringExtra("target_id");
                int floatExtra = (int) (intent.getFloatExtra(ECE.A00(55), 1.0f) * 100.0f);
                N3I n3iA072 = AbstractC76803hP.A07(ECE.A00(58), TraceFieldType.ContentType, stringExtra34);
                n3iA072.A02("target_id", stringExtra35);
                C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                C46106LqV c46106LqVA00 = n3iA072.A00();
                C24750yX.A0G(c0x0, 1);
                c44827L7jA06.A0A(activity, c0x0, new MSGBloksBottomSheetBehavior(true, true, true), null, c46106LqVA00, floatExtra, floatExtra);
            }
            extras = intent.getExtras();
            if (extras != null && (communityMessagingNotificationsLoggerModel = (CommunityMessagingNotificationsLoggerModel) extras.getParcelable(AbstractC93724aA.A00(185))) != null && !TextUtils.isEmpty(communityMessagingNotificationsLoggerModel.A09)) {
                C5JW.A00((C5JW) AbstractC272018e.A05(83072), communityMessagingNotificationsLoggerModel);
            }
            c84103vV = (C84103vV) C272118f.A01(82852);
            c84103vV.A03("join_flow_intent_handle_start");
            booleanExtra = intent.getBooleanExtra("is_community_invite", false);
            boolean booleanExtra6 = intent.getBooleanExtra("is_community_channel_invite", false);
            boolean booleanExtra7 = intent.getBooleanExtra("is_community_event_invite", false);
            if (!booleanExtra || booleanExtra6 || booleanExtra7) {
                int intExtra3 = intent.getIntExtra("community_channel_invite_entrypoint", -1);
                communityMessagingJoinFlowEntrypoint = intExtra3 == -1 ? CommunityMessagingJoinFlowEntrypoint.values()[intExtra3] : null;
                data = intent.getData();
                if (data != null || (queryParameter = data.getQueryParameter("send_source")) == null) {
                    queryParameter = "";
                }
                Pj8[] pj8ArrValues = Pj8.values();
                length = pj8ArrValues.length;
                i = 0;
                while (true) {
                    if (i >= length) {
                        pj8 = pj8ArrValues[i];
                        if (!C24750yX.areEqual(pj8.mValue, queryParameter)) {
                            i++;
                        }
                    } else {
                        pj8 = Pj8.A0u;
                    }
                }
                if (data != null || (queryParameter2 = data.getQueryParameter("join_source")) == null) {
                    queryParameter2 = "";
                }
                Pj8[] pj8ArrValues2 = Pj8.values();
                length2 = pj8ArrValues2.length;
                i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        pj82 = pj8ArrValues2[i2];
                        if (!C24750yX.areEqual(pj82.mValue, queryParameter2)) {
                            i2++;
                        }
                    } else {
                        pj82 = Pj8.A0u;
                    }
                }
                if (communityMessagingJoinFlowEntrypoint != null && pj82 != Pj8.A0u && communityMessagingJoinFlowEntrypoint.equals(CommunityMessagingJoinFlowEntrypoint.A0L)) {
                    if (pj82 != Pj8.A0H) {
                        communityMessagingJoinFlowEntrypoint = CommunityMessagingJoinFlowEntrypoint.A0O;
                    } else if (pj82 == Pj8.A07) {
                        communityMessagingJoinFlowEntrypoint = CommunityMessagingJoinFlowEntrypoint.A0H;
                    } else if (pj82 == Pj8.A0G) {
                        communityMessagingJoinFlowEntrypoint = CommunityMessagingJoinFlowEntrypoint.A0N;
                    } else if (pj82 == Pj8.A06) {
                        communityMessagingJoinFlowEntrypoint = CommunityMessagingJoinFlowEntrypoint.A0G;
                    } else if (pj82 == Pj8.A0Q) {
                        communityMessagingJoinFlowEntrypoint = CommunityMessagingJoinFlowEntrypoint.A0A;
                    } else if (pj82 == Pj8.A0D) {
                        communityMessagingJoinFlowEntrypoint = CommunityMessagingJoinFlowEntrypoint.A0M;
                    }
                }
                AbstractC272018e.A05(163933);
                DAS dasA003 = D0A.A00(activity, c0x0, pj8, fbUserSession, str, communityMessagingJoinFlowEntrypoint, str, new C22453Alt(c84083vS, 4));
                stringExtra = intent.getStringExtra("community_id");
                String stringExtra36 = intent.getStringExtra("group_id");
                String stringExtra37 = intent.getStringExtra("thread_key");
                strA00 = AbstractC26322CbZ.A00(data);
                if (data == null) {
                    string = data.toString();
                    queryParameter3 = data.getQueryParameter("send_source");
                    if (queryParameter3 != null) {
                        queryParameter4 = data.getQueryParameter("join_source");
                        if (queryParameter4 == null) {
                            queryParameter4 = "";
                        }
                    }
                    C24750yX.A0G(string, 0);
                    C84103vV.A00(c84103vV).markerStart(231285116);
                    MarkerEditor markerEditorWithMarker = C84103vV.A00(c84103vV).withMarker(231285116);
                    markerEditorWithMarker.annotate("send_source", queryParameter3);
                    markerEditorWithMarker.annotate("join_source", queryParameter4);
                    markerEditorWithMarker.annotate("invite_url", string);
                    markerEditorWithMarker.markerEditingCompleted();
                    if (stringExtra != null) {
                        if (stringExtra37 != null) {
                            c84103vV.A03("join_flow_start_with_thread_id");
                            dasA003.A06(fbUserSession, stringExtra, stringExtra37, stringExtra36, true);
                            return;
                        } else if (stringExtra36 != null) {
                            c84103vV.A03("join_flow_start_with_community_id");
                            dasA003.A05(fbUserSession, stringExtra, stringExtra36);
                            return;
                        }
                    }
                    if (strA00 != null) {
                        c84103vV.A03("join_flow_start_with_link_hash");
                        dasA003.A08(fbUserSession, booleanExtra7, strA00);
                        return;
                    }
                    return;
                }
                string = "";
                queryParameter3 = "";
                if (data == null) {
                }
                C24750yX.A0G(string, 0);
                C84103vV.A00(c84103vV).markerStart(231285116);
                MarkerEditor markerEditorWithMarker2 = C84103vV.A00(c84103vV).withMarker(231285116);
                markerEditorWithMarker2.annotate("send_source", queryParameter3);
                markerEditorWithMarker2.annotate("join_source", queryParameter4);
                markerEditorWithMarker2.annotate("invite_url", string);
                markerEditorWithMarker2.markerEditingCompleted();
                if (stringExtra != null) {
                }
                if (strA00 != null) {
                }
            } else {
                if (intent.getBooleanExtra("campus_link", false)) {
                    AbstractC272018e.A05(147724);
                    C92134Sl c92134Sl = new C92134Sl();
                    c92134Sl.A00 = activity;
                    c92134Sl.A02 = C273318u.A01(activity, 83051);
                    c92134Sl.A01 = C273518x.A00(16437);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    String strA005 = AbstractC26322CbZ.A00(intent.getData());
                    C22453Alt c22453Alt = new C22453Alt(c84083vS, 1);
                    C24750yX.A0G(fbUserSession, 0);
                    if (strA005 == null) {
                        c22453Alt.invoke(C18N.A0t(c92134Sl.A00, 2132023306));
                        return;
                    }
                    Executor executorA0E = C273418w.A0E(c92134Sl.A01);
                    C22608AoS c22608AoS = new C22608AoS(12, fbUserSession, c92134Sl, c22453Alt);
                    C29971E3m c29971E3m = new C29971E3m(15, c22453Alt, c92134Sl);
                    C24750yX.A0G(executorA0E, 2);
                    GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
                    graphQlQueryParamSet.A06(AbstractC93724aA.A00(388), strA005);
                    ?? r10 = str;
                    C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSet, new C84783ws(C91604Pl.class, r10, "GetUserCampusVerificationStatus", r10, "fbandroid", r10, 1442178134, 0, 2324557693L, 2324557693L, false, true));
                    C35960H8y c35960H8y = new C35960H8y(c29971E3m, c22608AoS, 0);
                    C1OB c1obA02 = C1O9.A02(fbUserSession);
                    C24750yX.A0C(c1obA02);
                    C1E6.A0E(c35960H8y, c1obA02.A06(c84793wtA0F), executorA0E);
                    return;
                }
                if (intent.getBooleanExtra("EXTRA_OPEN_HALF_SHEET_ACCOUNT_SWITCHER", false)) {
                    C4Di c4Di4 = c84083vS.A00;
                    C1ZS c1zs4 = c84083vS.A01;
                    c4Di4.Cfl(c1zs4.A0U(), c1zs4.BH4(), c1zs4.A0D);
                }
                if (intent.getBooleanExtra("EXTRA_OPEN_GMAIL_ACQUISITION_DIALOG", false)) {
                    GmailAcquisitionBottomSheetDialogFragment gmailAcquisitionBottomSheetDialogFragment = new GmailAcquisitionBottomSheetDialogFragment();
                    gmailAcquisitionBottomSheetDialogFragment.setArguments(C18N.A0G());
                    gmailAcquisitionBottomSheetDialogFragment.skipCollapsedState = true;
                    gmailAcquisitionBottomSheetDialogFragment.A0u(true);
                    gmailAcquisitionBottomSheetDialogFragment.A0x(c0x0, "GmailAcquisitionBottomSheetDialogFragment");
                }
                if (intent.getBooleanExtra("EXTRA_SHOW_SIDECHATS_NUX", false) && threadKey != null) {
                    long j3 = threadKey.A04;
                    CL9 cl9 = CL9.A02;
                    CHG chg2 = MigBottomSheetDialogFragment.A00;
                    AbstractC202339in.A00(c0x0, cl9, j3);
                }
                if (intent.getBooleanExtra("EXTRA_SHOW_PUBLIC_IDENTITY_USERNAMES_UPSELL_NUX", false)) {
                    InterfaceC875145m interfaceC875145mA007 = AbstractC44921yC.A00(viewGroup);
                    C24750yX.A0G(interfaceC875145mA007, 0);
                    if (interfaceC875145mA007.Baj()) {
                        interfaceC875145mA007.CqH(new C23349B4v(), C0RG.A0j, AbstractC22351AkC.A00(358));
                    }
                }
                if (intent.getBooleanExtra("EXTRA_OPEN_THREAD_DETAIL", false) && threadKey != null) {
                    final int i10 = 1;
                    ((HTL) this.A03.get()).A14(activity, fbUserSession, new HO1(activity, i10) { // from class: X.4Wp

                        /* renamed from: $t */
                        public final int f374$t;
                        public final Object A00;

                        {
                            this.f374$t = i10;
                            this.A00 = activity;
                        }

                        @Override // p000X.HO1
                        public final void DBq(Intent intent2) {
                            if (this.f374$t == 0) {
                                intent2.putExtra(AbstractC22351AkC.A00(12), true);
                                C18O.A0M().A0B((Context) this.A00, intent2);
                            } else {
                                Activity activity2 = (Activity) this.A00;
                                intent2.putExtra(AbstractC22351AkC.A00(12), true);
                                C18O.A0M().A0A(activity2, intent2, 101);
                            }
                        }
                    }).DAf(threadKey, 0, true);
                }
                if (intent.getBooleanExtra("broadcast_channel_best_practices_nux", false) && threadKey != null) {
                    final int i11 = 1;
                    ((HTL) this.A03.get()).A14(activity, fbUserSession, new HO1(activity, i11) { // from class: X.4Wp

                        /* renamed from: $t */
                        public final int f374$t;
                        public final Object A00;

                        {
                            this.f374$t = i11;
                            this.A00 = activity;
                        }

                        @Override // p000X.HO1
                        public final void DBq(Intent intent2) {
                            if (this.f374$t == 0) {
                                intent2.putExtra(AbstractC22351AkC.A00(12), true);
                                C18O.A0M().A0B((Context) this.A00, intent2);
                            } else {
                                Activity activity2 = (Activity) this.A00;
                                intent2.putExtra(AbstractC22351AkC.A00(12), true);
                                C18O.A0M().A0A(activity2, intent2, 101);
                            }
                        }
                    }).DAf(threadKey, 1028, true);
                }
                if (intent.getBooleanExtra("EXTRA_OPEN_MESSENGER_APP_SETTINGS", false)) {
                    ((C34372GKi) AbstractC272018e.A05(101360)).A01(fbUserSession, false);
                    ((C40331pT) this.A02.get()).A01();
                }
                if (intent.getBooleanExtra("EXTRA_LAUNCH_AI_BOT_PICKER", false)) {
                    Serializable serializableExtra = intent.getSerializableExtra("EXTRA_LAUNCH_AI_BOT_ENTRY_POINT");
                    C2ON c2on = serializableExtra != null ? (C2ON) serializableExtra : C2ON.A0L;
                    InterfaceC875145m interfaceC875145mA008 = AbstractC44921yC.A00(viewGroup);
                    C22367AkT c22367AkTA0G3 = C18O.A0G();
                    if (c22367AkTA0G3 != null) {
                        c22367AkTA0G3.A08(activity, c0x0, c2on, interfaceC875145mA008, false, false);
                    }
                }
                if (intent.getBooleanExtra("EXTRA_LAUNCH_UGC_CREATION", false)) {
                    Serializable serializableExtra2 = intent.getSerializableExtra("EXTRA_LAUNCH_AI_BOT_ENTRY_POINT");
                    C2ON c2on2 = serializableExtra2 != null ? (C2ON) serializableExtra2 : C2ON.A0L;
                    C22367AkT c22367AkTA0G4 = C18O.A0G();
                    if (c22367AkTA0G4 != null) {
                        c22367AkTA0G4.A0H(activity, c2on2);
                    }
                }
                if (intent.getBooleanExtra("EXTRA_LAUNCH_AI_BOT_BOTTOM_SHEET", false)) {
                    AbstractC44921yC.A00(viewGroup);
                    C22367AkT c22367AkTA0G5 = C18O.A0G();
                    if (c22367AkTA0G5 != null) {
                        c22367AkTA0G5.A0F(activity, c0x0, EnumC28021Bz.A1b.toString());
                    }
                }
                if (intent.getBooleanExtra("EXTRA_LAUNCH_AI_VOICE_BOTTOM_SHEET", false)) {
                    A01(activity, intent, c0x0, fbUserSession, AbstractC44921yC.A00(viewGroup), EnumC28021Bz.A1d, EnumC25905CJd.A03);
                }
                if (intent.getBooleanExtra("EXTRA_LAUNCH_META_AI_SUMMARY_NUX_FOR_VOICE", false)) {
                    this.A05.get();
                    EnumC170477xf enumC170477xf = EnumC170477xf.A03;
                    C24750yX.A0G(fbUserSession, 0);
                    boolean zA1N = AnonymousClass001.A1N(C18N.A1X(C1CO.A03(), 2378185922225513742L) ? 1 : 0);
                    ThreadKey threadKeyA003 = AbstractC26243CaE.A00(fbUserSession);
                    if (threadKeyA003 != null) {
                        ((C166767qn) C1C7.A04(fbUserSession, 68006)).A02(activity, c0x0, C2ON.A0x, EnumC25928CKa.A02, threadKeyA003, enumC170477xf, new C28922Dix(fbUserSession, 7), new C4YB(1), zA1N);
                    }
                }
                if (intent.getBooleanExtra("EXTRA_LAUNCH_META_AI_PSI_NUX_FOR_VOICE", false) && (threadKeyA00 = AbstractC26243CaE.A00(fbUserSession)) != null) {
                    C24750yX.A0G(fbUserSession, 0);
                    final InterfaceC30131E9r interfaceC30131E9r = (InterfaceC30131E9r) AbstractC29061Hl.A06(fbUserSession, 83199);
                    ((C166767qn) C1C7.A04(fbUserSession, 68006)).A01(activity, c0x0, C2ON.A0x, EnumC25928CKa.A0G, threadKeyA00, EnumC170477xf.A07, new C4YB(2), new C28922Dix(interfaceC30131E9r, 6), new Function0() { // from class: X.KbM
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            PsiToolData psiToolData;
                            InterfaceC30131E9r interfaceC30131E9r2 = interfaceC30131E9r;
                            Context context = activity;
                            D9q d9q = ((MessengerMetaAiRealTimeSessionController) interfaceC30131E9r2).A09;
                            if (d9q != null && (psiToolData = d9q.A07) != null) {
                                AbstractC41147Jcw.A01(context, null, null, new KOL(d9q, 1), new C39669Isx(d9q.A01, AbstractC41142Jcr.A00(context, null, psiToolData.originalPrompt, psiToolData.conversations)), "META_AI_PSI_MESSAGES_IMPLEMENTATION", true);
                            }
                            return C0Es.A00;
                        }
                    }, new C22453Alt(interfaceC30131E9r, 5), false);
                }
                if (intent.getBooleanExtra(AbstractC93724aA.A00(43), false)) {
                    ?? r2 = intent.hasExtra("memu_onboarding_thread_key") ? (ThreadKey) intent.getParcelableExtra("memu_onboarding_thread_key") : str;
                    C24750yX.A0G(fbUserSession, 0);
                    if (ThreadKey.A0X(r2) || C18N.A1X(C1CO.A08(), 36321052375401613L)) {
                        final C45401z8 c45401z8 = (C45401z8) C272118f.A01(67779);
                        if (c45401z8.A0L()) {
                            C37893Hzj c37893Hzj = new C37893Hzj(activity);
                            c37893Hzj.A03(2132025602);
                            i3 = 2132025601;
                            r5 = c37893Hzj;
                        } else {
                            ?? r13 = str;
                            AbstractC42014Jtp.A05(activity, fbUserSession, new ImagineMEmuParams(EnumC56830SXs.A07, r13, r13, C0RG.A01, str, C18O.A0e(), r13, r13, r13, r13, AnonymousClass001.A0t(), r13, false, false, false, false, true, true), new InterfaceC44492KxZ() { // from class: X.4XJ
                                @Override // p000X.InterfaceC44492KxZ
                                public void onFailure(Throwable th) {
                                }

                                @Override // p000X.InterfaceC44492KxZ
                                public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                                    c45401z8.A0H(true);
                                }
                            });
                        }
                    } else {
                        C37893Hzj c37893Hzj2 = new C37893Hzj(activity);
                        c37893Hzj2.A03(2132025604);
                        i3 = 2132025603;
                        r5 = c37893Hzj2;
                    }
                    r5.A02(i3);
                    r5.A05(str, 2132021612);
                    r5.A0C(false);
                    r5.A01();
                }
                if (intent.getBooleanExtra("manage_ai_memory", false) && intent.getStringExtra("modified_memories_data") != null) {
                    String stringExtra38 = intent.getStringExtra("modified_memories_data");
                    C33331bj c33331bj2 = BaseMigBottomSheetDialogFragment.A00;
                    AbstractC26272Cah.A00(c0x0, stringExtra38);
                }
                if (intent.getBooleanExtra("extra_launch_family_center", false)) {
                    AbstractC40547JIo.A00(activity, fbUserSession, EnumC32499FMr.A02, intent.getStringExtra("extra_family_center_url"), new C4YB(0), new C4O2(1));
                }
                if (intent.getBooleanExtra("EXTRA_LAUNCHER_PERSONAL_QR_CODE", false)) {
                    InterfaceC875145m interfaceC875145mA009 = AbstractC44921yC.A00(viewGroup);
                    String strA006 = C18M.A00(110);
                    ?? r4 = QrCodeFragment.A0D;
                    C18O.A1K(fbUserSession, 0, interfaceC875145mA009);
                    r4.A00(interfaceC875145mA009, str, strA006);
                }
                if (!Platform.stringIsNullOrEmpty(intent.getStringExtra("recurring_notification"))) {
                    String stringExtra39 = intent.getStringExtra("recurring_notification");
                    String stringExtra40 = intent.getStringExtra("topic");
                    String stringExtra41 = intent.getStringExtra("cadence");
                    String stringExtra42 = intent.getStringExtra("app_id");
                    String stringExtra43 = intent.getStringExtra("ref");
                    String stringExtra44 = intent.getStringExtra("mm_user_ref");
                    String stringExtra45 = intent.getStringExtra(Property.SYMBOL_Z_ORDER_SOURCE);
                    C272118f.A01(147963);
                    C24750yX.A0H(fbUserSession, 0, c0x0);
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    if (stringExtra41 != null) {
                        linkedHashMapA10.put("cadence", stringExtra41);
                    }
                    if (stringExtra40 != null) {
                        linkedHashMapA10.put("topic", stringExtra40);
                    }
                    if (stringExtra42 != null) {
                        linkedHashMapA10.put("app_id", stringExtra42);
                    }
                    if (stringExtra39 != null) {
                        linkedHashMapA10.put("page_info", stringExtra39);
                    }
                    if (stringExtra43 != null) {
                        linkedHashMapA10.put("ref", stringExtra43);
                    }
                    if (stringExtra44 != null) {
                        linkedHashMapA10.put("mm_user_ref", stringExtra44);
                    }
                    if (stringExtra45 != null) {
                        linkedHashMapA10.put(Property.SYMBOL_Z_ORDER_SOURCE, stringExtra45);
                    }
                    LEM.A00(activity, fbUserSession, new C4PX(3), (LEM) C272118f.A01(131715), new LEO("com.bloks.www.mdotme.rn.validate", linkedHashMapA10), C05A.A0E());
                }
                C061604x c061604x = new C061604x();
                c061604x.A01();
                c061604x.A02(AbstractC061304u.A1r, AnonymousClass000.A00(218));
                ?? A00 = c061604x.A00();
                if (intent.getBooleanExtra("EXTRA_SHOW_ACCOUNT_MISMATCH_DIALOG", false) && !Platform.stringIsNullOrEmpty(intent.getStringExtra("switch_accounts_text")) && !Platform.stringIsNullOrEmpty(intent.getStringExtra("extra_account_switch_redirect_source")) && A00.A04(activity, intent, str)) {
                    A02(activity, intent.getStringExtra("switch_accounts_text"), intent.getStringExtra("extra_account_switch_target_uid"), intent.getStringExtra("extra_account_switch_redirect_source"), intent.getBooleanExtra("silent_switch_account", false));
                }
                if (intent.getBooleanExtra("show_inbox", false)) {
                    C1ZS.A01(c84083vS.A01).A0B();
                    if (intent.hasExtra("note_creators")) {
                        C061604x c061604x2 = new C061604x();
                        c061604x2.A01();
                        if (c061604x2.A00().A04(activity, intent, str) && (stringExtra2 = intent.getStringExtra("note_creators")) != null && !stringExtra2.isEmpty()) {
                            ((C2SR) C28231Dh.A01(activity, 68416)).A01(activity, viewGroup, (EnumC56827SXp) intent.getSerializableExtra("note_notification_type"), intent.getStringExtra("note_id"));
                        }
                    }
                }
                if (intent.getBooleanExtra("EXTRA_SHOW_MONTAGE_COMPOSER", false)) {
                    C6HV c6hv = (C6HV) intent.getSerializableExtra("EXTRA_MONTAGE_ENTRY_POINT");
                    C4Di c4Di5 = c84083vS.A00;
                    C1ZS c1zs5 = c84083vS.A01;
                    FbFragmentActivity fbFragmentActivityA0U = c1zs5.A0U();
                    NavigationTrigger navigationTriggerA032 = NavigationTrigger.A03(c6hv.toString());
                    c1zs5.A0M.get();
                    c4Di5.CfO(fbFragmentActivityA0U, AbstractC147896v0.A02(c1zs5.A0U(), (C81463qK) c1zs5.A0L.get(), C34301GHf.A00(c6hv), c6hv), navigationTriggerA032);
                    return;
                }
                if (intent.getBooleanExtra("EXTRA_SHOW_MONTAGE_POST_UPSELL", false)) {
                    ((C1CI) C272118f.A01(16424)).A08(new Runnable() { // from class: X.4Xu
                        public static final String __redex_internal_original_name = "MainActivityIntentHandler$3";

                        @Override // java.lang.Runnable
                        public void run() {
                        }
                    }, 1200L);
                }
                intent.getBooleanExtra("clear_montage_composition", false);
                String stringExtra46 = intent.getStringExtra("block_id");
                int intExtra4 = intent.getIntExtra("block_entry_point", -1);
                int intExtra5 = intent.getIntExtra("block_source", -1);
                if (!TextUtils.isEmpty(stringExtra46) && intExtra4 >= 0 && intExtra5 >= 0) {
                    C34424GQq c34424GQq = (C34424GQq) AbstractC272018e.A07(FbInjector.A00(), 99573);
                    C1CP c1cp = new C1CP();
                    c1cp.A04(stringExtra46);
                    User user = new User(c1cp);
                    C18O.A1M(fbUserSession, 0, c0x0);
                    if (intExtra5 >= EnumC32502FMu.values().length) {
                        throw C18N.A0k();
                    }
                    c34424GQq.A09(c0x0, fbUserSession, AbstractC33418FpJ.A00(intExtra4), EnumC32502FMu.values()[intExtra5], user);
                    return;
                }
                if (intent.hasExtra("EXTRA_SAVED_TAB")) {
                    C1ZS.A01(c84083vS.A01).A0B();
                    String stringExtra47 = intent.getStringExtra("EXTRA_SAVED_TAB");
                    if (stringExtra47 != null) {
                        Integer[] numArrA00 = C0RG.A00(19);
                        int length4 = numArrA00.length;
                        int i12 = 0;
                        while (true) {
                            if (i12 < length4) {
                                num2 = numArrA00[i12];
                                if (!C24750yX.areEqual(AbstractC83913v9.A00(num2), stringExtra47)) {
                                    i12++;
                                } else if (num2 == null) {
                                }
                            }
                        }
                        num2 = C0RG.A00;
                    } else {
                        num2 = C0RG.A00;
                    }
                    Integer num4 = C0RG.A1O;
                    Bundle extras2 = intent.getExtras();
                    intent.getStringExtra("EXTRA_FOCUS_TAB_ENTRY_POINT");
                    if (num2 == num4) {
                        c84083vS.A00(extras2, num4);
                    } else {
                        c84083vS.A00(extras2, num2);
                    }
                    if (!Platform.stringIsNullOrEmpty(intent.getStringExtra("update_app_text"))) {
                        String stringExtra48 = intent.getStringExtra("update_app_text");
                        ?? c37893Hzj3 = new C37893Hzj(activity);
                        c37893Hzj3.A0A(stringExtra48);
                        c37893Hzj3.A05(new DialogInterface.OnClickListener() { // from class: X.4Vd
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i13) {
                                ((C111455Kn) this.A00.get()).A06(activity, "com.facebook.orca");
                            }
                        }, 2132018706);
                        c37893Hzj3.A04(str, 2132021593);
                        c37893Hzj3.A01();
                    } else if (!Platform.stringIsNullOrEmpty(intent.getStringExtra("switch_accounts_text"))) {
                        A02(activity, intent.getStringExtra("switch_accounts_text"), intent.getStringExtra("extra_account_switch_target_uid"), EEG.A0L.sourceName, intent.getBooleanExtra("silent_switch_account", false));
                    }
                    if (num2 == C0RG.A0u) {
                        String stringExtra49 = intent.getStringExtra("EXTRA_PAGE_REPLY_URI");
                        String stringExtra50 = intent.getStringExtra("EXTRA_PAGE_REPLY_PAGE_ID");
                        String stringExtra51 = intent.getStringExtra("EXTRA_PAGE_REPLY_SENDER_ID");
                        intent.getStringExtra("EXTRA_PAGE_REPLY_NOTIF_ID");
                        if (!Platform.stringIsNullOrEmpty(stringExtra49) && !Platform.stringIsNullOrEmpty(stringExtra50) && !Platform.stringIsNullOrEmpty(stringExtra51)) {
                            C883349q c883349q = (C883349q) AbstractC272018e.A07(activity, 67146);
                            C24750yX.A0G(fbUserSession, 0);
                            if (stringExtra49 == null || stringExtra49.length() == 0) {
                                C273418w.A06(c883349q.A01).DBI("PageReplyHandler", "Failed to open threadview from ME tab due to empty thread uri");
                            } else {
                                String str5 = str;
                                ?? r11 = str;
                                MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam = new MessengerInAppBrowserLaunchParam(r11, EnumC93794aH.A1F, new MessengerWebViewParams(str5, str, 0.0d, false, false, false, false, false, false, true), r11, r11, str, stringExtra50, r11, str5, false, false);
                                GTB gtb2 = (GTB) C273418w.A0D(c883349q.A03);
                                Uri uriA042 = null;
                                try {
                                    uriA042 = C0C4.A04(stringExtra49);
                                } catch (SecurityException | UnsupportedOperationException unused) {
                                }
                                gtb2.A0E(activity, uriA042, fbUserSession, messengerInAppBrowserLaunchParam);
                            }
                        }
                        String stringExtra52 = intent.getStringExtra("bug_report_source");
                        if (Platform.stringIsNullOrEmpty(stringExtra52)) {
                            return;
                        }
                        FN1 fn12 = null;
                        if (stringExtra52 != null) {
                            Iterator it2 = FN1.A00.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    ?? next2 = it2.next();
                                    if (stringExtra52.equals(((FN1) next2).description)) {
                                        fn12 = next2;
                                    }
                                }
                            }
                            fn1 = fn12;
                            if (fn1 == null) {
                                fn1 = FN1.A08;
                            }
                        }
                        C52W c52w = (C52W) C272118f.A01(131190);
                        N3P n3p = new N3P();
                        n3p.A00(activity);
                        n3p.A01(fn1);
                        n3p.A0V = false;
                        c52w.A0C(new NE8(n3p));
                        return;
                    }
                    return;
                }
                if (intent.getBooleanExtra("is_group_invite_link", false) || intent.getBooleanExtra("is_msgr_channels_direct_invite", false) || intent.getBooleanExtra("is_msgr_channels_new_channel_notif", false)) {
                    ((GBF) AbstractC272018e.A05(99245)).A00(activity, intent, c0x0, fbUserSession, new InterfaceC36374HPz() { // from class: X.4Wg
                        @Override // p000X.InterfaceC36374HPz
                        public void DAA() {
                            C1ZS.A01(c84083vS.A01).A0B();
                        }

                        @Override // p000X.InterfaceC36374HPz
                        public void DAW(String str6) {
                            c84083vS.A02(str6);
                        }

                        @Override // p000X.InterfaceC36374HPz
                        public void DAh(ThreadViewParams threadViewParams) {
                            C1ZS.A01(c84083vS.A01).A0F(threadViewParams);
                        }
                    });
                    return;
                }
                if (intent.getBooleanExtra("open_notes_creation", false)) {
                    AbstractC272018e.A05(83227);
                    C24750yX.A0G(viewGroup, 3);
                    ?? r3 = str;
                    NotesCreationFragment.A0f.A00(r3, r3, EnumC81683qh.QP, AbstractC44921yC.A00(viewGroup), r3, false);
                    return;
                }
                if (intent.getBooleanExtra("open_nudity_protection_default_on_nux", false)) {
                    AbstractC272018e.A05(148066);
                    C24750yX.A0G(c0x0, 1);
                    metaAiThreadSummaryBottomSheet = new NudityProtectionDefaultOnNuxFragment();
                    str2 = "NudityProtectionDefaultOnNuxFragment";
                } else {
                    if (intent.getBooleanExtra("inbox_bulk_thread_deletion_nux", false)) {
                        InterfaceC875145m interfaceC875145mA0010 = AbstractC44921yC.A00(viewGroup);
                        int i13 = B4Q.A07;
                        C24750yX.A0G(interfaceC875145mA0010, 0);
                        interfaceC875145mA0010.DA6(new B4Q(), C0RG.A0j, AbstractC22351AkC.A00(283));
                        return;
                    }
                    if (intent.getBooleanExtra("marketing_message_push_reminder", false)) {
                        String stringExtra53 = intent.getStringExtra("marketing_message_page_id");
                        String stringExtra54 = intent.getStringExtra("topic");
                        if (stringExtra53 != null) {
                            C272118f.A01(147749);
                            C24750yX.A0G(fbUserSession, 0);
                            C24750yX.A0G(c0x0, 2);
                            LinkedHashMap linkedHashMapA102 = C18N.A10();
                            linkedHashMapA102.put("page_id", stringExtra53);
                            linkedHashMapA102.put("opt_in_source", "push_reminder");
                            if (stringExtra54 != null) {
                                List listA04 = new C03L(":").A04(stringExtra54, 0);
                                if (listA04.isEmpty()) {
                                    listA0p = C17700kr.A00;
                                    strArr = (String[]) listA0p.toArray(new String[0]);
                                    if (strArr.length == 2) {
                                    }
                                } else {
                                    ListIterator listIterator = listA04.listIterator(listA04.size());
                                    while (listIterator.hasPrevious()) {
                                        if (((String) listIterator.previous()).length() != 0) {
                                            listA0p = AbstractC12100Xa.A0p(listA04, listIterator.nextIndex() + 1);
                                            strArr = (String[]) listA0p.toArray(new String[0]);
                                            if (strArr.length == 2) {
                                                linkedHashMapA102.put("topic", AbstractC061004r.A03(strArr));
                                            } else {
                                                linkedHashMapA102.put("topic", stringExtra54);
                                            }
                                        }
                                    }
                                    listA0p = C17700kr.A00;
                                    strArr = (String[]) listA0p.toArray(new String[0]);
                                    if (strArr.length == 2) {
                                    }
                                }
                            }
                            LEM.A00(activity, fbUserSession, new C4PX(2), (LEM) C272118f.A01(131715), new LEO("com.bloks.www.marketing.messages.bottomsheet.validate", linkedHashMapA102), C05A.A0E());
                        }
                    }
                    if (intent.getBooleanExtra("navigate_to_left_drawer", false)) {
                        C1ZS.A01(c84083vS.A01).A0G(C0RG.A0C, C0RG.A03);
                    }
                    if (intent.getBooleanExtra("messaging_ads_nux_bottom_sheet", false)) {
                        String stringExtra55 = intent.getStringExtra("page_id");
                        if (stringExtra55 != null) {
                            N3I n3iA073 = AbstractC76803hP.A07("com.bloks.www.bloks.legos.messenger.nux.ad_education", "page_id", stringExtra55);
                            C44827L7j c44827L7j2 = (C44827L7j) AbstractC272018e.A05(131714);
                            C46106LqV c46106LqVA002 = n3iA073.A00();
                            C24750yX.A0I(activity, c0x0);
                            C44827L7j.A02(activity, c0x0, str, c44827L7j2, c46106LqVA002, 85, 48);
                            return;
                        }
                        return;
                    }
                    if (!intent.getBooleanExtra("EXTRA_OPEN_AI_TASK_RESPONSE", false)) {
                        if (intent.getBooleanExtra("dma_interop_onboarding_nux", false)) {
                            c6h = new C6H();
                            interfaceC875145mA00 = AbstractC44921yC.A00(viewGroup);
                            C27029Cnf c27029Cnf = new C27029Cnf(c84083vS);
                            C24750yX.A0G(interfaceC875145mA00, 0);
                            c6h.A03 = C0RG.A01;
                            c6h.A00 = interfaceC875145mA00;
                            c6h.A02 = c27029Cnf;
                        } else {
                            if (!intent.getBooleanExtra("dma_interop_app_selection", false)) {
                                intent.putExtra("focus_compose", intent.getBooleanExtra("focus_compose", false));
                                if (!intent.getBooleanExtra("EXTRA_START_PINNED_THREAD_CREATION_FLOW", false)) {
                                    if (intent.hasExtra("EXTRA_OPEN_OMNI_PICKER")) {
                                        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("EXTRA_OMNI_PICKER_PREPICKED_USERS");
                                        intent.getStringExtra("EXTRA_OMNI_PICKER_ENTRY_POINT");
                                        c84083vS.A00.CfT(c84083vS.A01.A0U(), parcelableArrayListExtra == null ? ImmutableList.m410of() : ImmutableList.copyOf((Collection) parcelableArrayListExtra));
                                        return;
                                    }
                                    return;
                                }
                                Parcelable parcelableExtra = intent.getParcelableExtra("EXTRA_CREATE_PINNED_THREAD");
                                G0H g0h = (G0H) AbstractC272018e.A05(99971);
                                Preconditions.checkNotNull(parcelableExtra);
                                CreateGroupFragmentParams createGroupFragmentParams = (CreateGroupFragmentParams) parcelableExtra;
                                g0h.A00.A00(createGroupFragmentParams.A0C);
                                if (AnonymousClass039.A00(activity, Activity.class) == null) {
                                    Intent intentA00 = g0h.A01.A00();
                                    intentA00.setFlags(268435456);
                                    intentA00.putExtra("EXTRA_CREATE_PINNED_THREAD", createGroupFragmentParams);
                                    intentA00.putExtra("EXTRA_START_PINNED_THREAD_CREATION_FLOW", true);
                                    C18O.A0M().A0B(activity, intentA00);
                                    return;
                                }
                                CreateGroupFragmentDialog createGroupFragmentDialog = new CreateGroupFragmentDialog();
                                Bundle bundleA0G5 = C18N.A0G();
                                bundleA0G5.putParcelable(ECE.A00(475), createGroupFragmentParams);
                                createGroupFragmentDialog.setArguments(bundleA0G5);
                                if (C0A8.A01(c0x0)) {
                                    Fragment fragmentA0a = c0x0.A0a("pinned_thread_wizard_tag");
                                    C0A7 c0a7 = new C0A7(c0x0);
                                    if (fragmentA0a != null) {
                                        c0a7.A0L(fragmentA0a);
                                    }
                                    createGroupFragmentDialog.A0s(c0a7, "pinned_thread_wizard_tag");
                                    return;
                                }
                                return;
                            }
                            c6h = new C6H();
                            interfaceC875145mA00 = AbstractC44921yC.A00(viewGroup);
                            C24750yX.A0G(interfaceC875145mA00, 0);
                            c6h.A03 = C0RG.A0C;
                            c6h.A00 = interfaceC875145mA00;
                        }
                        interfaceC875145mA00.DA6(c6h, C0RG.A0j, AbstractC22351AkC.A00(415));
                        return;
                    }
                    AbstractC272018e.A05(147786);
                    C24750yX.A0G(c0x0, 0);
                    String stringExtra56 = intent.getStringExtra("intent_handler_delegate_arg1");
                    if (stringExtra56 == null) {
                        return;
                    }
                    try {
                        if (stringExtra56.equals("UNSET_OR_UNRECOGNIZED_ENUM_VALUE")) {
                            num = C0RG.A00;
                        } else if (stringExtra56.equals("AI_LOOKUP")) {
                            num = C0RG.A01;
                        } else if (stringExtra56.equals("AI_STICKERS")) {
                            num = C0RG.A0C;
                        } else if (stringExtra56.equals("ANALYZE_MESSAGES")) {
                            num = C0RG.A0N;
                        } else if (stringExtra56.equals("CATCH_UP")) {
                            num = C0RG.A0Y;
                        } else if (stringExtra56.equals("CHAT_THEME")) {
                            num = C0RG.A0j;
                        } else if (stringExtra56.equals("DELEGATE_TASKS")) {
                            num = C0RG.A0u;
                        } else if (stringExtra56.equals("EDIT_USER_IMAGE")) {
                            num = C0RG.A15;
                        } else if (stringExtra56.equals("ENTITY_CARDS")) {
                            num = C0RG.A1G;
                        } else if (stringExtra56.equals("ENTITY_SUGGESTED_PROMPTS")) {
                            num = C0RG.A1O;
                        } else if (stringExtra56.equals("FIND_A_TIME")) {
                            num = C0RG.A02;
                        } else if (stringExtra56.equals("FIND_IMPORTANT_INFO")) {
                            num = C0RG.A03;
                        } else if (stringExtra56.equals("GET_INFO")) {
                            num = C0RG.A04;
                        } else if (stringExtra56.equals("GREETING_CARD")) {
                            num = C0RG.A05;
                        } else if (stringExtra56.equals("IMAGINE")) {
                            num = C0RG.A06;
                        } else if (stringExtra56.equals("IMAGINE_THIS")) {
                            num = C0RG.A07;
                        } else if (stringExtra56.equals("INTENT_DETECTOR")) {
                            num = C0RG.A08;
                        } else if (stringExtra56.equals("JUST_FOR_US")) {
                            num = C0RG.A09;
                        } else if (stringExtra56.equals("LENSES_LISTS_CREATION")) {
                            num = C0RG.A0A;
                        } else if (stringExtra56.equals("LENSES_TODO_UPDATES")) {
                            num = C0RG.A0B;
                        } else if (stringExtra56.equals("MAGIC_ANSWER")) {
                            num = C0RG.A0D;
                        } else if (stringExtra56.equals("MAGIC_LISTS")) {
                            num = C0RG.A0E;
                        } else if (stringExtra56.equals("MAGIC_MEME")) {
                            num = C0RG.A0F;
                        } else if (stringExtra56.equals("MAGIC_PROMPT")) {
                            num = C0RG.A0G;
                        } else if (stringExtra56.equals("MESSAGE_REPLY")) {
                            num = C0RG.A0H;
                        } else if (stringExtra56.equals("META_AI")) {
                            num = C0RG.A0I;
                        } else if (stringExtra56.equals("META_AI_GIFS")) {
                            num = C0RG.A0J;
                        } else if (stringExtra56.equals("META_AI_POLL")) {
                            num = C0RG.A0K;
                        } else if (stringExtra56.equals("META_AI_TITLE")) {
                            num = C0RG.A0L;
                        } else if (stringExtra56.equals("MIRROR_AND_REFLECT_IMAGE")) {
                            num = C0RG.A0M;
                        } else if (stringExtra56.equals("MIRROR_AND_REFLECT_MESSAGE")) {
                            num = C0RG.A0O;
                        } else if (stringExtra56.equals("MOOD_HOROSCOPE")) {
                            num = C0RG.A0P;
                        } else if (stringExtra56.equals("PERSONALITIES")) {
                            num = C0RG.A0Q;
                        } else if (stringExtra56.equals("PICK_A_PLACE")) {
                            num = C0RG.A0R;
                        } else if (stringExtra56.equals("POETRY")) {
                            num = C0RG.A0S;
                        } else if (stringExtra56.equals("POLAR_BEAR")) {
                            num = C0RG.A0T;
                        } else if (stringExtra56.equals("PREDEFINED_PROMPTS_FOR_ENTITY")) {
                            num = C0RG.A0U;
                        } else if (stringExtra56.equals("PROBLEM_SOLVER")) {
                            num = C0RG.A0V;
                        } else if (stringExtra56.equals("REMINDER")) {
                            num = C0RG.A0W;
                        } else if (stringExtra56.equals("SHARE_A_JOKE")) {
                            num = C0RG.A0X;
                        } else if (stringExtra56.equals("STICKER")) {
                            num = C0RG.A0Z;
                        } else if (stringExtra56.equals("SUGGESTED_ACTIONS")) {
                            num = C0RG.A0a;
                        } else if (stringExtra56.equals("SUGGESTED_PROMPTS_FOR_CHAT")) {
                            num = C0RG.A0b;
                        } else if (stringExtra56.equals("SUGGESTED_PROMPTS_FOR_ENTITY")) {
                            num = C0RG.A0c;
                        } else if (stringExtra56.equals("SUGGESTED_REPLIES")) {
                            num = C0RG.A0d;
                        } else if (stringExtra56.equals("SUGGESTED_SEARCH")) {
                            num = C0RG.A0e;
                        } else if (stringExtra56.equals("SUMMARIES")) {
                            num = C0RG.A0f;
                        } else if (stringExtra56.equals("SUMMARIZE")) {
                            num = C0RG.A0g;
                        } else if (stringExtra56.equals("TASKS")) {
                            num = C0RG.A0h;
                        } else if (stringExtra56.equals("USER_AVOIDED_TOPICS")) {
                            num = C0RG.A0i;
                        } else if (stringExtra56.equals("USER_BIO")) {
                            num = C0RG.A0k;
                        } else if (stringExtra56.equals("USER_FACTS_LIST")) {
                            num = C0RG.A0l;
                        } else if (stringExtra56.equals("USER_ICEBREAKER_PROMPTS")) {
                            num = C0RG.A0m;
                        } else if (stringExtra56.equals("USER_IDENTITY")) {
                            num = C0RG.A0n;
                        } else if (stringExtra56.equals("USER_INTERESTS")) {
                            num = C0RG.A0o;
                        } else if (stringExtra56.equals("USER_JOBS_TO_BE_DONE")) {
                            num = C0RG.A0p;
                        } else if (stringExtra56.equals("USER_PERSONA")) {
                            num = C0RG.A0q;
                        } else if (stringExtra56.equals("USER_PERSONALITY_TRAITS")) {
                            num = C0RG.A0r;
                        } else if (stringExtra56.equals("USER_TEXT_SPEAKING_STYLE")) {
                            num = C0RG.A0s;
                        } else {
                            if (!stringExtra56.equals("USER_WELCOME_MESSAGE")) {
                                throw AnonymousClass001.A0L(stringExtra56);
                            }
                            num = C0RG.A0t;
                        }
                        String stringExtra57 = intent.getStringExtra("intent_handler_delegate_arg2");
                        Long lValueOf = null;
                        if (stringExtra57 == null) {
                            return;
                        }
                        try {
                            lValueOf = Long.valueOf(Long.parseLong(stringExtra57));
                        } catch (NumberFormatException unused2) {
                        }
                        if (lValueOf == null) {
                            return;
                        }
                        String stringExtra58 = intent.getStringExtra("intent_handler_delegate_arg3");
                        String str6 = "ONE_TO_ONE";
                        if (!C24750yX.areEqual(stringExtra58, "ONE_TO_ONE")) {
                            str6 = "GROUP";
                            if (!C24750yX.areEqual(stringExtra58, "GROUP")) {
                                return;
                            }
                        }
                        if (str6.equals("ONE_TO_ONE")) {
                            long jLongValue = lValueOf.longValue();
                            threadKeyA0A = ThreadKey.A0N(jLongValue, jLongValue);
                        } else if (!str6.equals("GROUP")) {
                            return;
                        } else {
                            threadKeyA0A = ThreadKey.A0A(lValueOf.longValue());
                        }
                        String stringExtra59 = intent.getStringExtra("intent_handler_delegate_arg4");
                        Long lValueOf2 = null;
                        if (stringExtra59 == null) {
                            return;
                        }
                        try {
                            lValueOf2 = Long.valueOf(Long.parseLong(stringExtra59));
                        } catch (NumberFormatException unused3) {
                        }
                        if (lValueOf2 == null) {
                            return;
                        }
                        long jLongValue2 = lValueOf2.longValue();
                        if (num.intValue() != 46) {
                            return;
                        }
                        metaAiThreadSummaryBottomSheet = new MetaAiThreadSummaryBottomSheet();
                        Bundle bundleA0G6 = C18N.A0G();
                        bundleA0G6.putLong(AbstractC22351AkC.A00(411), threadKeyA0A.A04);
                        bundleA0G6.putParcelable("THREAD_KEY", threadKeyA0A);
                        bundleA0G6.putLong(AbstractC22351AkC.A00(412), C140686i6.A00.A02(threadKeyA0A));
                        bundleA0G6.putLong("RESPONSE_ID_ARG", jLongValue2);
                        bundleA0G6.putLong(AbstractC22351AkC.A00(297), 2L);
                        bundleA0G6.putBoolean("IS_E2EE_ARG", false);
                        metaAiThreadSummaryBottomSheet.setArguments(bundleA0G6);
                        if (c0x0.A1S() || c0x0.A0B) {
                            return;
                        } else {
                            str2 = "MetaAiThreadSummaryBottomSheet";
                        }
                    } catch (IllegalArgumentException unused4) {
                        return;
                    }
                }
            }
        } else if (intent.getBooleanExtra(C18M.A00(113), false) && intent.getStringExtra("thread_name") != null) {
            this.A07.get();
            C24750yX.A0G(c0x0, 2);
            String stringExtra60 = intent.getStringExtra("thread_name");
            Parcelable parcelableExtra2 = intent.getParcelableExtra("thread_key");
            if (parcelableExtra2 == null || stringExtra60 == null) {
                return;
            }
            String stringExtra61 = intent.getStringExtra("community_id");
            String stringExtra62 = intent.getStringExtra("group_id");
            CHG chg3 = MigBottomSheetDialogFragment.A00;
            Bundle bundleA0G7 = C18N.A0G();
            bundleA0G7.putParcelable("threadKey", parcelableExtra2);
            bundleA0G7.putString("threadName", stringExtra60);
            bundleA0G7.putString("communityId", stringExtra61);
            bundleA0G7.putString("groupId", stringExtra62);
            bundleA0G7.putBoolean("from_notification", booleanExtra4);
            metaAiThreadSummaryBottomSheet = new ChatCaptainInviteBottomSheetFragment();
            metaAiThreadSummaryBottomSheet.setArguments(bundleA0G7);
            str2 = "ChatCaptainInviteBottomSheetFragment";
        } else {
            if (intent.getBooleanExtra("edit_channel", false)) {
                this.A07.get();
                C24750yX.A0G(viewGroup, 2);
                InterfaceC875145m interfaceC875145mA0011 = AbstractC44921yC.A00(viewGroup);
                ThreadKey threadKey6 = (ThreadKey) intent.getParcelableExtra("thread_key");
                long jA0014 = DB8.A00(intent, "community_id");
                Uri data5 = intent.getData();
                if (data5 == null) {
                    throw AnonymousClass001.A0P("incoming intent uri cannot be null");
                }
                String queryParameter8 = data5.getQueryParameter(AbstractC22351AkC.A00(739));
                boolean z2 = queryParameter8 != null ? Boolean.parseBoolean(queryParameter8) : false;
                if (threadKey6 != null) {
                    int i14 = C23337B4h.A0i;
                    AbstractC22407Al7.A00(activity, interfaceC875145mA0011, EnumC25891CIl.A02, threadKey6, Long.valueOf(jA0014), null, "EDIT", null, data5.getQueryParameter("parent_surface"), null, null, null, null, false, true, true, z2, false, false);
                    return;
                }
                return;
            }
            if (intent.getBooleanExtra("open_channel", false)) {
                CHG chg4 = MigBottomSheetDialogFragment.A00;
                C24750yX.A0G(c0x0, 0);
                Fragment fragmentA0a2 = c0x0.A0a("ChannelJoiningBottomSheetDialogFragment");
                if (fragmentA0a2 instanceof C09Z) {
                    ((C09Z) fragmentA0a2).A10();
                }
                ((DB8) this.A07.get()).A08(activity, intent, viewGroup, c0x0, fbUserSession, new C4Wc(c84083vS, this));
                return;
            }
            intent.putExtra("from_notification", booleanExtra4);
            String str7 = "trigger2";
            if (!intent.hasExtra("trigger2")) {
                str7 = "entrypoint";
                if (intent.hasExtra("entrypoint")) {
                    navigationTriggerA03 = (NavigationTrigger) intent.getParcelableExtra(str7);
                } else if (intent.hasExtra("trigger")) {
                    navigationTriggerA03 = NavigationTrigger.A05(intent.getStringExtra("trigger"));
                } else if (booleanExtra4) {
                    navigationTriggerA03 = NavigationTrigger.A03("from_notification");
                    CHG chg5 = MigBottomSheetDialogFragment.A00;
                    C24750yX.A0G(c0x0, 0);
                    Fragment fragmentA0a3 = c0x0.A0a("ChannelJoiningBottomSheetDialogFragment");
                    if (fragmentA0a3 instanceof C09Z) {
                        ((C09Z) fragmentA0a3).A10();
                    }
                } else {
                    navigationTriggerA03 = NavigationTrigger.A03("from_intent");
                }
                if (navigationTriggerA03 == null) {
                    navigationTriggerA03 = NavigationTrigger.A03(XplatRemoteAsset.UNKNOWN);
                }
                ThreadViewMessagesInitParams threadViewMessagesInitParams = (ThreadViewMessagesInitParams) intent.getParcelableExtra("thread_view_messages_init_params");
                try {
                    if (!(intent.getSerializableExtra("extra_thread_view_source") instanceof EnumC28021Bz) || (enumC28021BzA01 = (EnumC28021Bz) intent.getSerializableExtra("extra_thread_view_source")) == null) {
                        enumC28021BzA01 = AbstractC136606an.A01(EnumC28021Bz.A1r, intent.getStringExtra("extra_thread_view_source_string"));
                    }
                    if ("notification".equals(intent.getStringExtra("trigger"))) {
                        enumC28021BzA01 = EnumC28021Bz.A1o;
                    } else if (enumC28021BzA01 == null) {
                        enumC28021BzA01 = EnumC28021Bz.A1r;
                    }
                } catch (BadParcelableException e4) {
                    C18960nH.A0Q("MainActivityIntentHandler", e4, e4.getMessage() != null ? e4.getMessage() : "null message");
                    enumC28021BzA01 = EnumC28021Bz.A1r;
                }
                MessageDeepLinkInfo messageDeepLinkInfo = (MessageDeepLinkInfo) intent.getParcelableExtra("extra_thread_view_message_to_show");
                int intExtra6 = intent.getIntExtra("thread_settings_page_id", 0);
                boolean booleanExtra8 = intent.getBooleanExtra("show_add_members_page", false);
                if (intent.getBooleanExtra("EXTRA_OPEN_FRIEND_REQUEST_FOLDER", false)) {
                    String stringExtra63 = intent.getStringExtra("user_id");
                    this.A01.get();
                    if (stringExtra63 != null) {
                        FolderNameDrawerFolderKey folderNameDrawerFolderKey = new FolderNameDrawerFolderKey(EnumC28011By.A0J);
                        C52 c52 = new C52(EnumC34131dQ.A3e, C29V.A09);
                        String strA0t = C18N.A0t(activity, 2132030341);
                        Parcelable.Creator creator2 = HeterogeneousMap.CREATOR;
                        C35821gg c35821ggA00 = C35811gf.A00();
                        AnonymousClass289 anonymousClass289 = C7JS.A01;
                        C7JS c7js = new C7JS();
                        c7js.A00 = stringExtra63;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c35821ggA00.A01(anonymousClass289, c7js);
                        c84083vS.A01(new BRJ(null, CKX.A0I, c52, folderNameDrawerFolderKey, c35821ggA00.A00(), null, strA0t, null));
                        return;
                    }
                    return;
                }
                String stringExtra64 = intent.getStringExtra("thread_type");
                if (stringExtra64 == null || !stringExtra64.equals(GEN.A01(C0RG.A0C))) {
                    z = false;
                    if (threadKeyA002.A1L()) {
                        G3L g3l = (G3L) C272118f.A01(99240);
                        C24750yX.A0G(fbUserSession, 0);
                        if (C18N.A1X(C53222Yx.A00((C53222Yx) C273418w.A0D(g3l.A01)), 36318990783560502L)) {
                            LiveData liveDataAU7 = ((E9N) C273418w.A0D(g3l.A02)).AU7(threadKeyA002);
                            liveDataAU7.observeForever(new C34562GbZ(liveDataAU7, fbUserSession, threadKeyA002, g3l, enumC28021BzA01));
                        }
                    }
                } else {
                    z = true;
                    ((C118315hS) C272118f.A01(68126)).A0E(fbUserSession, EnumC28201Db.A0O, enumC28021BzA01, Long.valueOf(threadKeyA002.A04), AbstractC50862Ofx.A00(41));
                }
                boolean booleanExtra9 = intent.getBooleanExtra("open_page_pre_call_bottom_sheet", false);
                boolean booleanExtra10 = intent.getBooleanExtra("launch_audio_vm_bottom_sheet", false);
                boolean booleanExtra11 = intent.getBooleanExtra("send_default_reply_message", false);
                String stringExtra65 = intent.getStringExtra("default_reply_message_text");
                boolean booleanExtra12 = intent.getBooleanExtra("open_keyboard_for_custom_message", false);
                boolean booleanExtra13 = intent.getBooleanExtra("is_caller_for_unanswered_call", false);
                C141006ie c141006ie = new C141006ie();
                c141006ie.A08 = threadKey;
                c141006ie.A0A = messageDeepLinkInfo;
                c141006ie.A09 = navigationTriggerA03;
                c141006ie.A02(enumC28021BzA01);
                c141006ie.A0C = threadViewMessagesInitParams;
                c141006ie.A02 = intExtra6;
                c141006ie.A0D = z ? FKV.A02 : null;
                c141006ie.A00 = intent.getIntExtra("broadcast_channel_membership_milestone_number", 0);
                c141006ie.A0c = intent.getBooleanExtra("launch_thread_view_as_activity", false);
                c141006ie.A0f = booleanExtra8;
                c141006ie.A0h = booleanExtra9;
                c141006ie.A0R = intent.getStringExtra("page_pre_call_ad_id");
                c141006ie.A0e = booleanExtra10;
                c141006ie.A0i = booleanExtra11;
                c141006ie.A0H = stringExtra65;
                c141006ie.A0g = booleanExtra12;
                c141006ie.A0V = booleanExtra13;
                ThreadViewParams threadViewParams = new ThreadViewParams(c141006ie);
                ThreadViewParams threadViewParams2 = (ThreadViewParams) intent.getParcelableExtra("extra_thread_view_params");
                if (threadViewParams2 != null) {
                    boolean booleanExtra14 = intent.getBooleanExtra("open_page_pre_call_bottom_sheet", false);
                    C141006ie c141006ie2 = new C141006ie();
                    c141006ie2.A01(threadViewParams);
                    c141006ie2.A01(threadViewParams2);
                    c141006ie2.A0h = booleanExtra14;
                    c141006ie2.A0R = booleanExtra14 ? intent.getStringExtra("page_pre_call_ad_id") : null;
                    threadViewParams = new ThreadViewParams(c141006ie2);
                }
                C1ZS.A01(c84083vS.A01).A0F(threadViewParams);
                concurrentLinkedQueue = AbstractC84093vT.A00;
                if (!concurrentLinkedQueue.isEmpty()) {
                    pendingIntent.send();
                }
                if ("com.oculus.metacam.action.SCREENSHARE".equals(intent.getAction())) {
                    AbstractC44921yC.A00(viewGroup).DA5(new CastToFriendsDialog(), "MainActivityIntentHandler");
                }
                if (intent.getBooleanExtra("EXTRA_ACCOUNT_SWITCH_WITH_NOTIFICATION_PENDING_INTENT", false)) {
                }
                if (intent.getBooleanExtra(AbstractC165597oP.A00(312), false)) {
                }
                if (intent.getBooleanExtra("EXTRA_SHOW_QA_MANAGE_PRIVATE_REPLY", false)) {
                }
                if (intent.getBooleanExtra("EXTRA_SHOW_AR_EFFECT_DEEP_LINKING_PREVIEW", false)) {
                    InterfaceC875145m interfaceC875145mA0032 = AbstractC44921yC.A00(viewGroup);
                    String str42 = effectProfileCardParams.A01;
                    C24750yX.A0G(interfaceC875145mA0032, 1);
                    EffectDeepLinkingVideoPreviewFragment effectDeepLinkingVideoPreviewFragment2 = new EffectDeepLinkingVideoPreviewFragment();
                    Bundle bundleA0G22 = C18N.A0G();
                    bundleA0G22.putParcelable("EFFECT_ITEM_EXTRA", effectItem);
                    bundleA0G22.putString("CRYPTO_HASH", str42);
                    effectDeepLinkingVideoPreviewFragment2.setArguments(bundleA0G22);
                    interfaceC875145mA0032.DA5(effectDeepLinkingVideoPreviewFragment2, "DEEP_LINKING_PREVIEW_FRAGMENT");
                }
                if (intent.getBooleanExtra("community_admin_setup_general_chat", false)) {
                }
                if (intent.getBooleanExtra(ECE.A00(60), false)) {
                }
                if (intent.getBooleanExtra("open_broadcast_channel_directory", false)) {
                }
                if (intent.getBooleanExtra("use_in_app_browser", false)) {
                    uriA04 = C0C4.A04(intent.getStringExtra("target_url"));
                    gtb = (GTB) AbstractC272018e.A05(101283);
                    if (gtb.A0G(uriA04, fbUserSession)) {
                    }
                }
                if (intent.getBooleanExtra("member_chat_suggestion", false)) {
                }
                if (intent.getBooleanExtra("create_channel", false)) {
                    db82 = (DB8) this.A07.get();
                    c4Wc = new C4Wc(c84083vS, this);
                    C18O.A1L(fbUserSession, 0, viewGroup);
                    C24750yX.A0G(c0x0, 4);
                    jA004 = DB8.A00(intent, "group_id");
                    jA005 = DB8.A00(intent, "community_id");
                    booleanExtra3 = intent.getBooleanExtra("is_request_to_join_selected", false);
                    if (jA004 <= 0) {
                        DB8.A05(activity, fbUserSession, new DLH(activity, intent, viewGroup, c0x0, fbUserSession, c4Wc, db82, jA004, jA005, booleanExtra3), db82, (Executor) C272118f.A01(16398), jA004, jA005, false);
                    }
                }
                if (intent.getBooleanExtra("community_chat_member_join", false)) {
                    int intExtra22 = intent.getIntExtra("community_channel_invite_entrypoint", -1);
                    if (intExtra22 == -1) {
                    }
                    String stringExtra192 = intent.getStringExtra("community_channel_invite_logging_entrypoint");
                    AbstractC272018e.A05(163933);
                    DAS dasA004 = D0A.A00(activity, c0x0, Pj8.A0u, fbUserSession, str, communityMessagingJoinFlowEntrypoint3, stringExtra192, new C22453Alt(c84083vS, 2));
                    String stringExtra202 = intent.getStringExtra("community_id");
                    String stringExtra212 = intent.getStringExtra("group_id");
                    String stringExtra222 = intent.getStringExtra("community_chat_id");
                    Preconditions.checkNotNull(stringExtra202);
                    Preconditions.checkNotNull(stringExtra222);
                    dasA004.A06(fbUserSession, stringExtra202, stringExtra222, stringExtra212, false);
                }
                if (intent.getBooleanExtra("community_messaging_join_community", false)) {
                    intExtra = intent.getIntExtra("community_channel_invite_entrypoint", -1);
                    if (intExtra == -1) {
                    }
                    String stringExtra232 = intent.getStringExtra("community_channel_invite_logging_entrypoint");
                    AbstractC272018e.A05(163933);
                    DAS dasA0022 = D0A.A00(activity, c0x0, Pj8.A0u, fbUserSession, str, communityMessagingJoinFlowEntrypoint2, stringExtra232, new C22453Alt(c84083vS, 3));
                    String stringExtra242 = intent.getStringExtra("community_id");
                    String stringExtra252 = intent.getStringExtra("group_id");
                    Preconditions.checkNotNull(stringExtra242);
                    Preconditions.checkNotNull(stringExtra252);
                    dasA0022.A05(fbUserSession, stringExtra242, stringExtra252);
                }
                if (intent.getBooleanExtra("extra_open_top_level_event_creation", false)) {
                    String stringExtra262 = intent.getStringExtra("community_id");
                    Preconditions.checkNotNull(stringExtra262);
                    long j22 = Long.parseLong(stringExtra262);
                    String stringExtra272 = intent.getStringExtra("group_id");
                    Preconditions.checkNotNull(stringExtra272);
                    Long.parseLong(stringExtra272);
                    AbstractC272018e.A05(82562);
                    D06.A00(AbstractC44921yC.A00(viewGroup), j22);
                }
                if (intent.getBooleanExtra("create_nickname", false)) {
                    this.A07.get();
                    C24750yX.A0J(viewGroup, c0x0);
                    jA003 = DB8.A00(intent, "community_id");
                    if (jA003 > 0) {
                    }
                }
                if (intent.getBooleanExtra("edit_contextual_profile", false)) {
                    DB8 db832 = (DB8) this.A07.get();
                    C18O.A1L(fbUserSession, 0, viewGroup);
                    C24750yX.A0G(c0x0, 4);
                    DB8.A05(activity, fbUserSession, new DLG(AbstractC44921yC.A00(viewGroup)), db832, (Executor) C272118f.A01(16398), DB8.A00(intent, "group_id"), DB8.A00(intent, "community_id"), false);
                }
                if (intent.getBooleanExtra("create_chat_suggestion", false)) {
                    C0M4 c0m43 = this.A07;
                    ((DB8) c0m43.get()).A09(activity, intent, viewGroup, c0x0, fbUserSession, new C4Wc(c84083vS, this));
                    db8 = (DB8) c0m43.get();
                    C18O.A1L(fbUserSession, 0, viewGroup);
                    C24750yX.A0G(c0x0, 4);
                    jA00 = DB8.A00(intent, "group_id");
                    jA002 = DB8.A00(intent, "community_id");
                    str3 = "";
                    stringExtra5 = intent.getStringExtra("channel_creation_entry_point");
                    if (stringExtra5 != null) {
                        str3 = stringExtra5;
                    }
                    booleanExtra2 = intent.getBooleanExtra("is_request_to_join_selected", false);
                    if (jA00 <= 0) {
                        int i82 = C23337B4h.A0i;
                        AbstractC22407Al7.A00(activity, AbstractC44921yC.A00(viewGroup), EnumC25891CIl.A02, str, Long.valueOf(jA002), str, C18M.A00(128), String.valueOf(jA00), str, str, str3, str, str, false, true, true, false, db8.A0A.A02(fbUserSession, jA00), booleanExtra2);
                    }
                }
                if (intent.getBooleanExtra("set_channel_notification", false)) {
                    DB8 db842 = (DB8) this.A07.get();
                    C24750yX.A0G(fbUserSession, 0);
                    final int i92 = 1;
                    C24750yX.A0G(viewGroup, 3);
                    data3 = intent.getData();
                    if (data3 != null) {
                    }
                }
                if (intent.getBooleanExtra("show_channel_member_list", false)) {
                    this.A07.get();
                    C24750yX.A0G(viewGroup, 2);
                    long jA0062 = DB8.A00(intent, "group_id");
                    long jA0072 = DB8.A00(intent, "community_id");
                    threadKey3 = (ThreadKey) intent.getParcelableExtra("thread_key");
                    if (threadKey3 != null) {
                    }
                }
                if (intent.getBooleanExtra("set_community_notification", false)) {
                    this.A07.get();
                    C18O.A1L(fbUserSession, 0, viewGroup);
                    long jA0082 = DB8.A00(intent, "group_id");
                    long jA0092 = DB8.A00(intent, "community_id");
                    C27797D4s c27797D4s22 = new C27797D4s();
                    c27797D4s22.A02(new CommunityExtraData(str, str, false, str, str, str, String.valueOf(jA0082), str, jA0092));
                    EVl.A0O.A00(AbstractC44921yC.A00(viewGroup), ThreadKey.A09(jA0092), c27797D4s22.A01());
                }
                if (intent.getBooleanExtra("open_channel_list", false)) {
                    ((DB8) this.A07.get()).A09(activity, intent, viewGroup, c0x0, fbUserSession, new C4Wc(c84083vS, this));
                }
                if (intent.getStringExtra("community_id") != null) {
                    DB8 db852 = (DB8) this.A07.get();
                    C24750yX.A0G(fbUserSession, 0);
                    C24750yX.A0G(viewGroup, 3);
                    data2 = intent.getData();
                    if (data2 != null) {
                    }
                }
                if (intent.getStringExtra("group_id") != null) {
                    this.A07.get();
                    C24750yX.A0G(c0x0, 0);
                    stringExtra4 = intent.getStringExtra("group_id");
                    if (stringExtra4 != null) {
                    }
                }
                if (intent.getBooleanExtra("show_pinned_messages_list", false)) {
                }
                if (intent.getBooleanExtra("open_communities_list", false)) {
                }
                if (intent.getBooleanExtra("open_channel_direct_invite_sheet", false)) {
                    DB8 db872 = (DB8) this.A07.get();
                    C18O.A1L(fbUserSession, 0, viewGroup);
                    C273418w c273418wA032 = C273318u.A03(db872.A01.A00.A00, 81953);
                    threadKey2 = (ThreadKey) intent.getParcelableExtra("thread_key");
                    if (threadKey2 != null) {
                    }
                }
                if (intent.getBooleanExtra("open_pending_member_requests_screen", false)) {
                    AbstractC272018e.A05(147696);
                    C24750yX.A0H(fbUserSession, 0, viewGroup);
                    long jA00102 = A00(intent, "group_id");
                    long jA00112 = A00(intent, "community_id");
                    C27797D4s c27797D4s32 = new C27797D4s();
                    c27797D4s32.A02(new CommunityExtraData(str, str, false, str, str, str, String.valueOf(jA00102), str, jA00112));
                    c27797D4s32.A02(CommunityMemberListSource.A0K);
                    C23338B4i.A0d.A01(AbstractC44921yC.A00(viewGroup), EnumC28011By.A0F, ThreadKey.A09(jA00112), c27797D4s32.A01());
                }
                if (intent.getBooleanExtra("open_pending_member_chat_suggestions_screen", false)) {
                    AbstractC272018e.A05(147676);
                    C24750yX.A0G(viewGroup, 1);
                    long jA00122 = A00(intent, "group_id");
                    long jA00132 = A00(intent, "community_id");
                    stringExtra3 = intent.getStringExtra(Property.SYMBOL_Z_ORDER_SOURCE);
                    if (stringExtra3 == null) {
                    }
                    AbstractC26349Cc1.A00(AbstractC44921yC.A00(viewGroup), EnumC28011By.A0E, stringExtra3, jA00132, jA00122, false);
                }
                if (intent.getBooleanExtra("open_thread_member_requests_screen", false)) {
                    AbstractC272018e.A05(147696);
                    C24750yX.A0G(viewGroup, 2);
                    threadKeyA0Q = ThreadKey.A0Q(intent.getStringExtra("thread_key"), true);
                    if (threadKeyA0Q != null) {
                    }
                }
                if (intent.getBooleanExtra("show_chat_host_invite_picker", false)) {
                }
                if (intent.getBooleanExtra("turn_off_channel_quiet_mode", false)) {
                    this.A07.get();
                    C24750yX.A0G(fbUserSession, 0);
                    LEM.A00(activity, fbUserSession, new C4PX(0), (LEM) C272118f.A01(131715), new LEO("com.bloks.www.groups.chats.turn_off_quiet_mode_thread_async_action", C18O.A0x("thread_id", C18O.A0g(threadKey))), C05A.A0E());
                }
                if (intent.getBooleanExtra("show_p2m_informational_bottom_sheet", false)) {
                }
                extras = intent.getExtras();
                if (extras != null) {
                    C5JW.A00((C5JW) AbstractC272018e.A05(83072), communityMessagingNotificationsLoggerModel);
                }
                c84103vV = (C84103vV) C272118f.A01(82852);
                c84103vV.A03("join_flow_intent_handle_start");
                booleanExtra = intent.getBooleanExtra("is_community_invite", false);
                boolean booleanExtra62 = intent.getBooleanExtra("is_community_channel_invite", false);
                boolean booleanExtra72 = intent.getBooleanExtra("is_community_event_invite", false);
                if (booleanExtra) {
                }
                int intExtra32 = intent.getIntExtra("community_channel_invite_entrypoint", -1);
                if (intExtra32 == -1) {
                }
                data = intent.getData();
                if (data != null) {
                    queryParameter = "";
                }
                Pj8[] pj8ArrValues3 = Pj8.values();
                length = pj8ArrValues3.length;
                i = 0;
                while (true) {
                    if (i >= length) {
                    }
                    i++;
                }
                if (data != null) {
                    queryParameter2 = "";
                }
                Pj8[] pj8ArrValues22 = Pj8.values();
                length2 = pj8ArrValues22.length;
                i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                    }
                    i2++;
                }
                if (communityMessagingJoinFlowEntrypoint != null) {
                    if (pj82 != Pj8.A0H) {
                    }
                }
                AbstractC272018e.A05(163933);
                DAS dasA0032 = D0A.A00(activity, c0x0, pj8, fbUserSession, str, communityMessagingJoinFlowEntrypoint, str, new C22453Alt(c84083vS, 4));
                stringExtra = intent.getStringExtra("community_id");
                String stringExtra362 = intent.getStringExtra("group_id");
                String stringExtra372 = intent.getStringExtra("thread_key");
                strA00 = AbstractC26322CbZ.A00(data);
                if (data == null) {
                }
                queryParameter3 = "";
                if (data == null) {
                }
                C24750yX.A0G(string, 0);
                C84103vV.A00(c84103vV).markerStart(231285116);
                MarkerEditor markerEditorWithMarker22 = C84103vV.A00(c84103vV).withMarker(231285116);
                markerEditorWithMarker22.annotate("send_source", queryParameter3);
                markerEditorWithMarker22.annotate("join_source", queryParameter4);
                markerEditorWithMarker22.annotate("invite_url", string);
                markerEditorWithMarker22.markerEditingCompleted();
                if (stringExtra != null) {
                }
                if (strA00 != null) {
                }
            }
        }
        metaAiThreadSummaryBottomSheet.A0x(c0x0, str2);
    }
}
