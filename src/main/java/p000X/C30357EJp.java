package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import com.facebook.assistant.stella.ipc.common.model.InboxMessageAttachment;
import com.facebook.assistant.stella.ipc.common.model.StellaInboxMessage;
import com.facebook.assistant.stella.ipc.common.model.StellaInboxThread;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.contacts.graphql.Contact;
import com.facebook.contacts.server.DeleteContactParams;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.creation.createsubthreadmenuitem.CreateSubthreadMenuItemImplementation;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.groups.create.logging.CreateGroupAggregatedLatencyLogger;
import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.model.FeedbackSubmissionResult;
import com.facebook.messaging.integrity.frx.model.FeedbackTag;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.marketplace.banner.plugins.reportbuyercta.MarketplaceReportBuyerCtaHandler;
import com.facebook.messaging.marketplace.banner.plugins.reportsellercta.MarketplaceReportSellerCtaHandler;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.AttachmentImageMap;
import com.facebook.messaging.model.attachment.ImageData;
import com.facebook.messaging.model.attachment.ImageUrl;
import com.facebook.messaging.model.messages.AdminMessageCta;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.messaging.threadview.params.ThreadAndMaybeMessage;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.text.DateFormat;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.EJp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30357EJp implements C4LW {

    /* renamed from: $t */
    public final int f1670$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public C30357EJp(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1670$t = i;
        this.A01 = obj3;
        this.A00 = obj;
        this.A03 = obj2;
        this.A02 = obj4;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        String str;
        String str2;
        switch (this.f1670$t) {
            case 0:
                C24750yX.A0G(th, 0);
                GRZ grz = (GRZ) this.A03;
                Context context = (Context) this.A00;
                SXx sXx = (SXx) this.A01;
                GRZ.A03(context, sXx.toString(), "native auth response: failure");
                grz.A08 = C0RG.A01;
                ((G7U) C273418w.A0D(grz.A05)).A00(sXx, "upsells_targeting_check_error");
                QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(grz.A06);
                Class<?> cls = th.getClass();
                Map map = C08O.A03;
                C24750yX.A0G(cls, 1);
                quickPerformanceLoggerA0C.markerAnnotate(929769794, "error_type", AbstractC069208n.A01(cls));
                String message = th.getMessage();
                if (message != null) {
                    C273418w.A0C(grz.A06).markerAnnotate(929769794, "error_message", message);
                }
                C273418w.A0C(grz.A06).markerEnd(929769794, (short) 3);
                return;
            case 1:
                G0A g0a = (G0A) this.A00;
                C273418w.A0C(g0a.A01.A00).markerEnd(1072834547, g0a.A00, (short) 3);
                C34820Gfu.A01(this.A01);
                CreateSubthreadMenuItemImplementation.A00((CreateSubthreadMenuItemImplementation) this.A03);
                return;
            case 2:
                C24750yX.A0G(th, 0);
                C18960nH.A0E("OdmlTaskFeatureFetchTask", AnonymousClass001.A0Z(th, "GraphQL fetch failed with error: ", AnonymousClass001.A0k()));
                C34177GAy c34177GAy = (C34177GAy) this.A03;
                C5XT c5xt = (C5XT) C273418w.A0D(c34177GAy.A03);
                String strA1C = AbstractC10760Rg.A1C("GraphQL fetch failed with error: ", th);
                C24750yX.A0G(strA1C, 0);
                C5XT.A01(C5XU.FEATURE_BANK_SYNC_EXECUTED, c5xt, strA1C);
                QuickPerformanceLogger quickPerformanceLogger = c34177GAy.A05;
                quickPerformanceLogger.markerAnnotate(802757638, "GRAPH_QL_FETCH_FAILED", th.getMessage());
                quickPerformanceLogger.markerEnd(802757638, (short) 3);
                return;
            case 3:
                C18960nH.A0E("ThreadCutoverViewOpenHelper", "failed to resolve one to one thread key");
                return;
            case 4:
                ((GDZ) ((C182398i9) this.A00).A04.get()).A03(ServiceException.A00(th));
                return;
            case 5:
                C24750yX.A0G(th, 0);
                GSA gsa = (GSA) this.A03;
                C32741Fad c32741Fad = gsa.A0A;
                if (!c32741Fad.A03 && !c32741Fad.A04) {
                    c32741Fad.A01.A05(-1);
                }
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                gsa.A08.A04(GSA.A04(gsa) ? "report_failed" : "feedback_failed", th.getMessage());
                Object obj = this.A02;
                FeedbackReportFragment feedbackReportFragment = gsa.A09;
                if (feedbackReportFragment == null) {
                    C18960nH.A0G("FeedbackComponentHandler", "Feedback report view is null");
                    return;
                }
                C135286Vy c135286Vy = gsa.A01;
                ThreadKey threadKey = gsa.A0E;
                String string = th.toString();
                FRXParams fRXParams = gsa.A03;
                EnumC113335Tj enumC113335Tj = fRXParams.A00;
                C24750yX.A0C(enumC113335Tj);
                String str3 = gsa.A0G;
                EnumC113315Th enumC113315Th = fRXParams.A09;
                C24750yX.A0C(enumC113315Th);
                c135286Vy.A0A(fbUserSession, enumC113335Tj, threadKey, enumC113315Th, string, str3);
                feedbackReportFragment.A1h(false);
                if (GSA.A04(gsa)) {
                    feedbackReportFragment.A1Z(FLF.A0I);
                    return;
                }
                C34203GCg c34203GCg = (C34203GCg) AbstractC165617oR.A0l(feedbackReportFragment, 100133);
                if (feedbackReportFragment.A00 == null) {
                    throw AnonymousClass001.A0O();
                }
                C34203GCg.A00(feedbackReportFragment.getContext(), new GUR(obj, feedbackReportFragment, 14), null, c34203GCg, 2132026214);
                return;
            case 6:
                C24750yX.A0G(th, 0);
                C34215GCx c34215GCx = (C34215GCx) this.A03;
                C135286Vy c135286Vy2 = (C135286Vy) C273418w.A0D(c34215GCx.A01);
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                ThreadKey threadKey2 = (ThreadKey) this.A02;
                String string2 = th.toString();
                EnumC113335Tj enumC113335Tj2 = c34215GCx.A02;
                String str4 = c34215GCx.A04;
                EnumC113315Th enumC113315Th2 = c34215GCx.A03.A09;
                C24750yX.A0C(enumC113315Th2);
                c135286Vy2.A0A(fbUserSession2, enumC113335Tj2, threadKey2, enumC113315Th2, string2, str4);
                ((HP3) this.A00).onFailure(th);
                return;
            case 7:
                C24750yX.A0G(th, 0);
                str = "MarketplaceReportBuyerCtaHandler";
                str2 = "Error fetching marketplace thread data";
                C18960nH.A0H(str, str2, th);
                return;
            case 8:
                C24750yX.A0G(th, 0);
                str = "MarketplaceReportSellerCtaHandler";
                str2 = "Error fetching marketplace thread data";
                C18960nH.A0H(str, str2, th);
                return;
            case 9:
                return;
            case 10:
                C24750yX.A0G(th, 0);
                str = EJW.A0A;
                str2 = "Error querying followers_seen_count";
                C18960nH.A0H(str, str2, th);
                return;
            case 11:
                C24750yX.A0G(th, 0);
                str = EJW.A0A;
                str2 = "Error subscribing followers_seen_count";
                C18960nH.A0H(str, str2, th);
                return;
            case 12:
                C18960nH.A0Q(C32194F4t.__redex_internal_original_name, th, "Failed to fetch message");
                GSH.A02(FN3.A0X, (AbstractC62992t9) this.A03);
                return;
            case 13:
                C34820Gfu.A01(this.A01);
                return;
            default:
                CallerContext callerContext = C34645Gcx.A03;
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x06cc  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x06cf  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x07d0  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0844  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x084a  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0874  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x08b7  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x08c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0939  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0956  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0971  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0113  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws JSONException, Resources.NotFoundException, NumberFormatException {
        InterfaceC22304AjR interfaceC22304AjR;
        C118265hN c118265hNBG0;
        String strA15;
        ImageData imageData;
        AttachmentImageMap attachmentImageMap;
        ImageUrl imageUrlA00;
        String str;
        String str2;
        AbstractC62992t9 abstractC62992t9;
        FN3 fn3;
        String str3;
        String str4;
        Integer num;
        AnonymousClass473 anonymousClass473;
        SXx sXx;
        int i;
        boolean zA1W;
        int i2;
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        short s;
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0N;
        HT4 ht4A0J2;
        String strA0t;
        HT4 ht42;
        HT4 ht4A0J3;
        Iterator<E> it;
        HT4 ht43;
        HT4 ht4A0J4;
        HT4 ht4A0J5;
        String strA0t2;
        String str5;
        String str6;
        ThreadSummaryDataModel threadSummaryDataModel;
        String str7;
        ThreadSummaryDataModel threadSummaryDataModel2;
        HT4 ht44;
        HT4 ht4A0J6;
        HT4 ht45;
        HT4 ht4A0K;
        HT4 ht4A0J7;
        HT4 ht4A0K2;
        HT4 ht4A0N2;
        C31654EqH c31654EqH;
        String strA0m;
        GSB gsb;
        FbUserSession fbUserSession;
        MontageCard montageCardA05;
        HT4 ht4A0J8;
        HT4 ht4A0K3;
        C31162Ei4 c31162Ei4A0w;
        C30353EJl c30353EJl;
        HT4 ht4A0J9;
        C30876EdR c30876EdR;
        C30875EdQ c30875EdQ;
        String strA0m2;
        Long lA0c;
        switch (this.f1670$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                GRZ grz = (GRZ) this.A03;
                if (abstractC1519679d == null || (ht43 = (HT4) abstractC1519679d.A03) == null || (ht4A0J4 = C18N.A0J(ht43, C30741EbE.class, 478093780, -506732680)) == null) {
                    num = C0RG.A0N;
                    grz.A08 = num;
                    if (abstractC1519679d != null && (ht42 = (HT4) abstractC1519679d.A03) != null && (ht4A0J3 = C18N.A0J(ht42, C30741EbE.class, 478093780, -506732680)) != null) {
                        it = AbstractC165607oQ.A0x(ht4A0J3, C30740EbD.class, 186938788, -147859376).iterator();
                        while (it.hasNext()) {
                            HT4 ht4A0V = AbstractC93734aB.A0V(it);
                            List list = grz.A0B;
                            String strA0t3 = ht4A0V.A0t(-335969906);
                            if (strA0t3 == null) {
                                strA0t3 = "";
                            }
                            list.add(strA0t3);
                        }
                    }
                    anonymousClass473 = (AnonymousClass473) this.A02;
                    Context context = (Context) this.A00;
                    sXx = (SXx) this.A01;
                    if (sXx == SXx.A04) {
                        i = 101218;
                    } else if (sXx == SXx.A01) {
                        i = 101215;
                    } else {
                        if (sXx == SXx.A02) {
                            i = 101216;
                        }
                        zA1W = C18O.A1W(grz.A08, C0RG.A0C);
                        i2 = 929769794;
                        String string = sXx.toString();
                        if (zA1W) {
                            GRZ.A03(context, string, "native auth response: ineligible");
                            ((G7U) C273418w.A0D(grz.A05)).A00(sXx, "upsells_targeting_not_eligible");
                            quickPerformanceLoggerA0C = C273418w.A0C(grz.A06);
                            s = 7952;
                        } else {
                            GRZ.A03(context, string, "native auth response: eligible");
                            ((G7U) C273418w.A0D(grz.A05)).A00(sXx, "upsells_targeting_native_auth_verification_completed");
                            quickPerformanceLoggerA0C = C273418w.A0C(grz.A06);
                            s = 2;
                        }
                    }
                    if (AbstractC165617oR.A0m(grz.A02, anonymousClass473, i) != null && abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, C30741EbE.class, 478093780, -506732680)) != null && (ht4A0N = AbstractC22360AkL.A0N(ht4A0J, C30740EbD.class, 186938788, -147859376)) != null && (ht4A0J2 = C18N.A0J(ht4A0N, C30739EbC.class, -350074615, -1499818076)) != null) {
                        strA0t = ht4A0J2.A0t(-1773366604);
                        if (strA0t == null) {
                            strA0t = "";
                        }
                        C24750yX.A0G(strA0t, 0);
                        C24750yX.A0G(AbstractC22356AkH.A0r(ht4A0J2, 1253013930), 0);
                        C24750yX.A0G(AbstractC22356AkH.A0r(ht4A0J2, 1760103321), 0);
                        C24750yX.A0G(AbstractC22356AkH.A0r(ht4A0J2, 238381159), 0);
                        ht4A0J2.A0t(1098551633);
                    }
                    zA1W = C18O.A1W(grz.A08, C0RG.A0C);
                    i2 = 929769794;
                    String string2 = sXx.toString();
                    if (zA1W) {
                    }
                } else {
                    ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J4, C30740EbD.class, 186938788, -147859376);
                    if (!(immutableListA0x instanceof Collection) || !immutableListA0x.isEmpty()) {
                        Iterator<E> it2 = immutableListA0x.iterator();
                        while (it2.hasNext()) {
                            if (AbstractC93734aB.A0V(it2).A0h(FN7.A02, -930847859) == FN7.A01) {
                                num = C0RG.A0C;
                                grz.A08 = num;
                                if (abstractC1519679d != null) {
                                    it = AbstractC165607oQ.A0x(ht4A0J3, C30740EbD.class, 186938788, -147859376).iterator();
                                    while (it.hasNext()) {
                                    }
                                }
                                anonymousClass473 = (AnonymousClass473) this.A02;
                                Context context2 = (Context) this.A00;
                                sXx = (SXx) this.A01;
                                if (sXx == SXx.A04) {
                                }
                                if (AbstractC165617oR.A0m(grz.A02, anonymousClass473, i) != null) {
                                    strA0t = ht4A0J2.A0t(-1773366604);
                                    if (strA0t == null) {
                                    }
                                    C24750yX.A0G(strA0t, 0);
                                    C24750yX.A0G(AbstractC22356AkH.A0r(ht4A0J2, 1253013930), 0);
                                    C24750yX.A0G(AbstractC22356AkH.A0r(ht4A0J2, 1760103321), 0);
                                    C24750yX.A0G(AbstractC22356AkH.A0r(ht4A0J2, 238381159), 0);
                                    ht4A0J2.A0t(1098551633);
                                }
                                zA1W = C18O.A1W(grz.A08, C0RG.A0C);
                                i2 = 929769794;
                                String string22 = sXx.toString();
                                if (zA1W) {
                                }
                            }
                        }
                        num = C0RG.A0N;
                        grz.A08 = num;
                        if (abstractC1519679d != null) {
                        }
                        anonymousClass473 = (AnonymousClass473) this.A02;
                        Context context22 = (Context) this.A00;
                        sXx = (SXx) this.A01;
                        if (sXx == SXx.A04) {
                        }
                        if (AbstractC165617oR.A0m(grz.A02, anonymousClass473, i) != null) {
                        }
                        zA1W = C18O.A1W(grz.A08, C0RG.A0C);
                        i2 = 929769794;
                        String string222 = sXx.toString();
                        if (zA1W) {
                        }
                    }
                }
                quickPerformanceLoggerA0C.markerEnd(i2, s);
                return;
            case 1:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                G0A g0a = (G0A) this.A00;
                C0M4 c0m4 = g0a.A01.A00.A00;
                QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c0m4);
                int i3 = g0a.A00;
                quickPerformanceLoggerA0W.markerEnd(1072834547, i3, (short) 2);
                C34820Gfu.A01(this.A01);
                if (abstractC1519679d2 != null) {
                    try {
                        C30877EdS c30877EdS = (C30877EdS) abstractC1519679d2.A03;
                        lA0c = (c30877EdS == null || (c30876EdR = (C30876EdR) c30877EdS.A0L(1351506093, C30876EdR.class, -238327836)) == null || (c30875EdQ = (C30875EdQ) c30876EdR.A0L(-1312242455, C30875EdQ.class, 589572557)) == null || (strA0m2 = c30875EdQ.A0m()) == null) ? null : C18O.A0c(strA0m2);
                    } catch (Exception unused) {
                        C18N.A0W(c0m4).markerEnd(1072834547, i3, (short) 3);
                        CreateSubthreadMenuItemImplementation.A00((CreateSubthreadMenuItemImplementation) this.A03);
                        return;
                    }
                }
                if (lA0c == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                long jLongValue = lA0c.longValue();
                ((CXE) AbstractC165617oR.A0o(this.A02)).A00(C0RG.A0N, jLongValue);
                CreateSubthreadMenuItemImplementation createSubthreadMenuItemImplementation = (CreateSubthreadMenuItemImplementation) this.A03;
                Context context3 = createSubthreadMenuItemImplementation.A00;
                C27791Ba.A02(context3, 99092);
                FbUserSession fbUserSession2 = createSubthreadMenuItemImplementation.A01;
                ThreadKey threadKeyA06 = ThreadKey.A06(jLongValue);
                Message message = createSubthreadMenuItemImplementation.A02;
                ThreadKey threadKey = message.A0V;
                if (threadKey == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ThreadAndMaybeMessage threadAndMaybeMessage = new ThreadAndMaybeMessage(threadKey, message.A1f);
                C18O.A1K(fbUserSession2, 0, context3);
                ((C1289265n) C28231Dh.A01(context3, 68269)).A07(fbUserSession2, threadKeyA06, null, threadAndMaybeMessage, EnumC28021Bz.A0f, "ThreadedRepliesOpenHelper.openThreadedRepliesSubthread", false);
                C272118f.A01(67757);
                if (C18N.A1X(C1CO.A0A(fbUserSession2), 36320794666287950L)) {
                    C1927296w c1927296w = (C1927296w) AbstractC29061Hl.A06(fbUserSession2, 67526);
                    C48c c48cA0A = C273418w.A0A(c1927296w.A03);
                    Context context4 = c1927296w.A01;
                    C24750yX.A0B(context4);
                    c48cA0A.Ck8(C1927296w.A00(context4, c1927296w), 4);
                    c48cA0A.commit();
                    return;
                }
                return;
            case 2:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                C24750yX.A0G(abstractC1519679d3, 0);
                C34177GAy c34177GAy = (C34177GAy) this.A03;
                C0M4 c0m42 = c34177GAy.A03.A00;
                C5XT c5xt = (C5XT) c0m42.get();
                FbUserSession fbUserSession3 = c34177GAy.A02;
                C0M4 c0m43 = ((C273418w) this.A00).A00;
                long jA0F = C18P.A0F(c0m43);
                int i4 = c34177GAy.A00;
                int i5 = c34177GAy.A01;
                C5XU c5xu = C5XU.FEATURE_BANK_SYNC_EXECUTED;
                C5XT.A00(c5xu, c5xt, Integer.valueOf(i4), Integer.valueOf(i5), Long.valueOf(jA0F), null);
                c34177GAy.A00 = 0;
                c34177GAy.A01 = 0;
                HT4 ht46 = (HT4) abstractC1519679d3.A03;
                if (ht46 != null) {
                    ht4A0J5 = C18N.A0J(ht46, C30886Edb.class, -799850451, -774690825);
                    strA0t2 = ht4A0J5 != null ? ht4A0J5.A0t(275643969) : null;
                    i2 = 802757638;
                    if (strA0t2 != null && strA0t2.length() != 0) {
                        C18960nH.A0E("OdmlTaskFeatureFetchTask", AbstractC10760Rg.A0Z("FeatureBankResponse error: ", ht4A0J5 == null ? ht4A0J5.A0t(275643969) : null));
                        C5XT c5xt2 = (C5XT) c0m42.get();
                        String strA0Z = AbstractC10760Rg.A0Z("FeatureBankResponse error: ", ht4A0J5 == null ? ht4A0J5.A0t(275643969) : null);
                        C24750yX.A0G(strA0Z, 0);
                        C5XT.A01(c5xu, c5xt2, strA0Z);
                        c34177GAy.A05.markerAnnotate(802757638, "FEATURE_FETCH_TASK_FAILED", AbstractC10760Rg.A0Z("FeatureBankResponse error: ", ht4A0J5 != null ? ht4A0J5.A0t(275643969) : null));
                    }
                    if (ht4A0J5 == null) {
                        C81393qD c81393qD = (C81393qD) AbstractC165617oR.A0o(this.A01);
                        C24750yX.A0G(fbUserSession3, 1);
                        if (C18N.A1X(C104234uA.A00(C81393qD.A01(c81393qD)), 72341444131625884L)) {
                            HashMap mapA0w = AnonymousClass001.A0w();
                            C4GG c4ggA0h = AbstractC93754aD.A0h(ht4A0J5, C30883EdY.class, 648741498, 1154635710);
                            C24750yX.A0C(c4ggA0h);
                            while (c4ggA0h.hasNext()) {
                                HT4 ht4A0V2 = AbstractC93734aB.A0V(c4ggA0h);
                                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                C4GG c4ggA0h2 = AbstractC93754aD.A0h(ht4A0V2, C30882EdX.class, -1841889653, 740475423);
                                C24750yX.A0C(c4ggA0h2);
                                while (c4ggA0h2.hasNext()) {
                                    TreeJNI treeJNI = (TreeJNI) c4ggA0h2.next();
                                    try {
                                        jSONObjectA15.put(String.valueOf(ECF.A07(treeJNI, -150697212)), String.valueOf(treeJNI.getDoubleValue(-1167794456)));
                                        treeJNI.getDoubleValue(-1167794456);
                                    } catch (JSONException unused2) {
                                    }
                                }
                                String strA0t4 = ht4A0V2.A0t(-740565257);
                                if (strA0t4 != null) {
                                    mapA0w.put(strA0t4, jSONObjectA15);
                                }
                            }
                            C4GG c4ggA0h3 = AbstractC93754aD.A0h(ht4A0J5, C30885Eda.class, 445373618, -1450552539);
                            C24750yX.A0C(c4ggA0h3);
                            while (c4ggA0h3.hasNext()) {
                                HT4 ht4A0V3 = AbstractC93734aB.A0V(c4ggA0h3);
                                String strA0t5 = ht4A0V3.A0t(-740565257);
                                if (strA0t5 != null) {
                                    JSONObject jSONObjectA152 = mapA0w.containsKey(strA0t5) ? (JSONObject) mapA0w.get(strA0t5) : AnonymousClass001.A15();
                                    C4GG c4ggA0h4 = AbstractC93754aD.A0h(ht4A0V3, C30884EdZ.class, -1841889653, 539955032);
                                    C24750yX.A0C(c4ggA0h4);
                                    while (c4ggA0h4.hasNext()) {
                                        HT4 ht4A0V4 = AbstractC93734aB.A0V(c4ggA0h4);
                                        try {
                                            C24750yX.A0F(jSONObjectA152);
                                            String strValueOf = String.valueOf(ECF.A07(ht4A0V4, -150697212));
                                            Object objA0A = HT4.A0A(ht4A0V4, -1167794456);
                                            if (objA0A == null) {
                                                objA0A = ht4A0V4.getDoubleList(-1167794456);
                                                HT4.A0C(ht4A0V4, objA0A, -1167794456);
                                            }
                                            ImmutableCollection immutableCollection = (ImmutableCollection) objA0A;
                                            C24750yX.A0C(immutableCollection);
                                            StringBuilder sbA0k = AnonymousClass001.A0k();
                                            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                                            C4GG c4ggA0e = C18N.A0e(immutableCollection);
                                            while (c4ggA0e.hasNext()) {
                                                Number number = (Number) c4ggA0e.next();
                                                C24750yX.A0F(number);
                                                sbA0k.append(number.doubleValue());
                                                sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                                            }
                                            jSONObjectA152.put(strValueOf, C24750yX.A03(sbA0k));
                                        } catch (JSONException unused3) {
                                        }
                                    }
                                    mapA0w.put(strA0t5, jSONObjectA152);
                                }
                            }
                            Iterator itA10 = AnonymousClass001.A10(mapA0w);
                            while (itA10.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                String strA0j = AnonymousClass001.A0j(entryA13);
                                Object value = entryA13.getValue();
                                long j = Long.parseLong(strA0j);
                                String strValueOf2 = String.valueOf(value);
                                if (C18N.A1X(C104234uA.A00(C81393qD.A01(c81393qD)), 72341444131625884L)) {
                                    ImmutableMap.Builder builderA15 = ECF.A15();
                                    long jA00 = C273418w.A00(c81393qD.A00);
                                    builderA15.put("target_id", Long.valueOf(j));
                                    builderA15.put("timestamp_ms", Long.valueOf(jA00));
                                    builderA15.put("fb_value", strValueOf2);
                                    C81393qD.A03(fbUserSession3, AbstractC93744aC.A0R(builderA15), 29);
                                }
                            }
                        }
                    } else {
                        C5XT.A01(c5xu, (C5XT) c0m42.get(), "fbc is null");
                        c34177GAy.A05.markerAnnotate(802757638, "FEATURE_FETCH_TASK_FAILED", "fbc is null");
                    }
                    long jA0F2 = C18P.A0F(c0m43);
                    C28061Ce c28061CeA00 = AbstractC122935qb.A00(((FbUserSessionImpl) fbUserSession3).A00);
                    C48c c48cA0A2 = C273418w.A0A((C273418w) this.A02);
                    c48cA0A2.CkB(c28061CeA00, jA0F2);
                    c48cA0A2.commit();
                    quickPerformanceLoggerA0C = c34177GAy.A05;
                    quickPerformanceLoggerA0C.markerAnnotate(802757638, "EXECUTION_INFO_SAVED_TO_USER_PREF_DATE", DateFormat.getDateInstance(3, Locale.US).format(Long.valueOf(jA0F2)));
                    s = 2;
                    quickPerformanceLoggerA0C.markerEnd(i2, s);
                    return;
                }
                ht4A0J5 = null;
                i2 = 802757638;
                if (strA0t2 != null) {
                    C18960nH.A0E("OdmlTaskFeatureFetchTask", AbstractC10760Rg.A0Z("FeatureBankResponse error: ", ht4A0J5 == null ? ht4A0J5.A0t(275643969) : null));
                    C5XT c5xt22 = (C5XT) c0m42.get();
                    String strA0Z2 = AbstractC10760Rg.A0Z("FeatureBankResponse error: ", ht4A0J5 == null ? ht4A0J5.A0t(275643969) : null);
                    C24750yX.A0G(strA0Z2, 0);
                    C5XT.A01(c5xu, c5xt22, strA0Z2);
                    c34177GAy.A05.markerAnnotate(802757638, "FEATURE_FETCH_TASK_FAILED", AbstractC10760Rg.A0Z("FeatureBankResponse error: ", ht4A0J5 != null ? ht4A0J5.A0t(275643969) : null));
                }
                if (ht4A0J5 == null) {
                }
                long jA0F22 = C18P.A0F(c0m43);
                C28061Ce c28061CeA002 = AbstractC122935qb.A00(((FbUserSessionImpl) fbUserSession3).A00);
                C48c c48cA0A22 = C273418w.A0A((C273418w) this.A02);
                c48cA0A22.CkB(c28061CeA002, jA0F22);
                c48cA0A22.commit();
                quickPerformanceLoggerA0C = c34177GAy.A05;
                quickPerformanceLoggerA0C.markerAnnotate(802757638, "EXECUTION_INFO_SAVED_TO_USER_PREF_DATE", DateFormat.getDateInstance(3, Locale.US).format(Long.valueOf(jA0F22)));
                s = 2;
                quickPerformanceLoggerA0C.markerEnd(i2, s);
                return;
            case 3:
                ThreadKey threadKey2 = (ThreadKey) obj;
                if (threadKey2 != null) {
                    ((C03G) this.A02).element = ((C34234GDz) this.A03).A08.A09(threadKey2);
                }
                C34234GDz c34234GDz = (C34234GDz) this.A03;
                C273418w.A07(c34234GDz.A06).A06(new HEW((Bundle) this.A00, (FbUserSession) this.A01, c34234GDz, (C03G) this.A02));
                return;
            case 4:
                ThreadSummary threadSummary = (ThreadSummary) obj;
                C06D.A02(threadSummary);
                C182398i9 c182398i9 = (C182398i9) this.A00;
                C35291fi c35291fi = (C35291fi) c182398i9.A07.get();
                if (C30473EPb.A00 == null) {
                    synchronized (C30473EPb.class) {
                        if (C30473EPb.A00 == null) {
                            C30473EPb.A00 = new C30473EPb(c35291fi);
                        }
                    }
                }
                C30473EPb c30473EPb = C30473EPb.A00;
                C2R7 c2r7A0H = ECF.A0H("messenger_group_create_success");
                c2r7A0H.A0E("entry_point", AbstractC33014Fhr.A00(C0RG.A0A));
                ThreadKey threadKey3 = threadSummary.A0i;
                c2r7A0H.A0E("thread_key", threadKey3.A0z());
                long j2 = ((CreateCustomizableGroupParams) this.A02).A00;
                c2r7A0H.A0D("offline_threading_id", j2);
                c30473EPb.A03(c2r7A0H);
                CreateGroupAggregatedLatencyLogger createGroupAggregatedLatencyLogger = (CreateGroupAggregatedLatencyLogger) c182398i9.A02.get();
                FbUserSession fbUserSession4 = (FbUserSession) this.A01;
                C24750yX.A0G(fbUserSession4, 0);
                AbstractC34250GEt.A01(createGroupAggregatedLatencyLogger.A03, FL8.A09, j2);
                ((C34213GCu) c182398i9.A03.get()).A01(fbUserSession4, null, ((ThreadSummary) this.A03).A0i);
                C6SR c6sr = c182398i9.A00.A00;
                ImmutableSet immutableSet = C6SR.A4C;
                C135506Ww c135506Ww = c6sr.A1E;
                AnonymousClass066.A00(c135506Ww);
                c135506Ww.A00.A0a.A01();
                ((GDZ) c182398i9.A04.get()).A04.A05(threadKey3, null, null, "group_create_redirect");
                return;
            case 5:
                FeedbackSubmissionResult feedbackSubmissionResult = (FeedbackSubmissionResult) obj;
                GSA gsa = (GSA) this.A03;
                C32741Fad c32741Fad = gsa.A0A;
                if (!c32741Fad.A03 && !c32741Fad.A04) {
                    c32741Fad.A01.A05(-1);
                }
                if (feedbackSubmissionResult != null) {
                    FbUserSession fbUserSession5 = (FbUserSession) this.A00;
                    gsa.A08.A03(GSA.A04(gsa) ? "report_completed" : "feedback_completed");
                    ((ELN) C273418w.A0D(gsa.A00)).A00(fbUserSession5);
                    GDJ gdj = (GDJ) this.A01;
                    FeedbackTag feedbackTag = gdj.A00;
                    GSA.A03(gsa, feedbackSubmissionResult, gdj.A01 != null ? gdj.A00() : null, feedbackTag != null ? feedbackTag.A02 : null);
                    return;
                }
                return;
            case 6:
                FeedbackSubmissionResult feedbackSubmissionResult2 = (FeedbackSubmissionResult) obj;
                if (feedbackSubmissionResult2 != null) {
                    ((HP3) this.A00).CXp(feedbackSubmissionResult2);
                    return;
                }
                return;
            case 7:
                MarketplaceThreadData marketplaceThreadData = (MarketplaceThreadData) obj;
                if (marketplaceThreadData != null) {
                    MarketplaceReportBuyerCtaHandler marketplaceReportBuyerCtaHandler = (MarketplaceReportBuyerCtaHandler) this.A03;
                    ThreadKey threadKey4 = (ThreadKey) this.A02;
                    C0X0 c0x0 = (C0X0) this.A01;
                    Context context5 = (Context) this.A00;
                    MarketplaceThreadUserData marketplaceThreadUserData = marketplaceThreadData.A00;
                    if (marketplaceThreadUserData != null && (str6 = marketplaceThreadUserData.A08) != null) {
                        FbUserSession fbUserSession6 = marketplaceReportBuyerCtaHandler.A01;
                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                        if (threadKey4 != null) {
                            LiveData liveDataAU8 = ((E9N) C273418w.A0D(marketplaceReportBuyerCtaHandler.A06)).AU8(fbUserSession6, threadKey4);
                            ThreadSummary threadSummary2 = (liveDataAU8 == null || (threadSummaryDataModel = (ThreadSummaryDataModel) liveDataAU8.getValue()) == null) ? null : threadSummaryDataModel.A00;
                            if (c0x0 != null && C18N.A1X(interfaceC90164IoA08, 36311457406979295L)) {
                                ECH.A0J(marketplaceReportBuyerCtaHandler.A02).D9u(c0x0, fbUserSession6, threadKey4, threadSummary2, str6);
                                return;
                            }
                        }
                        ((C134916Un) C273418w.A0D(marketplaceReportBuyerCtaHandler.A05)).A01(context5, fbUserSession6, str6);
                        return;
                    }
                    String str8 = marketplaceThreadData.A04;
                    if (str8 != null) {
                        ((C134916Un) C273418w.A0D(marketplaceReportBuyerCtaHandler.A05)).A01(context5, marketplaceReportBuyerCtaHandler.A01, str8);
                        return;
                    }
                }
                str5 = "MarketplaceReportBuyerCtaHandler";
                C18960nH.A0E(str5, "Error beginning report flow");
                return;
            case 8:
                MarketplaceThreadData marketplaceThreadData2 = (MarketplaceThreadData) obj;
                if (marketplaceThreadData2 != null) {
                    MarketplaceReportSellerCtaHandler marketplaceReportSellerCtaHandler = (MarketplaceReportSellerCtaHandler) this.A03;
                    ThreadKey threadKey5 = (ThreadKey) this.A02;
                    C0X0 c0x02 = (C0X0) this.A01;
                    Context context6 = (Context) this.A00;
                    MarketplaceThreadUserData marketplaceThreadUserData2 = marketplaceThreadData2.A01;
                    if (marketplaceThreadUserData2 != null && (str7 = marketplaceThreadUserData2.A08) != null) {
                        FbUserSession fbUserSession7 = marketplaceReportSellerCtaHandler.A01;
                        InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                        if (threadKey5 != null) {
                            LiveData liveDataAU82 = ((E9N) C273418w.A0D(marketplaceReportSellerCtaHandler.A06)).AU8(fbUserSession7, threadKey5);
                            ThreadSummary threadSummary3 = (liveDataAU82 == null || (threadSummaryDataModel2 = (ThreadSummaryDataModel) liveDataAU82.getValue()) == null) ? null : threadSummaryDataModel2.A00;
                            if (c0x02 != null) {
                                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA082;
                                if (mobileConfigUnsafeContext.Ac4(36311457406979295L) && mobileConfigUnsafeContext.Ac4(36311457408814305L)) {
                                    ECH.A0J(marketplaceReportSellerCtaHandler.A02).D9w(c0x02, fbUserSession7, threadKey5, threadSummary3, str7);
                                    return;
                                }
                            }
                        }
                        ((C134916Un) C273418w.A0D(marketplaceReportSellerCtaHandler.A05)).A02(context6, fbUserSession7, str7);
                        return;
                    }
                    String str9 = marketplaceThreadData2.A04;
                    if (str9 != null) {
                        ((C134916Un) C273418w.A0D(marketplaceReportSellerCtaHandler.A05)).A02(context6, marketplaceReportSellerCtaHandler.A01, str9);
                        return;
                    }
                }
                str5 = "MarketplaceReportSellerCtaHandler";
                C18960nH.A0E(str5, "Error beginning report flow");
                return;
            case 9:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) obj;
                if (abstractC1519679d4 != null && (ht44 = (HT4) abstractC1519679d4.A03) != null && (ht4A0J6 = C18N.A0J(ht44, C31141Ehj.class, 3480, -1531588972)) != null && (ht45 = (HT4) ht4A0J6.A0N(C31140Ehi.class, -1397016249)) != null && (ht4A0K = AbstractC165647oU.A0K(ht45, C31182EiQ.class, 570160611, -1720187618)) != null && (ht4A0J7 = C18N.A0J(ht4A0K, C31181EiP.class, -2134594768, -756499641)) != null) {
                    ImmutableList immutableListA0q = AbstractC22354AkF.A0q(ht4A0J7, C31180EiO.class, 1452886855);
                    if (!immutableListA0q.isEmpty()) {
                        C4GG c4ggA0e2 = C18N.A0e(immutableListA0q);
                        while (c4ggA0e2.hasNext()) {
                            HT4 ht4A0V5 = AbstractC93734aB.A0V(c4ggA0e2);
                            if (ht4A0V5 != null && (ht4A0K2 = AbstractC165647oU.A0K(ht4A0V5, C31153Ehv.class, -1281997271, 1429754100)) != null && (ht4A0N2 = AbstractC22353AkE.A0N(ht4A0K2, C31152Ehu.class, -840702457)) != null && (c31654EqH = (C31654EqH) AbstractC165607oQ.A0H(ht4A0N2, C31654EqH.class, 1460365900, -144565726)) != null && (strA0m = c31654EqH.A0m()) != null && (montageCardA05 = (gsb = AbstractC33525Fr4.A00).A05((fbUserSession = (FbUserSession) this.A00), c31654EqH)) != null && (ht4A0J8 = C18N.A0J(c31654EqH, C31161Ei3.class, 1928847681, 1176585356)) != null && (ht4A0K3 = AbstractC165647oU.A0K(ht4A0J8, C31160Ei2.class, -1546847679, -1525639674)) != null && (c31162Ei4A0w = c31654EqH.A0w()) != null) {
                                String strA0t6 = c31162Ei4A0w.A0t(1663147559);
                                String strA0t7 = c31162Ei4A0w.A0t(-1473781449);
                                TreeJNI treeJNIA0L = ht4A0K3.A0L(-1330344105, C31159Ei1.class, 1017271495);
                                boolean booleanValue = treeJNIA0L != null ? treeJNIA0L.getBooleanValue(1240610283) : false;
                                UserKey userKeyA0a = C18N.A0a(strA0t6);
                                HashSet hashSetA0x = AnonymousClass001.A0x();
                                ImmutableList.m410of();
                                MontageBucketInfo montageBucketInfo = new MontageBucketInfo(gsb.A06(fbUserSession, c31654EqH), ImmutableList.m410of(), C18P.A0s("seenByUserList", hashSetA0x, hashSetA0x), 1, Long.parseLong(strA0m), false);
                                boolean zEquals = ((FbUserSessionImpl) fbUserSession).A00.equals(strA0t6);
                                C34210GCq c34210GCq = new C34210GCq();
                                c34210GCq.A01 = montageBucketInfo;
                                c34210GCq.A03 = userKeyA0a;
                                c34210GCq.A00 = Long.parseLong(strA0m);
                                C55052cz c55052cz = MontageBucketPreview.A0H;
                                if (!booleanValue) {
                                    boolean z = zEquals ? false : true;
                                    c34210GCq.A02 = c55052cz.A01(montageCardA05, strA0t7, 0, z, zEquals);
                                    ((C64N) this.A01).A09(c34210GCq.A00());
                                }
                            }
                        }
                        C64N c64n = (C64N) this.A01;
                        c64n.A00 = C0RG.A01;
                        GmO.A00((FbUserSession) this.A00, (C476327u) this.A02, (GmO) this.A03, c64n);
                        return;
                    }
                }
                ((C64N) this.A01).A00 = C0RG.A01;
                return;
            case 10:
                AbstractC1519679d abstractC1519679d5 = (AbstractC1519679d) obj;
                EJW ejw = (EJW) this.A03;
                C30355EJn c30355EJnA0w = (abstractC1519679d5 == null || (c30353EJl = (C30353EJl) abstractC1519679d5.A03) == null) ? null : c30353EJl.A0w();
                EJX ejx = (EJX) this.A01;
                EJW.A01((FbUserSession) this.A00, c30355EJnA0w, ejx, ejw);
                ((EGJ) this.A02).A1f(ejx.A00);
                return;
            case 11:
                HT4 ht47 = (HT4) obj;
                EJW ejw2 = (EJW) this.A03;
                HT4 ht4A0J10 = (ht47 == null || (ht4A0J9 = C18N.A0J(ht47, C31144Ehm.class, 1349200066, 1155462831)) == null) ? null : C18N.A0J(ht4A0J9, C31143Ehl.class, 588322015, -270406264);
                EJX ejx2 = (EJX) this.A01;
                FbUserSession fbUserSession8 = (FbUserSession) this.A00;
                if (ht4A0J10 != null) {
                    ejw2.A00 = ht4A0J10.getIntValue(-1562837835);
                    ejw2.A02 = AbstractC30356EJo.A0C(AbstractC165607oQ.A0x(AbstractC165647oU.A0K(ht4A0J10, C58462jc.class, -80658447, -608186141), C30361EJt.class, 2050018379, -715080091));
                    ejw2.A03 = EJW.A00(C18N.A0K(AbstractC165647oU.A0K(ht4A0J10, C58462jc.class, -678271974, -942313021), -1443070655, 1986364547));
                }
                EJW.A03(fbUserSession8, ejx2, ejw2);
                C273418w.A0E(ejw2.A07).execute(new HCT((EGJ) this.A02, ejx2));
                return;
            case 12:
                OperationResult operationResult = (OperationResult) obj;
                if (operationResult == null) {
                    str3 = C32194F4t.__redex_internal_original_name;
                    str4 = "No result from fetch query returned";
                } else {
                    FetchThreadResult fetchThreadResult = (FetchThreadResult) operationResult.A0A();
                    if (fetchThreadResult != null) {
                        MessagesCollection messagesCollection = fetchThreadResult.A03;
                        if (messagesCollection == null) {
                            str = C32194F4t.__redex_internal_original_name;
                            str2 = "No messages loaded";
                        } else {
                            ThreadSummary threadSummary4 = fetchThreadResult.A05;
                            if (threadSummary4 != null) {
                                C32194F4t c32194F4t = (C32194F4t) this.A00;
                                ImmutableList immutableList = messagesCollection.A01;
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                int size = 5;
                                if (immutableList.size() < 5) {
                                    immutableList.size();
                                    size = immutableList.size();
                                }
                                ImmutableList immutableListCopyOf = ImmutableList.copyOf(new C54702cC(new C35919H7j(3), immutableList));
                                for (int i6 = 0; i6 < size; i6++) {
                                    try {
                                        Message messageA0i = AbstractC93734aB.A0i(immutableListCopyOf, i6);
                                        String str10 = messageA0i.A0L != null ? messageA0i.A0L.A0G.f3830id : "";
                                        String str11 = (messageA0i.A0L == null || messageA0i.A0L.A0A.A00 == null) ? "" : messageA0i.A0L.A0A.A00;
                                        messageA0i.toString();
                                        int iIntValue = 0;
                                        ArrayList arrayListA15 = null;
                                        String str12 = messageA0i.A1f != null ? messageA0i.A1f : "";
                                        String strName = messageA0i.A04().name();
                                        long j3 = messageA0i.A05;
                                        String strA13 = AbstractC93734aB.A13(messageA0i) != null ? AbstractC93734aB.A13(messageA0i) : "";
                                        boolean zA0I = C2A7.A0I(messageA0i);
                                        if (messageA0i.A10.size() > 0) {
                                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                            C4GG it3 = messageA0i.A10.iterator();
                                            while (it3.hasNext()) {
                                                Attachment attachment = (Attachment) it3.next();
                                                Number numberA0m = C18N.A0m(attachment.A04, AbstractC204579nL.A00);
                                                int iIntValue2 = numberA0m != null ? numberA0m.intValue() : -1;
                                                String str13 = (attachment.A04 != EnumC55002cn.IMAGE || (imageData = attachment.A07) == null || (attachmentImageMap = imageData.A03) == null || (imageUrlA00 = attachmentImageMap.A00(C2d6.A02)) == null) ? "" : imageUrlA00.A02;
                                                String str14 = attachment.A0K;
                                                String str15 = attachment.A0N;
                                                InboxMessageAttachment inboxMessageAttachment = new InboxMessageAttachment();
                                                inboxMessageAttachment.type = iIntValue2;
                                                inboxMessageAttachment.uri = str13;
                                                inboxMessageAttachment.attachmentId = str14;
                                                inboxMessageAttachment.mimeType = str15;
                                                inboxMessageAttachment.mediaKey = null;
                                                inboxMessageAttachment.encHash = null;
                                                inboxMessageAttachment.decHash = null;
                                                arrayListA0t2.add(inboxMessageAttachment);
                                            }
                                            arrayListA15 = arrayListA0t2;
                                        }
                                        if (C2A7.A0I(messageA0i)) {
                                            zA0I = true;
                                            AdminMessageCta adminMessageCta = messageA0i.A0B;
                                            if (adminMessageCta != null) {
                                                iIntValue = adminMessageCta.A01 != null ? adminMessageCta.A01.intValue() : -1;
                                            }
                                        }
                                        if (messageA0i.A09 != null && (interfaceC22304AjR = messageA0i.A09) != 0 && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null) {
                                            if (c118265hNBG0.A0q() != null) {
                                                strA13 = c118265hNBG0.A0q();
                                            }
                                            if (c118265hNBG0.AyI() != null && c118265hNBG0.AyI().A0x() != null && (strA15 = AbstractC165607oQ.A15(c118265hNBG0.AyI().A0x())) != null && !strA15.isEmpty()) {
                                                String strA0m3 = ((HT4) interfaceC22304AjR).A0m() != null ? ((HT4) interfaceC22304AjR).A0m() : "";
                                                InboxMessageAttachment inboxMessageAttachment2 = new InboxMessageAttachment();
                                                inboxMessageAttachment2.type = 1;
                                                inboxMessageAttachment2.uri = strA15;
                                                inboxMessageAttachment2.attachmentId = strA0m3;
                                                inboxMessageAttachment2.mimeType = "";
                                                inboxMessageAttachment2.mediaKey = null;
                                                inboxMessageAttachment2.encHash = null;
                                                inboxMessageAttachment2.decHash = null;
                                                arrayListA15 = ECG.A15(inboxMessageAttachment2);
                                            }
                                        }
                                        StellaInboxMessage stellaInboxMessage = new StellaInboxMessage();
                                        stellaInboxMessage.mid = str12;
                                        stellaInboxMessage.prevMid = null;
                                        stellaInboxMessage.type = strName;
                                        stellaInboxMessage.senderName = str11;
                                        stellaInboxMessage.senderId = str10;
                                        stellaInboxMessage.timestamp = j3;
                                        stellaInboxMessage.content = strA13;
                                        stellaInboxMessage.isAdminMessage = zA0I;
                                        stellaInboxMessage.adminMessageContentSubTypeId = iIntValue;
                                        stellaInboxMessage.attachments = arrayListA15;
                                        stellaInboxMessage.messageDelivery = null;
                                        arrayListA0t.add(stellaInboxMessage);
                                    } catch (IndexOutOfBoundsException e) {
                                        C18960nH.A0H(C32194F4t.__redex_internal_original_name, "Thread index out of bounds, stopping processing", e);
                                    }
                                }
                                arrayListA0t.size();
                                StellaInboxMessage[] stellaInboxMessageArr = (StellaInboxMessage[]) arrayListA0t.toArray(new StellaInboxMessage[arrayListA0t.size()]);
                                FbUserSession fbUserSession9 = (FbUserSession) this.A02;
                                C271918d c271918dA00 = C271918d.A00(69554);
                                ImmutableList immutableListA00 = ((C209239xC) c271918dA00.get()).A00(fbUserSession9, threadSummary4);
                                C1CL.A02(fbUserSession9);
                                String str16 = C1CL.A02(fbUserSession9).mUserId;
                                ThreadKey threadKey6 = threadSummary4.A0i;
                                String strA0n = AbstractC93744aC.A0n(threadKey6);
                                String str17 = threadSummary4.A1s;
                                c271918dA00.get().getClass();
                                String[] strArrA1b = C18O.A1b((AbstractCollection) immutableListA00.get(0), 0);
                                c271918dA00.get().getClass();
                                String[] strArrA1b2 = C18O.A1b((AbstractCollection) immutableListA00.get(1), 0);
                                boolean zA1L = threadKey6.A1L();
                                boolean zA19 = threadKey6.A19();
                                long j4 = threadSummary4.A0O;
                                StellaInboxThread stellaInboxThread = new StellaInboxThread();
                                stellaInboxThread.threadId = strA0n;
                                stellaInboxThread.threadName = str17;
                                stellaInboxThread.messageList = stellaInboxMessageArr;
                                stellaInboxThread.participantIds = strArrA1b;
                                stellaInboxThread.participantNames = strArrA1b2;
                                stellaInboxThread.isE2ee = zA19;
                                stellaInboxThread.isGroup = zA1L;
                                stellaInboxThread.isMuted = false;
                                stellaInboxThread.viewerId = str16;
                                stellaInboxThread.unreadCount = j4;
                                try {
                                    ((AbstractC62992t9) this.A03).set(GSH.success(((C47P) c32194F4t.A01.get()).A0T(stellaInboxThread)));
                                    return;
                                } catch (IOException e2) {
                                    C18960nH.A0Q(C32194F4t.__redex_internal_original_name, e2, "Failed to convert threads to JSON string");
                                    GSH.A02(FN3.A0D, (AbstractC62992t9) this.A03);
                                    return;
                                }
                            }
                            str = C32194F4t.__redex_internal_original_name;
                            str2 = "No thread summary available";
                        }
                        C18960nH.A0F(str, str2);
                        abstractC62992t9 = (AbstractC62992t9) this.A03;
                        fn3 = FN3.A0D;
                        GSH.A02(fn3, abstractC62992t9);
                        return;
                    }
                    str3 = C32194F4t.__redex_internal_original_name;
                    str4 = "Result data returned null";
                }
                C18960nH.A0F(str3, str4);
                abstractC62992t9 = (AbstractC62992t9) this.A03;
                fn3 = FN3.A0X;
                GSH.A02(fn3, abstractC62992t9);
                return;
            case 13:
                C34820Gfu.A01(this.A01);
                ((C34203GCg) AbstractC165617oR.A0o(this.A02)).A01((Context) this.A00, (DialogInterface.OnClickListener) this.A03, ThreadKey.A0a(ECI.A0O((ThreadSummary) obj)), false);
                return;
            default:
                Contact contact = (Contact) obj;
                if (contact == null) {
                    ((AbstractC62992t9) this.A03).setException(AnonymousClass001.A0T("Unable to fetch contact for deletion."));
                    CallerContext callerContext = C34645Gcx.A03;
                    return;
                }
                AbstractC62992t9 abstractC62992t92 = (AbstractC62992t9) this.A03;
                C34645Gcx c34645Gcx = (C34645Gcx) this.A00;
                Context context7 = (Context) this.A01;
                FbUserSession fbUserSession10 = (FbUserSession) this.A02;
                CallerContext callerContext2 = C34645Gcx.A03;
                DeleteContactParams deleteContactParams = new DeleteContactParams();
                deleteContactParams.A00 = contact;
                Bundle bundleA07 = ECG.A07();
                bundleA07.putParcelable(AbstractC165597oP.A00(502), deleteContactParams);
                C1ER c1erA00 = C1EO.A00(bundleA07, fbUserSession10, CallerContext.A00(context7), c34645Gcx.A01, C18M.A00(396), 1331850481);
                c1erA00.A05(new C34820Gfu(context7, 2132020777));
                C1EZ c1ezA00 = C1ER.A00(c1erA00, true);
                C1E6.A0E(new EZ5(c34645Gcx, 12), c1ezA00, c34645Gcx.A02);
                abstractC62992t92.setFuture(c1ezA00);
                return;
        }
    }
}
