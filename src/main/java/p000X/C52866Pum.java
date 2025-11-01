package p000X;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

/* renamed from: X.Pum */
/* loaded from: classes10.dex */
public final class C52866Pum {
    public C4XQ A00;
    public InterfaceC55557RkQ A01;
    public Object A02;
    public LinkedList A03;

    public void A00(AbstractC52758Pst abstractC52758Pst) {
        LinkedList linkedListA11 = this.A03;
        if (linkedListA11 == null) {
            linkedListA11 = C18N.A11();
            this.A03 = linkedListA11;
        }
        linkedListA11.add(abstractC52758Pst);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005d A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(Object obj) {
        LinkedList linkedList;
        InterfaceC55557RkQ interfaceC55557RkQ = this.A01;
        C4XQ c4xq = this.A00;
        RDD rdd = (RDD) interfaceC55557RkQ;
        Map map = rdd.A00;
        if (map != null) {
            Object obj2 = map.get(c4xq);
            if (obj2 != null) {
                if (obj2 != obj) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Already had POJO for id (");
                    sbA0k.append(AnonymousClass001.A0Y(c4xq.key));
                    sbA0k.append(") [");
                    sbA0k.append(c4xq);
                    throw AnonymousClass001.A0Q("]", sbA0k);
                }
            }
            this.A02 = obj;
            Object obj3 = c4xq.key;
            linkedList = this.A03;
            if (linkedList == null) {
                Iterator it = linkedList.iterator();
                this.A03 = null;
                while (it.hasNext()) {
                    ((AbstractC52758Pst) it.next()).A00(obj3, obj);
                }
                return;
            }
            return;
        }
        rdd.A00 = AnonymousClass001.A0w();
        rdd.A00.put(c4xq, obj);
        this.A02 = obj;
        Object obj32 = c4xq.key;
        linkedList = this.A03;
        if (linkedList == null) {
        }
    }

    public String toString() {
        return String.valueOf(this.A00);
    }
}
