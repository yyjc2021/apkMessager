package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.composer.block.CantReplyDialogFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.send.SendError;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.messaging.service.model.NewMessageResult;
import com.facebook.messaging.service.model.SendMessageParams;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Throwables;
import com.google.common.collect.ImmutableList;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes7.dex */
public final class H8K implements C4LW {

    /* renamed from: $t */
    public final int f2034$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public H8K(int i, Object obj, Object obj2, Object obj3) {
        this.f2034$t = i;
        this.A00 = obj3;
        this.A01 = obj;
        this.A02 = obj2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) throws Throwable {
        String message;
        String str;
        Long lA0g;
        AtomicBoolean atomicBoolean;
        switch (this.f2034$t) {
            case 0:
                C5QQ c5qq = (C5QQ) this.A00;
                C868442g c868442g = (C868442g) c5qq.A0a.get();
                FbUserSession fbUserSession = c5qq.A01;
                SendMessageParams sendMessageParams = (SendMessageParams) this.A02;
                Message message2 = sendMessageParams.A05;
                if (c868442g.A02(fbUserSession, message2.A0V)) {
                    G0T g0t = (G0T) c5qq.A0m.get();
                    C24750yX.A0G(th, 2);
                    int iA06 = C18P.A06(message2.A1q);
                    C0M4 c0m4 = g0t.A01.A00;
                    QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c0m4);
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(th.getMessage());
                    sbA0k.append('\n');
                    quickPerformanceLoggerA0W.markerPoint(481235331, iA06, "error", AnonymousClass001.A0b(th.getStackTrace(), sbA0k));
                    C18N.A0W(c0m4).markerEnd(481235331, iA06, (short) 3);
                }
                C82823sl c82823sl = (C82823sl) c5qq.A0R.get();
                Message message3 = (Message) this.A01;
                c82823sl.A0J(message3.A0V, "send_msg_future_fail", message3.A1q);
                if (sendMessageParams.A04 != null) {
                    c5qq.A0F.get();
                    Parcelable.Creator creator = FbTraceNode.CREATOR;
                }
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("sendMessageParams", sendMessageParams);
                bundleA0G.putSerializable("sendMessageException", th);
                C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, CallerContext.A06(C5QQ.class), (BlueServiceOperationFactory) c5qq.A07.get(), "handle_send_result", -1424181671), true);
                C5QQ.A0C(message3, c5qq, th);
                return;
            case 1:
                C18960nH.A0Q(C1073952q.__redex_internal_original_name, th, "Unable to fetch server thread key");
                return;
            case 2:
                C18960nH.A0Q(C1073952q.__redex_internal_original_name, th, "Unable to fetch thread");
                ((AbstractC62992t9) this.A02).set(this.A01);
                return;
            case 3:
                C134776Tz.A06((Message) this.A02, (C134776Tz) this.A00, (Capabilities) this.A01);
                return;
            case 4:
                C24750yX.A0G(th, 0);
                C135646Xp c135646Xp = (C135646Xp) this.A02;
                User user = c135646Xp.A02;
                long jLongValue = (user == null || (str = user.A17) == null || (lA0g = AbstractC18180ln.A0g(str)) == null) ? -1L : lA0g.longValue();
                GDD gddA00 = C135646Xp.A00(c135646Xp);
                String str2 = c135646Xp.A03;
                String str3 = c135646Xp.A0I;
                gddA00.A02("failure", str2, "report_update_ad_context_status", str3, jLongValue);
                C273418w.A07(c135646Xp.A0H).A06(new HBG(c135646Xp));
                GDD gddA002 = C135646Xp.A00(c135646Xp);
                String str4 = c135646Xp.A03;
                String strA0Y = AnonymousClass001.A0Y(th);
                C24750yX.A0C(strA0Y);
                Throwable cause = th.getCause();
                if (cause == null || (message = cause.getMessage()) == null) {
                    message = "Unknown cause";
                }
                Object obj = Throwables.jla;
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                gddA002.A01(str4, jLongValue, strA0Y, message, C24750yX.A03(stringWriter), str3);
                return;
            case 5:
                C24750yX.A0G(th, 0);
                return;
            case 6:
                atomicBoolean = ((G3a) this.A00).A00;
                break;
            default:
                atomicBoolean = ((C34067G3b) this.A00).A00;
                break;
        }
        atomicBoolean.set(false);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws Throwable {
        FetchThreadResult fetchThreadResult;
        MessagesCollection messagesCollection;
        String str;
        Long lA0g;
        HT4 ht4;
        HT4 ht4A0J;
        String strA0t;
        Object obj2;
        HT4 ht4A0J2;
        C40691qE c40691qE;
        String str2;
        Object obj3;
        HT4 ht4A0J3;
        switch (this.f2034$t) {
            case 0:
                NewMessageResult newMessageResult = (NewMessageResult) obj;
                C5QQ c5qq = (C5QQ) this.A00;
                C868442g c868442g = (C868442g) c5qq.A0a.get();
                FbUserSession fbUserSession = c5qq.A01;
                SendMessageParams sendMessageParams = (SendMessageParams) this.A02;
                Message message = sendMessageParams.A05;
                if (c868442g.A02(fbUserSession, message.A0V)) {
                    C273418w.A0C(((G0T) c5qq.A0m.get()).A01).markerEnd(481235331, C18P.A06(message.A1q), (short) 2);
                }
                C82823sl c82823sl = (C82823sl) c5qq.A0R.get();
                Message message2 = (Message) this.A01;
                c82823sl.A0J(message2.A0V, "send_msg_future_ok", message2.A1q);
                if (sendMessageParams.A04 != null) {
                    c5qq.A0F.get();
                    Parcelable.Creator creator = FbTraceNode.CREATOR;
                }
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("sendMessageParams", sendMessageParams);
                bundleA0G.putParcelable("newMessageResult", newMessageResult);
                C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, CallerContext.A06(C5QQ.class), (BlueServiceOperationFactory) c5qq.A07.get(), "handle_send_result", -1098851842), true);
                C5QQ.A0A(message2, c5qq);
                return;
            case 1:
                C1073952q.A05((FbUserSession) this.A01, (C1073952q) this.A00, (String) obj, ((Message) this.A02).A1f);
                return;
            case 2:
                OperationResult operationResult = (OperationResult) obj;
                if (operationResult.success && (fetchThreadResult = (FetchThreadResult) operationResult.A0A()) != null && (messagesCollection = fetchThreadResult.A03) != null) {
                    C4GG it = messagesCollection.A01.iterator();
                    while (it.hasNext()) {
                        Message messageA0h = AbstractC93734aB.A0h(it);
                        Message message3 = (Message) this.A01;
                        if (TextUtils.equals(message3.A1f, messageA0h.A1f)) {
                            ImmutableList immutableList = C1073952q.A0E;
                            ImmutableList immutableList2 = messageA0h.A10;
                            immutableList2.size();
                            AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A02;
                            if (immutableList2.isEmpty()) {
                                messageA0h = message3;
                            }
                            abstractC62992t9.set(messageA0h);
                            return;
                        }
                    }
                }
                ((AbstractC62992t9) this.A02).set(this.A01);
                return;
            case 3:
                List list = (List) obj;
                if (list != null) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((SendError) it2.next()).A00 == 1404006) {
                            C0X0 childFragmentManager = ((C134776Tz) this.A00).A0W.getChildFragmentManager();
                            if (childFragmentManager.A0a("cant_reply_dialog") == null) {
                                C0A7 c0a7A0F = ECF.A0F(childFragmentManager);
                                c0a7A0F.A0R(new CantReplyDialogFragment(), "cant_reply_dialog");
                                c0a7A0F.A07();
                                return;
                            }
                            return;
                        }
                    }
                }
                C134776Tz.A06((Message) this.A02, (C134776Tz) this.A00, (Capabilities) this.A01);
                return;
            case 4:
                C135646Xp c135646Xp = (C135646Xp) this.A02;
                User user = c135646Xp.A02;
                C135646Xp.A00(c135646Xp).A02("success", c135646Xp.A03, "report_update_ad_context_status", c135646Xp.A0I, (user == null || (str = user.A17) == null || (lA0g = AbstractC18180ln.A0g(str)) == null) ? -1L : lA0g.longValue());
                ThreadSummary threadSummary = (ThreadSummary) this.A01;
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                String strA0g = C18O.A0g(threadSummary.A0i);
                C06T c06tA02 = anonymousClass067.A02();
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, strA0g, "thread_id");
                GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "queryParams");
                C1OB c1obA02 = C1O9.A02((FbUserSession) this.A00);
                C84793wt c84793wtA00 = C84793wt.A00(C18O.A0F(graphQlQueryParamSetA0E, new C84783ws(C30930EeJ.class, null, "FBMMessageQuery", null, "fbandroid", null, -1672118037, 0, 125304022L, 125304022L, false, true)).A0N);
                AbstractC93734aB.A1N(c84793wtA00, 529121621636450L);
                C1E6.A0D(new H8A(12), c1obA02.A03(c84793wtA00));
                return;
            case 5:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, C31411EmC.class, 1625514665, 81704070)) != null && (strA0t = ht4A0J.A0t(237331055)) != null && strA0t.length() != 0) {
                    AbstractC165607oQ.A1F(((C33964Fyx) this.A00).A00.A00, AbstractC76803hP.A06(), AbstractC165607oQ.A0D(strA0t));
                }
                C48c c48cA0A = C273418w.A0A(((G1M) this.A02).A00);
                c48cA0A.CkF(AbstractC93744aC.A0N(C28061Ce.A01, AbstractC28041Cc.A0A, "has_nux_query_run", ((FbUserSessionImpl) ((FbUserSession) this.A01)).A02), String.valueOf(Calendar.getInstance().get(6)));
                c48cA0A.commit();
                return;
            case 6:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                G3a g3a = (G3a) this.A00;
                g3a.A00.set(false);
                if (abstractC1519679d2 != null && (obj2 = abstractC1519679d2.A03) != null) {
                    HT4 ht42 = (HT4) obj2;
                    if (ht42.A0L(-153865720, C31610EpZ.class, 498874505) != null && (ht4A0J2 = C18N.A0J(ht42, C31610EpZ.class, -153865720, 498874505)) != null) {
                        Context context = (Context) this.A01;
                        J7H j7h = (J7H) C28231Dh.A01(context, 115202);
                        C18N.A0G().putBoolean(AbstractC36434HSp.A00(45), true);
                        j7h.A00(context, (FbUserSession) this.A02, (C30769Ebg) AbstractC165607oQ.A0H(ht4A0J2, C30769Ebg.class, 1325328393, -1018368739));
                        c40691qE = (C40691qE) g3a.A02.get();
                        str2 = "flex_optout_nux";
                        break;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
                break;
            default:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                C34067G3b c34067G3b = (C34067G3b) this.A00;
                c34067G3b.A00.set(false);
                if (abstractC1519679d3 != null && (obj3 = abstractC1519679d3.A03) != null) {
                    HT4 ht43 = (HT4) obj3;
                    if (ht43.A0L(-640865446, C31613Epc.class, -107229108) != null && (ht4A0J3 = C18N.A0J(ht43, C31613Epc.class, -640865446, -107229108)) != null) {
                        Context context2 = (Context) this.A01;
                        ((J7H) C28231Dh.A01(context2, 115202)).A00(context2, (FbUserSession) this.A02, (C30769Ebg) AbstractC165607oQ.A0H(AbstractC165647oU.A0K(ht4A0J3, C31614Epd.class, -837729363, -28055390), C30769Ebg.class, 1325328393, -1018368739));
                        c40691qE = (C40691qE) c34067G3b.A02.get();
                        str2 = "autoflex_jumpstart_nux";
                        break;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
                break;
        }
        c40691qE.A01(str2);
    }
}
