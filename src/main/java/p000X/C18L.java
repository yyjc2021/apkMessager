package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.18L, reason: invalid class name */
/* loaded from: classes.dex */
public final class C18L implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f87$t;

    public C18L(int i) {
        this.f87$t = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f87$t) {
            case 0:
                return Boolean.valueOf(obj == null);
            case 1:
                return obj;
            default:
                return null;
        }
    }
}
