package p000X;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.0Pv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10470Pv {
    public static final C10470Pv A03 = new C10470Pv(null, null, null);
    public final Collection A00;
    public final Map A01;
    public final Map A02;

    public C10470Pv(Collection collection, Map map, Map map2) {
        this.A01 = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.A00 = collection != null ? Collections.unmodifiableCollection(collection) : Collections.emptyList();
        this.A02 = map2;
    }
}
