package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.reactions.reactors.model.Reactor;
import com.google.common.base.Preconditions;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMultimap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.8ZA, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8ZA {
    /* JADX WARN: Removed duplicated region for block: B:103:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02e4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C131016Ek A00(Context context, FbUserSession fbUserSession, C181488gO c181488gO) {
        Object next;
        AbstractC187598s8 abstractC187598s8A4j;
        Long l;
        boolean z;
        String strA06;
        String strA02;
        C5W0 c5w0;
        C4GG it;
        C4GG it2;
        boolean z2;
        C5W0 c5w02;
        C24750yX.A0G(context, 0);
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(fbUserSession, 66533);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C09H c09h = new C09H(10);
        c09h.add(C1C7.A02(null, fbUserSession, 68601));
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        if (mobileConfigUnsafeContext.Ac4(36324170510783843L)) {
            c09h.add(C1C7.A02(null, fbUserSession, 69204));
        }
        c09h.add(C1C7.A02(null, fbUserSession, 68600));
        if (mobileConfigUnsafeContext.Ac4(36316765987221014L)) {
            c09h.add(C1C7.A02(null, fbUserSession, 69429));
        }
        C09H c09hA1P = AbstractC16950jO.A1P(c09h);
        Message message = c181488gO.A03;
        C24750yX.A0B(message);
        Iterator<E> it3 = c09hA1P.iterator();
        do {
            next = null;
            if (!it3.hasNext()) {
                break;
            }
            next = it3.next();
        } while (!((InterfaceC22148AgY) next).BVP(message));
        InterfaceC22148AgY interfaceC22148AgY = (InterfaceC22148AgY) next;
        if (interfaceC22148AgY == null || (abstractC187598s8A4j = interfaceC22148AgY.A4j(message)) == null) {
            return null;
        }
        C8ZD c8zd = (C8ZD) c29931Lm.get();
        ThreadSummary threadSummary = c181488gO.A05;
        if (threadSummary != null) {
            l = threadSummary.A1Y;
            z = threadSummary.A2L;
        } else {
            l = null;
            z = false;
        }
        ParticipantInfo participantInfo = message.A0L;
        Preconditions.checkNotNull(participantInfo);
        FbUserSession fbUserSession2 = c8zd.A00;
        C48332Ba c48332Ba = (C48332Ba) C1C7.A04(fbUserSession2, 65744);
        UserKey userKey = participantInfo.A0G;
        User userA00 = c48332Ba.A00(userKey);
        String str = userKey.f3830id;
        Preconditions.checkNotNull(str);
        if (userA00 != null) {
            strA06 = userA00.A06();
        } else {
            SecretString secretString = participantInfo.A0C;
            strA06 = secretString != null ? secretString.A00 : null;
        }
        C2A9 c2a9A04 = message.A04();
        if (c2a9A04 == C2A9.A0A) {
            abstractC187598s8A4j.A04 = message.A08().A02 == C5QL.RETRYABLE_FAILURE ? C2ZY.A04 : C2ZY.A03;
        } else if (c2a9A04 == C2A9.A0M) {
            abstractC187598s8A4j.A04 = C2ZY.A07;
        } else {
            abstractC187598s8A4j.A04 = C2ZY.A05;
        }
        if (userA00 != null) {
            strA02 = userA00.A0a.A02();
        } else {
            strA02 = participantInfo.A0A.A00;
            if (strA02 == null) {
                strA02 = "";
            }
        }
        C0M4 c0m4 = c8zd.A02;
        C177338Ui c177338Ui = (C177338Ui) c0m4.get();
        synchronized (c177338Ui) {
            C24750yX.A0G(str, 0);
            c5w0 = (C5W0) c177338Ui.A00.get(str);
        }
        if (c5w0 != null) {
            ImmutableMultimap immutableMultimap = message.A00().A01;
            HashMultimap hashMultimap = new HashMultimap();
            it = immutableMultimap.AS3().iterator();
            while (it.hasNext()) {
            }
            ImmutableListMultimap immutableListMultimapA02 = ImmutableListMultimap.A02(hashMultimap);
            Object objA07 = AbstractC272018e.A07(FbInjector.A00(), 66270);
            abstractC187598s8A4j.A03(message.A1f);
            abstractC187598s8A4j.A0A = message.A1q;
            abstractC187598s8A4j.A05 = c5w0;
            abstractC187598s8A4j.A0G = str.equals(objA07);
            long j = message.A05;
            abstractC187598s8A4j.A02 = j;
            abstractC187598s8A4j.A01 = j;
            C69P c69p = C69P.A00;
            it2 = immutableListMultimapA02.A0H().iterator();
            while (true) {
                if (it2.hasNext()) {
                }
            }
            abstractC187598s8A4j.A01(c69p, new C6EP(immutableListMultimapA02, null, z2));
            abstractC187598s8A4j.A01(C6AA.A00, new C6S3(Boolean.valueOf(z), null, null, null, null, null, l, null, null, null));
            c8zd.A01.get();
            InterfaceC164647mX interfaceC164647mXA00 = abstractC187598s8A4j.A00();
            Capabilities capabilities = Capabilities.A02;
            C6ER c6er = C6ER.A05;
            Parcelable.Creator creator = HeterogeneousMap.CREATOR;
            return new C131016Ek(interfaceC164647mXA00, new C131006Ej(capabilities, C35811gf.A02(), c6er, false, false, false, false));
        }
        HashSet hashSet = new HashSet();
        if (strA02 != null) {
            if (strA06 == null) {
                strA06 = "";
            }
            long j2 = message.A05;
            c5w0 = new C5W0(null, null, userKey, null, null, null, null, str, strA02, null, strA06, null, hashSet, j2, 0L, j2);
            C177338Ui c177338Ui2 = (C177338Ui) c0m4.get();
            synchronized (c177338Ui2) {
                c177338Ui2.A00.put(str, c5w0);
            }
            ImmutableMultimap immutableMultimap2 = message.A00().A01;
            HashMultimap hashMultimap2 = new HashMultimap();
            it = immutableMultimap2.AS3().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                User userA002 = ((C48332Ba) C1C7.A04(fbUserSession2, 65744)).A00((UserKey) entry.getValue());
                Object objA072 = AbstractC272018e.A07(FbInjector.A00(), 66270);
                if (userA002 != null) {
                    C177338Ui c177338Ui3 = (C177338Ui) c0m4.get();
                    String str2 = ((UserKey) entry.getValue()).f3830id;
                    synchronized (c177338Ui3) {
                        C24750yX.A0G(str2, 0);
                        c5w02 = (C5W0) c177338Ui3.A00.get(str2);
                    }
                    if (c5w02 == null) {
                        HashSet hashSet2 = new HashSet();
                        String str3 = userA002.A17;
                        if (str3 != null) {
                            String strA022 = userA002.A0a.A02();
                            if (strA022 != null) {
                                String strA062 = userA002.A06() == null ? "" : userA002.A06();
                                if (strA062 != null) {
                                    c5w02 = new C5W0(null, null, null, null, null, null, null, str3, strA022, null, strA062, null, hashSet2, 0L, 0L, 0L);
                                    C177338Ui c177338Ui4 = (C177338Ui) c0m4.get();
                                    String str4 = ((UserKey) entry.getValue()).f3830id;
                                    synchronized (c177338Ui4) {
                                        C24750yX.A0G(str4, 0);
                                        c177338Ui4.A00.put(str4, c5w02);
                                    }
                                } else {
                                    C2N6.A07(strA062, "authorProfPicUrl");
                                }
                            } else {
                                C2N6.A07(strA022, "authorName");
                            }
                        } else {
                            C2N6.A07(str3, "authorId");
                        }
                    }
                    String str5 = c5w02.A07;
                    String str6 = c5w02.A06;
                    hashMultimap2.Cjv(new Reaction((String) entry.getKey(), C0RG.A00), new Reactor(str5, str6, c5w02.A09, str6.equals(objA072)));
                }
            }
            ImmutableListMultimap immutableListMultimapA022 = ImmutableListMultimap.A02(hashMultimap2);
            Object objA073 = AbstractC272018e.A07(FbInjector.A00(), 66270);
            abstractC187598s8A4j.A03(message.A1f);
            abstractC187598s8A4j.A0A = message.A1q;
            abstractC187598s8A4j.A05 = c5w0;
            abstractC187598s8A4j.A0G = str.equals(objA073);
            long j3 = message.A05;
            abstractC187598s8A4j.A02 = j3;
            abstractC187598s8A4j.A01 = j3;
            C69P c69p2 = C69P.A00;
            it2 = immutableListMultimapA022.A0H().iterator();
            while (true) {
                if (it2.hasNext()) {
                    z2 = false;
                    break;
                }
                if (((Reactor) it2.next()).A03) {
                    z2 = true;
                    break;
                }
            }
            abstractC187598s8A4j.A01(c69p2, new C6EP(immutableListMultimapA022, null, z2));
            abstractC187598s8A4j.A01(C6AA.A00, new C6S3(Boolean.valueOf(z), null, null, null, null, null, l, null, null, null));
            c8zd.A01.get();
            InterfaceC164647mX interfaceC164647mXA002 = abstractC187598s8A4j.A00();
            Capabilities capabilities2 = Capabilities.A02;
            C6ER c6er2 = C6ER.A05;
            Parcelable.Creator creator2 = HeterogeneousMap.CREATOR;
            return new C131016Ek(interfaceC164647mXA002, new C131006Ej(capabilities2, C35811gf.A02(), c6er2, false, false, false, false));
        }
        C2N6.A07(strA02, "authorName");
        throw C0RU.createAndThrow();
    }
}
