package p000X;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableBiMap;
import java.util.Map;

/* renamed from: X.8mQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C184698mQ extends ImmutableMap.Builder {
    public C184698mQ() {
        super(4);
    }

    public static RegularImmutableBiMap A00(C184698mQ c184698mQ) {
        int i = c184698mQ.size;
        if (i == 0) {
            return RegularImmutableBiMap.A05;
        }
        c184698mQ.entriesUsed = true;
        return new RegularImmutableBiMap(c184698mQ.alternatingKeysAndValues, i);
    }

    public RegularImmutableBiMap A01() {
        return A00(this);
    }

    public void A02(Object key, Object value) {
        super.put(key, value);
    }

    @Override // com.google.common.collect.ImmutableMap.Builder
    public /* bridge */ /* synthetic */ ImmutableMap build() {
        return A00(this);
    }

    @Override // com.google.common.collect.ImmutableMap.Builder
    public /* bridge */ /* synthetic */ ImmutableMap buildOrThrow() {
        return A00(this);
    }

    @Override // com.google.common.collect.ImmutableMap.Builder
    public /* bridge */ /* synthetic */ ImmutableMap.Builder put(Map.Entry entry) {
        super.put(entry);
        return this;
    }

    @Override // com.google.common.collect.ImmutableMap.Builder
    public /* bridge */ /* synthetic */ ImmutableMap.Builder put(Object key, Object value) {
        super.put(key, value);
        return this;
    }
}
