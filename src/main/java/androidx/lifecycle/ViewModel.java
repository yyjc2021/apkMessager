package androidx.lifecycle;

import java.util.Iterator;
import java.util.Set;
import p000X.C33841cs;

/* loaded from: classes2.dex */
public abstract class ViewModel {
    public final C33841cs impl = new C33841cs();

    public final void addCloseable(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        C33841cs c33841cs = this.impl;
        if (c33841cs != null) {
            if (c33841cs.A03) {
                C33841cs.A00(autoCloseable);
                return;
            }
            synchronized (c33841cs.A00) {
                autoCloseable2 = (AutoCloseable) c33841cs.A01.put(str, autoCloseable);
            }
            C33841cs.A00(autoCloseable2);
        }
    }

    public final void clear$lifecycle_viewmodel_release() {
        C33841cs c33841cs = this.impl;
        if (c33841cs != null && !c33841cs.A03) {
            c33841cs.A03 = true;
            synchronized (c33841cs.A00) {
                Iterator it = c33841cs.A01.values().iterator();
                while (it.hasNext()) {
                    C33841cs.A00((AutoCloseable) it.next());
                }
                Set set = c33841cs.A02;
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    C33841cs.A00((AutoCloseable) it2.next());
                }
                set.clear();
            }
        }
        onCleared();
    }

    public final AutoCloseable getCloseable(String str) {
        AutoCloseable autoCloseable;
        C33841cs c33841cs = this.impl;
        if (c33841cs == null) {
            return null;
        }
        synchronized (c33841cs.A00) {
            autoCloseable = (AutoCloseable) c33841cs.A01.get(str);
        }
        return autoCloseable;
    }

    public void onCleared() {
    }
}
