package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.2sq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62822sq implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f202$t;

    public C62822sq(int i) {
        this.f202$t = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        switch (this.f202$t) {
            case 0:
                z = obj instanceof AbstractC63382tr;
                break;
            case 1:
                z = obj instanceof AbstractC63392ts;
                break;
            default:
                return null;
        }
        if (z) {
            return obj;
        }
        return null;
    }
}
