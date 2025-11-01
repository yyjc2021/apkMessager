package p000X;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.attribution.ChatHeadsReplyFlowHandlerActivity;
import com.facebook.messaging.business.ads.inthreadwarning.plugins.reinstatedbanner.InThreadWarningReinstatedBanner;
import com.facebook.messaging.groups.create.dialog.CreateGroupWithoutBlockersDialog;
import com.facebook.messaging.groups.create.logging.CreateGroupAggregatedLatencyLogger;
import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.facebook.messaging.groups.create.model.GroupCreationParams;
import com.facebook.messaging.media.send.MediaMessageFactory;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBirthdayBucketPreview;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.montage.viewer.replystatus.MontageViewerReplyStatusView;
import com.facebook.messaging.msys.thread.fragment.MsysThreadViewActivity;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SingletonImmutableSet;
import com.google.gson.Gson;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EGA implements C4LW {

    /* renamed from: $t */
    public final int f1649$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public EGA(FbUserSession fbUserSession, JY4 jy4, Function0 function0, int i) {
        this.f1649$t = i;
        if (29 - i != 0) {
            this.A00 = jy4;
            this.A01 = fbUserSession;
            this.A02 = function0;
        } else {
            this.A02 = function0;
            this.A00 = jy4;
            this.A01 = fbUserSession;
        }
    }

    public static void A00(TreeJNI treeJNI, EGA ega) {
        C32763Fb9 c32763Fb9 = (C32763Fb9) ega.A00;
        boolean booleanValue = treeJNI.getBooleanValue(177515070);
        C1CP c1cp = new C1CP();
        AnonymousClass497 anonymousClass497 = c32763Fb9.A00;
        c1cp.A02(anonymousClass497.Awz());
        c1cp.A2D = booleanValue;
        anonymousClass497.Ctk(new User(c1cp));
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        DialogC37896Hzm dialogC37896Hzm;
        String message;
        ImmutableList immutableList;
        String str;
        String str2;
        Object obj;
        MontageViewerFragment montageViewerFragment;
        switch (this.f1649$t) {
            case 0:
                C24750yX.A0G(th, 0);
                InterfaceC36332HOh interfaceC36332HOh = (InterfaceC36332HOh) this.A00;
                EnumC266816d enumC266816d = EnumC266816d.A06;
                Collection collection = (Collection) this.A01;
                C36174HHn c36174HHn = new C36174HHn("Unable to get nonce from provider", th);
                AbstractC12100Xa.A0e(C24750yX.A07(enumC266816d), collection);
                interfaceC36332HOh.C4i(c36174HHn);
                break;
            case 2:
                C24750yX.A0G(th, 0);
                ChatHeadsReplyFlowHandlerActivity chatHeadsReplyFlowHandlerActivity = (ChatHeadsReplyFlowHandlerActivity) this.A00;
                DialogC37896Hzm dialogC37896Hzm2 = chatHeadsReplyFlowHandlerActivity.A02;
                if (dialogC37896Hzm2 != null && dialogC37896Hzm2.isShowing() && (dialogC37896Hzm = chatHeadsReplyFlowHandlerActivity.A02) != null) {
                    dialogC37896Hzm.dismiss();
                }
                C273418w.A06(chatHeadsReplyFlowHandlerActivity.A08).softReport("ChatHeadsReplyFlowHandlerActivity", th);
                C23061AwO c23061AwOA04 = chatHeadsReplyFlowHandlerActivity.A0A.A04(chatHeadsReplyFlowHandlerActivity);
                c23061AwOA04.A0M(2132022507);
                c23061AwOA04.A05(2132022505);
                c23061AwOA04.A0D(new GUR(this.A02, chatHeadsReplyFlowHandlerActivity, 0), 2132022506);
                c23061AwOA04.A0K(false);
                c23061AwOA04.A03();
                break;
            case 3:
                C24750yX.A0G(th, 0);
                InThreadWarningReinstatedBanner inThreadWarningReinstatedBanner = (InThreadWarningReinstatedBanner) this.A02;
                C0M4 c0m4 = inThreadWarningReinstatedBanner.A03.A00;
                GDD gdd = (GDD) c0m4.get();
                ThreadKey threadKey = (ThreadKey) this.A01;
                long j = threadKey.A02;
                String str3 = inThreadWarningReinstatedBanner.A04;
                gdd.A02("failure", "reinstated", "report_update_ad_context_status", str3, j);
                GDD gdd2 = (GDD) c0m4.get();
                long jA0w = threadKey.A0w();
                String strA0Y = AnonymousClass001.A0Y(th);
                C24750yX.A0C(strA0Y);
                Throwable cause = th.getCause();
                if (cause == null || (message = cause.getMessage()) == null) {
                    message = "Unknown cause";
                }
                Object obj2 = Throwables.jla;
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                String string = stringWriter.toString();
                if (string == null) {
                    string = "";
                }
                gdd2.A01("reinstated", jA0w, strA0Y, message, string, str3);
                break;
            case 4:
                C18960nH.A0I("friends_tab", "Unable to complete resolveOneToOneThreadKeyAsync(...)", th);
                break;
            case 5:
                C24750yX.A0G(th, 0);
                ((AbstractC62992t9) this.A02).set(this.A00);
                C18960nH.A0R("ThreadCutoverHelper", th, AnonymousClass001.A0Z(th, "Callback for msysAdvancedCryptoLookupService.getThreadsForParticipantsAsync() failed : ", AnonymousClass001.A0k()));
                break;
            case 6:
                EVq eVq = (EVq) this.A00;
                C34820Gfu.A01(this.A02);
                if ((th instanceof FQG) && (immutableList = ((FQG) th).cannotMessageUsers) != null && !immutableList.isEmpty()) {
                    CreateGroupWithoutBlockersDialog.A06(eVq.getChildFragmentManager(), new Gl3(this), immutableList);
                    break;
                } else {
                    eVq.A09.A03(ServiceException.A00(th));
                    break;
                }
            case 7:
                C18960nH.A0G("ReportMessageToGroupAdminMutator", "Report message to fb group admin mutation fail.");
                AbstractC165607oQ.A1D((Context) this.A00, 2132022488, 1);
                AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) this.A02;
                abstractC63092tJ.A0Y((short) 3, AbstractC63092tJ.A04(abstractC63092tJ).currentMonotonicTimestamp());
                break;
            case 8:
                F0r f0r = (F0r) this.A00;
                C34820Gfu c34820Gfu = f0r.A02;
                if (c34820Gfu != null) {
                    c34820Gfu.DDQ();
                }
                Context context = (Context) this.A01;
                String string2 = context.getString(2132025206);
                String string3 = context.getString(2132025205);
                C23061AwO c23061AwOA0Y = ECI.A0Y(context, f0r.A03);
                c23061AwOA0Y.A0P(string2);
                c23061AwOA0Y.A0J(string3);
                c23061AwOA0Y.A0A(null);
                c23061AwOA0Y.A04();
                AbstractC22355AkG.A17(c23061AwOA0Y);
                break;
            case 9:
                C24750yX.A0G(th, 0);
                MediaMessageFactory.A01((C5QV) this.A01, (MediaMessageFactory) this.A02, th);
                break;
            case 10:
                C18960nH.A0N("ProfileBadgeMessageRequestSummaryLoggerConditionalWorker", "Error with message request summary logger", th.getMessage());
                break;
            case 11:
                ((InterfaceC36296HMx) this.A01).CQj((C32670FUy) this.A02);
                break;
            case 13:
                C24750yX.A0G(th, 0);
                str = "GqlMontageViewerLoader";
                str2 = "Failed to load montage cards";
                C18960nH.A0H(str, str2, th);
                break;
            case 14:
                ((C2JG) this.A00).A03(null);
                break;
            case 15:
                obj = this.A00;
                montageViewerFragment = (MontageViewerFragment) obj;
                ECG.A0X(montageViewerFragment).A0F();
                ECH.A1T(ECF.A10(montageViewerFragment.A1Q), 2132034523);
                break;
            case 16:
                MontageViewerFragment.A0Z((MontageViewerFragment) this.A00, (UserKey) this.A02);
                break;
            case 17:
                ((HN5) this.A01).CQk((FV1) this.A02);
                break;
            case 18:
                obj = ((EHS) this.A00).A00;
                montageViewerFragment = (MontageViewerFragment) obj;
                ECG.A0X(montageViewerFragment).A0F();
                ECH.A1T(ECF.A10(montageViewerFragment.A1Q), 2132034523);
                break;
            case 19:
                montageViewerFragment = ((C35200Gml) this.A00).A02;
                ECG.A0X(montageViewerFragment).A0F();
                ECH.A1T(ECF.A10(montageViewerFragment.A1Q), 2132034523);
                break;
            case 20:
                C24750yX.A0G(th, 0);
                str = "MontageCardConverter";
                str2 = "Error querying feedback overlay for self montage buckket";
                C18960nH.A0H(str, str2, th);
                break;
            case 21:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("MsysThreadViewActivity", "Exiting MTV activity with invalid threadKey.", th);
                ((MsysThreadViewActivity) this.A02).handleNoMoreContentViews.CHg();
                break;
            case 24:
                EFR efr = (EFR) this.A02;
                efr.A09.BzG(EMV.A03, efr, (G65) this.A01, this.A00);
                break;
            case 25:
                C18960nH.A0F("ThreadsFetcher", AnonymousClass001.A0Z(th, "resolve thread key error:", ECI.A13(th)));
                C273418w.A06(((C35467Gso) this.A02).A03).DBI("ThreadsFetcher", AnonymousClass001.A0Z(th, "resolve thread key error:", AnonymousClass001.A0k()));
                ECH.A1W(this.A00);
                break;
            case 26:
                ((GSJ) this.A02).A06(th.getMessage());
                break;
            case 27:
                ((AbstractC62992t9) this.A02).setException(ServiceException.A00(th));
                break;
            case 28:
                ((AbstractC62992t9) this.A02).setException(th);
                break;
            case 29:
            case 30:
                AbstractC22352AkD.A1R(this.A02);
                break;
            case 31:
                ((GBK) this.A02).A07 = false;
                KIL kil = (KIL) this.A01;
                kil.BiQ("failed_request");
                kil.BiQ("delete_config_fail");
                AbstractC165617oR.A1Z((Function1) this.A00, false);
                break;
            case 32:
                ((GBK) this.A02).A07 = false;
                KIL kil2 = (KIL) this.A01;
                kil2.BiQ("failed_request");
                kil2.ARE("start_config_fail");
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:696:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:697:0x0514  */
    /* JADX WARN: Type inference failed for: r0v47, types: [X.HNV] */
    /* JADX WARN: Type inference failed for: r2v96, types: [com.google.common.collect.ImmutableList$Builder] */
    /* JADX WARN: Type inference failed for: r4v50, types: [java.util.AbstractMap, java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r4v9, types: [X.2R7] */
    /* JADX WARN: Type inference failed for: r6v5, types: [X.FgT] */
    /* JADX WARN: Type inference failed for: r7v5, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws NumberFormatException {
        HT4 ht4;
        HT4 ht4A0F;
        HT4 ht4A0D;
        HT4 ht42;
        TreeJNI treeJNIA0L;
        DialogC37896Hzm dialogC37896Hzm;
        AbstractC62992t9 abstractC62992t9;
        Object obj2;
        C32670FUy c32670FUy;
        MontageViewerFragment montageViewerFragment;
        MontageViewerReplyStatusView montageViewerReplyStatusViewA0X;
        Object obj3;
        Object obj4;
        Executor executorA14;
        Runnable hcd;
        User user;
        ?? A0t;
        HT4 ht4A0J;
        HT4 ht43;
        HT4 ht4A0J2;
        Integer num;
        HT4 ht4A0J3;
        TreeJNI treeJNIA0V;
        HT4 ht44;
        HT4 ht4A0P;
        HT4 ht45;
        HT4 ht4A0P2;
        String strA0t;
        String string;
        Object obj5;
        Object obj6;
        HT4 ht46;
        HT4 ht4A0J4;
        HT4 ht4A0G;
        HT4 ht4A0N;
        C31654EqH c31654EqH;
        String strA0m;
        HT4 ht47;
        HT4 ht48;
        HT4 ht4A0J5;
        HT4 ht49;
        HT4 ht4A0N2;
        C31654EqH c31654EqH2;
        C30353EJl c30353EJl;
        C30355EJn c30355EJnA0w;
        HT4 ht4A0K;
        HT4 ht4A0K2;
        int intValue;
        HT4 ht4A0J6;
        HT4 ht4A0O;
        HT4 ht4A0J7;
        TreeJNI treeJNIA0V2;
        HT4 ht410;
        HT4 ht4A0J8;
        HT4 ht4A0J9;
        Object obj7;
        HT4 ht4A0J10;
        switch (this.f1649$t) {
            case 0:
                String str = (String) obj;
                GKK gkk = (GKK) this.A02;
                InterfaceC36332HOh interfaceC36332HOh = (InterfaceC36332HOh) this.A00;
                if (str != null) {
                    GKK.A00(interfaceC36332HOh, gkk, str, (List) this.A01);
                    return;
                }
                EnumC266816d enumC266816d = EnumC266816d.A0A;
                Collection collection = (Collection) this.A01;
                C36174HHn c36174HHn = new C36174HHn("Nonce provider returned a null nonce");
                AbstractC12100Xa.A0e(C24750yX.A07(enumC266816d), collection);
                interfaceC36332HOh.C4i(c36174HHn);
                return;
            case 1:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                String strValueOf = String.valueOf((abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0F = AbstractC165607oQ.A0F(ht4, C30674Ea9.class, 648536304)) == null || (ht4A0D = ECH.A0D(ht4A0F, C30673Ea8.class, -1403430240)) == null || (ht42 = (HT4) ht4A0D.A0N(C30672Ea7.class, 1271495368)) == null || (treeJNIA0L = ht42.A0L(-1886119443, C30671Ea6.class, -2047635898)) == null) ? null : AbstractC22355AkG.A0n(treeJNIA0L, -944669532));
                ((C2JG) this.A00).A05(new C22373AkZ(strValueOf, 5));
                ((C2JG) this.A01).A05(new C22481AmL(strValueOf, this.A02, 3));
                return;
            case 2:
                List list = (List) obj;
                if (list == null || list.size() != 1) {
                    throw AbstractC93744aC.A0V();
                }
                Intent intent = (Intent) this.A01;
                if (intent == null) {
                    throw AnonymousClass001.A0O();
                }
                intent.setDataAndType(((MediaResource) C18N.A0p(list)).A0G, intent.getType());
                intent.putExtra("IS_URI_COPIED", true);
                Intent intent2 = (Intent) this.A02;
                intent2.putExtra("com.facebook.orca.chatheads.EXTRA_REPLY_INTENT", intent);
                ChatHeadsReplyFlowHandlerActivity chatHeadsReplyFlowHandlerActivity = (ChatHeadsReplyFlowHandlerActivity) this.A00;
                DialogC37896Hzm dialogC37896Hzm2 = chatHeadsReplyFlowHandlerActivity.A02;
                if (dialogC37896Hzm2 != null && dialogC37896Hzm2.isShowing() && (dialogC37896Hzm = chatHeadsReplyFlowHandlerActivity.A02) != null) {
                    dialogC37896Hzm.dismiss();
                }
                ChatHeadsReplyFlowHandlerActivity.A01(intent2, chatHeadsReplyFlowHandlerActivity);
                return;
            case 3:
                InThreadWarningReinstatedBanner inThreadWarningReinstatedBanner = (InThreadWarningReinstatedBanner) this.A02;
                GDD gdd = (GDD) C273418w.A0D(inThreadWarningReinstatedBanner.A03);
                ThreadKey threadKey = (ThreadKey) this.A01;
                gdd.A02("success", "reinstated", "report_update_ad_context_status", inThreadWarningReinstatedBanner.A04, threadKey.A02);
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                String strA0g = C18O.A0g(threadKey);
                C06T c06tA02 = anonymousClass067.A02();
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, strA0g, "thread_id");
                GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "queryParams");
                C1E6.A0D(new H8A(1), C1O9.A02((FbUserSession) this.A00).A06(C84793wt.A00(C18O.A0F(graphQlQueryParamSetA0E, new C84783ws(C30930EeJ.class, null, "FBMMessageQuery", null, "fbandroid", null, -1672118037, 0, 125304022L, 125304022L, false, true)).A0N)));
                return;
            case 4:
                final ThreadKey threadKey2 = (ThreadKey) obj;
                if (threadKey2 != null) {
                    C1CI c1ciA0M = ECF.A0M(((EDp) this.A00).A00.A0e);
                    final User user2 = (User) this.A02;
                    final EJ2 ej2 = (EJ2) this.A01;
                    c1ciA0M.A06(new Runnable() { // from class: X.HEU
                        public static final String __redex_internal_original_name = "FriendsTabFragment$6$1$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() throws NumberFormatException {
                            EGA ega = this;
                            ThreadKey threadKey3 = threadKey2;
                            User user3 = user2;
                            EDp.A00((EDp) ega.A00, ej2, threadKey3, user3);
                        }
                    });
                    return;
                }
                return;
            case 5:
                ThreadSummary threadSummary = (ThreadSummary) obj;
                abstractC62992t9 = (AbstractC62992t9) this.A02;
                obj2 = threadSummary != null ? threadSummary.A0i : this.A00;
                abstractC62992t9.set(obj2);
                return;
            case 6:
                ThreadSummary threadSummary2 = (ThreadSummary) obj;
                EVq eVq = (EVq) this.A00;
                ((C34820Gfu) this.A02).DDQ();
                if (eVq.mFragmentManager != null) {
                    eVq.A06.close();
                }
                C33919Fy8 c33919Fy8 = eVq.A0I;
                if (c33919Fy8 == null || threadSummary2 == null) {
                    GDZ gdz = eVq.A09;
                    EnumC28021Bz enumC28021Bz = Platform.stringIsNullOrEmpty(eVq.A0C.A09) ? null : EnumC28021Bz.A15;
                    ThreadKey threadKey3 = threadSummary2.A0i;
                    if (threadKey3 != null) {
                        gdz.A04.A05(threadKey3, null, enumC28021Bz, "group_create_redirect");
                    }
                } else {
                    c33919Fy8.A00.A1X(threadSummary2);
                }
                eVq.A06.onFinish();
                ThreadKey threadKey4 = threadSummary2.A0i;
                ?? r6 = eVq.A0B;
                ?? A06 = ECJ.A06(eVq, "messenger_group_create_success");
                GroupCreationParams groupCreationParams = eVq.A0D;
                ImmutableList.Builder builder = ImmutableList.builder();
                C4GG it = groupCreationParams.A07.iterator();
                while (it.hasNext()) {
                    builder.add((Object) ECG.A14(it));
                }
                ImmutableList immutableListBuild = builder.build();
                C24750yX.A0G(immutableListBuild, 0);
                C77173i9 c77173i9A0i = ECG.A0i();
                Iterator it2 = immutableListBuild.iterator();
                while (it2.hasNext()) {
                    c77173i9A0i.A0i(AnonymousClass001.A0h(it2));
                }
                A06.A0C("recipient_count", immutableListBuild.size());
                A06.A09(c77173i9A0i, "recipient_ids");
                A06.A0E("name", eVq.A0D.A0A);
                A06.A0G("has_photo", eVq.A0D.A06 != null);
                A06.A0E("thread_key", threadKey4 != null ? threadKey4.A0z() : null);
                long j = ((CreateCustomizableGroupParams) this.A01).A00;
                A06.A0D("offline_threading_id", j);
                r6.A00(A06);
                CreateGroupAggregatedLatencyLogger createGroupAggregatedLatencyLogger = (CreateGroupAggregatedLatencyLogger) eVq.A0T.get();
                FbUserSession fbUserSession = eVq.A05;
                AnonymousClass066.A00(fbUserSession);
                C24750yX.A0G(fbUserSession, 0);
                AbstractC34250GEt.A01(createGroupAggregatedLatencyLogger.A03, FL8.A09, j);
                return;
            case 7:
                AbstractC165607oQ.A1D((Context) this.A00, 2132031641, 1);
                AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) this.A02;
                abstractC63092tJ.A0Y((short) 2, AbstractC63092tJ.A04(abstractC63092tJ).currentMonotonicTimestamp());
                return;
            case 8:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                F0r f0r = (F0r) this.A00;
                C34820Gfu c34820Gfu = f0r.A02;
                if (c34820Gfu != null) {
                    c34820Gfu.DDQ();
                }
                if (abstractC1519679d2 == null || (obj6 = abstractC1519679d2.A03) == null) {
                    strA0t = null;
                } else {
                    C31651EqE c31651EqE = (C31651EqE) obj6;
                    if (c31651EqE.A0w() != null && !TextUtils.isEmpty(c31651EqE.A0w().A0t(-817778335))) {
                        strA0t = c31651EqE.A0w().A0t(-817778335);
                    }
                }
                if (TextUtils.isEmpty(strA0t)) {
                    return;
                }
                if (abstractC1519679d2 == null || (obj5 = abstractC1519679d2.A03) == null) {
                    string = null;
                } else {
                    C31651EqE c31651EqE2 = (C31651EqE) obj5;
                    if (c31651EqE2.A0w() != null && !TextUtils.isEmpty(c31651EqE2.A0w().A0t(-481040315))) {
                        string = c31651EqE2.A0w().A0t(-481040315);
                    }
                }
                Context context = (Context) this.A01;
                if (TextUtils.isEmpty(string)) {
                    string = context.getString(2132025205);
                }
                C23061AwO c23061AwOA0Y = ECI.A0Y(context, f0r.A03);
                c23061AwOA0Y.A0P(strA0t);
                c23061AwOA0Y.A0J(string);
                c23061AwOA0Y.A0A(null);
                c23061AwOA0Y.A04();
                AbstractC22355AkG.A17(c23061AwOA0Y);
                return;
            case 9:
                return;
            case 10:
                Number number = (Number) obj;
                if (number != null) {
                    ((C34787GfJ) this.A00).A00.get();
                    ((C51K) this.A01).A00();
                    long j2 = ((C4C0) this.A02).A00.A00;
                    long jIntValue = number.intValue();
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "profile_badging_consistency_check");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("profile_badge_type", "message_requests");
                        c62112rgA0A.A6X("server_count", Long.valueOf(jIntValue));
                        c62112rgA0A.A6X("client_count", Long.valueOf(j2));
                        c62112rgA0A.Beo();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                ThreadSummary threadSummary3 = (ThreadSummary) obj;
                InterfaceC36296HMx interfaceC36296HMx = (InterfaceC36296HMx) this.A01;
                if (threadSummary3 == null) {
                    c32670FUy = (C32670FUy) this.A02;
                } else {
                    ThreadKey threadKey5 = threadSummary3.A0i;
                    c32670FUy = new C32670FUy();
                    c32670FUy.A00 = threadKey5;
                    c32670FUy.A01 = threadSummary3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                interfaceC36296HMx.CQj(c32670FUy);
                return;
            case 12:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                if (abstractC1519679d3 == null || (ht46 = (HT4) abstractC1519679d3.A03) == null) {
                    return;
                }
                ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht46, C31130EhY.class, -714675156, 1936817140);
                C32744Fah c32744Fah = (C32744Fah) this.A02;
                executorA14 = (Executor) this.A01;
                Function1 function1 = (Function1) this.A00;
                ?? Builder = ImmutableList.builder();
                Iterator it3 = immutableListA0x.iterator();
                while (it3.hasNext()) {
                    HT4 ht4A0N3 = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(it3), C31129EhX.class, -1904961188);
                    if (ht4A0N3 != null && (ht4A0J4 = C18N.A0J(ht4A0N3, C31128EhW.class, 1199063156, -582161395)) != null && (ht4A0G = AbstractC165607oQ.A0G(AbstractC22354AkF.A0q(ht4A0J4, C31127EhV.class, -1137922859), 0)) != null && (ht4A0N = AbstractC22353AkE.A0N(ht4A0G, C31126EhU.class, 2112766590)) != null && (c31654EqH = (C31654EqH) AbstractC165607oQ.A0H(ht4A0N, C31654EqH.class, 1460365900, -144565726)) != null) {
                        GSB gsb = AbstractC33525Fr4.A00;
                        FbUserSession fbUserSession2 = c32744Fah.A01;
                        ImmutableList immutableListA06 = gsb.A06(fbUserSession2, c31654EqH);
                        String strA0m2 = c31654EqH.A0m();
                        if (strA0m2 != null) {
                            long j3 = Long.parseLong(strA0m2);
                            HashSet hashSetA0x = AnonymousClass001.A0x();
                            ImmutableList.m410of();
                            MontageBucketInfo montageBucketInfo = new MontageBucketInfo(immutableListA06, ImmutableList.m410of(), C18P.A0s("seenByUserList", hashSetA0x, hashSetA0x), 1, j3, false);
                            Builder.add(montageBucketInfo);
                            C31162Ei4 c31162Ei4A0w = c31654EqH.A0w();
                            if (c31162Ei4A0w == null || (strA0m = c31162Ei4A0w.A0m()) == null) {
                                return;
                            }
                            boolean zA1b = ECG.A1b(strA0m, fbUserSession2);
                            MontageCard montageCardA05 = gsb.A05(fbUserSession2, c31654EqH);
                            C34210GCq c34210GCq = new C34210GCq();
                            c34210GCq.A01 = montageBucketInfo;
                            c34210GCq.A03 = C18N.A0a(strA0m);
                            c34210GCq.A00 = j3;
                            MontageBucketPreview montageBucketPreviewA01 = null;
                            if (montageCardA05 != null) {
                                C55052cz c55052cz = MontageBucketPreview.A0H;
                                C31162Ei4 c31162Ei4A0w2 = c31654EqH.A0w();
                                montageBucketPreviewA01 = c55052cz.A01(montageCardA05, c31162Ei4A0w2 != null ? c31162Ei4A0w2.A0t(-1473781449) : null, 0, montageCardA05.A0R && !zA1b, zA1b);
                            }
                            c34210GCq.A02 = montageBucketPreviewA01;
                            C32746Faj c32746FajA00 = c34210GCq.A00();
                            C64N c64n = (C64N) C1C7.A05(fbUserSession2, 100792);
                            c64n.A09(c32746FajA00);
                            c64n.A00 = C0RG.A01;
                        } else {
                            continue;
                        }
                    }
                }
                hcd = new HCD(Builder, function1);
                executorA14.execute(hcd);
                return;
            case 13:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) obj;
                if (abstractC1519679d4 == null || (ht47 = (HT4) abstractC1519679d4.A03) == null || (ht48 = (HT4) ht47.A0V(C31138Ehg.class, 1144654894)) == null || (ht4A0J5 = C18N.A0J(ht48, C31137Ehf.class, 1199063156, -1655451899)) == null || (ht49 = (HT4) C18N.A0p(AbstractC22354AkF.A0q(ht4A0J5, C31136Ehe.class, -225618556))) == null || (ht4A0N2 = AbstractC22353AkE.A0N(ht49, C31135Ehd.class, 1984977564)) == null || (c31654EqH2 = (C31654EqH) AbstractC165607oQ.A0H(ht4A0N2, C31654EqH.class, 1460365900, -144565726)) == null) {
                    return;
                }
                GSB gsb2 = AbstractC33525Fr4.A00;
                C32744Fah c32744Fah2 = (C32744Fah) this.A02;
                ImmutableList immutableListA062 = gsb2.A06(c32744Fah2.A01, c31654EqH2);
                List<MontageCard> listA17 = ECG.A17((Map) ((G86) C273418w.A0D(((G87) C273418w.A0D(c32744Fah2.A03)).A00)).A00.getValue());
                ?? A0w = AnonymousClass001.A0w();
                for (MontageCard montageCard : listA17) {
                    A0w.put(montageCard.A0G, montageCard);
                }
                C4GG c4ggA0e = C18N.A0e(immutableListA062);
                while (c4ggA0e.hasNext()) {
                    String str2 = ((MontageCard) c4ggA0e.next()).A0G;
                    if (A0w.containsKey(str2)) {
                        A0w.remove(str2);
                        G87 g87 = (G87) C273418w.A0D(c32744Fah2.A03);
                        C24750yX.A0C(str2);
                        g87.A00(str2);
                    }
                }
                ImmutableList.Builder builder2 = ImmutableList.builder();
                builder2.addAll(immutableListA062);
                builder2.addAll(A0w.values());
                executorA14 = (Executor) this.A01;
                hcd = new HCF(builder2, (Function1) this.A00);
                executorA14.execute(hcd);
                return;
            case 14:
                C2D2 c2d2 = (C2D2) obj;
                C24750yX.A0G(c2d2, 0);
                C2JG c2jg = (C2JG) this.A00;
                Context contextA00 = C41681s6.A00(((C479229a) this.A02).A06);
                MusicData musicData = (MusicData) this.A01;
                c2jg.A03(new C38275IEi(contextA00, c2d2, musicData.A0C, musicData.A0B, false, musicData.A0E, false));
                return;
            case 15:
                montageViewerFragment = (MontageViewerFragment) this.A00;
                if (C18N.A1X(C1CO.A05(ECF.A0K(montageViewerFragment)), 72341633110187361L)) {
                    obj4 = this.A01;
                    MontageViewerFragment.A0Y(montageViewerFragment, (UserKey) obj4);
                    return;
                } else {
                    montageViewerReplyStatusViewA0X = ECG.A0X(montageViewerFragment);
                    obj3 = this.A02;
                    user = (User) obj3;
                    montageViewerReplyStatusViewA0X.A0G(user, MontageViewerFragment.A21);
                    return;
                }
            case 16:
                final ThreadKey threadKey6 = (ThreadKey) obj;
                MontageViewerFragment montageViewerFragment2 = (MontageViewerFragment) this.A00;
                if (threadKey6 == null) {
                    MontageViewerFragment.A0Z(montageViewerFragment2, (UserKey) this.A02);
                    return;
                }
                executorA14 = C18N.A14(montageViewerFragment2.A1R);
                final C1289265n c1289265n = (C1289265n) this.A01;
                hcd = new Runnable() { // from class: X.HDx
                    public static final String __redex_internal_original_name = "MontageViewerFragment$18$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        EGA ega = this;
                        C1289265n c1289265n2 = c1289265n;
                        ThreadKey threadKey7 = threadKey6;
                        C30281EGj.A00((C30281EGj) ((MontageViewerFragment) ega.A00).A1O.get()).A01(EnumC30323EIe.A0q);
                        c1289265n2.A06(threadKey7, "stories");
                    }
                };
                executorA14.execute(hcd);
                return;
            case 17:
                ThreadSummary threadSummary4 = (ThreadSummary) obj;
                MontageViewerFragment montageViewerFragment3 = (MontageViewerFragment) this.A00;
                if (threadSummary4 == null) {
                    FV1 fv1 = (FV1) this.A02;
                    montageViewerFragment3.A0D = fv1.A01;
                    ((HN5) this.A01).CQk(fv1);
                    return;
                }
                montageViewerFragment3.A0D = threadSummary4;
                HN5 hn5 = (HN5) this.A01;
                ThreadKey threadKey7 = threadSummary4.A0i;
                FV1 fv12 = new FV1();
                fv12.A00 = threadKey7;
                fv12.A01 = threadSummary4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                hn5.CQk(fv12);
                return;
            case 18:
                montageViewerFragment = (MontageViewerFragment) ((EHS) this.A00).A00;
                if (!C18N.A1X(C1CO.A05(ECF.A0K(montageViewerFragment)), 72341633110187361L)) {
                    montageViewerReplyStatusViewA0X = ECG.A0X(montageViewerFragment);
                    obj3 = this.A01;
                    user = (User) obj3;
                    montageViewerReplyStatusViewA0X.A0G(user, MontageViewerFragment.A21);
                    return;
                }
                obj4 = this.A02;
                MontageViewerFragment.A0Y(montageViewerFragment, (UserKey) obj4);
                return;
            case 19:
                montageViewerFragment = ((C35200Gml) this.A00).A02;
                if (!C18N.A1X(C1CO.A05(ECF.A0K(montageViewerFragment)), 72341633110187361L)) {
                    montageViewerReplyStatusViewA0X = ECG.A0X(montageViewerFragment);
                    user = ((MontageBirthdayBucketPreview) this.A01).A00;
                    montageViewerReplyStatusViewA0X.A0G(user, MontageViewerFragment.A21);
                    return;
                }
                obj4 = this.A02;
                MontageViewerFragment.A0Y(montageViewerFragment, (UserKey) obj4);
                return;
            case 20:
                AbstractC1519679d abstractC1519679d5 = (AbstractC1519679d) obj;
                if (abstractC1519679d5 == null || (c30353EJl = (C30353EJl) abstractC1519679d5.A03) == null || (c30355EJnA0w = c30353EJl.A0w()) == null || (ht4A0K = AbstractC165647oU.A0K(c30355EJnA0w, C58462jc.class, -80658447, -608186141)) == null) {
                    return;
                }
                FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                MontageCard montageCardA00 = AbstractC30354EJm.A00((MontageCard) this.A01, AbstractC30356EJo.A0C(AbstractC165607oQ.A0x(ht4A0K, C30361EJt.class, 2050018379, -715080091)), C18N.A0g());
                C30355EJn c30355EJnA0w2 = c30353EJl.A0w();
                if (c30355EJnA0w2 != null && (ht4A0K2 = AbstractC165647oU.A0K(c30355EJnA0w2, C58462jc.class, -678271974, -942313021)) != null) {
                    C58462jc c58462jcA0K = C18N.A0K(ht4A0K2, -1443070655, 1986364547);
                    if (c58462jcA0K != null && (intValue = c58462jcA0K.getIntValue(1735384884)) > 0) {
                        Preconditions.checkNotNull(montageCardA00);
                        C56582g3 c56582g3 = new C56582g3(montageCardA00);
                        c56582g3.A00 = intValue;
                        montageCardA00 = c56582g3.A00();
                    }
                    C273418w.A0G(((EH3) this.A02).A01);
                    ImmutableList immutableListA00 = EJW.A00(c58462jcA0K);
                    if (immutableListA00 != null && !immutableListA00.isEmpty()) {
                        C56582g3 c56582g32 = new C56582g3(montageCardA00);
                        c56582g32.A0E = ImmutableList.copyOf((Collection) immutableListA00);
                        montageCardA00 = c56582g32.A00();
                    }
                }
                EH3 eh3 = (EH3) this.A02;
                eh3.A02.A0A(montageCardA00, ((C868442g) C273418w.A0D(eh3.A00)).A00(fbUserSession3).A04, true);
                return;
            case 21:
                long jA07 = AnonymousClass001.A07(obj);
                if (jA07 == -1) {
                    onFailure(ECF.A1I("Failed to find threadPk."));
                    return;
                }
                MsysThreadViewActivity msysThreadViewActivity = (MsysThreadViewActivity) this.A02;
                ThreadKey threadKey8 = (ThreadKey) this.A01;
                msysThreadViewActivity.threadKey = threadKey8.A1A() ? ThreadKey.A01(jA07) : ThreadKey.A02(jA07);
                MsysThreadViewActivity.A1A((Intent) this.A00, threadKey8, msysThreadViewActivity);
                return;
            case 22:
                HT4 ht411 = (HT4) obj;
                G0I g0i = (G0I) this.A01;
                String strA0n = null;
                if (ht411 != null) {
                    HT4 ht4A0J11 = C18N.A0J(ht411, C31271Ejr.class, -1096463820, -142222902);
                    String strA0l = ht4A0J11 != null ? ht4A0J11.A0l() : null;
                    HT4 ht4A0J12 = C18N.A0J(ht411, C31271Ejr.class, -1096463820, -142222902);
                    if (ht4A0J12 != null && (ht4A0O = ECF.A0O(ht4A0J12, C31268Ejo.class, -672920215)) != null) {
                        strA0n = ht4A0O.A0n();
                    }
                    if (strA0l != null && strA0n != null) {
                        C32708FZn c32708FZn = (C32708FZn) this.A02;
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        HT4 ht4A0J13 = C18N.A0J(ht411, C31271Ejr.class, -1096463820, -142222902);
                        if (ht4A0J13 == null || (ht4A0J6 = C18N.A0J(ht4A0J13, C31270Ejq.class, -47747331, -312227633)) == null) {
                            C273418w.A06(c32708FZn.A01).DBI("CreateRoomAssociatedChannelHelper", "Create chat build whitelisted user ids return invalid data.");
                        } else {
                            ImmutableList immutableListA0p = AbstractC22353AkE.A0p(ht4A0J6, C31269Ejp.class, -2062337299);
                            int size = immutableListA0p.size();
                            for (int i = 0; i < size; i++) {
                                String strA0m3 = AbstractC165607oQ.A0G(immutableListA0p, i).A0m();
                                if (strA0m3 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                builderA0x.add((Object) strA0m3);
                            }
                        }
                        ImmutableList immutableListA01 = C1C4.A01(builderA0x);
                        FX4 fx4 = g0i.A01;
                        if (fx4.A02 != null) {
                            ImmutableList immutableListCopyOf = ImmutableList.copyOf(new C54702cC(new C28511Dc1(((FbUserSessionImpl) g0i.A00).A00, 0), immutableListA01));
                            C33761FvH c33761FvH = fx4.A02;
                            C24750yX.A0F(c33761FvH);
                            EVq eVq2 = c33761FvH.A00;
                            C30601EVp c30601EVp = eVq2.A0H;
                            if (c30601EVp != null) {
                                c30601EVp.A0L = immutableListCopyOf;
                                c30601EVp.A0J.DCN(C30601EVp.A03(c30601EVp));
                            } else {
                                EVk eVk = eVq2.A07;
                                if (eVk != null) {
                                    HRN hrn = eVk.A09;
                                    Preconditions.checkNotNull(hrn);
                                    C24750yX.A0G(immutableListCopyOf, 0);
                                    ((C35130Gl5) hrn).A01 = immutableListCopyOf;
                                    EVk eVk2 = eVq2.A07;
                                    EVk.A02(eVk2);
                                    HRN hrn2 = eVk2.A09;
                                    Preconditions.checkNotNull(hrn2);
                                    AnonymousClass066.A00(eVk2.A00);
                                    C36051h5 c36051h5 = ((C35130Gl5) hrn2).A00;
                                    if (c36051h5 != null) {
                                        c36051h5.AEA();
                                    }
                                    HRN hrn3 = eVk2.A09;
                                    AnonymousClass066.A00(eVk2.A00);
                                    C36051h5 c36051h52 = ((C35130Gl5) hrn3).A00;
                                    if (c36051h52 != null) {
                                        c36051h52.A0A();
                                    }
                                }
                            }
                            C24750yX.A0F(fx4.A02);
                            return;
                        }
                        return;
                    }
                }
                C273418w.A06(((C32708FZn) this.A02).A01).DBI("CreateRoomAssociatedChannelHelper", "Create chat associated fb group return invalid data from server.");
                return;
            case 23:
                AbstractC1519679d abstractC1519679d6 = (AbstractC1519679d) obj;
                ImmutableList immutableListA0x2 = (abstractC1519679d6 == null || (ht43 = (HT4) abstractC1519679d6.A03) == null || (ht4A0J2 = C18N.A0J(ht43, C31363ElO.class, -1448857981, 547235609)) == null) ? null : AbstractC165607oQ.A0x(ht4A0J2, C31362ElN.class, -1525319953, 578324630);
                Number number2 = (Number) this.A01;
                if (immutableListA0x2 == null || immutableListA0x2.isEmpty()) {
                    A0t = C17700kr.A00;
                } else {
                    A0t = AnonymousClass001.A0t();
                    C4GG c4ggA0e2 = C18N.A0e(immutableListA0x2);
                    while (c4ggA0e2.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e2);
                        if (ht4A0V != null && (ht4A0J = C18N.A0J(ht4A0V, C31361ElM.class, -309425751, 1574898297)) != null) {
                            String strA0l2 = ht4A0J.A0l();
                            String strA0m4 = ht4A0J.A0m();
                            if (strA0l2 != null && strA0l2.length() != 0 && strA0m4 != null && strA0m4.length() != 0) {
                                C24750yX.A0G(number2, 0);
                                int iIntValue = number2.intValue();
                                A0t.add(new C23944BRv(strA0l2, new Gson().A08(AbstractC93754aD.A0y("args", strA0m4, C18N.A17("name", iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? "" : "users_friends_of_people" : "users_school" : "users_location"))), 2, false));
                            }
                        }
                    }
                }
                ((HNV) this.A00).CSE(A0t);
                return;
            case 24:
                ECS ecs = (ECS) obj;
                if (ecs == null) {
                    EFR efr = (EFR) this.A02;
                    efr.A09.BzG(EMV.A03, efr, (G65) this.A01, this.A00);
                    return;
                }
                ImmutableList.Builder builder3 = ImmutableList.builder();
                int iA04 = C18N.A04(ecs);
                for (int i2 = 0; i2 < iA04; i2++) {
                    String strA0n2 = AbstractC22357AkI.A0n(ecs, i2);
                    C24750yX.A0C(strA0n2);
                    int integer = ecs.mResultSet.getInteger(i2, 2);
                    Integer[] numArrA00 = C0RG.A00(2);
                    int length = numArrA00.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 < length) {
                            num = numArrA00[i3];
                            if (AbstractC33282Fmw.A00(num) != integer) {
                                i3++;
                            }
                        } else {
                            num = C0RG.A01;
                        }
                    }
                    String strA0q = AbstractC22357AkI.A0q(ecs, i2);
                    if (strA0q == null) {
                        strA0q = "";
                    }
                    builder3.add((Object) C30246EEu.A04(new G3O(ECS.A01(ecs, i2), strA0n2, num, strA0q), ClientDataSourceIdentifier.A0L, C51b.A03));
                }
                ImmutableList immutableListA012 = C1C4.A01(builder3);
                EFR efr2 = (EFR) this.A02;
                EFR.A00(efr2, immutableListA012);
                G4C g4c = new G4C(EL0.A0V, immutableListA012, null, null, false);
                C32961Fg5 c32961Fg5 = (C32961Fg5) C273418w.A0D(efr2.A05);
                C34222GDf c34222GDf = (C34222GDf) this.A00;
                c32961Fg5.A01(c34222GDf, g4c, "AiBotPromptsDataSource");
                efr2.A09.BzG(ECG.A0Z(ImmutableList.m411of((Object) g4c)), efr2, (G65) this.A01, c34222GDf);
                return;
            case 25:
                C35467Gso c35467Gso = (C35467Gso) this.A02;
                C273418w.A0G(c35467Gso.A02);
                if (C112695Px.A02((C7JK) obj)) {
                    C273418w.A0J(c35467Gso.A07, ED8.A00(c35467Gso, this.A00, 58), ((C5Q4) C273418w.A0D(c35467Gso.A05)).A08(new SingletonImmutableSet(this.A01), null));
                    return;
                } else {
                    ECF.A1Z(this.A00, null);
                    return;
                }
            case 26:
                try {
                    JSONObject jSONObjectA18 = C18N.A18((String) obj);
                    if (jSONObjectA18.optBoolean("success", false)) {
                        ((GSJ) this.A02).A03();
                        return;
                    } else {
                        ((GSJ) this.A02).A06(String.format("Error code %d", Integer.valueOf(jSONObjectA18.optInt(TraceFieldType.ErrorCode, 0))));
                        return;
                    }
                } catch (Throwable th) {
                    onFailure(th);
                    return;
                }
            case 27:
                Object obj8 = ((AbstractC1519679d) obj).A03;
                if (obj8 == null || (ht4A0J7 = C18N.A0J((HT4) obj8, C58462jc.class, -1744799091, -1025238455)) == null || (treeJNIA0V2 = ht4A0J7.A0V(C58462jc.class, -1971567394)) == null) {
                    return;
                }
                A00(treeJNIA0V2, this);
                return;
            case 28:
                Object obj9 = ((AbstractC1519679d) obj).A03;
                if (obj9 != null && (ht4A0J3 = C18N.A0J((HT4) obj9, C58462jc.class, -2041160873, -1965213172)) != null && (treeJNIA0V = ht4A0J3.A0V(C58462jc.class, -1971567394)) != null) {
                    A00(treeJNIA0V, this);
                }
                abstractC62992t9 = (AbstractC62992t9) this.A02;
                obj2 = null;
                abstractC62992t9.set(obj2);
                return;
            case 29:
                AbstractC1519679d abstractC1519679d7 = (AbstractC1519679d) obj;
                if (abstractC1519679d7 != null && (ht44 = (HT4) abstractC1519679d7.A03) != null && (ht4A0P = ECF.A0P(ht44, C31453Ems.class, -1282979008)) != null) {
                    TreeJNI treeJNIA0L2 = ht4A0P.A0L(-2000375539, C31452Emr.class, 751868694);
                    if (treeJNIA0L2 == null || !treeJNIA0L2.hasFieldValue(-1023325391)) {
                        ((JY4) this.A00).A01((FbUserSession) this.A01, null, (Function0) this.A02);
                        return;
                    }
                    ((GK4) C273418w.A0D(((JY4) this.A00).A04)).A01((FbUserSession) this.A01);
                }
                AbstractC22352AkD.A1R(this.A02);
                return;
            case 30:
                AbstractC1519679d abstractC1519679d8 = (AbstractC1519679d) obj;
                if (abstractC1519679d8 != null && (ht45 = (HT4) abstractC1519679d8.A03) != null && (ht4A0P2 = ECF.A0P(ht45, C31445Emk.class, 307316223)) != null) {
                    JY4 jy4 = (JY4) this.A00;
                    FbUserSession fbUserSession4 = (FbUserSession) this.A01;
                    C273418w.A0G(((C33988FzR) C273418w.A0D(jy4.A02)).A00);
                    TreeJNI treeJNIA0L3 = ht4A0P2.A0L(-1400824069, C31444Emj.class, -2111842100);
                    if (treeJNIA0L3 == null || !treeJNIA0L3.hasFieldValue(200488632)) {
                        jy4.A01(fbUserSession4, ht4A0P2.A0t(723252065), (Function0) this.A02);
                        return;
                    }
                    ((GK4) C273418w.A0D(jy4.A04)).A01(fbUserSession4);
                }
                AbstractC22352AkD.A1R(this.A02);
                return;
            case 31:
                GBK gbk = (GBK) this.A02;
                C48c c48cA0A = C273418w.A0A(gbk.A03);
                c48cA0A.CkF((C28051Cd) C28991He.A14.getValue(), null);
                c48cA0A.commitImmediately();
                gbk.A07 = false;
                GBK.A00(gbk);
                ((KIL) this.A01).BiQ("delete_config_success");
                AbstractC165617oR.A1Z((Function1) this.A00, true);
                return;
            case 32:
                AbstractC1519679d abstractC1519679d9 = (AbstractC1519679d) obj;
                if (abstractC1519679d9 == null || (ht410 = (HT4) abstractC1519679d9.A03) == null || (ht4A0J8 = C18N.A0J(ht410, C31608EpX.class, -211098936, 1016666706)) == null || (ht4A0J9 = C18N.A0J(ht4A0J8, C31607EpW.class, -889887463, 722470703)) == null) {
                    return;
                }
                GBK gbk2 = (GBK) this.A02;
                gbk2.A06 = String.valueOf(ht4A0J9.getIntValue(806522818));
                C03G c03g = (C03G) this.A00;
                c03g.element = String.valueOf(ht4A0J9.A0m());
                C48c c48cA0A2 = C273418w.A0A(gbk2.A03);
                c48cA0A2.CkF((C28051Cd) C28991He.A14.getValue(), (String) c03g.element);
                c48cA0A2.commitImmediately();
                gbk2.A07 = false;
                GBK.A00(gbk2);
                KIL kil = (KIL) this.A01;
                kil.A5J("carrier_id_after", gbk2.A06);
                kil.ARE("start_config_success");
                return;
            default:
                AbstractC1519679d abstractC1519679d10 = (AbstractC1519679d) obj;
                if (abstractC1519679d10 == null || (obj7 = abstractC1519679d10.A03) == null) {
                    return;
                }
                HT4 ht412 = (HT4) obj7;
                if (ht412.A0L(-116679157, C31611Epa.class, -1736537970) == null || (ht4A0J10 = C18N.A0J(ht412, C31611Epa.class, -116679157, -1736537970)) == null) {
                    return;
                }
                C18N.A0G().putBoolean(AbstractC36434HSp.A00(45), true);
                ((J7H) ((C34065G2t) this.A00).A02.get()).A00((Context) this.A01, (FbUserSession) this.A02, (C30769Ebg) AbstractC165607oQ.A0H(AbstractC165647oU.A0K(ht4A0J10, C31612Epb.class, -909858850, -733206368), C30769Ebg.class, 1325328393, -1018368739));
                return;
        }
    }

    public EGA(int i, Object obj, Object obj2, Object obj3) {
        this.f1649$t = i;
        this.A00 = obj3;
        this.A02 = obj2;
        this.A01 = obj;
    }

    public EGA(C32744Fah c32744Fah, Executor executor, Function1 function1, int i) {
        this.f1649$t = i;
        this.A02 = c32744Fah;
        this.A01 = executor;
        this.A00 = function1;
    }
}
