package p000X;

import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.user.model.UserKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class GG5 {
    public static C0SN A00(List list) {
        C0SN c0sn = new C0SN(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C35855H4t c35855H4t = (C35855H4t) it.next();
            boolean zA1W = C18O.A1W(c35855H4t.groupJoinStatus, FP1.PENDING);
            C2ME c2me = new C2ME();
            UserKey userKey = new UserKey(EnumC27841Bf.FACEBOOK, ECG.A13(c35855H4t.userFbId));
            C79113lz c79113lzA0l = ECF.A0l();
            c79113lzA0l.A0A = userKey;
            c79113lzA0l.A0E = c35855H4t.fullName;
            c2me.A01(c79113lzA0l.A00());
            c2me.A0I = zA1W;
            c0sn.add(new ThreadParticipant(c2me));
        }
        return c0sn;
    }

    public static ArrayList A01(List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C35855H4t c35855H4t = (C35855H4t) it.next();
            C1CP c1cpA0g = AbstractC22352AkD.A0g();
            c1cpA0g.A04(ECG.A13(c35855H4t.userFbId));
            c1cpA0g.A0w = c35855H4t.firstName;
            c1cpA0g.A0v = c35855H4t.fullName;
            c1cpA0g.A1d = c35855H4t.isMessengerUser.booleanValue();
            arrayListA0t.add(ECF.A11(c1cpA0g));
        }
        return arrayListA0t;
    }
}
