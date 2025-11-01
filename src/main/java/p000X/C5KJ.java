package p000X;

import android.text.TextUtils;
import android.util.Log;
import androidx.work.OperationKt;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.5KJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5KJ {
    public static final String A09 = C101804pE.A00("WorkContinuationImpl");
    public boolean A00;
    public C4rX A01;
    public final C101914pP A02;
    public final Integer A03;
    public final String A04;
    public final List A05;
    public final List A06;
    public final List A07;
    public final List A08;

    public C5KJ(C101914pP workManagerImpl, Integer name, String existingWorkPolicy, List work, List parents) {
        this.A02 = workManagerImpl;
        this.A04 = existingWorkPolicy;
        this.A03 = name;
        this.A07 = work;
        this.A06 = parents;
        this.A05 = new ArrayList(work.size());
        this.A08 = new ArrayList();
        if (parents != null) {
            Iterator it = parents.iterator();
            while (it.hasNext()) {
                this.A08.addAll(((C5KJ) it.next()).A08);
            }
        }
        for (int i = 0; i < work.size(); i++) {
            if (name == C0RG.A00 && ((C79V) work.get(i)).A00.A09 != Long.MAX_VALUE) {
                throw AnonymousClass001.A0L("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String string = ((C79V) work.get(i)).A02.toString();
            C24750yX.A0C(string);
            this.A05.add(string);
            this.A08.add(string);
        }
    }

    public static HashSet A00(C5KJ continuation) {
        HashSet hashSet = new HashSet();
        List list = continuation.A06;
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                hashSet.addAll(((C5KJ) it.next()).A05);
            }
        }
        return hashSet;
    }

    public static boolean A01(C5KJ continuation, Set visited) {
        List list = continuation.A05;
        visited.addAll(list);
        HashSet hashSetA00 = A00(continuation);
        Iterator it = visited.iterator();
        while (it.hasNext()) {
            if (hashSetA00.contains(it.next())) {
                return true;
            }
        }
        List list2 = continuation.A06;
        if (list2 != null && !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (A01((C5KJ) it2.next(), visited)) {
                    return true;
                }
            }
        }
        visited.removeAll(list);
        return false;
    }

    public C4rX A02() {
        String str;
        if (this.A00) {
            C101804pE.A01();
            Log.w(A09, AbstractC10760Rg.A0k("Already enqueued work ids (", TextUtils.join(", ", this.A05), ")"));
        } else {
            C101914pP c101914pP = this.A02;
            InterfaceC161317gv interfaceC161317gv = c101914pP.A02.A04;
            switch (this.A03.intValue()) {
                case 1:
                    str = "KEEP";
                    break;
                case 2:
                    str = "APPEND";
                    break;
                case 3:
                    str = "APPEND_OR_REPLACE";
                    break;
                default:
                    str = "REPLACE";
                    break;
            }
            this.A01 = OperationKt.A00(interfaceC161317gv, AbstractC10760Rg.A0Z("EnqueueRunnable_", str), ((C102044pc) c101914pP.A06).A01, new C63842us(this, 3));
        }
        return this.A01;
    }

    public C5KJ() {
    }
}
