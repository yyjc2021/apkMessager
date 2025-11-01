package p000X;

import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.ABn, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21183ABn implements InterfaceC36287HMn {
    public final /* synthetic */ String A00;
    public final /* synthetic */ Function1 A01;

    public C21183ABn(String str, Function1 function1) {
        this.A01 = function1;
        this.A00 = str;
    }

    @Override // p000X.InterfaceC36287HMn
    public final void CQJ(ThreadSummary threadSummary) {
        List list;
        if (threadSummary == null || (list = threadSummary.A1B) == null) {
            list = C17700kr.A00;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((ThreadParticipant) it.next()).A05.A0G.f3830id;
            if (str != null) {
                arrayListA0t.add(str);
            }
        }
        String str2 = this.A00;
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (Object obj : arrayListA0t) {
            if (!C24750yX.areEqual(obj, str2)) {
                arrayListA0t2.add(obj);
            }
        }
        this.A01.invoke(arrayListA0t2);
    }
}
