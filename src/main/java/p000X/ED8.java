package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.protocol.LinkedFbUserFromIgSessionInfo;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.fblibraries.fblogin.SsoSource;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.mantle.common.mantledatavalue.MantleDataValue;
import com.facebook.mantle.logger.MantleLogger;
import com.facebook.messaging.accountswitch.SwitchAccountActivity;
import com.facebook.messaging.accountswitch.protocol.GetUnseenCountsNotificationResult;
import com.facebook.messaging.accountswitch.protocol.SwitchAccountFetchResult;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.invites.InviteLinkActivity;
import com.facebook.messaging.media.download.params.response.DownloadedMedia;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.msys.core.MsysFetchThreadListOperation;
import com.facebook.messaging.newfriendbump.bottomsheet.turnonupsell.NewFriendBumpTurnOnUpsellBottomSheetFragment;
import com.facebook.messaging.notify.MultipleAccountsNewMessagesNotification;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummary;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySetting;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySettingsData;
import com.facebook.messenger.plugins.incomingmessagehandler.OrcaIncomingMessageHandlerPluginPostmailbox;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxObservable;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.TransportAgnosticLogging;
import com.facebook.pages.app.clicktomessengerads.reportedoutcomes.permissions.p084ui.fragments.ReportedOutcomesPermissionsFragment;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.tiles.UserTileView;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.widget.tokenizedtypeahead.TokenizedAutoCompleteTextView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ED8 implements C4LW {

    /* renamed from: $t */
    public final int f1617$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public ED8(Object obj, Object obj2, int i) {
        this.f1617$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    public static ED8 A00(Object obj, Object obj2, int i) {
        return new ED8(obj, obj2, i);
    }

    @NeverInline
    public static Object A01(ED8 ed8, Object obj) {
        C24750yX.A0G(obj, 0);
        return ed8.A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:325:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:481:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(int i, Object obj, Object obj2) {
        MsysFetchThreadListOperation msysFetchThreadListOperation;
        Map map;
        TreeJNI treeJNI;
        Object obj3;
        Object obj4;
        HT4 ht4;
        HT4 ht4A0J;
        TreeJNI treeJNIA0L;
        C0FN c0fnA0c;
        Intent intent;
        Context context;
        FNR fnr;
        HT4 ht42;
        HT4 ht4A0J2;
        TreeJNI treeJNIA0L2;
        int i2;
        HT4 ht43;
        HT4 ht4A0J3;
        EVW evw;
        ED8 ed8;
        TreeJNI treeJNI2;
        C273418w c273418w;
        switch (i) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ED8 ed82 = (ED8) obj;
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj2;
                if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, C31196Eie.class, -122164600, -21266496)) != null && (treeJNIA0L = ht4A0J.A0L(-374028873, C31195Eid.class, -1042684977)) != null) {
                    F4I f4i = (F4I) ed82.A01;
                    f4i.A09 = !treeJNIA0L.getBooleanValue(-756033178);
                    f4i.A1d();
                }
                ((G2N) ed82.A00).A00 = false;
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C124065sl.A00((FbUserSession) ((ED8) obj).A00, HKX.A00, 0L, false);
                return;
            case 44:
                A08(obj2, obj);
                return;
            case 45:
                ED8 ed83 = (ED8) obj;
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ((FbDraweeView) ed83.A01).A00.A00().A08(drawable, InterfaceC84623wX.A01);
                    return;
                }
                return;
            case 46:
                A04(obj2, obj);
                return;
            case 47:
                A0E(obj2, obj);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ed8 = (ED8) obj;
                treeJNI2 = (TreeJNI) ECI.A0v(obj2);
                if (treeJNI2 != null) {
                    NewFriendBumpTurnOnUpsellBottomSheetFragment newFriendBumpTurnOnUpsellBottomSheetFragment = (NewFriendBumpTurnOnUpsellBottomSheetFragment) ed8.A01;
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    c273418w = newFriendBumpTurnOnUpsellBottomSheetFragment.A02;
                    C18N.A1I(C273418w.A0A(c273418w), C1DM.A3K, treeJNI2.getBooleanValue(1359208095));
                    C82653sT.A05((FbUserSession) ed8.A00, treeJNI2.getBooleanValue(1359208095));
                    return;
                }
                return;
            case 49:
                ed8 = (ED8) obj;
                treeJNI2 = (TreeJNI) ECI.A0v(obj2);
                if (treeJNI2 != null) {
                    c273418w = ((GBW) ed8.A01).A03;
                    C18N.A1I(C273418w.A0A(c273418w), C1DM.A3K, treeJNI2.getBooleanValue(1359208095));
                    C82653sT.A05((FbUserSession) ed8.A00, treeJNI2.getBooleanValue(1359208095));
                    return;
                }
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                A0F(obj2, obj);
                return;
            case 51:
                A06(obj2, obj);
                return;
            case 52:
                A0D(obj2, obj);
                return;
            case 53:
                ED8 ed84 = (ED8) obj;
                User user = (User) obj2;
                C30607EVz c30607EVz = (C30607EVz) ed84.A00;
                if (c30607EVz.isAdded()) {
                    NavigationTrigger navigationTrigger = C30607EVz.A1A;
                    c30607EVz.A0p.get();
                    if (C136906bI.A00(c30607EVz.getParentFragmentManager(), new C35002Giu(ed84, 3), user)) {
                        C34229GDq c34229GDq = c30607EVz.A0K;
                        TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView = c34229GDq.A0N;
                        if (tokenizedAutoCompleteTextView != null) {
                            AbstractC22359AkK.A1A(tokenizedAutoCompleteTextView, c34229GDq.A04);
                            return;
                        }
                        return;
                    }
                }
                C30607EVz.A0I(c30607EVz, (User) ed84.A01);
                return;
            case 54:
                ED8 ed85 = (ED8) obj;
                Boolean bool = (Boolean) obj2;
                if (bool == null || !bool.booleanValue()) {
                    C32940FfY c32940FfY = (C32940FfY) ed85.A01;
                    c0fnA0c = ECI.A0c(c32940FfY.A04);
                    intent = (Intent) ed85.A00;
                    context = c32940FfY.A00;
                    c0fnA0c.A0B(context, intent);
                    return;
                }
                return;
            case 55:
                A09(obj2, obj);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                A0B(obj2, obj);
                return;
            case 57:
                ED8 ed86 = (ED8) obj;
                AbstractMap abstractMap = (AbstractMap) obj2;
                ImmutableList.Builder builder = ImmutableList.builder();
                if (abstractMap != null) {
                    C4GG c4ggA0e = C18N.A0e((ImmutableCollection) ed86.A01);
                    while (c4ggA0e.hasNext()) {
                        Object next = c4ggA0e.next();
                        if (abstractMap.containsKey(next) && (obj4 = abstractMap.get(next)) != null) {
                            builder.add(obj4);
                        }
                    }
                }
                ((AbstractC62992t9) ed86.A00).set(builder.build());
                return;
            case 58:
                ED8 ed87 = (ED8) obj;
                if (obj2 == null) {
                    C273418w.A06(((C35467Gso) ed87.A01).A03).DBI("ThreadsFetcher", "fail to retrieve tlc threadsummary");
                }
                obj3 = ed87.A00;
                ECF.A1Z(obj3, obj2);
                return;
            case 59:
                ED8 ed88 = (ED8) obj;
                ImmutableList immutableListA01 = ((C32971FgN) ed88.A00).A01(FOT.A02, null, (ImmutableList) obj2, null, null, null, "hoisted_threads");
                C34661GdF c34661GdF = (C34661GdF) ed88.A01;
                CallerContext callerContext = C34661GdF.A04;
                SettableFuture settableFuture = c34661GdF.A03;
                if (settableFuture == null) {
                    C24750yX.A0O("resultFuture");
                    throw C0RU.createAndThrow();
                }
                settableFuture.set(immutableListA01);
                return;
            case 60:
                ED8 ed89 = (ED8) obj;
                C34320GIa c34320GIa = (C34320GIa) obj2;
                if (c34320GIa == null) {
                    C34341GIx.A01((FTB) ed89.A00, (C34341GIx) ed89.A01, C0RG.A00, null);
                    return;
                }
                Integer num = c34320GIa.A01;
                C34341GIx c34341GIx = (C34341GIx) ed89.A01;
                if (num == null) {
                    C34341GIx.A00((FTB) ed89.A00, c34320GIa.A00, c34341GIx);
                    return;
                } else {
                    C34341GIx.A01((FTB) ed89.A00, c34341GIx, num, c34320GIa.A02);
                    return;
                }
            case 61:
                ED8 ed810 = (ED8) obj;
                String str = (String) obj2;
                C24750yX.A0G(str, 0);
                try {
                    JSONObject jSONObjectA18 = C18N.A18(str);
                    if (jSONObjectA18.optBoolean("success", false)) {
                        return;
                    }
                    ((GSJ) ed810.A01).A06(AbstractC93744aC.A0v("Error code %d", Arrays.copyOf(new Object[]{Integer.valueOf(jSONObjectA18.optInt(TraceFieldType.ErrorCode, 0))}, 1)));
                    return;
                } catch (Throwable th) {
                    ed810.onFailure(th);
                    return;
                }
            case 62:
            case 71:
                obj3 = ((ED8) obj).A01;
                ECF.A1Z(obj3, obj2);
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj2;
                ((C4LW) ((ED8) obj).A00).onSuccess((interfaceC50532OXf == null || (treeJNI = (TreeJNI) interfaceC50532OXf.BAr()) == null) ? null : AbstractC22355AkG.A0n(treeJNI, -934426595));
                return;
            case 64:
                ED8 ed811 = (ED8) obj;
                msysFetchThreadListOperation = (MsysFetchThreadListOperation) ed811.A00;
                map = (ConcurrentHashMap) ed811.A01;
                msysFetchThreadListOperation.A03(map);
                return;
            case 65:
                ED8 ed812 = (ED8) obj;
                msysFetchThreadListOperation = (MsysFetchThreadListOperation) ed812.A00;
                map = (HashMap) ed812.A01;
                msysFetchThreadListOperation.A03(map);
                return;
            case 66:
                A05(obj2, obj);
                return;
            case 67:
                ED8 ed813 = (ED8) obj;
                C4JZ c4jzA00 = AbstractC31411Sq.A00();
                String str2 = ((FbUserSessionImpl) ((FbUserSession) ed813.A00)).A01;
                AbstractMap abstractMap2 = (AbstractMap) ed813.A01;
                c4jzA00.Bgg(str2, AbstractC93734aB.A17("wa_push_id", abstractMap2), AbstractC93734aB.A17("pinid", abstractMap2));
                return;
            case 68:
                A07(obj2, obj);
                return;
            case 69:
                ED8 ed814 = (ED8) obj;
                ThreadSummary threadSummary = (ThreadSummary) obj2;
                if (threadSummary != null) {
                    ThreadKey threadKey = threadSummary.A0i;
                    if (threadKey.A12() && (evw = ((G5s) ed814.A01).A0B) != null) {
                        evw.A1X(threadKey);
                        return;
                    }
                }
                G5s g5s = (G5s) ed814.A01;
                EVW evw2 = g5s.A0B;
                if (evw2 != null) {
                    evw2.A1X(ECI.A0P(g5s.A01, AbstractC22358AkJ.A0B((User) ed814.A00)));
                    return;
                }
                return;
            case 70:
                ED8 ed815 = (ED8) obj;
                ReachabilitySettingsData reachabilitySettingsData = (ReachabilitySettingsData) obj2;
                if (reachabilitySettingsData != null) {
                    C4GG c4ggA0e2 = C18N.A0e(reachabilitySettingsData.A01);
                    while (c4ggA0e2.hasNext()) {
                        ReachabilitySetting reachabilitySetting = (ReachabilitySetting) c4ggA0e2.next();
                        if (reachabilitySetting != null && C24750yX.areEqual(((ReachabilitySetting) ed815.A00).A06, reachabilitySetting.A06)) {
                            ((C34106G5n) ed815.A01).A09.A1f(reachabilitySetting);
                        }
                    }
                    return;
                }
                return;
            case 72:
                ED8 ed816 = (ED8) obj;
                if (obj2 == null) {
                    ed816.onFailure(AnonymousClass001.A0T("ThreadSummary is null"));
                    return;
                } else {
                    AbstractC22352AkD.A1V(ed816.A00, obj2);
                    return;
                }
            case 73:
                ED8 ed817 = (ED8) obj;
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj2;
                fnr = C24750yX.areEqual(ReportedOutcomesPermissionsFragment.A02, "CONTACT_CARD_LABEL_CREATION_WA") ? FNR.CONTACT_CARD_LABEL_CREATION_WA : null;
                ReportedOutcomesPermissionsFragment.A01((ReportedOutcomesPermissionsFragment) ed817.A01);
                ((GK4) AbstractC272018e.A05(99258)).A01((FbUserSession) ed817.A00);
                if (abstractC1519679d2 == null || (ht43 = (HT4) abstractC1519679d2.A03) == null || (ht4A0J3 = C18N.A0J(ht43, C31450Emp.class, -1617990288, 2009651307)) == null || (treeJNIA0L2 = ht4A0J3.A0L(-2000375539, C31449Emo.class, 1088587955)) == null) {
                    return;
                }
                i2 = -1023325391;
                if (!treeJNIA0L2.getBooleanValue(i2)) {
                    ((C41666JlP) AbstractC272018e.A05(99689)).A01(fnr);
                    return;
                }
                return;
            case 74:
                ED8 ed818 = (ED8) obj;
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj2;
                fnr = C24750yX.areEqual(ReportedOutcomesPermissionsFragment.A02, "CONTACT_CARD_LABEL_CREATION_WA") ? FNR.CONTACT_CARD_LABEL_CREATION_WA : null;
                ReportedOutcomesPermissionsFragment.A01((ReportedOutcomesPermissionsFragment) ed818.A01);
                ((GK4) AbstractC272018e.A05(99258)).A01((FbUserSession) ed818.A00);
                if (abstractC1519679d3 == null || (ht42 = (HT4) abstractC1519679d3.A03) == null || (ht4A0J2 = C18N.A0J(ht42, C31447Emm.class, 511836487, 1765521902)) == null || (treeJNIA0L2 = ht4A0J2.A0L(-1400824069, C31446Eml.class, 689965346)) == null) {
                    return;
                }
                i2 = 200488632;
                if (!treeJNIA0L2.getBooleanValue(i2)) {
                }
                break;
            case 75:
                A0A(obj2, obj);
                return;
            case 76:
                ED8 ed819 = (ED8) obj;
                AbstractCollection abstractCollection = (AbstractCollection) obj2;
                EWC ewc = (EWC) ed819.A00;
                EWC.A03((FbUserSession) ed819.A01, (abstractCollection == null || !abstractCollection.contains("SKIP_CONTACT_ELIGIBILITY_FILTER")) ? EWC.A02(ewc) : EWC.A01(ewc), ewc);
                return;
            case 77:
                ED8 ed820 = (ED8) obj;
                Object obj5 = ed820.A00;
                if (obj2 != null) {
                    AbstractC22352AkD.A1V(obj5, obj2);
                    return;
                } else {
                    ((Function1) obj5).invoke(ed820.A01);
                    return;
                }
            case 78:
                ED8 ed821 = (ED8) obj;
                Boolean bool2 = (Boolean) obj2;
                if (bool2 == null || !bool2.booleanValue()) {
                    C32936FfS c32936FfS = (C32936FfS) ed821.A01;
                    c0fnA0c = ECI.A0c(c32936FfS.A04);
                    intent = (Intent) ed821.A00;
                    context = c32936FfS.A00;
                    c0fnA0c.A0B(context, intent);
                    return;
                }
                return;
            case 79:
                A0C(obj2, obj);
                return;
            default:
                return;
        }
    }

    public static void A03(ListenableFuture listenableFuture, Object obj, Object obj2, Executor executor, int i) {
        C1E6.A0E(new ED8(obj, obj2, i), listenableFuture, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0083 A[PHI: r2
      0x0083: PHI (r2v2 boolean) = (r2v0 boolean), (r2v3 boolean) binds: [B:53:0x0081, B:51:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A04(Object obj, Object obj2) {
        ?? A1R;
        boolean z;
        String strA0t;
        HT4 ht4;
        HT4 ht4A0J;
        ED8 ed8 = (ED8) obj2;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        HT4 ht4A0J2 = (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, C31150Ehs.class, -995837544, -1661388522)) == null) ? null : C18N.A0J(ht4A0J, C31149Ehr.class, -934426595, -1223972173);
        String str = "";
        if (ht4A0J2 != null) {
            ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J2, C31148Ehq.class, -1884266413, -641053884);
            A1R = AnonymousClass177.A1R(immutableListA0x);
            Iterator it = immutableListA0x.iterator();
            while (it.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(it);
                A1R.add(new C23951BSo(AbstractC22356AkH.A0r(ht4A0V, 1939875509), AbstractC22356AkH.A0r(ht4A0V, 2140787348), AbstractC22356AkH.A0r(ht4A0V, 272755479), AbstractC22356AkH.A0r(ht4A0V, 1825632156), 3));
            }
        } else {
            A1R = C17700kr.A00;
        }
        C34382GKx c34382GKx = (C34382GKx) ed8.A01;
        if (ht4A0J2 != null) {
            z = true;
            if (!AbstractC22353AkE.A1Y(ht4A0J2)) {
                z = false;
                if (ht4A0J2 != null) {
                    if (AbstractC22353AkE.A1Y(ht4A0J2) && (strA0t = ht4A0J2.A0t(-1349119146)) != null) {
                        str = strA0t;
                    }
                }
            }
        }
        BTL btl = new BTL(str, (List) A1R, 5, z);
        c34382GKx.A00 = btl;
        c34382GKx.A01 = btl.A01;
        C34382GKx.A04 = btl;
        ((HPD) ed8.A00).onSuccess();
        c34382GKx.A02 = false;
    }

    public static void A05(Object obj, Object obj2) {
        Uri uriA00;
        ED8 ed8 = (ED8) obj2;
        DownloadedMedia downloadedMedia = (DownloadedMedia) obj;
        C35547GuA c35547GuA = (C35547GuA) A01(ed8, downloadedMedia);
        Context context = (Context) ed8.A00;
        Integer num = downloadedMedia.A01;
        if (num == C0RG.A0C) {
            C273418w.A06(c35547GuA.A03).DBI("ShareImageMenuItem", "Could not save photo to temp storage for sharing");
        } else {
            if (num == C0RG.A0N) {
                return;
            }
            if (context.getApplicationInfo().targetSdkVersion >= 24) {
                Uri uri = downloadedMedia.A00;
                uriA00 = null;
                if (uri != null && uri.getPath() != null) {
                    String path = uri.getPath();
                    if (path == null) {
                        throw AnonymousClass001.A0O();
                    }
                    File fileA0G = AnonymousClass001.A0G(path);
                    try {
                        C0MD c0md = new C0MD();
                        c0md.A05 = fileA0G;
                        C09370Kj c09370KjA0A = c0md.A0A();
                        C12410Yz c12410Yz = new C12410Yz();
                        C12950b3 c12950b3 = new C12950b3();
                        c12950b3.A00 = c09370KjA0A;
                        c12950b3.A01 = c12410Yz;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        uriA00 = c12950b3.A00(context);
                    } catch (IOException unused) {
                    }
                }
            } else {
                uriA00 = downloadedMedia.A00;
            }
            if (uriA00 != null) {
                Intent intentA08 = AnonymousClass001.A08("android.intent.action.SEND");
                intentA08.setType("image/jpeg");
                intentA08.putExtra(AnonymousClass000.A00(1), uriA00);
                intentA08.setPackage("com.facebook.katana");
                AbstractC10200Or.A02(context, Intent.createChooser(intentA08, context.getResources().getString(2132033027)));
                return;
            }
        }
        ECH.A1T(ECF.A10(c35547GuA.A01), 2132022332);
    }

    public static void A06(Object obj, Object obj2) {
        ThreadKey threadKey;
        ED8 ed8 = (ED8) obj2;
        ThreadSummary threadSummary = (ThreadSummary) obj;
        HE7 he7 = (HE7) ed8.A00;
        F2j f2j = he7.A01;
        GDZ gdz = he7.A00;
        C34820Gfu c34820Gfu = (C34820Gfu) ed8.A01;
        GRi gRi = f2j.A06;
        ArrayList arrayList = gRi.A0Z;
        ImmutableList immutableList = gRi.A0W;
        ThreadKey threadKey2 = threadSummary == null ? null : threadSummary.A0i;
        C2BJ c2bj = f2j.A05;
        C4SQ c4sq = C4SQ.A07;
        ImmutableList immutableListA06 = f2j.A09.A06(ECH.A0n(arrayList, immutableList));
        String strA00 = C2BO.A00(threadKey2);
        c2bj.A0C(f2j.A09.A04(threadSummary), c4sq, immutableListA06, threadSummary != null ? ECF.A1A(threadSummary) : null, strA00, false, ECF.A0f(f2j.A02).A04(threadSummary));
        c34820Gfu.DDQ();
        if (threadSummary != null && (threadKey = threadSummary.A0i) != null) {
            gdz.A04.A05(threadKey, null, null, "group_create_redirect");
        }
        HR1 hr1 = ((EVP) f2j).A00;
        if (hr1 != null) {
            hr1.C5y(threadSummary);
        }
    }

    public static void A07(Object obj, Object obj2) {
        ED8 ed8 = (ED8) obj2;
        List list = (List) obj;
        if (list == null || list.get(0) == null || list.get(1) == null || list.get(2) == null) {
            return;
        }
        C34664GdI c34664GdI = (C34664GdI) ed8.A00;
        ArrayList arrayList = c34664GdI.A0I;
        Object obj3 = list.get(1);
        if (obj3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        arrayList.set(0, obj3);
        Object obj4 = list.get(2);
        if (obj4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        arrayList.set(1, obj4);
        Object obj5 = list.get(0);
        if (obj5 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        arrayList.set(2, obj5);
        EVd.A01(c34664GdI.A0D, (ImmutableList) arrayList.get(2), AbstractC93734aB.A0y(""), 0, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A08(Object obj, Object obj2) {
        HT4 ht4A0F;
        HT4 ht4A0J;
        boolean z;
        String strA0t;
        String strA0t2;
        ED8 ed8 = (ED8) obj2;
        HT4 ht4 = (HT4) ECI.A0v(obj);
        if (ht4 == null || (ht4A0F = AbstractC165607oQ.A0F(ht4, C31124EhS.class, -366293287)) == null || (ht4A0J = C18N.A0J(ht4A0F, C31123EhR.class, -374028873, 933482746)) == null) {
            return;
        }
        G9a g9a = (G9a) ed8.A01;
        String str = g9a.A00.A00;
        if (str != null) {
            z = AbstractC18130li.A0Q(str);
        }
        boolean zAreEqual = C24750yX.areEqual(ht4A0J.A0v(GraphQLStringDefUtil.A00(), "GraphQLAutoXpostToIGSetting", -1968233732), "ON");
        boolean z2 = !z ? g9a.A00.A01 : false;
        HT4 ht4A0J2 = C18N.A0J(ht4A0J, C31122EhQ.class, 488938826, 1812548989);
        boolean z3 = !(ht4A0J2 == null || (strA0t2 = ht4A0J2.A0t(-265713450)) == null || AbstractC18130li.A0Q(strA0t2));
        HT4 ht4A0J3 = C18N.A0J(ht4A0J, C31122EhQ.class, 488938826, 1812548989);
        if (ht4A0J3 == null || (strA0t = ht4A0J3.A0t(-265713450)) == null) {
            strA0t = "";
        }
        g9a.A00 = new IFA(strA0t, z3, zAreEqual, !z ? g9a.A00.A04 : zAreEqual, z2);
        Runnable runnable = (Runnable) ed8.A00;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0081  */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.HNV] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A09(Object obj, Object obj2) {
        ?? A0t;
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        ED8 ed8 = (ED8) obj2;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, C31368ElT.class, -597205095, 1048518554)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, C31367ElS.class, 463285416, -1208372451)) == null) {
            A0t = C17700kr.A00;
        } else {
            ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J2, C31366ElR.class, -479234103, 1667607375);
            if (!immutableListA0x.isEmpty()) {
                A0t = AnonymousClass001.A0t();
                C4GG c4ggA0e = C18N.A0e(immutableListA0x);
                while (c4ggA0e.hasNext()) {
                    HT4 ht42 = (HT4) C18N.A0o(c4ggA0e);
                    String strA0k = AbstractC165647oU.A0K(ht42, C31365ElQ.class, -1008686802, 1762170688).A0k();
                    String strA0r = AbstractC165647oU.A0K(ht42, C31365ElQ.class, -1008686802, 1762170688).A0r();
                    if (strA0k != null && strA0k.length() != 0 && strA0r != null && strA0r.length() != 0) {
                        A0t.add(new C23944BRv(strA0k, strA0r, 2, false));
                    }
                }
            }
        }
        ((HNV) ed8.A00).CSE(A0t);
    }

    public static void A0A(Object obj, Object obj2) {
        Object obj3;
        ED8 ed8 = (ED8) obj2;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        boolean z = false;
        if (abstractC1519679d != null && (obj3 = abstractC1519679d.A03) != null) {
            HT4 ht4 = (HT4) obj3;
            if (ht4.A0T(C31484EnP.class, 573529663) != null) {
                HT4 ht4A0N = AbstractC22353AkE.A0N(ht4, C31484EnP.class, 573529663);
                if ((ht4A0N.A0W(C31482EnN.class, -1523556120, 2479791, -845947764) != null && ht4A0N.A0W(C31482EnN.class, -1523556120, 2479791, -845947764).getBooleanValue(380870409)) || (ht4A0N.A0N(C31483EnO.class, -444501276) != null && ht4A0N.A0N(C31483EnO.class, -444501276).getBooleanValue(380870409))) {
                    z = true;
                }
            }
        }
        C38950Icu c38950Icu = (C38950Icu) ed8.A00;
        if (z) {
            ECG.A1S(c38950Icu.A04, true);
            return;
        }
        C37893Hzj c37893Hzj = new C37893Hzj(c38950Icu.A00);
        c37893Hzj.A03(2132030257);
        c37893Hzj.A02(2132030256);
        c37893Hzj.A0C(false);
        c37893Hzj.A0D(GUS.A00(c38950Icu, 90), 2132021612);
        c37893Hzj.A00().show();
    }

    public static void A0B(Object obj, Object obj2) {
        ED8 ed8 = (ED8) obj2;
        C32265F8q c32265F8q = (C32265F8q) obj;
        ((MailboxObservable) ed8.A00).removeAllResultCallbacks();
        if (c32265F8q == null) {
            C35324Gq6 c35324Gq6 = (C35324Gq6) ed8.A01;
            c35324Gq6.A09.BzG(EMV.A03, c35324Gq6, c35324Gq6.A01, c35324Gq6.A02);
            return;
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        int iA04 = C18N.A04(c32265F8q);
        int i = 0;
        while (true) {
            if (i >= iA04) {
                break;
            }
            C35324Gq6 c35324Gq62 = (C35324Gq6) ed8.A01;
            builderA0x.add((Object) C30246EEu.A03(null, ClientDataSourceIdentifier.A0U, C51b.A0Q, ((FdG) C273418w.A0D(c35324Gq62.A08)).A00(c35324Gq62.A03, c32265F8q, i)));
            c32265F8q.mResultSet.getString(i, 1);
            i++;
        }
        ImmutableList immutableListA01 = C1C4.A01(builderA0x);
        C35324Gq6 c35324Gq63 = (C35324Gq6) ed8.A01;
        C35324Gq6.A01(c35324Gq63, immutableListA01);
        int size = immutableListA01.size();
        G65 g65 = c35324Gq63.A01;
        C35324Gq6.A00(size, g65 != null ? g65.A07 : null);
        c35324Gq63.A09.BzG(ECG.A0Z(ImmutableList.m411of((Object) new G4C(EL0.A0d, immutableListA01, null, null, false))), c35324Gq63, c35324Gq63.A01, c35324Gq63.A02);
    }

    public static void A0C(Object obj, Object obj2) {
        ED8 ed8 = (ED8) obj2;
        List list = (List) obj;
        boolean z = false;
        if (list == null || list.size() != 2 || list.get(0) == null || list.get(1) == null) {
            C18960nH.A0G("i18n_IFbResourcesPreparerImpl", "Unexpected prefetch result");
            ((G7W) ((C34214GCw) ed8.A00).A01.get()).A00(AnonymousClass001.A0T("Impossible results size"));
        } else {
            boolean z2 = ((C28551Ff) list.get(0)).A01;
            boolean z3 = ((C28551Ff) list.get(1)).A01;
            if (z2 && z3) {
                z = true;
            }
            C273418w.A0C(((G7W) ((C34214GCw) ed8.A00).A01.get()).A00).markerEnd(30474249, z ? (short) 2 : (short) 3);
        }
        ECG.A1S((AbstractC62992t9) ed8.A01, z);
    }

    public static void A0D(Object obj, Object obj2) {
        ED8 ed8 = (ED8) obj2;
        ThreadSummary threadSummary = (ThreadSummary) obj;
        if (threadSummary == null || threadSummary.A1s != null) {
            F2j f2j = (F2j) ed8.A00;
            ((G9O) f2j.A0G.get()).A00(F2j.__redex_internal_original_name, "resurrectExistingGroup Success createGroup");
            Executor executorA17 = ECH.A17();
            executorA17.execute(new HE7((GDZ) AbstractC165617oR.A0l(f2j, 99877), f2j, executorA17));
            return;
        }
        ThreadKey threadKey = (ThreadKey) ed8.A01;
        if (threadKey != null) {
            F2j f2j2 = (F2j) ed8.A00;
            ((G9O) f2j2.A0G.get()).A00(F2j.__redex_internal_original_name, "resurrectExistingGroup Success openExistingXacThread");
            ECH.A17().execute(new RunnableC36032HCa(threadKey, f2j2));
            Preconditions.checkNotNull(((EVP) f2j2).A00);
            ((C1289265n) AbstractC22356AkH.A0l(f2j2, 68269)).A06(threadKey, "Add Member Omnipicker:open_existing_xac_group");
            ((EVP) f2j2).A00.C5x(null);
        }
        F2j f2j3 = (F2j) ed8.A00;
        ((G9O) f2j3.A0G.get()).A00(F2j.__redex_internal_original_name, "resurrectExistingGroup Success closeOmnipickerFragment");
        HR1 hr1 = ((EVP) f2j3).A00;
        if (hr1 != null) {
            hr1.C60(threadSummary);
        }
    }

    public static void A0E(Object obj, Object obj2) {
        HT4 ht4;
        HT4 ht4A0N;
        HT4 ht4A0O;
        HT4 ht4A0O2;
        String strA0n;
        ED8 ed8 = (ED8) obj2;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0N = AbstractC22353AkE.A0N(ht4, C31203Eil.class, -1654347890)) != null && (ht4A0O = AbstractC22353AkE.A0O(ht4A0N, C31202Eik.class, 1288480886, 1923144317, 1274669523)) != null && (ht4A0O2 = ECF.A0O(ht4A0O, C31201Eij.class, 1387131598)) != null && (strA0n = ht4A0O2.A0n()) != null) {
            try {
                Uri uriA04 = C0C4.A04(strA0n);
                if (uriA04 != null) {
                    C53512a1 c53512a1A00 = C53512a1.A00(uriA04);
                    UserTileView userTileView = (UserTileView) ed8.A00;
                    userTileView.A03(c53512a1A00);
                    userTileView.setVisibility(0);
                    userTileView.setClickable(true);
                    return;
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        C273418w.A06(((C34014G0e) ed8.A01).A00).DBI("MontageInstagramProfilePictureHelper", "Failed to parse the Uri for ig user");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0F(Object obj, Object obj2) {
        long j;
        ED8 ed8 = (ED8) obj2;
        long jA07 = AnonymousClass001.A07(obj);
        NotificationSetting notificationSettingA00 = ((C40321pS) ((C40301pQ) ((C4HN) C273418w.A0D(((C470825f) ed8.A01).A03))).A02.get()).A00();
        long jA06 = AnonymousClass001.A06();
        if (notificationSettingA00.A03) {
            long j2 = notificationSettingA00.A00;
            j = j2 > jA06 ? j2 - jA06 : 0L;
        }
        long jMin = j > 0 ? Math.min(Long.MAX_VALUE, j) : Long.MAX_VALUE;
        if (jA07 > 0) {
            jMin = Math.min(jMin, jA07);
        }
        ((AbstractC62992t9) ed8.A00).set(Long.valueOf(jMin != Long.MAX_VALUE ? jMin : 0L));
    }

    public static void A0G(Object obj, Object obj2) throws NumberFormatException {
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht42;
        HT4 ht4A0K;
        HT4 ht4A0J2;
        HT4 ht43;
        HT4 ht4A0K2;
        HT4 ht4A0J3;
        HT4 ht44;
        HT4 ht4A0K3;
        HT4 ht4A0N;
        C31654EqH c31654EqH;
        String strA0m;
        ED8 ed8 = (ED8) obj;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj2;
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, C31141Ehj.class, 3480, -1531588972)) == null || (ht42 = (HT4) ht4A0J.A0N(C31140Ehi.class, -1397016249)) == null || (ht4A0K = AbstractC165647oU.A0K(ht42, C31182EiQ.class, 570160611, -1720187618)) == null || (ht4A0J2 = C18N.A0J(ht4A0K, C31181EiP.class, -2134594768, -756499641)) == null) {
            return;
        }
        ImmutableList immutableListA0q = AbstractC22354AkF.A0q(ht4A0J2, C31180EiO.class, 1452886855);
        if (immutableListA0q.isEmpty()) {
            return;
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableListA0q);
        while (true) {
            if (!c4ggA0e.hasNext()) {
                break;
            }
            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
            if (ht4A0V != null && (ht4A0K3 = AbstractC165647oU.A0K(ht4A0V, C31153Ehv.class, -1281997271, 1429754100)) != null && (ht4A0N = AbstractC22353AkE.A0N(ht4A0K3, C31152Ehu.class, -840702457)) != null && (c31654EqH = (C31654EqH) AbstractC165607oQ.A0H(ht4A0N, C31654EqH.class, 1460365900, -144565726)) != null) {
                GSB gsb = AbstractC33525Fr4.A00;
                GJB gjb = (GJB) ed8.A01;
                String str = GJB.A09;
                FbUserSession fbUserSession = gjb.A01;
                ImmutableList immutableListA06 = gsb.A06(fbUserSession, c31654EqH);
                String strA0m2 = c31654EqH.A0m();
                if (strA0m2 != null) {
                    long j = Long.parseLong(strA0m2);
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    ImmutableList.m410of();
                    MontageBucketInfo montageBucketInfo = new MontageBucketInfo(immutableListA06, ImmutableList.m410of(), C18P.A0s("seenByUserList", hashSetA0x, hashSetA0x), 1, j, false);
                    builder.add((Object) montageBucketInfo);
                    Long lValueOf = Long.valueOf(j);
                    gjb.A05.put(lValueOf, montageBucketInfo);
                    C31162Ei4 c31162Ei4A0w = c31654EqH.A0w();
                    if (c31162Ei4A0w != null && (strA0m = c31162Ei4A0w.A0m()) != null) {
                        boolean zA1b = ECG.A1b(strA0m, fbUserSession);
                        MontageCard montageCardA05 = gsb.A05(fbUserSession, c31654EqH);
                        if (montageCardA05 != null) {
                            C55052cz c55052cz = MontageBucketPreview.A0H;
                            C31162Ei4 c31162Ei4A0w2 = c31654EqH.A0w();
                            MontageBucketPreview montageBucketPreviewA01 = c55052cz.A01(montageCardA05, c31162Ei4A0w2 != null ? c31162Ei4A0w2.A0t(-1473781449) : null, 0, montageCardA05.A0R && !zA1b, zA1b);
                            builderA0x.add((Object) montageBucketPreviewA01);
                            gjb.A06.put(lValueOf, montageBucketPreviewA01);
                        }
                        gjb.A08.put(strA0m, lValueOf);
                        gjb.A07.put(lValueOf, strA0m);
                    }
                }
            }
        }
        HT4 ht4A0J4 = C18N.A0J(ht4, C31141Ehj.class, 3480, -1531588972);
        HT4 ht45 = (ht4A0J4 == null || (ht43 = (HT4) ht4A0J4.A0N(C31140Ehi.class, -1397016249)) == null || (ht4A0K2 = AbstractC165647oU.A0K(ht43, C31182EiQ.class, 570160611, -1720187618)) == null || (ht4A0J3 = C18N.A0J(ht4A0K2, C31181EiP.class, -2134594768, -756499641)) == null || !ht4A0J3.getBooleanValue(1024377560) || (ht44 = (HT4) ht4A0J3.A0K(408800994, C31179EiN.class, 477144677)) == null) ? null : (HT4) ht44.A0S(C31178EiM.class, 1360926812);
        GJB gjb2 = (GJB) ed8.A01;
        BT0 bt0 = ht45 == null ? new BT0(false, (String) null, 5) : new BT0(AbstractC22353AkE.A1Y(ht45), ht45.A0t(-77796550), 5);
        String str2 = GJB.A09;
        gjb2.A04 = bt0;
        Function3 function3 = (Function3) ed8.A00;
        ImmutableList immutableListA01 = C1C4.A01(builderA0x);
        ImmutableList immutableListA012 = C1C4.A01(builder);
        BT0 bt02 = gjb2.A04;
        function3.invoke(immutableListA01, immutableListA012, Boolean.valueOf(bt02 != null ? bt02.A01 : false));
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0H(Object obj, Object obj2) {
        ED8 ed8 = (ED8) obj;
        List<FirstPartySsoSessionInfo> list = (List) obj2;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (list != null) {
            C34681GdZ c34681GdZ = (C34681GdZ) ed8.A01;
            for (FirstPartySsoSessionInfo firstPartySsoSessionInfo : list) {
                String str = firstPartySsoSessionInfo.A05;
                if (str != null && str.length() != 0) {
                    SsoSource ssoSource = firstPartySsoSessionInfo.A04;
                    if (ssoSource != null) {
                        CallerContext callerContext = C34681GdZ.A0G;
                        C56S c56s = (C56S) C273418w.A0D(c34681GdZ.A07);
                        int i = ssoSource.A01;
                        SsoSource ssoSource2 = c56s.A01;
                        if (i == ssoSource2.A01 && ssoSource.A03.equals(ssoSource2.A03) && ssoSource.A00 == ssoSource2.A00) {
                            if (firstPartySsoSessionInfo.A08 != null) {
                            }
                        }
                        arrayListA0t.add(firstPartySsoSessionInfo);
                        CallerContext callerContext2 = C34681GdZ.A0G;
                        List list2 = c34681GdZ.A0C;
                        String str2 = firstPartySsoSessionInfo.A08;
                        C24750yX.A0B(str2);
                        list2.add(str2);
                    }
                }
            }
        }
        C34681GdZ c34681GdZ2 = (C34681GdZ) ed8.A01;
        CallerContext callerContext3 = C34681GdZ.A0G;
        InterfaceC36370HPv interfaceC36370HPv = c34681GdZ2.A0B;
        if (interfaceC36370HPv != null) {
            interfaceC36370HPv.CVe(arrayListA0t);
        }
        ((NPK) C273418w.A0D(c34681GdZ2.A02)).A0H(EnumC46611MHt.A3g, null);
        c34681GdZ2.A0E = true;
        C34681GdZ.A01((FbUserSession) ed8.A00, c34681GdZ2);
    }

    public static void A0I(Object obj, Object obj2) {
        ED8 ed8 = (ED8) obj;
        C57E c57e = (C57E) obj2;
        if (c57e != null) {
            ArrayList<String> arrayListA0t = AnonymousClass001.A0t();
            ArrayList<Integer> arrayListA0t2 = AnonymousClass001.A0t();
            HashMap mapA0w = AnonymousClass001.A0w();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString(Property.SYMBOL_Z_ORDER_SOURCE, ConstantsKt.CAMERA_ID_BACK);
            String str = c57e.A00;
            arrayListA0t.add(str);
            AnonymousClass001.A1J(arrayListA0t2, 0);
            mapA0w.put(c57e.A01.A02, str);
            bundleA0G.putStringArrayList("tokens", arrayListA0t);
            bundleA0G.putIntegerArrayList("ig_account_status", arrayListA0t2);
            bundleA0G.putSerializable("ig_user_id_to_access_token", mapA0w);
            SwitchAccountActivity switchAccountActivity = (SwitchAccountActivity) ed8.A01;
            C28051Cd c28051Cd = SwitchAccountActivity.A0G;
            BlueServiceOperationFactory blueServiceOperationFactoryA0A = ECH.A0A(switchAccountActivity.A05);
            C1EZ c1ezA09 = ECG.A09(C1EO.A01(bundleA0G, (FbUserSession) ed8.A00, SwitchAccountActivity.A0F, blueServiceOperationFactoryA0A, C18M.A00(45), 0, 2069076822), true);
            C273418w.A0J(switchAccountActivity.A04, new EZ5(switchAccountActivity, 0), c1ezA09);
        }
    }

    public static void A0J(Object obj, Object obj2) {
        ED8 ed8 = (ED8) obj;
        C57E c57e = (C57E) obj2;
        if (c57e != null) {
            ArrayList<String> arrayListA0t = AnonymousClass001.A0t();
            ArrayList<Integer> arrayListA0t2 = AnonymousClass001.A0t();
            HashMap mapA0w = AnonymousClass001.A0w();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString(Property.SYMBOL_Z_ORDER_SOURCE, ConstantsKt.CAMERA_ID_BACK);
            String str = c57e.A00;
            arrayListA0t.add(str);
            AnonymousClass001.A1J(arrayListA0t2, 0);
            mapA0w.put(c57e.A01.A02, str);
            bundleA0G.putStringArrayList("tokens", arrayListA0t);
            bundleA0G.putIntegerArrayList("ig_account_status", arrayListA0t2);
            bundleA0G.putSerializable("ig_user_id_to_access_token", mapA0w);
            C34681GdZ c34681GdZ = (C34681GdZ) ed8.A01;
            CallerContext callerContext = C34681GdZ.A0G;
            BlueServiceOperationFactory blueServiceOperationFactoryA0A = ECH.A0A(c34681GdZ.A05);
            C1EZ c1ezA09 = ECG.A09(C1EO.A01(bundleA0G, (FbUserSession) ed8.A00, C34681GdZ.A0G, blueServiceOperationFactoryA0A, C18M.A00(45), 0, 372623251), true);
            C273418w.A0J(c34681GdZ.A04, new EZ5(c34681GdZ, 8), c1ezA09);
        }
    }

    public static void A0K(Object obj, Object obj2) {
        HT4 ht4A0J;
        HT4 ht4A0J2;
        ED8 ed8 = (ED8) obj;
        HT4 ht4 = (HT4) ECI.A0v(obj2);
        if (ht4 == null || (ht4A0J = C18N.A0J(ht4, C30988EfF.class, 1026442562, -1538778289)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, C30987EfE.class, -1883525776, 1119930944)) == null) {
            ed8.onFailure(AnonymousClass001.A0T("Server returned invalid data for non addable recipients"));
            return;
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        C4GG c4ggA0m = ECI.A0m(ht4A0J2.A0a(-1407508310, C30986EfD.class));
        while (c4ggA0m.hasNext()) {
            String strA12 = ECI.A12(c4ggA0m);
            if (strA12 == null || strA12.length() == 0) {
                C18960nH.A0G("NonAddableRecipientsLoader", "non addable members from server has a null id");
            } else {
                hashSetA0x.add(strA12);
            }
        }
        ((C33856Fwz) ed8.A00).A00.A06.A0b = hashSetA0x;
    }

    public static void A0L(Object obj, Object obj2) {
        ED8 ed8 = (ED8) obj;
        HT4 ht4 = (HT4) obj2;
        C24750yX.A0G(ht4, 0);
        if (ht4.A0L(765758397, C31057EgM.class, 1472309494) != null) {
            C31057EgM c31057EgM = (C31057EgM) ht4.A0L(765758397, C31057EgM.class, 1472309494);
            if (c31057EgM == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (c31057EgM.getIntValue(709285912) == 0) {
                String strA0t = c31057EgM.A0t(1379332622);
                if (strA0t == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C32129EzT.A01((C32129EzT) ed8.A01, "0.0,0.0", strA0t, 0L);
                return;
            }
            C32129EzT c32129EzT = (C32129EzT) ed8.A01;
            boolean zContainsKey = c32129EzT.A08.containsKey(c31057EgM.A0t(1661853540));
            Object obj3 = ed8.A00;
            if (zContainsKey) {
                C32129EzT.A00((InterfaceC36417HRx) obj3, c32129EzT, c31057EgM);
            } else {
                C32129EzT.A02(c32129EzT, new C22496Ama(41, c31057EgM, c32129EzT, obj3));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0M(Object obj, Object obj2) {
        C133746Pz c133746PzA0e;
        int i;
        HT4 ht4;
        HT4 ht4A0J;
        ED8 ed8 = (ED8) obj;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj2;
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, C31100Eh3.class, 1089248207, 1176207684)) == null) {
            c133746PzA0e = ECH.A0e(((FZG) ed8.A01).A02);
            i = 2132026982;
        } else {
            ImmutableList immutableListA0R = AbstractC93764aE.A0R(ht4A0J, 671711799);
            if (!immutableListA0R.isEmpty()) {
                C33829FwV c33829FwV = (C33829FwV) ed8.A00;
                Object objA0U = AbstractC12100Xa.A0U(immutableListA0R);
                C24750yX.A0C(objA0U);
                String str = (String) objA0U;
                MontageViewerFragment montageViewerFragment = ((EGJ) c33829FwV.A00.A00).A0V;
                if (montageViewerFragment != null) {
                    AbstractC30342EIz abstractC30342EIz = montageViewerFragment.A0L;
                    if (abstractC30342EIz != null) {
                        abstractC30342EIz.A04(str);
                    }
                    MontageViewerFragment.A0g(montageViewerFragment, false);
                }
                c133746PzA0e = ECH.A0e(((FZG) ed8.A01).A02);
                i = 2132026983;
            }
        }
        AbstractC165617oR.A1T(c133746PzA0e, i);
    }

    public static void A0N(Object obj, Object obj2) {
        ED8 ed8 = (ED8) obj;
        Number number = (Number) obj2;
        if (number != null) {
            C32129EzT c32129EzT = (C32129EzT) ed8.A01;
            long jLongValue = number.longValue();
            InterfaceC36417HRx interfaceC36417HRx = (InterfaceC36417HRx) ed8.A00;
            LAK lak = (LAK) AbstractC29061Hl.A06(c32129EzT.A02, 131277);
            String strValueOf = String.valueOf(jLongValue);
            C06T c06tA02 = GraphQlCallInput.A02.A02();
            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, strValueOf, "thread_key");
            GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "data");
            c32129EzT.A00 = lak.A01(C18O.A0F(graphQlQueryParamSetA0E, new C85253y2(C31058EgN.class, "E2EELiveLocationUpdateSubscribeData", "e2ee_live_location_update_subscribe", 1068198027, 2463288811L, 2463288811L)), new C34885Gh0(interfaceC36417HRx), A00(c32129EzT, interfaceC36417HRx, 27), C4aJ.A00);
        }
    }

    public static void A0O(Object obj, Object obj2) {
        MantleDataValue mantleDataValue;
        MantleDataValue mantleDataValue2;
        ED8 ed8 = (ED8) obj;
        ImmutableMap immutableMap = (ImmutableMap) obj2;
        Object obj3 = null;
        Iterable iterable = (Iterable) ((immutableMap == null || (mantleDataValue2 = (MantleDataValue) immutableMap.get("smart-reply-suggestion")) == null) ? null : mantleDataValue2.value);
        if (immutableMap != null && (mantleDataValue = (MantleDataValue) immutableMap.get("smart-reply-confidences")) != null) {
            obj3 = mantleDataValue.value;
        }
        Iterable iterable2 = (Iterable) obj3;
        String str = (immutableMap == null || immutableMap.isEmpty()) ? "Success::empty" : "Success::nonEmpty";
        String strA0i = C18P.A0i();
        if (iterable == null) {
            iterable = C17700kr.A00;
        }
        if (iterable2 == null) {
            iterable2 = C17700kr.A00;
        }
        ((AbstractC62992t9) ed8.A00).set(new BTM(strA0i, str, (String) null, AbstractC12100Xa.A0d(iterable, iterable2), (DefaultConstructorMarker) null, 8, 3));
    }

    public static void A0P(Object obj, Object obj2) {
        ED8 ed8 = (ED8) obj;
        String str = (String) obj2;
        InviteLinkActivity inviteLinkActivity = (InviteLinkActivity) ed8.A00;
        if (str == null) {
            InviteLinkActivity.A1A((Intent) ed8.A01, inviteLinkActivity);
        } else {
            C51S c51s = inviteLinkActivity.A01;
            Preconditions.checkNotNull(c51s);
            ThreadKey threadKeyA02 = c51s.A02(Long.parseLong(str));
            Bundle extras = ((Intent) ed8.A01).getExtras();
            Preconditions.checkNotNull(extras);
            extras.putString("thread_key_string", threadKeyA02.toString());
            new C15450fI(new C16070gR("com.facebook.orca.notify.SECURE_VIEW", 603979776, extras)).Bd4(inviteLinkActivity, AbstractC93734aB.A0H(AbstractC76793hO.A00(477)));
        }
        inviteLinkActivity.finish();
    }

    public static void A0Q(Object obj, Object obj2) {
        C34681GdZ c34681GdZ;
        Object c0ak;
        ED8 ed8 = (ED8) obj;
        List list = (List) obj2;
        if (list == null || list.isEmpty()) {
            c34681GdZ = (C34681GdZ) ed8.A01;
            Object obj3 = ed8.A00;
            CallerContext callerContext = C34681GdZ.A0G;
            ListenableFuture listenableFutureA08 = C1E6.A08((ListenableFuture) MoreExecutors.listeningDecorator(AbstractC93754aD.A0z(c34681GdZ.A04)).submit(new HGB(c34681GdZ, 1)), AbstractC93754aD.A0z(c34681GdZ.A04), TimeUnit.SECONDS, 5L);
            C273418w.A0J(c34681GdZ.A04, A00(c34681GdZ, obj3, 4), listenableFutureA08);
        } else {
            c34681GdZ = (C34681GdZ) ed8.A01;
            CallerContext callerContext2 = C34681GdZ.A0G;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            HashMap mapA0w = AnonymousClass001.A0w();
            int i = 0;
            for (Object obj4 : list) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                String str = ((C58F) obj4).A01.A00;
                arrayListA0t.add(str);
                int i3 = 2;
                if (i == 0) {
                    i3 = 0;
                }
                AnonymousClass001.A1J(arrayListA0t2, i3);
                mapA0w.put(String.valueOf(i), str);
                AnonymousClass001.A1J(arrayListA0t3, i);
                i = i2;
            }
            try {
                C1UK c1uk = (C1UK) C273418w.A0D(c34681GdZ.A08);
                NpH npH = (NpH) C273418w.A0D(c34681GdZ.A06);
                MUE mue = new MUE();
                mue.A00 = ConstantsKt.CAMERA_ID_BACK;
                mue.A03 = arrayListA0t;
                mue.A02 = arrayListA0t2;
                mue.A01 = arrayListA0t3;
                mue.A04 = mapA0w;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c0ak = (ArrayList) c1uk.A06(CallerContext.A0D(C34681GdZ.__redex_internal_original_name, C34681GdZ.__redex_internal_original_name), npH, mue);
            } catch (Throwable th) {
                c0ak = new C0AK(th);
            }
            if (c0ak instanceof C0AK) {
                c0ak = null;
            }
            AbstractCollection abstractCollection = (AbstractCollection) c0ak;
            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
            if (abstractCollection != null) {
                Iterator it = abstractCollection.iterator();
                while (it.hasNext()) {
                    LinkedFbUserFromIgSessionInfo linkedFbUserFromIgSessionInfo = (LinkedFbUserFromIgSessionInfo) it.next();
                    if (!linkedFbUserFromIgSessionInfo.A06 && linkedFbUserFromIgSessionInfo.A07) {
                        C33704FuB c33704FuB = new C33704FuB();
                        List list2 = c34681GdZ.A0D;
                        String str2 = linkedFbUserFromIgSessionInfo.A02;
                        C24750yX.A0C(str2);
                        list2.add(str2);
                        c33704FuB.A00 = linkedFbUserFromIgSessionInfo;
                        arrayListA0t4.add(c33704FuB);
                    }
                }
            }
            InterfaceC36370HPv interfaceC36370HPv = c34681GdZ.A0B;
            if (interfaceC36370HPv != null) {
                interfaceC36370HPv.C8g(arrayListA0t4);
            }
        }
        c34681GdZ.A0F = true;
        C34681GdZ.A01((FbUserSession) ed8.A00, c34681GdZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0R(Object obj, Object obj2) throws NumberFormatException {
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0G;
        HT4 ht4A0N;
        C31654EqH c31654EqH;
        String strA0m;
        ED8 ed8 = (ED8) obj;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj2;
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null) {
            return;
        }
        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4, C31130EhY.class, -714675156, 1936817140);
        GJB gjb = (GJB) ed8.A01;
        Function1 function1 = (Function1) ed8.A00;
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator<E> it = immutableListA0x.iterator();
        while (it.hasNext()) {
            HT4 ht4A0N2 = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(it), C31129EhX.class, -1904961188);
            if (ht4A0N2 != null && (ht4A0J = C18N.A0J(ht4A0N2, C31128EhW.class, 1199063156, -582161395)) != null && !AbstractC22354AkF.A0q(ht4A0J, C31127EhV.class, -1137922859).isEmpty() && (ht4A0G = AbstractC165607oQ.A0G(AbstractC22354AkF.A0q(ht4A0J, C31127EhV.class, -1137922859), 0)) != null && (ht4A0N = AbstractC22353AkE.A0N(ht4A0G, C31126EhU.class, 2112766590)) != null && (c31654EqH = (C31654EqH) AbstractC165607oQ.A0H(ht4A0N, C31654EqH.class, 1460365900, -144565726)) != null) {
                GSB gsb = AbstractC33525Fr4.A00;
                String str = GJB.A09;
                FbUserSession fbUserSession = gjb.A01;
                ImmutableList immutableListA06 = gsb.A06(fbUserSession, c31654EqH);
                String strA0m2 = c31654EqH.A0m();
                if (strA0m2 != null) {
                    long j = Long.parseLong(strA0m2);
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    ImmutableList.m410of();
                    MontageBucketInfo montageBucketInfo = new MontageBucketInfo(immutableListA06, ImmutableList.m410of(), C18P.A0s("seenByUserList", hashSetA0x, hashSetA0x), 1, j, false);
                    builder.add((Object) montageBucketInfo);
                    C31162Ei4 c31162Ei4A0w = c31654EqH.A0w();
                    if (c31162Ei4A0w != null && (strA0m = c31162Ei4A0w.A0m()) != null) {
                        boolean zA1b = ECG.A1b(strA0m, fbUserSession);
                        MontageCard montageCardA05 = gsb.A05(fbUserSession, c31654EqH);
                        if (montageCardA05 != null) {
                            C55052cz c55052cz = MontageBucketPreview.A0H;
                            C31162Ei4 c31162Ei4A0w2 = c31654EqH.A0w();
                            String strA0t = c31162Ei4A0w2 != null ? c31162Ei4A0w2.A0t(-1473781449) : null;
                            if (montageCardA05.A0R) {
                                boolean z = zA1b ? false : true;
                                gjb.A06.put(Long.valueOf(j), c55052cz.A01(montageCardA05, strA0t, 0, z, zA1b));
                            }
                        }
                        Long lValueOf = Long.valueOf(j);
                        gjb.A05.put(lValueOf, montageBucketInfo);
                        gjb.A08.put(strA0m, lValueOf);
                        gjb.A07.put(lValueOf, strA0m);
                    }
                }
            }
        }
        function1.invoke(C1C4.A01(builder));
    }

    public static void A0S(Object obj, Object obj2) {
        MantleDataValue mantleDataValue;
        ED8 ed8 = (ED8) obj;
        ImmutableMap immutableMap = (ImmutableMap) obj2;
        C34588Gbz c34588Gbz = (C34588Gbz) ed8.A01;
        C5XT c5xt = (C5XT) C273418w.A0D(c34588Gbz.A03);
        FbUserSession fbUserSession = (FbUserSession) ed8.A00;
        C0M4 c0m4 = c34588Gbz.A01.A00;
        C5XT.A00(C5XU.CONTACT_RANKING_EXECUTED, c5xt, null, null, Long.valueOf(C18P.A0F(c0m4)), null);
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        C28061Ce c28061CeA03 = AbstractC122935qb.A03(str);
        C28061Ce c28061CeA04 = AbstractC122935qb.A04(str);
        C0M4 c0m42 = c34588Gbz.A02.A00;
        C18P.A13(c0m4, C18P.A0U(c0m42), c28061CeA03);
        if (immutableMap != null && (mantleDataValue = (MantleDataValue) immutableMap.get("median_feature_count")) != null) {
            C48c c48cA0U = C18P.A0U(c0m42);
            Object obj3 = mantleDataValue.value;
            c48cA0U.Ck3(c28061CeA04, (obj3 == null || mantleDataValue.type != EnumC123975sa.A04) ? 0.0d : ((Number) obj3).doubleValue());
            c48cA0U.commit();
        }
        C273418w.A0G(c34588Gbz.A05);
        if (C18N.A1X(C1CO.A03(), 72341444132936609L)) {
            C122835qM c122835qM = (C122835qM) C273418w.A0D(((C122825qL) AbstractC29061Hl.A06(fbUserSession, 98541)).A00);
            Integer num = ((C122855qP) C273418w.A0D(c122835qM.A01)).A06;
            Integer num2 = C0RG.A0C;
            if (num == num2 && ((C122855qP) C273418w.A0D(c122835qM.A01)).A06 == num2) {
                return;
            }
            C122855qP c122855qP = (C122855qP) C273418w.A0D(c122835qM.A01);
            c122855qP.A06 = num2;
            C122875qR c122875qR = c122855qP.A04;
            c122875qR.A04 = 0L;
            c122875qR.A05 = false;
            c122855qP.A05.clear();
            C122925qY c122925qY = (C122925qY) C273418w.A0D(c122835qM.A06);
            c122925qY.A06 = num2;
            C122875qR c122875qR2 = c122925qY.A04;
            c122875qR2.A04 = 0L;
            c122875qR2.A05 = false;
            c122925qY.A05.clear();
            c122835qM.A00();
        }
    }

    public static void A0T(Object obj, Object obj2) {
        SwitchAccountActivity switchAccountActivity;
        ListenableFuture listenableFutureA08;
        C4LW c4lwA00;
        ED8 ed8 = (ED8) obj;
        List list = (List) obj2;
        if (list == null || list.isEmpty()) {
            switchAccountActivity = (SwitchAccountActivity) ed8.A01;
            Object obj3 = ed8.A00;
            C28051Cd c28051Cd = SwitchAccountActivity.A0G;
            C0M4 c0m4 = switchAccountActivity.A04.A00;
            listenableFutureA08 = C1E6.A08((ListenableFuture) MoreExecutors.listeningDecorator((ScheduledExecutorService) c0m4.get()).submit(new HGB(switchAccountActivity, 0)), (ScheduledExecutorService) c0m4.get(), TimeUnit.SECONDS, 5L);
            c4lwA00 = A00(switchAccountActivity, obj3, 2);
        } else {
            Bundle bundleA0G = C18N.A0G();
            ArrayList<String> arrayListA0t = AnonymousClass001.A0t();
            ArrayList<Integer> arrayListA0t2 = AnonymousClass001.A0t();
            ArrayList<Integer> arrayListA0t3 = AnonymousClass001.A0t();
            HashMap mapA0w = AnonymousClass001.A0w();
            bundleA0G.putString(Property.SYMBOL_Z_ORDER_SOURCE, ConstantsKt.CAMERA_ID_BACK);
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C57E c57e = ((C58F) list.get(i)).A01;
                arrayListA0t.add(c57e.A00);
                int i2 = 2;
                if (i == 0) {
                    i2 = 0;
                }
                AnonymousClass001.A1J(arrayListA0t2, i2);
                mapA0w.put(String.valueOf(i), c57e.A00);
                AnonymousClass001.A1J(arrayListA0t3, i);
            }
            bundleA0G.putStringArrayList("tokens", arrayListA0t);
            bundleA0G.putIntegerArrayList("ig_account_status", arrayListA0t2);
            bundleA0G.putIntegerArrayList(AbstractC44809L6o.A00(296), arrayListA0t3);
            bundleA0G.putSerializable("ig_user_id_to_access_token", mapA0w);
            switchAccountActivity = (SwitchAccountActivity) ed8.A01;
            C28051Cd c28051Cd2 = SwitchAccountActivity.A0G;
            BlueServiceOperationFactory blueServiceOperationFactoryA0A = ECH.A0A(switchAccountActivity.A05);
            listenableFutureA08 = ECG.A09(C1EO.A01(bundleA0G, (FbUserSession) ed8.A00, SwitchAccountActivity.A0F, blueServiceOperationFactoryA0A, C18M.A00(45), 0, -982431898), true);
            c4lwA00 = new EZ5(switchAccountActivity, 1);
        }
        C273418w.A0J(switchAccountActivity.A04, c4lwA00, listenableFutureA08);
    }

    public static void A0U(Object obj, Object obj2) {
        HT4 ht4A0J;
        ED8 ed8 = (ED8) obj;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj2;
        if (abstractC1519679d != null) {
            F4Q f4q = (F4Q) ed8.A01;
            View view = (View) ed8.A00;
            HT4 ht4 = (HT4) abstractC1519679d.A03;
            ImmutableList immutableListA0x = (ht4 == null || (ht4A0J = C18N.A0J(ht4, C30848Ecz.class, -1777119215, -519436159)) == null) ? null : AbstractC165607oQ.A0x(ht4A0J, C30847Ecy.class, -1068345096, -1922898852);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            if (immutableListA0x != null) {
                C4GG c4ggA0e = C18N.A0e(immutableListA0x);
                while (c4ggA0e.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                    if (ht4A0V.A0t(-92376248) != null) {
                        String strA0t = ht4A0V.A0t(-92376248);
                        Enum enumA0h = ht4A0V.A0h(FMR.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1392148404);
                        String strA0t2 = ht4A0V.A0t(-1675000331);
                        Enum enumA0h2 = ht4A0V.A0h(EnumC32487FMf.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -464920045);
                        if (strA0t == null) {
                            strA0t = "";
                        }
                        if (strA0t2 == null) {
                            strA0t2 = "";
                        }
                        FMR fmr = FMR.STOP_MESSAGES;
                        EnumC32487FMf enumC32487FMf = EnumC32487FMf.DAILY;
                        boolean z = enumA0h != fmr;
                        if (enumA0h2 == enumC32487FMf) {
                            C32687FWd c32687FWd = new C32687FWd();
                            c32687FWd.A02 = z;
                            c32687FWd.A00 = strA0t2;
                            c32687FWd.A01 = strA0t;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0t.add(c32687FWd);
                        }
                        if (enumA0h2 == EnumC32487FMf.WEEKLY) {
                            C32687FWd c32687FWd2 = new C32687FWd();
                            c32687FWd2.A02 = z;
                            c32687FWd2.A00 = strA0t2;
                            c32687FWd2.A01 = strA0t;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0t2.add(c32687FWd2);
                        }
                        if (enumA0h2 == EnumC32487FMf.MONTHLY) {
                            C32687FWd c32687FWd3 = new C32687FWd();
                            c32687FWd3.A02 = z;
                            c32687FWd3.A00 = strA0t2;
                            c32687FWd3.A01 = strA0t;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0t3.add(c32687FWd3);
                        }
                    }
                }
            }
            f4q.A1e(view, "DAILY", arrayListA0t);
            f4q.A1e(view, "WEEKLY", arrayListA0t2);
            f4q.A1e(view, "MONTHLY", arrayListA0t3);
        }
    }

    public static void A0V(Object obj, Object obj2) {
        SwitchAccountFetchResult switchAccountFetchResult;
        ArrayList arrayList;
        ED8 ed8 = (ED8) obj;
        OperationResult operationResult = (OperationResult) obj2;
        C34663GdH c34663GdH = (C34663GdH) ed8.A01;
        FbUserSession fbUserSession = (FbUserSession) ed8.A00;
        if (!c34663GdH.A07) {
            C273418w.A0G(c34663GdH.A01);
            if (!C1068550a.A00(fbUserSession)) {
                c34663GdH.A03.A02();
            }
        } else if ((!C18P.A1O() || C18N.A1X(C1CO.A08(), 36310787392996731L)) && operationResult != null && (switchAccountFetchResult = (SwitchAccountFetchResult) operationResult.A0A()) != null && (arrayList = switchAccountFetchResult.A01) != null && !arrayList.isEmpty()) {
            ViewerContext viewerContext = (ViewerContext) AbstractC272018e.A05(98345);
            String str = viewerContext != null ? viewerContext.mUserId : null;
            Iterator itA0z = C18N.A0z(arrayList);
            while (itA0z.hasNext()) {
                GetUnseenCountsNotificationResult getUnseenCountsNotificationResult = (GetUnseenCountsNotificationResult) C18N.A0o(itA0z);
                String str2 = getUnseenCountsNotificationResult.A02;
                if (!C24750yX.areEqual(str2, str)) {
                    if (str2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String str3 = getUnseenCountsNotificationResult.A01;
                    if (str3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    int i = getUnseenCountsNotificationResult.A00;
                    MultipleAccountsNewMessagesNotification multipleAccountsNewMessagesNotification = new MultipleAccountsNewMessagesNotification(EnumC83273tb.A3S, null);
                    multipleAccountsNewMessagesNotification.A04 = str2;
                    multipleAccountsNewMessagesNotification.A03 = "";
                    multipleAccountsNewMessagesNotification.A01 = str3;
                    multipleAccountsNewMessagesNotification.A02 = "";
                    multipleAccountsNewMessagesNotification.A00 = i;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ((C45E) AbstractC93754aD.A0l(66317)).BmU(fbUserSession, multipleAccountsNewMessagesNotification);
                }
            }
            C273418w.A0G(c34663GdH.A01);
            if (!C1068550a.A00(fbUserSession)) {
                c34663GdH.A03.A03(arrayList.size());
            }
        }
        c34663GdH.A00 = null;
    }

    public static void A0W(Object obj, Object obj2) {
        HT4 ht4;
        String strA0t;
        Enum enumA0h;
        ED8 ed8 = (ED8) obj;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj2;
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null) {
            return;
        }
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator<E> it = AbstractC165607oQ.A0x(ht4, C30665Ea0.class, -1795825127, -267881626).iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            String strA0t2 = ht4A0V.A0t(92655287);
            if (strA0t2 != null && (strA0t = ht4A0V.A0t(-450004177)) != null && (enumA0h = ht4A0V.A0h(FM5.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -2001964470)) != null) {
                linkedHashMapA10.put(strA0t2, new BTR(FKJ.valueOf(C24750yX.A03(enumA0h)), strA0t));
            }
        }
        Map map = (Map) ed8.A00;
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (linkedHashMapA10.containsKey(entryA13.getKey())) {
                AbstractC93754aD.A1P(linkedHashMapA102, entryA13);
            }
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA102);
        while (itA10.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA10);
            Object obj3 = linkedHashMapA10.get(entryA132.getKey());
            if (obj3 != null) {
                AbstractC22356AkH.A1V(entryA132.getValue(), obj3, arrayListA0t);
            }
        }
        ((InterfaceC89104Dm) ed8.A01).CsY(C05A.A08(arrayListA0t), HLT.A00);
    }

    public static void A0X(Object obj, Object obj2) {
        BTF btf;
        G08 g08;
        HT4 ht4;
        ED8 ed8 = (ED8) obj;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj2;
        HT4 ht4A0J = (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null) ? null : C18N.A0J(ht4, C30866EdH.class, -262768320, -173238573);
        if (ht4A0J != null) {
            g08 = (G08) ed8.A01;
            FM8 fm8 = (FM8) ht4A0J.A0h(FM8.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -2110577924);
            int iOrdinal = fm8 == null ? -1 : fm8.ordinal();
            int i = 0;
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    i = 1;
                } else if (iOrdinal == 3) {
                    i = 2;
                } else if (iOrdinal == 4) {
                    i = 3;
                }
            }
            int intValue = ht4A0J.getIntValue(-1382304202);
            long j = intValue;
            btf = new BTF(i, 5, new C31747Erm(intValue > 0 ? ECI.A14(j) : null, j != 0));
        } else {
            btf = new BTF(0, 5, new C31747Erm(null, false));
            g08 = (G08) ed8.A01;
        }
        AbstractC22357AkI.A0G(g08.A00).A00((MutableLiveData) ed8.A00, btf);
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        String str;
        String str2;
        String str3;
        String str4;
        C34681GdZ c34681GdZ;
        Handler handler;
        Runnable runnableC35968H9o;
        C0FN c0fnA0c;
        Intent intent;
        Context context;
        Object obj;
        Object obj2;
        AbstractC62992t9 abstractC62992t9;
        switch (this.f1617$t) {
            case 0:
                ((InterfaceC09350Kg) A01(this, th)).resumeWith(new C0AK(th));
                return;
            case 1:
                ((Dialog) this.A01).dismiss();
                return;
            case 2:
            case 3:
            case 4:
            case 8:
            case 15:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 45:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 49:
            case 70:
            default:
                return;
            case 5:
                c34681GdZ = (C34681GdZ) this.A01;
                c34681GdZ.A0F = true;
                C34681GdZ.A01((FbUserSession) this.A00, c34681GdZ);
                return;
            case 6:
                EnumC46611MHt enumC46611MHt = EnumC46611MHt.A3f;
                c34681GdZ = (C34681GdZ) this.A01;
                CallerContext callerContext = C34681GdZ.A0G;
                ((NPK) C273418w.A0D(c34681GdZ.A02)).A0H(enumC46611MHt, null);
                c34681GdZ.A0E = true;
                C34681GdZ.A01((FbUserSession) this.A00, c34681GdZ);
                return;
            case 7:
                ((C34663GdH) this.A01).A00 = null;
                return;
            case 9:
            case 10:
            case 11:
                C22G c22gA0G = AbstractC22357AkI.A0G(((C32925FfA) this.A01).A03);
                MutableLiveData mutableLiveData = (MutableLiveData) this.A00;
                C27341Ct0 c27341Ct0 = new C27341Ct0();
                c27341Ct0.A06 = false;
                c27341Ct0.A05 = true;
                c22gA0G.A00(mutableLiveData, new CommunityMessagingThreadSummary(c27341Ct0));
                return;
            case 12:
                AbstractC22357AkI.A0G(((G08) this.A01).A00).A00((MutableLiveData) this.A00, new BTF(0, 5, new C31747Erm(null, false)));
                return;
            case 13:
                C24750yX.A0G(th, 0);
                ((AbstractC62992t9) this.A00).set(new BTM((String) null, "Fail", AbstractC93744aC.A0v("SmartReply runMantleWithConfigStr callback onFailure: %s", Arrays.copyOf(new Object[]{th.getMessage()}, 1)), C17700kr.A00, (DefaultConstructorMarker) null, 1, 3));
                MantleLogger.log(EnumC39883IwS.A02, "SmartReply runMantleWithConfigStr callback onFailure.");
                C18960nH.A0Q("MantleSmartReplies", th, "SmartReply runMantleWithConfigStr callback onFailure.");
                return;
            case 14:
                C24750yX.A0G(th, 0);
                MantleLogger.log(EnumC39883IwS.A02, "runMantleWithConfigStr callback onFailure.");
                C34588Gbz c34588Gbz = (C34588Gbz) this.A01;
                ((C5XT) C273418w.A0D(c34588Gbz.A03)).A03("Mantle run failed");
                C18960nH.A0Q("OdmlTaskMantleInitializer", th, "runMantleWithConfigStr callback onFailure.");
                PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "802523197203077");
                C24750yX.A0C(privacyContextNewPrivacyContextNative);
                String strA1C = AbstractC10760Rg.A1C("Mantle initialization failed. ", th);
                String strValueOf = String.valueOf(C273418w.A00(c34588Gbz.A01));
                Object[] objArr = new Object[32];
                Long lA0Z = C18O.A0Z();
                Integer numA11 = AbstractC165607oQ.A11();
                Integer numA0m = ECG.A0m();
                System.arraycopy(new Object[]{17, lA0Z, (byte) 0, null, numA11, lA0Z, (byte) 0, strA1C, 16, lA0Z, (byte) 0, null, numA11, lA0Z, (byte) 1, strValueOf, 0, lA0Z, (byte) 1, 1L, numA0m, lA0Z, (byte) 0, null, 23, lA0Z, (byte) 0}, 0, objArr, 0, 27);
                ECH.A1X(new Object[]{null, numA0m, lA0Z, (byte) 0, null}, 0, objArr);
                TransportAgnosticLogging.logTalEventToPipe(privacyContextNewPrivacyContextNative, 0, false, 8, objArr, AbstractC33546FrQ.A00);
                return;
            case 16:
                InterfaceC36341HOq interfaceC36341HOq = (InterfaceC36341HOq) this.A01;
                if (interfaceC36341HOq == null || (th instanceof CancellationException)) {
                    return;
                }
                interfaceC36341HOq.C4G();
                return;
            case 17:
                InterfaceC36285HMl interfaceC36285HMl = (InterfaceC36285HMl) this.A00;
                Looper mainLooper = Looper.getMainLooper();
                if (AbstractC165637oT.A1W(mainLooper)) {
                    interfaceC36285HMl.CQG(null);
                    return;
                }
                handler = new Handler(mainLooper);
                runnableC35968H9o = new RunnableC35968H9o(interfaceC36285HMl);
                handler.post(runnableC35968H9o);
                return;
            case 18:
                C24750yX.A0G(th, 0);
                AbstractC22352AkD.A1V(this.A00, th);
                return;
            case 19:
                GAM gam = (GAM) this.A00;
                Looper mainLooper2 = Looper.getMainLooper();
                if (AbstractC165637oT.A1W(mainLooper2)) {
                    gam.A00(null);
                    return;
                }
                handler = new Handler(mainLooper2);
                runnableC35968H9o = new RunnableC35970H9q(gam);
                handler.post(runnableC35968H9o);
                return;
            case 20:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case 77:
                ((Function1) this.A00).invoke(this.A01);
                return;
            case 21:
                C18960nH.A0G("ReportChatToGroupAdminMutator", "Report chat to fb group admin mutation fail.");
                C32882Fdw c32882Fdw = (C32882Fdw) AbstractC165617oR.A0o(this.A01);
                Context context2 = (Context) this.A00;
                c32882Fdw.A00(context2, C18N.A0t(context2, 2132022488));
                return;
            case 22:
                C34820Gfu.A01(this.A01);
                EWI.A07(((C33773FvU) this.A00).A00);
                return;
            case 23:
                F2j f2j = ((C33856Fwz) this.A00).A00;
                if (f2j.getContext() == null || f2j.A06.A0O.A1A()) {
                    return;
                }
                AbstractC165607oQ.A1D(f2j.getContext(), 2132023213, 1);
                return;
            case 24:
                InviteLinkActivity inviteLinkActivity = (InviteLinkActivity) this.A00;
                InviteLinkActivity.A1A((Intent) this.A01, inviteLinkActivity);
                inviteLinkActivity.finish();
                return;
            case 25:
                ((AbstractC62992t9) this.A01).setException(ServiceException.A00(th));
                return;
            case 26:
                HRT.A00((HRT) this.A00, "Failed to resolve threadKey.");
                return;
            case 27:
                HRT.A00((HRT) this.A00, "Live location session subscription failure");
                return;
            case 28:
                ((HRT) this.A01).onError(th);
                return;
            case 29:
                C24750yX.A0G(th, 0);
                str = "MarketplaceNavigationUtil";
                str2 = "Error fetching marketplace thread data";
                C18960nH.A0H(str, str2, th);
                return;
            case 30:
            case 31:
                List list = (List) this.A00;
                F4M f4m = (F4M) this.A01;
                list.add(AbstractC33149Fkm.A00(ECF.A0i(f4m).A0i(), f4m.A0b, true));
                return;
            case 32:
                C40311pR c40311pR = (C40311pR) this.A00;
                C28051Cd c28051Cd = C1DM.A3H;
                C40311pR.A0A(c40311pR.A0Z(), c40311pR, c28051Cd, ECG.A1Y(c40311pR, c28051Cd, true));
                return;
            case 34:
                throw AnonymousClass001.A0P("should not reached");
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("MontageArchiveDeletionMutationHelper", " delete failed ", th);
                AbstractC165617oR.A1T(ECH.A0e(((FZG) this.A01).A02), 2132026982);
                return;
            case 36:
                C24750yX.A0G(th, 0);
                C18960nH.A0H(C57772iK.__redex_internal_original_name, "GQL -  unmute user failed", th);
                C57772iK c57772iK = (C57772iK) this.A01;
                UserKey userKey = (UserKey) this.A00;
                C57792iM c57792iM = c57772iK.A05;
                String str5 = userKey.f3830id;
                C24750yX.A0C(str5);
                c57792iM.A02(str5);
                C18960nH.A0N(C57772iK.__redex_internal_original_name, "Error marking %s as unhidden on server", userKey);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C273418w.A06(((FZJ) A01(this, th)).A02).DBI("MentionUntagGraphQLHelper", AbstractC10760Rg.A1C("Failed to untag self from mention story. ", th));
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                str3 = GJB.A09;
                str4 = "Failed to load montage buckets";
                C18960nH.A0F(str3, str4);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                str3 = GJB.A09;
                str4 = "failed to load montage buckets during paginated call";
                C18960nH.A0F(str3, str4);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C24750yX.A0G(th, 0);
                C18960nH.A0H(EWJ.__redex_internal_original_name, "Failed to fetch ThreadKey!", th);
                EWJ ewj = (EWJ) this.A01;
                ThreadKey threadKey = (ThreadKey) this.A00;
                HPC hpc = ewj.A04;
                if (hpc != null) {
                    hpc.CIT(threadKey);
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ((G2N) this.A00).A00 = false;
                return;
            case 44:
                C24750yX.A0G(th, 0);
                str = "MontageXpostSettingsManager";
                str2 = "error fetching montage share settings";
                C18960nH.A0H(str, str2, th);
                return;
            case 46:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("FetchEligibleContentForMetaGalleryHelper", "Failed to fetch eligible content for Meta Gallery", th);
                ((HPD) this.A00).C4R();
                ((C34382GKx) this.A01).A02 = false;
                return;
            case 47:
                C273418w.A06(((C34014G0e) A01(this, th)).A00).DBI("MontageInstagramProfilePictureHelper", AbstractC10760Rg.A1C("Failed to fetch ig user tile. ", th));
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                throw AnonymousClass001.A0P("should not reached");
            case 51:
                HE7 he7 = (HE7) this.A00;
                F2j f2j2 = he7.A01;
                GDZ gdz = he7.A00;
                C34820Gfu.A01(this.A01);
                gdz.A03(ServiceException.A00(th));
                f2j2.A06.A0e = false;
                return;
            case 52:
                F2j f2j3 = (F2j) this.A00;
                ((G9O) f2j3.A0G.get()).A00(F2j.__redex_internal_original_name, "resurrectExistingGroup Failure createGroup");
                Executor executorA17 = ECH.A17();
                executorA17.execute(new HE7((GDZ) AbstractC165617oR.A0l(f2j3, 99877), f2j3, executorA17));
                return;
            case 53:
                C18960nH.A0I("omni_picker", "Failed to fetch user from UserCache", th);
                C30607EVz.A0I((C30607EVz) this.A00, (User) this.A01);
                return;
            case 54:
                C32940FfY c32940FfY = (C32940FfY) this.A01;
                c0fnA0c = ECI.A0c(c32940FfY.A04);
                intent = (Intent) this.A00;
                context = c32940FfY.A00;
                c0fnA0c.A0B(context, intent);
                return;
            case 55:
                ((HNV) this.A00).CSE(C17700kr.A00);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                C35324Gq6 c35324Gq6 = (C35324Gq6) this.A01;
                c35324Gq6.A09.BzG(EMV.A03, c35324Gq6, c35324Gq6.A01, c35324Gq6.A02);
                return;
            case 57:
                C24750yX.A0G(th, 0);
                obj = this.A00;
                abstractC62992t9 = (AbstractC62992t9) obj;
                abstractC62992t9.setException(th);
                return;
            case 58:
                C18960nH.A0E("ThreadsFetcher", AnonymousClass001.A0Z(th, "msysShimLookupService.getThreadsForParticipantsAsync() failed: ", ECI.A13(th)));
                C273418w.A06(((C35467Gso) this.A01).A03).DBI("ThreadsFetcher", "fail to retrieve tlc threadsummary");
                obj2 = this.A00;
                ECH.A1W(obj2);
                return;
            case 59:
                C34661GdF c34661GdF = (C34661GdF) A01(this, th);
                CallerContext callerContext2 = C34661GdF.A04;
                abstractC62992t9 = c34661GdF.A03;
                if (abstractC62992t9 == null) {
                    C24750yX.A0O("resultFuture");
                    throw C0RU.createAndThrow();
                }
                abstractC62992t9.setException(th);
                return;
            case 60:
                C34341GIx.A01((FTB) this.A00, (C34341GIx) A01(this, th), C0RG.A00, th);
                return;
            case 61:
                ((GSJ) A01(this, th)).A06(th.getMessage());
                return;
            case 62:
                C18960nH.A0I(C34667GdL.__redex_internal_original_name, "Unable to resolve threadKey", th);
                obj2 = this.A01;
                ECH.A1W(obj2);
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                ((C4LW) A01(this, th)).onFailure(th);
                return;
            case 64:
            case 65:
                C24750yX.A0G(th, 0);
                str = "ThreadCapabilitiesMsysInboxImplementation";
                str2 = "Failed to calculate read time capabilities";
                C18960nH.A0H(str, str2, th);
                return;
            case 66:
                C35547GuA c35547GuA = (C35547GuA) A01(this, th);
                C273418w.A06(c35547GuA.A03).softReport("ShareImageMenuItem", "Could not save photo to temp storage for sharing", th);
                ECH.A1T(ECF.A10(c35547GuA.A01), 2132022332);
                return;
            case 67:
                C4JZ c4jzA00 = AbstractC31411Sq.A00();
                String str6 = ((FbUserSessionImpl) ((FbUserSession) this.A00)).A01;
                AbstractMap abstractMap = (AbstractMap) this.A01;
                c4jzA00.Bgg(str6, AbstractC93734aB.A17("wa_push_id", abstractMap), AbstractC93734aB.A17("pinid", abstractMap));
                return;
            case 68:
                ((C34139G8q) A01(this, th)).A00(th);
                return;
            case 69:
                G5s g5s = (G5s) this.A01;
                EVW evw = g5s.A0B;
                if (evw != null) {
                    evw.A1X(ECI.A0P(g5s.A01, AbstractC22358AkJ.A0B((User) this.A00)));
                    return;
                }
                return;
            case 71:
                obj = this.A01;
                abstractC62992t9 = (AbstractC62992t9) obj;
                abstractC62992t9.setException(th);
                return;
            case 72:
                StringBuilder sbA13 = ECI.A13(th);
                sbA13.append("No thread found: ");
                C18960nH.A0H(OrcaIncomingMessageHandlerPluginPostmailbox.TAG, AnonymousClass001.A0b(this.A01, sbA13), th);
                return;
            case 73:
            case 74:
                ReportedOutcomesPermissionsFragment.A01((ReportedOutcomesPermissionsFragment) this.A01);
                return;
            case 75:
                abstractC62992t9 = ((C38950Icu) this.A00).A04;
                abstractC62992t9.setException(th);
                return;
            case 76:
                EWC ewc = (EWC) this.A00;
                EWC.A03((FbUserSession) this.A01, EWC.A02(ewc), ewc);
                return;
            case 78:
                C32936FfS c32936FfS = (C32936FfS) this.A01;
                c0fnA0c = ECI.A0c(c32936FfS.A04);
                intent = (Intent) this.A00;
                context = c32936FfS.A00;
                c0fnA0c.A0B(context, intent);
                return;
            case 79:
                C18960nH.A0Q("i18n_IFbResourcesPreparerImpl", th, "Unexpected failure waiting for prefetch result");
                ((G7W) ((C34214GCw) this.A00).A01.get()).A00(th);
                ECG.A1S((AbstractC62992t9) this.A01, false);
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x00db  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws NumberFormatException {
        Handler handler;
        Runnable c8x1;
        Function1 function1;
        AbstractC62992t9 abstractC62992t9;
        Object objA0m;
        Object obj2;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        String str;
        TreeJNI treeJNI;
        int i = this.f1617$t;
        switch (i) {
            case 0:
                A0W(this, obj);
                break;
            case 1:
                ((Dialog) this.A01).dismiss();
                break;
            case 2:
                A0I(this, obj);
                break;
            case 3:
                A0T(this, obj);
                break;
            case 4:
                A0J(this, obj);
                break;
            case 5:
                A0Q(this, obj);
                break;
            case 6:
                A0H(this, obj);
                break;
            case 7:
                A0V(this, obj);
                break;
            case 8:
                A0U(this, obj);
                break;
            case 9:
            case 10:
            case 11:
                C22G c22gA0G = AbstractC22357AkI.A0G(((C32925FfA) this.A01).A03);
                MutableLiveData mutableLiveData = (MutableLiveData) this.A00;
                C27341Ct0 c27341Ct0 = new C27341Ct0();
                c27341Ct0.A06 = true;
                c27341Ct0.A05 = false;
                c22gA0G.A00(mutableLiveData, new CommunityMessagingThreadSummary(c27341Ct0));
                break;
            case 12:
                A0X(this, obj);
                break;
            case 13:
                A0O(this, obj);
                break;
            case 14:
                A0S(this, obj);
                break;
            case 15:
                View view = (View) this.A01;
                Context context = (Context) this.A00;
                C93834aM c93834aM = (C93834aM) AbstractC272018e.A05(67082);
                MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A05(66203);
                CharSequence text = context.getText(2132021088);
                C24750yX.A0C(text);
                c93834aM.A01(null, view, migColorScheme, null, text, null, 2000);
                break;
            case 16:
                InterfaceC36341HOq interfaceC36341HOq = (InterfaceC36341HOq) this.A01;
                if (interfaceC36341HOq != null) {
                    interfaceC36341HOq.onSuccess();
                    break;
                }
                break;
            case 17:
                Community community = (Community) obj;
                InterfaceC36285HMl interfaceC36285HMl = (InterfaceC36285HMl) this.A00;
                Looper mainLooper = Looper.getMainLooper();
                if (!C24750yX.areEqual(mainLooper.getThread(), Thread.currentThread())) {
                    handler = new Handler(mainLooper);
                    c8x1 = new Runnable() { // from class: X.8X1
                        public static final String __redex_internal_original_name = "OpFetchCommunityBuilder$callbackOrNull$1$onSuccess$$inlined$onMainThread$1";
                        public final /* synthetic */ Community A00;
                        public final /* synthetic */ InterfaceC36285HMl A01;

                        public C8X1(Community community2, InterfaceC36285HMl interfaceC36285HMl2) {
                            interfaceC36285HMl = interfaceC36285HMl2;
                            community = community2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            interfaceC36285HMl.CQG(community);
                        }
                    };
                    handler.post(c8x1);
                    break;
                } else {
                    interfaceC36285HMl2.CQG(community2);
                    break;
                }
            case 18:
                function1 = (Function1) this.A01;
                function1.invoke(obj);
                break;
            case 19:
                C2C1 c2c1 = (C2C1) obj;
                GAM gam = (GAM) this.A00;
                Looper mainLooper2 = Looper.getMainLooper();
                if (!C24750yX.areEqual(mainLooper2.getThread(), Thread.currentThread())) {
                    handler = new Handler(mainLooper2);
                    c8x1 = new Runnable() { // from class: X.8kN
                        public static final String __redex_internal_original_name = "OpFetchUsersByKeysBuilder$callbackOrNull$1$onSuccess$$inlined$onMainThread$1";
                        public final /* synthetic */ C2C1 A00;
                        public final /* synthetic */ GAM A01;

                        public RunnableC183528kN(C2C1 c2c12, GAM gam2) {
                            gam = gam2;
                            c2c1 = c2c12;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            gam.A00(c2c1);
                        }
                    };
                    handler.post(c8x1);
                    break;
                } else {
                    gam2.A00(c2c12);
                    break;
                }
            case 20:
                function1 = (Function1) this.A00;
                if (obj == null) {
                    obj = this.A01;
                }
                function1.invoke(obj);
                break;
            case 21:
                C32882Fdw c32882Fdw = (C32882Fdw) AbstractC165617oR.A0o(this.A01);
                Context context2 = (Context) this.A00;
                c32882Fdw.A00(context2, C18N.A0t(context2, 2132031626));
                break;
            case 22:
                C34820Gfu.A01(this.A01);
                break;
            case 23:
                A0K(this, obj);
                break;
            case 24:
                A0P(this, obj);
                break;
            case 25:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null || (obj2 = abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J((HT4) obj2, C58462jc.class, -2093390411, -956596310)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, C58462jc.class, 1960030857, 367233507)) == null) {
                    abstractC62992t9 = (AbstractC62992t9) this.A01;
                    objA0m = null;
                } else {
                    abstractC62992t9 = (AbstractC62992t9) this.A01;
                    objA0m = ht4A0J2.A0m();
                }
                abstractC62992t9.set(objA0m);
                break;
            case 26:
                A0N(this, obj);
                break;
            case 27:
                A0L(this, obj);
                break;
            case 28:
                ((InterfaceC36416HRw) this.A01).onSuccess();
                break;
            case 29:
                MarketplaceThreadData marketplaceThreadData = (MarketplaceThreadData) obj;
                if (marketplaceThreadData != null && (str = marketplaceThreadData.A05) != null) {
                    Fg1 fg1 = (Fg1) this.A01;
                    FbUserSession fbUserSession = (FbUserSession) this.A00;
                    C24750yX.A0G(fbUserSession, 0);
                    String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(C33651cP.A0Y, str, "seller_profile_thread_settings");
                    C24750yX.A0C(strLocaleSafe);
                    String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("https://facebook.com/marketplace/item/%s/?referralSurface=%s", str, "seller_profile_thread_settings");
                    C24750yX.A0C(strLocaleSafe2);
                    fg1.A01(fbUserSession, strLocaleSafe, strLocaleSafe2);
                    break;
                }
                break;
            case 30:
            case 31:
                boolean zA1U = AnonymousClass001.A1U(obj);
                List list = (List) this.A00;
                F4M f4m = (F4M) this.A01;
                list.add(AbstractC33149Fkm.A00(ECF.A0i(f4m).A0i(), f4m.A0b, zA1U));
                break;
            case 32:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 != null) {
                    TreeJNI treeJNI2 = (TreeJNI) abstractC1519679d2.A03;
                    if (treeJNI2 != null) {
                        boolean z = !treeJNI2.getBooleanValue(-221837107);
                        C40311pR c40311pR = (C40311pR) this.A00;
                        C40311pR.A0A(c40311pR.A0Z(), c40311pR, C1DM.A3H, z);
                        ((C5JT) C273418w.A0D(((C32796Fc3) this.A01).A05)).A08(z, null);
                        break;
                    } else {
                        C40311pR c40311pR2 = (C40311pR) this.A00;
                        C28051Cd c28051Cd = C1DM.A3H;
                        C40311pR.A0A(c40311pR2.A0Z(), c40311pR2, c28051Cd, ECG.A1Y(c40311pR2, c28051Cd, true));
                        break;
                    }
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                if (abstractC1519679d3 != null && (treeJNI = (TreeJNI) abstractC1519679d3.A03) != null) {
                    C32928FfJ c32928FfJ = (C32928FfJ) this.A01;
                    C18N.A1I(C273418w.A0A(c32928FfJ.A03), C1DM.A3K, treeJNI.getBooleanValue(1359208095));
                    C273418w.A0G(c32928FfJ.A04);
                    C82653sT.A05((FbUserSession) this.A00, treeJNI.getBooleanValue(1359208095));
                    break;
                }
                break;
            case 34:
                Number number = (Number) obj;
                long jA06 = 0;
                if (number != null) {
                    long jLongValue = number.longValue();
                    if (jLongValue > 0) {
                        abstractC62992t9 = (AbstractC62992t9) this.A00;
                        jA06 = jLongValue - AnonymousClass001.A06();
                    } else {
                        abstractC62992t9 = (AbstractC62992t9) this.A00;
                    }
                    objA0m = Long.valueOf(jA06);
                }
                abstractC62992t9.set(objA0m);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                A0M(this, obj);
                break;
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            default:
                A02(i, this, obj);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                A0R(this, obj);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                A0G(this, obj);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                ThreadKey threadKey = (ThreadKey) obj;
                if (threadKey != null && threadKey.A12()) {
                    AbstractC22352AkD.A1V(this.A00, threadKey);
                    break;
                } else {
                    ((Function1) this.A00).invoke(this.A01);
                    break;
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                ThreadKey threadKey2 = (ThreadKey) obj;
                EWJ ewj = (EWJ) A01(this, threadKey2);
                C273418w.A07(ewj.A09).A06(new HCK(threadKey2, ewj));
                break;
        }
    }
}
