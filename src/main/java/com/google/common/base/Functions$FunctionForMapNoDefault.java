package com.google.common.base;

import java.io.Serializable;
import java.util.Map;
import p000X.AnonymousClass001;

/* loaded from: classes4.dex */
public class Functions$FunctionForMapNoDefault implements Function, Serializable {
    public static final long serialVersionUID = 0;
    public Map map;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
    @Override // com.google.common.base.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object apply(Object key) {
        boolean z;
        Object obj = this.map.get(key);
        if (obj == null) {
            z = this.map.containsKey(key);
        }
        Preconditions.checkArgument(z, "Key '%s' not present in map", key);
        return obj;
    }

    @Override // com.google.common.base.Function
    public boolean equals(Object o) {
        if (o instanceof Functions$FunctionForMapNoDefault) {
            return this.map.equals(((Functions$FunctionForMapNoDefault) o).map);
        }
        return false;
    }

    public int hashCode() {
        return this.map.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Functions.forMap(");
        sbA0k.append(this.map);
        return AnonymousClass001.A0e(")", sbA0k);
    }
}
