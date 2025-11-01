package p000X;

import android.content.res.Resources;
import android.os.RemoteException;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.WindowManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.chatheads.view.bubble.BubbleView;
import com.facebook.messaging.chatheads.ipc.ChatHeadMessageNotification;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.p070ui.text.MultilineEllipsizeTextView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.secure.secrettypes.SecretString;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tna */
/* loaded from: classes11.dex */
public final class C59393Tna implements C4LW {

    /* renamed from: $t */
    public final int f3423$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C59393Tna(int i, Object obj, Object obj2, Object obj3) {
        this.f3423$t = i;
        this.A02 = obj2;
        this.A01 = obj3;
        this.A00 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f3423$t) {
            case 0:
                break;
            case 1:
                if (!(th instanceof CancellationException)) {
                    C56319S0n c56319S0n = (C56319S0n) this.A00;
                    int i = C56319S0n.A1m;
                    c56319S0n.A0T.softReport("ChatHeadWindowManager", "popupChatHeadInternal failed", th);
                }
                C56319S0n c56319S0n2 = (C56319S0n) this.A00;
                int i2 = C56319S0n.A1m;
                c56319S0n2.A13.A01(c56319S0n2.A0L, ((ChatHeadMessageNotification) this.A01).A02, "failed_to_pop_up_chat_head");
                break;
            case 2:
                if (!(th instanceof CancellationException)) {
                    C56319S0n c56319S0n3 = (C56319S0n) this.A00;
                    int i3 = C56319S0n.A1m;
                    c56319S0n3.A0T.softReport("ChatHeadWindowManager", "springChatHeadInFromSide failed", th);
                }
                ((AbstractC62992t9) this.A02).set(this.A01);
                break;
            default:
                C58382TCi c58382TCi = (C58382TCi) this.A01;
                String message = th.getMessage();
                ((TCC) this.A00).A00.get();
                String strA02 = ((C46980MZa) C1C7.A04((AnonymousClass473) this.A02, 132734)).A02();
                U8U u8u = c58382TCi.A00;
                C56665SNw c56665SNw = new C56665SNw(c58382TCi.A01);
                c56665SNw.A00 = 1;
                c56665SNw.A02 = message;
                c56665SNw.A01 = strA02;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                u8u.AOu(c56665SNw);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:175:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x02ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws Resources.NotFoundException {
        ChatHeadMessageNotification chatHeadMessageNotification;
        Message message;
        FbUserSession fbUserSession;
        String quantityString;
        FbUserSession fbUserSession2;
        ThreadSummary threadSummaryA05;
        int iA01;
        int iA02;
        Integer num;
        ParticipantInfo participantInfoA00;
        C2M9 c2m9;
        String str;
        switch (this.f3423$t) {
            case 0:
                ThreadKey threadKey = (ThreadKey) obj;
                if (threadKey != null && threadKey.A12()) {
                    C113665Uw c113665Uw = (C113665Uw) this.A02;
                    ConcurrentMap concurrentMap = c113665Uw.A09;
                    ThreadKey threadKey2 = (ThreadKey) this.A01;
                    concurrentMap.put(threadKey2.toString(), threadKey);
                    c113665Uw.A08.put(threadKey.toString(), threadKey2);
                    C273418w.A0G(c113665Uw.A01);
                    if (C18N.A1V(C1DO.A07, C1CO.A0A(this.A00), 2342159457375628410L)) {
                        C112695Px c112695Px = (C112695Px) C273418w.A0D(c113665Uw.A05);
                        FbUserSession fbUserSessionA05 = C273418w.A05(c113665Uw.A02);
                        C24750yX.A0G(fbUserSessionA05, 2);
                        C4uf c4uf = (C4uf) C1C7.A03(c112695Px.A03.A00.A00, fbUserSessionA05, 49198);
                        Set set = (Set) c4uf.A03(AbstractC104354uk.A01(threadKey2));
                        if (set != null && !set.isEmpty()) {
                            c4uf.A05(AbstractC104354uk.A01(threadKey), set);
                            break;
                        }
                    }
                }
                break;
            case 1:
                EGS egs = (EGS) obj;
                C56319S0n c56319S0n = (C56319S0n) this.A00;
                int i = C56319S0n.A1m;
                if (!c56319S0n.A1e) {
                    if (C56319S0n.A14(c56319S0n, false)) {
                        str = "should_hide_chat_heads";
                    } else if (!c56319S0n.A1g) {
                        chatHeadMessageNotification = (ChatHeadMessageNotification) this.A01;
                        message = chatHeadMessageNotification.A02;
                        if (AbstractC29281Ij.A0A(message.A1w) && AbstractC29281Ij.A0A(message.A0F().A00)) {
                            C63I c63i = c56319S0n.A13;
                            fbUserSession = c56319S0n.A0L;
                            c63i.A01(fbUserSession, message, "lack_message_data");
                        } else {
                            S3O s3o = c56319S0n.A1C;
                            if (s3o == null || egs == null || !Objects.equal(egs, s3o.A01())) {
                                if (C4IA.A03(message)) {
                                    C24750yX.A0G(c56319S0n.A0L, 0);
                                    if (C18N.A1X(C1CO.A03(), 72343677514557570L)) {
                                        str = "unsent_message_in_chat_head";
                                    }
                                }
                                C5PQ c5pq = c56319S0n.A1N;
                                fbUserSession = c56319S0n.A0L;
                                int size = c56319S0n.A19.A04.size();
                                boolean z = c56319S0n.A1g;
                                int i2 = c56319S0n.A05;
                                C24750yX.A0G(fbUserSession, 0);
                                if (C18N.A1X(C1CO.A08(), 36323629343986021L)) {
                                    TTn tTn = new TTn(fbUserSession, C5PQ.A00(c5pq), ECE.A00(579), "message_arrival");
                                    TTn.A00(tTn, size, i2, z);
                                    tTn.A05("message_id", message.A1f);
                                    tTn.A04(message.A0V);
                                    tTn.A03();
                                }
                                if (AbstractC56224RyX.A1R()) {
                                    LCG lcg = (LCG) C273418w.A0D(c5pq.A00);
                                    ThreadKey threadKey3 = message.A0V;
                                    C2R7 c2r7A00 = S1Y.A00(threadKey3 == null ? ImmutableList.m410of() : ImmutableList.m411of((Object) threadKey3), "message");
                                    AbstractC56224RyX.A0q(c2r7A00, size, i2, z);
                                    c2r7A00.A0E("message_id", message.A1f);
                                    c2r7A00.A0E(C18M.A00(32), "chat_heads");
                                    if (C18960nH.A01.BYv(2)) {
                                        C2R7.A01(c2r7A00);
                                    }
                                    lcg.A00.A03(c2r7A00);
                                }
                                C63I c63i2 = c56319S0n.A13;
                                C82913sv c82913sv = (C82913sv) C273418w.A0D(c63i2.A00);
                                ThreadKey threadKey4 = message.A0V;
                                String str2 = message.A1f;
                                C82913sv.A01(threadKey4, c82913sv, C0RG.A05, str2 != null ? C4IP.A00(str2) : null, str2, null);
                                c63i2.A01.Bet("chat_head", AbstractC10760Rg.A0Z("Chat Heads rendered, msgId: ", str2));
                                ThreadKey threadKey5 = (ThreadKey) this.A02;
                                if (c56319S0n.A1Q.A05() && !c56319S0n.A1F.A02) {
                                    if (!message.A28) {
                                        quantityString = null;
                                        C183868ky c183868ky = (C183868ky) C1C7.A04(c56319S0n.A0L, 115408);
                                        SecretString secretStringA0F = message.A0F();
                                        C24750yX.A0C(secretStringA0F);
                                        SpannableStringBuilder spannableStringBuilderA01 = C183868ky.A01(c183868ky, message, C183868ky.A02(c183868ky, message, secretStringA0F, quantityString), false);
                                        fbUserSession2 = c183868ky.A02;
                                        threadSummaryA05 = ((C36611i3) AbstractC29061Hl.A06(fbUserSession2, 16671)).A05(threadKey4);
                                        if (threadSummaryA05 != null && (threadKey4 == null || ((c2m9 = threadKey4.A06) != C2M9.A0M && c2m9 != C2M9.A02))) {
                                            AbstractC29061Hl.A06(fbUserSession2, 16774);
                                            participantInfoA00 = C2NJ.A00(message, threadSummaryA05);
                                            if (participantInfoA00 != null) {
                                                String strA08 = ((C36611i3) AbstractC29061Hl.A06(fbUserSession2, 16671)).A08(participantInfoA00, threadKey4);
                                                String str3 = participantInfoA00.A0A.A00;
                                                String str4 = secretStringA0F.A00;
                                                if (str3 != null && str4 != null && !str4.startsWith(str3) && (strA08 == null || !str4.startsWith(strA08))) {
                                                    String string = c183868ky.A01.getResources().getString(2132034195, c183868ky.A06(participantInfoA00, threadKey4), "");
                                                    C24750yX.A0C(string);
                                                    spannableStringBuilderA01 = SpannableStringBuilder.valueOf(TextUtils.concat(string, spannableStringBuilderA01));
                                                    spannableStringBuilderA01.setSpan(new StyleSpan(1), 0, string.length(), 33);
                                                }
                                            }
                                        }
                                        if (!c56319S0n.A1g) {
                                            try {
                                                SAC sac = c56319S0n.A0Q;
                                                if (sac == null) {
                                                    SAC sac2 = new SAC();
                                                    c56319S0n.A0Q = sac2;
                                                    C56628SMg c56628SMg = new C56628SMg(c56319S0n.A0E);
                                                    Preconditions.checkState(AnonymousClass001.A1T(((AbstractC57339Sle) sac2).A01));
                                                    ((AbstractC57339Sle) sac2).A01 = c56628SMg;
                                                    View.OnLayoutChangeListener onLayoutChangeListener = sac2.A02;
                                                    c56628SMg.A03 = onLayoutChangeListener;
                                                    c56628SMg.addOnLayoutChangeListener(onLayoutChangeListener);
                                                    SAC sac3 = c56319S0n.A0Q;
                                                    ((C56628SMg) ((AbstractC57339Sle) sac3).A01).A02 = c56319S0n.A0J;
                                                    sac3.A01();
                                                    sac = c56319S0n.A0Q;
                                                }
                                                c56319S0n.A15.A02(c56319S0n.A0L);
                                                if (c56319S0n.A00 > 0.5f) {
                                                    iA01 = (C56319S0n.A05(c56319S0n) - C56319S0n.A01(c56319S0n)) - c56319S0n.A04;
                                                    iA02 = C56319S0n.A02(c56319S0n);
                                                    num = C0RG.A00;
                                                } else {
                                                    iA01 = C56319S0n.A01(c56319S0n);
                                                    iA02 = C56319S0n.A02(c56319S0n);
                                                    num = C0RG.A01;
                                                }
                                                Resources resources = c56319S0n.A0E.getResources();
                                                int dimensionPixelSize = iA01 + resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19008b);
                                                int dimensionPixelSize2 = iA02 + resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190008) + (c56319S0n.A03 / 2);
                                                C56628SMg c56628SMg2 = (C56628SMg) ((AbstractC57339Sle) sac).A01;
                                                if (num != c56628SMg2.A09 || sac.A00 != dimensionPixelSize || sac.A01 != dimensionPixelSize2) {
                                                    sac.A00 = dimensionPixelSize;
                                                    sac.A01 = dimensionPixelSize2;
                                                    c56628SMg2.A0W(num);
                                                    SAC.A00(sac);
                                                }
                                                C56628SMg c56628SMg3 = (C56628SMg) ((AbstractC57339Sle) sac).A01;
                                                c56628SMg3.A05 = threadKey5;
                                                MultilineEllipsizeTextView multilineEllipsizeTextView = c56628SMg3.A0G;
                                                multilineEllipsizeTextView.A04 = spannableStringBuilderA01;
                                                multilineEllipsizeTextView.setContentDescription(spannableStringBuilderA01);
                                                MultilineEllipsizeTextView.A02(multilineEllipsizeTextView);
                                                MultilineEllipsizeTextView multilineEllipsizeTextView2 = c56628SMg3.A0H;
                                                multilineEllipsizeTextView2.A04 = spannableStringBuilderA01;
                                                multilineEllipsizeTextView2.setContentDescription(spannableStringBuilderA01);
                                                MultilineEllipsizeTextView.A02(multilineEllipsizeTextView2);
                                                ListenableFuture listenableFutureA0V = ((C56628SMg) ((AbstractC57339Sle) sac).A01).A0V();
                                                BubbleView bubbleView = c56319S0n.A0S;
                                                C0CO.A02(bubbleView);
                                                C4GG c4ggA0p = AbstractC36437HSs.A0p(bubbleView.A0M.values());
                                                while (c4ggA0p.hasNext()) {
                                                    c4ggA0p.next();
                                                }
                                                listenableFutureA0V.addListener(new Tt8(bubbleView), C1E5.A01);
                                                ((C56628SMg) ((AbstractC57339Sle) sac).A01).A04 = new C58329TAd(c56319S0n);
                                                ((C875645t) c56319S0n.A0c.get()).A03(AbstractC90444Ka.A04);
                                            } catch (RemoteException | WindowManager.BadTokenException e) {
                                                StringBuilder sbA0n = AnonymousClass001.A0n("Failed to add chat head text bubble window");
                                                sbA0n.append(": ");
                                                sbA0n.append(e);
                                                sbA0n.append(":\n\n");
                                                for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                                                    AnonymousClass001.A1H(sbA0n, stackTraceElement);
                                                    sbA0n.append("\n");
                                                }
                                                String string2 = sbA0n.toString();
                                                C18960nH.A02(C56319S0n.class, string2);
                                                c56319S0n.A0T.DBI("T2190668:wm_ex_add_text_bubble", string2);
                                            }
                                        }
                                    } else if (!C18N.A1X(C1CO.A03(), 72343677515475083L)) {
                                        C24750yX.A0G(c56319S0n.A0L, 0);
                                        if (C18N.A1X(C1CO.A03(), 72343677515409546L)) {
                                            quantityString = c56319S0n.A0E.getResources().getQuantityString(R.plurals._name_removed__res_0x7f1200d3, 1, AnonymousClass001.A1Z(1));
                                        }
                                        C183868ky c183868ky2 = (C183868ky) C1C7.A04(c56319S0n.A0L, 115408);
                                        SecretString secretStringA0F2 = message.A0F();
                                        C24750yX.A0C(secretStringA0F2);
                                        SpannableStringBuilder spannableStringBuilderA012 = C183868ky.A01(c183868ky2, message, C183868ky.A02(c183868ky2, message, secretStringA0F2, quantityString), false);
                                        fbUserSession2 = c183868ky2.A02;
                                        threadSummaryA05 = ((C36611i3) AbstractC29061Hl.A06(fbUserSession2, 16671)).A05(threadKey4);
                                        if (threadSummaryA05 != null) {
                                            AbstractC29061Hl.A06(fbUserSession2, 16774);
                                            participantInfoA00 = C2NJ.A00(message, threadSummaryA05);
                                            if (participantInfoA00 != null) {
                                            }
                                        }
                                        if (!c56319S0n.A1g) {
                                        }
                                    }
                                }
                            } else {
                                str = "top_gestured_chat_head";
                            }
                        }
                        if (!C4IA.A03(message)) {
                            C24750yX.A0G(fbUserSession, 0);
                            if (!C18N.A1X(C1CO.A03(), 72343677514557570L)) {
                                if (chatHeadMessageNotification.A04) {
                                    C126535xZ c126535xZ = (C126535xZ) c56319S0n.A0j.get();
                                    Message message2 = chatHeadMessageNotification.A02;
                                    c126535xZ.A03(message2, C56319S0n.A13(c56319S0n, message2.A0V), true);
                                }
                                if (chatHeadMessageNotification.A05) {
                                    ((C126535xZ) c56319S0n.A0j.get()).A01();
                                }
                            }
                        }
                        if (C56319S0n.A13(c56319S0n, (ThreadKey) this.A02)) {
                            C0CO.A02(egs);
                            egs.A0D = true;
                            break;
                        }
                    } else {
                        str = "is_expanded";
                    }
                    C63I c63i3 = c56319S0n.A13;
                    fbUserSession = c56319S0n.A0L;
                    chatHeadMessageNotification = (ChatHeadMessageNotification) this.A01;
                    message = chatHeadMessageNotification.A02;
                    c63i3.A02(fbUserSession, message, str);
                    if (!C4IA.A03(message)) {
                    }
                    if (C56319S0n.A13(c56319S0n, (ThreadKey) this.A02)) {
                    }
                }
                break;
            case 2:
                C56319S0n c56319S0n2 = (C56319S0n) this.A00;
                int i3 = C56319S0n.A1m;
                if (c56319S0n2.A1e) {
                    ((AbstractC62992t9) this.A02).set(null);
                    break;
                } else {
                    C2XC c2xcA09 = C56319S0n.A09(c56319S0n2);
                    if (c2xcA09 != null) {
                        final SettableFuture settableFuture = (SettableFuture) this.A02;
                        final EGS egs2 = (EGS) this.A01;
                        c2xcA09.addListener(new Runnable() { // from class: X.Tum
                            public static final String __redex_internal_original_name = "ChatHeadWindowManager$6$$ExternalSyntheticLambda0";

                            @Override // java.lang.Runnable
                            public final void run() {
                                settableFuture.set(egs2);
                            }
                        }, C1E5.A01);
                        break;
                    }
                }
                break;
            default:
                MQT mqt = (MQT) obj;
                C58382TCi c58382TCi = (C58382TCi) this.A01;
                int i4 = mqt.A00;
                String str5 = mqt.A01;
                ((TCC) this.A00).A00.get();
                String strA02 = ((C46980MZa) C1C7.A04((AnonymousClass473) this.A02, 132734)).A02();
                U8U u8u = c58382TCi.A00;
                C56665SNw c56665SNw = new C56665SNw(c58382TCi.A01);
                c56665SNw.A00 = i4;
                c56665SNw.A02 = str5;
                c56665SNw.A01 = strA02;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                u8u.AOu(c56665SNw);
                break;
        }
    }
}
