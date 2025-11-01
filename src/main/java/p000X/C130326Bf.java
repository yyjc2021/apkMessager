package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.6Bf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130326Bf extends AnonymousClass794 {
    public final List A01 = new ArrayList();
    public final Object A00 = new Object();

    public List A0C(List list) {
        List listA00;
        C02M.A05("PendingMessageDataSource.dedupPendingMessages", -879893621);
        try {
            synchronized (this.A00) {
                List list2 = this.A01;
                listA00 = C81J.A00(list2, list);
                list2.clear();
                list2.addAll(listA00);
            }
            C02M.A00(807771724);
            return listA00;
        } catch (Throwable th) {
            C02M.A00(776796432);
            throw th;
        }
    }
}
