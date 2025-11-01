package p000X;

import android.os.Message;
import android.os.Parcelable;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.List;

/* renamed from: X.0g9 */
/* loaded from: classes.dex */
public final class C15910g9 extends AbstractC15690fk {
    public C15530fR A00;
    public C15720fn A01;

    @Override // p000X.AbstractC15690fk
    public /* bridge */ /* synthetic */ Parcelable A00(Object obj) {
        C15720fn c15720fn;
        Object obj2;
        Class cls;
        Message message = (Message) obj;
        if (message == null || (c15720fn = this.A01) == null || (obj2 = message.obj) == null || (cls = c15720fn.A06) == null || !cls.isAssignableFrom(obj2.getClass())) {
            return null;
        }
        return (Parcelable) obj2;
    }

    @Override // p000X.AbstractC15690fk
    public /* bridge */ /* synthetic */ boolean A02(int i) {
        List listA0u;
        C15530fR c15530fR = this.A00;
        C15650fg c15650fg = c15530fR.A02;
        C15520fQ c15520fQ = c15530fR.A00;
        if (!C15650fg.A0C || C15650fg.A0B) {
            throw AnonymousClass001.A0P("Must init ActivityThreadHooker first");
        }
        if (c15520fQ == null) {
            throw AnonymousClass001.A0L(String.format("Cannot hook activity thread with what: %d since the hook was null", AnonymousClass001.A1Z(i)));
        }
        synchronized (c15650fg.A02) {
            SparseArray sparseArray = c15650fg.A00;
            listA0u = (List) sparseArray.get(i);
            if (listA0u == null) {
                listA0u = AnonymousClass001.A0u(2);
                sparseArray.put(i, listA0u);
            }
        }
        listA0u.size();
        synchronized (listA0u) {
            listA0u.add(c15520fQ);
        }
        AbstractC17840l7.A01(true, 1);
        return true;
    }

    @Override // p000X.AbstractC15690fk
    public /* bridge */ /* synthetic */ boolean A04(AbstractC15740fp abstractC15740fp, Object obj) {
        AnonymousClass066.A04(!abstractC15740fp.A0A);
        abstractC15740fp.A08 = obj != null ? new WeakReference(obj) : null;
        abstractC15740fp.A0B = true;
        return true;
    }
}
