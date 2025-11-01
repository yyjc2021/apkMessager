package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.buyerpersistentnavigationcatalog.BuyerPersistentNavigationCatalogImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.resetcommunitynicknamemenuitem.ResetCommunityNicknameMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberlistitem.blockedmemberslistitem.BlockedMembersListItemImplementation;
import com.facebook.messaging.mentions.xma.MentionXMACTAFragment;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.model.MentionReshareModel;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.wearable.callengine.WarpMessengerCallEngine;
import com.facebook.messenger.plugins.mediauploadfailurenotifier.Postmailbox;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.metaaivoicestate.api.gen.ChatHistory;
import com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.composer.autocomplete.event.SuggestionQueryEvent;
import com.google.android.gms.safetynet.zza;
import com.google.common.collect.ImmutableList;
import com.instagram.direct.modularsync.orchestrator.MDCoreDeltaHandlingOrchestrator;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.warp.core.api.engine.video.VideoActions$UpdateVideoState;
import com.meta.warp.core.api.engine.video.VideoCallState;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.AmL */
/* loaded from: classes6.dex */
public final class C22481AmL extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f946$t;
    public final Object A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22481AmL(String str, Object obj, int i) {
        super(1);
        this.f946$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    private final void A00(Bitmap bitmap) {
        Function1 function1 = ((IPX) this.A00).A02;
        String strValueOf = String.valueOf(this.A01);
        if (bitmap != null) {
            C24750yX.A0G(strValueOf, 1);
            C42824KMv c42824KMv = new C42824KMv();
            c42824KMv.A01 = strValueOf;
            c42824KMv.A00 = bitmap;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            function1.invoke(c42824KMv);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:541:0x06d1, code lost:
    
        if (r3 == null) goto L405;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ECS ecs;
        Function1 function1;
        Object kmj;
        ?? A0t;
        List list;
        int i;
        C06A c06a;
        C06A c06aA08;
        C30014E5d c30014E5d;
        E43 e43;
        long jA07;
        UserFlowLogger userFlowLoggerA0O;
        String str;
        C27845D9m c27845D9m;
        UserFlowLogger userFlowLoggerA0O2;
        long j;
        String str2;
        InterfaceC30071E7i interfaceC30071E7i;
        switch (this.f946$t) {
            case 0:
            case 1:
                C36595Ha6 c36595Ha6 = (C36595Ha6) this.A00;
                String str3 = this.A01;
                List list2 = (List) c36595Ha6.A01.get(str3);
                if (list2 == null || list2.isEmpty()) {
                    AbstractC36971HgL.A02("MediaStoreDataModule", AbstractC10760Rg.A0Z("Failed to publish update: no observers bound to ", str3));
                } else {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        HYP hyp = (HYP) ((Reference) it.next()).get();
                        if (hyp == null) {
                            it.remove();
                        } else {
                            hyp.A0H(str3, obj);
                        }
                    }
                }
                return C0Es.A00;
            case 2:
                function1 = (Function1) this.A00;
                kmj = this.A01;
                function1.invoke(kmj);
                return C0Es.A00;
            case 3:
                return Boolean.valueOf(C24750yX.A04(this.A01).equals(((C38460IMf) this.A00).A04));
            case 4:
                boolean zA1U = AnonymousClass001.A1U(obj);
                BuyerPersistentNavigationCatalogImplementation buyerPersistentNavigationCatalogImplementation = (BuyerPersistentNavigationCatalogImplementation) this.A00;
                if (buyerPersistentNavigationCatalogImplementation.A05) {
                    C183598kV c183598kV = (C183598kV) AbstractC29061Hl.A06(buyerPersistentNavigationCatalogImplementation.A01, 67361);
                    C183598kV.A01(c183598kV, new C29105DnE(c183598kV, Long.parseLong(this.A01), 5));
                }
                if (zA1U != buyerPersistentNavigationCatalogImplementation.A05) {
                    buyerPersistentNavigationCatalogImplementation.A05 = zA1U;
                    ((C137826cw) C273418w.A0D(buyerPersistentNavigationCatalogImplementation.A02)).A02(buyerPersistentNavigationCatalogImplementation.A01);
                }
                return C0Es.A00;
            case 5:
                AbstractC272018e.A05(68401);
                ResetCommunityNicknameMenuItemImplementation resetCommunityNicknameMenuItemImplementation = (ResetCommunityNicknameMenuItemImplementation) this.A00;
                Context context = resetCommunityNicknameMenuItemImplementation.A00;
                MigColorScheme migColorScheme = resetCommunityNicknameMenuItemImplementation.A08;
                C24750yX.A0I(context, migColorScheme);
                C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
                AbstractC272018e.A05(83067);
                long jA00 = C27815D5q.A00(resetCommunityNicknameMenuItemImplementation.A06);
                InterfaceC23460v8 interfaceC23460v8 = resetCommunityNicknameMenuItemImplementation.A0A;
                C0K8[] c0k8Arr = ResetCommunityNicknameMenuItemImplementation.A0B;
                AbstractC22357AkI.A1U(interfaceC23460v8, c0k8Arr, 1, jA00);
                C26187CWz c26187CWz = (C26187CWz) C273418w.A0D(resetCommunityNicknameMenuItemImplementation.A03);
                User user = resetCommunityNicknameMenuItemImplementation.A09;
                String str4 = user.A17;
                Long lA0c = str4 != null ? C18O.A0c(str4) : null;
                Long lValueOf = Long.valueOf(AbstractC22360AkL.A0B(resetCommunityNicknameMenuItemImplementation.A0A, c0k8Arr, 1));
                c26187CWz.A02 = lA0c;
                c26187CWz.A01 = lValueOf;
                c26187CWz.A03 = C18O.A0e();
                C26187CWz c26187CWz2 = (C26187CWz) C273418w.A0D(resetCommunityNicknameMenuItemImplementation.A03);
                String str5 = this.A01;
                c26187CWz2.A00(str5, "", 1, 2);
                AbstractC22355AkG.A14(context.getResources(), c23061AwO, 2132031697);
                Resources resources = context.getResources();
                String strA0z = AbstractC22353AkE.A0z(user);
                c23061AwO.A0J(C0WA.A00(resources, new String[]{str5, strA0z != null ? strA0z : ""}, 2132031695));
                c23061AwO.A0G(new DBV(str5, resetCommunityNicknameMenuItemImplementation, 2), context.getResources().getString(2132031694));
                c23061AwO.A0E(DCV.A00, context.getResources().getString(2132031693));
                AbstractC22355AkG.A17(c23061AwO);
                return C0Es.A00;
            case 6:
                if (AnonymousClass001.A1U(obj) && (interfaceC30071E7i = ((BlockedMembersListItemImplementation) this.A00).A04) != null) {
                    interfaceC30071E7i.Cby(Long.parseLong(this.A01));
                }
                return C0Es.A00;
            case 7:
                return ((C200969g9) this.A00).A00(AbstractC26367CcJ.A00(AbstractC22356AkH.A0V(obj), this.A01));
            case 8:
                C25 c25 = (C25) obj;
                C24750yX.A0G(c25, 0);
                userFlowLoggerA0O2 = AbstractC93744aC.A0O(((D92) this.A00).A01);
                j = c25.A00;
                str2 = "GDRIVE_API_403_ERROR_REASON";
                userFlowLoggerA0O2.flowAnnotate(j, str2, this.A01);
                return C0Es.A00;
            case 9:
                C25 c252 = (C25) obj;
                C24750yX.A0G(c252, 0);
                D92 d92 = (D92) this.A00;
                AbstractC93744aC.A0O(d92.A01).flowEndCancel(c252.A00, this.A01);
                C26 c26 = C26.A00;
                C24750yX.A0G(c26, 0);
                d92.A00 = c26;
                return C0Es.A00;
            case 10:
                C25 c253 = (C25) obj;
                C24750yX.A0G(c253, 0);
                userFlowLoggerA0O2 = AbstractC93744aC.A0O(((D92) this.A00).A01);
                j = c253.A00;
                str2 = "GDRIVE_API_ERROR_RESPONSE_CODE";
                userFlowLoggerA0O2.flowAnnotate(j, str2, this.A01);
                return C0Es.A00;
            case 11:
                C25 c254 = (C25) obj;
                C24750yX.A0G(c254, 0);
                AbstractC93744aC.A0O(((D92) this.A00).A01).flowMarkPoint(c254.A00, this.A01);
                return C0Es.A00;
            case 12:
                jA07 = AnonymousClass001.A07(obj);
                userFlowLoggerA0O = AbstractC93744aC.A0O(((C27845D9m) this.A00).A03);
                str = "MIGRATION_STATUS";
                userFlowLoggerA0O.flowAnnotate(jA07, str, this.A01);
                return C0Es.A00;
            case 13:
                jA07 = AnonymousClass001.A07(obj);
                userFlowLoggerA0O = AbstractC93744aC.A0O(((C27845D9m) this.A00).A03);
                str = "STATE";
                userFlowLoggerA0O.flowAnnotate(jA07, str, this.A01);
                return C0Es.A00;
            case 14:
                long jA072 = AnonymousClass001.A07(obj);
                c27845D9m = (C27845D9m) this.A00;
                UserFlowLogger userFlowLoggerA0O3 = AbstractC93744aC.A0O(c27845D9m.A03);
                String str6 = this.A01;
                userFlowLoggerA0O3.flowMarkPoint(jA072, str6);
                AbstractC93744aC.A0O(c27845D9m.A03).flowEndFail(jA072, CancelReason.SYSTEM_CANCELLED, str6);
                c27845D9m.A05 = null;
                return C0Es.A00;
            case 15:
                long jA073 = AnonymousClass001.A07(obj);
                c27845D9m = (C27845D9m) this.A00;
                AbstractC93744aC.A0O(c27845D9m.A03).flowMarkPoint(jA073, this.A01);
                AbstractC93744aC.A0O(c27845D9m.A03).flowEndSuccess(jA073);
                c27845D9m.A05 = null;
                return C0Es.A00;
            case 16:
                jA07 = AnonymousClass001.A07(obj);
                userFlowLoggerA0O = AbstractC93744aC.A0O(((C27845D9m) this.A00).A03);
                str = "LAST_NUX_TIMESTAMP";
                userFlowLoggerA0O.flowAnnotate(jA07, str, this.A01);
                return C0Es.A00;
            case 17:
                AbstractC93744aC.A0O(((C27845D9m) this.A00).A03).flowMarkPoint(AnonymousClass001.A07(obj), this.A01);
                return C0Es.A00;
            case 18:
                C56332fO c56332fOA0F = AbstractC22356AkH.A0F(obj);
                C22710AqA.A02(c56332fOA0F, CO2.A0F, null, null, this.A01);
                C22710AqA.A01(c56332fOA0F, CO4.A0K, null, null, null);
                return c56332fOA0F;
            case 19:
                BQ8 bq8 = (BQ8) obj;
                if (bq8 != null && bq8.A04) {
                    MentionXMACTAFragment mentionXMACTAFragment = (MentionXMACTAFragment) this.A00;
                    String str7 = this.A01;
                    C5VS c5vsA00 = C5VS.A00();
                    c5vsA00.A0G = AbstractC93734aB.A0F(bq8.A03);
                    c5vsA00.A07(bq8.A00);
                    MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
                    UserKey userKeyA0a = C18N.A0a(bq8.A01);
                    String str8 = bq8.A02;
                    if (str8 != null) {
                        MontageUser montageUser = new MontageUser(userKeyA0a, str8, 0L);
                        AbstractC272018e.A05(82884);
                        C6HV c6hv = C6HV.A0g;
                        C24750yX.A0G(str7, 3);
                        MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
                        builder.A0D = C6HY.A06;
                        builder.A04(C17700kr.A00);
                        builder.A0A = C6HZ.A05;
                        builder.A0E = c6hv;
                        builder.A0Z = true;
                        builder.A0G = mediaResourceA0p;
                        builder.A0Y = true;
                        builder.A0c = true;
                        builder.A0C = new MentionReshareModel(montageUser, str7);
                        MontageComposerFragmentParams montageComposerFragmentParamsA00 = builder.A00();
                        AbstractC272018e.A05(81958);
                        if (mentionXMACTAFragment.A00 == null) {
                            C18N.A1A();
                        } else {
                            AbstractC10200Or.A04(MontageComposerActivity.A1A(mentionXMACTAFragment.requireContext(), montageComposerFragmentParamsA00, NavigationTrigger.A03(AbstractC93724aA.A00(181))), mentionXMACTAFragment, 0);
                            C273418w.A0C(((C26927Clq) C273418w.A0D(mentionXMACTAFragment.A01)).A00).markerEnd(481239365, (short) 2);
                        }
                    } else {
                        C2N6.A07(str8, "userName");
                    }
                    throw C0RU.createAndThrow();
                }
                MentionXMACTAFragment mentionXMACTAFragment2 = (MentionXMACTAFragment) this.A00;
                C273418w.A0C(((C26927Clq) C273418w.A0D(mentionXMACTAFragment2.A01)).A00).markerEnd(481239365, (short) 3);
                View view = mentionXMACTAFragment2.mView;
                if (view != null) {
                    view.postDelayed(new RunnableC28613Ddo(mentionXMACTAFragment2), 500L);
                }
                return C0Es.A00;
            case 20:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            default:
                ((C95214d3) this.A00).A0E(this.A01);
                return C0Es.A00;
            case 21:
                ((C1079354x) this.A00).A02(EnumC32521FNx.IMPRESSION, this.A01, "sticker", AbstractC22356AkH.A0v(obj));
                return C0Es.A00;
            case 22:
                function1 = ((C24948Bo1) this.A00).A01;
                kmj = this.A01;
                function1.invoke(kmj);
                return C0Es.A00;
            case 23:
                function1 = ((C196069Mb) this.A00).A00;
                kmj = this.A01;
                function1.invoke(kmj);
                return C0Es.A00;
            case 24:
            case 25:
                Context context2 = (Context) this.A00;
                String str9 = this.A01;
                C06I c06iA0q = AbstractC22359AkK.A0q();
                Intent intentA08 = AnonymousClass001.A08("android.intent.action.VIEW");
                intentA08.setData(C0C4.A04(str9));
                c06iA0q.A02().A0B(context2, intentA08);
                return C0Es.A00;
            case 26:
                Context context3 = (Context) this.A00;
                String str10 = this.A01;
                ?? A0Q = C24750yX.A0Q(0, context3, str10);
                HXU.A00(context3);
                C49946O5f c49946O5fA0M = AbstractC165627oS.A0M();
                HashMap mapA0w = AnonymousClass001.A0w();
                HashMap mapA0w2 = AnonymousClass001.A0w();
                HashMap mapA0w3 = AnonymousClass001.A0w();
                BitSet bitSetA1D = AbstractC93734aB.A1D(A0Q == true ? 1 : 0);
                mapA0w.put("game_id", str10);
                bitSetA1D.set(0);
                if (bitSetA1D.nextClearBit(0) < A0Q) {
                    throw AnonymousClass001.A0P("Missing Required Props");
                }
                HashMap mapA01 = C3K5.A01(mapA0w);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                HashMap mapA0w4 = AnonymousClass001.A0w();
                mapA0w4.putAll(mapA0w3);
                L7Y.A02(context3, c49946O5fA0M, "com.bloks.www.gaming.selected_game.privacy.settings.controller", arrayListA0t, mapA0w4, mapA0w2, mapA01);
                return C0Es.A00;
            case 27:
                C189608wU c189608wUA0T = AbstractC165617oR.A0T(obj);
                C30013E5c c30013E5c = new C072509z() { // from class: X.E5c
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj2) {
                        return ((CallModel) obj2).remoteParticipants;
                    }
                };
                Object obj2 = this.A00;
                String str11 = this.A01;
                E43 e432 = new E43(str11, obj2, 2);
                C02M.A05("SubscriptionInitializerV3.selectProperty", 340577134);
                try {
                    C28343DVm c28343DVm = new C28343DVm(e432, 20);
                    c06a = c189608wUA0T.A03;
                    c06aA08 = AbstractC22361AkM.A08(c189608wUA0T, c30013E5c, c28343DVm, (List) AbstractC165637oT.A0u(CallModel.class, c06a));
                    C02M.A00(-1468849867);
                    c30014E5d = new C072509z() { // from class: X.E5d
                        @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                        public Object get(Object obj3) {
                            return ((CallModel) obj3).selfParticipant;
                        }
                    };
                    e43 = new E43(str11, obj2, 3);
                    C02M.A05("SubscriptionInitializerV3.selectProperty", 345016423);
                } catch (Throwable th) {
                    th = th;
                    i = 749769821;
                }
                try {
                    AbstractC165637oT.A1Q(AbstractC165637oT.A0u(CallModel.class, c06a), c30014E5d, new C28343DVm(e43, 21), c06aA08);
                    C02M.A00(281063705);
                    return C0Es.A00;
                } catch (Throwable th2) {
                    th = th2;
                    i = 35511166;
                    C02M.A00(i);
                    throw th;
                }
            case 28:
                int iA01 = AnonymousClass001.A01(obj);
                C186958qt c186958qt = (C186958qt) this.A00;
                C186958qt.A00(c186958qt).markerAnnotate(16260658, iA01, "failure_reason", this.A01);
                C186958qt.A00(c186958qt).markerEnd(16260658, iA01, (short) 3);
                return C0Es.A00;
            case 29:
                int iA012 = AnonymousClass001.A01(obj);
                C186958qt c186958qt2 = (C186958qt) this.A00;
                if (!c186958qt2.A0G) {
                    C186958qt.A00(c186958qt2).markerPoint(16260658, iA012, "on_engine_init_start");
                    C186958qt.A00(c186958qt2).markerAnnotate(16260658, iA012, "engine_init_status", this.A01);
                    c186958qt2.A0G = true;
                }
                return C0Es.A00;
            case 30:
                return AbstractC22353AkE.A0q(C24750yX.areEqual(this.A01, ((C30246EEu) obj).A08((C35405GrV) this.A00)));
            case 31:
                VideoCallState videoCallState = (VideoCallState) obj;
                C24750yX.A0G(videoCallState, 0);
                C51307Oq5 c51307Oq5NewBuilder = VideoActions$UpdateVideoState.newBuilder();
                String str12 = this.A01;
                c51307Oq5NewBuilder.A02();
                VideoActions$UpdateVideoState videoActions$UpdateVideoState = (VideoActions$UpdateVideoState) c51307Oq5NewBuilder.A00;
                str12.getClass();
                videoActions$UpdateVideoState.arbitraryCallId_ = str12;
                c51307Oq5NewBuilder.A02();
                ((VideoActions$UpdateVideoState) c51307Oq5NewBuilder.A00).state_ = videoCallState;
                ((WarpMessengerCallEngine) this.A00).dispatchBlocking(AbstractC51321OqX.A00.A01(c51307Oq5NewBuilder.A01()));
                return C0Es.A00;
            case 32:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable == null || (ecs = (ECS) mailboxNullable.value) == null) {
                    RuntimeException runtimeExceptionA0T = AnonymousClass001.A0T("Unexpected result");
                    FJ2 fj2 = new FJ2();
                    fj2.setException(runtimeExceptionA0T);
                    return fj2;
                }
                if (C18N.A04(ecs) == 0) {
                    RuntimeException runtimeExceptionA0T2 = AnonymousClass001.A0T("No message send error after media upload failure");
                    FJ2 fj22 = new FJ2();
                    fj22.setException(runtimeExceptionA0T2);
                    return fj22;
                }
                C272118f.A01(65752);
                long j2 = ecs.mResultSet.getLong(0, 2);
                Postmailbox postmailbox = (Postmailbox) this.A00;
                C5Y4 c5y4 = (C5Y4) AbstractC29061Hl.A06(postmailbox.mAppContext.fbUserSession, 81924);
                String str13 = this.A01;
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long lValueOf2 = Long.valueOf(j2);
                Long lA0c2 = C18O.A0c(((FbUserSessionImpl) postmailbox.mAppContext.fbUserSession).A02);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c5y4, 0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C59067Thg(mailboxFutureImplA04, c5y4, lValueOf2, lA0c2, str13, str13, str13, jCurrentTimeMillis), false);
                return new C2C3(mailboxFutureImplA04);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                InterfaceC50432OSl interfaceC50432OSl = (InterfaceC50432OSl) obj;
                C24750yX.A0G(interfaceC50432OSl, 0);
                interfaceC50432OSl.Bxn((NEj) this.A00, this.A01);
                return C0Es.A00;
            case 34:
                C2H4 c2h4 = (C2H4) obj;
                C24750yX.A0G(c2h4, 0);
                C25028BpJ c25028BpJ = (C25028BpJ) this.A00;
                String str14 = this.A01;
                C29T c29t = C29T.A0A;
                C29V c29v = C29V.A08;
                MigColorScheme migColorScheme2 = c25028BpJ.A01;
                C29W c29w = C29W.A02;
                C29Y c29y = C29X.A02;
                c2h4.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC120875mq.A00(C61682qx.A00(null, C0RG.A0I, 0, AbstractC22359AkK.A06()), 0.0f), c29w, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme2, null, str14, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) obj;
                C24750yX.A0G(interfaceC186928qq, 0);
                MetaAiVoiceStateApi metaAiVoiceStateApi = (MetaAiVoiceStateApi) InterfaceC186928qq.A00(MetaAiVoiceStateApi.CONVERTER, interfaceC186928qq);
                if (metaAiVoiceStateApi != null) {
                    metaAiVoiceStateApi.sendMessage(this.A01, (ChatHistory) this.A00);
                }
                return C0Es.A00;
            case 36:
                function1 = ((C24566Bhr) this.A00).A03;
                kmj = this.A01;
                function1.invoke(kmj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C47907MqH c47907MqH = (C47907MqH) this.A00;
                zza zzaVar = ((O3K) ((InterfaceC50851OfN) ((AbstractC46769MPb) obj).A00)).A01;
                String str15 = zzaVar == null ? null : zzaVar.A00;
                C24750yX.A0C(str15);
                String str16 = this.A01;
                C24750yX.A0F(str16);
                C24750yX.A0G(str16, 1);
                C36443HSz c36443HSz = new C36443HSz();
                c36443HSz.A02("SUCCESS");
                c36443HSz.A04(str16, 1);
                c36443HSz.A04(str15, 2);
                AbstractC36680HbT.A00(c47907MqH.A00, c36443HSz.A01(), c47907MqH.A01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                AbstractC165617oR.A0b(obj).C9j(this.A01, (JSONObject) this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                BTM btm = (BTM) obj;
                if (btm == null || (list = (List) btm.A00) == null) {
                    A0t = C17700kr.A00;
                } else {
                    A0t = AnonymousClass001.A0t();
                    for (Object obj3 : list) {
                        String str17 = this.A01;
                        String str18 = ((C31728ErT) obj3).A01;
                        C18O.A1K(str17, 0, str18);
                        if (!(str18.length() > str17.length() ? false : AbstractC18130li.A0V(AbstractC93734aB.A18(str17, Math.max((r1 - r2) - 10, 0)), str18, false))) {
                            A0t.add(obj3);
                        }
                    }
                }
                CXV cxv = (CXV) this.A00;
                AbstractC167517se.A02(cxv.A03, new SuggestionQueryEvent(btm));
                String str19 = this.A01;
                cxv.A00.A01(str19, new C27259CrX(btm, str19, A0t));
                for (C27058Co9 c27058Co9 : cxv.A06) {
                    ArrayList arrayListA1R = AnonymousClass177.A1R(A0t);
                    Iterator it2 = A0t.iterator();
                    while (it2.hasNext()) {
                        arrayListA1R.add(((C31728ErT) it2.next()).A01);
                    }
                    C24750yX.A0G(str19, 0);
                    DAM dam = c27058Co9.A00;
                    if (str19.equals(EBO.A01(dam.A09)) && !arrayListA1R.isEmpty() && !dam.A05()) {
                        DAM.A02(dam);
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C79K c79k = (C79K) obj;
                C24750yX.A0G(c79k, 0);
                String str20 = this.A01;
                ImmutableList immutableList = (ImmutableList) this.A00;
                AbstractC22357AkI.A1P(immutableList);
                C79J c79jA07 = c79k.A07();
                c79jA07.A00 = str20;
                c79jA07.A01 = immutableList;
                C79K c79kA05 = c79jA07.A05();
                C24750yX.A0K(c79kA05, AbstractC93724aA.A00(1443));
                return c79kA05;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                J2V j2v = (J2V) obj;
                C24750yX.A0G(j2v, 0);
                MDCoreDeltaHandlingOrchestrator mDCoreDeltaHandlingOrchestrator = (MDCoreDeltaHandlingOrchestrator) this.A00;
                String str21 = this.A01;
                Integer num = j2v.A00;
                C24750yX.A0I(AbstractC36434HSp.A00(75), AbstractC10760Rg.A0x("didReceiveResnapshotRequest: ", str21, " result: ", num != null ? 1 - num.intValue() != 0 ? "SUCCESS" : "FAILURE" : StrictModeDI.empty));
                MDCoreDeltaHandlingOrchestrator.A02(EnumC39901Iwk.A06, mDCoreDeltaHandlingOrchestrator, C43504KgX.A00, true);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("didReceiveResnapshotRequest: ");
                sbA0k.append(this.A01);
                C24750yX.A0I(AbstractC36434HSp.A00(75), AnonymousClass001.A0Z(obj, " final failure: ", sbA0k));
                return C0Es.A00;
            case 44:
                InterfaceC60094U7o interfaceC60094U7o = (InterfaceC60094U7o) obj;
                C24750yX.A0G(interfaceC60094U7o, 0);
                THm.A00(interfaceC60094U7o, 0);
                interfaceC60094U7o.Cvk(T9h.A0b, Float.valueOf(1.0f));
                THm.A01(interfaceC60094U7o, this.A01);
                interfaceC60094U7o.Cvk(AbstractC58316T9g.A0A, new TGV(null, new C50368OOe(this.A00, 41)));
                return C0Es.A00;
            case 45:
                C41626Jkh c41626Jkh = (C41626Jkh) obj;
                C24750yX.A0G(c41626Jkh, 0);
                c41626Jkh.A03 = this.A01;
                c41626Jkh.A00 = (EnumC39807IvE) this.A00;
                return C0Es.A00;
            case 46:
                Bitmap bitmap = (Bitmap) obj;
                function1 = ((IQH) this.A00).A04;
                String strValueOf = String.valueOf(this.A01);
                if (bitmap != null) {
                    kmj = new KMJ(strValueOf, bitmap);
                    function1.invoke(kmj);
                }
                return C0Es.A00;
            case 47:
                function1 = ((C25088BqH) this.A00).A00;
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                function1 = ((C25088BqH) this.A00).A01;
                break;
            case 49:
                A00((Bitmap) obj);
                return C0Es.A00;
        }
    }
}
