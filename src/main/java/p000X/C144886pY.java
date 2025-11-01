package p000X;

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.6pY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144886pY {
    public final List A00 = new ArrayList();

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        r3.add(new java.lang.ref.WeakReference(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(E97 e97) {
        C24750yX.A0G(e97, 0);
        List list = this.A00;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((Reference) next).get() == e97) {
                if (next != null) {
                    return;
                }
            }
        }
    }
}
