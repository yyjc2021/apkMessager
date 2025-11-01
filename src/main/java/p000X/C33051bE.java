package p000X;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1bE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C33051bE implements C4LU {
    public volatile Set A00;
    public volatile Set A01;

    @Override // p000X.C4LU
    public /* bridge */ /* synthetic */ Object get() {
        if (this.A00 == null) {
            synchronized (this) {
                if (this.A00 == null) {
                    this.A00 = Collections.newSetFromMap(new ConcurrentHashMap());
                    Iterator it = this.A01.iterator();
                    while (it.hasNext()) {
                        this.A00.add(((C4LU) it.next()).get());
                    }
                    this.A01 = null;
                }
            }
        }
        return Collections.unmodifiableSet(this.A00);
    }
}
