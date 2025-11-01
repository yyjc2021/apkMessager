package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ReactionMetaData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.CompactHashMap;
import com.google.common.collect.HashMultimap;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class F6Y extends F6Z {
    public FbUserSession A00;
    public GQd A01;
    public C101144ns A02;
    public C101054ni A03;
    public GGd A04;
    public Ff2 A05;
    public C179048bI A06;
    public C34589Gc0 A07;
    public GQV A08;

    public static HashMultimap A00(Bundle bundle) {
        if (!bundle.containsKey("reactions_keys")) {
            return null;
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList("reactions_keys");
        int i = bundle.getInt("max_num_values_per_key");
        HashMultimap hashMultimap = new HashMultimap(new CompactHashMap(stringArrayList.size()));
        hashMultimap.A00 = 2;
        if (i < 0) {
            Preconditions.checkArgument(false);
            throw C0RU.createAndThrow();
        }
        hashMultimap.A00 = i;
        Iterator<String> it = stringArrayList.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(strA0h);
            if (parcelableArrayList != null) {
                Iterator it2 = parcelableArrayList.iterator();
                while (it2.hasNext()) {
                    hashMultimap.Cjv(strA0h, it2.next());
                }
            }
        }
        return hashMultimap;
    }

    public static final Integer A01(Long l) {
        int iIntValue;
        Integer numValueOf = Integer.valueOf(l != null ? (int) l.longValue() : 0);
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
            if (iIntValue >= 0) {
            }
            return C0RG.A00;
        }
        iIntValue = 0;
        if (iIntValue < C0RG.A00(4).length) {
            return C0RG.A00(4)[iIntValue];
        }
        return C0RG.A00;
    }

    public static void A02(F6Y f6y, C35852H4q c35852H4q, C4G6 c4g6) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (((String) AbstractC93744aC.A0b(66270)).equals(String.valueOf(c35852H4q.userId))) {
            String str = c35852H4q.action.equals(FP4.ADD_REACTION) ? c35852H4q.reaction : "";
            C179048bI c179048bI = f6y.A06;
            boolean zEquals = str.equals(c179048bI.A02(c35852H4q.messageId));
            String str2 = c35852H4q.messageId;
            if (zEquals) {
                c179048bI.A04(str2);
            } else {
                c179048bI.A03(str2);
            }
        }
        ThreadKey threadKeyA01 = f6y.A08.A01(c35852H4q.threadKey);
        C101144ns c101144ns = f6y.A02;
        String str3 = c35852H4q.messageId;
        C101074nl c101074nl = c101144ns.A03;
        C101074nl.A0G(c101074nl.A0A, c101074nl, c101074nl.BJ1(threadKeyA01), c4g6, str3);
        C101074nl.A0G(c101074nl.A0B, c101074nl, c101074nl.BJ2(threadKeyA01), c4g6, str3);
        C34589Gc0.A00(threadKeyA01, f6y.A07);
    }

    public static void A03(UserKey userKey, C4G6 c4g6) {
        for (Object obj : c4g6.keySet()) {
            for (ReactionMetaData reactionMetaData : c4g6.values()) {
                if (reactionMetaData.A00 == userKey) {
                    c4g6.remove(obj, reactionMetaData);
                }
            }
        }
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        HashMultimap hashMultimapA00 = A00(bundle);
        if (hashMultimapA00 != null) {
            bundle.getParcelable("reacted_message");
            bundle.getParcelable("thread_summary");
            A02(this, (C35852H4q) C32393FEv.A00((C32393FEv) c34199GCc.A02, 10), hashMultimapA00);
        }
    }
}
