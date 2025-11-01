package com.google.common.base;

import java.io.Serializable;
import p000X.AnonymousClass001;

/* loaded from: classes2.dex */
public class Functions$ConstantFunction implements Function, Serializable {
    public static final long serialVersionUID = 0;
    public Object value;

    @Override // com.google.common.base.Function
    public Object apply(Object from) {
        return this.value;
    }

    @Override // com.google.common.base.Function
    public boolean equals(Object obj) {
        if (obj instanceof Functions$ConstantFunction) {
            return Objects.equal(this.value, ((Functions$ConstantFunction) obj).value);
        }
        return false;
    }

    public int hashCode() {
        Object obj = this.value;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Functions.constant(");
        sbA0k.append(this.value);
        return AnonymousClass001.A0e(")", sbA0k);
    }
}
