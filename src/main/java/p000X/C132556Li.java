package p000X;

import com.google.common.collect.ImmutableSet;
import java.util.Arrays;

/* renamed from: X.6Li, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132556Li {
    public static final C132556Li A01 = new C132556Li(ImmutableSet.A03(1, 5));
    public final ImmutableSet A00;

    public C132556Li(ImmutableSet immutableSet) {
        this.A00 = immutableSet;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C132556Li) && this.A00.equals(((C132556Li) obj).A00);
    }

    public int hashCode() {
        ImmutableSet immutableSet = this.A00;
        Boolean boolA0K = AnonymousClass001.A0K();
        return Arrays.hashCode(new Object[]{immutableSet, null, null, boolA0K, boolA0K, boolA0K, boolA0K});
    }
}
