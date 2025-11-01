package p000X;

import java.util.Collection;
import java.util.EnumMap;
import java.util.Set;

/* loaded from: classes10.dex */
public final class Rd4 extends EnumMap<EnumC52182Pen, String> {
    public Rd4() {
        super(EnumC52182Pen.class);
        put((Rd4) EnumC52182Pen.A03, (EnumC52182Pen) "com.facebook.messaging.internalprefs.MessengerInternalFeaturesPreferenceActivity");
        put((Rd4) EnumC52182Pen.A08, (EnumC52182Pen) "com.facebook.messaging.internalprefs.MessengerInternalSandboxSettingsActivity");
        put((Rd4) EnumC52182Pen.A06, (EnumC52182Pen) "com.facebook.mig.playground.activity.MigPlaygroundActivity");
        put((Rd4) EnumC52182Pen.A07, (EnumC52182Pen) "com.facebook.mobileconfig.ui.MobileConfigPreferenceActivity");
        put((Rd4) EnumC52182Pen.A05, (EnumC52182Pen) "com.facebook.playground.apps.mdsplaygroundcompose.activity.MdsPlaygroundComposeActivity");
    }

    @Override // java.util.EnumMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj == null || (obj instanceof EnumC52182Pen)) {
            return super.containsKey(obj);
        }
        return false;
    }

    @Override // java.util.EnumMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj == null || (obj instanceof String)) {
            return super.containsValue(obj);
        }
        return false;
    }

    @Override // java.util.EnumMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set entrySet() {
        return super.entrySet();
    }

    @Override // java.util.EnumMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (obj == null || (obj instanceof EnumC52182Pen)) {
            return super.get(obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return (obj == null || (obj instanceof EnumC52182Pen)) ? super.getOrDefault(obj, obj2) : obj2;
    }

    @Override // java.util.EnumMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set keySet() {
        return super.keySet();
    }

    @Override // java.util.EnumMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (obj == null || (obj instanceof EnumC52182Pen)) {
            return super.remove(obj);
        }
        return null;
    }

    @Override // java.util.EnumMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return super.size();
    }

    @Override // java.util.EnumMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection values() {
        return super.values();
    }

    @Override // java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        boolean z;
        if (obj == null) {
            z = true;
        } else {
            z = obj instanceof EnumC52182Pen;
        }
        if (!z || (obj2 != null && !(obj2 instanceof String))) {
            return false;
        }
        return super.remove(obj, obj2);
    }
}
