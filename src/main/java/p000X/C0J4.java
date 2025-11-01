package p000X;

import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.0J4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0J4 extends AbstractC14600ds {
    public long acquiredCount;
    public long heldTimeMs;
    public C0SJ tagTimeMs = new C0SJ(0);
    public boolean isAttributionEnabled = false;

    public C0J4() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.AbstractC14600ds
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public void A0A(C0J4 c0j4) {
        this.heldTimeMs = c0j4.heldTimeMs;
        this.acquiredCount = c0j4.acquiredCount;
        if (c0j4.isAttributionEnabled && this.isAttributionEnabled) {
            C0SJ c0sj = this.tagTimeMs;
            c0sj.clear();
            c0sj.A09(c0j4.tagTimeMs);
        }
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A08(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C0J4 c0j4 = (C0J4) abstractC14600ds;
        C0J4 c0j42 = (C0J4) abstractC14600ds2;
        if (c0j42 == null) {
            boolean z = this.isAttributionEnabled;
            c0j42 = new C0J4();
            c0j42.tagTimeMs = new C0SJ(0);
            c0j42.isAttributionEnabled = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        if (c0j4 == null) {
            c0j42.A0A(this);
        } else {
            c0j42.heldTimeMs = this.heldTimeMs - c0j4.heldTimeMs;
            c0j42.acquiredCount = this.acquiredCount - c0j4.acquiredCount;
            if (c0j42.isAttributionEnabled) {
                c0j42.tagTimeMs.clear();
                int size = this.tagTimeMs.size();
                for (int i = 0; i < size; i++) {
                    Object objA04 = this.tagTimeMs.A04(i);
                    Number number = (Number) c0j4.tagTimeMs.get(objA04);
                    long jA07 = AnonymousClass001.A07(this.tagTimeMs.A06(i)) - (number == null ? 0L : number.longValue());
                    if (jA07 != 0) {
                        c0j42.tagTimeMs.put(objA04, Long.valueOf(jA07));
                    }
                }
            }
        }
        return c0j42;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A09(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C0J4 c0j4 = (C0J4) abstractC14600ds;
        C0J4 c0j42 = (C0J4) abstractC14600ds2;
        if (c0j42 == null) {
            boolean z = this.isAttributionEnabled;
            c0j42 = new C0J4();
            c0j42.tagTimeMs = new C0SJ(0);
            c0j42.isAttributionEnabled = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        if (c0j4 == null) {
            c0j42.A0A(this);
        } else {
            c0j42.heldTimeMs = this.heldTimeMs + c0j4.heldTimeMs;
            c0j42.acquiredCount = this.acquiredCount + c0j4.acquiredCount;
            if (c0j42.isAttributionEnabled) {
                c0j42.tagTimeMs.clear();
                int size = this.tagTimeMs.size();
                for (int i = 0; i < size; i++) {
                    Object objA04 = this.tagTimeMs.A04(i);
                    Number number = (Number) c0j4.tagTimeMs.get(objA04);
                    c0j42.tagTimeMs.put(objA04, Long.valueOf(AnonymousClass001.A07(this.tagTimeMs.A06(i)) + (number == null ? 0L : number.longValue())));
                }
                int size2 = c0j4.tagTimeMs.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Object objA042 = c0j4.tagTimeMs.A04(i2);
                    if (this.tagTimeMs.get(objA042) == null) {
                        c0j42.tagTimeMs.put(objA042, c0j4.tagTimeMs.A06(i2));
                    }
                }
            }
        }
        return c0j42;
    }

    public JSONObject A0B() throws JSONException {
        if (!this.isAttributionEnabled) {
            return null;
        }
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        int size = this.tagTimeMs.size();
        for (int i = 0; i < size; i++) {
            Number number = (Number) this.tagTimeMs.A06(i);
            if (number != null) {
                long jLongValue = number.longValue();
                if (jLongValue > 0) {
                    jSONObjectA15.put((String) this.tagTimeMs.A04(i), jLongValue);
                }
            }
        }
        return jSONObjectA15;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0J4 c0j4 = (C0J4) obj;
        if (this.isAttributionEnabled == c0j4.isAttributionEnabled && this.heldTimeMs == c0j4.heldTimeMs && this.acquiredCount == c0j4.acquiredCount) {
            return AbstractC14690e1.A02(this.tagTimeMs, c0j4.tagTimeMs);
        }
        return false;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.acquiredCount, AnonymousClass002.A01(this.heldTimeMs, AnonymousClass002.A03(this.tagTimeMs, (this.isAttributionEnabled ? 1 : 0) * 31)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("WakeLockMetrics{isAttributionEnabled=");
        sbA0k.append(this.isAttributionEnabled);
        sbA0k.append(", tagTimeMs=");
        sbA0k.append(this.tagTimeMs);
        sbA0k.append(", heldTimeMs=");
        sbA0k.append(this.heldTimeMs);
        sbA0k.append(", acquiredCount=");
        return AnonymousClass002.A09(sbA0k, this.acquiredCount);
    }
}
