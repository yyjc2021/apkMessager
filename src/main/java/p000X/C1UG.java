package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1UG */
/* loaded from: classes2.dex */
public final class C1UG {
    public static final AtomicInteger A03 = new AtomicInteger(-1);
    public Boolean A00;
    public final C1PK A01;
    public final String A02;

    public C1UG(C1PK c1pk, String str) {
        C24750yX.A0G(str, 2);
        this.A02 = str;
        this.A01 = c1pk;
    }

    @NeverInline
    public final boolean A00() {
        Boolean bool = this.A00;
        return bool != null ? bool.booleanValue() : AbstractC18130li.A0V(this.A02, "bg", false);
    }

    @NeverInline
    public C1UG(C1PK c1pk, String str, boolean z) {
        C24750yX.A0G(str, 2);
        this.A02 = str;
        this.A01 = c1pk;
        this.A00 = true;
    }
}
