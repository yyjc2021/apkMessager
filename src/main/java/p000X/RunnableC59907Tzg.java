package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Tzg, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59907Tzg extends AtomicInteger implements Runnable, InterfaceC60207UDm {
    public static final String __redex_internal_original_name = "ObservableScalarXMap$ScalarDisposable";
    public static final long serialVersionUID = 3880992722410194083L;
    public final UAb observer;
    public final Object value;

    public RunnableC59907Tzg(UAb uAb, Object obj) {
        this.observer = uAb;
        this.value = obj;
    }

    @Override // p000X.UAO
    public void Bn4(Object obj) {
        throw AnonymousClass001.A0q("Should not be called!");
    }

    @Override // p000X.InterfaceC60208UDn
    public int CrM() {
        lazySet(1);
        return 1;
    }

    @Override // p000X.UAO
    public void clear() {
        lazySet(3);
    }

    @Override // p000X.InterfaceC60122U8z
    public void dispose() {
        set(3);
    }

    @Override // p000X.UAO
    public Object poll() {
        if (get() != 1) {
            return null;
        }
        lazySet(3);
        return this.value;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (get() == 0 && compareAndSet(0, 2)) {
            this.observer.CHa(this.value);
            if (get() == 2) {
                lazySet(3);
                this.observer.BwM();
            }
        }
    }
}
