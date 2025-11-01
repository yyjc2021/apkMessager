package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableSet;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class A1O {
    public static final A1O A00 = new A1O();

    /* JADX WARN: Removed duplicated region for block: B:28:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0154 A[LOOP:1: B:13:0x009b->B:42:0x0154, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0171 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ImmutableList A00(Context context, FbUserSession fbUserSession, MessagesCollection messagesCollection, ThreadSummary threadSummary) {
        boolean z;
        Boolean boolValueOf;
        UserKey userKey;
        User userA00;
        if (messagesCollection != null) {
            ImmutableList immutableList = messagesCollection.A01;
            if (!immutableList.isEmpty()) {
                C6HM c6hm = (C6HM) AbstractC272018e.A07(context, 66811);
                C60Y c60y = new C60Y(messagesCollection, threadSummary, C60Q.A03, null, C33901cz.A01, null, 0, false, false);
                RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
                C24750yX.A0C(regularImmutableSet);
                List listA05 = c6hm.A05(context, fbUserSession, null, threadSummary, null, c60y, null, AbstractC84663wf.A02, C18N.A0c(), C18N.A0c(), immutableList, C18N.A0c(), regularImmutableSet, regularImmutableSet, 0L, false, messagesCollection.A03, true, false, false, false, false, false, false);
                LinkedList linkedList = new LinkedList();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : listA05) {
                    if (obj instanceof C181488gO) {
                        arrayListA0t.add(obj);
                    }
                }
                linkedList.addAll(arrayListA0t);
                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 66829);
                ImmutableList.Builder builder = ImmutableList.builder();
                int i = 0;
                for (Object obj2 : linkedList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC16250gj.A1L();
                    } else {
                        C181488gO c181488gO = (C181488gO) obj2;
                        C273418w c273418wA00 = C273518x.A00(101072);
                        C27791Ba.A02(context, 68367);
                        if (!C182088hX.A00(threadSummary)) {
                            z = false;
                            C8YU c8yu = C8YU.A02;
                            C8YU c8yu2 = c181488gO.A04;
                            C24750yX.A0B(c8yu2);
                            C8YV c8yvA00 = AbstractC202619jI.A00(c8yu2);
                            c8yvA00.A03("isUsedInPinnedMessagesV2ListRendering", true);
                            C8YU c8yuA00 = c8yvA00.A00();
                            C8Z6 c8z6 = new C8Z6(c181488gO);
                            c8z6.A0M = !c181488gO.A0a ? context.getString(2132030544) : c181488gO.A0Q;
                            c8z6.A0e = false;
                            c8z6.A0F = C0RG.A00;
                            c8z6.A04 = c8yuA00;
                            c8z6.A0a = false;
                            C5QF c5qf = new C5QF(c181488gO.A03);
                            boolValueOf = Boolean.valueOf(z);
                            c5qf.A1G = boolValueOf;
                            if (boolValueOf == null) {
                                c8z6.A03 = AbstractC93734aB.A0g(c5qf);
                                C181488gO c181488gO2 = new C181488gO(c8z6);
                                C201649hY c201649hY = new C201649hY();
                                c201649hY.A00 = c181488gO2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                builder.add((Object) c201649hY);
                                i = i2;
                            } else {
                                C2N6.A07(boolValueOf, "shouldHideMessageForViewer");
                            }
                        } else if (ThreadKey.A0a(threadSummary.A0i)) {
                            GLG glg = (GLG) C273418w.A0D(c273418wA00);
                            if (GLG.A00(glg, false) && C18N.A1X(AbstractC93744aC.A0L(glg.A00), 36319179758845019L)) {
                                ParticipantInfo participantInfo = c181488gO.A03.A0L;
                                if (participantInfo != null && (userKey = participantInfo.A0G) != null && (userA00 = ((C48332Ba) C273418w.A0D(((C199869cb) C273418w.A0D(c273418wA02)).A01)).A00(userKey)) != null) {
                                    z = true;
                                    if (userA00.A02() == C2MA.NOT_BLOCKED) {
                                    }
                                    C8YU c8yu3 = C8YU.A02;
                                    C8YU c8yu22 = c181488gO.A04;
                                    C24750yX.A0B(c8yu22);
                                    C8YV c8yvA002 = AbstractC202619jI.A00(c8yu22);
                                    c8yvA002.A03("isUsedInPinnedMessagesV2ListRendering", true);
                                    C8YU c8yuA002 = c8yvA002.A00();
                                    C8Z6 c8z62 = new C8Z6(c181488gO);
                                    c8z62.A0M = !c181488gO.A0a ? context.getString(2132030544) : c181488gO.A0Q;
                                    c8z62.A0e = false;
                                    c8z62.A0F = C0RG.A00;
                                    c8z62.A04 = c8yuA002;
                                    c8z62.A0a = false;
                                    C5QF c5qf2 = new C5QF(c181488gO.A03);
                                    boolValueOf = Boolean.valueOf(z);
                                    c5qf2.A1G = boolValueOf;
                                    if (boolValueOf == null) {
                                    }
                                }
                            }
                        }
                    }
                    throw C0RU.createAndThrow();
                }
                return C1C4.A01(builder);
            }
        }
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0F(immutableListM410of);
        return immutableListM410of;
    }
}
