package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.user.model.UserKey;
import com.google.android.material.appbar.AppBarLayout;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.8se */
/* loaded from: classes5.dex */
public final class C187828se implements E8H {

    /* renamed from: $t */
    public final int f536$t;
    public final Object A00;

    public C187828se(Object obj, int i) {
        this.f536$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.E8H
    public void Buc() {
        UserKey userKey;
        String strA02;
        ThreadSummary threadSummary;
        C273418w c273418w;
        switch (this.f536$t) {
            case 0:
                C136036Zi c136036Zi = (C136036Zi) this.A00;
                C135966Zb c135966Zb = c136036Zi.A0G;
                C273418w.A0G(c136036Zi.A0D);
                boolean zA1W = C18O.A1W(c136036Zi.A06, C0RG.A01);
                ThreadSummary threadSummary2 = c136036Zi.A05;
                ThreadKey threadKey = threadSummary2 != null ? threadSummary2.A0i : null;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1053));
                if (c62112rgA0A.isSampled()) {
                    if (threadKey != null) {
                        C193369An c193369An = new C193369An();
                        AbstractC93764aE.A0s(c193369An, threadKey, C18O.A0g(threadKey));
                        c193369An.A01(A5z.A00(threadKey), "type");
                        c62112rgA0A.A7h(c193369An, "thread");
                    }
                    c62112rgA0A.A5N(AbstractC93724aA.A00(1247), Boolean.valueOf(zA1W));
                    c62112rgA0A.Beo();
                }
                C6SR c6sr = c135966Zb.A00;
                if (C6SR.A03(c6sr).A01 == null || C6SR.A03(c6sr).A01.A03) {
                    c6sr.A2d.get();
                    C158017b4.A01(c6sr.A0y, r1.A0Q.size() - 1);
                    AppBarLayout appBarLayout = c6sr.A0q.A02.A06;
                    if (appBarLayout != null) {
                        appBarLayout.A03 = 14;
                        appBarLayout.requestLayout();
                        return;
                    }
                    return;
                }
                c6sr.A2d.get();
                C135996Ze c135996Ze = c6sr.A0t;
                InterfaceC163737kw interfaceC163737kw = c6sr.A0u;
                C24750yX.A0G(interfaceC163737kw, 1);
                if (c135996Ze != null) {
                    c135996Ze.A0B.A09 = true;
                    interfaceC163737kw.BeN();
                    return;
                }
                return;
            case 1:
                C136016Zg c136016Zg = (C136016Zg) this.A00;
                C6ZZ c6zz = c136016Zg.A0E;
                C0M4 c0m4A0I = AbstractC165607oQ.A0I(c136016Zg.A0B);
                ThreadSummary threadSummary3 = c136016Zg.A05;
                ThreadKey threadKey2 = threadSummary3 != null ? threadSummary3.A0i : null;
                int i = c136016Zg.A01;
                Set set = c136016Zg.A0F;
                String str = c136016Zg.A06;
                long j = c136016Zg.A02;
                C18O.A1M(set, 3, str);
                C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), "messenger_unopened_content_pill_click");
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("message", C18N.A0l(i));
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (c62112rgA0A2.isSampled()) {
                    if (threadKey2 != null && !mapA0w.isEmpty()) {
                        AbstractC165637oT.A19(c62112rgA0A2, threadKey2);
                        AbstractC93734aB.A1K(A5z.A00(threadKey2), c62112rgA0A2);
                        c62112rgA0A2.A7f("pill_id", str);
                        c62112rgA0A2.A5q(C9ZV.UNOPENED_CONTENT_PILL_FORMAT_NUM_TYPE, "pill_content_type");
                        c62112rgA0A2.A6Z("content_type_with_count", mapA0w);
                        AbstractC165647oU.A12(c62112rgA0A2, arrayListA0t, set.size());
                        c62112rgA0A2.A7f("anchor_message_id", String.valueOf(j));
                        c62112rgA0A2.A7f("anchor_message_content_type", "message");
                        c62112rgA0A2.Beo();
                    }
                    arrayListA0t.clear();
                }
                A5z a5z = (A5z) c0m4A0I.get();
                ThreadSummary threadSummary4 = c136016Zg.A05;
                a5z.A05(threadSummary4 != null ? threadSummary4.A0i : null, c136016Zg.A06, set, c136016Zg.A01);
                C6SR c6sr2 = c6zz.A00;
                ImmutableSet immutableSet = C6SR.A4C;
                ((C158017b4) c6sr2.A2d.get()).A02(c6sr2.A0t, c6sr2.A0u, c6sr2.A0y);
                return;
            case 2:
                C136026Zh c136026Zh = (C136026Zh) this.A00;
                threadSummary = c136026Zh.A00;
                if (threadSummary != null) {
                    c273418w = c136026Zh.A05;
                    break;
                } else {
                    return;
                }
            case 3:
                UnopenedContentPillController unopenedContentPillController = (UnopenedContentPillController) this.A00;
                A5z jumpPillLogger = unopenedContentPillController.getJumpPillLogger();
                FbUserSession fbUserSession = unopenedContentPillController.fbUserSession;
                ThreadSummary threadSummary5 = unopenedContentPillController.threadSummaryLocal;
                ThreadKey threadKey3 = threadSummary5 != null ? threadSummary5.A0i : null;
                ImmutableList immutableList = unopenedContentPillController.unreadMessagesCollection;
                String str2 = unopenedContentPillController.pillId;
                if (str2 != null) {
                    C24750yX.A0G(fbUserSession, 0);
                    C62112rg c62112rgA0A3 = C18O.A0A(AbstractC93754aD.A0K(), "messenger_unopened_content_pill_click");
                    if (c62112rgA0A3.isSampled() && immutableList != null) {
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                        int size = immutableList.size();
                        while (true) {
                            size--;
                            if (-1 < size) {
                                Message message = (Message) immutableList.get(size);
                                if (message.A04() == C2A9.A0N && (strA02 = A5z.A02(message, jumpPillLogger)) != null) {
                                    A5z.A03(message, jumpPillLogger, strA02, arrayListA0t2, linkedHashMapA10);
                                }
                                ParticipantInfo participantInfo = message.A0L;
                                if (participantInfo != null && (userKey = participantInfo.A0G) != null) {
                                    linkedHashSetA1B.add(userKey);
                                }
                            } else {
                                if (threadKey3 != null && !linkedHashMapA10.isEmpty()) {
                                    AbstractC165637oT.A19(c62112rgA0A3, threadKey3);
                                    AbstractC93734aB.A1K(A5z.A00(threadKey3), c62112rgA0A3);
                                    c62112rgA0A3.A7f("pill_id", str2);
                                    c62112rgA0A3.A5q(A5z.A01(linkedHashMapA10), "pill_content_type");
                                    c62112rgA0A3.A6Z("content_type_with_count", linkedHashMapA10);
                                    AbstractC165647oU.A12(c62112rgA0A3, arrayListA0t2, linkedHashSetA1B.size());
                                    c62112rgA0A3.A7f("anchor_message_id", (String) arrayListA0t2.get(0));
                                    c62112rgA0A3.A7f("anchor_message_content_type", jumpPillLogger.A00);
                                    c62112rgA0A3.Beo();
                                }
                                arrayListA0t2.clear();
                                linkedHashSetA1B.clear();
                                jumpPillLogger.A00 = "";
                            }
                        }
                    }
                    A5z jumpPillLogger2 = unopenedContentPillController.getJumpPillLogger();
                    FbUserSession fbUserSession2 = unopenedContentPillController.fbUserSession;
                    ThreadSummary threadSummary6 = unopenedContentPillController.threadSummaryLocal;
                    ThreadKey threadKey4 = threadSummary6 != null ? threadSummary6.A0i : null;
                    ImmutableList immutableList2 = unopenedContentPillController.unreadMessagesCollection;
                    String str3 = unopenedContentPillController.pillId;
                    if (str3 != null) {
                        jumpPillLogger2.A04(fbUserSession2, threadKey4, immutableList2, str3);
                        InterfaceC21983Adg interfaceC21983Adg = unopenedContentPillController.callback;
                        if (interfaceC21983Adg != null) {
                            interfaceC21983Adg.Buc();
                        }
                        unopenedContentPillController.pillDismissedByUserAction = true;
                        unopenedContentPillController.hide();
                        return;
                    }
                }
                C24750yX.A0O("pillId");
                throw C0RU.createAndThrow();
            case 4:
                InterfaceC21983Adg interfaceC21983Adg2 = ((UnopenedContentPillController) this.A00).callback;
                if (interfaceC21983Adg2 != null) {
                    interfaceC21983Adg2.Buc();
                    return;
                }
                return;
            default:
                C136046Zj c136046Zj = (C136046Zj) this.A00;
                threadSummary = c136046Zj.A01;
                if (threadSummary != null) {
                    c273418w = c136046Zj.A07;
                    break;
                } else {
                    return;
                }
        }
        C273418w.A0G(c273418w);
        C24750yX.A0C(threadSummary.A0i);
    }
}
