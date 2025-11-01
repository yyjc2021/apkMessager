package p000X;

import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8N9, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8N9 {
    public String A00;
    public String A01;
    public final Set A02 = new CopyOnWriteArraySet();

    public void A00(boolean z, String str, String str2) {
        this.A01 = str2;
        this.A00 = str;
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            ((InterfaceC21946Ad5) it.next()).CUF(z);
        }
    }
}
