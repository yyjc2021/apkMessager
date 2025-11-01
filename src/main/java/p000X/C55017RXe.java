package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Map;

/* renamed from: X.RXe, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55017RXe implements Map.Entry, Comparable {
    public Object A00;
    public final Comparable A01;
    public final /* synthetic */ C55225Rcp A02;

    public C55017RXe(final C55225Rcp this$0, Comparable key, Object value) {
        this.A02 = this$0;
        this.A01 = key;
        this.A00 = value;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object other) {
        return this.A01.compareTo(((C55017RXe) other).A01);
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object o) {
        if (o != this) {
            if (o instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) o;
                Comparable comparable = this.A01;
                Object key = entry.getKey();
                if (comparable != null ? comparable.equals(key) : key == null) {
                    Object obj = this.A00;
                    Object value = entry.getValue();
                    if (obj == null) {
                        if (value == null) {
                        }
                    } else if (obj.equals(value)) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public /* bridge */ /* synthetic */ Object getKey() {
        return this.A01;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.A00;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return AnonymousClass001.A00(this.A01) ^ AbstractC93734aB.A02(this.A00);
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object newValue) {
        C55225Rcp.A03(this.A02);
        Object obj = this.A00;
        this.A00 = newValue;
        return obj;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A01);
        sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        return AnonymousClass001.A0b(this.A00, sbA0k);
    }
}
