package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.messaging.model.messages.MessageDraft;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.60T */
/* loaded from: classes4.dex */
public final class C60T {
    public final Context A00;
    public final FbUserSession A01;
    public final C0K4 A02 = AnonymousClass016.A00(C0RG.A0C, new C186638qM(this, 13));

    public C60T(FbUserSession fbUserSession, Context context) {
        this.A00 = context;
        this.A01 = fbUserSession;
    }

    public final C60U A00(C60P c60p, C33901cz c33901cz) {
        C60X c60x;
        ThreadCustomization threadCustomizationBIp;
        C142576lg c142576lg;
        HeterogeneousMap heterogeneousMapA00;
        String str;
        String str2;
        String strA06;
        C2MA c2maA02;
        C24750yX.A0G(c60p, 0);
        C24750yX.A0G(c33901cz, 1);
        DataFetchDisposition dataFetchDisposition = c60p.A00;
        boolean z = c60p.A06;
        ThreadSummary threadSummary = c60p.A02;
        User user = c60p.A04;
        MessagesCollection messagesCollection = c60p.A01;
        List list = c60p.A05;
        int size = messagesCollection != null ? 0 + messagesCollection.A01.size() : 0;
        if (list != null) {
            size += list.size();
        }
        C60Y c60y = new C60Y(messagesCollection, threadSummary, c60p.A03, user, c33901cz, list, size, z, threadSummary != null ? threadSummary.A29 : false);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316765986500114L)) {
            C52609PqG c52609PqG = (C52609PqG) this.A02.getValue();
            if (threadSummary != null) {
                HashSet hashSetA0x = AnonymousClass001.A0x();
                ImmutableList.m410of();
                Po5 po5 = (Po5) C273418w.A0D(c52609PqG.A02);
                ImmutableList immutableList = threadSummary.A1B;
                C24750yX.A0C(immutableList);
                Object objA0l = AbstractC93754aD.A0l(66270);
                ImmutableList.Builder builder = ImmutableList.builder();
                Iterator<E> it = immutableList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(it);
                        C24750yX.A0F(threadParticipantA0j);
                        if (!C24750yX.areEqual(objA0l, C2NN.A02(threadParticipantA0j))) {
                            String strA01 = C2NN.A01(threadParticipantA0j);
                            if (strA01 == null || strA01.length() == 0) {
                                User userA00 = ((C48332Ba) C273418w.A0D(po5.A01)).A00(C2NN.A00(threadParticipantA0j));
                                if (userA00 == null) {
                                    strA01 = "";
                                } else {
                                    strA01 = userA00.A0a.A00();
                                    if (strA01 == null) {
                                        continue;
                                    }
                                }
                            }
                            if (strA01.length() != 0) {
                                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                                UserKey userKey = threadParticipantA0j.A05.A0G;
                                str = userKey.f3830id;
                                str2 = "authorId";
                                if (str == null) {
                                    break;
                                }
                                User userA002 = ((C48332Ba) C273418w.A0D(po5.A01)).A00(userKey);
                                if (userA002 == null || (strA06 = userA002.A06()) == null) {
                                    strA06 = "";
                                }
                                User userA003 = ((C48332Ba) C273418w.A0D(po5.A01)).A00(userKey);
                                if (userA003 == null) {
                                    c2maA02 = C2MA.NOT_BLOCKED;
                                } else {
                                    c2maA02 = userA003.A02();
                                    C24750yX.A0C(c2maA02);
                                }
                                builder.add((Object) new C5W0(c2maA02, null, null, null, null, null, null, str, strA01, null, strA06, null, AbstractC93764aE.A0e("blockedByViewerStatus", hashSetA0x2, hashSetA0x2), 0L, 0L, 0L));
                            } else {
                                continue;
                            }
                        }
                    } else {
                        ImmutableList immutableListA01 = C1C4.A01(builder);
                        MessageDraft messageDraft = threadSummary.A0d;
                        if (messageDraft != null) {
                            str = messageDraft.A03;
                            str2 = "text";
                            if (str != null) {
                                c142576lg = new C142576lg(str);
                            }
                        } else {
                            c142576lg = null;
                        }
                        List list2 = c52609PqG.A03;
                        boolean zHasNext = list2.iterator().hasNext();
                        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                        if (zHasNext) {
                            C35821gg c35821ggA00 = C35811gf.A00();
                            Iterator it2 = list2.iterator();
                            if (it2.hasNext() && it2.hasNext()) {
                                it2.next();
                                throw AnonymousClass001.A0R("getKey");
                            }
                            heterogeneousMapA00 = c35821ggA00.A00();
                        } else {
                            heterogeneousMapA00 = C35811gf.A02();
                        }
                        c60x = new C60X(null, heterogeneousMapA00, c142576lg, immutableListA01, AbstractC93764aE.A0e("metadata", hashSetA0x, hashSetA0x), 0);
                    }
                }
                C2N6.A07(str, str2);
                throw C0RU.createAndThrow();
            }
            c60x = C60V.A00;
        } else {
            c60x = C60V.A00;
            threadCustomizationBIp = threadSummary != null ? threadSummary.BIp() : null;
        }
        return new C60U(dataFetchDisposition, messagesCollection, threadCustomizationBIp, threadSummary, c60y, user, c33901cz, c60x, list, z);
    }
}
