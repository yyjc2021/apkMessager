package p000X;

/* renamed from: X.0J2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0J2 extends AbstractC14600ds {
    public long realtimeMs;
    public long uptimeMs;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C0J2 c0j2 = (C0J2) obj;
                if (this.uptimeMs != c0j2.uptimeMs || this.realtimeMs != c0j2.realtimeMs) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A08(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        long j;
        C0J2 c0j2 = (C0J2) abstractC14600ds;
        C0J2 c0j22 = (C0J2) abstractC14600ds2;
        if (c0j22 == null) {
            c0j22 = new C0J2();
        }
        if (c0j2 == null) {
            c0j22.uptimeMs = this.uptimeMs;
            j = this.realtimeMs;
        } else {
            c0j22.uptimeMs = this.uptimeMs - c0j2.uptimeMs;
            j = this.realtimeMs - c0j2.realtimeMs;
        }
        c0j22.realtimeMs = j;
        return c0j22;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A09(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        long j;
        C0J2 c0j2 = (C0J2) abstractC14600ds;
        C0J2 c0j22 = (C0J2) abstractC14600ds2;
        if (c0j22 == null) {
            c0j22 = new C0J2();
        }
        if (c0j2 == null) {
            c0j22.uptimeMs = this.uptimeMs;
            j = this.realtimeMs;
        } else {
            c0j22.uptimeMs = this.uptimeMs + c0j2.uptimeMs;
            j = this.realtimeMs + c0j2.realtimeMs;
        }
        c0j22.realtimeMs = j;
        return c0j22;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ void A0A(AbstractC14600ds abstractC14600ds) {
        C0J2 c0j2 = (C0J2) abstractC14600ds;
        this.uptimeMs = c0j2.uptimeMs;
        this.realtimeMs = c0j2.realtimeMs;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.realtimeMs, AnonymousClass002.A00(this.uptimeMs));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TimeMetrics{uptimeMs=");
        sbA0k.append(this.uptimeMs);
        sbA0k.append(", realtimeMs=");
        return AnonymousClass002.A09(sbA0k, this.realtimeMs);
    }
}
