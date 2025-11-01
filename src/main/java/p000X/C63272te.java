package p000X;

import com.google.common.base.Preconditions;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.2te */
/* loaded from: classes2.dex */
public class C63272te implements InterfaceC50553OYf, Serializable {
    public static final long serialVersionUID = 1;
    public final ConcurrentMapC31751Wg localCache;

    public C63272te(ConcurrentMapC31751Wg localCache) {
        this.localCache = localCache;
    }

    private void readObject(ObjectInputStream in) throws InvalidObjectException {
        throw new InvalidObjectException("Use ManualSerializationProxy");
    }

    @Override // p000X.InterfaceC50553OYf
    public ConcurrentMap AA9() {
        return this.localCache;
    }

    @Override // p000X.InterfaceC50553OYf
    public Object AsH(Object key) {
        ConcurrentMapC31751Wg concurrentMapC31751Wg = this.localCache;
        if (key != null) {
            int iA00 = ConcurrentMapC31751Wg.A00(concurrentMapC31751Wg, key);
            return ConcurrentMapC31751Wg.A01(concurrentMapC31751Wg, iA00).A0O(key, iA00);
        }
        Preconditions.checkNotNull(key);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC50553OYf
    public void BUV(Object key) {
        if (key != null) {
            this.localCache.remove(key);
        } else {
            Preconditions.checkNotNull(key);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC50553OYf
    public void BUX() {
        this.localCache.clear();
    }

    @Override // p000X.InterfaceC50553OYf
    public void Cju(Object key, Object value) {
        this.localCache.put(key, value);
    }

    @Override // p000X.InterfaceC50553OYf
    public long size() {
        long jMax = 0;
        for (int i = 0; i < this.localCache.A0L.length; i++) {
            jMax += Math.max(0, r7[i].count);
        }
        return jMax;
    }

    public Object writeReplace() {
        return new C37O(this.localCache);
    }
}
