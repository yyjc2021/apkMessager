package p000X;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.9HQ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9HQ extends C0JW {
    public String A00;
    public Map A01;
    public volatile int A02;
    public volatile boolean A03;

    public C9HQ() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.A00 = "";
        this.A03 = false;
        this.A02 = 0;
        this.A01 = concurrentHashMap;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9HQ) {
                C9HQ c9hq = (C9HQ) obj;
                if (!C24750yX.areEqual(this.A00, c9hq.A00) || this.A03 != c9hq.A03 || this.A02 != c9hq.A02 || !C24750yX.areEqual(this.A01, c9hq.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, (AbstractC56782gY.A01(AbstractC93734aB.A03(this.A00), this.A03) + this.A02) * 31);
    }
}
