package p000X;

import java.io.Serializable;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.1mC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C38911mC extends C4TZ implements Serializable {
    public static final C38911mC A01 = new C38911mC(Collections.emptyMap());
    public static final Object A02 = new Object();
    public static final long serialVersionUID = 1;
    public transient Map A00;
    public final Map _shared;

    public C38911mC(Map map) {
        this._shared = map;
        this.A00 = null;
    }

    public C38911mC(Map map, Map map2) {
        this._shared = map;
        this.A00 = map2;
    }
}
