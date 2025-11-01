package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0CB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0CB implements Iterator, Map.Entry {
    public int A00;
    public int A01 = -1;
    public boolean A02;
    public final /* synthetic */ C06A A03;

    public C0CB(C06A c06a) {
        this.A03 = c06a;
        this.A00 = c06a.size() - 1;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (!this.A02) {
            throw AnonymousClass001.A0P("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        C06A c06a = this.A03;
        return C24750yX.areEqual(key, c06a.A04(this.A01)) && C24750yX.areEqual(entry.getValue(), c06a.A06(this.A01));
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        if (this.A02) {
            return this.A03.A04(this.A01);
        }
        throw AnonymousClass001.A0P("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        if (this.A02) {
            return this.A03.A06(this.A01);
        }
        throw AnonymousClass001.A0P("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A01 < this.A00;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        if (!this.A02) {
            throw AnonymousClass001.A0P("This container does not support retaining Map.Entry objects");
        }
        C06A c06a = this.A03;
        Object objA04 = c06a.A04(this.A01);
        Object objA06 = c06a.A06(this.A01);
        return AnonymousClass001.A00(objA04) ^ (objA06 != null ? objA06.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.A02) {
            throw new IllegalStateException();
        }
        this.A03.A05(this.A01);
        this.A01--;
        this.A00--;
        this.A02 = false;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        if (this.A02) {
            return this.A03.A07(this.A01, obj);
        }
        throw AnonymousClass001.A0P("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        if (!hasNext()) {
            throw AnonymousClass001.A14();
        }
        this.A01++;
        this.A02 = true;
        return this;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(getKey());
        sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        return AnonymousClass001.A0b(getValue(), sbA0k);
    }
}
