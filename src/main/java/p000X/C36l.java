package p000X;

import java.lang.reflect.Method;

/* renamed from: X.36l */
/* loaded from: classes2.dex */
public final class C36l extends C90954Ml {
    public static final long serialVersionUID = 1;
    public Method _factoryMethod;

    @Override // p000X.C90954Ml
    public Object A01(C4MV c4mv, String str) {
        return this._factoryMethod.invoke(null, str);
    }
}
