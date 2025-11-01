package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.7zV */
/* loaded from: classes5.dex */
public final class C171527zV {
    public Name A00;
    public final C273418w A06 = C273518x.A00(16776);
    public final C273418w A04 = C273318u.A00(98641);
    public final C273418w A01 = C273518x.A00(68133);
    public final C273418w A03 = C273318u.A00(100163);
    public final C273418w A05 = C273318u.A00(67367);
    public final C273418w A02 = C273518x.A00(131160);

    /* JADX WARN: Code restructure failed: missing block: B:629:0x04fe, code lost:
    
        if (r24 == null) goto L337;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:373:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x00d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:390:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:578:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:581:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:633:0x0510  */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.common.collect.ImmutableList] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterstitialTriggerContext A00(Context context, FbUserSession fbUserSession, InterstitialTriggerContext interstitialTriggerContext, ThreadKey threadKey, ThreadSummary threadSummary, Map map) {
        ?? M411of;
        String strValueOf;
        long j;
        Object objA0V;
        String strA01;
        C9HG c9hg;
        C9HG c9hg2;
        User userA00;
        ImmutableList immutableListA05;
        String str;
        Long lValueOf;
        int iOrdinal;
        Capabilities capabilities;
        ThreadKey threadKey2;
        Iterator it;
        String str2;
        String string;
        Iterator it2;
        String str3;
        Float fValueOf;
        ImmutableList immutableList;
        ThreadKey threadKey3 = threadKey;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(context, 1);
        ArrayList arrayListA0t = null;
        if (threadKey != null || (threadSummary != null && threadSummary.A0i != null)) {
            if (interstitialTriggerContext != null && map != null && map.isEmpty()) {
                return interstitialTriggerContext;
            }
            if (threadSummary != null) {
                threadKey3 = threadSummary.A0i;
                C24750yX.A0C(threadKey3);
            }
            C48332Ba c48332Ba = (C48332Ba) C1C7.A02(null, fbUserSession, 65744);
            boolean zA0q = ThreadKey.A0q(threadKey3);
            User userA002 = c48332Ba.A00(zA0q ? C18N.A0a(AbstractC93734aB.A15(threadKey3)) : null);
            C2M9 c2m9 = threadKey3.A06;
            int iOrdinal2 = c2m9 == null ? -1 : c2m9.ordinal();
            List list = null;
            if (iOrdinal2 == 0) {
                UserKey userKeyA0R = ThreadKey.A0R(threadKey3);
                if (userKeyA0R != null) {
                    M411of = ImmutableList.m411of((Object) userKeyA0R);
                    list = (List) M411of;
                    if (list != null) {
                    }
                }
            } else if ((iOrdinal2 == 1 || iOrdinal2 == 23) && threadSummary != null && (immutableList = threadSummary.A1B) != null) {
                M411of = AnonymousClass177.A1R(immutableList);
                Iterator it3 = immutableList.iterator();
                while (it3.hasNext()) {
                    M411of.add(((ThreadParticipant) it3.next()).A05.A0G);
                }
                list = (List) M411of;
                if (list != null) {
                    arrayListA0t = AnonymousClass001.A0t();
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        User userA003 = c48332Ba.A00((UserKey) it4.next());
                        if (userA003 != null) {
                            arrayListA0t.add(userA003);
                        }
                    }
                }
            }
            ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
            if (map != null) {
                builder.putAll(map);
            }
            builder.put("android_messenger_hosted_in_chat_heads", AbstractC31971Xk.A00(context) ? "true" : "false");
            builder.put("is_optimistic_thread", threadSummary == null ? "true" : "false");
            long j2 = threadKey3.A05;
            if (j2 == -1) {
                if (threadSummary != null) {
                    strValueOf = ((FbUserSessionImpl) fbUserSession).A00;
                }
                j = threadKey3.A02;
                if (j != -1) {
                    if (threadSummary != null) {
                        ImmutableList immutableListA052 = C2P5.A05(threadSummary.A0i, threadSummary);
                        ArrayList arrayList = new ArrayList();
                        Iterator it5 = immutableListA052.iterator();
                        while (it5.hasNext()) {
                            Object next = it5.next();
                            if (!C24750yX.areEqual(next, ((FbUserSessionImpl) fbUserSession).A00)) {
                                arrayList.add(next);
                            }
                        }
                        objA0V = AbstractC12100Xa.A0V(arrayList);
                        if (objA0V != null) {
                        }
                    }
                    C1072752b c1072752b = (C1072752b) C1C7.A02(null, fbUserSession, 49244);
                    strA01 = c1072752b.A02.A01(c1072752b.A02(threadKey3));
                    if (strA01 == null) {
                        C2NL c2nl = (C2NL) this.A06.A00.get();
                        Name name = this.A00;
                        if (name == null) {
                            strA01 = null;
                        } else if ((!C2NL.A00(c2nl) || (strA01 = name.A00()) == null) && (strA01 = name.firstName) == null && (strA01 = name.displayName) == null) {
                            strA01 = null;
                        }
                    }
                    if ((strA01 != null && strA01.length() != 0) || (threadSummary != null && (strA01 = threadSummary.A1s) != null)) {
                        builder.put("target_user_short_name", strA01);
                    }
                    c9hg = AbstractC171517zU.A00;
                    if (c9hg != null) {
                        String str4 = c9hg.A07;
                        if (str4 == null) {
                            str4 = "";
                        }
                        builder.put("friending_sender_target_user_full_name", str4);
                        String str5 = c9hg.A04;
                        builder.put("friending_receiver_target_user_full_name", str5 != null ? str5 : "");
                    }
                    c9hg2 = AbstractC171517zU.A00;
                    if (c9hg2 != null) {
                        builder.put("friending_sender_mutual_friend_string", c9hg2.A05);
                        builder.put("friending_receiver_mutual_friend_string", c9hg2.A02);
                    }
                    userA00 = ((C48332Ba) C1C7.A02(null, fbUserSession, 65744)).A00(zA0q ? C18N.A0a(String.valueOf(j)) : null);
                    if (userA00 != null && (fValueOf = Float.valueOf(userA00.A0A)) != null) {
                        builder.put("target_user_rank", fValueOf.toString());
                    }
                    if (threadSummary != null) {
                        ThreadParticipant threadParticipantA03 = C2P5.A03(threadSummary, ThreadKey.A0R(threadKey3));
                        builder.put("is_canonical_thread_with_mk_account", (zA0q && threadParticipantA03 != null && threadParticipantA03.A05.A08 == C1CR.A09) ? "true" : "false");
                        builder.put("thread_has_restricted_features", ((AnonymousClass402) this.A04.A00.get()).A01(threadSummary).isEmpty() ^ true ? "true" : "false");
                    }
                    Calendar calendar = Calendar.getInstance();
                    builder.put("target_user_is_birthday", (userA002 != null && userA002.A0B == calendar.get(5) && userA002.A0C == calendar.get(2) + 1) ? "true" : "false");
                    if (list != null && !list.isEmpty() && arrayListA0t != null && !arrayListA0t.isEmpty() && list.size() == arrayListA0t.size()) {
                        if ((arrayListA0t instanceof Collection) || !arrayListA0t.isEmpty()) {
                            it2 = arrayListA0t.iterator();
                            while (it2.hasNext()) {
                                if (!C18N.A0Z(it2).A1f) {
                                    str3 = "false";
                                    break;
                                }
                            }
                            str3 = "true";
                            builder.put("messenger_thread_with_employee", str3);
                        } else {
                            str3 = "true";
                            builder.put("messenger_thread_with_employee", str3);
                        }
                    }
                    builder.put("thread_type", (ThreadKey.A0m(threadKey3) && C2TH.A07(threadSummary)) ? "BROADCAST_CHANNEL" : c2m9.name());
                    if (c2m9 != null) {
                        switch (c2m9.ordinal()) {
                            case 1:
                            case 16:
                            case 18:
                            case 19:
                            case 23:
                            case 24:
                                j = threadKey3.A04;
                            case 0:
                            case 21:
                            case 25:
                                string = String.valueOf(j);
                                if (string != null) {
                                    builder.put("thread_id", string);
                                    builder.put("client_context_id", string);
                                }
                                if (threadSummary != null) {
                                    if (!threadKey3.A1L() || threadKey3.A1P() || threadKey3.A18()) {
                                        immutableListA05 = C2P5.A05(threadKey3, threadSummary);
                                        if (!immutableListA05.isEmpty()) {
                                            builder.put(AbstractC44809L6o.A00(70), C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, immutableListA05, null));
                                        }
                                        builder.put(C18M.A00(2156), String.valueOf(immutableListA05.size()));
                                        builder.put("is_viewer_a_participant", String.valueOf(immutableListA05.contains(((FbUserSessionImpl) fbUserSession).A00)));
                                        str = threadSummary.A1s;
                                        if (str != null && str.length() != 0) {
                                            builder.put("target_group_name", String.valueOf(str));
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 12:
                            case 13:
                                if (threadSummary != null) {
                                    Long l = threadSummary.A1Y;
                                    if (l != null) {
                                        string = l.toString();
                                        if (string != null) {
                                        }
                                        if (threadSummary != null) {
                                        }
                                    }
                                    if (!threadKey3.A1L()) {
                                        immutableListA05 = C2P5.A05(threadKey3, threadSummary);
                                        if (!immutableListA05.isEmpty()) {
                                        }
                                        builder.put(C18M.A00(2156), String.valueOf(immutableListA05.size()));
                                        builder.put("is_viewer_a_participant", String.valueOf(immutableListA05.contains(((FbUserSessionImpl) fbUserSession).A00)));
                                        str = threadSummary.A1s;
                                        if (str != null) {
                                            builder.put("target_group_name", String.valueOf(str));
                                            break;
                                        }
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (threadSummary != null) {
                                }
                                break;
                        }
                    }
                    if (arrayListA0t != null && !arrayListA0t.isEmpty()) {
                        if ((arrayListA0t instanceof Collection) || !arrayListA0t.isEmpty()) {
                            it = arrayListA0t.iterator();
                            while (it.hasNext()) {
                                if (C18N.A0Z(it).A0r.A00(70)) {
                                    str2 = "true";
                                    builder.put("messenger_thread_contains_e2ee_only_contact", str2);
                                }
                            }
                            str2 = "false";
                            builder.put("messenger_thread_contains_e2ee_only_contact", str2);
                        } else {
                            str2 = "false";
                            builder.put("messenger_thread_contains_e2ee_only_contact", str2);
                        }
                    }
                    if (threadSummary != null) {
                        builder.put("thread_is_ignored", threadSummary.A2N ? "true" : "false");
                        builder.put("thread_is_bumped", threadSummary.A0h != null ? "true" : "false");
                    }
                    if (userA002 != null) {
                        builder.put("thread_contains_messenger_blocked_contact", AbstractC34394GLv.A00(userA002) ? "true" : "false");
                    }
                    if (threadSummary != null) {
                        Capabilities capabilitiesA02 = ((C5TE) this.A05.A00.get()).A02(context, fbUserSession, threadSummary, null, null);
                        builder.put("thread_is_group_chat_upgrade_eligible", capabilitiesA02.A00(164) ? "true" : "false");
                        builder.put("thread_is_upgraded_community_joined", capabilitiesA02.A00(178) ? "true" : "false");
                        builder.put("thread_is_upgraded_community_owner", capabilitiesA02.A00(179) ? "true" : "false");
                        builder.put("thread_is_paused", threadSummary.BJ7() == C2MT.A04 ? "true" : "false");
                        lValueOf = Long.valueOf(threadSummary.A06);
                    } else {
                        lValueOf = null;
                    }
                    builder.put("fb_group_id", String.valueOf(lValueOf));
                    builder.put("thread_is_community_chat", ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null) ? "true" : "false");
                    this.A01.A00.get();
                    builder.put("thread_is_chat_entity", C51682Qq.A00((threadSummary == null || (threadKey2 = threadSummary.A0i) == null) ? null : String.valueOf(threadKey2.A0w())) ? "true" : "false");
                    if (threadSummary != null) {
                        if (threadKey3.A1C()) {
                            builder.put("is_viewer_admin", ((C113355Tl) C273418w.A0D(this.A03)).A09(threadSummary) ? "true" : "false");
                        }
                        if (threadKey3.A11()) {
                            Integer num = threadSummary.A1P;
                            builder.put("armadillo_group_member_add_mode", String.valueOf(num != null ? Integer.valueOf(C2MS.A00(num)) : null));
                        }
                        if (((InterfaceC17960lN) this.A02.A00.get()).now() - threadSummary.A0N <= 1209600000) {
                            builder.put("thread_is_active", "true");
                        }
                        if (threadSummary.A0i.A1J() && (capabilities = threadSummary.A13) != null && capabilities.A00(223)) {
                            builder.put("thread_is_messaging_as_page", "true");
                        }
                        Capabilities capabilities2 = threadSummary.A13;
                        if (capabilities2 != null) {
                            C1DG c1dg = Capabilities.A01;
                            long[] longArray = capabilities2.A00.toLongArray();
                            C24750yX.A0C(longArray);
                            StringBuilder sb = new StringBuilder();
                            sb.append((CharSequence) "");
                            int i = 0;
                            for (long j3 : longArray) {
                                i++;
                                if (i > 1) {
                                    sb.append((CharSequence) ", ");
                                }
                                sb.append((CharSequence) String.valueOf(j3));
                            }
                            sb.append((CharSequence) "");
                            builder.put("thread_capabilities_long_array", sb.toString());
                        }
                    }
                    if (c2m9 != null && ((iOrdinal = c2m9.ordinal()) == 12 || iOrdinal == 13)) {
                        builder.put("thread_pk", String.valueOf(threadKey3.A01));
                    }
                    int i2 = builder.size;
                    Object[] objArr = builder.alternatingKeysAndValues;
                    builder.entriesUsed = true;
                    return new InterstitialTriggerContext(RegularImmutableMap.A00(builder, objArr, i2), true);
                }
                objA0V = String.valueOf(j);
                builder.put("target_user_id", objA0V);
                C1072752b c1072752b2 = (C1072752b) C1C7.A02(null, fbUserSession, 49244);
                strA01 = c1072752b2.A02.A01(c1072752b2.A02(threadKey3));
                if (strA01 == null) {
                }
                if (strA01 != null) {
                    builder.put("target_user_short_name", strA01);
                } else {
                    builder.put("target_user_short_name", strA01);
                }
                c9hg = AbstractC171517zU.A00;
                if (c9hg != null) {
                }
                c9hg2 = AbstractC171517zU.A00;
                if (c9hg2 != null) {
                }
                userA00 = ((C48332Ba) C1C7.A02(null, fbUserSession, 65744)).A00(zA0q ? C18N.A0a(String.valueOf(j)) : null);
                if (userA00 != null) {
                    builder.put("target_user_rank", fValueOf.toString());
                }
                if (threadSummary != null) {
                }
                Calendar calendar2 = Calendar.getInstance();
                builder.put("target_user_is_birthday", (userA002 != null && userA002.A0B == calendar2.get(5) && userA002.A0C == calendar2.get(2) + 1) ? "true" : "false");
                if (list != null) {
                    if (arrayListA0t instanceof Collection) {
                        it2 = arrayListA0t.iterator();
                        while (it2.hasNext()) {
                        }
                        str3 = "true";
                        builder.put("messenger_thread_with_employee", str3);
                    }
                }
                builder.put("thread_type", (ThreadKey.A0m(threadKey3) && C2TH.A07(threadSummary)) ? "BROADCAST_CHANNEL" : c2m9.name());
                if (c2m9 != null) {
                }
                if (arrayListA0t != null) {
                    if (arrayListA0t instanceof Collection) {
                        it = arrayListA0t.iterator();
                        while (it.hasNext()) {
                        }
                        str2 = "false";
                        builder.put("messenger_thread_contains_e2ee_only_contact", str2);
                    }
                }
                if (threadSummary != null) {
                }
                if (userA002 != null) {
                }
                if (threadSummary != null) {
                }
                builder.put("fb_group_id", String.valueOf(lValueOf));
                builder.put("thread_is_community_chat", ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null) ? "true" : "false");
                this.A01.A00.get();
                builder.put("thread_is_chat_entity", C51682Qq.A00((threadSummary == null || (threadKey2 = threadSummary.A0i) == null) ? null : String.valueOf(threadKey2.A0w())) ? "true" : "false");
                if (threadSummary != null) {
                }
                if (c2m9 != null) {
                    builder.put("thread_pk", String.valueOf(threadKey3.A01));
                }
                int i22 = builder.size;
                Object[] objArr2 = builder.alternatingKeysAndValues;
                builder.entriesUsed = true;
                return new InterstitialTriggerContext(RegularImmutableMap.A00(builder, objArr2, i22), true);
            }
            strValueOf = String.valueOf(j2);
            builder.put("user_id", strValueOf);
            j = threadKey3.A02;
            if (j != -1) {
            }
            builder.put("target_user_id", objA0V);
            C1072752b c1072752b22 = (C1072752b) C1C7.A02(null, fbUserSession, 49244);
            strA01 = c1072752b22.A02.A01(c1072752b22.A02(threadKey3));
            if (strA01 == null) {
            }
            if (strA01 != null) {
            }
            c9hg = AbstractC171517zU.A00;
            if (c9hg != null) {
            }
            c9hg2 = AbstractC171517zU.A00;
            if (c9hg2 != null) {
            }
            userA00 = ((C48332Ba) C1C7.A02(null, fbUserSession, 65744)).A00(zA0q ? C18N.A0a(String.valueOf(j)) : null);
            if (userA00 != null) {
            }
            if (threadSummary != null) {
            }
            Calendar calendar22 = Calendar.getInstance();
            builder.put("target_user_is_birthday", (userA002 != null && userA002.A0B == calendar22.get(5) && userA002.A0C == calendar22.get(2) + 1) ? "true" : "false");
            if (list != null) {
            }
            builder.put("thread_type", (ThreadKey.A0m(threadKey3) && C2TH.A07(threadSummary)) ? "BROADCAST_CHANNEL" : c2m9.name());
            if (c2m9 != null) {
            }
            if (arrayListA0t != null) {
            }
            if (threadSummary != null) {
            }
            if (userA002 != null) {
            }
            if (threadSummary != null) {
            }
            builder.put("fb_group_id", String.valueOf(lValueOf));
            builder.put("thread_is_community_chat", ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null) ? "true" : "false");
            this.A01.A00.get();
            builder.put("thread_is_chat_entity", C51682Qq.A00((threadSummary == null || (threadKey2 = threadSummary.A0i) == null) ? null : String.valueOf(threadKey2.A0w())) ? "true" : "false");
            if (threadSummary != null) {
            }
            if (c2m9 != null) {
            }
            int i222 = builder.size;
            Object[] objArr22 = builder.alternatingKeysAndValues;
            builder.entriesUsed = true;
            return new InterstitialTriggerContext(RegularImmutableMap.A00(builder, objArr22, i222), true);
        }
        return new InterstitialTriggerContext();
    }
}
