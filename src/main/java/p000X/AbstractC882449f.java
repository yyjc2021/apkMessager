package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Objects;
import com.google.common.collect.CompactHashMap;
import java.util.Map;

/* renamed from: X.49f */
/* loaded from: classes3.dex */
public abstract class AbstractC882449f implements Map.Entry {
    @Override // java.util.Map.Entry
    public boolean equals(Object object) {
        if (!(object instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) object;
        return Objects.equal(getKey(), entry.getKey()) && Objects.equal(getValue(), entry.getValue());
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return ((C4J6) this).A01;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        C4J6 c4j6 = (C4J6) this;
        CompactHashMap compactHashMap = c4j6.A02;
        Map mapA03 = compactHashMap.A03();
        if (mapA03 != null) {
            return mapA03.get(c4j6.A01);
        }
        C4J6.A00(c4j6);
        int i = c4j6.A00;
        if (i == -1) {
            return null;
        }
        Object[] objArr = compactHashMap.A05;
        objArr.getClass();
        return objArr[i];
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        Object key = getKey();
        Object value = getValue();
        return AnonymousClass001.A00(key) ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object value) {
        if (!(this instanceof C4J6)) {
            throw AnonymousClass001.A0p();
        }
        C4J6 c4j6 = (C4J6) this;
        CompactHashMap compactHashMap = c4j6.A02;
        Map mapA03 = compactHashMap.A03();
        if (mapA03 != null) {
            return mapA03.put(c4j6.A01, value);
        }
        C4J6.A00(c4j6);
        int i = c4j6.A00;
        if (i == -1) {
            compactHashMap.put(c4j6.A01, value);
            return null;
        }
        Object[] objArr = compactHashMap.A05;
        objArr.getClass();
        Object obj = objArr[i];
        int i2 = c4j6.A00;
        Object[] objArr2 = compactHashMap.A05;
        objArr2.getClass();
        objArr2[i2] = value;
        return obj;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(getKey());
        sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        return AnonymousClass001.A0b(getValue(), sbA0k);
    }
}
