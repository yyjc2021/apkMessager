package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.6SN */
/* loaded from: classes4.dex */
public abstract class C6SN {
    public static final C03R A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C48332Ba c48332Ba = (C48332Ba) C1C7.A02(null, fbUserSession, 65744);
        ImmutableList immutableList = threadSummary.A1B;
        C24750yX.A0C(immutableList);
        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(immutableList, 10));
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            ThreadParticipant threadParticipant = (ThreadParticipant) it.next();
            C24750yX.A0F(threadParticipant);
            arrayList.add(c48332Ba.A00(C2NN.A00(threadParticipant)));
        }
        return A01(arrayList);
    }

    public static final C03R A01(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            User user = (User) it.next();
            if (user != null) {
                if (user.A02() != C2MA.NOT_BLOCKED) {
                    arrayList.add(user);
                }
                if (C5S5.A00(user)) {
                    arrayList2.add(user);
                }
            }
        }
        return new C03R(arrayList, arrayList2);
    }
}
