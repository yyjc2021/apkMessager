package p000X;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class TG2 {
    public float A04 = -3.4028235E38f;
    public float A05 = Float.MAX_VALUE;
    public float A02 = -3.4028235E38f;
    public float A03 = Float.MAX_VALUE;
    public float A00 = -3.4028235E38f;
    public float A01 = Float.MAX_VALUE;
    public List A06 = AnonymousClass001.A0t();

    public int A00() {
        Iterator it = this.A06.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((SQl) ((InterfaceC60133U9x) it.next())).A04.size();
        }
        return size;
    }

    public InterfaceC60133U9x A01(int i) {
        List list = this.A06;
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return (InterfaceC60133U9x) list.get(i);
    }
}
