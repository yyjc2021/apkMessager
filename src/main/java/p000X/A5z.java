package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes5.dex */
public final class A5z {
    public final C273418w A02 = C273518x.A00(32873);
    public final C273418w A01 = C273518x.A00(32879);
    public String A00 = "";

    public static final EnumC77263iL A00(ThreadKey threadKey) {
        C2M9 c2m9 = threadKey.A06;
        if (c2m9 != null) {
            switch (c2m9.ordinal()) {
                case 0:
                    return EnumC77263iL.A0G;
                case 1:
                    return EnumC77263iL.A0C;
                case 3:
                    return EnumC77263iL.A0K;
                case 7:
                    return EnumC77263iL.A0J;
                case 8:
                    return EnumC77263iL.A0F;
                case 23:
                    return EnumC77263iL.A0E;
            }
        }
        return EnumC77263iL.A0L;
    }

    public static final C9ZV A01(Map map) {
        int size = map.size();
        return size != 1 ? size != 2 ? size != 3 ? C9ZV.UNREAD_MESSAGE_PILL : C9ZV.UNOPENED_CONTENT_PILL_FORMAT_NUM_TYPE_NUM2_MORE : C9ZV.UNOPENED_CONTENT_PILL_FORMAT_NUM_TYPE_NUM2_TYPE2 : C9ZV.UNOPENED_CONTENT_PILL_FORMAT_NUM_TYPE;
    }

    public static final String A02(Message message, A5z a5z) {
        C118265hN c118265hNBG0;
        String strA13 = AbstractC93734aB.A13(message);
        if (strA13 == null || strA13.length() == 0) {
            int iOrdinal = C82883ss.A00((C82883ss) C273418w.A0D(a5z.A02), message).ordinal();
            if (iOrdinal == 8) {
                return "video";
            }
            if (iOrdinal == 7) {
                return "audio";
            }
            return null;
        }
        C273418w.A0G(a5z.A01);
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || c118265hNBG0.A0o() == null) {
            return null;
        }
        return "link";
    }

    public static final void A03(Message message, A5z a5z, String str, List list, Map map) {
        if (map.isEmpty()) {
            a5z.A00 = str;
        }
        AnonymousClass001.A1B(str, AbstractC93754aD.A0A((Number) map.get(str)) + 1, map);
        String str2 = message.A1f;
        if (str2 != null) {
            list.add(str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A04(FbUserSession fbUserSession, ThreadKey threadKey, ImmutableList immutableList, String str) {
        UserKey userKey;
        String strA02;
        C24750yX.A0G(fbUserSession, 0);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_unopened_content_pill_dismiss");
        if (!c62112rgA0A.isSampled() || immutableList == null) {
            return;
        }
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
        int size = immutableList.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            }
            Message message = (Message) immutableList.get(size);
            if (message.A04() == C2A9.A0N && (strA02 = A02(message, this)) != null) {
                A03(message, this, strA02, arrayListA0t, linkedHashMapA10);
            }
            ParticipantInfo participantInfo = message.A0L;
            if (participantInfo != null && (userKey = participantInfo.A0G) != null) {
                linkedHashSetA1B.add(userKey);
            }
        }
        if (threadKey != null && !linkedHashMapA10.isEmpty()) {
            AbstractC165637oT.A19(c62112rgA0A, threadKey);
            AbstractC93734aB.A1K(A00(threadKey), c62112rgA0A);
            c62112rgA0A.A7f("pill_id", str);
            c62112rgA0A.A5q(A01(linkedHashMapA10), "pill_content_type");
            c62112rgA0A.A6Z("content_type_with_count", linkedHashMapA10);
            AbstractC165647oU.A12(c62112rgA0A, arrayListA0t, linkedHashSetA1B.size());
            c62112rgA0A.Beo();
        }
        arrayListA0t.clear();
        linkedHashSetA1B.clear();
    }

    public final void A05(ThreadKey threadKey, String str, Set set, int i) {
        C18O.A1M(set, 3, str);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_unopened_content_pill_dismiss");
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("message", C18N.A0l(i));
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (c62112rgA0A.isSampled()) {
            if (threadKey != null && !mapA0w.isEmpty()) {
                AbstractC165637oT.A19(c62112rgA0A, threadKey);
                AbstractC93734aB.A1K(A00(threadKey), c62112rgA0A);
                c62112rgA0A.A7f("pill_id", str);
                c62112rgA0A.A5q(C9ZV.UNOPENED_CONTENT_PILL_FORMAT_NUM_TYPE, "pill_content_type");
                c62112rgA0A.A6Z("content_type_with_count", mapA0w);
                AbstractC165647oU.A12(c62112rgA0A, arrayListA0t, set.size());
                c62112rgA0A.Beo();
            }
            arrayListA0t.clear();
        }
    }
}
