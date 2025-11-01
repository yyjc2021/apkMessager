package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.2Ou */
/* loaded from: classes2.dex */
public final class C51302Ou {
    public final C51312Ov A00 = (C51312Ov) AbstractC272018e.A05(67415);

    public final ArrayList A00(FbUserSession fbUserSession, List list) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(list, 1);
        C48332Ba c48332Ba = (C48332Ba) C1C7.A01(null, null, fbUserSession, 65744);
        HashMap map = new HashMap(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            UserKey userKey = ((ParticipantInfo) it.next()).A0G;
            User userA00 = c48332Ba.A00(userKey);
            map.put(userKey, Float.valueOf(userA00 != null ? userA00.A0A : 0.0f));
        }
        C51322Ow c51322Ow = new Comparator(map) { // from class: X.2Ow
            public final Map A00;

            public C51322Ow(Map map2) {
                this.A00 = map2;
            }

            @Override // java.util.Comparator
            public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
                ParticipantInfo participantInfo = (ParticipantInfo) obj;
                ParticipantInfo participantInfo2 = (ParticipantInfo) obj2;
                C24750yX.A0G(participantInfo, 0);
                C24750yX.A0G(participantInfo2, 1);
                Map map2 = this.A00;
                Number number = (Number) map2.get(participantInfo.A0G);
                Number number2 = (Number) map2.get(participantInfo2.A0G);
                return Float.compare(number2 != null ? number2.floatValue() : 0.0f, number != null ? number.floatValue() : 0.0f);
            }
        };
        ArrayList arrayList = new ArrayList(list);
        C0VB.A02(arrayList, c51322Ow);
        return arrayList;
    }
}
