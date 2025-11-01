package p000X;

import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.8Pp */
/* loaded from: classes5.dex */
public abstract class AbstractC176898Pp {
    public static final C06A A00(ThreadSummary threadSummary) {
        ThreadCustomization threadCustomizationBIp = threadSummary.BIp();
        C24750yX.A0C(threadCustomizationBIp);
        C06A c06a = new C06A(0);
        C47P c47p = (C47P) AbstractC272018e.A05(98420);
        ImmutableList immutableList = threadSummary.A1B;
        C24750yX.A0C(immutableList);
        ArrayList<String> arrayList = new ArrayList();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            String str = ((ThreadParticipant) it.next()).A05.A0G.f3830id;
            if (str != null) {
                arrayList.add(str);
            }
        }
        for (String str2 : arrayList) {
            c06a.put(str2, threadCustomizationBIp.A00.A02(c47p, str2));
        }
        return c06a;
    }

    public static final boolean A01(CallModel callModel, CallModel callModel2) {
        if (callModel2 == null || !C24750yX.areEqual(callModel2.callContext, callModel.callContext)) {
            return true;
        }
        ArrayList arrayList = callModel.remoteParticipants;
        C24750yX.A0B(arrayList);
        ArrayList arrayList2 = new ArrayList(AnonymousClass177.A1Q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((CallParticipant) it.next()).userId);
        }
        ArrayList arrayList3 = callModel2.remoteParticipants;
        C24750yX.A0B(arrayList3);
        ArrayList arrayList4 = new ArrayList(AnonymousClass177.A1Q(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((CallParticipant) it2.next()).userId);
        }
        return !arrayList2.equals(arrayList4);
    }
}
