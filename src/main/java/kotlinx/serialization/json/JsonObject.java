package kotlinx.serialization.json;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlinx.serialization.Serializable;
import p000X.AbstractC12100Xa;
import p000X.AnonymousClass002;
import p000X.C0SI;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C51134Oki;

@Serializable(with = JsonObjectSerializer.class)
/* loaded from: classes10.dex */
public final class JsonObject extends JsonElement implements Map<String, JsonElement>, C0SI {
    public static final Companion Companion = new Companion();
    public final Map A00;

    public final class Companion {
        public final C47R serializer() {
            return JsonObjectSerializer.A01;
        }
    }

    public JsonObject(Map map) {
        C24750yX.A0G(map, 1);
        this.A00 = map;
    }

    @Override // java.util.Map
    public void clear() {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ JsonElement compute(String str, BiFunction<? super String, ? super JsonElement, ? extends JsonElement> biFunction) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ JsonElement computeIfAbsent(String str, Function<? super String, ? extends JsonElement> function) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ JsonElement computeIfPresent(String str, BiFunction<? super String, ? super JsonElement, ? extends JsonElement> biFunction) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        C24750yX.A0G(obj, 0);
        return this.A00.containsKey(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof JsonElement)) {
            return false;
        }
        C24750yX.A0G(obj, 0);
        return this.A00.containsValue(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<String, JsonElement>> entrySet() {
        return this.A00.entrySet();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return C24750yX.areEqual(this.A00, obj);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, kotlinx.serialization.json.JsonElement] */
    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ JsonElement get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        C24750yX.A0G(obj, 0);
        return this.A00.get(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.A00.isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return this.A00.keySet();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ JsonElement merge(String str, JsonElement jsonElement, BiFunction<? super JsonElement, ? super JsonElement, ? extends JsonElement> biFunction) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ JsonElement put(String str, JsonElement jsonElement) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public void putAll(Map<? extends String, ? extends JsonElement> map) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ JsonElement putIfAbsent(String str, JsonElement jsonElement) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ JsonElement remove(Object obj) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ JsonElement replace(String str, JsonElement jsonElement) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public void replaceAll(BiFunction<? super String, ? super JsonElement, ? extends JsonElement> biFunction) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return this.A00.size();
    }

    public String toString() {
        return AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "{", "}", this.A00.entrySet(), new C51134Oki(33), -1);
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<JsonElement> values() {
        return this.A00.values();
    }

    @Override // java.util.Map
    public boolean remove(Object obj, Object obj2) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ boolean replace(String str, JsonElement jsonElement, JsonElement jsonElement2) {
        throw AnonymousClass002.A0B();
    }
}
