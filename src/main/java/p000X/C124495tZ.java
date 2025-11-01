package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.5tZ */
/* loaded from: classes4.dex */
public final class C124495tZ {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    public static final int A00(List list, List list2) {
        if (list2 == null || list2.isEmpty()) {
            return 0;
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((C5qI) it.next()).A01("thread_id"));
        }
        return AbstractC12100Xa.A0q(list2, arrayListA1R).size();
    }
}
