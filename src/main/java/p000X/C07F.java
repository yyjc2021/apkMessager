package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Map;

/* renamed from: X.07F, reason: invalid class name */
/* loaded from: classes.dex */
public final class C07F implements Map.Entry {
    public C07F A00;
    public C07F A01;
    public final Object A02;
    public final Object A03;

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C07F) {
                C07F c07f = (C07F) obj;
                if (!this.A02.equals(c07f.A02) || !this.A03.equals(c07f.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.A02;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.A03;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return this.A02.hashCode() ^ this.A03.hashCode();
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw AnonymousClass001.A0q("An entry modification is not supported");
    }

    public C07F(Object obj, Object obj2) {
        this.A02 = obj;
        this.A03 = obj2;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A02);
        sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        return AnonymousClass001.A0b(this.A03, sbA0k);
    }
}
