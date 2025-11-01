package p000X;

import java.util.Map;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Kap, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43207Kap implements Map.Entry, C16G {
    public Object A00;
    public Object A01;
    public Function2 A02;

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.A00;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.A01;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        return this.A02.invoke(getKey(), obj);
    }
}
