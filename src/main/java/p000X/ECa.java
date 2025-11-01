package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.IntentSender;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.IntentSenderRequest;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wearable.callengine.WarpMessengerCallEngine;
import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingUrlSyncHandler;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.groupmemberdata.ThreadSummaryGroupMemberDataProviderImplementation;
import com.facebook.messaging.wellbeing.selfremediation.restrict.bottomsheet.data.RestrictUserBottomSheetUserModel;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.snippet.model.MessageRequestsSnippet;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.activity.ReachabilitySettingsActivity;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySetting;
import com.facebook.messaging.xma.template.activity.youtube.GenericXmaYoutubePlayerScreenActivity;
import com.facebook.messenger.neue.settings.namojieditflow.NamojiCustomizationPickerFragment;
import com.facebook.messenger.neue.settings.namojieditflow.NamojiCustomizationPickerParams;
import com.facebook.messenger.neue.settings.namojieditflow.plugins.mesettings.profilesubheading.NamojiProfileSubheadingImplementation;
import com.facebook.nativetemplates.p080fb.action.acpsecuritykeysignin.FBACPSecurityKeySignInActivity;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.CallCoreActions$CallDelta;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.CallCoreActions$UpdateCall;
import com.facebook.wearable.mediastream.model.SUPToggleState;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.wearable.comms.calling.hera.engine.base.Any;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class ECa extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1603$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public ECa(Object obj, int i) {
        super(1);
        this.f1603$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj, ECa eCa) {
        String str;
        AbstractMap abstractMap;
        HashMap map;
        Set setKeySet;
        ReachabilitySetting reachabilitySetting = (ReachabilitySetting) obj;
        C24750yX.A0G(reachabilitySetting, 0);
        GBc gBc = ((C33978FzG) eCa.A00).A00.A03;
        if (gBc != null) {
            ImmutableList immutableList = reachabilitySetting.A04;
            C24750yX.A0C(immutableList);
            G1O g1o = (G1O) C273418w.A0D(gBc.A02);
            FbUserSession fbUserSession = gBc.A01;
            C24750yX.A0G(fbUserSession, 0);
            boolean zA00 = ((C30403ELm) C273418w.A0D(g1o.A01)).A00(fbUserSession, AbstractC33539FrJ.A00);
            String str2 = null;
            if (!zA00) {
                gBc.A0A.A1e(reachabilitySetting, null, null);
            } else if (immutableList.size() > 1) {
                F4E f4e = gBc.A0A;
                HashMap map2 = gBc.A0E;
                C33976FzE c33976FzE = f4e.A02;
                if (c33976FzE != null) {
                    ReachabilitySettingsActivity reachabilitySettingsActivity = c33976FzE.A00;
                    F4C f4c = new F4C();
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putParcelable("reachability_setting_key", reachabilitySetting);
                    bundleA0G.putSerializable("obid_to_setting_map_key", map2);
                    f4c.setArguments(bundleA0G);
                    reachabilitySettingsActivity.A3H(f4c, true);
                    return C0Es.A00;
                }
                str = "openViewListener";
            } else {
                HashMap map3 = gBc.A0E;
                String str3 = (map3 == null || map3.isEmpty() || (map = gBc.A0E) == null || (setKeySet = map.keySet()) == null) ? null : (String) AbstractC12100Xa.A0O(setKeySet);
                HashMap map4 = gBc.A0E;
                if (map4 != null && (abstractMap = (AbstractMap) map4.get(str3)) != null) {
                    str2 = (String) abstractMap.get(reachabilitySetting.A06);
                }
                gBc.A0A.A1e(reachabilitySetting, str3, str2);
            }
            C273418w.A0G(gBc.A06);
            String str4 = reachabilitySetting.A06;
            C24750yX.A0C(str4);
            C34433GRo.A03(str4);
            return C0Es.A00;
        }
        str = "presenter";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static Object A01(Object obj, ECa eCa) {
        Boolean nullableBoolean;
        ECS ecs = (ECS) obj;
        C24750yX.A0G(ecs, 0);
        H6M h6m = (H6M) eCa.A00;
        int iA04 = C18N.A04(ecs);
        for (int i = 0; i < iA04; i++) {
            int iA00 = ECS.A00(ecs, i, 0);
            if (iA00 == 1) {
                Boolean nullableBoolean2 = ecs.mResultSet.getNullableBoolean(i, 1);
                if (nullableBoolean2 != null) {
                    boolean zBooleanValue = nullableBoolean2.booleanValue();
                    H6M.A01(h6m, zBooleanValue);
                    String strA00 = AbstractC33413FpE.A00(ECS.A00(ecs, i, 0));
                    H6M.A00(h6m, strA00, zBooleanValue);
                    Long nullableLong = ecs.mResultSet.getNullableLong(i, 2);
                    if (nullableLong != null) {
                        long jLongValue = nullableLong.longValue();
                        h6m.A04.A01.put(strA00, Long.valueOf(jLongValue));
                    }
                }
            } else if (iA00 == 2 && (nullableBoolean = ecs.mResultSet.getNullableBoolean(i, 1)) != null) {
                H6M.A00(h6m, AbstractC33413FpE.A00(iA00), nullableBoolean.booleanValue());
            }
        }
        return C0Es.A00;
    }

    public static Object A02(Object obj, ECa eCa, int i) {
        InterfaceC36401HRb interfaceC36401HRb;
        switch (i) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                B4W.A01((B4W) eCa.A00);
                return C0Es.A00;
            case 36:
                ((Function1) eCa.A00).invoke(AbstractC165617oR.A0F(obj).A00());
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return ((C41681s6) eCa.A00).A0E(C25363BvP.class, AbstractC22351AkC.A00(354), -2032778179);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            default:
                ((C24555Bhg) eCa.A00).A03.A03.A00();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return ((Function1) eCa.A00).invoke(obj);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                G1Q g1q = ((C24555Bhg) eCa.A00).A03.A02;
                C32765FbB c32765FbB = g1q.A01;
                C24750yX.A0G(g1q.A00.A03, 0);
                GPW.A01((GPW) C273418w.A0D(c32765FbB.A03), "edit_profile_button_clicked");
                DialogC37892Hzi dialogC37892HziA00 = c32765FbB.A02;
                if (dialogC37892HziA00 == null) {
                    AbstractC272018e.A05(100131);
                    Context context = c32765FbB.A00;
                    FFv fFvA01 = C34395GLy.A01(context);
                    fFvA01.A0S(2132029746);
                    MenuItemC42184Jz3 menuItemC42184Jz3Add = fFvA01.add(2132029701);
                    menuItemC42184Jz3Add.A02(C01892.msgr_ic_camera);
                    menuItemC42184Jz3Add.A04 = new MenuItemOnMenuItemClickListenerC34474Ga2(c32765FbB, 4);
                    MenuItemC42184Jz3 menuItemC42184Jz3Add2 = fFvA01.add(2132029699);
                    menuItemC42184Jz3Add2.A02(C01892.msgr_ic_person);
                    menuItemC42184Jz3Add2.A04 = new MenuItemOnMenuItemClickListenerC34474Ga2(c32765FbB, 5);
                    dialogC37892HziA00 = C34395GLy.A00(context, fFvA01);
                    c32765FbB.A02 = dialogC37892HziA00;
                }
                C24750yX.A0F(dialogC37892HziA00);
                dialogC37892HziA00.show();
                return C0Es.A00;
            case 44:
                ((InterfaceC30105E8r) eCa.A00).C1D();
                return C0Es.A00;
            case 45:
                NamojiProfileSubheadingImplementation namojiProfileSubheadingImplementation = (NamojiProfileSubheadingImplementation) eCa.A00;
                C0X0 c0x0 = namojiProfileSubheadingImplementation.A01;
                Fragment fragmentA0a = c0x0.A0a("edit_namoji_fragment");
                if (!(fragmentA0a instanceof NamojiCustomizationPickerFragment)) {
                    if (fragmentA0a != null) {
                        C0A7 c0a7A0F = ECF.A0F(c0x0);
                        c0a7A0F.A0L(fragmentA0a);
                        c0a7A0F.A06();
                    }
                    ImmutableList.m410of();
                    ImmutableList immutableList = (ImmutableList) AnonymousClass016.A01(C149586xx.A00).getValue();
                    String strA00 = AbstractC93724aA.A00(145);
                    C2N6.A07(immutableList, strA00);
                    String str = namojiProfileSubheadingImplementation.A06;
                    BasicEmoji basicEmoji = null;
                    if (str != null && str.length() != 0) {
                        basicEmoji = new BasicEmoji(str);
                    }
                    NamojiCustomizationPickerParams namojiCustomizationPickerParams = new NamojiCustomizationPickerParams();
                    C2N6.A07(immutableList, strA00);
                    namojiCustomizationPickerParams.A01 = immutableList;
                    namojiCustomizationPickerParams.A00 = basicEmoji;
                    Bundle bundleA07 = ECG.A07();
                    bundleA07.putParcelable(AbstractC22351AkC.A00(20), new OpaqueParcelable(namojiCustomizationPickerParams));
                    NamojiCustomizationPickerFragment namojiCustomizationPickerFragment = new NamojiCustomizationPickerFragment();
                    namojiCustomizationPickerFragment.setArguments(bundleA07);
                    namojiCustomizationPickerFragment.A0x(c0x0, "edit_namoji_fragment");
                }
                return C0Es.A00;
            case 46:
                interfaceC36401HRb = ((C24556Bhh) eCa.A00).A04;
                interfaceC36401HRb.CcD();
                return C0Es.A00;
            case 47:
                interfaceC36401HRb = (InterfaceC36401HRb) eCa.A00;
                interfaceC36401HRb.CcD();
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                AbstractC22352AkD.A1R(eCa.A00);
                return C0Es.A00;
            case 49:
                PendingIntent pendingIntent = (PendingIntent) obj;
                if (pendingIntent != null) {
                    AbstractC10740Re abstractC10740Re = ((FBACPSecurityKeySignInActivity) eCa.A00).A00;
                    IntentSender intentSender = pendingIntent.getIntentSender();
                    C24750yX.A0C(intentSender);
                    abstractC10740Re.A01(new IntentSenderRequest(null, intentSender, 0, 0));
                }
                return C0Es.A00;
        }
    }

    public static Object A03(ECa eCa) {
        C27379Ctt c27379Ctt = ((C24294BdT) eCa.A00).A00;
        int iIntValue = c27379Ctt.A0D.intValue();
        if (iIntValue == 0) {
            GLK glk = (GLK) AbstractC29061Hl.A06(c27379Ctt.A02, 100639);
            RestrictUserBottomSheetUserModel restrictUserBottomSheetUserModel = c27379Ctt.A0C.A01;
            long j = restrictUserBottomSheetUserModel.A00;
            String str = restrictUserBottomSheetUserModel.A03;
            FOX foxA01 = c27379Ctt.A07.A01();
            EnumC32502FMu enumC32502FMu = c27379Ctt.A08;
            C31761EsB c31761EsB = new C31761EsB(foxA01, enumC32502FMu != null ? enumC32502FMu.A00() : null, c27379Ctt.A06, c27379Ctt.A0E, str, 32, j);
            c27379Ctt.A03.Cm1();
            glk.A02(c31761EsB);
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            GLK glk2 = (GLK) AbstractC29061Hl.A06(c27379Ctt.A02, 100639);
            RestrictUserBottomSheetUserModel restrictUserBottomSheetUserModel2 = c27379Ctt.A0C.A01;
            long j2 = restrictUserBottomSheetUserModel2.A00;
            String str2 = restrictUserBottomSheetUserModel2.A03;
            FOX foxA012 = c27379Ctt.A07.A01();
            EnumC32502FMu enumC32502FMu2 = c27379Ctt.A08;
            C31761EsB c31761EsB2 = new C31761EsB(foxA012, enumC32502FMu2 != null ? enumC32502FMu2.A00() : null, c27379Ctt.A06, c27379Ctt.A0E, str2, 32, j2);
            c27379Ctt.A03.Cm1();
            glk2.A03(c31761EsB2);
        }
        return C0Es.A00;
    }

    public static Object A04(ECa eCa) {
        String str;
        Long lA1A;
        ThreadKey threadKey;
        C33966Fyz c33966Fyz = (C33966Fyz) C272118f.A01(100524);
        C24553Bhe c24553Bhe = (C24553Bhe) eCa.A00;
        FbUserSession fbUserSession = c24553Bhe.A00;
        C181488gO c181488gO = c24553Bhe.A02;
        boolean z = c24553Bhe.A04;
        C24750yX.A0I(fbUserSession, c181488gO);
        C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(c33966Fyz.A00);
        ThreadSummary threadSummary = c181488gO.A05;
        String strA0g = null;
        if (threadSummary != null) {
            str = threadSummary.A1u;
            lA1A = ECF.A1A(threadSummary);
        } else {
            str = null;
            lA1A = null;
        }
        String strValueOf = String.valueOf(lA1A);
        Message message = c181488gO.A03;
        ParticipantInfo participantInfo = message.A0L;
        String str2 = participantInfo != null ? participantInfo.A0G.f3830id : null;
        if (threadSummary != null && (threadKey = threadSummary.A0i) != null) {
            strA0g = C18O.A0g(threadKey);
        }
        c22724AqUA0S.A02(new CommunityMessagingLoggerModel(null, Pj8.A01, str, strValueOf, strA0g, str2, "message_mustache", null, z ? "cm_spam_mitigation_remove_message_mustache_impression" : "cm_spam_mitigation_report_message_mustache_impression", "thread_view", message.A1f, null));
        return C0Es.A00;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Boolean bool;
        C4b5 c4b5A0F;
        Object obj2;
        BT9 bt9;
        Function0 function0;
        int i = this.f1603$t;
        switch (i) {
            case 0:
                throw AnonymousClass001.A0R("onClick");
            case 1:
                CallCoreActions$CallDelta callCoreActions$CallDelta = (CallCoreActions$CallDelta) obj;
                C24750yX.A0G(callCoreActions$CallDelta, 0);
                C51298Opo c51298OpoNewBuilder = CallCoreActions$UpdateCall.newBuilder();
                c51298OpoNewBuilder.A02();
                ((CallCoreActions$UpdateCall) c51298OpoNewBuilder.A00).delta_ = callCoreActions$CallDelta;
                Any anyA01 = AbstractC51319OqP.A02.A01(c51298OpoNewBuilder.A01());
                if ((callCoreActions$CallDelta.bitField0_ & 1) != 0) {
                    IHeraHostEventLogger iHeraHostEventLogger = ((WarpMessengerCallEngine) this.A00).A0H;
                    String str = callCoreActions$CallDelta.id_;
                    C24750yX.A0C(str);
                    String str2 = callCoreActions$CallDelta.remoteId_;
                    C24750yX.A0C(str2);
                    iHeraHostEventLogger.linkCallIdWithRemoteId(str, str2);
                }
                ((WarpMessengerCallEngine) this.A00).dispatchBlocking(anyA01);
                return C0Es.A00;
            case 2:
                InterfaceC76573fZ interfaceC76573fZ = (InterfaceC76573fZ) ((C03G) this.A00).element;
                if (interfaceC76573fZ != null) {
                    interfaceC76573fZ.ChI();
                }
                return C0Es.A00;
            case 3:
                EnumC52201Pfj enumC52201Pfj = EnumC52201Pfj.A04;
                INY iny = (INY) this.A00;
                QSj.A00(enumC52201Pfj, iny.A06, iny.A05, iny.A04);
                return C0Es.A00;
            case 4:
                AbstractC52479Po3 abstractC52479Po3 = (AbstractC52479Po3) obj;
                C24750yX.A0G(abstractC52479Po3, 0);
                WarpLog.Companion.m478d(AbstractC50862Ofx.A00(13), AnonymousClass001.A0Z(abstractC52479Po3, "Updating status indicator state to ", AnonymousClass001.A0k()));
                C51240OoF c51240OoF = (C51240OoF) this.A00;
                SUPToggleState updatedStatusIndicatorAttributes = c51240OoF.A00.getUpdatedStatusIndicatorAttributes(null, abstractC52479Po3, null, null, null);
                if (updatedStatusIndicatorAttributes != null) {
                    c51240OoF.A05(updatedStatusIndicatorAttributes);
                    C51240OoF.A01(c51240OoF);
                }
                return C0Es.A00;
            case 5:
                return A01(obj, this);
            case 6:
                function0 = ((C24292BdR) this.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case 7:
                function0 = ((C31926Evs) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 8:
                function0 = ((C9KW) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case 9:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C93804aI c93804aI = ((AdvancedSafeBrowsingUrlSyncHandler) this.A00).A07;
                c93804aI.A02("allow_deny_list_processing_succeeded", zA1U ? 1 : 0);
                c93804aI.A01("end_processing_allow_deny_list");
                return C0Es.A00;
            case 10:
                if (AnonymousClass001.A1U(obj)) {
                    AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler = (AdvancedSafeBrowsingUrlSyncHandler) this.A00;
                    C273418w.A0A(advancedSafeBrowsingUrlSyncHandler.A05).putBoolean(C18O.A0K(C1DM.A4S, ((FbUserSessionImpl) advancedSafeBrowsingUrlSyncHandler.A02).A00), true);
                }
                return C0Es.A00;
            case 11:
                C272118f.A01(131951);
                C24824Bm1 c24824Bm1 = (C24824Bm1) this.A00;
                FbUserSession fbUserSession = c24824Bm1.A01;
                String str3 = c24824Bm1.A07;
                C24750yX.A0I(fbUserSession, str3);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), AbstractC22351AkC.A00(171));
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f(TraceFieldType.AdhocEventName, "settings_impression");
                    AbstractC93734aB.A1M(c62112rgA0A, str3);
                    c62112rgA0A.Beo();
                }
                return C0Es.A00;
            case 12:
                C24552Bhd c24552Bhd = (C24552Bhd) this.A00;
                C27026Cnc c27026Cnc = c24552Bhd.A01;
                if (c27026Cnc != null) {
                    c27026Cnc.A00.Coh(B3m.__redex_internal_original_name);
                }
                function0 = c24552Bhd.A03;
                function0.invoke();
                return C0Es.A00;
            case 13:
                InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(((D4W) this.A00).A03)).ACl(D4W.A04, 193530301);
                interfaceC09250JqACl.CxF(ECF.A1I("Unable to persist scam review review data to db"));
                interfaceC09250JqACl.report();
                return C0Es.A00;
            case 14:
                function0 = ((C9KX) this.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case 15:
                function0 = ((C9L2) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 16:
                function0 = ((C24553Bhe) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 17:
                return A04(this);
            case 18:
                function0 = ((C24554Bhf) this.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case 19:
                ThreadSummaryGroupMemberDataProviderImplementation threadSummaryGroupMemberDataProviderImplementation = (ThreadSummaryGroupMemberDataProviderImplementation) this.A00;
                threadSummaryGroupMemberDataProviderImplementation.A08 = (ThreadSummary) obj;
                ThreadSummaryGroupMemberDataProviderImplementation.A00(threadSummaryGroupMemberDataProviderImplementation);
                return C0Es.A00;
            case 20:
            case 21:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                bt9 = ((C24435Bfk) this.A00).A01;
                obj2 = bt9.A00;
                ((View.OnClickListener) obj2).onClick(c4b5A0F.A00());
                return C0Es.A00;
            case 22:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                bt9 = ((C24436Bfl) this.A00).A01;
                obj2 = bt9.A00;
                ((View.OnClickListener) obj2).onClick(c4b5A0F.A00());
                return C0Es.A00;
            case 23:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                obj2 = ((C24436Bfl) this.A00).A01.A02;
                ((View.OnClickListener) obj2).onClick(c4b5A0F.A00());
                return C0Es.A00;
            case 24:
                List<ImmutableCollection> list = (List) obj;
                ArrayList arrayListA0v = AbstractC22355AkG.A0v(list, 0);
                for (ImmutableCollection immutableCollection : list) {
                    if (immutableCollection != null) {
                        arrayListA0v.addAll(immutableCollection);
                    }
                }
                return ImmutableList.copyOf((Collection) arrayListA0v);
            case 25:
            case 26:
                return A03(this);
            case 27:
                C30246EEu c30246EEu = (C30246EEu) obj;
                return Boolean.valueOf((c30246EEu == null || (bool = (Boolean) c30246EEu.A08(((C32915Fei) this.A00).A03)) == null) ? false : bool.booleanValue());
            case 28:
                if (!AnonymousClass001.A1U(obj)) {
                    InterfaceC09250Jq interfaceC09250JqACl2 = ((C0NX) AbstractC93744aC.A0f(((C142886mD) this.A00).A00, 66216)).ACl(C142886mD.A07, 193530301);
                    interfaceC09250JqACl2.CxF(ECF.A1I("OnDeviceScamSafety: Unable to update db for banner dismiss"));
                    interfaceC09250JqACl2.report();
                }
                return C0Es.A00;
            case 29:
                Number number = (Number) obj;
                MessageRequestsSnippet messageRequestsSnippet = (MessageRequestsSnippet) this.A00;
                if (messageRequestsSnippet == null) {
                    return null;
                }
                return Integer.valueOf(messageRequestsSnippet.A04 + number.intValue());
            case 30:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null) {
                    throw AnonymousClass001.A0O();
                }
                C124105sr c124105sr = (C124105sr) this.A00;
                C65Y c65y = (C65Y) c124105sr.A08.A00.get();
                FbUserSession fbUserSession2 = c124105sr.A01;
                HT4 ht4 = (HT4) abstractC1519679d.A03;
                HT4 ht42 = ht4 != null ? (HT4) ht4.A0L(-816631278, C58462jc.class, 1759925791) : null;
                if (ht42 == null) {
                    InterfaceC09250Jq interfaceC09250JqACl3 = c65y.A00.ACl("message_requests_count_query_result", 817895384);
                    interfaceC09250JqACl3.A8c("message", "Graphql MessageRequestsSnipperQuery result is null");
                    interfaceC09250JqACl3.report();
                    return null;
                }
                HT4 ht43 = (HT4) ht42.A0L(1754948465, C58462jc.class, -1906651211);
                TreeJNI treeJNIA0L = ht42.A0L(-419694070, C58462jc.class, -1623452684);
                if (ht43 != null && treeJNIA0L != null) {
                    MessageRequestsSnippet messageRequestsSnippet2 = new MessageRequestsSnippet(ht43.getIntValue(94851343), ht43.getIntValue(1949198463), treeJNIA0L.getIntValue(94851343), ht43.getIntValue(419093924), ht43.A0t(-1195699723));
                    messageRequestsSnippet2.A00 = ((FbUserSessionImpl) fbUserSession2).A00;
                    return messageRequestsSnippet2;
                }
                InterfaceC09250Jq interfaceC09250JqACl4 = c65y.A00.ACl("message_requests_count_query_result", 817895384);
                interfaceC09250JqACl4.A8c("message", "Graphql MessageRequestsSnipperQuery result has null threads");
                interfaceC09250JqACl4.report();
                return null;
            case 31:
                return A00(obj, this);
            case 32:
                return GJn.A00((GraphQLResult) obj);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C5w7 c5w7 = (C5w7) obj;
                C24750yX.A0G(c5w7, 0);
                GenericXmaYoutubePlayerScreenActivity genericXmaYoutubePlayerScreenActivity = (GenericXmaYoutubePlayerScreenActivity) this.A00;
                Message message = genericXmaYoutubePlayerScreenActivity.A01;
                if (message != null) {
                    FbUserSession fbUserSessionA2g = genericXmaYoutubePlayerScreenActivity.A2g();
                    String string = EnumC125845w6.A0Z.toString();
                    C24750yX.A0G(fbUserSessionA2g, 0);
                    C5w7.A0A(genericXmaYoutubePlayerScreenActivity, null, C5w7.A01(string), EnumC125855w8.XMA_ERROR, fbUserSessionA2g, c5w7, message, null, "Failed to load Youtube API webview", C5w7.A05(c5w7, message, null));
                }
                return C0Es.A00;
            case 34:
                C5w7 c5w72 = (C5w7) obj;
                C24750yX.A0G(c5w72, 0);
                GenericXmaYoutubePlayerScreenActivity genericXmaYoutubePlayerScreenActivity2 = (GenericXmaYoutubePlayerScreenActivity) this.A00;
                Message message2 = genericXmaYoutubePlayerScreenActivity2.A01;
                if (message2 != null) {
                    c5w72.A0M(genericXmaYoutubePlayerScreenActivity2, message2, EnumC125845w6.A0Z.toString(), C83W.CLICK.toString());
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            default:
                return A02(obj, this, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                Function1 function1 = (Function1) obj;
                C24750yX.A0G(function1, 0);
                ((HOF) this.A00).BUk(new EMN(function1));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return ((Function1) this.A00).invoke(obj);
        }
    }
}
