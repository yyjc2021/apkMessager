package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Map;

/* renamed from: X.8cr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C179848cr implements Map.Entry {
    public int A00;
    public C179848cr A01;
    public C179848cr A02;
    public C179848cr A03;
    public C179848cr A04;
    public C179848cr A05;
    public Object A06;
    public final Object A07;
    public final boolean A08;

    public C179848cr(boolean z) {
        this.A07 = null;
        this.A08 = z;
        this.A04 = this;
        this.A02 = this;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.A07;
        Object key = entry.getKey();
        if (obj2 == null) {
            if (key != null) {
                return false;
            }
        } else if (!obj2.equals(key)) {
            return false;
        }
        Object obj3 = this.A06;
        Object value = entry.getValue();
        if (obj3 == null) {
            if (value != null) {
                return false;
            }
        } else if (!obj3.equals(value)) {
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.A07;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.A06;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return AnonymousClass001.A00(this.A07) ^ AbstractC93734aB.A02(this.A06);
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        if (obj == null && !this.A08) {
            throw AnonymousClass001.A0R("value == null");
        }
        Object obj2 = this.A06;
        this.A06 = obj;
        return obj2;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A07);
        sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        return AnonymousClass001.A0b(this.A06, sbA0k);
    }

    public C179848cr(C179848cr c179848cr, C179848cr c179848cr2, C179848cr c179848cr3, Object obj, boolean z) {
        this.A03 = c179848cr;
        this.A07 = obj;
        this.A08 = z;
        this.A00 = 1;
        this.A02 = c179848cr2;
        this.A04 = c179848cr3;
        c179848cr3.A02 = this;
        c179848cr2.A04 = this;
    }
}
