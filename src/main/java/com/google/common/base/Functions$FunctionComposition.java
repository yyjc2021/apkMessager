package com.google.common.base;

import java.io.Serializable;
import p000X.AnonymousClass001;

/* loaded from: classes2.dex */
public class Functions$FunctionComposition implements Function, Serializable {
    public static final long serialVersionUID = 0;

    /* renamed from: f */
    public final Function f3840f;

    /* renamed from: g */
    public final Function f3841g;

    public Functions$FunctionComposition(Function g, Function f) {
        Preconditions.checkNotNull(g);
        this.f3841g = g;
        Preconditions.checkNotNull(f);
        this.f3840f = f;
    }

    @Override // com.google.common.base.Function
    public Object apply(Object a) {
        return this.f3841g.apply(this.f3840f.apply(a));
    }

    @Override // com.google.common.base.Function
    public boolean equals(Object obj) {
        if (!(obj instanceof Functions$FunctionComposition)) {
            return false;
        }
        Functions$FunctionComposition functions$FunctionComposition = (Functions$FunctionComposition) obj;
        return this.f3840f.equals(functions$FunctionComposition.f3840f) && this.f3841g.equals(functions$FunctionComposition.f3841g);
    }

    public int hashCode() {
        return this.f3840f.hashCode() ^ this.f3841g.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.f3841g);
        sbA0k.append("(");
        sbA0k.append(this.f3840f);
        return AnonymousClass001.A0e(")", sbA0k);
    }
}
