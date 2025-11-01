package p000X;

import android.util.LruCache;
import java.util.Map;

/* renamed from: X.7TT */
/* loaded from: classes4.dex */
public abstract class C7TT {
    public int A03() {
        return ((C116405dc) this).A01.maxSize();
    }

    public int A04() {
        return ((C116405dc) this).A01.size();
    }

    public C118845ii A05(Long l) {
        return (C118845ii) ((C116405dc) this).A01.get(l);
    }

    public Map A06() {
        return ((C116405dc) this).A01.snapshot();
    }

    public void A07() {
        ((C116405dc) this).A01.evictAll();
    }

    public void A08(int i) {
        ((C116405dc) this).A01.resize(i);
    }

    public void A09(int i) {
        ((C116405dc) this).A01.trimToSize(i);
    }

    public void A0A(EnumC132056Jj enumC132056Jj, C118845ii c118845ii, Long l) {
        ((C116405dc) this).A01.put(l, c118845ii);
    }

    public void A0B(EnumC132056Jj enumC132056Jj, Long l) {
    }

    public void A0C(Long l, String str) {
        LruCache lruCache = ((C116405dc) this).A01;
        if (lruCache != null) {
            lruCache.remove(l);
        }
    }

    public abstract String toString();
}
