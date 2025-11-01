package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.aibot.plugins.core.quickpromotion.AISummoningThreadViewQPTriggerContextAttributes;
import com.facebook.messaging.friending.plugins.friending.attributes.ThreadViewFriendingQpTriggerContextAttributes;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.plugins.quickpromotion.attributes.ThreadViewPublicChatsQpTriggerContextAttributes;
import com.facebook.messaging.threadview.plugins.quickpromotion.attributes.ThreadViewCoreQpTriggerContextAttributes;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.7zW */
/* loaded from: classes5.dex */
public abstract class AbstractC171537zW {
    public static final C0GK A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, Map map) {
        Map mapA0D;
        int size;
        Capabilities capabilities;
        Map mapBuild;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(context, 3);
        C171557zY c171557zY = ((C171547zX) C1Y5.A00("com_facebook_messaging_quickpromotion_plugins_interfaces_threadviewattributes_ThreadViewQpTriggerContextAttributesAmenderInterfaceSpec", "All", new Object[]{fbUserSession, context, threadSummary})).A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c171557zY.A0F;
        c1ye.A05("messaging.quickpromotion.threadviewattributes.ThreadViewQpTriggerContextAttributesAmenderInterfaceSpec", "getTriggerContextAttributes");
        try {
            ArrayList arrayList = new ArrayList(C171557zY.A00(c171557zY));
            try {
                if (C171557zY.A08(c171557zY)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.threadview.quickpromotion.attributes.ThreadViewCoreQpTriggerContextAttributes", "getTriggerContextAttributes");
                    try {
                        ThreadViewCoreQpTriggerContextAttributes threadViewCoreQpTriggerContextAttributes = c171557zY.A05;
                        ThreadSummary threadSummary2 = threadViewCoreQpTriggerContextAttributes.A01;
                        if (threadSummary2 == null) {
                            mapBuild = C05A.A0E();
                        } else {
                            ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
                            builder.put("is_viewer_group_creator", String.valueOf(threadSummary2.A2a));
                            builder.put("thread_last_activity_timestamp_ms", String.valueOf(threadSummary2.A0N));
                            builder.put("thread_last_read_watermark_timestamp_ms", String.valueOf(threadSummary2.A0C));
                            String str = threadSummary2.A1s;
                            if (str == null) {
                                str = "";
                            }
                            builder.put("thread_name", str);
                            ThreadKey threadKey = threadSummary2.A0i;
                            if (threadKey != null && threadKey.A05 == -1) {
                                builder.put("user_id", String.valueOf(C273318u.A05(threadViewCoreQpTriggerContextAttributes.A00, 66274)));
                            }
                            Capabilities capabilities2 = threadSummary2.A13;
                            if (capabilities2 != null) {
                                C1DG c1dg = Capabilities.A01;
                                long[] longArray = capabilities2.A00.toLongArray();
                                C24750yX.A0C(longArray);
                                StringBuilder sb = new StringBuilder();
                                sb.append((CharSequence) "");
                                int i = 0;
                                for (long j : longArray) {
                                    i++;
                                    if (i > 1) {
                                        sb.append((CharSequence) ", ");
                                    }
                                    sb.append((CharSequence) String.valueOf(j));
                                }
                                sb.append((CharSequence) "");
                                builder.put("thread_capabilities_long_array", sb.toString());
                            }
                            mapBuild = builder.build();
                        }
                        arrayList.add(new C186278pj(2, mapBuild));
                        long j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (C171557zY.A06(c171557zY)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.publicchats.quickpromotion.attributes.ThreadViewPublicChatsQpTriggerContextAttributes", "getTriggerContextAttributes");
                    ThreadViewPublicChatsQpTriggerContextAttributes threadViewPublicChatsQpTriggerContextAttributes = c171557zY.A03;
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    ThreadSummary threadSummary3 = threadViewPublicChatsQpTriggerContextAttributes.A01;
                    linkedHashMapA10.put("thread_is_public_chat", String.valueOf(C2TH.A04(threadSummary3)));
                    if (threadSummary3 != null) {
                        C0M4 c0m4 = threadViewPublicChatsQpTriggerContextAttributes.A00.A00;
                        long jA0F = C18P.A0F(c0m4) - threadSummary3.A0A;
                        long jA0F2 = C18P.A0F(c0m4) - threadSummary3.A0N;
                        linkedHashMapA10.put("thread_last_message_sent_time", String.valueOf(jA0F));
                        linkedHashMapA10.put("thread_sent_message_count", String.valueOf(threadSummary3.A05));
                        linkedHashMapA10.put("thread_created_time", String.valueOf(jA0F2));
                    }
                    arrayList.add(new C186278pj(2, linkedHashMapA10));
                    C18P.A18(c1ye);
                }
                if (C171557zY.A03(c171557zY)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.aibot.core.quickpromotion.AISummoningThreadViewQPTriggerContextAttributes", "getTriggerContextAttributes");
                    AISummoningThreadViewQPTriggerContextAttributes aISummoningThreadViewQPTriggerContextAttributes = c171557zY.A01;
                    ThreadSummary threadSummary4 = aISummoningThreadViewQPTriggerContextAttributes.A01;
                    boolean z = false;
                    if (threadSummary4 != null && (capabilities = threadSummary4.A13) != null && capabilities.A00(183) && ((C34781ei) C273418w.A0D(aISummoningThreadViewQPTriggerContextAttributes.A00)).A0p()) {
                        z = true;
                    }
                    arrayList.add(new C186278pj(2, C03S.A01(new C03R("is_ai_summoning_eligible", String.valueOf(z)))));
                    long j3 = c1ye.A00;
                    if (Systrace.A0F(j3)) {
                        C0CT.A00(j3, 820237276);
                    }
                }
                if (C171557zY.A04(c171557zY)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.friending.friending.attributes.ThreadViewFriendingQpTriggerContextAttributes", "getTriggerContextAttributes");
                    ThreadViewFriendingQpTriggerContextAttributes threadViewFriendingQpTriggerContextAttributes = c171557zY.A02;
                    FbUserSession fbUserSession2 = threadViewFriendingQpTriggerContextAttributes.A01;
                    String str2 = ((FbUserSessionImpl) fbUserSession2).A00;
                    ThreadSummary threadSummary5 = threadViewFriendingQpTriggerContextAttributes.A02;
                    ImmutableList immutableListA05 = C2P5.A05(threadSummary5 != null ? threadSummary5.A0i : null, threadSummary5);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator<E> it = immutableListA05.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (!C24750yX.areEqual(next, str2)) {
                            arrayListA0t.add(next);
                        }
                    }
                    String str3 = (String) AbstractC12100Xa.A0V(arrayListA0t);
                    Context context2 = threadViewFriendingQpTriggerContextAttributes.A00;
                    C24750yX.A0G(fbUserSession2, 0);
                    C24750yX.A0G(context2, 3);
                    String string = "";
                    if (str3 != null) {
                        C273418w.A0J(AbstractC171517zU.A03, new C190358xp(3), ((C2BR) AbstractC272018e.A07(context2, 66826)).A00(context2, fbUserSession2, C18N.A0a(str3)).A00());
                        User user = AbstractC171517zU.A01;
                        if (user != null) {
                            string = user.A0e.toString();
                        }
                    }
                    ThreadKey threadKey2 = threadSummary5 != null ? threadSummary5.A0i : null;
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    MessagesCollection messagesCollectionA04 = ((C36611i3) C1C7.A02(null, fbUserSession2, 16671)).A04(threadKey2);
                    ImmutableList immutableList = messagesCollectionA04 != null ? messagesCollectionA04.A01 : null;
                    int size2 = 0;
                    if (immutableList != null) {
                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                        Iterator<E> it2 = immutableList.iterator();
                        while (it2.hasNext()) {
                            Object next2 = it2.next();
                            ParticipantInfo participantInfo = ((Message) next2).A0L;
                            if (C24750yX.areEqual(participantInfo != null ? participantInfo.A0G.f3830id : null, str2)) {
                                arrayListA0t3.add(next2);
                            }
                        }
                        size = arrayListA0t3.size();
                        size2 = immutableList.size();
                    } else {
                        size = 0;
                    }
                    arrayListA0t2.add(String.valueOf(size));
                    arrayListA0t2.add(String.valueOf(size2 - size));
                    arrayList.add(new C186278pj(2, C05A.A0D(C18N.A17(AbstractC93724aA.A00(14), string), C18N.A17(C18M.A00(490), arrayListA0t2.get(0)), C18N.A17(C18M.A00(489), arrayListA0t2.get(1)))));
                    C18P.A18(c1ye);
                }
                if (C171557zY.A07(c171557zY)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.threadlist.pin.quickpromotion.attributes.ThreadViewPinnableQpTriggerContextAttribute", "getTriggerContextAttributes");
                    arrayList.add(new C186278pj(2, C18O.A0x(C18M.A00(2161), String.valueOf(c171557zY.A04.A00 == null ? false : !r0.A2X))));
                    C18P.A18(c1ye);
                }
                if (C171557zY.A05(c171557zY)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.friending.smallgroupfriending.attributes.ThreadViewSmallGroupFriendingQpTriggerContextAttributes", "getTriggerContextAttributes");
                    C9HG c9hg = AbstractC171517zU.A00;
                    if (c9hg == null) {
                        mapA0D = C05A.A0E();
                    } else {
                        C03R c03rA17 = C18N.A17(AbstractC93724aA.A00(1469), "true");
                        String str4 = c9hg.A06;
                        if (str4 == null) {
                            str4 = "";
                        }
                        C03R c03rA172 = C18N.A17("friending_sender_target_user_id", str4);
                        String str5 = c9hg.A03;
                        if (str5 == null) {
                            str5 = "";
                        }
                        C03R c03rA173 = C18N.A17("friending_receiver_target_user_id", str5);
                        String str6 = c9hg.A07;
                        if (str6 == null) {
                            str6 = "";
                        }
                        C03R c03rA174 = C18N.A17("friending_sender_target_user_full_name", str6);
                        String str7 = c9hg.A04;
                        mapA0D = C05A.A0D(c03rA17, c03rA172, c03rA173, c03rA174, C18N.A17("friending_receiver_target_user_full_name", str7 != null ? str7 : ""));
                    }
                    arrayList.add(new C186278pj(2, mapA0D));
                }
                if (C171557zY.A02(c171557zY)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.aibot.core.aicquickpromotion.AICharactersThreadViewQPTriggerContextAttributes", "getTriggerContextAttributes");
                    ThreadSummary threadSummary6 = c171557zY.A00.A00;
                    arrayList.add(new C186278pj(2, C05A.A0D(new C03R("ugc_ai_persona_id", String.valueOf(threadSummary6 != null ? threadSummary6.A1X : null)), new C03R("ai_characters_creator_fbid", String.valueOf(threadSummary6 != null ? threadSummary6.A1W : null)), new C03R("ai_characters_creator_eligible_for_profile_creation", String.valueOf(threadSummary6 != null ? Boolean.valueOf(threadSummary6.A28) : null)))));
                    long j4 = c1ye.A00;
                    if (Systrace.A0F(j4)) {
                        C0CT.A00(j4, 820237276);
                    }
                }
                while (arrayList.size() < C171557zY.A00(c171557zY)) {
                    arrayList.add(null);
                }
                c1ye.A00();
                C0GK c0gk = new C0GK();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    Map map2 = (Map) ((C186278pj) it3.next()).A00;
                    if (map2 != null) {
                        c0gk.putAll(map2);
                    }
                }
                if (map != null) {
                    c0gk.putAll(map);
                }
                return c0gk.A06();
            } finally {
                C18P.A18(c1ye);
            }
        } catch (Throwable th) {
            c1ye.A00();
            throw th;
        }
    }
}
